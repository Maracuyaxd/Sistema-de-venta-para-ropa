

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

public class DialogoPolo extends JDialog implements ActionListener {

	private final JPanel contentPanel = new JPanel();
	private JLabel lblVentaDePolos;
	private JLabel label;
	private JLabel lblPolos;
	private JComboBox cboPolos;
	private JLabel lblPrecioDePolos;
	private JTextField txtPrecioPolos;
	private JLabel lblCantidad;
	private JTextField txtCantidadPolos;
	private JTextArea txtSP;
	private JLabel lblDescuentoAplicado;
	private JTextField txtDescuentoPolo;
	private JButton btnProcesarYAadir;
	private JButton btnIrALa;
	private JButton btnNewButton;
	private JButton btnLimpiarAña;
	private JLabel lblColor;
	private JLabel lblTalla;
	private JComboBox cboColorP;
	private JComboBox cboTallaP;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			DialogoPolo dialog = new DialogoPolo();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public DialogoPolo() {
		setTitle("Ventas de Polos");
		setBounds(100, 100, 875, 694);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		lblVentaDePolos = new JLabel("Venta de Polos");
		lblVentaDePolos.setForeground(new Color(102, 51, 51));
		lblVentaDePolos.setFont(new Font("Rage Italic", Font.BOLD | Font.ITALIC, 60));
		lblVentaDePolos.setBounds(251, 38, 466, 73);
		contentPanel.add(lblVentaDePolos);
		
		label = new JLabel("");
		label.setIcon(new ImageIcon(DialogoPolo.class.getResource("/img/Ventas de Poloes.jpg")));
		label.setBounds(379, 235, 435, 309);
		contentPanel.add(label);
		
		lblPolos = new JLabel("Polos:");
		lblPolos.setFont(new Font("Rockwell", Font.PLAIN, 14));
		lblPolos.setBounds(69, 127, 46, 14);
		contentPanel.add(lblPolos);
		
		cboPolos = new JComboBox();
		cboPolos.setFont(new Font("Rockwell", Font.PLAIN, 14));
		cboPolos.addActionListener(this);
		cboPolos.setModel(new DefaultComboBoxModel(new String[] {"Polo Lacoste", "Polo Adidas", "Polo Walon", "Polo Riverbons"}));
		cboPolos.setBounds(178, 124, 156, 20);
		contentPanel.add(cboPolos);
		
		lblPrecioDePolos = new JLabel("Precio de polos:");
		lblPrecioDePolos.setFont(new Font("Rockwell", Font.PLAIN, 14));
		lblPrecioDePolos.setBounds(436, 144, 136, 17);
		contentPanel.add(lblPrecioDePolos);
		
		txtPrecioPolos = new JTextField();
		txtPrecioPolos.setForeground(new Color(102, 51, 51));
		txtPrecioPolos.setFont(new Font("Rockwell", Font.PLAIN, 14));
		txtPrecioPolos.setEditable(false);
		txtPrecioPolos.setBounds(614, 141, 103, 20);
		contentPanel.add(txtPrecioPolos);
		txtPrecioPolos.setColumns(10);
		
		lblCantidad = new JLabel("Cantidad:");
		lblCantidad.setFont(new Font("Rockwell", Font.PLAIN, 14));
		lblCantidad.setBounds(69, 248, 71, 14);
		contentPanel.add(lblCantidad);
		
		txtCantidadPolos = new JTextField();
		txtCantidadPolos.setFont(new Font("Rockwell", Font.PLAIN, 14));
		txtCantidadPolos.setBounds(231, 245, 103, 20);
		contentPanel.add(txtCantidadPolos);
		txtCantidadPolos.setColumns(10);
		
		txtSP = new JTextArea();
		txtSP.setBounds(69, 399, 250, 220);
		contentPanel.add(txtSP);
		
		lblDescuentoAplicado = new JLabel("Descuento aplicado:");
		lblDescuentoAplicado.setFont(new Font("Rockwell", Font.PLAIN, 14));
		lblDescuentoAplicado.setBounds(125, 336, 156, 14);
		contentPanel.add(lblDescuentoAplicado);
		
		txtDescuentoPolo = new JTextField();
		txtDescuentoPolo.setFont(new Font("Rockwell", Font.PLAIN, 14));
		txtDescuentoPolo.setEditable(false);
		txtDescuentoPolo.setBounds(120, 361, 142, 20);
		contentPanel.add(txtDescuentoPolo);
		txtDescuentoPolo.setColumns(10);
		
		btnProcesarYAadir = new JButton("Procesar");
		btnProcesarYAadir.setFont(new Font("Corbel", Font.PLAIN, 14));
		btnProcesarYAadir.setIcon(new ImageIcon(DialogoPolo.class.getResource("/img/Check.jpg")));
		btnProcesarYAadir.addActionListener(this);
		btnProcesarYAadir.setBounds(69, 291, 110, 23);
		contentPanel.add(btnProcesarYAadir);
		
		btnIrALa = new JButton("Ir a la boleta final");
		btnIrALa.setFont(new Font("Corbel", Font.PLAIN, 14));
		btnIrALa.setIcon(new ImageIcon(DialogoPolo.class.getResource("/img/Boleta.jpg")));
		btnIrALa.addActionListener(this);
		btnIrALa.setBounds(639, 582, 156, 25);
		contentPanel.add(btnIrALa);
		
		btnNewButton = new JButton("Seguir comprando");
		btnNewButton.setFont(new Font("Corbel", Font.PLAIN, 14));
		btnNewButton.setIcon(new ImageIcon(DialogoPolo.class.getResource("/img/shopping-cart 14.png")));
		btnNewButton.addActionListener(this);
		btnNewButton.setVerticalAlignment(SwingConstants.BOTTOM);
		btnNewButton.setBounds(379, 583, 175, 25);
		contentPanel.add(btnNewButton);
		
		btnLimpiarAña = new JButton("Limpiar");
		btnLimpiarAña.setFont(new Font("Corbel", Font.PLAIN, 14));
		btnLimpiarAña.addActionListener(this);
		btnLimpiarAña.setIcon(new ImageIcon(DialogoPolo.class.getResource("/img/Limpiar.jpg")));
		btnLimpiarAña.setBounds(215, 291, 110, 23);
		contentPanel.add(btnLimpiarAña);
		
		lblColor = new JLabel("Color:");
		lblColor.setFont(new Font("Rockwell", Font.PLAIN, 14));
		lblColor.setBounds(69, 169, 46, 14);
		contentPanel.add(lblColor);
		
		lblTalla = new JLabel("Talla:");
		lblTalla.setFont(new Font("Rockwell", Font.PLAIN, 14));
		lblTalla.setBounds(69, 206, 46, 14);
		contentPanel.add(lblTalla);
		
		cboColorP = new JComboBox();
		cboColorP.setFont(new Font("Rockwell", Font.PLAIN, 14));
		cboColorP.setModel(new DefaultComboBoxModel(new String[] {"Color", "Negro", "Azul", "Verde", "Rojo"}));
		cboColorP.setBounds(215, 166, 119, 20);
		contentPanel.add(cboColorP);
		
		cboTallaP = new JComboBox();
		cboTallaP.setFont(new Font("Rockwell", Font.PLAIN, 14));
		cboTallaP.setModel(new DefaultComboBoxModel(new String[] {"Talla", "XS", "S", "M", "L", "XL"}));
		cboTallaP.setBounds(215, 203, 119, 20);
		contentPanel.add(cboTallaP);
	}
	
