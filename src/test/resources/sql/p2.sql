-- Dodaje dodatkowe produkty do testu
insert into product (sku, name, category, unit_price, active, introduced_on, shop_id) values
    ('ELEC-PWR-002', 'Powerbank 20000 mAh',   'ELECTRONICS', 129.00, true, '2026-04-01', 1),
    ('ELEC-SPK-003', 'Głośnik Bluetooth Mini', 'ELECTRONICS', 99.90,  true, '2026-05-01', 2);
