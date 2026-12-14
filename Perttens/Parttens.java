

public class Parttens {

    public static void hollow_rectangle(int totalRow, int totalCol) {

        for (int i = 1; i <= totalRow; i++) {
            for (int j = 1; j <= totalCol; j++) {
                // check the condition of boundry
                if (i == 1 || i == totalRow || j == 1 || j == totalCol) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public static void half_pyramid(int n) {
        // Number of line height of a pyramid
        for (int i = 1; i <= n; i++) {
            // Spacec
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

            // Stars 
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }

    public static void inverted_half_pyramid_withNumber(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i + 1; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    public static void floydsTriangle(int n) {
        int counter = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(counter + " ");
                counter++;
            }
            System.out.println();
        }
    }

    public static void zero_one_Triangle(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                if ((i + j) % 2 == 0) {
                    System.out.print(" 1 ");
                } else {
                    System.out.print(" 0 ");
                }
            }
            System.out.println();
        }
    }

    public static void Butterfly(int n) {
        //first half
        for (int i = 1; i <= n; i++) {
            //stars -> i stars
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            //spases -> 2*(n-i) spases
            for (int j = 1; j <= 2 * (n - i); j++) {
                System.out.print(" ");
            }

            // starts -> i stars
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        //2nd half
        for (int i = n; i >= 1; i--) {
            //stars
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            for (int j = 1; j <= 2 * (n - i); j++) {
                System.out.print(" ");
            }

            // starts
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void Solid_Rhombus(int n) {
        for (int i = 1; i <= n; i++) {

            //spases
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

            //starts
            for (int j = 1; j <= n; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void hollow_rombosh(int n) {
        
        for (int i = n; i <= n; i++) {

            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= n; j++) {
                // check the condition of boundry
                if (i == 1 || i == n || j == 1 || j == n) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();

        }
    }

    public static void dimondPattern(int n) {
        //For First Half
        for (int i = 1; i <= n; i++) {
            // spases
            for (int j = 1; j <= (n - i); j++) {
                System.out.print(" ");
            }

            // Stars
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // For second Half
        for (int i = n; i >= 1; i--) {
            // spases
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }

            // Stars
            for (int j = 1; j <= (2 * i) - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        // hollow_rectangle(8, 6);
        // half_pyramid(4);
        // inverted_half_pyramid_withNumber(5);
        // floydsTriangle(5);
        // zero_one_Triangle(8);
        // Butterfly(10);
        // Solid_Rhombus(5);
        hollow_rombosh(5);
        // dimondPattern(5);


    }
}
