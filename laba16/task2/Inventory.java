package task2;

import java.util.Iterator;

/** Aggregate: інвентар. Точка входу ігрових модулів. Видає ітератори - модулі не знають, як він влаштований усередині */
public class Inventory {
    private final Container root;

    public Inventory(Container root) { this.root = root; }

    public Iterator<Item> allItems() { return new AllItemsIterator(root); }

    public Iterator<Item> forSaleItems() { return new ForSaleIterator(root); }

    public Iterator<Item> questItems() { return new QuestItemsIterator(root); }
}
