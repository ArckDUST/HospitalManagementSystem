public class Person {
    protected int id;
    private static int idGen = 0;
    private String firstName;
    private String lastName;
    private int age;
    private boolean gender;

    public Person(){
        id = idGen++;
    }

    public Person(String firstName, String lastName, int age, String gender){
        this();
        setFirstName(firstName);
        setLastName(lastName);
        setAge(age);
        setGender(gender);
    }

    public void setFirstName(String firstName){
        if (firstName.trim().equals("")){
            System.out.println("First name must not be blank.");
        }
        else{
            this.firstName = firstName;
        }
    }

    public void setLastName(String lastName){
        if (lastName.trim().equals("")){
            System.out.println("Last name must not be blank.");
        }
        else{
            this.lastName = lastName;
        }
    }

    public void setAge(int age){
        if (age < 0 || age > 120){
            System.out.println("Age must be from 0 to 120.");
        }
        else{
            this.age = age;
        }
    }

    public int getId(){
        return id;
    }

    public void eat(){
        System.out.println("Eating");
    }

    public void setGender(String gender){
        gender = normalizeGenderFormat(gender);
        if (gender.equals("male")){
            this.gender = true;
        }
        else{
            this.gender = false;
        }
    }

    public String getFirstName(){
        return firstName;
    }

    public String getLastName(){
        return lastName;
    }

    public int getAge(){
        return age;
    }

    public String getGender(){
        return gender ? "male" : "female";
    }

    private String normalizeGenderFormat(String gender){
        return gender.trim().toLowerCase();
    }

    public void displayInfo(){
        System.out.println("ID: " + id);
        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + getGender());
    }

    @Override
    public String toString(){
        return "Person{№" + id +
                ", firstname='" + firstName + '\'' +
                ", lastname='" + lastName + '\'' +
                ", age=" + age + ", gender=" + getGender() + '}';
    }
}
