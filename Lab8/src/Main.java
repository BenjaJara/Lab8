import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        GestorAsistencia gestor = new GestorAsistencia();

        Funcionario f1 = new Funcionario("11.111.111-1", "Carlos Ramirez");
        Funcionario f2 = new Funcionario("22.222.222-2", "Ana Lopez");

        System.out.println("--- REGISTRANDO INGRESOS ---");
        gestor.registrarIngreso(f1, LocalTime.of(8, 15));
        gestor.registrarIngreso(f2, LocalTime.of(8, 45));

        System.out.println("\n--- REGISTRANDO SALIDAS ---");
        gestor.registrarSalida(f1, LocalTime.of(16, 45));
        gestor.registrarSalida(f2, LocalTime.of(18, 25));
    }
}