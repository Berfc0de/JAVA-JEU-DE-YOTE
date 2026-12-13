// © 2026 Grâce-Esther Dietlin
//LA classe Case hérite de JButton, ce qui lui donne le comportement d’un bouton.

// composée de plusieurs attributs.
// deux attributs propres aux boutons : sa couleur de fond de type Color et une image si
// elle est occupée par un pion de type ImageIcone. Elle a également comme attribut : deux
// int correpondant à ses coordonnées dans le plateau, un boolean qui indique si la case est
// occupée, et si c’est le cas le Pion qui l’occupe. Si la case est libre, le pion vaudra null. Enfin,
// son dernier attribut est un int nommé typeCase qui indique si cette case appartient au
// plateau principal, ou à la réserve de pions du joueur. 

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import static java.lang.String.valueOf;

public class Case extends JButton implements ActionListener {

    private int typeCase;  // si typeCase == 0, case du plateau, si typeCase ==1 case du stock

    private ImageIcon imagePion;
    private Pion pion;
    private Color couleurFond;


    private boolean occupe;
    private int abscisse;
    private int ordonnee;


    public Case(Color couleur, int abs, int ord, int typeCase) {
	// complet*
this.couleurFond = couleur;
this.abscisse = abs;
this.ordonnee = ord;
this.typeCase = typeCase;
this.pion = null;
this.occupe = false;










	this.setBackground(couleur);
        if (typeCase == 0)
            this.setPreferredSize(new Dimension(100, 100));
        else
            this.setPreferredSize(new Dimension(50, 50));

        addActionListener(this);
    }

    public Pion getPion() {
        // complet*
        return pion;
    }

