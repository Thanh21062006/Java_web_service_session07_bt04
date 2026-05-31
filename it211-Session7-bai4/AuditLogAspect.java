package com.bank.digital.transaction.bai4;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AuditLogAspect {

    @AfterThrowing(
            pointcut =
                    "execution(* com.elearning.service..*(..))",
            throwing = "ex"
    )
    public void logServiceException(
            JoinPoint joinPoint,
            Exception ex
    ) {

        String methodName =
                joinPoint.getSignature().getName();

        System.out.println("===== ERROR LOG =====");

        System.out.println(
                "Method lỗi: " + methodName
        );

        System.out.println(
                "Exception: " + ex.getClass().getSimpleName()
        );

        System.out.println(
                "Message: " + ex.getMessage()
        );

        System.out.println("=====================");
    }
}
