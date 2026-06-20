package com.esfeagape.vista;

import com.esfeagape.util.EstiloUI;
import com.esfeagape.util.IconosSVG;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

/**
 * Frame principal de la aplicación ESFE ÁGAPE.
 * Contiene el menú lateral de navegación y el panel de contenido con CardLayout.
 */
public class MainFrame extends JFrame {

    private CardLayout cardLayout;
    private JPanel panelContenido;
    private JPanel panelMenu;
    private JLabel lblTituloModulo;
    private JButton botonActivo = null;

    // Paneles de módulos
    private PanelInicio panelInicio;
    private PanelRegistrar panelRegistrar;
    private PanelBuscar panelBuscar;
    private PanelEstudiantes panelEstudiantes;
    private PanelCarreras panelCarreras;
    private PanelReportes panelReportes;

    // Nombres de los módulos
    private static final String[] NOMBRES_MODULOS = {
        "Inicio", "Registrar Estudiante", "Buscar Estudiante",
        "Estudiantes Registrados", "Carreras", "Reportes"
    };

    private static final String[] ICONOS_MODULOS = {
        "inicio", "registrar", "buscar", "lista", "carreras", "reportes"
    };

    public MainFrame() {
        configurarFrame();
        inicializarComponentes();
        setVisible(true);
    }

    private void configurarFrame() {
        setTitle("Sistema de Gestión de Estudiantes - ESFE ÁGAPE");
        setSize(1280, 780);
        setMinimumSize(new Dimension(1100, 700));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(0, 0));
        getContentPane().setBackground(EstiloUI.FONDO_PRINCIPAL);

