package com.amkiwi.parking_model.GUI;

import javax.swing.*;
import java.awt.*;
import com.amkiwi.parking_model.Service.EstacionamientoLogic;

public class MainFrame extends JFrame{
    
   private JPanel menuLateral; 
   private JPanel contenedorPrincipal;
   private CardLayout cardLayout;
   
   public MainFrame(){
       
       setTitle("Administración De Estacionamiento");
       setSize(1280, 778);
       setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       setLocationRelativeTo(null);
       
       initComponentes();
   }
   
   private void initComponentes(){
       
       this.setLayout(new BorderLayout());
       
       menuLateral = new JPanel();
       menuLateral.setBackground(Color.decode("#252525"));
       menuLateral.setPreferredSize(new Dimension (250, 700));
       menuLateral.setLayout(new BoxLayout(menuLateral, BoxLayout.Y_AXIS));
       
       JLabel lblTitulo = new JLabel("PARKING ADMIN");
       lblTitulo.setForeground(Color.WHITE);
       lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
       lblTitulo.setBorder(BorderFactory.createEmptyBorder(20, 20 ,30, 20));
       lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
       menuLateral.add(lblTitulo);
       
       JButton btnDashboard = crearBotonMenu("DASHBOARD");
       JButton btnAccesos = crearBotonMenu("ENTRADAS Y SALIDAS");
       JButton btnTarifas = crearBotonMenu("TARIFAS Y PAGOS");
       JButton btnReportes = crearBotonMenu("REPORTES Y DATOS");
       
       menuLateral.add(btnDashboard);
       menuLateral.add(Box.createRigidArea(new Dimension(0, 10)));
       menuLateral.add(btnAccesos);
       menuLateral.add(Box.createRigidArea(new Dimension(0, 10)));
       menuLateral.add(btnTarifas);
       menuLateral.add(Box.createRigidArea(new Dimension(0, 10)));
       menuLateral.add(btnReportes);

       EstacionamientoLogic logicaCompartida = new EstacionamientoLogic(); //se crea una instancia del motor lógico al arrancar la app
       
       cardLayout = new CardLayout();
       contenedorPrincipal = new JPanel(cardLayout);
       
        // Se inyecta la misma instancia a las pantallas correspondientes
       PanelDashboard panelDashboardReal = new PanelDashboard(logicaCompartida);
       PanelAccesos panelAccesosReal = new PanelAccesos(logicaCompartida);
       PanelTarifas panelTarifasReal = new PanelTarifas(logicaCompartida);
       
       JPanel panel4 = new JPanel(); panel4.add(new JLabel("Reportes"));
       
       // Añadimos los componentes al contenedor con sus tarjetas
       contenedorPrincipal.add(panelDashboardReal, "PantallaDashboard");
       contenedorPrincipal.add(panelAccesosReal, "PantallaAccesos");
       contenedorPrincipal.add(panelTarifasReal, "PantallaTarifas");
       contenedorPrincipal.add(panel4, "PantallaReportes");

        //es el "escuchador" del boton del menú lateral
        btnDashboard.addActionListener(e -> {
            
            cardLayout.show(contenedorPrincipal, "PantallaDashboard");//cambia la vista grafica hacia el estacionamiento
            panelDashboardReal.refrescarMapa();//llama al metodo publico del dashboard para que lea la ram
            
        });
       
        btnAccesos.addActionListener(e -> {
            cardLayout.show(contenedorPrincipal, "PantallaAccesos");
            panelAccesosReal.actualizarComboCajonesLibres();
        });
       
        btnTarifas.addActionListener(e -> cardLayout.show(contenedorPrincipal, "PantallaTarifas"));
        btnReportes.addActionListener(e -> cardLayout.show(contenedorPrincipal, "PantallaReportes"));
       
        this.add(menuLateral, BorderLayout.WEST);
        this.add(contenedorPrincipal, BorderLayout.CENTER);
             
    }
   
    private JButton crearBotonMenu(String texto){
       
        JButton boton = new JButton(texto);
        boton.setMaximumSize(new Dimension(220, 40));
        boton.setAlignmentX(Component.CENTER_ALIGNMENT);
        boton.setFocusPainted(false);
       
        boton.setBackground(Color.decode("#383838"));
        boton.setForeground(Color.WHITE);
        boton.setFont(new Font("Arial", Font.PLAIN, 14));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setBorder(BorderFactory.createLineBorder(Color.decode("#4A4A4A"),1));
        return boton;
       
    }
   
    public static void main(String [] args){
       
        SwingUtilities.invokeLater(() ->{
           new MainFrame().setVisible(true);
        });
    }
    
}