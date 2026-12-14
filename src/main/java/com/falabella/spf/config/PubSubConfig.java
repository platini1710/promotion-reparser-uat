package com.falabella.spf.config;


import com.falabella.spf.JarvisToSpfProcessor;
import com.google.cloud.spring.pubsub.core.PubSubTemplate;
import com.google.cloud.spring.pubsub.integration.AckMode;
import com.google.cloud.spring.pubsub.integration.inbound.PubSubMessageSource;
import com.google.cloud.spring.pubsub.integration.outbound.PubSubMessageHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.integration.annotation.InboundChannelAdapter;
import org.springframework.integration.annotation.MessagingGateway;
import org.springframework.integration.annotation.Poller;
import org.springframework.integration.annotation.ServiceActivator;
import org.springframework.integration.core.MessageSource;
import org.springframework.messaging.MessageHandler;

@Configuration
@Profile("!local")
public class PubSubConfig {

    private static final Logger logger = LoggerFactory.getLogger(PubSubConfig.class);

    private String promotionSubscription;
    private String DlSubscription;
    private String dashboardTopic;
    private String dashboardEnabled;
    private JarvisToSpfProcessor jarvisToSpfProcessor;

    @Bean
    @InboundChannelAdapter(channel = "promotionSubscriptionInputChannel", poller = @Poller(fixedDelay = "400"))
    public MessageSource<Object> promotionSubscriptionAdapter(PubSubTemplate pubSubTemplate) {
        PubSubMessageSource messageSource = new PubSubMessageSource(pubSubTemplate, promotionSubscription);
        messageSource.setMaxFetchSize(5);
        messageSource.setAckMode(AckMode.MANUAL);
        messageSource.setPayloadType(String.class);
        return messageSource;
    }

    @Bean
    @ServiceActivator(inputChannel = "promotionSubscriptionInputChannel")
    public MessageHandler promotionSubscriptionMessageReceiver() {
        return message -> {
            try {
                jarvisToSpfProcessor.processPromtion(message);
            } catch (Exception ex) {
                logger.error("on messageReceiver() : {}", ex.getMessage());
            }
        };
    }

    @Bean
    @InboundChannelAdapter(channel = "dlSubscriptionInputChannel", poller = @Poller(fixedDelay = "400"))
    public MessageSource<Object> dlSubscriptionInputChannelAdapter(PubSubTemplate pubSubTemplate) {
        PubSubMessageSource messageSource = new PubSubMessageSource(pubSubTemplate, DlSubscription);
        messageSource.setMaxFetchSize(5);
        messageSource.setAckMode(AckMode.MANUAL);
        messageSource.setPayloadType(String.class);
        return messageSource;
    }

    @Bean
    @ServiceActivator(inputChannel = "dlSubscriptionInputChannel")
    public MessageHandler dlSubscriptionInputChannelMessageReceiver() {
        return message -> {
            try {
                jarvisToSpfProcessor.processDl(message);
            } catch (Exception ex) {
                logger.error("on messageReceiver() : {}", ex.getMessage());
            }
        };
    }

    @Bean
    @ServiceActivator(inputChannel = "pubsubOutputChannel")
    public MessageHandler messageSender(PubSubTemplate pubsubTemplate) {
        return new PubSubMessageHandler(pubsubTemplate, dashboardTopic);
    }

    @MessagingGateway(defaultRequestChannel = "pubsubOutputChannel")
    public interface PubsubOutboundGateway {
        void sendToPubsub(String text);
    }

    @Autowired
    public void setDashboardTopic(@Value("${import.pubsub.dashboard-topic-name}") String dashboardTopic) {
        this.dashboardTopic = dashboardTopic;
    }

    @Autowired
    public void setPromotionSubsubSubscription(@Value("${import.pubsub.promotion-subscription-name}") String promotionSubscription) {
        this.promotionSubscription = promotionSubscription;
    }

    @Autowired
    public void setDlSubscription(@Value("${import.pubsub.dl-subscription-name}") String DlSubscription) {
        this.DlSubscription = DlSubscription;
    }

    @Autowired
    public void setDashboardEnabled(@Value("${import.pubsub.enable-dashboard}") String dashboardEnabled) {
        this.dashboardEnabled = dashboardEnabled;
    }

    public String getDashboardEnabled() {
        return this.dashboardEnabled;
    }

    @Autowired
    public void setEventProcessorService(JarvisToSpfProcessor jarvisToSpfProcessor) {
        this.jarvisToSpfProcessor = jarvisToSpfProcessor;
    }
}