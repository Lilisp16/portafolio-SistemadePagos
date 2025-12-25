import javax.swing.*;
import java.awt.*;
import java.text.NumberFormat; // Para formato con separador de miles
import com.formdev.flatlaf.FlatIntelliJLaf;
import javax.swing.SwingUtilities;

public class GuiSwing extends JFrame {

    // Referencia al metodo de pago actual (Tarjeta, PayPal o Transferencia)
    private MetodoPago metodoPago;

    // Etiqueta donde se muestra el saldo
    private JLabel lblSaldo;

    // Campo donde el usuario escribe el monto
    private JTextField txtMonto;

    // Área de texto para mostrar mensajes (pagos, reembolsos)
    private JTextArea txtResultado;

    // ComboBox para seleccionar el metodo de pago
    private JComboBox<String> comboMetodo;

    // CONSTRUCTOR: aquí se arma toda la ventana
    public GuiSwing() {

        //  Título de la ventana
        setTitle("SISTEMA DE PAGO");

        //  Tamaño de la ventana
        setSize(500, 400);

        //  Cierra el programa al cerrar la ventana
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //  Centra la ventana en la pantalla
        setLocationRelativeTo(null);


        // ---------------- PANEL PRINCIPAL ----------------
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(10, 10));
        // Margen alrededor del panel principal
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(panel);


        // ---------------- PANEL SUPERIOR ----------------
        JPanel panelTop = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.add(panelTop, BorderLayout.NORTH);

        // Fuente para etiquetas
        Font fontLabel = new Font("Segoe UI", Font.BOLD, 14);

        // Fuente para saldo
        Font fontSaldo = new Font("Segoe UI", Font.BOLD, 22);

        // Fuente para resultados
        Font fontResultado = new Font("Segoe UI", Font.PLAIN, 14);

        // Texto: Metodo de Pago
        JLabel lblMetodo = new JLabel("Método de Pago:");
        lblMetodo.setFont(fontLabel);
        panelTop.add(lblMetodo);

        // ComboBox con los métodos
        comboMetodo = new JComboBox<>(new String[]{
                "Tarjeta de Crédito",
                "PayPal",
                "Transferencia Bancaria"
        });
        comboMetodo.setFont(fontLabel);
        panelTop.add(comboMetodo);

        // Texto: Monto
        JLabel lblMonto = new JLabel("Monto:");
        lblMonto.setFont(fontLabel);
        panelTop.add(lblMonto);

