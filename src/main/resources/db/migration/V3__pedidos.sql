CREATE TABLE clientes (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre      VARCHAR(100)     NOT NULL,
    email       VARCHAR(120)    NOT NULL UNIQUE
);

CREATE TABLE pedidos (
    id          BIGINT AUTO_INCREMENT   PRIMARY KEY,
    fecha       DATETIME(6)             NOT NULL,
    total       DECIMAL(12,2)           NOT NULL,
    cliente_id  BIGINT                  NOT NULL,
    FOREIGN KEY (cliente_id)            REFERENCES clientes (id)
);

CREATE TABLE detalle_pedido (
    id                      BIGINT AUTO_INCREMENT   PRIMARY KEY,
    cantidad                INT                     NOT NULL,
    precio_unitario         DECIMAL(10,2)           NOT NULL,
    pedido_id               BIGINT                  NOT NULL,
    producto_id             BIGINT                  NOT NULL,
    FOREIGN KEY (pedido_id)             REFERENCES pedidos (id),
    FOREIGN KEY (producto_id)           REFERENCES productos (id)
);

INSERT INTO clientes (nombre, email) VALUES
    ('Ana Torres', 'ana.torres@example.com'),
    ('Luis Ramos', 'luis.ramos@example.com');
