public class ExemploO1 {
    public static void main(String[] args) {

        int[] lista = {10, 20, 30, 40, 50};

        System.out.println("Iniciando acesso O(1)...");
        
        int elemento = lista[2];

        System.out.println("O elemento no índice 2 é: " + elemento);
        System.out.println("Fim. Tempo gasto independe do tamanho da lista.");
    }
}
