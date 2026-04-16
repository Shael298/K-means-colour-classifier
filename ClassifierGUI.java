import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;
import javafx.event.*;
import javafx.scene.canvas.*;
import javafx.scene.paint.Color;


/**
 * This class sets up all the GUI components and handles GUI events, e.g., button clicks.
 *
 * @author Shael Kumar
 * @version 2025.10.28.10.56
 */
public class ClassifierGUI implements EventHandler<ActionEvent> {
    
    private Label lbK = new Label("K Means: ");
    private Label lbColour = new Label("Colour: ");
    private Label lbRValue = new Label("Red: ");
    private Label lbBValue = new Label("Blue: ");
    private Label lbGValue = new Label("Green: ");

    private TextField tfK;
    private TextField tfRValue;
    private TextField tfGValue;
    private TextField tfBValue;    
    private TextField tfColour;  
    
    private Canvas canvas1, canvas2;    
    private GraphicsContext gc1, gc2;
    
    private ColourPalette testSet;
    private KMeansClassifier kmc;
    
    
    /**
     * Constructor for objects of class ClassifierGUI
     */
    public ClassifierGUI() {
        
        tfK = new TextField("2");
        tfK.setMaxWidth(40);
        
        tfRValue = new TextField("255");
        tfRValue.setEditable(false);
        tfRValue.setMaxWidth(50);
        
        tfGValue = new TextField("255");
        tfGValue.setEditable(false);
        tfGValue.setMaxWidth(50);
        
        tfBValue = new TextField("255");
        tfBValue.setEditable(false);
        tfBValue.setMaxWidth(50);
        
        tfColour = new TextField("Default");
        tfColour.setEditable(false);
        tfColour.setMaxWidth(100);
        
        canvas1 = new Canvas(235,190);
        canvas2 = new Canvas(235,190);
        gc1 = canvas1.getGraphicsContext2D();
        gc2 = canvas2.getGraphicsContext2D();
        
        ColourFileReader cfr = new ColourFileReader();
        testSet = cfr.loadColours("test-set.csv");
        
        setCanvasIn(testSet.getFirst());
    
        iniKMeans();
    }

    /**
     * Gives the output colour for the cluster on the right canvas
     */
    
    private void setCanvasOut(Centroid c){
        int x = (int) Math.round(c.getR());
        int y = (int) Math.round(c.getG());
        int z = (int) Math.round(c.getB());
        
        gc2.setFill(Color.rgb(x,y,z));
        gc2.fillRect(0, 0, canvas2.getWidth(), canvas2.getHeight());
    }
    
    
    /**
     * The first colour in the test set is automatically displayed, including its name and RGB values
     */
    
    private void setCanvasIn(Colour c){
        tfColour.setText(c.getLabel());
        tfRValue.setText(Integer.toString(c.getR()));
        tfGValue.setText(Integer.toString(c.getG()));
        tfBValue.setText(Integer.toString(c.getB()));
        int x = (int) Math.round(c.getR());
        int y = (int) Math.round(c.getG());
        int z = (int) Math.round(c.getB());
        
        gc1.setFill(Color.rgb(x,y,z));
        gc1.fillRect(0, 0, canvas1.getWidth(), canvas1.getHeight());
    }
    
    
    /**
     * This method produces the main Pane which holds on GUI elements that you see
     * in the application window
     */
    public BorderPane getMainPane() {
        
        BorderPane borderPane = new BorderPane();
        borderPane.setTop(getTextFields());
        borderPane.setCenter(getCanvas());
        borderPane.setBottom(getControls());
        
        return borderPane;
    }
    

    /**
     * This method produces an HBox with two canvases.  The canvases are the two coloured rectangles.
     */
    private HBox getCanvas() {
        
        HBox hbox = new HBox(10);
        hbox.setPadding(new Insets(10, 10, 10, 10));
        
        hbox.getChildren().addAll(canvas1, canvas2);
        return hbox;
    }
    
    
    /**
     * This method sets up the fields, run button and k text field, shown at the top 
     * of the application
     */
    private VBox getTextFields() {

        Button runKMeans = new Button("Run");
        runKMeans.setOnAction(this);
        
        HBox hbox1 = new HBox(10);
        hbox1.setPadding(new Insets(10, 10, 0, 20));
        hbox1.getChildren().addAll(lbK, tfK, runKMeans);
        
        HBox hbox2 = new HBox(10);
        hbox2.setPadding(new Insets(10, 20, 10, 20));
        hbox2.getChildren().addAll(lbColour, tfColour, lbRValue, tfRValue, lbGValue, tfGValue, lbBValue, tfBValue);
        
        VBox vbox = new VBox(5);
        vbox.getChildren().addAll(hbox1, hbox2);
        
        return vbox;
        
    }
    

    /**
     * This method produces an HBox with the buttons that appear at the botton of the application.
     */
    private HBox getControls() {

        Button firstButton = new Button("First");
        Button prevButton = new Button("Previous");
        Button nextButton = new Button("Next");
        Button lastButton = new Button("Last");
        
        firstButton.setOnAction(this);
        prevButton.setOnAction(this);
        nextButton.setOnAction(this);
        lastButton.setOnAction(this);        
        
        HBox hbox = new HBox(10);
        hbox.setPadding(new Insets(10, 10, 10, 150));        
        hbox.getChildren().addAll(firstButton, prevButton, nextButton, lastButton);
        
        return hbox;
    }
    

    /**
     * Handles click events, i.e., executed when button is clicked.
     */
    @Override
    public void handle(ActionEvent actionEvent) {
        String text = ((Button)actionEvent.getSource()).getText();
        
        Colour colour;
        
        switch(text) {
            case "First":
                action(testSet.getFirst());
                break;
            case "Previous":
                action(testSet.getPrevious());
                break;
            case "Next":
                action(testSet.getNext());
                break;
            case "Last":
                action(testSet.getLast()); 
                break;
            case "Run":
                kmc.run(Integer.parseInt(tfK.getText()));
                action(testSet.getCurrent());
                break;                
            default:
                System.out.println("Unknown Event");
        }
    }

    
    /**
     * This method loads the test set (of colours) and initialises the K-Means algorithm data set
     * It also fills the second canvas (i.e., colour representation of the centroid) to black
     */
    private void iniKMeans() {
        
        kmc = new KMeansClassifier("dataset-unlabelled.csv");
        
        setCanvasOut(new Centroid(-1, 0, 0, 0));
    }
    
    
    /**
     * This method is called with a navigation button is pressed.  It fills in the 
     * colours of the two canvases.  The canvas on the left is the current colour
     * and the colour on the right is the cluster it belongs to.
     * The colour of the right canvas is determined by the classifier.
     */
    public void action(Colour colour) {     
        setCanvasIn(testSet.getCurrent());
        Centroid cen = kmc.classify(colour);
        if(cen != null){
            setCanvasOut(cen);
        }
    }       
}
