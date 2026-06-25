import java.util.ArrayList;

public class Biblioteca {

    private ArrayList<Livro> livros;

    public Biblioteca() {
        livros = new ArrayList<>();
    }

    public void adicionarLivro(Livro livro) {
        livros.add(livro);
    }

    public ArrayList<Livro> getLivros() {
        return livros;
    }

    public boolean removerLivro(int codigo) {

        for (Livro livro : livros) {

            if (livro.getCodigo() == codigo) {
                livros.remove(livro);
                return true;
            }
        }

        return false;
    }

    public Livro pesquisarTitulo(String titulo) {

        for (Livro livro : livros) {

            if (livro.getTitulo().equalsIgnoreCase(titulo)) {
                return livro;
            }
        }

        return null;
    }

    public int quantidadeLivros() {
        return livros.size();
    }
}