package com.esfeagape.vista;

import com.esfeagape.dao.CarreraDAO;
import com.esfeagape.dao.EstudianteDAO;
import com.esfeagape.modelo.Carrera;
import com.esfeagape.modelo.Estudiante;
import com.esfeagape.util.EstiloUI;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.util.List;

/**
 * Panel para registrar nuevos estudiantes.
 * Formulario con campos: Nombre, Carnet, Año Académico, Carrera.
 */
public class PanelRegistrar extends JPanel {

    private JTextField txtNombre;
    private JTextField txtCarnet;
    private JComboBox<String> cmbAnioAcademico;
    private JComboBox<Carrera> cmbCarrera;
    private JButton btnGuardar;
    private JButton btnLimpiar;
    private JButton btnCancelar;

    private final EstudianteDAO estudianteDAO = new EstudianteDAO();
    private final CarreraDAO carreraDAO = new CarreraDAO();
    private final MainFrame mainFrame;

    public PanelRegistrar(MainFrame mainFrame) {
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

        JLabel lblTitulo = new JLabel("Registrar Nuevo Estudiante");
        lblTitulo.setFont(EstiloUI.FUENTE_TITULO);
        lblTitulo.setForeground(EstiloUI.TEXTO_PRINCIPAL);
        lblTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblDesc = new JLabel("Complete los campos para registrar un nuevo estudiante en el sistema");
        lblDesc.setFont(EstiloUI.FUENTE_NORMAL);
        lblDesc.setForeground(EstiloUI.TEXTO_SECUNDARIO);
        lblDesc.setAlignmentX(Component.LEFT_ALIGNMENT);

        panelTitulo.add(lblTitulo);
        panelTitulo.add(Box.createVerticalStrut(6));
        panelTitulo.add(lblDesc);

        add(panelTitulo, BorderLayout.NORTH);

        // ============ Formulario (tarjeta blanca) ============
        JPanel tarjeta = new JPanel() {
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
        tarjeta.setOpaque(false);
        tarjeta.setLayout(new GridBagLayout());
        tarjeta.setBorder(new EmptyBorder(40, 50, 40, 50));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // ---- Nombre Completo ----
        gbc.gridx = 0; gbc.gridy = 0;
        gbc.gridwidth = 1; gbc.weightx = 0;
        tarjeta.add(crearLabel("Nombre Completo *"), gbc);

        txtNombre = EstiloUI.crearCampoTexto();
        txtNombre.setPreferredSize(new Dimension(400, 42));
        gbc.gridx = 1; gbc.gridy = 0;
        gbc.gridwidth = 2; gbc.weightx = 1;
        tarjeta.add(txtNombre, gbc);

        // ---- Carnet ----
        gbc.gridx = 0; gbc.gridy = 1;
        gbc.gridwidth = 1; gbc.weightx = 0;
        tarjeta.add(crearLabel("Carnet *"), gbc);

        txtCarnet = EstiloUI.crearCampoTexto();
        txtCarnet.setPreferredSize(new Dimension(400, 42));
        gbc.gridx = 1; gbc.gridy = 1;
        gbc.gridwidth = 2; gbc.weightx = 1;
        tarjeta.add(txtCarnet, gbc);

        // ---- Año Académico ----
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.gridwidth = 1; gbc.weightx = 0;
        tarjeta.add(crearLabel("Año Académico *"), gbc);

        String[] anios = {"-- Seleccione --", "Primer Año", "Segundo Año"};
        cmbAnioAcademico = EstiloUI.crearComboBox(anios);
        cmbAnioAcademico.setPreferredSize(new Dimension(400, 42));
        gbc.gridx = 1; gbc.gridy = 2;
        gbc.gridwidth = 2; gbc.weightx = 1;
        tarjeta.add(cmbAnioAcademico, gbc);

        // ---- Carrera ----
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.gridwidth = 1; gbc.weightx = 0;
        tarjeta.add(crearLabel("Carrera *"), gbc);

        cmbCarrera = new JComboBox<>();
        cmbCarrera.setFont(EstiloUI.FUENTE_NORMAL);
        cmbCarrera.setBackground(EstiloUI.FONDO_CAMPO);
        cmbCarrera.setPreferredSize(new Dimension(400, 42));
        cmbCarrera.setBorder(BorderFactory.createCompoundBorder(
            new EstiloUI.RoundedBorder(EstiloUI.BORDE, EstiloUI.RADIO_BOTON),
            BorderFactory.createEmptyBorder(4, 10, 4, 10)
        ));
        cargarCarreras();
        gbc.gridx = 1; gbc.gridy = 3;
        gbc.gridwidth = 2; gbc.weightx = 1;
        tarjeta.add(cmbCarrera, gbc);

        // ---- Botones ----
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        panelBotones.setOpaque(false);
        panelBotones.setBorder(new EmptyBorder(15, 0, 0, 0));

        btnGuardar = EstiloUI.crearBotonPrimario("💾  Guardar");
        btnGuardar.setPreferredSize(new Dimension(150, 44));
        btnGuardar.addActionListener(e -> guardarEstudiante());

        btnLimpiar = EstiloUI.crearBotonSecundario("🔄  Limpiar");
        btnLimpiar.setPreferredSize(new Dimension(150, 44));
        btnLimpiar.addActionListener(e -> limpiarFormulario());

        btnCancelar = EstiloUI.crearBotonPeligro("✖  Cancelar");
        btnCancelar.setPreferredSize(new Dimension(150, 44));
        btnCancelar.addActionListener(e -> {
            limpiarFormulario();
            mainFrame.navegarA(0);
        });

        panelBotones.add(btnGuardar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnCancelar);

        gbc.gridx = 1; gbc.gridy = 4;
        gbc.gridwidth = 2;
        tarjeta.add(panelBotones, gbc);

        // Wrapper para centrar la tarjeta
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setOpaque(false);
        wrapper.add(tarjeta, BorderLayout.NORTH);

        add(wrapper, BorderLayout.CENTER);
    }

    /**
     * Crea una etiqueta estilizada para el formulario.
     */
    private JLabel crearLabel(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(EstiloUI.FUENTE_ENCABEZADO);
        lbl.setForeground(EstiloUI.TEXTO_PRINCIPAL);
        lbl.setPreferredSize(new Dimension(170, 30));
        return lbl;
    }

    /**
     * Carga las carreras desde la BD en el ComboBox.
     */
    private void cargarCarreras() {
        cmbCarrera.removeAllItems();
        Carrera placeholder = new Carrera(0, "-- Seleccione una carrera --", "");
        cmbCarrera.addItem(placeholder);

        List<Carrera> carreras = carreraDAO.listarTodas();

        if (carreras != null && !carreras.isEmpty()) {
            for (Carrera c : carreras) {
                cmbCarrera.addItem(c);
            }
        } else {
            // Si no hay conexión a BD o la lista está vacía, agregar carreras por defecto
            cmbCarrera.addItem(new Carrera(1, "Técnico en Ingeniería de Desarrollo de Software", "TIDS"));
            cmbCarrera.addItem(new Carrera(2, "Técnico en Ingeniería Eléctrica", "TIE"));
            cmbCarrera.addItem(new Carrera(3, "Técnico en Gestión y Desarrollo Turístico", "TGDT"));
            cmbCarrera.addItem(new Carrera(4, "Técnico en Mercadeo", "TM"));
        }
    }

    /**
     * Valida y guarda un nuevo estudiante.
     */
    private void guardarEstudiante() {
        // Validaciones
        String nombre = txtNombre.getText().trim();
        String carnet = txtCarnet.getText().trim();

        if (nombre.isEmpty()) {
            mostrarError("El nombre completo es obligatorio.");
            txtNombre.requestFocus();
            return;
        }

        if (carnet.isEmpty()) {
            mostrarError("El carnet es obligatorio.");
            txtCarnet.requestFocus();
            return;
        }

        if (cmbAnioAcademico.getSelectedIndex() == 0) {
            mostrarError("Debe seleccionar un año académico.");
            return;
        }

        if (cmbCarrera.getSelectedIndex() == 0) {
            mostrarError("Debe seleccionar una carrera.");
            return;
        }

        // Verificar carnet único
        if (estudianteDAO.existeCarnet(carnet, 0)) {
            mostrarError("Ya existe un estudiante con el carnet: " + carnet);
            txtCarnet.requestFocus();
            return;
        }

        // Crear estudiante
        Estudiante estudiante = new Estudiante();
        estudiante.setNombreCompleto(nombre);
        estudiante.setCarnet(carnet);
        estudiante.setAnioAcademico((String) cmbAnioAcademico.getSelectedItem());
        estudiante.setIdCarrera(((Carrera) cmbCarrera.getSelectedItem()).getId());

        // Guardar
        if (estudianteDAO.insertar(estudiante)) {
            JOptionPane.showMessageDialog(this,
                "Estudiante registrado exitosamente.\n\n" +
                "Nombre: " + nombre + "\n" +
                "Carnet: " + carnet,
                "✓ Registro Exitoso",
                JOptionPane.INFORMATION_MESSAGE);
            limpiarFormulario();
        } else {
            String errorDetalle = estudianteDAO.getUltimoError();
            if (errorDetalle != null && !errorDetalle.isEmpty()) {
                mostrarError("Error al guardar el estudiante.\n\nDetalle del error:\n" + errorDetalle);
            } else {
                mostrarError("Error al guardar el estudiante. Verifique la conexión a la base de datos.");
            }
        }
    }

    /**
     * Limpia todos los campos del formulario.
     */
    private void limpiarFormulario() {
        txtNombre.setText("");
        txtCarnet.setText("");
        cmbAnioAcademico.setSelectedIndex(0);
        cmbCarrera.setSelectedIndex(0);
        txtNombre.requestFocus();
    }

    /**
     * Muestra un mensaje de error.
     */
    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "⚠ Error de Validación", JOptionPane.WARNING_MESSAGE);
    }
}
