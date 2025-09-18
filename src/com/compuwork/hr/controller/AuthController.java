package com.compuwork.hr.controller;

import com.compuwork.hr.view.LoginView;
import com.compuwork.hr.view.VistaPrincipal;
import javax.swing.*;

public class AuthController {

    private LoginView loginView;
    private VistaPrincipal mainView;

    public AuthController(LoginView loginView, VistaPrincipal mainView) {
        this.loginView = loginView;
        this.mainView = mainView;
        this.loginView.getBtnLogin().addActionListener(e -> authenticate());
    }

    private void authenticate() {
        String usuario = loginView.getTxtUsuario().getText();
        String contrasena = new String(loginView.getTxtContrasena().getPassword());

        // Credenciales de ejemplo. En un sistema real, se usaría una base de datos.
        if ("admin".equals(usuario) && "123".equals(contrasena)) {
            JOptionPane.showMessageDialog(loginView, "Inicio de sesión exitoso.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            loginView.dispose(); // Cierra la ventana de inicio de sesión
            mainView.setVisible(true); // Muestra la ventana principal
        } else {
            JOptionPane.showMessageDialog(loginView, "Usuario o contraseña incorrectos.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
