package com.falabella.spf.model.jarvis;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

//import org.threeten.bp.Date;

/**
 * definicion SPFPromocion
 */
//@Schema(description = "definicion SPFPromocion")
//@Validated
//@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2023-02-12T20:39:28.882Z[GMT]")


public class Promotion {
    @JsonProperty("id")
    private String id = null;

    @JsonProperty("tenant")
    private String tenant = null;

    @JsonProperty("code")
    private String code = null;

    @JsonProperty("name")
    private String name = null;

    @JsonProperty("description")
    private String description = null;

    @JsonProperty("state")
    private String state = null;

    @JsonProperty("combinationPromotion")
    private Boolean combinationPromotion = false;

    @JsonProperty("hasCoupons")
    private Boolean hasCoupons = null;

    @JsonProperty("isGlobalConditions")
    private Boolean isGlobalConditions = null;

    @JsonProperty("isGlobalActions")
    private Boolean isGlobalActions = null;

    @JsonProperty("overrideMarginControl")
    private Boolean overrideMarginControl = null;

    @JsonProperty("startDate")
    private Date startDate = null;

    @JsonProperty("endDate")
    private Date endDate = null;

    @JsonProperty("panguiCode")
    private String panguiCode = null;

    @JsonProperty("panguiUserCode")
    private String panguiUserCode = null;

    @JsonProperty("panguiSnapshotFile")
    private String panguiSnapshotFile = null;

    @JsonProperty("panguiStatus")
    private String panguiStatus = null;

    @JsonProperty("createdAt")
    private Date createdAt = null;

    @JsonProperty("updatedAt")
    private Date updatedAt = null;

    @JsonProperty("createdBy")
    private String createdBy = null;

    @JsonProperty("updatedBy")
    private String updatedBy = null;

    @JsonProperty("stackability")
    private Stackability stackability = null;

    @JsonProperty("conditions")
    private Conditions conditions = new Conditions();

    @JsonProperty("actions")
    private Actions actions = new Actions();

    @JsonProperty("channel")
    private SingleRule channel = null;

    @JsonProperty("sellerId")
    private PromotionAttribRule sellerId = null;

    @JsonProperty("sellerName")
    private PromotionAttribRule sellerName = null;

    @JsonProperty("sites")
    private PromotionAttribRule sites = null;

    @JsonProperty("stores")
    private SingleRule stores = null;

    @JsonProperty("customFlags")
    private PromotionAttribRule customFlags = null;

    @JsonProperty("redemptionLimits")
    private RedemptionLimits redemptionLimits = new RedemptionLimits();

    @JsonProperty("badge")
    private Badge badge = null;

    @JsonProperty("recurrence")
//  @Valid
    private List<Recurrence> recurrence = null;

    @JsonProperty("proration")
    private Proration proration = null;

    @JsonProperty("requesterEmail")
    private String requesterEmail = null;

    public Promotion id(String id) {
        this.id = id;
        return this;
    }

    /**
     * id of promotion
     *
     * @return id
     **/
//  @Schema(accessMode = Schema.AccessMode.READ_ONLY, description = "id of promotion")
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Promotion tenant(String tenant) {
        this.tenant = tenant;
        return this;
    }

    /**
     * tenant of promotion
     *
     * @return tenant
     **/
//  @Schema(accessMode = Schema.AccessMode.READ_ONLY, description = "tenant of promotion")
    public String getTenant() {
        return tenant;
    }

    public void setTenant(String tenant) {
        this.tenant = tenant;
    }

    public Promotion code(String code) {
        this.code = code;
        return this;
    }

    /**
     * codigo
     *
     * @return code
     **/
//  @Schema(example = "MWHUL4U4", description = "codigo")
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Promotion name(String name) {
        this.name = name;
        return this;
    }

