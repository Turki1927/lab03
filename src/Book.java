import java.util.ArrayList;
import java.util.List;

public class Book extends  Media {

    private  int stock;
    private List<Review> reviews;


    public Book(String title, String auteur, String ISBN, double price, int stock, List<Review> reviews) {
        super(title, auteur, ISBN, price);
        this.stock = stock;
        this.reviews = new ArrayList<>();
    }
public Book(){

}

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    public void   addReview(Review review){
        reviews.add(review);
    }

public double getAverageRating (){
        if (reviews.isEmpty()){
            return 0.0;
        }

    double sum =0;
    for( Review r : reviews ){
          sum= sum+r.getRating();
        }

        return sum/reviews.size();
}

public void   purchase (User user){
        if (stock>0){
            user.getPurchaseMedia().add(this);
            stock--;
        }else {
            System.out.println("out of stock");
        }
}


public  boolean isBestSeller () {
    if (getAverageRating() >= 4.5) {
return  true;
    }else{
    return false;}
}
public void restock( int quantity){
this.stock+=quantity;
    System.out.println("the book "+ getTitle()+" restocked quantity" + this.stock);
}

    @Override
    public String getMediaType() {
        if ( isBestSeller()){
            return "Bestselling Book";
        }else{
            return "Book";
        }
    }



    @Override
    public String toString() {
        return "Book Title: " + getTitle() +
                ", Author: " + getAuteur() +
                ", ISBN: " + getISBN() +
                ", Price: " + getPrice() +
                ", Stock: " + stock +
                ", Media Type: " + getMediaType();
    }








}


