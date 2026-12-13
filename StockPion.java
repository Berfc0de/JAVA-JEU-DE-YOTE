// © 2026 Grâce-Esther Dietlin
import javax.swing.*;
import java.awt.*;

public class StockPion extends JPanel {
    private Case[][] monStockPion;
    private CouleurPion couleur;
    
    public StockPion(CouleurPion couleur) {
        //complet
        
        monStockPion = new Case[6][2]; 
        
        
        this.couleur = couleur;
        
        setLayout(new GridLayout(6,2));
        
        
        for (int nb_lignes = 0; nb_lignes <= 5; nb_lignes++)
            
        {
            for (int nb_colonnes = 0; nb_colonnes <= 1; nb_colonnes++)
                {

                    //mes ajouts
                Case new_case = new Case(new Color(85, 28, 37),nb_lignes,nb_colonnes,1);
                
                
                monStockPion[nb_lignes][nb_colonnes] = new_case;
                new_case.setPion(new Pion(couleur));
                add(new_case);
            }
            
            
        }
        
        
        
        
        
    }
}
