import javax.swing.*;
import java.awt.*;
import java.util.*;

public class Main {
    private static JTextField nameField;
    private static JSlider codingSlider, creativitySlider, communicationSlider, businessSlider, mathSlider, scienceSlider;
    private static JComboBox<String> interestBox;
    private static JTextArea resultArea;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Career Path Predictor");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 700);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        nameField = new JTextField(20);
        panel.add(new JLabel("Name:"));
        panel.add(nameField);

        panel.add(createSliderPanel("Coding:", codingSlider = new JSlider(0, 5, 0)));
        panel.add(createSliderPanel("Creativity:", creativitySlider = new JSlider(0, 5, 0)));
        panel.add(createSliderPanel("Communication:", communicationSlider = new JSlider(0, 5, 0)));
        panel.add(createSliderPanel("Business:", businessSlider = new JSlider(0, 5, 0)));
        panel.add(createSliderPanel("Mathematics:", mathSlider = new JSlider(0, 5, 0)));
        panel.add(createSliderPanel("Science:", scienceSlider = new JSlider(0, 5, 0)));

        interestBox = new JComboBox<>(new String[]{"Technology", "Design", "Marketing", "Finance", "Research"});
        panel.add(new JLabel("Interest:"));
        panel.add(interestBox);

        JButton predictBtn = new JButton("Predict Career Path");
        predictBtn.addActionListener(e -> predictAndStore());
        panel.add(predictBtn);

        resultArea = new JTextArea(10, 40);
        resultArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Top 3 Career Matches"));
        panel.add(scrollPane);

        frame.setContentPane(panel);
        frame.setVisible(true);
    }

    private static JPanel createSliderPanel(String label, JSlider slider) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JLabel(label), BorderLayout.WEST);
        slider.setMajorTickSpacing(1);
        slider.setPaintTicks(true);
        slider.setPaintLabels(true);
        panel.add(slider, BorderLayout.CENTER);
        return panel;
    }

    private static void predictAndStore() {
        int coding = codingSlider.getValue();
        int creativity = creativitySlider.getValue();
        int communication = communicationSlider.getValue();
        int business = businessSlider.getValue();
        int math = mathSlider.getValue();
        int science = scienceSlider.getValue();
        String interest = (String) interestBox.getSelectedItem();
        String name = nameField.getText().trim();

        Map<String, Integer> topCareers = CareerRecommender.recommendTopCareers(coding, creativity, communication, business, math, science, interest);

        StringBuilder result = new StringBuilder("Top 3 Career Matches:\n");
        int count = 0;
        for (Map.Entry<String, Integer> entry : topCareers.entrySet()) {
            if (++count > 3) break;
            result.append(entry.getKey()).append(" (Score: ").append(entry.getValue()).append(")\n");
            result.append("Resources: ").append(CareerRecommender.getResources(entry.getKey())).append("\n\n");
        }

        resultArea.setText(result.toString());

        // Store first recommended career
        String topCareer = topCareers.keySet().iterator().next();
        Database.storeProfile(name, coding, creativity, communication, business, math, science, interest, topCareer);
    }
}
