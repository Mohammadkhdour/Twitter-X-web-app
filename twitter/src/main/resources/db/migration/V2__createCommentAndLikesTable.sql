create table comment (
    Cid int primary key auto_increment,
    content varchar(280) not null,
    Aid int,
    Tid int,
    parentCommentId int,
    created_at timestamp default current_timestamp,
    foreign key (parentCommentId) references comment(Cid),
    foreign key (Aid) references account(Aid),
    foreign key (Tid) references tweet(Tid)

);

create table tweet_likes (
    Lid int primary key auto_increment,
    Aid int,
    Tid int,
    foreign key (Aid) references account(Aid),
    foreign key (Tid) references tweet(Tid)
);

create table comment_likes (
    Lid int primary key auto_increment,
    Aid int,
    Cid int,
    foreign key (Aid) references account(Aid),
    foreign key (Cid) references comment(Cid)
);