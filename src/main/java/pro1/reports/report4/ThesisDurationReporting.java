package pro1.reports.report4;

import com.google.gson.Gson;
import pro1.DataSource;
import pro1.apiDataModel.ThesisList;
import pro1.reports.report4.reportDataModel.YearDuration;

import java.time.temporal.ChronoUnit;

public class ThesisDurationReporting {

    public static YearDuration[] GetReport(DataSource dataSource, String katedra, String[] years) {
        YearDuration[] result = new YearDuration[years.length];
        Gson gson = new Gson();

        for (int i = 0; i < years.length; i++) {
            String targetYear = years[i];

            String json = dataSource.getKvalifikacniPrace(targetYear, katedra);
            ThesisList thesisList = gson.fromJson(json, ThesisList.class);

            double averageDays = 0.0;

            if (thesisList != null && thesisList.items != null) {
                averageDays = thesisList.items.stream()
                        .filter(t -> t.assignmentDate != null && t.assignmentDate.isValid() &&
                                t.submissionDate != null && t.submissionDate.isValid())
                        .mapToLong(t -> ChronoUnit.DAYS.between(
                                t.assignmentDate.toLocalDate(),
                                t.submissionDate.toLocalDate()
                        ))
                        .average()
                        .orElse(0.0);
            }

            long roundedAverage = Math.round(averageDays);

            result[i] = new YearDuration(targetYear, roundedAverage);
        }

        return result;
    }
}