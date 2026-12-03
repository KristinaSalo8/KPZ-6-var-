package task3_visitor;

import common.Logger;

/** ConcreteVisitor: обробка вибуху - кожен тип реагує по-різному. */
public class ExplosionVisitor implements GameVisitor {
    private final int damage;

    public ExplosionVisitor(int damage) { this.damage = damage; }

    @Override public String getName() { return "Вибух"; }

    @Override public void visitPlayer(Player p) {
        p.takeDamage(damage);
        Logger.log(getName(), p.getName() + " (гравець): -" + damage + " HP, лишилось " + p.getHp());
    }

    @Override public void visitMonster(Monster m) {
        m.takeDamage(damage);
        Logger.log(getName(), m.getName() + " (монстр): -" + damage + " HP, лишилось " + m.getHp());
    }

    @Override public void visitMerchant(Merchant m) {
        m.flee();
        Logger.log(getName(), m.getName() + " (торговець): тікає");
    }

    @Override public void visitChest(Chest c) {
        c.open();
        Logger.log(getName(), "Скриня «" + c.getName() + "»: вибухом відкрито");
    }

    @Override public void visitTrap(Trap t) {
        t.trigger();
        Logger.log(getName(), "Пастка «" + t.getName() + "»: спрацювала від вибуху");
    }
}
