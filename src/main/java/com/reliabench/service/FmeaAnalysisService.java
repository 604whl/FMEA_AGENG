package com.reliabench.service;

import com.reliabench.dto.request.FmeaAnalysisRequest;
import com.reliabench.dto.response.FmeaAnalysisResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class FmeaAnalysisService {

    public FmeaAnalysisResponse analyze(FmeaAnalysisRequest request) {

        log.info("开始分析：{}", request.getDescription());

        return FmeaAnalysisResponse.builder()
                .failureMode("振动过大")
                .causes(List.of(
                        "轴承磨损",
                        "转子不平衡",
                        "安装偏心"
                ))
                .effects(List.of(
                        "噪音增加",
                        "寿命下降"
                ))
                .actions(List.of(
                        "更换高寿命轴承",
                        "优化动平衡"
                ))
                .build();

    }

}