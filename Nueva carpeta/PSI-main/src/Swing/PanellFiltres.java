
package Swing;

import java.awt.FlowLayout;
import java.awt.event.ActionListener;
import javax.swing.*;
import Maquinas.*;

/**
 * Panell per filtrar les màquines del taller.
 */
public class PanellFiltres extends JPanel {

    static final long serialVersionUID = 1;

    private JComboBox<String> tipus;
    private JComboBox<String> laboratori;

    /**
     * Constructor del panell de filtres.
     * @param maquines llista de màquines
     */
    public PanellFiltres(LlistaMaquina maquines) {
        setLayout(new FlowLayout());

        String[] opcions = {"Totes", "Filament", "Resina", "Làser"};

        tipus = new JComboBox<String>(opcions);
        laboratori = new JComboBox<String>();

        carregarLaboratoris(maquines);

        add(new JLabel("Tipus de màquina:"));
        add(tipus);
        add(new JLabel("Laboratori:"));
        add(laboratori);
    }

    /**
     * Afegeix els laboratoris sense repetir-los.
     * @param maquines llista de màquines
     */
    private void carregarLaboratoris(LlistaMaquina maquines) {
        laboratori.addItem("Tots");

        for (int i = 0; i < maquines.getNelem(); i++) {
            String lab = "" + maquines.getMaquina(i).getlaboratori();
            boolean trobat = false;

            for (int j = 0; j < laboratori.getItemCount(); j++) {
                if (lab.equals(laboratori.getItemAt(j))) {
                    trobat = true;
                }
            }

            if (!trobat) {
                laboratori.addItem(lab);
            }
        }
    }

    /**
     * Avisa la finestra quan canvia algun filtre.
     * @param oient listener de la finestra
     */
    public void afegirListener(ActionListener oient) {
        tipus.addActionListener(oient);
        laboratori.addActionListener(oient);
    }

    /**
     * Comprova si la màquina compleix els filtres.
     * @param maquina màquina que volem comprovar
     * @return true si s'ha de mostrar
     */
    public boolean compleixFiltres(Maquina maquina) {

        if (maquina == null) {
            return false;
        }

        int opcio = tipus.getSelectedIndex();
        boolean tipusCorrecte = false;

        if (opcio == 0) {
            tipusCorrecte = true;
        } else if (opcio == 1 && maquina instanceof Filament) {
            tipusCorrecte = true;
        } else if (opcio == 2 && maquina instanceof ImpresoraResina) {
            tipusCorrecte = true;
        } else if (opcio == 3 && maquina instanceof TalladoraLaser) {
            tipusCorrecte = true;
        }

        boolean labCorrecte = false;

        if (laboratori.getSelectedIndex() == 0) {
            labCorrecte = true;
        } else {
            String lab = "" + maquina.getlaboratori();

            if (lab.equals(laboratori.getSelectedItem())) {
                labCorrecte = true;
            }
        }

        return tipusCorrecte && labCorrecte;
    }
}
