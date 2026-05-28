package dgrams;

import javax.swing.*;
import javax.swing.table.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;


public class ComboCellRenderer extends JComboBox implements TableCellRenderer
{
        private Border m_border;
        private Border m_focusBorder;
        private String m_message;

        public ComboCellRenderer (Vector vec, boolean makeFancyBorder)
        {
                for (int i = 0; i < vec.size (); i++)
                {
                  addItem(vec.elementAt(i).toString());
                }

                if (makeFancyBorder)
                {
                        Border loweredBorder = this.getBorder ();

                        Color systemGray = new Color (SystemColor.control.getRGB ());
                        Border fillBorder = BorderFactory.createMatteBorder
                                                                (0, 10, 0, 10, systemGray);

                        m_border = BorderFactory.createCompoundBorder
                                                                (fillBorder, loweredBorder);
                }
                else
                        m_border = this.getBorder ();

                Border edgeBorder = BorderFactory.createLineBorder (Color.yellow);
                m_focusBorder = BorderFactory.createCompoundBorder
                                                (m_border, edgeBorder);

                //m_message = domain.getDomainMsg ();
        }

        public java.awt.Component getTableCellRendererComponent (JTable table,
                                Object value,
                                boolean isSelected,
                                boolean hasFocus,
                                int row,
                                int col)
        {
                if (isSelected && hasFocus)
                        setBorder (m_focusBorder);
                else
                        setBorder (m_border);

                // What if value is not on the list?
                setSelectedItem (value.toString ());

                if (isSelected && hasFocus && table.getModel ().isCellEditable (row, col))
                {
                        setBackground (Color.white);
                        setForeground (Color.black);
                }
                else if (isSelected)
                {
                        setBackground (table.getSelectionBackground ());
                        setForeground (table.getSelectionForeground ());
                }
                else
                {
                        setBackground (Color.white);
                        setForeground (Color.black);
                }

                /*if (hasFocus)
                        ErrorHandler.handleError (ErrorHandler.INFO, 0, m_message);*/

                //TableColumn col = getColumn (getColumnName (col));
                //this.setPopupWidth (col.getWidth ());

              return (javax.swing.JComponent)this;
        }
}
