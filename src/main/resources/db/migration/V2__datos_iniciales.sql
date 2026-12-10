INSERT INTO categorias (nombre, descripcion) VALUES
    ('Laptops','Equipos portátiles'),
    ('Periféricos','Teclados, mouse y accesorios'),
    ('Monitores','Pantallas y aportes');

INSERT INTO productos (nombre, precio, stock, categoria_id) VALUES
    ('Laptop Lenovo IdeaPad', 3499.90, 10, 1),
    ('Laptop HP Pavilion', 3899.00, 6, 1),
    ('Laptop Asus Vivobook', 2799.00, 3, 1),
    ('Teclado mecánico', 249.90, 25, 2),
    ('Mouse inalámbrico', 89.90, 40, 2),
    ('Webcam Full HD', 189.00, 4, 2),
    ('Monitor 24 pulgadas', 649.00, 12, 3),
    ('Monitor 27 pulgadas', 999.00, 2, 3);