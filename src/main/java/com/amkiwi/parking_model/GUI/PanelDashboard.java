package com.amkiwi.parking_model.GUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import com.amkiwi.parking_model.Utils.Config;
import com.amkiwi.parking_model.Model.Cajon;
import com.amkiwi.parking_model.Service.EstacionamientoLogic;

public class PanelDashboard extends JPanel {
    
    private EstacionamientoLogic logica;
    private JPanel panelMapa;
    private ArrayList<JButton> botonesCajones;
    
    private JLabel lblDisponibles;
    private JLabel lblOcupados;
    private JLabel lblApartados;

    private ImageIcon iconoCarro;
    private ImageIcon iconoCarroApartado;
    private final String RUTA_IMAGENES = "/com/mycompany/estacionamiento/IMAGES/";

 
    public PanelDashboard(EstacionamientoLogic logica) {
        this.logica = logica;
        this.botonesCajones = new ArrayList<>();
        
        this.setLayout(new BorderLayout(15, 15));
        this.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        this.setBackground(Color.decode("#2B2B2B")); 
        
        initContenedores();
        initMapaEstacionamiento();
    }
    
    private ImageIcon ajustarImagen(String ruta, int ancho, int alto) {
        java.net.URL imgURL = getClass().getResource(ruta);
        
        if (imgURL != null) {
            ImageIcon iconoOriginal = new ImageIcon(imgURL);
            Image imagenEscalada = iconoOriginal.getImage().getScaledInstance(ancho, alto, Image.SCALE_SMOOTH);
            return new ImageIcon(imagenEscalada);
        } else {
            System.err.println("No se pudo encontrar el recurso: " + ruta);
            return null;
        }
    }
    
    private void initContenedores() {
        JPanel panelContadores = new JPanel(new GridLayout(1, 3, 15, 0));
        panelContadores.setOpaque(false);
        
        lblDisponibles = crearTarjetaEstadistica("Disponibles: " + Config.TOTAL_CAJONES, Config.COLOR_LIBRE);
        lblOcupados = crearTarjetaEstadistica("Ocupados: 0", Config.COLOR_OCUPADO);
        lblApartados = crearTarjetaEstadistica("Reservados: 0", Config.COLOR_APARTADO);
        
        panelContadores.add(lblDisponibles);
        panelContadores.add(lblOcupados);
        panelContadores.add(lblApartados);
        
        this.add(panelContadores, BorderLayout.NORTH);
    }
    
