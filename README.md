# java-file-io

Programs that save data to a file and read it back.

## student-records

Text files with PrintWriter and Scanner.

| File | What it does |
|---|---|
| [`WriteStudents.java`](student-records/WriteStudents.java) | Saves names, IDs and GPAs to a text file |
| [`ReadStudents.java`](student-records/ReadStudents.java) | Prints a saved student file |

## temperature-binary

Binary files with data streams.

| File | What it does |
|---|---|
| [`WriteTemperature.java`](temperature-binary/WriteTemperature.java) | Saves city temperatures to a binary file |
| [`ReadTemperature.java`](temperature-binary/ReadTemperature.java) | Reads until the end of the file |

## temperature-objects

Serialized objects.

| File | What it does |
|---|---|
| [`TemperatureRecord.java`](temperature-objects/TemperatureRecord.java) | Serializable city and temperature |
| [`WriteTemperatureObjects.java`](temperature-objects/WriteTemperatureObjects.java) | Saves records as objects |

## How to run

Open a folder in the terminal, then:

```
javac *.java
java ClassName
```
