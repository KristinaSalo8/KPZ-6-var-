package task2;

/** ConcreteIterator: лише квестові предмети (для системи квестів) */
public class QuestItemsIterator extends AllItemsIterator {
    public QuestItemsIterator(Container root) { super(root); }

    @Override protected boolean accepts(Item item) { return item.isQuest(); }
}
