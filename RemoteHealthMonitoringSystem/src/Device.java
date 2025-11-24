//This class checks the condtion of the patient and alerts the doctor if needed
public class Device {

    private boolean sensorsConnected = true;

    public void sendHeartRate() {
        System.out.println("Device: Heart rate sent.");
    }

    public void sendBloodPressure() {
        System.out.println("Device: Blood pressure sent.");
    }

    public void sendTemperature() {
        System.out.println("Device: Temperature sent.");
    }

    public String checkPatientCondition() {
        return "Patient condition seems stable.";
    }

    public void alertDoctor() {
        System.out.println("Alert: Doctor has been notified!");
    }
}
