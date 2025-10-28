import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Novel  extends  Book{

    private String genre;

    public Novel(String title, String auteur, String ISBN, double price, int stock, String genre) {
        super(title, auteur, ISBN, price, stock, new ArrayList<>());
        this.genre = genre;
    }



    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    @Override
    public String getMediaType() {
        if (getAverageRating()>=4.5){
         return  "Bestselling Novel";
        }else{
            return "Novel";
        }
    }



    @Override
    public String toString() {
        return "Novel Title: " + getTitle() +
                ", Author: " + getAuteur() +
                ", ISBN: " + getISBN() +
                ", Price: " + getPrice() +
                ", Stock: " + getStock() +
                ", Genre: " + genre +
                ", Average Rating: " + getAverageRating() +
                ", Media Type: " + getMediaType();
    }


}
