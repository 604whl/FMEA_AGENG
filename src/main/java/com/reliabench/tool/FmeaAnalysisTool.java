package com.reliabench.tool;

import com.reliabench.dto.request.FmeaAnalysisRequest;
import com.reliabench.dto.response.FmeaAnalysisResponse;
import com.reliabench.service.FmeaAnalysisService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class FmeaAnalysisTool {
    private final FmeaAnalysisService fmeaAnalysisService;
    @Tool(
            name = "fmeaAnalysis",
            description = "执行FMEA故障分析，返回失效模式、原因、后果和建议措施"
    )
    public FmeaAnalysisResponse analyze(String description) {
        return fmeaAnalysisService.analyze(
                new FmeaAnalysisRequest(description)
        );
    }
}