package Swing;

import javax.imageio.plugins.jpeg.JPEGHuffmanTable;
import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.security.Principal;
import java.util.concurrent.Flow;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import Maquinas.*;
import TractamentFitxers.TractamentFitxers;
import Usuaris.*;
import Treballs.*;


/**
 * Constructor de Finestra Principal
 * FinestraPrincipal
 */
    public class FinestraPrincipal extends JFrame {
        private static final long serialVersionUID = 1L;

        private PanellFiltres panellFiltres; 
        private JPanel panellCuadri;
        private PanellDetall panellDetalls;
        private JButton[] maquines;
        private int numMaquines;
    

/**
 * Mètode per inicialitzar la finestra principal
 * @param titol titol de la finestra
 */    
    public FinestraPrincipal(String titol){
        super(titol);
        inicialitzarFinestra();
        this.setVisible(true);
    }

/**
 * Mètode per inicialitzar la finestra 
*/    
    public void inicialitzarFinestra(){
        this.setLocation(500, 250);
        this.setSize(500, 300);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.getContentPane().setBackground(new Color(245, 245, 245));
        this.setLayout(new BorderLayout(10, 10));
        iniPanellDetalls();
        iniLlegenda();
    }

/**
 * Mètode per inicialitzar la llegenda
*/    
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

/**
 * Mètode per inicialitzar el panell de filtres
 * @param llistaM llista de màquines
 * @param llistaT llista de treballs
 */    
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
    }

/**
 * Mètode per inicialitzar el panell de detalls
*/    
    public void iniPanellDetalls(){
        panellDetalls = new PanellDetall();
        this.add(panellDetalls, BorderLayout.WEST);

    }
    
/**
 * Mètode per refrescar la cuadrícula
 * @param llistaM llista de màquines
 * @param llistaT llista de treballs
 */    
    public void refrescCuadricula(LlistaMaquina llistaM, LlistaTreballs llistaT){
        panellCuadri.removeAll();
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

/**
 * Mètode per inicialitzar la graella de màquines
 * @param llistaM llista de màquines
 * @param llistaT llista de treballs
 */    
        public void iniGraellaMaquines(LlistaMaquina llistaM, LlistaTreballs llistaT){

       panellCuadri = new JPanel();
       numMaquines = llistaM.getNelem();
       maquines = new JButton[numMaquines];


       panellCuadri.setLayout(new GridLayout(5, 2, 10, 20));
       panellCuadri.setBackground(new Color(245, 245, 245));
        for(int i = 0; i < numMaquines; i++){
            JButton maquina = new JButton("Codi Maquina: " + llistaM.getMaquina(i).getid()+
                                        "\n Num. treballs pendents: "+ llistaT.treballsPendentsMaquina(llistaM.getMaquina(i).getid()));
            Maquina m = llistaM.getMaquina(i);
            maquina.addActionListener(e -> panellDetalls.mostrarMaquina(m, llistaT));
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
            info = new TractamentFitxers("src/Documents/usuaris_exemple.txt"
                    , "src/Documents/maquines_impressio.txt", "src/Documents/treballs.txt");
            f.iniPanellFiltres(info.getLlistaM(), info.getLlistaT());
            f.iniGraellaMaquines(info.getLlistaM(), info.getLlistaT());
            f.iniPanellFiltres(info.getLlistaM(), info.getLlistaT());
        }catch(IOException e){
            System.out.println("Error en tractar els fitxers");
            return;
        }catch(ClassNotFoundException e){
            System.out.println("Error de classe");
        }

        

    }
}
