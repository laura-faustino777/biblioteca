package Model;

public class Empréstimo {

     private Usuario usuario;
    public Livro livro;
    int diasAtraso;

    public Empréstimo(Usuario usuario, Livro livro, int diasAtraso) {
        this.usuario = usuario;
        this.livro = livro;
        this.diasAtraso = diasAtraso;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Livro getLivro() {
        return livro;
    }

    public void setLivro(Livro livro) {
        this.livro = livro;
    }

    public int getDiasAtraso() {
        return diasAtraso;
    }

    public void setDiasAtraso(int diasAtraso) {
        this.diasAtraso = diasAtraso;
    }
}
