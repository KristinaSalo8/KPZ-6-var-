package task2;

/** ConcreteIterator: лише предмети для продажу (для торговця). */
public class ForSaleIterator extends AllItemsIterator {
    public ForSaleIterator(Container root) { super(root); }

    @Override protected boolean accepts(Item item) { return item.isForSale(); }
}
