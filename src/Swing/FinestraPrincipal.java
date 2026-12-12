package Swing;

import javax.imageio.plugins.jpeg.JPEGHuffmanTable;
import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.security.Principal;
import java.util.concurrent.Flow;

import Maquinas.*;
import TractamentFitxers.TractamentFitxers;
import Usuaris.*;
import Treballs.*;


public class FinestraPrincipal extends JFrame {
    private static final long serialVersionUID = 1L;

    private JPanel panellFiltres;
    private JPanel panellCuadri;
    private JPanel panellDetalls;
    private JButton[] maquines;
    private int numMaquines;
    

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
        
    }

    public void iniPanellDetalls(){
        panellDetalls = new JPanel();
        JButton detalls = new JButton("Detalls");
    
        detalls.setPreferredSize(new Dimension(150, 50));
        detalls.setFont(new Font("Verdana", Font.BOLD, 18));
        detalls.setBackground(new Color(173, 205, 230));
        detalls.setForeground(new Color(35, 55, 75));       //35, 55, 75

        panellDetalls.setLayout(new FlowLayout());
        panellDetalls.add(detalls);
        panellDetalls.setBackground(new Color(245, 245, 245));

        this.add(panellDetalls, BorderLayout.WEST);
    }

    public void refrescCuadricula(LlistaMaquina llistaM, LlistaTreballs llistaT){
        for(int i = 0; i<numMaquines; i++){
            maquines[i].setText("Codi Maquina: " + llistaM.getMaquina(i).getid()+
                                        "\n Num. treballs pendents: "+ llistaT.treballsPendentsMaquina(llistaM.getMaquina(i).getid()));
            if(llistaT.treballsPendentsMaquina(llistaM.getMaquina(i).getid())==0) maquines[i].setBackground(new Color(144, 238, 144));
            else maquines[i].setBackground(new Color(240, 128, 128));
        }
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
        this.add(panellCuadri, BorderLayout.CENTER);
    }

    

    public static void main (String [] args){
        // Carregar dades
        
        FinestraPrincipal f = new FinestraPrincipal("Finestra Principal");
        TractamentFitxers info;
        try{ 
            info = new TractamentFitxers("usuaris_exemple.txt"
                                                        , "maquines_exemple.txt", "treballs_exemple.txt");
            f.iniGraellaMaquines(info.getLlistaM(), info.getLlistaT());
            f.add(new PanellFiltres(info.getLlistaM()));
        }catch(IOException E){
            System.out.println("Error en tractar els fitxers");
            return;
        }
        

    }
}
