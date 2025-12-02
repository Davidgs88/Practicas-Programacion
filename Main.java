import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Pon un numero");
        int n = sc.nextInt();
        int i = 1;

        while (i <= n) {
            int j = 1;

            while (j <= n) {
                System.out.print(i);
                j++;
            }

            System.out.println();
            i++;
        }

    }

        }


