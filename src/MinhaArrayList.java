public class MinhaArrayList<T> {

    private Object[] elementos;


    private int tamanho;


    private static final int CAPACIDADE_INICIAL = 10;


    public MinhaArrayList() {
        elementos = new Object[CAPACIDADE_INICIAL];
        tamanho = 0;
    }


    public void add(T elemento) {
        garantirCapacidade();
        elementos[tamanho] = elemento;
        tamanho++;
    }


    @SuppressWarnings("unchecked")
    public T get(int indice) {
        validarIndice(indice);
        return (T) elementos[indice];
    }


    @SuppressWarnings("unchecked")
    public T remove(int indice) {
        validarIndice(indice);

        T removido = (T) elementos[indice];


        for (int i = indice; i < tamanho - 1; i++) {
            elementos[i] = elementos[i + 1];
        }


        elementos[tamanho - 1] = null;
        tamanho--;

        return removido;
    }


    public int size() {
        return tamanho;
    }


    public boolean isEmpty() {
        return tamanho == 0;
    }


    private void garantirCapacidade() {
        if (tamanho == elementos.length) {
            Object[] novoArray = new Object[elementos.length * 2];

            for (int i = 0; i < elementos.length; i++) {
                novoArray[i] = elementos[i];
            }

            elementos = novoArray;
        }
    }


    private void validarIndice(int indice) {
        if (indice < 0 || indice >= tamanho) {
            throw new IndexOutOfBoundsException("Índice inválido: " + indice);
        }
    }
}