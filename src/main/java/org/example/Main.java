package org.example;

import org.example.config.ProjectConfiguration;
import org.example.model.Comment;
import org.example.services.CommentService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {

        var context = new AnnotationConfigApplicationContext(ProjectConfiguration.class);

        Comment comment = new Comment();
        comment.setAuthor("Jason Momoa");
        comment.setText("Full House");

        var service = context.getBean(CommentService.class);
        service.publishComment(comment);
    }
}