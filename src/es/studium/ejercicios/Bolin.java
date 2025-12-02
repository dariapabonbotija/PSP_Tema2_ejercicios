package es.studium.ejercicios;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;

public class Bolin {
	private int x, y;
	private Color color;
	int tamano = 25; //EJERCICIO 12
	
	public Bolin(int xx, int yy, Color c){
		this.x = xx;
		this.y = yy;
		this.color = c;
	}
	
	// EJERCICIO 12
	public Rectangle getArea() { //EJERCICIO 12
			return new Rectangle(x, y, tamano, tamano);
		}
		
	public int getX() { //EJERCICIO 12
		return x;
	}
	public int getY() { //EJERCICIO 12
		return y;
	}
	
	//EJERCICIO 12 - MÉTODO PARA COMPROBAR SI HA COLISIONADO CON UNA BOLA
	 public boolean hayColision(Bola otraBola) {
		 return getArea().intersects(otraBola.getArea());
	 }
	
	public void mover(int direccion){
		
		switch(direccion){
		case 0:
			if(x<450-tamano)
				x++;
			break;
		case 1:
			if(y<550-tamano)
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
		g2d.fillOval(x, y, 25, 25);
	}


}
