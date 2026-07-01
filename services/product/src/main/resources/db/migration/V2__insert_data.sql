INSERT INTO category (id, name, description) VALUES
(nextval('category_seq'), 'Elektronik', 'Peralatan elektronik konsumen, gadget, dan aksesori komputer'),
(nextval('category_seq'), 'Pakaian & Mode', 'Pakaian pria, wanita, sepatu, dan aksesori fashion'),
(nextval('category_seq'), 'Makanan & Minuman', 'Produk kuliner, bahan pokok, camilan, dan minuman segar'),
(nextval('category_seq'), 'Peralatan Rumah Tangga', 'Perabotan dan alat bantu untuk kebutuhan rumah tangga');

INSERT INTO product (id, name, description, quantity, price, category_id) VALUES
(nextval('product_seq'), 'Smartphone Samsung Galaxy S24', 'Flagship smartphone dengan AI canggih, RAM 8GB, storage 256GB', 15.0, 13999000.00, (SELECT id FROM category WHERE name = 'Elektronik')),
(nextval('product_seq'), 'Laptop Asus Vivobook Go 14', 'Laptop handal untuk produktivitas harian, prosesor AMD Ryzen 3, RAM 8GB', 8.0, 6299000.00, (SELECT id FROM category WHERE name = 'Elektronik')),
(nextval('product_seq'), 'TWS Anker Soundcore R50i', 'Earphone nirkabel dengan bass kuat dan daya tahan baterai hingga 30 jam', 50.0, 199000.00, (SELECT id FROM category WHERE name = 'Elektronik')),
(nextval('product_seq'), 'Kaos Polos Cotton Combed 30s', 'Kaos katun premium standar distro, bahan dingin dan menyerap keringat', 120.0, 45000.00, (SELECT id FROM category WHERE name = 'Pakaian & Mode')),
(nextval('product_seq'), 'Jaket Denim Levi''s Original', 'Jaket jeans klasik dengan bahan denim tebal dan jahitan presisi kuat', 25.0, 1299000.00, (SELECT id FROM category WHERE name = 'Pakaian & Mode')),
(nextval('product_seq'), 'Sepatu Sneakers Aerostreet Massive', 'Sepatu kasual lokal berkualitas tinggi dengan metode vulcanized', 40.0, 149000.00, (SELECT id FROM category WHERE name = 'Pakaian & Mode')),
(nextval('product_seq'), 'Kopi Susu Gula Aren 1 Liter', 'Kopi espresso blend arabika robusta dengan susu segar dan gula aren asli', 30.0, 75000.00, (SELECT id FROM category WHERE name = 'Makanan & Minuman')),
(nextval('product_seq'), 'Keripik Singkong Balado Maicih', 'Camilan tradisional keripik singkong pedas renyah dengan level kepedasan 5', 100.0, 18500.00, (SELECT id FROM category WHERE name = 'Makanan & Minuman')),
(nextval('product_seq'), 'Rice Cooker Philips HD3119', 'Penanak nasi kapasitas 2 Liter dengan panci 5 lapis anti gores', 12.0, 649000.00, (SELECT id FROM category WHERE name = 'Peralatan Rumah Tangga')),
(nextval('product_seq'), 'Sapu dan Pengki Set Kiramas', 'Satu set alat pembersih lantai praktis dengan desain ergonomis', 60.0, 35000.00, (SELECT id FROM category WHERE name = 'Peralatan Rumah Tangga'));
