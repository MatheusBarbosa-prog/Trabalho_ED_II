public class ExemploLogN {
    public static void main(String[] args) {

        int[] listaOrdenada = {1, 3, 5, 7, 9, 11, 13, 15, 17, 19};
        int alvo = 13;

        System.out.println("Buscando o número " + alvo + " em O(log n)...");

        int inicio = 0;
        int fim = listaOrdenada.length - 1;

        while (inicio <= fim) {

            int meio = inicio + (fim - inicio) / 2;
            
            System.out.println("Verificando índice: " + meio + " (Valor: " + listaOrdenada[meio] + ")");

            if (listaOrdenada[meio] == alvo) {
                System.out.println("Encontrado!");
                break;
            }

            if (listaOrdenada[meio] < alvo) {
                inicio = meio + 1; 
            } else {
                fim = meio - 1;    
            }
        }
    }
}
