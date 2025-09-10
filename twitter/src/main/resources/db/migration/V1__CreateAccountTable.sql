create table account (
    id serial primary key,
    username varchar(255) not null unique,
    email varchar(255) not null unique,
    password varchar(255) not null,
    created_at timestamp default current_timestamp
);

insert into account (username, email, password) values ('testuser', 'testuser@example.com', 'password123');