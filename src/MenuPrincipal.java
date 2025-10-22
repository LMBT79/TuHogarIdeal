import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.CategoryDataset;
import org.jfree.data.category.DefaultCategoryDataset;

public class MenuPrincipal extends JFrame {

    public MenuPrincipal() {
        setTitle("Tu Hogar Ideal");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Logo
        JLabel logoLabel = new JLabel("", SwingConstants.CENTER);
        logoLabel.setFont(new Font("Arial", Font.BOLD, 24));
        logoLabel.setIcon(new ImageIcon("C:\\Users\\lmbto\\OneDrive\\Escritorio\\2º DAM\\Desarrollo de Interfaces\\hogarideal\\resources\\resources\\logo.png"));
        add(logoLabel, BorderLayout.NORTH);

        // Panel de botones con iconos
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 3, 10, 10));

        JButton btnRecogidaDatos = new JButton("Recogida de Datos", new ImageIcon("C:\\Users\\lmbto\\OneDrive\\Escritorio\\2º DAM\\Desarrollo de Interfaces\\hogarideal\\resources\\resources\\data_entry.png"));
        JButton btnConsultasRealizadas = new JButton("Consultas Realizadas", new ImageIcon("C:\\Users\\lmbto\\OneDrive\\Escritorio\\2º DAM\\Desarrollo de Interfaces\\hogarideal\\resources\\resources\\sales.png"));
        JButton btnGraficoCategorias = new JButton("Gráfico de Categorías", new ImageIcon("C:\\Users\\lmbto\\OneDrive\\Escritorio\\2º DAM\\Desarrollo de Interfaces\\hogarideal\\resources\\resources\\chart.png"));

        // Opcional: Cambiar posición de texto e ícono
        btnRecogidaDatos.setHorizontalTextPosition(SwingConstants.CENTER);
        btnRecogidaDatos.setVerticalTextPosition(SwingConstants.BOTTOM);

        btnConsultasRealizadas.setHorizontalTextPosition(SwingConstants.CENTER);
        btnConsultasRealizadas.setVerticalTextPosition(SwingConstants.BOTTOM);

        btnGraficoCategorias.setHorizontalTextPosition(SwingConstants.CENTER);
        btnGraficoCategorias.setVerticalTextPosition(SwingConstants.BOTTOM);

        // Acción para abrir la ventana de "Recogida de Datos"
        btnRecogidaDatos.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                VentanaDatosPropiedad ventanaDatos = new VentanaDatosPropiedad();
                ventanaDatos.setVisible(true);
            }
        });

        btnConsultasRealizadas.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Lista de Consultas Realizadas");
            }
        });

        btnGraficoCategorias.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                mostrarGrafico();
            }
        });

        buttonPanel.add(btnRecogidaDatos);
        buttonPanel.add(btnConsultasRealizadas);
        buttonPanel.add(btnGraficoCategorias);
        add(buttonPanel, BorderLayout.CENTER);

        // Barra de menú
        JMenuBar menuBar = new JMenuBar();
        JMenu menuOpciones = new JMenu("Opciones");

        JMenuItem menuItemRecogidaDatos = new JMenuItem("Recogida de Datos");
        JMenuItem menuItemConsultasRealizadas = new JMenuItem("Consultas Realizadas");
        JMenuItem menuItemGraficoCategorias = new JMenuItem("Gráfico de Categorías");

        menuItemRecogidaDatos.addActionListener(e -> {
            VentanaDatosPropiedad ventanaDatos = new VentanaDatosPropiedad();
            ventanaDatos.setVisible(true);
        });
        menuItemConsultasRealizadas.addActionListener(e -> JOptionPane.showMessageDialog(null, "Lista de Consultas Realizadas"));
        menuItemGraficoCategorias.addActionListener(e -> mostrarGrafico());

        menuOpciones.add(menuItemRecogidaDatos);
        menuOpciones.add(menuItemConsultasRealizadas);
        menuOpciones.add(menuItemGraficoCategorias);

        menuBar.add(menuOpciones);
        setJMenuBar(menuBar);
    }

    private void mostrarGrafico() {
        CategoryDataset dataset = crearDataset();
        JFreeChart barChart = ChartFactory.createBarChart(
                "Consultas por Categoría de Precio",
                "Categoría",
                "Cantidad",
                dataset
        );

        ChartPanel chartPanel = new ChartPanel(barChart);
        JFrame frame = new JFrame("Gráfico de Categorías");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.getContentPane().add(chartPanel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private CategoryDataset crearDataset() {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        dataset.addValue(10, "Cantidad", "Premium");
        dataset.addValue(20, "Cantidad", "Intermedio");
        dataset.addValue(30, "Cantidad", "Económico");
        return dataset;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MenuPrincipal menu = new MenuPrincipal();
            menu.setVisible(true);
        });
    }
}
