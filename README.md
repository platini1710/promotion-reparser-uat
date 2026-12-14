# Jarvis Pangui Transformer.

* This service is responsible for transforming jarvis promotions to pangui promotion based and jarvis promotion events.
* It can create or update same promotion in pangui database based on configuration.
* It will also sync back the pangui code to jarvis.
* It can also call pangui to generate partial xml files.

### Links for more details

* [Design](https://confluence.falabella.tech/display/POS/Jarvis+to+Pangui+Parser+Deployment)
* [Sequence Diagram](https://confluence.falabella.tech/display/POS/Sequence+diagram)
* [Test Samples](https://confluence.falabella.tech/display/POS/Promotions+Examples+and+Use+Cases)


### Variables with sample data (TOPE staging)

| variable | value  | 
| -------- | -------- |
| JAVA_HOME | PATH_TO_YOUR_JDK |
| M2_HOME | PATH_TO_MAVEN |
| TOPE_DB_SPF_USERNAME | TOPE_DB_SPF_USERNAME |
| TOPE_DB_SPF_PASSWORD | TOPE_DB_SPF_PASSWORD |
| TOPE_DB_SPF_URL | jdbc:oracle:thin:@DB_IP:PORT:DB_NAME |
| TOPE_DB_SPF_DRIVER | oracle.jdbc.OracleDriver |
| GCP_SUBSCRIPTION_NAME | projects/core-commerce-prod/subscriptions/ promodef-promotion-pangui-subscription |
| GCP_PROJECT | core-commerce-prod |
| GOOGLE_APPLICATION_CREDENTIALS | ./core-commerce-prod.json |
| TOPE_DB_SRX_USERNAME | "" |
| TOPE_DB_SRX_PASSWORD | "" |
| TOPE_DB_SRX_DRIVER | "" |
| TOPE_DB_SRX_URL | "" |
| UPDATE_JARVIS_TOKEN | "" |
| UPDATE_JARVIS_URL | https://www.osmos.services/promotion/definition/v1/promotions/{promotionId}?tenant | {tenantId} |
| GCP_SECRETS_PROJECT | core-commerce-prod |
| TOPE_SOAP_WS_URL | http://10.140.56.68:8180/promotopets/services/GeneraParcialWSImpl |
| ENABLE_DASHBOARD | false |
| DASHBOARD_TOPIC_NAME | projects/falabella-pos-prod/topics/store-promotion-events |
| CAMPAIGN_NAME | TEST-JARVIS-TO-SPF |
| ENABLE_SYSTEM_EVENTS | false |
| USER_CODE | admin |
| PROFILE | stg or prd |
| ENABLE_DUPLICATES_CHECK | true |
| BRAND_MAPPER_URL | https://seller-platforms-staging.osmos.services/business-mapper/mapping/v1/brands/getSellerBrandId/{platformBrandId}?operatorCode | {operatorCode}&sellerChannel | {sellerChannel} |
| SKU_MAPPER_URL | https://seller-platforms-staging.osmos.services/marketplace-jarvis-service/mapping/v1/skus/getSellerSkus?operatorCode | {operatorCode}&sellerChannel | {sellerChannel}&platformSkuId | {platformSkuId} |


##### How to run application locally
* Install Java and Maven
* Set application variables
* Build application using `#mvn clean validate package`
* Run `#java -jar jarvis-pangui-transformer.jar` \
OR \
you can direclty run \
`mvn compile exec:java -Dexec.mainClass=com.falabella.spf.JarvisToSpfApplication` \
(make sure you are vpnm while running applicaition)


