package tp4;

public class TestBanque {
    public static void main(String[] args) {

        Compte[] comptes = new Compte[4];

        comptes[0] = new CompteCourant("C1", "Asma", 1000, 500);
        comptes[1] = new CompteEpargne("E1", "hiba", 2000, 0.05);
        comptes[2] = new ComptePremium("P1", "Amina", 3000, 1000);
        comptes[3] = new CompteCourant("C2", "nora", 500, 300);

        for (Compte c : comptes) {
            c.deposer(200);
            c.retirer(400);
            c.afficher();
            System.out.println("---------------");
        }
        System.out.println("Comptes Epargne :");

        for (Compte c : comptes) {
            if (c instanceof CompteEpargne) {
                c.afficher();
            }
        }
    }
}
