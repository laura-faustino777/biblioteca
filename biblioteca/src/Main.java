import Model.Livro;
import Model.Usuario;
import org.w3c.dom.ls.LSOutput;

public class Main {
    public static void main(String[] args) {

        Usuario usuario = new Usuario("bianca", "bi_@gmail.com");
        System.out.println(usuario.getNome());


        Livro livro = new Livro("por do sol", "lulherd", 20);
        Livro.exibadetalhes();
        Livro.aplicarMultaExtra();

    }
}