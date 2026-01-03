package software.ulpgc.kata3.application;

import software.ulpgc.kata3.io.MovieLoader;
import software.ulpgc.kata3.model.Movie;
import software.ulpgc.kata3.modelview.Histogram;
import software.ulpgc.kata3.task.HistogramBuilder;

import java.util.List;

public class Main {
    static void main() {
        MovieLoader movieLoader = new RemoteMovieLoader(Main::fromTsv);
        List<Movie> movies = movieLoader.loadAll();
        Histogram histogram = new HistogramBuilder(movies).build(movie -> (movie.year() / 10) * 10);
        for (Integer bin : histogram) System.out.println(bin + ":"+histogram.count(bin));
    }

    public static Movie fromTsv(String s) {
        return fromTsv(s.split("\t"));
    }

    private static Movie fromTsv(String[] split) {
        return new Movie(split[2], toInt(split[5]),toInt(split[7]));
    }

    private static int toInt(String s) {
        if (s.equals("\\N")) return -1;
        return Integer.parseInt(s);
    }
}
