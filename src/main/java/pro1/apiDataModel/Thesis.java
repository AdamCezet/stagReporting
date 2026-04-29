package pro1.apiDataModel;

import com.google.gson.annotations.SerializedName;
import pro1.reports.report4.reportDataModel.DateFormat;

public class Thesis {
    @SerializedName("datumZadani")
    public DateFormat assignmentDate;

    @SerializedName("datumOdevzdani")
    public DateFormat submissionDate;
}