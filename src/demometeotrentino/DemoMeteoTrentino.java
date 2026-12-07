/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package demometeotrentino;
import demometeotrentino.MeteoTrentinoJFrame;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
/**
 *
 * @author Arturo
 */
public class DemoMeteoTrentino {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                MeteoTrentinoJFrame frame = null;
                try {
                    frame = new MeteoTrentinoJFrame();
                } catch (IOException ex) {
                    Logger.getLogger(DemoMeteoTrentino.class.getName()).log(Level.SEVERE, null, ex);
                }
                frame.setVisible(true);
            }
        });
    }
}
