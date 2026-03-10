class A {
    public static void main(String[] args) {
        int n=2;
        switch(n){
            case 1:
                System.out.println(n*2/n);
                break;
            case 2:
                System.out.println(n/2*n);
            case 3:
                System.out.println(n/n*2);
                break;
            default:
                System.out.println("No matches");
            
        }
    }
}