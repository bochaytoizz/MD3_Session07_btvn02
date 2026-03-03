package Session07;

public class btvn02 {
    public static void main(String[] args) {
        // Tạo sách
        Book book = new Book("Java Core","Phạm Đức Hiếu", 100);

        // In ra thông tin
        System.out.println("Tên sách: " + book.getTitle());
        System.out.println("Tên tác giả: " + book.getAuthor());
        System.out.println("Giá sách: "+ book.getPrice());
        System.out.println();
        System.out.println("-----------------");

        // Thử thay đổi giá hợp lệ
        book.setPrice(300);
        System.out.println("Giá mới: "+ book.getPrice());
        System.out.println();
        System.out.println("-----------------");

        // Test số âm
        book.setPrice(-50);
        System.out.println("Giá sau khi nhập âm: "+ book.getPrice());
    }
}
