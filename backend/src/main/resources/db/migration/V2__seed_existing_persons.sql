-- Migration V2: registros pré-existentes fornecidos no enunciado do case
--
-- Fonte: massa_dados.txt (arquivo em anexo)
-- Esses registros representam pessoas já cadastradas em um sistema legado.
-- Como o sistema legado não capturava endereço, os campos de localização
-- foram preenchidos com 'Nao informado' para respeitar o NOT NULL da tabela.
--
-- IMPORTANTE para o algoritmo de login:
--   O LoginGeneratorService consulta a tabela antes de salvar cada novo login.
--   Ao existir esses registros, novos cadastros com nomes similares
--   (ex: outra "Maria Silva") vão automaticamente para a próxima variação.

INSERT INTO persons (id, full_name, cpf, email, birth_date, zip_code, street, number, neighborhood, city, state, login, created_at)
VALUES
    (gen_random_uuid(), 'Maria Silva Santos',   '123.456.789-01', 'maria.silva.santos1@exemplo.com',    '1998-03-14', '00000-000', 'Nao informado', 'S/N', 'Nao informado', 'Nao informado', 'XX', 'mariasi', NOW()),
    (gen_random_uuid(), 'Maria Simoes Andrade',  '123.456.789-02', 'maria.simoes.andrade@exemplo.com',   '1999-07-22', '00000-000', 'Nao informado', 'S/N', 'Nao informado', 'Nao informado', 'XX', 'mariasa', NOW()),
    (gen_random_uuid(), 'Maria Silva Soares',    '123.456.789-03', 'maria.silva.soares@exemplo.com',     '2000-01-10', '00000-000', 'Nao informado', 'S/N', 'Nao informado', 'Nao informado', 'XX', 'mariass', NOW()),
    (gen_random_uuid(), 'Maria Siqueira Lima',   '123.456.789-04', 'maria.siqueira.lima@exemplo.com',    '1997-11-05', '00000-000', 'Nao informado', 'S/N', 'Nao informado', 'Nao informado', 'XX', 'mariasl', NOW()),
    (gen_random_uuid(), 'Joao Pedro Alves',      '123.456.789-05', 'joao.pedro.alves@exemplo.com',       '1998-05-09', '00000-000', 'Nao informado', 'S/N', 'Nao informado', 'Nao informado', 'XX', 'joaoped', NOW()),
    (gen_random_uuid(), 'Joao Pedrosa Lima',     '123.456.789-06', 'joao.pedrosa.lima@exemplo.com',      '2001-09-18', '00000-000', 'Nao informado', 'S/N', 'Nao informado', 'Nao informado', 'XX', 'joaopel', NOW()),
    (gen_random_uuid(), 'Joao Pedro Antunes',    '123.456.789-07', 'joao.pedro.antunes@exemplo.com',     '1996-12-01', '00000-000', 'Nao informado', 'S/N', 'Nao informado', 'Nao informado', 'XX', 'joaoant', NOW()),
    (gen_random_uuid(), 'Joao Pedreira Costa',   '123.456.789-08', 'joao.pedreira.costa@exemplo.com',    '1999-04-27', '00000-000', 'Nao informado', 'S/N', 'Nao informado', 'Nao informado', 'XX', 'joaocos', NOW()),
    (gen_random_uuid(), 'Ana Clara Souza',       '123.456.789-09', 'ana.clara.souza@exemplo.com',        '2000-08-13', '00000-000', 'Nao informado', 'S/N', 'Nao informado', 'Nao informado', 'XX', 'anaclar', NOW()),
    (gen_random_uuid(), 'Ana Claudia Rocha',     '123.456.789-10', 'ana.claudia.rocha@exemplo.com',      '1998-02-16', '00000-000', 'Nao informado', 'S/N', 'Nao informado', 'Nao informado', 'XX', 'anaclau', NOW()),
    (gen_random_uuid(), 'Ana Clara Lima',        '123.456.789-11', 'ana.clara.lima@exemplo.com',         '1997-06-30', '00000-000', 'Nao informado', 'S/N', 'Nao informado', 'Nao informado', 'XX', 'anaclal', NOW()),
    (gen_random_uuid(), 'Ana Clarice Melo',      '123.456.789-12', 'ana.clarice.melo@exemplo.com',       '2002-10-02', '00000-000', 'Nao informado', 'S/N', 'Nao informado', 'Nao informado', 'XX', 'anaclam', NOW()),
    (gen_random_uuid(), 'Carlos Eduardo Lima',   '123.456.789-13', 'carlos.eduardo.lima@exemplo.com',    '1995-03-11', '00000-000', 'Nao informado', 'S/N', 'Nao informado', 'Nao informado', 'XX', 'carlose', NOW()),
    (gen_random_uuid(), 'Carlos Emanuel Rosa',   '123.456.789-14', 'carlos.emanuel.rosa@exemplo.com',    '1996-07-20', '00000-000', 'Nao informado', 'S/N', 'Nao informado', 'Nao informado', 'XX', 'carlosr', NOW()),
    (gen_random_uuid(), 'Carlos Ernesto Dias',   '123.456.789-15', 'carlos.ernesto.dias@exemplo.com',    '1994-12-29', '00000-000', 'Nao informado', 'S/N', 'Nao informado', 'Nao informado', 'XX', 'carlosd', NOW()),
    (gen_random_uuid(), 'Carlos Esteves Prado',  '123.456.789-16', 'carlos.esteves.prado@exemplo.com',   '2001-01-06', '00000-000', 'Nao informado', 'S/N', 'Nao informado', 'Nao informado', 'XX', 'carlosp', NOW()),
    (gen_random_uuid(), 'Paula Fernanda Reis',   '123.456.789-17', 'paula.fernanda.reis@exemplo.com',    '1998-09-09', '00000-000', 'Nao informado', 'S/N', 'Nao informado', 'Nao informado', 'XX', 'paulafe', NOW()),
    (gen_random_uuid(), 'Paula Ferreira Nunes',  '123.456.789-18', 'paula.ferreira.nunes@exemplo.com',   '1999-11-23', '00000-000', 'Nao informado', 'S/N', 'Nao informado', 'Nao informado', 'XX', 'paulafn', NOW()),
    (gen_random_uuid(), 'Paula Fernanda Lima',   '123.456.789-19', 'paula.fernanda.lima@exemplo.com',    '1997-04-04', '00000-000', 'Nao informado', 'S/N', 'Nao informado', 'Nao informado', 'XX', 'paulafl', NOW()),
    (gen_random_uuid(), 'Lucas Henrique Prado',  '123.456.789-20', 'lucas.henrique.prado@exemplo.com',   '2000-05-17', '00000-000', 'Nao informado', 'S/N', 'Nao informado', 'Nao informado', 'XX', 'lucashe', NOW());
