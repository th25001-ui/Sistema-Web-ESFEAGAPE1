package com.esfeagape;

import com.esfeagape.vista.MainFrame;

import javax.swing.*;
import java.awt.*;

/**
 * Punto de entrada principal del Sistema de Gestión de Estudiantes ESFE ÁGAPE.
 *
 * Configura el Look and Feel del sistema operativo, activa el anti-aliasing
 * para texto y lanza el frame principal de la aplicación.
 */
public class Main {

    public static void main(String[] args) {
        // Configurar propiedades del sistema antes de crear componentes Swing
        configurarSistema();

        // Lanzar la aplicación en el Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            try {
                // Usar el Look and Feel nativo de Windows
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());

                // Personalizar algunos defaults del UIManager para mejor apariencia
                UIManager.put("OptionPane.messageFont", new Font("Segoe UI", Font.PLAIN, 14));
                UIManager.put("OptionPane.buttonFont", new Font("Segoe UI", Font.PLAIN, 13));
                UIManager.put("TextField.font", new Font("Segoe UI", Font.PLAIN, 14));
                UIManager.put("ComboBox.font", new Font("Segoe UI", Font.PLAIN, 14));
                UIManager.put("Table.font", new Font("Segoe UI", Font.PLAIN, 13));
                UIManager.put("TableHeader.font", new Font("Segoe UI Semibold", Font.PLAIN, 13));

            } catch (Exception e) {
                System.err.println("No se pudo configurar el Look and Feel: " + e.getMessage());
            }

            // Crear y mostrar el frame principal
            MainFrame frame = new MainFrame();
            frame.setVisible(true);

            System.out.println("===========================================");
            System.out.println("  Sistema de Gestión de Estudiantes");
            System.out.println("  ESFE ÁGAPE - v1.0.0");
            System.out.println("  Aplicación iniciada correctamente");
            System.out.println("===========================================");
        });
    }

    /**
     * Configura propiedades del sistema para mejorar el renderizado.
     */
    private static void configurarSistema() {
        // Anti-aliasing para texto
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");

        // Mejoras de DPI para pantallas de alta resolución
        System.setProperty("sun.java2d.dpiaware", "true");
        System.setProperty("sun.java2d.uiScale.enabled", "true");
    }
}
