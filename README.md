# Colour Classifier

A JavaFX application that classifies colours using the K-Means clustering algorithm. Given a dataset of RGB colour values, the app groups them into clusters and assigns colour labels based on proximity to cluster centroids.

## Features

- **K-Means Clustering**: Implements the K-Means algorithm to group colours into meaningful clusters
- **Interactive GUI**: JavaFX-based interface for visualising colour classifications
- **CSV Data Import**: Reads colour data from CSV files for flexible input
- **Colour Palette Visualisation**: Displays classified colours with their assigned labels

## How It Works

1. Colour data (RGB values) is loaded from a CSV file using `ColourFileReader`
2. The `KMeansClassifier` runs the K-Means algorithm, iteratively assigning colours to the nearest centroid and recalculating centroid positions
3. Each colour is assigned to a cluster, and the results are displayed in the GUI
4. The `ClassifierGUI` provides controls to run the classifier and view results visually

## Project Structure

| File | Description |
|------|-------------|
| `ColourClassifier.java` | Main application entry point |
| `ClassifierGUI.java` | GUI setup and event handling |
| `KMeansClassifier.java` | K-Means algorithm implementation |
| `Centroid.java` | Represents cluster centres |
| `Colour.java` | RGB colour representation with cluster assignment |
| `ColourPalette.java` | Collection of colours |
| `ColourFileReader.java` | CSV file reader for colour data |

## Running

Run the pre-built JAR:

```bash
java -jar FinalApp.jar
```

Or compile and run from source (requires JavaFX and the OpenCSV library):

```bash
javac --module-path <javafx-path> --add-modules javafx.controls *.java
java --module-path <javafx-path> --add-modules javafx.controls ColourClassifier
```

## Technologies

- Java
- JavaFX
- OpenCSV

## Author

Shael Kumar
