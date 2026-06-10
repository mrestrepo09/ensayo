import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class FrmPredio extends JFrame {

    private JComboBox<String> listaCriterios;
    private JTextField campoBusqueda;
    private JButton botonBuscar;
    private JTable tablaPredios;
    private DefaultTableModel modeloTabla;
    private JLabel etiquetaTiempo;
    private ControladorPredio controladorPredio;

    public FrmPredio() {

        controladorPredio = new ControladorPredio();

        configurarVentana();
        crearComponentes();
        cargarArchivoPredios();
    }

    private void configurarVentana() {

        setTitle("Sistema de Consulta de Predios");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
    }

    private void crearComponentes() {

        JLabel etiquetaTitulo = new JLabel("Sistema de Consulta de Predios");
        etiquetaTitulo.setBounds(350, 20, 300, 30);
        add(etiquetaTitulo);

        JLabel etiquetaCriterio = new JLabel("Buscar por:");
        etiquetaCriterio.setBounds(20, 70, 100, 25);
        add(etiquetaCriterio);

        listaCriterios = new JComboBox<String>();
        listaCriterios.addItem("NPN");
        listaCriterios.addItem("Municipio");
        listaCriterios.addItem("Direccion");
        listaCriterios.addItem("Ficha");
        listaCriterios.setBounds(110, 70, 180, 25);
        add(listaCriterios);

        campoBusqueda = new JTextField();
        campoBusqueda.setBounds(320, 70, 250, 25);
        add(campoBusqueda);

        botonBuscar = new JButton("Buscar");
        botonBuscar.setBounds(600, 70, 120, 25);
        add(botonBuscar);

        etiquetaTiempo = new JLabel("Tiempo de busqueda:");
        etiquetaTiempo.setBounds(20, 110, 500, 25);
        add(etiquetaTiempo);

        modeloTabla = new DefaultTableModel();
        modeloTabla.addColumn("NPN");
        modeloTabla.addColumn("Municipio");
        modeloTabla.addColumn("Direccion");
        modeloTabla.addColumn("Ficha");

        tablaPredios = new JTable(modeloTabla);

        JScrollPane panelTabla = new JScrollPane(tablaPredios);
        panelTabla.setBounds(20, 150, 940, 380);
        add(panelTabla);

        botonBuscar.addActionListener(evento -> buscarPredios());
        campoBusqueda.addActionListener(evento -> buscarPredios());
    }

    private void cargarArchivoPredios() {

        controladorPredio.cargarPredios("src/predios.csv");

        if (controladorPredio.getListaPredios().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "No se cargaron los datos del archivo predios.csv"
            );
        }
    }

    private void buscarPredios() {

        String criterio = listaCriterios.getSelectedItem().toString();
        String textoBuscado = campoBusqueda.getText().trim();

        if (textoBuscado.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Digite un valor para buscar"
            );

            return;
        }

        ArrayList<Predio> resultados = controladorPredio.buscarPredios(
                criterio,
                textoBuscado
        );

        modeloTabla.setRowCount(0);

        for (Predio predio : resultados) {

            modeloTabla.addRow(new Object[] {
                    predio.getNumeroPredialNacional(),
                    predio.getMunicipio(),
                    predio.getDireccion(),
                    predio.getNumeroFicha()
            });
        }

        etiquetaTiempo.setText(
                "Tiempo de busqueda: "
                        + controladorPredio.getTiempoBusqueda()
                        + " nanosegundos"
        );

        if (resultados.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "No se encontraron resultados"
            );
        }
    }
}