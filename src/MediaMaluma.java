import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.ImageIcon;
import java.awt.Color;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class MediaMaluma extends JDialog implements ActionListener {

	private final JPanel contentPanel = new JPanel();
	private JLabel lblMediasDeMaluma;
	private JLabel lblNewLabel;
	private JLabel lblPrecio;
	private JLabel lblcantidadMaluma;
	private JTextField txtcantidadMaluma; //<--txtC
	private JLabel lblDescuento;
	private JTextField txtDescuentoMaluma; //<---txtD
	private JTextArea txtSalidaMaluma; //<--txtS
	private JButton btnProcesar;
	private JTextField txtPrecioMaluma; // <--txtP
	private JButton btnLimpiar;
	private JButton btnBoleta;
	private JButton btnSeguirComprando;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			MediaMaluma dialog = new MediaMaluma();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public MediaMaluma() {
		setTitle("Medias de Maluma");
		setBounds(100, 100, 900, 500);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		lblMediasDeMaluma = new JLabel("Medias de Maluma");
		lblMediasDeMaluma.setFont(new Font("Rockwell", Font.PLAIN, 30));
		lblMediasDeMaluma.setBounds(304, 36, 328, 56);
		contentPanel.add(lblMediasDeMaluma);
		
		lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon(MediaMaluma.class.getResource("/img/media3.png")));
		lblNewLabel.setBounds(73, 97, 160, 160);
		contentPanel.add(lblNewLabel);
		
		lblPrecio = new JLabel("Precio:");
		lblPrecio.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblPrecio.setBounds(288, 131, 60, 14);
		contentPanel.add(lblPrecio);
		
		lblcantidadMaluma = new JLabel("Cantidad:");
		lblcantidadMaluma.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblcantidadMaluma.setBounds(288, 189, 86, 14);
		contentPanel.add(lblcantidadMaluma);
		
		txtcantidadMaluma = new JTextField();
		txtcantidadMaluma.setBounds(382, 188, 86, 20);
		contentPanel.add(txtcantidadMaluma);
		txtcantidadMaluma.setColumns(10);
		
		lblDescuento = new JLabel("Descuento:");
		lblDescuento.setFont(new Font("Tahoma", Font.PLAIN, 15));
		lblDescuento.setBounds(288, 243, 86, 14);
		contentPanel.add(lblDescuento);
		
		txtDescuentoMaluma = new JTextField();
		txtDescuentoMaluma.setEditable(false);
		txtDescuentoMaluma.setBounds(382, 237, 86, 20);
		contentPanel.add(txtDescuentoMaluma);
		txtDescuentoMaluma.setColumns(10);
		
		txtSalidaMaluma = new JTextArea();
		txtSalidaMaluma.setBounds(496, 259, 260, 130);
		contentPanel.add(txtSalidaMaluma);
		
		btnProcesar = new JButton("Procesar");
		btnProcesar.setIcon(new ImageIcon(MediaMaluma.class.getResource("/img/Check.jpg")));
		btnProcesar.addActionListener(this);
		btnProcesar.setFont(new Font("Rockwell", Font.PLAIN, 14));
		btnProcesar.setBounds(535, 142, 120, 25);
		contentPanel.add(btnProcesar);
		
		txtPrecioMaluma = new JTextField();
		txtPrecioMaluma.setForeground(new Color(51, 102, 153));
		txtPrecioMaluma.setEditable(false);
		txtPrecioMaluma.setFont(new Font("Rockwell", Font.PLAIN, 15));
		txtPrecioMaluma.setBounds(382, 125, 86, 20);
		contentPanel.add(txtPrecioMaluma);
		txtPrecioMaluma.setColumns(10);
		
		btnLimpiar = new JButton("Limpiar");
		btnLimpiar.setIcon(new ImageIcon(MediaMaluma.class.getResource("/img/Limpiar.jpg")));
		btnLimpiar.setFont(new Font("Rockwell", Font.PLAIN, 15));
		btnLimpiar.addActionListener(this);
		btnLimpiar.setBounds(535, 187, 120, 25);
		contentPanel.add(btnLimpiar);
		
		btnBoleta = new JButton("Boleta final");
		btnBoleta.setIcon(new ImageIcon(MediaMaluma.class.getResource("/img/boleto16.png")));
		btnBoleta.setFont(new Font("Rockwell", Font.PLAIN, 14));
		btnBoleta.addActionListener(this);
		btnBoleta.setBounds(352, 411, 150, 24);
		contentPanel.add(btnBoleta);
		
		btnSeguirComprando = new JButton("Seguir Comprando");
		btnSeguirComprando.setIcon(new ImageIcon(MediaMaluma.class.getResource("/img/shopping-cart 14.png")));
		btnSeguirComprando.addActionListener(this);
		btnSeguirComprando.setFont(new Font("Rockwell", Font.PLAIN, 14));
		btnSeguirComprando.setBounds(574, 411, 186, 24);
		contentPanel.add(btnSeguirComprando);
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnSeguirComprando) {
			actionPerformedBtnSeguirComprando(e);
		}
		if (e.getSource() == btnLimpiar) {
			actionPerformedBtnLimpiar1(e);
		}
		if (e.getSource() == btnBoleta) {
			actionPerformedBtnBoleta(e);
		}
		if (e.getSource() == btnProcesar) {
			actionPerformedBtnProcesar(e);
		}
	}
	protected void actionPerformedBtnProcesar(ActionEvent e) {
		//VARIABLES
		int cantidadMaluma;
		double precio=20.0, descuentoMaluma, importeMaluma, totalMaluma;
		
		//DATOS
		cantidadMaluma = Integer.parseInt(txtcantidadMaluma.getText());
		
		//---------PROCESO----------
		importeMaluma = precio * cantidadMaluma;
		
		//Cantidad
		if (cantidadMaluma >= 10)
			descuentoMaluma = importeMaluma * 0.3;
		else if (cantidadMaluma >= 8)
			descuentoMaluma = importeMaluma * 0.15;
		else if (cantidadMaluma >= 4)
			descuentoMaluma = importeMaluma * 0.1;
		else 
			descuentoMaluma = 0;
		
		
		totalMaluma = importeMaluma - descuentoMaluma;
		
		
		//LIMPIAR decimales (Redondear)
		totalMaluma = Math.round(totalMaluma * 100.0) / 100.0;
		
		//------------SALIDA-----------
		
		txtDescuentoMaluma.setText("" + descuentoMaluma);
		txtPrecioMaluma.setText("" +precio);
		
		txtSalidaMaluma.setText("--*--*--*--DATOS DE COMPRA--*--*--*--");
		txtSalidaMaluma.append("\nTotal a pagar: " + totalMaluma);
		txtSalidaMaluma.append("\nEl importe de compra es:" +importeMaluma);
		
		
		//BOLETA FINAL - GLOBALES
		Globales.acumuladoTotal = Globales.acumuladoTotal + totalMaluma;
		Globales.listaProductos = Globales.listaProductos
		        + "Media de Maluma | Cant: " + cantidadMaluma
		        + " | Total: S/." + totalMaluma + "\n";
		Globales.contadorItems = Globales.contadorItems + cantidadMaluma;
	}
	
	protected void actionPerformedBtnBoleta(ActionEvent e) {
		FormularioBoleta fBoleta = new FormularioBoleta();
	    fBoleta.setVisible(true);
	    this.dispose();
	}
	
	//BOTÓN LIMPIAR 
	protected void actionPerformedBtnLimpiar1(ActionEvent e) {
		    txtcantidadMaluma.setText("");
		    txtPrecioMaluma.setText("");
		    txtDescuentoMaluma.setText("");
		    txtSalidaMaluma.setText("");
		}
	
	protected void actionPerformedBtnLimpiar(ActionEvent e) {
	    txtcantidadMaluma.setText("");
	    txtPrecioMaluma.setText("");
	    txtDescuentoMaluma.setText("");
	    txtSalidaMaluma.setText("");
	}

	protected void actionPerformedBtnIrABoleta(ActionEvent e) {
	    FormularioBoleta fBoleta = new FormularioBoleta();
	    fBoleta.setVisible(true);
	    this.dispose();
	}
	
	//BOTÓN - SEGUIR COMPRANDO
	protected void actionPerformedBtnSeguirComprando(ActionEvent e) {
		FormularioTiendaRopa fTiendaRopa = new FormularioTiendaRopa();
	    fTiendaRopa.setVisible(true);
	    this.dispose();
	}
}
