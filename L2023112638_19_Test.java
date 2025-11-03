import java.util.Scanner;

public class L2023112638_19_Test {
    
    /**
     * 测试用例设计总体原则：
     * 1. 等价类划分原则：根据生命游戏的规则划分等价类
     * 2. 边界值分析：测试边界情况
     * 3. 路径覆盖：覆盖所有可能的规则路径
     */
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== 生命游戏单元测试 ===");
        System.out.println("请选择测试模式：");
        System.out.println("1. 自动运行预设测试用例");
        System.out.println("2. 交互式测试（自定义输入）");
        System.out.print("请输入选择（1或2）: ");
        
        int choice = scanner.nextInt();
        
        if (choice == 1) {
            runPresetTests();
        } else if (choice == 2) {
            runInteractiveTest(scanner);
        } else {
            System.out.println("无效选择，运行预设测试");
            runPresetTests();
        }
        
        scanner.close();
        System.out.println("=== 所有测试完成 ===");
    }
    
    /**
     * 运行预设测试用例
     */
    public static void runPresetTests() {
        testStandardCase1();
        testStandardCase2();
        testLiveCellDiesFromLoneliness();
        testDeadCellComesToLife();
        testSingleCellBoard();
    }
    
    /**
     * 交互式测试：用户自定义输入
     */
    public static void runInteractiveTest(Scanner scanner) {
        System.out.println("\n=== 交互式测试模式 ===");
        
        // 输入行数和列数
        System.out.print("请输入网格的行数: ");
        int rows = scanner.nextInt();
        System.out.print("请输入网格的列数: ");
        int cols = scanner.nextInt();
        
        // 输入初始网格
        int[][] board = new int[rows][cols];
        System.out.println("请输入初始网格（0表示死细胞，1表示活细胞）:");
        
        for (int i = 0; i < rows; i++) {
            System.out.print("第 " + (i + 1) + " 行（" + cols + "个数字，用空格分隔）: ");
            for (int j = 0; j < cols; j++) {
                board[i][j] = scanner.nextInt();
            }
        }
        
        // 显示初始状态
        System.out.println("\n初始网格状态:");
        printBoard(board);
        
        // 执行生命游戏演化
        Solution solution = new Solution();
        solution.gameOfLife(board);
        
        // 显示结果
        System.out.println("演化一次后的网格状态:");
        printBoard(board);
        
        // 询问是否继续测试
        System.out.print("\n是否继续测试？(y/n): ");
        String continueTest = scanner.next();
        if (continueTest.equalsIgnoreCase("y")) {
            runInteractiveTest(scanner);
        }
    }
    
    /**
     * 测试目的：验证题目示例1
     * 测试用例：标准测试用例1
     */
    public static void testStandardCase1() {
        System.out.println("\n--- 测试标准用例1 ---");
        Solution solution = new Solution();
        
        int[][] board = {
            {0, 1, 0},
            {0, 0, 1},
            {1, 1, 1},
            {0, 0, 0}
        };
        
        int[][] expected = {
            {0, 0, 0},
            {1, 0, 1},
            {0, 1, 1},
            {0, 1, 0}
        };
        
        System.out.println("初始状态:");
        printBoard(board);
        
        solution.gameOfLife(board);
        
        System.out.println("实际结果:");
        printBoard(board);
        System.out.println("期望结果:");
        printBoard(expected);
        
        boolean passed = compareBoards(board, expected);
        System.out.println("测试结果: " + (passed ? "通过" : "失败"));
    }
    
    /**
     * 测试目的：验证题目示例2
     * 测试用例：标准测试用例2
     */
    public static void testStandardCase2() {
        System.out.println("\n--- 测试标准用例2 ---");
        Solution solution = new Solution();
        
        int[][] board = {
            {1, 1},
            {1, 0}
        };
        
        int[][] expected = {
            {1, 1},
            {1, 1}
        };
        
        System.out.println("初始状态:");
        printBoard(board);
        
        solution.gameOfLife(board);
        
        System.out.println("实际结果:");
        printBoard(board);
        System.out.println("期望结果:");
        printBoard(expected);
        
        boolean passed = compareBoards(board, expected);
        System.out.println("测试结果: " + (passed ? "通过" : "失败"));
    }
    
    /**
     * 测试目的：验证活细胞孤独死亡规则
     * 测试用例：孤立的活细胞
     */
    public static void testLiveCellDiesFromLoneliness() {
        System.out.println("\n--- 测试孤独死亡规则 ---");
        Solution solution = new Solution();
        
        int[][] board = {
            {0, 0, 0},
            {0, 1, 0},
            {0, 0, 0}
        };
        
        int[][] expected = {
            {0, 0, 0},
            {0, 0, 0},
            {0, 0, 0}
        };
        
        solution.gameOfLife(board);
        boolean passed = compareBoards(board, expected);
        System.out.println("孤独死亡测试: " + (passed ? "通过" : "失败"));
    }
    
    /**
     * 测试目的：验证死细胞复活规则
     * 测试用例：死细胞周围有3个活细胞
     */
    public static void testDeadCellComesToLife() {
        System.out.println("\n--- 测试复活规则 ---");
        Solution solution = new Solution();
        
        int[][] board = {
            {1, 1, 0},
            {1, 0, 0},
            {0, 0, 0}
        };
        
        int[][] expected = {
            {1, 1, 0},
            {1, 1, 0},
            {0, 0, 0}
        };
        
        solution.gameOfLife(board);
        boolean passed = compareBoards(board, expected);
        System.out.println("复活规则测试: " + (passed ? "通过" : "失败"));
    }
    
    /**
     * 测试目的：验证单细胞网格
     * 测试用例：1x1网格边界情况
     */
    public static void testSingleCellBoard() {
        System.out.println("\n--- 测试单细胞网格 ---");
        Solution solution = new Solution();
        
        int[][] board = {{1}};
        int[][] expected = {{0}};
        
        solution.gameOfLife(board);
        boolean passed = compareBoards(board, expected);
        System.out.println("单细胞网格测试: " + (passed ? "通过" : "失败"));
    }
    
    // 辅助方法：打印棋盘
    public static void printBoard(int[][] board) {
        System.out.println("┌" + "─".repeat(board[0].length * 2 + 1) + "┐");
        for (int i = 0; i < board.length; i++) {
            System.out.print("│ ");
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] == 1) {
                    System.out.print("■ "); // 活细胞用实心方块表示
                } else {
                    System.out.print("□ "); // 死细胞用空心方块表示
                }
            }
            System.out.println("│");
        }
        System.out.println("└" + "─".repeat(board[0].length * 2 + 1) + "┘");
        
        // 同时输出数字格式（便于复制）
        System.out.print("数字格式: ");
        for (int i = 0; i < board.length; i++) {
            System.out.print("{");
            for (int j = 0; j < board[i].length; j++) {
                System.out.print(board[i][j]);
                if (j < board[i].length - 1) System.out.print(", ");
            }
            System.out.print("}");
            if (i < board.length - 1) System.out.print(", ");
        }
        System.out.println();
    }
    
    // 辅助方法：比较两个棋盘是否相同
    public static boolean compareBoards(int[][] board1, int[][] board2) {
        if (board1.length != board2.length) return false;
        
        for (int i = 0; i < board1.length; i++) {
            if (board1[i].length != board2[i].length) return false;
            for (int j = 0; j < board1[i].length; j++) {
                if (board1[i][j] != board2[i][j]) return false;
            }
        }
        return true;
    }
}
