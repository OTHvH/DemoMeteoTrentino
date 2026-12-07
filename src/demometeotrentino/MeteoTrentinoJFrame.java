/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package demometeotrentino;

// Importazioni
import it.meteotrentino.ArrayOfAnagrafica;
import it.meteotrentino.ArrayOfAnagrafica.Anagrafica;
import it.meteotrentino.DatiOggi;
import it.meteotrentino.DatiOggi.Precipitazioni;
import it.meteotrentino.DatiOggi.Precipitazioni.Precipitazione;
import it.meteotrentino.DatiOggi.Radiazione;
import it.meteotrentino.DatiOggi.Radiazione.Radiazioneglobale;
import it.meteotrentino.DatiOggi.Temperature.TemperaturaAria;
import it.meteotrentino.DatiOggi.Temperature;
import it.meteotrentino.DatiOggi.Venti;
import it.meteotrentino.DatiOggi.Venti.VentoAlSuolo;
import javax.swing.*;
import java.io.*;
import java.net.*;
import java.time.*;
import java.util.*;
import java.util.logging.*;
import org.jfree.chart.*;
import org.jfree.chart.plot.XYPlot;
import org.jfree.chart.renderer.xy.XYLineAndShapeRenderer;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * Classe MeteoTrentinoJFrame
 * Descrizione della classe...
 * Autore: Arturo
 */
public class MeteoTrentinoJFrame extends javax.swing.JFrame {

    // Dichiarazione delle variabili di istanza
    private ArrayOfAnagrafica v;
    private DatiOggi dati;
    private String CodiceStazioneSelezionata = null;
    private boolean graficoAttivato = false;

