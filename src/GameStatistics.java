public class GameStatistics {
    private int totalTurns;
    private int heroMoves;
    private int enemyMoves;
    private int damageDealt;
    private int damageTaken;
    private int itemsCollected;
    private long startTime;
    private long endTime;

    public GameStatistics() {
        this.totalTurns = 0;
        this.heroMoves = 0;
        this.enemyMoves = 0;
        this.damageDealt = 0;
        this.damageTaken = 0;
        this.itemsCollected = 0;
        this.startTime = System.currentTimeMillis();
    }

    /**
     * Увеличение счётчика ходов
     */
    public void incrementTurn() {
        totalTurns++;
    }

    /**
     * Регистрация перемещения героя
     */
    public void recordHeroMove() {
        heroMoves++;
    }

    /**
     * Регистрация перемещения врага
     */
    public void recordEnemyMove() {
        enemyMoves++;
    }

    /**
     * Регистрация нанесённого урона
     */
    public void recordDamageDealt(int damage) {
        damageDealt += damage;
    }

    /**
     * Регистрация полученного урона
     */
    public void recordDamageTaken(int damage) {
        damageTaken += damage;
    }

    /**
     * Регистрация собранного предмета
     */
    public void recordItemCollected() {
        itemsCollected++;
    }

    /**
     * Завершение игры
     */
    public void endGame() {
        endTime = System.currentTimeMillis();
    }

    /**
     * Получение времени игры в секундах
     */
    public long getGameDuration() {
        long duration = (endTime > 0 ? endTime : System.currentTimeMillis()) - startTime;
        return duration / 1000;
    }

    /**
     * Вывод статистики игры
     */
    public void displayStatistics() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║              СТАТИСТИКА ИГРЫ                      ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
        System.out.println("Всего ходов: " + totalTurns);
        System.out.println("Перемещений героя: " + heroMoves);
        System.out.println("Перемещений врага: " + enemyMoves);
        System.out.println("Урона нанесено: " + damageDealt);
        System.out.println("Урона получено: " + damageTaken);
        System.out.println("Предметов собрано: " + itemsCollected);
        System.out.println("Время игры: " + getGameDuration() + " секунд");
        System.out.println("Средняя эффективность: " + calculateEfficiency() + "%");
        System.out.println("=".repeat(50));
    }

    /**
     * Расчёт эффективности игрока
     * (соотношение нанесённого урона к полученному)
     */
    private int calculateEfficiency() {
        if (damageTaken == 0) return 100;
        return Math.min(100, (damageDealt * 100) / (damageTaken + damageDealt));
    }

    // Геттеры
    public int getTotalTurns() {
        return totalTurns;
    }

    public int getHeroMoves() {
        return heroMoves;
    }

    public int getDamageDealt() {
        return damageDealt;
    }

    public int getDamageTaken() {
        return damageTaken;
    }
}