package com.spring.stat.interceptor;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.spring.stat.dao.CalcolatriceDAO;

@Component
@Aspect
public class OperazioniInterceptor {
	
	@Autowired
	private CalcolatriceDAO dao;
	
	@Around("execution (* com.spring.stat.service.OperazioniService.*(..))")
	public void filtro(ProceedingJoinPoint jp) {
		dao.incrementa(jp.getSignature().getName());
	}

}
