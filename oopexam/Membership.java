package club.model;
public abstract class Membership {
private static int counter = 0;
private final String id;
private String memberName;
private int months;
public Membership(String memberName) {
    this(memberName, 1); 
    }
public Membership(String memberName, int months) {
    if (months<1||months>24) {
     throw new InvalidDurationException("Invalid duration:"+months);
 }
counter++;
    this.id = String.format("FC%03d", counter);
    this.memberName = memberName;
    this.months = months;
    }
public String getId() {
    return id;
    }
public String getMemberName() {
    return memberName;
    }
 public int getMonths() {
    return months;
    }
public static int getTotalMemberships() {
    return counter;
    }
public abstract double calculateFee();
public abstract void printReceipt();
}

