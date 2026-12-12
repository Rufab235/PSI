package Swing;

import javax.imageio.plugins.jpeg.JPEGHuffmanTable;
import javax.swing.*;
import java.awt.*;
import java.security.Principal;
import java.util.concurrent.Flow;

import Maquinas.*;
import Usuaris.*;
import Treballs.*;


public class FinestraPrincipal extends JFrame {
    private static final long serialVersionUID = 1L;

    private JPanel panellFiltres;
    private JPanel panellCuadri;
    private JPanel panellDetalls;
    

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
        
    }

    public void iniPanellDetalls(){
        panellDetalls = new JPanel();
        JButton detalls = new JButton("Detalls");
    
        detalls.setPreferredSize(new Dimension(150, 50));
        detalls.setFont(new Font("Verdana", Font.BOLD, 18));
        detalls.setBackground(new Color(173, 205, 230));
        detalls.setForeground(new Color(35, 55, 75));

        panellDetalls.setLayout(new FlowLayout());
        panellDetalls.add(detalls);
        panellDetalls.setBackground(new Color(245, 245, 245));

        this.add(panellDetalls, BorderLayout.WEST);
    }

    public void iniGraellaMaquines(){
        /**int nfil = ;
        int ncol = ;
        **/
       panellCuadri = new JPanel();

       panellCuadri.setLayout(new GridLayout(5, 2, 10, 20));
       panellCuadri.setBackground(new Color(245, 245, 245));
        for(int i = 0; i < 30; i++){
            JButton maquina = new JButton("Maquina a añadir " + i);
            maquina.setFont(new Font("Verdana", Font.BOLD, 14));
            maquina.setForeground(new Color(35, 55, 75));
            panellCuadri.add(maquina);
            
        }   
        this.add(panellCuadri, BorderLayout.CENTER);
    }

    

    public static void main (String [] args){
        // Carregar dades
        
        FinestraPrincipal f = new FinestraPrincipal("Finestra Principal");
        
    }
}
