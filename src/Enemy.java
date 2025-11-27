public class Enemy extends Character {
    private static final int PATROL_DISTANCE = 4;
    private static final int ATTACK_DISTANCE = 1;
    private EnemyState state;
    private int patrolCounter = 0;

    public enum EnemyState {
        PATROL,
        CHASE,
        ATTACK
    }

    public Enemy(String name, int health, int x, int y) {
        super(name, health, x, y);
        this.attackPower = 15;
        this.state = EnemyState.PATROL;
    }

    /**
     * Основной метод обновления поведения врага
     */
    public void updateBehavior(Character hero, GameMap map) {
        if (!this.isAlive() || !hero.isAlive()) {
            return;
        }

        int distance = map.getDistance(hero.getX(), hero.getY(), this.x, this.y);

        // Определение состояния на основе дистанции
        if (distance <= ATTACK_DISTANCE) {
            state = EnemyState.ATTACK;
            attackHero(hero);
        } else if (distance <= PATROL_DISTANCE) {
            state = EnemyState.CHASE;
            chase(hero, map);
        } else {
            state = EnemyState.PATROL;
            patrol(map);
        }
    }

    /**
     * Режим патрулирования - случайное перемещение
     */
    private void patrol(GameMap map) {
        patrolCounter++;

        // Двигаемся каждые 2 тика для более медленного патруля
        if (patrolCounter % 2 == 0) {
            int direction = (int)(Math.random() * 4);

            switch(direction) {
                case 0: // Вверх
                    if (!move(-1, 0, map)) tryAlternativeMove(map);
                    break;
                case 1: // Вниз
                    if (!move(1, 0, map)) tryAlternativeMove(map);
                    break;
                case 2: // Влево
                    if (!move(0, -1, map)) tryAlternativeMove(map);
                    break;
                case 3: // Вправо
                    if (!move(0, 1, map)) tryAlternativeMove(map);
                    break;
            }
        }

        System.out.println(name + " патрулирует область [Режим: ПАТРУЛЬ]");
    }

    /**
     * Попытка альтернативного движения при столкновении с препятствием
     */
    private void tryAlternativeMove(GameMap map) {
        // Пробуем все 4 направления
        if (!move(1, 0, map)) {
            if (!move(-1, 0, map)) {
                if (!move(0, 1, map)) {
                    move(0, -1, map);
                }
            }
        }
    }

    /**
     * Режим погони за героем
     */
    private void chase(Character hero, GameMap map) {
        int dx = Integer.compare(hero.getX(), this.x);
        int dy = Integer.compare(hero.getY(), this.y);

        // Пытаемся двигаться по оси с большей разницей
        boolean moved = false;

        if (Math.abs(hero.getX() - this.x) > Math.abs(hero.getY() - this.y)) {
            // Сначала по X
            moved = move(dx, 0, map);
            if (!moved) {
                moved = move(0, dy, map);
            }
        } else {
            // Сначала по Y
            moved = move(0, dy, map);
            if (!moved) {
                moved = move(dx, 0, map);
            }
        }

        if (moved) {
            System.out.println(name + " преследует героя! [Режим: ПОГОНЯ]");
        } else {
            System.out.println(name + " не может приблизиться - препятствие!");
        }
    }

    /**
     * Режим атаки героя
     */
    private void attackHero(Character hero) {
        System.out.println(name + " рядом с героем! [Режим: АТАКА]");
        this.attack(hero);
    }

    /**
     * Получение текущего состояния врага
     */
    public EnemyState getState() {
        return state;
    }

    /**
     * Расширенный статус врага
     */
    @Override
    public String getStatus() {
        return String.format("%s: HP[%d/%d] Позиция(%d,%d) Состояние[%s]",
                name, health, maxHealth, x, y, state);
    }
}