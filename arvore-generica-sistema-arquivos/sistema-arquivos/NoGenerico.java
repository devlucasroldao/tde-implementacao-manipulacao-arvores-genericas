import java.util.ArrayList;
import java.util.List;

public class NoGenerico<T> {
    private T valor;
    private List<NoGenerico<T>> filhos;

    public NoGenerico(T valor) {
        this.valor = valor;
        this.filhos = new ArrayList<>();
    }

    public T getValor() {
        return valor;
    }

    public List<NoGenerico<T>> getFilhos() {
        return filhos;
    }

    public void adicionarFilho(NoGenerico<T> filho) {
        filhos.add(filho);
    }
}
