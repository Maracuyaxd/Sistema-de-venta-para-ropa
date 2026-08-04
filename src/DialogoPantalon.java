import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Color;
import java.awt.Font;
import javax.swing.ImageIcon;
import javax.swing.JList;
import javax.swing.JProgressBar;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import java.awt.SystemColor;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Button;
import javax.swing.UIManager;

public class DialogoPantalon extends JDialog implements ActionListener {

	private final JPanel contentPanel = new JPanel();
	private JLabel lblPantalones;
	private JLabel lblNewLabel;
	private JList list;
	private JLabel lblMarca;
	private JComboBox cboProducto;
	private JLabel lblNewLabel_1;
	private JComboBox cboColor;
	private JLabel lblTalla;
	private JComboBox cboTalla;
	private JButton btnNewButton;
	private JButton btnLimpiar;
	private JTextArea txtS;
	private JLabel lblPrecio;
	private JTextField txtPrecio;
	private JButton btnSeguirComprando;
	private JButton btnNewButton_1;
	private JLabel lblCantidad;
	private JTextField txtCantidad;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			DialogoPantalon dialog = new DialogoPantalon();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public DialogoPantalon() {
		setTitle("Venta de Pantalones");
		setBounds(100, 100, 875, 695);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBackground(new Color(244, 247, 252));
		contentPanel.setBorder(new EmptyBorder(0, 0, 0, 0));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		lblPantalones = new JLabel("Pantalones");
		lblPantalones.setFont(new Font("Rage Italic", Font.BOLD, 60));
		lblPantalones.setForeground(new Color(70, 130, 180));
		lblPantalones.setBounds(273, 11, 357, 62);
		contentPanel.add(lblPantalones);
		
		lblNewLabel = new JLabel("New label");
		lblNewLabel.setIcon(new ImageIcon(DialogoPantalon.class.getResource("/img/pantalones.jpg")));
		lblNewLabel.setBounds(389, 250, 379, 306);
		contentPanel.add(lblNewLabel);
		
		list = new JList();
		list.setBounds(78, 158, 1, 1);
		contentPanel.add(list);
		
		lblMarca = new JLabel("Producto:");
		lblMarca.setFont(new Font("Rockwell", Font.PLAIN, 14));
		lblMarca.setBounds(66, 126, 62, 14);
		contentPanel.add(lblMarca);
		
		cboProducto = new JComboBox();
		cboProducto.setFont(new Font("Rockwell", Font.PLAIN, 14));
		cboProducto.addActionListener(this);
		cboProducto.setModel(new DefaultComboBoxModel(new String[] {"Ingrese Producto", "Levi's", "TopiTop", "Lee", "Wrangler"}));
		cboProducto.setBounds(174, 122, 163, 22);
		contentPanel.add(cboProducto);
		
		lblNewLabel_1 = new JLabel("Color:");
		lblNewLabel_1.setFont(new Font("Rockwell", Font.PLAIN, 14));
		lblNewLabel_1.setBounds(66, 170, 46, 14);
		contentPanel.add(lblNewLabel_1);
		
		cboColor = new JComboBox();
		cboColor.setFont(new Font("Rockwell", Font.PLAIN, 14));
		cboColor.addActionListener(this);
		cboColor.setModel(new DefaultComboBoxModel(new String[] {"Color", "Azul Oscuro", "Azul Cristal", "Hielo", "Gris", "Blanco"}));
		cboColor.setBounds(210, 167, 130, 20);
		contentPanel.add(cboColor);
		
		lblTalla = new JLabel("Talla:");
		lblTalla.setFont(new Font("Rockwell", Font.PLAIN, 14));
		lblTalla.setBounds(66, 219, 46, 14);
		contentPanel.add(lblTalla);
		
		cboTalla = new JComboBox();
		cboTalla.setFont(new Font("Rockwell", Font.PLAIN, 14));
		cboTalla.addActionListener(this);
		cboTalla.setModel(new DefaultComboBoxModel(new String[] {"Talla", "XS", "S", "M", "L", "XL"}));
		cboTalla.setBounds(273, 216, 64, 20);
		contentPanel.add(cboTalla);
		
		btnNewButton = new JButton("Procesar");
		btnNewButton.setFont(new Font("Corbel", Font.PLAIN, 14));
		btnNewButton.setIcon(new ImageIcon(DialogoPantalon.class.getResource("/img/Check.jpg")));
		btnNewButton.setBackground(UIManager.getColor("Button.background"));
		btnNewButton.addActionListener(this);
		btnNewButton.setBounds(66, 335, 113, 23);
		contentPanel.add(btnNewButton);
		
		btnLimpiar = new JButton("Limpiar");
		btnLimpiar.setFont(new Font("Corbel", Font.PLAIN, 14));
		btnLimpiar.setIcon(new ImageIcon(DialogoPantalon.class.getResource("/img/Limpiar.jpg")));
		btnLimpiar.addActionListener(this);
		btnLimpiar.setBounds(210, 335, 103, 23);
		contentPanel.add(btnLimpiar);
		
		txtS = new JTextArea();
		txtS.setBounds(63, 402, 250, 200);
		contentPanel.add(txtS);
		
		lblPrecio = new JLabel("Precio:");
		lblPrecio.setFont(new Font("Rockwell", Font.PLAIN, 14));
		lblPrecio.setBounds(487, 126, 46, 14);
		contentPanel.add(lblPrecio);
		
		txtPrecio = new JTextField();
		txtPrecio.setFont(new Font("Rockwell", Font.PLAIN, 14));
		txtPrecio.setEditable(false);
		txtPrecio.setBounds(599, 123, 80, 20);
		contentPanel.add(txtPrecio);
		txtPrecio.setColumns(10);
		
		btnSeguirComprando = new JButton("Seguir comprando");
		btnSeguirComprando.setFont(new Font("Corbel", Font.PLAIN, 14));
		btnSeguirComprando.addActionListener(this);
		btnSeguirComprando.setIcon(new ImageIcon(DialogoPantalon.class.getResource("/img/shopping-cart 14.png")));
		btnSeguirComprando.setBounds(381, 583, 175, 23);
		contentPanel.add(btnSeguirComprando);
		
		btnNewButton_1 = new JButton("Boleta Final");
		btnNewButton_1.setFont(new Font("Corbel", Font.PLAIN, 14));
		btnNewButton_1.addActionListener(this);
		btnNewButton_1.setIcon(new ImageIcon(DialogoPantalon.class.getResource("/img/boleto16.png")));
		btnNewButton_1.setBounds(635, 583, 150, 23);
		contentPanel.add(btnNewButton_1);
		
		lblCantidad = new JLabel("Cantidad:");
		lblCantidad.setFont(new Font("Rockwell", Font.PLAIN, 14));
		lblCantidad.setBounds(66, 259, 103, 27);
		contentPanel.add(lblCantidad);
		
		txtCantidad = new JTextField();
		txtCantidad.setFont(new Font("Rockwell", Font.PLAIN, 14));
		txtCantidad.setBounds(254, 262, 86, 20);
		contentPanel.add(txtCantidad);
		txtCantidad.setColumns(10);
	}
	public void actionPerformed(ActionEvent arg0) {
		if (arg0.getSource() == cboTalla) {
			actionPerformedCboTalla(arg0);
		}
		if (arg0.getSource() == btnSeguirComprando) {
			actionPerformedBtnSeguirComprando(arg0);
		}
		if (arg0.getSource() == btnNewButton_1) {
			actionPerformedBtnNewButton_1(arg0);
		}
		if (arg0.getSource() == btnLimpiar) {
			actionPerformedBtnLimpiar(arg0);
		}
		if (arg0.getSource() == cboProducto) {
			actionPerformedCboProducto(arg0);
		}
		if (arg0.getSource() == btnNewButton) {
			actionPerformedBtnNewButton(arg0);
		}
	}
	//Declaracion de Variables
	double precio, importec, dsc, total, resultadoLimpioP;
	int producto, cantidadP, ColorP, TallaP;
	String mensaje, resultadoLimpioC, resultadoLimpioD, marca, ColorPolo, TallaPolo;
	
