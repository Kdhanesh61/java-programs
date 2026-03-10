class RangeCheck {
    public static void main(String[] args) {

        int num = 105; 

        if (num < 0 || num > 100) {
            System.out.println("Invalid input");
        } 
        else if (num >= 90) {
            System.out.println("Super Smart");
        } 
        else if (num >= 80) {
            System.out.println("Smart");
        } 
        else if (num >= 70) {
            System.out.println("Smart enough");
        } 
        else if (num >= 60) {
            System.out.println("Just smart");
        } 
        else if (num >= 35) {
            System.out.println("No smart");
        } 
        else {
            System.out.println("Dump");
        }
    }
}
