
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SeriesTest {

    private Series series;
    private SeriesModel sampleSeries;

    @BeforeEach
    public void setUp() {
        series = new Series();
        sampleSeries = new SeriesModel("S001", "Naruto", 12, 220);
        series.captureSeries(sampleSeries);
    }

    @Test
    public void testCaptureSeries() {
        SeriesModel s = new SeriesModel("S002", "One Piece", 15, 1000);
        series.captureSeries(s);
        assertEquals(s, series.searchSeries("S002"));
    }

    @Test
    public void testSearchSeriesFound() {
        SeriesModel result = series.searchSeries("S001");
        assertNotNull(result);
        assertEquals("Naruto", result.getSeriesName());
    }

    @Test
    public void testSearchSeriesNotFound() {
        SeriesModel result = series.searchSeries("S999");
        assertNull(result);
    }

    @Test
    public void testUpdateSeriesSuccess() {
        boolean updated = series.updateSeries("S001", "Naruto Shippuden", 16, 500);
        assertTrue(updated);
        SeriesModel updatedSeries = series.searchSeries("S001");
        assertEquals("Naruto Shippuden", updatedSeries.getSeriesName());
        assertEquals(16, updatedSeries.getSeriesAge());
        assertEquals(500, updatedSeries.getSeriesNumberOfEpisodes());
    }

    @Test
    public void testUpdateSeriesFailure() {
        boolean updated = series.updateSeries("S999", "Unknown", 10, 50);
        assertFalse(updated);
    }

    @Test
    public void testDeleteSeriesSuccess() {
        boolean deleted = series.deleteSeries("S001");
        assertTrue(deleted);
        assertNull(series.searchSeries("S001"));
    }

    @Test
    public void testDeleteSeriesFailure() {
        boolean deleted = series.deleteSeries("S999");
        assertFalse(deleted);
    }

    @Test
    public void testValidateAgeValid() {
        assertTrue(series.validateAge(10));
        assertTrue(series.validateAge(2));
        assertTrue(series.validateAge(18));
    }

    @Test
    public void testValidateAgeInvalid() {
        assertFalse(series.validateAge(1));
        assertFalse(series.validateAge(19));
    }
}
