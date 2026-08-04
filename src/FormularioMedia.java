


import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class FormularioMedia extends JFrame implements ActionListener {

	private JPanel contentPane;
	private JLabel lblMedias;
	private JButton btnNewButton;
	private JButton btnNewButton_1;
	private JButton btnNewButton_2;
	private JButton btnNewButton_3;
	private JLabel lblMediasDeMaluma;
	private JLabel lblMediasDeGatito;
	private JLabel lblMediasTejidas;
	private JLabel lblMediasDePollito;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FormularioMedia frame = new FormularioMedia();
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
	public FormularioMedia() {
		setTitle("Medias OwO");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 800, 630);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		lblMedias = new JLabel("Medias");
		lblMedias.setFont(new Font("Rage Italic", Font.PLAIN, 60));
		lblMedias.setBounds(292, 21, 227, 94);
		contentPane.add(lblMedias);
		
		btnNewButton = new JButton("");
		btnNewButton.addActionListener(this);
		btnNewButton.setIcon(new ImageIcon(FormularioMedia.class.getResource("/img/media1.png")));
		btnNewButton.setBounds(429, 126, 160, 160);
		contentPane.add(btnNewButton);
		
		btnNewButton_1 = new JButton("");
		btnNewButton_1.addActionListener(this);
		btnNewButton_1.setIcon(new ImageIcon(FormularioMedia.class.getResource("/img/media2.png")));
		btnNewButton_1.setBounds(429, 344, 160, 160);
		contentPane.add(btnNewButton_1);
		
		btnNewButton_2 = new JButton("");
		btnNewButton_2.addActionListener(this);
		btnNewButton_2.setIcon(new ImageIcon(FormularioMedia.class.getResource("/img/media4.png")));
		btnNewButton_2.setBounds(166, 344, 160, 160);
		contentPane.add(btnNewButton_2);
		
		btnNewButton_3 = new JButton("");
		btnNewButton_3.addActionListener(this);
		btnNewButton_3.setIcon(new ImageIcon(FormularioMedia.class.getResource("/img/media3.png")));
		btnNewButton_3.setBounds(166, 126, 160, 160);
		contentPane.add(btnNewButton_3);
		
		lblMediasDeMaluma = new JLabel("Medias de Maluma");
		lblMediasDeMaluma.setFont(new Font("Courier New", Font.PLAIN, 16));
		lblMediasDeMaluma.setBounds(166, 297, 172, 20);
		contentPane.add(lblMediasDeMaluma);
		
		lblMediasDeGatito = new JLabel("Medias de gatito");
		lblMediasDeGatito.setFont(new Font("Courier New", Font.PLAIN, 16));
		lblMediasDeGatito.setBounds(439, 297, 172, 20);
		contentPane.add(lblMediasDeGatito);
		
		lblMediasTejidas = new JLabel("Medias tejidas");
		lblMediasTejidas.setFont(new Font("Courier New", Font.PLAIN, 16));
		lblMediasTejidas.setBounds(176, 515, 172, 20);
		contentPane.add(lblMediasTejidas);
		
		lblMediasDePollito = new JLabel("Medias de pollito");
		lblMediasDePollito.setFont(new Font("Courier New", Font.PLAIN, 16));
		lblMediasDePollito.setBounds(429, 515, 172, 20);
		contentPane.add(lblMediasDePollito);
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnNewButton_1) {
			actionPerformedBtnNewButton_1(e);
		}
		if (e.getSource() == btnNewButton_2) {
			actionPerformedBtnNewButton_2(e);
		}
		if (e.getSource() == btnNewButton) {
			actionPerformedBtnNewButton(e);
		}
		if (e.getSource() == btnNewButton_3) {
			actionPerformedBtnNewButton_3(e);
		}
	}
	protected void actionPerformedBtnNewButton_3(ActionEvent e) {
		MediaMaluma MediaM = new MediaMaluma();
		MediaM.setVisible(true);
		this.dispose();
	}
	protected void actionPerformedBtnNewButton(ActionEvent e) {
		MediaGatito MediaG = new MediaGatito();
		MediaG.setVisible(true);
		this.dispose();
	}
	protected void actionPerformedBtnNewButton_2(ActionEvent e) {
		MediaTiburon MediaT = new MediaTiburon();
		MediaT.setVisible(true);
		this.dispose();
	}
	protected void actionPerformedBtnNewButton_1(ActionEvent e) {
		MediaPollito MediaP = new MediaPollito();
		MediaP.setVisible(true);
		this.dispose();
	}
}