	public void actionPerformed(ActionEvent arg0) {
		if (arg0.getSource() == btnLimpiarAña) {
			actionPerformedTxtLimpiarAña(arg0);
		}
		if (arg0.getSource() == btnNewButton) {
			actionPerformedBtnNewButton(arg0);
		}
		if (arg0.getSource() == btnIrALa) {
			actionPerformedBtnIrALa(arg0);
		}
		if (arg0.getSource() == cboPolos) {
			actionPerformedCboPolos(arg0);
		}
		if (arg0.getSource() == btnProcesarYAadir) {
			actionPerformedBtnProcesarYAadir(arg0);
		}
	}
	
	int CantidadPolo, Polos, ColorPolo, TallaPolo;
	double IC, ID, IP, PrecioPolo, Descuento, resultadoLimpioP;
	String MarcaPolo, resultadoLimpioD, ColorPoloP, TallaPoloP;
	
	protected void actionPerformedBtnProcesarYAadir(ActionEvent arg0) {
		
		LeerCantidadPolos();
		LeerPolos();
		LeerColorP();
		LeerTallaP();
		SacarMarca();
		SacarColor();
		SacarTalla();
		SacarIC();
		SacarID();
		SacarIP();
		MostrarDatos();
	}

	void MostrarDatos() {
		
		// Sumamos el acumulado total global
		
		Globales.acumuladoTotal = Globales.acumuladoTotal + resultadoLimpioP;
				
		// Anotamos que se compró para la bolsa
				
		Globales.listaProductos = Globales.listaProductos + "Marca de Polo: " + MarcaPolo + " | Talla: " + TallaPoloP + " | Color: " + ColorPoloP + " | Cantidad: " + CantidadPolo + " | Total: S/." + resultadoLimpioP + "\n";
		
		// Contando el item de cantidad comprado
				
		Globales.contadorItems = Globales.contadorItems + CantidadPolo;
				
		txtSP.setText("CBOLETA DE COMPRA");
		txtSP.append("\nEl importe compra es de: " + IC);
		txtSP.append("\nEl importe descuento es de: " + resultadoLimpioD);
		txtSP.append("\nEl importe a pagar es de: " + resultadoLimpioP);
	}

