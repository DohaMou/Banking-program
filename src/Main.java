import java.util.Scanner;

public class Main {

    // On déclare le scanner en dehors du main pour qu'il soit accessible par toutes les méthodes
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        double balance = 0;
        boolean isRunning = true;
        int choice;

        while (isRunning) {
            System.out.println("******************");
            System.out.println("PROGRAMME BANCAIRE");
            System.out.println("******************");
            System.out.println("1. Afficher le solde");
            System.out.println("2. Déposer de l'argent");
            System.out.println("3. Retirer de l'argent");
            System.out.println("4. Quitter");
            System.out.println("******************");

            System.out.print("Entrez votre choix (1-4) : ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> showBalance(balance);
                case 2 -> balance += deposit();
                case 3 -> balance -= withdraw(balance);
                case 4 -> isRunning = false;
                default -> System.out.println("Choix invalide !");
            }
        }

        System.out.println("******************");
        System.out.println("Merci d'avoir utilisé nos services !");
        System.out.println("******************");

        scanner.close();
    }

    // Méthode pour afficher le solde avec formatage à 2 décimales
    static void showBalance(double balance) {
        System.out.println("******************");
        System.out.printf("Votre solde actuel est de : %.2f€\n", balance);
    }

    // Méthode pour effectuer un dépôt
    static double deposit() {
        System.out.print("Entrez le montant à déposer : ");
        double amount = scanner.nextDouble();

        if (amount < 0) {
            System.out.println("Le montant ne peut pas être négatif.");
            return 0;
        } else {
            return amount;
        }
    }

    // Méthode pour effectuer un retrait
    static double withdraw(double balance) {
        System.out.print("Entrez le montant à retirer : ");
        double amount = scanner.nextDouble();

        if (amount > balance) {
            System.out.println("Fonds insuffisants !");
            return 0;
        } else if (amount < 0) {
            System.out.println("Le montant ne peut pas être négatif.");
            return 0;
        } else {
            return amount;
        }
    }
}