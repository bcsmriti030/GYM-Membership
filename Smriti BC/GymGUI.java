import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;

public class GymGUI {
    // ArrayList to store gym members
    private ArrayList<GymMember> membersList;
    
    // Main frame
    private JFrame mainFrame;
    
    // Date combo boxes
    private JComboBox<String> comboDOBYear, comboDOBMonth, comboDOBDay;
    private JComboBox<String> comboStartYear, comboStartMonth, comboStartDay;
    
    // Text fields for input
    private JTextField txtId, txtName, txtLocation, txtPhone, txtEmail, txtDOB;
    private JTextField txtMembershipStartDate, txtReferralSource, txtPaidAmount;
    private JTextField txtRemovalReason, txtTrainerName;
    
    // Non-editable text fields
    private JTextField txtRegularPlanPrice, txtPremiumCharge, txtDiscountAmount;
    
    // Radio buttons for gender
    private JRadioButton radioMale, radioFemale;
    private ButtonGroup genderGroup;
    
    // ComboBox for plan selection 
    private JComboBox<String> comboPlans;
    
    // Buttons
    private JButton btnAddRegular, btnAddPremium, btnActivate, btnDeactivate;
    private JButton btnMarkAttendance, btnUpgradePlan, btnCalculateDiscount;
    private JButton btnRevertRegular, btnRevertPremium, btnPayDue;
    private JButton btnDisplay, btnClear, btnSaveToFile, btnReadFromFile;
    
    // Constructor
    public GymGUI() {
        // Initialize ArrayList
        membersList = new ArrayList<GymMember>();
        
        // Create and set up the main frame
        mainFrame = new JFrame("Gym Management System");
        mainFrame.setSize(1000, 800);
        mainFrame.setLayout(new BorderLayout());
        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Create components
        createComponents();
        
        // Create layout
        setupLayout();
        
        // Add action listeners
        addActionListeners();
        
        // Display the frame
        mainFrame.setVisible(true);
    }
    
