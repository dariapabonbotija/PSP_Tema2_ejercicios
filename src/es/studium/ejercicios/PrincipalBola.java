package es.studium.ejercicios;

import java.awt.event.KeyEvent; //EJERCICIO 11
import java.awt.event.KeyListener; //EJERCICIO 11

import javax.swing.JFrame;

public class PrincipalBola extends JFrame implements KeyListener{
	private static final long serialVersionUID = 1L;
	
	static PanelBola panel = new PanelBola(); //EJERCICIO 11
	
	public PrincipalBola(){
		super();
	}
	
	public static void main(String args[]){
		
		PrincipalBola f = new PrincipalBola(); 
		
		f.addKeyListener(f); //EJERCICIO 11
		
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.setTitle("Bolas");
		f.setContentPane(panel); //EJERCICIO 11
		f.setSize(500, 600);
		f.setVisible(true);
	}

	@Override
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void keyPressed(KeyEvent e) { //EJERCICIO 11
		
		int tecla = e.getKeyCode();
		
		switch(tecla) {
		case 37:
			panel.mover(2);
			break;
		case 38:
			panel.mover(3);
			break;
		case 39:
			panel.mover(0);
			break;
		case 40:
			panel.mover(1);
			break;
		}	
		
	}

	@Override
	public void keyReleased(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}
}

