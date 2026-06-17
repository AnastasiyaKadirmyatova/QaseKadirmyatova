package models;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Since;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ProjectRequest {

    @SerializedName("title") //название как в json - используется, если в json составное наименование
    @Expose //нужна для попадания переменной в gson объект
    @Since(1.0) //помечаются поля, участвовавшие в версии 1 (есть аннотация "в версии до *"
    private String title; //название по camelCase

    @SerializedName("code")
    @Expose
    @Since(1.0)
    private String code;

    @SerializedName("description")
    @Expose
    @Since(1.0)
    private String description;

    @SerializedName("access")
    @Expose
    @Since(1.0)
    private String access;

    @SerializedName("group")
    @Expose
    @Since(1.0)
    private String group;
}
