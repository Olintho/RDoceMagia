INSERT INTO permissao (id, nome) VALUES (0, 'ROLE_CADASTRAR_CIDADE');
INSERT INTO permissao (id, nome) VALUES (0, 'ROLE_CADASTRAR_USUARIO');

INSERT INTO grupo_permissao (id_grupo, id_permissao) VALUES (1, 
  (SELECT  id from permissao WHERE nome = 'ROLE_CADASTRAR_CIDADE'));
INSERT INTO grupo_permissao (id_grupo, id_permissao) VALUES (1, 
  (SELECT  id from permissao WHERE nome = 'ROLE_CADASTRAR_USUARIO'));


INSERT INTO usuario_grupo(id_usuario, id_grupo) VALUES (
	(SELECT id FROM usuario WHERE email = 'admin@rdm.com.br'), 1);



