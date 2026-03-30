import java.awt.Color;
import java.awt.Dimension;
import javax.swing.JButton;

//interface dodany tylko i wyłącznie aby spełnić założenia projektowe
//rozumiem po co są potrzebne ale projekt robię sam więc wiem co gdzie i jak ma działać :)
interface input{
    void inputFunction(Display display, String text); 
}

public class Button extends JButton implements input{

    Button(String text, int buttonColor, Display display) {
        this.setPreferredSize(new Dimension(65,65));
        this.setText(text);
        this.setFocusable(false);
        this.setBackground(new Color(buttonColor));
        this.setForeground(Color.BLACK);
        this.setBorder(null);

        // ActionListener dodaje polimorfizm interface'owy przyciskom.
        // Dodatkowo przysicki są rozróżniane przez String przy wywoływaniu calculateResult()
        this.addActionListener(e -> {
            if(!display.getActionLockState()){
                switch (text) {
                    case "Clear" -> {
                        display.setText("");
                        display.setCache("");
                        display.actionTaken(null);
                    }
                    case "Bin" -> {
                        display.setText(display.toBinary(display.getText()));
                    }
                    case "Hex" -> {
                        display.setText(display.toHex(display.getText()));
                    }
                    case "Sqrt" -> {
                        inputFunction(display,text);
                    }
                    case "+" -> {
                        inputFunction(display,text);
                    }
                    case "-" -> {
                        if(display.getActionType() == null && display.getText().equals("")){
                            String currentValue = display.getText();
                            currentValue += text;
                            display.setText(currentValue);
                        }
                        else {
                            inputFunction(display,text);
                        }
                    }
                    case "*" -> {
                        inputFunction(display,text);
                    }
                    case "/" -> {
                        inputFunction(display,text);
                    }
                    case "Pow" -> {
                        inputFunction(display,text);
                    }
                    case "=" -> {
                        if(display.getActionType() != null)
                        display.setText(
                            display.calulateResult(display.getCache(), display.getText(), display.getActionType())
                            );
                        
                    }
                    case "." -> {
                        String currentValue = display.getText();
                        if(!currentValue.contains(".")){
                            if(display.getText().isEmpty()){
                                currentValue += "0";
                            }
                            currentValue+=text;
                            display.setText(currentValue);
                        }
                    }
                    default -> {
                        String currentValue = display.getText();
                        currentValue += text;
                        display.setText(currentValue);
                    }
                }
            }
            else if (text.equals("Clear")) {
                display.setActionLock(false);
                Window.changeButtonColor(Window.Clear,0xF63E02);
                display.setText("");
                display.setCache("");
                display.actionTaken(null);
            }
        });
    }

    //Dowiedziałem się że można w konstruktorze "odziedziczyć" inny konstruktor, aby nieznacznie go zmienić, ale nie powielać treści poprzedniego
    Button(String text, int buttonColor, Display display, int width) {
        this(text, buttonColor, display);
        this.setPreferredSize(new Dimension(width,65));
        
    }
    
    //implementacja interfacu
    public void inputFunction(Display display, String text){
        if(!display.getText().isEmpty() && !display.getText().equals("-")){
            if(display.getActionType() == null){
                display.actionTaken(text);
                display.setCache(display.getText());
                display.setText("");
            }
            else{
                display.setCache(display.calulateResult(display.getCache(), display.getText(), display.getActionType()));
                display.actionTaken(text);
                display.setText("");
            }
        }
    }
    
    
}
