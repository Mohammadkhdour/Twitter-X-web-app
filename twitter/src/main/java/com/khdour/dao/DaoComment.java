package com.khdour.dao;

import java.util.List;

import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;

import com.khdour.models.Comment;

@RegisterBeanMapper(Comment.class)
public interface DaoComment {

    @SqlUpdate("INSERT INTO Comment (Aid, Tid, parentCommentId, content, created_at) VALUES (:aid, :tid, :parentCid, :content, :created_at)")
    @GetGeneratedKeys("Cid")
    public int createComment(@BindBean Comment comment);

    @SqlUpdate("INSERT INTO Comment (Aid, Tid, content) VALUES (:Aid, :Tid, :content)")
    public int createComment(@Bind("Aid") int Aid,@Bind("Tid") int Tid,@Bind("content") String content);

    @SqlUpdate("DELETE FROM Comment WHERE Cid = :Cid")
    public void deleteComment(@Bind("Cid") int Cid);

    @SqlQuery("SELECT * FROM Comment WHERE Tid = :Tid order by created_at desc")
    public List<Comment> getCommentsByTweetId(@Bind("Tid") int Tid);

    @SqlQuery("SELECT COUNT(*) FROM Comment WHERE Tid = :Tid")
    public int commentCount(@Bind("Tid") int Tid);

}