	protected void actionPerformedBtnNewButton(ActionEvent arg0) {
		
		IngresarMarca();
		IngresarTalla();
		IngresarColor();
		ingresarDatos();
		importePrecio();
		importeDescuento();
		importeTotal();
		mostrar();
	}

	
	

	

	



	private void mostrar() {
		//Contar todo lo acumulado total global
		Globales.acumuladoTotal = Globales.acumuladoTotal + resultadoLimpioP;
		// Anotamos lo que se compro en la boleta
		Globales.listaProductos = Globales.listaProductos + "Marca de Pantalón: " + marca + " | Talla: " + TallaPolo + " | Color: " + ColorPolo +
				" | Cantidad: " + cantidadP + " | Total: S/." + resultadoLimpioP + "\n";
		//  Contando el item de cantidad comprado
		Globales.contadorItems = Globales.contadorItems + cantidadP;
		
		txtS.setText("BOLETA DE COMPRA");
		txtS.append("\nImporte de precio: " + resultadoLimpioC);
		txtS.append("\n" + mensaje + "\nImporte de descuento: " + resultadoLimpioD);
		txtS.append("\nImporte Total: " + total);
	}
	void importeTotal() {
		total = importec - dsc;
		resultadoLimpioP = Math.round(total * 100.0) / 100;
		
	}
	void importeDescuento() {
		
		if ( producto == 1 && cantidadP >= 2){
			dsc = importec * 0.07;
			mensaje = ("Este producto cuenta con descuento");
		}
	   
		else if (producto == 2 && cantidadP >= 3){
			dsc = importec * 0.07;
			mensaje = ("Este producto cuenta con descuento");
		}
		else if (producto == 4 && cantidadP >= 2){
			dsc = importec * 0.1;
			mensaje = ("Este producto cuenta con descuento");
		}	
		else{
			dsc = 0.00;
			mensaje = ("Este producto no cuenta con descuento");
		}
		
		resultadoLimpioD = String.format("%.2f", dsc);
		
	}

