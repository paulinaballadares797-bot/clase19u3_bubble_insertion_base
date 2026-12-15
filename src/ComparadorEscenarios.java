public class ComparadorEscenarios {

    // TODO 3: Ejecutar bubble.ordenar(datos) e insertion.ordenar(datos) e imprimir en dos lineas
    // nombre, resultado, comparaciones y movimientos de cada algoritmo.
    public void comparar(String nombreEscenario, int[] datos, BubbleSortOptimizado bubble, InsertionSort insertion) {
        System.out.println("Escenario: " + nombreEscenario + " (n=" + datos.length + ")");

    MetricasOrdenamiento mBubble = bubble.ordenar(datos);
    MetricasOrdenamiento mInsertion = insertion.ordenar(datos);

    System.out.println("Bubble Sort Optimizado | Resultado: " + mBubble.resumenDatos()
            + " | Comparaciones: " + mBubble.getComparaciones()
            + " | Movimientos: " + mBubble.getMovimientos());

    System.out.println("Insertion Sort         | Resultado: " + mInsertion.resumenDatos()
            + " | Comparaciones: " + mInsertion.getComparaciones()
            + " | Movimientos: " + mInsertion.getMovimientos() );
    }
}
