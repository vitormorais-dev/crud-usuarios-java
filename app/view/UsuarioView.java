package app.view;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import app.service.UsuarioService;
import app.model.Usuario;
import java.awt.CardLayout;
import java.awt.FlowLayout;
import java.awt.Component;
//Interface gráfica do sistema utilizando Swing e CardLayout.
public class UsuarioView {

    private UsuarioService usuarioService;
    private DefaultTableModel model;
    private JTable tabela;
    private String emailEditando = null;

    public UsuarioView(UsuarioService usuarioService) {

        this.usuarioService = usuarioService;
//Aqui gerenciamos a troca de telas com o CardLayout(menu, cadastro, usuários)
        CardLayout cardLayout = new CardLayout();
        JPanel painelPrincipal = new JPanel(cardLayout);

       
        JPanel painelMenu = new JPanel();
        painelMenu.setLayout(new BoxLayout(painelMenu, BoxLayout.Y_AXIS));

        JButton btnCadastro = new JButton("Cadastrar novo usuário");
        JButton btnUsuarios = new JButton("Usuários");

        btnCadastro.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnUsuarios.setAlignmentX(Component.CENTER_ALIGNMENT);


        JPanel painelUsuarios = new JPanel();
        painelUsuarios.setLayout(new BoxLayout(painelUsuarios, BoxLayout.Y_AXIS));

        JButton btnVoltar2 = new JButton("Voltar");
        btnVoltar2.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton btnExcluir = new JButton("Excluir usuário");
        JButton btnEditar = new JButton("Editar usuário");

        btnExcluir.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnEditar.setAlignmentX(Component.CENTER_ALIGNMENT);


        JPanel painelCadastro = new JPanel();
        painelCadastro.setLayout(new BoxLayout(painelCadastro, BoxLayout.Y_AXIS));

        JTextField campoNome = new JTextField(15);
        JTextField campoEmail = new JTextField(15);
        JTextField campoIdade = new JTextField(5);
        JPasswordField campoSenha = new JPasswordField(15);

        char echoOriginal = campoSenha.getEchoChar();

        JButton btnOlho = new JButton("🔒");
//Aqui alternamos entre ocultar e exibir a senha.
        btnOlho.addActionListener(e -> {
            if (campoSenha.getEchoChar() == echoOriginal) {
                campoSenha.setEchoChar((char) 0);
                btnOlho.setText("🔓");
            } else {
                btnOlho.setText("🔒");
                campoSenha.setEchoChar(echoOriginal);
            }
        });

        JButton btnSalvar = new JButton("Cadastrar usuário");

        JButton btnVoltar = new JButton("Voltar");
        btnVoltar.setAlignmentX(Component.CENTER_ALIGNMENT);


        JPanel linhaNome = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        linhaNome.add(new JLabel("Nome:"));
        linhaNome.add(campoNome);
        painelCadastro.add(linhaNome);

        JPanel linhaEmail = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        linhaEmail.add(new JLabel("Email:"));
        linhaEmail.add(campoEmail);
        painelCadastro.add(linhaEmail);

        JPanel linhaIdade = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        linhaIdade.add(new JLabel("Idade:"));
        linhaIdade.add(campoIdade);
        painelCadastro.add(linhaIdade);

        JPanel linhaSenha = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        linhaSenha.add(new JLabel("Senha:"));
        linhaSenha.add(campoSenha);
        linhaSenha.add(btnOlho);
        painelCadastro.add(linhaSenha);

        JPanel linhaBotao = new JPanel(new FlowLayout(FlowLayout.CENTER));
        linhaBotao.add(btnSalvar);
        painelCadastro.add(linhaBotao);

 
        painelPrincipal.add(painelMenu, "menu");

        JPanel container = new JPanel();
        container.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 0));
        container.add(painelCadastro);

        painelPrincipal.add(container, "cadastro");
        painelPrincipal.add(painelUsuarios, "usuários");


        JFrame frame = new JFrame("Cadastro de usuários");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);


        btnCadastro.addActionListener(e -> {
            cardLayout.show(painelPrincipal, "cadastro");
        });
