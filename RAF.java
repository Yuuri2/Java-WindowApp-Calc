import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

public class RAF {
    public static void main( String[] args){
        // File ObiektPlik = new File("plik.txt");
        //     try {
        //         Scanner linia = new Scanner(ObiektPlik);
        //         while(linia.hasNextLine()){
        //             System.out.println(linia.nextLine());
        //         }
        //     } catch (FileNotFoundException ex) {
        //         System.err.println("Plik nie istnieje");
        //     }
        //     try {
        //         PrintWriter doPliku = new PrintWriter(ObiektPlik);
        //         Scanner input = new Scanner(System.in);
                
        //         System.out.println("Podaj tekst do wpisania:");

        //         String text = input.nextLine();

        //         while(!text.equals(".")){
        //             doPliku.write(text + "\n");
        //             doPliku.flush();
        //             text = input.nextLine();
        //         }
        //         doPliku.close();

        //     } catch (FileNotFoundException ex) {
        //         System.err.println("Plik jakimś cudem istniał 10 linijek wyżej ale teraz już nie istnieje :))))");
        //     }

        try    {
            
        RandomAccessFile plik=new RandomAccessFile("PlikDostepuSwobodnego.bin","rw");
     
        plik.writeInt(2020);
        plik.writeInt(12);
        plik.writeInt(4);
        plik.writeUTF("Zapisałem ten string do pliku...");
        
        plik.seek(0);  //przesunięcie na pozycję 0 (początek pliku)
        System.out.println(plik.readInt()+"/"+plik.readInt()+"/"+plik.readInt());
        System.out.println(plik.readUTF());
            }
     catch (FileNotFoundException ex) { System.err.println("Nie mogę zrealizować dostępu do pliku...");}
     catch (IOException ex) { System.err.println("Błąd zapisu...");}
    }

        
    }
