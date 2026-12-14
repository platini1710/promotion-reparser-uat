package com.falabella.spf.model.jarvis;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Arrays;

/**
 * Badge information for promotion
 */
//@Schema(description = "Badge information for promotion")
//@Validated
//@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2023-02-12T20:39:28.882Z[GMT]")


public class Badge {
    @JsonProperty("displayName")
    private String displayName = null;

    @JsonProperty("bgColor")
    private String bgColor = null;

    @JsonProperty("textColor")
    private String textColor = null;

    @JsonProperty("imageUrl")
    private String imageUrl = null;

    public Badge displayName(String displayName) {
        this.displayName = displayName;
        return this;
    }

    /**
     * Display name for the promotion badge
     *
     * @return displayName
     **/
//  @Schema(example = "10% DCTO", description = "Display name for the promotion badge")
    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public Badge bgColor(String bgColor) {
        this.bgColor = bgColor;
        return this;
    }

    /**
     * Background color of the badge
     *
     * @return bgColor
     **/
//  @Schema(example = "#E4022D", description = "Background color of the badge")
    public String getBgColor() {
        return bgColor;
    }

    public void setBgColor(String bgColor) {
        this.bgColor = bgColor;
    }

    public Badge textColor(String textColor) {
        this.textColor = textColor;
        return this;
    }

    /**
     * Text color of the badge
     *
     * @return textColor
     **/
//  @Schema(example = "#FFFFFF", description = "Text color of the badge")
    public String getTextColor() {
        return textColor;
    }

    public void setTextColor(String textColor) {
        this.textColor = textColor;
    }

    public Badge imageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
        return this;
    }

    /**
     * URL of the badge image
     *
     * @return imageUrl
     **/
//  @Schema(example = "URL", description = "URL of the badge image")
    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Badge badge = (Badge) o;
//    return Objects.equals(this.displayName, badge.displayName) &&
//        Objects.equals(this.bgColor, badge.bgColor) &&
//        Objects.equals(this.textColor, badge.textColor) &&
//        Objects.equals(this.imageUrl, badge.imageUrl);
        return this.displayName.equals(badge.displayName) &&
                this.bgColor.equals(badge.bgColor) &&
                this.textColor.equals(badge.textColor) &&
                this.imageUrl.equals(badge.imageUrl);
    }

    @Override
    public int hashCode() {
//    return Objects.hash(displayName, bgColor, textColor, imageUrl);
        return Arrays.asList(displayName, bgColor, textColor, imageUrl).hashCode();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class Badge {\n");

        sb.append("    displayName: ").append(toIndentedString(displayName)).append("\n");
        sb.append("    bgColor: ").append(toIndentedString(bgColor)).append("\n");
        sb.append("    textColor: ").append(toIndentedString(textColor)).append("\n");
        sb.append("    imageUrl: ").append(toIndentedString(imageUrl)).append("\n");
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