//Aqui temos o botão de ação para cadastrar ou editar o usuário
        btnSalvar.addActionListener(e -> {
            try {
                String nome = campoNome.getText();
                String email = campoEmail.getText();
                String idadeTexto = campoIdade.getText();
                String senha = new String(campoSenha.getPassword());

                int idade = Integer.parseInt(idadeTexto);

                if (emailEditando == null) {

                    Usuario usuario = new Usuario(nome, idade, email, senha);
                    usuarioService.cadastrarUsuario(usuario);

                    JOptionPane.showMessageDialog(null, "Usuário cadastrado com sucesso!!");

                } else {

                    usuarioService.editarUsuario(emailEditando, nome, idade);

                    JOptionPane.showMessageDialog(null, "Usuário editado com sucesso!");

                    emailEditando = null;

                    btnSalvar.setText("Cadastrar usuário");

                    campoEmail.setEditable(true);
                    campoSenha.setEditable(true);
                }

                campoNome.setText("");
                campoEmail.setText("");
                campoIdade.setText("");
                campoSenha.setText("");

                cardLayout.show(painelPrincipal, "menu");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Idade inválida");

            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(null, "ERRO : " + ex.getMessage());
            }
        });

//Aqui temos o modelo da tabela de usuários
        String[] colunas = {"Nome", "Email", "Idade"};
        model = new DefaultTableModel(colunas, 0);
        tabela = new JTable(model);

        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(tabela);
//Aqui atualizamos a tabela de usuários para evitar duplicação e atualizar as alterações
        btnUsuarios.addActionListener(e -> {
            model.setRowCount(0);

            for (Usuario u : usuarioService.listarUsuarios()) {
                model.addRow(new Object[]{
                        u.getNome(),
                        u.getEmail(),
                        u.getIdade(),
                });
            }

            cardLayout.show(painelPrincipal, "usuários");
        });

        btnVoltar.addActionListener(e -> {
            cardLayout.show(painelPrincipal, "menu");
        });

        btnVoltar2.addActionListener(e -> {
            cardLayout.show(painelPrincipal, "menu");
        });

        btnExcluir.addActionListener(e -> {
            int linhaSelecionada = tabela.getSelectedRow();

            if (linhaSelecionada == -1) {
                JOptionPane.showMessageDialog(null, "Você deve selecionar um usuário!!");
            } else {
                String email = tabela.getValueAt(linhaSelecionada, 1).toString();

                usuarioService.removerUsuario(email);
                model.removeRow(linhaSelecionada);

                JOptionPane.showMessageDialog(null, "usuário removido com sucesso!");
            }
        });

        btnEditar.addActionListener(e -> {
            int linhaSelecionada = tabela.getSelectedRow();

            if (linhaSelecionada == -1) {
                JOptionPane.showMessageDialog(null, "Você deve selecionar um usuário!!");

            } else {
                String email = tabela.getValueAt(linhaSelecionada, 1).toString();
                emailEditando = email;

                String nome = tabela.getValueAt(linhaSelecionada, 0).toString();
                int idade = Integer.parseInt(
                        tabela.getValueAt(linhaSelecionada, 2).toString()
                );

                campoNome.setText(nome);
                campoEmail.setText(email);
                campoIdade.setText(String.valueOf(idade));

                campoEmail.setEditable(false);
                campoSenha.setEditable(false);

                btnSalvar.setText("Salvar edição");

                cardLayout.show(painelPrincipal, "cadastro");
            }
        });

        painelMenu.add(btnCadastro);
        painelMenu.add(Box.createVerticalStrut(15));
        painelMenu.add(btnUsuarios);
        painelUsuarios.add(scrollPane);
        painelUsuarios.add(btnExcluir);
        painelUsuarios.add(btnEditar);
        painelUsuarios.add(btnVoltar2);
        painelCadastro.add(btnVoltar);
        frame.add(painelPrincipal);
        frame.setVisible(true);
    }
}
