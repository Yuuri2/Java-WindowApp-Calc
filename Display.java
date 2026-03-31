 import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.JTextField;

public class Display extends JTextField {
    // Dane hermetyczne prywatne, sterowane getterami i setterami
    private String cache = "";
    private String LastPerformedAction = null;
    private boolean actionLock = false;

    Display() {
        this.setPreferredSize(new Dimension(380,90));
        this.setBackground(new Color(0xd4f9fa));
        this.setFont(new Font("Comic Sans",Font.BOLD,40));
        this.setEditable(false);
        this.setText("");
        this.setFocusable(false);
        this.setBorder(null);
        this.setHorizontalAlignment(RIGHT);
    }
    //Said gettery i settery
    public boolean getActionLockState(){
        return actionLock;
    }
    public void setActionLock(boolean state){
        actionLock = state;
    }

    public void actionTaken(String action){
        LastPerformedAction = action;
    }

    public String getActionType(){
        return LastPerformedAction;
    }

    public void setCache(String value){
        cache = value;
    }

    public String getCache(){
        return cache;
    }

    // Funkcja generuje wynik i podaje go jako String, aby następnie został wypisany na wyświetlaczu
    public String calulateResult(String value1, String value2, String action){
        String result = "";
        //Zabezpieczenie przed rozwiązaniem na pustuch wartościach
        if (value1.equals("") || value2.equals("")) {
            setActionLock(true);
            result = "MissingArgs";
            Window.changeButtonColor(Window.Clear,0xbfff94);
            return result;
        }
        
        switch (action) {
            case "+":
                result = Double.toString(Double.parseDouble(value1) + Double.parseDouble(value2));
                break;
            case "-":
                result = Double.toString(Double.parseDouble(value1) - Double.parseDouble(value2));
                break;
            case "*":
                result = Double.toString(Double.parseDouble(value1) * Double.parseDouble(value2));
                break;
            case "/":
                //Przy debugowaniu uznałem że prarsowanie będzie lepsze niż .Equals("0"), bo nie działało gdy podawało się zero jako 0.0
                if(Double.parseDouble(value2) == 0){
                    setActionLock(true);
                    result = "Err(Div/0)";
                    Window.changeButtonColor(Window.Clear,0xbfff94);
                    return result;
                }
                result = Double.toString(Math.round(Double.parseDouble(value1) / Double.parseDouble(value2)*100.0)/100.0);
                break;
            case "Pow":
                result = Double.toString(Math.pow(Double.parseDouble(value1), Double.parseDouble(value2)));
                break;
            case "Sqrt":
                result = Double.toString(Math.pow(Double.parseDouble(value1), 1 / Double.parseDouble(value2)));
                break;
            default:
                //Program nigdy tu nie wejdzie bo fizycznie nie ma na to szansy bez ręcznego jego rozszerzenia
                System.err.println("Funkcjonalność programu rozszerzona, bez dodania tej opcji w funkcji obliczającej");
        }
        actionTaken(null);
        setCache("");


        //Dodatkowa funkcjonalność: Jeśli liczba jest całkowita nie jest dodawane jest .0 na końcu
        double temp = Double.parseDouble(result);

        if(temp % 1 == 0){
            return String.valueOf((long) temp);
        }
        else{
            return result;
        }
    }
    String toBinary(String value){
        String binary = "";
        try {
            int temp = Integer.parseInt(value);
            while(temp != 0){
                binary+=temp%2;
                temp=temp/2;
            }
            Window.changeButtonColor(Window.Clear,0xbfff94);
            setActionLock(true);
            return new StringBuilder(binary).reverse().toString();
        } catch (NumberFormatException e) {
            return value;
        }
    }
    String toHex(String value){
        String hex = "";
        try {
            int temp = Integer.parseInt(value);
            while(temp != 0){
                switch (temp%16) {
                    case 10:
                        hex+="A";
                        break;
                    case 11:
                        hex+="B";
                        break;
                    case 12:
                        hex+="C";
                        break;
                    case 13:
                        hex+="D";
                        break;
                    case 14:
                        hex+="E";
                        break;
                    case 15:
                        hex+="F";
                        break;
                    default:
                        hex+=temp%16;
                }
                temp=temp/16;
                }
                Window.changeButtonColor(Window.Clear,0xbfff94);
                setActionLock(true);
                return new StringBuilder(hex).reverse().toString();
        } catch (NumberFormatException e) {
            return value;
        }
    }
}
