public class TestApp {
    public static void main(String[] args) {
        java.util.Date udate=new java.util.Date();
        System.out.println("Util Date is"+udate);
        long value=udate.getTime();
        System.out.println("Information about date in millinsecond ::"+value);
        java.sql.Date sqlDate=new java.sql.Date(value);

        System.out.println("sqlDate is ::"+sqlDate); 
    }
}
