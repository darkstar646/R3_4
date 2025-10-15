//R3_4
//準備
/*
public class RectLoop extends MyFrame2 {
	public void run() {
		setColor(0,128,0);
		int x=30;
		for (int i=0 ; i<15 ; i++){
			System.out.println(x);
			fillRect(x,80,10,100);
			x+=20;
			}
	}
	
	public static void main(String[] args) {
		System.out.println("プログラムを実行します");
		MyFrame2 frame1=new RectLoop();
		
	}
}
*/

//初期値をforの中に入れることで繰り返されるたびに初期値に初期化される
/*
public class RectLoop extends MyFrame2 {
	public void run() {
		setColor(0,128,0);
		for (int i=0 ; i<10 ; i++) {
			int x = 30;
			int y = 10;
			x+=20;
			y = 17*i+10;
			System.out.println(x);
			System.out.println(y);
			fillRect(x,80,10,y);
			}
	}
	
	public static void main(String[] args) {
		System.out.println("プログラムを実行します");
		MyFrame2 frame1=new RectLoop();
		frame1.setLocation(200,100);
		frame1.setSize(300,400);

	}
}
*/


public class RectLoop extends MyFrame2 {
	public void run() {
		setColor(0,128,0);
		int x = 30;
		int y = 10;
		for (int i=0 ; i<10 ; i++) {
			x+=20;
			y=17*i+10;
			System.out.println(i);
			System.out.println("x");
			System.out.println(x);
			System.out.println("y");
			System.out.println(y);
			System.out.println("_________");
			fillRect(x,80,10,y);
			}
	}
	
	public static void main(String[] args) {
		System.out.println("プログラムを実行します");
		MyFrame2 frame1=new RectLoop();
		frame1.setLocation(200,100);
		frame1.setSize(300,400);

	}
}


