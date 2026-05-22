package test;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.SVGPath;

public class RealBeaker extends Group {
    private Rectangle liquid;
    private double beakerWidth;
    private double beakerHeight;

    public RealBeaker(double width, double height) {
        this.beakerWidth = width;
        this.beakerHeight = height;

        // 1. The Liquid (Positioned slightly inside the glass)
        // We initialize with 0 height; width is slightly smaller than the beaker
        liquid = new Rectangle(width - 4, 0);
        liquid.setX(2); 
        liquid.setY(height); 

        // 2. The Glass Body (Rectangular Shape)
        SVGPath glassShape = new SVGPath();
        // Draws a rectangle: Move to top-left, line to bottom-left, bottom-right, top-right, close.
        glassShape.setContent("M 0,0 " +
                             "L 0," + height + 
                             " L " + width + "," + height + 
                             " L " + width + ",0 " + 
                             "Z");

        // Realistic Glass Gradient (highlights on the edges)
        Stop[] stops = new Stop[] { 
            new Stop(0, Color.web("#ffffff", 0.3)),
            new Stop(0.5, Color.web("#ffffff", 0.1)), 
            new Stop(1, Color.web("#ffffff", 0.4)) 
        };
        LinearGradient glassFill = new LinearGradient(0, 0, 1, 0, true, CycleMethod.NO_CYCLE, stops);
        
        glassShape.setFill(glassFill);
        glassShape.setStroke(Color.web("#ececec", 0.8));
        glassShape.setStrokeWidth(2);

        // 3. Adding Measurement Lines (The "Tick Marks")
        Group ticks = new Group();
        for(int i = 1; i < 5; i++) {
            // Lines are 30% of the width, positioned on the right
            Rectangle line = new Rectangle(width * 0.3, 1, Color.web("#ffffff", 0.6));
            line.setY(height - (i * (height / 5)));
            line.setX(width * 0.65); 
            ticks.getChildren().add(line);
        }

        // Add to Group (Liquid is added first so it sits "behind" the ticks and glass)
        this.getChildren().addAll(liquid, ticks, glassShape);
    }

    /**
     * Updates the liquid color and fill level.
     *  color The Color of the liquid.
     * fillLevel A value from 0.0 (empty) to 1.0 (full).
     */
    public void setLiquidColor(Color color, double fillLevel) {
        // Clamp fillLevel between 0 and 1 to prevent drawing outside the beaker
        double level = Math.max(0, Math.min(1, fillLevel));
        double targetHeight = level * (beakerHeight - 2); // -2 to account for stroke thickness

        liquid.setFill(color);
        liquid.setHeight(targetHeight);
        
        // In JavaFX, Y increases downwards. 
        // To "fill up," the Y coordinate must move closer to 0 as height increases.
        liquid.setY(beakerHeight - targetHeight);
    }
    
}