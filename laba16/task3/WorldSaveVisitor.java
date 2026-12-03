package task3_visitor;

import common.Logger;
import java.util.ArrayList;
import java.util.List;

/** Нова операція «збереження стану світу» - один клас, класи об'єктів не змінюються. */
public class WorldSaveVisitor implements GameVisitor {
    private final List<String> snapshot = new ArrayList<>();

    @Override public String getName() { return "Збереження світу"; }

    private void save(String line) {
        snapshot.add(line);
        Logger.log(getName(), "Записано: " + line);
    }

    @Override public void visitPlayer(Player p) { save("PLAYER;" + p.getName() + ";hp=" + p.getHp()); }

    @Override public void visitMonster(Monster m) { save("MONSTER;" + m.getName() + ";hp=" + m.getHp()); }

    @Override public void visitMerchant(Merchant m) { save("MERCHANT;" + m.getName() + ";present=" + m.isPresent()); }

    @Override public void visitChest(Chest c) { save("CHEST;" + c.getName() + ";opened=" + c.isOpened()); }

    @Override public void visitTrap(Trap t) { save("TRAP;" + t.getName() + ";active=" + t.isActive()); }

    public int size() { return snapshot.size(); }
}
