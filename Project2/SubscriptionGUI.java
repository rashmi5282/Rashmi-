package Project2;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;


public class SubscriptionGUI extends JFrame implements ActionListener {

    // ---------------------------------------------------------------
    // ArrayList to hold all plans
    // ---------------------------------------------------------------
    private ArrayList<AIModel> plans = new ArrayList<>();

    // ---------------------------------------------------------------
    // Text Fields
    // ---------------------------------------------------------------
    private JTextField tfModelName     = new JTextField(15);
    private JTextField tfPrice         = new JTextField(10);
    private JTextField tfParameter     = new JTextField(10);
    private JTextField tfContextWindow = new JTextField(10);
    private JTextField tfInitialValue  = new JTextField(10);  // prompts OR slots
    private JTextField tfPromptText    = new JTextField(20);
    private JTextField tfResponseLen   = new JTextField(8);
    private JTextField tfTeamMember    = new JTextField(15);
    private JTextField tfIndex         = new JTextField(5);

    // ---------------------------------------------------------------
    // Buttons
    // ---------------------------------------------------------------
    private JButton btnAddPersonal  = new JButton("Add Personal Plan");
    private JButton btnAddPro       = new JButton("Add Pro Plan");
    private JButton btnDisplayAll   = new JButton("Display All");
    private JButton btnClear        = new JButton("Clear");
    private JButton btnGivePrompt   = new JButton("Give a Prompt");
    private JButton btnAddMember    = new JButton("Add Team Member");
    private JButton btnRemoveMember = new JButton("Remove Team Member");
    private JButton btnCheckType    = new JButton("Check Plan Type");
    private JButton btnExport       = new JButton("Export to File");
    private JButton btnLoad         = new JButton("Load From File");

    // ---------------------------------------------------------------
    // Output Area
    // ---------------------------------------------------------------
    private JTextArea taOutput = new JTextArea(12, 55);

    // ---------------------------------------------------------------
    // Constructor
    // ---------------------------------------------------------------
    public SubscriptionGUI() {
        super("AI Subscription Manager");
        buildUI();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // ---------------------------------------------------------------
    // UI Construction
    // ---------------------------------------------------------------
    private void buildUI() {
        setLayout(new BorderLayout(8, 8));

        // --- Top: model input fields ---
        JPanel pInput = new JPanel(new GridBagLayout());
        pInput.setBorder(BorderFactory.createTitledBorder("Plan Details"));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(3, 5, 3, 5);
        g.anchor = GridBagConstraints.WEST;

        addRow(pInput, g, 0, "Model Name:",      tfModelName);
        addRow(pInput, g, 1, "Price (NPR/1L tokens):", tfPrice);
        addRow(pInput, g, 2, "Parameters (B):",  tfParameter);
        addRow(pInput, g, 3, "Context Window:",  tfContextWindow);
        addRow(pInput, g, 4, "Prompts / Slots:", tfInitialValue);

        // --- Middle: action panels ---
        JPanel pActions = new JPanel(new GridLayout(1, 2, 8, 0));

        // Prompt panel
        JPanel pPrompt = new JPanel(new GridBagLayout());
        pPrompt.setBorder(BorderFactory.createTitledBorder("Prompt (Personal Plan)"));
        GridBagConstraints gp = new GridBagConstraints();
        gp.insets = new Insets(3, 5, 3, 5);
        gp.anchor = GridBagConstraints.WEST;
        addRow(pPrompt, gp, 0, "Index No.:",    tfIndex);
        addRow(pPrompt, gp, 1, "Prompt Text:",  tfPromptText);
        addRow(pPrompt, gp, 2, "Response Len:", tfResponseLen);

        // Team panel
        JPanel pTeam = new JPanel(new GridBagLayout());
        pTeam.setBorder(BorderFactory.createTitledBorder("Team (Pro Plan)"));
        GridBagConstraints gt = new GridBagConstraints();
        gt.insets = new Insets(3, 5, 3, 5);
        gt.anchor = GridBagConstraints.WEST;
        addRow(pTeam, gt, 0, "Index No.:",    new JTextField(0)); // placeholder spacing
        addRow(pTeam, gt, 1, "Member Name:",  tfTeamMember);

        pActions.add(pPrompt);
        pActions.add(pTeam);

        // --- Buttons panel ---
        JPanel pButtons = new JPanel(new FlowLayout(FlowLayout.CENTER, 6, 4));
        for (JButton b : new JButton[]{
                btnAddPersonal, btnAddPro, btnDisplayAll, btnClear,
                btnGivePrompt, btnAddMember, btnRemoveMember,
                btnCheckType, btnExport, btnLoad}) {
            b.addActionListener(this);
            pButtons.add(b);
        }

        // --- Output area ---
        taOutput.setEditable(false);
        taOutput.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        JScrollPane sp = new JScrollPane(taOutput);
        sp.setBorder(BorderFactory.createTitledBorder("Output"));

        // --- Assemble ---
        JPanel pTop = new JPanel(new BorderLayout(4, 4));
        pTop.add(pInput,   BorderLayout.NORTH);
        pTop.add(pActions, BorderLayout.CENTER);
        pTop.add(pButtons, BorderLayout.SOUTH);

        add(pTop, BorderLayout.NORTH);
        add(sp,   BorderLayout.CENTER);
    }

    /** Helper: add a label+field row to a GridBagLayout panel. */
    private void addRow(JPanel panel, GridBagConstraints g,
                        int row, String label, JComponent field) {
        g.gridx = 0; g.gridy = row;
        panel.add(new JLabel(label), g);
        g.gridx = 1;
        panel.add(field, g);
    }

    // ---------------------------------------------------------------
    // ActionListener
    // ---------------------------------------------------------------
    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();
        if      (src == btnAddPersonal)  addPersonalPlan();
        else if (src == btnAddPro)       addProPlan();
        else if (src == btnDisplayAll)   displayAll();
        else if (src == btnClear)        clearFields();
        else if (src == btnGivePrompt)   givePrompt();
        else if (src == btnAddMember)    addTeamMember();
        else if (src == btnRemoveMember) removeTeamMember();
        else if (src == btnCheckType)    checkPlanType();
        else if (src == btnExport)       exportToFile();
        else if (src == btnLoad)         loadFromFile();
    }

