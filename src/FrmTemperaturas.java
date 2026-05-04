
import java.awt.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class FrmTemperaturas extends JFrame {

    private JTextArea txtSalida;
    private List<Temperatura> baseDatos = new ArrayList<>();
    private ProcesadorDatos motor = new ProcesadorDatos();

    public FrmTemperaturas() {
        setTitle("Examen 3 - Programacion Funcional");
        setSize(550, 450);
        setLayout(new FlowLayout());

        txtSalida = new JTextArea(15, 45);
        JButton btnCargar = new JButton("Cargar CSV");
        JButton btnCalcular = new JButton("Calcular (Rango 01/01/2024 - 10/01/2024)");

        add(btnCargar);
        add(btnCalcular);
        add(new JScrollPane(txtSalida));

        btnCargar.addActionListener(e -> {
            DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            try {
                // Se agrega la ruta relativa desde la raiz del proyecto
                Files.lines(Paths.get("src/datos/Temperaturas.csv")).skip(1).forEach(linea -> {
                    String[] v = linea.split(",");
                    baseDatos.add(new Temperatura(v[0].trim(), LocalDate.parse(v[1].trim(), f), Double.parseDouble(v[2].trim())));
                });
                txtSalida.setText("Archivo cargado con exito.");
            } catch (Exception ex) {
                txtSalida.setText("Error en CSV: " + ex.getMessage());
            }
        });

        btnCalcular.addActionListener(e -> {
            LocalDate d1 = LocalDate.of(2024, 1, 1);
            LocalDate d2 = LocalDate.of(2024, 1, 10);
            txtSalida.append("\n--- PROMEDIOS POR CIUDAD ---\n");
            motor.obtenerPromedios(baseDatos, d1, d2).forEach((c, p) -> txtSalida.append(c + ": " + p + " C\n"));
        });
    }
}
