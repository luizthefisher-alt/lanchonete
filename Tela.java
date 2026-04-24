package Aula11;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import java.awt.Font;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JRadioButton;
import javax.swing.JCheckBox;
import javax.swing.JButton;

public class Tela extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Tela frame = new Tela();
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
	public Tela() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 627, 444);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(128, 128, 128));
		contentPane.setForeground(new Color(192, 192, 192));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblTitulo = new JLabel("Faça seu pedido: ");
		lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblTitulo.setBounds(59, 26, 193, 30);
		contentPane.add(lblTitulo);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\fast-food.png"));
		lblNewLabel.setBounds(10, -39, 203, 153);
		contentPane.add(lblNewLabel);
		
		JPanel panel = new JPanel();
		panel.setBounds(39, 72, 527, 299);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblLanche = new JLabel("Escolha um lanche: ");
		lblLanche.setBounds(76, 11, 122, 15);
		panel.add(lblLanche);
		lblLanche.setFont(new Font("Tahoma", Font.ITALIC, 12));
		
		JComboBox cmBoxLanche = new JComboBox();
		cmBoxLanche.setBounds(76, 37, 122, 22);
		panel.add(cmBoxLanche);
		cmBoxLanche.setBackground(new Color(255, 255, 128));
		cmBoxLanche.setFont(new Font("Tahoma", Font.BOLD, 14));
		cmBoxLanche.setModel(new DefaultComboBoxModel(new String[] {"", "X-Burguer", "X-Salada", "X-Bacon"}));
		
		JLabel lblEscolhaOTamanho = new JLabel("Escolha o tamanho: ");
		lblEscolhaOTamanho.setFont(new Font("Tahoma", Font.ITALIC, 12));
		lblEscolhaOTamanho.setBounds(76, 77, 122, 15);
		panel.add(lblEscolhaOTamanho);
		
		JRadioButton RdGrande = new JRadioButton("Grande");
		RdGrande.setBackground(new Color(255, 255, 128));
		RdGrande.setBounds(76, 99, 65, 23);
		panel.add(RdGrande);
		
		JRadioButton RdMedia = new JRadioButton("Médio");
		RdMedia.setBackground(new Color(255, 255, 128));
		RdMedia.setBounds(143, 99, 65, 23);
		panel.add(RdMedia);
		
		JRadioButton RdPequeno = new JRadioButton("Pequeno");
		RdPequeno.setBackground(new Color(255, 255, 128));
		RdPequeno.setBounds(210, 99, 67, 23);
		panel.add(RdPequeno);
		
		JLabel lblNewLabel_1 = new JLabel("");
		lblNewLabel_1.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\icons8-french-fries-48.png"));
		lblNewLabel_1.setBounds(13, 77, 46, 31);
		panel.add(lblNewLabel_1);
		
		JLabel lblEscolhaABebida = new JLabel("Escolha a bebida: ");
		lblEscolhaABebida.setFont(new Font("Tahoma", Font.ITALIC, 12));
		lblEscolhaABebida.setBounds(76, 139, 122, 15);
		panel.add(lblEscolhaABebida);
		
		JComboBox cmBoxBebida = new JComboBox();
		cmBoxBebida.setBackground(new Color(255, 255, 128));
		cmBoxBebida.setModel(new DefaultComboBoxModel(new String[] {"", "Coca Cola", "Fanta", "Guarana"}));
		cmBoxBebida.setBounds(76, 165, 109, 22);
		panel.add(cmBoxBebida);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\icons8-burguer-48.png"));
		lblNewLabel_2.setBounds(13, 11, 46, 41);
		panel.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("");
		lblNewLabel_3.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\icons8-coca-cola-94.png"));
		lblNewLabel_3.setBounds(-9, 119, 79, 106);
		panel.add(lblNewLabel_3);
		
		JLabel lblAdicionais = new JLabel("Adicionais: ");
		lblAdicionais.setFont(new Font("Tahoma", Font.ITALIC, 12));
		lblAdicionais.setBounds(76, 210, 122, 15);
		panel.add(lblAdicionais);
		
		JCheckBox chchNuggets = new JCheckBox("Nuggets\r\n\r\n");
		chchNuggets.setBackground(new Color(255, 255, 128));
		chchNuggets.setBounds(76, 223, 65, 22);
		panel.add(chchNuggets);
		
		JCheckBox chckSorvete = new JCheckBox("Sorvete");
		chckSorvete.setBackground(new Color(255, 255, 128));
		chckSorvete.setBounds(143, 223, 65, 23);
		panel.add(chckSorvete);
		
		JCheckBox chckCheddar = new JCheckBox("Cheddar");
		chckCheddar.setBackground(new Color(255, 255, 128));
		chckCheddar.setBounds(204, 223, 97, 23);
		panel.add(chckCheddar);
		
		JButton btnPedir = new JButton("Pedir");
		btnPedir.setBackground(new Color(255, 255, 128));
		btnPedir.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\fast-food.png"));
		btnPedir.setBounds(401, 239, 116, 49);
		panel.add(btnPedir);

	}
}
