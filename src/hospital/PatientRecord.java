package hospital;

public class PatientRecord {

    private int patientId;
    private String fullName;
    private int urgencyLevel;
    private int arrivalMinute;
    private boolean treated;
    private int treatmentMinute = -1;

    public PatientRecord(int patientId, String fullName,
                         int urgencyLevel, int arrivalMinute) {

        this.patientId = patientId;

        this.fullName = fullName;
        this.urgencyLevel = urgencyLevel;
        this.arrivalMinute = arrivalMinute;
        this.treated = false;
    }

    public int getPatientId() {
        return patientId;
    }

    //returns the registered patient's name
    public String getFullName() {
        return fullName;
    }

    //returns the patient's urgency level
    public int getUrgencyLevel() {
        return urgencyLevel;
    }

    //returns the patient's arrival time
    public int getArrivalMinute() {
        return arrivalMinute;
    }

    public boolean isTreated() {
        return treated;
    }

    public int getTreatmentMinute() {
        return treatmentMinute;
    }

    //updates the patient's treatment status
    public boolean markTreated(int minute) {

        if (treated || minute < arrivalMinute) {
            return false;
        }

        treated = true;
        treatmentMinute = minute;

        return true;
    }

    //calculates how long the treated patient waited
    public int getWaitingMinutes() {

        if (!treated) {
            return -1;
        }

        return treatmentMinute - arrivalMinute;
    }

}