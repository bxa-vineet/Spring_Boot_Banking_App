package com.example.banking.aspect;

import com.example.banking.service.BankService;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    // 1️⃣ execution()
    @Before("execution(* com.example.banking.service.*.*(..))")
    public void logExecution(JoinPoint joinPoint) {
        System.out.println("Executing service method: " + joinPoint.getSignature().getName());
    }

    // 2️⃣ within()
    @Before("within(com.example.banking.service..*)")
    public void logWithin() {
        System.out.println("Method inside service package invoked");
    }

    // 3️⃣ @within()
    @Before("@within(org.springframework.stereotype.Service)")
    public void logWithinService() {
        System.out.println("Class annotated with @Service executed");
    }`

    // 4️⃣ target()
    @Before("target(com.example.banking.service.BankService)")
    public void logTarget() {
        System.out.println("Target object is BankService");
    }

    // 5️⃣ @annotation()
    @Before("@annotation(com.example.banking.annotation.TrackExecution)")
    public void logTrackedMethod() {
        System.out.println("Tracked method executed");
    }
}