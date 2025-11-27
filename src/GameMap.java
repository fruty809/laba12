public class GameMap {
    private char[][] map = new char[10][10];
    private static final char EMPTY = '.';
    private static final char WALL = '#';

    public GameMap() {
        // Инициализация пустой карты
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                map[i][j] = EMPTY;
            }
        }

        // Добавление препятствий (стен)
        createWalls();
    }

    /**
     * Создание стен на карте для усложнения игрового процесса
     */
    private void createWalls() {
        // Горизонтальная стена сверху
        for (int j = 2; j <= 7; j++) {
            map[2][j] = WALL;
        }

        // Вертикальная стена слева
        for (int i = 4; i <= 7; i++) {
            map[i][3] = WALL;
        }

        // Вертикальная стена справа
        for (int i = 2; i <= 5; i++) {
            map[i][7] = WALL;
        }

        // Отдельные препятствия
        map[5][5] = WALL;
        map[8][6] = WALL;
    }

    /**
     * Проверка, находится ли позиция внутри карты
     */
    public boolean isInside(int x, int y) {
        return x >= 0 && x < 10 && y >= 0 && y < 10;
    }

    /**
     * Проверка, доступна ли клетка для перемещения
     */
    public boolean isWalkable(int x, int y) {
        return isInside(x, y) && map[x][y] != WALL;
    }

    /**
     * Отрисовка карты с позициями героя и врага
     */
    public void draw(int heroX, int heroY, int enemyX, int enemyY) {
        System.out.println("  0 1 2 3 4 5 6 7 8 9");
        for (int i = 0; i < 10; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < 10; j++) {
                if (i == heroX && j == heroY) {
                    System.out.print("H ");
                } else if (i == enemyX && j == enemyY) {
                    System.out.print("E ");
                } else if (map[i][j] == WALL) {
                    System.out.print("# ");
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
    }

    /**
     * Получение расстояния между двумя точками (Manhattan distance)
     */
    public int getDistance(int x1, int y1, int x2, int y2) {
        return Math.abs(x1 - x2) + Math.abs(y1 - y2);
    }
}