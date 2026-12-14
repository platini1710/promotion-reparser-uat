package com.falabella.spf.model.jarvis;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Arrays;

/**
 * acciones o beneficios de la promocion
 */
//@Schema(description = "acciones o beneficios de la promocion")
//@Validated
//@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2023-02-12T20:39:28.882Z[GMT]")


public class Actions {
    @JsonProperty("offers")
    private Ruleset offers = null;

    @JsonProperty("ruleset")
    private Ruleset ruleset = new Ruleset();

    @JsonProperty("exclusions")
    private Ruleset exclusions = new Ruleset();

    public Actions offers(Ruleset offers) {
        this.offers = offers;
        return this;
    }

    /**
     * Get offers
     *
     * @return offers
     **/
//  @Schema(description = "")
//
//    @Valid
    public Ruleset getOffers() {
        return offers;
    }

    public void setOffers(Ruleset offers) {
        this.offers = offers;
    }

    public Actions ruleset(Ruleset ruleset) {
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

    public Actions exclusions(Ruleset exclusions) {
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
        Actions actions = (Actions) o;
//    return Objects.equals(this.offers, actions.offers) &&
//        Objects.equals(this.ruleset, actions.ruleset) &&
//        Objects.equals(this.exclusions, actions.exclusions);
        return this.offers.equals(actions.offers) &&
                this.ruleset.equals(actions.ruleset) &&
                this.exclusions.equals(actions.exclusions);
    }

    @Override
    public int hashCode() {
        return Arrays.asList(offers, ruleset, exclusions).hashCode();
//    return Objects.hash(offers, ruleset, exclusions);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class Actions {\n");

        sb.append("    offers: ").append(toIndentedString(offers)).append("\n");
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
