

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Color;
import javax.swing.ImageIcon;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.DefaultComboBoxModel;
import javax.swing.SwingConstants;

public class DialogoShort extends JDialog implements ActionListener {

	private final JPanel contentPanel = new JPanel();
	private JLabel lblVentaDeShorts;
	private JLabel label;
	private JLabel lblShorts;
	private JComboBox cboShorts;
	private JLabel lblPrecioDeShorts;
	private JTextField txtPrecioShorts;
	private JLabel lblCantidad;
	private JTextField txtCantidadShorts;
	private JTextArea txtSP;
	private JButton btnProcesar;
	private JButton btnIrALa;
	private JButton btnSeguirComprando;
	private JButton btnLimpiarAña;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			DialogoShort dialog = new DialogoShort();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public DialogoShort() {
		setTitle("Ventas de shorts");
		setBounds(100, 100, 880, 696);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		lblVentaDeShorts = new JLabel("Venta de Shorts");
		lblVentaDeShorts.setForeground(new Color(255, 153, 0));
		lblVentaDeShorts.setFont(new Font("Rage Italic", Font.BOLD, 60));
		lblVentaDeShorts.setBounds(246, 33, 435, 70);
		contentPanel.add(lblVentaDeShorts);
		
		label = new JLabel("");
		label.setIcon(new ImageIcon(DialogoShort.class.getResource("/img/Shorts.jpeg")));
		label.setBounds(390, 246, 435, 309);
		contentPanel.add(label);
		
		lblShorts = new JLabel("Shorts:");
		lblShorts.setFont(new Font("Rockwell", Font.PLAIN, 14));
		lblShorts.setBounds(61, 138, 46, 14);
		contentPanel.add(lblShorts);
		
		cboShorts = new JComboBox();
		cboShorts.setFont(new Font("Rockwell", Font.PLAIN, 14));
		cboShorts.addActionListener(this);
		cboShorts.setModel(new DefaultComboBoxModel(new String[] {"Short Lacoste", "Short Adidas", "Short Walon", "Short Riverbons"}));
		cboShorts.setBounds(179, 135, 156, 20);
		contentPanel.add(cboShorts);
		
		lblPrecioDeShorts = new JLabel("Precio de shorts:");
		lblPrecioDeShorts.setFont(new Font("Rockwell", Font.PLAIN, 14));
		lblPrecioDeShorts.setBounds(464, 154, 142, 14);
		contentPanel.add(lblPrecioDeShorts);
		
		txtPrecioShorts = new JTextField();
		txtPrecioShorts.setForeground(new Color(0, 0, 153));
		txtPrecioShorts.setFont(new Font("Rockwell", Font.PLAIN, 14));
		txtPrecioShorts.setEditable(false);
		txtPrecioShorts.setBounds(638, 151, 119, 20);
		contentPanel.add(txtPrecioShorts);
		txtPrecioShorts.setColumns(10);
		
		lblCantidad = new JLabel("Cantidad:");
		lblCantidad.setFont(new Font("Rockwell", Font.PLAIN, 14));
		lblCantidad.setBounds(61, 282, 71, 14);
		contentPanel.add(lblCantidad);
		
		txtCantidadShorts = new JTextField();
		txtCantidadShorts.setFont(new Font("Rockwell", Font.PLAIN, 14));
		txtCantidadShorts.setBounds(232, 279, 103, 20);
		contentPanel.add(txtCantidadShorts);
		txtCantidadShorts.setColumns(10);
		
		txtSP = new JTextArea();
		txtSP.setBounds(77, 445, 250, 190);
		contentPanel.add(txtSP);
		
		btnProcesar = new JButton("Procesar");
		btnProcesar.setFont(new Font("Corbel", Font.PLAIN, 14));
		btnProcesar.setIcon(new ImageIcon(DialogoShort.class.getResource("/img/Check.jpg")));
		btnProcesar.addActionListener(this);
		btnProcesar.setBounds(73, 327, 110, 23);
		contentPanel.add(btnProcesar);
		
		btnIrALa = new JButton("Ir a la boleta final");
		btnIrALa.setFont(new Font("Corbel", Font.PLAIN, 14));
		btnIrALa.setIcon(new ImageIcon(DialogoShort.class.getResource("/img/Boleta.jpg")));
		btnIrALa.addActionListener(this);
		btnIrALa.setBounds(656, 601, 173, 23);
		contentPanel.add(btnIrALa);
		
		btnSeguirComprando = new JButton("Seguir comprando");
		btnSeguirComprando.setFont(new Font("Corbel", Font.PLAIN, 14));
		btnSeguirComprando.setIcon(new ImageIcon(DialogoShort.class.getResource("/img/shopping-cart 14.png")));
		btnSeguirComprando.addActionListener(this);
		btnSeguirComprando.setVerticalAlignment(SwingConstants.BOTTOM);
		btnSeguirComprando.setBounds(390, 601, 173, 25);
		contentPanel.add(btnSeguirComprando);
		
		btnLimpiarAña = new JButton("Limpiar");
		btnLimpiarAña.setFont(new Font("Corbel", Font.PLAIN, 14));
		btnLimpiarAña.addActionListener(this);
		btnLimpiarAña.setIcon(new ImageIcon(DialogoShort.class.getResource("/img/Limpiar.jpg")));
		btnLimpiarAña.setBounds(217, 327, 110, 23);
		contentPanel.add(btnLimpiarAña);
		
		lblTalla = new JLabel("Talla:");
		lblTalla.setFont(new Font("Rockwell", Font.PLAIN, 14));
		lblTalla.setBounds(61, 236, 63, 14);
		contentPanel.add(lblTalla);
		
		lblColor = new JLabel("Color:");
		lblColor.setFont(new Font("Rockwell", Font.PLAIN, 14));
		lblColor.setBounds(61, 190, 46, 14);
		contentPanel.add(lblColor);
		
		JComboBox cboTallaS = new JComboBox();
		cboTallaS.setFont(new Font("Rockwell", Font.PLAIN, 14));
		cboTallaS.setModel(new DefaultComboBoxModel(new String[] {"Talla", "XS", "S", "M", "L", "XL"}));
		cboTallaS.setBounds(216, 233, 119, 20);
		contentPanel.add(cboTallaS);
		
		JLabel lblDescuentoAplicado = new JLabel("Descuento aplicado:");
		lblDescuentoAplicado.setFont(new Font("Rockwell", Font.BOLD, 14));
		lblDescuentoAplicado.setBounds(116, 379, 152, 14);
		contentPanel.add(lblDescuentoAplicado);
		
		cboColorS = new JComboBox();
		cboColorS.setFont(new Font("Rockwell", Font.PLAIN, 14));
		cboColorS.setModel(new DefaultComboBoxModel(new String[] {"Color", "Rojo", "Azul", "Negro", "Gris"}));
		cboColorS.setBounds(215, 187, 120, 20);
		contentPanel.add(cboColorS);
		
		txtDescuentoShort = new JTextField();
		txtDescuentoShort.setFont(new Font("Rockwell", Font.PLAIN, 14));
		txtDescuentoShort.setEditable(false);
		txtDescuentoShort.setBounds(106, 404, 173, 20);
		contentPanel.add(txtDescuentoShort);
		txtDescuentoShort.setColumns(10);
	}
	
