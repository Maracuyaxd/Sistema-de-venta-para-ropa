import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Color;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JToggleButton;
import javax.swing.JTextArea;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.DefaultComboBoxModel;

public class FormularioCasaca extends JFrame implements ActionListener {

	private JPanel contentPane;
	private JLabel lblVentaDeCasacas;
	private JLabel lblPrecioCasaca;
	private JLabel lblCasacas;
	private JComboBox cboCasacas;
	private JTextField txtPrecioCasaca;
	private JTextField txtCantidadCasaca;
	private JLabel lblCantidad;
	private JTextArea txtSC;
	private JButton btnProcesar;
	private JLabel lblCasacaImg;
	private JLabel lblDescuentoAplicado;
	private JTextField txtDescuentoCasaca;
	private JButton btnIrALa;
	private JButton btnSeguirComprando;
	private JButton txtLimpiarAña;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FormularioCasaca frame = new FormularioCasaca();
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
	public FormularioCasaca() {
		setTitle("Venta de Casaca");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 880, 700);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		lblVentaDeCasacas = new JLabel("Venta de Casacas");
		lblVentaDeCasacas.setForeground(new Color(75, 0, 130));
		lblVentaDeCasacas.setFont(new Font("Rage Italic", Font.BOLD, 60));
		lblVentaDeCasacas.setBounds(255, 24, 435, 70);
		contentPane.add(lblVentaDeCasacas);
		
		lblPrecioCasaca = new JLabel("Precio de casacas:");
		lblPrecioCasaca.setFont(new Font("Rockwell", Font.PLAIN, 14));
		lblPrecioCasaca.setBounds(420, 152, 136, 14);
		contentPane.add(lblPrecioCasaca);
		
		lblCasacas = new JLabel("Casacas:");
		lblCasacas.setFont(new Font("Rockwell", Font.PLAIN, 14));
		lblCasacas.setBounds(37, 152, 59, 14);
		contentPane.add(lblCasacas);
		
		cboCasacas = new JComboBox();
		cboCasacas.setFont(new Font("Rockwell", Font.PLAIN, 14));
		cboCasacas.addActionListener(this);
		cboCasacas.setModel(new DefaultComboBoxModel(new String[] {"Casaca", "Casaca Adidas", "Casaca Puma", "Casaca Caterpillar", "Casaca Columbia"}));
		cboCasacas.setBounds(167, 149, 145, 20);
		contentPane.add(cboCasacas);
		
		txtPrecioCasaca = new JTextField();
		txtPrecioCasaca.setFont(new Font("Rockwell", Font.PLAIN, 14));
		txtPrecioCasaca.setForeground(new Color(102, 0, 153));
		txtPrecioCasaca.setEditable(false);
		txtPrecioCasaca.setBounds(588, 150, 86, 20);
		contentPane.add(txtPrecioCasaca);
		txtPrecioCasaca.setColumns(10);
		
		txtCantidadCasaca = new JTextField();
		txtCantidadCasaca.setFont(new Font("Rockwell", Font.PLAIN, 14));
		txtCantidadCasaca.setBounds(226, 281, 86, 20);
		contentPane.add(txtCantidadCasaca);
		txtCantidadCasaca.setColumns(10);
		
		lblCantidad = new JLabel("Cantidad de casacas:");
		lblCantidad.setFont(new Font("Rockwell", Font.PLAIN, 14));
		lblCantidad.setBounds(37, 284, 162, 14);
		contentPane.add(lblCantidad);
		
		txtSC = new JTextArea();
		txtSC.setBounds(62, 444, 250, 190);
		contentPane.add(txtSC);
		
		btnProcesar = new JButton("Procesar");
		btnProcesar.setFont(new Font("Corbel", Font.PLAIN, 14));
		btnProcesar.setIcon(new ImageIcon(FormularioCasaca.class.getResource("/img/Check.jpg")));
		btnProcesar.addActionListener(this);
		btnProcesar.setBounds(62, 328, 110, 23);
		contentPane.add(btnProcesar);
		
