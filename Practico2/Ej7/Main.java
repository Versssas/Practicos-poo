package Practico2.Ej7;
import java.time.LocalDateTime;
import java.time.Instant;
import java.time.Duration;

public class Main {
    public static void main(String[] args) {
        
        // ---- LocalDateTime ----
        
        // Fecha y hora actual
        LocalDateTime ahora = LocalDateTime.now();
        System.out.println("Ahora: " + ahora);

        // Crear una fecha específica
        LocalDateTime reunion = LocalDateTime.of(2024, 3, 15, 10, 30);
        System.out.println("Reunión: " + reunion);

        // Sumar días
        LocalDateTime manana = ahora.plusDays(1);
        System.out.println("Mañana: " + manana);

        // Restar meses
        LocalDateTime mesAnterior = ahora.minusMonths(1);
        System.out.println("Mes anterior: " + mesAnterior);

        // ---- Instant ----

        // Momento actual en UTC
        Instant inicio = Instant.now();
        System.out.println("Inicio: " + inicio);

        // Simular algo que tarda
        for (int i = 0; i < 1000000; i++) {}

        Instant fin = Instant.now();
        System.out.println("Fin: " + fin);

        // Calcular tiempo transcurrido
        Duration duracion = Duration.between(inicio, fin);
        System.out.println("Tiempo transcurrido: " + duracion.toMillis() + " ms");
    }
}