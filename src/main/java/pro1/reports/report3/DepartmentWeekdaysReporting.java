package pro1.reports.report3;

import com.google.gson.Gson;
import pro1.DataSource;
import pro1.apiDataModel.WeekdayActionsList;
import pro1.reports.report3.reportDataModel.Weekday;

public class DepartmentWeekdaysReporting {

    public static Weekday[] GetReport(DataSource dataSource, String rok, String katedra, String[] days) {

        var actionsListJson = dataSource.getRozvrhByKatedra(rok, katedra);
        var actionsList = new Gson().fromJson(actionsListJson, WeekdayActionsList.class);

        Weekday[] result = new Weekday[days.length];

        for (int i = 0; i < days.length; i++) {
            String targetDay = days[i];

            long actionCountForDay = actionsList.items.stream()
                    .filter(action -> targetDay.equals(action.day))
                    .count();

            result[i] = new Weekday(targetDay, actionCountForDay);
        }

        return result;
    }
}