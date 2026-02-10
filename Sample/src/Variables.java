class Sample{

        static int f = 10;

        int g=20;

        public void Display(){
            int h=30;
            System.out.println(f);
            System.out.println(g);
            System.out.println(h);
        }

    }

    public class Variables {
        public static void main(String[] args){
            Sample s= new Sample();
            s.Display();
        }
    }

