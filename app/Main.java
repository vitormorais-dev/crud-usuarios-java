package app;

import javax.swing.SwingUtilities;
import app.service.UsuarioService;
import app.view.UsuarioView;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            UsuarioService usuarioService = new UsuarioService();
            new UsuarioView(usuarioService);


        });

    }
}