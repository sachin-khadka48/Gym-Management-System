import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.util.ArrayList;
import java.awt.Color;
import java.awt.Font;

//import java.awt.*;

public class Gui implements ActionListener {
    // Components
    public JFrame frame;
    public JTextField fieldId, fieldName, fieldLocation, fieldPhone, fieldEmail,fieldDOB,fieldMembershipStart, 
             fieldReferralSource, fieldPaidAmount, fieldRemovalReason, fieldTrainerName;
    public JRadioButton maleRadio, femaleRadio;
    public JComboBox<String> planBox;
    public JComboBox <String> dobyear,dobmonth,dobdate;
    public JComboBox <String> startyear,startmonth, startdate;
    public JButton btnAddRegular, btnAddPremium, btnDisplay, btnActivate, btnDeactivate,
            btnMarkAttendance, btnUpgradePlan, btnCalculateDiscount, btnRevertRegular,
            btnRevertPremium, btnPayDue, btnClear, btnSaveToFile, btnReadFromFile;
    public ButtonGroup genderGroup;

    // Member List
    private ArrayList<GymMember> memberList = new ArrayList<>();
    public static void main(String[]args){
        new Gui().create();
        
    }

   public Gui() {
    frame = new JFrame();
    frame.setTitle("Gym Management System");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setSize(900, 800);
    frame.setLayout(null);
   //frame.getContentPane().setBackground(Color.red);// Set background color
    
    
     
    // Add centered title label
    JLabel titleLabel = new JLabel("<html><i>Gym Management System</i></html>", SwingConstants.CENTER);
    titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
    titleLabel.setBounds(200, -10, 900, 50); // Full width of frame
    frame.add(titleLabel);

    // Make frame visible
    frame.setVisible(true);
}

