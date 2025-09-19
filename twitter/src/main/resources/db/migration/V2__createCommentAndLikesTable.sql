create table comment (
    Cid int primary key auto_increment,
    content varchar(280) not null,
    Aid int,
    Tid int,
    parentCommentId int,
    created_at timestamp default current_timestamp,
    foreign key (parentCommentId) references comment(Cid) on delete set null on update cascade,
    foreign key (Aid) references account(Aid) on delete cascade on update cascade,
    foreign key (Tid) references tweet(Tid) on delete cascade on update cascade

);

create table tweet_likes (
    Lid int primary key auto_increment,
    Aid int,
    Tid int,
    unique (Aid, Tid),
    foreign key (Aid) references account(Aid) on delete cascade on update cascade,
    foreign key (Tid) references tweet(Tid) on delete cascade on update cascade
);

create table comment_likes (
    Lid int primary key auto_increment,
    Aid int,
    Cid int,
    unique (Aid, Cid),
    foreign key (Aid) references account(Aid) on delete cascade on update cascade,
    foreign key (Cid) references comment(Cid) on delete cascade on update cascade
);