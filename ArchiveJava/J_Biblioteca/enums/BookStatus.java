// BookStatus.java

package enums;

public enum BookStatus {
    AVAILABLE("This book is available for users to get."),
    LENT("This book is currently being lent to somebody.");

    private final String description;

    private BookStatus(String description){
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
