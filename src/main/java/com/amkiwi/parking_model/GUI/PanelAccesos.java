package com.amkiwi.parking_model.GUI;

import javax.swing.*;
import java.awt.*;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import com.amkiwi.parking_model.Utils.Config;
import com.amkiwi.parking_model.Model.Cajon;
import com.amkiwi.parking_model.Service.EstacionamientoLogic;

public class PanelAccesos extends JPanel {

    private EstacionamientoLogic logica;
    private int contadorFolio = 1001; 
    private DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");

    private JTextField txtPlacaEntrada;
    private JTextField txtFolioEntrada; 
    private JComboBox<String> cbTipoVehiculo;
    private JComboBox<Cajon> cbCajonAsignado;
    private JLabel lblHoraEntrada;
    private JButton btnRegistrarEntrada;
    private JCheckBox chkTicketDigital;

    private JTextField txtBusquedaSalida; 
    private JButton btnBuscarTicket;
    private JLabel lblFolioSalidaVal;
    private JLabel lblPlacaSalidaVal;
    private JLabel lblTiempoEstadiaVal;
    private JLabel lblMontoPagarVal;
    private JTextArea txtObservaciones;
    private JButton btnRegistrarSalida;

    private Cajon cajonSeleccionadoParaSalida = null;
    
    public PanelAccesos(EstacionamientoLogic logica) {
        this.logica = logica;

        this.setBackground(Color.decode("#2B2B2B"));
        this.setLayout(new GridLayout(1, 2, 25, 0)); 
        this.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        initPanelEntradas();
        initPanelSalidas();
        
        actualizarComboCajonesLibres();
    }

