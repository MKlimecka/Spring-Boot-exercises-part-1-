create table products
(
    id          bigint         not null
        primary key,
    name        VARCHAR(255)   not null,
    price       decimal(10, 2) null,
    category_id tinyint        not null,
    constraint products___fk
        foreign key (category_id) references categories (id)
            on delete restrict
);
