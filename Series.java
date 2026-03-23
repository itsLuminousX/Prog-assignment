import java.util.ArrayList;

public class Series {
    private ArrayList<SeriesModel> seriesList = new ArrayList<>();


    public void captureSeries(SeriesModel series) {
        seriesList.add(series);
        System.out.println("Series processed successfully!");
    }


    public SeriesModel searchSeries(String id) {
        for (SeriesModel s : seriesList) {
            if (s.getSeriesId().equals(id)) {
                return s;
            }
        }
        return null;
    }


    public boolean updateSeries(String id, String name, int age, int episodes) {
        SeriesModel s = searchSeries(id);
        if (s != null) {
            s.setSeriesName(name);
            s.setSeriesAge(age);
            s.setSeriesNumberOfEpisodes(episodes);
            return true;
        }
        return false;
    }


    public boolean deleteSeries(String id) {
        SeriesModel s = searchSeries(id);
        if (s != null) {
            seriesList.remove(s);
            return true;
        }
        return false;
    }

    public void seriesReport() {
        if (seriesList.isEmpty()) {
            System.out.println("No series available!");
        } else {
            for (SeriesModel s : seriesList) {
                System.out.println("----------------------------");
                System.out.println(s);
            }
        }
    }


    public boolean validateAge(int age) {
        return age >= 2 && age <= 18;
    }
}
