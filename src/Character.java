public class Character {
    protected int x;
    protected int y;
    protected int health;
    protected int maxHealth;
    protected String name;
    protected int attackPower;

    public Character(String name, int health, int x, int y) {
        this.name = name;
        this.health = health;
        this.maxHealth = health;
        this.x = x;
        this.y = y;
        this.attackPower = 10;
    }

    /**
     * Попытка переместиться на dx, dy
     * @return true если перемещение успешно
     */
    public boolean move(int dx, int dy, GameMap map) {
        int newX = x + dx;
        int newY = y + dy;

        if (map.isWalkable(newX, newY)) {
            x = newX;
            y = newY;
            return true;
        }
        return false;
    }

    /**
     * Получение урона
     */
    public void takeDamage(int dmg) {
        health -= dmg;
        if (health < 0) health = 0;

        System.out.println(name + " получил урон: " + dmg + ". Здоровье: " + health + "/" + maxHealth);
    }

    /**
     * Лечение персонажа
     */
    public void heal(int amount) {
        health += amount;
        if (health > maxHealth) health = maxHealth;

        System.out.println(name + " восстановил здоровье: +" + amount + ". Здоровье: " + health + "/" + maxHealth);
    }

    /**
     * Проверка жив ли персонаж
     */
    public boolean isAlive() {
        return health > 0;
    }

    /**
     * Атака другого персонажа
     */
    public void attack(Character target) {
        if (this.isAlive() && target.isAlive()) {
            System.out.println(name + " атакует " + target.name + "!");
            target.takeDamage(attackPower);
        }
    }

    // Геттеры
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    /**
     * Получение статуса персонажа
     */
    public String getStatus() {
        return String.format("%s: HP[%d/%d] Позиция(%d,%d)",
                name, health, maxHealth, x, y);
    }
}