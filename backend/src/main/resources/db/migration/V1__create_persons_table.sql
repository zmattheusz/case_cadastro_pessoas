-- Migration V1: criação da tabela principal de pessoas
--
-- O Flyway executa este arquivo UMA única vez quando a aplicação sobe.
-- Se o arquivo já foi executado antes, ele pula.
-- O nome "V1__" é obrigatório: V(versão)__(descrição).sql
-- Flyway guarda um registro de quais migrations já rodaram
-- na tabela interna "flyway_schema_history".

CREATE TABLE persons (

    -- UUID como chave primária.
    -- Usamos UUID ao invés de inteiro (1, 2, 3...) porque:
    --   1. É único globalmente — não colide entre ambientes (dev, prod)
    --   2. Não expõe sequência: o usuário não consegue adivinhar IDs
    --   3. É o padrão em sistemas distribuídos e microserviços
    id          UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    -- Nome completo. NOT NULL = obrigatório.
    -- VARCHAR(150) porque nomes muito longos indicam dado inválido.
    full_name   VARCHAR(150) NOT NULL,

    -- CPF armazenado como string (com máscara: "123.456.789-09").
    -- UNIQUE garante que dois cadastros não usem o mesmo CPF.
    cpf         VARCHAR(14)  NOT NULL UNIQUE,

    -- E-mail. UNIQUE porque cada pessoa deve ter seu próprio e-mail.
    email       VARCHAR(255) NOT NULL UNIQUE,

    -- Data de nascimento. Tipo DATE (só data, sem hora).
    birth_date  DATE         NOT NULL,

    -- CEP no formato "01001-000" (9 chars com hífen).
    zip_code    VARCHAR(9)   NOT NULL,

    -- Campos de endereço preenchidos via ViaCEP.
    -- street, neighborhood, city, state vêm da API.
    -- complement é opcional (o usuário pode ou não preencher).
    street          VARCHAR(255) NOT NULL,
    number          VARCHAR(20)  NOT NULL,
    complement      VARCHAR(100),
    neighborhood    VARCHAR(100) NOT NULL,
    city            VARCHAR(100) NOT NULL,
    state           VARCHAR(2)   NOT NULL,

    -- O login gerado automaticamente.
    -- UNIQUE garante a regra de negócio: nenhum login se repete.
    -- VARCHAR(7) força exatamente o tamanho máximo permitido.
    login       VARCHAR(7)   NOT NULL UNIQUE,

    -- Auditoria básica: quando o registro foi criado.
    -- DEFAULT NOW() preenche automaticamente com o momento do INSERT.
    created_at  TIMESTAMP    NOT NULL DEFAULT NOW()
);

-- Índice no e-mail para acelerar buscas por e-mail.
-- Sem índice, o banco faz um "full table scan" (lê linha por linha).
-- Com índice, a busca é O(log n) — muito mais rápida em tabelas grandes.
CREATE INDEX idx_persons_email ON persons(email);

-- Índice no login para acelerar a checagem de unicidade durante a geração.
-- Toda vez que geramos um candidato de login, consultamos se já existe.
-- Esse índice torna essa consulta instantânea.
CREATE INDEX idx_persons_login ON persons(login);
