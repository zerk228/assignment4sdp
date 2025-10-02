package behaviors;

public class AggressiveBehavior implements CatBehavior {
    @Override
    public void act(String catName) {
        System.out.println(catName + " is hissing");
    }
}