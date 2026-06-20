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
import java.util.List;

/**
 * Panel para buscar estudiantes por carnet o nombre.
 */
public class PanelBuscar extends JPanel {

    private JTextField txtBusqueda;
    private JComboBox<String> cmbTipoBusqueda;
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private JButton btnBuscar;
    private JButton btnEditar;
    private JButton btnEliminar;
    private JLabel lblResultados;

    private final EstudianteDAO estudianteDAO = new EstudianteDAO();
    private final CarreraDAO carreraDAO = new CarreraDAO();
    private final MainFrame mainFrame;
    private List<Estudiante> resultados;

    public PanelBuscar(MainFrame mainFrame) {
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

        JLabel lblTitulo = new JLabel("Buscar Estudiante");
        lblTitulo.setFont(EstiloUI.FUENTE_TITULO);
        lblTitulo.setForeground(EstiloUI.TEXTO_PRINCIPAL);
        lblTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblDesc = new JLabel("Busque estudiantes por carnet o nombre para ver, editar o eliminar su registro");
        lblDesc.setFont(EstiloUI.FUENTE_NORMAL);
        lblDesc.setForeground(EstiloUI.TEXTO_SECUNDARIO);
        lblDesc.setAlignmentX(Component.LEFT_ALIGNMENT);

        panelTitulo.add(lblTitulo);
        panelTitulo.add(Box.createVerticalStrut(6));
        panelTitulo.add(lblDesc);

        add(panelTitulo, BorderLayout.NORTH);

        // ============ Panel de contenido ============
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

        // ---- Barra de búsqueda ----
        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        panelBusqueda.setOpaque(false);

        String[] tipos = {"Carnet", "Nombre"};
        cmbTipoBusqueda = EstiloUI.crearComboBox(tipos);
        cmbTipoBusqueda.setPreferredSize(new Dimension(140, 42));

        txtBusqueda = EstiloUI.crearCampoTexto();
        txtBusqueda.setPreferredSize(new Dimension(350, 42));
        txtBusqueda.addActionListener(e -> buscar()); // Enter para buscar

        btnBuscar = EstiloUI.crearBotonPrimario("🔍  Buscar");
        btnBuscar.setPreferredSize(new Dimension(130, 42));
        btnBuscar.addActionListener(e -> buscar());

        panelBusqueda.add(new JLabel("Buscar por: ") {{
            setFont(EstiloUI.FUENTE_NORMAL);
            setForeground(EstiloUI.TEXTO_PRINCIPAL);
        }});
        panelBusqueda.add(cmbTipoBusqueda);
        panelBusqueda.add(txtBusqueda);
        panelBusqueda.add(btnBuscar);

        contenido.add(panelBusqueda, BorderLayout.NORTH);

        // ---- Tabla de resultados ----
        String[] columnas = {"ID", "Nombre Completo", "Carnet", "Carrera", "Año Académico"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabla = new JTable(modeloTabla);
        EstiloUI.configurarTabla(tabla);
        tabla.getColumnModel().getColumn(0).setPreferredWidth(60);
        tabla.getColumnModel().getColumn(0).setMaxWidth(80);
        tabla.getColumnModel().getColumn(1).setPreferredWidth(250);
        tabla.getColumnModel().getColumn(2).setPreferredWidth(120);
        tabla.getColumnModel().getColumn(3).setPreferredWidth(300);
        tabla.getColumnModel().getColumn(4).setPreferredWidth(120);

        JScrollPane scroll = EstiloUI.crearScrollPane(tabla);
        contenido.add(scroll, BorderLayout.CENTER);

        // ---- Panel inferior: botones y resultados ----
        JPanel panelInferior = new JPanel(new BorderLayout());
        panelInferior.setOpaque(false);
        panelInferior.setBorder(new EmptyBorder(10, 0, 0, 0));

        lblResultados = new JLabel("Ingrese un término de búsqueda");
        lblResultados.setFont(EstiloUI.FUENTE_PEQUENA);
        lblResultados.setForeground(EstiloUI.TEXTO_SECUNDARIO);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        panelBotones.setOpaque(false);

        btnEditar = EstiloUI.crearBotonPrimario("✏  Editar");
        btnEditar.setPreferredSize(new Dimension(130, 40));
        btnEditar.addActionListener(e -> editarEstudiante());

        btnEliminar = EstiloUI.crearBotonPeligro("🗑  Eliminar");
        btnEliminar.setPreferredSize(new Dimension(130, 40));
        btnEliminar.addActionListener(e -> eliminarEstudiante());

        panelBotones.add(btnEditar);
        panelBotones.add(btnEliminar);

        panelInferior.add(lblResultados, BorderLayout.WEST);
        panelInferior.add(panelBotones, BorderLayout.EAST);

        contenido.add(panelInferior, BorderLayout.SOUTH);

        add(contenido, BorderLayout.CENTER);
    }

    /**
     * Ejecuta la búsqueda según el tipo seleccionado.
     */
    private void buscar() {
        String termino = txtBusqueda.getText().trim();
        if (termino.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese un término de búsqueda.",
                "⚠ Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String tipo = (String) cmbTipoBusqueda.getSelectedItem();
        if ("Carnet".equals(tipo)) {
            resultados = estudianteDAO.buscarPorCarnet(termino);
        } else {
            resultados = estudianteDAO.buscarPorNombre(termino);
        }

        actualizarTabla();

        if (resultados.isEmpty()) {
            lblResultados.setText("No se encontraron resultados para: \"" + termino + "\"");
        } else {
            lblResultados.setText(resultados.size() + " estudiante(s) encontrado(s)");
        }
    }

    /**
     * Actualiza la tabla con los resultados de la búsqueda.
     */
    private void actualizarTabla() {
        modeloTabla.setRowCount(0);
        if (resultados != null) {
            for (Estudiante e : resultados) {
                modeloTabla.addRow(new Object[]{
                    e.getId(),
                    e.getNombreCompleto(),
                    e.getCarnet(),
                    e.getNombreCarrera(),
                    e.getAnioAcademico()
                });
            }
        }
    }

    /**
     * Abre un diálogo para editar el estudiante seleccionado.
     */
    private void editarEstudiante() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un estudiante de la tabla.",
                "⚠ Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Estudiante est = resultados.get(fila);
        mostrarDialogoEdicion(est);
    }

    /**
     * Elimina el estudiante seleccionado previa confirmación.
     */
    private void eliminarEstudiante() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un estudiante de la tabla.",
                "⚠ Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Estudiante est = resultados.get(fila);
        int confirm = JOptionPane.showConfirmDialog(this,
            "¿Está seguro de eliminar al estudiante?\n\n" +
            "Nombre: " + est.getNombreCompleto() + "\n" +
            "Carnet: " + est.getCarnet(),
            "Confirmar Eliminación",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            if (estudianteDAO.eliminar(est.getId())) {
                JOptionPane.showMessageDialog(this, "Estudiante eliminado exitosamente.",
                    "✓ Éxito", JOptionPane.INFORMATION_MESSAGE);
                buscar(); // Refrescar
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar el estudiante.",
                    "✗ Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Muestra un diálogo modal para editar un estudiante.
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

        JButton btnGuardarEdit = EstiloUI.crearBotonPrimario("💾  Guardar");
        btnGuardarEdit.addActionListener(e -> {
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
                buscar();
            } else {
                JOptionPane.showMessageDialog(dialog, "Error al actualizar.",
                    "✗ Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        JButton btnCancelarEdit = EstiloUI.crearBotonSecundario("Cancelar");
        btnCancelarEdit.addActionListener(e -> dialog.dispose());

        panelBtns.add(btnGuardarEdit);
        panelBtns.add(btnCancelarEdit);

        gbc.gridx = 1; gbc.gridy = 4;
        gbc.anchor = GridBagConstraints.EAST;
        panel.add(panelBtns, gbc);

        dialog.setContentPane(panel);
        dialog.setVisible(true);
    }
}
