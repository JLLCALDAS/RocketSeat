package biblioteca;

public class autor {
    private int id;
    private String nome;
    private java.time.LocalDate dataNascimento;

    public autor(){};

    public autor(int pId, String pNome, java.time.LocalDate pDataNascimento){
        this.id = pId;
        this.nome = pNome;
        this.dataNascimento = pDataNascimento;
    };

    public int getId() {
        return id;
    };

    public String getNome() {
        return nome;
    };

    public java.time.LocalDate getDataNascimento() {
        return dataNascimento;
    };

    public void setId(int id) {
        this.id = id;
    };

    public void setNome(String nome) {
        this.nome = nome;
    };

    public void setDataNascimento(java.time.LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    };
}
