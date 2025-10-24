package main;
import java.awt.Color;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

import javax.swing.JButton;

import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;



public class App implements ActionListener  {

    public JLabel label, answer;
    public JFrame frame;
    public JButton gen, al, alCh, alSym, alChSym, enter, copier;
    public Font btn, btn2;
    public JFormattedTextField num;
    public int number = 0;
    public String mdp;

    public boolean alphabetOn,  alphabetChiffreOn,  alphabetChiffreSymbolOn,    alphabetSymbolOn = false;
 
    Random random = new Random();
    public String[] alphabet = {
    "a","b","c","d","e","f","g","h","i","j", "k"
    ,"l","m","n","o","p","q","r","s","t",
    "u","v","w","x","y","z"
};

    

public String[] alphabetChiffre = {
    "a","b","c","d","e","f","g","h","i","j",
    "k","l","m","n","o","p","q","r","s","t",
    "u","v","w","x","y","z","1","2","3","4","5","6","7","8","9","0" };

public String[] alphabetSymbol = {
    "a","b","c","d","e","f","g","h","i","j",
    "k","l","m","n","o","p","q","r","s","t",
    "u","v","w","x","y","z","!","&","@", "_","-","+","*","$","ù","%","à","?" };

    public String[] alphabetChiffreSymbol = {
    "a","b","c","d","e","f","g","h","i","j",
    "k","l","m","n","o","p","q","r","s","t",
    "u","v","w","x","y","z","!","&","@", "_","-","+","*","$","ù","%","à","?","1","2","3","4","5","6","7","8","9","0" 
};


   

   
    public App() {
         frame = new JFrame();    
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            Panel panel = new Panel();

            btn = new Font("Arial", Font.BOLD, 16);
            btn2 = new Font("Arial", Font.BOLD, 12);

            num = new JFormattedTextField();
            num.setBounds(panel.tileSize * 7, panel.tileSize *8, panel.tileSize/2, panel.tileSize/2); // CHOISIR NOMBRE
            num.setHorizontalAlignment(JFormattedTextField.CENTER);




            

            enter = new JButton("Enter");
            enter.setBounds(panel.tileSize * 7 - 20, panel.tileSize * 8 + 60, panel.tileSize , panel.tileSize/2);     // BOUTTON ALPHABET
            enter.setFocusable(false);
            enter.setFont(btn2);
            enter.setMargin(null);
            enter.setBackground(new Color(179, 215, 232));
            

            
            copier = new JButton("Copier");
            copier.setBounds(panel.tileSize * 7 + 20, panel.tileSize*5, panel.tileSize,60 );    // BOUTTON ALPHABET
            copier.setFocusable(false);
            copier.setFont(btn2);
            copier.setMargin(null);
            copier.setBackground(new Color(179, 215, 232));
      



         

            
            label = new JLabel();
            label.setBounds(panel.tileSize * 2, panel.tileSize, panel.tileSize*6, panel.tileSize);
            label.setText("Générateur de mot de passe");
            label.setFont(new Font("Arial", Font.TYPE1_FONT, 32));
            label.setHorizontalAlignment(JLabel.CENTER);                                    // LABEL DECORATIF 
            label.setBackground(new Color(149, 173, 196));
            label.setLayout(null);
            label.setOpaque(true);
            


            gen = new JButton("Generer");
            gen.setBounds(panel.tileSize * 4, panel.tileSize* 6, panel.tileSize * 2, panel.tileSize/2);     // BOUTTON GENERER
            gen.setFocusable(false);
            gen.setFont(btn);
            gen.setMargin(null);
            gen.setBackground(new Color(179, 215, 232));

            
            al = new JButton("Alphabet");
            al.setBounds(panel.tileSize/2, panel.tileSize* 8, panel.tileSize * 2, panel.tileSize/2);     // BOUTTON ALPHABET
            al.setFocusable(false);
            al.setFont(btn2);
            al.setMargin(null);
            al.setBackground(new Color(179, 215, 232));

            alCh = new JButton("Alphabet + Chiffres");
            alCh.setBounds(panel.tileSize*3, panel.tileSize* 8, panel.tileSize * 2, panel.tileSize/2);     // BOUTTON ALPHABET
            alCh.setFocusable(false);
            alCh.setFont(btn2);
            alCh.setMargin(null);
            alCh.setBackground(new Color(179, 215, 232));

            alSym = new JButton("Alphabet + Symbols");
            alSym.setBounds(panel.tileSize/2, panel.tileSize* 9, panel.tileSize * 2, panel.tileSize/2);     // BOUTTON ALPHABET
            alSym.setFocusable(false);
            alSym.setFont(btn2);
            alSym.setMargin(null);
            alSym.setBackground(new Color(179, 215, 232));

           
            alChSym = new JButton("Tous");
            alChSym.setBounds(panel.tileSize * 3, panel.tileSize* 9, panel.tileSize * 2, panel.tileSize/2);     // BOUTTON ALPHABET
            alChSym.setFocusable(false);
            alChSym.setFont(btn2);
            alChSym.setMargin(null);
            alChSym.setBackground(new Color(179, 215, 232));










            answer = new JLabel();
            answer.setBounds(panel.tileSize * 3, panel.tileSize*5, panel.tileSize*4, 60 );
            answer.setHorizontalAlignment(JLabel.CENTER);
            answer.setBackground(Color.WHITE);
            answer.setOpaque(true);                     // LABEL REPONSE
            answer.setLayout(null);
            answer.setFont(btn);













            
        frame.add(copier);
        frame.add(enter);
        frame.add(num);
        frame.add(al);
        frame.add(alCh);
        frame.add(alSym);
        frame.add(alChSym);
        frame.add(gen);
        frame.add(label);
        frame.add(answer);
        frame.add(panel);
        

        gen.addActionListener(this); al.addActionListener(this); alCh.addActionListener(this); alSym.addActionListener(this); alChSym.addActionListener(this);
        enter.addActionListener(this);  copier.addActionListener(this);
         
            frame.pack();

        frame.setTitle("Générateur de mot de passe");        
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
        
        
            

        public static void main(String[] args) throws Exception {
            new App();
            
    }




        @Override
        public void actionPerformed(ActionEvent e) {
            String password = "";
            

            if(e.getSource() == copier) {

              
             mdp = answer.getText();

             if(mdp.isEmpty()) {

                  System.out.println("no");

              } else if(!mdp.isEmpty()) {
                
                StringSelection selection = new StringSelection(mdp);

             
              Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
              clipboard.setContents(selection, selection);

           
              }
             

            }




            if(e.getSource() == enter) {                                    // ENVOIE LE NOMBRE DE CARACTERE
            
                    String texte = num.getText(); 
                number = Integer.parseInt(texte);
              System.out.println(number);

              
       
            
          }

          if(e.getSource() == gen && alphabetOn) {
            for(int i = 0; i < number; i++) {
                int index = random.nextInt(26);

                String lettre = alphabet[index];
                if(random.nextBoolean()) {
                  lettre = lettre.toUpperCase();
                }
                password += lettre; 

                answer.setText(password);
            }
          }

          if(e.getSource() == gen && alphabetChiffreOn) {
            for(int i = 0; i < number; i++) {
                int index = random.nextInt(36);
               
               String lettre = alphabetChiffre[index];
                if(random.nextBoolean()) {
                  lettre = lettre.toUpperCase();
                }
                password += lettre; 

                answer.setText(password);
            }
          }

          if(e.getSource() == gen && alphabetSymbolOn) {
            for(int i = 0; i < number; i++) {
                int index = random.nextInt(38);
               
                String lettre = alphabetSymbol[index];
                if(random.nextBoolean()) {
                  lettre = lettre.toUpperCase();
                }
                password += lettre; 

                answer.setText(password);
            }
          }

          if(e.getSource() == gen && alphabetChiffreSymbolOn) {
            for(int i = 0; i < number; i++) {
                int index = random.nextInt(48);
               
              String lettre = alphabetChiffreSymbol[index];
                if(random.nextBoolean()) {
                  lettre = lettre.toUpperCase();
                }
                password += lettre; 

                answer.setText(password);
            }

            if(e.getSource() == gen) {
              
            }
        }

        
            















   
          if(e.getSource() == al) {
            al.setEnabled(false);
            alCh.setEnabled(true);
            alSym.setEnabled(true);
            alChSym.setEnabled(true);

            alphabetOn = true;
            alphabetChiffreOn = false;                      // SEULEMENT L'ALPHABET
            alphabetChiffreSymbolOn = false;
            alphabetSymbolOn = false;
          }

          if(e.getSource() == alCh) {
            al.setEnabled(true);
            alCh.setEnabled(false);
            alSym.setEnabled(true);
            alChSym.setEnabled(true);

            alphabetOn = false;
            alphabetChiffreOn = true;                      // AlPHABET + CHIFFRES
            alphabetChiffreSymbolOn = false;
            alphabetSymbolOn = false;
          }

          if(e.getSource() == alSym) {
            al.setEnabled(true);
            alCh.setEnabled(true);
            alSym.setEnabled(false);
            alChSym.setEnabled(true);

            alphabetOn = false;
            alphabetChiffreOn = false;                      // ALPHABET + SYMBOLS
            alphabetChiffreSymbolOn = false;
            alphabetSymbolOn = true;
          }

          if(e.getSource() == alChSym) {
            al.setEnabled(true);
            alCh.setEnabled(true);
            alSym.setEnabled(true);
            alChSym.setEnabled(false);

            alphabetOn = false;
            alphabetChiffreOn = false;                      // TOUS
            alphabetChiffreSymbolOn = true;
            alphabetSymbolOn = false;
          }










        
    
}
}