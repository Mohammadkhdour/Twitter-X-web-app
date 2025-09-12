create table account (
    Aid int primary key auto_increment,
    username varchar(255) not null unique,
    email varchar(255) not null unique,
    password varchar(255) not null,
    created_at timestamp default current_timestamp
);

insert into account (Aid, username, email, password) values (0, 'testuser', 'testuser@example.com', 'password123');