import java.lang.reflect.Array;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args){

        Doctor[] doctors =  new Doctor[3];
        doctors[0] = new Doctor("Mario", "Spaghetti", 35, "male", "Throatologist", 0);
        doctors[1] = new Doctor("Gaielord", "Focker", 27, "male", "Obstetrician", 15000);
        doctors[2].setFirstName("Ulbolsyn");
        doctors[2].setLastName("Kyzboldynova");
        doctors[2].setAge(22);
        doctors[2].setGender("female");//Oh, with a name like that
        doctors[2].setSpecialization("Nurse");//Sad she couldn't level up her qualification
        doctors[2].setSalary(1000);//Almost for free

        Patient[] patients = new Patient[3];
        patients[0] = new Patient("Hironuka", "Poroyale", 37, "male", "Broken arm", 0);
        patients[1] = new Patient("Atanbergen", "Uzaksakal", 89, "male", "Alzheimer", 15000000);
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

        for (Department department : departments){
            department.displayInfo();
            System.out.println();
        }
        for (Appointment appointment : appointments){
            appointment.displayInfo();
            System.out.println();
        }

        doctors[0].setSpecialization("Endoscopist");
        System.out.println();
        System.out.println();
        System.out.println();
        appointments[1].displayInfo();

        //Scanner input = new Scanner(System.in);

        System.out.println();
        System.out.println();
        System.out.println();
        Object obj = doctors[0];
        System.out.println(obj);


    }
}