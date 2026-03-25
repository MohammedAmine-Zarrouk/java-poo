import java.util.Scanner;

public class TestEtudiant {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Etudiant et1 = new Etudiant("Ahmed", "Ali");
        Etudiant et2 = new Etudiant("Karim", "Chadli", 12345);
        Etudiant et3 = new Etudiant(et2);

        System.out.println("Affichage des trois etudiants :");
        et1.afficher();
        et2.afficher();
        et3.afficher();

        System.out.println("\nSaisir les notes de l'etudiant 1 :");
        double n1 = sc.nextDouble();
        double n2 = sc.nextDouble();
        double n3 = sc.nextDouble();
        Etudiant e1 = new Etudiant("A", "B", 1, n1, n2, n3);
        System.out.println("Moyenne etudiant 1 = " + e1.moyenne());

        System.out.println("\nSaisir les notes de l'etudiant 2 :");
        n1 = sc.nextDouble();
        n2 = sc.nextDouble();
        n3 = sc.nextDouble();
        Etudiant e2 = new Etudiant("C", "D", 2, n1, n2, n3);
        System.out.println("Moyenne etudiant 2 = " + e2.moyenne());

        System.out.println("\nSaisir les notes de l'etudiant 3 :");
        n1 = sc.nextDouble();
        n2 = sc.nextDouble();
        n3 = sc.nextDouble();
        Etudiant e3 = new Etudiant("E", "F", 3, n1, n2, n3);
        System.out.println("Moyenne etudiant 3 = " + e3.moyenne());

        sc.close();
    }
}