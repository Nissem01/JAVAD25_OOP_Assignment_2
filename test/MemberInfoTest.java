import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;


class MemberInfoTest {

    List<Person> members = new ArrayList<>();
    MemberInfo memberInfo = new MemberInfo();



    @Test
    void readFileTest() throws IOException {

        String readFileName = "MemberInfoTest.txt";
        try (PrintWriter pw = new PrintWriter(new FileWriter(readFileName))) {
            pw.println("Namn;Adress;Mailadress;Personnummer;Datum_köpt_gymmedlemskap;Datum_senast_uppdaterad;Medlemsnivå");
            pw.println("Fredrik Berggren;Skolgränd 8, 16819 Norrköping;fredde@fakemail.se;851020-6728;2019-12-30;2021-12-30;Platina");
            pw.println("Astrid Larsson;Järnvägsvägen 5, 64230 Gävle;asta@fakemail.de;540815-4382;2021-12-04;2022-12-04;Platina");
        }

        members = memberInfo.readFile(readFileName);
        Assertions.assertNotNull(members);
        Assertions.assertEquals(2, members.size());
        Assertions.assertNotEquals("Namn", members.get(0).getName());
        Assertions.assertEquals("Fredrik Berggren", members.get(0).getName());
        Assertions.assertEquals("Platina", members.get(0).getMembershipType());
        Assertions.assertEquals("Astrid Larsson", members.get(1).getName());
        Assertions.assertEquals("Platina", members.get(1).getMembershipType());


    }

    @Test
    void hasTrainedTest() throws IOException {

        members.add(new Person("Fredrik Berggren", "Skolgränd 8, 16819 Norrköping","fredde@fakemail.se","851020-6728","2019-12-30","2021-12-30", "Platina"));
        String outputFile = "Testfile.txt";
        Files.deleteIfExists(Paths.get(outputFile));
        memberInfo.hasTrained(members, "Fredrik Berggren", outputFile);

        Assertions.assertNotNull(outputFile);
        String content = Files.readString(Paths.get(outputFile));
        Assertions.assertTrue(content.contains("Fredrik Berggren"));
        Assertions.assertTrue(content.contains("2019-12-30"));

    }

    @Test
    void membershipStatusTest() throws IOException {
        members.add(new Person("Fredrik Berggren", "Skolgränd 8, 16819 Norrköping","fredde@fakemail.se","851020-6728","2019-12-30","2021-12-30", "Platina"));
        String outputFile = "Testfile.txt";
        Files.deleteIfExists(Paths.get(outputFile));
        memberInfo.membershipStatus(members, "Fredrik Berggren", outputFile);

        Assertions.assertNotNull(outputFile);
        String content = Files.readString(Paths.get(outputFile));
        Assertions.assertTrue(content.contains("Fredrik Berggren"));
        Assertions.assertTrue(content.contains("Platina"));
        Assertions.assertTrue(content.contains("NOT ACTIVE"));




    }
}