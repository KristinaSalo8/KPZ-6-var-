package task3_visitor;

import common.Logger;

/** ConcreteVisitor: підрахунок статистики. */
public class StatisticsVisitor implements GameVisitor {
    private int players, monsters, merchantsPresent, chestsOpened, trapsActive, totalHp;

    @Override public String getName() { return "Статистика"; }

    @Override public void visitPlayer(Player p) {
        players++;
        totalHp += p.getHp();
    }

    @Override public void visitMonster(Monster m) {
        monsters++;
        totalHp += m.getHp();
    }

    @Override public void visitMerchant(Merchant m) {
        if (m.isPresent()) merchantsPresent++;
    }

    @Override public void visitChest(Chest c) {
        if (c.isOpened()) chestsOpened++;
    }

    @Override public void visitTrap(Trap t) {
        if (t.isActive()) trapsActive++;
    }

    public void report() {
        Logger.log(getName(), "Гравців " + players + ", монстрів " + monsters + ", сумарне HP " + totalHp
                + "; торговців на місці " + merchantsPresent + ", відкритих скринь " + chestsOpened
                + ", активних пасток " + trapsActive);
    }
}
