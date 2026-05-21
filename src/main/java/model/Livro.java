package model;

public class Livro {

    private int id;
    private String titulo;
    private int ano;
    private int autorId;

    public Livro(String titulo, int ano, int autorId) {
        this.titulo = titulo;
        this.ano = ano;
        this.autorId = autorId;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getAno() {
        return ano;
    }

    public int getAutorId() {
        return autorId;
    }
}