    // ---------------------------------------------------------------
    // Button Handlers
    // ---------------------------------------------------------------

    /** Reads fields, creates a PersonalPlan, adds it to the ArrayList. */
    private void addPersonalPlan() {
        try {
            String name   = tfModelName.getText().trim();
            double price  = Double.parseDouble(tfPrice.getText().trim());
            int    param  = Integer.parseInt(tfParameter.getText().trim());
            String cw     = tfContextWindow.getText().trim();
            int    tokens = Integer.parseInt(tfInitialValue.getText().trim());

            if (name.isEmpty() || cw.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Model name and context window cannot be empty.",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            PersonalPlan pp = new PersonalPlan(name, price, param, cw, tokens);
            plans.add(pp);
            taOutput.setText("Personal Plan added at index " + (plans.size() - 1) + ".\n\n"
                           + pp.display());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Please enter valid numeric values for Price, Parameters, and Prompts.",
                "Number Format Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /** Reads fields, creates a ProPlan, adds it to the ArrayList. */
    private void addProPlan() {
        try {
            String name  = tfModelName.getText().trim();
            double price = Double.parseDouble(tfPrice.getText().trim());
            int    param = Integer.parseInt(tfParameter.getText().trim());
            String cw    = tfContextWindow.getText().trim();
            int    slots = Integer.parseInt(tfInitialValue.getText().trim());

            if (name.isEmpty() || cw.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Model name and context window cannot be empty.",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            ProPlan proPlan = new ProPlan(name, price, param, cw, slots);
            plans.add(proPlan);
            taOutput.setText("Pro Plan added at index " + (plans.size() - 1) + ".\n\n"
                           + proPlan.display());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Please enter valid numeric values for Price, Parameters, and Slots.",
                "Number Format Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /** Displays all plans in the output area. */
    private void displayAll() {
        if (plans.isEmpty()) {
            taOutput.setText("No plans in the list.");
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < plans.size(); i++) {
            sb.append("--- Index: ").append(i).append(" ---\n");
            sb.append(plans.get(i).display()).append("\n\n");
        }
        taOutput.setText(sb.toString());
    }

    /** Clears all text fields. */
    private void clearFields() {
        for (JTextField tf : new JTextField[]{
                tfModelName, tfPrice, tfParameter, tfContextWindow,
                tfInitialValue, tfPromptText, tfResponseLen,
                tfTeamMember, tfIndex}) {
            tf.setText("");
        }
        taOutput.setText("");
    }

    /** Enters a prompt for a PersonalPlan at the given index. */
    private void givePrompt() {
        int idx = getDisplayNumber();
        if (idx == -1) return;

        AIModel model = plans.get(idx);
        if (model instanceof PersonalPlan) {
            try {
                String prompt = tfPromptText.getText().trim();
                int    len    = Integer.parseInt(tfResponseLen.getText().trim());
                String result = ((PersonalPlan) model).enterPrompt(prompt, len);
                taOutput.setText(result);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                    "Response length must be a whole number.",
                    "Number Format Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this,
                "This operation is only available for Personal Plan subscriptions.",
                "Plan Type Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /** Adds a team member to a ProPlan at the given index. */
    private void addTeamMember() {
        int idx = getDisplayNumber();
        if (idx == -1) return;

        AIModel model = plans.get(idx);
        if (model instanceof ProPlan) {
            String member = tfTeamMember.getText().trim();
            if (member.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Please enter a team member name.",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            taOutput.setText(((ProPlan) model).addTeamMember(member));
        } else {
            JOptionPane.showMessageDialog(this,
                "Team collaboration is only available for Pro Plan subscriptions.",
                "Plan Type Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /** Removes a team member from a ProPlan at the given index. */
    private void removeTeamMember() {
        int idx = getDisplayNumber();
        if (idx == -1) return;

        AIModel model = plans.get(idx);
        if (model instanceof ProPlan) {
            String member = tfTeamMember.getText().trim();
            if (member.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Please enter a team member name to remove.",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            taOutput.setText(((ProPlan) model).removeTeamMember(member));
        } else {
            JOptionPane.showMessageDialog(this,
                "Team collaboration is only available for Pro Plan subscriptions.",
                "Plan Type Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Checks and displays the plan type (PersonalPlan or ProPlan)
     * for the object at the index entered in tfIndex.
     */
    private void checkPlanType() {
        int idx = getDisplayNumber();
        if (idx == -1) return;
        checkPlanType(idx);
    }

    /**
     * Determines and displays the plan type for a given index.
     * Uses instanceof to identify PersonalPlan or ProPlan.
     *
     * @param index valid ArrayList index
     */
    private void checkPlanType(int index) {
        AIModel model = plans.get(index);
        String type;
        if (model instanceof PersonalPlan) {
            type = "Personal Plan";
        } else if (model instanceof ProPlan) {
            type = "Pro Plan";
        } else {
            type = "Unknown Plan Type";
        }
        taOutput.setText("Index " + index + " is a: " + type);
        JOptionPane.showMessageDialog(this,
            "Index " + index + " → " + type,
            "Plan Type", JOptionPane.INFORMATION_MESSAGE);
    }

    /** Exports all plan details to a text file chosen by the user. */
    private void exportToFile() {
        if (plans.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No plans to export.",
                "Export", JOptionPane.WARNING_MESSAGE);
            return;
        }
        JFileChooser fc = new JFileChooser();
        fc.setSelectedFile(new File("subscription_plans.txt"));
        if (fc.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;

        File file = fc.getSelectedFile();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            for (int i = 0; i < plans.size(); i++) {
                AIModel m = plans.get(i);
                bw.write("=== Index: " + i + " ===");
                bw.newLine();
                bw.write(m.display());
                bw.newLine();
                // Write extra subclass details
                if (m instanceof PersonalPlan) {
                    bw.write("Available Tokens: " + ((PersonalPlan) m).getAvailableTokens());
                    bw.newLine();
                } else if (m instanceof ProPlan) {
                    bw.write("Available Slots: " + ((ProPlan) m).getAvailableSlots());
                    bw.newLine();
                }
                bw.newLine();
            }
            taOutput.setText("Data exported successfully to:\n" + file.getAbsolutePath());
            JOptionPane.showMessageDialog(this, "File saved successfully.",
                "Export", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                "Error writing file: " + ex.getMessage(),
                "File Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /** Loads a previously exported file and displays its content. */
    private void loadFromFile() {
        JFileChooser fc = new JFileChooser();
        if (fc.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) return;

        File file = fc.getSelectedFile();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line).append("\n");
            }
            // Display in a separate frame with a JTextArea
            JFrame loadFrame = new JFrame("Loaded File: " + file.getName());
            JTextArea ta = new JTextArea(sb.toString(), 20, 60);
            ta.setEditable(false);
            ta.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
            loadFrame.add(new JScrollPane(ta));
            loadFrame.pack();
            loadFrame.setLocationRelativeTo(this);
            loadFrame.setVisible(true);
            taOutput.setText("File loaded: " + file.getAbsolutePath());
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                "Error reading file: " + ex.getMessage(),
                "File Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // ---------------------------------------------------------------
    // Display Number Input Method
    // ---------------------------------------------------------------
    /**
     * Reads and validates the index number from tfIndex.
     * Initialises result to -1. Parses the input as integer and checks
     * it is within the valid ArrayList range. Shows an error dialog
     * for out-of-range or non-integer input.
     *
     * @return valid index, or -1 on any input error
     */
    private int getDisplayNumber() {
        int displayNumber = -1;
        try {
            int entered = Integer.parseInt(tfIndex.getText().trim());
            if (entered < 0 || entered >= plans.size()) {
                JOptionPane.showMessageDialog(this,
                    "Index " + entered + " is out of range. "
                    + "Valid range: 0 to " + (plans.size() - 1) + ".",
                    "Index Out of Range", JOptionPane.ERROR_MESSAGE);
            } else {
                displayNumber = entered;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Index must be a whole number (integer).",
                "Invalid Index", JOptionPane.ERROR_MESSAGE);
        }
        return displayNumber;
    }

    // ---------------------------------------------------------------
    // Main Method
    // ---------------------------------------------------------------
    /**
     * Entry point — launches the GUI from the command line.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(SubscriptionGUI::new);
    }
}