    /**
     * Short descriptive name to identify the promotion.
     *
     * @return name
     **/
//  @Schema(example = "GN|PROMO|ORO|Flag14", description = "Short descriptive name to identify the promotion.")
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Promotion description(String description) {
        this.description = description;
        return this;
    }

    /**
     * Short description for the promotion.
     *
     * @return description
     **/
//  @Schema(example = "101464::GN|PROMO|ORO|Flag14", description = "Short description for the promotion.")
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Promotion state(String state) {
        this.state = state;
        return this;
    }

    /**
     * promotion state, values - DRAFT,PUBLISHED,PUBLISHING,DISABLED, DISABLING
     *
     * @return state
     **/
//  @Schema(accessMode = Schema.AccessMode.READ_ONLY, description = "promotion state, values - DRAFT,PUBLISHED,PUBLISHING,DISABLED, DISABLING")
    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public Promotion combinationPromotion(Boolean combinationPromotion) {
        this.combinationPromotion = combinationPromotion;
        return this;
    }

    /**
     * Indicates whether the promotion is combo promotion or not
     *
     * @return combinationPromotion
     **/
//  @Schema(example = "false", description = "Indicates whether the promotion is combo promotion or not")
    public Boolean isCombinationPromotion() {
        return combinationPromotion;
    }

    public void setCombinationPromotion(Boolean combinationPromotion) {
        this.combinationPromotion = combinationPromotion;
    }

    public Promotion hasCoupons(Boolean hasCoupons) {
        this.hasCoupons = hasCoupons;
        return this;
    }

    /**
     * Indicates if the promotion has coupons
     *
     * @return hasCoupons
     **/
//  @Schema(example = "true", accessMode = Schema.AccessMode.READ_ONLY, description = "Indicates if the promotion has coupons")
    public Boolean isHasCoupons() {
        return hasCoupons;
    }

    public void setHasCoupons(Boolean hasCoupons) {
        this.hasCoupons = hasCoupons;
    }

    public Promotion isGlobalConditions(Boolean isGlobalConditions) {
        this.isGlobalConditions = isGlobalConditions;
        return this;
    }

    /**
     * Indicates if the promotion conditions are global
     *
     * @return isGlobalConditions
     **/
//  @Schema(example = "true", accessMode = Schema.AccessMode.READ_ONLY, description = "Indicates if the promotion conditions are global")
    public Boolean isIsGlobalConditions() {
        return isGlobalConditions;
    }

    public void setIsGlobalConditions(Boolean isGlobalConditions) {
        this.isGlobalConditions = isGlobalConditions;
    }

    public Promotion isGlobalActions(Boolean isGlobalActions) {
        this.isGlobalActions = isGlobalActions;
        return this;
    }

    /**
     * Indicates if the promotion actions are global
     *
     * @return isGlobalActions
     **/
//  @Schema(example = "true", accessMode = Schema.AccessMode.READ_ONLY, description = "Indicates if the promotion actions are global")
    public Boolean isIsGlobalActions() {
        return isGlobalActions;
    }

    public void setIsGlobalActions(Boolean isGlobalActions) {
        this.isGlobalActions = isGlobalActions;
    }

    public Promotion overrideMarginControl(Boolean overrideMarginControl) {
        this.overrideMarginControl = overrideMarginControl;
        return this;
    }

    /**
     * Indicates if margin control for the promotion is overridden
     *
     * @return overrideMarginControl
     **/
//  @Schema(example = "false", description = "Indicates if margin control for the promotion is overridden")
    public Boolean isOverrideMarginControl() {
        return overrideMarginControl;
    }

    public void setOverrideMarginControl(Boolean overrideMarginControl) {
        this.overrideMarginControl = overrideMarginControl;
    }

    public Promotion startDate(Date startDate) {
        this.startDate = startDate;
        return this;
    }

    /**
     * The date that the promotion becomes effective.
     *
     * @return startDate
     **/
//  @Schema(example = "2019-12-23T11:01:39Z", description = "The date that the promotion becomes effective.")

//    @Valid
    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Promotion endDate(Date endDate) {
        this.endDate = endDate;
        return this;
    }

