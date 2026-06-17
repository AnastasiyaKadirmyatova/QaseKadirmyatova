package models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CaseRequest {
    @SerializedName("steps_type")
    @Expose
    private String stepsType;
    @SerializedName("description")
    @Expose
    private String description;
    @SerializedName("preconditions")
    @Expose
    private String preconditions;
    @SerializedName("postconditions")
    @Expose
    private String postconditions;
    @SerializedName("title")
    @Expose
    private String title;
    @SerializedName("severity")
    @Expose
    private Integer severity;
    @SerializedName("priority")
    @Expose
    private Integer priority;
    @SerializedName("behavior")
    @Expose
    private Integer behavior;
    @SerializedName("type")
    @Expose
    private Integer type;
    @SerializedName("layer")
    @Expose
    private Integer layer;
    @SerializedName("is_flaky")
    @Expose
    private Integer isFlaky;
    @SerializedName("automation")
    @Expose
    private Integer automation;
    @SerializedName("is_manual")
    @Expose
    private Integer isManual;
    @SerializedName("isToBeAutomated")
    @Expose
    private Integer isToBeAutomated;
    @SerializedName("status")
    @Expose
    private Integer status;
    @SerializedName("created_at")
    @Expose
    private String createdAt;
    @SerializedName("updated_at")
    @Expose
    private String updatedAt;
}