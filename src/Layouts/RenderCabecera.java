package Layouts;

import javax.swing.*;
import javax.swing.table.TableCellRenderer;
import java.awt.*;

// Pinta las cabeceras de la tabla con los colores del Atleti.
public class RenderCabecera implements TableCellRenderer {

    private TableCellRenderer original;

    public RenderCabecera(TableCellRenderer original) {
        this.original = original;
    }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                   boolean hasFocus, int row, int column) {
        Component c = original.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

        if (c instanceof JLabel) {
            JLabel etiqueta = (JLabel) c;
            etiqueta.setOpaque(true);
            etiqueta.setBackground(Recursos.AZUL_ATLETI);
            etiqueta.setForeground(Recursos.BLANCO);
            etiqueta.setFont(Recursos.FUENTE_VERDANA_PEQUENA);
            etiqueta.setHorizontalAlignment(SwingConstants.CENTER);
            etiqueta.setBorder(BorderFactory.createMatteBorder(0, 0, 3, 1, Recursos.ROJO_ATLETI));
        }
        return c;
    }
}
