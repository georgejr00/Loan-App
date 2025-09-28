
package za.ac.mycput.loanappgui;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class LoanAppGUI extends JFrame implements ActionListener {
    private JPanel pnlCenter;
    private JPanel pnlSouth;
    private JPanel pnl1Group;
    private JPanel pnl2Group;
    
    private JLabel lblCustName;
    private JTextField txtCustName;
    
    private JLabel lblCustSname;
    private JTextField txtCustSname;
    
    private JLabel lblIdNo;
    private JTextField txtIdNo;
    
    private JLabel lblRegular;
    private JRadioButton rb1Yes;
    private JRadioButton rb1No;
    private ButtonGroup rb1Group;
    
    private JLabel lblBankName;
    private JTextField txtBankName;
    
    private JLabel lblCardNo;
    private JTextField txtCardNo;
    
    private JLabel lblBranchCode;
    private JTextField txtBranchCode;
    
    private JLabel lblLoanAmount;
    private JTextField txtLoanAmount;
    
    private JLabel lblQualify;
    private JRadioButton rb2Yes;
    private JRadioButton rb2No;
    private ButtonGroup rb2Group;
    
    private JButton btnSave;
    private JButton btnDisplay;
    private JButton btnCancel;
    
    public LoanAppGUI() {
        super("Loan App");
        pnlCenter = new JPanel();
        lblCustName = new JLabel("Customer Name: ");
        txtCustName = new JTextField();
        lblCustSname = new JLabel("Customer Surname: ");
        txtCustSname = new JTextField();
        lblIdNo = new JLabel("Customer ID: ");
        txtIdNo = new JTextField();
        
        lblRegular = new JLabel("Are you a regular customer? ");
        rb1Yes = new JRadioButton("Yes");
        rb1No = new JRadioButton("No");
        rb1Group = new ButtonGroup();
        rb1Group.add(rb1Yes);
        rb1Group.add(rb1No);
        pnl1Group = new JPanel();
        pnl1Group.setLayout(new GridLayout(1,2));
        pnl1Group.add(rb1Yes);
        pnl1Group.add(rb1No);
        
        lblBankName = new JLabel("Bank Name: ");
        txtBankName = new JTextField();
        lblCardNo = new JLabel("Card Number: ");
        txtCardNo = new JTextField();
        lblBranchCode = new JLabel("Branch Number: ");
        txtBranchCode = new JTextField();
        lblLoanAmount = new JLabel("Loan Amount: ");
        txtLoanAmount = new JTextField();
        
        lblQualify = new JLabel("Do you qualify for a loan? ");
        rb2Yes = new JRadioButton("Yes");
        rb2No = new JRadioButton("No");
        rb2Group = new ButtonGroup();
        rb2Group.add(rb2Yes);
        rb2Group.add(rb2No);
        pnl2Group = new JPanel(); 
        pnl2Group.setLayout(new GridLayout(1,2));
        pnl2Group.add(rb2Yes);
        pnl2Group.add(rb2No);
        
        pnlSouth = new JPanel();
        btnSave = new JButton("Save");
        btnDisplay = new JButton("Display");
        btnCancel = new JButton("Cancel");
    }
    public void setGUI() {
        pnlCenter.setLayout(new GridLayout(9, 2));
        pnlCenter.setBorder(new EmptyBorder(5, 5, 5, 5));
        pnlCenter.add(lblCustName);
        pnlCenter.add(txtCustName);
        pnlCenter.add(lblCustSname);
        pnlCenter.add(txtCustSname);
        pnlCenter.add(lblIdNo);
        pnlCenter.add(txtIdNo);
        pnlCenter.add(lblRegular);
        pnlCenter.add(pnl1Group);
        pnlCenter.add(lblBankName);
        pnlCenter.add(txtBankName);
        pnlCenter.add(lblCardNo);
        pnlCenter.add(txtCardNo);
        pnlCenter.add(lblBranchCode);
        pnlCenter.add(txtBranchCode);
        pnlCenter.add(lblLoanAmount);
        pnlCenter.add(txtLoanAmount);
        pnlCenter.add(lblQualify);
        pnlCenter.add(pnl2Group);
        
        pnlSouth.setLayout(new GridLayout(1,3));
        pnlSouth.setBorder(new EmptyBorder(5, 5, 5, 5));
        pnlSouth.add(btnSave);
        pnlSouth.add(btnDisplay);
        pnlSouth.add(btnCancel);
        
        // Listeners
        btnSave.addActionListener(this);
        btnDisplay.addActionListener(this);
        btnCancel.addActionListener(this);
        
        // JFrame Specifications
        this.add(pnlCenter, BorderLayout.CENTER);
        this.add(pnlSouth, BorderLayout.SOUTH);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        this.setVisible(true);
        this.pack();
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnSave) {
            
            // *** code functionality
            // assign all variables entered (by user) to a string/boolean
            // create a userDB object and call the save method
            
            
        } else if (e.getSource() == btnDisplay) {

            // *** code functionality
            // make use of JOptionPane to display a pop up of the information entered
            
        } else if (e.getSource() == btnCancel) {
            
            // simply exits the program
            System.exit(0);
        }
    }
}

