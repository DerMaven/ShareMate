create table users(
    id integer primary key not null,
    name varchar(100) not null,
    email varchar(150) unique not null
);