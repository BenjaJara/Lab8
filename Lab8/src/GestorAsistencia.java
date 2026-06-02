import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class GestorAsistencia {

    private static final LocalTime HORA_LIMITE_INGRESO = LocalTime.of(8, 30);
    private static final LocalTime HORA_LIMITE_SALIDA = LocalTime.of(17, 0);

    public void registrarIngreso(Funcionario funcionario, LocalTime horaIngreso) {
        String fechaActual = LocalDate.now().format(DateTimeFormatter.ofPattern("dd_MM_yyyy"));

        String nombreArchivo = "Ingreso Empleados Fecha_" + fechaActual + ".txt";

        String registro = formatearRegistro(funcionario, "ingreso", horaIngreso);

        if (horaIngreso.isAfter(HORA_LIMITE_INGRESO)) {
            registro += " ATRASO";
        }

        escribirArchivo(nombreArchivo, registro);
    }

    public void registrarSalida(Funcionario funcionario, LocalTime horaSalida) {
        String fechaActual = LocalDate.now().format(DateTimeFormatter.ofPattern("dd_MM_yyyy"));

        String nombreArchivo = "Salida_Empleados_Fecha_" + fechaActual + ".txt";

        String registro = formatearRegistro(funcionario, "salida", horaSalida);

        if (horaSalida.isAfter(HORA_LIMITE_SALIDA)) {
            Duration diferencia = Duration.between(HORA_LIMITE_SALIDA, horaSalida);
            long horasExtra = diferencia.toHours();
            long minutosExtra = diferencia.toMinutesPart();
            registro += " TIEMPO EXTRA: " + horasExtra + "h " + minutosExtra + "m";
        }

        escribirArchivo(nombreArchivo, registro);
    }
    private String formatearRegistro(Funcionario funcionario, String tipoEvento, LocalTime hora) {
        DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm");
        return "Rut: [" + funcionario.getRut() + "] | Nombre: [" + funcionario.getNombre() +
                "] | Hora de " + tipoEvento + ": [" + hora.format(formatoHora) + "]";
    }
    private void escribirArchivo(String nombreArchivo, String lineaRegistro) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(nombreArchivo, true))) {
            bw.write(lineaRegistro);
            bw.newLine();
            System.out.println("Registro guardado con éxito en: " + nombreArchivo);
        } catch (IOException e) {
            System.err.println("Error al intentar escribir en el archivo " + nombreArchivo + ": " + e.getMessage());
        }
    }
}