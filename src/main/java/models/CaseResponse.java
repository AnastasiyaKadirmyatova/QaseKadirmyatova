package models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class CaseResponse {

    @SerializedName("status")
    @Expose
    public Boolean status;
    @SerializedName("result")
    @Expose
    public ResultCase result;
}
