INSERT INTO tb_workshop (id, nome, data_realizacao, descricao) VALUES (1, 'Workshop 1', TIMESTAMP '2026-01-29 16:00:00', 'Tema: boas práticas');
INSERT INTO tb_colaborador (id, nome) VALUES (1, 'Ana');
INSERT INTO tb_colaborador (id, nome) VALUES (2, 'Bruno');
INSERT INTO tb_ata (id, workshop_id) VALUES (1, 1);
INSERT INTO tb_ata_colaborador (ata_id, colaborador_id) VALUES (1, 1);
INSERT INTO tb_ata_colaborador (ata_id, colaborador_id) VALUES (1, 2);
