package com.esfeagape.vista;

import com.esfeagape.dao.EstudianteDAO;
import com.esfeagape.util.EstiloUI;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

/**
 * Panel de inicio (Dashboard) con tarjetas de estadísticas.
 */
public class PanelInicio extends JPanel {

    private JLabel lblTotal;
    private JLabel lblSoftware;
    private JLabel lblElectrica;
    private JLabel lblTurismo;
    private JLabel lblMercadeo;

    private final EstudianteDAO estudianteDAO = new EstudianteDAO();

    public PanelInicio() {
        setBackground(EstiloUI.FONDO_PRINCIPAL);
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(30, 30, 30, 30));
        inicializarComponentes();
        refrescarDatos();
    }

    private void inicializarComponentes() {
        // ============ Panel superior: Bienvenida ============
        JPanel panelBienvenida = new JPanel();
        panelBienvenida.setOpaque(false);
        panelBienvenida.setLayout(new BoxLayout(panelBienvenida, BoxLayout.Y_AXIS));
        panelBienvenida.setBorder(new EmptyBorder(0, 0, 25, 0));

        JLabel lblBienvenida = new JLabel("¡Bienvenido al Sistema de Gestión!");
        lblBienvenida.setFont(EstiloUI.FUENTE_TITULO);
        lblBienvenida.setForeground(EstiloUI.TEXTO_PRINCIPAL);
        lblBienvenida.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblDescripcion = new JLabel("Panel de control - Resumen de estudiantes registrados en ESFE ÁGAPE");
        lblDescripcion.setFont(EstiloUI.FUENTE_NORMAL);
        lblDescripcion.setForeground(EstiloUI.TEXTO_SECUNDARIO);
        lblDescripcion.setAlignmentX(Component.LEFT_ALIGNMENT);

        panelBienvenida.add(lblBienvenida);
        panelBienvenida.add(Box.createVerticalStrut(6));
        panelBienvenida.add(lblDescripcion);

        add(panelBienvenida, BorderLayout.NORTH);

        // ============ Panel central: Tarjetas de estadísticas ============
        JPanel panelTarjetas = new JPanel(new GridLayout(1, 5, 18, 0));
        panelTarjetas.setOpaque(false);
        panelTarjetas.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));

        // Tarjeta Total
        JPanel tarjetaTotal = crearTarjetaDashboard("Total Estudiantes", "0", EstiloUI.CYAN, "👥");
        lblTotal = obtenerLabelValor(tarjetaTotal);

        // Tarjeta Software
        JPanel tarjetaSoftware = crearTarjetaDashboard("Desarrollo de Software", "0", EstiloUI.VERDE, "💻");
        lblSoftware = obtenerLabelValor(tarjetaSoftware);

        // Tarjeta Eléctrica
        JPanel tarjetaElectrica = crearTarjetaDashboard("Ingeniería Eléctrica", "0", EstiloUI.NARANJA, "⚡");
        lblElectrica = obtenerLabelValor(tarjetaElectrica);

        // Tarjeta Turismo
        JPanel tarjetaTurismo = crearTarjetaDashboard("Gestión Turística", "0", EstiloUI.MORADO, "🌍");
        lblTurismo = obtenerLabelValor(tarjetaTurismo);

        // Tarjeta Mercadeo
        JPanel tarjetaMercadeo = crearTarjetaDashboard("Mercadeo", "0", EstiloUI.ROJO, "📊");
        lblMercadeo = obtenerLabelValor(tarjetaMercadeo);

        panelTarjetas.add(tarjetaTotal);
        panelTarjetas.add(tarjetaSoftware);
        panelTarjetas.add(tarjetaElectrica);
        panelTarjetas.add(tarjetaTurismo);
        panelTarjetas.add(tarjetaMercadeo);

        // Wrapper para las tarjetas
        JPanel wrapperTarjetas = new JPanel(new BorderLayout());
        wrapperTarjetas.setOpaque(false);
        wrapperTarjetas.add(panelTarjetas, BorderLayout.NORTH);

        // ============ Panel inferior: Información adicional ============
        JPanel panelInfo = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(0, 0, 0, 12));
                g2.fill(new RoundRectangle2D.Float(2, 3, getWidth() - 4, getHeight() - 4, 24, 24));
                g2.setColor(Color.WHITE);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth() - 4, getHeight() - 5, 24, 24));
                g2.dispose();
            }
        };
        panelInfo.setOpaque(false);
        panelInfo.setLayout(new BorderLayout());
        panelInfo.setBorder(new EmptyBorder(30, 30, 30, 30));

        JLabel lblInfoTitulo = new JLabel("📋  Acciones Rápidas");
        lblInfoTitulo.setFont(EstiloUI.FUENTE_SUBTITULO);
        lblInfoTitulo.setForeground(EstiloUI.TEXTO_PRINCIPAL);

        JPanel panelAcciones = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 15));
        panelAcciones.setOpaque(false);
        panelAcciones.setBorder(new EmptyBorder(10, 0, 0, 0));

        JLabel lblTip1 = crearTipAccion("📝  Use el menú 'Registrar Estudiante' para agregar nuevos registros");
        JLabel lblTip2 = crearTipAccion("🔍  Busque estudiantes por carnet o nombre en 'Buscar Estudiante'");
        JLabel lblTip3 = crearTipAccion("📄  Genere reportes por carrera o año académico en 'Reportes'");

        JPanel tipsPanel = new JPanel();
        tipsPanel.setOpaque(false);
        tipsPanel.setLayout(new BoxLayout(tipsPanel, BoxLayout.Y_AXIS));
        tipsPanel.add(lblTip1);
        tipsPanel.add(Box.createVerticalStrut(10));
        tipsPanel.add(lblTip2);
        tipsPanel.add(Box.createVerticalStrut(10));
        tipsPanel.add(lblTip3);

        panelInfo.add(lblInfoTitulo, BorderLayout.NORTH);
        panelInfo.add(tipsPanel, BorderLayout.CENTER);

        JPanel panelInfoWrapper = new JPanel(new BorderLayout());
        panelInfoWrapper.setOpaque(false);
        panelInfoWrapper.setBorder(new EmptyBorder(25, 0, 0, 0));
        panelInfoWrapper.add(panelInfo, BorderLayout.NORTH);

        wrapperTarjetas.add(panelInfoWrapper, BorderLayout.CENTER);

        add(wrapperTarjetas, BorderLayout.CENTER);
    }

    /**
     * Crea una tarjeta del dashboard con diseño moderno.
     */
    private JPanel crearTarjetaDashboard(String titulo, String valor, Color colorAccento, String emoji) {
        JPanel tarjeta = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Sombra
                g2.setColor(new Color(0, 0, 0, 15));
                g2.fill(new RoundRectangle2D.Float(3, 5, getWidth() - 6, getHeight() - 6,
                        EstiloUI.RADIO_BORDE * 2, EstiloUI.RADIO_BORDE * 2));

                // Fondo
                g2.setColor(Color.WHITE);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth() - 6, getHeight() - 8,
                        EstiloUI.RADIO_BORDE * 2, EstiloUI.RADIO_BORDE * 2));

                // Barra superior de color
                g2.setColor(colorAccento);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth() - 6, 4,
                        EstiloUI.RADIO_BORDE * 2, EstiloUI.RADIO_BORDE * 2));
                g2.fillRect(0, 3, getWidth() - 6, 3);

                g2.dispose();
            }
        };

        tarjeta.setOpaque(false);
        tarjeta.setLayout(new BoxLayout(tarjeta, BoxLayout.Y_AXIS));
        tarjeta.setBorder(new EmptyBorder(22, 20, 18, 20));

        // Emoji ícono
        JLabel lblEmoji = new JLabel(emoji);
        lblEmoji.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 24));
        lblEmoji.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Valor
        JLabel lblValor = new JLabel(valor);
        lblValor.setFont(new Font("Segoe UI", Font.BOLD, 32));
        lblValor.setForeground(EstiloUI.TEXTO_PRINCIPAL);
        lblValor.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblValor.setName("valor"); // Para poder encontrarlo después

        // Título
        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(EstiloUI.FUENTE_PEQUENA);
        lblTitulo.setForeground(EstiloUI.TEXTO_SECUNDARIO);
        lblTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        tarjeta.add(lblEmoji);
        tarjeta.add(Box.createVerticalStrut(10));
        tarjeta.add(lblValor);
        tarjeta.add(Box.createVerticalStrut(4));
        tarjeta.add(lblTitulo);

        return tarjeta;
    }

    /**
     * Obtiene el JLabel de valor dentro de una tarjeta.
     */
    private JLabel obtenerLabelValor(JPanel tarjeta) {
        for (Component comp : tarjeta.getComponents()) {
            if (comp instanceof JLabel label && "valor".equals(label.getName())) {
                return label;
            }
        }
        return new JLabel("0");
    }

    /**
     * Crea una etiqueta de tip/acción.
     */
    private JLabel crearTipAccion(String texto) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(EstiloUI.FUENTE_NORMAL);
        lbl.setForeground(EstiloUI.TEXTO_SECUNDARIO);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        return lbl;
    }

    /**
     * Refresca las estadísticas del dashboard desde la BD.
     */
    public void refrescarDatos() {
        SwingWorker<int[], Void> worker = new SwingWorker<>() {
            @Override
            protected int[] doInBackground() {
                try {
                    return new int[]{
                        estudianteDAO.contarTotal(),
                        estudianteDAO.contarPorCarrera(1),
                        estudianteDAO.contarPorCarrera(2),
                        estudianteDAO.contarPorCarrera(3),
                        estudianteDAO.contarPorCarrera(4)
                    };
                } catch (Exception e) {
                    return new int[]{0, 0, 0, 0, 0};
                }
            }

            @Override
            protected void done() {
                try {
                    int[] datos = get();
                    lblTotal.setText(String.valueOf(datos[0]));
                    lblSoftware.setText(String.valueOf(datos[1]));
                    lblElectrica.setText(String.valueOf(datos[2]));
                    lblTurismo.setText(String.valueOf(datos[3]));
                    lblMercadeo.setText(String.valueOf(datos[4]));
                } catch (Exception e) {
                    // Mantener valores anteriores
                }
            }
        };
        worker.execute();
    }
}
