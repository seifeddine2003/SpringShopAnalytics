
drop table if exists
    bestellposition,
    produkt,
    bestellung,
    kunde_hat_adressen,
    mitarbeiter,
    kunde,
    adresse
    cascade;

create table adresse(
    adresse_id serial primary key,
    aktiv boolean not null,
    strasse varchar(60) not null check (strasse ~ '^[A-ZÄÖÜ][a-zäöüß ]*$'),
    hausnummer varchar(10) not null check (hausnummer ~ '^[0-9]+[a-z]?$'),
    plz numeric(12) not null,
    ort varchar(255) not null,
    land varchar(255) not null
);

create table kunde(
    kunde_id serial primary key,
    email varchar(256) unique not null check (email ~ '^[^@]+@[^@]+\.[^@]+$'),
    vorname varchar(32) not null check (vorname ~ '^[A-Za-zÄÖÜäöüß]+$'),
    nachname varchar(32) not null check (nachname ~ '^[A-Za-zÄÖÜäöüß]+$'),
    passwort varchar(20) not null check (
      length(passwort) >= 5 and
      passwort ~ '[A-Za-z]' and
      passwort ~ '[0-9]' and
      passwort ~ '[^A-Za-z0-9]'
      )
);

create table kunde_hat_adressen(
   adresse_id integer references adresse(adresse_id),
   kunde_id integer references kunde(kunde_id),
   typ varchar(20) not null check (typ in ('Lieferadresse','Rechnungsadresse')),
   primary key (adresse_id, kunde_id)
);

create table mitarbeiter(
    personal_nr serial primary key,
    vorname varchar(255) not null,
    nachname varchar(255) not null,
    email varchar(255) not null,
    passwort varchar(20) not null check (
        length(passwort) >= 5 and
        passwort ~ '[A-Za-z]' and
        passwort ~ '[0-9]' and
        passwort ~ '[^A-Za-z0-9]'
        )
);

create table bestellung(
   bestellung_id serial primary key,
   datum timestamp not null,
   status varchar(20) not null check(
       status in ('neu', 'bezahlt', 'versendet', 'abgeschlossen', 'storniert')
       ),
   mitarbeiterzuweis integer references mitarbeiter(personal_nr),
   kunde_id integer references kunde(kunde_id)
);

create table produkt(
    sku varchar(255) primary key,
    name varchar(255) not null,
    preis numeric(8,2) not null,
    lagerbestand integer not null check(lagerbestand >= 0),
    angelegt_von integer references mitarbeiter(personal_nr)
);

create table bestellposition(
    position_id serial primary key,
    menge integer not null check (menge > 0),
    sku varchar(255) references produkt(sku),
    bestellung_id integer references bestellung(bestellung_id)
);

-- ========================
-- FUNCTIONS
-- ========================

create or replace function validate_order_cancellation()
    returns trigger as $$
begin
    if new.status = 'storniert' and old.status not in ('neu', 'bezahlt') then
        raise exception 'status can only be changed to "storniert" if the previous status was "neu" or "bezahlt".';
    end if;
    return new;
end;
$$ language plpgsql;

create or replace function manage_stock()
    returns trigger as $$
declare
    current_status varchar;
begin
    select status into current_status
    from bestellung
    where bestellung_id = coalesce(new.bestellung_id, old.bestellung_id);

    if current_status = 'storniert' then
        return coalesce(new, old);
    end if;

    if tg_op = 'INSERT' then
        if (select lagerbestand from produkt where sku = new.sku) < new.menge then
            raise exception 'insufficient stock for product %', new.sku;
        end if;
        update produkt set lagerbestand = lagerbestand - new.menge where sku = new.sku;

    elsif tg_op = 'UPDATE' then
        if new.menge > old.menge then
            if (select lagerbestand from produkt where sku = new.sku) < (new.menge - old.menge) then
                raise exception 'insufficient stock to increase quantity for product %', new.sku;
            end if;
            update produkt set lagerbestand = lagerbestand - (new.menge - old.menge) where sku = new.sku;
        elsif new.menge < old.menge then
            update produkt set lagerbestand = lagerbestand + (old.menge - new.menge) where sku = new.sku;
        end if;

    elsif tg_op = 'DELETE' then
        update produkt set lagerbestand = lagerbestand + old.menge where sku = old.sku;
    end if;

    return new;
