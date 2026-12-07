public class InStore {
    protected String name;

    public void leaveStore() {
        System.out.println(name + " Says: I want to leave this place");
        name = toString();
    }
    public void slamsDoor() {
        System.out.println(name + " Slams the door");
    }
}
