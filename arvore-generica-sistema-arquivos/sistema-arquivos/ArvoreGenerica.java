public class ArvoreGenerica<T> {
    private NoGenerico<T> raiz;

    public ArvoreGenerica(T valorRaiz) {
        this.raiz = new NoGenerico<>(valorRaiz);
    }

    public NoGenerico<T> getRaiz() {
        return raiz;
    }

    public int contarFolhas(NoGenerico<T> no) {
        if (no == null) {
            return 0;
        }
        if (no.getFilhos().isEmpty()) {
            return 1;
        }
        int total = 0;
        for (NoGenerico<T> filho : no.getFilhos()) {
            total += contarFolhas(filho);
        }
        return total;
    }

    public void imprimirPreOrdem(NoGenerico<T> no) {
        if (no == null) {
            return;
        }
        System.out.println(no.getValor());
        for (NoGenerico<T> filho : no.getFilhos()) {
            imprimirPreOrdem(filho);
        }
    }

    public boolean buscar(NoGenerico<T> no, T valor) {
        if (no == null) {
            return false;
        }
        if (no.getValor().equals(valor)) {
            return true;
        }
        for (NoGenerico<T> filho : no.getFilhos()) {
            if (buscar(filho, valor)) {
                return true;
            }
        }
        return false;
    }
}
