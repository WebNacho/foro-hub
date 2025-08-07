create table topicos(
    id bigint not null auto_increment,
    titulo varchar(150) not null,
    mensaje TEXT not null,
    fechaCreacion datetime not null,
    estado varchar(20) not null,
    usuario_id bigint not null,
    curso_id bigint not null,

    primary key(id),
    constraint fk_topicos_usuario_id foreign key(usuario_id) references usuarios(id),
    constraint fk_topicos_curso_id foreign key(curso_id) references cursos(id)
);
