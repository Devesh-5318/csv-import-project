package com.example.csvimport;

import net.datafaker.Faker;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Locale;

@SpringBootApplication
public class CsvimportApplication {

	public static void main(String[] args) {
		SpringApplication.run(CsvimportApplication.class, args);

//        String fileName = "student2.csv";
//
//        // Indian Locale Faker
//        Faker faker = new Faker(new Locale("en-IN"));
//
//        long start = System.currentTimeMillis();
//
//        try (BufferedWriter writer =
//                     new BufferedWriter(
//                             new FileWriter(fileName),
//                             1024 * 1024)) {
//
//            // CSV Header
//            writer.write("id,name,email,address,city");
//            writer.newLine();
//
//            StringBuilder sb = new StringBuilder();
//
//            for (int i = 1_000_001; i <= 2_000_000; i++) {
//
//                // Indian Name
//                String name = faker.name()
//                        .fullName()
//                        .replace(",", "");
//
//                // Email
//                String email = faker.internet()
//                        .emailAddress();
//
//                // Indian Address
//                String address = faker.address()
//                        .streetAddress()
//                        .replace(",", "");
//
//                // Indian City
//                String city = faker.address()
//                        .city()
//                        .replace(",", "");
//
//                sb.append(i).append(",")
//                        .append(name).append(",")
//                        .append(email).append(",")
//                        .append(address).append(",")
//                        .append(city)
//                        .append("\n");
//
//                // Batch write every 10k rows
//                if (i % 10_000 == 0) {
//
//                    writer.write(sb.toString());
//
//                    sb.setLength(0);
//
//                    System.out.println(i + " records written");
//                }
//            }
//
//            // Remaining records
//            if (sb.length() > 0) {
//                writer.write(sb.toString());
//            }
//
//            writer.flush();
//
//            long end = System.currentTimeMillis();
//
//            System.out.println("\nCSV Generated Successfully");
//            System.out.println("File Name : " + fileName);
//            System.out.println("Time Taken : "
//                    + ((end - start) / 1000)
//                    + " seconds");
//
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
	}
}
