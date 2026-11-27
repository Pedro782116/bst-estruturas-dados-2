public class ArvoreBST {

    // Representa cada no da arvore binaria de busca
    static class No {
        int valor;
        No esquerda;
        No direita;

        public No(int valor) {
            this.valor = valor;
            this.esquerda = null;
            this.direita = null;
        }
    }

    private No raiz;

    public ArvoreBST() {
        this.raiz = null;
    }

    // 1. INSERCAO
    public void inserir(int valor) {
        raiz = inserirRecursivo(raiz, valor);
    }

    private No inserirRecursivo(No atual, int valor) {
        // Caso base: posicao vazia encontrada para inserir o novo no
        if (atual == null) {
            return new No(valor);
        }

        // Regra da BST: menores a esquerda, maiores a direita
        if (valor < atual.valor) {
            atual.esquerda = inserirRecursivo(atual.esquerda, valor);
        } else if (valor > atual.valor) {
            atual.direita = inserirRecursivo(atual.direita, valor);
        }

        return atual;
    }

    // 2. BUSCA
    public boolean buscar(int valor) {
        return buscarRecursivo(raiz, valor);
    }

    private boolean buscarRecursivo(No atual, int valor) {
        if (atual == null) {
            return false;
        }
        if (valor == atual.valor) {
            return true;
        }
        if (valor < atual.valor) {
            return buscarRecursivo(atual.esquerda, valor);
        }
        return buscarRecursivo(atual.direita, valor);
    }

    // 3. REMOCAO (folha, 1 filho e 2 filhos)
    public void remover(int valor) {
        raiz = removerRecursivo(raiz, valor);
    }

    private No removerRecursivo(No atual, int valor) {
        if (atual == null) {
            return null;
        }

        if (valor < atual.valor) {
            atual.esquerda = removerRecursivo(atual.esquerda, valor);
        } else if (valor > atual.valor) {
            atual.direita = removerRecursivo(atual.direita, valor);
        } else {
            // Caso 1 e Caso 2: no folha ou no com apenas 1 filho
            if (atual.esquerda == null) {
                return atual.direita;
            }
            if (atual.direita == null) {
                return atual.esquerda;
            }

            // Caso 3: no com 2 filhos -> substitui pelo menor valor da subarvore direita
            atual.valor = encontrarMenorValor(atual.direita);
            atual.direita = removerRecursivo(atual.direita, atual.valor);
        }

        return atual;
    }

    private int encontrarMenorValor(No subarvore) {
        int menor = subarvore.valor;
        while (subarvore.esquerda != null) {
            menor = subarvore.esquerda.valor;
            subarvore = subarvore.esquerda;
        }
        return menor;
    }

    // 4. PERCURSOS
    public void emOrdem() {
        System.out.print("Em-ordem (crescente): ");
        emOrdemRecursivo(raiz);
        System.out.println();
    }

    private void emOrdemRecursivo(No atual) {
        if (atual != null) {
            emOrdemRecursivo(atual.esquerda);
            System.out.print(atual.valor + " ");
            emOrdemRecursivo(atual.direita);
        }
    }

    public void preOrdem() {
        System.out.print("Pre-ordem: ");
        preOrdemRecursivo(raiz);
        System.out.println();
    }

    private void preOrdemRecursivo(No atual) {
        if (atual != null) {
            System.out.print(atual.valor + " ");
            preOrdemRecursivo(atual.esquerda);
            preOrdemRecursivo(atual.direita);
        }
    }

    public void posOrdem() {
        System.out.print("Pos-ordem: ");
        posOrdemRecursivo(raiz);
        System.out.println();
    }

    private void posOrdemRecursivo(No atual) {
        if (atual != null) {
            posOrdemRecursivo(atual.esquerda);
            posOrdemRecursivo(atual.direita);
            System.out.print(atual.valor + " ");
        }
    }

    public static void main(String[] args) {
        ArvoreBST arvore = new ArvoreBST();

        int[] valores = {50, 30, 70, 20, 40, 60, 80};
        System.out.println("Inserindo valores: 50, 30, 70, 20, 40, 60, 80");
        for (int valor : valores) {
            arvore.inserir(valor);
        }

        System.out.println();
        arvore.emOrdem();
        arvore.preOrdem();
        arvore.posOrdem();

        System.out.println("\nBuscando valor 40: " + arvore.buscar(40));
        System.out.println("Buscando valor 99: " + arvore.buscar(99));

        System.out.println("\nRemovendo no folha (20):");
        arvore.remover(20);
        arvore.emOrdem();

        System.out.println("\nRemovendo no com 2 filhos / raiz (50):");
        arvore.remover(50);
        arvore.emOrdem();
        arvore.preOrdem();
    }
}