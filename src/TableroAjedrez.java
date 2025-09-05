public class TableroAjedrez {
    public static void main(String[] args) {
        Array2DADT<String> tablero = new Array2DADT<>(8, 8);

        tablero.limpiar("   ");

        // Piezas negras (fila 0)
        tablero.establecerElemento(0, 0, "\u265C"); //  Torre
        tablero.establecerElemento(0, 1, "\u265E"); //  Caballo
        tablero.establecerElemento(0, 2, "\u265D"); //  Alfil
        tablero.establecerElemento(0, 3, "\u265B"); //  Dama
        tablero.establecerElemento(0, 4, "\u265A"); //  Rey
        tablero.establecerElemento(0, 5, "\u265D"); //  Alfil
        tablero.establecerElemento(0, 6, "\u265E"); //  Caballo
        tablero.establecerElemento(0, 7, "\u265C"); //  Torre

        // Peones negros (fila 1)
        for (int col = 0; col < 8; col++) {
            tablero.establecerElemento(1, col, "\u265F");
        }

        // Peones blancos (fila 6)
        for (int col = 0; col < 8; col++) {
            tablero.establecerElemento(6, col, "\u2659");
        }

        // Piezas blancas (fila 7)
        tablero.establecerElemento(7, 0, "\u2656"); //  Torre
        tablero.establecerElemento(7, 1, "\u2658"); //  Caballo
        tablero.establecerElemento(7, 2, "\u2657"); //  Alfil
        tablero.establecerElemento(7, 3, "\u2655"); //  Dama
        tablero.establecerElemento(7, 4, "\u2654"); //  Rey
        tablero.establecerElemento(7, 5, "\u2657"); //  Alfil
        tablero.establecerElemento(7, 6, "\u2658"); //  Caballo
        tablero.establecerElemento(7, 7, "\u2656"); //  Torre

        imprimirTableroConNumeros(tablero);
    }

    private static void imprimirTableroConNumeros(Array2DADT<String> tablero) {
        for (int ren = 0; ren < tablero.getRenglones(); ren++) {
            System.out.printf("%-2d", (8 - ren)); // número fila alineado
            for (int col = 0; col < tablero.getColumnas(); col++) {
                System.out.printf("%-3s", tablero.obtenerElemento(ren, col));
            }
            System.out.println();
        }
    }
}