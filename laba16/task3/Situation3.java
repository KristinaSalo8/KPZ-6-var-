package task3_visitor;

import common.Logger;

public class Situation3 {
    public static void run() {
        Location forest = new Location("Чорний ліс")
                .add(new Player("Ярослав", 100)).add(new Player("Олена", 90))
                .add(new Monster("Вовк", 80)).add(new Monster("Ведмідь", 120))
                .add(new Merchant("Мирон"))
                .add(new Chest("Старий дуб")).add(new Chest("Під каменем"))
                .add(new Trap("Вовча яма"));

        // 1. Вибух: різна реакція кожного типу, один прохід по локації
        System.out.println("Стан ДО вибуху:");
        forest.printState();
        forest.accept(new ExplosionVisitor(30));
        System.out.println("Стан ПІСЛЯ вибуху:");
        forest.printState();

        // 2. Статистика по тій самій локації
        System.out.println();
        StatisticsVisitor stats = new StatisticsVisitor();
        forest.accept(stats);
        stats.report();

        // 3. Нова операція «збереження стану світу» - одним класом
        System.out.println();
        WorldSaveVisitor save = new WorldSaveVisitor();
        forest.accept(save);
        Logger.log(save.getName(), "Збережено записів: " + save.size());
    }
}
