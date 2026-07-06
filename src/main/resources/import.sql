-- =============================================================================
-- CARGA DE USUÁRIOS (SISTEMA DE RESERVAS)
-- =============================================================================

-- ADMINISTRATIVOS (As senhas reais serão injetadas pelo Java na inicialização)
INSERT INTO usuarios (matricula, nome, email, senha, perfil, setor, tem_acesso_admin) VALUES ('10001', 'Maria Oliveira', 'mariaoliveira@ifg.edu.br', 'RESTRITO', 'ADMINISTRATIVO', 'Coordenação de TI', true);
INSERT INTO usuarios (matricula, nome, email, senha, perfil, setor, tem_acesso_admin) VALUES ('10002', 'Ricardo Santos', 'ricardosantos@ifg.edu.br', 'RESTRITO', 'ADMINISTRATIVO', 'Diretoria Geral', false);
INSERT INTO usuarios (matricula, nome, email, senha, perfil, setor, tem_acesso_admin) VALUES ('10003', 'Ana Costa', 'anacosta@ifg.edu.br', 'RESTRITO', 'ADMINISTRATIVO', 'Apoio Acadêmico', false);
INSERT INTO usuarios (matricula, nome, email, senha, perfil, setor, tem_acesso_admin) VALUES ('10004', 'Lucas Ferreira', 'lucasferreira@ifg.edu.br', 'RESTRITO', 'ADMINISTRATIVO', 'Coordenação Acadêmica', false);

-- PROFESSORES
INSERT INTO usuarios (matricula, nome, email, senha, perfil, setor, tem_acesso_admin) VALUES ('20001', 'Newton Rocha', 'newtonrocha@ifg.edu.br', 'RESTRITO', 'PROFESSOR', 'Sistemas de Informação', false);
INSERT INTO usuarios (matricula, nome, email, senha, perfil, setor, tem_acesso_admin) VALUES ('20002', 'Carla Mendes', 'carlamendes@ifg.edu.br', 'RESTRITO', 'PROFESSOR', 'Eletrotécnica', false);
INSERT INTO usuarios (matricula, nome, email, senha, perfil, setor, tem_acesso_admin) VALUES ('20003', 'Juliano Ferreira', 'julianoferreira@ifg.edu.br', 'RESTRITO', 'PROFESSOR', 'Linguagens', false);
INSERT INTO usuarios (matricula, nome, email, senha, perfil, setor, tem_acesso_admin) VALUES ('20004', 'Patrícia Souza', 'patriciasouza@ifg.edu.br', 'RESTRITO', 'PROFESSOR', 'Matemática', false);
INSERT INTO usuarios (matricula, nome, email, senha, perfil, setor, tem_acesso_admin) VALUES ('20005', 'Fernando Lima', 'fernandolima@ifg.edu.br', 'RESTRITO', 'PROFESSOR', 'Sistemas de Informação', false);

-- ALUNOS
INSERT INTO usuarios (matricula, nome, email, senha, perfil, setor, tem_acesso_admin) VALUES ('2023101001', 'João Silva', 'joaosilva@ifg.edu.br', 'RESTRITO', 'ALUNO', 'Sistemas de Informação', false);
INSERT INTO usuarios (matricula, nome, email, senha, perfil, setor, tem_acesso_admin) VALUES ('2023101002', 'Beatriz Lima', 'beatrizlima@ifg.edu.br', 'RESTRITO', 'ALUNO', 'Sistemas de Informação', false);
INSERT INTO usuarios (matricula, nome, email, senha, perfil, setor, tem_acesso_admin) VALUES ('2023101003', 'Carlos Ferreira', 'carlosferreira@ifg.edu.br', 'RESTRITO', 'ALUNO', 'Eletrotécnica', false);
INSERT INTO usuarios (matricula, nome, email, senha, perfil, setor, tem_acesso_admin) VALUES ('2023101004', 'Daniela Marques', 'danielamarques@ifg.edu.br', 'RESTRITO', 'ALUNO', 'Química', false);
INSERT INTO usuarios (matricula, nome, email, senha, perfil, setor, tem_acesso_admin) VALUES ('2023101005', 'Eduardo Santos', 'eduardosantos@ifg.edu.br', 'RESTRITO', 'ALUNO', 'Sistemas de Informação', false);
INSERT INTO usuarios (matricula, nome, email, senha, perfil, setor, tem_acesso_admin) VALUES ('2024101006', 'Fernanda Costa', 'fernandocosta@ifg.edu.br', 'RESTRITO', 'ALUNO', 'Sistemas de Informação', false);


-- SALAS
INSERT INTO salas (nome, capacidade, andar, destinadoa) VALUES ('A01 - Auditório Central', 120, 'Térreo', 'AMBOS');
INSERT INTO salas (nome, capacidade, andar, destinadoa) VALUES ('LI01 - Laboratório de Informática', 40, '1º Andar', 'PROFESSOR');
INSERT INTO salas (nome, capacidade, andar, destinadoa) VALUES ('SE01 - Sala de Estudos', 10, '2º Andar', 'ALUNO');