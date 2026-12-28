import java.lang.reflect.Array;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
        Person person = new Person();

        person.setFirstName("John");
        person.setLastName("Smith");
        person.setAge(30);
        person.setGender("male");

        Scanner input = new Scanner(System.in);

        Object obj = doctor;
        System.out.println(obj);

        Person person1 = new Person(input.next(), input.next(), input.nextInt(), input.next());

        ArrayList<Person> people = new ArrayList<>();
        people.add(person);
        people.add(person1);

        for(Person p : people){
            System.out.println(p.toString());
        }
    }
}