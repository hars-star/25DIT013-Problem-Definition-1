public class PremiumMembership extends Membership implements Freezable {
private static final double monthlyrate = 2500.0;
private int frozenDaysUsed=0;
public PremiumMembership(String memberName, int months) {
    super(memberName, months);
}
@Override
public double calculateFee() {
double total = getMonths()*monthlyrate;
if (getMonths()>= 6) {
total *= 0.90;
    }
    return total;
    }
@Override
public void freeze(int days)throws FreezeLimitException {
if (days <= 0) {
    throw new FreezeLimitException("Freeze days must be positive.");
    }
if (frozenDaysUsed+days>MAX_FREEZE_DAYS) {
    throw new FreezeLimitException(
    "Cannot freeze for"+days+"days.Remaining allowed days:"+(MAX_FREEZE_DAYS - frozenDaysUsed)
    );
    }
    frozenDaysUsed+= days;
    System.out.println("Membership"+getId() +"frozen for"+ days+" days. (Total used:"+frozenDaysUsed+"/30)");
    }
public int getFrozenDaysUsed() {
        return frozenDaysUsed;
    }
@Override
public void printReceipt() {
System.out.println("FitZone Receipt (Premium)");
System.out.println("ID:"+getId());
System.out.println("Name:"+getMemberName());
System.out.println("Duration:"+getMonths() + "month(s)");
if(getMonths()>= 6) {
System.out.println("Discount:10% Applied");
}
System.out.println("Total:Rs."+calculateFee());      
    }
}
