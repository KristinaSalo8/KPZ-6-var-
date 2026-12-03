package task3_visitor;

/** ConcreteElement: монстр. */
public class Monster implements GameObject {
    private final String name;
    private int hp;

    public Monster(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    public String getName() { return name; }

    public int getHp() { return hp; }

    public void takeDamage(int damage) { hp = Math.max(0, hp - damage); }

    @Override public void accept(GameVisitor v) { v.visitMonster(this); }

    @Override public String describe() { return "Монстр " + name + " (HP " + hp + ")"; }
}
