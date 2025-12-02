package es.studium.ejercicios;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.util.Random;

public class Bola {
	private int x, y;
	private int velocidad;
	private Color color;
	
	Random aleatorio = new Random();
	
	public Bola(int xx, int yy, int v, Color c){
		this.x = xx;
		this.y = yy;
		this.velocidad = v;
		this.color = c;
	}
	
	public int velocidad(){
		// Sleep en milisegundos
		return velocidad;
	}
	
	public Rectangle getArea() { //EJERCICIO 12
		return new Rectangle(x,y, 50, 50);
	}
	
	public void mover(){
		
		switch(aleatorio.nextInt(4)){
		case 0:
			if(x<450-50) //EJERCICIO 12 - LÍMITE PDERECHA
				x++;
			break;
		case 1:
			if(y<550-50) //EJERCICIO 12 - LÍMITE POR ABAJO
				y++;
			break;
		case 2:
			if(x>0)
				x--;
			break;
		case 3:
			if(y>0)
				y--;
			break;
		}
	}
	
	public void pinta(Graphics g){
		
		Graphics2D g2d = (Graphics2D)g;
		g2d.setColor(color);
		g2d.fillOval(x, y, 50, 50);
	}
}
