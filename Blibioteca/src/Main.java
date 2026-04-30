import Model.Emprestimo;
import Model.Livro;
import Model.Usuario;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Usuario usuario1 = new Usuario("Kauan","adhfgdftdfg@gmail.com");
        usuario1.apresentar();

        Livro livro = new Livro("Caça ao tesouro",20,"Pedro noberto");
        livro.exibirDetalhes();

        Emprestimo emprestimo = new Emprestimo(usuario1,livro,5);
        System.out.println("--Resumo do Emprestimo--");
        System.out.println(emprestimo.getResumo());


    }
}