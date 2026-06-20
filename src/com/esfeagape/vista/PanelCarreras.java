package com.esfeagape.vista;

import com.esfeagape.dao.CarreraDAO;
import com.esfeagape.dao.EstudianteDAO;
import com.esfeagape.modelo.Carrera;
import com.esfeagape.util.EstiloUI;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import java.util.List;

/**
 * Panel que muestra las carreras disponibles en ESFE ÁGAPE
 * con tarjetas visuales y conteo de estudiantes por carrera.
 */
public class PanelCarreras extends JPanel {

    private JPanel panelTarjetas;
    private final CarreraDAO carreraDAO = new CarreraDAO();
    private final EstudianteDAO estudianteDAO = new EstudianteDAO();

    // Colores para cada carrera
    private static final Color[] COLORES_CARRERA = {
        EstiloUI.VERDE,    // Software
        EstiloUI.NARANJA,  // Eléctrica
        EstiloUI.MORADO,   // Turismo
        EstiloUI.ROJO      // Mercadeo
    };

    private static final String[] EMOJIS_CARRERA = {"💻", "⚡", "🌍", "📊"};

    private static final String[] DESCRIPCIONES = {
        "Formación integral en desarrollo de aplicaciones, sistemas de software, bases de datos y tecnologías web modernas.",
        "Capacitación en sistemas eléctricos, instalaciones industriales, automatización y control electrónico.",
        "Desarrollo de competencias en gestión turística, hospitalidad, planificación de destinos y servicios turísticos.",
        "Formación en estrategias de marketing, investigación de mercados, publicidad digital y gestión comercial."
    };

