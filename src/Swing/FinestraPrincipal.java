package Swing;

import javax.swing.*;
import java.awt.*;
import java.security.Principal;

import Maquinas.*;
import Usuaris.*;
import Treballs.*;


public class FinestraPrincipal extends JFrame {
    private static final long serialVersionUID = 1L;

    public FinestraPrincipal(String titol){
        super(titol);
        this.setLocation(500, 250);
        this.setSize(650, 325);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setVisible(true);
    }

    public void iniContFinPrincipal (){
        this.setLayout(new BorderLayout(10, 10));
        this.add(new JButton("Filtres"), BorderLayout.NORTH);
        this.add(new JButton("Detalls"), BorderLayout.WEST);
        iniContGraella();

    }

    public void iniContGraella (){
        int nfil = ;
        int ncol = ;
        this.setLayout(new GridLayout(nfil, ncol, 10, 10));
        for(int i = 0; i < nfil * ncol; i++){
            this.add(new JButton()) // añadir una maquina para cada casilla
        }

    }



    public static void main (String [] args){
        FinestraPrincipal f = new FinestraPrincipal("Finestra Principal");
       f.iniContFinPrincipal();
    }
}
