package behaviors;

public class LazyBehavior implements CatBehavior {
    @Override
    public void act(String catName) {
        System.out.println(catName + " is sleeping");
    }
}