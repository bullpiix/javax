
import javax.swing.*;
import java.awt.*;

public class boton {
    public static void add_grid(GridBagConstraints gbc, int x, int y, int w, int h, double wx, double wy) {
        gbc.gridx = x;
        gbc.gridy = y;
        gbc.gridwidth = w;
        gbc.gridheight = h;
        gbc.weightx = wx;
        gbc.weighty = wy;
    }

    public static void main(String[] args) {
        JFrame ventana = new JFrame("Layout tipo QGridLayout con espacio vacío");
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setSize(750, 350);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.BOTH;
        
    // Fila 0, Col 0 → Botón 1
    add_grid(gbc, 0, 0, 1, 1, 1.0, 1.0);
    panel.add(new JButton("1"), gbc);

    // Fila 0, Col 1 → Botón 2
    add_grid(gbc, 1, 0, 3, 1, 3.0, 1.0);
    panel.add(new JButton("2"), gbc);

    // Fila 0, Col 2 → Separador vacío
    add_grid(gbc,1 , 1, 1, 1, 1.0, 1.0);
    panel.add(Box.createRigidArea(new Dimension(20, 0)), gbc); // separador visual

    // Fila 1, Col 0 → Botón 3
    add_grid(gbc, 0, 1, 2, 1, 2.0, 1.0);
    panel.add(new JButton("3"), gbc);
    // Fila 1, Col 2 → Botón 5
    add_grid(gbc, 2, 1, 1, 1, 1.0, 1.0);
    panel.add(new JButton("5"), gbc);
     // Fila 1, Col 2 → Botón 5
    add_grid(gbc, 3, 1, 1, 1, 1.0, 1.0);
    panel.add(new JButton("5"), gbc);
    add_grid(gbc, 4, 0, 1, 1, 1.0, 1.0);
    panel.add(new JButton("5"), gbc);
     add_grid(gbc, 4, 1, 1, 2, 1.0, 2.0);
    panel.add(new JButton("5"), gbc);
 
    // Fila 0, Col 2 → Separador vacío
    add_grid(gbc,1 , 2, 1, 1, 1.0, 1.0);
    panel.add(Box.createRigidArea(new Dimension(20, 0)), gbc); // separador visual

                   
                    
        ventana.add(panel);
        ventana.setVisible(true);
    }
}
