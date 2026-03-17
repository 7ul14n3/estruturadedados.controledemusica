class Playlist {

    Musica inicio;
    Musica fim;
    Musica atual;

    public void adicionar(int id, String nome, String artista) {
        Musica nova = new Musica(id, nome, artista);

        if (inicio == null) {
            inicio = fim = nova;
        } else {
            fim.proximo = nova;
            nova.anterior = fim;
            fim = nova;
        }
    }

    public void removerInicio() {
        if (inicio == null) {
            System.out.println("Playlist vazia");
            return;
        }

        if (inicio == fim) {
            inicio = fim = null;
        } else {
            inicio = inicio.proximo;
            inicio.anterior = null;
        }
    }

    public void listar() {
        Musica aux = inicio;

        while (aux != null) {
            System.out.println(aux.nome + " - " + aux.artista);
            aux = aux.proximo;
        }
    }

    public void listarReverso() {
        Musica aux = fim;

        while (aux != null) {
            System.out.println(aux.nome + " - " + aux.artista);
            aux = aux.anterior;
        }
    }

    public void iniciarPlayer() {
        atual = inicio;
        if (atual != null) {
            System.out.println("Tocando: " + atual.nome);
        }
    }

    public void proxima() {
        if (atual != null && atual.proximo != null) {
            atual = atual.proximo;
            System.out.println("Tocando: " + atual.nome);
        } else {
            System.out.println("Não tem próxima música");
        }
    }

    public void anterior() {
        if (atual != null && atual.anterior != null) {
            atual = atual.anterior;
            System.out.println("Tocando: " + atual.nome);
        } else {
            System.out.println("Não tem música anterior");
        }
    }
}