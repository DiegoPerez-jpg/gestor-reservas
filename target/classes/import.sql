-- Insertar Hoteles iniciales (El ID se autogenera como 1 y 2)
INSERT INTO Hoteles (nombreHotel, urlImagen) VALUES ('Hotel Paraíso Azul', 'https://ejemplo.com/paraiso.jpg');
INSERT INTO Hoteles (nombreHotel, urlImagen) VALUES ('Gran Hotel Central', 'https://ejemplo.com/central.jpg');

-- Insertar Habitaciones asociadas a los hoteles anteriores
-- (hotel_id 1 corresponde a Paraíso Azul, hotel_id 2 a Gran Hotel Central)
INSERT INTO Habitaciones (precio, hotel_id) VALUES (85.50, 1);
INSERT INTO Habitaciones (precio, hotel_id) VALUES (120.00, 1);
INSERT INTO Habitaciones (precio, hotel_id) VALUES (150.00, 2);
INSERT INTO Habitaciones (precio, hotel_id) VALUES (210.00, 2);