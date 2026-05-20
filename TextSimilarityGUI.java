import javax.swing.*;
import java.awt.*;
import java.util.*;

public class TextSimilarityGUI extends JFrame {

    JTextArea text1, text2, commonWordsArea;
    JLabel resultLabel;

    public TextSimilarityGUI() {

        setTitle("Text Similarity Checker");
        setSize(900,650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        Color bgColor = new Color(15,30,80);

        // TOP PANEL
        JPanel top = new JPanel(new GridLayout(4,1));
        top.setBackground(bgColor);

        JLabel a = new JLabel("Instructor: Miss Rashida Sohail");
        JLabel b = new JLabel("Student: Muhammad Yousuf (24BSSW068)");
        JLabel c = new JLabel("Student: Hammad Shaikh (24BSSW050)");
        JLabel d = new JLabel("Analysis Of Algorithms");

        JLabel labels[] = {a,b,c,d};

        for(JLabel x:labels){

            x.setForeground(Color.WHITE);
            x.setFont(new Font("Arial",Font.BOLD,16));
            top.add(x);
        }

        add(top,BorderLayout.NORTH);

        // CENTER PANEL
        JPanel center = new JPanel(new GridLayout(1,2));

        text1 = new JTextArea();
        text2 = new JTextArea();

        text1.setBackground(new Color(220,235,255));
        text2.setBackground(new Color(220,235,255));

        text1.setFont(new Font("Arial",Font.PLAIN,16));
        text2.setFont(new Font("Arial",Font.PLAIN,16));

        center.add(new JScrollPane(text1));
        center.add(new JScrollPane(text2));

        add(center,BorderLayout.CENTER);

        // BOTTOM PANEL
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setBackground(bgColor);

        JButton btn = new JButton("Check Similarity");

        btn.setBackground(new Color(0,180,255));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial",Font.BOLD,16));

        resultLabel = new JLabel("Similarity : 0%");
        resultLabel.setForeground(Color.YELLOW);
        resultLabel.setFont(new Font("Arial",Font.BOLD,18));

        commonWordsArea = new JTextArea(6,30);
        commonWordsArea.setEditable(false);

        btn.addActionListener(e -> calculate());

        bottom.add(btn,BorderLayout.NORTH);
        bottom.add(resultLabel,BorderLayout.CENTER);
        bottom.add(new JScrollPane(commonWordsArea),
        BorderLayout.SOUTH);

        add(bottom,BorderLayout.SOUTH);

        setVisible(true);
    }

    void calculate(){

        String t1 = text1.getText()
                .trim()
                .toLowerCase();

        String t2 = text2.getText()
                .trim()
                .toLowerCase();

        // Empty check
        if(t1.isEmpty() || t2.isEmpty()){

            resultLabel.setText(
            "Enter valid text");

            commonWordsArea.setText("");

            return;
        }

        // remove symbols and extra spaces
        t1=t1.replaceAll("[^a-z0-9 ]","")
             .replaceAll("\\s+"," ")
             .trim();

        t2=t2.replaceAll("[^a-z0-9 ]","")
             .replaceAll("\\s+"," ")
             .trim();

        String words1[] = t1.split(" ");
        String words2[] = t2.split(" ");

        HashSet<String> set1 =
        new HashSet<>(Arrays.asList(words1));

        HashSet<String> set2 =
        new HashSet<>(Arrays.asList(words2));

        HashSet<String> common =
        new HashSet<>(set1);

        common.retainAll(set2);

        HashSet<String> different =
        new HashSet<>(set1);

        different.addAll(set2);

        different.removeAll(common);

        HashSet<String> union =
        new HashSet<>(set1);

        union.addAll(set2);

        double similarity =
        ((double)common.size()
        /union.size())*100;

        resultLabel.setText(

        "Similarity : "
        +String.format("%.2f",
        similarity)
        +"%"

        );

        commonWordsArea.setText(

        "Matched Words:\n"
        +(common.isEmpty()
        ? "No Match"
        : common)

        +"\n\nDifferent Words:\n"
        +(different.isEmpty()
        ? "None"
        : different)

        +"\n\nMatched Count: "
        +common.size()

        );
    }

    public static void main(String args[]) {

        new TextSimilarityGUI();

    }
}