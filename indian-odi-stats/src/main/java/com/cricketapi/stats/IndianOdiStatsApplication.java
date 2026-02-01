package com.cricketapi.stats;

import java.io.InputStream;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class IndianOdiStatsApplication {

	public static void main(String[] args) {
		SpringApplication.run(IndianOdiStatsApplication.class, args);
	}
	
//	@Bean
//	CommandLineRunner runner(CricketPlayerService service) {
//	    return args -> {
//	        System.out.println("Starting CSV Load...");
//	        InputStream is = getClass().getResourceAsStream("/AllOdiPlayers.csv");
//	        
//	        if (is == null) {
//	            System.out.println("❌ ERROR: CSV File not found in src/main/resources!");
//	        } else {
//	            try {
//	                service.savePlayersFromCsv(is);
//	                System.out.println("✅ CSV Load Completed!");
//	            } catch (Exception e) {
//	                System.out.println("❌ CSV Load Failed: " + e.getMessage());
//	                e.printStackTrace(); // Isse exact line number pata chalega
//	            }
//	        }
//	    };
//	}

}
