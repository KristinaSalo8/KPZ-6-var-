package task2;
import common.Logger;
import java.util.Iterator;
public class Situation2 {
    public static void run() {
        Container pocket = new Container("Кишеня")
                .add(new Item("Квітка Півночі", false, true))
                .add(new Item("Кремінь", false, false));
        Container pouch = new Container("Мішечок")
                .add(new Item("Срібна руда", true, false))
                .add(new Item("Печатка гільдії", false, true));
        Container chest = new Container("Скриня")
                .add(new Item("Золота корона", true, false))
                .add(new Item("Карта підземелля", false, true));
        Container root = new Container("Інвентар")
                .add(new Container("Основна сумка")
                        .add(new Item("Меч", false, false))
                        .add(new Item("Зілля лікування", true, false))
                        .add(new Item("Шкіра вовка", true, false))
                        .add(pocket))
                .add(new Container("Додаткова сумка")
                        .add(new Item("Лук", false, false))
                        .add(new Item("Лист старости", false, true))
                        .add(pouch))
                .add(new Container("Банківське сховище").add(chest));
        Inventory inventory = new Inventory(root);
        // 1. Усі предмети, включно з вкладеними контейнерами
        Iterator<Item> all = inventory.allItems();
        while (all.hasNext()) Logger.log("Інтерфейс", "Предмет: " + all.next().getName());
        // 2. Лише предмети для продажу
        System.out.println();
        Iterator<Item> sale = inventory.forSaleItems();
        while (sale.hasNext()) Logger.log("Торговець", "На продаж: " + sale.next().getName());
        // 3. Квестові предмети і одночасно інший обхід тієї ж колекції
        System.out.println();
        Iterator<Item> quest = inventory.questItems();
        Iterator<Item> other = inventory.allItems();
        while (quest.hasNext() || other.hasNext()) {
            if (quest.hasNext()) Logger.log("Система квестів", "Квестовий предмет: " + quest.next().getName());
            if (other.hasNext()) Logger.log("Інтерфейс (інший обхід)", "Предмет: " + other.next().getName());
        }
    }
}
