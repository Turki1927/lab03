import java.util.ArrayList;
import java.util.List;

public class Store {
    private List<User> userList;

    private  List<Media> mediaList;


    public Store(List<User> userList, List<Media> mediaList) {
        this.userList = userList;
        this.mediaList = mediaList;
    }




    public Store() {
        this.userList = new ArrayList<>();
        this.mediaList = new ArrayList<>();
    }



    public List<User> getUserList() {
        return userList;
    }

    public void setUserList(List<User> userList) {
        this.userList = userList;
    }

    public List<Media> getMediaList() {
        return mediaList;
    }

    public void setMediaList(List<Media> mediaList) {
        this.mediaList = mediaList;
    }

    public  void  addUser(User user){

       userList.add(user);

        System.out.println("user added :"+ user.getUserName());
    }


    public List <User> displayUsers(){
        return userList;
    }



    public void addMedia( Media media){
        mediaList.add(media);
        System.out.println("Media is added:"+ media.getTitle());
    }

    public List<Media> displayMedia(){
        return mediaList;
    }

public Book searchBook ( String title){
        for (Media m : mediaList){
            if (m instanceof  Book && m.getTitle().equalsIgnoreCase(title)){
        return (Book) m;
            }
        }
        return null;
}



}
