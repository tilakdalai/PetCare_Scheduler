import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Pet implements Serializable {
    private int petId;
    private String name;
    private String breed;
    private int age;
    private String ownerName;
    private String contact;
    private LocalDateTime registrationDate;
    private List<Appointment> appointments;

    public Pet(int petId, String name, String breed, int age,
               String ownerName, String contact, LocalDateTime registrationDate) {
        this.petId = petId;
        this.name = name;
        this.breed = breed;
        this.age = age;
        this.ownerName = ownerName;
        this.contact = contact;
        this.registrationDate = registrationDate;
        this.appointments = new ArrayList<>();
    }

    public int getPetId() { return petId; }
    public String getName() { return name; }
    public List<Appointment> getAppointments() { return appointments; }

    public void addAppointment(Appointment app) {
        appointments.add(app);
    }

    @Override
    public String toString() {
        return petId + " | " + name + " | " + breed + " | Age: " + age +
               " | Owner: " + ownerName + " | Contact: " + contact;
    }
}