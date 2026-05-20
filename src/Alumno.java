public class Alumno {

    // Atributos
    String nombre;
    double[] calificaciones = new double[5];

    // Constructor
    public Alumno(String nombre, double[] calificaciones) {
        this.nombre = nombre;
        this.calificaciones = calificaciones;
    }

    // Método para calcular promedio
    public double calcularPromedio(double[] calificaciones) {

        double suma = 0;

        for (int i = 0; i < calificaciones.length; i++) {
            suma = suma + calificaciones[i];
        }

        return suma / calificaciones.length;
    }

    // Método para obtener calificación
    public char obtenerCalificacion(double promedio) {

        if (promedio <= 50) {
            return 'F';
        } else if (promedio <= 60) {
            return 'E';
        } else if (promedio <= 70) {
            return 'D';
        } else if (promedio <= 80) {
            return 'C';
        } else if (promedio <= 90) {
            return 'B';
        } else {
            return 'A';
        }
    }

    // Método para imprimir resultados
    public void imprimirResultados(String nombre, double promedio, char calificacion) {

        System.out.println("Nombre del estudiante: " + nombre);

        for (int i = 0; i < calificaciones.length; i++) {

            System.out.println("Calificación " + (i + 1) + ": " + calificaciones[i]);
        }

        System.out.println("Promedio: " + promedio);
        System.out.println("Calificación: " + calificacion);
    }

    // Método principal
    public static void main(String[] args) {

        double[] calificaciones = {85, 90, 78, 88, 95};

        Alumno alumno1 = new Alumno("Omar", calificaciones);

        double promedio = alumno1.calcularPromedio(calificaciones);

        char calificacion = alumno1.obtenerCalificacion(promedio);

        alumno1.imprimirResultados(alumno1.nombre, promedio, calificacion);
    }
}