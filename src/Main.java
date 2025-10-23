import java.util.List;


public class Main {

    public static void main(String[] args) {

        MemberInfo memberInfo = new MemberInfo();

        List <Person> members = memberInfo.readFile("data");

        System.out.println("Members:");
        for (Person person : members){
            System.out.println(person.getName());
            System.out.println(person.getAddress());
        }

        memberInfo.membershipStatus(members, "851020-6728", "MembershipStatus.txt");
        memberInfo.membershipStatus(members, "Maria Lindström", "MembershipStatus.txt");
        memberInfo.membershipStatus(members, "Michael Shmichael", "MembershipStatus.txt");


        memberInfo.hasTrained(members, "Astrid Larsson", "TrainedMemberList.txt");
        memberInfo.hasTrained(members, "Maria Lindström", "TrainedMemberList.txt");
    }
}