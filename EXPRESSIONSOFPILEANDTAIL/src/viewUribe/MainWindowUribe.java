package viewUribe;

import javax.swing.*;
import java.util.*;
import controllerUribe.NotationConverterEvaluatorUribe;

public class MainWindowUribe extends JFrame {
    private JTextField inputField;
    private JTextArea outputArea;
    private NotationConverterEvaluatorUribe evaluator;

    public MainWindowUribe() {
        setTitle("Expression Converter and Evaluator - Uribe");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lbl = new JLabel("Enter Infix Expression:");
        lbl.setBounds(20, 20, 200, 25);
        add(lbl);

        inputField = new JTextField();
        inputField.setBounds(200, 20, 350, 25);
        add(inputField);

        JButton btnConvert = new JButton("Convert to Postfix");
        btnConvert.setBounds(20, 60, 200, 30);
        add(btnConvert);

        JButton btnEvaluate = new JButton("Evaluate Postfix");
        btnEvaluate.setBounds(240, 60, 200, 30);
        add(btnEvaluate);

        outputArea = new JTextArea();
        JScrollPane scroll = new JScrollPane(outputArea);
        scroll.setBounds(20, 110, 530, 270);
        add(scroll);

        evaluator = new NotationConverterEvaluatorUribe();

        btnConvert.addActionListener(e -> {
            String infix = inputField.getText().replaceAll("\\s+", "");
            String postfix = evaluator.convertToPostfix(infix);
            outputArea.setText("Postfix: " + postfix);
        });

        btnEvaluate.addActionListener(e -> {
            String infix = inputField.getText().replaceAll("\\s+", "");
            String postfix = evaluator.convertToPostfix(infix);

            // Detectar letras
            Set<Character> variables = new HashSet<>();
            for (char c : postfix.toCharArray()) {
                if (Character.isLetter(c))
                    variables.add(c);
            }

            // Solicitar valores para cada variable
            Map<Character, Double> values = new HashMap<>();
            for (char var : variables) {
                String val = JOptionPane.showInputDialog(this, "Enter value for " + var + ":");
                try {
                    values.put(var, Double.parseDouble(val));
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Invalid value. Default = 0");
                    values.put(var, 0.0);
                }
            }

            double result = evaluator.evaluatePostfixStepByStep(postfix, values);
            outputArea.setText("Postfix: " + postfix + "\n\n" + evaluator.getSteps());
        });
    }

    		public void showWindow() {
    			setVisible(true);
    		}
}
