package task3_visitor;

/** ConcreteElement: скриня. */
public class Chest implements GameObject {
    private final String name;
    private boolean opened;

    public Chest(String name) { this.name = name; }

    public String getName() { return name; }

    public boolean isOpened() { return opened; }

    public void open() { opened = true; }

    @Override public void accept(GameVisitor v) { v.visitChest(this); }

    @Override public String describe() { return "Скриня «" + name + "» (" + (opened ? "відкрита" : "закрита") + ")"; }
}
