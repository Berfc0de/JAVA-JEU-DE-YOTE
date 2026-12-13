// © 2026 Grâce-Esther Dietlin
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import static java.lang.String.valueOf;

public class Plateau extends JPanel {
    
    private Case[][] monPlateau;
    
    public Plateau() {
        // complet
        monPlateau = new Case [6][5]; 
        
        setLayout(new GridLayout(6,5));
        
        
        for (int nb_lignes = 0; nb_lignes <= 5; nb_lignes++)
            
        {
            for (int nb_colonnes = 0; nb_colonnes <= 4; nb_colonnes++)
                {
                // mes ajouts
                Case new_case = new Case(new Color(85, 28, 37),nb_lignes,nb_colonnes,0);
                
                monPlateau[nb_lignes][nb_colonnes] = new_case;
                add(new_case);
                
                
                
            }
        }
    }
    
    public boolean isIn(Case c){
        // complet
        
        for (int nb_lignes = 0; nb_lignes <= 5; nb_lignes++)
            
        {
            for (int nb_colonnes = 0; nb_colonnes <= 4; nb_colonnes++)
                {
                
                if (  monPlateau[nb_lignes][nb_colonnes]== c ){
                    return true;
                    
                }
            }
        }
        
        return false;
        
    }
    
    public int coupValide(Case dep, Case arr) {
        //Teste si la Pion qui est en dep peut de deplacer en arr : renvoie 0 si deplacement interdit, 1 si deplacement valide, 2 si prise valide
        // complet
        
        if (  !isIn(dep) ||  !isIn(arr)){
            return 0;  
        }
        
        if (!dep.isOccupe() || arr.isOccupe()){
            return 0;
            
        }
        if (verifieDeplacementVert(dep,arr) || verifieDeplacementHor(dep, arr)){
            return 1;
            
        }
        if (verifieDeplacementVertPrise(dep, arr) || verifieDeplacementHorPrise(dep, arr)) {
            return 2;
            
        } return 0;   
    }
    
    public boolean verifieDeplacementVertPrise(Case dep, Case arr){
        // complet
        if (  !isIn(dep) ||  !isIn(arr)){
            return false;  
        }
        
        if (!dep.isOccupe() || arr.isOccupe()){
            return false;
        }
        
        if (dep.getOrdonnee() != arr.getOrdonnee()) {
            return false;
            
        }
        int distance = Yote.abs(   dep.getAbscisse()-arr.getAbscisse() );
        if (distance != dep.getPion().getMvtPrise()) {
            return false;
            
        }
        Case caseMilieu = casePrise(dep, arr);
        if (caseMilieu == null) {
            return false;
            
        }
        
        if (!caseMilieu.isOccupe()) {
            return false;
            
        }
        if (caseMilieu.getPion().getCouleur() == dep.getPion().getCouleur()) {
            
            return false;
        }
        return true; 
    }
    
