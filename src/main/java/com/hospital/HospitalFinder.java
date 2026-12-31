package com.hospital;

import java.util.Arrays;
import java.util.Map;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HospitalFinder implements CommandLineRunner {

    private final HospitalService service;

    public HospitalFinder(HospitalService service) {
        this.service = service;
    }

    public static void main(String[] args) {
        SpringApplication.run(HospitalFinder.class, args);
    }

    @Override
    public void run(String... args) {
        // Add at least three hospitals
        int code1 = service.addHospital(
                "APOLLO",
                Arrays.asList("Cardiac", "Neurology", "Ortho", "Dermatology"),
                "SURESH",
                "9848111111",
                "Jubilee Hills"
        );

        int code2 = service.addHospital(
                "YASHODA",
                Arrays.asList("Cardiac", "ENT", "Ortho", "Pediatric", "Gastro"),
                "MATHEWS",
                "9848222222",
                "Sec"
        );

        int code3 = service.addHospital(
                "KIMS",
                Arrays.asList("ENT", "Ortho", "Oncology", "Pediatric"),
                "ANANYA",
                "9848333333",
                "Secunderabad"
        );

        System.out.println("Added hospitals with auto-generated codes: " + code1 + ", " + code2 + ", " + code3);
        System.out.println();

        // Display hospital codes and names using getHospitals()
        System.out.println("List of Hospitals (Code -> Name):");
        Map<Integer, String> hospitalMap = service.getHospitals();
        for (Map.Entry<Integer, String> entry : hospitalMap.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
        System.out.println();

        // Retrieve and display a hospital using a valid code
        System.out.println("Searching for valid hospital code (" + code2 + "):");
        Hospital found = service.getHospitalDetails(code2);
        System.out.println(found);
        System.out.println();

        // Search using an invalid hospital code and verify it returns null
        int invalidCode = 999;
        System.out.println("Searching for invalid hospital code (" + invalidCode + "):");
        Hospital notFound = service.getHospitalDetails(invalidCode);
        System.out.println(notFound);
    }
}
