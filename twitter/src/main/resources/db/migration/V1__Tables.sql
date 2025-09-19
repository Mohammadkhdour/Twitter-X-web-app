create table account (
    Aid int primary key auto_increment,
    username varchar(255) not null unique,
    email varchar(255) not null unique,
    password varbinary(255) not null,
    created_at timestamp default current_timestamp
);

create table tweet (
    Tid int primary key auto_increment,
    content varchar(280) not null,
    Aid int,
    created_at timestamp default current_timestamp,
    foreign key (Aid) references account(Aid) on delete cascade on update cascade,
    reTweetId int,
    foreign key (reTweetId) references tweet(Tid) on delete set null on update cascade
);

create table tweet_media (
    Mid int primary key auto_increment,
    media_type enum('image', 'video', 'audio', 'file') not null,
    media_url varchar(255) not null,
    Tid int,
    foreign key (Tid) references tweet(Tid) on delete cascade on update cascade
);

create table tweetMedia (
    Mid int primary key auto_increment,
    Tid int,
    name varchar(255),
    media LongBlob,
    foreign key(Tid) references tweet(Tid)
);

