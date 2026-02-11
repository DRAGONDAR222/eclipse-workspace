package com.spring.music.entity;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class Drums implements Instrument {


	@Override
	public void play() {
		System.out.println("I'm playing drums");
	}

}