    // Method to create components
    private void createComponents() {
        // Initialize text fields
        txtId = new JTextField(10);
        txtName = new JTextField(20);
        txtLocation = new JTextField(20);
        txtPhone = new JTextField(15);
        txtEmail = new JTextField(20);
        txtReferralSource = new JTextField(15);
        txtPaidAmount = new JTextField(10);
        txtRemovalReason = new JTextField(20);
        txtTrainerName = new JTextField(20);
        
     // Initialize date combo boxes
        String[] years = new String[50];
        for (int i = 0; i < 50; i++) {
            years[i] = String.valueOf(2025 - i);
        }
        comboDOBYear = new JComboBox<>(years);

        String[] months = {"January", "February", "March", "April", "May", "June", 
                          "July", "August", "September", "October", "November", "December"};
        comboDOBMonth = new JComboBox<>(months);

        String[] days = new String[31];
        for (int i = 0; i < 31; i++) {
            days[i] = String.valueOf(i + 1);
        }
        comboDOBDay = new JComboBox<>(days);

        // Membership Start Date combo boxes
        comboStartYear = new JComboBox<>(years);
        comboStartMonth = new JComboBox<>(months);
        comboStartDay = new JComboBox<>(days);

        // Add action listeners to update days when month changes
        comboDOBMonth.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                updateDays(comboDOBMonth, comboDOBDay, comboDOBYear);
            }
        });

        comboStartMonth.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                updateDays(comboStartMonth, comboStartDay, comboStartYear);
            }
        });
        
        // Initialize non-editable text fields
        txtRegularPlanPrice = new JTextField(10);
        txtRegularPlanPrice.setEditable(false);
        txtPremiumCharge = new JTextField(10);
        txtPremiumCharge.setEditable(false);
        txtPremiumCharge.setText("50000.0");
        txtDiscountAmount = new JTextField(10);
        txtDiscountAmount.setEditable(false);
        
        // Initialize radio buttons for gender
        radioMale = new JRadioButton("Male");
        radioFemale = new JRadioButton("Female");
        genderGroup = new ButtonGroup();
        genderGroup.add(radioMale);
        genderGroup.add(radioFemale);
        
        // Initialize combo box for plans
        String[] plans = {"Basic", "Standard", "Deluxe"};
        comboPlans = new JComboBox<String>(plans);
        comboPlans.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String selectedPlan = (String) comboPlans.getSelectedItem();
                if (selectedPlan.equals("Basic")) {
                    txtRegularPlanPrice.setText("6500.0");
                } else if (selectedPlan.equals("Standard")) {
                    txtRegularPlanPrice.setText("12500.0");
                } else if (selectedPlan.equals("Deluxe")) {
                    txtRegularPlanPrice.setText("18500.0");
                }
            }
        });
        
        // Initialize buttons
        btnAddRegular = new JButton("Add Regular Member");
        btnAddPremium = new JButton("Add Premium Member");
        btnActivate = new JButton("Activate Membership");
        btnDeactivate = new JButton("Deactivate Membership");
        btnMarkAttendance = new JButton("Mark Attendance");
        btnUpgradePlan = new JButton("Upgrade Plan");
        btnCalculateDiscount = new JButton("Calculate Discount");
        btnRevertRegular = new JButton("Revert Regular Member");
        btnRevertPremium = new JButton("Revert Premium Member");
        btnPayDue = new JButton("Pay Due Amount");
        btnDisplay = new JButton("Display");
        btnClear = new JButton("Clear");
        btnSaveToFile = new JButton("Save to File");
        btnReadFromFile = new JButton("Read from File");
        
        // Set default plan price
        txtRegularPlanPrice.setText("6500.0");
    }
    
    // Method to set up the layout
    private void setupLayout() {
        // Create panels
        JPanel mainPanel = new JPanel(new BorderLayout());
        JPanel inputPanel = new JPanel(new GridLayout(16, 2, 5, 5));
        JPanel buttonPanel = new JPanel(new GridLayout(7, 2, 5, 5));
        
        // Add components to input panel
        inputPanel.add(new JLabel("Member ID:"));
        inputPanel.add(txtId);
        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(txtName);
        inputPanel.add(new JLabel("Location:"));
        inputPanel.add(txtLocation);
        inputPanel.add(new JLabel("Phone:"));
        inputPanel.add(txtPhone);
        inputPanel.add(new JLabel("Email:"));
        inputPanel.add(txtEmail);
        
        // Gender panel
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        genderPanel.add(radioMale);
        genderPanel.add(radioFemale);
        inputPanel.add(new JLabel("Gender:"));
        inputPanel.add(genderPanel);
        
        JPanel dobPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        dobPanel.add(comboDOBYear);
        dobPanel.add(comboDOBMonth);
        dobPanel.add(comboDOBDay);

        JPanel startDatePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        startDatePanel.add(comboStartYear);
        startDatePanel.add(comboStartMonth);
        startDatePanel.add(comboStartDay);
        
        inputPanel.add(new JLabel("Date of Birth:"));
        inputPanel.add(dobPanel);
        inputPanel.add(new JLabel("Membership Start Date:"));
        inputPanel.add(startDatePanel);
        inputPanel.add(new JLabel("Referral Source:"));
        inputPanel.add(txtReferralSource);
        inputPanel.add(new JLabel("Trainer Name:"));
        inputPanel.add(txtTrainerName);
        inputPanel.add(new JLabel("Paid Amount:"));
        inputPanel.add(txtPaidAmount);
        inputPanel.add(new JLabel("Removal Reason:"));
        inputPanel.add(txtRemovalReason);
        inputPanel.add(new JLabel("Regular Plan:"));
        inputPanel.add(comboPlans);
        inputPanel.add(new JLabel("Regular Plan Price:"));
        inputPanel.add(txtRegularPlanPrice);
        inputPanel.add(new JLabel("Premium Charge:"));
        inputPanel.add(txtPremiumCharge);
        inputPanel.add(new JLabel("Discount Amount:"));
        inputPanel.add(txtDiscountAmount);
        
        // Add buttons to button panel
        buttonPanel.add(btnAddRegular);
        buttonPanel.add(btnAddPremium);
        buttonPanel.add(btnActivate);
        buttonPanel.add(btnDeactivate);
        buttonPanel.add(btnMarkAttendance);
        buttonPanel.add(btnUpgradePlan);
        buttonPanel.add(btnCalculateDiscount);
        buttonPanel.add(btnRevertRegular);
        buttonPanel.add(btnRevertPremium);
        buttonPanel.add(btnPayDue);
        buttonPanel.add(btnDisplay);
        buttonPanel.add(btnClear);
        buttonPanel.add(btnSaveToFile);
        buttonPanel.add(btnReadFromFile);
        
        // Add panels to main panel
        mainPanel.add(inputPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        // Add padding to the main panel
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Add main panel to frame
        mainFrame.add(mainPanel);
    }
    
    // Method to add action listeners to buttons
    private void addActionListeners() {
        // Add Regular Member button
        btnAddRegular.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addRegularMember();
            }
        });
        
        // Add Premium Member button
        btnAddPremium.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addPremiumMember();
            }
        });
        
        // Activate Membership button
        btnActivate.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                activateMembership();
            }
        });
        
        // Deactivate Membership button
        btnDeactivate.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                deactivateMembership();
            }
        });
        
        // Mark Attendance button
        btnMarkAttendance.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                markAttendance();
            }
        });
        
        // Upgrade Plan button
        btnUpgradePlan.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                upgradePlan();
            }
        });
        
        // Calculate Discount button
        btnCalculateDiscount.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calculateDiscount();
            }
        });
        
        // Revert Regular Member button
        btnRevertRegular.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                revertRegularMember();
            }
        });
        
        // Revert Premium Member button
        btnRevertPremium.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                revertPremiumMember();
            }
        });
        
        // Pay Due Amount button
        btnPayDue.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                payDueAmount();
            }
        });
        
        // Display button
        btnDisplay.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                displayMembers();
            }
        });
        
        // Clear button
        btnClear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                clearFields();
            }
        });
        
        // Save to File button
        btnSaveToFile.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                saveToFile();
            }
        });
        
        // Read from File button
        btnReadFromFile.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                readFromFile();
            }
        });
    }
    
    //isMemberIdExistsInFile Method
    private boolean isMemberIdExistsInFile(int id) {
        File file = new File("members.txt");
        if (!file.exists()) return false;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("Member ID:")) {
                    try {
                        int existingId = Integer.parseInt(line.split(":")[1].trim());
                        if (existingId == id) return true;
                    } catch (NumberFormatException ignored) {}
                }
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(mainFrame, "Error reading member file: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

        return false;
    }
    
    // METHOD FOR UPDATING DAY
    private void updateDays(JComboBox<String> monthCombo, JComboBox<String> dayCombo, JComboBox<String> yearCombo) {
        int month = monthCombo.getSelectedIndex();
        int year = Integer.parseInt((String)yearCombo.getSelectedItem());
        int selectedDay = dayCombo.getSelectedIndex() + 1;
        
        // Store current selection
        dayCombo.removeAllItems();
        
        int daysInMonth;
        if (month == 1) { // February
            daysInMonth = (year % 4 == 0 && (year % 100 != 0 || year % 400 == 0)) ? 29 : 28;
        } else if (month == 3 || month == 5 || month == 8 || month == 10) { // Apr, Jun, Sep, Nov
            daysInMonth = 30;
        } else {
            daysInMonth = 31;
        }
        
        for (int i = 1; i <= daysInMonth; i++) {
            dayCombo.addItem(String.valueOf(i));
        }
        
        // Restore selection if possible
        if (selectedDay <= daysInMonth) {
            dayCombo.setSelectedIndex(selectedDay - 1);
        }
    }
    
    // Method to add a regular member
    private void addRegularMember() {
        try {
            // Get values from text fields
            int id = Integer.parseInt(txtId.getText().trim());
            String name = txtName.getText().trim();
            String location = txtLocation.getText().trim();
            String phone = txtPhone.getText().trim();
            String email = txtEmail.getText().trim();
            String gender = radioMale.isSelected() ? "Male" : (radioFemale.isSelected() ? "Female" : "");
            String dob = comboDOBYear.getSelectedItem() + "-" + 
                    (comboDOBMonth.getSelectedIndex() + 1) + "-" +  
                    comboDOBDay.getSelectedItem();
            String membershipStartDate = comboStartYear.getSelectedItem() + "-" + 
                                   (comboStartMonth.getSelectedIndex() + 1) + "-" + 
                                   comboStartDay.getSelectedItem();
            String referralSource = txtReferralSource.getText().trim();

            // Validation required fields
            if (name.isEmpty() || phone.isEmpty() || email.isEmpty() || gender.isEmpty() ||
                dob.isEmpty() || membershipStartDate.isEmpty()) {
                JOptionPane.showMessageDialog(mainFrame, "Please fill in all required fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Check if ID already exists
            if (isMemberIdExistsInFile(id) || membersList.stream().anyMatch(m -> m.getId() == id)) {
                JOptionPane.showMessageDialog(mainFrame, "Member ID already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Create and add the member
            RegularMember regularMember = new RegularMember(id, name, location, phone, email, gender, dob, membershipStartDate, referralSource);
            membersList.add(regularMember);

            JOptionPane.showMessageDialog(mainFrame, "Regular Member added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            clearFields();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(mainFrame, "Please enter valid numeric values for ID!", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(mainFrame, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // Method to add a premium member
    private void addPremiumMember() {
        try {
            // Get values from text fields
            int id = Integer.parseInt(txtId.getText().trim());
            String name = txtName.getText().trim();
            String location = txtLocation.getText().trim();
            String phone = txtPhone.getText().trim();
            String email = txtEmail.getText().trim();
            String gender = radioMale.isSelected() ? "Male" : (radioFemale.isSelected() ? "Female" : "");
            String dob = comboDOBYear.getSelectedItem() + "-" + 
                    (comboDOBMonth.getSelectedIndex() + 1) + "-" + 
                    comboDOBDay.getSelectedItem();
            String membershipStartDate = comboStartYear.getSelectedItem() + "-" + 
                                   (comboStartMonth.getSelectedIndex() + 1) + "-" + 
                                   comboStartDay.getSelectedItem();
            String trainerName = txtTrainerName.getText().trim();

            // Validate required fields
            if (name.isEmpty() || phone.isEmpty() || email.isEmpty() || gender.isEmpty() ||
                dob.isEmpty() || membershipStartDate.isEmpty() || trainerName.isEmpty()) {
                JOptionPane.showMessageDialog(mainFrame, "Please fill in all required fields!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Check if ID already exists
            if (isMemberIdExistsInFile(id) || membersList.stream().anyMatch(m -> m.getId() == id)) {
                JOptionPane.showMessageDialog(mainFrame, "Member ID already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Create and add the member
            PremiumMember premiumMember = new PremiumMember(id, name, location, phone, email, gender, dob, membershipStartDate, trainerName);
            membersList.add(premiumMember);

            JOptionPane.showMessageDialog(mainFrame, "Premium Member added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            clearFields();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(mainFrame, "Please enter valid numeric values for ID!", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(mainFrame, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // Method to activate membership
    private void activateMembership() {
        try {
            // Get member ID
            int id = Integer.parseInt(txtId.getText());
            
            // Find member
            GymMember foundMember = null;
            for (GymMember member : membersList) {
                if (member.getId() == id) {
                    foundMember = member;
                    break;
                }
            }
            
            // Check if member exists
            if (foundMember == null) {
                JOptionPane.showMessageDialog(mainFrame, "Member not found!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Activate membership
            foundMember.activateMembership();
            
            // Show success message
            JOptionPane.showMessageDialog(mainFrame, "Membership activated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(mainFrame, "Please enter valid numeric values for ID!", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(mainFrame, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // Method to deactivate membership
    private void deactivateMembership() {
        try {
            // Get member ID
            int id = Integer.parseInt(txtId.getText());
            
            // Find member
            GymMember foundMember = null;
            for (GymMember member : membersList) {
                if (member.getId() == id) {
                    foundMember = member;
                    break;
                }
            }
            
            // Check if member exists
            if (foundMember == null) {
                JOptionPane.showMessageDialog(mainFrame, "Member not found!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Deactivate membership
            foundMember.deactivateMembership();
            
            // Show success message
            JOptionPane.showMessageDialog(mainFrame, "Membership deactivated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(mainFrame, "Please enter valid numeric values for ID!", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(mainFrame, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // Method to mark attendance
    private void markAttendance() {
        try {
            // Get member ID
            int id = Integer.parseInt(txtId.getText());
            
            // Find member
            GymMember foundMember = null;
            for (GymMember member : membersList) {
                if (member.getId() == id) {
                    foundMember = member;
                    break;
                }
            }
            
            // Check if member exists
            if (foundMember == null) {
                JOptionPane.showMessageDialog(mainFrame, "Member not found!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Check if membership is active
            if (!foundMember.getActiveStatus()) {
                JOptionPane.showMessageDialog(mainFrame, "Membership is not active!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Mark attendance
            foundMember.markAttendance();
            
            // Show success message
            JOptionPane.showMessageDialog(mainFrame, "Attendance marked successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(mainFrame, "Please enter valid numeric values for ID!", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(mainFrame, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // Method to upgrade plan
    private void upgradePlan() {
        try {
            // Get member ID and plan
            int id = Integer.parseInt(txtId.getText());
            String selectedPlan = (String) comboPlans.getSelectedItem();
            
            // Find member
            GymMember foundMember = null;
            for (GymMember member : membersList) {
                if (member.getId() == id) {
                    foundMember = member;
                    break;
                }
            }
            
            // Check if member exists
            if (foundMember == null) {
                JOptionPane.showMessageDialog(mainFrame, "Member not found!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Check if membership is active
            if (!foundMember.getActiveStatus()) {
                JOptionPane.showMessageDialog(mainFrame, "Membership is not active!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Check if member is RegularMember
            if (!(foundMember instanceof RegularMember)) {
                JOptionPane.showMessageDialog(mainFrame, "This operation is only for Regular Members!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Upgrade plan
            RegularMember regularMember = (RegularMember) foundMember;
            String result = regularMember.upgradePlan(selectedPlan);
            
            // Show result
            JOptionPane.showMessageDialog(mainFrame, result, "Plan Upgrade", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(mainFrame, "Please enter valid numeric values for ID!", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(mainFrame, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // Method to calculate discount
    private void calculateDiscount() {
        try {
            // Get member ID
            int id = Integer.parseInt(txtId.getText());
            
            // Find member
            GymMember foundMember = null;
            for (GymMember member : membersList) {
                if (member.getId() == id) {
                    foundMember = member;
                    break;
                }
            }
            
            // Check if member exists
            if (foundMember == null) {
                JOptionPane.showMessageDialog(mainFrame, "Member not found!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Check if member is PremiumMember
            if (!(foundMember instanceof PremiumMember)) {
                JOptionPane.showMessageDialog(mainFrame, "This operation is only for Premium Members!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Calculate discount
            PremiumMember premiumMember = (PremiumMember) foundMember;
            premiumMember.calculateDiscount();
            
            // Update discount amount text field
            txtDiscountAmount.setText(String.valueOf(premiumMember.getDiscountAmount()));
            
            // Show success message
            JOptionPane.showMessageDialog(mainFrame, "Discount calculated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(mainFrame, "Please enter valid numeric values for ID!", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(mainFrame, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // Method to revert regular member
    private void revertRegularMember() {
        try {
            // Get member ID and removal reason
            int id = Integer.parseInt(txtId.getText());
            String removalReason = txtRemovalReason.getText();
            
            // Find member
            GymMember foundMember = null;
            for (GymMember member : membersList) {
                if (member.getId() == id) {
                    foundMember = member;
                    break;
                }
            }
            
            // Check if member exists
            if (foundMember == null) {
                JOptionPane.showMessageDialog(mainFrame, "Member not found!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Check if member is RegularMember
            if (!(foundMember instanceof RegularMember)) {
                JOptionPane.showMessageDialog(mainFrame, "This operation is only for Regular Members!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Revert member
            RegularMember regularMember = (RegularMember) foundMember;
            regularMember.revertRegularMember(removalReason);
            
            // Show success message
            JOptionPane.showMessageDialog(mainFrame, "Regular Member reverted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(mainFrame, "Please enter valid numeric values for ID!", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(mainFrame, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // Method to revert premium member
    private void revertPremiumMember() {
        try {
            // Get member ID
            int id = Integer.parseInt(txtId.getText());
            
            // Find member
            GymMember foundMember = null;
            for (GymMember member : membersList) {
                if (member.getId() == id) {
                    foundMember = member;
                    break;
                }
            }
            
            // Check if member exists
            if (foundMember == null) {
                JOptionPane.showMessageDialog(mainFrame, "Member not found!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Check if member is PremiumMember
            if (!(foundMember instanceof PremiumMember)) {
                JOptionPane.showMessageDialog(mainFrame, "This operation is only for Premium Members!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Revert member
            PremiumMember premiumMember = (PremiumMember) foundMember;
            premiumMember.revertPremiumMember();
            
            // Show success message
            JOptionPane.showMessageDialog(mainFrame, "Premium Member reverted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(mainFrame, "Please enter valid numeric values for ID!", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(mainFrame, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // Method to pay due amount
    private void payDueAmount() {
        try {
            // Get member ID and paid amount
            int id = Integer.parseInt(txtId.getText());
            double paidAmount = Double.parseDouble(txtPaidAmount.getText());
            
            // Find member
            GymMember foundMember = null;
            for (GymMember member : membersList) {
                if (member.getId() == id) {
                    foundMember = member;
                    break;
                }
            }
            
            // Check if member exists
            if (foundMember == null) {
                JOptionPane.showMessageDialog(mainFrame, "Member not found!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Check if member is PremiumMember
            if (!(foundMember instanceof PremiumMember)) {
                JOptionPane.showMessageDialog(mainFrame, "This operation is only for Premium Members!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Pay due amount
            PremiumMember premiumMember = (PremiumMember) foundMember;
            String result = premiumMember.payDueAmount(paidAmount);
            
            // Show result
            JOptionPane.showMessageDialog(mainFrame, result, "Payment", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(mainFrame, "Please enter valid numeric values for ID and Paid Amount!", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(mainFrame, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // Method to display members
    private void displayMembers() {
        // Create a new frame for display
        JFrame displayFrame = new JFrame("Member Details");
        displayFrame.setSize(800, 400);
        displayFrame.setLayout(new BorderLayout());
        
        // Create a text area for display
        JTextArea textArea = new JTextArea();
        textArea.setEditable(false);
        
        // Add scroll pane
        JScrollPane scrollPane = new JScrollPane(textArea);
        displayFrame.add(scrollPane, BorderLayout.CENTER);
        
        // Display member details
        StringBuilder sb = new StringBuilder();
        for (GymMember member : membersList) {
            // Use a string to capture the display output
            sb.append(member.display());
            sb.append("---------------------------------------\n");
        }
        
        // Set the text
        textArea.setText(sb.toString());
        
        // Display the frame
        displayFrame.setVisible(true);
    }
    
    // Method to clear fields
    private void clearFields() {
        txtId.setText("");
        txtName.setText("");
        txtLocation.setText("");
        txtPhone.setText("");
        txtEmail.setText("");
        txtReferralSource.setText("");
        txtPaidAmount.setText("");
        txtRemovalReason.setText("");
        txtTrainerName.setText("");
        genderGroup.clearSelection();
        comboPlans.setSelectedIndex(0);
        comboDOBYear.setSelectedIndex(0);
        comboDOBMonth.setSelectedIndex(0);
        comboDOBDay.setSelectedIndex(0);
        comboStartYear.setSelectedIndex(0);
        comboStartMonth.setSelectedIndex(0);
        comboStartDay.setSelectedIndex(0);
    }
    
    // Method to save to file
    private void saveToFile() {
        try {
            // Check if there is at least one member
            if (membersList.isEmpty()) {
                JOptionPane.showMessageDialog(mainFrame, "No members to save!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            // Create a file writer
            FileWriter fileWriter = new FileWriter("MemberDetails.txt");
            PrintWriter printWriter = new PrintWriter(fileWriter);
            
            // Write header
            printWriter.printf("%-5s %-15s %-15s %-15s %-25s %-20s %-10s %-10s %-10s %-15s %-10s %-15s %-15s %-15s\n", 
                            "ID", "Name", "Location", "Phone", "Email", "Membership Start Date", "Plan", 
                            "Price", "Attendance", "Loyalty Points", "Active Status", "Full Payment", 
                        "Discount Amount", "Net Amount Paid");
            
            // Write member details
            for (GymMember member : membersList) {
                if (member instanceof RegularMember) {
                    RegularMember regularMember = (RegularMember) member;
                    printWriter.printf("%-5d %-15s %-15s %-15s %-25s %-20s %-10s %-10.2f %-10d %-15.2f %-10b %-15s %-15s %-15s\n", 
                                    regularMember.getId(), regularMember.getName(), regularMember.getLocation(), 
                                    regularMember.getPhone(), regularMember.getEmail(), regularMember.getMembershipStartDate(), 
                                    regularMember.getPlan(), regularMember.getPrice(), regularMember.getAttendance(), 
                                    regularMember.getLoyaltyPoints(), regularMember.getActiveStatus(), "-", "-", "-");
                } else if (member instanceof PremiumMember) {
                    PremiumMember premiumMember = (PremiumMember) member;
                    printWriter.printf("%-5d %-15s %-15s %-15s %-25s %-20s %-10s %-10s %-10d %-15.2f %-10b %-15b %-15.2f %-15.2f\n",
                            premiumMember.getId(), premiumMember.getName(), premiumMember.getLocation(), 
                            premiumMember.getPhone(), premiumMember.getEmail(), premiumMember.getMembershipStartDate(), 
                            "Premium", "50000.0", premiumMember.getAttendance(), 
                            premiumMember.getLoyaltyPoints(), premiumMember.getActiveStatus(), 
                            premiumMember.getIsFullPayment(), premiumMember.getDiscountAmount(), premiumMember.getPaidAmount());
                        }
                    }
                    
                    // Close writers
                    printWriter.close();
                    fileWriter.close();
                    
                    // Show success message
                    JOptionPane.showMessageDialog(mainFrame, "Member details saved to file successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(mainFrame, "Error saving to file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(mainFrame, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
            
            // Method to read from file
            private void readFromFile() {
                try {
                    // Create a file reader
                    FileReader fileReader = new FileReader("MemberDetails.txt");
                    BufferedReader bufferedReader = new BufferedReader(fileReader);
                    
                    // Create a new frame for display
                    JFrame displayFrame = new JFrame("Member Details from File");
                    displayFrame.setSize(800, 400);
                    displayFrame.setLayout(new BorderLayout());
                    
                    // Create a text area for display
                    JTextArea textArea = new JTextArea();
                    textArea.setEditable(false);
                    
                    // Add scroll pane
                    JScrollPane scrollPane = new JScrollPane(textArea);
                    displayFrame.add(scrollPane, BorderLayout.CENTER);
                    
                    // Read and display file contents
                    StringBuilder sb = new StringBuilder();
                    String line;
                    while ((line = bufferedReader.readLine()) != null) {
                        sb.append(line).append("\n");
                    }
                    
                    // Set the text
                    textArea.setText(sb.toString());
                    
                    // Close reader
                    bufferedReader.close();
                    fileReader.close();
                    
                    // Display the frame
                    displayFrame.setVisible(true);
                } catch (FileNotFoundException ex) {
                    JOptionPane.showMessageDialog(mainFrame, "File not found: MemberDetails.txt", "Error", JOptionPane.ERROR_MESSAGE);
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(mainFrame, "Error reading from file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(mainFrame, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
            
            // Main method
            public static void main(String[] args) {
                // Create GUI
                GymGUI gui = new GymGUI();
            }
        }