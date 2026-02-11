package com.spring.aop.entity;

import java.util.Random;

import org.springframework.stereotype.Component;

@Component
public class Artista {

	String nome;

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public void perform() {
		boolean b = new Random().nextBoolean();
		System.out.println(b);
		if(b)
		System.out.println(nome + "sta eseguendo la performance");
		else
			throw new RuntimeException();
	}
}