    private void initPanelEntradas() {
        JPanel panelEntrada = new JPanel(new GridBagLayout());
        panelEntrada.setBackground(Color.decode("#383838"));
        panelEntrada.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.decode("#4A4A4A"), 2),
                " REGISTRO DE ENTRADA (NUEVO TICKET) ",
                0, 0, new Font("Arial", Font.BOLD, 16), Color.WHITE
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 15, 10, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        panelEntrada.add(crearEtiqueta("Folio Ticket:"), gbc);
        txtFolioEntrada = new JTextField("TK-" + contadorFolio);
        txtFolioEntrada.setEditable(false);
        estilizarCampoTexto(txtFolioEntrada);
        gbc.gridx = 1; panelEntrada.add(txtFolioEntrada, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        panelEntrada.add(crearEtiqueta("Matrícula / Placa:"), gbc);
        txtPlacaEntrada = new JTextField();
        estilizarCampoTexto(txtPlacaEntrada);
        gbc.gridx = 1; panelEntrada.add(txtPlacaEntrada, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        panelEntrada.add(crearEtiqueta("Tipo de Vehículo:"), gbc);
        String[] tipos = {"Automóvil", "Motocicleta", "Camioneta"};
        cbTipoVehiculo = new JComboBox<>(tipos);
        estilizarCombo(cbTipoVehiculo);
        gbc.gridx = 1; panelEntrada.add(cbTipoVehiculo, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        panelEntrada.add(crearEtiqueta("Cajón Asignado:"), gbc);
        cbCajonAsignado = new JComboBox<>();
        estilizarCombo(cbCajonAsignado);
        gbc.gridx = 1; panelEntrada.add(cbCajonAsignado, gbc);

        gbc.gridx = 0; gbc.gridy = 4;
        panelEntrada.add(crearEtiqueta("Hora de Entrada:"), gbc);
        lblHoraEntrada = new JLabel(dtf.format(LocalDateTime.now()));
        lblHoraEntrada.setFont(new Font("Arial", Font.BOLD, 14));
        lblHoraEntrada.setForeground(Color.CYAN);
        gbc.gridx = 1; panelEntrada.add(lblHoraEntrada, gbc);

        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        JPanel panelTarifa = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelTarifa.setBackground(Color.decode("#2B2B2B"));
        panelTarifa.setBorder(BorderFactory.createLineBorder(Color.decode("#E67E22"), 1));
        JLabel lblTarifaInfo = new JLabel("<html><center><font color='#E67E22'><b>TARIFA VIGENTE:</b></font><br><font color='white'>Cobro según tarifa configurada</font></center></html>");
        panelTarifa.add(lblTarifaInfo);
        panelEntrada.add(panelTarifa, gbc);

        gbc.gridy = 6;
        chkTicketDigital = new JCheckBox("Generar Ticket Digital (PDF)");
        chkTicketDigital.setOpaque(false);
        chkTicketDigital.setForeground(Color.WHITE);
        chkTicketDigital.setSelected(true);
        panelEntrada.add(chkTicketDigital, gbc);

        gbc.gridy = 7; gbc.insets = new Insets(15, 15, 10, 15);
        btnRegistrarEntrada = new JButton("REGISTRAR ENTRADA");
        btnRegistrarEntrada.setBackground(Color.decode("#27AE60"));
        btnRegistrarEntrada.setForeground(Color.WHITE);
        btnRegistrarEntrada.setFont(new Font("Arial", Font.BOLD, 14));
        btnRegistrarEntrada.setFocusPainted(false);
        btnRegistrarEntrada.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnRegistrarEntrada.setPreferredSize(new Dimension(0, 45));
        
        btnRegistrarEntrada.addActionListener(e -> accionRegistrarEntrada());
        panelEntrada.add(btnRegistrarEntrada, gbc);

        this.add(panelEntrada);
    }

    private void initPanelSalidas() {
        JPanel panelSalida = new JPanel(new GridBagLayout());
        panelSalida.setBackground(Color.decode("#383838"));
        panelSalida.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(Color.decode("#4A4A4A"), 2),
                " PROCESAR SALIDA Y COBRO ",
                0, 0, new Font("Arial", Font.BOLD, 16), Color.WHITE
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 15, 8, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        panelSalida.add(crearEtiqueta("Buscar Ticket o Placa:"), gbc);
        
        JPanel panelBusqueda = new JPanel(new BorderLayout(5, 0));
        panelBusqueda.setOpaque(false);
        txtBusquedaSalida = new JTextField();
        estilizarCampoTexto(txtBusquedaSalida);
        btnBuscarTicket = new JButton("🔍");
        btnBuscarTicket.setBackground(Color.decode("#34495E"));
        btnBuscarTicket.setForeground(Color.WHITE);
        btnBuscarTicket.setFocusPainted(false);
        
        btnBuscarTicket.addActionListener(e -> accionBuscarVehiculo());
        panelBusqueda.add(txtBusquedaSalida, BorderLayout.CENTER);
        panelBusqueda.add(btnBuscarTicket, BorderLayout.EAST);
        gbc.gridx = 1; panelSalida.add(panelBusqueda, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2;
        JSeparator sep = new JSeparator();
        sep.setForeground(Color.decode("#4A4A4A"));
        panelSalida.add(sep, gbc);
        gbc.gridwidth = 1;

        gbc.gridx = 0; gbc.gridy = 2; panelSalida.add(crearEtiqueta("Folio Activo:"), gbc);
        lblFolioSalidaVal = new JLabel("---");
        lblFolioSalidaVal.setFont(new Font("Arial", Font.PLAIN, 14));
        lblFolioSalidaVal.setForeground(Color.LIGHT_GRAY);
        gbc.gridx = 1; panelSalida.add(lblFolioSalidaVal, gbc);

        gbc.gridx = 0; gbc.gridy = 3; panelSalida.add(crearEtiqueta("Vehículo Placa:"), gbc);
        lblPlacaSalidaVal = new JLabel("---");
        lblPlacaSalidaVal.setFont(new Font("Arial", Font.PLAIN, 14));
        lblPlacaSalidaVal.setForeground(Color.LIGHT_GRAY);
        gbc.gridx = 1; panelSalida.add(lblPlacaSalidaVal, gbc);

        gbc.gridx = 0; gbc.gridy = 4; panelSalida.add(crearEtiqueta("Tiempo de Estadía:"), gbc);
        lblTiempoEstadiaVal = new JLabel("0 hrs 00 mins");
        lblTiempoEstadiaVal.setFont(new Font("Arial", Font.BOLD, 14));
        lblTiempoEstadiaVal.setForeground(Color.YELLOW);
        gbc.gridx = 1; panelSalida.add(lblTiempoEstadiaVal, gbc);

        gbc.gridx = 0; gbc.gridy = 5; panelSalida.add(crearEtiqueta("Monto Total a Pagar:"), gbc);
        lblMontoPagarVal = new JLabel("$ 0.00 MXN");
        lblMontoPagarVal.setFont(new Font("Arial", Font.BOLD, 18));
        lblMontoPagarVal.setForeground(Color.decode("#2ECC71")); 
        gbc.gridx = 1; panelSalida.add(lblMontoPagarVal, gbc);

        gbc.gridx = 0; gbc.gridy = 6; panelSalida.add(crearEtiqueta("Observaciones/Daños:"), gbc);
        txtObservaciones = new JTextArea(3, 20);
        txtObservaciones.setLineWrap(true);
        txtObservaciones.setWrapStyleWord(true);
        txtObservaciones.setBackground(Color.decode("#2B2B2B"));
        txtObservaciones.setForeground(Color.WHITE);
        JScrollPane scrollObs = new JScrollPane(txtObservaciones);
        gbc.gridx = 1; panelSalida.add(scrollObs, gbc);

        gbc.gridx = 0; gbc.gridy = 7; gbc.gridwidth = 2;
        gbc.insets = new Insets(15, 15, 10, 15);
        btnRegistrarSalida = new JButton("PROCESAR PAGO Y DAR SALIDA");
        btnRegistrarSalida.setBackground(Color.decode("#C0392B"));
        btnRegistrarSalida.setForeground(Color.WHITE);
        btnRegistrarSalida.setFont(new Font("Arial", Font.BOLD, 14));
        btnRegistrarSalida.setFocusPainted(false);
        btnRegistrarSalida.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnRegistrarSalida.setPreferredSize(new Dimension(0, 45));
        
        btnRegistrarSalida.addActionListener(e -> accionProcesarSalida());
        panelSalida.add(btnRegistrarSalida, gbc);

        this.add(panelSalida);
    }

    public void actualizarComboCajonesLibres() {
        cbCajonAsignado.removeAllItems();

        for (Cajon c : logica.getListaCajones()) {
            if (c.getEstado().equalsIgnoreCase("LIBRE")) {
                cbCajonAsignado.addItem(c);
            }
        }
    }

    private void accionRegistrarEntrada() {
        String placa = txtPlacaEntrada.getText().trim().toUpperCase();
        Cajon cajonSeleccionado = (Cajon) cbCajonAsignado.getSelectedItem();

        if (placa.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor ingrese una matrícula/placa válida.", "Campo Vacío", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (cajonSeleccionado == null) {
            JOptionPane.showMessageDialog(this, "No hay cajones disponibles en este momento.", "Estacionamiento Lleno", JOptionPane.ERROR_MESSAGE);
            return;
        }

        cajonSeleccionado.setEstado("OCUPADO");
        cajonSeleccionado.setPlacaVehiculo(placa);
        cajonSeleccionado.setFolioTicket(txtFolioEntrada.getText());
        cajonSeleccionado.setHoraEntradaReal(LocalDateTime.now());
        cajonSeleccionado.setTipoVehiculo(cbTipoVehiculo.getSelectedItem().toString());

        String ticketMsg = " --- TICKET DE ENTRADA GENERADO --- \n\n" +
                           "Folio: " + txtFolioEntrada.getText() + "\n" +
                           "Placa: " + placa + "\n" +
                           "Vehículo: " + cbTipoVehiculo.getSelectedItem() + "\n" +
                           "Cajón Ocupado: " + cajonSeleccionado.getId() + "\n" +
                           "Ingreso: " + dtf.format(cajonSeleccionado.getHoraEntradaReal()) + "\n\n" +
                           "¡Ticket guardado con éxito!";
        JOptionPane.showMessageDialog(this, ticketMsg, "Impresión de Comprobante", JOptionPane.INFORMATION_MESSAGE);

        txtPlacaEntrada.setText("");
        contadorFolio++;
        txtFolioEntrada.setText("TK-" + contadorFolio);
        lblHoraEntrada.setText(dtf.format(LocalDateTime.now()));
        
        actualizarComboCajonesLibres();
    }

    private void accionBuscarVehiculo() {
        String busqueda = txtBusquedaSalida.getText().trim().toUpperCase();
        if (busqueda.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Escriba una placa o folio para buscar.", "Error de Búsqueda", JOptionPane.WARNING_MESSAGE);
            return;
        }

        cajonSeleccionadoParaSalida = null;

        for (Cajon c : logica.getListaCajones()) {
            if (c.getEstado().equalsIgnoreCase("OCUPADO") && 
               (busqueda.equals(c.getPlacaVehiculo()) || busqueda.equals(c.getFolioTicket()))) {
                cajonSeleccionadoParaSalida = c;
                break;
            }
        }

        if (cajonSeleccionadoParaSalida != null) {
            lblFolioSalidaVal.setText(cajonSeleccionadoParaSalida.getFolioTicket());
            lblPlacaSalidaVal.setText(cajonSeleccionadoParaSalida.getPlacaVehiculo());

            LocalDateTime ahora = LocalDateTime.now();
            LocalDateTime entrada = cajonSeleccionadoParaSalida.getHoraEntradaReal();
            Duration duracion = Duration.between(entrada, ahora);
            
            long horas = duracion.toHours();
            long minutes = duracion.toMinutes() % 60;
            
            lblTiempoEstadiaVal.setText(horas + " hrs " + minutes + " mins");

            long horasACobrar = horas;
            if (minutes > 0 || horas == 0) {
                horasACobrar++;
            }

            // MODIFICACIÓN ASIGNADA: Buscamos qué tipo de vehículo es y aplicamos su tarifa desde la lógica
            String tipoVehiculo = cajonSeleccionadoParaSalida.getTipoVehiculo();
            double tarifaAplicable = 20.0; // Respaldo base

            if (tipoVehiculo.equalsIgnoreCase("Automóvil")) {
                tarifaAplicable = logica.getTarifaAuto();
            } else if (tipoVehiculo.equalsIgnoreCase("Motocicleta")) {
                tarifaAplicable = logica.getTarifaMoto();
            } else if (tipoVehiculo.equalsIgnoreCase("Camioneta")) {
                tarifaAplicable = logica.getTarifaCamioneta();
            }

            // Operación matemática con el costo dinámico
            double totalPagar = horasACobrar * tarifaAplicable;
            lblMontoPagarVal.setText("$ " + String.format("%.2f", totalPagar) + " MXN");

        } else {
            JOptionPane.showMessageDialog(this, "No se encontró ningún vehículo activo con esa placa o folio.", "No Encontrado", JOptionPane.ERROR_MESSAGE);
            limpiarCamposSalida();
        }
    }

    private void accionProcesarSalida() {
        if (cajonSeleccionadoParaSalida == null) {
            JOptionPane.showMessageDialog(this, "Primero debe buscar un ticket activo para procesar el cobro.", "Error de Operación", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String recibo = " --- COMPROBANTE DE PAGO --- \n\n" +
                        "Folio: " + cajonSeleccionadoParaSalida.getFolioTicket() + "\n" +
                        "Placa: " + cajonSeleccionadoParaSalida.getPlacaVehiculo() + "\n" +
                        "Monto Cobrado: " + lblMontoPagarVal.getText() + "\n" +
                        "Observaciones: " + txtObservaciones.getText() + "\n\n" +
                        "Cajón número " + cajonSeleccionadoParaSalida.getId() + " ha sido liberado.";
        JOptionPane.showMessageDialog(this, recibo, "Pago Exitoso", JOptionPane.INFORMATION_MESSAGE);

        cajonSeleccionadoParaSalida.setEstado("LIBRE");
        cajonSeleccionadoParaSalida.setPlacaVehiculo(null);
        cajonSeleccionadoParaSalida.setFolioTicket(null);
        cajonSeleccionadoParaSalida.setHoraEntradaReal(null);

        limpiarCamposSalida();
        txtBusquedaSalida.setText("");
        actualizarComboCajonesLibres();
    }

    private void limpiarCamposSalida() {
        lblFolioSalidaVal.setText("---");
        lblPlacaSalidaVal.setText("---");
        lblTiempoEstadiaVal.setText("0 hrs 00 mins");
        lblMontoPagarVal.setText("$ 0.00 MXN");
        txtObservaciones.setText("");
        cajonSeleccionadoParaSalida = null;
    }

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
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.decode("#555555"), 1),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
    }

    private void estilizarCombo(JComboBox<?> combo) {
        combo.setBackground(Color.decode("#2B2B2B"));
        combo.setForeground(Color.WHITE);
        combo.setFont(new Font("Arial", Font.PLAIN, 14));
    }
}