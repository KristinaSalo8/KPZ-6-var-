package task2;

import java.util.ArrayList;
import java.util.List;

/** Контейнер - вузол дерева, у якому можуть бути інші контейнери */
public class Container implements InventoryNode {
    private final String name;
    private final List<InventoryNode> children = new ArrayList<>();

    public Container(String name) { this.name = name; }

    public Container add(InventoryNode node) {
        children.add(node);
        return this;
    }

    public List<InventoryNode> getChildren() { return children; }

    @Override public String getName() { return name; }
}
