
public final class RegleEmprunt {
    public static final int DUREE_MAX_EMPRUNT = 14;

    public static void afficherRegle() {
        System.out.println(
            "La duree maximale d'emprunt est de "
            + DUREE_MAX_EMPRUNT + " jours."
        );
    }
}
/*
1. la classe est final Pour empêcher les autres classes d'en hériter.
2. si on essaie de créer une classe fille 
   Exemple :
   class NouvelleRegle extends RegleEmprunt {
   }
   Résultat : ERREUR DE COMPILATION.
   Une classe final ne peut pas être héritée.
*/

