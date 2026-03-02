
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ProjectFormPanel extends JPanel { // [cite: 54]
    private JTextField projectNameField, teamLeaderField, startDateField; // [cite: 15]
    private JComboBox<String> teamSizeBox, projectTypeBox; // [cite: 15]
    private JButton saveButton, clearButton; // [cite: 17, 57]

    public ProjectFormPanel() {
        setLayout(new GridLayout(6, 2, 10, 10)); // [cite: 55]

        add(new JLabel("Project Name:"));
        projectNameField = new JTextField();
        add(projectNameField);

        add(new JLabel("Team Leader:"));
        teamLeaderField = new JTextField();
        add(teamLeaderField);

        add(new JLabel("Team Size:"));
        String[] sizes = {"1-3", "4-6", "7-10", "10+"}; // [cite: 15]
        teamSizeBox = new JComboBox<>(sizes);
        add(teamSizeBox);

        add(new JLabel("Project Type:"));
        String[] types = {"Web", "Mobile", "Desktop", "API"}; // [cite: 15]
        projectTypeBox = new JComboBox<>(types);
        add(projectTypeBox);

        add(new JLabel("Start Date (DD/MM/YYYY):")); // [cite: 15]
        startDateField = new JTextField();
        add(startDateField);

        saveButton = new JButton("Save");
        clearButton = new JButton("Clear");
        add(saveButton);
        add(clearButton);

        saveButton.addActionListener(new ActionListener() { // [cite: 61]
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = projectNameField.getText().trim();
                String leader = teamLeaderField.getText().trim();
                String size = (String) teamSizeBox.getSelectedItem();
                String type = (String) projectTypeBox.getSelectedItem();
                String date = startDateField.getText().trim();

                if (name.isEmpty() || leader.isEmpty() || date.isEmpty()) { // [cite: 64]
                    JOptionPane.showMessageDialog(ProjectFormPanel.this, "Lütfen tüm alanları doldurun.", "Hata", JOptionPane.ERROR_MESSAGE); // [cite: 65]
                    return;
                }

                try (FileWriter fw = new FileWriter("projects.txt", true)) { // [cite: 66, 68]
                    String recordTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")); // [cite: 22, 34, 36]
                    
                    fw.write("=== Project Entry ===\n"); // [cite: 23]
                    fw.write("Project Name : " + name + "\n"); // [cite: 24]
                    fw.write("Team Leader : " + leader + "\n"); // [cite: 25, 26]
                    fw.write("Team Size : " + size + "\n"); // [cite: 27, 28]
                    fw.write("Project Type : " + type + "\n"); // [cite: 29, 30]
                    fw.write("Start Date : " + date + "\n"); // [cite: 31, 32]
                    fw.write("Record Time : " + recordTime + "\n"); // [cite: 33, 34]
                    fw.write("======\n"); // [cite: 35]
                    
                    JOptionPane.showMessageDialog(ProjectFormPanel.this, "Proje başarıyla kaydedildi!", "Başarılı", JOptionPane.INFORMATION_MESSAGE); // [cite: 17, 68]
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(ProjectFormPanel.this, "Dosyaya yazılırken hata oluştu.", "Hata", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        clearButton.addActionListener(new ActionListener() { // [cite: 69]
            @Override
            public void actionPerformed(ActionEvent e) {
                projectNameField.setText(""); // [cite: 71]
                teamLeaderField.setText(""); // [cite: 71]
                startDateField.setText(""); // [cite: 71]
                teamSizeBox.setSelectedIndex(0); // [cite: 72]
                projectTypeBox.setSelectedIndex(0); // [cite: 72]
            }
        });
    }
}