	public void actionPerformed(ActionEvent arg0) {
		if (arg0.getSource() == btnLimpiarAña) {
			actionPerformedTxtLimpiarAña(arg0);
		}
		if (arg0.getSource() == btnSeguirComprando) {
			actionPerformedBtnNewButton(arg0);
		}
		if (arg0.getSource() == btnIrALa) {
			actionPerformedBtnIrALa(arg0);
		}
		if (arg0.getSource() == cboShorts) {
			actionPerformedCboShorts(arg0);
		}
		if (arg0.getSource() == btnProcesar) {
			actionPerformedBtnProcesarYAadir(arg0);
		}
	}
	
	//VARIABLES
	int CantidadShort, Shorts, ColorS, TallaS;
	double IC, ID, IP, PrecioShort, Descuento, resultadoLimpioP;
	String MarcaShort, TallaShort,ColorShort,resultadoLimpioD;
	
	
	private JLabel lblTalla;
	private JLabel lblColor;
	private JComboBox cboColorS;
	private JTextField txtDescuentoShort;
	
	protected void actionPerformedBtnProcesarYAadir(ActionEvent arg0) {
		
		//MÉTODOS
		LeerCantidadShort();
		LeerShort();
		
		LeerTallaS();
		LeerColorS();
		SacarTalla();
		SacarColor();
		
		SacarMarca();
		SacarIC();
		SacarID();
		SacarIP();
		MostrarDatos();
	}

	/*----LEER TALLA Y COLOR----*/
	
	/*Colores Short
Rojo
Azul
Negro
Gris*/
	
	//Color (Combo)
	void SacarColor() {
		switch (ColorS){
		case 0:
			ColorShort = "No escogió color.";
			break;
		case 1:
			ColorShort = "Rojo";
			break;
		case 2:
			ColorShort = "Azul";
			break;
		case 3:
			ColorShort = "Negro";
			break;
		case 4: 
			ColorShort = "Gris";
			break;
		default:
			ColorShort = "Nada.";
		}
	}
	
	//Size (Combo)
	void SacarTalla() {
		switch (TallaS){
		case 0:
			TallaShort = "No escogió talla.";
			break;
		case 1:
			TallaShort = "XS";
			break;
		case 2:
			TallaShort = "S";
			break;
		case 3:
			TallaShort= "M";
			break;
		case 4: 
			TallaShort = "L";
			break;
		case 5: 
			TallaShort = "XL";
			break;
		default:
			TallaShort = "Nada.";
		}
	}
	
	
	
