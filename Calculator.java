import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.*;
import javax.swing.BorderFactory;



class Calculator {
    static String equation ="0";


static void calculate(){


String[] data = equation.split("[\\+\\-X÷]");

int num1,num2,result=0;
num1 = Integer.parseInt(data[0]);
num2 = Integer.parseInt(data[1]);

//String operator="";
for(int i = 0; i<equation.length();i++){
char ch;
ch = equation.charAt(i);

if(ch== '+' || ch=='-' || ch=='X' || ch== '÷'){

    switch(ch){
        case '+': result = num1+num2;break;
        case '-': result = num1-num2;break;
        case 'X': result = num1*num2;break;
        case '÷': result = num1/num2;break;
        default : break;
    }

}

}
equation = String.valueOf(result);


}


    public static void main(String args[]){
        //frame setup 
        JFrame jf = new JFrame();
        jf.setSize(380,450);
        FlowLayout layout = new FlowLayout(FlowLayout.CENTER,5,10) {
            
        };
        jf.setLayout(layout);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.setLocationRelativeTo(null);
        jf.getContentPane().setBackground(Color.decode("#141B21"));
        jf.setResizable(false);
        //diplay screen setup
        
        JLabel screen = new JLabel(equation);
        
        Dimension d = new Dimension(340,100);
        screen.setPreferredSize(d);
        
        screen.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));

        Font s = new Font("Arial",Font.BOLD,50);
        screen.setFont(s);

        screen.setHorizontalAlignment(JLabel.RIGHT);

        screen.setOpaque(true);
        screen.setBackground(Color.decode("#30E5FD") );
        screen.setForeground(Color.white);
        //screen.setBorder();
        jf.add(screen);


        //button setup 
        Dimension button = new Dimension(80,60);
        JButton b7 = new JButton("7");
        b7.setPreferredSize(new Dimension(button));
        b7.setFont(new Font("Arial",Font.BOLD,40));
        b7.setBackground(Color.decode("#27313B"));
        b7.setForeground(Color.decode("#30E5FD"));
        jf.add(b7);

        JButton b8 = new JButton("8");
        b8.setPreferredSize(new Dimension(button));
        b8.setFont(new Font("Arial",Font.BOLD,40));
        b8.setBackground(Color.decode("#27313B")); 
        b8.setForeground(Color.decode("#30E5FD"));
        jf.add(b8);

        JButton b9 = new JButton("9");
        b9.setPreferredSize(new Dimension(button));
        b9.setFont(new Font("Arial",Font.BOLD,40));
        b9.setBackground(Color.decode("#27313B")); 
        b9.setForeground(Color.decode("#30E5FD"));
        jf.add(b9);

        JButton badd = new JButton("+");
        badd.setPreferredSize(new Dimension(button));
        badd.setFont(new Font("Arial",Font.BOLD,40));
        badd.setBackground(Color.decode("#30E5FD")); 
        badd.setForeground(Color.decode("#27313B"));
        jf.add(badd);

        JButton b4 = new JButton("4");
        b4.setPreferredSize(new Dimension(button));
        b4.setFont(new Font("Arial",Font.BOLD,40));
        b4.setBackground(Color.decode("#27313B")); 
        b4.setForeground(Color.decode("#30E5FD"));
        jf.add(b4);

        JButton b5 = new JButton("5");
        b5.setPreferredSize(new Dimension(button));
        b5.setFont(new Font("Arial",Font.BOLD,40));
        b5.setBackground(Color.decode("#27313B")); 
        b5.setForeground(Color.decode("#30E5FD"));
        jf.add(b5);

        JButton b6 = new JButton("6");
        b6.setPreferredSize(new Dimension(button));
        b6.setFont(new Font("Arial",Font.BOLD,40));
        b6.setBackground(Color.decode("#27313B")); 
        b6.setForeground(Color.decode("#30E5FD"));
        jf.add(b6);

        JButton bsub = new JButton("-");
        bsub.setPreferredSize(new Dimension(button));
        bsub.setFont(new Font("Arial",Font.BOLD,40));
        bsub.setBackground(Color.decode("#30E5FD")); 
        bsub.setForeground(Color.decode("#27313B"));
        jf.add(bsub);

        JButton b1 = new JButton("1");
        b1.setPreferredSize(new Dimension(button));
        b1.setFont(new Font("Arial",Font.BOLD,40));
        b1.setBackground(Color.decode("#27313B")); 
        b1.setForeground(Color.decode("#30E5FD"));
        jf.add(b1);

        JButton b2 = new JButton("2");
        b2.setPreferredSize(new Dimension(button));
        b2.setFont(new Font("Arial",Font.BOLD,40));
        b2.setBackground(Color.decode("#27313B")); 
        b2.setForeground(Color.decode("#30E5FD"));
        jf.add(b2);

        JButton b3 = new JButton("3");
        b3.setPreferredSize(new Dimension(button));
        b3.setFont(new Font("Arial",Font.BOLD,40));
        b3.setBackground(Color.decode("#27313B")); 
        b3.setForeground(Color.decode("#30E5FD"));
        jf.add(b3);

        JButton bmul = new JButton("x");
        bmul.setPreferredSize(new Dimension(button));
        bmul.setFont(new Font("Arial",Font.BOLD,40));
        bmul.setBackground(Color.decode("#30E5FD")); 
        bmul.setForeground(Color.decode("#27313B"));
        jf.add(bmul);

        JButton bc = new JButton("c");
        bc.setPreferredSize(new Dimension(button));
        bc.setFont(new Font("Arial",Font.BOLD,40));
        bc.setBackground(Color.decode("#FFCA28")); 
        bc.setForeground(Color.decode("#27313B"));
        jf.add(bc);

        JButton b0 = new JButton("0");
        b0.setPreferredSize(new Dimension(button));
        b0.setFont(new Font("Arial",Font.BOLD,40));
        b0.setBackground(Color.decode("#27313B")); 
        b0.setForeground(Color.decode("#30E5FD"));
        jf.add(b0);

        JButton beq = new JButton("=");
        beq.setPreferredSize(new Dimension(button));
        beq.setFont(new Font("Arial",Font.BOLD,40));
        beq.setBackground(Color.decode("#FFCA28")); 
        beq.setForeground(Color.decode("#27313B"));
        jf.add(beq);

        JButton bdiv = new JButton("÷");
        bdiv.setPreferredSize(new Dimension(button));
        bdiv.setFont(new Font("Arial",Font.BOLD,40));
        bdiv.setBackground(Color.decode("#30E5FD")); 
        bdiv.setForeground(Color.decode("#27313B"));
        jf.add(bdiv);





        //button working 

        b7.addActionListener(e -> {
            if(equation.equals("0")){
        equation = "7";
            } 
            else {
        equation += "7";
             }

            screen.setText(equation);
        });


        b8.addActionListener(e -> {
            
            if(equation.equals("0")){
        equation = "8";
            } 
            else {
        equation += "8";
             }

            screen.setText(equation);

        });


        b9.addActionListener(e -> {
            if(equation.equals("0")){
        equation = "9";
            } 
            else {
        equation += "9";
             }

            screen.setText(equation);
        });


        b4.addActionListener(e -> {
            if(equation.equals("0")){
        equation = "4";
            } 
            else {
        equation += "4";
             }

            screen.setText(equation);
        });


        b5.addActionListener(e -> {
            if(equation.equals("0")){
        equation = "5";
            } 
            else {
        equation += "5";
             }

            screen.setText(equation);
        });


        b6.addActionListener(e -> {
            if(equation.equals("0")){
        equation = "6";
            } 
            else {
        equation += "6";
             }

            screen.setText(equation);
        });



        b1.addActionListener(e -> {
            if(equation.equals("0")){
        equation = "1";
            } 
            else {
        equation += "1";
             }

            screen.setText(equation);
        });


        b2.addActionListener(e -> {
            if(equation.equals("0")){
        equation = "2";
            } 
            else {
        equation += "2";
             }

            screen.setText(equation);
        });


        b3.addActionListener(e -> {
            if(equation.equals("0")){
        equation = "3";
            } 
            else {
        equation += "3";
             }

            screen.setText(equation);
        });

        b0.addActionListener(e -> {
            if(equation.equals("0")){
        equation = "0";
            } 
            else {
        equation += "0";
             }

            screen.setText(equation);
        });

        badd.addActionListener(e -> {
            if(!equation.equals("0")){
        equation += "+";
            } 
            

            screen.setText(equation);
        });

        bsub.addActionListener(e -> {
            if(!equation.equals("0")){
        equation += "-";
            } 

            screen.setText(equation);
        });

        bmul.addActionListener(e -> {
            if(!equation.equals("0")){
        equation += "X";
            } 
            

            screen.setText(equation);
        });

        bdiv.addActionListener(e -> {
            if(!equation.equals("0")){
        equation += "÷";
            } 
            

            screen.setText(equation);
        });

        bc.addActionListener(e -> {
            equation = "0";
            screen.setText(equation);
        });


        beq.addActionListener(e -> {
            calculate();
            screen.setText(equation);
        });



        for(Component c : jf.getContentPane().getComponents()){
    if(c instanceof JButton){
        ((JButton)c).setFocusPainted(false);
    }
}


        jf.setVisible(true);
    }
}
