package cats;

import behaviors.CatBehavior;

public class HomeCat extends Cat {
    public HomeCat(String name, CatBehavior behavior) {
        super(name, behavior);
    }

    @Override
    public void display() {
        System.out.println("home cat named " + name);
    }
}
