package tutorial.spark.config;

import org.apache.spark.sql.SparkSession;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SparkConfig {

    @Bean
    public SparkSession sparkSession() {
        return SparkSession.builder()
                .appName("SpringBootSparkDemo")
                .master("spark://localhost:7077") // підключення до Spark у Docker
                .getOrCreate();
    }
}