		lblCasacaImg = new JLabel("");
		lblCasacaImg.setIcon(new ImageIcon(FormularioCasaca.class.getResource("/img/Ventas de Casacas.jpg")));
		lblCasacaImg.setBounds(367, 213, 453, 314);
		contentPane.add(lblCasacaImg);
		
		lblDescuentoAplicado = new JLabel("Descuento aplicado:");
		lblDescuentoAplicado.setFont(new Font("Rockwell", Font.BOLD, 14));
		lblDescuentoAplicado.setBounds(109, 375, 162, 14);
		contentPane.add(lblDescuentoAplicado);
		
		txtDescuentoCasaca = new JTextField();
		txtDescuentoCasaca.setFont(new Font("Rockwell", Font.PLAIN, 14));
		txtDescuentoCasaca.setEditable(false);
		txtDescuentoCasaca.setBounds(104, 400, 153, 20);
		contentPane.add(txtDescuentoCasaca);
		txtDescuentoCasaca.setColumns(10);
		
		btnIrALa = new JButton("Ir a la boleta final");
		btnIrALa.setFont(new Font("Corbel", Font.PLAIN, 14));
		btnIrALa.setIcon(new ImageIcon(FormularioCasaca.class.getResource("/img/boleto16.png")));
		btnIrALa.addActionListener(this);
		btnIrALa.setBounds(645, 553, 175, 23);
		contentPane.add(btnIrALa);
		
		btnSeguirComprando = new JButton("Seguir comprando");
		btnSeguirComprando.setFont(new Font("Corbel", Font.PLAIN, 14));
		btnSeguirComprando.setIcon(new ImageIcon(FormularioCasaca.class.getResource("/img/shopping-cart 14.png")));
		btnSeguirComprando.addActionListener(this);
		btnSeguirComprando.setBounds(427, 553, 171, 23);
		contentPane.add(btnSeguirComprando);
		
		txtLimpiarAña = new JButton("Limpiar");
		txtLimpiarAña.setFont(new Font("Corbel", Font.PLAIN, 14));
		txtLimpiarAña.setIcon(new ImageIcon(FormularioCasaca.class.getResource("/img/Limpiar.jpg")));
		txtLimpiarAña.addActionListener(this);
		txtLimpiarAña.setBounds(202, 328, 110, 23);
		contentPane.add(txtLimpiarAña);
		
		lblColorDeCasaca = new JLabel("Color de Casaca:");
		lblColorDeCasaca.setFont(new Font("Rockwell", Font.PLAIN, 14));
		lblColorDeCasaca.setBounds(37, 199, 118, 14);
		contentPane.add(lblColorDeCasaca);
		
		lblTallaDeCasaca = new JLabel("Talla de Casaca:");
		lblTallaDeCasaca.setFont(new Font("Rockwell", Font.PLAIN, 14));
		lblTallaDeCasaca.setBounds(37, 242, 128, 14);
		contentPane.add(lblTallaDeCasaca);
		
		cboColorC = new JComboBox();
		cboColorC.setFont(new Font("Rockwell", Font.PLAIN, 14));
		cboColorC.setModel(new DefaultComboBoxModel(new String[] {"Color", "Negro", "Verde", "Azul", "Naranja"}));
		cboColorC.setBounds(226, 196, 86, 22);
		contentPane.add(cboColorC);
		
