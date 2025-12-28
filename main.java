public class main {
    public static void main(String[] args) {
        int size = 10;
        for (int i = 0; i < size; i++) 
        {
            for (int k = size; k > i; k--) {
                System.out.print(" ");
            }
            for (int j = 0; j < i; j++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println("Happy New Year 2026!");
    }
}

