package com.amkiwi.parking_model.GUI;

import javax.swing.*;
import java.awt.*;
import com.amkiwi.parking_model.Service.EstacionamientoLogic;

public class PanelTarifas extends JPanel {

    private EstacionamientoLogic logica;

    // Campos de texto para modificar los precios
    private JTextField txtTarifaAuto;
    private JTextField txtTarifaMoto;
    private JTextField txtTarifaCamioneta;
    private JButton btnGuardarTarifas;

    public PanelTarifas(EstacionamientoLogic logica) {
        this.logica = logica;

        //diseño simetrico
        this.setBackground(Color.decode("#2B2B2B"));
        this.setLayout(new GridLayout(1, 2, 25, 0));
        this.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        initPanelConfiguracion();
        initPanelInformativo();
    }

    private void initPanelConfiguracion() {
        JPanel panelConfig = new JPanel(new GridBagLayout());
        panelConfig.setBackground(Color.decode("#383838"));
        panelConfig.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.decode("#4A4A4A"), 2),
                " CONFIGURACIÓN DE TARIFAS ",
                0, 0, new Font("Arial", Font.BOLD, 16), Color.WHITE
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 20, 15, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        //tarifa de los autos
        gbc.gridx = 0; gbc.gridy = 0;
        panelConfig.add(crearEtiqueta("Tarifa Automóvil ($/Hora):"), gbc);
        txtTarifaAuto = new JTextField("20.00"); // Precio base por defecto
        estilizarCampoTexto(txtTarifaAuto);
        gbc.gridx = 1;
        panelConfig.add(txtTarifaAuto, gbc);

        //tarifa de las motos
        gbc.gridx = 0; gbc.gridy = 1;
        panelConfig.add(crearEtiqueta("Tarifa Motocicleta ($/Hora):"), gbc);
        txtTarifaMoto = new JTextField("10.00");
        estilizarCampoTexto(txtTarifaMoto);
        gbc.gridx = 1;
        panelConfig.add(txtTarifaMoto, gbc);

        //tarifa de las camionetas
        gbc.gridx = 0; gbc.gridy = 2;
        panelConfig.add(crearEtiqueta("Tarifa Camioneta ($/Hora):"), gbc);
        txtTarifaCamioneta = new JTextField("30.00");
        estilizarCampoTexto(txtTarifaCamioneta);
        gbc.gridx = 1;
        panelConfig.add(txtTarifaCamioneta, gbc);

        //boton para actualizar o aceptar
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        gbc.insets = new Insets(30, 20, 10, 20);
        btnGuardarTarifas = new JButton("APLICAR NUEVAS TARIFAS");
        btnGuardarTarifas.setBackground(Color.decode("#E67E22")); // Naranja administrativo
        btnGuardarTarifas.setForeground(Color.WHITE);
        btnGuardarTarifas.setFont(new Font("Arial", Font.BOLD, 14));
        btnGuardarTarifas.setFocusPainted(false);
        btnGuardarTarifas.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnGuardarTarifas.setPreferredSize(new Dimension(0, 45));
        
        btnGuardarTarifas.addActionListener(e -> {
        
            try {
                // Convertimos el texto de las cajas a números reales
                double precioAuto = Double.parseDouble(txtTarifaAuto.getText().trim());
                double precioMoto = Double.parseDouble(txtTarifaMoto.getText().trim());
                double precioCamioneta = Double.parseDouble(txtTarifaCamioneta.getText().trim());

                // Guardamos los valores en la pizarra RAM compartida
                logica.actualizarTarifas(precioAuto, precioMoto, precioCamioneta);

                JOptionPane.showMessageDialog(this, 
                    "¡Tarifas aplicadas globalmente en la memoria del sistema!\n\n" +
                    "• Auto: $" + precioAuto + "\n" +
                    "• Moto: $" + precioMoto + "\n" +
                    "• Camioneta: $" + precioCamioneta, 
                    "Tarifas Actualizadas", JOptionPane.INFORMATION_MESSAGE);
                
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, 
                    "Por favor, ingresa solo números válidos (ej. 25.50).", 
                    "Error de Formato", JOptionPane.ERROR_MESSAGE);
            }
            
        });
        panelConfig.add(btnGuardarTarifas, gbc);

        this.add(panelConfig);
    }

    private void initPanelInformativo() {
        JPanel panelInfo = new JPanel(new GridBagLayout());
        panelInfo.setBackground(Color.decode("#383838"));
        panelInfo.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.decode("#4A4A4A"), 2),
                " POLÍTICAS Y REGLAS DE COBRO ",
                0, 0, new Font("Arial", Font.BOLD, 16), Color.WHITE
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 20, 12, 20);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;

        //tarjeta con las horas y el dinero
        gbc.gridy = 0;
        JPanel cardRegla1 = crearTarjetaRegla("Cobro por Hora o Fracción", 
                "Cualquier minuto transcurrido después de la hora se redondeará automáticamente como una hora completa.");
        panelInfo.add(cardRegla1, gbc);

        // tarjeta en caso de haber extraviado el boleto
        gbc.gridy = 1;
        JPanel cardRegla2 = crearTarjetaRegla("Penalización por Boleto Perdido", 
                "En caso de extravío del ticket digital o físico, se aplicará una tarifa fija estándar de $150.00 MXN.");
        panelInfo.add(cardRegla2, gbc);

        this.add(panelInfo);
    }

    //metodos que ayudan al codigo
    private JLabel crearEtiqueta(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setForeground(Color.WHITE);
        return label;
    }

    private void estilizarCampoTexto(JTextField campo) {
        campo.setBackground(Color.decode("#2B2B2B"));
        campo.setForeground(Color.WHITE);
        campo.setCaretColor(Color.WHITE);
        campo.setFont(new Font("Arial", Font.PLAIN, 14));
        campo.setHorizontalAlignment(JTextField.CENTER);
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.decode("#555555"), 1),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
    }

    private JPanel crearTarjetaRegla(String titulo, String descripcion) {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBackground(Color.decode("#2B2B2B"));
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.decode("#4A4A4A"), 1),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 13));
        lblTitulo.setForeground(Color.decode("#E67E22"));

        JTextArea txtDesc = new JTextArea(descripcion);
        txtDesc.setFont(new Font("Arial", Font.PLAIN, 12));
        txtDesc.setForeground(Color.LIGHT_GRAY);
        txtDesc.setBackground(Color.decode("#2B2B2B"));
        txtDesc.setEditable(false);
        txtDesc.setLineWrap(true);
        txtDesc.setWrapStyleWord(true);

        panel.add(lblTitulo, BorderLayout.NORTH);
        panel.add(txtDesc, BorderLayout.CENTER);
        return panel;
    }
}