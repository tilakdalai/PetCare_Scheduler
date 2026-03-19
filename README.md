# PetCare Scheduler Console App

A simple Java console application to register pets, schedule appointments, display records, and generate basic reports.

## Features

- Register pets with owner details
- Schedule appointments by date and time
- View all pets and appointment history
- Show upcoming and past appointments
- Generate reports:
  - Appointments in the next 7 days
  - Pets overdue for vet visits (more than 6 months)
- Save and load data automatically using serialization (`data.dat`)

## Project Structure

- `PetCareScheduler.java`: Main menu, app flow, save/load, reports
- `Pet.java`: Pet model and appointment list
- `Appointment.java`: Appointment model
- `data.dat`: Serialized data file created at runtime

## Requirements

- Java JDK 17 or higher (JDK 22 works)
- Terminal/command line

## Build and Run

From the project folder:

```bash
javac *.java
java PetCareScheduler
```

If your path includes spaces, make sure you are in the correct directory first:

```bash
cd "/home/krishna/java project/PetCare Scheduler Console App"
javac *.java
java PetCareScheduler
```

## How to Use

1. Start the app.
2. Choose options from the menu:
   - `1` Register Pet
   - `2` Schedule Appointment
   - `3` Display Data
   - `4` Generate Reports
   - `5` Save & Exit
3. On exit, data is saved to `data.dat`.
4. On next launch, saved data is loaded automatically.

## Input Format

When scheduling an appointment, use this datetime format:

- `yyyy-MM-ddTHH:mm`
- Example: `2026-03-25T14:30`

## Notes

- If `data.dat` is missing or unreadable, the app starts with an empty dataset.
- You may see an unchecked cast warning during compilation at the `readObject()` line. This is common with Java deserialization and does not stop execution.

## Future Improvements

- Validate phone/contact format
- Prevent duplicate appointments
- Add edit/delete options for pets and appointments
- Replace serialization with JSON or database storage
