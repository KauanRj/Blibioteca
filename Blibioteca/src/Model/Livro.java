package Model;

public class Livro {

    private String titulo;
    private String autor;
    double valorMulta;

    public Livro(String titulo, double valorMulta, String autor) {
        this.titulo = titulo;
        this.valorMulta = valorMulta;
        this.autor = autor;
    }

    public double getValorMulta() {
        return valorMulta;
    }

    public void setValorMulta(double valorMulta) {
        this.valorMulta = valorMulta;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    //public void aplicarMultaExtra( double){

    //}

    public void exibirDetalhes(){
        System.out.println("--Livro--");
        System.out.println("Titulo: " + getTitulo());
        System.out.println("Autor: " + getAutor());
        System.out.println("Valor: " + valorMulta);
    }
}



