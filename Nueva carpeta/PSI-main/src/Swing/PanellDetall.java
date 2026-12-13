package Swing;

import java.awt.*;
import javax.swing.*;
import Maquinas.*;
import Treballs.*;

/**
 * Panell que mostra el detall de la màquina seleccionada a la graella:
 * les seves dades, el treball en curs i els treballs pendents per ordre,
 * amb el temps d'espera estimat de cadascun.
 */
public class PanellDetall extends JPanel {

    private static final long serialVersionUID = 1L;

    private JTextArea text;

    /**
     * Crea el panell buit, amb un missatge inicial.
     */
    public PanellDetall() {
        setLayout(new BorderLayout(5, 5));
        setPreferredSize(new Dimension(300, 0));
        setBackground(new Color(245, 245, 245));

        JLabel titol = new JLabel("Detall de la màquina");
        titol.setFont(new Font("Verdana", Font.BOLD, 16));
        titol.setForeground(new Color(35, 55, 75));
        add(titol, BorderLayout.NORTH);

        text = new JTextArea("Selecciona una màquina de la graella");
        text.setEditable(false);
        text.setLineWrap(true);
        text.setWrapStyleWord(true);
        text.setFont(new Font("Verdana", Font.PLAIN, 13));
        text.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        add(new JScrollPane(text), BorderLayout.CENTER);
    }

    /**
     * Mostra el detall d'una màquina: dades, treball en curs i treballs pendents
     * amb el temps d'espera de cadascun.
     *
     * @param m       màquina seleccionada
     * @param llistaT llista de tots els treballs del taller
     */
    public void mostrarMaquina(Maquina m, LlistaTreballs llistaT) {
        String detall = "DADES\n" + m.toString() + "\n\n";

        double espera = 0;
        Treballs enCurs = llistaT.treballEnCurs(m.getid());
        detall += "TREBALL EN CURS\n";
        if (enCurs == null) {
            detall += " Cap (màquina lliure)\n";
        } else {
            detall += " Treball " + enCurs.getCodi() + " - usuari " + enCurs.getAliesUsuari()
                    + " - " + enCurs.getDurada() + " h\n";
            espera = enCurs.getDurada();
        }

        LlistaTreballs pendents = llistaT.pendentsMaquina(m.getid());
        detall += "\nTREBALLS PENDENTS (" + pendents.getNelem() + ")\n";
        if (pendents.getNelem() == 0) {
            detall += " Cap\n";
        }
        for (int i = 0; i < pendents.getNelem(); i++) {
            Treballs t = pendents.getTreball(i);
            detall += " " + (i + 1) + ". Treball " + t.getCodi() + " - usuari " + t.getAliesUsuari()
                    + " - " + t.getDurada() + " h - espera: " + espera + " h\n";
            espera = espera + t.getDurada();
        }

        text.setText(detall);
        text.setCaretPosition(0);
    }
}