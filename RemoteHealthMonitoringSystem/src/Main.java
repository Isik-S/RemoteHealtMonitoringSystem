//Main class of the project contains the objects and calls the methods
public class Main {
    public static void main(String[] args) {

        Doctor doctor = new Doctor("Dr. Işık", 45, "Male", "D001", "Cardiology");
        Patient patient = new Patient("Işıl", 32, "Female", "P102", "Hypertension");
        Device device = new Device();

        patient.wearDevice(device);
        device.sendHeartRate();
        device.sendBloodPressure();
        device.sendTemperature();

        String condition = device.checkPatientCondition();
        doctor.checkResult(condition);

        String feedback = doctor.sendFeedback();
        patient.checkFeedback(feedback);

        doctor.recommendTreatment("Take prescribed medication twice daily.");
        doctor.scheduleFollowUp();

        device.alertDoctor();
    }
}
