create table account (
    Aid int primary key auto_increment,
    username varchar(255) not null unique,
    email varchar(255) not null unique,
    password varchar(255) not null,
    created_at timestamp default current_timestamp
);

create table tweet (
    Tid int primary key auto_increment,
    content varchar(280) not null,
    Aid int,
    created_at timestamp default current_timestamp,
    foreign key (Aid) references account(Aid)
);

insert into account (Aid, username, email, password) values (1, 'testuser', 'testuser@example.com', 'password123');