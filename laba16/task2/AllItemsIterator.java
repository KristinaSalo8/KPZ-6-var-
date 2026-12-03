package task2;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/** ConcreteIterator: обхід усіх предметів у глибину, включно з вкладеними контейнерами*/
public class AllItemsIterator implements Iterator<Item> {
    private final Deque<Iterator<InventoryNode>> stack = new ArrayDeque<>(); // власний стек ітераторів для обходу дерева
    private Item next;

    public AllItemsIterator(Container root) {
        stack.push(root.getChildren().iterator());
        advance();
    }
    /** Який предмет пропускати і його пошук */
    protected boolean accepts(Item item) { return true; }

    private void advance() {
        next = null;
        while (!stack.isEmpty()) {
            Iterator<InventoryNode> it = stack.peek();
            if (!it.hasNext()) {
                stack.pop();
                continue;
            }
            InventoryNode node = it.next();
            if (node instanceof Container) {
                stack.push(((Container) node).getChildren().iterator());
            } else if (accepts((Item) node)) {
                next = (Item) node;
                return;
            }
        }
    }
    @Override public boolean hasNext() { return next != null; }

    @Override public Item next() {
        if (next == null) throw new NoSuchElementException();
        Item current = next;
        advance();
        return current;
    }
}
