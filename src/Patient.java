public class Patient extends Person implements Billable{
    private String diagnosis;
    private double outstandingBalance;

    public void setDiagnosis(String diagnosis){
        this.diagnosis = diagnosis;
    }

    public void setOutstandingBalance(double outstandingBalance){
        this.outstandingBalance = outstandingBalance;
    }

    public String getDiagnosis(){
        return diagnosis;
    }

    public double getOutstandingBalance(){
        return outstandingBalance;
    }

    boolean hasDebt(){
        return outstandingBalance > 0;
    }

    public Patient(){
    }

    public Patient(String firstName, String lastName, int age, String gender, String diagnosis, double outstandingBalance){
        super(firstName, lastName, age, gender);
        this.diagnosis = diagnosis;
        this.outstandingBalance = outstandingBalance;
    }

    @Override
    public boolean addCharge(double amount){
        if (amount > 0){
            outstandingBalance += amount;
            return true;
        }
        return false;
    }

    @Override
    public boolean payBill(double amount){
        if (amount > 0 && amount <= outstandingBalance){
            outstandingBalance -= amount;
            return true;
        }
        return false;
    }

    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("Patient№" + id + getFirstName() + getLastName() +
                ", Diagnosis: " + diagnosis + ", outstandingBalance: " + outstandingBalance
        );
    }

    @Override
    public String toString(){
        return "Patient: " + super.toString() + ", Diagnosis: " + diagnosis + ", outstandingBalance: " + outstandingBalance;
    }
}
