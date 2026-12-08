package semester1.practice05;

import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

public class Practice05 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        // 1
        {
            int[] numbers = new int[5];
            for (int i = 0; i < numbers.length; i++) {
                System.out.print(numbers[i] + (i < numbers.length - 1 ? " " : ""));
            }
            System.out.println();
            numbers[0] = 10;
            numbers[2] = 30;
            numbers[numbers.length - 1] = 50;
            System.out.println(Arrays.toString(numbers));
        }

        // 2
        {
            String[] days = {"Понеділок", "Вівторок", "Середа", "Четвер", "П'ятниця", "Субота", "Неділя"};
            System.out.println("Кількість днів: " + days.length);
            System.out.println("Перший день: " + days[0] + ", Останній день: " + days[days.length - 1]);
            days[5] = "Вихідний (Сб)";
            days[6] = "Вихідний (Нд)";
            System.out.println(Arrays.toString(days));
        }

        // 3
        {
            double[] prices = {120.50, 45.00, 890.99, 15.30, 420.00};
            System.out.println(Arrays.toString(prices));
            prices[2] = prices[2] * 0.8;
            System.out.println(Arrays.toString(prices));
        }

        // 4
        {
            int n = sc.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = i + 1;
            }
            System.out.println(Arrays.toString(arr));
        }

        // 5
        {
            int[] arr = {4, 8, 15, 16, 23, 42};
            for (int i = arr.length - 1; i >= 0; i--) {
                System.out.print(arr[i] + (i > 0 ? ", " : ""));
            }
            System.out.println();
        }

        // 6
        {
            int[] powers = new int[10];
            powers[0] = 1;
            for (int i = 1; i < powers.length; i++) {
                powers[i] = powers[i - 1] * 2;
            }
            System.out.println(Arrays.toString(powers));
        }

        // 7
        {
            int[] original = {3, 7, 1, 9, 4};
            int[] copy = new int[original.length];
            for (int i = 0; i < original.length; i++) {
                copy[i] = original[i];
            }
            copy[0] = 999;
            System.out.println("original: " + Arrays.toString(original));
            System.out.println("copy: " + Arrays.toString(copy));
        }

        // 8
        {
            int[] grades = {95, 84, 70, 99, 65, 88, 92};
            int sum = 0;
            for (int g : grades) {
                sum += g;
            }
            double avg = (double) sum / grades.length;
            System.out.println("Сума: " + sum + ", Середній бал: " + avg);
        }

        // 9
        {
            int[] temps = {18, 21, 15, 24, 13, 27, 20};
            int min = temps[0];
            int max = temps[0];
            int minIdx = 0;
            int maxIdx = 0;
            for (int i = 1; i < temps.length; i++) {
                if (temps[i] < min) {
                    min = temps[i];
                    minIdx = i;
                }
                if (temps[i] > max) {
                    max = temps[i];
                    maxIdx = i;
                }
            }
            System.out.println("Мінімум: " + min + " (індекс " + minIdx + "), Максимум: " + max + " (індекс " + maxIdx + ")");
        }

        // 10
        {
            int[] data = {12, -5, 0, 43, -19, 0, -2, 8, 0, 15};
            int pos = 0, neg = 0, zeros = 0;
            for (int x : data) {
                if (x > 0) pos++;
                else if (x < 0) neg++;
                else zeros++;
            }
            System.out.println("Додатних: " + pos + ", Від'ємних: " + neg + ", Нульових: " + zeros);
        }

        // 11
        {
            int[] nums = {11, 24, 7, 18, 33, 42, 9, 16, 5, 28};
            int evenCount = 0;
            int oddSum = 0;
            for (int x : nums) {
                if (x % 2 == 0) {
                    evenCount++;
                } else {
                    oddSum += x;
                }
            }
            System.out.println("Парних: " + evenCount + ", Сума непарних: " + oddSum);
        }

        // 12
        {
            int[] students = {1042, 2031, 3055, 4018, 5099};
            int target = sc.nextInt();
            int foundIdx = -1;
            for (int i = 0; i < students.length; i++) {
                if (students[i] == target) {
                    foundIdx = i;
                    break;
                }
            }
            if (foundIdx != -1) {
                System.out.println("Знайдено на позиції: " + foundIdx);
            } else {
                System.out.println("Студента з таким номером не знайдено");
            }
        }

        // 13
        {
            int[] rolls = {3, 6, 2, 6, 1, 4, 6, 5, 2, 6};
            int target = sc.nextInt();
            int count = 0;
            for (int r : rolls) {
                if (r == target) count++;
            }
            System.out.println("Кількість випадінь: " + count);
        }

        // 14
        {
            int[] salaries = {18000, 25000, 32000, 15000, 41000, 29000};
            int sum = 0;
            for (int s : salaries) sum += s;
            double avg = (double) sum / salaries.length;
            for (int s : salaries) {
                if (s > avg) {
                    System.out.print(s + " ");
                }
            }
            System.out.println();
        }

        // 15
        {
            double[] prices = {42.5, 41.8, 44.1, 40.9, 43.6, 45.0};
            double min = prices[0];
            double max = prices[0];
            for (int i = 1; i < prices.length; i++) {
                if (prices[i] < min) min = prices[i];
                if (prices[i] > max) max = prices[i];
            }
            System.out.printf("Розмах: %.2f%n", max - min);
        }

        // 16
        {
            String[] cities = {"Київ", "Львів", "Харків", "Одеса", "Дніпро"};
            for (String city : cities) {
                System.out.println("Ласкаво просимо до міста " + city + "!");
            }
        }

        // 17
        {
            double[] salaries = {20000.0, 25000.0, 18000.0, 30000.0};
            for (int i = 0; i < salaries.length; i++) {
                salaries[i] *= 1.10;
            }
            System.out.println(Arrays.toString(salaries));
        }

        // 18
        {
            int[] arr = {1, 2, 3, 4, 5, 6};
            for (int i = 0; i < arr.length / 2; i++) {
                int temp = arr[i];
                arr[i] = arr[arr.length - 1 - i];
                arr[arr.length - 1 - i] = temp;
            }
            System.out.println(Arrays.toString(arr));
        }

        // 19
        {
            int[] base = {2, 4, 6, 8, 10};
            int[] squares = new int[base.length];
            for (int i = 0; i < base.length; i++) {
                squares[i] = base[i] * base[i];
            }
            System.out.println(Arrays.toString(base));
            System.out.println(Arrays.toString(squares));
        }

        // 20
        {
            int[] arr = {2, 5, 8, 12, 19};
            boolean isSorted = true;
            for (int i = 0; i < arr.length - 1; i++) {
                if (arr[i] > arr[i + 1]) {
                    isSorted = false;
                    break;
                }
            }
            System.out.println("Відсортовано за зростанням: " + isSorted);
        }

        // 21
        {
            int[] a = {1, 2, 3};
            int[] b = {4, 5, 6, 7};
            int[] c = new int[a.length + b.length];
            for (int i = 0; i < a.length; i++) {
                c[i] = a[i];
            }
            for (int i = 0; i < b.length; i++) {
                c[a.length + i] = b[i];
            }
            System.out.println(Arrays.toString(c));
        }

        // 22
        {
            int[] test = {45, 12, 89, 3, 27};
            System.out.println(Arrays.toString(test));
            Arrays.sort(test);
            System.out.println(Arrays.toString(test));
            Arrays.fill(test, -1);
            System.out.println(Arrays.toString(test));
        }

        // 23
        {
            int[][] table = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
            };
            for (int r = 0; r < table.length; r++) {
                for (int c = 0; c < table[r].length; c++) {
                    System.out.print(table[r][c] + "\t");
                }
                System.out.println();
            }
        }

        // 24
        {
            int[][] matrix = {
                {10, 20, 30, 40},
                {50, 60, 70, 80}
            };
            int rCount = matrix.length;
            int cCount = matrix[0].length;
            System.out.println("Рядків: " + rCount);
            System.out.println("Стовпчиків: " + cCount);
            System.out.println("Кути: " + matrix[0][0] + ", " + matrix[0][cCount - 1] + ", " + matrix[rCount - 1][0] + ", " + matrix[rCount - 1][cCount - 1]);
        }

        // 25
        {
            int[][] grid = new int[3][4];
            int counter = 1;
            for (int r = 0; r < grid.length; r++) {
                for (int c = 0; c < grid[r].length; c++) {
                    grid[r][c] = counter++;
                    System.out.print(grid[r][c] + "\t");
                }
                System.out.println();
            }
        }

        // 26
        {
            int[][] randomGrid = new int[4][3];
            for (int r = 0; r < randomGrid.length; r++) {
                for (int c = 0; c < randomGrid[r].length; c++) {
                    randomGrid[r][c] = (int) (Math.random() * 90) + 10;
                }
            }
            System.out.println(Arrays.deepToString(randomGrid));
            for (int r = 0; r < randomGrid.length; r++) {
                for (int c = 0; c < randomGrid[r].length; c++) {
                    System.out.print(randomGrid[r][c] + "\t");
                }
                System.out.println();
            }
        }

        // 27
        {
            int[][] multTable = new int[9][9];
            for (int i = 0; i < multTable.length; i++) {
                for (int j = 0; j < multTable[i].length; j++) {
                    multTable[i][j] = (i + 1) * (j + 1);
                    System.out.printf("%4d", multTable[i][j]);
                }
                System.out.println();
            }
        }

        // 28
        {
            int[][] id = new int[5][5];
            for (int r = 0; r < id.length; r++) {
                for (int c = 0; c < id[r].length; c++) {
                    id[r][c] = (r == c) ? 1 : 0;
                    System.out.print(id[r][c] + " ");
                }
                System.out.println();
            }
        }

        // 29
        {
            int[][] m = new int[4][4];
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    m[r][c] = 1;
                }
            }
            for (int c = 0; c < 4; c++) {
                m[1][c] = 0;
            }
            for (int r = 0; r < 4; r++) {
                m[r][2] = 7;
            }
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    System.out.print(m[r][c] + " ");
                }
                System.out.println();
            }
        }

        // 30
        {
            int[][] m = {
                {2, 4, 6},
                {8, 10, 12},
                {14, 16, 18}
            };
            int sum = 0;
            int count = m.length * m[0].length;
            for (int r = 0; r < m.length; r++) {
                for (int c = 0; c < m[r].length; c++) {
                    sum += m[r][c];
                }
            }
            double avg = (double) sum / count;
            System.out.println("Сума: " + sum + ", Елементів: " + count + ", Середнє: " + avg);
        }

        // 31
        {
            int[][] m = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12}
            };
            int[] rowSums = new int[3];
            for (int r = 0; r < m.length; r++) {
                int s = 0;
                for (int c = 0; c < m[r].length; c++) {
                    s += m[r][c];
                }
                rowSums[r] = s;
                System.out.println("Рядок " + r + ": сума = " + rowSums[r]);
            }
        }

        // 32
        {
            int[][] m = {
                {3, 1, 4},
                {2, 5, 6},
                {7, 8, 9}
            };
            int[] colSums = new int[3];
            for (int c = 0; c < m[0].length; c++) {
                int s = 0;
                for (int r = 0; r < m.length; r++) {
                    s += m[r][c];
                }
                colSums[c] = s;
            }
            System.out.println(Arrays.toString(colSums));
        }

        // 33
        {
            int[][] m = {
                {-10, 25, -3, 8},
                {14, -50, 99, 12},
                {0, 41, -7, 33}
            };
            int max = m[0][0];
            int maxR = 0, maxC = 0;
            for (int r = 0; r < m.length; r++) {
                for (int c = 0; c < m[r].length; c++) {
                    if (m[r][c] > max) {
                        max = m[r][c];
                        maxR = r;
                        maxC = c;
                    }
                }
            }
            System.out.println("Максимум: " + max + " у комірці [" + maxR + ", " + maxC + "]");
        }

        // 34
        {
            int[][] m = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12},
                {13, 14, 15, 16}
            };
            int mainSum = 0;
            int antiSum = 0;
            for (int i = 0; i < m.length; i++) {
                mainSum += m[i][i];
                antiSum += m[i][m.length - 1 - i];
            }
            System.out.println("Головна: " + mainSum + ", Побічна: " + antiSum);
            if (mainSum > antiSum) System.out.println("Головна більша");
            else if (antiSum > mainSum) System.out.println("Побічна більша");
            else System.out.println("Суми рівні");
        }

        // 35
        {
            int[][] m = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
            };
            int[][] transposed = new int[3][3];
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    transposed[j][i] = m[i][j];
                }
            }
            for (int i = 0; i < 3; i++) {
                System.out.println(Arrays.toString(m[i]) + "  ->  " + Arrays.toString(transposed[i]));
            }
        }

        // 36
        {
            int[][] ladder = new int[4][];
            for (int i = 0; i < ladder.length; i++) {
                ladder[i] = new int[i + 1];
                for (int j = 0; j < ladder[i].length; j++) {
                    ladder[i][j] = i;
                    System.out.print(ladder[i][j] + " ");
                }
                System.out.println();
            }
        }

        // 37
        {
            String[] dayNames = {"Понеділок", "Вівторок", "Середа", "Четвер", "П'ятниця"};
            String[][] weekSchedule = new String[5][];
            weekSchedule[0] = new String[]{"Вища математика", "Основи програмування", "Фізика"};
            weekSchedule[1] = new String[]{"Англійська мова", "Історія України"};
            weekSchedule[2] = new String[]{"Основи програмування", "Основи програмування", "Бази даних", "Фізвиховання"};
            weekSchedule[3] = new String[]{"Дискретна математика"};
            weekSchedule[4] = new String[]{"Філософія", "Основи алгоритмізації", "Практикум"};

            for (int i = 0; i < weekSchedule.length; i++) {
                System.out.println(dayNames[i] + " (" + weekSchedule[i].length + " пар): " + Arrays.toString(weekSchedule[i]));
            }
        }

        // 38
        {
            int[][] pascal = new int[5][];
            for (int i = 0; i < pascal.length; i++) {
                pascal[i] = new int[i + 1];
                pascal[i][0] = 1;
                pascal[i][i] = 1;
                for (int j = 1; j < i; j++) {
                    pascal[i][j] = pascal[i - 1][j - 1] + pascal[i - 1][j];
                }
                for (int j = 0; j < pascal[i].length; j++) {
                    System.out.print(pascal[i][j] + " ");
                }
                System.out.println();
            }
        }

        // 39
        {
            int[][][] cube = new int[3][3][3];
            for (int x = 0; x < 3; x++) {
                System.out.println("--- Шар " + x + " ---");
                for (int y = 0; y < 3; y++) {
                    for (int z = 0; z < 3; z++) {
                        cube[x][y][z] = x + y + z;
                        System.out.print(cube[x][y][z] + " ");
                    }
                    System.out.println();
                }
            }
        }

        // 40
        {
            String[] cities = {"Київ", "Львів", "Одеса"};
            double[][][] weather = {
                { {14.0, 7.0}, {15.5, 8.0}, {13.0, 6.5}, {16.0, 9.0}, {17.2, 8.5}, {15.0, 7.2}, {14.5, 6.0} },
                { {12.0, 5.5}, {13.0, 6.0}, {11.5, 4.2}, {14.0, 6.5}, {15.0, 7.0}, {13.5, 5.8}, {12.5, 4.9} },
                { {17.0, 10.5}, {18.0, 11.0}, {16.5, 9.8}, {19.0, 12.0}, {18.5, 11.2}, {17.5, 10.0}, {16.0, 9.5} }
            };
            double coldestNight = weather[0][0][1];
            for (int c = 0; c < weather.length; c++) {
                double daySum = 0.0;
                for (int d = 0; d < weather[c].length; d++) {
                    daySum += weather[c][d][0];
                    if (weather[c][d][1] < coldestNight) {
                        coldestNight = weather[c][d][1];
                    }
                }
                double avgDay = daySum / weather[c].length;
                System.out.printf("%s: середня денна = %.2f%n", cities[c], avgDay);
            }
            System.out.println("Найхолодніша ніч: " + coldestNight);
        }

        sc.close();
    }
}
```[cite: 9]