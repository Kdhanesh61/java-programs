class Main {
    public static void main(String[] args) {
        int a=5, b=20;
        switch(a)
        {
        case 1: 
            a=a+b;
        case 2:
            a=a*b;
        case 3:
            a=a-b;
        case 4:
            a=a/b;
            break;
        
        }
        System.out.println(a);
    
    }
}