	void importePrecio() {
		
		switch(producto){
		case 1:
			precio = 160.00;
			marca = "Levi's";
			break;
		case 2:
			precio = 120.90;
			marca = "TopiTop";
			break;
		case 3:
			precio = 70.90;
			marca = "Lee";
			break;
		case 4:
			precio = 140.0;
			marca = "Wrangler";
			break;
		default:
			precio = 0.00;
			marca = "";
			break;
		}
		importec = (precio * cantidadP);
		resultadoLimpioC = String.format("%.2f", importec);
	}
	private void IngresarMarca() {
		switch(producto){
		case 0:
			marca = "No escogió color.";
		case 1:
			marca = "Levi's";
			break;
		case 2:
			marca = "TopiTop";
			break;
		case 3:
			marca = "Lee";
			break;
		case 4:
			marca = "Wrangler";
			break;
		default:
			marca = "";
			break;
		}
		
	}

	private void IngresarTalla() {
		TallaP = cboTalla.getSelectedIndex();
		switch (TallaP){
		case 0: 
			TallaPolo = "No escogió talla.";
			break;
		case 1:
			TallaPolo = "XS";
			break;
		case 2:
			TallaPolo = "S";
			break;
		case 3:
			TallaPolo = "M";
			break;
		case 4:
			TallaPolo = "L";
			break;
		case 5:
			TallaPolo = "XL";
			break;
		default:
			TallaPolo = "";
		}
	}

	
	private void IngresarColor() {
		ColorP = cboColor.getSelectedIndex();
		switch (ColorP){
		case 0: 
			ColorPolo = "No escogió color.";
			break;
		case 1:
			ColorPolo = "Azul Oscuro";
			break;
		case 2:
			ColorPolo = "Azul Cristal";
			break;
		case 3:
			ColorPolo = "Hielo";
			break;
		case 4:
			ColorPolo = "Gris";
			break;
		case 5:
			ColorPolo = "Blanco";
			break;
		default:
			ColorPolo = "";
		}
		
	}

	void ingresarDatos() {
		
		cantidadP = Integer.parseInt(txtCantidad.getText());
		precio = Double.parseDouble(txtPrecio.getText());
		
	}
	protected void actionPerformedCboProducto(ActionEvent arg0) {
		producto = cboProducto.getSelectedIndex();
		
		if (producto == 0){
			txtPrecio.setText("");
		}
	    else if (producto == 1){
			
			txtPrecio.setText("160.00");
		}
		else if (producto == 2){
			
			txtPrecio.setText("120.90");
		}
		else if (producto == 3){
			
			txtPrecio.setText("70.90");
		}	
		else{
			txtPrecio.setText("140.0");
		}
		
	}
	protected void actionPerformedBtnLimpiar(ActionEvent arg0) {
		txtCantidad.setText("");
		cboProducto.setSelectedIndex(0);
		cboColor.setSelectedIndex(0);
		cboTalla.setSelectedIndex(0);
		
		txtS.setText("");
	}
	protected void actionPerformedBtnNewButton_1(ActionEvent arg0) {
		FormularioBoleta FBoleta = new FormularioBoleta();
		FBoleta.setVisible(true);
		this.dispose();
	}
	protected void actionPerformedBtnSeguirComprando(ActionEvent arg0) {
		FormularioTiendaRopa FTiendaRopa = new FormularioTiendaRopa();
		FTiendaRopa.setVisible(true);
		this.dispose();
	}
	protected void actionPerformedCboTalla(ActionEvent arg0) {
		
	}
}
