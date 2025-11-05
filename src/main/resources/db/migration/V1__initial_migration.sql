create table users
(
    id       bigint       not null
        primary key,
    name     varchar(255) not null,
    email    varchar(255) null,
    password varchar(255) null
);

create table addresses
(
    id      bigint       not null
        primary key,
    street  varchar(255) not null,
    zip     varchar(255) not null,
    city    varchar(255) not null,
    user_id bigint       not null,
    constraint addresses_fk
        foreign key (user_id) references users (id)
);

create index addresses_fk_idx
    on addresses (user_id);

