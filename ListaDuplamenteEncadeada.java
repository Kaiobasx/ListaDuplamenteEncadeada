public class ListaDuplamenteEncadeada<T extends Comparable<T>> {

    private No<T> primeiro;
    private No<T> ultimo;
    private int tamanho;

    public ListaDuplamenteEncadeada() {
        this.primeiro = null;
        this.ultimo = null;
        this.tamanho = 0;
    }

    // 1 -> Adicionar elemento (no final)
    public void adicionar(T elemento) {
        No<T> novoNo = new No<>(elemento);
        if (this.tamanho == 0) {
            this.primeiro = novoNo;
            this.ultimo = novoNo;
        } else {
            this.ultimo.setProximo(novoNo);
            novoNo.setAnterior(this.ultimo);
            this.ultimo = novoNo;
        }
        this.tamanho++;
    }

    // 1.1 -> Adicionar elemento na posição específica
    public void adicionar(int posicao, T elemento) {
        if (posicao < 0 || posicao > this.tamanho) {
            throw new IllegalArgumentException("Posição inválida!");
        }

        if (posicao == 0) { // Adicionar no Início
            No<T> novoNo = new No<>(elemento);
            if (this.tamanho == 0) {
                this.primeiro = novoNo;
                this.ultimo = novoNo;
            } else {
                novoNo.setProximo(this.primeiro);
                this.primeiro.setAnterior(novoNo);
                this.primeiro = novoNo;
            }
            this.tamanho++;
        } else if (posicao == this.tamanho) { // Adicionar no Fim
            this.adicionar(elemento);
        } else { // Adicionar no Meio
            No<T> novoNo = new No<>(elemento);
            No<T> atual = this.primeiro;
            for (int i = 0; i < posicao; i++) {
                atual = atual.getProximo();
            }
            No<T> anterior = atual.getAnterior();
            
            anterior.setProximo(novoNo);
            novoNo.setAnterior(anterior);
            novoNo.setProximo(atual);
            atual.setAnterior(novoNo);
            this.tamanho++;
        }
    }

    // 2 -> Excluir elemento na posição específica
    public T removerPorPosicao(int posicao) {
        if (posicao < 0 || posicao >= this.tamanho) {
            throw new IllegalArgumentException("Posição inválida!");
        }

        No<T> atual = this.primeiro;
        for (int i = 0; i < posicao; i++) {
            atual = atual.getProximo();
        }

        if (atual.getAnterior() != null) {
            atual.getAnterior().setProximo(atual.getProximo());
        } else {
            this.primeiro = atual.getProximo(); // Era o primeiro
        }

        if (atual.getProximo() != null) {
            atual.getProximo().setAnterior(atual.getAnterior());
        } else {
            this.ultimo = atual.getAnterior(); // Era o último
        }

        this.tamanho--;
        return atual.getElemento();
    }

    // 3 -> Excluir elemento (por valor)
    public boolean removerPorElemento(T elemento) {
        No<T> atual = this.primeiro;
        int posicao = 0;
        while (atual != null) {
            if (atual.getElemento().equals(elemento)) {
                this.removerPorPosicao(posicao);
                return true;
            }
            atual = atual.getProximo();
            posicao++;
        }
        return false;
    }

    // 4 -> Exibir o elemento Anterior (Antecessor)
    public T exibirAnterior(T elemento) {
        No<T> atual = this.primeiro;
        while (atual != null) {
            if (atual.getElemento().equals(elemento)) {
                if (atual.getAnterior() != null) {
                    return atual.getAnterior().getElemento();
                } else {
                    return null; // É o primeiro, não tem antecessor
                }
            }
            atual = atual.getProximo();
        }
        return null; // Elemento não encontrado
    }

    // 5 -> Consultar a posição de um elemento
    public int consultarPosicao(T elemento) {
        No<T> atual = this.primeiro;
        int posicao = 0;
        while (atual != null) {
            if (atual.getElemento().equals(elemento)) {
                return posicao;
            }
            atual = atual.getProximo();
            posicao++;
        }
        return -1; // Não encontrado
    }

    // 6 -> Consultar um elemento de uma posição
    public T consultarElemento(int posicao) {
        if (posicao < 0 || posicao >= this.tamanho) {
            throw new IllegalArgumentException("Posição inválida!");
        }
        No<T> atual = this.primeiro;
        for (int i = 0; i < posicao; i++) {
            atual = atual.getProximo();
        }
        return atual.getElemento();
    }

    // 7 -> Consultar o tamanho da Lista
    public int getTamanho() {
        return this.tamanho;
    }

    // 8 -> Exibir o primeiro elemento da Lista
    public T getPrimeiro() {
        if (this.primeiro == null) return null;
        return this.primeiro.getElemento();
    }

    // 9 -> Exibir o último elemento da Lista
    public T getUltimo() {
        if (this.ultimo == null) return null;
        return this.ultimo.getElemento();
    }

    // 10 -> Exibir o maior elemento da Lista
    public T getMaior() {
        if (this.primeiro == null) return null;
        
        T maior = this.primeiro.getElemento();
        No<T> atual = this.primeiro.getProximo();
        
        while (atual != null) {
            // Se o atual for maior que a variável "maior" (> 0), atualizamos o "maior"
            if (atual.getElemento().compareTo(maior) > 0) {
                maior = atual.getElemento();
            }
            atual = atual.getProximo();
        }
        return maior;
    }

    @Override
    public String toString() {
        if (this.tamanho == 0) return "Lista vazia.";
        
        StringBuilder s = new StringBuilder("[ ");
        No<T> atual = this.primeiro;
        while (atual != null) {
            s.append(atual.getElemento());
            s.append(" ");
            atual = atual.getProximo();
        }
        s.append("]");
        return s.toString();
    }
}