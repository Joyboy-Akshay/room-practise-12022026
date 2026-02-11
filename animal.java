

class animal  {
    public animal(int no){
        
        System.out.println("default constructor"+no);
    }

    public animal(String name){
        
        System.out.println("name constructor"+name);
    }

    public static void main(String[] args) {
        human obj = new human();

        
    }
}

class human extends animal{
    public human(int no){
        super("akshay1");
        
        System.out.println("number"+no);
    }
    public human(){
        this(5);

    }
    public human(String no){
        super(5);
    }

    
}