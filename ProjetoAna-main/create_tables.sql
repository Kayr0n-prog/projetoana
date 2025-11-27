

-- Criação do banco de dados
DROP DATABASE IF EXISTS projetoana;
CREATE DATABASE projetoana;
USE projetoana;

-- Tabela de Modalidades
-- Armazena todas as modalidades esportivas oferecidas
CREATE TABLE modalidades (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL UNIQUE COMMENT 'Nome da modalidade esportiva',
    descricao TEXT NOT NULL COMMENT 'Descrição detalhada da modalidade',
    ativo BOOLEAN DEFAULT TRUE COMMENT 'Indica se a modalidade está ativa',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT 'Data de criação do registro',
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Data da última atualização'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabela de Responsáveis
-- Armazena os dados dos responsáveis pelos alunos
CREATE TABLE responsaveis (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL COMMENT 'Nome completo do responsável',
    cpf VARCHAR(14) NOT NULL UNIQUE COMMENT 'CPF do responsável',
    email VARCHAR(100) NOT NULL UNIQUE COMMENT 'Email do responsável',
    telefone VARCHAR(20) NOT NULL COMMENT 'Telefone do responsável',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabela de Alunos
-- Armazena os dados dos alunos matriculados
CREATE TABLE alunos (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL COMMENT 'Nome completo do aluno',
    cpf VARCHAR(14) NOT NULL UNIQUE COMMENT 'CPF do aluno',
    email VARCHAR(100) NOT NULL UNIQUE COMMENT 'Email do aluno',
    telefone VARCHAR(20) NOT NULL COMMENT 'Telefone do aluno',
    idade INT NOT NULL COMMENT 'Idade do aluno',
    responsavel_id BIGINT COMMENT 'ID do responsável pelo aluno',
    responsavel_nome VARCHAR(100) COMMENT 'Nome do responsável pelo aluno',
    modalidade_id BIGINT COMMENT 'ID da modalidade do aluno',
    modalidade_nome VARCHAR(100) COMMENT 'Nome da modalidade do aluno',
    ativo BOOLEAN DEFAULT TRUE COMMENT 'Indica se o aluno está ativo',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (responsavel_id) REFERENCES responsaveis(id) ON DELETE SET NULL,
    FOREIGN KEY (modalidade_id) REFERENCES modalidades(id) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabela de Funcionários
-- Armazena os dados dos funcionários da academia
CREATE TABLE funcionarios (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL COMMENT 'Nome completo do funcionário',
    cpf VARCHAR(14) NOT NULL UNIQUE COMMENT 'CPF do funcionário',
    email VARCHAR(100) NOT NULL UNIQUE COMMENT 'Email do funcionário',
    telefone VARCHAR(20) NOT NULL COMMENT 'Telefone do funcionário',
    cargo VARCHAR(50) NOT NULL COMMENT 'Cargo do funcionário',
    salario DECIMAL(10,2) NOT NULL COMMENT 'Salário do funcionário',
    ativo BOOLEAN DEFAULT TRUE COMMENT 'Indica se o funcionário está ativo',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Tabela de Administradores
-- Armazena os dados dos administradores do sistema
CREATE TABLE administradores (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL COMMENT 'Nome completo do administrador',
    cpf VARCHAR(14) NOT NULL UNIQUE COMMENT 'CPF do administrador',
    email VARCHAR(100) NOT NULL UNIQUE COMMENT 'Email do administrador',
    telefone VARCHAR(20) NOT NULL COMMENT 'Telefone do administrador',
    cargo VARCHAR(50) NOT NULL COMMENT 'Cargo do administrador',
    salario DECIMAL(10,2) NOT NULL COMMENT 'Salário do administrador',
    login VARCHAR(50) NOT NULL UNIQUE COMMENT 'Login do administrador',
    senha VARCHAR(100) NOT NULL COMMENT 'Senha criptografada do administrador',
    ativo BOOLEAN DEFAULT TRUE COMMENT 'Indica se o administrador está ativo',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Criação de índices para melhorar a performance
CREATE INDEX idx_alunos_cpf ON alunos(cpf);
CREATE INDEX idx_alunos_email ON alunos(email);
CREATE INDEX idx_alunos_modalidade ON alunos(modalidade_id);
CREATE INDEX idx_alunos_responsavel ON alunos(responsavel_id);

CREATE INDEX idx_funcionarios_cpf ON funcionarios(cpf);
CREATE INDEX idx_funcionarios_email ON funcionarios(email);
CREATE INDEX idx_funcionarios_cargo ON funcionarios(cargo);

CREATE INDEX idx_administradores_cpf ON administradores(cpf);
CREATE INDEX idx_administradores_email ON administradores(email);
CREATE INDEX idx_administradores_login ON administradores(login);

CREATE INDEX idx_responsaveis_cpf ON responsaveis(cpf);
CREATE INDEX idx_responsaveis_email ON responsaveis(email);

CREATE INDEX idx_modalidades_nome ON modalidades(nome);

-- Inserção de dados iniciais para teste
-- Modalidades
INSERT INTO modalidades (nome, descricao) VALUES
('Natação', 'Aulas de natação para todas as idades, desde iniciantes até avançados'),
('Futsal', 'Treinamentos de futebol para crianças e adolescentes, com foco em desenvolvimento técnico'),
('Vôlei', 'Aulas de vôlei para iniciantes e intermediários, com treinamento de fundamentos'),
('Ginástica', 'Aulas de ginástica artística e rítmica, com foco em flexibilidade e coordenação'),
('Basquete', 'Treinamentos de basquete para todas as idades, com foco em fundamentos e táticas'),
('Handball', 'Aulas de Handball para iniciantes e intermediários, com treinamento de técnicas específicas');

-- Responsáveis
INSERT INTO responsaveis (nome, cpf, email, telefone) VALUES
('Maria Silva', '12345678901', 'maria.silva@email.com', '11999999999'),
('João Santos', '23456789012', 'joao.santos@email.com', '11988888888'),
('Ana Oliveira', '34567890123', 'ana.oliveira@email.com', '11977777777');

-- Alunos
INSERT INTO alunos (nome, cpf, email, telefone, idade, responsavel_id, responsavel_nome, modalidade_id, modalidade_nome) VALUES
('Pedro Silva', '45678901234', 'pedro.silva@email.com', '11966666666', 12, 1, 'Maria Silva', 1, 'Natação'),
('Julia Santos', '56789012345', 'julia.santos@email.com', '11955555555', 14, 2, 'João Santos', 2, 'Futsal'),
('Lucas Oliveira', '67890123456', 'lucas.oliveira@email.com', '11944444444', 10, 3, 'Ana Oliveira', 3, 'Vôlei');

-- Funcionários
INSERT INTO funcionarios (nome, cpf, email, telefone, cargo, salario) VALUES
('Carlos Souza', '78901234567', 'carlos.souza@email.com', '11933333333', 'Professor de Natação', 3000.00),
('Fernanda Lima', '89012345678', 'fernanda.lima@email.com', '11922222222', 'Professora de Vôlei', 2800.00),
('Roberto Costa', '90123456789', 'roberto.costa@email.com', '11911111111', 'Professor de Futebol', 2500.00),
('Paulo Mendes', '98765432100', 'paulo.mendes@email.com', '11900001111', 'Professor de Basquete', 2700.00),
('Carla Santos', '98765432101', 'carla.santos@email.com', '11900002222', 'Professora de Handball', 2600.00);

-- Administradores
INSERT INTO administradores (nome, cpf, email, telefone, cargo, salario, login, senha) VALUES
('Ana Cristina', '01234567890', 'anacristina@email.com', '11900000000', 'Gerente', 5000.00, 'anacristina', '123'); 