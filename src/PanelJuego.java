import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Stroke;

import javax.swing.JPanel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import javax.swing.Timer;

public class PanelJuego extends JPanel implements KeyListener, ActionListener {
    // Constantes del panel
    public static final int ANCHO = 640;
    public static final int ALTO = 320;

    // Jugador principal controlado por el usuario
    private Jugador jugador;
    // NPC: segundo objeto de tipo Jugador dibujado en otra posición
    private Jugador npc;

    // Timer de swing para actualizar el juego periódicamente
    private Timer timer;

    // Variables booleanas para saber qué teclas están presionadas
    private boolean arriba;
    private boolean abajo;
    private boolean izquierda;
    private boolean derecha;

    // Constructor que recibe el color y tamaño del jugador principal desde consola
    public PanelJuego(Color colorJugador, int anchoJugador, int altoJugador) {
        // Tamaño del panel
        setPreferredSize(new Dimension(ANCHO, ALTO));
        // Color del fondo inicial
        setBackground(Color.BLACK);
        // Permite que el panel reciba eventos de teclado
        setFocusable(true);
        // Registrar el escuchador del teclado en este mismo panel
        addKeyListener(this);

        // Jugador principal: color y tamaño elegidos por el usuario en consola
        jugador = new Jugador(100, (ALTO - altoJugador) / 2, anchoJugador, altoJugador, 5, colorJugador);

        // NPC: color VIOLETA fijo, mismo tamaño que el jugador principal, posición opuesta
        npc = new Jugador(ANCHO - 100 - anchoJugador, (ALTO - altoJugador) / 2,
                          anchoJugador, altoJugador, 0, new Color(160, 32, 240));

        // Creamos un timer que se ejecuta cada 16 ms aprox (60 FPS)
        timer = new Timer(16, this);
        timer.start();
    }

    // Método que actualiza el estado del juego
    public void actualizar() {
        if (arriba) {
            jugador.mover(0, -jugador.getVelocidad());
        }
        if (abajo) {
            jugador.mover(0, jugador.getVelocidad());
        }
        if (izquierda) {
            jugador.mover(-jugador.getVelocidad(), 0);
        }
        if (derecha) {
            jugador.mover(jugador.getVelocidad(), 0);
        }

        // Evitar que el jugador salga de los límites del panel
        if (jugador.getX() < 0) jugador.setX(0);
        if (jugador.getY() < 0) jugador.setY(0);
        if (jugador.getX() + jugador.getAncho() > ANCHO) jugador.setX(ANCHO - jugador.getAncho());
        if (jugador.getY() + jugador.getAlto() > ALTO) jugador.setY(ALTO - jugador.getAlto());
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        // Activar antialiasing para gráficos vectoriales más limpios
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        dibujarCancha(g2);

        // Dibujar al jugador principal y al NPC
        jugador.dibujar(g);
        npc.dibujar(g);

        // Mostrar coordenadas del jugador principal en pantalla
        dibujarHUD(g2);
    }