    /**
     * The date that the promotion stops being effective.
     *
     * @return endDate
     **/
//  @Schema(example = "2029-12-23T11:01:39Z", description = "The date that the promotion stops being effective.")

//    @Valid
    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public Promotion panguiCode(String panguiCode) {
        this.panguiCode = panguiCode;
        return this;
    }

    /**
     * Internal Pangui code of the promotion.
     *
     * @return panguiCode
     **/
//  @Schema(example = "318104", description = "Internal Pangui code of the promotion.")
    public String getPanguiCode() {
        return panguiCode;
    }

    public void setPanguiCode(String panguiCode) {
        this.panguiCode = panguiCode;
    }

    public Promotion panguiUserCode(String panguiUserCode) {
        this.panguiUserCode = panguiUserCode;
        return this;
    }

    /**
     * Pangui User Code of the promotion.
     *
     * @return panguiUserCode
     **/
//  @Schema(example = "104200", description = "Pangui User Code of the promotion.")
    public String getPanguiUserCode() {
        return panguiUserCode;
    }

    public void setPanguiUserCode(String panguiUserCode) {
        this.panguiUserCode = panguiUserCode;
    }

    public Promotion panguiSnapshotFile(String panguiSnapshotFile) {
        this.panguiSnapshotFile = panguiSnapshotFile;
        return this;
    }

    /**
     * Name of pangui Snapshot file.
     *
     * @return panguiSnapshotFile
     **/
//  @Schema(example = "parc0001oportunidadunica.xml", description = "Name of pangui Snapshot file.")
    public String getPanguiSnapshotFile() {
        return panguiSnapshotFile;
    }

    public void setPanguiSnapshotFile(String panguiSnapshotFile) {
        this.panguiSnapshotFile = panguiSnapshotFile;
    }

    public Promotion panguiStatus(String panguiStatus) {
        this.panguiStatus = panguiStatus;
        return this;
    }

    /**
     * Status of the promotion in Pangui.
     *
     * @return panguiStatus
     **/
//  @Schema(example = "V", description = "Status of the promotion in Pangui.")
    public String getPanguiStatus() {
        return panguiStatus;
    }

    public void setPanguiStatus(String panguiStatus) {
        this.panguiStatus = panguiStatus;
    }

    public Promotion createdAt(Date createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    /**
     * The date when the resource was created.
     *
     * @return createdAt
     **/
//  @Schema(example = "2019-12-23T11:01:39Z", accessMode = Schema.AccessMode.READ_ONLY, description = "The date when the resource was created.")

//    @Valid
    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Promotion updatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    /**
     * The date when the resource was updated.
     *
     * @return updatedAt
     **/
//  @Schema(example = "2019-12-23T11:01:39Z", accessMode = Schema.AccessMode.READ_ONLY, description = "The date when the resource was updated.")

//    @Valid
    public Date getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Promotion createdBy(String createdBy) {
        this.createdBy = createdBy;
        return this;
    }

    /**
     * The user who created the promotion.
     *
     * @return createdBy
     **/
//  @Schema(example = "example@falabella.cl", accessMode = Schema.AccessMode.READ_ONLY, description = "The user who created the promotion.")
    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public Promotion updatedBy(String updatedBy) {
        this.updatedBy = updatedBy;
        return this;
    }

    /**
     * The user who updated the promotion.
     *
     * @return updatedBy
     **/
//  @Schema(example = "example@falabella.cl", accessMode = Schema.AccessMode.READ_ONLY, description = "The user who updated the promotion.")
    public String getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy;
    }

    public Promotion stackability(Stackability stackability) {
        this.stackability = stackability;
        return this;
    }

    /**
     * Get stackability
     *
     * @return stackability
     **/
//  @Schema(description = "")

//    @Valid
    public Stackability getStackability() {
        return stackability;
    }

