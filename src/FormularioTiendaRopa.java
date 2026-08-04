import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Color;
import javax.swing.ImageIcon;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JSeparator;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class FormularioTiendaRopa extends JFrame implements ActionListener {

	private JPanel contentPane;
	private JLabel lblTiendaDeRopa;
	private JLabel label;
	private JMenuBar menuBar;
	private JMenu mnFile;
	private JMenu mnFile_1;
	private JMenuItem mntmCasaca;
	private JMenuItem mntmPolo;
	private JMenuItem mntmPantaln;
	private JMenuItem mntmShort;
	private JMenuItem mntmMedias;
	private JMenu mnNew;
	private JMenuItem mntmJavaProject;
	private JSeparator separator;
	private JMenuItem mntmCloseAll;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FormularioTiendaRopa frame = new FormularioTiendaRopa();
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
	public FormularioTiendaRopa() {
		setTitle("Tienda de Ropa");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 726, 481);
		
		menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		
		mnFile_1 = new JMenu("Consulta");
		menuBar.add(mnFile_1);
		
		mnNew = new JMenu("Cont\u00E1ctanos");
		mnFile_1.add(mnNew);
		
		mntmJavaProject = new JMenuItem("Problemas");
		mntmJavaProject.addActionListener(this);
		mnNew.add(mntmJavaProject);
		
		separator = new JSeparator();
		mnFile_1.add(separator);
		
		mntmCloseAll = new JMenuItem("Close All");
		mntmCloseAll.addActionListener(this);
		mnFile_1.add(mntmCloseAll);
		
		mnFile = new JMenu("Vestimenta");
		menuBar.add(mnFile);
		
		mntmCasaca = new JMenuItem("Casaca");
		mntmCasaca.addActionListener(this);
		mntmCasaca.setIcon(new ImageIcon(FormularioTiendaRopa.class.getResource("/img/Casaca.jpg")));
		mnFile.add(mntmCasaca);
		
		mntmPolo = new JMenuItem("Polo");
		mntmPolo.addActionListener(this);
		mntmPolo.setIcon(new ImageIcon(FormularioTiendaRopa.class.getResource("/img/Polo.jpg")));
		mnFile.add(mntmPolo);
		
		mntmPantaln = new JMenuItem("Pantal\u00F3n");
		mntmPantaln.addActionListener(this);
		mntmPantaln.setIcon(new ImageIcon(FormularioTiendaRopa.class.getResource("/img/Pantalon.jpg")));
		mnFile.add(mntmPantaln);
		
		mntmShort = new JMenuItem("Short");
		mntmShort.addActionListener(this);
		mntmShort.setIcon(new ImageIcon(FormularioTiendaRopa.class.getResource("/img/Short.jpg")));
		mnFile.add(mntmShort);
		
		mntmMedias = new JMenuItem("Medias");
		mntmMedias.addActionListener(this);
		mntmMedias.setIcon(new ImageIcon(FormularioTiendaRopa.class.getResource("/img/Medias.jpg")));
		mnFile.add(mntmMedias);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(211, 211, 211));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		lblTiendaDeRopa = new JLabel("Tienda de Ropa");
		lblTiendaDeRopa.setForeground(new Color(51, 153, 204));
		lblTiendaDeRopa.setFont(new Font("Tw Cen MT Condensed Extra Bold", Font.BOLD, 28));
		lblTiendaDeRopa.setBounds(243, 11, 204, 48);
		contentPane.add(lblTiendaDeRopa);
		
		label = new JLabel("");
		label.setIcon(new ImageIcon(FormularioTiendaRopa.class.getResource("/img/TR.jpg")));
		label.setBounds(98, 75, 520, 311);
		contentPane.add(label);
	}
	public void actionPerformed(ActionEvent arg0) {
		if (arg0.getSource() == mntmShort) {
			actionPerformedMntmShort(arg0);
		}
		if (arg0.getSource() == mntmMedias) {
			actionPerformedMntmMedias(arg0);
		}
		if (arg0.getSource() == mntmPantaln) {
			actionPerformedMntmPantaln(arg0);
		}
		if (arg0.getSource() == mntmJavaProject) {
			actionPerformedMntmJavaProject(arg0);
		}
		if (arg0.getSource() == mntmPolo) {
			actionPerformedMntmPolo(arg0);
		}
		if (arg0.getSource() == mntmCloseAll) {
			actionPerformedMntmCloseAll(arg0);
		}
		if (arg0.getSource() == mntmCasaca) {
			actionPerformedMntmCasaca(arg0);
		}
	}
	protected void actionPerformedMntmCasaca(ActionEvent arg0) {
		FormularioCasaca FCasaca = new FormularioCasaca();
		FCasaca.setVisible(true);
		this.dispose();
	}
	protected void actionPerformedMntmCloseAll(ActionEvent arg0) {
		System.exit(0);
	}
	protected void actionPerformedMntmPolo(ActionEvent arg0) {
		DialogoPolo DPolo = new DialogoPolo();
		DPolo.setVisible(true);
		this.dispose();
	}
	protected void actionPerformedMntmJavaProject(ActionEvent arg0) {
		DialogoProblemas DProblemas = new DialogoProblemas();
		DProblemas.setVisible(true);
		this.dispose();
	}
	protected void actionPerformedMntmPantaln(ActionEvent arg0) {
		DialogoPantalon DPantalon = new DialogoPantalon();
		DPantalon.setVisible(true);
		this.dispose();
	}
	protected void actionPerformedMntmMedias(ActionEvent arg0) {
		FormularioMedia FMedia = new FormularioMedia();
		FMedia.setVisible(true);
		this.dispose();
	}
	protected void actionPerformedMntmShort(ActionEvent arg0) {
		DialogoShort DShort = new DialogoShort();
		DShort.setVisible(true);
	}
}
