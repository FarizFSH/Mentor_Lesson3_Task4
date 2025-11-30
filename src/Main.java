import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Izlediyiniz filme 1-10 araliginda reytinq deyeri verin");

        int reytinq = sc.nextInt();

            if (reytinq >= 1 && reytinq <= 4) {
            System.out.println("Çox pis qiymətləndirmə. Niyə belə bəyənmədiniz?");
        } else if (reytinq >= 5 && reytinq <=7) {
            System.out.println("Orta qiymətləndirmə. Daha yaxşı filmlər tapaq!");
        } else if (reytinq >= 8 && reytinq <= 10) {
            System.out.println("Əla seçim! Bu filmi dostlarınıza tövsiyə etdiyinizə əmin olun.");
        } else  {
            System.out.println("Reytinq 1 ilə 10 arasında olmalıdır. Xahiş edirəm yenidən yoxlayın.");
            return;
        }

        System.out.println("Janr seçin:");
        System.out.println("1 - Sci-Fi");
        System.out.println("2 - Drama");
        System.out.println("3 - Komediya");
        System.out.println("4 - Qorxu");

        // 4) Janr seçimi
        System.out.print("Seçiminiz:");
        int janr = sc.nextInt();

        switch (janr) {
            case 1:
                System.out.println("Tövsiyə edilən film: Inception");
                break;
            case 2:
                System.out.println("Tövsiyə edilən film: The Shawshank Redemption");
                break;
            case 3:
                System.out.println("Tövsiyə edilən film: The Mask");
                break;
            case 4:
                System.out.println("Tövsiyə edilən film: The Conjuring");
                break;
                default:
                    System.out.println("Yanlis secim etdiniz.");
        }
                sc.close();
    }
}