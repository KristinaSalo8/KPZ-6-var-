package task3_visitor;

/** ConcreteElement: гравець. */
public class Player implements GameObject {
    private final String name;
    private int hp;

    public Player(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    public String getName() { return name; }

    public int getHp() { return hp; }

    public void takeDamage(int damage) { hp = Math.max(0, hp - damage); }

    @Override public void accept(GameVisitor v) { v.visitPlayer(this); }

    @Override public String describe() { return "Гравець " + name + " (HP " + hp + ")"; }
}