    private void initMapaEstacionamiento() {
        ImageIcon fondoG = ajustarImagen(RUTA_IMAGENES + "fondogris.png", 800, 500);

        panelMapa = new JPanel(new GridLayout(Config.FILAS, Config.COLUMNAS, 25, 25)) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (fondoG != null) {
                    g.drawImage(fondoG.getImage(), 0, 0, getWidth(), getHeight(), this);
                }
            }
        };
        
        panelMapa.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.decode("#383838"), 2), 
            " PLANO SUBTERRÁNEO DEL ESTACIONAMIENTO ", 
            0, 0, new Font("Arial", Font.BOLD, 16), Color.WHITE)
        );
        
        iconoCarro = ajustarImagen(RUTA_IMAGENES + "carroblanco.png", 250, 250);
        iconoCarroApartado = ajustarImagen(RUTA_IMAGENES + "carroblancoocupado.png", 250, 250);
        
        ArrayList<Cajon> cajones = logica.getListaCajones();
        
        for (Cajon cajon : cajones) {
            JButton btnCajon = new JButton();
            
            btnCajon.setContentAreaFilled(false);
            btnCajon.setFocusPainted(false);
            btnCajon.setCursor(new Cursor(Cursor.HAND_CURSOR));
            
            btnCajon.setHorizontalTextPosition(SwingConstants.CENTER);
            btnCajon.setVerticalTextPosition(SwingConstants.BOTTOM);
         
            btnCajon.setIcon(null); 
            btnCajon.setBorder(BorderFactory.createLineBorder(Config.COLOR_LIBRE, 2));
            
            btnCajon.setForeground(Color.GREEN);
            btnCajon.setText("<html><center><font color='white'><b>CAJÓN " + cajon.getId() + "</b></font><br><br><b>LIBRE</b></center></html>");
            
            btnCajon.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    intercambiarEstadoManual(cajon, btnCajon);
                }
            });
            
            botonesCajones.add(btnCajon);
            panelMapa.add(btnCajon);
        }
        
        this.add(panelMapa, BorderLayout.CENTER);
        actualizarContadores();
    }    
        
    private void intercambiarEstadoManual(Cajon cajon, JButton boton) {
        String estadoActual = cajon.getEstado().trim().toUpperCase();
        String nuevoEstado = "LIBRE";
        
        Icon nuevoIcono = null; 
        Color colorBorde = Config.COLOR_LIBRE;
        Color colorTextoJava = Color.GREEN;
            
        if (estadoActual.equals("LIBRE")) {
            nuevoEstado = "OCUPADO";
            nuevoIcono = iconoCarro;
            colorBorde = Config.COLOR_OCUPADO;
            colorTextoJava = Color.RED;
            
        } else if (estadoActual.equals("OCUPADO")) {
            nuevoEstado = "APARTADO";
            nuevoIcono = iconoCarroApartado; 
            colorBorde = Config.COLOR_APARTADO;
            colorTextoJava = Color.CYAN;
        }
     
        cajon.setEstado(nuevoEstado);
        boton.setIcon(nuevoIcono); 
        boton.setBorder(BorderFactory.createLineBorder(colorBorde, 2)); 
        
        boton.setForeground(colorTextoJava);
        boton.setText("<html><center><font color='white'><b>CAJÓN " + cajon.getId() + "</b></font><br><br><b>" + nuevoEstado + "</b></center></html>");
            
        actualizarContadores();
    }
    
    private void actualizarContadores() {
        int libres = 0, ocupados = 0, apartados = 0;
        
        for (Cajon c : logica.getListaCajones()) {
            switch (c.getEstado().trim().toUpperCase()) {
                case "LIBRE" -> libres++;
                case "OCUPADO" -> ocupados++;
                case "APARTADO" -> apartados++;
            }
        }
        
        lblDisponibles.setText("Disponibles: " + libres);
        lblOcupados.setText("Ocupados: " + ocupados);
        lblApartados.setText("Reservados: " + apartados);
    }
    
    private JLabel crearTarjetaEstadistica(String texto, Color colorFondo) {
        JLabel label = new JLabel(texto, SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setOpaque(true);
        label.setBackground(Color.decode("#383838")); 
        label.setForeground(Color.WHITE);
        label.setBorder(BorderFactory.createLineBorder(colorFondo, 2)); 
        return label;
    }  

    public void refrescarMapa() {
        
        ArrayList<Cajon> cajones = logica.getListaCajones(); //se manda a traeer la lista de cajones actualizada desde la RAM compartida
        
        //se recorre el arreglo posicion por posicion
        for (int i = 0; i < cajones.size(); i++) {
            Cajon cajon = cajones.get(i);//extrae los dotos logicos (estado, placa, etc)
            JButton boton = botonesCajones.get(i);//extrae el boton fisico de la pantalla de netbeans
            
            //se sincroniza el boton dependiendo de lo que diga el objeto Cajon
            if (cajon.getEstado().equalsIgnoreCase("LIBRE")) {
                
                boton.setIcon(null);
                boton.setBorder(BorderFactory.createLineBorder(Config.COLOR_LIBRE, 2));
                boton.setForeground(Color.GREEN);
                boton.setText("<html><center><font color='white'><b>CAJÓN " + cajon.getId() + "</b></font><br><br><b>LIBRE</b></center></html>");
                
            } else if (cajon.getEstado().equalsIgnoreCase("OCUPADO")) {
                
                boton.setIcon(iconoCarro);
                boton.setBorder(BorderFactory.createLineBorder(Config.COLOR_OCUPADO, 2));
                boton.setForeground(Color.RED);
                boton.setText("<html><center><font color='white'><b>CAJÓN " + cajon.getId() + "</b></font><br><br><b>OCUPADO</b></center></html>");
                
            } else if (cajon.getEstado().equalsIgnoreCase("APARTADO")) {
                
                boton.setIcon(iconoCarroApartado);
                boton.setBorder(BorderFactory.createLineBorder(Config.COLOR_APARTADO, 2));
                boton.setForeground(Color.CYAN);
                boton.setText("<html><center><font color='white'><b>CAJÓN " + cajon.getId() + "</b></font><br><br><b>APARTADO</b></center></html>");
                
            }
            
        }
        
        //recalcula los numeros de las tarjetas estadisticas de arriba (Disponible, Ocupados, Reservados)
        actualizarContadores();
        
    }
}