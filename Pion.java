// © 2026 Grâce-Esther Dietlin
// les différents pions du jeu avec leurs caractéristiques, leur couleur, leur amplitude de déplacements horizontaux et verticaux pour un
// déplacement simple (mvt) ou pour une prise (mvtPrise). Cette classe fournit un construc-
// teur et des accesseurs

public class Pion
{
    private int mvt=1; //amplitude mouvement horizontal et vertical autorisé pour un déplacement
    private int mvtPrise=2; //amplitude mouvement horizontal et vertical autorisé pour une prise

    private CouleurPion couleur;//blanc, noir


//constructeur
    public Pion(CouleurPion couleur){
	//complet
    this.couleur = couleur; 
    }
    
    public int getMvt() {
	//complet
        // public signifie que les autres classes peuvent appeler cette méthode.
        // Exemple : Plateau peut demander à un pion sa distance de déplacement.
        // int indique que le résultat attendu est un nombre entier, comme 1 ou 2.
        // getMvt est un accesseur : il sert à consulter la valeur de mvt sans la modifier.
        // Exemple : on demande la valeur de déplacement, sans changer cette valeur.
        // Les parenthèses vides indiquent qu'aucun argument n'est nécessaire.
        // Exemple d'appel : pion.getMvt() ; rien n'est écrit entre les parenthèses.
        // mvt représente la distance autorisée pour un déplacement simple.
        // Exemple : comme mvt est initialisé à 1 plus haut, la distance du pion vaut 1.

        return mvt;
    }
    public int getMvtPrise() {
        return mvtPrise;
	//complet
    }

    public CouleurPion getCouleur() {
        return couleur;
        //complet

    }

    public String toString(){
        //complet
        // toString : Elle peut servir à afficher un pion dans le terminal pour comprendre ou déboguer le programme.
        System.out.println("couleur du pion: " + couleur + " amplitude du pion normale " + mvt + " amplitude prise du pion " + mvtPrise);
        return "couleur du pion: " + couleur + " amplitude du pion normale " + mvt + " amplitude prise du pion " + mvtPrise;
    }


}
