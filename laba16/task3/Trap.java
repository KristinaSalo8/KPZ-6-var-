package task3_visitor;

/** ConcreteElement: пастка. */
public class Trap implements GameObject {
    private final String name;
    private boolean active = true;

    public Trap(String name) { this.name = name; }

    public String getName() { return name; }

    public boolean isActive() { return active; }

    public void trigger() { active = false; }

    @Override public void accept(GameVisitor v) { v.visitTrap(this); }

    @Override public String describe() { return "Пастка «" + name + "» (" + (active ? "активна" : "спрацювала") + ")"; }
}