    private void create()
    {
        //frame.setBackground(Color.GRAY);
        JLabel label;

        // ID Input
        label = new JLabel("ID:");
        label.setBounds(30, 30, 150, 25);
        frame.add(label);
        fieldId = new JTextField();
        fieldId.setBounds(200, 30, 200, 25);
        frame.add(fieldId);

        // Name Input
        label = new JLabel("Name:");
        label.setBounds(30, 70, 150, 25);
        frame.add(label);
        fieldName = new JTextField();
        fieldName.setBounds(200, 70, 200, 25);
        frame.add(fieldName);

        // Location Input
        label = new JLabel("Location:");
        label.setBounds(30, 110, 150, 25);
        frame.add(label);
        fieldLocation = new JTextField();
        fieldLocation.setBounds(200, 110, 200, 25);
        frame.add(fieldLocation);

        // Phone Input
        label = new JLabel("Phone:");
        label.setBounds(30, 150, 150, 25);
        frame.add(label);
        fieldPhone = new JTextField();
        fieldPhone.setBounds(200, 150, 200, 25);
        frame.add(fieldPhone);

        // Email Input
        label = new JLabel("Email:");
        label.setBounds(30, 190, 150, 25);
        frame.add(label);
        fieldEmail = new JTextField();
        fieldEmail.setBounds(200, 190, 200, 25);
        frame.add(fieldEmail);

        // Gender Input
        label = new JLabel("Gender:");
        label.setBounds(30, 230, 150, 25);
        frame.add(label);
        maleRadio = new JRadioButton("Male");
        maleRadio.setBounds(200, 230, 80, 25);
        femaleRadio = new JRadioButton("Female");
        femaleRadio.setBounds(290, 230, 80, 25);
        genderGroup = new ButtonGroup();
        genderGroup.add(maleRadio);
        genderGroup.add(femaleRadio);
        frame.add(maleRadio);
        frame.add(femaleRadio);

        // DOB Input
        label = new JLabel("DOB:");
        label.setBounds(30, 270, 150, 25);
        frame.add(label);
        dobyear = new JComboBox<>();
        
        String[] years = new String[81];
        for (int i = 0; i < 81; i++) {
            years[i] = String.valueOf(2000 + i);
        }
        JComboBox<String> dobyear = new JComboBox<>(years);
        dobyear.setBounds(200, 270, 80, 25);
        frame.add(dobyear);
        dobmonth= new JComboBox<>();
        dobmonth.addItem("Baishakh");
        dobmonth.addItem("Jestha");
        dobmonth.addItem("Ashadh");
        dobmonth.addItem("Shrawan");
        dobmonth.addItem("Bhadra");
        dobmonth.addItem("Ashwin");
        dobmonth.addItem("Kartik");
        dobmonth.addItem("Mangsir");
        dobmonth.addItem("Poush");
        dobmonth.addItem("Magh");
        dobmonth.addItem("Falgun");
        dobmonth.addItem("Chaitra");
        dobmonth.setBounds(280, 270, 100,25);
        frame.add(dobmonth);
        dobdate= new JComboBox<>();
        dobdate.addItem("1");
        dobdate.addItem("2");
        dobdate.addItem("3");
        dobdate.addItem("4");
        dobdate.addItem("5");
        dobdate.addItem("6");
        dobdate.addItem("7");
        dobdate.addItem("8");
        dobdate.addItem("9");
        dobdate.addItem("10");
        dobdate.addItem("11");
        dobdate.addItem("12");
        dobdate.addItem("13");
        dobdate.addItem("14");
        dobdate.addItem("15");
        dobdate.addItem("16");
        dobdate.addItem("17");
        dobdate.addItem("18");
        dobdate.addItem("19");
        dobdate.addItem("20");
        dobdate.addItem("21");
        dobdate.addItem("22");
        dobdate.addItem("23");
        dobdate.addItem("24");
        dobdate.addItem("25");
        dobdate.addItem("26");
        dobdate.addItem("27");
        dobdate.addItem("28");
        dobdate.addItem("29");
        dobdate.addItem("30");
        dobdate.addItem("31");
        dobdate.addItem("32");
        dobdate.setBounds(380, 270, 80, 25);
        frame.add(dobdate);

        // Membership Start Date Input
        label = new JLabel("Membership Start Date:");
        label.setBounds(30, 310, 150, 25);
        frame.add(label);
        startyear= new JComboBox<>();
        String[] year = new String[21];
        for (int i = 0; i < 21; i++) {
            year[i] = String.valueOf(2060 + i);
        }
        JComboBox<String> startyear = new JComboBox<>(year);
        startyear.setBounds(200,310,80,25);
        //fieldMembershipStart.setBounds(200, 310, 200, 25);
        frame.add(startyear);
        startmonth= new JComboBox<>();
        String[] months = {
            "Baisakh","Jestha","Ashadh","Shrawan ","Bhadra","Ashwin","Kartik","Mangsir","Poush",
            "Magh","Falgun","Chaitra"};
        JComboBox<String> startmonth = new JComboBox<>(months);
        startmonth.setBounds(280, 310, 100, 25);
        frame.add(startmonth);
        
        startdate= new JComboBox<>();
        String[] date= new String[32];
        for(int i=0; i<32; i++){
            date[i]= String.valueOf(1+ i);
        }JComboBox<String> startdate= new JComboBox<>(date);
        startdate.setBounds(380,310,50,25);
        frame.add(startdate);

        // Define remaining input fields and UI components
        // Referral Source Input
        label = new JLabel("Referral Source:");
        label.setBounds(30, 350, 150, 25);
        frame.add(label);
        fieldReferralSource = new JTextField();
        fieldReferralSource.setBounds(200, 350, 200, 25);
        frame.add(fieldReferralSource);

        // Trainer Name Input
        label = new JLabel("Trainer's Name:");
        label.setBounds(30, 390, 150, 25);
        frame.add(label);
        fieldTrainerName = new JTextField();
        fieldTrainerName.setBounds(200, 390, 200, 25);
        frame.add(fieldTrainerName);

        // Plan Selection
        label = new JLabel("Plan:");
        label.setBounds(30, 430, 150, 25);
        frame.add(label);
        planBox = new JComboBox<>(new String[] { "Basic", "Standard", "Deluxe" });
        planBox.setBounds(200, 430, 150, 25);
        frame.add(planBox);

        // Paid Amount Input
        label = new JLabel("Paid Amount:");
        label.setBounds(950,10,100,30);
        frame.add(label);
        fieldPaidAmount = new JTextField();
        fieldPaidAmount.setBounds(1050,10,150,30);
        frame.add(fieldPaidAmount);

        // Removal Reason Input
        label = new JLabel("Removal Reason:");
        label.setBounds(950, 110, 150, 25);
        frame.add(label);
        fieldRemovalReason = new JTextField();
        fieldRemovalReason.setBounds(1050, 110, 200, 25);
        frame.add(fieldRemovalReason);
        // Creating non-editable JTextField to display Rs 4000
        JLabel regularPlanPriceLabel = new JLabel("Regular plan price:");
        regularPlanPriceLabel.setBounds(950, 210, 150, 30); // New label added
        frame.add(regularPlanPriceLabel);

        JTextField priceField = new JTextField("Rs 6500");
        priceField.setBounds(1080, 210, 150, 30); // Updated x-axis position to 700
        priceField.setEditable(false);
        priceField.setHorizontalAlignment(JTextField.CENTER); // Proper alignment
        priceField.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 18)); // Fixed Font initialization
        frame.add(priceField);

        JLabel discountLabel = new JLabel("Discount Amount:");
        discountLabel.setBounds(950, 310, 150, 30); // Positioned below regular plan price
        frame.add(discountLabel);

        JTextField discountField = new JTextField("Rs 3000");
        discountField.setBounds(1080, 310, 200, 30); // Positioned below priceField
        discountField.setEditable(false);
        discountField.setHorizontalAlignment(JTextField.CENTER); // Proper alignment
        discountField.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 18)); // Fixed Font initialization
        frame.add(discountField);
        
        JLabel premiumlabel= new JLabel("Premium Plan Price:");
        premiumlabel.setBounds(950,410,150,30);
        frame.add(premiumlabel);
        
        JTextField premiumpriceField= new JTextField("Rs 50000");
        premiumpriceField.setBounds(1080,410,200,30);
        premiumpriceField.setEditable(false);
        premiumpriceField.setHorizontalAlignment(JTextField.CENTER);
        premiumpriceField.setFont(new java.awt.Font("Arial",java.awt.Font.PLAIN, 18));
        frame.add(premiumpriceField);

        // Buttons
        btnAddRegular = new JButton("Add Regular Member");
        btnAddRegular.setBounds(30, 480, 200, 30);
        btnAddRegular.addActionListener(this);
        frame.add(btnAddRegular);
        
        
        

        btnAddPremium = new JButton("Add Premium Member");
        btnAddPremium.setBounds(1080, 480, 200, 30);
        btnAddPremium.addActionListener(this);
        
        frame.add(btnAddPremium);

        btnDisplay = new JButton("Display Members");
        btnDisplay.setBounds(30, 560, 200, 30);
        btnDisplay.addActionListener(this);
        frame.add(btnDisplay);

        btnActivate = new JButton("Activate Membership");
        btnActivate.setBounds(30, 520, 200, 30);
        btnActivate.addActionListener(this);
        frame.add(btnActivate);

        btnDeactivate = new JButton("Deactivate Membership");
        btnDeactivate.setBounds(1080, 560, 200, 30);
        btnDeactivate.addActionListener(this);
        frame.add(btnDeactivate);

        btnMarkAttendance = new JButton("Mark Attendance");
        btnMarkAttendance.setBounds(1080, 520, 200, 30);
        btnMarkAttendance.addActionListener(this);
        frame.add(btnMarkAttendance);

        btnCalculateDiscount = new JButton("Calculate Discount");
        btnCalculateDiscount.setBounds(1080, 600, 200, 30);
        btnCalculateDiscount.addActionListener(this);
        frame.add(btnCalculateDiscount);

        btnRevertRegular = new JButton("Revert Regular Member");
        btnRevertRegular.setBounds(30, 640, 200, 30);
        btnRevertRegular.addActionListener(this);
        frame.add(btnRevertRegular);

        btnRevertPremium = new JButton("Revert Premium Member");
        btnRevertPremium.setBounds(30, 600, 200, 30);
        btnRevertPremium.addActionListener(this);
        frame.add(btnRevertPremium);

        btnClear = new JButton("Clear Fields");
        btnClear.setBounds(1080, 640, 200, 30);
        btnClear.addActionListener(this);
        frame.add(btnClear);

    }

    @Override
    public void actionPerformed(ActionEvent a) {
        try {
            if (a.getSource() == btnAddRegular) {
                regularmember();
            } else if (a.getSource() == btnAddPremium) {
                premiummember();
            } else if (a.getSource() == btnDisplay) {
                display();
            } else if (a.getSource() == btnActivate) {
                activate();
            } else if (a.getSource() == btnDeactivate) {
                deactivate();
            } else if (a.getSource() == btnMarkAttendance) {
                markAttendance();
            }else if (a.getSource() == btnCalculateDiscount) {
                calculateDiscount();
            } else if (a.getSource() == btnRevertRegular) {
                revertRegularMember();
            } else if (a.getSource() == btnRevertPremium) {
                revertPremiumMember();
            } else if (a.getSource() == btnClear) {
                clearFields();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frame, "An Error Occurred: " + ex.getMessage(), "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
        }

    private void regularmember() {
    try {
        int id = Integer.parseInt(fieldId.getText().trim());
        String gender = maleRadio.isSelected() ? "Male" : "Female";
        
        // Combining DOB from combo boxes
        String dob = dobdate.getSelectedItem() + "/" + dobmonth.getSelectedItem() + "/" + dobyear.getSelectedItem();
        
        // Combining Membership Start Date from combo boxes
        String membershipStart = startdate.getSelectedItem() + "/" + startmonth.getSelectedItem() + "/" + startyear.getSelectedItem();
        
        memberList.add(new RegularMember(
                id, fieldName.getText(), fieldLocation.getText(), fieldPhone.getText(),
                fieldEmail.getText(), gender, dob, membershipStart,
                fieldReferralSource.getText()));
        JOptionPane.showMessageDialog(frame, "Regular Member added successfully.");
       // clearFields();
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(frame, "Please enter valid details!", "Invalid Input",
                JOptionPane.ERROR_MESSAGE);
    }
}

private void premiummember() {
    try {
        int id = Integer.parseInt(fieldId.getText().trim());
        String gender = maleRadio.isSelected() ? "Male" : "Female";
        
        // Combining DOB from combo boxes
        String dob = dobdate.getSelectedItem() + "/" + dobmonth.getSelectedItem() + "/" + dobyear.getSelectedItem();
        
        // Combining Membership Start Date from combo boxes
        String membershipStart = startdate.getSelectedItem() + "/" + startmonth.getSelectedItem() + "/" + startyear.getSelectedItem();
        
        memberList.add(new PremiumMember(
                id, fieldName.getText(), fieldLocation.getText(), fieldPhone.getText(),
                fieldEmail.getText(), gender, dob, membershipStart, fieldTrainerName.getText()));
        JOptionPane.showMessageDialog(frame, "Premium Member added successfully.");
       // clearFields();
    } catch (Exception ex) {
        JOptionPane.showMessageDialog(frame, "Please enter valid details!", "Invalid Input",
                JOptionPane.ERROR_MESSAGE);
    }
}



  private void display() {
    StringBuilder members = new StringBuilder();
    for (GymMember member : memberList) {
        if (member.marksAsReverted()) {  // Use marksAsReverted() instead of isReverted()
            continue;  // Skip reverted members
        }
        members.append(member.getClass().getSimpleName())
                .append(": ")
                .append(member.id)
                .append(", ")
                .append(member.name)
                .append("\n");
    }
    JOptionPane.showMessageDialog(frame, members.length() == 0 ? "No Members to Display!" : members.toString(),
            "Gym Members", JOptionPane.INFORMATION_MESSAGE);
}




    private void activate() {
        try {
            int id = findMemberId("Activate Membership");
            if (id == -1)
                return;
            for (GymMember member : memberList) {
                if (member.id == id) {
                    member.activate();
                    JOptionPane.showMessageDialog(frame, "Membership activated for member ID: " + id);
                    return;
                }
            }
            JOptionPane.showMessageDialog(frame, "No member found with ID: " + id, "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Please enter a valid ID to activate membership!", "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deactivate() {
        try {
            int id = findMemberId("Deactivate Membership");
            if (id == -1)
                return;
            for (GymMember member : memberList) {
                if (member.id == id) {
                    member.deactivate();
                    JOptionPane.showMessageDialog(frame, "Membership deactivated for member ID: " + id);
                    return;
                }
            }
            JOptionPane.showMessageDialog(frame, "No member found with ID: " + id, "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Please enter a valid ID to deactivate membership!", "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void markAttendance() {
        try {
            int id = findMemberId("Mark Attendance");
            if (id == -1)
                return;
            for (GymMember member : memberList) {
                if (member.id == id) {
                    if (member.activeStatus) {
                        member.markAttendance();
                        JOptionPane.showMessageDialog(frame, "Attendance marked for member ID: " + id);
                    } else {
                        JOptionPane.showMessageDialog(frame, "Membership is not active. Cannot mark attendance!",
                                "Warning", JOptionPane.WARNING_MESSAGE);
                    }
                    return;
                }
            }
            JOptionPane.showMessageDialog(frame, "No member found with ID: " + id, "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Please enter a valid ID to mark attendance!", "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

     private void calculateDiscount() {
        try {
            int id = findMemberId("Calculate Discount");
            if (id == -1)
                return;

            for (GymMember member : memberList) {
                if (member.id == id && member instanceof PremiumMember) {
                    PremiumMember premiumMember = (PremiumMember) member;
                    premiumMember.calculateDiscount();
                    return;
                }
            }
            JOptionPane.showMessageDialog(frame, "No Premium Member found with ID: " + id, "Error",
                    JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Error occurred while calculating discount!", "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

   private void revertPremiumMember() {
    try {
        int id = findMemberId("Revert Premium Member");
        if (id == -1) return;

        for (GymMember member : memberList) {
            if (member.id == id && member instanceof PremiumMember) {
                PremiumMember premiumMember = (PremiumMember) member;
                premiumMember.revertPremiumMember();
                premiumMember.markAsReverted();  // Mark the member as reverted
                JOptionPane.showMessageDialog(frame, "Premium Member reverted successfully for ID: " + id);
                return;
            }
        }
        JOptionPane.showMessageDialog(frame, "No Premium Member found with ID: " + id, "Error", JOptionPane.ERROR_MESSAGE);
    } catch (Exception e) {
        JOptionPane.showMessageDialog(frame, "Error occurred while reverting the premium member!", "Error", JOptionPane.ERROR_MESSAGE);
    }
}

private void revertRegularMember() {
    try {
        int id = findMemberId("Revert Regular Member");
        if (id == -1) return;

        for (GymMember member : memberList) {
            if (member.id == id && member instanceof RegularMember) {
                String reason = JOptionPane.showInputDialog("Enter Reason for Reverting:");
                RegularMember regularMember = (RegularMember) member;
                regularMember.revertRegularMember(reason);
                regularMember.markAsReverted();  // Mark the member as reverted
                JOptionPane.showMessageDialog(frame, "Regular Member reverted successfully for ID: " + id);
                return;
            }
        }
        JOptionPane.showMessageDialog(frame, "No Regular Member found with ID: " + id, "Error", JOptionPane.ERROR_MESSAGE);
    } catch (Exception e) {
        JOptionPane.showMessageDialog(frame, "Error occurred while reverting the regular member!", "Error", JOptionPane.ERROR_MESSAGE);
    }
}

 // }private int findMemberId(String action) {
        private int findMemberId(String action) {
        try {
            String input = JOptionPane.showInputDialog("Enter Member ID to " + action + ":");
            return input != null ? Integer.parseInt(input.trim()) : -1;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Invalid ID provided!", "Error", JOptionPane.ERROR_MESSAGE);
            return -1;
        }
    }

   private void clearFields() {
    try {
        // Ensure the text fields are not null before setting their text
        if (fieldId != null) fieldId.setText("");
        if (fieldName != null) fieldName.setText("");
        if (fieldLocation != null) fieldLocation.setText("");
        if (fieldPhone != null) fieldPhone.setText("");
        if (fieldEmail != null) fieldEmail.setText("");
        if (fieldDOB != null) fieldDOB.setText("");
        if (fieldMembershipStart != null) fieldMembershipStart.setText("");
        if (fieldReferralSource != null) fieldReferralSource.setText("");
        if (fieldTrainerName != null) fieldTrainerName.setText("");
        if(fieldPaidAmount !=null) fieldPaidAmount.setText("");
        if(fieldRemovalReason != null) fieldRemovalReason.setText("");

        // Clear the gender radio button selection, ensuring the gender group is initialized
        if (genderGroup != null) {
            genderGroup.clearSelection();
        }

        // Reset the plan combo box to its default selection, ensuring the combo box is initialized
        if (planBox != null) {
            planBox.setSelectedIndex(0);  // Assuming 0 is the default index for your combo box
        }
        
    } catch (Exception e) {
        JOptionPane.showMessageDialog(frame, "An Error Occurred: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}
}
    

