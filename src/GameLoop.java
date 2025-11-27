import java.util.Scanner;

public class GameLoop {
    private static GameMap map;
    private static Character hero;
    private static Enemy enemy;
    private static Scanner scanner;
    private static int tickCounter = 0;

    public static void main(String[] args) {
        initGame();
        gameLoop();
        scanner.close();
    }

    /**
     * Инициализация игры
     */
    private static void initGame() {
        map = new GameMap();
        hero = new Character("Герой", 100, 0, 0);
        enemy = new Enemy("Гоблин", 50, 9, 9);
        scanner = new Scanner(System.in);

        System.out.println("╔════════════════════════════════════════════════════╗");
        System.out.println("║         ИГРА: ГЕРОЙ ПРОТИВ ГОБЛИНА                ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
        System.out.println("\nУправление:");
        System.out.println("  w - вверх");
        System.out.println("  s - вниз");
        System.out.println("  a - влево");
        System.out.println("  d - вправо");
        System.out.println("  h - восстановить здоровье (20 HP)");
        System.out.println("  q - выход из игры");
        System.out.println("\nЛегенда карты:");
        System.out.println("  H - Герой");
        System.out.println("  E - Враг (Гоблин)");
        System.out.println("  # - Стена");
        System.out.println("  . - Свободная клетка");
        System.out.println("\n" + "=".repeat(50));
    }

    /**
     * Основной игровой цикл
     */
    private static void gameLoop() {
        while (hero.isAlive() && enemy.isAlive()) {
            tickCounter++;

            System.out.println("\n" + "=".repeat(50));
            System.out.println("ХОД #" + tickCounter);
            System.out.println("=".repeat(50));

            // Отрисовка карты
            map.draw(hero.getX(), hero.getY(), enemy.getX(), enemy.getY());

            // Статус персонажей
            System.out.println("\n" + hero.getStatus());
            System.out.println(enemy.getStatus());

            // Расстояние между героем и врагом
            int distance = map.getDistance(hero.getX(), hero.getY(),
                    enemy.getX(), enemy.getY());
            System.out.println("Расстояние до врага: " + distance + " клеток");

            // Ход игрока
            System.out.print("\nВаш ход (w/a/s/d/h/q): ");
            String input = scanner.nextLine().trim().toLowerCase();

            if (input.equals("q")) {
                System.out.println("Вы вышли из игры.");
                break;
            }

            processPlayerInput(input);

            // Проверка условий победы/поражения
            if (!enemy.isAlive()) {
                gameOver(true);
                break;
            }

            // Ход врага
            System.out.println("\n--- Ход врага ---");
            enemy.updateBehavior(hero, map);

            if (!hero.isAlive()) {
                gameOver(false);
                break;
            }

            // Небольшая задержка для читаемости
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * Обработка ввода игрока
     */
    private static void processPlayerInput(String input) {
        boolean moved = false;

        switch (input) {
            case "w":
                moved = hero.move(-1, 0, map);
                break;
            case "s":
                moved = hero.move(1, 0, map);
                break;
            case "a":
                moved = hero.move(0, -1, map);
                break;
            case "d":
                moved = hero.move(0, 1, map);
                break;
            case "h":
                hero.heal(20);
                return;
            default:
                System.out.println("Неизвестная команда!");
                return;
        }

        if (moved) {
            System.out.println("Герой переместился.");

            // Проверка на столкновение с врагом
            if (hero.getX() == enemy.getX() && hero.getY() == enemy.getY()) {
                System.out.println("Столкновение с врагом!");
                hero.attack(enemy);
            }
        } else {
            System.out.println("Невозможно переместиться - препятствие!");
        }
    }

    /**
     * Завершение игры
     */
    private static void gameOver(boolean victory) {
        System.out.println("\n" + "=".repeat(50));
        if (victory) {
            System.out.println("╔════════════════════════════════════════════════════╗");
            System.out.println("║              ПОБЕДА! ВЫ ПОБЕДИЛИ!                 ║");
            System.out.println("╚════════════════════════════════════════════════════╝");
            System.out.println("Вы одолели гоблина за " + tickCounter + " ходов!");
        } else {
            System.out.println("╔════════════════════════════════════════════════════╗");
            System.out.println("║            ПОРАЖЕНИЕ! ВЫ ПОГИБЛИ!                 ║");
            System.out.println("╚════════════════════════════════════════════════════╝");
            System.out.println("Герой пал в бою на " + tickCounter + " ходу.");
        }
        System.out.println("=".repeat(50));
    }
}