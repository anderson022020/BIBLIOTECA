import javax.swing.*;
import java.awt.*;

public class TelaBiblioteca extends JFrame {

    private JTextField txtCodigo;
    private JTextField txtTitulo;
    private JTextField txtAutor;
    private JTextField txtAno;

    private JTextArea areaLivros;
    private JLabel lblContador;

    private Biblioteca biblioteca;

    public TelaBiblioteca() {

        biblioteca = new Biblioteca();

        setTitle("Sistema Gerencial de Biblioteca");
        setSize(800, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel(new GridLayout(4, 2, 6, 6));



        painel.add(new JLabel("Código"));
        txtCodigo = new JTextField();
        painel.add(txtCodigo);

        painel.add(new JLabel("Título"));
        txtTitulo = new JTextField();
        painel.add(txtTitulo);

        painel.add(new JLabel("Autor"));
        txtAutor = new JTextField();
        painel.add(txtAutor);

        painel.add(new JLabel("Ano"));
        txtAno = new JTextField();
        painel.add(txtAno);

        JButton btnCadastrar = new JButton("Cadastrar");
        JButton btnListar = new JButton("Listar");

        JButton btnPesquisar = new JButton("Pesquisar");
        JButton btnRemover = new JButton("Remover");

        JButton btnLimpar = new JButton("Limpar");

        painel.add(btnCadastrar);
        painel.add(btnListar);

        painel.add(btnPesquisar);
        painel.add(btnRemover);

        painel.add(btnLimpar);

        lblContador = new JLabel("Livros cadastrados: 0");
        painel.add(lblContador);

        areaLivros = new JTextArea();
        areaLivros.setEditable(false);

        JScrollPane scroll = new JScrollPane(areaLivros);

        add(painel, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        btnCadastrar.addActionListener(e -> cadastrarLivro());
        btnListar.addActionListener(e -> listarLivros());
        btnPesquisar.addActionListener(e -> pesquisarLivro());
        btnRemover.addActionListener(e -> removerLivro());
        btnLimpar.addActionListener(e -> limparCampos());
    }

    private void cadastrarLivro() {

        try {

            int codigo = Integer.parseInt(txtCodigo.getText());
            String titulo = txtTitulo.getText();
            String autor = txtAutor.getText();
            int ano = Integer.parseInt(txtAno.getText());

            Livro livro = new Livro(
                    codigo,
                    titulo,
                    autor,
                    ano
            );

            biblioteca.adicionarLivro(livro);

            JOptionPane.showMessageDialog(
                    this,
                    "Livro cadastrado com sucesso!"
            );

            atualizarContador();
            limparCampos();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Dados inválidos!"
            );
        }
    }

    private void listarLivros() {

        areaLivros.setText("");

        if (biblioteca.getLivros().isEmpty()) {

            areaLivros.setText("Nenhum livro cadastrado.");
            return;
        }

        for (Livro livro : biblioteca.getLivros()) {
            areaLivros.append(livro + "\n");
        }
    }

    private void pesquisarLivro() {

        String titulo = JOptionPane.showInputDialog(
                "Digite o título:"
        );

        Livro livro = biblioteca.pesquisarTitulo(titulo);

        if (livro != null) {

            JOptionPane.showMessageDialog(
                    this,
                    livro.toString()
            );

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Livro não encontrado."
            );
        }
    }

    private void removerLivro() {

        try {

            int codigo = Integer.parseInt(
                    JOptionPane.showInputDialog(
                            "Código do livro:"
                    )
            );

            if (biblioteca.removerLivro(codigo)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Livro removido!"
                );

                atualizarContador();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Livro não encontrado."
                );
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Código inválido."
            );
        }
    }

    private void atualizarContador() {

        lblContador.setText(
                "Livros cadastrados: " +
                        biblioteca.quantidadeLivros()
        );
    }

    private void limparCampos() {

        txtCodigo.setText("");
        txtTitulo.setText("");
        txtAutor.setText("");
        txtAno.setText("");
    }
}