    // Dibuja todos los elementos vectoriales de la cancha
    private void dibujarCancha(Graphics2D g2) {
        Stroke strokeOriginal = g2.getStroke();

        // ----- FONDO DE CÉSPED -----
        g2.setColor(new Color(34, 139, 34));
        g2.fillRect(0, 0, ANCHO, ALTO);

        // ----- FRANJAS DECORATIVAS DE CÉSPED (efecto corte de pasto) -----
        g2.setColor(new Color(28, 120, 28));
        for (int i = 0; i < ANCHO; i += 80) {
            g2.fillRect(i, 0, 40, ALTO);
        }

        // ----- BORDE EXTERIOR DE LA CANCHA -----
        g2.setColor(Color.WHITE);
        g2.setStroke(new BasicStroke(3f));
        g2.drawRect(20, 20, ANCHO - 40, ALTO - 40);

        // ----- LÍNEA CENTRAL VERTICAL -----
        g2.setStroke(new BasicStroke(2f));
        g2.drawLine(ANCHO / 2, 20, ANCHO / 2, ALTO - 20);

        // ----- CÍRCULO CENTRAL -----
        int radioCirculo = 50;
        g2.drawOval(ANCHO / 2 - radioCirculo, ALTO / 2 - radioCirculo,
                    radioCirculo * 2, radioCirculo * 2);
        // Punto central
        g2.fillOval(ANCHO / 2 - 4, ALTO / 2 - 4, 8, 8);

        // ----- ÁREA GRANDE IZQUIERDA -----
        int areaAncho = 100;
        int areaAlto = 160;
        int areaY = (ALTO - areaAlto) / 2;
        g2.drawRect(20, areaY, areaAncho, areaAlto);

        // ----- ÁREA PEQUEÑA IZQUIERDA (área de portería) -----
        int areaPeqAncho = 50;
        int areaPeqAlto = 80;
        int areaPeqY = (ALTO - areaPeqAlto) / 2;
        g2.drawRect(20, areaPeqY, areaPeqAncho, areaPeqAlto);

        // ----- ÁREA GRANDE DERECHA -----
        g2.drawRect(ANCHO - 20 - areaAncho, areaY, areaAncho, areaAlto);

        // ----- ÁREA PEQUEÑA DERECHA -----
        g2.drawRect(ANCHO - 20 - areaPeqAncho, areaPeqY, areaPeqAncho, areaPeqAlto);

        // ----- PORTERÍAS (rectángulos sólidos en los extremos) -----
        int porteriaAlto = 60;
        int porteriaAncho = 12;
        int porteriaY = (ALTO - porteriaAlto) / 2;

        // Portería izquierda
        g2.setColor(Color.WHITE);
        g2.fillRect(8, porteriaY, porteriaAncho, porteriaAlto);
        g2.setColor(new Color(200, 200, 200));
        g2.setStroke(new BasicStroke(1.5f));
        g2.drawRect(8, porteriaY, porteriaAncho, porteriaAlto);

        // Portería derecha
        g2.setColor(Color.WHITE);
        g2.fillRect(ANCHO - 8 - porteriaAncho, porteriaY, porteriaAncho, porteriaAlto);
        g2.setColor(new Color(200, 200, 200));
        g2.drawRect(ANCHO - 8 - porteriaAncho, porteriaY, porteriaAncho, porteriaAlto);

        // ----- SEMICÍRCULOS DE ÁREA (arcos de penalti) -----
        g2.setColor(Color.WHITE);
        g2.setStroke(new BasicStroke(2f));
        // Arco izquierdo (mitad del círculo hacia adentro de la cancha)
        g2.drawArc(20 + areaAncho - 40, ALTO / 2 - 40, 80, 80, -90, 180);
        // Arco derecho
        g2.drawArc(ANCHO - 20 - areaAncho - 40, ALTO / 2 - 40, 80, 80, 90, 180);

        // Restaurar stroke original
        g2.setStroke(strokeOriginal);
    }

    // Dibuja el HUD: coordenadas y texto de apoyo
    private void dibujarHUD(Graphics2D g2) {
        // Fondo semitransparente para el HUD
        g2.setColor(new Color(0, 0, 0, 140));
        g2.fillRoundRect(10, 6, 260, 52, 8, 8);

        // Instrucciones
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.PLAIN, 12));
        g2.drawString("Mover: W A S D  o  flechas", 18, 22);
        g2.drawString("Sesion minima usable con POO", 18, 38);

        // Coordenadas del jugador principal
        g2.setColor(new Color(255, 220, 80));
        g2.setFont(new Font("Arial", Font.BOLD, 13));
        g2.drawString("Jugador  X: " + jugador.getX() + "   Y: " + jugador.getY(), 18, 52);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int codigo = e.getKeyCode();
        if (codigo == KeyEvent.VK_W || codigo == KeyEvent.VK_UP)    arriba    = true;
        if (codigo == KeyEvent.VK_S || codigo == KeyEvent.VK_DOWN)  abajo     = true;
        if (codigo == KeyEvent.VK_A || codigo == KeyEvent.VK_LEFT)  izquierda = true;
        if (codigo == KeyEvent.VK_D || codigo == KeyEvent.VK_RIGHT) derecha   = true;
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int codigo = e.getKeyCode();
        if (codigo == KeyEvent.VK_W || codigo == KeyEvent.VK_UP)    arriba    = false;
        if (codigo == KeyEvent.VK_S || codigo == KeyEvent.VK_DOWN)  abajo     = false;
        if (codigo == KeyEvent.VK_A || codigo == KeyEvent.VK_LEFT)  izquierda = false;
        if (codigo == KeyEvent.VK_D || codigo == KeyEvent.VK_RIGHT) derecha   = false;
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // No se utiliza en este ejemplo
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Cada vez que el timer se dispara:
        // 1. Actualizamos estado
        // 2. Redibujamos
        actualizar();
        repaint();
    }
}