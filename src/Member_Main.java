public class Member_Main {

    public static void main(String[] args) {

        String[] members = {
                "1,Brian,Davis,Brian.Davis1989@gmail.com,37,26,20,23",
                "2,Jessica,Hendricks,Hendricks1994gmail.com,32,25,22,6",
                "3,Gerald,Rivian,The_drifter2001@yahoocom,25,30,27,2",
                "4,Miranda,Greene,Miranda greene@comcast.net,26,19,16,21",
                "5,Shriya,Yadavalli,sy.yadavalli@gmail.com.com,20,10,15,20"
        };

        Member_Roster roster = new Member_Roster();

        for (String member : members) {
            String[] memberInfo = member.split(",");
            roster.add(
                    memberInfo[0],
                    memberInfo[1],
                    memberInfo[2],
                    memberInfo[3],
                    Integer.parseInt(memberInfo[4]),
                    Integer.parseInt(memberInfo[5]),
                    Integer.parseInt(memberInfo[6]),
                    Integer.parseInt(memberInfo[7])
            );
        }

        System.out.println("All Members:");
        roster.print_all();

        System.out.println("\nInvalid Emails:");
        roster.print_invalid_emails();

        System.out.println("\nAverage Monthly Visits:");
        for (String member : members) {
            String[] memberInfo = member.split(",");
            roster.print_average_monthly_visits(memberInfo[0]);
        }

        System.out.println("\nRemoving Member ID 3:");
        roster.remove("3");

        System.out.println("\nTrying to remove Member ID 3 again:");
        roster.remove("3");


    }

}