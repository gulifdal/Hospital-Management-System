package hospital;

import java.util.Comparator;

public class TriageOrder implements Comparator<PatientRecord> {

    @Override
    public int compare(PatientRecord first, PatientRecord second) {

        //compares urgency levels first
        int urgencyResult = Integer.compare(
                first.getUrgencyLevel(),
                second.getUrgencyLevel());

        if (urgencyResult != 0) {
            return urgencyResult;
        }

        //if urgency levels match the earlier arrival comes first
        int arrivalResult = Integer.compare(
                first.getArrivalMinute(),
                second.getArrivalMinute());

        if (arrivalResult != 0) {
            return arrivalResult;
        }

        //uses registration order when urgency and arrival match
        return Integer.compare(
                first.getPatientId(),
                second.getPatientId());
    }
}