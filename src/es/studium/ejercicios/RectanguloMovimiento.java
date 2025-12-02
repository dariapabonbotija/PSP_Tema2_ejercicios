package es.studium.ejercicios;

import java.awt.Graphics;
import java.awt.Panel;

//ESTA CLASE ES UN PANEL DONDE SE DIBUJA EL RECTÁNGULO
//ADEMÁS, IMPLEMENTA RUNNABLE PARA DEFINIR LA LÓGICA DE MOVIMIENTO
public class RectanguloMovimiento extends Panel implements Runnable
{
	private static final long serialVersionUID = 1L;
	
	// COORDENADAS INICIALES DEL RECTÁNGULO
	int x, y;
	
	// BANDERA (FLAG) PARA CONTROLAR LA EJECUCIÓN DEL BUCLE DE MOVIMIENTO
	volatile boolean seguir = true; 

	public RectanguloMovimiento() {
		// CONSTRUCTOR VACÍO. LA INICIALIZACIÓN DE X E Y SE HACE EN run()
	}
	
	@Override
	public void run()
	{
		// INICIALIZACIÓN DE COORDENADAS AL INICIAR EL HILO
		x = 50;
		y = 50;
		
		// HACEMOS VISIBLE EL PANEL DONDE SE DIBUJARÁ
		setVisible(true);
		
		// BUCLE QUE DURA 50 ITERACIONES PARA MOVER EL RECTÁNGULO
		for(int i = 0; i < 50; i++)
		{
			// VERIFICAMOS LA BANDERA 'seguir' ANTES DE CONTINUAR
			if(seguir)
			{
				try
				{
					// PAUSA EL HILO DURANTE 1000 MILISEGUNDOS (1 SEGUNDO)
					Thread.sleep(1000);
				}
				catch (InterruptedException e){
					// SI EL HILO SE INTERRUMPE (POR CIERRE, ETC.), SIMPLEMENTE CONTINÚA
				}
				
				// SOLICITA AL SISTEMA QUE VUELVA A DIBUJAR EL PANEL (LLAMA A paint())
				repaint();
			} else {
				// SI 'seguir' ES FALSE (PORQUE SE PULSÓ LA X), SALIMOS DEL BUCLE INMEDIATAMENTE
				break; 
			}
		}
	}
	
	// MÉTODO LLAMADO AUTOMÁTICAMENTE CUANDO SE INVOCA repaint()
	public void paint(Graphics g)	
	{
		// DIBUJA EL RECTÁNGULO EN LAS COORDENADAS ACTUALES
		g.drawRect(x, y, 25, 25);
		
		// ACTUALIZA LAS COORDENADAS PARA LA PRÓXIMA PINTADA (MOVIMIENTO DIAGONAL)
		x++;
		y++;
	}
	
	// MÉTODO PARA MODIFICAR LA BANDERA 'seguir' DESDE LA CLASE PrincipalRectangulo
	public void setSeguir(boolean seguir)
	{
		this.seguir = seguir;
	}
}
