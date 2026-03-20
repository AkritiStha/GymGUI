// Swing Components
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;      
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JRadioButton;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;
import javax.swing.BorderFactory;
import javax.swing.Box;

// AWT Components
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Dimension;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Color;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// Utility Classes
import java.util.ArrayList;
import java.time.LocalDate;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.FileInputStream;
import java.io.FileReader;

/**
 * MAIN GUI CLASS: GymGUI
 * The graphical user interface for managing gym memberships.
 * Handles creation, modification, and display of both regular and premium members.
 * 
 * @author Akriti Shrestha
 */
public class GymGUI {
    /** ArrayList storing all gym members */
    private ArrayList<GymMember> members = new ArrayList<>();
    /** Main application window */
    private JFrame frame;

    // Text fields for common member attributes
    private JTextField idField, nameField, locationField, phoneField, emailField;
    private JTextField referralSourceField, paidAmountField, removalReasonField, trainerNameField;
    private JTextField regPlanPriceField, premPlanChargeField, discountAmountField;

    // Combo boxes for dates
    private JComboBox<String> dobYearComboBox, dobMonthComboBox, dobDayComboBox;
    private JComboBox<String> msYearComboBox, msMonthComboBox, msDayComboBox;

    // Radio buttons for gender
    private JRadioButton maleRadioButton, femaleRadioButton, otherRadioButton;
    private ButtonGroup genderGroup;

    // Combo box for regular member plan
    private JComboBox<String> planComboBox;

    // Add new constant for file paths
    private static final String MEMBER_DETAILS_FILE = "MemberDetails.txt";
    private static final String MEMBER_DATA_FILE = "gym_members.dat";

    /**
     * Constructs the Gym Management System GUI
     */
    public GymGUI() {
        createGUI();
    }