    // Metodo per caricare i dati
    private void caricaDati() throws IOException {
        InputStream dati = ServerQuerys.getXMLStationsList();
        JaxbUnmarshal unmarshall = new JaxbUnmarshal(dati, ArrayOfAnagrafica.class);
        try {
            v = (ArrayOfAnagrafica) unmarshall.getUnmarshalledObject();
        } catch (FileNotFoundException ex) {
            Logger.getLogger(MeteoTrentinoJFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    // Costruttore della classe
    public MeteoTrentinoJFrame() throws IOException {
        initComponents();
        inizializzaComponentiGrafici();
    }

    // Metodo per inizializzare i componenti grafici
    private void inizializzaComponentiGrafici() {
        jButton1.setVisible(false);
        jButton2.setVisible(false);
        jButton3.setVisible(false);
        jButton4.setVisible(false);
        jCheckBox1.setVisible(false);

        jComboBox2.addItem("Seleziona");
        jComboBox2.addItem("Dati ultime 48 ore");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jComboBox1 = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jCheckBox1 = new javax.swing.JCheckBox();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jComboBox2 = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jComboBox1.setBackground(new java.awt.Color(0, 0, 51));
        jComboBox1.setForeground(new java.awt.Color(255, 255, 255));
        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox1ActionPerformed(evt);
            }
        });

        jTextArea1.setColumns(20);
        jTextArea1.setForeground(new java.awt.Color(102, 102, 255));
        jTextArea1.setRows(5);
        jTextArea1.setCaretColor(new java.awt.Color(255, 255, 255));
        jTextArea1.setDisabledTextColor(new java.awt.Color(0, 255, 255));
        jScrollPane1.setViewportView(jTextArea1);

        jButton1.setBackground(new java.awt.Color(153, 0, 0));
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Temperature");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setBackground(new java.awt.Color(0, 0, 153));
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Precipitazioni");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jCheckBox1.setBackground(new java.awt.Color(0, 0, 0));
        jCheckBox1.setForeground(new java.awt.Color(255, 255, 255));
        jCheckBox1.setText("Grafico");
        jCheckBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBox1ActionPerformed(evt);
            }
        });

        jButton3.setBackground(new java.awt.Color(0, 153, 51));
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setText("Venti");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton4.setBackground(new java.awt.Color(102, 0, 102));
        jButton4.setForeground(new java.awt.Color(255, 255, 255));
        jButton4.setText("Radiazioni solari");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jComboBox2.setBackground(new java.awt.Color(204, 204, 204));
        jComboBox2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 819, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 331, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(38, 38, 38)
                        .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(98, 98, 98)
                        .addComponent(jCheckBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(35, 35, 35)
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(68, 68, 68)
                        .addComponent(jButton2)
                        .addGap(65, 65, 65)
                        .addComponent(jButton4)))
                .addContainerGap(22, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1)
                    .addComponent(jButton2)
                    .addComponent(jButton4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jCheckBox1)
                    .addComponent(jButton3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(18, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
        if (jComboBox2.getSelectedItem().toString().equals("Dati ultime 48 ore")) {
            CodiceStazioneSelezionata = jComboBox1.getSelectedItem().toString().split(";")[1];
            jTextArea1.setText("");
            jCheckBox1.setEnabled(true);
        }
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        try {
            jCheckBox1.setEnabled(true);
            stampaDati("Temperatura");
        } catch (IOException ex) {
            Logger.getLogger(MeteoTrentinoJFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        try {
            jCheckBox1.setEnabled(true);
            stampaDati("Precipitazioni");
        } catch (IOException ex) {
            Logger.getLogger(MeteoTrentinoJFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jCheckBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBox1ActionPerformed
        graficoAttivato = !graficoAttivato;
    }//GEN-LAST:event_jCheckBox1ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        try {
            jCheckBox1.setEnabled(true);
            stampaDati("Venti");
        } catch (IOException ex) {
            Logger.getLogger(MeteoTrentinoJFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        try {
            jCheckBox1.setEnabled(true);
            stampaDati("Radiazioni");
        } catch (IOException ex) {
            Logger.getLogger(MeteoTrentinoJFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jComboBox2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox2ActionPerformed
        try {

            if (!jComboBox2.getSelectedItem().equals("Seleziona")) {
                jComboBox2.removeItem("Seleziona");
                tipoSelezionato(jComboBox2.getSelectedItem().toString());
            }
        } catch (IOException ex) {
            Logger.getLogger(MeteoTrentinoJFrame.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_jComboBox2ActionPerformed

    // Metodo per stampare i dati
private void stampaDati(String tipo) throws IOException {
    jTextArea1.setText("");
    InputStream datiInput = ServerQuerys.getXMLStationOfCode(CodiceStazioneSelezionata);
    JaxbUnmarshal unmarshall = new JaxbUnmarshal(datiInput, DatiOggi.class);
    dati = (DatiOggi) unmarshall.getUnmarshalledObject();

    switch (tipo) {
        case "Temperatura":
            for (Temperature temperatura : dati.getTemperature()) {
                for (TemperaturaAria temperaturaAria : temperatura.getTemperaturaAria()) {
                    jTextArea1.append(String.format("Data: %s, Temperatura: %.2f°C\n",
                            temperaturaAria.getData(), temperaturaAria.getTemperatura()));
                }
            }
            break;
        case "Precipitazioni":
            for (Precipitazioni precipitazioni : dati.getPrecipitazioni()) {
                for (Precipitazione precipitazione : precipitazioni.getPrecipitazione()) {
                    jTextArea1.append(String.format("Data: %s, Precipitazione: %.2f\n",
                            precipitazione.getData(), precipitazione.getPioggia()));
                }
            }
            break;
        case "Venti":
            for (Venti vento : dati.getVenti()) {
                for (VentoAlSuolo ventoAlSuolo : vento.getVentoAlSuolo()) {
                    jTextArea1.append(String.format("Data: %s, Vento: %.2f m/s\n",
                            ventoAlSuolo.getData(), ventoAlSuolo.getV()));
                }
            }
            break;
        case "Radiazioni":
            for (Radiazione radiazione : dati.getRadiazione()) {
                for (Radiazioneglobale radiazioneglobale : radiazione.getRadiazioneglobale()) {
                    jTextArea1.append(String.format("Data: %s, Radiazione globale: %.2f\n",
                            radiazioneglobale.getData(), radiazioneglobale.getRsg()));
                }
            }
            break;
    }
    
    if (jTextArea1.getText().isEmpty()) {
        jTextArea1.append("Dati non disponibili!");
        jCheckBox1.setEnabled(false);
        jCheckBox1.setSelected(false);
        graficoAttivato = false;
    }
    
    if (graficoAttivato) {
        //createDataset(dati, tipo);
    }
}



    private static void displayChart(XYSeriesCollection dataset, String titolo, String asseY, String tipo) {
    JFreeChart chart = ChartFactory.createTimeSeriesChart(
            titolo,
            "Data",
            asseY,
            dataset,
            true,
            true,
            false
    );

    XYPlot plot = chart.getXYPlot();
    XYLineAndShapeRenderer renderer = new XYLineAndShapeRenderer();
    plot.setRenderer(renderer);

    ChartPanel chartPanel = new ChartPanel(chart);
    chartPanel.setPreferredSize(new java.awt.Dimension(800, 600));
    JFrame frame = new JFrame("Grafico " + tipo);

    // Modifica del defaultCloseOperation per nascondere la finestra invece di chiuderla
    frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);

    frame.setContentPane(chartPanel);
    frame.pack();
    frame.setVisible(true);
}

private void tipoSelezionato(String tipo) throws IOException {
    jComboBox1.removeAllItems();
    jTextArea1.setText("");
    switch (tipo) {
        case "Dati ultime 48 ore":
            initVisibleComponents(true);
            setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Aggiunto questo
            caricaDati();
            populateComboBoxWithAnagrafica(v);
            break;
    }
}

private void initVisibleComponents(boolean visible) {
    jButton1.setVisible(visible);
    jButton2.setVisible(visible);
    jButton3.setVisible(visible);
    jButton4.setVisible(visible);
    jCheckBox1.setVisible(visible);
}

private void populateComboBoxWithAnagrafica(ArrayOfAnagrafica anagrafica) {
    for (Anagrafica a : anagrafica.getAnagrafica()) {
        jComboBox1.addItem(a.getNome() + ";" + a.getCodice());
    }
}



    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JCheckBox jCheckBox1;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea jTextArea1;
    // End of variables declaration//GEN-END:variables
}
