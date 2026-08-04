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

public class MediaTiburon extends JDialog implements ActionListener {

	private final JPanel contentPanel = new JPanel();
	private JLabel lblNewLabel;
	private JLabel label;
	private JLabel label_1;
	private JLabel lblMediasTejidasDe;
	private JLabel lblMediasTejidas;
	private JLabel label_2;
	private JLabel lblMediasDeSnoopy;
	private JComboBox cboTipos;
	private JLabel lblPrecio;
	private JLabel lblMediasDePltano_1;
	private JLabel lblMediasDeCocodrilo;
	private JTextField txtPrecioTiburon;
	private JLabel lblCantidad;
	private JLabel lblDescuento;
	private JTextField txtCantidadTiburon;
	private JTextField txtDescuentoTiburon;
	private JTextArea txtSalidaTiburon;
	private JButton btnProcesar;
	private JButton btnLimpiar;
	private JButton btnIrABoleta;
	private JButton btnSeguirComprando;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			MediaTiburon dialog = new MediaTiburon();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public MediaTiburon() {
		setTitle("Medias tejidas");
		setBounds(100, 100, 1050, 550);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		
		lblNewLabel = new JLabel("New label");
		lblNewLabel.setIcon(new ImageIcon(MediaTiburon.class.getResource("/img/media4.png")));
		lblNewLabel.setBounds(91, 109, 130, 130);
		contentPanel.add(lblNewLabel);
		
		label = new JLabel("New label");
		label.setIcon(new ImageIcon(MediaTiburon.class.getResource("/img/media3_2.png")));
		label.setBounds(290, 109, 130, 130);
		contentPanel.add(label);
		
		label_1 = new JLabel("New label");
		label_1.setIcon(new ImageIcon(MediaTiburon.class.getResource("/img/media3_3.png")));
		label_1.setBounds(91, 320, 130, 130);
		contentPanel.add(label_1);
		
		lblMediasTejidasDe = new JLabel("Medias de tibur\u00F3n");
		lblMediasTejidasDe.setFont(new Font("Courier New", Font.PLAIN, 14));
		lblMediasTejidasDe.setBounds(91, 250, 142, 14);
		contentPanel.add(lblMediasTejidasDe);
		
		lblMediasTejidas = new JLabel("Medias tejidas");
		lblMediasTejidas.setFont(new Font("Rockwell", Font.PLAIN, 25));
		lblMediasTejidas.setBounds(341, 45, 276, 30);
		contentPanel.add(lblMediasTejidas);
		
		label_2 = new JLabel("New label");
		label_2.setIcon(new ImageIcon(MediaTiburon.class.getResource("/img/media3_4.png")));
		label_2.setBounds(290, 320, 130, 130);
		contentPanel.add(label_2);
		
		lblMediasDeSnoopy = new JLabel("Medias de Snoopy");
		lblMediasDeSnoopy.setFont(new Font("Courier New", Font.PLAIN, 14));
		lblMediasDeSnoopy.setBounds(290, 250, 130, 14);
		contentPanel.add(lblMediasDeSnoopy);
		
		cboTipos = new JComboBox();
		cboTipos.addActionListener(this);
		cboTipos.setFont(new Font("Rockwell", Font.PLAIN, 15));
		cboTipos.setModel(new DefaultComboBoxModel(new String[] {"Medias de tibur\u00F3n", "Medias de Snoopy", "Medias de pl\u00E1tano", "Medias de cocodrilo"}));
		cboTipos.setBounds(632, 84, 186, 25);
		contentPanel.add(cboTipos);
		
		lblPrecio = new JLabel("Precio:");
		lblPrecio.setFont(new Font("Rockwell", Font.PLAIN, 15));
		lblPrecio.setBounds(558, 148, 71, 14);
		contentPanel.add(lblPrecio);
		
		lblMediasDePltano_1 = new JLabel("Medias de pl\u00E1tano");
		lblMediasDePltano_1.setFont(new Font("Courier New", Font.PLAIN, 14));
		lblMediasDePltano_1.setBounds(87, 458, 160, 14);
		contentPanel.add(lblMediasDePltano_1);
		
		lblMediasDeCocodrilo = new JLabel("Medias de cocodrilo");
		lblMediasDeCocodrilo.setFont(new Font("Courier New", Font.PLAIN, 14));
		lblMediasDeCocodrilo.setBounds(271, 459, 178, 14);
		contentPanel.add(lblMediasDeCocodrilo);
		
		txtPrecioTiburon = new JTextField();
		txtPrecioTiburon.setFont(new Font("Rockwell", Font.PLAIN, 15));
		txtPrecioTiburon.setForeground(new Color(0, 139, 139));
		txtPrecioTiburon.setEditable(false);
		txtPrecioTiburon.setBounds(700, 147, 86, 20);
		contentPanel.add(txtPrecioTiburon);
		txtPrecioTiburon.setColumns(10);
		
		lblCantidad = new JLabel("Cantidad:");
		lblCantidad.setFont(new Font("Rockwell", Font.PLAIN, 15));
		lblCantidad.setBounds(558, 204, 86, 14);
		contentPanel.add(lblCantidad);
		
		lblDescuento = new JLabel("Descuento:");
		lblDescuento.setFont(new Font("Rockwell", Font.PLAIN, 15));
		lblDescuento.setBounds(560, 267, 84, 14);
		contentPanel.add(lblDescuento);
		
		txtCantidadTiburon = new JTextField();
		txtCantidadTiburon.setBounds(700, 203, 86, 20);
		contentPanel.add(txtCantidadTiburon);
		txtCantidadTiburon.setColumns(10);
		
		txtDescuentoTiburon = new JTextField();
		txtDescuentoTiburon.setEditable(false);
		txtDescuentoTiburon.setColumns(10);
		txtDescuentoTiburon.setBounds(700, 266, 86, 20);
		contentPanel.add(txtDescuentoTiburon);
		
		txtSalidaTiburon = new JTextArea();
		txtSalidaTiburon.setBounds(632, 305, 295, 122);
		contentPanel.add(txtSalidaTiburon);
		
		btnProcesar = new JButton("Procesar");
		btnProcesar.setIcon(new ImageIcon(MediaTiburon.class.getResource("/img/Check.jpg")));
		btnProcesar.addActionListener(this);
		btnProcesar.setFont(new Font("Rockwell", Font.PLAIN, 15));
		btnProcesar.setBounds(866, 189, 120, 25);
		contentPanel.add(btnProcesar);

		btnLimpiar = new JButton("Limpiar");
		btnLimpiar.setIcon(new ImageIcon(MediaTiburon.class.getResource("/img/Limpiar.jpg")));
		btnLimpiar.addActionListener(this);
		btnLimpiar.setFont(new Font("Rockwell", Font.PLAIN, 15));
		btnLimpiar.setBounds(866, 233, 120, 25);
		contentPanel.add(btnLimpiar);

		btnIrABoleta = new JButton("Boleta Final");
		btnIrABoleta.setIcon(new ImageIcon(MediaTiburon.class.getResource("/img/boleto16.png")));
		btnIrABoleta.addActionListener(this);
		btnIrABoleta.setFont(new Font("Rockwell", Font.PLAIN, 14));
		btnIrABoleta.setBounds(571, 452, 151, 24);
		contentPanel.add(btnIrABoleta);

		btnSeguirComprando = new JButton("Seguir comprando");
		btnSeguirComprando.setIcon(new ImageIcon(MediaTiburon.class.getResource("/img/shopping-cart 14.png")));
		btnSeguirComprando.addActionListener(this);
		btnSeguirComprando.setFont(new Font("Rockwell", Font.PLAIN, 14));
		btnSeguirComprando.setBounds(781, 452, 178, 24);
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
		int cantidadTiburon, tiposTiburon;
		double importeTiburon, descuentoTiburon, totalTiburon, precioTiburon = 0;
		String designTiburon = "";

		// DATOS
		cantidadTiburon = Integer.parseInt(txtCantidadTiburon.getText());
		tiposTiburon = cboTipos.getSelectedIndex();

		// DATOS (Combo)
		switch (tiposTiburon) {
		case 0:
			precioTiburon = 32.0;
			designTiburon = "Medias de tibur\u00F3n";
			break;
		case 1:
			precioTiburon = 27.0;
			designTiburon = "Medias de Snoopy";
			break;
		case 2:
			precioTiburon = 40.0;
			designTiburon = "Medias de pl\u00E1tano";
			break;
		case 3:
			precioTiburon = 37.0;
			designTiburon = "Medias de cocodrilo";
			break;
		default:
			precioTiburon = 0;
		}

		// IMPORTE
		importeTiburon = precioTiburon * cantidadTiburon;

		// DESCUENTO
		if (cantidadTiburon >= 10)
			descuentoTiburon = importeTiburon * 0.3;
		else if (cantidadTiburon >= 8)
			descuentoTiburon = importeTiburon * 0.15;
		else if (cantidadTiburon >= 4)
			descuentoTiburon = importeTiburon * 0.1;
		else
			descuentoTiburon = 0;

		// TOTAL
		totalTiburon = importeTiburon - descuentoTiburon;
		totalTiburon = Math.round(totalTiburon * 100.0) / 100.0; 

		// SALIDA 
		txtPrecioTiburon.setText("" + precioTiburon);
		txtDescuentoTiburon.setText("" + descuentoTiburon);
		txtSalidaTiburon.setText("--*--*--*--DATOS DE COMPRA--*--*--*--");
		txtSalidaTiburon.append("Producto: " + designTiburon);
		txtSalidaTiburon.append("\nTotal a pagar: S/." + totalTiburon);
		txtSalidaTiburon.append("\nEl importe de compra es: " + importeTiburon);

		//BOLETA FINAL - GLOBALES
		Globales.acumuladoTotal = Globales.acumuladoTotal + totalTiburon;
		Globales.listaProductos = Globales.listaProductos
				+ designTiburon + " | Cant: " + cantidadTiburon
				+ " | Total: S/." + totalTiburon + "\n";
		Globales.contadorItems = Globales.contadorItems + cantidadTiburon;
	}

	// PRECIOS SIN PROCESAR
	protected void actionPerformedCboTipos(ActionEvent arg0) {
		int tiposTiburon;
		tiposTiburon = cboTipos.getSelectedIndex();

		if (tiposTiburon == 0)
			txtPrecioTiburon.setText("S/32.0");
		else if (tiposTiburon == 1)
			txtPrecioTiburon.setText("S/27.0");
		else if (tiposTiburon == 2)
			txtPrecioTiburon.setText("S/40.0");
		else if (tiposTiburon == 3)
			txtPrecioTiburon.setText("S/37.0");
	}

	protected void actionPerformedBtnLimpiar(ActionEvent arg0) {
		txtCantidadTiburon.setText("");
		txtPrecioTiburon.setText("");
		txtDescuentoTiburon.setText("");
		txtSalidaTiburon.setText("");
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
