package com.traininginsight.ai;

import com.traininginsight.ai.dto.AiSearchCondition;
import java.util.Locale;
import org.springframework.stereotype.Component;


@Component
public class FakeAiClient implements AiClient {

    @Override
    public AiSearchCondition interpretCourseSearchCondition(String query) {
        String keyword = null;
        String category = null;
        Boolean required = null;
        String targetDepartment = null;
        String targetHireType = null;

        String lowerQuery = query.toLowerCase(Locale.ROOT);

        if (query.contains("신입") || query.contains("신입사원")) {
            targetHireType = "신입";
            category = "온보딩";
        }
        if (query.contains("경력")) {
            targetHireType = "경력";
        }
        if (query.contains("필수")) {
            required = true;
        }
        if (query.contains("선택") || query.contains("자율")) {
            required = false;
        }
        if (query.contains("품질관리팀") || query.contains("품질팀")) {
            targetDepartment = "품질관리팀";
        } else if (query.contains("품질") || query.contains("품질관리")) {
            category = "품질관리";
        }
        if (query.contains("개발팀")) {
            targetDepartment = "개발팀";
        } else if (query.contains("개발")) {
            category = "개발";
        }
        if (query.contains("인사팀")) {
            targetDepartment = "인사팀";
        }
        if (query.contains("영업팀")) {
            targetDepartment = "영업팀";
        }
        if (query.contains("고객응대") || query.contains("고객 응대")
                || query.contains("영업 교육") || query.contains("영업교육")) {
            category = "영업";
        }
        if (query.contains("경영지원팀") || query.contains("경영지원") || query.contains("경영팀")) {
            targetDepartment = "경영지원팀";
        }
        if (query.contains("윤리") || query.contains("윤리경영") || query.contains("준법") || query.contains("컴플라이언스")) {
            keyword = "윤리";
            category = "준법교육";
        }
        if (query.contains("산업안전") || query.contains("안전보건")) {
            keyword = "산업안전";
            category = "법정교육";
        }
        if (query.contains("법정")) {
            category = "법정교육";
        }
        if (lowerQuery.contains("ai") || query.contains("자동화")) {
            category = "AI";
            keyword = "AI";
        }
        if (query.contains("데이터") || query.contains("분석")) {
            category = "데이터";
            keyword = "데이터";
        }
        if (query.contains("리더십") || query.contains("관리자")) {
            category = "리더십";
        }
        if (query.contains("협업") || query.contains("커뮤니케이션") || query.contains("소통")) {
            category = "조직문화";
        }
        if (lowerQuery.contains("esg") || query.contains("지속가능")) {
            category = "ESG";
        }
        if (query.contains("식품안전")) {
            keyword = "식품안전";
            category = "품질관리";
        }
        if (query.contains("개인정보") || query.contains("보호")) {
            keyword = "개인정보";
        }
        if (query.contains("보안코딩") || query.contains("보안 코딩")) {
            targetDepartment = "개발팀";
            category = "개발";
        }
        if (query.contains("온보딩")) {
            category = "온보딩";
            keyword = "온보딩";
        }

        if (keyword == null && category == null && required == null && targetDepartment == null && targetHireType == null) {
            keyword = isGenericCourseRequest(query) ? null : query;
        }

        return new AiSearchCondition(keyword, category, required, targetDepartment, targetHireType);
    }

    private boolean isGenericCourseRequest(String query) {
        String normalizedQuery = query.replaceAll("\\s+", "");
        return normalizedQuery.matches(
                "(전체|모든)?교육(과정)?(만)?(목록)?(을|를)?"
                        + "(찾아줘|보여줘|알려줘|추천해줘|검색해줘|조회해줘|"
                        + "찾아주세요|보여주세요|알려주세요|추천해주세요|검색해주세요|조회해주세요)?[.!?]?"
        );
    }
}
