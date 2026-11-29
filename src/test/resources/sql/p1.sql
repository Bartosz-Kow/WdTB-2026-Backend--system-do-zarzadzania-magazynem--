-- P1: dodatkowe zlecenia sklepu TechStore (shop_id = 1), żeby sprawdzić kolejność od najnowszego
insert into issue_order (order_number, status, requested_at, recipient_name, delivery_address, shop_id) values
    ('ZW/2026/0101', 'PICKED', '2026-11-10 10:00:00', 'Ewa Nowak',    'ul. Krótka 3, 00-001 Warszawa', 1),
    ('ZW/2026/0102', 'PICKED', '2026-11-20 12:00:00', 'Jan Kowalski', 'ul. Leśna 7, 60-001 Poznań',    1);
