public class Array2DADT<T> {
    private T[][] datos;
    private int Renglones;
    private int Columnas;

    @SuppressWarnings("unchecked")
    public Array2DADT(int Renglones, int Columnas) {
        this.Renglones = Renglones;
        this.Columnas = Columnas;
        datos = (T[][]) new Object[Renglones][Columnas];
    }

    public void limpiar(T dato) {
        for (int i = 0; i < Renglones; i++) {
            for (int j = 0; j < Columnas; j++) {
                datos[i][j] = dato;
            }
        }
    }

    public int getRenglones() {
        return Renglones;
    }

    public int getColumnas() {
        return Columnas;
    }

    public void establecerElemento(int renglon, int columna, T dato) {
        if (renglon >= 0 && renglon < Renglones && columna >= 0 && columna < Columnas) {
            datos[renglon][columna] = dato;
        } else {
            throw new IndexOutOfBoundsException("Posición fuera de rango");
        }
    }

    public T obtenerElemento(int renglon, int columna) {
        if (renglon >= 0 && renglon < Renglones && columna >= 0 && columna < Columnas) {
            return datos[renglon][columna];
        } else {
            throw new IndexOutOfBoundsException("Posición fuera de rango");
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < Renglones; i++) {
            for (int j = 0; j < Columnas; j++) {
                sb.append(datos[i][j]);
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}