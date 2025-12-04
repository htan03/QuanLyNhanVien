package Model;

import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

public class NumberOnlyField extends DocumentFilter {
      @Override
    public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr)
            throws BadLocationException {
        if (string.matches("[-+]?\\d*(\\.\\d+)?([eE][-+]?\\d+)?")) {
            super.insertString(fb, offset, string, attr);
        }
    }

    @Override
    public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs)
            throws BadLocationException {
        if (text.matches("[-+]?\\d*(\\.\\d+)?([eE][-+]?\\d+)?")) {
            super.replace(fb, offset, length, text, attrs);
        }
    }
}
