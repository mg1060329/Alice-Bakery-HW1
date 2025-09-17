package com.homework.Bakery;

import com.homework.Bakery.baker.CakeBaker;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BakeryApplication implements CommandLineRunner {

	private final CakeBaker cakeBaker;

    public BakeryApplication(CakeBaker cakeBaker) {
        this.cakeBaker = cakeBaker;
    }

    public static void main(String[] args) {

		SpringApplication.run(BakeryApplication.class, args);
	}

	public void run(String... args){
		cakeBaker.bakeCake();
	}

}
