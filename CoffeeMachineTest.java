package OOP.Coffee_code;
import java.util.ArrayList;

public class CoffeeMachineTest {
    public static void main(String[] args) {
        // 1. Настройка на монетите в машината (Начален капитал)
        int[] initialCoins = {10, 20, 50, 50, 50, 50};

        // 2. Зареждане на резервоарите
        double startBeans = 1500;
        double startWater = 5000;
        double startMilk = 2000;
        double startSugar = 1000;

        // 3. Създаване на списък с напитки
        ArrayList<Coffee> myCoffees = new ArrayList<>();
        myCoffees.add(new Coffee("Espresso", 1.20, 18, 0, 30));
        myCoffees.add(new Coffee("Cappuccino", 2.40, 18, 150, 30));
        myCoffees.add(new Coffee("Latte", 2.80, 18, 200, 30));
        myCoffees.add(new Coffee("Americano", 1.50, 18, 0, 120));
        // ЗА НЯКОГА: Трябва да се добавят още(напр. Горещ шоколад за което трябва да се добавят още съставки)

        // 4. Включване на машината
        CoffeeMachine machine = new CoffeeMachine(
                startBeans, 2000,   // Кафе (текущо/макс)
                startWater, 8000,   // Вода
                startMilk, 3000,    // Мляко
                startSugar, 2000,   // Захар
                initialCoins,
                myCoffees
        );

        //ТЕСТВАНЕ НА МАШИНАТА

        System.out.println("Какво желаете: ");
        for(Coffee c : machine.getCoffeeList()){
            System.out.println(c);
        }
        System.out.println();

        // Сценарий 1: Купуваме Еспресо (1.20) с монета от 2 евро
        System.out.println("Клиент избира: Espresso");
        System.out.println("Пъха монета: 2.00 евро");
        machine.buyCoffee("Espresso", 2.00);

        System.out.println("\n----------------------------------\n");

        // Сценарий 2: Купуваме Лате (2.80) с 5 евро
        System.out.println("Клиент избира: Latte");
        System.out.println("Пъха банкнота: 5.00 евро");
        machine.buyCoffee("Latte", 5.00);

        // Сценарий 3: Добавяне на ново кафе по време на работа
        System.out.println("\nДобавяме нова напитка: Mocha...");
        machine.addCoffeeType("Mocha", 20, 40, 100, 3.50);

        // Сценарий 4: Опит за покупка на новата напитка с точна сума
        System.out.println("Клиент избира: Mocha");
        System.out.println("Пъха точно: 3.50 евро");
        machine.buyCoffee("Mocha", 3.50);
    }
}