public class Member {

    private String memberID;
    private String firstName;
    private String lastName;
    private String email;
    private int age;
    private int[] monthlyVisits;

    public Member(String memberID, String firstName, String lastName, String email, int age, int[] monthlyVisits) {
        this.memberID = memberID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.age = age;
        this.monthlyVisits = monthlyVisits;
    }

    public String getMemberID() {
        return memberID;
    }

    public void setMemberID(String memberID) {
        this.memberID = memberID;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int[] getMonthlyVisits() {
        return monthlyVisits;
    }

    public void setMonthlyVisits(int[] monthlyVisits) {
        this.monthlyVisits = monthlyVisits;
    }


    public void print() {
        System.out.println(
                "Member ID: " + getMemberID()
                        + "\tFirst Name: " + getFirstName()
                        + "\tLast Name: " + getLastName()
                        + "\tEmail: " + getEmail()
                        + "\tAge: " + getAge()
                        + "\tMonthly Visits: {"
                        + getMonthlyVisits()[0] + ", "
                        + getMonthlyVisits()[1] + ", "
                        + getMonthlyVisits()[2] + "}"
        );
    }

}