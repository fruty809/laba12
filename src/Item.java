public class Item {
    private String name;
    private ItemType type;
    private int value;
    private int x;
    private int y;
    private boolean collected;

    public enum ItemType {
        HEALTH_POTION,    // Зелье здоровья
        WEAPON,           // Оружие (увеличение урона)
        ARMOR,            // Броня (увеличение максимального HP)
        KEY               // Ключ (для открытия дверей)
    }

    public Item(String name, ItemType type, int value, int x, int y) {
        this.name = name;
        this.type = type;
        this.value = value;
        this.x = x;
        this.y = y;
        this.collected = false;
    }

    /**
     * Применение предмета к персонажу
     */
    public void apply(Character character) {
        if (collected) {
            System.out.println("Предмет уже использован!");
            return;
        }

        switch (type) {
            case HEALTH_POTION:
                character.heal(value);
                System.out.println(character.getName() + " использовал " + name + "!");
                break;
            case WEAPON:
                // Увеличение урона (требует расширения класса Character)
                System.out.println(character.getName() + " получил " + name + "! Урон увеличен!");
                break;
            case ARMOR:
                // Увеличение максимального здоровья
                System.out.println(character.getName() + " надел " + name + "! Защита увеличена!");
                break;
            case KEY:
                System.out.println(character.getName() + " получил " + name + "!");
                break;
        }

        collected = true;
    }

    // Геттеры
    public String getName() {
        return name;
    }

    public ItemType getType() {
        return type;
    }

    public int getValue() {
        return value;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public boolean isCollected() {
        return collected;
    }

    /**
     * Получение символа для отображения на карте
     */
    public char getSymbol() {
        switch (type) {
            case HEALTH_POTION:
                return 'P';
            case WEAPON:
                return 'W';
            case ARMOR:
                return 'A';
            case KEY:
                return 'K';
            default:
                return 'I';
        }
    }
}