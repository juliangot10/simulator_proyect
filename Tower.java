import java.util.ArrayList;

/**
 * Create, order and draw Cups and Lids
 */
public class Tower {
    private int maxHeight;
    private int width;
    private boolean ok;
    private ArrayList<Cup> cups;
    private ArrayList<Cover>covers;
    private Rectangle marcoTorre;
    private int actHeightExt;
    private int actHeightInt;
    
    
    public Tower(int maxHeight, int width){
        this.maxHeight=maxHeight;
        this.width=width;
        this.cups = new ArrayList<Cup>();
        this.covers = new ArrayList<Cover>();
        this.ok = true;
        Canvas c= Canvas.getCanvas(maxHeight, width);
        
    }
    /**
     * Create a cup
     */
    public void pushCup(Cup c){
        if (cups.size()<1){
            return;
        }
        if (cups.get(cups.size()-1).getLength()>c.getLength()){
            c.move(cups.get(cups.size()-1).getY()+cups.get(cups.size()-1).getLength());
            
        }
        else{
            c.move(cups.get(cups.size()-1).getY()+10);
        }
        cups.add(c);
    }
    /**
     * Delete a cup
     */
    public void popCup(int idx){
        cups.remove(idx);
        
    }
    public void removeCup(){
        
    }
    /**
     * Create a Lid
     */
    public void pushLid(Cover l){
        if (covers.size()<1){
            return;
        }
        if (cups.get(cups.size()-1).getLength()>l.getLength()){
            l.move(covers.get(covers.size()-1).getY()+covers.get(covers.size()-1).getLength());
            
        }
        else{
            l.move(covers.get(covers.size()-1).getY()+10);
        }
        covers.add(l);
    }
    /**
     * Delete a Lid
     */
    public void popLid(int idx){
        covers.remove(idx);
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
    public ArrayList<Cup> getCups(){
        return cups;
    }
    public boolean ok(){
        return true;
    }
}
