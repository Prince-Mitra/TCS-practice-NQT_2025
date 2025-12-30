package college;

public class chkLeapYear {
    public static void chk(int y){
        if((y%4==0 && y%100 !=0) || (y%400==0)){
            System.out.println(y+" leapyear");
        }else{
            System.out.println(y+" not leapyear");
        }
    }
    public static void main(String[] args) {
        int year=2025;
        chk(year);
    }
}
