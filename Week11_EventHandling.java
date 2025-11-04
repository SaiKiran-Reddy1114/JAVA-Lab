import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Week11_EventHandling {
	public static void main(String[] args) {
		// Keyboard and Mouse demo window
		JFrame f = new JFrame("Event Demo");
		f.setSize(400,300);
		JLabel l = new JLabel("Press keys or click mouse inside the window");
		l.setPreferredSize(new Dimension(380,20));
		JPanel p = new JPanel();
		p.add(l);
		p.addMouseListener(new MouseAdapter(){ public void mouseClicked(MouseEvent e){ l.setText("Mouse clicked at "+e.getX()+","+e.getY()); }});
		f.addKeyListener(new KeyAdapter(){ public void keyPressed(KeyEvent e){ l.setText("Key pressed: "+e.getKeyChar()); }});
		f.add(p);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.setVisible(true);

		// Simple calculator using AWT (buttons)
		Frame calc = new Frame("Calculator");
		TextField tf = new TextField();
		calc.setLayout(new BorderLayout());
		Panel buttons = new Panel(new GridLayout(4,4));
		String[] keys = {"7","8","9","+","4","5","6","-","1","2","3","*","0",".","=","/"};
		for (String k: keys) { Button btn = new Button(k); btn.addActionListener(e-> {
			String cmd = ((Button)e.getSource()).getLabel();
			if (cmd.equals("=")) {
				try { tf.setText(Double.toString(eval(tf.getText()))); } catch(Exception ex) { tf.setText("Err"); }
			} else tf.setText(tf.getText() + cmd);
		}); buttons.add(btn); }
		calc.add(tf, BorderLayout.NORTH); calc.add(buttons, BorderLayout.CENTER);
		calc.setSize(300,300); calc.setVisible(true);
	}
	// very simple eval: only + - * / , no precedence handling beyond left-to-right for demo
	static double eval(String expr) {
		// use ScriptEngine for brevity if available
		try {
			javax.script.ScriptEngine e = new javax.script.ScriptEngineManager().getEngineByName("JavaScript");
			Object r = e.eval(expr);
			return Double.parseDouble(r.toString());
		} catch (Exception ex) { throw new RuntimeException("Eval error"); }
	}
}
