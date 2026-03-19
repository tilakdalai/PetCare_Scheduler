import java.io.Serializable;
import java.time.LocalDateTime;

public class Appointment implements Serializable {
    private String type;
    private LocalDateTime dateTime;
    private String notes;

    public Appointment(String type, LocalDateTime dateTime, String notes) {
        this.type = type;
        this.dateTime = dateTime;
        this.notes = notes;
    }

    public String getType() { return type; }
    public LocalDateTime getDateTime() { return dateTime; }

    @Override
    public String toString() {
        return type + " | " + dateTime + " | Notes: " + notes;
    }
}
