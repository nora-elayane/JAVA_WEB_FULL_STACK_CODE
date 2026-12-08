package ex08_trace_evenements;

import javax.swing.*;

public class TraceEvenements {
    static void scenario() {
        JButton valider = new JButton("OK");
        JCheckBox option = new JCheckBox("Option");
        int[] n = {0};

        valider.addActionListener(e -> System.out.println("A " + (++n[0])));
        option.addItemListener(e -> System.out.println(option.isSelected() ? "I on" : "I off"));
        option.addActionListener(e -> System.out.println("C"));

        valider.doClick();
        option.setSelected(true);
        option.setSelected(true);
        option.doClick();
        valider.setEnabled(false);
        valider.doClick();
        System.out.println("---");
        valider.setEnabled(true);
        SwingUtilities.invokeLater(() -> System.out.println("L " + n[0]));
        valider.doClick();
        System.out.println("M");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TraceEvenements::scenario);
    }
}
