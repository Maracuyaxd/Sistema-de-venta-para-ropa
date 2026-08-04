import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextArea;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class FormularioBoleta extends JFrame implements ActionListener {

	private JPanel contentPane;
	private JTextArea txtBoleta;
	private JButton btnVerDetalle;
	private JButton btnNewButton;
	private JButton btnNewButton_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FormularioBoleta frame = new FormularioBoleta();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public FormularioBoleta() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 726, 481);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		txtBoleta = new JTextArea();
		txtBoleta.setBounds(10, 148, 690, 283);
		contentPane.add(txtBoleta);
		
		btnVerDetalle = new JButton("Ver Detalle de la Boleta Final");
		btnVerDetalle.addActionListener(this);
		btnVerDetalle.setBounds(441, 114, 259, 23);
		contentPane.add(btnVerDetalle);
		
		btnNewButton = new JButton("Cerrar todo");
		btnNewButton.addActionListener(this);
		btnNewButton.setBounds(441, 11, 259, 23);
		contentPane.add(btnNewButton);
		
		btnNewButton_1 = new JButton("Ir a la ventana principal");
		btnNewButton_1.addActionListener(this);
		btnNewButton_1.setBounds(441, 60, 259, 23);
		contentPane.add(btnNewButton_1);
	}
	public void actionPerformed(ActionEvent arg0) {
		if (arg0.getSource() == btnNewButton_1) {
			actionPerformedBtnNewButton_1(arg0);
		}
		if (arg0.getSource() == btnNewButton) {
			actionPerformedBtnNewButton(arg0);
		}
		if (arg0.getSource() == btnVerDetalle) {
			actionPerformedBtnVerDetalle(arg0);
		}
	}
	protected void actionPerformedBtnVerDetalle(ActionEvent arg0) {
		// Así llenamos la boleta con lo que guardamos en la clase Globales
		txtBoleta.setText("********** BOLETA DE VENTA **********\n");
		txtBoleta.append("Tienda de Ropa\n");
		txtBoleta.append("-------------------------------------\n");
		txtBoleta.append(Globales.listaProductos); 
		txtBoleta.append("-------------------------------------\n");
		txtBoleta.append("CANTIDAD DE PRENDAS: " + Globales.contadorItems + "\n");
		txtBoleta.append("TOTAL FINAL A PAGAR: S/. " + Globales.acumuladoTotal + "\n");
	}
	protected void actionPerformedBtnNewButton(ActionEvent arg0) {
		System.exit(0);
	}
	protected void actionPerformedBtnNewButton_1(ActionEvent arg0) {
		FormularioTiendaRopa FTiendaRopa = new FormularioTiendaRopa();
		FTiendaRopa.setVisible(true);
		this.dispose();
	}
}