        // Campo para ingresar el monto
        txtMonto = new JTextField();
        txtMonto.setFont(fontLabel);
        txtMonto.setBorder(BorderFactory.createCompoundBorder(
                txtMonto.getBorder(),
                BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        panelTop.add(txtMonto);

        // Texto: Saldo Disponible
        JLabel lblSaldoTexto = new JLabel("Saldo Disponible:");
        lblSaldoTexto.setFont(fontLabel);
        panelTop.add(lblSaldoTexto);

        // Label donde se muestra el saldo
        lblSaldo = new JLabel("$0.00");
        lblSaldo.setFont(fontSaldo);
        lblSaldo.setForeground(Color.DARK_GRAY);
        panelTop.add(lblSaldo);

        // ---------------- PANEL BOTONES ----------------
        JPanel panelBotones = new JPanel();

        JButton btnPagar = new JButton("Pagar");
        JButton btnReembolsar = new JButton("Reembolsar");

        btnPagar.setFont(fontLabel);
        btnReembolsar.setFont(fontLabel);

        panelBotones.add(btnPagar);
        panelBotones.add(btnReembolsar);

        panel.add(panelBotones, BorderLayout.CENTER);

        // ---------------- ÁREA DE RESULTADOS ----------------
        txtResultado = new JTextArea();
        txtResultado.setEditable(false);
        txtResultado.setFont(fontResultado);
        txtResultado.setBackground(new Color(245, 245, 245));
        txtResultado.setForeground(Color.BLACK);
        txtResultado.setLineWrap(true);
        txtResultado.setWrapStyleWord(true);

        panel.add(new JScrollPane(txtResultado), BorderLayout.SOUTH);

        // ---------------- INICIALIZA EL METODO DE PAGO ----------------
        cambiarMetodoPago();

        // ---------------- EVENTOS ----------------
        comboMetodo.addActionListener(e -> cambiarMetodoPago());
        btnPagar.addActionListener(e -> realizarPago());
        btnReembolsar.addActionListener(e -> reembolsarPago());
    }

    // Cambia el metodo de pago según lo seleccionado
    private void cambiarMetodoPago() {
        String seleccion = (String) comboMetodo.getSelectedItem();

        switch (seleccion) {
            case "Tarjeta de Crédito":
                metodoPago = new TarjetaCredito(2000);
                break;
            case "PayPal":
                metodoPago = new PayPal(8000);
                break;
            case "Transferencia Bancaria":
                metodoPago = new TransferenciaBancaria(4000);
                break;
        }

        actualizarSaldo();
        txtResultado.setText("Método seleccionado: " + seleccion + "\n");
    }

    // Realiza un pago mostrando comisiones y totales y validando saldo
    private void realizarPago() {
        try {
            double monto = Double.parseDouble(txtMonto.getText());
            String info = "";

            NumberFormat nf = NumberFormat.getInstance(); // Para separar miles
            nf.setMinimumFractionDigits(2);
            nf.setMaximumFractionDigits(2);

            // ---------------- VALIDAR SALDO ----------------
            double totalConComision = monto;
            if (metodoPago instanceof PayPal) {
                totalConComision += monto * 0.02;
            } else if (metodoPago instanceof TransferenciaBancaria) {
                totalConComision += 5;
            }

            if (totalConComision > metodoPago.getSaldoDisponible()) {
                JOptionPane.showMessageDialog(this, "Saldo insuficiente para realizar el pago.");
                return; // Detiene ejecución si no hay saldo
            }

            // ---------------- REALIZAR PAGO ----------------
            if (metodoPago instanceof PayPal) {
                PayPal p = (PayPal) metodoPago;
                double comision = monto * 0.02;
                double total = monto + comision;
                p.realizarPago(monto);
                info = "Pago realizado: $" + nf.format(monto)
                        + "\nComisión del 2%: $" + nf.format(comision)
                        + "\nTotal: $" + nf.format(total) + "\n";
            } else if (metodoPago instanceof TransferenciaBancaria) {
                TransferenciaBancaria t = (TransferenciaBancaria) metodoPago;
                double comision = 5;
                double total = monto + comision;
                t.realizarPago(monto);
                info = "Pago realizado: $" + nf.format(monto)
                        + "\nComisión de: $" + nf.format(comision)
                        + "\nTotal: $" + nf.format(total) + "\n";
            } else {
                metodoPago.realizarPago(monto);
                info = "Pago realizado: $" + nf.format(monto) + "\n";
            }

            txtResultado.append(info);
            actualizarSaldo();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese un monto válido");
        }
    }

    // Realiza un reembolso mostrando info
    private void reembolsarPago() {
        try {
            double monto = Double.parseDouble(txtMonto.getText());
            String info = "";

            NumberFormat nf = NumberFormat.getInstance(); // Para separar miles
            nf.setMinimumFractionDigits(2);
            nf.setMaximumFractionDigits(2);

            if (metodoPago instanceof PayPal) {
                PayPal p = (PayPal) metodoPago;
                double comision = monto * 0.02;
                double total = monto + comision;
                p.reembolsarPago(monto);
                info = "Reembolso realizado: $" + nf.format(monto)
                        + "\nComisión: $" + nf.format(comision)
                        + "\nTotal: $" + nf.format(total) + "\n";
            } else if (metodoPago instanceof TransferenciaBancaria) {
                TransferenciaBancaria t = (TransferenciaBancaria) metodoPago;
                double comision = 5;
                double total = monto + comision;
                t.reembolsarPago(monto);
                info = "Reembolso realizado: $" + nf.format(monto)
                        + "\nComisión: $" + nf.format(comision)
                        + "\nTotal: $" + nf.format(total) + "\n";
            } else {
                metodoPago.reembolsarPago(monto);
                info = "Reembolso realizado: $" + nf.format(monto) + "\n";
            }

            txtResultado.append(info);
            actualizarSaldo();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese un monto válido");
        }
    }

    // Actualiza el label del saldo con separadores de miles
    private void actualizarSaldo() {
        NumberFormat nf = NumberFormat.getInstance();
        nf.setMinimumFractionDigits(2);
        nf.setMaximumFractionDigits(2);
        lblSaldo.setText("$ " + nf.format(metodoPago.getSaldoDisponible()));
    }

    // ---------------- MAIN ----------------
    public static void main(String[] args) {

        // Activa el look moderno FlatLaf
        FlatIntelliJLaf.setup();

        // Bordes redondeados
        UIManager.put("Button.arc", 15);
        UIManager.put("TextComponent.arc", 10);
        UIManager.put("Component.arc", 12);

        // Ejecutar GUI
        SwingUtilities.invokeLater(() -> new GuiSwing().setVisible(true));
    }
}
