package numeros_romanos;



public class numeros_romanos {

    private static final int[] VALORES = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
    private static final String[] SIMBOLOS = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

    public String convertirARomanos(Integer numeroNatural) {
        if (numeroNatural <= 0 || numeroNatural > 3999) {
            throw new IllegalArgumentException("El número debe estar entre 1 y 3999");
        }

        StringBuilder resultado = new StringBuilder();
        int numeroRestante = numeroNatural;

        for (int i = 0; i < VALORES.length; i++) {
            while (numeroRestante >= VALORES[i]) {
                resultado.append(SIMBOLOS[i]);
                numeroRestante -= VALORES[i];
            }
        }

        return resultado.toString();
    }
}