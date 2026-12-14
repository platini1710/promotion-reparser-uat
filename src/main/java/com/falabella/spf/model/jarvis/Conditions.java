package com.falabella.spf.model.jarvis;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Arrays;

/**
 * condiciones de la promocion
 */
//@Schema(description = "condiciones de la promocion")
//@Validated
//@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2023-02-12T20:39:28.882Z[GMT]")


public class Conditions {
    @JsonProperty("ruleset")
    private Ruleset ruleset = new Ruleset();

    @JsonProperty("exclusions")
    //private RuleSetImpl exclusions = new RuleSetImpl();
    private Ruleset exclusions = new Ruleset();

    public Conditions ruleset(Ruleset ruleset) {
        this.ruleset = ruleset;
        return this;
    }

    /**
     * Get ruleset
     *
     * @return ruleset
     **/
//  @Schema(description = "")
//
//    @Valid
    public Ruleset getRuleset() {
        return ruleset;
    }

    public void setRuleset(Ruleset ruleset) {
        this.ruleset = ruleset;
    }

    public Conditions exclusions(Ruleset exclusions) {
        this.exclusions = exclusions;
        return this;
    }

    /**
     * Get exclusions
     *
     * @return exclusions
     **/
//  @Schema(description = "")
//
//    @Valid
    public Ruleset getExclusions() {
        return exclusions;
    }

    public void setExclusions(Ruleset exclusions) {
        this.exclusions = exclusions;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Conditions conditions = (Conditions) o;
//    return Objects.equals(this.ruleset, conditions.ruleset) &&
//        Objects.equals(this.exclusions, conditions.exclusions);
        return this.ruleset.equals(conditions.ruleset) &&
                this.exclusions.equals(conditions.exclusions);
    }

    @Override
    public int hashCode() {
//    return Objects.hash(ruleset, exclusions);
        return Arrays.asList(ruleset, exclusions).hashCode();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class Conditions {\n");

        sb.append("    ruleset: ").append(toIndentedString(ruleset)).append("\n");
        sb.append("    exclusions: ").append(toIndentedString(exclusions)).append("\n");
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
