
public class Guest extends User {

    public Guest(String name, int guestId) {
        super(name, guestId);
    }

    public int getGuestId() {
        return getId();
    }

    @Override
    public void showRole() {
        System.out.println("Role: Guest");
    }
}


