package biblioteca;

public class emprestimos {
    private int id;
    private livros livro;
    private String nomeCliente;
    private java.time.LocalDateTime dataEmprestimo;
    private java.time.LocalDateTime dataDevolucao;

    public emprestimos(){};

    public emprestimos(int pId, livros pLivro, String pNomeCliente, java.time.LocalDateTime pDataEmprestimo, java.time.LocalDateTime pDataDevolucao){
        this.id = pId;
        this.livro = pLivro;
        this.nomeCliente = pNomeCliente;
        this.dataEmprestimo = pDataEmprestimo;
        this.dataDevolucao = pDataDevolucao;
    };

    public int getId() {
        return id;
    };

    public livros getLivro() {
        return livro;
    };

    public String getNomeCliente() {
        return nomeCliente;
    };

    public java.time.LocalDateTime getDataEmprestimo() {
        return dataEmprestimo;
    };

    public java.time.LocalDateTime getDataDevolucao() {
        return dataDevolucao;
    };

    public void setId(int id) {
        this.id = id;
    };

    public void setLivro(livros livro) {
        this.livro = livro;
    };

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    };

    public void setDataEmprestimo(java.time.LocalDateTime dataEmprestimo) {
        this.dataEmprestimo = dataEmprestimo;
    };

    public void setDataDevolucao(java.time.LocalDateTime dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    };
}
