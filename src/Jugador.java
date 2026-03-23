import java.awt.Color;
import java.awt.Graphics;

public class Jugador {
    // Atributos privados encapsulados
    private int x;
    private int y;
    private int ancho;
    private int alto;
    private int velocidad;
    // Color del cuerpo del jugador (permite diferenciar jugador principal del NPC)
    private Color colorCuerpo;

    // Constructor principal con color personalizado
    public Jugador(int x, int y, int ancho, int alto, int velocidad, Color colorCuerpo) {
        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
        this.velocidad = velocidad;
        this.colorCuerpo = colorCuerpo;
    }

    // Constructor de compatibilidad con el código original (mantiene CYAN por defecto)
    public Jugador(int x, int y, int ancho, int alto, int velocidad) {
        this(x, y, ancho, alto, velocidad, Color.CYAN);
    }

    // Método para mover al jugador
    public void mover(int dx, int dy) {
        x += dx;
        y += dy;
    }

    // Método para dibujar al jugador con el color y tamaño asignados
    public void dibujar(Graphics g) {
        // Cuerpo principal con el color personalizado
        g.setColor(colorCuerpo);
        g.fillRect(x, y, ancho, alto);
        // Borde blanco
        g.setColor(Color.WHITE);
        g.drawRect(x, y, ancho, alto);
        // Marca frontal para distinguir orientación (escala con el tamaño)
        g.setColor(Color.RED);
        int marcaX = x + ancho / 4;
        int marcaY = y + (int)(alto * 0.15);
        int marcaAncho = ancho / 4;
        int marcaAlto = Math.max(4, alto / 8);
        g.fillRect(marcaX, marcaY, marcaAncho, marcaAlto);
    }

    // Getters y setters para acceder y modificar los atributos de forma controlada
    public int getX() {
        return x;
    }
    public void setX(int x) {
        this.x = x;
    }
    public int getY() {
        return y;
    }
    public void setY(int y) {
        this.y = y;
    }
    public int getAncho() {
        return ancho;
    }
    public void setAncho(int ancho) {
        this.ancho = ancho;
    }
    public int getAlto() {
        return alto;
    }
    public void setAlto(int alto) {
        this.alto = alto;
    }
    public int getVelocidad() {
        return velocidad;
    }
    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }
    public Color getColorCuerpo() {
        return colorCuerpo;
    }
    public void setColorCuerpo(Color colorCuerpo) {
        this.colorCuerpo = colorCuerpo;
    }
}