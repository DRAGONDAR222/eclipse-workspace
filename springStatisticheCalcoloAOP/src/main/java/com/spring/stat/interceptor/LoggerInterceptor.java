package com.spring.stat.interceptor;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;


@Component
@Aspect
public class LoggerInterceptor {
		
	@Around("execution (* com.spring.stat.service.OperazioniService.*(..)) || execution (* com.spring.stat.service.ReportService.*(..)) ")
	public void filtro(ProceedingJoinPoint jp) {
		 System.out.println("Metodo chiamato: " + jp.getSignature());
	}

}
