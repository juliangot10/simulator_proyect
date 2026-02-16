
/**
 * Write a description of class Cover here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Cover {
    private int length;
    private static int width=1;
    private String color;
    private int xPosition;
    private int yPosition;
    private Rectangle representation;
    
    public Cover(int width, String color){
        this.width = width;
        this.length = 5;
        this.color = color;
        this.xPosition = 70;
        this.yPosition = 15;
        
        this.representation = new Rectangle(length, width, color);
        
        
    }
    public void move(int newX, int newY){
        int dx = newX - xPosition;
        int dy = newY - yPosition;
        
        representation.moveHorizontal(dx);
        representation.moveVertical(dy);
        
        this.xPosition = newX;
        this.yPosition = newY;
        
    }
    public void makeVisible(){
        representation.makeVisible();
    }
    public void makeInvisible(){
        representation.makeInvisible();
    }
    public int getX(){
        return xPosition;
    }
    public int getY(){
        return yPosition;
    }
    public int getLength(){
        return length;
    }
    public int getWidth(){
        return  width;
    }
    public void pop(){
    
    }
    public void push(){
        
    }
}
