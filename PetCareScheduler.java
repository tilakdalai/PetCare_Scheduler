import java.util.*;
import java.io.*;
import java.time.*;

public class PetCareScheduler {

    private static Map<Integer, Pet> petMap = new HashMap<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        loadData();

        while (true) {
            System.out.println("\n===== PetCare Scheduler =====");
            System.out.println("1. Register Pet");
            System.out.println("2. Schedule Appointment");
            System.out.println("3. Display Data");
            System.out.println("4. Generate Reports");
            System.out.println("5. Save & Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1: registerPet(); break;
                case 2: scheduleAppointment(); break;
                case 3: displayRecords(); break;
                case 4: generateReports(); break;
                case 5:
                    saveData();
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // ================= REGISTER PET =================
    private static void registerPet() {
        try {
            System.out.print("Enter Pet ID: ");
            int id = sc.nextInt();

            if (petMap.containsKey(id)) {
                System.out.println("Duplicate Pet ID!");
                return;
            }

            sc.nextLine();

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Breed: ");
            String breed = sc.nextLine();

            System.out.print("Age: ");
            int age = sc.nextInt();

            sc.nextLine();

            System.out.print("Owner Name: ");
            String owner = sc.nextLine();

            System.out.print("Contact: ");
            String contact = sc.nextLine();

            Pet pet = new Pet(id, name, breed, age, owner, contact, LocalDateTime.now());
            petMap.put(id, pet);

            System.out.println("Pet registered successfully!");

        } catch (Exception e) {
            System.out.println("Invalid input!");
            sc.nextLine();
        }
    }

    // ================= SCHEDULE APPOINTMENT =================
    private static void scheduleAppointment() {
        try {
            System.out.print("Enter Pet ID: ");
            int id = sc.nextInt();

            Pet pet = petMap.get(id);
            if (pet == null) {
                System.out.println("Pet not found!");
                return;
            }

            sc.nextLine();

            System.out.print("Appointment Type: ");
            String type = sc.nextLine();

            System.out.print("Enter DateTime (yyyy-MM-ddTHH:mm): ");
            String input = sc.nextLine();

            LocalDateTime dateTime = LocalDateTime.parse(input);

            System.out.print("Notes: ");
            String notes = sc.nextLine();

            pet.addAppointment(new Appointment(type, dateTime, notes));

            System.out.println("Appointment scheduled!");

        } catch (Exception e) {
            System.out.println("Invalid input!");
            sc.nextLine();
        }
    }

    // ================= DISPLAY RECORDS =================
    private static void displayRecords() {
        System.out.println("\n1. All Pets");
        System.out.println("2. Pet Appointments");
        System.out.println("3. Upcoming Appointments");
        System.out.println("4. Past Appointments");

        int choice = sc.nextInt();

        LocalDateTime now = LocalDateTime.now();

        switch (choice) {
            case 1:
                for (Pet p : petMap.values())
                    System.out.println(p);
                break;

            case 2:
                System.out.print("Enter Pet ID: ");
                int id = sc.nextInt();
                Pet pet = petMap.get(id);
                if (pet != null)
                    pet.getAppointments().forEach(System.out::println);
                else
                    System.out.println("Pet not found!");
                break;

            case 3:
                for (Pet p : petMap.values())
                    for (Appointment a : p.getAppointments())
                        if (a.getDateTime().isAfter(now))
                            System.out.println(p.getName() + " -> " + a);
                break;

            case 4:
                for (Pet p : petMap.values()) {
                    System.out.println("\n" + p.getName());
                    for (Appointment a : p.getAppointments())
                        if (a.getDateTime().isBefore(now))
                            System.out.println(a);
                }
                break;
        }
    }

    // ================= REPORTS =================
    private static void generateReports() {
        System.out.println("\n1. Next 7 Days Appointments");
        System.out.println("2. Overdue Vet Visits");

        int choice = sc.nextInt();

        LocalDateTime now = LocalDateTime.now();

        switch (choice) {
            case 1:
                LocalDateTime nextWeek = now.plusDays(7);
                for (Pet p : petMap.values())
                    for (Appointment a : p.getAppointments())
                        if (a.getDateTime().isAfter(now) && a.getDateTime().isBefore(nextWeek))
                            System.out.println(p.getName() + " -> " + a);
                break;

            case 2:
                for (Pet p : petMap.values()) {
                    LocalDateTime lastVet = null;

                    for (Appointment a : p.getAppointments()) {
                        if (a.getType().equalsIgnoreCase("vet")) {
                            if (lastVet == null || a.getDateTime().isAfter(lastVet))
                                lastVet = a.getDateTime();
                        }
                    }

                    if (lastVet == null || lastVet.isBefore(now.minusMonths(6)))
                        System.out.println(p.getName() + " is overdue!");
                }
                break;
        }
    }

    // ================= SAVE =================
    private static void saveData() {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream("data.dat"))) {

            oos.writeObject(petMap);
            System.out.println("Data saved!");

        } catch (IOException e) {
            System.out.println("Error saving!");
        }
    }

    // ================= LOAD =================
    private static void loadData() {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream("data.dat"))) {

            petMap = (Map<Integer, Pet>) ois.readObject();
            System.out.println("Data loaded!");

        } catch (Exception e) {
            System.out.println("Starting fresh...");
        }
    }
}