import java.util.*;

public class ContactManager {
    public static void main(String[] args) {
        Map<String, String> contacts = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("cmd(add/search/exit): ");
            String c = sc.next();

            if (c.equals("add")) {
                contacts.put(sc.next(), sc.next());
            } else if (c.equals("search")) {
                System.out.println(contacts.get(sc.next()));
            } else break;
        }
    }
}
