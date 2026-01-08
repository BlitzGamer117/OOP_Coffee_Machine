package OOP.Coffee_code;
import java.util.ArrayList;
import java.util.Scanner;

public class CoffeeMachine {
    private static Scanner scanner = new Scanner(System.in);

    // Налични ресурси в машината
    private double currentBeans;
    private double currentWater;
    private double currentMilk;
    private double currentSugar;

    // Максимален капацитет на контейнерите
    private final double maxBeans;
    private final double maxWater;
    private final double maxMilk;
    private final double maxSugar;

    // Пари и Монети (Евро)
    private final double[] coinValues = {2.00, 1.00, 0.50, 0.20, 0.10, 0.05};
    private int[] coinsCount;

    // Списък с видовете напитки
    private ArrayList<Coffee> coffeeList;

    // Конструктор за настройка на машината
    public CoffeeMachine(double startBeans, double maxBeans,
                         double startWater, double maxWater,
                         double startMilk, double maxMilk,
                         double startSugar, double maxSugar,
                         int[] startCoins,
                         ArrayList<Coffee> coffeeList) {
        this.currentBeans = startBeans;
        this.maxBeans = maxBeans;
        this.currentWater = startWater;
        this.maxWater = maxWater;
        this.currentMilk = startMilk;
        this.maxMilk = maxMilk;
        this.currentSugar = startSugar;
        this.maxSugar = maxSugar;
        this.coinsCount = startCoins;
        this.coffeeList = coffeeList;
    }

    //Основен метод за покупка
    public void buyCoffee(String coffeeName, double moneyGiven) {
        Coffee selectedCoffee = null;
        for (Coffee c : coffeeList) {
            if (c.getType().equalsIgnoreCase(coffeeName)) {
                selectedCoffee = c;
                break;
            }
        }

        if (selectedCoffee == null) {
            System.out.println("Грешка: Не предлагаме такова кафе.");
            return;
        }

        // 2. Питаме за захар
        int sugarDose = askForSugar();
        double sugarNeeded = sugarDose * 5.0; // 1 доза = 5 грама

        // 3. Проверка дали имаме продукти (вода, кафе и т.н.)
        if (!checkIngredients(selectedCoffee, sugarNeeded)) {
            return;
        }

        // 4. Проверка дали парите стигат
        if (moneyGiven < selectedCoffee.getCost()) {
            System.out.printf("Недостатъчна сума. Цена: %.2f, дадени: %.2f%n", selectedCoffee.getCost(), moneyGiven);
            return;
        }

        // 5. Смятане на ресто (Грийди алгоритъм)
        double changeNeeded = moneyGiven - selectedCoffee.getCost();

        // Опит да сметнем рестото с наличните монети
        double[][] changeToReturn = calculateChange(changeNeeded);

        if (changeToReturn == null) {
            System.out.println("Грешка: Машината няма дребни за ресто. Връщаме ви парите.");
            return;
        }

        // 6. Ако всичко е наред - правим кафето
        makeTheCoffee(selectedCoffee, sugarNeeded);
        System.out.println("Приготвяне на " + selectedCoffee.getType() + "... Готово!");

        // 7. Връщаме рестото на клиента
        printChange(changeToReturn);
    }

    //Помощни методи

    // Метод за проверка на продуктите
    private boolean checkIngredients(Coffee c, double sugarNeeded) {
        if (currentBeans < c.getBeansGram()) {
            System.out.println("Няма достатъчно кафе на зърна.");
            return false;
        }
        if (currentWater < c.getWaterMl()) {
            System.out.println("Няма достатъчно вода.");
            return false;
        }
        if (currentMilk < c.getMilkMl()) {
            System.out.println("Няма достатъчно мляко.");
            return false;
        }
        if (currentSugar < sugarNeeded) {
            System.out.println("Няма достатъчно захар.");
            return false;
        }
        return true;
    }

    // Метод, който намалява количествата
    private void makeTheCoffee(Coffee c, double sugarUsed) {
        this.currentBeans -= c.getBeansGram();
        this.currentWater -= c.getWaterMl();
        this.currentMilk -= c.getMilkMl();
        this.currentSugar -= sugarUsed;
    }

    //Грийди алгоритъм за ресто
    private double[][] calculateChange(double targetChange) {
        // Ред 0 пази стойността на монетата, Ред 1 пази бройката
        double[][] result = new double[2][coinValues.length];
        int[] tempStock = coinsCount.clone(); // Копие на касичката за проба

        // Закръгляне до 2 знака, за да няма грешки (напр. 0.0999999)!!!!!
        targetChange = Math.round(targetChange * 100.0) / 100.0;

        for (int i = 0; i < coinValues.length; i++) {
            result[0][i] = coinValues[i];

            if (targetChange <= 0) break; // Ако сме върнали всичко, спираме

            double coinVal = coinValues[i];
            int available = tempStock[i];

            // Грийди логика: Взимаме колкото се може повече от най-голямата монета
            int needed = (int) (targetChange / coinVal);
            int toTake = Math.min(needed, available); // Взимаме по-малкото от нужно и налично

            if (toTake > 0) {
                result[1][i] = toTake;
                tempStock[i] -= toTake;
                targetChange -= (toTake * coinVal);
                targetChange = Math.round(targetChange * 100.0) / 100.0; // Пак закръгляме
            }
        }

        // Ако след всичко още имаме дълг, значи нямаме точни монети
        if (targetChange > 0.001) {
            return null;
        }

        this.coinsCount = tempStock;
        return result;
    }

    // Принтиране на рестото
    private void printChange(double[][] changeData) {
        double total = 0;
        System.out.println("--- Вашето Ресто ---");
        for (int i = 0; i < changeData[0].length; i++) {
            int count = (int) changeData[1][i];
            if (count > 0) {
                System.out.printf("%d броя по %.2f евро%n", count, changeData[0][i]);
                total += count * changeData[0][i];
            }
        }
        if (total == 0) System.out.println("Няма ресто.");
        else System.out.printf("Общо ресто: %.2f евро%n", total);
        System.out.println("--------------------");
    }

    // Питане за захар
    private int askForSugar() {
        System.out.println("Изберете захар (1 до 5) или 0 за без захар:");
        if (scanner.hasNextInt()) {
            int val = scanner.nextInt();
            if (val < 0) return 0;
            if (val > 5) return 5;
            return val;
        }
        scanner.nextLine(); // Чистене на буфера при грешка
        return 0;
    }

    // Метод за добавяне на ново кафе
    public void addCoffeeType(String name, int beans, int milk, int water, double price) {
        this.coffeeList.add(new Coffee(name, price, beans, milk, water));
    }

    // Връща целия списък (за принтиране в main)
    public ArrayList<Coffee> getCoffeeList() { return coffeeList; }
}