import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import java.awt.Font;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class MediaGatito extends JDialog implements ActionListener {

	private final JPanel contentPanel = new JPanel();
	private JLabel lblNewLabel;
	private JLabel label;
	private JLabel label_1;
	private JLabel label_2;
	private JLabel lblMediasDeGatito;
	private JLabel lblMediasDeGatito_1;
	private JLabel lblMediasDeGatito_2;
	private JLabel lblMediasDePlomas;
	private JLabel lblMediasDeGatito_3;
	private JComboBox cboTipos;
	private JLabel label_3;
	private JLabel label_4;
	private JLabel label_5;
	private JTextField txtPrecioGatito;        
	private JTextField txtDescuentoGatito;     
	private JTextField txtCantidadGatito;      
	private JButton btnProcesar;
	private JTextArea txtSalidaGatito;         
	private JButton btnLimpiar;
	private JButton btnIrABoleta;
	private JButton btnSeguirComprando;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			MediaGatito dialog = new MediaGatito();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public MediaGatito() {
		setTitle("Medias de Gatito");
		setBounds(100, 100, 1050, 550);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon(MediaGatito.class.getResource("/img/media1_2.png")));
		lblNewLabel.setBounds(339, 103, 130, 130);
		contentPanel.add(lblNewLabel);
		
		label = new JLabel("");
		label.setIcon(new ImageIcon(MediaGatito.class.getResource("/img/media1_3.png")));
		label.setBounds(339, 302, 130, 130);
		contentPanel.add(label);
		
		label_1 = new JLabel("");
		label_1.setIcon(new ImageIcon(MediaGatito.class.getResource("/img/media1_4.png")));
		label_1.setBounds(83, 302, 130, 130);
		contentPanel.add(label_1);
		
		label_2 = new JLabel("");
		label_2.setIcon(new ImageIcon(MediaGatito.class.getResource("/img/media1_1.png")));
		label_2.setBounds(83, 103, 130, 130);
		contentPanel.add(label_2);
		
		lblMediasDeGatito = new JLabel("Medias de Gatito");
		lblMediasDeGatito.setFont(new Font("Rockwell", Font.PLAIN, 25));
		lblMediasDeGatito.setBounds(320, 36, 276, 30);
		contentPanel.add(lblMediasDeGatito);
		
		lblMediasDeGatito_1 = new JLabel("Medias de Gatito negro/rosa");
		lblMediasDeGatito_1.setFont(new Font("Courier New", Font.PLAIN, 14));
		lblMediasDeGatito_1.setBounds(27, 244, 276, 14);
		contentPanel.add(lblMediasDeGatito_1);
		
		lblMediasDeGatito_2 = new JLabel("Medias de Gatito blancas");
		lblMediasDeGatito_2.setFont(new Font("Courier New", Font.PLAIN, 14));
		lblMediasDeGatito_2.setBounds(305, 244, 201, 14);
		contentPanel.add(lblMediasDeGatito_2);
		
		lblMediasDePlomas = new JLabel("Medias de Gatito Plomas");
		lblMediasDePlomas.setFont(new Font("Courier New", Font.PLAIN, 14));
		lblMediasDePlomas.setBounds(42, 443, 201, 14);
		contentPanel.add(lblMediasDePlomas);
		
		lblMediasDeGatito_3 = new JLabel("Medias de Gatito negro/blanco");
		lblMediasDeGatito_3.setFont(new Font("Courier New", Font.PLAIN, 14));
		lblMediasDeGatito_3.setBounds(290, 443, 232, 14);
		contentPanel.add(lblMediasDeGatito_3);
		
		cboTipos = new JComboBox();
		cboTipos.addActionListener(this);
		cboTipos.setFont(new Font("Rockwell", Font.PLAIN, 15));
		cboTipos.setModel(new DefaultComboBoxModel(new String[] {"Medias de Gatito negro/rosa", "Medias de Gatito blancas", "Medias de Gatito plomas", "Medias de Gatito negro/blanco"}));
		cboTipos.setBounds(626, 62, 253, 25);
		contentPanel.add(cboTipos);
		
		label_3 = new JLabel("Precio:");
		label_3.setFont(new Font("Rockwell", Font.PLAIN, 15));
		label_3.setBounds(596, 134, 71, 14);
		contentPanel.add(label_3);
		
		label_4 = new JLabel("Cantidad:");
		label_4.setFont(new Font("Rockwell", Font.PLAIN, 15));
		label_4.setBounds(594, 180, 86, 14);
		contentPanel.add(label_4);
		
		label_5 = new JLabel("Descuento:");
		label_5.setFont(new Font("Rockwell", Font.PLAIN, 15));
		label_5.setBounds(596, 229, 84, 14);
		contentPanel.add(label_5);
		
		txtPrecioGatito = new JTextField();
		txtPrecioGatito.setFont(new Font("Rockwell", Font.PLAIN, 15));
		txtPrecioGatito.setForeground(new Color(204, 102, 153));
		txtPrecioGatito.setEditable(false);
		txtPrecioGatito.setColumns(10);
		txtPrecioGatito.setBounds(711, 133, 86, 20);
		contentPanel.add(txtPrecioGatito);
		
		txtDescuentoGatito = new JTextField();
		txtDescuentoGatito.setEditable(false);
		txtDescuentoGatito.setColumns(10);
		txtDescuentoGatito.setBounds(711, 228, 86, 20);
		contentPanel.add(txtDescuentoGatito);
		
		txtCantidadGatito = new JTextField();
		txtCantidadGatito.setColumns(10);
		txtCantidadGatito.setBounds(711, 179, 86, 20);
		contentPanel.add(txtCantidadGatito);
		
		btnProcesar = new JButton("Procesar");
		btnProcesar.setIcon(new ImageIcon(MediaGatito.class.getResource("/img/Check.jpg")));
		btnProcesar.addActionListener(this);
		btnProcesar.setFont(new Font("Rockwell", Font.PLAIN, 15));
		btnProcesar.setBounds(853, 134, 130, 25);
		contentPanel.add(btnProcesar);
		
		txtSalidaGatito = new JTextArea();
		txtSalidaGatito.setBounds(624, 290, 295, 122);
		contentPanel.add(txtSalidaGatito);

		btnLimpiar = new JButton("Limpiar");
		btnLimpiar.setIcon(new ImageIcon(MediaGatito.class.getResource("/img/Limpiar.jpg")));
		btnLimpiar.addActionListener(this);
		btnLimpiar.setFont(new Font("Rockwell", Font.PLAIN, 15));
		btnLimpiar.setBounds(853, 180, 130, 25);
		contentPanel.add(btnLimpiar);

		btnIrABoleta = new JButton("Boleta Final");
		btnIrABoleta.setIcon(new ImageIcon(MediaGatito.class.getResource("/img/boleto16.png")));
		btnIrABoleta.addActionListener(this);
		btnIrABoleta.setFont(new Font("Rockwell", Font.PLAIN, 14));
		btnIrABoleta.setBounds(596, 435, 140, 24);
		contentPanel.add(btnIrABoleta);

		btnSeguirComprando = new JButton("Seguir comprando");
		btnSeguirComprando.setIcon(new ImageIcon(MediaGatito.class.getResource("/img/shopping-cart 14.png")));
		btnSeguirComprando.addActionListener(this);
		btnSeguirComprando.setFont(new Font("Rockwell", Font.PLAIN, 14));
		btnSeguirComprando.setBounds(799, 435, 184, 24);
		contentPanel.add(btnSeguirComprando);
	}

	public void actionPerformed(ActionEvent arg0) {
		if (arg0.getSource() == cboTipos) {
			actionPerformedCboTipos(arg0);
		}
		if (arg0.getSource() == btnProcesar) {
			actionPerformedBtnProcesar(arg0);
		}
		if (arg0.getSource() == btnLimpiar) {
			actionPerformedBtnLimpiar(arg0);
		}
		if (arg0.getSource() == btnIrABoleta) {
			actionPerformedBtnIrABoleta(arg0);
		}
		if (arg0.getSource() == btnSeguirComprando) {
			actionPerformedBtnSeguirComprando(arg0);
		}
	}

	protected void actionPerformedBtnProcesar(ActionEvent arg0) {
		// VARIABLES
		int cantidadGatito, tiposGatito;
		double importeGatito, descuentoGatito, totalGatito, precioGatito = 0;
		String designGatito = "";
		String totalLimpio;

		// DATOS
		cantidadGatito = Integer.parseInt(txtCantidadGatito.getText());
		tiposGatito = cboTipos.getSelectedIndex();

		// DATOS (Combo)
		switch (tiposGatito) {
		case 0:
			precioGatito = 18.0;
			designGatito = "Medias de Gatito negro/rosa";
			break;
		case 1:
			precioGatito = 20.0;
			designGatito = "Medias de Gatito blancas";
			break;
		case 2:
			precioGatito = 25.0;
			designGatito = "Medias de Gatito plomas";
			break;
		case 3:
			precioGatito = 20.0;
			designGatito = "Medias de Gatito negro/blanco";
			break;
		}

		// IMPORTE
		importeGatito = precioGatito * cantidadGatito;

		// DESCUENTO
		if (cantidadGatito >= 10)
			descuentoGatito = importeGatito * 0.3;
		else if (cantidadGatito >= 8)
			descuentoGatito = importeGatito * 0.15;
		else if (cantidadGatito >= 4)
			descuentoGatito = importeGatito * 0.1;
		else
			descuentoGatito = 0;

		// TOTAL
		totalGatito = importeGatito - descuentoGatito;
		totalGatito = Math.round(totalGatito * 100.0) / 100.0; 

		// SALIDA
		txtPrecioGatito.setText("" + precioGatito);
		txtDescuentoGatito.setText("" + descuentoGatito);
		txtSalidaGatito.setText("--*--*--*--DATOS DE COMPRA--*--*--*--");
		txtSalidaGatito.append("\nProducto: " + designGatito);
		txtSalidaGatito.append("\nImporte: " + importeGatito);
		txtSalidaGatito.append("\nDescuento: " + descuentoGatito);
		txtSalidaGatito.append("\nTotal a pagar: S/." + totalGatito);

		//BOLETA FINAL - GLOBALES
		Globales.acumuladoTotal = Globales.acumuladoTotal + totalGatito; //<-- nuevo acumulado = ya había + lo que acabo de comprar/agregar
		
		Globales.listaProductos = Globales.listaProductos
				+ designGatito + " | Cant: " + cantidadGatito
				+ " | Total: S/." + totalGatito + "\n";
		Globales.contadorItems = Globales.contadorItems + cantidadGatito;
	}

	protected void actionPerformedCboTipos(ActionEvent arg0) {
		int tiposGatito;
		tiposGatito = cboTipos.getSelectedIndex();

		if (tiposGatito == 0)
			txtPrecioGatito.setText("S/18.0");
		else if (tiposGatito == 1)
			txtPrecioGatito.setText("S/20.0");
		else if (tiposGatito == 2)
			txtPrecioGatito.setText("S/25.0");
		else if (tiposGatito == 3)
			txtPrecioGatito.setText("S/20.0");
	}

	protected void actionPerformedBtnLimpiar(ActionEvent arg0) {
		txtCantidadGatito.setText("");
		txtPrecioGatito.setText("");
		txtDescuentoGatito.setText("");
		txtSalidaGatito.setText("");
	}

	protected void actionPerformedBtnIrABoleta(ActionEvent arg0) {
		FormularioBoleta fBoleta = new FormularioBoleta();
		fBoleta.setVisible(true);
		this.dispose();
	}

	protected void actionPerformedBtnSeguirComprando(ActionEvent arg0) {
		FormularioTiendaRopa fTiendaRopa = new FormularioTiendaRopa();
		fTiendaRopa.setVisible(true);
		this.dispose();
	}
}