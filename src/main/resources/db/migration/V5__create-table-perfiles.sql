CREATE TABLE perfiles (
    id BIGINT NOT NULL AUTO_INCREMENT,
    perfil varchar(100) NOT NULL,

    PRIMARY KEY (id),
    --CONSTRAINT fk_curso_topico_id FOREIGN KEY (topico_id) REFERENCES topicos(id),

)