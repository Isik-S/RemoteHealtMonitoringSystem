//This class contains patients information, condition and the methods they can do
public class Patient extends Person {

    private String condition;
    private Device device;

    public Patient(String name, int age, String gender, String id, String condition) {
        super(name, age, gender, id);
        this.condition = condition;
    }

    public void wearDevice(Device device) {
        this.device = device;
        System.out.println(name + " is now wearing the monitoring device.");
    }

    public void checkFeedback(String feedback) {
        System.out.println(name + " received feedback: " + feedback);
    }

    public Device getDevice() {
        return device;
    }
}
