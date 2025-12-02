package es.studium.ejercicios;

import java.awt.Frame;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

//ESTA CLASE ES LA VENTANA PRINCIPAL (FRAME) Y MANEJA LOS EVENTOS DE LA VENTANA

public class PrincipalRectanguloMovimiento extends Frame implements WindowListener{

private static final long serialVersionUID = 1L;
	
	// INSTANCIA DEL PANEL QUE CONTIENE LA LÓGICA DE DIBUJO Y MOVIMIENTO
	static RectanguloMovimiento rectanguloMovimiento = new RectanguloMovimiento();
	
	// INSTANCIA DEL HILO (THREAD) QUE EJECUTARÁ LA TAREA DEFINIDA EN EL RUNNABLE (rectanguloMovimiento)
	static Thread hilo = new Thread(rectanguloMovimiento);
	
	public PrincipalRectanguloMovimiento(){
		
		// REGISTRA ESTA CLASE COMO ESCUCHADOR DE EVENTOS DE LA VENTANA
		addWindowListener(this);
		
		// CONFIGURACIÓN BÁSICA DE LA VENTANA
		setSize(300,220);
		setResizable(false);
		setVisible(true);
	}
	
	public static void main(String[] args){
		// CREA LA VENTANA PRINCIPAL
		PrincipalRectanguloMovimiento principal = new PrincipalRectanguloMovimiento();
		
		// AÑADE EL PANEL CON EL RECTÁNGULO A LA VENTANA PRINCIPAL
		principal.add(rectanguloMovimiento);
		
		// INICIA EL HILO. ESTO LLAMA AL MÉTODO run() DE RectanguloMovimiento
		hilo.start();
	}
	
	// MÉTODO LLAMADO AL INTENTAR CERRAR LA VENTANA (PULSAR LA X)
	@Override
	public void windowClosing(WindowEvent e)
	{
		// ESTABLECE LA BANDERA 'seguir' A FALSE PARA QUE EL HILO TERMINE SU BUCLE INMEDIATAMENTE
		rectanguloMovimiento.setSeguir(false);
		
		// CIERRA LA APLICACIÓN. ESTO OCURRIRÁ RÁPIDAMENTE, YA QUE EL BUCLE DEL HILO HABRÁ SIDO DETENIDO
		System.exit(0);
	}
	
	// IMPLEMENTACIONES REQUERIDAS POR WindowListener (VACÍAS)
	@Override
	public void windowOpened(WindowEvent e){}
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
