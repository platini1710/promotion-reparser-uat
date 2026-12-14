package com.falabella.spf.model.jarvis;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Arrays;

/**
 * RecurrenceInner
 */
//@Validated
//@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2023-02-12T20:39:28.882Z[GMT]")


public class RecurrenceInner {
    @JsonProperty("dayOfWeek")
    private String dayOfWeek = null;

    @JsonProperty("startTime")
    private String startTime = null;

    @JsonProperty("endTime")
    private String endTime = null;

    public RecurrenceInner dayOfWeek(String dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
        return this;
    }

    /**
     * Day of week, values - MONDAY,TUESDAY,WEDNESDAY,THRUSDAY,FRIDAY,SATURDAY,SUNDAY
     *
     * @return dayOfWeek
     **/
//  @Schema(example = "MONDAY", description = "Day of week, values - MONDAY,TUESDAY,WEDNESDAY,THRUSDAY,FRIDAY,SATURDAY,SUNDAY")
    public String getDayOfWeek() {
        return dayOfWeek;
    }

    public void setDayOfWeek(String dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }

    public RecurrenceInner startTime(String startTime) {
        this.startTime = startTime;
        return this;
    }

    /**
     * start time
     *
     * @return startTime
     **/
//  @Schema(example = "01:02:00", description = "start time")
    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public RecurrenceInner endTime(String endTime) {
        this.endTime = endTime;
        return this;
    }

    /**
     * end time
     *
     * @return endTime
     **/
//  @Schema(example = "16:00:01", description = "end time")
    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        RecurrenceInner recurrenceInner = (RecurrenceInner) o;
//    return Objects.equals(this.dayOfWeek, recurrenceInner.dayOfWeek) &&
//        Objects.equals(this.startTime, recurrenceInner.startTime) &&
//        Objects.equals(this.endTime, recurrenceInner.endTime);

        return this.dayOfWeek.equals(recurrenceInner.dayOfWeek) &&
                this.startTime.equals(recurrenceInner.startTime) &&
                this.endTime.equals(recurrenceInner.endTime);
    }

    @Override
    public int hashCode() {
//    return Objects.hash(dayOfWeek, startTime, endTime);
        return Arrays.asList(dayOfWeek, startTime, endTime).hashCode();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class RecurrenceInner {\n");

        sb.append("    dayOfWeek: ").append(toIndentedString(dayOfWeek)).append("\n");
        sb.append("    startTime: ").append(toIndentedString(startTime)).append("\n");
        sb.append("    endTime: ").append(toIndentedString(endTime)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    /**
     * Convert the given object to string with each line indented by 4 spaces
     * (except the first line).
     */
    private String toIndentedString(Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }
}
