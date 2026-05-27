package Visualizar;

import Modelo.*;
import Estruturas.*;
import javax.swing.*;
import java.awt.*;

public class InterfaceGrafica extends JFrame {
    private ListaEncadeadaSimples listaUsuarios;
    private FilaEncadeada filaAtendimento;
    private int proximoIdPessoa = 1;

    private CardLayout cardLayout;
    private JPanel painelContainer;

    private JTextArea txtFilaVisualizacao;
    private JButton btnCadastrarPessoa;
    private JButton btnAtender;
    private JButton btnCadastrarUsuario;

    public InterfaceGrafica() {
        listaUsuarios = new ListaEncadeadaSimples();
        filaAtendimento = new FilaEncadeada();

        // Carga inicial em conformidade com os tipos de herança
        listaUsuarios.adicionar(new Administrador(1, "admin", "123"));
        listaUsuarios.adicionar(new Consultor(2, "consultor", "123"));

        setTitle("Sistema de Gerenciamento de Atendimento");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        painelContainer = new JPanel(cardLayout);

        criarTelaLogin();
        criarTelaPrincipal();

        add(painelContainer);
        setVisible(true);
    }

    private void criarTelaLogin() {
        JPanel painelLogin = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitulo = new JLabel("Acesso ao Sistema", JLabel.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));

        JLabel lblUser = new JLabel("Usuário:");
        JTextField txtUser = new JTextField(15);

        JLabel lblPass = new JLabel("Senha:");
        JPasswordField txtPass = new JPasswordField(15);

        JButton btnEntrar = new JButton("Entrar");

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        painelLogin.add(lblTitulo, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1; painelLogin.add(lblUser, gbc);
        gbc.gridx = 1; painelLogin.add(txtUser, gbc);

        gbc.gridx = 0; gbc.gridy = 2; painelLogin.add(lblPass, gbc);
        gbc.gridx = 1; painelLogin.add(txtPass, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        painelLogin.add(btnEntrar, gbc);

        btnEntrar.addActionListener(e -> {
            String username = txtUser.getText();
            String senha = new String(txtPass.getPassword());

            Usuario usuarioLogado = listaUsuarios.buscarPorCredenciais(username, senha);

            if (usuarioLogado != null) {
                configurarPermissoes(usuarioLogado);
                cardLayout.show(painelContainer, "Dashboard");
                txtUser.setText("");
                txtPass.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Usuário ou Senha inválidos!", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });

        painelContainer.add(painelLogin, "Login");
    }

    private void criarTelaPrincipal() {
        JPanel painelDash = new JPanel(new BorderLayout(10, 10));
        painelDash.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel painelAcoes = new JPanel(new GridLayout(4, 1, 5, 5));
        btnCadastrarPessoa = new JButton("Cadastrar Pessoa na Fila");
        btnAtender = new JButton("Chamar Próximo (Atender)");
        btnCadastrarUsuario = new JButton("Cadastrar Novo Usuário");
        JButton btnLogout = new JButton("Sair / Logout");

        painelAcoes.add(btnCadastrarPessoa);
        painelAcoes.add(btnAtender);
        painelAcoes.add(btnCadastrarUsuario);
        painelAcoes.add(btnLogout);

        JPanel painelFila = new JPanel(new BorderLayout());
        painelFila.add(new JLabel("Pessoas Aguardando Atendimento:"), BorderLayout.NORTH);

        txtFilaVisualizacao = new JTextArea();
        txtFilaVisualizacao.setEditable(false);
        JScrollPane scrollFila = new JScrollPane(txtFilaVisualizacao);
        painelFila.add(scrollFila, BorderLayout.CENTER);

        painelDash.add(painelAcoes, BorderLayout.WEST);
        painelDash.add(painelFila, BorderLayout.CENTER);

        btnCadastrarPessoa.addActionListener(e -> {
            String nome = JOptionPane.showInputDialog(this, "Nome da Pessoa:");
            if (nome == null || nome.trim().isEmpty()) return;

            String telefone = JOptionPane.showInputDialog(this, "Telefone:");
            String email = JOptionPane.showInputDialog(this, "E-mail:");

            Pessoa novaPessoa = new Pessoa(proximoIdPessoa++, nome, telefone, email);
            filaAtendimento.enfileirar(novaPessoa);

            atualizarPainelFila();
            JOptionPane.showMessageDialog(this, nome + " adicionado(a) à fila com sucesso!");
        });

        btnAtender.addActionListener(e -> {
            try {
                if (filaAtendimento.estaVazia()) {
                    JOptionPane.showMessageDialog(this, "Não há ninguém na fila para atender.", "Aviso", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                Pessoa atendida = filaAtendimento.desenfileirar();
                atualizarPainelFila();

                String dados = "--- PESSOA ATENDIDA ---\n" +
                        "ID: " + atendida.getId() + "\n" +
                        "Nome: " + atendida.getNome() + "\n" +
                        "Telefone: " + atendida.getTelefone() + "\n" +
                        "E-mail: " + atendida.getEmail();

                JOptionPane.showMessageDialog(this, dados, "Atendimento Realizado", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro no atendimento: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnCadastrarUsuario.addActionListener(e -> {
            String user = JOptionPane.showInputDialog(this, "Nome do Usuário:");
            if (user == null || user.trim().isEmpty()) return;

            String pass = JOptionPane.showInputDialog(this, "Senha:");

            String[] opcoes = {"Administrador", "Consultor"};
            int tipo = JOptionPane.showOptionDialog(this, "Selecione o tipo de usuário:", "Tipo",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, opcoes, opcoes[0]);

            Usuario novoUsuario;
            int id = listaUsuarios.getTamanho() + 1;

            if (tipo == 0) {
                novoUsuario = new Administrador(id, user, pass);
            } else {
                novoUsuario = new Consultor(id, user, pass);
            }

            listaUsuarios.adicionar(novoUsuario);
            JOptionPane.showMessageDialog(this, "Usuário cadastrado com sucesso!");
        });

        btnLogout.addActionListener(e -> cardLayout.show(painelContainer, "Login"));

        painelContainer.add(painelDash, "Dashboard");
    }

    private void atualizarPainelFila() {
        txtFilaVisualizacao.setText("");
        No atual = filaAtendimento.getInicio();
        int posicao = 1;

        if (atual == null) {
            txtFilaVisualizacao.setText("A fila está vazia.");
            return;
        }

        while (atual != null) {
            Pessoa p = (Pessoa) atual.getConteudo();
            txtFilaVisualizacao.append(posicao + "º - " + p.getNome() + " (ID: " + p.getId() + ")\n");
            atual = atual.getProximo();
            posicao++;
        }
    }

    private void configurarPermissoes(Usuario u) {
        if (u.getTipo().equals("ADMINISTRADOR")) {
            btnCadastrarPessoa.setEnabled(true);
            btnAtender.setEnabled(true);
            btnCadastrarUsuario.setEnabled(true);
            setTitle("Sistema de Atendimento - Logado como: " + u.getNomeUsuario() + " (Administrador)");
        } else if (u.getTipo().equals("CONSULTOR")) {
            btnCadastrarPessoa.setEnabled(false);
            btnAtender.setEnabled(false);
            btnCadastrarUsuario.setEnabled(false);
            setTitle("Sistema de Atendimento - Logado como: " + u.getNomeUsuario() + " (Consultor)");
        }
        atualizarPainelFila();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(InterfaceGrafica::new);
    }
}