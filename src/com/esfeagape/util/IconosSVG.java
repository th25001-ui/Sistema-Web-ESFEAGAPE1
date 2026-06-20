package com.esfeagape.util;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.*;

/**
 * Clase que genera íconos vectoriales usando Graphics2D.
 * Evita dependencias externas de imágenes para los íconos del menú.
 */
public class IconosSVG {

    private static final int SIZE = 22;

    /**
     * Dibuja el ícono de Inicio (casa).
     */
    public static void dibujarInicio(Graphics2D g2, int x, int y, Color color) {
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(color);
        g2.setStroke(new BasicStroke(1.8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

        // Techo
        Path2D techo = new Path2D.Double();
        techo.moveTo(x + 2, y + 11);
        techo.lineTo(x + 11, y + 2);
        techo.lineTo(x + 20, y + 11);
        g2.draw(techo);

        // Casa
        g2.draw(new Rectangle2D.Double(x + 5, y + 10, 12, 10));

        // Puerta
        g2.draw(new Rectangle2D.Double(x + 9, y + 14, 4, 6));
    }

    /**
     * Dibuja el ícono de Registrar (persona con +).
     */
    public static void dibujarRegistrar(Graphics2D g2, int x, int y, Color color) {
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(color);
        g2.setStroke(new BasicStroke(1.8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

        // Cabeza
        g2.draw(new Ellipse2D.Double(x + 6, y + 2, 8, 8));

        // Cuerpo
        Path2D cuerpo = new Path2D.Double();
        cuerpo.moveTo(x + 2, y + 20);
        cuerpo.curveTo(x + 2, y + 13, x + 10, y + 12, x + 10, y + 12);
        cuerpo.curveTo(x + 10, y + 12, x + 18, y + 13, x + 18, y + 20);
        g2.draw(cuerpo);

        // Signo +
        g2.drawLine(x + 17, y + 5, x + 17, y + 11);
        g2.drawLine(x + 14, y + 8, x + 20, y + 8);
    }

    /**
     * Dibuja el ícono de Buscar (lupa).
     */
    public static void dibujarBuscar(Graphics2D g2, int x, int y, Color color) {
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(color);
        g2.setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

        // Círculo de la lupa
        g2.draw(new Ellipse2D.Double(x + 3, y + 3, 13, 13));

        // Mango
        g2.drawLine(x + 14, y + 14, x + 20, y + 20);
    }

    /**
     * Dibuja el ícono de Lista (tabla/lista).
     */
    public static void dibujarLista(Graphics2D g2, int x, int y, Color color) {
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(color);
        g2.setStroke(new BasicStroke(1.8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

        // Líneas de lista
        int startX = x + 8;
        int endX = x + 20;
        for (int i = 0; i < 4; i++) {
            int ly = y + 5 + (i * 5);
            g2.drawLine(startX, ly, endX, ly);
            // Bullets
            g2.fill(new Ellipse2D.Double(x + 3, ly - 2, 3, 3));
        }
    }

    /**
     * Dibuja el ícono de Carreras (birrete/gorro de graduación).
     */
    public static void dibujarCarreras(Graphics2D g2, int x, int y, Color color) {
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(color);
        g2.setStroke(new BasicStroke(1.8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

        // Birrete superior
        Path2D birrete = new Path2D.Double();
        birrete.moveTo(x + 1, y + 10);
        birrete.lineTo(x + 11, y + 4);
        birrete.lineTo(x + 21, y + 10);
        birrete.lineTo(x + 11, y + 16);
        birrete.closePath();
        g2.draw(birrete);

        // Borla
        g2.drawLine(x + 19, y + 10, x + 19, y + 18);

        // Base del birrete
        Path2D base = new Path2D.Double();
        base.moveTo(x + 5, y + 12);
        base.lineTo(x + 5, y + 17);
        base.curveTo(x + 5, y + 20, x + 11, y + 22, x + 17, y + 17);
        base.lineTo(x + 17, y + 12);
        g2.draw(base);
    }

    /**
     * Dibuja el ícono de Reportes (documento con gráfico).
     */
    public static void dibujarReportes(Graphics2D g2, int x, int y, Color color) {
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(color);
        g2.setStroke(new BasicStroke(1.8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

        // Documento
        g2.draw(new RoundRectangle2D.Double(x + 3, y + 1, 16, 20, 3, 3));

        // Barras de gráfico
        g2.fill(new Rectangle2D.Double(x + 7, y + 14, 3, 4));
        g2.fill(new Rectangle2D.Double(x + 11, y + 10, 3, 8));
        g2.fill(new Rectangle2D.Double(x + 15, y + 7, 3, 11));

        // Línea título
        g2.drawLine(x + 7, y + 5, x + 15, y + 5);
    }

    /**
     * Crea un Icon de Swing a partir de los métodos de dibujo.
     */
    public static Icon crearIcono(String tipo, Color color) {
        return new Icon() {
            @Override
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                switch (tipo) {
                    case "inicio" -> dibujarInicio(g2, x, y, color);
                    case "registrar" -> dibujarRegistrar(g2, x, y, color);
                    case "buscar" -> dibujarBuscar(g2, x, y, color);
                    case "lista" -> dibujarLista(g2, x, y, color);
                    case "carreras" -> dibujarCarreras(g2, x, y, color);
                    case "reportes" -> dibujarReportes(g2, x, y, color);
                }
                g2.dispose();
            }

            @Override
            public int getIconWidth() {
                return SIZE;
            }

            @Override
            public int getIconHeight() {
                return SIZE;
            }
        };
    }
}
