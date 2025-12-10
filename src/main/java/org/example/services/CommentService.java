package org.example.services;

import org.example.model.Comment;
import org.springframework.stereotype.Service;
import java.util.logging.Logger;


@Service
public class CommentService {

    private Logger logger = Logger.getLogger(CommentService.class.getName());

    public String publishComment(Comment comment){
        logger.info("This comment has been published: " + comment.getText());
        return "SUCCESS";                               //adaugam return clause si facem metoda sa returneze un string "public String publishComment(..){}"
    }

}