        // Ícono de la aplicación
        try {
            setIconImage(crearIconoApp());
        } catch (Exception ignored) {}
    }

    private void inicializarComponentes() {
        // Crear menú lateral
        crearMenuLateral();

        // Crear barra superior
        crearBarraSuperior();

        // Crear panel de contenido con CardLayout
        crearPanelContenido();

        // Seleccionar Inicio por defecto
        navegarA(0);
    }

    /**
     * Crea el menú lateral izquierdo con estilo azul institucional.
     */
    private void crearMenuLateral() {
        panelMenu = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Degradado de fondo
                GradientPaint gp = new GradientPaint(
                    0, 0, EstiloUI.AZUL_PRIMARIO,
                    0, getHeight(), EstiloUI.AZUL_OSCURO
                );
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());

                g2.dispose();
            }
        };

        panelMenu.setPreferredSize(new Dimension(EstiloUI.ANCHO_MENU, 0));
        panelMenu.setLayout(new BoxLayout(panelMenu, BoxLayout.Y_AXIS));
        panelMenu.setBorder(new EmptyBorder(0, 0, 0, 0));

        // ============ Logo y nombre ============
        JPanel panelLogo = new JPanel();
        panelLogo.setOpaque(false);
        panelLogo.setLayout(new BoxLayout(panelLogo, BoxLayout.Y_AXIS));
        panelLogo.setBorder(new EmptyBorder(30, 20, 10, 20));
        panelLogo.setMaximumSize(new Dimension(EstiloUI.ANCHO_MENU, 120));

        // Ícono del logo (escudo estilizado)
        JLabel lblLogoIcono = new JLabel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int cx = getWidth() / 2;
                int cy = 22;

                // Escudo exterior
                g2.setColor(new Color(255, 255, 255, 40));
                g2.fill(new java.awt.geom.Ellipse2D.Double(cx - 22, cy - 22, 44, 44));

                // Escudo interior
                g2.setColor(new Color(255, 255, 255, 200));
                g2.setFont(new Font("Segoe UI", Font.BOLD, 18));
                FontMetrics fm = g2.getFontMetrics();
                String text = "EA";
                int tx = cx - fm.stringWidth(text) / 2;
                int ty = cy + fm.getAscent() / 2 - 2;
                g2.drawString(text, tx, ty);

                g2.dispose();
            }
        };
        lblLogoIcono.setPreferredSize(new Dimension(EstiloUI.ANCHO_MENU - 40, 45));
        lblLogoIcono.setMaximumSize(new Dimension(EstiloUI.ANCHO_MENU - 40, 45));
        lblLogoIcono.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblNombreApp = new JLabel("ESFE ÁGAPE");
        lblNombreApp.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblNombreApp.setForeground(Color.WHITE);
        lblNombreApp.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblSubtitulo = new JLabel("Gestión de Estudiantes");
        lblSubtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSubtitulo.setForeground(new Color(255, 255, 255, 150));
        lblSubtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        panelLogo.add(lblLogoIcono);
        panelLogo.add(Box.createVerticalStrut(6));
        panelLogo.add(lblNombreApp);
        panelLogo.add(Box.createVerticalStrut(2));
        panelLogo.add(lblSubtitulo);

        panelMenu.add(panelLogo);

        // Separador
        JPanel separador = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setColor(new Color(255, 255, 255, 30));
                g2.fillRect(20, 0, getWidth() - 40, 1);
                g2.dispose();
            }
        };
        separador.setOpaque(false);
        separador.setMaximumSize(new Dimension(EstiloUI.ANCHO_MENU, 20));
        separador.setPreferredSize(new Dimension(EstiloUI.ANCHO_MENU, 20));
        panelMenu.add(separador);

        // Label "MENÚ PRINCIPAL"
        JLabel lblMenuLabel = new JLabel("   MENÚ PRINCIPAL");
        lblMenuLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblMenuLabel.setForeground(new Color(255, 255, 255, 100));
        lblMenuLabel.setMaximumSize(new Dimension(EstiloUI.ANCHO_MENU, 30));
        lblMenuLabel.setBorder(new EmptyBorder(5, 15, 5, 0));
        panelMenu.add(lblMenuLabel);

        // ============ Botones del menú ============
        for (int i = 0; i < NOMBRES_MODULOS.length; i++) {
            final int index = i;
            JButton btnMenu = crearBotonMenu(NOMBRES_MODULOS[i], ICONOS_MODULOS[i]);
            btnMenu.addActionListener(e -> navegarA(index));

            panelMenu.add(btnMenu);
            panelMenu.add(Box.createVerticalStrut(2));

            if (i == 0) {
                botonActivo = btnMenu;
            }
        }

        panelMenu.add(Box.createVerticalGlue());

        // ============ Footer del menú ============
        JPanel footer = new JPanel();
        footer.setOpaque(false);
        footer.setLayout(new BoxLayout(footer, BoxLayout.Y_AXIS));
        footer.setBorder(new EmptyBorder(10, 20, 20, 20));
        footer.setMaximumSize(new Dimension(EstiloUI.ANCHO_MENU, 60));

        JPanel sepFooter = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setColor(new Color(255, 255, 255, 30));
                g2.fillRect(0, 0, getWidth() - 0, 1);
                g2.dispose();
            }
        };
        sepFooter.setOpaque(false);
        sepFooter.setMaximumSize(new Dimension(EstiloUI.ANCHO_MENU - 40, 10));
        sepFooter.setPreferredSize(new Dimension(EstiloUI.ANCHO_MENU - 40, 10));

        JLabel lblVersion = new JLabel("v1.0.0 © 2026 ESFE ÁGAPE");
        lblVersion.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        lblVersion.setForeground(new Color(255, 255, 255, 80));
        lblVersion.setAlignmentX(Component.CENTER_ALIGNMENT);

        footer.add(sepFooter);
        footer.add(Box.createVerticalStrut(8));
        footer.add(lblVersion);

        panelMenu.add(footer);

        add(panelMenu, BorderLayout.WEST);
    }

    /**
     * Crea un botón estilizado para el menú lateral.
     */
    private JButton crearBotonMenu(String texto, String tipoIcono) {
        JButton boton = new JButton(texto) {
            private boolean hover = false;
            private boolean activo = false;

            {
                addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseEntered(MouseEvent e) {
                        hover = true;
                        repaint();
                    }

                    @Override
                    public void mouseExited(MouseEvent e) {
                        hover = false;
                        repaint();
                    }
                });
            }

            public void setActivo(boolean activo) {
                this.activo = activo;
                repaint();
            }

            public boolean isActivo() {
                return activo;
            }

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

                activo = (this == botonActivo);

                if (activo) {
                    g2.setColor(new Color(255, 255, 255, 20));
                    g2.fill(new RoundRectangle2D.Float(8, 2, getWidth() - 16, getHeight() - 4, 10, 10));

                    // Barra lateral activa
                    g2.setColor(EstiloUI.AZUL_CLARO);
                    g2.fill(new RoundRectangle2D.Float(0, 6, 4, getHeight() - 12, 4, 4));
                } else if (hover) {
                    g2.setColor(new Color(255, 255, 255, 10));
                    g2.fill(new RoundRectangle2D.Float(8, 2, getWidth() - 16, getHeight() - 4, 10, 10));
                }

                // Ícono
                Color iconColor = activo ? Color.WHITE : new Color(255, 255, 255, 180);
                IconosSVG.crearIcono(tipoIcono, iconColor).paintIcon(this, g2, 24, (getHeight() - 22) / 2);

                // Texto
                g2.setColor(activo ? Color.WHITE : new Color(255, 255, 255, 180));
                g2.setFont(activo ? EstiloUI.FUENTE_MENU_ACTIVO : EstiloUI.FUENTE_MENU);
                g2.drawString(getText(), 56, (getHeight() + g2.getFontMetrics().getAscent() - g2.getFontMetrics().getDescent()) / 2);

                g2.dispose();
            }
        };

        boton.setFont(EstiloUI.FUENTE_MENU);
        boton.setForeground(Color.WHITE);
        boton.setContentAreaFilled(false);
        boton.setBorderPainted(false);
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setMaximumSize(new Dimension(EstiloUI.ANCHO_MENU, 48));
        boton.setPreferredSize(new Dimension(EstiloUI.ANCHO_MENU, 48));
        boton.setHorizontalAlignment(SwingConstants.LEFT);

        return boton;
    }

    /**
     * Crea la barra superior con título del módulo y fecha.
     */
    private void crearBarraSuperior() {
        JPanel barra = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setColor(Color.WHITE);
                g2.fillRect(0, 0, getWidth(), getHeight());

                // Línea inferior
                g2.setColor(EstiloUI.BORDE);
                g2.fillRect(0, getHeight() - 1, getWidth(), 1);

                g2.dispose();
            }
        };
        barra.setPreferredSize(new Dimension(0, 65));
        barra.setLayout(new BorderLayout());
        barra.setBorder(new EmptyBorder(0, 30, 0, 30));

        // Título del módulo actual
        lblTituloModulo = new JLabel("Inicio");
        lblTituloModulo.setFont(EstiloUI.FUENTE_SUBTITULO);
        lblTituloModulo.setForeground(EstiloUI.TEXTO_PRINCIPAL);

        // Fecha actual
        String fechaActual = LocalDate.now().format(
            DateTimeFormatter.ofPattern("EEEE, d 'de' MMMM 'de' yyyy", new Locale("es", "ES"))
        );
        JLabel lblFecha = new JLabel(fechaActual);
        lblFecha.setFont(EstiloUI.FUENTE_PEQUENA);
        lblFecha.setForeground(EstiloUI.TEXTO_SECUNDARIO);

        // Panel izquierdo con título
        JPanel panelIzq = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        panelIzq.setOpaque(false);
        panelIzq.setBorder(new EmptyBorder(18, 0, 0, 0));
        panelIzq.add(lblTituloModulo);

        // Panel derecho con fecha
        JPanel panelDer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        panelDer.setOpaque(false);
        panelDer.setBorder(new EmptyBorder(22, 0, 0, 0));
        panelDer.add(lblFecha);

        barra.add(panelIzq, BorderLayout.WEST);
        barra.add(panelDer, BorderLayout.EAST);

        // Panel wrapper para barra + contenido
        JPanel panelDerecho = new JPanel(new BorderLayout(0, 0));
        panelDerecho.setBackground(EstiloUI.FONDO_PRINCIPAL);
        panelDerecho.add(barra, BorderLayout.NORTH);

        // Panel de contenido irá aquí
        cardLayout = new CardLayout();
        panelContenido = new JPanel(cardLayout);
        panelContenido.setBackground(EstiloUI.FONDO_PRINCIPAL);

        panelDerecho.add(panelContenido, BorderLayout.CENTER);

        add(panelDerecho, BorderLayout.CENTER);
    }

    /**
     * Crea y agrega todos los paneles de contenido.
     */
    private void crearPanelContenido() {
        panelInicio = new PanelInicio();
        panelRegistrar = new PanelRegistrar(this);
        panelBuscar = new PanelBuscar(this);
        panelEstudiantes = new PanelEstudiantes(this);
        panelCarreras = new PanelCarreras();
        panelReportes = new PanelReportes();

        panelContenido.add(panelInicio, "Inicio");
        panelContenido.add(panelRegistrar, "Registrar Estudiante");
        panelContenido.add(panelBuscar, "Buscar Estudiante");
        panelContenido.add(panelEstudiantes, "Estudiantes Registrados");
        panelContenido.add(panelCarreras, "Carreras");
        panelContenido.add(panelReportes, "Reportes");
    }

    /**
     * Navega al módulo indicado por el índice.
     */
    public void navegarA(int indice) {
        if (indice < 0 || indice >= NOMBRES_MODULOS.length) return;

        String nombre = NOMBRES_MODULOS[indice];
        lblTituloModulo.setText(nombre);
        cardLayout.show(panelContenido, nombre);

        // Actualizar botón activo
        Component[] componentes = panelMenu.getComponents();
        int btnIndex = 0;
        for (Component comp : componentes) {
            if (comp instanceof JButton btn) {
                if (btnIndex == indice) {
                    botonActivo = btn;
                }
                btn.repaint();
                btnIndex++;
            }
        }

        // Refrescar datos al navegar
        refrescarModulo(indice);
    }

    /**
     * Refresca los datos del módulo al navegar hacia él.
     */
    private void refrescarModulo(int indice) {
        switch (indice) {
            case 0 -> panelInicio.refrescarDatos();
            case 3 -> panelEstudiantes.refrescarDatos();
            case 4 -> panelCarreras.refrescarDatos();
            case 5 -> panelReportes.refrescarDatos();
        }
    }

    /**
     * Navega al módulo de Estudiantes Registrados.
     */
    public void irAEstudiantes() {
        navegarA(3);
    }

    /**
     * Crea un icono simple para la aplicación.
     */
    private Image crearIconoApp() {
        java.awt.image.BufferedImage img = new java.awt.image.BufferedImage(32, 32, java.awt.image.BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2 = img.createGraphics();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(EstiloUI.AZUL_PRIMARIO);
        g2.fill(new RoundRectangle2D.Float(0, 0, 32, 32, 8, 8));
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Segoe UI", Font.BOLD, 14));
        g2.drawString("EA", 5, 22);
        g2.dispose();
        return img;
    }
}
