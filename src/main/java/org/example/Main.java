package org.example;

import org.example.config.ProjectConfiguration;
import org.example.model.Comment;
import org.example.services.CommentService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.logging.Logger;

public class Main {

    private static Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {

        var context = new AnnotationConfigApplicationContext(ProjectConfiguration.class);

        Comment comment = new Comment();
        comment.setAuthor("Jason Momoa");
        comment.setText("Full House");

        var service = context.getBean(CommentService.class);
        //service.publishComment(comment);

        String value = service.publishComment(comment); //pentru a afisa mesajul din CommentService la final, pe langa acel return care vine automat din apelarea metodei
        logger.info(value);

    }
}