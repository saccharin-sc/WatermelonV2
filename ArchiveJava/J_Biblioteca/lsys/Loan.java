// Loan.java

package lsys;

public class Loan {
    private final String bName;
    private final String solUser;
    private final String date;
    private boolean active;
    private final int id;
    private static int nextId = 0;

    public Loan(String bName, String solUser, String date) {
        this.bName = bName;
        this.solUser = solUser;
        this.date = date;
        // Guaranteed data
        this.active = true;
        this.id = nextId++;
    }

    public String getbName() {
        return bName;
    }

    public String getSolUser() {
        return solUser;
    }

    public String getDate() {
        return date;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return this.bName + ", lent to " + this.solUser + " on " + this.date;
    }

}
