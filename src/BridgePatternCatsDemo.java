import cats.Cat;
import cats.HomeCat;
import cats.WildCat;
import behaviors.*;

public class BridgePatternCatsDemo {
    public static void main(String[] args) {
        CatBehavior playful = new PlayfulBehavior();
        CatBehavior aggressive = new AggressiveBehavior();
        CatBehavior lazy = new LazyBehavior();

        Cat homekitty = new HomeCat("Maha", playful);
        Cat wildlion = new WildCat("Leo", aggressive);

        homekitty.display();
        homekitty.performAction();

        wildlion.display();
        wildlion.performAction();

        System.out.println("Changing Mahas behavior...");
        homekitty.setBehavior(lazy);
        homekitty.performAction();
    }
}
