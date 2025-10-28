import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        User user1 = new User("Turki", "turki@gmail.com", new ArrayList<>(), new ArrayList<>());
        Book book1 = new Book("Fundamentals of Quantum Physics", "Dr. Emily Carter", "4455667788", 95.0, 10, new ArrayList<>());
        Music song1 = new Music("Tal El Sokout", "Talal Maddah", "233356753", 200.0, "Talal Maddah");
        Movie movie1 = new Movie("Interstellar", "Christopher Nolan", "4445556667", 30.0, 169);
        Novel novel1 = new Novel("The Secret Library", "Owen Blake", "6655443322", 70.0, 4, "Mystery");
        AcademicBook academicBook1 = new AcademicBook("Cognitive Psychology", "Dr. Sarah Thompson", "5556667778", 70.0, 4, "Psychology");




        Store store = new Store();
        store.addUser(user1);
        store.addMedia(book1);
        store.addMedia(novel1);
        store.addMedia(academicBook1);
        store.addMedia(song1);
        store.addMedia(movie1);


        user1.addToCart(book1);
        user1.addToCart(novel1);
        user1.addToCart(song1);


        user1.removeFromCart(song1);
        user1.checkout();


        Review review1 = new Review(user1.getUserName(), 5, "nice");
        book1.addReview(review1);


        System.out.println("Average rating for the book: " + book1.getAverageRating());


        movie1.watch(user1);


        song1.listen(user1);

        Book searchedBook = store.searchBook("Fundamentals of Quantum Physics");
        if (searchedBook != null) {
            System.out.println("book: " + searchedBook.getTitle());
        } else {
            System.out.println("not found");
        }


        System.out.println("User list:");
        for (User user : store.displayUsers()) {
            System.out.println(user.getUserName());
        }


        System.out.println("Media list:");
        for (Media media : store.displayMedia()) {
            System.out.println(media.toString());
        }
    }
}