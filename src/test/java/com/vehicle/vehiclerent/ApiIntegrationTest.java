package com.vehicle.vehiclerent;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.core.JdbcTemplate;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        properties = "app.jwt.secret=IntegrationTestSecretKey012345678901234567890")
class ApiIntegrationTest {
    @Autowired Environment environment;
    @Autowired JdbcTemplate jdbc;

    @Test
    void openApiDocumentIsPublicAndServed() throws Exception {
        int port = environment.getProperty("local.server.port", Integer.class);
        var request = HttpRequest.newBuilder(URI.create("http://localhost:" + port + "/v3/api-docs")).GET().build();
        var response = HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());
        assertEquals(200, response.statusCode());
        assertNotNull(response.body());
        assertTrue(response.body().contains("/api/auth/login"));
        assertTrue(response.body().contains("/api/vehicle-allocations"));
        assertTrue(response.body().contains("bearerAuth"));
        assertTrue(response.body().contains("\"securitySchemes\":{\"bearerAuth\":{\"type\":\"http\",\"scheme\":\"bearer\",\"bearerFormat\":\"JWT\"}}"));
        String bearerRequirement = "\"security\":[{\"bearerAuth\":[]}]";
        assertTrue(response.body().contains(bearerRequirement), "Global protected-operation requirement must be emitted");
        assertTrue(response.body().split(java.util.regex.Pattern.quote(bearerRequirement), -1).length - 1 >= 2,
                "The protected /api/auth/me operation must also declare bearerAuth");
        assertTrue(response.body().contains("\"security\":[]"), "Login must remain public in OpenAPI");
    }

    @Test
    void apiRejectsUnauthenticatedTenantRequests() throws Exception {
        int port = environment.getProperty("local.server.port", Integer.class);
        var request = HttpRequest.newBuilder(URI.create("http://localhost:" + port + "/api/companies/current")).GET().build();
        var response = HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString());
        assertEquals(401, response.statusCode());
        assertTrue(response.body().contains("Authentication required"));
    }

    @Test
    void v3SchemaChangesAreInstalledInPostgres() {
        String defaultValue = jdbc.queryForObject("select column_default from information_schema.columns where table_schema='public' and table_name='companies' and column_name='is_active'", String.class);
        String indexDefinition = jdbc.queryForObject("select indexdef from pg_indexes where schemaname='public' and indexname='uq_allocation_booking_active'", String.class);
        Integer oldConstraintCount = jdbc.queryForObject("select count(*) from pg_constraint where conname='uq_allocation_booking'", Integer.class);
        String version = jdbc.queryForObject("select max(version) from flyway_schema_history where success=true", String.class);
        assertEquals("true", defaultValue);
        assertTrue(indexDefinition.toLowerCase().contains("where"));
        assertTrue(indexDefinition.toLowerCase().contains("cancelled"));
        assertEquals(0, oldConstraintCount);
        assertEquals("3", version);
    }
}
