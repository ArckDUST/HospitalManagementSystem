public class Doctor extends Person{
    private String specialization;
    private double salary;

    public void setSpecialization(String specialization){
        this.specialization = specialization;
    }

    public void setSalary(double salary){
        if(salary >= 0){
            this.salary = salary;
        }
        else{
            //System.out.println("Ehh, I guess he/she ows us...");
            System.out.println("Salary must not be negative.");
        }
    }

    public String getSpecialization(){
        return specialization;
    }

    public double getSalary(){
        return salary;
    }

    public Doctor(){
    }

    public Doctor(String firstName, String lastName, int age, String gender, String specialization, double salary){
        super(firstName, lastName, age, gender);
        this.specialization = specialization;
        setSalary(salary);
    }

    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println(
                "Doctor№" + id + getFirstName() + getLastName() + ", Specialization: " + specialization + ", Salary: " + salary
        );
    }

    @Override
    public String toString(){
        return "Doctor: " + super.toString() + ", Specialization: " + specialization + ", Salary: " + salary;
    }


}
