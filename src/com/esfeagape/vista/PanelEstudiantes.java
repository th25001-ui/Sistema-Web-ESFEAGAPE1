package com.esfeagape.vista;

import com.esfeagape.dao.CarreraDAO;
import com.esfeagape.dao.EstudianteDAO;
import com.esfeagape.modelo.Carrera;
import com.esfeagape.modelo.Estudiante;
import com.esfeagape.util.EstiloUI;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellEditor;
import javax.swing.table.TableCellRenderer;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.RoundRectangle2D;
import java.util.ArrayList;
import java.util.List;

/**
 * Panel que muestra todos los estudiantes registrados en una tabla
 * con filtros por carrera y año académico, barra de búsqueda,
 * y botones de editar/eliminar por fila.
 */
public class PanelEstudiantes extends JPanel {

    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private JComboBox<String> cmbFiltroCarrera;
    private JComboBox<String> cmbFiltroAnio;
    private JTextField txtBusqueda;
    private JLabel lblConteo;

    private final EstudianteDAO estudianteDAO = new EstudianteDAO();
    private final CarreraDAO carreraDAO = new CarreraDAO();
    private final MainFrame mainFrame;
    private List<Estudiante> listaEstudiantes = new ArrayList<>();

    public PanelEstudiantes(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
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

        JLabel lblTitulo = new JLabel("Estudiantes Registrados");
        lblTitulo.setFont(EstiloUI.FUENTE_TITULO);
        lblTitulo.setForeground(EstiloUI.TEXTO_PRINCIPAL);
        lblTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblDesc = new JLabel("Lista completa de todos los estudiantes con opciones de filtrado");
        lblDesc.setFont(EstiloUI.FUENTE_NORMAL);
        lblDesc.setForeground(EstiloUI.TEXTO_SECUNDARIO);
        lblDesc.setAlignmentX(Component.LEFT_ALIGNMENT);

        panelTitulo.add(lblTitulo);
        panelTitulo.add(Box.createVerticalStrut(6));
        panelTitulo.add(lblDesc);

        add(panelTitulo, BorderLayout.NORTH);

        // ============ Contenido (tarjeta blanca) ============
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
        contenido.setBorder(new EmptyBorder(20, 20, 20, 20));

        // ---- Barra de filtros ----
        JPanel panelFiltros = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panelFiltros.setOpaque(false);

        // Búsqueda
        panelFiltros.add(new JLabel("🔍") {{ setFont(new Font("Segoe UI Emoji", Font.PLAIN, 16)); }});
        txtBusqueda = EstiloUI.crearCampoTexto();
        txtBusqueda.setPreferredSize(new Dimension(250, 38));
        txtBusqueda.putClientProperty("JTextField.placeholderText", "Buscar por nombre o carnet...");
        txtBusqueda.addActionListener(e -> aplicarFiltros());
        // Agregar DocumentListener para busqueda en tiempo real
        txtBusqueda.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { aplicarFiltros(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { aplicarFiltros(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { aplicarFiltros(); }
        });
        panelFiltros.add(txtBusqueda);

        panelFiltros.add(Box.createHorizontalStrut(15));

        // Filtro Carrera
        panelFiltros.add(new JLabel("Carrera:") {{ setFont(EstiloUI.FUENTE_NORMAL); setForeground(EstiloUI.TEXTO_SECUNDARIO); }});
        String[] opcionesCarrera = {"Todas", "Desarrollo de Software", "Ingeniería Eléctrica",
                                     "Gestión Turística", "Mercadeo"};
        cmbFiltroCarrera = EstiloUI.crearComboBox(opcionesCarrera);
        cmbFiltroCarrera.setPreferredSize(new Dimension(200, 38));
        cmbFiltroCarrera.addActionListener(e -> aplicarFiltros());
        panelFiltros.add(cmbFiltroCarrera);

        panelFiltros.add(Box.createHorizontalStrut(10));

        // Filtro Año
        panelFiltros.add(new JLabel("Año:") {{ setFont(EstiloUI.FUENTE_NORMAL); setForeground(EstiloUI.TEXTO_SECUNDARIO); }});
        String[] opcionesAnio = {"Todos", "Primer Año", "Segundo Año"};
        cmbFiltroAnio = EstiloUI.crearComboBox(opcionesAnio);
        cmbFiltroAnio.setPreferredSize(new Dimension(150, 38));
        cmbFiltroAnio.addActionListener(e -> aplicarFiltros());
        panelFiltros.add(cmbFiltroAnio);

        contenido.add(panelFiltros, BorderLayout.NORTH);

        // ---- Tabla ----
        String[] columnas = {"ID", "Nombre Completo", "Carnet", "Año Académico", "Carrera", "Acciones"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 5; // Solo la columna de acciones es "editable" (para los botones)
            }
        };

        tabla = new JTable(modeloTabla);
        EstiloUI.configurarTabla(tabla);

        // Anchos de columnas
        tabla.getColumnModel().getColumn(0).setPreferredWidth(50);
        tabla.getColumnModel().getColumn(0).setMaxWidth(70);
        tabla.getColumnModel().getColumn(1).setPreferredWidth(220);
        tabla.getColumnModel().getColumn(2).setPreferredWidth(100);
        tabla.getColumnModel().getColumn(3).setPreferredWidth(110);
        tabla.getColumnModel().getColumn(4).setPreferredWidth(280);
        tabla.getColumnModel().getColumn(5).setPreferredWidth(170);
        tabla.getColumnModel().getColumn(5).setMinWidth(170);

        // Renderizador y editor de botones para la columna "Acciones"
        tabla.getColumnModel().getColumn(5).setCellRenderer(new AccionesRenderer());
        tabla.getColumnModel().getColumn(5).setCellEditor(new AccionesEditor());

        JScrollPane scroll = EstiloUI.crearScrollPane(tabla);
        contenido.add(scroll, BorderLayout.CENTER);

        // ---- Conteo ----
        JPanel panelConteo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelConteo.setOpaque(false);
        lblConteo = new JLabel("0 estudiantes");
        lblConteo.setFont(EstiloUI.FUENTE_PEQUENA);
        lblConteo.setForeground(EstiloUI.TEXTO_SECUNDARIO);
        panelConteo.add(lblConteo);

        contenido.add(panelConteo, BorderLayout.SOUTH);

        add(contenido, BorderLayout.CENTER);
    }

    /**
     * Aplica los filtros seleccionados y actualiza la tabla.
     */
    private void aplicarFiltros() {
        int idCarrera = cmbFiltroCarrera.getSelectedIndex(); // 0=Todas, 1-4=carreras
        String anio = (String) cmbFiltroAnio.getSelectedItem();
        String busqueda = txtBusqueda.getText().trim();

        listaEstudiantes = estudianteDAO.listarFiltrado(idCarrera, anio, busqueda);
        actualizarTabla();
    }

    /**
     * Refresca los datos de la tabla.
     */
    public void refrescarDatos() {
        aplicarFiltros();
    }

    /**
     * Actualiza el modelo de la tabla con la lista actual.
     */
    private void actualizarTabla() {
        modeloTabla.setRowCount(0);
        for (Estudiante e : listaEstudiantes) {
            modeloTabla.addRow(new Object[]{
                e.getId(),
                e.getNombreCompleto(),
                e.getCarnet(),
                e.getAnioAcademico(),
                e.getNombreCarrera(),
                "acciones" // placeholder para los botones
            });
        }
        lblConteo.setText(listaEstudiantes.size() + " estudiante(s) registrado(s)");
    }

    /**
     * Edita un estudiante por índice de fila.
     */
    private void editarEstudiante(int fila) {
        if (fila < 0 || fila >= listaEstudiantes.size()) return;
        Estudiante est = listaEstudiantes.get(fila);
        mostrarDialogoEdicion(est);
    }

    /**
     * Elimina un estudiante por índice de fila.
     */
    private void eliminarEstudiante(int fila) {
        if (fila < 0 || fila >= listaEstudiantes.size()) return;
        Estudiante est = listaEstudiantes.get(fila);

        int confirm = JOptionPane.showConfirmDialog(this,
            "¿Está seguro de eliminar al estudiante?\n\n" +
            "Nombre: " + est.getNombreCompleto() + "\n" +
            "Carnet: " + est.getCarnet(),
            "Confirmar Eliminación",
            JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            if (estudianteDAO.eliminar(est.getId())) {
                JOptionPane.showMessageDialog(this, "Estudiante eliminado.",
                    "✓ Éxito", JOptionPane.INFORMATION_MESSAGE);
                refrescarDatos();
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar.",
                    "✗ Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Muestra diálogo de edición para un estudiante.
     */
    private void mostrarDialogoEdicion(Estudiante est) {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Editar Estudiante", true);
        dialog.setSize(520, 380);
        dialog.setLocationRelativeTo(this);
        dialog.setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(25, 30, 25, 30));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Nombre
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Nombre Completo:") {{ setFont(EstiloUI.FUENTE_NORMAL); }}, gbc);
        JTextField txtNombreEdit = EstiloUI.crearCampoTexto();
        txtNombreEdit.setText(est.getNombreCompleto());
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(txtNombreEdit, gbc);

        // Carnet
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0;
        panel.add(new JLabel("Carnet:") {{ setFont(EstiloUI.FUENTE_NORMAL); }}, gbc);
        JTextField txtCarnetEdit = EstiloUI.crearCampoTexto();
        txtCarnetEdit.setText(est.getCarnet());
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(txtCarnetEdit, gbc);

        // Año Académico
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0;
        panel.add(new JLabel("Año Académico:") {{ setFont(EstiloUI.FUENTE_NORMAL); }}, gbc);
        String[] anios = {"Primer Año", "Segundo Año"};
        JComboBox<String> cmbAnioEdit = EstiloUI.crearComboBox(anios);
        cmbAnioEdit.setSelectedItem(est.getAnioAcademico());
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(cmbAnioEdit, gbc);

        // Carrera
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0;
        panel.add(new JLabel("Carrera:") {{ setFont(EstiloUI.FUENTE_NORMAL); }}, gbc);
        JComboBox<Carrera> cmbCarreraEdit = new JComboBox<>();
        cmbCarreraEdit.setFont(EstiloUI.FUENTE_NORMAL);
        cmbCarreraEdit.setPreferredSize(new Dimension(300, 42));
        List<Carrera> carreras = carreraDAO.listarTodas();
        if (carreras == null || carreras.isEmpty()) {
            carreras = List.of(
                new Carrera(1, "Técnico en Ingeniería de Desarrollo de Software", "TIDS"),
                new Carrera(2, "Técnico en Ingeniería Eléctrica", "TIE"),
                new Carrera(3, "Técnico en Gestión y Desarrollo Turístico", "TGDT"),
                new Carrera(4, "Técnico en Mercadeo", "TM")
            );
        }
        for (Carrera c : carreras) {
            cmbCarreraEdit.addItem(c);
            if (c.getId() == est.getIdCarrera()) {
                cmbCarreraEdit.setSelectedItem(c);
            }
        }
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(cmbCarreraEdit, gbc);

        // Botones
        JPanel panelBtns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        panelBtns.setOpaque(false);

        JButton btnGuardar = EstiloUI.crearBotonPrimario("💾  Guardar");
        btnGuardar.addActionListener(e -> {
            String nombre = txtNombreEdit.getText().trim();
            String carnet = txtCarnetEdit.getText().trim();

            if (nombre.isEmpty() || carnet.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Todos los campos son obligatorios.",
                    "⚠ Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (estudianteDAO.existeCarnet(carnet, est.getId())) {
                JOptionPane.showMessageDialog(dialog, "Ya existe otro estudiante con ese carnet.",
                    "⚠ Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            est.setNombreCompleto(nombre);
            est.setCarnet(carnet);
            est.setAnioAcademico((String) cmbAnioEdit.getSelectedItem());
            est.setIdCarrera(((Carrera) cmbCarreraEdit.getSelectedItem()).getId());

            if (estudianteDAO.actualizar(est)) {
                JOptionPane.showMessageDialog(dialog, "Estudiante actualizado exitosamente.",
                    "✓ Éxito", JOptionPane.INFORMATION_MESSAGE);
                dialog.dispose();
                refrescarDatos();
            } else {
                JOptionPane.showMessageDialog(dialog, "Error al actualizar.",
                    "✗ Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        JButton btnCancelar = EstiloUI.crearBotonSecundario("Cancelar");
        btnCancelar.addActionListener(e -> dialog.dispose());

        panelBtns.add(btnGuardar);
        panelBtns.add(btnCancelar);

        gbc.gridx = 1; gbc.gridy = 4;
        gbc.anchor = GridBagConstraints.EAST;
        panel.add(panelBtns, gbc);

        dialog.setContentPane(panel);
        dialog.setVisible(true);
    }

    // ============================================================
    // Renderizador de botones en la columna "Acciones"
    // ============================================================
    private class AccionesRenderer extends JPanel implements TableCellRenderer {
        private final JButton btnEditar;
        private final JButton btnEliminar;

        public AccionesRenderer() {
            setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
            setOpaque(true);

            btnEditar = new JButton("✏ Editar");
            btnEditar.setFont(new Font("Segoe UI", Font.PLAIN, 11));
            btnEditar.setForeground(Color.WHITE);
            btnEditar.setBackground(EstiloUI.AZUL_BRILLANTE);
            btnEditar.setPreferredSize(new Dimension(72, 28));
            btnEditar.setBorderPainted(false);
            btnEditar.setFocusPainted(false);

            btnEliminar = new JButton("🗑 Eliminar");
            btnEliminar.setFont(new Font("Segoe UI", Font.PLAIN, 11));
            btnEliminar.setForeground(Color.WHITE);
            btnEliminar.setBackground(EstiloUI.ROJO);
            btnEliminar.setPreferredSize(new Dimension(78, 28));
            btnEliminar.setBorderPainted(false);
            btnEliminar.setFocusPainted(false);

            add(btnEditar);
            add(btnEliminar);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            if (isSelected) {
                setBackground(new Color(EstiloUI.AZUL_BRILLANTE.getRed(),
                    EstiloUI.AZUL_BRILLANTE.getGreen(), EstiloUI.AZUL_BRILLANTE.getBlue(), 30));
            } else if (row % 2 == 0) {
                setBackground(Color.WHITE);
            } else {
                setBackground(new Color(0xF9, 0xFA, 0xFB));
            }
            return this;
        }
    }

    // ============================================================
    // Editor de botones en la columna "Acciones"
    // ============================================================
    private class AccionesEditor extends AbstractCellEditor implements TableCellEditor {
        private final JPanel panel;
        private final JButton btnEditar;
        private final JButton btnEliminar;
        private int currentRow;

        public AccionesEditor() {
            panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
            panel.setOpaque(true);

            btnEditar = new JButton("✏ Editar");
            btnEditar.setFont(new Font("Segoe UI", Font.PLAIN, 11));
            btnEditar.setForeground(Color.WHITE);
            btnEditar.setBackground(EstiloUI.AZUL_BRILLANTE);
            btnEditar.setPreferredSize(new Dimension(72, 28));
            btnEditar.setBorderPainted(false);
            btnEditar.setFocusPainted(false);
            btnEditar.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btnEditar.addActionListener(e -> {
                fireEditingStopped();
                editarEstudiante(currentRow);
            });

            btnEliminar = new JButton("🗑 Eliminar");
            btnEliminar.setFont(new Font("Segoe UI", Font.PLAIN, 11));
            btnEliminar.setForeground(Color.WHITE);
            btnEliminar.setBackground(EstiloUI.ROJO);
            btnEliminar.setPreferredSize(new Dimension(78, 28));
            btnEliminar.setBorderPainted(false);
            btnEliminar.setFocusPainted(false);
            btnEliminar.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btnEliminar.addActionListener(e -> {
                fireEditingStopped();
                eliminarEstudiante(currentRow);
            });

            panel.add(btnEditar);
            panel.add(btnEliminar);
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value,
                boolean isSelected, int row, int column) {
            currentRow = row;
            panel.setBackground(new Color(EstiloUI.AZUL_BRILLANTE.getRed(),
                EstiloUI.AZUL_BRILLANTE.getGreen(), EstiloUI.AZUL_BRILLANTE.getBlue(), 30));
            return panel;
        }

        @Override
        public Object getCellEditorValue() {
            return "acciones";
        }
    }
}
