package com.esfeagape.vista;

import com.esfeagape.dao.CarreraDAO;
import com.esfeagape.dao.EstudianteDAO;
import com.esfeagape.modelo.Carrera;
import com.esfeagape.modelo.Estudiante;
import com.esfeagape.util.EstiloUI;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.List;

/**
 * Panel de reportes con generación de reportes por carrera y año académico,
 * vista previa en tabla y exportación a CSV.
 */
public class PanelReportes extends JPanel {

    private JComboBox<String> cmbTipoReporte;
    private JComboBox<String> cmbFiltro;
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private JButton btnGenerar;
    private JButton btnExportar;
    private JLabel lblResultados;
    private JPanel panelFiltro;

    private final EstudianteDAO estudianteDAO = new EstudianteDAO();
    private final CarreraDAO carreraDAO = new CarreraDAO();

    public PanelReportes() {
        setBackground(EstiloUI.FONDO_PRINCIPAL);
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(30, 30, 30, 30));
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        // ============ Título ============
        JPanel panelTitulo = new JPanel();
        panelTitulo.setOpaque(false);
        panelTitulo.setLayout(new BoxLayout(panelTitulo, BoxLayout.Y_AXIS));
        panelTitulo.setBorder(new EmptyBorder(0, 0, 20, 0));

        JLabel lblTitulo = new JLabel("Reportes");
        lblTitulo.setFont(EstiloUI.FUENTE_TITULO);
        lblTitulo.setForeground(EstiloUI.TEXTO_PRINCIPAL);
        lblTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblDesc = new JLabel("Genere reportes de estudiantes y expórtelos a formato CSV");
        lblDesc.setFont(EstiloUI.FUENTE_NORMAL);
        lblDesc.setForeground(EstiloUI.TEXTO_SECUNDARIO);
        lblDesc.setAlignmentX(Component.LEFT_ALIGNMENT);

        panelTitulo.add(lblTitulo);
        panelTitulo.add(Box.createVerticalStrut(6));
        panelTitulo.add(lblDesc);

        add(panelTitulo, BorderLayout.NORTH);

