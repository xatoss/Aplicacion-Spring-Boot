
INSERT INTO categorias (nombre, is_deleted, created_at, updated_at)
VALUES ('disney', FALSE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO categorias (nombre, is_deleted, created_at, updated_at)
VALUES ('star wars', FALSE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO categorias (nombre, is_deleted, created_at, updated_at)
VALUES ('marvel', FALSE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO productos (marca, modelo, descripcion, precio, imagen, categoria, stock, created_at, updated_at, uuid)
VALUES ('Funko', 'Mickey Mouse', 'Figura Funko Pop de Mickey Mouse', 15.99, 'mickey.jpg', 'disney', 10, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, RANDOM_UUID());

INSERT INTO productos (marca, modelo, descripcion, precio, imagen, categoria, stock, created_at, updated_at, uuid)
VALUES ('Funko', 'Dark Vader', 'Figura Funko Dark vader', 18.50, 'dark_vader.jpg', 'star wars', 5, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, RANDOM_UUID());

INSERT INTO productos (marca, modelo, descripcion, precio, imagen, categoria, stock, created_at, updated_at, uuid)
VALUES ('Funko', 'Elsa', 'Figura Funko Pop de Elsa', 16.99, 'elsa.jpg', 'disney', 8, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, RANDOM_UUID());

INSERT INTO productos (marca, modelo, descripcion, precio, imagen, categoria, stock, created_at, updated_at, uuid)
VALUES ('Funko', 'Yoda', 'Figura Funko Pop de Yoda', 19.99, 'yoda.jpg', 'star wars', 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, RANDOM_UUID());

INSERT INTO productos (marca, modelo, descripcion, precio, imagen, categoria, stock, created_at, updated_at, uuid)
VALUES ('Funko', 'Woody', 'Figura Funko Pop de Woody', 14.50, 'woody.jpg', 'disney', 12, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, RANDOM_UUID());

INSERT INTO productos (marca, modelo, descripcion, precio, imagen, categoria, stock, created_at, updated_at, uuid)
VALUES ('Funko', 'Chewbacca', 'Figura Funko Pop de chewbacca', 20.00, 'chewbacca.jpg', 'star wars', 6, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, RANDOM_UUID());