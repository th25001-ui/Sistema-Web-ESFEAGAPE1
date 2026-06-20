package com.esfeagape.util;

import javax.swing.*;
import javax.swing.border.AbstractBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicScrollBarUI;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;

/**
 * Clase utilitaria que define el sistema de diseño visual completo
 * para la aplicación ESFE ÁGAPE. Estilo moderno Windows 11.
 */
public class EstiloUI {

    // ============================================================
    // PALETA DE COLORES
    // ============================================================

    // Colores institucionales
    public static final Color AZUL_PRIMARIO = new Color(0x1B, 0x3A, 0x5C);       // #1B3A5C - Menú lateral
    public static final Color AZUL_OSCURO = new Color(0x12, 0x2A, 0x45);         // #122A45 - Hover menú
    public static final Color AZUL_BRILLANTE = new Color(0x25, 0x63, 0xEB);      // #2563EB - Acentos/botones
    public static final Color AZUL_CLARO = new Color(0x38, 0x8A, 0xF5);          // #388AF5 - Hover botones

    // Colores de fondo
    public static final Color FONDO_PRINCIPAL = new Color(0xF0, 0xF2, 0xF5);     // #F0F2F5 - Fondo general
    public static final Color FONDO_TARJETA = Color.WHITE;                        // Fondo tarjetas
    public static final Color FONDO_CAMPO = new Color(0xF8, 0xF9, 0xFA);         // #F8F9FA - Campos input

    // Colores para tarjetas del dashboard
    public static final Color VERDE = new Color(0x10, 0xB9, 0x81);               // #10B981 - Software
    public static final Color NARANJA = new Color(0xF5, 0x9E, 0x0B);             // #F59E0B - Eléctrica
    public static final Color MORADO = new Color(0x8B, 0x5C, 0xF6);              // #8B5CF6 - Turismo
    public static final Color ROJO = new Color(0xEF, 0x44, 0x44);                // #EF4444 - Mercadeo
    public static final Color CYAN = new Color(0x06, 0xB6, 0xD4);                // #06B6D4 - Total

    // Colores de texto
    public static final Color TEXTO_PRINCIPAL = new Color(0x1F, 0x29, 0x37);     // #1F2937
    public static final Color TEXTO_SECUNDARIO = new Color(0x6B, 0x72, 0x80);    // #6B7280
    public static final Color TEXTO_CLARO = Color.WHITE;

    // Colores de borde
    public static final Color BORDE = new Color(0xE5, 0xE7, 0xEB);              // #E5E7EB
    public static final Color BORDE_FOCUS = AZUL_BRILLANTE;

    // Colores de estado
    public static final Color EXITO = new Color(0x10, 0xB9, 0x81);
    public static final Color ERROR = new Color(0xEF, 0x44, 0x44);
    public static final Color ADVERTENCIA = new Color(0xF5, 0x9E, 0x0B);

    // ============================================================
    // FUENTES
    // ============================================================
    public static final Font FUENTE_TITULO = new Font("Segoe UI", Font.BOLD, 24);
    public static final Font FUENTE_SUBTITULO = new Font("Segoe UI", Font.BOLD, 18);
    public static final Font FUENTE_ENCABEZADO = new Font("Segoe UI Semibold", Font.PLAIN, 16);
    public static final Font FUENTE_NORMAL = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font FUENTE_PEQUENA = new Font("Segoe UI", Font.PLAIN, 12);
    public static final Font FUENTE_BOTON = new Font("Segoe UI Semibold", Font.PLAIN, 14);
    public static final Font FUENTE_MENU = new Font("Segoe UI", Font.PLAIN, 15);
    public static final Font FUENTE_MENU_ACTIVO = new Font("Segoe UI Semibold", Font.PLAIN, 15);
    public static final Font FUENTE_ESTADISTICA = new Font("Segoe UI", Font.BOLD, 36);
    public static final Font FUENTE_TABLA_HEADER = new Font("Segoe UI Semibold", Font.PLAIN, 13);
    public static final Font FUENTE_TABLA = new Font("Segoe UI", Font.PLAIN, 13);

