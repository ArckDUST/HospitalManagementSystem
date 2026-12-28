import java.lang.reflect.Array;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args){

        Doctor[] doctors =  new Doctor[3];
        doctors[0] = new Doctor("Mario", "Spaghetti", 35, "male", "Throatologist", 0);
        doctors[1] = new Doctor("Gaielord", "Focker", 27, "male", "Obstetrician", 15000);
        doctors[2] = new Doctor();
        doctors[2].setFirstName("Ulbolsyn");
        doctors[2].setLastName("Kyzboldynova");
        doctors[2].setAge(22);
        doctors[2].setGender("female");//Oh, with a name like that
        doctors[2].setSpecialization("Nurse");//Sad she couldn't level up her qualification
        doctors[2].setSalary(1000);//Almost for free

        Patient[] patients = new Patient[3];
        patients[0] = new Patient("Hironuka", "Poroyale", 37, "male", "Broken arm", 0);
        patients[1] = new Patient("Atanbergen", "Uzaksakal", 89, "male", "Alzheimer", 15000000);
        patients[2] = new Patient();
        patients[2].setFirstName("Evgeniya");
        patients[2].setLastName("Aperdosiyeva");
        patients[2].setDiagnosis("Flu");
        patients[2].setGender("female");
        patients[2].setAge(18);
        patients[2].setOutstandingBalance(20);

        Department[] departments = new Department[2];
        departments[0] = new Department("Therapy", new Doctor[]{doctors[1], doctors[2]});
        departments[1] = new Department("Surgeon", new Doctor[]{doctors[0]});

        Appointment[] appointments = {
                new Appointment(patients[2], doctors[0], "2026-12-31", "19:00", "309"),
                new Appointment(patients[0], doctors[2], "2027-02-30"/*Никогда не пойдет*/, "25:00", "667"),
                new Appointment(patients[1], doctors[1], "2026-12-29", "10:00", "255"),
        };

        Person[] people = {
                patients[0], patients[1], patients[2], doctors[0], doctors[1], doctors[2]
        };

        int vybor;
        Scanner input = new Scanner(System.in);

        do{
            System.out.println("1 — Display all patients.");
            System.out.println("2 — Display all doctors.");
            System.out.println("3 — Display departments and their doctors.");
            System.out.println("4 — Display appointments and their details.");
            System.out.println("5 — Find a person by ID.");
            System.out.println("6 — Add a patient charge.");
            System.out.println("7 — Pay a patient bill.");
            System.out.println("8 — Update a doctor’s specialization.");
            System.out.println("9 — Display all persons.");
            System.out.println("0 — Exit.");

            vybor = choiceInt(input, "What do you need?:");

            switch(vybor){
                case 0 -> System.out.println("Come back please :cry:");
                case 1 -> {
                    for(Patient patient : patients){
                        System.out.println(patient);
                    }
                }
                case 2 -> {
                    for(Doctor doctor : doctors){
                        System.out.println(doctor);
                    }
                }
                case 3 -> {
                    for(Department department : departments){
                        department.displayInfo();
                    }
                }
                case 4 -> {
                    for(Appointment appointment : appointments){
                        appointment.displayInfo();
                    }
                }
                case 5 -> {
                    int id = choiceInt(input, "Enter ID: ");
                    Person person = findPatient(patients, id);
                    if (person == null){
                        person = findDoctor(doctors, id);
                    }

                    if (person == null){
                        System.out.println("There is no person with ID" + id);
                    }
                    else{
                        person.displayInfo();
                    }
                }
                case 6 -> {
                    int id = choiceInt(input, "Enter patient ID: ");
                    Patient patient = findPatient(patients, id);

                    if (patient == null){
                        System.out.println("There is no patient with ID" + id);
                    }
                    else{
                        double amount = choiceDouble(input, "Enter amount: ");
                        if (patient.addCharge(amount)){
                            System.out.println("Now he/she owes us " + patient.getOutstandingBalance());
                        }
                        else{
                            System.out.println("Amount must be positive!");
                        }
                    }
                }
                case 7 -> {
                    int id = choiceInt(input, "Enter patient ID: ");
                    Patient patient = findPatient(patients, id);

                    if (patient == null){
                        System.out.println("There is no patient with ID " + id);
                    }
                    else{
                        double amount = choiceDouble(input, "Enter amount: ");
                        if (patient.payBill(amount)){
                            if (!patient.hasDebt()){
                                System.out.println("Debt free");
                            }
                            else{
                                System.out.println("He/she still owes us " + patient.getOutstandingBalance());
                            }
                        }
                        else{
                            System.out.println("Amount must be positive and not more than " + patient.getOutstandingBalance() + "!");
                        }
                    }
                }
                case 8 -> {
                    int id = choiceInt(input, "Enter doctor ID: ");
                    Doctor doctor = findDoctor(doctors, id);

                    if (doctor == null){
                        System.out.println("There is no doctor with ID " + id);
                    }
                    else{
                        input.nextLine();

                        System.out.print("Enter new specialization for " + doctor.getFirstName() + " " + doctor.getLastName() + ": ");
                        String specialization = input.nextLine();

                        if(specialization.trim().equals("")){
                            System.out.println("Specialization must not be empty");
                        }
                        else{
                            doctor.setSpecialization(specialization);
                            System.out.println("Specialization updated!");
                        }
                    }
                }
                case 9 -> {
                    sortById(people);

                    for (Person person : people) {
                        person.displayInfo();
                        System.out.println();
                    }
                }
                default -> System.out.println("Invalid command, try again.");
            }
        } while(vybor != 0);


        }

    private static int choiceInt(Scanner scanner, String s) {
        System.out.print(s);

        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.print("Input an integer value: ");
        }

        return scanner.nextInt();
    }

    private static double choiceDouble(Scanner scanner, String s) {
        System.out.print(s);

        while (!scanner.hasNextDouble()) {
            scanner.next();
            System.out.print("Input a double value: ");
        }

        return scanner.nextDouble();
    }

    private static Patient findPatient(Patient[] patients, int id){
        for(Patient patient : patients){
            if (patient.getId() == id){
                return patient;
            }
        }

        return null;
    }

    private static Doctor findDoctor(Doctor[] doctors, int id){
        for(Doctor doctor : doctors){
            if (doctor.getId() == id){
                return doctor;
            }
        }

        return null;
    }

    private static void sortById(Person[] people) {
        for (int i = 0; i < people.length - 1; i++) {
            for (int j = 0; j < people.length - 1 - i; j++) {
                if (people[j].getId() > people[j + 1].getId()) {
                    Person temp = people[j];
                    people[j] = people[j + 1];
                    people[j + 1] = temp;
                }
            }
        }
    }


}