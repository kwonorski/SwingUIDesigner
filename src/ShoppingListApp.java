import javax.swing.*;
import java.awt.*;

public class ShoppingListApp {
    private JPanel mainPanel;
    private JTextField itemInput;
    private JButton addButton;
    private JButton deleteButton;
    private JList<String> itemsList;
    private DefaultListModel<String> listModel;

    public ShoppingListApp() {
        mainPanel = new JPanel(new BorderLayout());

        itemInput = new JTextField();
        addButton = new JButton("Dodaj");
        deleteButton = new JButton("Usuń zaznaczone");
        itemsList = new JList<>();

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(itemInput, BorderLayout.CENTER);
        topPanel.add(addButton, BorderLayout.EAST);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(new JScrollPane(itemsList), BorderLayout.CENTER);
        mainPanel.add(deleteButton, BorderLayout.SOUTH);

        listModel = new DefaultListModel<>();
        itemsList.setModel(listModel);

        addButton.addActionListener(e -> {
            String text = itemInput.getText();
            if (!text.isEmpty()) {
                listModel.addElement(text);
                itemInput.setText("");
            }
        });

        deleteButton.addActionListener(e -> {
            int index = itemsList.getSelectedIndex();
            if (index != -1) {
                listModel.remove(index);
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Shopping List");
        frame.setContentPane(new ShoppingListApp().mainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setVisible(true);
    }
}