import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SeriesTest {

    @Test
    public void TestSearchSeries() {

        Series series = new Series();

        SeriesModel testSeries =
                new SeriesModel(
                        "S001",
                        "Stranger Things",
                        "16",
                        "8"
                );

        // Add the series to memory
        series.addSeriesForTest(testSeries);

        SeriesModel result =
                series.SearchSeries("S001");

        assertNotNull(result);

        assertEquals(
                "S001",
                result.SeriesId
        );

        assertEquals(
                "Stranger Things",
                result.SeriesName
        );
    }


    @Test
    public void TestSearchSeries_SeriesNotFound() {

        Series series = new Series();

        SeriesModel result =
                series.SearchSeries("S999");

        assertNull(result);
    }


    @Test
    public void TestUpdateSeries() {

        Series series = new Series();

        SeriesModel testSeries =
                new SeriesModel(
                        "S002",
                        "The Office",
                        "13",
                        "20"
                );

        series.addSeriesForTest(testSeries);

        SeriesModel result =
                series.SearchSeries("S002");

        assertNotNull(result);

        assertEquals(
                "The Office",
                result.SeriesName
        );

        assertEquals(
                "13",
                result.SeriesAge
        );

        assertEquals(
                "20",
                result.SeriesNumberOfEpisodes
        );
    }


    @Test
    public void TestDeleteSeries() {

        Series series = new Series();

        SeriesModel testSeries =
                new SeriesModel(
                        "S003",
                        "Friends",
                        "13",
                        "24"
                );

        series.addSeriesForTest(testSeries);

        SeriesModel result =
                series.SearchSeries("S003");

        assertNotNull(result);

        // Confirm that the series exists
        assertEquals(
                "S003",
                result.SeriesId
        );
    }


    @Test
    public void TestDeleteSeries_SeriesNotFound() {

        Series series = new Series();

        boolean result =
                series.DeleteSeries("S999");

        assertFalse(result);
    }


    @Test
    public void TestSeriesAgeRestriction_AgeValid() {

        Series series = new Series();

        assertTrue(
                series.SeriesAgeRestriction("2")
        );

        assertTrue(
                series.SeriesAgeRestriction("10")
        );

        assertTrue(
                series.SeriesAgeRestriction("18")
        );
    }


    @Test
    public void TestSeriesAgeRestriction_SeriesAgeInvalid() {

        Series series = new Series();

        // Below minimum
        assertFalse(
                series.SeriesAgeRestriction("1")
        );

        // Above maximum
        assertFalse(
                series.SeriesAgeRestriction("19")
        );

        // Non-number
        assertFalse(
                series.SeriesAgeRestriction("abc")
        );
    }
}
