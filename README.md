# Hospital Management System (Java console app)

A text-based hospital management system for the fictional **Vibraham Hospital**, written in Java as a university programming project. Patients, doctors and nurses each log in through their own menu to manage registrations, appointments, prescriptions and rooms.

## Features

**Patients**
- Register and get a patient ID
- Log in with the patient ID
- Request an appointment (date and reason for the visit)
- View their own appointments

**Doctors** (log in with an employee number)
- View a patient's details and appointment history
- Write a prescription for a patient
- Check whether a room is free and book it

**Nurses** (log in with an employee number)
- View a patient's details, history and prescription
- Check room availability
- Update the doctor's name on a room sign
- Display all room assignments

## How to run

You need the Java JDK (version 8 or newer).

```bash
git clone https://github.com/HtetAungWai/Hospital-Project.git
cd Hospital-Project
javac *.java
java HospitalMain
```

Then choose a role at the welcome menu: `1` patient, `2` doctor, `3` nurse, `4` exit.

## Demo logins

The app starts with sample data, so you can try every role without registering first.

| Role | Login |
|---|---|
| Patient | Patient ID `1`, `2` or `3` |
| Doctor | Employee number `111`, `222` or `333` |
| Nurse | Employee number `123`, `456` or `789` |

## Project structure

| File | What it does |
|---|---|
| `HospitalMain.java` | Entry point: shows the welcome menu |
| `Display.java` | Role menu and employee-number login checks |
| `Patient.java` | Patient records, registration, login and patient menu |
| `Employee.java` | Doctor records and doctor menu |
| `Nurse.java` | Nurse records and nurse menu |
| `Appointment.java` | Requesting and viewing appointments |
| `Room.java` | Room availability and room signs |

## Concepts practised

Classes and objects, static members, arrays, constructor and method overloading, `switch` and `do-while` menus, and user input with `Scanner`.

## Limitations

- Data is kept in memory only, so everything resets when the program closes.
- Records use fixed-size arrays (up to 100 patients and appointments, 7 rooms).
- Input is not fully validated: typing letters where a number is expected will stop the program.
- Logins are simple ID checks for demonstration, not real authentication.
