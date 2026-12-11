package i_pattern;

import java.util.regex.Pattern;

import javax.swing.JOptionPane;

public class pattern_1_1 {

	public static void main(String[] args) {
		
		String val = JOptionPane.showInputDialog("숫자만 압력하세요");
		String message = Pattern.matches("^[0-9]*$", val) ? "숫자입니다" : "숫자가 아닙니다";
		JOptionPane.showMessageDialog(null, message);

	}

}
