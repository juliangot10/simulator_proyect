import java.util.ArrayList;

/**
 * Write a description of class Tower here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Tower {
    private int maxHeight;
    private int width;
    private boolean ok;
    private ArrayList<Cup> cups;
    private ArrayList<Cover>covers;
    private Rectangle marcoTorre;
    
    public Tower(int maxHeight, int width){
        this.maxHeight=maxHeight;
        this.width=width;
        this.cups = new ArrayList<Cup>();
        this.covers = new ArrayList<Cover>();
        this.ok = true;
        
        Cup marcoTorre = new Cup(width,width,"black");
        cups.add(marcoTorre);
        if (width<maxHeight){
            Cup nuevaTorre=new Cup(maxHeight-width,maxHeight-width,"red");
            cups.add(nuevaTorre);
        }
        
    }
    public void pushCup(int length){
        
        int currentHeight = height();
        
        if (currentHeight + length <= maxHeight){
        
            int newY = (marcoTorre.getY() + maxHeight) - currentHeight - 10;
            int newX = marcoTorre.getX();
            
            Cup newCup = new Cup(length, this.width, "red");
            newCup.move(newX, newY);
            newCup.makeVisible();
            
            cups.add(newCup);
            this.ok = true;
        } else{
            System.out.println("no hay espacio.");
            this.ok = false;
        }
    }
    
    public void popCup(){
        
    }
    public void removeCup(){
        
    }
    public void pushLid(int i){
        
    }
    public void popLid(){
        
    }
    public void removeLid(int i){
        
    }
    public void orderTower(){
        
    }
    public void reverseTower(){
        
    }
    public int height(){
        int total = 0;
        for (Cup c : cups) {
            total += c.getLength();
    
        }
        return total;
    }
    public int[] lidedCups(){
        return null;
    }
    public String[][] stackingItems(){
        return null;
    }
    public void makeVisible(){
        marcoTorre.makeVisible();
        this.ok = true;
        
    }
    public void makeInvisible(){
        
    }
    public void exit(){
        
    }
    public boolean ok(){
        return true;
    }
}
