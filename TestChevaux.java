class Cheval {
    private String nom;
    private String couleur;
    private int anneeNaissance;

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setCouleur(String couleur) {
        this.couleur = couleur;
    }

    public void setAnneeNaissance(int anneeNaissance) {
        this.anneeNaissance = anneeNaissance;
    }

    public String getNom() {
        return this.nom;
    }

    public String getCouleur() {
        return this.couleur;
    }

    public int getAnneeNaissance() {
        return this.anneeNaissance;
    }
}

class ChevalCourse extends Cheval {
    private int nombreCourses;

    public void setNombreCourses(int nombreCourses) {
        this.nombreCourses = nombreCourses;
    }

    public int getNombreCourses() {
        return this.nombreCourses;
    }
}

public class TestChevaux {
    public static void main(String[] args) {
        Cheval ch1 = new Cheval();
        ChevalCourse ch2 = new ChevalCourse();

        ch1.setNom("Malik");
        ch1.setCouleur("Brown");
        ch1.setAnneeNaissance(2010);

        System.out.println("Cheval 1 :");
        System.out.println("Nom : " + ch1.getNom());
        System.out.println("Couleur : " + ch1.getCouleur());
        System.out.println("Annee de naissance : " + ch1.getAnneeNaissance());

        ch2.setNom("Roy");
        ch2.setCouleur("Black");
        ch2.setAnneeNaissance(2012);
        ch2.setNombreCourses(10);

        System.out.println("\nCheval de course :");
        System.out.println("Nom : " + ch2.getNom());
        System.out.println("Couleur : " + ch2.getCouleur());
        System.out.println("Annee de naissance : " + ch2.getAnneeNaissance());
        System.out.println("Nombre de courses : " + ch2.getNombreCourses());
    }
}