	void SacarIP() {
		IP = IC - ID;
		// Esto multiplica por 100, redondea al entero más cercano y vuelve a dividir
		resultadoLimpioP = Math.round(IP * 100.0) / 100.0;
		resultadoLimpioD = String.format("%.2f", ID);
	}

	void SacarID() {
		if (CantidadPolo >= 25){
			Descuento = 0.10;
			txtDescuentoPolo.setText("Hay descuento del 10%");
		}
		else if (CantidadPolo >= 15  &&  CantidadPolo < 25){
			Descuento = 0.07;
			txtDescuentoPolo.setText("Hay descuento del 7%");
		}
		else if (CantidadPolo >= 5  &&  CantidadPolo < 15){
			Descuento = 0.03;
			txtDescuentoPolo.setText("Hay descuento del 3%");
		}
		else if (CantidadPolo >= 0  &&  CantidadPolo < 5){
			Descuento = 0.00;
			txtDescuentoPolo.setText("No hay descuento");
		}
		else{
			Descuento = 0.00;
			txtDescuentoPolo.setText("No se compró nada.");
		}
			
		ID = IC * Descuento;
	}
	
	void SacarTalla() {
		switch (TallaPolo){
		case 0:
			TallaPoloP = "No escogió talla.";
			break;
		case 1:
			TallaPoloP = "XS";
			break;
		case 2:
			TallaPoloP = "S";
			break;
		case 3:
			TallaPoloP = "M";
			break;
		case 4:
			TallaPoloP = "L";
			break;
		case 5:
			TallaPoloP = "XL";
			break;
		default:
			TallaPoloP = "Nada.";
			break;
		}
	}
	
	void SacarColor() {
		switch (ColorPolo){
		case 0:
			ColorPoloP = "No elegió color.";
			break;
		case 1:
			ColorPoloP = "Negro";
			break;
		case 2:
			ColorPoloP = "Azul";
			break;
		case 3:
			ColorPoloP = "Verde";
			break;
		case 4:
			ColorPoloP = "Rojo";
			break;
		default:
			ColorPoloP = "Nada.";
			break;
		}

	}
	
	void SacarMarca() {
		switch (Polos){
		case 0:
			MarcaPolo = "No escogió la marca.";
		case 1:
			MarcaPolo = "Lacoste";
			break;
		case 2:
			MarcaPolo = "Adidas";
			break;
		case 3:
			MarcaPolo = "Walon";
			break;
		case 4:
			MarcaPolo = "Riverbons";
			break;
		default:
			MarcaPolo = "Nada.";
			break;
		}
		
	}
	
	void SacarIC() {
		switch (Polos){
		case 0:
			PrecioPolo = 60;
			break;
		case 1:
			PrecioPolo = 75;
			break;
		case 2:
			PrecioPolo = 57;
			break;
		case 3:
			PrecioPolo = 72;
			break;
		default:
			PrecioPolo = 0;
			break;
		}
		
		IC = CantidadPolo * PrecioPolo;
	}
	
	void LeerTallaP() {
		TallaPolo = cboTallaP.getSelectedIndex();
	}
	
	void LeerColorP() {
		ColorPolo = cboColorP.getSelectedIndex();
	}
	void LeerPolos() {
		Polos = cboPolos.getSelectedIndex();
	}

	void LeerCantidadPolos() {
		CantidadPolo = Integer.parseInt(txtCantidadPolos.getText());
	}

	protected void actionPerformedCboPolos(ActionEvent arg0) {
		
		int Polos;
		
		Polos = cboPolos.getSelectedIndex();
		
		if (Polos == 0)
			txtPrecioPolos.setText("S/60");
		else if (Polos == 1)
			txtPrecioPolos.setText("S/75");
		else if (Polos == 2)
			txtPrecioPolos.setText("S/57");
		else if (Polos == 3)
			txtPrecioPolos.setText("S/72");
		else
			txtPrecioPolos.setText("");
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
		cboPolos.setSelectedIndex(0);
		txtCantidadPolos.setText("");
		txtPrecioPolos.setText("");
		txtDescuentoPolo.setText("");
	}
}
