package cats;

import behaviors.CatBehavior;

public class WildCat extends Cat {
    public WildCat(String name, CatBehavior behavior) {
        super(name, behavior);
    }

    @Override
    public void display() {
        System.out.println("wild cat named " + name);
    }
}