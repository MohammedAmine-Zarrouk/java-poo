public class Etudiant {
    private String nom;
    private String prenom;
    private int cne;
    private double note1;
    private double note2;
    private double note3;

    public Etudiant(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
    }

    public Etudiant(String nom, String prenom, int cne) {
        this(nom, prenom);
        this.cne = cne;
    }

    public Etudiant(Etudiant e) {
        this.nom = e.nom;
        this.prenom = e.prenom;
        this.cne = e.cne;
        this.note1 = e.note1;
        this.note2 = e.note2;
        this.note3 = e.note3;
    }

    public Etudiant(String nom, String prenom, int cne, double note1, double note2, double note3) {
        this(nom, prenom, cne);
        this.note1 = note1;
        this.note2 = note2;
        this.note3 = note3;
    }

    public double moyenne() {
        return (note1 + note2 + note3) / 3;
    }

    public void afficher() {
        System.out.println("Nom : " + nom + ", Prenom : " + prenom + ", CNE : " + cne);
    }
}