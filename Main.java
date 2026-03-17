public class Main {
    public static void main(String[] args) {

        Playlist p = new Playlist();

        p.adicionar(1, "Imagine", "John Lennon");
        p.adicionar(2, "Billie Jean", "Michael Jackson");
        p.adicionar(3, "Halo", "Beyoncé");
        p.adicionar(4, "Numb", "Linkin Park");
        p.adicionar(5, "Viva La Vida", "Coldplay");

        System.out.println("Playlist normal:");
        p.listar();

        System.out.println("\nPlaylist reversa:");
        p.listarReverso();

        System.out.println("\nPlayer:");
        p.iniciarPlayer();
        p.proxima();
        p.proxima();
        p.anterior();

        System.out.println("\nRemovendo primeira música...");
        p.removerInicio();

        System.out.println("\nPlaylist atualizada:");
        p.listar();
    }
}