package com.khdour.services;

import java.util.List;

import com.google.inject.Inject;
import com.khdour.dao.DaoComment;
import com.khdour.models.Comment;

public class CommentService {
    private final DaoComment daoComment;

    @Inject
    public CommentService(DaoComment daoComment) {
        this.daoComment = daoComment;
    }

    public void createComment(Comment comment) {
        int generatedId = daoComment.createComment(comment);
        comment.setCid(generatedId);
    }

    public void createComment(int Aid, int Tid, String content) {
        int generatedId = daoComment.createComment(Aid, Tid, content);
        Comment comment = new Comment();
        comment.setCid(generatedId);
        comment.setAid(Aid);
        comment.setTid(Tid);
        comment.setContent(content);
    }
    public List<Comment> getCommentsByTweetId(int Tid) {
        return daoComment.getCommentsByTweetId(Tid);

    }

    public void deleteComment(int Cid) {
        daoComment.deleteComment(Cid);
    }

    public int commentCount(int Tid) {
        return daoComment.commentCount(Tid);
    }

}