		cboTallaC = new JComboBox();
		cboTallaC.setFont(new Font("Rockwell", Font.PLAIN, 14));
		cboTallaC.setModel(new DefaultComboBoxModel(new String[] {"Talla", "XS", "S", "M", "L", "XL"}));
		cboTallaC.setBounds(226, 239, 86, 20);
		contentPane.add(cboTallaC);
	}
	public void actionPerformed(ActionEvent arg0) {
		if (arg0.getSource() == txtLimpiarAña) {
			actionPerformedTxtLimpiarAña(arg0);
		}
		if (arg0.getSource() == btnSeguirComprando) {
			actionPerformedBtnSeguirComprando(arg0);
		}
		if (arg0.getSource() == btnIrALa) {
			actionPerformedBtnIrALa(arg0);
		}
		if (arg0.getSource() == cboCasacas) {
			actionPerformedCboCasacas(arg0);
		}
		if (arg0.getSource() == btnProcesar) {
			actionPerformedBtnProcesar(arg0);
		}
	}
	
	//VARIABLES
	int CantidadCasaca, Casaca, ColorC, TallaC;
	
	double IC_Casaca, ID_Casaca, IP_Casaca, Precio, resultadoLimpioP;
	
	String RopaCa, MarcaC, resultadoLimpioD, ColorCasaca, TallaCasaca;
	
	
	private JLabel lblColorDeCasaca;
	private JLabel lblTallaDeCasaca;
	private JComboBox cboColorC;
	private JComboBox cboTallaC;
	protected void actionPerformedBtnProcesar(ActionEvent arg0) {
		
		//MÉTODOS
		LeerCantidadCasaca();
		LeerCasaca();
		
		LeerColorC();
		LeerTallaC();
		
		SacarColor();
		SacarTalla();
		
		SacarMarca();
		SacarIC();
		SacarID();
		SacarIP();
		MostrarDatos();
	}
	
	void MostrarDatos() {
		// Sumamos al total global
		
		Globales.acumuladoTotal = Globales.acumuladoTotal + resultadoLimpioP;

		// Anotamos qué se compró para la boleta
				
		Globales.listaProductos = Globales.listaProductos + "Marca de Casaca: " + MarcaC + " "
				+ "| Talla: " + TallaCasaca + " | Color: " + ColorCasaca +
				" | Cantidad: " + CantidadCasaca + " | Total: S/." + resultadoLimpioP + "\n";

		// Contamos un item más de cantidad de lo comprado
		
		Globales.contadorItems = Globales.contadorItems + CantidadCasaca;

		txtSC.setText("Producto añadido. Total en carrito: S/." + Globales.acumuladoTotal);
		txtSC.setText("BOLETA DE COMPRA");
		txtSC.append("\nEl importe de compra fue de: " + IC_Casaca);
		txtSC.append("\nLa cantidad de casacas fue de: " + CantidadCasaca);
		txtSC.append("\nEl resto del descuento fue de: " + resultadoLimpioD);
		txtSC.append("\nEl precio total a pagar es de: " + resultadoLimpioP);
	}

	void SacarIP() {
		IP_Casaca = IC_Casaca - ID_Casaca;
		
		resultadoLimpioD = String.format("%.2f", ID_Casaca);
		// Esto multiplica por 100, redondea al entero más cercano y vuelve a dividir
		resultadoLimpioP = Math.round(IP_Casaca * 100.0) / 100.0;
	}
	 
	/*
	int CantidadCasaca, Casaca, ColorC, TallaC;
	
	double IC_Casaca, ID_Casaca, IP_Casaca, Precio, resultadoLimpioP;
	
	String RopaCa, MarcaC, resultadoLimpioD, ColorCasaca, TallaCasaca;
	*/
	
	void SacarID() {
		if (CantidadCasaca >= 10){
			ID_Casaca = IC_Casaca * 0.10;
			txtDescuentoCasaca.setText("Hay descuento del 10%");
		}
		else if (CantidadCasaca >= 5  &&  CantidadCasaca < 10){
			ID_Casaca = IC_Casaca * 0.05;
			txtDescuentoCasaca.setText("Hay descuento del 5%");
		}
		else if (CantidadCasaca >= 3  &&  CantidadCasaca < 5){
			ID_Casaca = IC_Casaca * 0.03;
			txtDescuentoCasaca.setText("Hay descuento del 3%");
		}
		else if (CantidadCasaca >= 1  &&  CantidadCasaca < 3){
			txtDescuentoCasaca.setText("No hay descuento");
			ID_Casaca = 0;
		}
		else {
			ID_Casaca = IC_Casaca * 0;
		}
	}

	void SacarIC() {
		switch (Casaca){
		case 0:
			Precio = 120.0;
			break;
		case 1:
			Precio = 180.0;
			break;
		case 2:
			Precio = 220.0;
			break;
		case 3: 
			Precio = 200.0;
			break;
		default:
			Precio = 0.0;
		}
		
		IC_Casaca = Precio * CantidadCasaca;
	}

	void SacarTalla() {
		switch (TallaC){
		case 0:
			TallaCasaca = "No escogió talla.";
			break;
		case 1:
			TallaCasaca = "XS";
			break;
		case 2:
			TallaCasaca = "S";
			break;
		case 3:
			TallaCasaca= "M";
			break;
		case 4: 
			TallaCasaca = "L";
			break;
		case 5: 
			TallaCasaca = "XL";
			break;
		default:
			TallaCasaca = "Nada.";
		}
		
	}

	void SacarColor() {
		switch (ColorC){
		case 0:
			ColorCasaca = "No escogió color.";
			break;
		case 1:
			ColorCasaca = "Negro";
			break;
		case 2:
			ColorCasaca = "Verde";
			break;
		case 3:
			ColorCasaca = "Azul";
			break;
		case 4: 
			ColorCasaca = "Naranja";
			break;
		default:
			ColorCasaca = "Nada.";
		}
	}

	void SacarMarca() {
		switch (Casaca){
		case 0:
			MarcaC = "No escogió marca.";
			break;
		case 1:
			MarcaC = "Adidas";
			break;
		case 2:
			MarcaC = "Puma";
			break;
		case 3:
			MarcaC = "Caterpillar";
			break;
		case 4: 
			MarcaC = "Columbia";
			break;
		default:
			MarcaC = "Nada.";
			break;
		}
	}
	//LEER TALLAS Y COLOR
	void LeerTallaC() {
		TallaC = cboTallaC.getSelectedIndex();
	}

	void LeerColorC() {
		ColorC = cboColorC.getSelectedIndex();
	}

	void LeerCasaca() {
		Casaca = cboCasacas.getSelectedIndex();
	}

	//COMPARA con problema Short
	void LeerCantidadCasaca() {
		CantidadCasaca = Integer.parseInt(txtCantidadCasaca.getText());
	}

	
	protected void actionPerformedCboCasacas(ActionEvent arg0) {
	
	int Casaca;
	
	Casaca = cboCasacas.getSelectedIndex();
	
	if (Casaca == 0)
		txtPrecioCasaca.setText("S/120.0");
	else if (Casaca == 1)
		txtPrecioCasaca.setText("S/180.0");
	else if (Casaca == 2)
		txtPrecioCasaca.setText("S/220.0");
	else if (Casaca == 3)
		txtPrecioCasaca.setText("S/200.0");
}
	protected void actionPerformedBtnIrALa(ActionEvent arg0) {
		FormularioBoleta FBoleta = new FormularioBoleta();
		FBoleta.setVisible(true);
		this.dispose();
	}
	protected void actionPerformedBtnSeguirComprando(ActionEvent arg0) {
		FormularioTiendaRopa FTiendaRopa = new FormularioTiendaRopa();
		FTiendaRopa.setVisible(true);
		this.dispose();
	}
	protected void actionPerformedTxtLimpiarAña(ActionEvent arg0) {
		txtSC.setText("");
		cboCasacas.setSelectedIndex(0);
		txtPrecioCasaca.setText("");
		txtCantidadCasaca.setText("");
		txtDescuentoCasaca.setText("");
		
	}
	}