end;
$$ language plpgsql;

create or replace function return_all_items_on_cancel()
    returns trigger as $$
begin
    if new.status = 'storniert' and old.status != 'storniert' then
        update produkt p
        set lagerbestand = p.lagerbestand + bp.menge
        from bestellposition bp
        where bp.sku = p.sku and bp.bestellung_id = new.bestellung_id;
    end if;
    return new;
end;
$$ language plpgsql;

-- ========================
-- TRIGGERS
-- ========================

create trigger trg_check_cancellation
    before update of status on bestellung
    for each row
execute function validate_order_cancellation();

create trigger trg_stock_management
    after insert or update or delete on bestellposition
    for each row
execute function manage_stock();

create trigger trg_cancel_order_return_stock
    after update of status on bestellung
    for each row
execute function return_all_items_on_cancel();

-- ========================
-- VIEWS
-- ========================

create or replace view v_kunde_summe_anzahl_bestellungen as
select
    k.kunde_id,
    k.email,
    count(distinct b.bestellung_id) as anzahl_bestellungen,
    coalesce(sum(bp.menge * p.preis), 0) as gesamtsumme
from kunde k
         left join bestellung b on b.kunde_id = k.kunde_id
         left join bestellposition bp on bp.bestellung_id = b.bestellung_id
         left join produkt p on p.sku = bp.sku
group by k.kunde_id, k.email
order by k.kunde_id asc;

create or replace view v_produkt_verkaufszahlen as
select
    p.sku,
    p.name,
    coalesce(sum(
                     case
                         when b.status not in ('neu', 'storniert')
                             then bp.menge
                         else 0
                         end
             ), 0) as gesamtverkauftemenge,

    coalesce(sum(
                     case
                         when b.status not in ('neu', 'storniert')
                             then bp.menge * p.preis
                         else 0
                         end
             ), 0) as umsatz,

    count(distinct
          case
              when b.status not in ('neu', 'storniert')
                  then b.bestellung_id
              end
    ) as anzahlbestellungen
from produkt p
         left join bestellposition bp on p.sku = bp.sku
         left join bestellung b on bp.bestellung_id = b.bestellung_id
group by p.sku, p.name
order by gesamtverkauftemenge desc;


create or replace view v_mitarbeiter_uebersicht as
select
    m.personal_nr as personalnr,
    coalesce(b.anzahl_bestellungen, 0) as anzahlverwalteterbestellungen,
    coalesce(p.anzahl_produkte, 0) as anzahlangelegterprodukte
from mitarbeiter m
         left join (
    select mitarbeiterzuweis, count(*) as anzahl_bestellungen
    from bestellung
    group by mitarbeiterzuweis
) b on m.personal_nr = b.mitarbeiterzuweis
         left join (
    select angelegt_von, count(*) as anzahl_produkte
    from produkt
    group by angelegt_von
) p on m.personal_nr = p.angelegt_von
order by m.personal_nr asc;

create or replace view v_mitarbeiter_bestellstatus_uebersicht as
with status_list as (
    select unnest(array['neu','bezahlt','versendet','abgeschlossen','storniert']) as status
)
select
    m.personal_nr as personalnr,
    s.status as status,
    coalesce(b.count_bestellungen, 0) as anzahlbestellungen
from mitarbeiter m
         cross join status_list s
         left join (
    select mitarbeiterzuweis, status, count(*) as count_bestellungen
    from bestellung
    group by mitarbeiterzuweis, status
) b
                   on m.personal_nr = b.mitarbeiterzuweis and s.status = b.status
order by m.personal_nr asc, s.status asc;

