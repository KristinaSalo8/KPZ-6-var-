package task2;

/** Предмет інвентарю - лист дерева */
public class Item implements InventoryNode {
    private final String name;
    private final boolean forSale;
    private final boolean quest;

    public Item(String name, boolean forSale, boolean quest) {
        this.name = name;
        this.forSale = forSale;
        this.quest = quest;
    }

    @Override public String getName() { return name; }

    public boolean isForSale() { return forSale; }

    public boolean isQuest() { return quest; }
}