        // ============ Contenido ============
        JPanel contenido = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(0, 0, 0, 12));
                g2.fill(new RoundRectangle2D.Float(3, 5, getWidth() - 6, getHeight() - 6, 24, 24));
                g2.setColor(Color.WHITE);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth() - 6, getHeight() - 8, 24, 24));
                g2.dispose();
            }
        };
        contenido.setOpaque(false);
        contenido.setLayout(new BorderLayout(0, 15));
        contenido.setBorder(new EmptyBorder(25, 25, 25, 25));

        // ---- Barra de opciones ----
        JPanel panelOpciones = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panelOpciones.setOpaque(false);

        panelOpciones.add(new JLabel("Tipo de reporte:") {{
            setFont(EstiloUI.FUENTE_NORMAL);
            setForeground(EstiloUI.TEXTO_PRINCIPAL);
        }});

        String[] tiposReporte = {
            "Listado General",
            "Por Carrera",
            "Por Año Académico",
            "Resumen Estadístico"
        };
        cmbTipoReporte = EstiloUI.crearComboBox(tiposReporte);
        cmbTipoReporte.setPreferredSize(new Dimension(200, 38));
        cmbTipoReporte.addActionListener(e -> actualizarFiltro());
        panelOpciones.add(cmbTipoReporte);

        // Filtro dinámico
        panelFiltro = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panelFiltro.setOpaque(false);

        panelFiltro.add(new JLabel("Filtro:") {{
            setFont(EstiloUI.FUENTE_NORMAL);
            setForeground(EstiloUI.TEXTO_PRINCIPAL);
        }});

        cmbFiltro = EstiloUI.crearComboBox(new String[]{"Todos"});
        cmbFiltro.setPreferredSize(new Dimension(280, 38));
        panelFiltro.add(cmbFiltro);
        panelFiltro.setVisible(false);

        panelOpciones.add(panelFiltro);

        panelOpciones.add(Box.createHorizontalStrut(10));

        btnGenerar = EstiloUI.crearBotonPrimario("📄  Generar");
        btnGenerar.setPreferredSize(new Dimension(140, 38));
        btnGenerar.addActionListener(e -> generarReporte());
        panelOpciones.add(btnGenerar);

        btnExportar = EstiloUI.crearBoton("📥  Exportar CSV", EstiloUI.VERDE, Color.WHITE);
        btnExportar.setPreferredSize(new Dimension(160, 38));
        btnExportar.addActionListener(e -> exportarCSV());
        panelOpciones.add(btnExportar);

        contenido.add(panelOpciones, BorderLayout.NORTH);

        // ---- Tabla de resultados ----
        String[] columnas = {"#", "Nombre Completo", "Carnet", "Carrera", "Año Académico"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabla = new JTable(modeloTabla);
        EstiloUI.configurarTabla(tabla);
        tabla.getColumnModel().getColumn(0).setPreferredWidth(50);
        tabla.getColumnModel().getColumn(0).setMaxWidth(60);
        tabla.getColumnModel().getColumn(1).setPreferredWidth(250);
        tabla.getColumnModel().getColumn(2).setPreferredWidth(120);
        tabla.getColumnModel().getColumn(3).setPreferredWidth(300);
        tabla.getColumnModel().getColumn(4).setPreferredWidth(120);

        JScrollPane scroll = EstiloUI.crearScrollPane(tabla);
        contenido.add(scroll, BorderLayout.CENTER);

        // ---- Panel inferior ----
        JPanel panelInferior = new JPanel(new BorderLayout());
        panelInferior.setOpaque(false);
        panelInferior.setBorder(new EmptyBorder(10, 0, 0, 0));

        lblResultados = new JLabel("Seleccione un tipo de reporte y haga clic en Generar");
        lblResultados.setFont(EstiloUI.FUENTE_PEQUENA);
        lblResultados.setForeground(EstiloUI.TEXTO_SECUNDARIO);

        panelInferior.add(lblResultados, BorderLayout.WEST);

        contenido.add(panelInferior, BorderLayout.SOUTH);

        add(contenido, BorderLayout.CENTER);
    }

    /**
     * Actualiza el filtro según el tipo de reporte seleccionado.
     */
    private void actualizarFiltro() {
        int tipo = cmbTipoReporte.getSelectedIndex();
        cmbFiltro.removeAllItems();

        switch (tipo) {
            case 0 -> { // Listado General
                panelFiltro.setVisible(false);
            }
            case 1 -> { // Por Carrera
                panelFiltro.setVisible(true);
                List<Carrera> carreras = carreraDAO.listarTodas();
                for (Carrera c : carreras) {
                    cmbFiltro.addItem(c.getNombre());
                }
                if (carreras.isEmpty()) {
                    cmbFiltro.addItem("Técnico en Ingeniería de Desarrollo de Software");
                    cmbFiltro.addItem("Técnico en Ingeniería Eléctrica");
                    cmbFiltro.addItem("Técnico en Gestión y Desarrollo Turístico");
                    cmbFiltro.addItem("Técnico en Mercadeo");
                }
            }
            case 2 -> { // Por Año Académico
                panelFiltro.setVisible(true);
                cmbFiltro.addItem("Primer Año");
                cmbFiltro.addItem("Segundo Año");
            }
            case 3 -> { // Resumen Estadístico
                panelFiltro.setVisible(false);
            }
        }
    }

    /**
     * Genera el reporte según las opciones seleccionadas.
     */
    private void generarReporte() {
        int tipo = cmbTipoReporte.getSelectedIndex();
        List<Estudiante> lista;

        switch (tipo) {
            case 0 -> { // Listado General
                lista = estudianteDAO.listarTodos();
                mostrarEnTabla(lista);
            }
            case 1 -> { // Por Carrera
                int idCarrera = cmbFiltro.getSelectedIndex() + 1;
                lista = estudianteDAO.listarPorCarrera(idCarrera);
                mostrarEnTabla(lista);
            }
            case 2 -> { // Por Año Académico
                String anio = (String) cmbFiltro.getSelectedItem();
                lista = estudianteDAO.listarPorAnio(anio);
                mostrarEnTabla(lista);
            }
            case 3 -> { // Resumen Estadístico
                generarResumen();
                return;
            }
            default -> {
                return;
            }
        }
    }

    /**
     * Muestra una lista de estudiantes en la tabla.
     */
    private void mostrarEnTabla(List<Estudiante> lista) {
        // Restablecer columnas estándar
        String[] columnas = {"#", "Nombre Completo", "Carnet", "Carrera", "Año Académico"};
        modeloTabla.setColumnIdentifiers(columnas);
        modeloTabla.setRowCount(0);

        int num = 1;
        for (Estudiante e : lista) {
            modeloTabla.addRow(new Object[]{
                num++,
                e.getNombreCompleto(),
                e.getCarnet(),
                e.getNombreCarrera(),
                e.getAnioAcademico()
            });
        }

        lblResultados.setText(lista.size() + " registro(s) encontrado(s) | Reporte: " +
            cmbTipoReporte.getSelectedItem());
    }

    /**
     * Genera un resumen estadístico.
     */
    private void generarResumen() {
        String[] columnas = {"Carrera", "Código", "Primer Año", "Segundo Año", "Total"};
        modeloTabla.setColumnIdentifiers(columnas);
        modeloTabla.setRowCount(0);

        List<Carrera> carreras = carreraDAO.listarTodas();
        int totalGeneral = 0;

        for (Carrera c : carreras) {
            int primerAnio = estudianteDAO.listarFiltrado(c.getId(), "Primer Año", null).size();
            int segundoAnio = estudianteDAO.listarFiltrado(c.getId(), "Segundo Año", null).size();
            int total = primerAnio + segundoAnio;
            totalGeneral += total;

            modeloTabla.addRow(new Object[]{
                c.getNombre(), c.getCodigo(), primerAnio, segundoAnio, total
            });
        }

        // Fila total
        modeloTabla.addRow(new Object[]{"TOTAL GENERAL", "", "", "", totalGeneral});

        lblResultados.setText("Resumen estadístico generado | Total general: " + totalGeneral + " estudiantes");
    }

    /**
     * Exporta el contenido de la tabla a un archivo CSV.
     */
    private void exportarCSV() {
        if (modeloTabla.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this,
                "No hay datos para exportar. Genere un reporte primero.",
                "⚠ Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Exportar Reporte como CSV");
        fileChooser.setSelectedFile(new File("reporte_esfe_agape.csv"));
        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("CSV Files", "csv"));

        int result = fileChooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File archivo = fileChooser.getSelectedFile();
            if (!archivo.getName().endsWith(".csv")) {
                archivo = new File(archivo.getAbsolutePath() + ".csv");
            }

            try (PrintWriter pw = new PrintWriter(new FileWriter(archivo))) {
                // Encabezados
                StringBuilder header = new StringBuilder();
                for (int i = 0; i < modeloTabla.getColumnCount(); i++) {
                    if (i > 0) header.append(",");
                    header.append("\"").append(modeloTabla.getColumnName(i)).append("\"");
                }
                pw.println(header);

                // Datos
                for (int row = 0; row < modeloTabla.getRowCount(); row++) {
                    StringBuilder line = new StringBuilder();
                    for (int col = 0; col < modeloTabla.getColumnCount(); col++) {
                        if (col > 0) line.append(",");
                        Object val = modeloTabla.getValueAt(row, col);
                        line.append("\"").append(val != null ? val.toString() : "").append("\"");
                    }
                    pw.println(line);
                }

                JOptionPane.showMessageDialog(this,
                    "Reporte exportado exitosamente.\n\nArchivo: " + archivo.getAbsolutePath(),
                    "✓ Exportación Exitosa", JOptionPane.INFORMATION_MESSAGE);

            } catch (Exception e) {
                JOptionPane.showMessageDialog(this,
                    "Error al exportar: " + e.getMessage(),
                    "✗ Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Refresca datos (llamado al navegar al panel).
     */
    public void refrescarDatos() {
        // No auto-generar; el usuario selecciona y genera
    }
}
