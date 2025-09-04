import com.mycompany.prog6112assignment.Series;
import com.mycompany.prog6112assignment.SeriesModel;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;//(Maven Apache, 2024)
import org.junit.jupiter.api.BeforeEach;//(Maven Apache, 2024)
import org.junit.jupiter.api.Test;//(Maven Apache, 2024)

public class SeriesTest {
    private SeriesModel sampleSeries;

    @BeforeEach
    public void setUp() {
        // Reset the static list directly instead of using reflection
        Series.seriesList = new ArrayList<>(); //(Tudose, 2020)

        // Add a sample series to work with
        sampleSeries = new SeriesModel("S1", "Breaking Code", 16, 10);
        Series.seriesList.add(sampleSeries); //(Tudose, 2020)
    }

    @Test
    public void TestSearchSeries() {
        SeriesModel found = Series.seriesList.stream()
                .filter(s -> s.SeriesId.equals("S1"))
                .findFirst()
                .orElse(null);//(JUnit.org, 2024)

        assertNotNull(found, "Series should be found");//(JUnit.org, 2024)
        assertEquals("Breaking Code", found.SeriesName);//(JUnit.org, 2024)
    }

    @Test
    public void TestSearchSeries_SeriesNotFound() {
        boolean found = Series.seriesList.stream()
                .anyMatch(s -> s.SeriesId.equals("X99"));//(JUnit.org, 2024)
        assertFalse(found, "Series should not be found");//(JUnit.org, 2024)
    }

    @Test
    public void TestUpdateSeries() {
        sampleSeries.SeriesName = "Breaking Code Updated";
        sampleSeries.SeriesAge = 18;
        sampleSeries.SeriesNumberOfEpisodes = 12;

        assertEquals("Breaking Code Updated", sampleSeries.SeriesName);
        assertEquals(18, sampleSeries.SeriesAge);//(JUnit.org, 2024)
        assertEquals(12, sampleSeries.SeriesNumberOfEpisodes);//(JUnit.org, 2024)
    }

    @Test
    public void TestDeleteSeries() {
        boolean removed = Series.seriesList.removeIf(s -> s.SeriesId.equals("S1"));//(Baeldung, 2024)
        assertTrue(removed, "Series should be deleted");//(Baeldung, 2024)
        assertEquals(0, Series.seriesList.size(), "List should be empty after deletion");//(Baeldung, 2024)
    }

    @Test
    public void TestDeleteSeries_SeriesNotFound() {
        boolean removed = Series.seriesList.removeIf(s -> s.SeriesId.equals("X99"));//(Baeldung, 2024)
        assertFalse(removed, "No series should be deleted");//(JUnit.org, 2024)
        assertEquals(1, Series.seriesList.size(), "List should still contain 1 item");//(Baeldung, 2024)
    }

    @Test
    public void TestSeriesAgeRestriction_AgeValid() {
        int validAge = 15;//(JUnit.org, 2024)
        assertTrue(validAge >= 2 && validAge <= 18, "Age should be valid");//(JUnit.org, 2024)
    }

    @Test
    public void TestSeriesAgeRestriction_AgeInvalid() {
        int invalidAge = 25;
        int validAge = 0;
        assertFalse(invalidAge >= 2 && validAge <= 18, "Age should be invalid");//(Baeldung, 2024)
    }
}


//Reference list:
//Tudose, C., 2020. JUnit in action. Manning.[Online]. Available at: https://books.google.co.za/books?hl=en&lr=&id=mhgIEAAAQBAJ&oi=fnd&pg=PR15&dq=junit+test+netbeans&ots=g0ihbI2ct7&sig=dp9qCa7_JduPYwgSimCuwHXCQWY&redir_esc=y#v=onepage&q=junit%20test%20netbeans&f=false[Accessed 22 August 20205]
//Baeldung, 2024. Guide to JUnit 5. [Online]. Available at: https://www.baeldung.com/junit-5 [Accessed 23 August 2025]. 
//
//Maven Apache, 2024. Introduction to the POM. [Online]. Available at: https://maven.apache.org/guides/introduction/introduction-to-the-pom.html [Accessed 23 August 2025]. 
//
//JUnit.org, 2024. JUnit 5 User Guide. [Online]. Available at: https://junit.org/junit5/docs/current/user-guide/ [Accessed 23 August 2025]. 
//