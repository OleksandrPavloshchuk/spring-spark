package tutorial.spark.service;

import org.apache.spark.sql.Dataset;
import org.apache.spark.sql.Encoders;
import org.apache.spark.sql.Row;
import org.apache.spark.sql.SparkSession;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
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
            Dataset<Row> df = spark.read().json(spark.createDataset(
                    List.of(json),
                    Encoders.STRING()
            ));
            final Dataset<Row> dfWithCity = df.withColumn("city", col("address.city"));
            final Dataset<Row> countByCity = dfWithCity.groupBy("city").count();
            List<Row> rows = countByCity.collectAsList();  // все збираємо на driver
            List<CityCountResult> results = new ArrayList<>();

            for (Row row : rows) {
                results.add(new CityCountResult(row.getAs("city"), (long) row.getAs("count")));
            }

            return results;
        }
    }

}
