package com.yozo.quickstart;

import com.yozo.quickstart.service.ColourPrinter;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class QuickstartApplication implements CommandLineRunner {

	public static void main(String[] args) {

        SpringApplication.run(QuickstartApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        final ColourPrinter colourPrinter = new ColourPrinter();

        log.info(colourPrinter.Print());
    }
}
