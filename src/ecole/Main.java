package ecole;
public class Main {
    public static void main(String[] args) {
        Etudiant e1 = new Etudiant(
            "Ahmed", "Oueslati", "ahmed.oueslatiinfo@isgb.ucar.tn", "E001");
        Etudiant e2 = new Etudiant(
            "Ali", "Ben Salah", "ali.bensalah@isgb.ucar.tn", "E002");
        e1.ajouterNote(15);
        e1.ajouterNote(17);
        e1.ajouterNote(14);
        e2.ajouterNote(12);
        e2.ajouterNote(16);
        Enseignant p1 = new Enseignant(
            "Mohamed", "Hajji", "mohamed@isgb.ucar.tn",
            "Informatique", 20);
        Enseignant p2 = new Enseignant(
            "Sami", "Trabelsi", "sami@isgb.ucar.tn",
            "Mathematiques", 18);
        Personne[] personnes = {e1, e2, p1, p2};
        for (Personne p : personnes) {
            System.out.println("----------------------");
            p.afficherInfos();
        }
    }
}