/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.view;

/**
 *
 * @author USER
 */
import id.ac.uniska.pbo2.siperpus.util.Format;
import javax.swing.table.DefaultTableCellRenderer;

public class RupiahRenderer extends DefaultTableCellRenderer {

    public RupiahRenderer() {
        setHorizontalAlignment(RIGHT);
    }

    @Override
    protected void setValue(Object value) {
        setText(value instanceof Long nilai ? Format.rupiah(nilai) : "");
    }
}