    public boolean verifieDeplacementHorPrise(Case dep, Case arr){
        // complet
        if (  !isIn(dep) ||  !isIn(arr)){
            return false;  
        }
        
        if (!dep.isOccupe() || arr.isOccupe()){
            return false;
        }
        if (dep.getAbscisse() != arr.getAbscisse()) {
            return false;
            
        }
        
        int distance = Yote.abs(dep.getOrdonnee() - arr.getOrdonnee());
        if (distance != dep.getPion().getMvtPrise()) {
            return false;
            
        }
        Case caseMilieu = casePrise(dep, arr);
        if (caseMilieu == null) {
            return false;
            
        }
        
        if (!caseMilieu.isOccupe()) {
            return false;
            
        }
        if (caseMilieu.getPion().getCouleur() == dep.getPion().getCouleur()) {
            return false;
            
        }
        return true;  
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    public boolean verifieDeplacementVert(Case dep, Case arr){
        // Complet
        if (  !isIn(dep) ||  !isIn(arr)){
            return false;  
        }
        
        if (!dep.isOccupe() || arr.isOccupe()){
            return false;
        }
        if (dep.getOrdonnee() != arr.getOrdonnee()) {
            return false;
            
        }
        
        int distance = Yote.abs(dep.getAbscisse() - arr.getAbscisse());
        if (distance != dep.getPion().getMvt()) {
            return false;
            
        }
        return true;
    }
    
    public boolean verifieDeplacementHor(Case dep, Case arr){
        // Complet
        if (  !isIn(dep) ||  !isIn(arr)){
            return false;  
        }
        
        if (!dep.isOccupe() || arr.isOccupe()){
            return false;
        }
        if (dep.getAbscisse() != arr.getAbscisse()) {
            return false;
            
        }
        
        int distance = Yote.abs(dep.getOrdonnee() - arr.getOrdonnee());
        if (distance != dep.getPion().getMvt()) {
            return false;
            
        }
        return true;
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    public Case casePrise(Case dep, Case arr){
        // Complet
        
        if (  !isIn(dep) ||  !isIn(arr)) {
            return null;
            
        }
        int ligne_milieu = ((dep.getAbscisse() + arr.getAbscisse())/2);
        int colonne_milieu = ((dep.getOrdonnee() + arr.getOrdonnee())/2);
        return monPlateau[ligne_milieu][colonne_milieu];
    }
    
    
    public boolean jouerCoupPrise(Case dep, Case arr) {
        // complet
        if (coupValide(dep, arr) != 2) {
            return false;
        }
        Pion pion_jouePion = dep.getPion();
        Case case_milieu =  casePrise(dep, arr);
        
        arr.setPion(pion_jouePion);
        dep.setPion(null);
        
        if (case_milieu.getPion().getCouleur()== CouleurPion.blanc) {
            Yote.nbPionBlanc--;
        } else {
            Yote.nbPionNoir--;
        }
        
        case_milieu.setPion(null);
        
        Yote.etat = 2;
        repaint();
        return true;
        
        
        
    }
    
    
    
    
    
    public boolean jouerCoup(Case dep, Case arr) {
        //Complet*
        if (dep == null || !isIn(arr)){
            return false;
        }
        if (!dep.isOccupe()|| arr.isOccupe()){
            return false;
        }
        
        if (dep.getTypeCase() == 0 && coupValide(dep, arr) != 1) {
            return false;
        }
        
        arr.setPion(dep.getPion());
        dep.setPion(null);
        dep.setBorder(Yote.empty);
    
    if (Yote.joueur == CouleurPion.blanc) {
        Yote.joueur = CouleurPion.noir;}
        
        else{
            Yote.joueur = CouleurPion.blanc;
            
        }
        
        
        Yote.etat = 0;
        Fenetre.boutonAnnuler.setEnabled(true);
        repaint();
        
        return true;
    }
    
    








    public void annulerCoup(Case dep, Case arr) {
        // complet*
 if (dep == null || !isIn(arr)) {
        return;
    }

            if (dep.isOccupe() || !arr.isOccupe()) {
        return;
    }

    if (dep.getTypeCase() == 0) {
        if (dep.getAbscisse() == arr.getAbscisse() + 2
|| dep.getAbscisse() == arr.getAbscisse() - 2
|| dep.getOrdonnee() == arr.getOrdonnee() + 2
|| dep.getOrdonnee() == arr.getOrdonnee() - 2) {


casePrise(dep, arr).setPion(new Pion(Yote.joueur));
Yote.casePrise.setPion(new Pion(Yote.joueur));



if (Yote.joueur == CouleurPion.blanc) {
            Yote.nbPionBlanc = Yote.nbPionBlanc + 2;
        } else {
            Yote.nbPionNoir = Yote.nbPionNoir + 2;
        }

            Yote.scoreBlanc.setText("Score Joueur Blanc \n " + Yote.nbPionBlanc);
     Yote.scoreNoir.setText("Score Joueur Noir \n " + Yote.nbPionNoir);
        }
    }

    dep.setPion(arr.getPion());
    arr.setPion(null);
    dep.setBorder(Yote.empty);

    if (Yote.joueur == CouleurPion.blanc) {
        Yote.joueur = CouleurPion.noir;
    } else {
        Yote.joueur = CouleurPion.blanc;
    }

Yote.etat = 0;
Fenetre.boutonAnnuler.setEnabled(false);
Yote.fenetrePrincipale.repaint();
}
    
    


















    public void reinitialiser() {
        // Complet*

            for (int nb_lignes = 0; nb_lignes <= 5; nb_lignes++) {
    for (int nb_colonnes = 0; nb_colonnes <= 4; nb_colonnes++) {
        monPlateau[nb_lignes][nb_colonnes].setPion(null);
    }
}

                    Yote.nbPionBlanc = 12;
                Yote.nbPionNoir = 12;

                Yote.scoreBlanc.setText("Score Joueur Blanc \n " + Yote.nbPionBlanc);
                    Yote.scoreNoir.setText("Score Joueur Noir \n " + Yote.nbPionNoir);

                    Yote.joueur = CouleurPion.blanc;
                    Yote.etat = 0;
                     Fenetre.boutonAnnuler.setEnabled(false);
    
    for (Component new_case : Yote.stockBlanc.getComponents()) {
    ((Case) new_case).setPion(new Pion(CouleurPion.blanc));
}

                        for (Component new_case : Yote.stockNoir.getComponents()) {
                    ((Case) new_case).setPion(new Pion(CouleurPion.noir));
                }

    if (Yote.caseDep != null) {
        Yote.caseDep.setBorder(Yote.empty);
    }

Yote.fenetrePrincipale.repaint();



}
}
