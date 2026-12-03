package task3_visitor;

/** Element: об'єкт на локації. Структура типів стабільна - нові операції додаються через Visitor. */
public interface GameObject {
    void accept(GameVisitor visitor);

    String describe();
}
