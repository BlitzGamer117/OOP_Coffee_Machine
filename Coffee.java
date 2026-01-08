package OOP.Coffee_code;
public class Coffee {
    // Основни характеристики на напитката
    private String type;
    private double cost;
    private int beansGram;
    private int milkMl;
    private int waterMl;

    // Конструктор:
    public Coffee(String type, double cost, int beansGram, int milkMl, int waterMl) {
        this.type = type;
        this.cost = cost;
        this.beansGram = beansGram;
        this.milkMl = milkMl;
        this.waterMl = waterMl;
    }

    // Гетъри
    public String getType() { return type; }

    public double getCost() { return cost; }

    public int getBeansGram() { return beansGram; }

    public int getMilkMl() { return milkMl; }

    public int getWaterMl() { return waterMl; }

    @Override
    public String toString() {
        return type + " | Цена: " + cost + " евро";
    }
}