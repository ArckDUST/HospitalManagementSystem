public class Patient extends Person{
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

    public Patient(){
        super.getId();

    }

    public Patient(String diagnosis, double outstandingBalance){
        this();
        super.getId();
        this.diagnosis = diagnosis;
        this.outstandingBalance = outstandingBalance;
    }

    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println(
                "Diagnosis: " + diagnosis + ", outstandingBalance: " + outstandingBalance
        );
    }

    @Override
    public String toString(){
        return "Patient: " + super.toString() + ", Diagnosis: " + diagnosis + ", outstandingBalace: " + outstandingBalance;
    }
}
