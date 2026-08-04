import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class MediaPollito extends JDialog implements ActionListener {

	private final JPanel contentPanel = new JPanel();
	private JTextField txtP;
	private JTextField txtC;
	private JTextField txtD;
	private JTextArea txtS;
	private JButton btnProcesar;
	private JButton btnLimpiar;
	private JButton btnBoleta;
	private JButton button;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		try {
			MediaPollito dialog = new MediaPollito();
			dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
			dialog.setVisible(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create the dialog.
	 */
	public MediaPollito() {
		setTitle("Medias de pollito");
		setBounds(100, 100, 900, 500);
		getContentPane().setLayout(new BorderLayout());
		contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
		getContentPane().add(contentPanel, BorderLayout.CENTER);
		contentPanel.setLayout(null);
		{
			JLabel lblNewLabel = new JLabel("");
			lblNewLabel.setIcon(new ImageIcon(MediaPollito.class.getResource("/img/media2.png")));
			lblNewLabel.setBounds(78, 111, 160, 160);
			contentPanel.add(lblNewLabel);
		}
		{
			JLabel lblMediasDePollito = new JLabel("Medias de Pollito");
			lblMediasDePollito.setFont(new Font("Rockwell", Font.PLAIN, 30));
			lblMediasDePollito.setBounds(304, 44, 268, 30);
			contentPanel.add(lblMediasDePollito);
		}
		{
			JLabel lblPrecio = new JLabel("Precio:");
			lblPrecio.setFont(new Font("Tahoma", Font.PLAIN, 15));
			lblPrecio.setBounds(284, 125, 61, 14);
			contentPanel.add(lblPrecio);
		}
		{
			txtP = new JTextField();
			txtP.setForeground(new Color(205, 92, 92));
			txtP.setFont(new Font("Rockwell", Font.PLAIN, 15));
			txtP.setEditable(false);
			txtP.setBounds(383, 124, 86, 20);
			contentPanel.add(txtP);
			txtP.setColumns(10);
			
		}
		{
			JLabel lblcantidadPollito = new JLabel("cantidad:");
			lblcantidadPollito.setFont(new Font("Tahoma", Font.PLAIN, 15));
			lblcantidadPollito.setBounds(284, 177, 75, 14);
			contentPanel.add(lblcantidadPollito);
		}
		{
			txtC = new JTextField();
			txtC.setBounds(383, 176, 86, 20);
			contentPanel.add(txtC);
			txtC.setColumns(10);
		}
		{
			txtD = new JTextField();
			txtD.setEditable(false);
			txtD.setBounds(383, 229, 86, 20);
			contentPanel.add(txtD);
			txtD.setColumns(10);
		}
		{
			JLabel lblDescuento = new JLabel("Descuento:");
			lblDescuento.setFont(new Font("Tahoma", Font.PLAIN, 15));
			lblDescuento.setBounds(284, 232, 89, 14);
			contentPanel.add(lblDescuento);
		}
		{
			btnProcesar = new JButton("Procesar");
			btnProcesar.setIcon(new ImageIcon(MediaPollito.class.getResource("/img/Check.jpg")));
			btnProcesar.addActionListener(this);
			btnProcesar.setFont(new Font("Rockwell", Font.PLAIN, 15));
			btnProcesar.setBounds(613, 141, 120, 25);
			contentPanel.add(btnProcesar);
		}
		{
			txtS = new JTextArea();
			txtS.setBounds(497, 243, 260, 130);
			contentPanel.add(txtS);
		}
		{
			btnLimpiar = new JButton("Limpiar");
			btnLimpiar.setIcon(new ImageIcon(MediaPollito.class.getResource("/img/Limpiar.jpg")));
			btnLimpiar.setFont(new Font("Rockwell", Font.PLAIN, 15));
			btnLimpiar.addActionListener(this);
			btnLimpiar.setBounds(613, 191, 120, 25);
			contentPanel.add(btnLimpiar);
		}
		{
			btnBoleta = new JButton("Boleta final");
			btnBoleta.setIcon(new ImageIcon(MediaPollito.class.getResource("/img/boleto16.png")));
			btnBoleta.setFont(new Font("Rockwell", Font.PLAIN, 14));
			btnBoleta.addActionListener(this);
			btnBoleta.setBounds(405, 404, 137, 24);
			contentPanel.add(btnBoleta);
		}
		{
			button = new JButton("Seguir Comprando");
			button.setIcon(new ImageIcon(MediaPollito.class.getResource("/img/shopping-cart 14.png")));
			button.addActionListener(this);
			button.setFont(new Font("Rockwell", Font.PLAIN, 14));
			button.setBounds(585, 404, 188, 24);
			contentPanel.add(button);
		}
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == button) {
			actionPerformedButton(e);
		}
		if (e.getSource() == btnBoleta) {
		    actionPerformedBtnBoleta(e);
		}
		if (e.getSource() == btnLimpiar) {
			actionPerformedBtnLimpiar(e);
		}
		if (e.getSource() == btnProcesar) {
			actionPerformedBtnProcesar(e);
		}
	}
	
	protected void actionPerformedBtnProcesar(ActionEvent e) {
		//VARIABLES
		int cantidadPollito;
		double precio=18.0, importePollito, descuentoPollito, totalPollito;
		
		//DATOS
		cantidadPollito = Integer.parseInt(txtC.getText());
		
		//PROCESO
		importePollito = precio * cantidadPollito;
		
		if (cantidadPollito >= 10)
			descuentoPollito = importePollito * 0.3;
		else if (cantidadPollito >= 8)
			descuentoPollito = importePollito * 0.15;
		else if (cantidadPollito >= 4)
			descuentoPollito = importePollito * 0.1;
		else
			descuentoPollito = 0;
		
		totalPollito = importePollito - descuentoPollito;
		
		//LIMPIAR
				totalPollito = importePollito - descuentoPollito;
				totalPollito = Math.round(totalPollito * 100.0) / 100.0;
		
		
		//SALIDA
		txtP.setText(""+precio);
		txtD.setText(""+descuentoPollito);
		
		txtS.setText("--*--*--*--DATOS DE COMPRA--*--*--*--");
		txtS.append("\ntotalPollito a pagar: " + totalPollito);
		txtS.append("\nEl importePollito de compra es:" +importePollito);

		//BOLETA FINAL - GLOBALES
				Globales.acumuladoTotal = Globales.acumuladoTotal + totalPollito;
				Globales.listaProductos = Globales.listaProductos
				        + "Media de pollito | Cant: " + cantidadPollito
				        + " | Total: S/." + totalPollito + "\n";
				Globales.contadorItems = Globales.contadorItems + cantidadPollito;
			}
			
			protected void actionPerformedBtnBoleta(ActionEvent e) {
				FormularioBoleta fBoleta = new FormularioBoleta();
			    fBoleta.setVisible(true);
			    this.dispose();
		
			}
	
	//BOTÓN LIMPIAR 
	protected void actionPerformedBtnLimpiar(ActionEvent e) {
			    txtC.setText("");
			    txtP.setText("");
			    txtD.setText("");
			    txtS.setText("");
	}
	
	protected void actionPerformedButton(ActionEvent e) {
		 FormularioTiendaRopa fTiendaRopa = new FormularioTiendaRopa();
		    fTiendaRopa.setVisible(true);
		    this.dispose();
	}
}
