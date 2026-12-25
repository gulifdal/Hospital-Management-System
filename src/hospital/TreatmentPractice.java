package hospital;

public class TreatmentPractice {

    public static void main(String[] args) {

        PatientRecord patient = new PatientRecord(1, "Emma", 2, 10);

        System.out.println("Treated: " + patient.isTreated());
        System.out.println("Treatment successful: " + patient.markTreated(25));
        System.out.println("Treated: " + patient.isTreated());
        System.out.println("Waiting time: " + patient.getWaitingMinutes());
        System.out.println("Repeated treatment: " + patient.markTreated(30));

    }
}