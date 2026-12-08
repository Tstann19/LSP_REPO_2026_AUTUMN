package org.howard.edu.lsp.finalexam.question3;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
 
public class ReservationProcessor {
    
    public String requesterName;
    public String requesterEmail;
    public String facilityName;
    public String facilityType;
    public String requesterType;
    public int hours;
 
    public void processReservation() {
        double hourlyRate = 0.0;

        if (facilityType.equals("CLASSROOM")) {
            hourlyRate = 50.0;
        } else if (facilityType.equals("CONFERENCE_ROOM")) {
            hourlyRate = 100.0;
        } else if (facilityType.equals("AUDITORIUM")) {
            hourlyRate = 250.0;
        } else {
            throw new IllegalArgumentException("Unsupported facility type");
        }

        double total = hourlyRate * hours;

        if (requesterType.equals("STUDENT")) {
            total = total * 0.50;
        } else if (requesterType.equals("FACULTY")) {
            total = total * 0.75;
        }

        System.out.println("Reservation Confirmation");
        System.out.println("Requester: " + requesterName);
        System.out.println("Facility: " + facilityName);
        System.out.println("Hours: " + hours);
        System.out.println("Total: $" + total);

        try (FileWriter writer =
                new FileWriter("reservations.txt", true)) {
            writer.write(requesterName + ","
                    + facilityName + ","
                    + hours + ","
                    + total + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println("Sending confirmation to " + requesterEmail);
        System.out.println("Reservation processed at " + LocalDateTime.now());
    }
}

