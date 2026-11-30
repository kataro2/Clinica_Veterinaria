-- =====================================================================
-- Clínica Veterinária - Script de criação do banco de dados (MySQL)
-- Execute no MySQL Workbench, phpMyAdmin ou na linha de comando:
--     mysql -u root -p < clinica_veterinaria.sql
-- =====================================================================

DROP DATABASE IF EXISTS clinica_veterinaria;
CREATE DATABASE clinica_veterinaria
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_general_ci;
USE clinica_veterinaria;

-- ---------------------------------------------------------------------
-- Tabela pessoa: guarda TODA a hierarquia (Tutor e Veterinario).
-- A coluna "tipo" indica qual subclasse a linha representa,
-- exatamente como o requisito pede ("como em usuarios").
-- ---------------------------------------------------------------------
CREATE TABLE pessoa (
    id            INT AUTO_INCREMENT PRIMARY KEY,
    nome          VARCHAR(100) NOT NULL,
    cpf           VARCHAR(14)  NOT NULL UNIQUE,
    telefone      VARCHAR(20),
    tipo          VARCHAR(20)  NOT NULL,   -- 'TUTOR' ou 'VETERINARIO'
    endereco      VARCHAR(150),            -- usado apenas quando tipo = 'TUTOR'
    crmv          VARCHAR(20),             -- usado apenas quando tipo = 'VETERINARIO'
    especialidade VARCHAR(60)              -- usado apenas quando tipo = 'VETERINARIO'
);

-- ---------------------------------------------------------------------
-- Tabela animal: cada animal pertence a um Tutor (chave estrangeira).
-- ---------------------------------------------------------------------
CREATE TABLE animal (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    nome     VARCHAR(80) NOT NULL,
    especie  VARCHAR(50) NOT NULL,
    raca     VARCHAR(50),
    idade    INT,
    peso     DECIMAL(6,2),
    id_tutor INT NOT NULL,
    CONSTRAINT fk_animal_tutor
        FOREIGN KEY (id_tutor) REFERENCES pessoa (id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
);

-- ---------------------------------------------------------------------
-- Tabela consulta: liga um Animal a um Veterinario (operação principal).
-- ---------------------------------------------------------------------
CREATE TABLE consulta (
    id             INT AUTO_INCREMENT PRIMARY KEY,
    data_consulta  DATE NOT NULL,
    motivo         VARCHAR(200),
    valor          DECIMAL(8,2),
    id_animal      INT NOT NULL,
    id_veterinario INT NOT NULL,
    CONSTRAINT fk_consulta_animal
        FOREIGN KEY (id_animal) REFERENCES animal (id)
        ON UPDATE CASCADE
        ON DELETE CASCADE,
    CONSTRAINT fk_consulta_veterinario
        FOREIGN KEY (id_veterinario) REFERENCES pessoa (id)
        ON UPDATE CASCADE
        ON DELETE RESTRICT
);

-- ---------------------------------------------------------------------
-- Dados de exemplo
-- ---------------------------------------------------------------------
INSERT INTO pessoa (nome, cpf, telefone, tipo, endereco, crmv, especialidade) VALUES
('Ana Souza',       '111.111.111-11', '(44) 99999-1111', 'TUTOR',       'Rua das Flores, 120', NULL, NULL),
('Bruno Lima',      '222.222.222-22', '(44) 99999-2222', 'TUTOR',       'Av. Central, 45',     NULL, NULL),
('Dra. Carla Melo', '333.333.333-33', '(44) 98888-3333', 'VETERINARIO', NULL, 'CRMV-PR 1234', 'Clínica Geral'),
('Dr. Diego Rocha', '444.444.444-44', '(44) 98888-4444', 'VETERINARIO', NULL, 'CRMV-PR 5678', 'Cirurgia');

INSERT INTO animal (nome, especie, raca, idade, peso, id_tutor) VALUES
('Rex',  'Cachorro', 'Labrador', 4, 28.50, 1),
('Mimi', 'Gato',     'Siamês',   2,  4.20, 2);

INSERT INTO consulta (data_consulta, motivo, valor, id_animal, id_veterinario) VALUES
('2026-11-20', 'Vacinação anual',   120.00, 1, 3),
('2026-11-25', 'Consulta de rotina', 90.00, 2, 4);
