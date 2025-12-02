package es.studium.ejercicios;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.util.Random;

import javax.swing.JPanel;

public class PanelBola extends JPanel implements Runnable{

	private static final long serialVersionUID = 1L;
	private int numBolas = 5;
	Thread[] hilosBola;
	Thread hiloBolin; //EJERCICIO 11
	Bola[] bola;
	Bolin bolin; //EJERCICIO 11

	Rectangle salidaArea; //EJERCICIO 12
	boolean perder = false; //EJERCICIO 12
	boolean ganar = false; //EJERCICIO 12

	public PanelBola(){

		hilosBola = new Thread[numBolas];
		hiloBolin = new Thread(this); //EJERCICIO 11
		bolin = new Bolin (200,530, new Color(0,0,0)); //EJERCICIO 11
		bola = new Bola[numBolas];

		// EJERCICIO 12 - DEFINICIÓN DEL ÁREA DE SALIDA
		salidaArea = new Rectangle(50, 0, 400, 50); //EJERCICIO 12

		for (int i=0;i<hilosBola.length;i++){

			hilosBola[i]= new Thread(this);

			Random aleatorio = new Random();
			int velocidad = aleatorio.nextInt(50);
			int posX=aleatorio.nextInt(250)+50;
			int posY=aleatorio.nextInt(300)+50;

			Color color = new Color(aleatorio.nextInt(254),
					aleatorio.nextInt(254), aleatorio.nextInt(254));

			bola[i]= new Bola(posX, posY, velocidad, color);
		}

		for(int i=0; i<hilosBola.length; ++i){
			hilosBola[i].start();
		}

		hiloBolin.start(); //EJERCICIO 11

		setBackground(Color.white);
	}

	public void run(){

		for (int i=0; i<hilosBola.length; ++i){

			while (Thread.currentThread()== hilosBola[i] && !perder){ //EJERCICIO 12

				try{
					Thread.sleep(bola[i].velocidad());
					bola[i].mover();

					if(bolin.hayColision(bola[i])) {
						perder = true;//EJERCICIO 12
					}
				}
				catch (InterruptedException e) {}
				repaint();
			}
		}
	}

	public void paintComponent(Graphics g){

		super.paintComponent(g);

		g.setColor(Color.green.darker()); //EJERCICIO 12
		g.fillRect(salidaArea.x, salidaArea.y, salidaArea.width, salidaArea.height); //EJERCICIO 12
		g.setColor(Color.WHITE); //EJERCICIO 12
		g.setFont(new Font("Arial", Font.BOLD, 24)); //EJERCICIO 12
		g.drawString("SALIDA", salidaArea.x + 150, salidaArea.y + 35); //EJERCICIO 12

		for(int i=0; i<bola.length;++i){
			bola[i].pinta(g);
		}
		bolin.pinta(g); //EJERCICIO 11

		//EJERCICIO 12
		if(perder) {
			String mensaje;
			Color colorFondo;

			if(ganar) {
				mensaje = "¡VICTORIA!";
				colorFondo = new Color (0,150,0,150);
			} else {
				mensaje = "¡HAS PERDIDO!";
				colorFondo = new Color (0,150,0,150);
			}
			Color colorTexto = Color.white;
			g.setColor(colorFondo);
			g.fillRect(0, 200, 500, 100); 
			g.setColor(colorTexto); 
			g.setFont(new Font("Arial", Font.BOLD, 50)); 
			g.drawString(mensaje, 100, 265);
		}

	}

	public void mover(int direccion) { //EJERCICIO 11
		
		// EJERCICIO 12
		if (!perder) { 
			bolin.mover(direccion);

			// EJERCICIO 12
			for(int i=0; i<bola.length; ++i) { 
				if (bolin.hayColision(bola[i])) { 
					perder = true; 
					break; 
				} 
			} 

			// EJERCICIO 12
			if (!perder && bolin.getArea().intersects(salidaArea)) {
				perder = true; 
				ganar = true; 
			} 

			repaint(); //REDIBUJAR DESPUÉS DE CADA MOVIMIENTO
		} 
	}
}
