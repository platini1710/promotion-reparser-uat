package com.falabella.spf.services;

import com.falabella.spf.model.jarvis.CustomerSegmentResponse;
import com.falabella.spf.utils.SecretManagerExternalService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class CustomerSegmentRestClientTest {

    @Mock
    private RestTemplate restTemplate;

    @Mock
    private SecretManagerExternalService secretManagerExternalService;

    private CustomerSegmentRestClient client;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        client = new CustomerSegmentRestClient(restTemplate, secretManagerExternalService);
        client.setCustomerSegmentUrl("http://localhost:8089/v1/segments/{segmentId}/customers");
    }

    @Test
    void testGetRutsBySegmentId_Success() throws Exception {
        when(secretManagerExternalService.getCommerceToken("FACO")).thenReturn("Bearer mock-token-123");

        CustomerSegmentResponse mockResponse = new CustomerSegmentResponse("SEG_VIP", Arrays.asList("12345678-9", "98765432-1"));
        when(restTemplate.exchange(
                anyString(),
                eq(HttpMethod.GET),
                any(HttpEntity.class),
                eq(CustomerSegmentResponse.class),
                any(Map.class)
        )).thenReturn(new ResponseEntity<>(mockResponse, HttpStatus.OK));

        List<String> ruts = client.getRutsBySegmentId("SEG_VIP", "FACO", "tenant-1");

        assertNotNull(ruts);
        assertEquals(2, ruts.size());
        assertTrue(ruts.contains("12345678-9"));
        assertTrue(ruts.contains("98765432-1"));
    }

    @Test
    void testGetRutsBySegmentId_NullOrBlankSegment() {
        List<String> rutsNull = client.getRutsBySegmentId(null, "FACO", "tenant-1");
        List<String> rutsBlank = client.getRutsBySegmentId("", "FACO", "tenant-1");

        assertTrue(rutsNull.isEmpty());
        assertTrue(rutsBlank.isEmpty());
        verifyNoInteractions(restTemplate);
    }

    @Test
    void testGetRutsBySegmentId_CacheHit() throws Exception {
        CustomerSegmentResponse mockResponse = new CustomerSegmentResponse("SEG_CACHE", Arrays.asList("11111111-1"));
        when(restTemplate.exchange(
                anyString(),
                eq(HttpMethod.GET),
                any(HttpEntity.class),
                eq(CustomerSegmentResponse.class),
                any(Map.class)
        )).thenReturn(new ResponseEntity<>(mockResponse, HttpStatus.OK));

        // Primera llamada: consulta REST
        List<String> ruts1 = client.getRutsBySegmentId("SEG_CACHE", "FACO", "tenant-1");
        assertEquals(1, ruts1.size());

        // Segunda llamada: debe responder desde caché sin llamar a exchange nuevamente
        List<String> ruts2 = client.getRutsBySegmentId("SEG_CACHE", "FACO", "tenant-1");
        assertEquals(1, ruts2.size());

        verify(restTemplate, times(1)).exchange(
                anyString(),
                eq(HttpMethod.GET),
                any(HttpEntity.class),
                eq(CustomerSegmentResponse.class),
                any(Map.class)
        );
    }
}
