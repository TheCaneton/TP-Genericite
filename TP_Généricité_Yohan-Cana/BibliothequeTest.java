import java.util.*;
import java.util.function.Predicate;

public class BibliothequeTest {

    public static <T> void afficherListe(List<T> liste) {
        for (T e : liste) {
            System.out.println(e);
        }
    }

    public static <T> List<T> filtrer(List<T> liste, Predicate<T> critere) {
        List<T> res = new ArrayList<>();
        for (T e : liste) {
            if (critere.test(e)) {
                res.add(e);
            }
        }
        return res;
    }

    public static <T> void copierCollection(Collection<T> source, Collection<T> destination) {
        destination.addAll(source);
    }

    public static void main(String[] args) {

        List<Media> medias = new ArrayList<>();
        medias.add(new Livre("Harry Potter", 1997, "Rowling", 550));
        medias.add(new Livre("Le Dernier Voeu", 1993, "Andrzej Sapkowski", 320));
        medias.add(new CD("Nightmares", 2016, "Polyphia", 240));
        medias.add(new CD("Thriller", 1982, "Michael Jackson", 42));

        Set<Membre> membres = new HashSet<>();
        Membre m1 = new Membre("Yohan", 1);
        Membre m2 = new Membre("Adrien", 2);

        membres.add(m1);
        membres.add(m2);

        Map<Membre, List<Media>> emprunts = new HashMap<>();

        m1.emprunterMedia(medias.get(0));
        m1.emprunterMedia(medias.get(3));
        emprunts.put(m1, m1.getMediasEmpruntes());

        m2.emprunterMedia(medias.get(1));
        emprunts.put(m2, m2.getMediasEmpruntes());

        System.out.println("=== Liste des médias ===");
        afficherListe(medias);

        System.out.println("\n=== Médias publiés après 2000 ===");
        List<Media> recents = filtrer(medias, m -> m.getAnneePublication() > 2000);
        afficherListe(recents);

        System.out.println("\n=== Membres dont le nom commence par A ===");
        List<Membre> membresA = filtrer(new ArrayList<>(membres), m -> m.getNom().startsWith("A"));
        afficherListe(membresA);

        System.out.println("\n=== Seulement les Livres ===");
        List<Media> livres = filtrer(medias, m -> m instanceof Livre);
        afficherListe(livres);

        System.out.println("\n=== Médias triés par année décroissante puis titre ===");
        medias.sort((a, b) -> {
            int cmp = Integer.compare(b.getAnneePublication(), a.getAnneePublication());
            return (cmp != 0) ? cmp : a.getTitre().compareTo(b.getTitre());
        });
        afficherListe(medias);

        System.out.println("\n=== Livres triés par auteur ===");
        livres.sort((a, b) -> {
            Livre l1 = (Livre) a;
            Livre l2 = (Livre) b;
            int cmp = l1.getAuteur().compareTo(l2.getAuteur());
            return (cmp != 0) ? cmp : l1.getTitre().compareTo(l2.getTitre());
        });
        afficherListe(livres);

        System.out.println("\n=== Tous les médias empruntés ===");
        Set<Media> mediasEmpruntes = new HashSet<>();
        for (List<Media> liste : emprunts.values()) {
            mediasEmpruntes.addAll(liste);
        }
        afficherListe(new ArrayList<>(mediasEmpruntes));

        System.out.println("\n=== Détails des médias (polymorphisme) ===");
        for (Media m : medias) {
            m.afficherDetails();
        }
    }
}