    // ============================================================
    // DIMENSIONES
    // ============================================================
    public static final int ANCHO_MENU = 260;
    public static final int RADIO_BORDE = 12;
    public static final int RADIO_BOTON = 8;
    public static final Dimension TAMANO_BOTON = new Dimension(130, 40);

    // ============================================================
    // COMPONENTES PERSONALIZADOS
    // ============================================================

    /**
     * Crea un JButton moderno con efecto hover y bordes redondeados.
     */
    public static JButton crearBoton(String texto, Color colorFondo, Color colorTexto) {
        JButton boton = new JButton(texto) {
            private boolean hover = false;
            private boolean pressed = false;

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

                    @Override
                    public void mousePressed(MouseEvent e) {
                        pressed = true;
                        repaint();
                    }

                    @Override
                    public void mouseReleased(MouseEvent e) {
                        pressed = false;
                        repaint();
                    }
                });
            }

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                Color bg = colorFondo;
                if (pressed) {
                    bg = colorFondo.darker();
                } else if (hover) {
                    bg = brighter(colorFondo, 0.15f);
                }

                g2.setColor(bg);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), RADIO_BOTON * 2, RADIO_BOTON * 2));

                g2.setColor(colorTexto);
                g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2.drawString(getText(), x, y);

                g2.dispose();
            }
        };

        boton.setFont(FUENTE_BOTON);
        boton.setForeground(colorTexto);
        boton.setPreferredSize(TAMANO_BOTON);
        boton.setMinimumSize(TAMANO_BOTON);
        boton.setContentAreaFilled(false);
        boton.setBorderPainted(false);
        boton.setFocusPainted(false);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return boton;
    }

    /**
     * Crea un JButton azul primario (Guardar, Buscar, etc.)
     */
    public static JButton crearBotonPrimario(String texto) {
        return crearBoton(texto, AZUL_BRILLANTE, TEXTO_CLARO);
    }

    /**
     * Crea un JButton gris secundario (Limpiar, Cancelar, etc.)
     */
    public static JButton crearBotonSecundario(String texto) {
        return crearBoton(texto, new Color(0x6B, 0x72, 0x80), TEXTO_CLARO);
    }

    /**
     * Crea un JButton rojo (Eliminar, etc.)
     */
    public static JButton crearBotonPeligro(String texto) {
        return crearBoton(texto, ROJO, TEXTO_CLARO);
    }

    /**
     * Crea un JTextField con estilo moderno y bordes redondeados.
     */
    public static JTextField crearCampoTexto() {
        JTextField campo = new JTextField() {
            private boolean focused = false;

            {
                addFocusListener(new java.awt.event.FocusAdapter() {
                    @Override
                    public void focusGained(java.awt.event.FocusEvent e) {
                        focused = true;
                        repaint();
                    }

                    @Override
                    public void focusLost(java.awt.event.FocusEvent e) {
                        focused = false;
                        repaint();
                    }
                });
            }

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                g2.setColor(getBackground());
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth() - 1, getHeight() - 1, RADIO_BOTON * 2, RADIO_BOTON * 2));

                g2.setColor(focused ? BORDE_FOCUS : BORDE);
                g2.setStroke(new BasicStroke(focused ? 2f : 1f));
                g2.draw(new RoundRectangle2D.Float(0.5f, 0.5f, getWidth() - 2, getHeight() - 2, RADIO_BOTON * 2, RADIO_BOTON * 2));

                g2.dispose();
                super.paintComponent(g);
            }
        };

        campo.setFont(FUENTE_NORMAL);
        campo.setForeground(TEXTO_PRINCIPAL);
        campo.setBackground(FONDO_CAMPO);
        campo.setOpaque(false);
        campo.setBorder(BorderFactory.createEmptyBorder(8, 14, 8, 14));
        campo.setPreferredSize(new Dimension(300, 42));
        campo.setCaretColor(AZUL_BRILLANTE);

        return campo;
    }

    /**
     * Crea un JComboBox con estilo moderno.
     */
    public static <T> JComboBox<T> crearComboBox(T[] items) {
        JComboBox<T> combo = new JComboBox<>(items);
        combo.setFont(FUENTE_NORMAL);
        combo.setBackground(FONDO_CAMPO);
        combo.setForeground(TEXTO_PRINCIPAL);
        combo.setPreferredSize(new Dimension(300, 42));
        combo.setBorder(BorderFactory.createCompoundBorder(
            new RoundedBorder(BORDE, RADIO_BOTON),
            BorderFactory.createEmptyBorder(4, 10, 4, 10)
        ));
        combo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value,
                    int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));
                setFont(FUENTE_NORMAL);
                if (isSelected) {
                    setBackground(AZUL_BRILLANTE);
                    setForeground(Color.WHITE);
                } else {
                    setBackground(Color.WHITE);
                    setForeground(TEXTO_PRINCIPAL);
                }
                return this;
            }
        });

        return combo;
    }

    /**
     * Crea una tarjeta de estadística para el dashboard.
     */
    public static JPanel crearTarjetaEstadistica(String titulo, String valor, Color colorAccento, String icono) {
        JPanel tarjeta = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Sombra
                g2.setColor(new Color(0, 0, 0, 15));
                g2.fill(new RoundRectangle2D.Float(2, 4, getWidth() - 4, getHeight() - 4, RADIO_BORDE * 2, RADIO_BORDE * 2));

                // Fondo blanco
                g2.setColor(FONDO_TARJETA);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth() - 4, getHeight() - 6, RADIO_BORDE * 2, RADIO_BORDE * 2));

                // Barra de acento lateral
                g2.setColor(colorAccento);
                g2.fill(new RoundRectangle2D.Float(0, 0, 5, getHeight() - 6, 4, 4));

                g2.dispose();
            }
        };

        tarjeta.setLayout(new BorderLayout());
        tarjeta.setOpaque(false);
        tarjeta.setPreferredSize(new Dimension(220, 130));
        tarjeta.setBorder(new EmptyBorder(20, 25, 20, 20));

        // Panel de contenido
        JPanel contenido = new JPanel();
        contenido.setLayout(new BoxLayout(contenido, BoxLayout.Y_AXIS));
        contenido.setOpaque(false);

        // Ícono y título
        JLabel lblTitulo = new JLabel(icono + "  " + titulo);
        lblTitulo.setFont(FUENTE_PEQUENA);
        lblTitulo.setForeground(TEXTO_SECUNDARIO);
        lblTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Valor grande
        JLabel lblValor = new JLabel(valor);
        lblValor.setFont(FUENTE_ESTADISTICA);
        lblValor.setForeground(TEXTO_PRINCIPAL);
        lblValor.setAlignmentX(Component.LEFT_ALIGNMENT);
        lblValor.setBorder(new EmptyBorder(8, 0, 0, 0));

        contenido.add(lblTitulo);
        contenido.add(lblValor);

        tarjeta.add(contenido, BorderLayout.CENTER);

        return tarjeta;
    }

    /**
     * Configura un JTable con estilo moderno.
     */
    public static void configurarTabla(JTable tabla) {
        tabla.setFont(FUENTE_TABLA);
        tabla.setRowHeight(45);
        tabla.setShowGrid(false);
        tabla.setIntercellSpacing(new Dimension(0, 0));
        tabla.setSelectionBackground(new Color(AZUL_BRILLANTE.getRed(), AZUL_BRILLANTE.getGreen(), AZUL_BRILLANTE.getBlue(), 30));
        tabla.setSelectionForeground(TEXTO_PRINCIPAL);
        tabla.setBackground(Color.WHITE);
        tabla.setFillsViewportHeight(true);
        tabla.getTableHeader().setReorderingAllowed(false);

        // Estilo del header
        JTableHeader header = tabla.getTableHeader();
        header.setFont(FUENTE_TABLA_HEADER);
        header.setForeground(TEXTO_SECUNDARIO);
        header.setBackground(new Color(0xF9, 0xFA, 0xFB));
        header.setPreferredSize(new Dimension(header.getWidth(), 45));
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, BORDE));

        // Renderizador alternando filas
        tabla.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(0xF3, 0xF4, 0xF6)),
                    BorderFactory.createEmptyBorder(0, 15, 0, 15)
                ));
                setFont(FUENTE_TABLA);

                if (isSelected) {
                    setBackground(new Color(AZUL_BRILLANTE.getRed(), AZUL_BRILLANTE.getGreen(), AZUL_BRILLANTE.getBlue(), 30));
                } else if (row % 2 == 0) {
                    setBackground(Color.WHITE);
                } else {
                    setBackground(new Color(0xF9, 0xFA, 0xFB));
                }
                setForeground(TEXTO_PRINCIPAL);
                return this;
            }
        });

        // Centrar header
        ((DefaultTableCellRenderer) header.getDefaultRenderer()).setHorizontalAlignment(SwingConstants.LEFT);
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                setFont(FUENTE_TABLA_HEADER);
                setForeground(TEXTO_SECUNDARIO);
                setBackground(new Color(0xF9, 0xFA, 0xFB));
                setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 0, 2, 0, BORDE),
                    BorderFactory.createEmptyBorder(0, 15, 0, 15)
                ));
                return this;
            }
        });
    }

    /**
     * Crea un JScrollPane estilizado para tablas.
     */
    public static JScrollPane crearScrollPane(JTable tabla) {
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createLineBorder(BORDE));
        scroll.getViewport().setBackground(Color.WHITE);

        // Estilo del scrollbar
        scroll.getVerticalScrollBar().setUI(new BasicScrollBarUI() {
            @Override
            protected void configureScrollBarColors() {
                this.thumbColor = new Color(0xC4, 0xC8, 0xD0);
                this.trackColor = new Color(0xF3, 0xF4, 0xF6);
            }

            @Override
            protected JButton createDecreaseButton(int orientation) {
                return createZeroButton();
            }

            @Override
            protected JButton createIncreaseButton(int orientation) {
                return createZeroButton();
            }

            private JButton createZeroButton() {
                JButton button = new JButton();
                button.setPreferredSize(new Dimension(0, 0));
                return button;
            }
        });

        return scroll;
    }

    /**
     * Crea un panel contenedor con fondo blanco y bordes redondeados (tarjeta).
     */
    public static JPanel crearPanelTarjeta() {
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Sombra suave
                g2.setColor(new Color(0, 0, 0, 12));
                g2.fill(new RoundRectangle2D.Float(2, 3, getWidth() - 4, getHeight() - 4, RADIO_BORDE * 2, RADIO_BORDE * 2));

                // Fondo blanco
                g2.setColor(FONDO_TARJETA);
                g2.fill(new RoundRectangle2D.Float(0, 0, getWidth() - 4, getHeight() - 5, RADIO_BORDE * 2, RADIO_BORDE * 2));

                g2.dispose();
            }
        };
        panel.setOpaque(false);
        return panel;
    }

    /**
     * Crea una etiqueta estilizada para formularios.
     */
    public static JLabel crearEtiqueta(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(FUENTE_ENCABEZADO);
        label.setForeground(TEXTO_PRINCIPAL);
        return label;
    }

    /**
     * Crea un separador horizontal estilizado.
     */
    public static JSeparator crearSeparador() {
        JSeparator sep = new JSeparator();
        sep.setForeground(BORDE);
        sep.setBackground(BORDE);
        return sep;
    }

    // ============================================================
    // UTILIDADES
    // ============================================================

    /**
     * Aclara un color por un factor dado.
     */
    public static Color brighter(Color c, float factor) {
        int r = Math.min(255, (int) (c.getRed() + (255 - c.getRed()) * factor));
        int g = Math.min(255, (int) (c.getGreen() + (255 - c.getGreen()) * factor));
        int b = Math.min(255, (int) (c.getBlue() + (255 - c.getBlue()) * factor));
        return new Color(r, g, b);
    }

    /**
     * Crea un color con transparencia.
     */
    public static Color withAlpha(Color c, int alpha) {
        return new Color(c.getRed(), c.getGreen(), c.getBlue(), alpha);
    }

    // ============================================================
    // CLASES INTERNAS
    // ============================================================

    /**
     * Borde redondeado personalizado.
     */
    public static class RoundedBorder extends AbstractBorder {
        private final Color color;
        private final int radius;

        public RoundedBorder(Color color, int radius) {
            this.color = color;
            this.radius = radius;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.draw(new RoundRectangle2D.Float(x, y, width - 1, height - 1, radius * 2, radius * 2));
            g2.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(4, 8, 4, 8);
        }
    }
}
