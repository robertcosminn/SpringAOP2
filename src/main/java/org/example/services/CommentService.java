package org.example.services;

import org.apache.commons.logging.Log;
import org.example.model.Comment;
import org.springframework.stereotype.Service;
import java.util.logging.Logger;


@Service
public class CommentService {

    private Logger logger = Logger.getLogger(CommentService.class.getName());

    public void publishComment(Comment comment){
        logger.info("This comment has been published: " + comment.getText());
    }

}
