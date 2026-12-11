
public class Librarian extends User {

    public Librarian(String name, int id) {
        super(name, id);
    }

    @Override
    public void showRole() {
        System.out.println("Role: Librarian");
    }
}

