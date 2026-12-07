# Demo Meteo Trentino

A Java desktop application for exploring observations from weather stations
across Trentino, Italy. The Italian-language interface lets you select a
station and view its recent temperature, rainfall, wind, and solar-radiation
readings.

![Original interface displaying live temperature readings](docs/screenshot.png)

Originally developed as a school project in NetBeans, it combines **Swing**
for the interface, **HTTP** requests to the Meteotrentino data service, and
**JAXB** to convert XML responses into Java objects.

## What the application does

1. Select **Dati ultime 48 ore** to load the station list.
2. Choose a station by its name and identifying code.
3. Use **Temperature**, **Precipitazioni**, **Venti**, or
   **Radiazioni solari** to request and display timestamped observations.

The application requests live data, so an internet connection and an
available Meteotrentino service are required. The XML files under `samples/`
are historical examples, not current forecasts or an automatic offline mode.

## Requirements and launch

- JDK **17**
- Apache Maven **3.9 or newer**
- Internet access for the first dependency download and live weather requests

From the project directory:

```sh
mvn clean package
mvn exec:java
```

The Maven build downloads the required libraries and regenerates the XML
model classes directly from the included schemas. It does not depend on
the original computer's absolute library paths or old generated files.
An external JAXB binding gives the nested humidity-reading class a distinct
Java name, resolving a naming collision without changing the service's XML
format or the application source.

The main class is `demometeotrentino.DemoMeteoTrentino`. The resulting JAR
is not a standalone executable bundle; use the Maven launch command above.

## Project structure

| Location | Purpose |
| --- | --- |
| `src/demometeotrentino/` | Original interface, HTTP requests, and XML parsing |
| `xml-resources/jaxb/` | Station and observation schemas used to generate Java classes |
| `samples/` | Historical station list and observations for station `T0431` |
| `pom.xml` | Portable Maven build and launch configuration |
| `nbproject/`, `build.xml` | Original NetBeans/Ant project configuration |
| `target/` | Generated Maven output; excluded from Git |

NetBeans form files are retained alongside their Java classes. The original
Ant configuration is preserved for reference, but still contains old
machine-specific library paths; Maven is the supported build path for this
cleaned-up copy.

## Project status and limitations

This repository preserves the original application rather than replacing it.
The cleanup adds a portable build and organizes historical data.

- **Charts are unfinished:** the `Grafico` checkbox and chart helper exist,
  but the chart-generation call is commented out.
- Requests run on the interface thread, so a slow service can temporarily
  freeze the window.
- Connection and parsing errors are primarily logged rather than presented
  in a friendly error dialog.
- Available measurements depend on the selected station and the service.
- There is no automated application test suite.

### Verification

On December 7, 2026, the Maven clean build completed successfully on JDK 17.
A UI smoke check loaded the live station list, selected Capriana (`T0431`),
and exercised all four measurement buttons. Temperature and rainfall readings
were displayed; wind and solar radiation reported no available data for that
station. The screenshot above was captured from that run.

## Data source

The original application uses these Meteotrentino service endpoints:

- `http://dati.meteotrentino.it/service.asmx/listaStazioni`
- `http://dati.meteotrentino.it/service.asmx/ultimiDatiStazione?codice=STATION_CODE`

Weather observations and station metadata come from Meteotrentino. This is
an independent educational client, not an official Meteotrentino application.