    public PanelCarreras() {
        setBackground(EstiloUI.FONDO_PRINCIPAL);
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(30, 30, 30, 30));
        inicializarComponentes();
        refrescarDatos();
    }

    private void inicializarComponentes() {
        // ============ Título ============
        JPanel panelTitulo = new JPanel();
        panelTitulo.setOpaque(false);
        panelTitulo.setLayout(new BoxLayout(panelTitulo, BoxLayout.Y_AXIS));
        panelTitulo.setBorder(new EmptyBorder(0, 0, 25, 0));

        JLabel lblTitulo = new JLabel("Carreras Técnicas");
        lblTitulo.setFont(EstiloUI.FUENTE_TITULO);
        lblTitulo.setForeground(EstiloUI.TEXTO_PRINCIPAL);
        lblTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblDesc = new JLabel("Carreras técnicas disponibles en ESFE ÁGAPE con detalle de estudiantes inscritos");
        lblDesc.setFont(EstiloUI.FUENTE_NORMAL);
        lblDesc.setForeground(EstiloUI.TEXTO_SECUNDARIO);
        lblDesc.setAlignmentX(Component.LEFT_ALIGNMENT);

        panelTitulo.add(lblTitulo);
        panelTitulo.add(Box.createVerticalStrut(6));
        panelTitulo.add(lblDesc);

        add(panelTitulo, BorderLayout.NORTH);

        // ============ Grid de tarjetas ============
        panelTarjetas = new JPanel(new GridLayout(2, 2, 20, 20));
        panelTarjetas.setOpaque(false);

        add(panelTarjetas, BorderLayout.CENTER);
    }

    /**
     * Refresca los datos de las tarjetas de carreras.
     */
    public void refrescarDatos() {
        panelTarjetas.removeAll();

        List<Carrera> carreras = carreraDAO.listarTodas();

        for (int i = 0; i < carreras.size() && i < 4; i++) {
            Carrera carrera = carreras.get(i);
            int totalEstudiantes = carreraDAO.contarEstudiantes(carrera.getId());
            int primerAnio = contarPorCarreraYAnio(carrera.getId(), "Primer Año");
            int segundoAnio = contarPorCarreraYAnio(carrera.getId(), "Segundo Año");

            Color color = i < COLORES_CARRERA.length ? COLORES_CARRERA[i] : EstiloUI.AZUL_BRILLANTE;
            String emoji = i < EMOJIS_CARRERA.length ? EMOJIS_CARRERA[i] : "📚";
            String descripcion = i < DESCRIPCIONES.length ? DESCRIPCIONES[i] : carrera.getDescripcion();

            panelTarjetas.add(crearTarjetaCarrera(
                carrera.getNombre(), carrera.getCodigo(), descripcion,
                totalEstudiantes, primerAnio, segundoAnio, color, emoji
            ));
        }

        // Si no hay carreras en BD, mostrar las por defecto
        if (carreras.isEmpty()) {
            String[] nombres = {
                "Técnico en Ing. de Desarrollo de Software",
                "Técnico en Ingeniería Eléctrica",
                "Técnico en Gestión y Desarrollo Turístico",
                "Técnico en Mercadeo"
            };
            String[] codigos = {"TIDS", "TIE", "TGDT", "TM"};

            for (int i = 0; i < 4; i++) {
                panelTarjetas.add(crearTarjetaCarrera(
                    nombres[i], codigos[i], DESCRIPCIONES[i],
                    0, 0, 0, COLORES_CARRERA[i], EMOJIS_CARRERA[i]
                ));
            }
        }

        panelTarjetas.revalidate();
        panelTarjetas.repaint();
    }

    /**
     * Cuenta estudiantes por carrera y año académico.
     */
    private int contarPorCarreraYAnio(int idCarrera, String anio) {
        List<com.esfeagape.modelo.Estudiante> lista = estudianteDAO.listarFiltrado(idCarrera, anio, null);
        return lista.size();
    }

    /**
     * Crea una tarjeta visual para una carrera.
     */
    private JPanel crearTarjetaCarrera(String nombre, String codigo, String descripcion,
                                        int total, int primerAnio, int segundoAnio,
                                        Color color, String emoji) {
        JPanel tarjeta = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Sombra
                g2.setColor(new Color(0, 0, 0, 15));
                g2.fill(new RoundRectangle2D.Float(3, 5, getWidth() - 6, getHeight() - 6, 20, 20));

                // Fondo blanco
                g2.setColor(Color.WHITE);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth() - 6, getHeight() - 8, 20, 20));

                // Barra superior de color
                g2.setColor(color);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth() - 6, 5, 20, 20));
                g2.fillRect(0, 4, getWidth() - 6, 3);

                g2.dispose();
            }
        };

        tarjeta.setOpaque(false);
        tarjeta.setLayout(new BorderLayout());
        tarjeta.setBorder(new EmptyBorder(25, 25, 20, 25));

        // ---- Contenido superior ----
        JPanel superior = new JPanel();
        superior.setOpaque(false);
        superior.setLayout(new BoxLayout(superior, BoxLayout.Y_AXIS));

        // Emoji + Código
        JPanel headerPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        headerPanel.setOpaque(false);

        JLabel lblEmoji = new JLabel(emoji + "  ");
        lblEmoji.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 28));

        JLabel lblCodigo = new JLabel(codigo);
        lblCodigo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblCodigo.setForeground(color);

        headerPanel.add(lblEmoji);
        headerPanel.add(lblCodigo);
        headerPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Nombre de la carrera
        JLabel lblNombre = new JLabel("<html><body style='width: 220px'>" + nombre + "</body></html>");
        lblNombre.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblNombre.setForeground(EstiloUI.TEXTO_PRINCIPAL);
        lblNombre.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Descripción
        JLabel lblDesc = new JLabel("<html><body style='width: 250px'>" + descripcion + "</body></html>");
        lblDesc.setFont(EstiloUI.FUENTE_PEQUENA);
        lblDesc.setForeground(EstiloUI.TEXTO_SECUNDARIO);
        lblDesc.setAlignmentX(Component.LEFT_ALIGNMENT);

        superior.add(headerPanel);
        superior.add(Box.createVerticalStrut(10));
        superior.add(lblNombre);
        superior.add(Box.createVerticalStrut(8));
        superior.add(lblDesc);

        tarjeta.add(superior, BorderLayout.CENTER);

        // ---- Contenido inferior: Estadísticas ----
        JPanel inferior = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 0));
        inferior.setOpaque(false);
        inferior.setBorder(new EmptyBorder(12, 0, 0, 0));

        inferior.add(crearMiniStat("Total", String.valueOf(total), color));
        inferior.add(crearMiniStat("1er Año", String.valueOf(primerAnio), EstiloUI.TEXTO_SECUNDARIO));
        inferior.add(crearMiniStat("2do Año", String.valueOf(segundoAnio), EstiloUI.TEXTO_SECUNDARIO));

        tarjeta.add(inferior, BorderLayout.SOUTH);

        return tarjeta;
    }

    /**
     * Crea un mini indicador estadístico.
     */
    private JPanel crearMiniStat(String label, String valor, Color color) {
        JPanel panel = new JPanel();
        panel.setOpaque(false);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel lblValor = new JLabel(valor);
        lblValor.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblValor.setForeground(color);
        lblValor.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblLabel = new JLabel(label);
        lblLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblLabel.setForeground(EstiloUI.TEXTO_SECUNDARIO);
        lblLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(lblValor);
        panel.add(lblLabel);

        return panel;
    }
}
