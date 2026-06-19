insert into color (id, hex, name)
values (1, '0071e3', 'Ultramarine');
insert into color (id, hex, name)
values (2, 'F3B5DE', 'Pink');

insert into product (id, sku, brand, model, price)
values (1, 'AI16P', 'Apple', 'IPhone16Plus', 1200);
insert into product (id, sku, brand, model, price)
values (2, 'AI16', 'Apple', 'IPhone16', 900);

insert into product_color ( color_id, product_id)
values (1, 1);
insert into product_color ( color_id, product_id)
values (2, 1);
insert into product_color ( color_id, product_id)
values ( 1, 2);