    public void setStackability(Stackability stackability) {
        this.stackability = stackability;
    }

    public Promotion conditions(Conditions conditions) {
        this.conditions = conditions;
        return this;
    }

    /**
     * Get conditions
     *
     * @return conditions
     **/
//  @Schema(description = "")

//    @Valid
    public Conditions getConditions() {
        return conditions;
    }

    public void setConditions(Conditions conditions) {
        this.conditions = conditions;
    }

    public Promotion actions(Actions actions) {
        this.actions = actions;
        return this;
    }

    /**
     * Get actions
     *
     * @return actions
     **/
//  @Schema(description = "")

//    @Valid
    public Actions getActions() {
        return actions;
    }

    public void setActions(Actions actions) {
        this.actions = actions;
    }

    public Promotion channel(SingleRule channel) {
        this.channel = channel;
        return this;
    }

    /**
     * Get channel
     *
     * @return channel
     **/
//  @Schema(description = "")

//    @Valid
    public SingleRule getChannel() {
        return channel;
    }

    public void setChannel(SingleRule channel) {
        this.channel = channel;
    }

    public Promotion sellerId(PromotionAttribRule sellerId) {
        this.sellerId = sellerId;
        return this;
    }

    /**
     * Get sellerId
     *
     * @return sellerId
     **/
//  @Schema(description = "")

//    @Valid
    public PromotionAttribRule getSellerId() {
        return sellerId;
    }

    public void setSellerId(PromotionAttribRule sellerId) {
        this.sellerId = sellerId;
    }

    public Promotion sellerName(PromotionAttribRule sellerName) {
        this.sellerName = sellerName;
        return this;
    }

    /**
     * Get sellerName
     *
     * @return sellerName
     **/
//  @Schema(description = "")

//    @Valid
    public PromotionAttribRule getSellerName() {
        return sellerName;
    }

    public void setSellerName(PromotionAttribRule sellerName) {
        this.sellerName = sellerName;
    }

    public Promotion sites(PromotionAttribRule sites) {
        this.sites = sites;
        return this;
    }

    /**
     * Get sites
     *
     * @return sites
     **/
//  @Schema(description = "")

//    @Valid
    public PromotionAttribRule getSites() {
        return sites;
    }

    public void setSites(PromotionAttribRule sites) {
        this.sites = sites;
    }

    public Promotion stores(SingleRule stores) {
        this.stores = stores;
        return this;
    }

    /**
     * Get stores
     *
     * @return stores
     **/
//  @Schema(description = "")

//    @Valid
    public SingleRule getStores() {
        return stores;
    }

    public void setStores(SingleRule stores) {
        this.stores = stores;
    }

    public Promotion customFlags(PromotionAttribRule customFlags) {
        this.customFlags = customFlags;
        return this;
    }

    /**
     * Get customFlags
     *
     * @return customFlags
     **/
//  @Schema(description = "")

//    @Valid
    public PromotionAttribRule getCustomFlags() {
        return customFlags;
    }

    public void setCustomFlags(PromotionAttribRule customFlags) {
        this.customFlags = customFlags;
    }

    public Promotion redemptionLimits(RedemptionLimits redemptionLimits) {
        this.redemptionLimits = redemptionLimits;
        return this;
    }

    /**
     * Get redemptionLimits
     *
     * @return redemptionLimits
     **/
//  @Schema(description = "")

//    @Valid
    public RedemptionLimits getRedemptionLimits() {
        return redemptionLimits;
    }

    public void setRedemptionLimits(RedemptionLimits redemptionLimits) {
        this.redemptionLimits = redemptionLimits;
    }

    public Promotion badge(Badge badge) {
        this.badge = badge;
        return this;
    }

    /**
     * Get badge
     *
     * @return badge
     **/
//  @Schema(description = "")

//    @Valid
    public Badge getBadge() {
        return badge;
    }

