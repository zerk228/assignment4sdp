package behaviors;

public class PlayfulBehavior implements CatBehavior {
    @Override
    public void act(String catName) {
        System.out.println(catName + " is playing");
    }
}
