import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class EjercicioBasico1{
    public JButton btnCambiar;
    public JLabel txtApagado;
    public JPanel jpanel;


    public EjercicioBasico1(){
        txtApagado.setBackground(Color.gray);
        txtApagado.setOpaque(true);

        btnCambiar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if(txtApagado.getText().equals("APAGADO")){
                    cambiarTexto("ENCENDIDO" ,Color.YELLOW);
                }else if(txtApagado.getText().equals("ENCENDIDO")) {
                    cambiarTexto("APAGADO", Color.GRAY);
                }

            }
        });

    }


    public static void crearVentana (){
        JFrame frame = new JFrame("Cambiar texto");
        EjercicioBasico1 app = new EjercicioBasico1();
        frame.setContentPane(app.jpanel);
        frame.setLayout(new FlowLayout());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setSize(350,350);



        frame.setVisible(true);


    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                crearVentana();
            }
        });


    }

    public  void cambiarTexto(String texto, Color c){
        txtApagado.setText(texto.toUpperCase());
        txtApagado.setBackground(c);
        txtApagado.setOpaque(true);

    }


}
