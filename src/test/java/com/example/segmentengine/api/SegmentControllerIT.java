package com.example.segmentengine.api;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class SegmentControllerIT {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void evaluatesSegmentsViaApi() throws Exception {
        String request = """
                {
                  "mode": "DB",
                  "segments": [
                    {
                      "and": [
                        { "field": "age", "op": ">", "value": 25 },
                        { "field": "country", "op": "=", "value": "US" }
                      ]
                    }
                  ]
                }
                """;
        mockMvc.perform(post("/segments/evaluate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(request))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.results[0].matchedUserIdsDb").isArray());
    }
}
