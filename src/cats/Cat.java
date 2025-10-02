package cats;

import behaviors.CatBehavior;

public abstract class Cat {
    protected CatBehavior behavior;
    protected String name;

    public Cat(String name, CatBehavior behavior) {
        this.name = name;
        this.behavior = behavior;
    }

    public abstract void display();

    public void performAction() {
        behavior.act(name);
    }

    public void setBehavior(CatBehavior newBehavior) {
        this.behavior = newBehavior;
    }
}
