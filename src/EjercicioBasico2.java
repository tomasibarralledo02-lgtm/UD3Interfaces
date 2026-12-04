import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.KeyEvent;


///Respuesta de porque no funciona KeyListener: Basicamente porque tanto
/// al pulsar como al levantar hace una funcion lo cual si mantenemos una tecla pulsada no actualiza
/// si hacemos copiar y pegar tampoco porque no pulsamos teclas
/// no sirve para actualizar en tiempo real el edit text
public class EjercicioBasico2
{
    private JTextField etTecla;
    private JLabel txtCambio;
    private JPanel jpanel;

    public EjercicioBasico2()
    {
        etTecla.getDocument().addDocumentListener(new DocumentListener() {
           @Override
            public void insertUpdate(DocumentEvent e) {
               txtCambio.setText(etTecla.getText());

            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                txtCambio.setText(etTecla.getText());


            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                //txtCambio.setText(e.toString().trim());


            }
        });

    }

    public static void crearVentana(){
        JFrame  frame = new JFrame();
        EjercicioBasico2 app = new EjercicioBasico2();
        frame.setContentPane(app.jpanel);
        frame.setLayout(new FlowLayout());
        frame.setSize(500,500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

    }

    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                crearVentana();
            }
        });

    }
}