	void LeerColorS() {
		ColorS = cboColorS.getSelectedIndex();
		
	}

	void LeerTallaS() {
		TallaS = cboColorS.getSelectedIndex();
		
	}

	
	void MostrarDatos() {
		
		// Sumamos el acumulado total global
		
		Globales.acumuladoTotal = Globales.acumuladoTotal + resultadoLimpioP;
				
		// Anotamos que se compró para la bolsa
				
		Globales.listaProductos = Globales.listaProductos + "Marca de Short: " + MarcaShort + ""
				+ "| Talla: " + TallaShort + " | Color: " + ColorShort +" | Cantidad: " + CantidadShort + " | Total: S/." + resultadoLimpioP + "\n";
		
		// Contando el item de cantidad comprado
				
		Globales.contadorItems = Globales.contadorItems + CantidadShort;
				
		txtSP.setText("BOLETA DE COMPRA");
		txtSP.append("\nEl importe compra es de: " + IC);
		txtSP.append("\nEl importe descuento es de: " + resultadoLimpioD);
		txtSP.append("\nEl importe a pagar es de: " + resultadoLimpioP);
	}
	
	//PERA QUE Dx
	void SacarIP() {
		IP = IC - ID;
		// Esto multiplica por 100, redondea al entero más cercano y vuelve a dividir
		resultadoLimpioP = Math.round(IP * 100.0) / 100.0;
		resultadoLimpioD = String.format("%.2f", ID);
	}
	/*
	int CantidadShort, Shorts, ColorS, TallaS;
	
	double IC, ID, IP, PrecioShort, Descuento, resultadoLimpioP;
	
	String MarcaShort, TallaShort,ColorShort,resultadoLimpioD;
	*/
	
	
	void SacarID() {
		if (CantidadShort >= 25){
			
			Descuento = 0.10;
			txtDescuentoShort.setText("Hay descuento del 10%");

		}
		else if (CantidadShort >= 15  &&  CantidadShort < 25){
			Descuento = 0.07;
			txtDescuentoShort.setText("Hay descuento del 7%");
		}
		else if (CantidadShort >= 5  &&  CantidadShort < 15){
			Descuento = 0.03;
			txtDescuentoShort.setText("Hay descuento del 3%");
		}
		else if (CantidadShort >= 0  &&  CantidadShort < 5){
			Descuento = 0.00;
			txtDescuentoShort.setText("No hay descuento");
		}
		else{
			Descuento = 0.00;
			txtSP.setText("No se compró nada.");
		}
			
		ID = IC * Descuento;
	}

	
	void SacarMarca() {
		switch (Shorts){
		case 0:
			MarcaShort = "No escogió la marca.";
		case 1:
			MarcaShort = "Lacoste";
			break;
		case 2:
			MarcaShort = "Adidas";
			break;
		case 3:
			MarcaShort = "Walon";
			break;
		case 4:
			MarcaShort = "Riverbons";
			break;
		default:
			MarcaShort = "Nada.";
			break;
		}
		
	}
	
	void SacarIC() {
		switch (Shorts){
		case 0:
			PrecioShort = 60;
			break;
		case 1:
			PrecioShort = 75;
			break;
		case 2:
			PrecioShort = 57;
			break;
		case 3:
			PrecioShort = 72;
			break;
		default:
			PrecioShort = 0;
			break;
		}
		
		IC = CantidadShort * PrecioShort;
	}
	
	void LeerShort() {
		Shorts = cboShorts.getSelectedIndex();
	}

	//PROBLEMA Dx
	void LeerCantidadShort() {
		CantidadShort = Integer.parseInt(txtCantidadShorts.getText());
	}

	protected void actionPerformedCboShorts(ActionEvent arg0) {
		
		int Shorts;
		
		Shorts = cboShorts.getSelectedIndex();
		
		if (Shorts == 0)
			txtPrecioShorts.setText("S/40");
		else if (Shorts == 1)
			txtPrecioShorts.setText("S/35");
		else if (Shorts == 2)
			txtPrecioShorts.setText("S/50");
		else if (Shorts == 3)
			txtPrecioShorts.setText("S/60");
		else
			txtPrecioShorts.setText("");
	}
	protected void actionPerformedBtnIrALa(ActionEvent arg0) {
		FormularioBoleta FBoleta = new FormularioBoleta();
		FBoleta.setVisible(true);
		this.dispose();
	}
	protected void actionPerformedBtnNewButton(ActionEvent arg0) {
		FormularioTiendaRopa FTiendaRopa = new FormularioTiendaRopa();
		FTiendaRopa.setVisible(true);
		this.dispose();
	}
	protected void actionPerformedTxtLimpiarAña(ActionEvent arg0) {
		txtSP.setText("");
		cboShorts.setSelectedIndex(0);
		txtCantidadShorts.setText("");
		txtPrecioShorts.setText("");
	}
}
