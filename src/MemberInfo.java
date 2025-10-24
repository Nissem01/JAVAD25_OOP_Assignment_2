import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MemberInfo {

    public List<Person> readFile(String fileName) {

        List<Person> members = new ArrayList<>();

        try (FileReader reader = new FileReader(fileName);
             Scanner scan = new Scanner(reader)) {

            boolean headerRow = true;

            while (scan.hasNextLine()) {
                String line = scan.nextLine();

                if (headerRow) {
                    headerRow = false;
                    continue;
                }

                String[] split = line.split(";");

                String name = split[0];
                String address = split[1];
                String email = split[2];
                String birthDate = split[3];
                String lastPayed = split[4];
                String membershipDate = split[5];
                String membershipType = split[6];

                members.add(new Person(name, address, email, birthDate, membershipDate, lastPayed, membershipType));


            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        return members;
    }


    public void membershipStatus(List<Person> memberList, String nameOrBirthdate, String outputFileName) {

        if (memberList == null || memberList.isEmpty()) {
            System.out.println("Member list is empty");
            return;
        }
        try (PrintWriter pw = new PrintWriter(new FileWriter(outputFileName, true))) {

            boolean personWasFound = false;
            for (Person person : memberList) {
                if (person.getName().trim().equals(nameOrBirthdate.trim()) || person.getBirthDate().trim().equals(nameOrBirthdate.trim())) {

                    personWasFound = true;

                    String[] split = person.getMembershipDate().split("-");
                    int year = Integer.parseInt(split[0]);
                    int month = Integer.parseInt(split[1]);
                    int day = Integer.parseInt(split[2]);

                    LocalDate startDate = LocalDate.of(year, month, day);
                    LocalDate currentDate = LocalDate.now();

                    long daysBetween = ChronoUnit.DAYS.between(startDate, currentDate);

                    if (daysBetween <= 365) {
                        pw.println(person.getName() + " Membership status: ACTIVE. " + person.getMembershipType() + " membership level");

                    } else if (daysBetween > 365) {
                        pw.println(person.getName() + " Membership status: NOT ACTIVE. " + person.getMembershipType() + " membership level");
                    }

                }
            }
            if (!personWasFound) {
                pw.println("Error: membership status not found. The given user " + nameOrBirthdate + ",is not an active member!");
            }
        } catch (IOException e) {
            System.out.println("Error writing to output file!" + e.getMessage());
        }
    }


    public void hasTrained(List<Person> memberList, String name, String outputFileName) {

        if (memberList == null || memberList.isEmpty()) {
            System.out.println("Member list is empty");
            return;
        }


        try (PrintWriter pw = new PrintWriter(new FileWriter(outputFileName, true))) {
            for (Person person : memberList) {

                if (person.getName().trim().equals(name.trim())) {
                    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy hh:mm:ss");
                    pw.println(person.getName() + " Date of membership: " + person.getMembershipDate() + " Date trained: " + dtf.format(LocalDateTime.now()));

                }
            }
        } catch (IOException e) {
            System.out.println("Error writing to output file!" + e.getMessage());
        }
    }
}
