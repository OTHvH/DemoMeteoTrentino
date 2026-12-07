/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package demometeotrentino;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

/**
 *
 * @author utente
 */
public class ServerQuerys {

    public static InputStream getXMLStationsList() throws IOException {
        URL stationsURL = null;
        try {
            stationsURL = new URL("http://dati.meteotrentino.it/service.asmx/listaStazioni");
        } catch (Exception e) {
            e.printStackTrace();
        }
        BufferedInputStream stationsStream = new BufferedInputStream(stationsURL.openStream());
        return stationsStream;
    }
    
    public static InputStream getXMLStationOfCode(String code) {

        URL stationURL = null;
        try {
            stationURL = new URL("http://dati.meteotrentino.it/service.asmx/ultimiDatiStazione?codice=" + code);
        } catch (Exception e) {
            e.printStackTrace();
        }
        BufferedInputStream stationStream = null;
        try {
            stationStream = new BufferedInputStream(stationURL.openStream());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return stationStream;
    }
}
