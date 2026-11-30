public class ListaDuplamenteEncadeada {

    static class No {
        int valor;
        No proximo;
        No anterior;
    }

    static No primeiro = null;
    static No ultimo = null;

    static void inserirOrdenado(int valor) {
        No novo = new No();
        novo.valor = valor;

        if (primeiro == null) {
            primeiro = novo;
            ultimo = novo;
        } else if (valor <= primeiro.valor) {
            novo.proximo = primeiro;
            primeiro.anterior = novo;
            primeiro = novo;
        } else if (valor >= ultimo.valor) {
            novo.anterior = ultimo;
            ultimo.proximo = novo;
            ultimo = novo;
        } else {
            No atual = primeiro;
            while (atual.valor < valor) {
                atual = atual.proximo;
            }
            novo.proximo = atual;
            novo.anterior = atual.anterior;
            atual.anterior.proximo = novo;
            atual.anterior = novo;
        }
    }

    static void imprimirCrescente() {
        if (primeiro == null) {
            System.out.println("Lista vazia!");
            return;
        }
        No atual = primeiro;
        int contador = 0;
        System.out.print("[ ");
        while (atual != null) {
            System.out.print(atual.valor + " ");
            contador++;
            if (contador % 10 == 0) {
                System.out.println();
            }
            atual = atual.proximo;
        }
        System.out.println("]");
    }

    static void imprimirDecrescente() {
        if (ultimo == null) {
            System.out.println("Lista vazia!");
            return;
        }
        No atual = ultimo;
        int contador = 0;
        System.out.print("[ ");
        while (atual != null) {
            System.out.print(atual.valor + " ");
            contador++;
            if (contador % 10 == 0) {
                System.out.println();
            }
            atual = atual.anterior;
        }
        System.out.println("]");
    }

    static boolean ehPrimo(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    static void removerPrimos() {
        No atual = primeiro;

        while (atual != null) {
            No seguinte = atual.proximo;

            if (ehPrimo(atual.valor)) {
                if (atual.anterior == null) {
                    primeiro = atual.proximo;
                } else {
                    atual.anterior.proximo = atual.proximo;
                }
                if (atual.proximo == null) {
                    ultimo = atual.anterior;
                } else {
                    atual.proximo.anterior = atual.anterior;
                }
            }
            atual = seguinte;
        }
    }

    static void titulo(String texto) {
        System.out.println();
        System.out.println("================================");
        System.out.println(texto);
        System.out.println("================================");
        System.out.println();
    }

    public static void main(String[] args) {
        int[] vetor = new int[1000];

        for (int i = 0; i < 1000; i++) {
            vetor[i] = (int) (Math.random() * 19999) - 9999;
        }

        titulo("GERACAO DOS NUMEROS");
        System.out.println("Impressao do vetor:");
        System.out.println();
        System.out.print("[ ");
        for (int i = 0; i < 1000; i++) {
            System.out.print(vetor[i] + " ");
            if ((i + 1) % 10 == 0) {
                System.out.println();
            }
        }
        System.out.println("]");

        for (int i = 0; i < 1000; i++) {
            inserirOrdenado(vetor[i]);
        }

        titulo("LISTA EM ORDEM CRESCENTE");
        imprimirCrescente();

        titulo("LISTA EM ORDEM DECRESCENTE");
        imprimirDecrescente();

        removerPrimos();

        titulo("LISTA APOS REMOVER OS PRIMOS");
        imprimirCrescente();
    }
}