CREATE TABLE categoria (
  id BIGINT(20) NOT NULL AUTO_INCREMENT,
  descricao VARCHAR(45) NOT NULL,
  PRIMARY KEY (id)
  ) ENGINE=InnoDB DEFAULT CHARSET=utf8;

  INSERT INTO `rdocemagiaold`.`categoria` (`id`,`descricao`) VALUES (0, "Bolos");
  INSERT INTO `rdocemagiaold`.`categoria` (`id`,`descricao`) VALUES (0, "Doces");
  INSERT INTO `rdocemagiaold`.`categoria` (`id`,`descricao`) VALUES (0, "Decoração");
  INSERT INTO `rdocemagiaold`.`categoria` (`id`,`descricao`) VALUES (0, "Locação");
  