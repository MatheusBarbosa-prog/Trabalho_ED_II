public class ExemploN2 {
    public static void main(String[] args) {
        int[] lista = {1, 2, 3}; 

        System.out.println("Executando laços aninhados O(n²)...");

        for (int i = 0; i < lista.length; i++) {
            
            for (int j = 0; j < lista.length; j++) {
                
                System.out.println("Combinação: " + lista[i] + " com " + lista[j]);
            }
        }
        System.out.println("Total de operações: " + (lista.length * lista.length));
    }
}
