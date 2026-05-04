
import java.util.*;
import java.util.stream.Collectors;
import java.time.LocalDate;

public class ProcesadorDatos {

    public Map<String, Double> obtenerPromedios(List<Temperatura> lista, LocalDate ini, LocalDate fin) {
        return lista.stream()
                .filter(t -> !t.getFecha().isBefore(ini) && !t.getFecha().isAfter(fin))
                .collect(Collectors.groupingBy(Temperatura::getCiudad,
                        Collectors.averagingDouble(Temperatura::getValor)));
    }

    public String obtenerExtremos(List<Temperatura> lista, LocalDate fecha) {
        List<Temperatura> filtrados = lista.stream()
                .filter(t -> t.getFecha().equals(fecha)).collect(Collectors.toList());
        Optional<Temperatura> max = filtrados.stream().max(Comparator.comparingDouble(Temperatura::getValor));
        Optional<Temperatura> min = filtrados.stream().min(Comparator.comparingDouble(Temperatura::getValor));

        if (max.isEmpty()) {
            return "No hay datos para esa fecha.";
        }
        return "Max: " + max.get().getCiudad() + " (" + max.get().getValor() + ")\n"
                + "Min: " + min.get().getCiudad() + " (" + min.get().getValor() + ")";
    }
}
