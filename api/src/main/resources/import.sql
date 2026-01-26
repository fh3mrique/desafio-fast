INSERT INTO tb_workshop ( nome, data_realizacao, descricao) VALUES ( 'Workshop 1', TIMESTAMP '2026-01-29 16:00:00', 'Tema: boas práticas');
INSERT INTO tb_colaborador ( nome) VALUES ( 'Ana');
INSERT INTO tb_colaborador ( nome) VALUES ( 'Bruno');
INSERT INTO tb_ata (workshop_id) VALUES ( 1);
INSERT INTO tb_ata_colaborador (ata_id, colaborador_id) VALUES (1, 1);
INSERT INTO tb_ata_colaborador (ata_id, colaborador_id) VALUES (1, 2);
