import java.util.ArrayList;

public class Member_Roster {

    private ArrayList<Member> roster;

    public Member_Roster() {
        roster = new ArrayList<>();
    }

    public void add(String memberID, String firstName, String lastName, String email, int age, int monthlyVisits1, int monthlyVisits2, int monthlyVisits3) {
        int[] visits = {monthlyVisits1, monthlyVisits2, monthlyVisits3};

        Member newMember = new Member(memberID, firstName, lastName, email, age, visits);

        roster.add(newMember);
    }

    public void remove(String memberID) {
        boolean found = false;

        for (int i = 0; i < roster.size(); i++) {
            if (roster.get(i).getMemberID().equals(memberID)) {
                roster.remove(i);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Member with ID " + memberID + " not found.");
        }
    }

    public void print_all() {
        for (Member member : roster) {
            member.print();
        }
    }

    public void print_average_monthly_visits(String memberID) {
        for (Member member : roster) {

            if (member.getMemberID().equals(memberID)) {
                int[] visits = member.getMonthlyVisits();
                double average = (visits[0] + visits[1] + visits[2]) / 3.0;
                System.out.println("Member ID: " + memberID + " Average Monthly Visits: " + average);
                return;
            }
        }

        System.out.println("Member with ID " + memberID + " not found.");
    }

    public void print_invalid_emails() {
        for (Member member : roster) {
            String email = member.getEmail();

            if (!email.contains("@") || !email.contains(".") || email.contains(" ")) {
                System.out.println("Invalid email: " + email);
            }
        }
    }

}
