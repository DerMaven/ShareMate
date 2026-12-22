drop table if exists users cascade;
drop table if exists items cascade;

create table if not exists users(
    id integer primary key not null,
    name varchar(100) not null,
    email varchar(150) unique not null
);

create table if not exists items(
    id integer primary key not null,
    name varchar(150) not null,
    description varchar(300),
    available boolean not null,
    owner_id integer references users(id)
);