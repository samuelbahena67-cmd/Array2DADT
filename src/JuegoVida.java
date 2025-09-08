public class JuegoVida {
        public static void main(String[] args) {
            int renglones = 8;
            int columnas = 8;
            int generacionesTotales = 10;

            Array2DADT<Boolean> tablero = new Array2DADT<>(renglones, columnas);
            Array2DADT<Boolean> siguienteGeneracion;

            // Inicializar tablero con células muertas
            tablero.limpiar(false);

            // Configuración inicial: una línea horizontal de 3 células vivas
            tablero.establecerElemento(3, 3, true);
            tablero.establecerElemento(3, 4, true);
            tablero.establecerElemento(4, 3, true);
            tablero.establecerElemento(4, 4, true);

            // Mostrar generaciones
            for (int generacion = 0; generacion < generacionesTotales; generacion++) {
                System.out.println("Generación " + (generacion + 1) + ":");
                imprimirTablero(tablero);
                siguienteGeneracion = calcularSiguienteGeneracion(tablero);
                tablero = siguienteGeneracion;

                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }

        private static void imprimirTablero(Array2DADT<Boolean> tablero) {
            for (int i = 0; i < tablero.getRenglones(); i++) {
                for (int j = 0; j < tablero.getColumnas(); j++) {
                    boolean celulaViva = tablero.obtenerElemento(i, j);
                    System.out.print(celulaViva ? "V " : "M ");
                }
                System.out.println();
            }
            System.out.println();
        }

        //siguiente generación
        private static Array2DADT<Boolean> calcularSiguienteGeneracion(Array2DADT<Boolean> actual) {
            int renglones = actual.getRenglones();
            int columnas = actual.getColumnas();
            Array2DADT<Boolean> nuevaGeneracion = new Array2DADT<>(renglones, columnas);
            nuevaGeneracion.limpiar(false);

            for (int i = 0; i < renglones; i++) {
                for (int j = 0; j < columnas; j++) {
                    boolean estaViva = actual.obtenerElemento(i, j);
                    int vecinosVivos = contarVecinosVivos(actual, i, j);

                    if (estaViva) {
                        if (vecinosVivos == 2 || vecinosVivos == 3) {
                            nuevaGeneracion.establecerElemento(i, j, true); // Sobrevive
                        }
                    } else {
                        if (vecinosVivos == 3) {
                            nuevaGeneracion.establecerElemento(i, j, true); // Nace
                        }
                    }
                }
            }

            return nuevaGeneracion;
        }

        // Cuenta vecinos vivos
        private static int contarVecinosVivos(Array2DADT<Boolean> tablero, int renglon, int columna) {
            int vecinos = 0;
            for (int i = renglon - 1; i <= renglon + 1; i++) {
                for (int j = columna - 1; j <= columna + 1; j++) {
                    if (i == renglon && j == columna) continue;
                    if (i >= 0 && i < tablero.getRenglones() && j >= 0 && j < tablero.getColumnas()) {
                        if (tablero.obtenerElemento(i, j)) {
                            vecinos++;
                        }
                    }
                }
            }
            return vecinos;
        }
    }