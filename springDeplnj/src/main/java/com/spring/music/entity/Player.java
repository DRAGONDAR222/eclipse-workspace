package com.spring.music.entity;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Player {

	@Autowired
	Instrument instrument;
	
	public void playInstrument() {
		this.instrument.play();
	}
	
}


