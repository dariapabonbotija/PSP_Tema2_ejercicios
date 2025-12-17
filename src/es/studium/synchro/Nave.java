package es.studium.synchro;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Panel;
import java.awt.Toolkit;

public class Nave extends Panel {
	private static final long serialVersionUID = 1L;
	private int x, y;
	private int dsx, dsy, v; // DESPLAZAMIENTOS Y TIEMPO DE PAUSA (SLEEP)
	private int tx = 10; // MARGEN X
	private int ty = 10; // MARGEN Y DE LA IMAGEN
	private Image image;
	private Toolkit herramienta;

	public Nave(int x, int y, int dsx, int dsy, int v) {
		this.x = x;
		this.y = y;
		this.dsx = dsx;
		this.dsy = dsy;
		this.v = v;
		herramienta = Toolkit.getDefaultToolkit();
		// CARGA DE LA IMAGEN DESDE LA RUTA ESPECIFICADA
		image = herramienta.getImage("images\\nave.png");
	}

	public int velocidad() {
		// SLEEP EN MILISEGUNDOS
		return v;
	}

	public void mover() {
		x = x + dsx;
		y = y + dsy;

		// COMPROBACIÓN DE SI LLEGA A LOS MÁRGENES LATERALES
		if (x >= 450 - tx || x <= tx) {
			dsx = -dsx;
		}

		// COMPROBACIÓN DE SI LLEGA A LOS MÁRGENES SUPERIOR O INFERIOR
		if (y >= 500 - ty || y <= ty) {
			dsy = -dsy;
		}
	}

	public void pinta(Graphics g) {
		Graphics2D g2d = (Graphics2D) g;
		// DIBUJA LA IMAGEN EN LAS COORDENADAS ACTUALES
		g2d.drawImage(this.image, x, y, null);
	}
}