    public void setBadge(Badge badge) {
        this.badge = badge;
    }

    public Promotion recurrence(List<Recurrence> recurrence) {
        this.recurrence = recurrence;
        return this;
    }

    public Promotion addRecurrenceItem(Recurrence recurrenceItem) {
        if (this.recurrence == null) {
            this.recurrence = new ArrayList<Recurrence>();
        }
        this.recurrence.add(recurrenceItem);
        return this;
    }

    /**
     * Get recurrence
     *
     * @return recurrence
     **/
//  @Schema(description = "")
//      @Valid
    public List<Recurrence> getRecurrence() {
        return recurrence;
    }

    public void setRecurrence(List<Recurrence> recurrence) {
        this.recurrence = recurrence;
    }

    public Promotion proration(Proration proration) {
        this.proration = proration;
        return this;
    }

    /**
     * Get proration
     *
     * @return proration
     **/
//  @Schema(description = "")

//    @Valid
    public Proration getProration() {
        return proration;
    }

    public void setProration(Proration proration) {
        this.proration = proration;
    }

    public Promotion requesterEmail(String requesterEmail) {
        this.requesterEmail = requesterEmail;
        return this;
    }

    /**
     * The requester email for the promotion.
     *
     * @return requesterEmail
     **/
//  @Schema(example = "example@falabella.cl", description = "The requester email for the promotion.")
    public String getRequesterEmail() {
        return requesterEmail;
    }

    public void setRequesterEmail(String requesterEmail) {
        this.requesterEmail = requesterEmail;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Promotion promotion = (Promotion) o;
        return this.id.equals(promotion.id) &&
                this.tenant.equals(promotion.tenant) &&
                this.code.equals(promotion.code) &&
                this.name.equals(promotion.name) &&
                this.description.equals(promotion.description) &&
                this.state.equals(promotion.state) &&
                this.combinationPromotion.equals(promotion.combinationPromotion) &&
                this.hasCoupons.equals(promotion.hasCoupons) &&
                this.isGlobalConditions.equals(promotion.isGlobalConditions) &&
                this.isGlobalActions.equals(promotion.isGlobalActions) &&
                this.overrideMarginControl.equals(promotion.overrideMarginControl) &&
                this.startDate.equals(promotion.startDate) &&
                this.endDate.equals(promotion.endDate) &&
                this.panguiCode.equals(promotion.panguiCode) &&
                this.panguiUserCode.equals(promotion.panguiUserCode) &&
                this.panguiSnapshotFile.equals(promotion.panguiSnapshotFile) &&
                this.panguiStatus.equals(promotion.panguiStatus) &&
                this.createdAt.equals(promotion.createdAt) &&
                this.updatedAt.equals(promotion.updatedAt) &&
                this.createdBy.equals(promotion.createdBy) &&
                this.updatedBy.equals(promotion.updatedBy) &&
                this.stackability.equals(promotion.stackability) &&
                this.conditions.equals(promotion.conditions) &&
                this.actions.equals(promotion.actions) &&
                this.channel.equals(promotion.channel) &&
                this.sellerId.equals(promotion.sellerId) &&
                this.sellerName.equals(promotion.sellerName) &&
                this.sites.equals(promotion.sites) &&
                this.stores.equals(promotion.stores) &&
                this.customFlags.equals(promotion.customFlags) &&
                this.redemptionLimits.equals(promotion.redemptionLimits) &&
                this.badge.equals(promotion.badge) &&
                this.recurrence.equals(promotion.recurrence) &&
                this.proration.equals(promotion.proration) &&
                this.requesterEmail.equals(promotion.requesterEmail);
    }

