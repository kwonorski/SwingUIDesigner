import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class zad4 {
    private JPanel mainPanel;
    private JTextField inputField;
    private JButton deleteButton;
    private JList<String> taskList;
    private JLabel counterLabel;
    private DefaultListModel<String> listModel;

    public zad4() {
        mainPanel = new JPanel(new BorderLayout());

        inputField = new JTextField();
        mainPanel.add(inputField, BorderLayout.NORTH);

        listModel = new DefaultListModel<>();
        taskList = new JList<>(listModel);
        mainPanel.add(new JScrollPane(taskList), BorderLayout.CENTER);

        deleteButton = new JButton("Usuń");
        counterLabel = new JLabel("Zadań: 0");

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(deleteButton, BorderLayout.WEST);
        bottom.add(counterLabel, BorderLayout.EAST);
        mainPanel.add(bottom, BorderLayout.SOUTH);

        inputField.addActionListener(e -> {
            String text = inputField.getText();
            if (text.isEmpty()) {
                JOptionPane.showMessageDialog(mainPanel, "Pole nie może być puste");
            } else {
                listModel.addElement(text);
                inputField.setText("");
                updateCounter();
            }
        });

        deleteButton.addActionListener(e -> {
            int index = taskList.getSelectedIndex();
            if (index != -1) {
                listModel.remove(index);
                updateCounter();
            }
        });

        taskList.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int index = taskList.locationToIndex(e.getPoint());
                    if (index != -1) {
                        listModel.remove(index);
                        updateCounter();
                    }
                }
            }
        });
    }

    private void updateCounter() {
        counterLabel.setText("Zadań: " + listModel.getSize());
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("zad4");
        frame.setContentPane(new zad4().mainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setVisible(true);
    }
}