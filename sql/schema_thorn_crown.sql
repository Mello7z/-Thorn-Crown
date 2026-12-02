CREATE DATABASE IF NOT EXISTS db_thorn_crown;
USE db_thorn_crown;

-- 1. Funcionários e Controle de Acesso
CREATE TABLE IF NOT EXISTS funcionarios (
    id_funcionario INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(120) NOT NULL,
    email VARCHAR(160) NOT NULL UNIQUE,
    login VARCHAR(60) NOT NULL UNIQUE,
    senha_hash VARCHAR(255) NOT NULL,
    cargo VARCHAR(60) NOT NULL,
    nivel_acesso ENUM('ADMIN', 'OPERADOR') NOT NULL DEFAULT 'OPERADOR',
    ativo BOOLEAN NOT NULL DEFAULT TRUE,
    criado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- 2. Clientes
CREATE TABLE IF NOT EXISTS clientes (
    id_cliente INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(120) NOT NULL,
    email VARCHAR(160) NOT NULL UNIQUE,
    cpf VARCHAR(14) UNIQUE,
    telefone VARCHAR(24) NOT NULL,
    cep VARCHAR(9) NOT NULL,
    logradouro VARCHAR(160) NOT NULL,
    numero VARCHAR(20) NOT NULL,
    complemento VARCHAR(100),
    bairro VARCHAR(100) NOT NULL,
    cidade VARCHAR(100) NOT NULL,
    estado CHAR(2) NOT NULL,
    criado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- 3. Drops / Coleções
CREATE TABLE IF NOT EXISTS drops (
    id_drop INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(80) NOT NULL,
    slug VARCHAR(80) NOT NULL UNIQUE,
    descricao VARCHAR(500),
    ativo BOOLEAN NOT NULL DEFAULT TRUE,
    criado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- 4. Produtos
CREATE TABLE IF NOT EXISTS produtos (
    id_produto INT AUTO_INCREMENT PRIMARY KEY,
    id_drop INT,
    titulo VARCHAR(160) NOT NULL,
    slug_url VARCHAR(140) NOT NULL UNIQUE,
    categoria VARCHAR(64) NOT NULL DEFAULT 'Rash Guard',
    preco_base DECIMAL(10, 2) NOT NULL CHECK (preco_base > 0),
    descricao TEXT,
    ativo BOOLEAN NOT NULL DEFAULT TRUE,
    criado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_produto_drop FOREIGN KEY (id_drop) REFERENCES drops (id_drop)
        ON UPDATE CASCADE ON DELETE SET NULL
);

-- 5. Variações e Estoque por Tamanho
CREATE TABLE IF NOT EXISTS produto_variantes (
    id_variante INT AUTO_INCREMENT PRIMARY KEY,
    id_produto INT NOT NULL,
    tamanho VARCHAR(16) NOT NULL,
    sku VARCHAR(64) UNIQUE,
    preco DECIMAL(10, 2) NOT NULL CHECK (preco > 0),
    quantidade_estoque INT NOT NULL DEFAULT 0 CHECK (quantidade_estoque >= 0),
    disponivel BOOLEAN NOT NULL DEFAULT TRUE,
    CONSTRAINT fk_variante_produto FOREIGN KEY (id_produto) REFERENCES produtos (id_produto)
        ON UPDATE CASCADE ON DELETE CASCADE,
    CONSTRAINT uq_produto_tamanho UNIQUE (id_produto, tamanho)
);

-- 6. Configurações Gerais e CEP de Origem da Fábrica
CREATE TABLE IF NOT EXISTS configuracoes_loja (
    id_config INT PRIMARY KEY DEFAULT 1,
    cep_origem VARCHAR(9) NOT NULL,
    endereco_origem VARCHAR(160) NOT NULL,
    modo_manutencao BOOLEAN NOT NULL DEFAULT FALSE,
    atualizado_por INT,
    atualizado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_config_func FOREIGN KEY (atualizado_por) REFERENCES funcionarios (id_funcionario)
        ON UPDATE CASCADE ON DELETE SET NULL
);

-- 7. Pedidos
CREATE TABLE IF NOT EXISTS pedidos (
    id_pedido INT AUTO_INCREMENT PRIMARY KEY,
    codigo_nsu VARCHAR(64) NOT NULL UNIQUE,
    id_cliente INT NOT NULL,
    id_funcionario INT,
    status_pedido ENUM('PENDENTE', 'PAGO', 'EM_PREPARACAO', 'ENVIADO', 'ENTREGUE', 'CANCELADO')
        NOT NULL DEFAULT 'PENDENTE',
    modalidade_frete ENUM('MINI_ENVIOS', 'PAC', 'SEDEX') NOT NULL DEFAULT 'SEDEX',
    subtotal DECIMAL(10, 2) NOT NULL CHECK (subtotal >= 0),
    desconto DECIMAL(10, 2) NOT NULL DEFAULT 0.00 CHECK (desconto >= 0),
    valor_frete DECIMAL(10, 2) NOT NULL DEFAULT 0.00 CHECK (valor_frete >= 0),
    valor_total DECIMAL(10, 2) NOT NULL CHECK (valor_total >= 0),
    codigo_rastreio VARCHAR(64),
    criado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_pedido_cliente FOREIGN KEY (id_cliente) REFERENCES clientes (id_cliente)
        ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT fk_pedido_func FOREIGN KEY (id_funcionario) REFERENCES funcionarios (id_funcionario)
        ON UPDATE CASCADE ON DELETE SET NULL
);

-- 8. Itens do Pedido
CREATE TABLE IF NOT EXISTS itens_pedido (
    id_item INT AUTO_INCREMENT PRIMARY KEY,
    id_pedido INT NOT NULL,
    id_variante INT NOT NULL,
    quantidade INT NOT NULL CHECK (quantidade > 0),
    preco_unitario DECIMAL(10, 2) NOT NULL CHECK (preco_unitario > 0),
    CONSTRAINT fk_item_pedido FOREIGN KEY (id_pedido) REFERENCES pedidos (id_pedido)
        ON UPDATE CASCADE ON DELETE CASCADE,
    CONSTRAINT fk_item_variante FOREIGN KEY (id_variante) REFERENCES produto_variantes (id_variante)
        ON UPDATE CASCADE ON DELETE RESTRICT
);

-- 9. Lista de Espera / Alertas de Estoque
CREATE TABLE IF NOT EXISTS alertas_estoque (
    id_alerta INT AUTO_INCREMENT PRIMARY KEY,
    id_produto INT NOT NULL,
    email_interessado VARCHAR(160) NOT NULL,
    tamanho_desejado VARCHAR(16),
    status_alerta ENUM('PENDENTE', 'NOTIFICADO') NOT NULL DEFAULT 'PENDENTE',
    criado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_alerta_produto FOREIGN KEY (id_produto) REFERENCES produtos (id_produto)
        ON UPDATE CASCADE ON DELETE CASCADE
);

-- 10. Logs de Auditoria Administrativa
CREATE TABLE IF NOT EXISTS logs_auditoria (
    id_log INT AUTO_INCREMENT PRIMARY KEY,
    id_funcionario INT NOT NULL,
    acao VARCHAR(64) NOT NULL,
    entidade_afetada VARCHAR(80) NOT NULL,
    detalhes VARCHAR(500),
    registrado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_log_func FOREIGN KEY (id_funcionario) REFERENCES funcionarios (id_funcionario)
        ON UPDATE CASCADE ON DELETE RESTRICT
);

-- Carga inicial de dados
INSERT IGNORE INTO funcionarios (nome, email, login, senha_hash, cargo, nivel_acesso)
VALUES
('Renan Emanoel', 'renan@thorncrown.com.br', 'renan.emanoel', 'tc123456', 'Administrador Geral', 'ADMIN'),
('Luis Gustavo', 'luis@thorncrown.com.br', 'luis.gustavo', 'tc123456', 'Operador Logístico', 'ADMIN');

INSERT IGNORE INTO configuracoes_loja (id_config, cep_origem, endereco_origem, modo_manutencao, atualizado_por)
VALUES (1, '25625-023', 'Fábrica Thorn Crown - Petrópolis/RJ', FALSE, 1);

INSERT IGNORE INTO drops (nome, slug, descricao, ativo)
VALUES ('DROP 001 - THORN', 'drop-001-thorn', 'Coleção Neo-Tradition para Jiu-Jitsu e Streetwear.', TRUE);

INSERT IGNORE INTO produtos (id_drop, titulo, slug_url, categoria, preco_base, ativo)
VALUES
(1, 'Rash Guard THORN Neo-Tradition', 'rash-guard-thorn-neo-tradition', 'Rash Guard', 189.90, TRUE),
(1, 'Camiseta Streetwear Crown Tattoo', 'camiseta-streetwear-crown-tattoo', 'Streetwear', 149.90, TRUE);

INSERT IGNORE INTO produto_variantes (id_produto, tamanho, sku, preco, quantidade_estoque, disponivel)
VALUES
(1, 'P', 'TC-NEO-P', 189.90, 5, TRUE),
(1, 'M', 'TC-NEO-M', 189.90, 8, TRUE),
(1, 'G', 'TC-NEO-G', 189.90, 4, TRUE),
(1, 'GG', 'TC-NEO-GG', 189.90, 6, TRUE),
(2, 'G', 'TC-TAT-G', 149.90, 0, FALSE);
