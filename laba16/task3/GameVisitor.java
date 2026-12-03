package task3_visitor;

/** Visitor: операція над ігровими об'єктами - окрема логіка для кожного типу. */
public interface GameVisitor {
    String getName();

    void visitPlayer(Player player);

    void visitMonster(Monster monster);

    void visitMerchant(Merchant merchant);

    void visitChest(Chest chest);

    void visitTrap(Trap trap);
}
