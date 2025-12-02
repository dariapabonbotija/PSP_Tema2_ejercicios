package es.studium.ejemplos;

import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.Label;
import java.awt.TextField;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

public class PrincipalBolsa implements WindowListener{
	Frame ventana = new Frame("Bolsa");
	Label lblOro = new Label("Oro");
	TextField txtOro = new TextField(10);
	Label lblPlata = new Label("Plata");
	TextField txtPlata = new TextField(10);
	Label lblPetroleo = new Label("Petróleo");
	TextField txtPetroleo = new TextField(10);
	
	PrincipalBolsa(){
		ventana.setSize(500,100);
		ventana.setLayout(new FlowLayout());
		ventana.add(lblOro);
		txtOro.setEditable(false);
		ventana.add(txtOro);
		ventana.add(lblPlata);
		txtPlata.setEditable(false);
		ventana.add(txtPlata);
		ventana.add(lblPetroleo);
		txtPetroleo.setEditable(false);
		ventana.add(txtPetroleo);
		ventana.addWindowListener(this);
		ventana.setResizable(false);
		ventana.setLocationRelativeTo(null);
		ventana.setVisible(true);
		
		HiloBolsa oro = new HiloBolsa(txtOro, 1743.12); // Valor inicial
		HiloBolsa plata = new HiloBolsa(txtPlata, 22.09);
		HiloBolsa petroleo = new HiloBolsa(txtPetroleo, 78.72);
		
		oro.start();
		plata.start();
		petroleo.start();
	}
	
	public static void main(String[] args){
		new PrincipalBolsa();
	}
	@Override
	public void windowOpened(WindowEvent e){}
	@Override
	public void windowClosing(WindowEvent e){
		System.exit(0);
	}
	@Override
	public void windowClosed(WindowEvent e){}
	@Override
	public void windowIconified(WindowEvent e){}
	@Override
	public void windowDeiconified(WindowEvent e){}
	@Override
	public void windowActivated(WindowEvent e){}
	@Override
	public void windowDeactivated(WindowEvent e){}
}

