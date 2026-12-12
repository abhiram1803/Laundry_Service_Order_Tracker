
import java.util.*;
public class Staff extends User {
    public Staff() {
        super(0, "Laundry Staff");
    }

    @Override
    public void showProfile() {

        System.out.println("Role: Staff | ID: " + getId() + " | Name: " + getName());
    }
}
