public class Main {
    public static void main(String[] args) {
        ArvoreGenerica<String> arvore = new ArvoreGenerica<>("C:/");

        NoGenerico<String> raiz = arvore.getRaiz();
        raiz.adicionarFilho(new NoGenerico<>("Documentos"));
        raiz.adicionarFilho(new NoGenerico<>("Imagens"));
        raiz.adicionarFilho(new NoGenerico<>("Downloads"));

        System.out.println("Pre-ordem:");
        arvore.imprimirPreOrdem(raiz);

        System.out.println("Total de folhas: " + arvore.contarFolhas(raiz));

        System.out.println("Buscar Imagens: " + arvore.buscar(raiz, "Imagens"));
        System.out.println("Buscar Videos: " + arvore.buscar(raiz, "Videos"));
    }
}
