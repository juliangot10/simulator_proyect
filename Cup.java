import java.util.ArrayList;
/**
 * Write a description of class Cup here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Cup {
    private String color;
    private int length;
    private int width;
    private int xPosition;
    private int yPosition;
    private boolean lided;
    private Cover cover;
    private ArrayList<Rectangle> rectangles;
    
    public Cup(int length, int width, String color){
        this.length = length;
        this.width = width;
        this.color = color;
        this.rectangles = new ArrayList<Rectangle>();
        int y=1000-length;
        int x=500-(width/2);
        Rectangle base = new Rectangle(10, width, color,x,y);
        Rectangle right= new Rectangle((this.length)-10,10,color,x,y);
        Rectangle left= new Rectangle(this.length-10,10,color,x,y);
        base.moveVertical(length-10);
        right.moveHorizontal(length-10);
        rectangles.add(base);
        rectangles.add(right);
        rectangles.add(left);
        makeVisible();
        
        
        
        

    }
    
    public void makeVisible(){
        for(Rectangle r: rectangles){
            r.makeVisible();
        }
    }
    
    public void makeInvisible(){
        
    }
    
    public void move(int newX, int newY){
        int dy = newY - yPosition;
        for(Rectangle r: rectangles){
            r.moveVertical(dy);
        }
        this.yPosition = newY;
        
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
        return 0;
    }
    
    public int getSize(){
        return 0;
    }
    
    public boolean getLided(){
        return true;
    }
    
    public void pop(){
        
    }
    
    public void popLid(){
        
    }
    
    public void push(){
    }
    
    public void pushLid(){
        
    }
    
}
