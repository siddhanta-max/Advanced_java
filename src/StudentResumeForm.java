import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StudentResumeForm extends JFrame implements ActionListener {
    // Form Components
    private JTextField txtName;
    private JSpinner spinnerDOB;
    private JTextArea txtDetails;
    private JButton btnGenerate;

    // Output Component
    private JTextArea txtResumeDisplay;

    public StudentResumeForm() {
        // Window Settings
        setTitle("Student Resume Generator");
        setSize(500, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Form Panel (Input)
        JPanel panelInput = new JPanel(new GridBagLayout());
        panelInput.setBorder(BorderFactory.createTitledBorder("Enter Student Details"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Name Row
        gbc.gridx = 0; gbc.gridy = 0;
        panelInput.add(new JLabel("Full Name:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        txtName = new JTextField();
        panelInput.add(txtName, gbc);

        // DOB Row (Using JSpinner with DateModel)
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.0;
        panelInput.add(new JLabel("Date of Birth:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        SpinnerDateModel dateModel = new SpinnerDateModel();
        spinnerDOB = new JSpinner(dateModel);
        JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(spinnerDOB, "yyyy-MM-dd");
        spinnerDOB.setEditor(dateEditor);
        panelInput.add(spinnerDOB, gbc);

        // Details Row
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.0;
        gbc.anchor = GridBagConstraints.NORTH;
        panelInput.add(new JLabel("Academic Details:"), gbc);
        gbc.gridx = 1; gbc.weightx = 1.0;
        txtDetails = new JTextArea(5, 20);
        txtDetails.setLineWrap(true);
        txtDetails.setWrapStyleWord(true);
        panelInput.add(new JScrollPane(txtDetails), gbc);

        // Submit Button
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        btnGenerate = new JButton("Generate Resume");
        btnGenerate.addActionListener(this); // Registering the listener
        panelInput.add(btnGenerate, gbc);

        // Output Panel (Display Resume)
        JPanel panelOutput = new JPanel(new BorderLayout());
        panelOutput.setBorder(BorderFactory.createTitledBorder("Generated Resume"));

        txtResumeDisplay = new JTextArea();
        txtResumeDisplay.setEditable(false);
        txtResumeDisplay.setFont(new Font("Monospaced", Font.PLAIN, 12));
        panelOutput.add(new JScrollPane(txtResumeDisplay), BorderLayout.CENTER);

        // Add Main Panels to Frame
        add(panelInput, BorderLayout.NORTH);
        add(panelOutput, BorderLayout.CENTER);
    }

    // Implementing ActionListener interface
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnGenerate) {
            String name = txtName.getText().trim();
            java.util.Date dob = (java.util.Date) spinnerDOB.getValue();
            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("MMMM dd, yyyy");
            String formattedDOB = sdf.format(dob);
            String details = txtDetails.getText().trim();

            // Validation
            if (name.isEmpty() || details.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Build Resume Format
            StringBuilder resume = new StringBuilder();
            resume.append("====================================================\n");
            resume.append("                      RESUME                        \n");
            resume.append("====================================================\n\n");
            resume.append(String.format(" NAME          : %s\n", name.toUpperCase()));
            resume.append(String.format(" DATE OF BIRTH : %s\n", formattedDOB));
            resume.append("----------------------------------------------------\n");
            resume.append(" PROFESSIONAL & ACADEMIC SUMMARY:\n");
            resume.append("----------------------------------------------------\n");
            resume.append(details).append("\n\n");
            resume.append("====================================================");

            // Display Resume
            txtResumeDisplay.setText(resume.toString());
        }
    }

    public static void main(String[] args) {
        // Run UI on Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            new StudentResumeForm().setVisible(true);
        });
    }
}
