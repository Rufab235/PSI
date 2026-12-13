package Swing;

import javax.imageio.plugins.jpeg.JPEGHuffmanTable;
import javax.swing.*;
import java.awt.*;
<<<<<<< HEAD
import java.io.IOException;
import java.security.Principal;
import java.util.concurrent.Flow;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import Maquinas.*;
import TractamentFitxers.TractamentFitxers;
=======
import java.security.Principal;
import java.util.concurrent.Flow;

import Maquinas.*;
>>>>>>> 606f5b5406e79011e2f14ff2abb1311881ca6abb
import Usuaris.*;
import Treballs.*;


public class FinestraPrincipal extends JFrame {
    private static final long serialVersionUID = 1L;

<<<<<<< HEAD
    private PanellFiltres panellFiltres; 
    private JPanel panellCuadri;
    private JPanel panellDetalls;
    private JButton[] maquines;
    private int numMaquines;
=======
    private JPanel panellFiltres;
    private JPanel panellCuadri;
    private JPanel panellDetalls;
>>>>>>> 606f5b5406e79011e2f14ff2abb1311881ca6abb
    

    public FinestraPrincipal(String titol){
        super(titol);
        inicialitzarFinestra();
        this.setVisible(true);
    }

    public void inicialitzarFinestra(){
        this.setLocation(500, 250);
        this.setSize(500, 300);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.getContentPane().setBackground(new Color(245, 245, 245));
        this.setLayout(new BorderLayout(10, 10));
        iniPanellFiltres();
        iniPanellDetalls();
<<<<<<< HEAD
        iniLlegenda();
    }

    public void iniLlegenda(){
        JPanel llegenda = new JPanel();
        llegenda.setLayout(new FlowLayout(FlowLayout.CENTER));
        JLabel verd = new JLabel(" Lliure");
        verd.setFont(new Font("Verdana", Font.BOLD, 18));
        verd.setOpaque(true);
        verd.setBackground(new Color(144, 238, 144));

        JLabel vermell = new JLabel(" Treballant");
        vermell.setFont(new Font("Verdana", Font.BOLD, 18));
        vermell.setOpaque(true);
        vermell.setBackground(new Color(240, 128, 128));

        llegenda.add(verd);
        llegenda.add(vermell);
        this.add(llegenda, BorderLayout.SOUTH);
    }

    public void iniPanellFiltres(LlistaMaquina llistaM, LlistaTreballs llistaT) {      
        panellFiltres = new PanellFiltres(llistaM);        
        panellFiltres.afegirListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                refrescCuadricula(llistaM, llistaT);
            }
        });
        this.add(panellFiltres, BorderLayout.NORTH);
        this.revalidate();
        this.repaint();
=======
        iniGraellaMaquines();
    }

    public void iniPanellFiltres(){
        panellFiltres = new JPanel();
        JButton filtres = new JButton("Filtres");

        filtres.setPreferredSize(new Dimension(150, 50));
        filtres.setFont(new Font("Verdana", Font.BOLD, 18));
        filtres.setBackground(new Color(173, 205, 230));
        filtres.setForeground(new Color(35, 55, 75));
        
        panellFiltres.setLayout(new FlowLayout());
        panellFiltres.add(filtres);
        panellFiltres.setBackground(new Color(245, 245, 245));
        this.setLayout(new BorderLayout(10, 10));
        this.add(panellFiltres, BorderLayout.NORTH);
        
>>>>>>> 606f5b5406e79011e2f14ff2abb1311881ca6abb
    }

    public void iniPanellDetalls(){
        panellDetalls = new JPanel();
        JButton detalls = new JButton("Detalls");
    
        detalls.setPreferredSize(new Dimension(150, 50));
        detalls.setFont(new Font("Verdana", Font.BOLD, 18));
        detalls.setBackground(new Color(173, 205, 230));
<<<<<<< HEAD
        detalls.setForeground(new Color(35, 55, 75));       //35, 55, 75
=======
        detalls.setForeground(new Color(35, 55, 75));
>>>>>>> 606f5b5406e79011e2f14ff2abb1311881ca6abb

        panellDetalls.setLayout(new FlowLayout());
        panellDetalls.add(detalls);
        panellDetalls.setBackground(new Color(245, 245, 245));

        this.add(panellDetalls, BorderLayout.WEST);
    }
<<<<<<< HEAD
    panellCuadri.removeAll();
    public void refrescCuadricula(LlistaMaquina llistaM, LlistaTreballs llistaT){
        for(int i = 0; i<numMaquines; i++){
            maquines[i].setText("Codi Maquina: " + llistaM.getMaquina(i).getid()+
                                        "\n Num. treballs pendents: "+ llistaT.treballsPendentsMaquina(llistaM.getMaquina(i).getid()));
            if(llistaT.treballsPendentsMaquina(llistaM.getMaquina(i).getid())==0) maquines[i].setBackground(new Color(144, 238, 144));
            else maquines[i].setBackground(new Color(240, 128, 128));
            if (panellFiltres == null || panellFiltres.compleixFiltres(llistaM.getMaquina(i))) { 
                panellCuadri.add(maquines[i]);
                }
            }
        panellCuadri.revalidate();
        panellCuadri.repaint();
        }

    public void iniGraellaMaquines(LlistaMaquina llistaM, LlistaTreballs llistaT){

       panellCuadri = new JPanel();
       numMaquines = llistaM.getNelem();
       maquines = new JButton[numMaquines];


       panellCuadri.setLayout(new GridLayout(5, 2, 10, 20));
       panellCuadri.setBackground(new Color(245, 245, 245));
        for(int i = 0; i < numMaquines; i++){
            JButton maquina = new JButton("Codi Maquina: " + llistaM.getMaquina(i).getid()+
                                        "\n Num. treballs pendents: "+ llistaT.treballsPendentsMaquina(llistaM.getMaquina(i).getid()));
            maquines[i] = maquina;    
            maquina.setFont(new Font("Verdana", Font.BOLD, 14));
            panellCuadri.add(maquina);
            
        }   
        refrescCuadricula(llistaM, llistaT);
=======

    public void iniGraellaMaquines(){
        /**int nfil = ;
        int ncol = ;
        **/
       panellCuadri = new JPanel();

       panellCuadri.setLayout(new GridLayout(5, 2, 10, 20));
       panellCuadri.setBackground(new Color(245, 245, 245));
        for(int i = 0; i < 15; i++){
            JButton maquina = new JButton("Maquina a añadir " + i);
            maquina.setFont(new Font("Verdana", Font.BOLD, 14));
            maquina.setForeground(new Color(35, 55, 75));
            panellCuadri.add(maquina);
            
        }   
>>>>>>> 606f5b5406e79011e2f14ff2abb1311881ca6abb
        this.add(panellCuadri, BorderLayout.CENTER);
    }

    

    public static void main (String [] args){
<<<<<<< HEAD
        
        FinestraPrincipal f = new FinestraPrincipal("Finestra Principal");
        TractamentFitxers info;
        try{ 
            info = new TractamentFitxers("usuaris_exemple.txt"
                                                        , "maquines_exemple.txt", "treballs_exemple.txt");
            f.iniGraellaMaquines(info.getLlistaM(), info.getLlistaT());
            f.iniPanellFiltres(info.getLlistaM(), info.getLlistaT());
        }catch(IOException E){
            System.out.println("Error en tractar els fitxers");
            return;
        }
        

=======
        FinestraPrincipal f = new FinestraPrincipal("Finestra Principal");
    
>>>>>>> 606f5b5406e79011e2f14ff2abb1311881ca6abb
    }
}
