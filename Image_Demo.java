import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Image_Demo extends Frame
{
    	static Image img;
    	Image_Demo() 
                 {
      
       
        img = Toolkit.getDefaultToolkit().getImage("C:\\Users\\asus\\OneDrive\\Pictures\\1115160.png");
        MediaTracker track = new MediaTracker(this);
        this.addWindowListener(new WindowAdapter() 
       {
            public void windowClosing(WindowEvent e) 
           {
                System.exit(0);
            }
        });
      
        //Use a unique id for the image object
        track.addImage(img,0);
      
        try {
            track.waitForID(0);
        }
        catch(InterruptedException ae){ 
        }
        //The JVM waits until the image is completely loaded

    }
  
    public void paint(Graphics g){
        g.drawImage(img,150,200,200,200,null);
    }
  
    public  static void main(String args[]){
      
        Image_Demo g = new Image_Demo();
      
        g.setTitle("Image Showing");
        g.setSize(500,500);
      
        //Setting the IconImage in the Frame
        g.setIconImage(img);
        g.setVisible(true);
      
    }
  
}