-- MySQL DDL for marca, modelo, veiculo
CREATE DATABASE IF NOT EXISTS carros_db;
USE carros_db;

CREATE TABLE IF NOT EXISTS marca (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  nome VARCHAR(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS modelo (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  nome VARCHAR(100) NOT NULL,
  marca_id BIGINT NOT NULL,
  CONSTRAINT fk_modelo_marca FOREIGN KEY (marca_id) REFERENCES marca(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS veiculo (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  modelo_id BIGINT NOT NULL,
  ano INT NOT NULL,
  cor VARCHAR(50) NOT NULL,
  preco DECIMAL(12,2) NOT NULL,
  quilometragem INT NOT NULL,
  status VARCHAR(30) NOT NULL,
  disponivel TINYINT(1) NOT NULL DEFAULT 1,
  CONSTRAINT fk_veiculo_modelo FOREIGN KEY (modelo_id) REFERENCES modelo(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Sample data
INSERT INTO marca (nome) VALUES ('Fiat'), ('Volkswagen'), ('Toyota');

INSERT INTO modelo (nome, marca_id) VALUES
('Uno', 1),
('Punto', 1),
('Gol', 2),
('Golf', 2),
('Corolla', 3),
('Yaris', 3);

INSERT INTO veiculo (modelo_id, ano, cor, preco, quilometragem, status, disponivel) VALUES
(1, 2010, 'Vermelho', 15000.00, 120000, 'Disponível', 1),
(2, 2015, 'Preto', 28000.00, 85000, 'Disponível', 1),
(3, 2012, 'Branco', 22000.00, 140000, 'Vendido', 0),
(4, 2019, 'Cinza', 65000.00, 45000, 'Reservado', 1),
(5, 2020, 'Azul', 90000.00, 30000, 'Disponível', 1),
(6, 2018, 'Prata', 75000.00, 98000, 'Vendido', 0);
