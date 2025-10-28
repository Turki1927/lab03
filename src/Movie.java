import java.util.ArrayList;
import java.util.List;

public class Movie extends  Media{
    private int duration ;

    public Movie(String title, String auteur, String ISBN, double price, int duration) {
        super(title, auteur, ISBN, price);
        this.duration = duration;
    }


    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public  void  watch ( User user){
        user.getPurchaseMedia().add(this);
        System.out.println(user.getUserName()+" watching "+getTitle());

    }

    public List<Movie> recommenSimilarMovies(List <Movie>movieCatalog, String auteur){
        List<Movie>  recommenMovie= new ArrayList<>();
        for (Movie m : movieCatalog){
            if(m.getAuteur().equalsIgnoreCase(auteur)){
                recommenMovie.add(m);
            }
        }
        return  recommenMovie;
    }

    @Override
    public String getMediaType() {
        if (duration>=120){
            return ("Long Movie");
        }else {
            return ("Movie");
        }
    }


    @Override
    public String toString() {
        return " Movie Title: " + getTitle() +
                ", Author: " + getAuteur() +
                ", ISBN: " + getISBN() +
                ", Price: " + getPrice() +
                ", Duration: " + duration + " min" +
                ", Media Type: " + getMediaType();
    }







}
