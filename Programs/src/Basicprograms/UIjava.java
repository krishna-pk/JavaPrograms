package Basicprograms;
import java.awt.*;

public class UIjava extends Frame {
	UIjava(){
		Button btn = new Button("click Here"); //
		Label lb = new Label("Sign Up");
		lb.setBounds(200,100,75,50);
		//lb.setAlignment(ALLBITS);
		TextField tf = new TextField("Enter your Name");
		tf.setBounds(300,200,55,25);
		TextArea ta = new TextArea("Enter your Feedback");
		Checkbox cb = new Checkbox("Male");
		Choice c =new Choice();
		
		add(lb);    // adds label
        add(cb);
		add(tf);   // adds text field
		add(ta);
		c.add("India");
		c.add("Brazil");
		add(c);
		add(btn); // adds btn in layout
		setLayout(null); // defines layout
		setVisible(true); // default is false ,by setting this true the wigde will visible
		setSize(500,500); // used to define the size of layout
		setTitle("FirstWiged"); // defines the title in wiged
		
		
	}

	public static void main(String[] args) {
	new UIjava();	

	}

}
