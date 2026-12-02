package club.model;
public class BasicMembership extends Membership {
    private static final double monthlyrate = 1000.0;
    public BasicMembership(String memberName, int months) {
    super(memberName, months);
    }
@Override
    public double calculateFee() {
    return getMonths()*monthlyrate;
    }
@Override
public void printReceipt() {
System.out.println("FitZone Receipt (Basic)");
System.out.println("ID:"+ getId());
System.out.println("Name:"+getMemberName());
System.out.println("Duration:"+getMonths() );
System.out.println("Total:Rs."+calculateFee());
   
}
}

