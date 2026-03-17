class Musica {
    int id;
    String nome;
    String artista;

    Musica proximo;
    Musica anterior;

    public Musica(int id, String nome, String artista) {
        this.id = id;
        this.nome = nome;
        this.artista = artista;
        this.proximo = null;
        this.anterior = null;
    }
}