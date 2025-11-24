//This class contains doctor characteristics and the methods doctor can do
public class Doctor extends Person {

    private String speciality;

    public Doctor(String name, int age, String gender, String id, String speciality) {
        super(name, age, gender, id);
        this.speciality = speciality;
    }

    public void checkResult(String result) {
        System.out.println("Doctor " + name + " checked result: " + result);
    }

    public String sendFeedback() {
        return "Continue medication and rest.";
    }

    public void recommendTreatment(String treatment) {
        System.out.println("Doctor recommends: " + treatment);
    }

    public void scheduleFollowUp() {
        System.out.println("Follow-up appointment has been scheduled.");
    }
}
