public class ExemploON {
    public static void main(String[] args) {
        int[] lista = {10, 50, 30, 80, 20, 90, 40};
        int alvo = 90;

        System.out.println("Buscando o número " + alvo + " em O(n)...");

        for (int i = 0; i < lista.length; i++) {
            
            System.out.println("Visitando índice " + i + ": valor " + lista[i]);

            if (lista[i] == alvo) {
                System.out.println("Encontrado no índice: " + i);
                break; 
            }
        }
        System.out.println("Quanto maior a lista, mais demorado.");
    }
}