    /**
     * Initializes and configures all GUI components
     */
    private void createGUI() {
        frame = new JFrame("Gym Management System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1200, 800);
        
        // Use BorderLayout for the main frame
        frame.setLayout(new BorderLayout(10, 10));
        
        // Title Panel (North)
        JPanel titlePanel = createTitlePanel();
        frame.add(titlePanel, BorderLayout.NORTH);
        
        // Main Content Panel (Center)
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Member Information Panel
        JPanel memberInfoPanel = createMemberInfoPanel();
        mainPanel.add(memberInfoPanel, BorderLayout.NORTH);
        
        // Member Type Panels
        JPanel memberTypePanel = new JPanel(new GridLayout(1, 2, 10, 0));
        memberTypePanel.add(createRegularMemberPanel());
        memberTypePanel.add(createPremiumMemberPanel());
        mainPanel.add(memberTypePanel, BorderLayout.CENTER);
        
        // Buttons Panel
        JPanel buttonPanel = createButtonPanel();
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        frame.add(mainPanel, BorderLayout.CENTER);
        
        // Center the frame on screen
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private JPanel createTitlePanel() {
        JPanel panel = new JPanel();
        panel.setBackground(new Color(70, 130, 180));
        JLabel titleLabel = new JLabel("Gym Management System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        panel.add(titleLabel);
        return panel;
    }

    private JPanel createMemberInfoPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Member Information"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // First column (left)
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("ID:"), gbc);
        gbc.gridx = 1;
        panel.add(idField = new JTextField(15), gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        panel.add(nameField = new JTextField(15), gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Location:"), gbc);
        gbc.gridx = 1;
        panel.add(locationField = new JTextField(15), gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("Phone:"), gbc);
        gbc.gridx = 1;
        panel.add(phoneField = new JTextField(15), gbc);
        
        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        panel.add(emailField = new JTextField(15), gbc);
        
        // Spacer column for separation
        gbc.gridx = 2; gbc.gridy = 0; gbc.gridheight = 5;
        panel.add(Box.createHorizontalStrut(40), gbc);
        gbc.gridheight = 1; // Reset
        
        // Second column (right)
        gbc.gridx = 3; gbc.gridy = 0;
        panel.add(new JLabel("Gender:"), gbc);
        gbc.gridx = 4;
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        maleRadioButton = new JRadioButton("Male");
        femaleRadioButton = new JRadioButton("Female");
        otherRadioButton = new JRadioButton("Other");
        genderGroup = new ButtonGroup();
        genderGroup.add(maleRadioButton);
        genderGroup.add(femaleRadioButton);
        genderGroup.add(otherRadioButton);
        genderPanel.add(maleRadioButton);
        genderPanel.add(femaleRadioButton);
        genderPanel.add(otherRadioButton);
        panel.add(genderPanel, gbc);
        
        gbc.gridx = 3; gbc.gridy = 1;
        panel.add(new JLabel("Date of Birth:"), gbc);
        gbc.gridx = 4;
        JPanel dobPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        dobYearComboBox = new JComboBox<>();
        dobMonthComboBox = new JComboBox<>();
        dobDayComboBox = new JComboBox<>();
        dobYearComboBox.addItem("Year");
        dobMonthComboBox.addItem("Month");
        dobDayComboBox.addItem("Day");
        for (int year = 1900; year <= LocalDate.now().getYear(); year++) {
            dobYearComboBox.addItem(String.valueOf(year));
        }
        for (int month = 1; month <= 12; month++) {
            dobMonthComboBox.addItem(String.valueOf(month));
        }
        for (int day = 1; day <= 31; day++) {
            dobDayComboBox.addItem(String.valueOf(day));
        }
        dobPanel.add(dobYearComboBox);
        dobPanel.add(dobMonthComboBox);
        dobPanel.add(dobDayComboBox);
        panel.add(dobPanel, gbc);
        
        gbc.gridx = 3; gbc.gridy = 2;
        panel.add(new JLabel("Membership Start:"), gbc);
        gbc.gridx = 4;
        JPanel msPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        msYearComboBox = new JComboBox<>();
        msMonthComboBox = new JComboBox<>();
        msDayComboBox = new JComboBox<>();
        msYearComboBox.addItem("Year");
        msMonthComboBox.addItem("Month");
        msDayComboBox.addItem("Day");
        for (int year = 2000; year <= LocalDate.now().getYear(); year++) {
            msYearComboBox.addItem(String.valueOf(year));
        }
        for (int month = 1; month <= 12; month++) {
            msMonthComboBox.addItem(String.valueOf(month));
        }
        for (int day = 1; day <= 31; day++) {
            msDayComboBox.addItem(String.valueOf(day));
        }
        msPanel.add(msYearComboBox);
        msPanel.add(msMonthComboBox);
        msPanel.add(msDayComboBox);
        panel.add(msPanel, gbc);
        
        gbc.gridx = 3; gbc.gridy = 3;
        panel.add(new JLabel("Referral Source:"), gbc);
        gbc.gridx = 4;
        panel.add(referralSourceField = new JTextField(15), gbc);
        
        gbc.gridx = 3; gbc.gridy = 4;
        panel.add(new JLabel("Trainer's Name:"), gbc);
        gbc.gridx = 4;
        panel.add(trainerNameField = new JTextField(15), gbc);
        
        return panel;
    }

    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new GridLayout(4, 4, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        Font buttonFont = new Font("Arial", Font.BOLD, 12);
        Dimension buttonSize = new Dimension(200, 40);
        JButton[] buttons = {
            createStyledButton("Add Regular Member", buttonFont, buttonSize, new ActionListener() { public void actionPerformed(ActionEvent e) { addRegularMember(); } }),
            createStyledButton("Add Premium Member", buttonFont, buttonSize, new ActionListener() { public void actionPerformed(ActionEvent e) { addPremiumMember(); } }),
            createStyledButton("Activate Membership", buttonFont, buttonSize, new ActionListener() { public void actionPerformed(ActionEvent e) { activateMembership(); } }),
            createStyledButton("Deactivate Membership", buttonFont, buttonSize, new ActionListener() { public void actionPerformed(ActionEvent e) { deactivateMembership(); } }),
            createStyledButton("Mark Attendance", buttonFont, buttonSize, new ActionListener() { public void actionPerformed(ActionEvent e) { markAttendance(); } }),
            createStyledButton("Upgrade Plan", buttonFont, buttonSize, new ActionListener() { public void actionPerformed(ActionEvent e) { upgradePlan(); } }),
            createStyledButton("Calculate Discount", buttonFont, buttonSize, new ActionListener() { public void actionPerformed(ActionEvent e) { calculateDiscount(); } }),
            createStyledButton("Revert Regular Member", buttonFont, buttonSize, new ActionListener() { public void actionPerformed(ActionEvent e) { revertRegularMember(); } }),
            createStyledButton("Revert Premium Member", buttonFont, buttonSize, new ActionListener() { public void actionPerformed(ActionEvent e) { revertPremiumMember(); } }),
            createStyledButton("Pay Due Amount", buttonFont, buttonSize, new ActionListener() { public void actionPerformed(ActionEvent e) { payDueAmount(); } }),
            createStyledButton("Display Members", buttonFont, buttonSize, new ActionListener() { public void actionPerformed(ActionEvent e) { displayMembers(); } }),
            createStyledButton("Clear Fields", buttonFont, buttonSize, new ActionListener() { public void actionPerformed(ActionEvent e) { clearFields(); } }),
            createStyledButton("Save to File", buttonFont, buttonSize, new ActionListener() { public void actionPerformed(ActionEvent e) { saveToFile(); } }),
            createStyledButton("Read from File", buttonFont, buttonSize, new ActionListener() { public void actionPerformed(ActionEvent e) { readFromTextFile(); } }),
            createStyledButton("Search Member", buttonFont, buttonSize, new ActionListener() { public void actionPerformed(ActionEvent e) { searchMember(); } })
        };
        for (JButton button : buttons) {
            panel.add(button);
        }
        return panel;
    }

    private JButton createStyledButton(String text, Font font, Dimension size, ActionListener listener) {
        JButton button = new JButton(text);
        button.setFont(font);
        button.setPreferredSize(size);
        button.setBackground(new Color(70, 130, 180));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.addActionListener(listener);
        return button;
    }

    /**
     * Validates input fields for member information
     * @return true if all validations pass, false otherwise
     */
    private boolean validateMemberInput() {
        // Validate ID
        try {
            Integer.parseInt(idField.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "ID must be a number!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // Validate Name (only letters and spaces)
        if (!nameField.getText().matches("^[a-zA-Z ]+$")) {
            JOptionPane.showMessageDialog(frame, "Name must contain only letters and spaces!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // Validate Phone (numbers and optional + or -)
        if (!phoneField.getText().matches("^[+]?[0-9-]+$")) {
            JOptionPane.showMessageDialog(frame, "Phone number must contain only numbers and optional + or -!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // Validate Email
        if (!emailField.getText().matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            JOptionPane.showMessageDialog(frame, "Please enter a valid email address!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        // Validate Gender selection
        if (!maleRadioButton.isSelected() && !femaleRadioButton.isSelected() && !otherRadioButton.isSelected()) {
            JOptionPane.showMessageDialog(frame, "Please select a gender!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        return true;
    }

    /**
     * Validates numeric input fields
     * @param field The text field to validate
     * @param fieldName The name of the field for error message
     * @return true if valid, false otherwise
     */
    private boolean validateNumericInput(JTextField field, String fieldName) {
        try {
            if (!field.getText().isEmpty()) {
                Double.parseDouble(field.getText());
            }
            return true;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, fieldName + " must be a number!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    /**
     * Validates date selections from combo boxes
     * @return true if dates are valid, false otherwise
     */
    private boolean validateDates() {
        if (dobYearComboBox.getSelectedItem().equals("Year") ||
            dobMonthComboBox.getSelectedItem().equals("Month") ||
            dobDayComboBox.getSelectedItem().equals("Day")) {
            JOptionPane.showMessageDialog(frame, "Please select a valid date of birth!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        if (msYearComboBox.getSelectedItem().equals("Year") ||
            msMonthComboBox.getSelectedItem().equals("Month") ||
            msDayComboBox.getSelectedItem().equals("Day")) {
            JOptionPane.showMessageDialog(frame, "Please select a valid membership start date!", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        return true;
    }

    /**
     * Adds a new regular member to the system
     * Validates input and checks for duplicate IDs
     */
    private void addRegularMember() {
        try {
            if (!validateMemberInput() || !validateDates()) {
                return;
            }
            int id = Integer.parseInt(idField.getText());
            for (GymMember member : members) {
                if (member.getId() == id) {
                    JOptionPane.showMessageDialog(frame, "Member ID already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
            String gender = maleRadioButton.isSelected() ? "Male" : femaleRadioButton.isSelected() ? "Female" : "Other";
            String dob = dobYearComboBox.getSelectedItem() + "-" + 
                dobMonthComboBox.getSelectedItem() + "-" + 
                dobDayComboBox.getSelectedItem();
            String msDate = msYearComboBox.getSelectedItem() + "-" + 
                msMonthComboBox.getSelectedItem() + "-" + 
                msDayComboBox.getSelectedItem();
            RegularMember member = new RegularMember(
                    id,
                    nameField.getText(),
                    locationField.getText(),
                    phoneField.getText(),
                    emailField.getText(),
                    gender,
                    dob,
                    msDate,
                    referralSourceField.getText()
                );
            String plan = (String) planComboBox.getSelectedItem();
            member.setPlan(plan);
            if (plan.equals("Basic")) {
                member.setPrice(6500);
            } else if (plan.equals("Standard")) {
                member.setPrice(12500);
            } else if (plan.equals("Deluxe")) {
                member.setPrice(18500);
            }
            members.add(member);
            JOptionPane.showMessageDialog(frame, "Regular member added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            clearFields();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Error adding regular member: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Adds a new premium member to the system
     * Handles payment amount processing and validation
     */
    private void addPremiumMember() {
        try {
            if (!validateMemberInput() || !validateDates()) {
                return;
            }

            if (!validateNumericInput(paidAmountField, "Paid Amount")) {
                return;
            }

            // Validate ID
            int id = Integer.parseInt(idField.getText());

            // Check for duplicate ID
            for (GymMember member : members) {
                if (member.getId() == id) {
                    JOptionPane.showMessageDialog(frame, "Member ID already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            // Get gender
            String gender = maleRadioButton.isSelected() ? "Male" : femaleRadioButton.isSelected() ? "Female" : "Other";

            // Create date strings
            String dob = dobYearComboBox.getSelectedItem() + "-" + 
                dobMonthComboBox.getSelectedItem() + "-" + 
                dobDayComboBox.getSelectedItem();

            String msDate = msYearComboBox.getSelectedItem() + "-" + 
                msMonthComboBox.getSelectedItem() + "-" + 
                msDayComboBox.getSelectedItem();

            // Validate paid amount
            double paidAmount = 0;
            if (!paidAmountField.getText().isEmpty()) {
                paidAmount = Double.parseDouble(paidAmountField.getText());
            }

            // Create PremiumMember object
            PremiumMember member = new PremiumMember(
                    id,
                    nameField.getText(),
                    locationField.getText(),
                    phoneField.getText(),
                    emailField.getText(),
                    gender,
                    dob,
                    msDate,
                    trainerNameField.getText()
                );

            // Process initial payment if any
            if (paidAmount > 0) {
                member.payDueAmount(paidAmount);
            }

            // Add to list
            members.add(member);

            // Show success message
            JOptionPane.showMessageDialog(frame, "Premium member added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

            // Clear fields
            clearFields();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Error adding premium member: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Activates membership for an existing member
     * Requires valid member ID input
     */
    private void activateMembership() {
        try {
            int id = Integer.parseInt(idField.getText());

            for (GymMember member : members) {
                if (member.getId() == id) {
                    member.activateMembership();
                    JOptionPane.showMessageDialog(frame, "Membership activated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
            }

            JOptionPane.showMessageDialog(frame, "Member ID not found!", "Error", JOptionPane.ERROR_MESSAGE);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Please enter a valid ID number!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Deactivates membership for an existing member
     * Requires valid member ID input
     */
    private void deactivateMembership() {
        try {
            int id = Integer.parseInt(idField.getText());

            for (GymMember member : members) {
                if (member.getId() == id) {
                    member.deactivateMembership();
                    JOptionPane.showMessageDialog(frame, "Membership deactivated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
            }

            JOptionPane.showMessageDialog(frame, "Member ID not found!", "Error", JOptionPane.ERROR_MESSAGE);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Please enter a valid ID number!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Records attendance for an active member
     * Only processes if membership is currently active
     */
    private void markAttendance() {
        try {
            int id = Integer.parseInt(idField.getText());

            for (GymMember member : members) {
                if (member.getId() == id) {
                    if (member.isActiveStatus()) {
                        member.markAttendance();
                        JOptionPane.showMessageDialog(frame, "Attendance marked successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(frame, "Cannot mark attendance - membership is inactive!", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                    return;
                }
            }

            JOptionPane.showMessageDialog(frame, "Member ID not found!", "Error", JOptionPane.ERROR_MESSAGE);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Please enter a valid ID number!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Upgrades a regular member's plan
     * Allows changing from Basic to Standard or Deluxe, or Standard to Deluxe
     */
    private void upgradePlan() {
        try {
            int id = Integer.parseInt(idField.getText());
            
            for (GymMember member : members) {
                if (member.getId() == id && member instanceof RegularMember) {
                    RegularMember regMember = (RegularMember) member;
                    String newPlan = (String) planComboBox.getSelectedItem();
                    String result = regMember.upgradePlan(newPlan);
                    
                    if (result.startsWith("Plan upgraded successfully")) {
                        JOptionPane.showMessageDialog(frame, result, "Success", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(frame, result, "Error", JOptionPane.ERROR_MESSAGE);
                    }
                    return;
                }
            }
            JOptionPane.showMessageDialog(frame, "Regular member not found!", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Please enter a valid ID number!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Calculates discount for premium members
     * Applies 10% discount for full payment
     */
    private void calculateDiscount() {
        try {
            int id = Integer.parseInt(idField.getText());
            
            for (GymMember member : members) {
                if (member.getId() == id && member instanceof PremiumMember) {
                    PremiumMember premMember = (PremiumMember) member;
                    premMember.calculateDiscount();
                    double discount = premMember.getDiscountAmount();
                    discountAmountField.setText(String.format("%.2f", discount));
                    
                    // Enhanced message showing the discount calculation result
                    String message = String.format("Discount calculated successfully!\n" +
                        "Member: %s (ID: %d)\n" +
                        "Premium Charge: %.2f\n" +
                        "Discount Amount: %.2f\n" +
                        "Final Amount After Discount: %.2f",
                        member.getName(),
                        member.getId(),
                        premMember.getPremiumCharge(),
                        discount,
                        premMember.getPremiumCharge() - discount);
                    
                    JOptionPane.showMessageDialog(frame, message, "Discount Calculation", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
            }
            JOptionPane.showMessageDialog(frame, "Premium member not found!", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Please enter a valid ID number!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Reverts a regular member
     * Handles regular member specific reversion
     */
    private void revertRegularMember() {
        try {
            int id = Integer.parseInt(idField.getText());
            String reason = removalReasonField.getText();
            
            for (GymMember member : members) {
                if (member.getId() == id && member instanceof RegularMember) {
                    RegularMember regMember = (RegularMember) member;
                    regMember.revertRegularMember(reason);
                    members.remove(member);
                    JOptionPane.showMessageDialog(frame, 
                        "Regular member reverted successfully!\nReason: " + reason, 
                        "Success", 
                        JOptionPane.INFORMATION_MESSAGE);
                    clearFields();
                    return;
                }
            }
            JOptionPane.showMessageDialog(frame, "Regular member not found!", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Please enter a valid ID number!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Reverts a premium member
     * Handles premium member specific reversion
     */
    private void revertPremiumMember() {
        try {
            int id = Integer.parseInt(idField.getText());
            
            for (GymMember member : members) {
                if (member.getId() == id && member instanceof PremiumMember) {
                    PremiumMember premMember = (PremiumMember) member;
                    premMember.revertPremiumMember();
                    members.remove(member);
                    JOptionPane.showMessageDialog(frame, 
                        "Premium member reverted successfully!", 
                        "Success", 
                        JOptionPane.INFORMATION_MESSAGE);
                    clearFields();
                    return;
                }
            }
            JOptionPane.showMessageDialog(frame, "Premium member not found!", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Please enter a valid ID number!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Processes payment for due amounts
     * Updates member's payment status
     */
    private void payDueAmount() {
        try {
            int id = Integer.parseInt(idField.getText());
            double amount = Double.parseDouble(paidAmountField.getText());
            
            for (GymMember member : members) {
                if (member.getId() == id) {
                    if (member instanceof PremiumMember) {
                        PremiumMember premMember = (PremiumMember) member;
                        String result = premMember.payDueAmount(amount);
                        JOptionPane.showMessageDialog(frame, result, "Success", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(frame, "Only premium members can make payments!", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                    return;
                }
            }
            JOptionPane.showMessageDialog(frame, "Member not found!", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Please enter valid numeric values!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Displays all members in a scrollable text area
     * Shows different information for regular vs premium members
     */
    private void displayMembers() {
        JFrame displayFrame = new JFrame("Member Details");
        displayFrame.setSize(800, 600);

        JTextArea textArea = new JTextArea();
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);

        // Add column headers
        textArea.append(String.format("%-5s %-20s %-15s %-15s %-10s %-15s %-15s %-10s %-10s %-10s %-15s\n",
                "ID", "Name", "Location", "Phone", "Gender", "DOB", "Start Date", "Plan", "Price", "Discount", "Status"));
        textArea.append("------------------------------------------------------------------------------------------------------------------------\n");

        for (GymMember member : members) {
            if (member instanceof RegularMember) {
                RegularMember regMember = (RegularMember) member;
                textArea.append(String.format("%-5d %-20s %-15s %-15s %-10s %-15s %-15s %-10s %-10.2f %-10s %-15s\n",
                        member.getId(),
                        member.getName(),
                        member.getLocation(),
                        member.getPhone(),
                        member.getGender(),
                        member.getDOB(),
                        member.getMembershipStartDate(),
                        regMember.getPlan(),
                        regMember.getPrice(),
                        "N/A",
                        member.isActiveStatus() ? "Active" : "Inactive"));
            } else if (member instanceof PremiumMember) {
                PremiumMember premMember = (PremiumMember) member;
                textArea.append(String.format("%-5d %-20s %-15s %-15s %-10s %-15s %-15s %-10s %-10.2f %-10.2f %-15s\n",
                        member.getId(),
                        member.getName(),
                        member.getLocation(),
                        member.getPhone(),
                        member.getGender(),
                        member.getDOB(),
                        member.getMembershipStartDate(),
                        "Premium",
                        premMember.getPremiumCharge(),
                        premMember.getDiscountAmount(),
                        member.isActiveStatus() ? "Active" : "Inactive"));
            }
        }

        displayFrame.add(scrollPane);
        displayFrame.setVisible(true);
    }

    /**
     * Clears all input fields and resets selections
     */
    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        locationField.setText("");
        phoneField.setText("");
        emailField.setText("");
        genderGroup.clearSelection();
        dobYearComboBox.setSelectedItem("Year");
        dobMonthComboBox.setSelectedItem("Month");
        dobDayComboBox.setSelectedItem("Day");
        msYearComboBox.setSelectedItem("Year");
        msMonthComboBox.setSelectedItem("Month");
        msDayComboBox.setSelectedItem("Day");
        referralSourceField.setText("");
        trainerNameField.setText("");
        paidAmountField.setText("");
        removalReasonField.setText("");
        planComboBox.setSelectedIndex(0);
    }

    /**
     * Saves all member data to a text file
     * Uses formatted text output for better readability
     */
    private void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(MEMBER_DETAILS_FILE))) {
            // Write header
            writer.println("GYM MEMBER DETAILS");
            writer.println("==================");
            writer.println();
            
            // Write each member's details
            for (GymMember member : members) {
                writer.println(String.format("Member ID: %d", member.getId()));
                writer.println(String.format("Name: %s", member.getName()));
                writer.println(String.format("Location: %s", member.getLocation()));
                writer.println(String.format("Phone: %s", member.getPhone()));
                writer.println(String.format("Email: %s", member.getEmail()));
                writer.println(String.format("Gender: %s", member.getGender()));
                writer.println(String.format("Date of Birth: %s", member.getDOB()));
                writer.println(String.format("Membership Start: %s", member.getMembershipStartDate()));
                writer.println(String.format("Status: %s", member.isActiveStatus() ? "Active" : "Inactive"));
                writer.println(String.format("Attendance: %d", member.getAttendance()));
                writer.println(String.format("Loyalty Points: %d", member.getLoyaltyPoints()));
                
                if (member instanceof RegularMember) {
                    RegularMember regMember = (RegularMember) member;
                    writer.println(String.format("Type: Regular Member"));
                    writer.println(String.format("Plan: %s", regMember.getPlan()));
                    writer.println(String.format("Price: %.2f", regMember.getPrice()));
                    writer.println(String.format("Eligible for Upgrade: %s", 
                        regMember.isEligibleForUpgrade() ? "Yes" : "No"));
                } else if (member instanceof PremiumMember) {
                    PremiumMember premMember = (PremiumMember) member;
                    writer.println(String.format("Type: Premium Member"));
                    writer.println(String.format("Personal Trainer: %s", premMember.getPersonalTrainer()));
                    writer.println(String.format("Premium Charge: %.2f", premMember.getPremiumCharge()));
                    writer.println(String.format("Paid Amount: %.2f", premMember.getPaidAmount()));
                    writer.println(String.format("Full Payment: %s", 
                        premMember.isFullPayment() ? "Yes" : "No"));
                    if (premMember.isFullPayment()) {
                        writer.println(String.format("Discount Amount: %.2f", premMember.getDiscountAmount()));
                    }
                }
                writer.println("\n----------------------------------------\n");
            }
            
            JOptionPane.showMessageDialog(frame, 
                "Member details saved successfully to " + MEMBER_DETAILS_FILE, 
                "Success", 
                JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(frame, 
                "Error saving member details: " + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Reads member data from a file
     * Restores previously saved member objects
     */
    private void readFromFile() {
        try {
            // First try to read from the serialized file
            File datFile = new File(MEMBER_DATA_FILE);
            if (datFile.exists()) {
                try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(datFile))) {
            members = (ArrayList<GymMember>) in.readObject();
                    JOptionPane.showMessageDialog(frame, 
                        "Data loaded successfully from " + MEMBER_DATA_FILE, 
                        "Success", 
                        JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
            }

            // If .dat file doesn't exist, try reading from text file
            File txtFile = new File(MEMBER_DETAILS_FILE);
            if (txtFile.exists()) {
                readFromTextFile();
            } else {
                JOptionPane.showMessageDialog(frame,
                    "No member data files found!",
                    "File Error",
                    JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame,
                "Error loading data: " + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    // New method to read from text file
    private void readFromTextFile() {
        try {
            File file = new File(MEMBER_DETAILS_FILE);
            if (!file.exists()) {
                JOptionPane.showMessageDialog(frame, 
                    "MemberDetails.txt file not found!", 
                    "File Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            JFrame displayFrame = new JFrame("Member Details from File");
            displayFrame.setSize(800, 600);
            displayFrame.setLayout(new BorderLayout());
            JTextArea textArea = new JTextArea();
            textArea.setEditable(false);
            textArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
            JScrollPane scrollPane = new JScrollPane(textArea);
            displayFrame.add(scrollPane, BorderLayout.CENTER);
            FileReader fr = new FileReader(file);
            StringBuilder content = new StringBuilder();
            int c;
            while ((c = fr.read()) != -1) {
                content.append((char) c);
            }
            fr.close();
            textArea.setText(content.toString());
            JButton closeButton = createStyledButton("Close", 
                new Font("Arial", Font.BOLD, 12),
                new Dimension(100, 30),
                new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        displayFrame.dispose();
                    }
                });
            JPanel buttonPanel = new JPanel();
            buttonPanel.add(closeButton);
            displayFrame.add(buttonPanel, BorderLayout.SOUTH);
            displayFrame.setLocationRelativeTo(frame);
            displayFrame.setVisible(true);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(frame,
                "Error reading file: " + e.getMessage(),
                "File Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Searches for a member by ID and displays their details
     */
    private void searchMember() {
        try {
            if (!validateNumericInput(idField, "ID")) {
                return;
            }

            int id = Integer.parseInt(idField.getText());
            boolean found = false;

            for (GymMember member : members) {
                if (member.getId() == id) {
                    found = true;
                    // Display member details in a dialog
                    StringBuilder details = new StringBuilder();
                    details.append("Member Details:\n\n");
                    details.append("ID: ").append(member.getId()).append("\n");
                    details.append("Name: ").append(member.getName()).append("\n");
                    details.append("Location: ").append(member.getLocation()).append("\n");
                    details.append("Phone: ").append(member.getPhone()).append("\n");
                    details.append("Email: ").append(member.getEmail()).append("\n");
                    details.append("Gender: ").append(member.getGender()).append("\n");
                    details.append("DOB: ").append(member.getDOB()).append("\n");
                    details.append("Membership Start: ").append(member.getMembershipStartDate()).append("\n");
                    details.append("Status: ").append(member.isActiveStatus() ? "Active" : "Inactive").append("\n");
                    details.append("Attendance: ").append(member.getAttendance()).append("\n");
                    details.append("Loyalty Points: ").append(member.getLoyaltyPoints()).append("\n");

                    if (member instanceof RegularMember) {
                        RegularMember regMember = (RegularMember) member;
                        details.append("Type: Regular Member\n");
                        details.append("Plan: ").append(regMember.getPlan()).append("\n");
                        details.append("Price: ").append(regMember.getPrice()).append("\n");
                        details.append("Eligible for Upgrade: ").append(regMember.isEligibleForUpgrade()).append("\n");
                    } else if (member instanceof PremiumMember) {
                        PremiumMember premMember = (PremiumMember) member;
                        details.append("Type: Premium Member\n");
                        details.append("Personal Trainer: ").append(premMember.getPersonalTrainer()).append("\n");
                        details.append("Premium Charge: ").append(premMember.getPremiumCharge()).append("\n");
                        details.append("Paid Amount: ").append(premMember.getPaidAmount()).append("\n");
                        details.append("Full Payment: ").append(premMember.isFullPayment()).append("\n");
                        details.append("Discount Amount: ").append(premMember.getDiscountAmount()).append("\n");
                        details.append("Final Amount After Discount: ")
                               .append(premMember.getPremiumCharge() - premMember.getDiscountAmount()).append("\n");
                    }

                    JOptionPane.showMessageDialog(frame, details.toString(), "Member Details", JOptionPane.INFORMATION_MESSAGE);
                    break;
                }
            }

            if (!found) {
                JOptionPane.showMessageDialog(frame, "Member not found!", "Search Result", JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Error searching member: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private JPanel createRegularMemberPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Regular Member Details"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Add regular member fields
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Plan:"), gbc);
        gbc.gridx = 1;
        String[] plans = {"Basic", "Standard", "Deluxe"};
        planComboBox = new JComboBox<>(plans);
        planComboBox.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String selectedPlan = (String) planComboBox.getSelectedItem();
                if (selectedPlan.equals("Basic")) {
                    regPlanPriceField.setText("6500");
                } else if (selectedPlan.equals("Standard")) {
                    regPlanPriceField.setText("12500");
                } else if (selectedPlan.equals("Deluxe")) {
                    regPlanPriceField.setText("18500");
                }
            }
        });
        panel.add(planComboBox, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Plan Price:"), gbc);
        gbc.gridx = 1;
        regPlanPriceField = new JTextField("6500", 15);
        regPlanPriceField.setEditable(false);
        panel.add(regPlanPriceField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Removal Reason:"), gbc);
        gbc.gridx = 1;
        panel.add(removalReasonField = new JTextField(15), gbc);
        
        return panel;
    }

    private JPanel createPremiumMemberPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Premium Member Details"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Add premium member fields
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Paid Amount:"), gbc);
        gbc.gridx = 1;
        panel.add(paidAmountField = new JTextField(15), gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Plan Charge:"), gbc);
        gbc.gridx = 1;
        premPlanChargeField = new JTextField("50000", 15);
        premPlanChargeField.setEditable(false);
        panel.add(premPlanChargeField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Discount Amount:"), gbc);
        gbc.gridx = 1;
        panel.add(discountAmountField = new JTextField(15), gbc);
        discountAmountField.setEditable(false);
        
        return panel;
    }

    /**
     * Main method to launch the application
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        new GymGUI();
    }
}