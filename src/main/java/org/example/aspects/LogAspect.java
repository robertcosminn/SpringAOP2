package org.example.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.example.services.CommentService;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.logging.Logger;

@Aspect
@Component
public class LogAspect {

    private Logger logger = Logger.getLogger(LogAspect.class.getName());

    @Around("execution(* org.example.services.*.*(..))")
    public Object log(ProceedingJoinPoint joinPoint) throws Throwable{

        String methodName = joinPoint.getSignature().getName();
        Object[] arguments = joinPoint.getArgs();

        logger.info("Method is: " + methodName + " and the parameters of the method are: " + Arrays.asList(arguments));

        Object returnedByMethod = joinPoint.proceed();          //proceed() trebuie sa returneze un obiect, de aceea schimbam si semnatura metodei

        logger.info("Method executed and returned " + returnedByMethod);

        return returnedByMethod;

    }

}
