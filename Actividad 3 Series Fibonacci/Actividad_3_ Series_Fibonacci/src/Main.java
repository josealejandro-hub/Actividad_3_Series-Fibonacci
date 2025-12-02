public class Main {
    public static void main(String[] args) {

        int cantidadTerminos = 11;
        float sumaTotal = 0;
        int contador = 1;

        while (contador <= cantidadTerminos) {

            float valorTermino = 0;

            if (contador == 1) {
                valorTermino = (float)(Math.pow(0, 2) / 1.0);
            } else if (contador == 2) {
                valorTermino = (float)(-Math.sqrt(1.0 / 2.0));
            } else if (contador == 3) {
                valorTermino = (float)(-Math.sqrt(1.0 / 3.0));
            } else if (contador == 4) {
                valorTermino = (float)(Math.pow(2, 7) / 4.0);
            } else if (contador == 5) {
                valorTermino = (float)(Math.pow(3, 11) / 5.0);
            } else if (contador == 6) {
                valorTermino = (float)(Math.pow(5, 13) / 6.0);
            } else if (contador == 7) {
                valorTermino = (float)(Math.sqrt(8.0 / 7.0));
            } else if (contador == 8) {
                valorTermino = (float)(-Math.sqrt(13.0 / 8.0));
            } else if (contador == 9) {
                valorTermino = (float)(-Math.sqrt(21.0 / 9.0));
            } else if (contador == 10) {
                valorTermino = (float)(Math.sqrt(34.0 / 10.0));
            } else if (contador == 11) {
                valorTermino = (float)(Math.pow(55, 31) / 11.0);
            }

            System.out.println("termino " + contador + " = " + valorTermino);

            sumaTotal = sumaTotal + valorTermino;
            contador = contador + 1;
        }

        System.out.println("suma total = " + sumaTotal);
    }
}
