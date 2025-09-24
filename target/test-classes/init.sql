-- auto-generated definition
create table example
(
    id      bigint                              not null comment '主键id',
    id2     bigint                              not null comment '主键id',
    created timestamp default CURRENT_TIMESTAMP not null comment '创建时间',
    updated timestamp default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '更新时间',
    primary key (id, id2)
)
    comment 'example' charset = utf8mb4;

