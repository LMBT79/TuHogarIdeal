import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class VentanaDatosPropiedad extends JFrame {

    // Componentes de la interfaz
    private JTextField nombreField, primerApellidoField, segundoApellidoField, emailField;
    private JTextField direccionField, añoConstruccionField;
    private JComboBox<String> tipoOperacionCombo;
    private JSlider precioSlider;
    private JLabel precioLabel;

    public VentanaDatosPropiedad() {
        setTitle("Recogida de Datos");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel principal con un BoxLayout para organizar los componentes en vertical
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));

        // Panel para Datos del Cliente
        JPanel panelCliente = new JPanel(new GridLayout(0, 2, 10, 10));
        panelCliente.setBorder(BorderFactory.createTitledBorder("Datos del Cliente"));

        panelCliente.add(new JLabel("Nombre:"));
        nombreField = new JTextField();
        panelCliente.add(nombreField);

        panelCliente.add(new JLabel("Primer Apellido:"));
        primerApellidoField = new JTextField();
        panelCliente.add(primerApellidoField);

        panelCliente.add(new JLabel("Segundo Apellido:"));
        segundoApellidoField = new JTextField();
        panelCliente.add(segundoApellidoField);

        panelCliente.add(new JLabel("Email:"));
        emailField = new JTextField();
        panelCliente.add(emailField);

        // Panel para Datos de la Vivienda
        JPanel panelVivienda = new JPanel(new GridLayout(0, 2, 10, 10));
        panelVivienda.setBorder(BorderFactory.createTitledBorder("Datos de la Vivienda"));

        panelVivienda.add(new JLabel("Dirección:"));
        direccionField = new JTextField();
        panelVivienda.add(direccionField);

        panelVivienda.add(new JLabel("Año de Construcción:"));
        añoConstruccionField = new JTextField();
        panelVivienda.add(añoConstruccionField);

        panelVivienda.add(new JLabel("Tipo de Operación:"));
        tipoOperacionCombo = new JComboBox<>(new String[]{"Compra", "Alquiler"});
        panelVivienda.add(tipoOperacionCombo);

        panelVivienda.add(new JLabel("Precio de Referencia (€):"));
        precioSlider = new JSlider(0, 500000, 100000);
        precioSlider.setMajorTickSpacing(150000);
        precioSlider.setPaintTicks(true);
        precioSlider.setPaintLabels(true);
        precioLabel = new JLabel("Precio: 100000 €");
        panelVivienda.add(precioSlider);
        panelVivienda.add(precioLabel);

        // Actualizar el label del precio cuando se mueve el slider
        precioSlider.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                precioLabel.setText("Precio: " + precioSlider.getValue() + " €");
            }
        });

        // Botón para enviar datos
        JButton enviarButton = new JButton("Enviar datos");
        enviarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                enviarDatos();
            }
        });

        // Añadir paneles al panel principal
        panelPrincipal.add(panelCliente);
        panelPrincipal.add(panelVivienda);
        panelPrincipal.add(enviarButton);

        add(panelPrincipal);
    }

    // Método para validar los campos y mostrar mensajes de error si hay problemas
    private void enviarDatos() {
        String nombre = nombreField.getText();
        String primerApellido = primerApellidoField.getText();
        String segundoApellido = segundoApellidoField.getText();
        String email = emailField.getText();
        String direccion = direccionField.getText();
        String añoConstruccion = añoConstruccionField.getText();

        // Validación de campos vacíos
        if (nombre.isEmpty() || primerApellido.isEmpty() || email.isEmpty() || direccion.isEmpty() || añoConstruccion.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, complete todos los campos obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Validación de email
        if (!email.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
            JOptionPane.showMessageDialog(this, "Por favor, ingrese un email válido.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Validación de año de construcción
        try {
            int año = Integer.parseInt(añoConstruccion);
            if (año < 1000 || año > 9999) {
                JOptionPane.showMessageDialog(this, "El año de construcción debe ser un valor numérico de 4 dígitos.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El año de construcción debe ser un valor numérico.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        JOptionPane.showMessageDialog(this, "Datos enviados correctamente.", "Información", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaDatosPropiedad ventana = new VentanaDatosPropiedad();
            ventana.setVisible(true);
        });
    }
}


