package Session07;

public class Book {
    private String title;
    private String author;
    private double price;

    // Constructor
    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        // dùng setter để kiểm tra luôn
        setPrice(price);
    }

    // Getter
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }

    // Setter
    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setPrice(double price) {
    if (price >= 0) {
        this.price = price;
    } else {
        System.out.println("Giá không hơp lệ! Giá phải >= 0");
    }
    }
}






