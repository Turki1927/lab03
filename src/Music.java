import java.util.ArrayList;
import java.util.List;

public class Music extends  Media {

    private  String artist;

    public Music(String title, String auteur, String ISBN, double price, String artist) {
        super(title, auteur, ISBN, price);
        this.artist = artist;
    }

    public  Music(){

    }


    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }



    public  void  listen(User user){


        System.out.println(user.getUserName()+"  is listening to:"+getTitle());

    }

public List<Music> generalplayList (List<Music> musicCatalog,String artist){
    List<Music> musiclist= new ArrayList<>();
    for (Music mu: musicCatalog){
        if (mu.getArtist().equalsIgnoreCase(artist)){
            musiclist.add(mu);
        }

    }
return  musiclist;

}


    @Override
    public String getMediaType() {
        if(getPrice()>=10){
            return "Premium Music";
        }else{
            return  "Music";
        }
    }


    @Override
    public String toString() {
        return "Music Title: " + getTitle() +
                ", Author: " + getAuteur() +
                ", ISBN: " + getISBN() +
                ", Price: " + getPrice() +
                ", Artist: " + artist +
                ", Media Type: " + getMediaType();
    }

}
