import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextArea;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;

public class DialogoProblemas extends JFrame implements ActionListener {

	private JPanel contentPane;
	private JLabel lblConsultaDeProblemas;
	private JLabel lblSiEncuentraUn;
	private JTextArea txtS;
	private JButton btnVolverALa;
	private JLabel label;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					DialogoProblemas frame = new DialogoProblemas();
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
	public DialogoProblemas() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 728, 481);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		lblConsultaDeProblemas = new JLabel("CONSULTA DE PROBLEMAS");
		lblConsultaDeProblemas.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 28));
		lblConsultaDeProblemas.setBounds(152, -1, 458, 92);
		contentPane.add(lblConsultaDeProblemas);
		
		lblSiEncuentraUn = new JLabel("Si encuentra un fallo en nuestro sistema, por favor, consulta a estos intermedios de comunicaci\u00F3n:");
		lblSiEncuentraUn.setFont(new Font("Trebuchet MS", Font.PLAIN, 14));
		lblSiEncuentraUn.setBounds(10, 96, 690, 14);
		contentPane.add(lblSiEncuentraUn);
		
		txtS = new JTextArea();
		txtS.setEditable(false);
		txtS.setFont(new Font("Mongolian Baiti", Font.BOLD, 13));
		txtS.setText("N\u00FAmeros:\r\n-934 221 985\r\n-929 309 238\r\n-979 654 852\r\n-922 990 664\r\nEmails:\r\n-SoporteAlejandro@gmail.com\r\n-SoporteDana@gmail.com\r\n-SoporteClauido@gmail.com\r\n-SoporteDara@gmail.com");
		txtS.setBounds(10, 147, 319, 240);
		contentPane.add(txtS);
		
		btnVolverALa = new JButton("Volver a la ventana principal");
		btnVolverALa.addActionListener(this);
		btnVolverALa.setBounds(500, 408, 200, 23);
		contentPane.add(btnVolverALa);
		
		label = new JLabel("");
		label.setIcon(new ImageIcon(DialogoProblemas.class.getResource("/img/consulta.jpg")));
		label.setBounds(350, 147, 350, 240);
		contentPane.add(label);
	}

	public void actionPerformed(ActionEvent arg0) {
		if (arg0.getSource() == btnVolverALa) {
			actionPerformedBtnVolverALa(arg0);
		}
	}
	protected void actionPerformedBtnVolverALa(ActionEvent arg0) {
		FormularioTiendaRopa FTiendaRopa = new FormularioTiendaRopa();
		FTiendaRopa.setVisible(true);
		this.dispose();
	}
}
