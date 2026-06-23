package com.reliabench.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * FMEA分析结果
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FmeaAnalysisResponse {

    /**
     * 失效模式
     */
    private String failureMode;

    /**
     * 失效原因
     */
    private List<String> causes;

    /**
     * 失效后果
     */
    private List<String> effects;

    /**
     * 建议措施
     */
    private List<String> actions;

}

