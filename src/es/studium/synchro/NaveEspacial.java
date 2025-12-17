package es.studium.synchro;

import javax.swing.JFrame;

public class NaveEspacial extends JFrame {
	private static final long serialVersionUID = 1L;

	public NaveEspacial() {
		initComponents();
	}

	private void initComponents() {
		// CONFIGURACIÓN POR DEFECTO DE LA VENTANA
		setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
		setBackground(new java.awt.Color(255, 255, 255));

		// CONFIGURACIÓN DEL DISEÑO DE LA INTERFAZ
		javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
		getContentPane().setLayout(layout);

		// DEFINICIÓN DE LOS GRUPOS HORIZONTALES
		layout.setHorizontalGroup(
				layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addGap(0, 400, Short.MAX_VALUE)
				);

		// DEFINICIÓN DE LOS GRUPOS VERTICALES
		layout.setVerticalGroup(
				layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
				.addGap(0, 300, Short.MAX_VALUE)
				);

		pack();
	}

	public static void main(String args[]) {
		// BLOQUE PARA ESTABLECER EL LOOK AND FEEL NIMBUS
		try {
			for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
				if ("Nimbus".equals(info.getName())) {
					javax.swing.UIManager.setLookAndFeel(info.getClassName());
					break;
				}
			}
		} 
		catch (ClassNotFoundException ex) {
			System.out.println(ex.getMessage());
		} 
		catch (InstantiationException ex) {
			System.out.println(ex.getMessage());
		} 
		catch (IllegalAccessException ex) {
			System.out.println(ex.getMessage());
		} 
		catch (javax.swing.UnsupportedLookAndFeelException ex) {
			System.out.println(ex.getMessage());
		}

		// CREACIÓN Y CONFIGURACIÓN DE LA INSTANCIA DE LA VENTANA
		NaveEspacial f = new NaveEspacial();
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.setTitle("Naves Espaciales");

		// ASIGNACIÓN DEL PANEL DE NAVES AL CONTENEDOR PRINCIPAL
		f.setContentPane(new PanelNave());
		f.setSize(480, 560);
		f.setVisible(true);
	}
}
