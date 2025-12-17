package es.studium.synchro;

import java.awt.Graphics;
import java.util.Random;
import javax.swing.JPanel;

public class PanelNave extends JPanel implements Runnable {
	private static final long serialVersionUID = 1L;
	private int numNaves = 3;
	private Thread[] hilosNave;
	private Nave[] nave;

	public PanelNave() {
		hilosNave = new Thread[numNaves]; // CREO TRES HILOS
		nave = new Nave[numNaves];

		for (int i = 0; i < hilosNave.length; i++) {
			hilosNave[i] = new Thread(this);
			hilosNave[i].setName("Hilo Nave-" + i);

			// GENERACIÓN DE VALORES ALEATORIOS PARA POSICIÓN Y VELOCIDAD
			Random rand = new Random();
			int velocidad = rand.nextInt(50);
			int posX = rand.nextInt(100) + 30;
			int posY = rand.nextInt(100) + 30;
			int dX = rand.nextInt(3) + 1;
			int dY = rand.nextInt(3) + 1;

			// INICIALIZACIÓN DE CADA OBJETO NAVE
			nave[i] = new Nave(posX, posY, dX, dY, velocidad);
		}

		// LANZAMIENTO DE LOS HILOS
		for (int i = 0; i < hilosNave.length; ++i) {
			hilosNave[i].start();
		}
	}

	public void run() {
		// LÓGICA DE CONTROL PARA QUE CADA HILO GESTIONE SU NAVE CORRESPONDIENTE
		for (int i = 0; i < hilosNave.length; ++i) {
			while (Thread.currentThread() == hilosNave[i]) {
				try {
					// CADA HILO ESPERA EL TIEMPO DEFINIDO POR LA VELOCIDAD DE SU NAVE
					Thread.sleep(nave[i].velocidad());
					// ACTUALIZACIÓN DE LA POSICIÓN DE LA NAVE
					nave[i].mover();
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
				// SOLICITUD DE REPINTO DE LA INTERFAZ GRÁFICA
				repaint();
			}
		}
	}

	@Override
	public void paintComponent(Graphics g) {
		super.paintComponent(g);
		// DIBUJO DE TODAS LAS NAVES EN EL PANEL
		for (int i = 0; i < nave.length; ++i) {
			nave[i].pinta(g);
		}
	}
}
