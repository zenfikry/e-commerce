create table if not exists category
(
    id integer not null primary key,
    name varchar(255),
    description varchar(255)
);

create table if not exists product
(
    id integer not null primary key,
    name varchar(255),
    description varchar(255),
    quantity double precision not null,
    price numeric(38, 2),
    category_id integer
        constraint fk_product_category references category
);

create sequence if not exists category_seq as integer start with 1 increment by 1 no cycle cache 1;
create sequence if not exists product_seq as integer start with 1 increment by 1 no cycle cache 1;