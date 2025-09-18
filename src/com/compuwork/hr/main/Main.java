package com.compuwork.hr.main;

import javax.swing.SwingUtilities;
import com.compuwork.hr.view.VistaPrincipal;
import com.compuwork.hr.controller.ControladorPrincipal;
import com.compuwork.hr.view.LoginView;
import com.compuwork.hr.controller.AuthController;

public class Main {

    public static void main(String[] args) {
        // Ejecutar la interfaz gráfica en el hilo de despacho de eventos de Swing
        SwingUtilities.invokeLater(() -> {
            // 1. Crear la vista principal, pero no la mostramos aún
            VistaPrincipal vistaPrincipal = new VistaPrincipal();
            new ControladorPrincipal(vistaPrincipal);

            // 2. Crear la vista y el controlador de login
            LoginView loginView = new LoginView(vistaPrincipal);
            new AuthController(loginView, vistaPrincipal);

            // 3. Mostrar la ventana de login
            loginView.setVisible(true);
        });
    }
}
