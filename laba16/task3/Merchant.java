package task3_visitor;

/** ConcreteElement: торговець. */
public class Merchant implements GameObject {
    private final String name;
    private boolean present = true;

    public Merchant(String name) { this.name = name; }

    public String getName() { return name; }

    public boolean isPresent() { return present; }

    public void flee() { present = false; }

    @Override public void accept(GameVisitor v) { v.visitMerchant(this); }

    @Override public String describe() { return "Торговець " + name + (present ? " (на місці)" : " (втік)"); }
}
