package com.reliabench.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * FMEA分析请求
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FmeaAnalysisRequest {

    /**
     * 用户描述
     */
    private String description;

}