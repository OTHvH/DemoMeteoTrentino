# Historical XML samples

- `stazioni.xml`: a saved Meteotrentino station list with names, codes,
  coordinates, elevation, and operating dates.
- `datiT0431.xml`: saved observations for station `T0431`; its top-level
  date is January 2, 2024.

These files are retained for understanding the XML format. The application
fetches data over HTTP and does not read these samples automatically.

The former `listastazioni.xml` was byte-for-byte identical to `stazioni.xml`,
so only one copy is retained. The older station-list variant and an unused
schema draft were moved to a local cleanup backup.
