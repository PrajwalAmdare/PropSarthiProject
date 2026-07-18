package com.tushar.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Date;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;

import com.tushar.Model.AreaAdmin;
import com.tushar.Model.PropertySite;
import com.tushar.enumClasses.IsActive;
import com.tushar.repository.AreaAdminRepo;
import com.tushar.repository.PropertySiteRepository;

@SpringBootTest
@AutoConfigureMockMvc
public class PropertySiteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private AreaAdminRepo areaAdminRepo;

    @Autowired
    private PropertySiteRepository propertySiteRepository;

    private String testAmId = "PAM999";
    private long propertyId;

    @BeforeEach
    public void setup() {
        // Ensure test AreaAdmin exists
        Optional<AreaAdmin> adminOpt = areaAdminRepo.findByAmId(testAmId);
        if (!adminOpt.isPresent()) {
            AreaAdmin admin = new AreaAdmin();
            admin.setAmId(testAmId);
            admin.setName("Test Admin");
            admin.setMobile("9999999999");
            admin.setIsActive(IsActive.Y);
            admin.setCreateAt(new Date());
            areaAdminRepo.save(admin);
        }
    }

    @Test
    public void testCreatePropertySitePAM39() throws Exception {
        System.out.println("=== START TEST testCreatePropertySitePAM39 ===");
        Optional<AreaAdmin> adminOpt = areaAdminRepo.findByAmId("PAM39");
        if (adminOpt.isPresent()) {
            System.out.println("PAM39 AreaAdmin exists in database: " + adminOpt.get().getAmId());
        } else {
            System.out.println("PAM39 AreaAdmin DOES NOT exist in database!");
        }

        try {
            String responseStr = mockMvc.perform(multipart("/api/propertieSite/createPropertieSite/PAM39")
                    .param("title", "Test Property PAM39")
                    .param("price", "5000000")
                    .param("location", "Test Location")
                    .param("stateName", "Maharashtra")
                    .param("districtName", "Pune")
                    .param("propertyType", "Residential")
                    .param("constructionStatus", "READY_TO_MOVE")
                    .param("powerBackup", "false")
                    .param("allIncluivePrice", "")
                    .param("priceNegotable", "")
                    .param("taxAndGovChargesExcluded", "")
                    .param("loanFacilityAvailable", "")
                    .param("isOwnProject", "true")
                    .contentType(MediaType.MULTIPART_FORM_DATA))
                    .andReturn().getResponse().getContentAsString();
            System.out.println("RESPONSE FROM API: " + responseStr);
        } catch (Exception e) {
            System.out.println("EXCEPTION ENCOUNTERED:");
            e.printStackTrace();
        }
        System.out.println("=== END TEST testCreatePropertySitePAM39 ===");
    }

    @Test
    public void testPropertyWorkflow() throws Exception {
        // 1. Test POST /save
        String requestJson = "{"
                + "\"propertyType\":\"Plot\","
                + "\"propertyName\":\"Test API Property\","
                + "\"aboutProperty\":\"API Testing description\","
                + "\"propertyAddress\":\"Pune Hinjewadi\","
                + "\"state\":\"Maharashtra\","
                + "\"district\":\"Pune\","
                + "\"taluka\":\"Mulshi\","
                + "\"village\":\"Hinjewadi\","
                + "\"latitude\":\"18.59\","
                + "\"longitude\":\"73.73\","
                + "\"totalPlotArea\":\"2500 sqft\","
                + "\"reraNumber\":\"P52100099999\","
                + "\"amenitiesList\":[\"Garden\",\"Parking\"],"
                + "\"propertyPrice\":3500000.00,"
                + "\"propertyDiscount\":100000.00,"
                + "\"commissionType\":\"Percentage\","
                + "\"commissionValue\":2.5,"
                + "\"agentBenefits\":\"No registration fees\","
                + "\"propertyStatus\":\"Active\","
                + "\"reraStatus\":\"Approved\","
                + "\"pincode\":\"411057\","
                + "\"possessionStatus\":\"Ready to move\","
                + "\"transactionType\":\"New\","
                + "\"furnishing\":\"Unfurnished\","
                + "\"boundaryWall\":\"Yes\","
                + "\"gatedCommunity\":\"Yes\","
                + "\"constructionAge\":\"0-1 years\","
                + "\"facing\":\"West\","
                + "\"overlooking\":\"Garden\","
                + "\"priceNegotiable\":\"Yes\","
                + "\"khataNumber\":\"999/888\","
                + "\"isOwnProject\":true,"
                + "\"numberOfPlots\":5"
                + "}";

        String responseStr = mockMvc.perform(post("/api/propertieSite/save")
                .param("amId", testAmId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("Success"))
                .andExpect(jsonPath("$.propertyId").exists())
                .andReturn().getResponse().getContentAsString();

        // Extract ID
        String idStr = responseStr.split("\"propertyId\":")[1].split(",")[0].trim();
        propertyId = Long.parseLong(idStr);

        // 2. Test POST /uploadLayout
        MockMultipartFile layoutFile = new MockMultipartFile("file", "test_layout.pdf", "application/pdf", "dummy pdf content".getBytes());
        mockMvc.perform(multipart("/api/propertieSite/uploadLayout")
                .file(layoutFile)
                .param("propertyId", String.valueOf(propertyId)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("Success"))
                .andExpect(jsonPath("$.layoutUrl").exists());

        // 3. Test GET /list with filters
        mockMvc.perform(get("/api/propertieSite/list")
                .param("state", "Maharashtra")
                .param("district", "Pune")
                .param("village", "Hinjewadi")
                .param("propertyType", "Plot")
                .param("isOwnProject", "true")
                .param("pageSize", "10")
                .param("pageNumber", "0"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.properties").isArray())
                .andExpect(jsonPath("$.totalElements").value(org.hamcrest.Matchers.greaterThanOrEqualTo(1)));

        // 4. Test GET /details/{propertyId}
        mockMvc.perform(get("/api/propertieSite/details/" + propertyId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.propertyName").value("Test API Property"))
                .andExpect(jsonPath("$.village").value("Hinjewadi"))
                .andExpect(jsonPath("$.propertyPrice").value(3500000.00))
                .andExpect(jsonPath("$.isOwnProject").value(true));

        // Clean up
        propertySiteRepository.deleteById(propertyId);
    }
}
