package pro1.apiDataModel;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class WeekdayActionsList {
    @SerializedName("rozvrhovaAkce")
    public List<WeekdayAction> items;
}