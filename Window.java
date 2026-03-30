import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Window extends JFrame{
    Window(){
        // modelowanie okienka
        this.setTitle("Calc!");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(800,800);
        this.setLayout(new BorderLayout());
        this.setResizable(false);
        this.getContentPane().setBackground(new Color(0xFF6201));
        
        ImageIcon icon = new ImageIcon("icon.png");
        this.setIconImage(icon.getImage());

        // Wszystkie panele tworzące strukturę okienka
        Panel Face = new Panel(600,800,0xE57C04);
        Panel FrontSpace = new Panel(400,100,0xE57C04);
        Panel DisplaySpace = new Panel(400,100,0xF63E02);
        Panel PinPad = new Panel(400,400,0xE57C04);
        Panel Footer = new Panel(400, 100, 0xE57C04);
        Panel SideBarL = new Panel(100,100,0xFF6201);
        Panel SideBarR = new Panel(100,100,0xFF6201);

        // Stopka z autorem
        JLabel Autor = new JLabel();
        Autor.setText("Autor: Adrian Torbus");
        Autor.setFont(new Font("MV Boli",Font.PLAIN, 25));
        Autor.setForeground(Color.BLACK);
        Autor.setBorder(null);
        
        // Dodawanie obiektów do docelowych kontenerów
        this.add(SideBarL,BorderLayout.WEST);
        this.add(SideBarR,BorderLayout.EAST);
        this.add(Face,BorderLayout.CENTER);
        Face.add(FrontSpace);
        Face.add(DisplaySpace, FlowLayout.CENTER);
        Face.add(PinPad);
        Footer.add(Autor);
        Face.add(Footer, BorderLayout.SOUTH);
        PinPad.setLayout(new FlowLayout(FlowLayout.CENTER, 10,10));
        

        Display Display = new Display();

        generateButtons(PinPad,Display);

        DisplaySpace.add(Display);
                
        this.setVisible(true);
    }

    //Clear zadeklarowałem poza metodą bo potrzebowałem się odwołać do niego żeby zmieniać jego kolor
    static Button Clear;

    // Początkowo miałem generowanie guzików w konstruktorze klasy, ale nie podobało mi się jak to rozciągnęło klasę,
    // więc wyrzuciłem generację do osobnej metody a w konstruktorze tylko ją wywołałem
    public static void generateButtons(Panel PinPad, Display display){
        for(int i = 1, overall = 9; i<=3;i++){
            // pomimo że przez cały okres powstawania projektu VS Code krzyczał na mnie żebym zamienił te dwa if else'y na switcha
            // to pamiętałem, że Pan Profesor mówił że if else jest zawsze bardziej efektywny, ale mniej przyjrzysty przy większej ilości elementów
            // a skoro jest ich tylko tyle to postaniłem je zostawić
            if(i == 1){
                Button Binary = new Button("Bin",0xF63E02,display);
                PinPad.add(Binary);
            }
            else if(i == 2){
                Button Hex = new Button("Hex",0xF63E02,display);
                PinPad.add(Hex);
            }
            else{
                Button Sqrt = new Button("Sqrt",0xF63E02,display);
                PinPad.add(Sqrt);
            }
            for(int j = 1; j<=3;j++){
                Button Number = new Button(Integer.toString(overall),0xF3B700,display);
                PinPad.add(Number);
                overall--;
            }
            if(i == 1){
                Button Sum = new Button("+",0xF63E02,display);
                PinPad.add(Sum);
            }
            else if(i == 2){
                Button Min = new Button("-",0xF63E02,display);
                PinPad.add(Min);
            }
            else{
                Button Multi = new Button("*",0xF63E02,display);
                PinPad.add(Multi);
            }
        }
        Button Pow = new Button("Pow",0xF63E02,display);
        PinPad.add(Pow);
        Clear = new Button("Clear",0xF63E02,display);
        PinPad.add(Clear);
        Button Number = new Button("0",0xF3B700,display);
        PinPad.add(Number);
        Button Dot = new Button(".",0xF63E02,display);
        PinPad.add(Dot);
        Button Div = new Button("/",0xF63E02,display);
        PinPad.add(Div);
        Button Eq = new Button("=",0xF63E02,display,365);
        PinPad.add(Eq);
    }

    // Funkcja do sygnalizacji użytkownikowi kiedy actionLock jest aktywny
    public static void changeButtonColor(Button button,int color){
        button.setBackground(new Color(color));
    }
}