    @Override
    public int hashCode() {
//    return Objects.hash(id, tenant, code, name, description, state, combinationPromotion, hasCoupons, isGlobalConditions, isGlobalActions, overrideMarginControl, startDate, endDate, panguiCode, panguiUserCode, panguiSnapshotFile, panguiStatus, createdAt, updatedAt, createdBy, updatedBy, stackability, conditions, actions, channel, sellerId, sellerName, sites, stores, customFlags, redemptionLimits, badge, recurrence, proration, requesterEmail);
        return Arrays.asList(this.id, this.tenant, this.code, this.name, this.description, this.state, this.combinationPromotion,
                this.hasCoupons, this.isGlobalConditions, this.isGlobalActions, this.overrideMarginControl, this.startDate, this.endDate,
                this.panguiCode, this.panguiUserCode, this.panguiSnapshotFile, this.panguiStatus, this.createdAt, this.updatedAt,
                this.createdBy, this.updatedBy, this.stackability, this.conditions, this.actions, this.channel, this.sellerId,
                this.sellerName, this.sites, this.stores, this.customFlags, this.redemptionLimits, this.badge, this.recurrence,
                this.proration, this.requesterEmail).hashCode();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class Promotion {\n");

        sb.append("    id: ").append(toIndentedString(id)).append("\n");
        sb.append("    tenant: ").append(toIndentedString(tenant)).append("\n");
        sb.append("    code: ").append(toIndentedString(code)).append("\n");
        sb.append("    name: ").append(toIndentedString(name)).append("\n");
        sb.append("    description: ").append(toIndentedString(description)).append("\n");
        sb.append("    state: ").append(toIndentedString(state)).append("\n");
        sb.append("    combinationPromotion: ").append(toIndentedString(combinationPromotion)).append("\n");
        sb.append("    hasCoupons: ").append(toIndentedString(hasCoupons)).append("\n");
        sb.append("    isGlobalConditions: ").append(toIndentedString(isGlobalConditions)).append("\n");
        sb.append("    isGlobalActions: ").append(toIndentedString(isGlobalActions)).append("\n");
        sb.append("    overrideMarginControl: ").append(toIndentedString(overrideMarginControl)).append("\n");
        sb.append("    startDate: ").append(toIndentedString(startDate)).append("\n");
        sb.append("    endDate: ").append(toIndentedString(endDate)).append("\n");
        sb.append("    panguiCode: ").append(toIndentedString(panguiCode)).append("\n");
        sb.append("    panguiUserCode: ").append(toIndentedString(panguiUserCode)).append("\n");
        sb.append("    panguiSnapshotFile: ").append(toIndentedString(panguiSnapshotFile)).append("\n");
        sb.append("    panguiStatus: ").append(toIndentedString(panguiStatus)).append("\n");
        sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
        sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
        sb.append("    createdBy: ").append(toIndentedString(createdBy)).append("\n");
        sb.append("    updatedBy: ").append(toIndentedString(updatedBy)).append("\n");
        sb.append("    stackability: ").append(toIndentedString(stackability)).append("\n");
        sb.append("    conditions: ").append(toIndentedString(conditions)).append("\n");
        sb.append("    actions: ").append(toIndentedString(actions)).append("\n");
        sb.append("    channel: ").append(toIndentedString(channel)).append("\n");
        sb.append("    sellerId: ").append(toIndentedString(sellerId)).append("\n");
        sb.append("    sellerName: ").append(toIndentedString(sellerName)).append("\n");
        sb.append("    sites: ").append(toIndentedString(sites)).append("\n");
        sb.append("    stores: ").append(toIndentedString(stores)).append("\n");
        sb.append("    customFlags: ").append(toIndentedString(customFlags)).append("\n");
        sb.append("    redemptionLimits: ").append(toIndentedString(redemptionLimits)).append("\n");
        sb.append("    badge: ").append(toIndentedString(badge)).append("\n");
        sb.append("    recurrence: ").append(toIndentedString(recurrence)).append("\n");
        sb.append("    proration: ").append(toIndentedString(proration)).append("\n");
        sb.append("    requesterEmail: ").append(toIndentedString(requesterEmail)).append("\n");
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
