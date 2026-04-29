package pro1.reports.report5;

import com.google.gson.Gson;
import pro1.DataSource;
import pro1.apiDataModel.ExamsList;
import pro1.reports.report5.reportDataModel.DepartmentExamsStats;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class DepartmentExamsStatsReporting {

    public static DepartmentExamsStats GetReport(DataSource dataSource, String katedra) {
        String json = dataSource.getTerminyZkousek2(katedra);
        ExamsList examsList = new Gson().fromJson(json, ExamsList.class);

        long realizedCount = 0;
        List<String> rooms = Collections.emptyList();

        if (examsList != null && examsList.items != null) {
            realizedCount = examsList.items.stream()
                    .filter(exam -> exam.registeredStudents > 0)
                    .count();


            rooms = examsList.items.stream()
                    .map(exam -> exam.room)
                    .filter(room -> room != null && !room.trim().isEmpty())
                    .distinct()
                    .sorted()
                    .collect(Collectors.toList());
        }
        return new DepartmentExamsStats(realizedCount, rooms);
    }
}