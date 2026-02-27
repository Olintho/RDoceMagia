CREATE TABLE estado (
    id BIGINT(20) NOT NULL AUTO_INCREMENT,
    nome VARCHAR(50) NOT NULL,
    sigla VARCHAR(2) NOT NULL,
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

CREATE TABLE cidade (
    id BIGINT(20) PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(50) NOT NULL,
    id_estado BIGINT(20) NOT NULL,
    FOREIGN KEY (id_estado) REFERENCES estado(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

INSERT INTO estado (id, nome, sigla) VALUES (0,'Acre', 'AC');
INSERT INTO estado (id, nome, sigla) VALUES (0,'Alagoas', 'AL');
INSERT INTO estado (id, nome, sigla) VALUES (0,'Amapá', 'AP');
INSERT INTO estado (id, nome, sigla) VALUES (0,'Amazonas', 'AM');
INSERT INTO estado (id, nome, sigla) VALUES (0,'Bahia', 'BA');
INSERT INTO estado (id, nome, sigla) VALUES (0,'Ceará', 'CE');
INSERT INTO estado (id, nome, sigla) VALUES (0,'Distrito Federal', 'DF');
INSERT INTO estado (id, nome, sigla) VALUES (0,'Espírito Santo', 'ES');
INSERT INTO estado (id, nome, sigla) VALUES (0,'Goiás', 'GO');
INSERT INTO estado (id, nome, sigla) VALUES (0,'Maranhão', 'MA');
INSERT INTO estado (id, nome, sigla) VALUES (0,'Mato Grosso', 'MT');
INSERT INTO estado (id, nome, sigla) VALUES (0,'Mato Grosso do Sul', 'MS');
INSERT INTO estado (id, nome, sigla) VALUES (0,'Minas Gerais', 'MG');
INSERT INTO estado (id, nome, sigla) VALUES (0,'Pará', 'PA');
INSERT INTO estado (id, nome, sigla) VALUES (0,'Paraiba', 'PB');
INSERT INTO estado (id, nome, sigla) VALUES (0,'Paraná', 'PR');
INSERT INTO estado (id, nome, sigla) VALUES (0,'Pernambuco', 'PE');
INSERT INTO estado (id, nome, sigla) VALUES (0,'Piauí', 'PI');
INSERT INTO estado (id, nome, sigla) VALUES (0,'Rio de Janeiro', 'RJ');
INSERT INTO estado (id, nome, sigla) VALUES (0,'Rio Grande do Norte', 'RN');
INSERT INTO estado (id, nome, sigla) VALUES (0,'Rio Grande do Sul', 'RS');
INSERT INTO estado (id, nome, sigla) VALUES (0,'Rondônia', 'RO');
INSERT INTO estado (id, nome, sigla) VALUES (0,'Roraima', 'RR');
INSERT INTO estado (id, nome, sigla) VALUES (0,'Santa Catarina', 'SC');
INSERT INTO estado (id, nome, sigla) VALUES (0,'São Paulo', 'SP');
INSERT INTO estado (id, nome, sigla) VALUES (0,'Sergipe', 'SE');
INSERT INTO estado (id, nome, sigla) VALUES (0,'Tocantins', 'TO');

INSERT INTO cidade (nome, id_estado) VALUES ('Rio Branco', (select id from estado where sigla = 'AC'));
INSERT INTO cidade (nome, id_estado) VALUES ('Cruzeiro do Sul', (select id from estado where sigla = 'AC'));
INSERT INTO cidade (nome, id_estado) VALUES ('Salvador', (select id from estado where sigla = 'BA'));
INSERT INTO cidade (nome, id_estado) VALUES ('Porto Seguro', (select id from estado where sigla = 'BA'));
INSERT INTO cidade (nome, id_estado) VALUES ('Santana', (select id from estado where sigla = 'BA'));
INSERT INTO cidade (nome, id_estado) VALUES ('Goiânia', (select id from estado where sigla = 'GO'));
INSERT INTO cidade (nome, id_estado) VALUES ('Itumbiara', (select id from estado where sigla = 'GO'));
INSERT INTO cidade (nome, id_estado) VALUES ('Novo Brasil', (select id from estado where sigla = 'GO'));
INSERT INTO cidade (nome, id_estado) VALUES ('Belo Horizonte', (select id from estado where sigla = 'MG'));
INSERT INTO cidade (nome, id_estado) VALUES ('Uberlândia', (select id from estado where sigla = 'MG'));
INSERT INTO cidade (nome, id_estado) VALUES ('Montes Claros', (select id from estado where sigla = 'MG'));
INSERT INTO cidade (nome, id_estado) VALUES ('Florianópolis', (select id from estado where sigla = 'SC'));
INSERT INTO cidade (nome, id_estado) VALUES ('Criciúma', (select id from estado where sigla = 'SC'));
INSERT INTO cidade (nome, id_estado) VALUES ('Camboriú', (select id from estado where sigla = 'SC'));
INSERT INTO cidade (nome, id_estado) VALUES ('Lages', (select id from estado where sigla = 'SC'));
INSERT INTO cidade (nome, id_estado) VALUES ('São Paulo', (select id from estado where sigla = 'SP'));
INSERT INTO cidade (nome, id_estado) VALUES ('Ribeirão Preto', (select id from estado where sigla = 'SP'));
INSERT INTO cidade (nome, id_estado) VALUES ('Campinas', (select id from estado where sigla = 'SP'));
INSERT INTO cidade (nome, id_estado) VALUES ('Santos', (select id from estado where sigla = 'SP'));
