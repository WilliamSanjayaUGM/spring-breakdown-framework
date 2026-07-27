package com.learn.breakdown_spring.transaction_pkg;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class MyTransactionAspect {
	
	@Around("@annotation(MyTransactional)")
	public Object handleTransaction(ProceedingJoinPoint joinPoint) throws Throwable {
		String methodName = joinPoint.getSignature().getName();
		try {
			// 1. BEFORE: Start Transaction
            System.out.println("[TX START] Open Transaction for: " + methodName);
            
            //2. Execute run real method
            Object result = joinPoint.proceed();
            
            // 3. AFTER SUCCESS: Commit
            System.out.println("[TX COMMIT] Successfully save change for: " + methodName);
            return result;
		}catch(Exception e) {
			// 4. AFTER FAILURE: Rollback
            System.out.println("[TX ROLLBACK] error at " + methodName + ": " + e.getMessage());
            System.out.println("[TX ROLLBACK] rollback changes.");
            throw e; // Lempar kembali agar flow aplikasi tetap benar
		}
	}
}
