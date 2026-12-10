CREATE TABLE categorias (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre      VARCHAR(60) NOT NULL UNIQUE,
    descripcion VARCHAR(200)
);

CREATE TABLE productos(
    id              BIGINT AUTO_INCREMENT   PRIMARY KEY,
    nombre          VARCHAR(80)     NOT NULL,
    precio          DECIMAL(10,2)   NOT NULL,
    stock           INT             NOT NULL,
    categoria_id    BIGINT          NOT NULL,
    FOREIGN KEY     (categoria_id)  REFERENCES categorias (id)
);