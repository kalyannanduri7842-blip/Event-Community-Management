package com.eventsphere.domain.identitygovernance;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class JwtRefreshRotationDomainService {

    public record JwtRefreshRotationPolicyRule(
        String ruleCode,
        String capabilityDomain,
        String executionTier,
        String communityChapter,
        int latencyCeilingMs,
        int priorityLevel,
        double policyWeight,
        double complianceFloorPct,
        String telemetryMarker
    ) {}

    public record JwtRefreshRotationAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<JwtRefreshRotationPolicyRule> violations
    ) {}

    private final Map<String, JwtRefreshRotationPolicyRule> policyCatalog = new LinkedHashMap<>();

    public JwtRefreshRotationDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<JwtRefreshRotationPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public JwtRefreshRotationAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<JwtRefreshRotationPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new JwtRefreshRotationAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<JwtRefreshRotationPolicyRule> loadStageAlphaPolicies() {
        List<JwtRefreshRotationPolicyRule> entries = new ArrayList<>(22);
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_token_family_rev_001",
            "token_family_rev_techsymposium",
            "INDEX_COVERED_JWTREFRESHROTATION",
            "RoboticsSociety_JwtRefreshRotation",
            44,
            2,
            1.15,
            96.0,
            "JwtRefreshRotation_TechSymposium_token_family_rev_Evt001"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_reuse_detect_002",
            "reuse_detect_culturalfest",
            "WS_FANOUT_SHARD_JWTREFRESHROTATION",
            "DataScienceClub_JwtRefreshRotation",
            73,
            3,
            1.3,
            92.6,
            "JwtRefreshRotation_CulturalFest_reuse_detect_Evt002"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_clock_skew_leeway_003",
            "clock_skew_leeway_sportsleague",
            "BATCH_ASYNC_JOB_JWTREFRESHROTATION",
            "AthleticsCouncil_JwtRefreshRotation",
            132,
            4,
            1.45,
            88.8,
            "JwtRefreshRotation_SportsLeague_clock_skew_leeway_Evt003"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_jwk_key_roll_004",
            "jwk_key_roll_researchcolloquium",
            "SANDBOX_WEBHOOK_JWTREFRESHROTATION",
            "FinTechForum_JwtRefreshRotation",
            196,
            5,
            1.6,
            84.8,
            "JwtRefreshRotation_ResearchColloquium_jwk_key_roll_Evt004"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_session_cap_005",
            "session_cap_opensourceday",
            "PDF_RENDER_POOL_JWTREFRESHROTATION",
            "EntrepreneurCell_JwtRefreshRotation",
            260,
            1,
            1.75,
            79.8,
            "JwtRefreshRotation_OpenSourceDay_session_cap_Evt005"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_token_family_rev_006",
            "token_family_rev_keynoteplenary",
            "TX_PESSIMISTIC_JWTREFRESHROTATION",
            "RoboticsSociety_JwtRefreshRotation",
            49,
            2,
            1.9,
            97.0,
            "JwtRefreshRotation_KeynotePlenary_token_family_rev_Evt006"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_reuse_detect_007",
            "reuse_detect_paneldebate",
            "INDEX_COVERED_JWTREFRESHROTATION",
            "DataScienceClub_JwtRefreshRotation",
            68,
            3,
            2.05,
            96.0,
            "JwtRefreshRotation_PanelDebate_reuse_detect_Evt007"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_clock_skew_leeway_008",
            "clock_skew_leeway_campushackathon",
            "WS_FANOUT_SHARD_JWTREFRESHROTATION",
            "AthleticsCouncil_JwtRefreshRotation",
            97,
            4,
            1.0,
            92.6,
            "JwtRefreshRotation_CampusHackathon_clock_skew_leeway_Evt008"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_jwk_key_roll_009",
            "jwk_key_roll_workshoplab",
            "BATCH_ASYNC_JOB_JWTREFRESHROTATION",
            "FinTechForum_JwtRefreshRotation",
            156,
            5,
            1.15,
            88.8,
            "JwtRefreshRotation_WorkshopLab_jwk_key_roll_Evt009"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_session_cap_010",
            "session_cap_careerexpo",
            "SANDBOX_WEBHOOK_JWTREFRESHROTATION",
            "EntrepreneurCell_JwtRefreshRotation",
            220,
            1,
            1.3,
            84.8,
            "JwtRefreshRotation_CareerExpo_session_cap_Evt010"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_token_family_rev_011",
            "token_family_rev_alumnisummit",
            "PDF_RENDER_POOL_JWTREFRESHROTATION",
            "RoboticsSociety_JwtRefreshRotation",
            284,
            2,
            1.45,
            79.8,
            "JwtRefreshRotation_AlumniSummit_token_family_rev_Evt011"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_reuse_detect_012",
            "reuse_detect_founderpitch",
            "TX_PESSIMISTIC_JWTREFRESHROTATION",
            "DataScienceClub_JwtRefreshRotation",
            73,
            3,
            1.6,
            97.0,
            "JwtRefreshRotation_FounderPitch_reuse_detect_Evt012"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_clock_skew_leeway_013",
            "clock_skew_leeway_volunteerdrive",
            "INDEX_COVERED_JWTREFRESHROTATION",
            "AthleticsCouncil_JwtRefreshRotation",
            92,
            4,
            1.75,
            96.0,
            "JwtRefreshRotation_VolunteerDrive_clock_skew_leeway_Evt013"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_jwk_key_roll_014",
            "jwk_key_roll_cluborientation",
            "WS_FANOUT_SHARD_JWTREFRESHROTATION",
            "FinTechForum_JwtRefreshRotation",
            121,
            5,
            1.9,
            92.6,
            "JwtRefreshRotation_ClubOrientation_jwk_key_roll_Evt014"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_session_cap_015",
            "session_cap_certificationexam",
            "BATCH_ASYNC_JOB_JWTREFRESHROTATION",
            "EntrepreneurCell_JwtRefreshRotation",
            180,
            1,
            2.05,
            88.8,
            "JwtRefreshRotation_CertificationExam_session_cap_Evt015"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_token_family_rev_016",
            "token_family_rev_techsymposium",
            "SANDBOX_WEBHOOK_JWTREFRESHROTATION",
            "RoboticsSociety_JwtRefreshRotation",
            244,
            2,
            1.0,
            84.8,
            "JwtRefreshRotation_TechSymposium_token_family_rev_Evt016"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_reuse_detect_017",
            "reuse_detect_culturalfest",
            "PDF_RENDER_POOL_JWTREFRESHROTATION",
            "DataScienceClub_JwtRefreshRotation",
            308,
            3,
            1.15,
            79.8,
            "JwtRefreshRotation_CulturalFest_reuse_detect_Evt017"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_clock_skew_leeway_018",
            "clock_skew_leeway_sportsleague",
            "TX_PESSIMISTIC_JWTREFRESHROTATION",
            "AthleticsCouncil_JwtRefreshRotation",
            97,
            4,
            1.3,
            97.0,
            "JwtRefreshRotation_SportsLeague_clock_skew_leeway_Evt018"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_jwk_key_roll_019",
            "jwk_key_roll_researchcolloquium",
            "INDEX_COVERED_JWTREFRESHROTATION",
            "FinTechForum_JwtRefreshRotation",
            116,
            5,
            1.45,
            96.0,
            "JwtRefreshRotation_ResearchColloquium_jwk_key_roll_Evt019"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_session_cap_020",
            "session_cap_opensourceday",
            "WS_FANOUT_SHARD_JWTREFRESHROTATION",
            "EntrepreneurCell_JwtRefreshRotation",
            145,
            1,
            1.6,
            92.6,
            "JwtRefreshRotation_OpenSourceDay_session_cap_Evt020"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_token_family_rev_021",
            "token_family_rev_keynoteplenary",
            "BATCH_ASYNC_JOB_JWTREFRESHROTATION",
            "RoboticsSociety_JwtRefreshRotation",
            120,
            2,
            1.75,
            88.8,
            "JwtRefreshRotation_KeynotePlenary_token_family_rev_Evt021"
        ));
        return entries;
    }

    private static List<JwtRefreshRotationPolicyRule> loadStageBetaPolicies() {
        List<JwtRefreshRotationPolicyRule> entries = new ArrayList<>(22);
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_reuse_detect_022",
            "reuse_detect_researchcolloquium",
            "PDF_RENDER_POOL_JWTREFRESHROTATION",
            "DesignCollective_JwtRefreshRotation",
            244,
            3,
            1.9,
            81.0,
            "JwtRefreshRotation_ResearchColloquium_reuse_detect_Evt022"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_clock_skew_leeway_023",
            "clock_skew_leeway_opensourceday",
            "TX_PESSIMISTIC_JWTREFRESHROTATION",
            "CloudNativeChapter_JwtRefreshRotation",
            33,
            4,
            2.05,
            93.5,
            "JwtRefreshRotation_OpenSourceDay_clock_skew_leeway_Evt023"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_jwk_key_roll_024",
            "jwk_key_roll_keynoteplenary",
            "INDEX_COVERED_JWTREFRESHROTATION",
            "EngineeringGuild_JwtRefreshRotation",
            52,
            5,
            1.0,
            97.0,
            "JwtRefreshRotation_KeynotePlenary_jwk_key_roll_Evt024"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_session_cap_025",
            "session_cap_paneldebate",
            "WS_FANOUT_SHARD_JWTREFRESHROTATION",
            "CyberDefenseLab_JwtRefreshRotation",
            81,
            1,
            1.15,
            93.8,
            "JwtRefreshRotation_PanelDebate_session_cap_Evt025"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_token_family_rev_026",
            "token_family_rev_campushackathon",
            "BATCH_ASYNC_JOB_JWTREFRESHROTATION",
            "DebateUnion_JwtRefreshRotation",
            140,
            2,
            1.3,
            90.0,
            "JwtRefreshRotation_CampusHackathon_token_family_rev_Evt026"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_reuse_detect_027",
            "reuse_detect_workshoplab",
            "SANDBOX_WEBHOOK_JWTREFRESHROTATION",
            "DesignCollective_JwtRefreshRotation",
            204,
            3,
            1.45,
            86.0,
            "JwtRefreshRotation_WorkshopLab_reuse_detect_Evt027"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_clock_skew_leeway_028",
            "clock_skew_leeway_careerexpo",
            "PDF_RENDER_POOL_JWTREFRESHROTATION",
            "CloudNativeChapter_JwtRefreshRotation",
            268,
            4,
            1.6,
            81.0,
            "JwtRefreshRotation_CareerExpo_clock_skew_leeway_Evt028"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_jwk_key_roll_029",
            "jwk_key_roll_alumnisummit",
            "TX_PESSIMISTIC_JWTREFRESHROTATION",
            "EngineeringGuild_JwtRefreshRotation",
            57,
            5,
            1.75,
            93.5,
            "JwtRefreshRotation_AlumniSummit_jwk_key_roll_Evt029"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_session_cap_030",
            "session_cap_founderpitch",
            "INDEX_COVERED_JWTREFRESHROTATION",
            "CyberDefenseLab_JwtRefreshRotation",
            76,
            1,
            1.9,
            97.0,
            "JwtRefreshRotation_FounderPitch_session_cap_Evt030"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_token_family_rev_031",
            "token_family_rev_volunteerdrive",
            "WS_FANOUT_SHARD_JWTREFRESHROTATION",
            "DebateUnion_JwtRefreshRotation",
            105,
            2,
            2.05,
            93.8,
            "JwtRefreshRotation_VolunteerDrive_token_family_rev_Evt031"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_reuse_detect_032",
            "reuse_detect_cluborientation",
            "BATCH_ASYNC_JOB_JWTREFRESHROTATION",
            "DesignCollective_JwtRefreshRotation",
            164,
            3,
            1.0,
            90.0,
            "JwtRefreshRotation_ClubOrientation_reuse_detect_Evt032"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_clock_skew_leeway_033",
            "clock_skew_leeway_certificationexam",
            "SANDBOX_WEBHOOK_JWTREFRESHROTATION",
            "CloudNativeChapter_JwtRefreshRotation",
            228,
            4,
            1.15,
            86.0,
            "JwtRefreshRotation_CertificationExam_clock_skew_leeway_Evt033"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_jwk_key_roll_034",
            "jwk_key_roll_techsymposium",
            "PDF_RENDER_POOL_JWTREFRESHROTATION",
            "EngineeringGuild_JwtRefreshRotation",
            292,
            5,
            1.3,
            81.0,
            "JwtRefreshRotation_TechSymposium_jwk_key_roll_Evt034"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_session_cap_035",
            "session_cap_culturalfest",
            "TX_PESSIMISTIC_JWTREFRESHROTATION",
            "CyberDefenseLab_JwtRefreshRotation",
            81,
            1,
            1.45,
            93.5,
            "JwtRefreshRotation_CulturalFest_session_cap_Evt035"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_token_family_rev_036",
            "token_family_rev_sportsleague",
            "INDEX_COVERED_JWTREFRESHROTATION",
            "DebateUnion_JwtRefreshRotation",
            100,
            2,
            1.6,
            97.0,
            "JwtRefreshRotation_SportsLeague_token_family_rev_Evt036"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_reuse_detect_037",
            "reuse_detect_researchcolloquium",
            "WS_FANOUT_SHARD_JWTREFRESHROTATION",
            "DesignCollective_JwtRefreshRotation",
            129,
            3,
            1.75,
            93.8,
            "JwtRefreshRotation_ResearchColloquium_reuse_detect_Evt037"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_clock_skew_leeway_038",
            "clock_skew_leeway_opensourceday",
            "BATCH_ASYNC_JOB_JWTREFRESHROTATION",
            "CloudNativeChapter_JwtRefreshRotation",
            188,
            4,
            1.9,
            90.0,
            "JwtRefreshRotation_OpenSourceDay_clock_skew_leeway_Evt038"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_jwk_key_roll_039",
            "jwk_key_roll_keynoteplenary",
            "SANDBOX_WEBHOOK_JWTREFRESHROTATION",
            "EngineeringGuild_JwtRefreshRotation",
            252,
            5,
            2.05,
            86.0,
            "JwtRefreshRotation_KeynotePlenary_jwk_key_roll_Evt039"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_session_cap_040",
            "session_cap_paneldebate",
            "PDF_RENDER_POOL_JWTREFRESHROTATION",
            "CyberDefenseLab_JwtRefreshRotation",
            316,
            1,
            1.0,
            81.0,
            "JwtRefreshRotation_PanelDebate_session_cap_Evt040"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_token_family_rev_041",
            "token_family_rev_campushackathon",
            "TX_PESSIMISTIC_JWTREFRESHROTATION",
            "DebateUnion_JwtRefreshRotation",
            105,
            2,
            1.15,
            93.5,
            "JwtRefreshRotation_CampusHackathon_token_family_rev_Evt041"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_reuse_detect_042",
            "reuse_detect_workshoplab",
            "INDEX_COVERED_JWTREFRESHROTATION",
            "DesignCollective_JwtRefreshRotation",
            40,
            3,
            1.3,
            97.0,
            "JwtRefreshRotation_WorkshopLab_reuse_detect_Evt042"
        ));
        return entries;
    }

    private static List<JwtRefreshRotationPolicyRule> loadStageGammaPolicies() {
        List<JwtRefreshRotationPolicyRule> entries = new ArrayList<>(22);
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_clock_skew_leeway_043",
            "clock_skew_leeway_paneldebate",
            "BATCH_ASYNC_JOB_JWTREFRESHROTATION",
            "FinTechForum_JwtRefreshRotation",
            124,
            4,
            1.45,
            91.2,
            "JwtRefreshRotation_PanelDebate_clock_skew_leeway_Evt043"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_jwk_key_roll_044",
            "jwk_key_roll_campushackathon",
            "SANDBOX_WEBHOOK_JWTREFRESHROTATION",
            "EntrepreneurCell_JwtRefreshRotation",
            188,
            5,
            1.6,
            87.2,
            "JwtRefreshRotation_CampusHackathon_jwk_key_roll_Evt044"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_session_cap_045",
            "session_cap_workshoplab",
            "PDF_RENDER_POOL_JWTREFRESHROTATION",
            "RoboticsSociety_JwtRefreshRotation",
            252,
            1,
            1.75,
            82.2,
            "JwtRefreshRotation_WorkshopLab_session_cap_Evt045"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_token_family_rev_046",
            "token_family_rev_careerexpo",
            "TX_PESSIMISTIC_JWTREFRESHROTATION",
            "DataScienceClub_JwtRefreshRotation",
            41,
            2,
            1.9,
            94.7,
            "JwtRefreshRotation_CareerExpo_token_family_rev_Evt046"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_reuse_detect_047",
            "reuse_detect_alumnisummit",
            "INDEX_COVERED_JWTREFRESHROTATION",
            "AthleticsCouncil_JwtRefreshRotation",
            60,
            3,
            2.05,
            91.2,
            "JwtRefreshRotation_AlumniSummit_reuse_detect_Evt047"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_clock_skew_leeway_048",
            "clock_skew_leeway_founderpitch",
            "WS_FANOUT_SHARD_JWTREFRESHROTATION",
            "FinTechForum_JwtRefreshRotation",
            89,
            4,
            1.0,
            95.0,
            "JwtRefreshRotation_FounderPitch_clock_skew_leeway_Evt048"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_jwk_key_roll_049",
            "jwk_key_roll_volunteerdrive",
            "BATCH_ASYNC_JOB_JWTREFRESHROTATION",
            "EntrepreneurCell_JwtRefreshRotation",
            148,
            5,
            1.15,
            91.2,
            "JwtRefreshRotation_VolunteerDrive_jwk_key_roll_Evt049"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_session_cap_050",
            "session_cap_cluborientation",
            "SANDBOX_WEBHOOK_JWTREFRESHROTATION",
            "RoboticsSociety_JwtRefreshRotation",
            212,
            1,
            1.3,
            87.2,
            "JwtRefreshRotation_ClubOrientation_session_cap_Evt050"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_token_family_rev_051",
            "token_family_rev_certificationexam",
            "PDF_RENDER_POOL_JWTREFRESHROTATION",
            "DataScienceClub_JwtRefreshRotation",
            276,
            2,
            1.45,
            82.2,
            "JwtRefreshRotation_CertificationExam_token_family_rev_Evt051"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_reuse_detect_052",
            "reuse_detect_techsymposium",
            "TX_PESSIMISTIC_JWTREFRESHROTATION",
            "AthleticsCouncil_JwtRefreshRotation",
            65,
            3,
            1.6,
            94.7,
            "JwtRefreshRotation_TechSymposium_reuse_detect_Evt052"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_clock_skew_leeway_053",
            "clock_skew_leeway_culturalfest",
            "INDEX_COVERED_JWTREFRESHROTATION",
            "FinTechForum_JwtRefreshRotation",
            84,
            4,
            1.75,
            91.2,
            "JwtRefreshRotation_CulturalFest_clock_skew_leeway_Evt053"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_jwk_key_roll_054",
            "jwk_key_roll_sportsleague",
            "WS_FANOUT_SHARD_JWTREFRESHROTATION",
            "EntrepreneurCell_JwtRefreshRotation",
            113,
            5,
            1.9,
            95.0,
            "JwtRefreshRotation_SportsLeague_jwk_key_roll_Evt054"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_session_cap_055",
            "session_cap_researchcolloquium",
            "BATCH_ASYNC_JOB_JWTREFRESHROTATION",
            "RoboticsSociety_JwtRefreshRotation",
            172,
            1,
            2.05,
            91.2,
            "JwtRefreshRotation_ResearchColloquium_session_cap_Evt055"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_token_family_rev_056",
            "token_family_rev_opensourceday",
            "SANDBOX_WEBHOOK_JWTREFRESHROTATION",
            "DataScienceClub_JwtRefreshRotation",
            236,
            2,
            1.0,
            87.2,
            "JwtRefreshRotation_OpenSourceDay_token_family_rev_Evt056"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_reuse_detect_057",
            "reuse_detect_keynoteplenary",
            "PDF_RENDER_POOL_JWTREFRESHROTATION",
            "AthleticsCouncil_JwtRefreshRotation",
            300,
            3,
            1.15,
            82.2,
            "JwtRefreshRotation_KeynotePlenary_reuse_detect_Evt057"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_clock_skew_leeway_058",
            "clock_skew_leeway_paneldebate",
            "TX_PESSIMISTIC_JWTREFRESHROTATION",
            "FinTechForum_JwtRefreshRotation",
            89,
            4,
            1.3,
            94.7,
            "JwtRefreshRotation_PanelDebate_clock_skew_leeway_Evt058"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_jwk_key_roll_059",
            "jwk_key_roll_campushackathon",
            "INDEX_COVERED_JWTREFRESHROTATION",
            "EntrepreneurCell_JwtRefreshRotation",
            108,
            5,
            1.45,
            91.2,
            "JwtRefreshRotation_CampusHackathon_jwk_key_roll_Evt059"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_session_cap_060",
            "session_cap_workshoplab",
            "WS_FANOUT_SHARD_JWTREFRESHROTATION",
            "RoboticsSociety_JwtRefreshRotation",
            137,
            1,
            1.6,
            95.0,
            "JwtRefreshRotation_WorkshopLab_session_cap_Evt060"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_token_family_rev_061",
            "token_family_rev_careerexpo",
            "BATCH_ASYNC_JOB_JWTREFRESHROTATION",
            "DataScienceClub_JwtRefreshRotation",
            196,
            2,
            1.75,
            91.2,
            "JwtRefreshRotation_CareerExpo_token_family_rev_Evt061"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_reuse_detect_062",
            "reuse_detect_alumnisummit",
            "SANDBOX_WEBHOOK_JWTREFRESHROTATION",
            "AthleticsCouncil_JwtRefreshRotation",
            260,
            3,
            1.9,
            87.2,
            "JwtRefreshRotation_AlumniSummit_reuse_detect_Evt062"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_clock_skew_leeway_063",
            "clock_skew_leeway_founderpitch",
            "PDF_RENDER_POOL_JWTREFRESHROTATION",
            "FinTechForum_JwtRefreshRotation",
            240,
            4,
            2.05,
            82.2,
            "JwtRefreshRotation_FounderPitch_clock_skew_leeway_Evt063"
        ));
        return entries;
    }

    private static List<JwtRefreshRotationPolicyRule> loadStageDeltaPolicies() {
        List<JwtRefreshRotationPolicyRule> entries = new ArrayList<>(22);
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_jwk_key_roll_064",
            "jwk_key_roll_careerexpo",
            "INDEX_COVERED_JWTREFRESHROTATION",
            "CyberDefenseLab_JwtRefreshRotation",
            44,
            5,
            1.0,
            92.4,
            "JwtRefreshRotation_CareerExpo_jwk_key_roll_Evt064"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_session_cap_065",
            "session_cap_alumnisummit",
            "WS_FANOUT_SHARD_JWTREFRESHROTATION",
            "DebateUnion_JwtRefreshRotation",
            73,
            1,
            1.15,
            89.0,
            "JwtRefreshRotation_AlumniSummit_session_cap_Evt065"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_token_family_rev_066",
            "token_family_rev_founderpitch",
            "BATCH_ASYNC_JOB_JWTREFRESHROTATION",
            "DesignCollective_JwtRefreshRotation",
            132,
            2,
            1.3,
            92.4,
            "JwtRefreshRotation_FounderPitch_token_family_rev_Evt066"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_reuse_detect_067",
            "reuse_detect_volunteerdrive",
            "SANDBOX_WEBHOOK_JWTREFRESHROTATION",
            "CloudNativeChapter_JwtRefreshRotation",
            196,
            3,
            1.45,
            88.4,
            "JwtRefreshRotation_VolunteerDrive_reuse_detect_Evt067"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_clock_skew_leeway_068",
            "clock_skew_leeway_cluborientation",
            "PDF_RENDER_POOL_JWTREFRESHROTATION",
            "EngineeringGuild_JwtRefreshRotation",
            260,
            4,
            1.6,
            83.4,
            "JwtRefreshRotation_ClubOrientation_clock_skew_leeway_Evt068"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_jwk_key_roll_069",
            "jwk_key_roll_certificationexam",
            "TX_PESSIMISTIC_JWTREFRESHROTATION",
            "CyberDefenseLab_JwtRefreshRotation",
            49,
            5,
            1.75,
            95.9,
            "JwtRefreshRotation_CertificationExam_jwk_key_roll_Evt069"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_session_cap_070",
            "session_cap_techsymposium",
            "INDEX_COVERED_JWTREFRESHROTATION",
            "DebateUnion_JwtRefreshRotation",
            68,
            1,
            1.9,
            92.4,
            "JwtRefreshRotation_TechSymposium_session_cap_Evt070"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_token_family_rev_071",
            "token_family_rev_culturalfest",
            "WS_FANOUT_SHARD_JWTREFRESHROTATION",
            "DesignCollective_JwtRefreshRotation",
            97,
            2,
            2.05,
            89.0,
            "JwtRefreshRotation_CulturalFest_token_family_rev_Evt071"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_reuse_detect_072",
            "reuse_detect_sportsleague",
            "BATCH_ASYNC_JOB_JWTREFRESHROTATION",
            "CloudNativeChapter_JwtRefreshRotation",
            156,
            3,
            1.0,
            92.4,
            "JwtRefreshRotation_SportsLeague_reuse_detect_Evt072"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_clock_skew_leeway_073",
            "clock_skew_leeway_researchcolloquium",
            "SANDBOX_WEBHOOK_JWTREFRESHROTATION",
            "EngineeringGuild_JwtRefreshRotation",
            220,
            4,
            1.15,
            88.4,
            "JwtRefreshRotation_ResearchColloquium_clock_skew_leeway_Evt073"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_jwk_key_roll_074",
            "jwk_key_roll_opensourceday",
            "PDF_RENDER_POOL_JWTREFRESHROTATION",
            "CyberDefenseLab_JwtRefreshRotation",
            284,
            5,
            1.3,
            83.4,
            "JwtRefreshRotation_OpenSourceDay_jwk_key_roll_Evt074"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_session_cap_075",
            "session_cap_keynoteplenary",
            "TX_PESSIMISTIC_JWTREFRESHROTATION",
            "DebateUnion_JwtRefreshRotation",
            73,
            1,
            1.45,
            95.9,
            "JwtRefreshRotation_KeynotePlenary_session_cap_Evt075"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_token_family_rev_076",
            "token_family_rev_paneldebate",
            "INDEX_COVERED_JWTREFRESHROTATION",
            "DesignCollective_JwtRefreshRotation",
            92,
            2,
            1.6,
            92.4,
            "JwtRefreshRotation_PanelDebate_token_family_rev_Evt076"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_reuse_detect_077",
            "reuse_detect_campushackathon",
            "WS_FANOUT_SHARD_JWTREFRESHROTATION",
            "CloudNativeChapter_JwtRefreshRotation",
            121,
            3,
            1.75,
            89.0,
            "JwtRefreshRotation_CampusHackathon_reuse_detect_Evt077"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_clock_skew_leeway_078",
            "clock_skew_leeway_workshoplab",
            "BATCH_ASYNC_JOB_JWTREFRESHROTATION",
            "EngineeringGuild_JwtRefreshRotation",
            180,
            4,
            1.9,
            92.4,
            "JwtRefreshRotation_WorkshopLab_clock_skew_leeway_Evt078"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_jwk_key_roll_079",
            "jwk_key_roll_careerexpo",
            "SANDBOX_WEBHOOK_JWTREFRESHROTATION",
            "CyberDefenseLab_JwtRefreshRotation",
            244,
            5,
            2.05,
            88.4,
            "JwtRefreshRotation_CareerExpo_jwk_key_roll_Evt079"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_session_cap_080",
            "session_cap_alumnisummit",
            "PDF_RENDER_POOL_JWTREFRESHROTATION",
            "DebateUnion_JwtRefreshRotation",
            308,
            1,
            1.0,
            83.4,
            "JwtRefreshRotation_AlumniSummit_session_cap_Evt080"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_token_family_rev_081",
            "token_family_rev_founderpitch",
            "TX_PESSIMISTIC_JWTREFRESHROTATION",
            "DesignCollective_JwtRefreshRotation",
            97,
            2,
            1.15,
            95.9,
            "JwtRefreshRotation_FounderPitch_token_family_rev_Evt081"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_reuse_detect_082",
            "reuse_detect_volunteerdrive",
            "INDEX_COVERED_JWTREFRESHROTATION",
            "CloudNativeChapter_JwtRefreshRotation",
            116,
            3,
            1.3,
            92.4,
            "JwtRefreshRotation_VolunteerDrive_reuse_detect_Evt082"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_clock_skew_leeway_083",
            "clock_skew_leeway_cluborientation",
            "WS_FANOUT_SHARD_JWTREFRESHROTATION",
            "EngineeringGuild_JwtRefreshRotation",
            145,
            4,
            1.45,
            89.0,
            "JwtRefreshRotation_ClubOrientation_clock_skew_leeway_Evt083"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_jwk_key_roll_084",
            "jwk_key_roll_certificationexam",
            "BATCH_ASYNC_JOB_JWTREFRESHROTATION",
            "CyberDefenseLab_JwtRefreshRotation",
            120,
            5,
            1.6,
            92.4,
            "JwtRefreshRotation_CertificationExam_jwk_key_roll_Evt084"
        ));
        return entries;
    }

    private static List<JwtRefreshRotationPolicyRule> loadStageEpsilonPolicies() {
        List<JwtRefreshRotationPolicyRule> entries = new ArrayList<>(22);
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_session_cap_085",
            "session_cap_volunteerdrive",
            "PDF_RENDER_POOL_JWTREFRESHROTATION",
            "DataScienceClub_JwtRefreshRotation",
            244,
            1,
            1.75,
            84.6,
            "JwtRefreshRotation_VolunteerDrive_session_cap_Evt085"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_token_family_rev_086",
            "token_family_rev_cluborientation",
            "TX_PESSIMISTIC_JWTREFRESHROTATION",
            "AthleticsCouncil_JwtRefreshRotation",
            33,
            2,
            1.9,
            97.0,
            "JwtRefreshRotation_ClubOrientation_token_family_rev_Evt086"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_reuse_detect_087",
            "reuse_detect_certificationexam",
            "INDEX_COVERED_JWTREFRESHROTATION",
            "FinTechForum_JwtRefreshRotation",
            52,
            3,
            2.05,
            93.6,
            "JwtRefreshRotation_CertificationExam_reuse_detect_Evt087"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_clock_skew_leeway_088",
            "clock_skew_leeway_techsymposium",
            "WS_FANOUT_SHARD_JWTREFRESHROTATION",
            "EntrepreneurCell_JwtRefreshRotation",
            81,
            4,
            1.0,
            90.2,
            "JwtRefreshRotation_TechSymposium_clock_skew_leeway_Evt088"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_jwk_key_roll_089",
            "jwk_key_roll_culturalfest",
            "BATCH_ASYNC_JOB_JWTREFRESHROTATION",
            "RoboticsSociety_JwtRefreshRotation",
            140,
            5,
            1.15,
            86.4,
            "JwtRefreshRotation_CulturalFest_jwk_key_roll_Evt089"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_session_cap_090",
            "session_cap_sportsleague",
            "SANDBOX_WEBHOOK_JWTREFRESHROTATION",
            "DataScienceClub_JwtRefreshRotation",
            204,
            1,
            1.3,
            89.6,
            "JwtRefreshRotation_SportsLeague_session_cap_Evt090"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_token_family_rev_091",
            "token_family_rev_researchcolloquium",
            "PDF_RENDER_POOL_JWTREFRESHROTATION",
            "AthleticsCouncil_JwtRefreshRotation",
            268,
            2,
            1.45,
            84.6,
            "JwtRefreshRotation_ResearchColloquium_token_family_rev_Evt091"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_reuse_detect_092",
            "reuse_detect_opensourceday",
            "TX_PESSIMISTIC_JWTREFRESHROTATION",
            "FinTechForum_JwtRefreshRotation",
            57,
            3,
            1.6,
            97.0,
            "JwtRefreshRotation_OpenSourceDay_reuse_detect_Evt092"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_clock_skew_leeway_093",
            "clock_skew_leeway_keynoteplenary",
            "INDEX_COVERED_JWTREFRESHROTATION",
            "EntrepreneurCell_JwtRefreshRotation",
            76,
            4,
            1.75,
            93.6,
            "JwtRefreshRotation_KeynotePlenary_clock_skew_leeway_Evt093"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_jwk_key_roll_094",
            "jwk_key_roll_paneldebate",
            "WS_FANOUT_SHARD_JWTREFRESHROTATION",
            "RoboticsSociety_JwtRefreshRotation",
            105,
            5,
            1.9,
            90.2,
            "JwtRefreshRotation_PanelDebate_jwk_key_roll_Evt094"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_session_cap_095",
            "session_cap_campushackathon",
            "BATCH_ASYNC_JOB_JWTREFRESHROTATION",
            "DataScienceClub_JwtRefreshRotation",
            164,
            1,
            2.05,
            86.4,
            "JwtRefreshRotation_CampusHackathon_session_cap_Evt095"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_token_family_rev_096",
            "token_family_rev_workshoplab",
            "SANDBOX_WEBHOOK_JWTREFRESHROTATION",
            "AthleticsCouncil_JwtRefreshRotation",
            228,
            2,
            1.0,
            89.6,
            "JwtRefreshRotation_WorkshopLab_token_family_rev_Evt096"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_reuse_detect_097",
            "reuse_detect_careerexpo",
            "PDF_RENDER_POOL_JWTREFRESHROTATION",
            "FinTechForum_JwtRefreshRotation",
            292,
            3,
            1.15,
            84.6,
            "JwtRefreshRotation_CareerExpo_reuse_detect_Evt097"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_clock_skew_leeway_098",
            "clock_skew_leeway_alumnisummit",
            "TX_PESSIMISTIC_JWTREFRESHROTATION",
            "EntrepreneurCell_JwtRefreshRotation",
            81,
            4,
            1.3,
            97.0,
            "JwtRefreshRotation_AlumniSummit_clock_skew_leeway_Evt098"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_jwk_key_roll_099",
            "jwk_key_roll_founderpitch",
            "INDEX_COVERED_JWTREFRESHROTATION",
            "RoboticsSociety_JwtRefreshRotation",
            100,
            5,
            1.45,
            93.6,
            "JwtRefreshRotation_FounderPitch_jwk_key_roll_Evt099"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_session_cap_100",
            "session_cap_volunteerdrive",
            "WS_FANOUT_SHARD_JWTREFRESHROTATION",
            "DataScienceClub_JwtRefreshRotation",
            129,
            1,
            1.6,
            90.2,
            "JwtRefreshRotation_VolunteerDrive_session_cap_Evt100"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_token_family_rev_101",
            "token_family_rev_cluborientation",
            "BATCH_ASYNC_JOB_JWTREFRESHROTATION",
            "AthleticsCouncil_JwtRefreshRotation",
            188,
            2,
            1.75,
            86.4,
            "JwtRefreshRotation_ClubOrientation_token_family_rev_Evt101"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_reuse_detect_102",
            "reuse_detect_certificationexam",
            "SANDBOX_WEBHOOK_JWTREFRESHROTATION",
            "FinTechForum_JwtRefreshRotation",
            252,
            3,
            1.9,
            89.6,
            "JwtRefreshRotation_CertificationExam_reuse_detect_Evt102"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_clock_skew_leeway_103",
            "clock_skew_leeway_techsymposium",
            "PDF_RENDER_POOL_JWTREFRESHROTATION",
            "EntrepreneurCell_JwtRefreshRotation",
            316,
            4,
            2.05,
            84.6,
            "JwtRefreshRotation_TechSymposium_clock_skew_leeway_Evt103"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_jwk_key_roll_104",
            "jwk_key_roll_culturalfest",
            "TX_PESSIMISTIC_JWTREFRESHROTATION",
            "RoboticsSociety_JwtRefreshRotation",
            105,
            5,
            1.0,
            97.0,
            "JwtRefreshRotation_CulturalFest_jwk_key_roll_Evt104"
        ));
        entries.add(new JwtRefreshRotationPolicyRule(
            "es_jwt_refresh_rotation_session_cap_105",
            "session_cap_sportsleague",
            "INDEX_COVERED_JWTREFRESHROTATION",
            "DataScienceClub_JwtRefreshRotation",
            40,
            1,
            1.15,
            93.6,
            "JwtRefreshRotation_SportsLeague_session_cap_Evt105"
        ));
        return entries;
    }

    public double computeJwtRefreshRotationTokenFamilyRevSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for JwtRefreshRotation.token_family_rev");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeJwtRefreshRotationReuseDetectSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for JwtRefreshRotation.reuse_detect");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeJwtRefreshRotationClockSkewLeewaySlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for JwtRefreshRotation.clock_skew_leeway");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeJwtRefreshRotationJwkKeyRollSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for JwtRefreshRotation.jwk_key_roll");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeJwtRefreshRotationSessionCapSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for JwtRefreshRotation.session_cap");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
