import java.util.ArrayList;
import java.util.List;

public class User {
    private String  userName;
    private  String email;
    private List<Media>purchaseMedia;
     private  List  <Media> shoppingCart;

    public  User( String userName , String email, List<Media>purchaseMedia,List<Media>shoppingCart){
        this.userName= userName;
        this.email=email;
        this.purchaseMedia=new ArrayList<>();
        this.shoppingCart=new ArrayList<>();
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Media> getPurchaseMedia() {
        return purchaseMedia;
    }

    public void setPurchaseMedia(List<Media> purchaseMedia) {
        this.purchaseMedia = purchaseMedia;
    }

    public List<Media> getShoppingCart() {
        return shoppingCart;
    }

    public void setShoppingCart(List<Media> shoppingCart) {
        this.shoppingCart = shoppingCart;
    }

    public  void addToCart(Media media ){
            shoppingCart.add(media);
        System.out.println(media.getTitle() +" is add to cart");
    }
public  void  removeFromCart (Media media ){
        if (shoppingCart.remove(media)){
            System.out.println(media.getTitle()+" remove from cart");
        }else {
            System.out.println(media.getTitle()+" is not found ");
        }
}

public  void checkout(){
        if (shoppingCart.isEmpty()){
            System.out.println(" the cart is empty ");

        }

      List<Media>  elementPurchased=new ArrayList<>();
        for (Media me : shoppingCart){
            if (me instanceof  Book) {
                Book book = (Book) me;
                if (book.getStock() > 0) {
                    book.purchase(this);
                    elementPurchased.add(me);
                } else {
                    System.out.println("out of stock: " + book.getTitle());
                }
            }else {
                elementPurchased.add(me);
            }

        }
purchaseMedia.addAll(elementPurchased);
        shoppingCart.clear();
    System.out.println("checkout complete you have " + elementPurchased.size() + " items");

}






}
