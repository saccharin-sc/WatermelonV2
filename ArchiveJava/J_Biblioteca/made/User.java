// User.java

package made;

import java.util.LinkedList;

public class User implements Comparable<User> {
    private final String name;
    private final String email;
    private LinkedList<Book> loanList = new LinkedList<>();
    private final int id;
    private static int nextId = 0;

    public User(String name, String email) {
        this.name = name;
        this.email = email;
        this.id = nextId++;
    }

    public void addToLoanList(Book insertion) {
        this.loanList.add(insertion);
    }

    public Book retrieveFromLoanList(int extraction) {
        if (extraction < this.loanList.size() && extraction >= 0) {
            return this.loanList.remove(extraction);
        } else {
            System.out.println("Your input index was out of bounds!");
            return null;
        }
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getId() {
        return id;
    }

    public LinkedList<Book> getLoanList() {
        return loanList;
    }

    @Override
    public String toString() {
        return this.name + " - " + this.email;
    }

    @Override
    public int compareTo(User other) {
        return Integer.compare(this.id, other.getId());
    }
}
