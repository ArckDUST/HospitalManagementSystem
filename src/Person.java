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
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        setGender(gender);
    }

    public void setFirstName(String firstName){
        this.firstName = firstName;
    }

    public void setLastName(String lastName){
        this.lastName = lastName;
    }

    public void setAge(int age){
        this.age = age;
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
