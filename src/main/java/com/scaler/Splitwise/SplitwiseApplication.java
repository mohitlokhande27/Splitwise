package com.scaler.Splitwise;

import com.scaler.Splitwise.commands.CommandExecutor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class SplitwiseApplication implements CommandLineRunner {

    @Autowired
    CommandExecutor commandExecutor;
    private Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
		SpringApplication.run(SplitwiseApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        String input = scanner.nextLine();
        commandExecutor.execute(input);
    }
}
