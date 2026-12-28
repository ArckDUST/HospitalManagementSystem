public class Doctor extends Person{
    private String specialization;
    private double salary;

    public void setSpecialization(String specialization){
        this.specialization = specialization;
    }

    public void setSalary(double salary){
        this.salary = salary;
    }

    public String getSpecialization(){
        return specialization;
    }

    public double getSalary(){
        return salary;
    }

    public Doctor(){
        super.getId();
    }

    public Doctor(String specialization, double salary){
        this();
        this.specialization = specialization;
        this.salary = salary;
    }

    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println(
                "Specialization: " + specialization + ", Salary: " + salary
        );
    }

    @Override
    public String toString(){
        return "Doctor: " + super.toString() + ", Specialization: " + specialization + ", Salary: " + salary;
    }


}
