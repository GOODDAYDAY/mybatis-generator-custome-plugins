-- auto-generated definition
create table example_double_pk
(
    id      bigint                              not null comment 'id',
    id2     bigint                              not null comment 'id2',
    created timestamp default CURRENT_TIMESTAMP not null comment 'create time',
    updated timestamp default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment 'update time',
    primary key (id, id2)
) comment 'example_double_pk' charset = utf8mb4;

-- auto-generated definition
create table example_single_pk
(
    id      bigint                              not null comment 'id',
    created timestamp default CURRENT_TIMESTAMP not null comment 'create time',
    updated timestamp default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment 'update time',
    primary key (id)
) comment 'example_single_pk' charset = utf8mb4;

