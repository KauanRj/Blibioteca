package Model;

public class Emprestimo {
    private Usuario usuario;
    private Livro livro;
    int diasAtraso;

    public Emprestimo(Usuario usuario, Livro livro, int diasAtraso) {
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

    public double calcularMulta(){

        double multa = diasAtraso * 2.50;
        multa = multa + livro.valorMulta;

        return multa;

    }

    public String getResumo(){

        return usuario.getNome() + " - " + livro.getTitulo() + " - Valor do livro com a multa " + calcularMulta();
    }
}