    public void setPion(Pion p) {
        // Complet*
                       this.pion = p;

                            if (p == null) {
                                occupe = false;
                                setIcon(null);
                            } else {
                                occupe = true;

                if (p.getCouleur() == CouleurPion.blanc) {
                    imagePion = new ImageIcon("source_projet\\Icones\\guepard.png");
                } else {
                    imagePion = new ImageIcon("source_projet\\Icones\\zebre.png");
                }

                setIcon(new ImageIcon(imagePion.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH)));
            }
    }



    
    public int getAbscisse() {
        // complet*
        return abscisse;
    }

    public int getTypeCase() {
        // complet*
        return typeCase;
    }

    public int getOrdonnee() {
        // complet*
        return ordonnee;
    }

    public boolean isOccupe() {
	// complet*     
    return occupe; 
    }


    public void actionPerformed(ActionEvent e) {

        if (Yote.etat == 0) {
            // reactiver le bouton annuler
            Fenetre.boutonAnnuler.setEnabled(false);

            // si on n'a pas encore selectionne de case de depart
            Yote.caseDep = ((Case) e.getSource());
           
            if (Yote.caseDep.isOccupe()) {
                if (Yote.caseDep.getPion().getCouleur() == Yote.joueur) {
                    // si la case selectionne pour le depart du deplacement est valide : elle est occupee par une Pion de la couleur du joueur dont c'est le tour, on peut selectionner la case d'arrivee
                    Yote.caseDep.setBorder(Yote.redline);
                    Yote.etat = 1;
                }
            }
        } else {
            if (Yote.etat == 1) {
		// identification de la case possible d'arrivée
                Yote.caseArr = ((Case) e.getSource());
                
                if (Yote.unPlateau.isIn(Yote.caseArr)) {
		    // la case selectionnee est differente de la case de depart
                    if (Yote.caseDep.getTypeCase() == 1) {
                        if (!Yote.caseArr.isOccupe())
                            Yote.unPlateau.jouerCoup(Yote.caseDep, Yote.caseArr);
                        else {
                            if (Yote.caseArr.getPion().getCouleur() == Yote.joueur) {
                                Yote.caseDep.setBorder(Yote.empty);
                                Yote.caseArr.setBorder(Yote.redline);
                                Yote.caseDep = Yote.caseArr;
                                Yote.etat = 1;
                            }
                        }
                    }
		    else {
			if (Yote.unPlateau.coupValide(Yote.caseDep, Yote.caseArr) == 1) {
			    Yote.unPlateau.jouerCoup(Yote.caseDep, Yote.caseArr);
			}
			else {
                            if (Yote.unPlateau.coupValide(Yote.caseDep, Yote.caseArr) == 2) {
				Yote.unPlateau.jouerCoupPrise(Yote.caseDep, Yote.caseArr);
                                Yote.scoreBlanc.setText("Score Joueur Blanc \n "+ valueOf(Yote.nbPionBlanc));
                                Yote.scoreNoir.setText("Score Joueur Noir \n" + valueOf(Yote.nbPionNoir));
                            }
			    else {
                                if (Yote.unPlateau.coupValide(Yote.caseDep, Yote.caseArr) == 0 && (Yote.caseArr.isOccupe()) && Yote.caseArr.getPion().getCouleur() == Yote.caseDep.getPion().getCouleur()) {
				    // si la case d'arrivee est de la meme couleur que celle de depart
				    Yote.caseDep.setBorder(Yote.empty);
                                    Yote.caseArr.setBorder(Yote.redline);
                                    Yote.caseDep = Yote.caseArr;
                                    Yote.etat = 1;
                                }
                            }
                        }
                    }
                }
		else {
                    //la case d arrivee sélectionnée n est pas dans le plateau

                    if (Yote.caseArr.isOccupe()) {
			if (Yote.caseArr.getPion().getCouleur() == Yote.caseDep.getPion().getCouleur()) {
			    // si la case d'arrivee est de la meme couleur que celle de depart, on la prend comme case de départ
                            Yote.caseDep.setBorder(Yote.empty);
                            Yote.caseArr.setBorder(Yote.redline);
                            Yote.caseDep = Yote.caseArr;
                            Yote.etat = 1;
                        }

                    }
                }
            }
	    else {
                if (Yote.etat == 2) {
		    // Choix du deuxième pion à prendre
		    boolean finPArtie = false;
                    Yote.casePrise = ((Case) e.getSource());
                    CouleurPion couleurSuiv = CouleurPion.blanc;
                    if (Yote.joueur == CouleurPion.blanc)
                        couleurSuiv = CouleurPion.noir;
		  
		    // si sur la case cliquée la pièce est de la bonne couleur, on décremente le nombre de pion du joueur et on test si la partie est finie 
                    if (Yote.casePrise.isOccupe() && Yote.casePrise.getPion().getCouleur() == couleurSuiv) {
                        Yote.casePrise.setPion(null);
                        if (Yote.joueur == CouleurPion.blanc) {
                            Yote.nbPionNoir--;
                            if (Yote.nbPionNoir == 0)
                                finPArtie = true;
                        } else {
                            Yote.nbPionBlanc--;
                            if (Yote.nbPionBlanc == 0)
                                finPArtie = true;
                            }

                        if (finPArtie) {
                            //ouvrir une boite de dialogue pour signifier que le partie est finie : 2 choix fermer le jeu ou recommencer
                            JOptionPane d = new JOptionPane(); // les textes figurant // sur les boutons
                            String lesTextes[] = {"Recommencer", "Fermer le jeu"}; // indice du bouton qui a été // cliqué ou CLOSED_OPTION
                            int retour = d.showOptionDialog(this, "Partie terminée. Le joueur " + Yote.joueur + " a gagné !", "Fin de jeu", 1, 1, new ImageIcon(), lesTextes, lesTextes[0]);
                            if (retour == 0) {
                                Yote.unPlateau.reinitialiser();
                            } else {
                                Yote.fenetrePrincipale.dispose();
                            }
                        }
                        Yote.scoreBlanc.setText("Score Joueur Blanc \n "+ valueOf(Yote.nbPionBlanc));
                        Yote.scoreNoir.setText("Score Joueur Noir \n" + valueOf(Yote.nbPionNoir));

                        Yote.fenetrePrincipale.repaint();
                        Yote.fenetrePrincipale.validate();

                        
                        Fenetre.boutonAnnuler.setEnabled(true);

			Yote.joueur = couleurSuiv;
			// on retourne dans l'état 0
			Yote.etat = 0;
                    }
                }
            }
        }
    }

    public String toString(){
	// Complet*
System.out.println("Case : " + abscisse + ", " + ordonnee);
return "Case : " + abscisse + ", " + ordonnee;









    }
}


