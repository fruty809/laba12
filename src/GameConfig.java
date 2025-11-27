

public class GameConfig {
    // Размеры карты
    public static final int MAP_WIDTH = 10;
    public static final int MAP_HEIGHT = 10;

    // Параметры героя
    public static final int HERO_INITIAL_HEALTH = 100;
    public static final int HERO_INITIAL_X = 0;
    public static final int HERO_INITIAL_Y = 0;
    public static final int HERO_ATTACK_POWER = 10;

    // Параметры врага
    public static final int ENEMY_INITIAL_HEALTH = 50;
    public static final int ENEMY_INITIAL_X = 9;
    public static final int ENEMY_INITIAL_Y = 9;
    public static final int ENEMY_ATTACK_POWER = 15;

    // Параметры AI
    public static final int AI_PATROL_DISTANCE = 4;
    public static final int AI_ATTACK_DISTANCE = 1;
    public static final int AI_PATROL_SPEED = 2; // движение каждые N тиков

    // Параметры игры
    public static final int HEAL_AMOUNT = 20;
    public static final int GAME_TICK_DELAY = 500; // миллисекунды

    // Символы карты
    public static final char SYMBOL_EMPTY = '.';
    public static final char SYMBOL_WALL = '#';
    public static final char SYMBOL_HERO = 'H';
    public static final char SYMBOL_ENEMY = 'E';

    // Позиции стен (можно вынести в отдельный файл конфигурации)
    public static final int[][] WALL_POSITIONS = {
            // Горизонтальная стена сверху
            {2, 2}, {2, 3}, {2, 4}, {2, 5}, {2, 6}, {2, 7},
            // Вертикальная стена слева
            {4, 3}, {5, 3}, {6, 3}, {7, 3},
            // Вертикальная стена справа
            {2, 7}, {3, 7}, {4, 7}, {5, 7},
            // Отдельные препятствия
            {5, 5}, {8, 6}
    };

    /**
     * Вывод информации о конфигурации
     */
    public static void displayConfig() {
        System.out.println("=== КОНФИГУРАЦИЯ ИГРЫ ===");
        System.out.println("Размер карты: " + MAP_WIDTH + "x" + MAP_HEIGHT);
        System.out.println("Здоровье героя: " + HERO_INITIAL_HEALTH);
        System.out.println("Здоровье врага: " + ENEMY_INITIAL_HEALTH);
        System.out.println("Урон героя: " + HERO_ATTACK_POWER);
        System.out.println("Урон врага: " + ENEMY_ATTACK_POWER);
        System.out.println("Дистанция патруля: " + AI_PATROL_DISTANCE);
        System.out.println("Дистанция атаки: " + AI_ATTACK_DISTANCE);
        System.out.println("=".repeat(30));
    }
}