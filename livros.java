package biblioteca;

public class livros {

  private int id;
  private String titulo;
  private String autor;
  private boolean disponivel;
  private java.time.LocalDateTime dataCadastro;
  private java.time.LocalDateTime dataAtualizacao;
  
  public livros(){};
  
  public livros(int pId, String pTitulo, String pAutor, boolean pDisponivel, java.time.LocalDateTime pDataCadastro, java.time.LocalDateTime pDataAtualizacao){
    this.id = pId;
    this.titulo = pTitulo;
    this.autor = pAutor;
    this.disponivel = pDisponivel;
    this.dataCadastro = pDataCadastro;
    this.dataAtualizacao = pDataAtualizacao;
  };

  public  int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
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

  public boolean isDisponivel() {
    return disponivel;
  }

  public void setDisponivel(boolean disponivel) {
    this.disponivel = disponivel;
  }

  public java.time.LocalDateTime getDataCadastro() {
    return dataCadastro;
  }

  public void setDataCadastro(java.time.LocalDateTime dataCadastro) {
    this.dataCadastro = dataCadastro;
  }

  public java.time.LocalDateTime getDataAtualizacao() {
    return dataAtualizacao;
  }

  public void setDataAtualizacao(java.time.LocalDateTime dataAtualizacao) {
    this.dataAtualizacao = dataAtualizacao;
  };
}
