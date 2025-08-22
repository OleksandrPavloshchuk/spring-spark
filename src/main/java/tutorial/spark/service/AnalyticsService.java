package tutorial.spark.service;

import org.apache.spark.sql.Encoders;
import org.apache.spark.sql.SparkSession;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.apache.spark.sql.functions.col;

@Service
public class AnalyticsService {
    private final SparkSession spark;

    public AnalyticsService(SparkSession spark) {
        this.spark = spark;
    }

    public List<CityCountResult> getCountByCity() throws IOException {

        final URL url = new URL("https://jsonplaceholder.typicode.com/users");
        try (final InputStream inputStream = url.openStream()) {
            final String json = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
            return spark.read().json(spark.createDataset(
                            List.of(json),
                            Encoders.STRING()
                    ))
                    .withColumn("city", col("address.city"))
                    .groupBy("city")
                    .count()
                    .collectAsList()
                    .stream()
                    .map(row ->
                            new CityCountResult(row.getAs("city"), (long) row.getAs("count")))
                    .toList();
        }
    }

}
