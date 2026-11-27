package Layouts;

import javax.swing.*;
import javax.swing.table.TableCellRenderer;
import java.awt.*;

// Pinta una celda boolean como un JCheckBox marcado o desmarcado (en vez de true/false).
public class RenderCheckBox extends JCheckBox implements TableCellRenderer {

    public RenderCheckBox() {
        this.setHorizontalAlignment(SwingConstants.CENTER);
        this.setOpaque(true);
    }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                   boolean hasFocus, int row, int column) {
        this.setSelected(value != null && (Boolean) value);

        if (isSelected) {
            this.setBackground(table.getSelectionBackground());
            this.setForeground(table.getSelectionForeground());
        } else {
            this.setBackground(table.getBackground());
            this.setForeground(table.getForeground());
        }
        return this;
    }
}
