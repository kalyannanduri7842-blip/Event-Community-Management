package com.eventsphere.domain.platformsecurity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class CspCorsHardeningDomainService {

    public record CspCorsHardeningPolicyRule(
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

    public record CspCorsHardeningAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<CspCorsHardeningPolicyRule> violations
    ) {}

    private final Map<String, CspCorsHardeningPolicyRule> policyCatalog = new LinkedHashMap<>();

    public CspCorsHardeningDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<CspCorsHardeningPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public CspCorsHardeningAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<CspCorsHardeningPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new CspCorsHardeningAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<CspCorsHardeningPolicyRule> loadStageAlphaPolicies() {
        List<CspCorsHardeningPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_origin_exact_match_001",
            "origin_exact_match_techsymposium",
            "INDEX_COVERED_CSPCORSHARDENING",
            "RoboticsSociety_CspCorsHardening",
            44,
            2,
            1.15,
            96.0,
            "CspCorsHardening_TechSymposium_origin_exact_match_Evt001"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_strict_csp_nonce_002",
            "strict_csp_nonce_culturalfest",
            "WS_FANOUT_SHARD_CSPCORSHARDENING",
            "DataScienceClub_CspCorsHardening",
            73,
            3,
            1.3,
            92.6,
            "CspCorsHardening_CulturalFest_strict_csp_nonce_Evt002"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_hsts_preload_ttl_003",
            "hsts_preload_ttl_sportsleague",
            "BATCH_ASYNC_JOB_CSPCORSHARDENING",
            "AthleticsCouncil_CspCorsHardening",
            132,
            4,
            1.45,
            88.8,
            "CspCorsHardening_SportsLeague_hsts_preload_ttl_Evt003"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_cookie_samesite_004",
            "cookie_samesite_researchcolloquium",
            "SANDBOX_WEBHOOK_CSPCORSHARDENING",
            "FinTechForum_CspCorsHardening",
            196,
            5,
            1.6,
            84.8,
            "CspCorsHardening_ResearchColloquium_cookie_samesite_Evt004"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_frame_ancestors_005",
            "frame_ancestors_opensourceday",
            "PDF_RENDER_POOL_CSPCORSHARDENING",
            "EntrepreneurCell_CspCorsHardening",
            260,
            1,
            1.75,
            79.8,
            "CspCorsHardening_OpenSourceDay_frame_ancestors_Evt005"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_origin_exact_match_006",
            "origin_exact_match_keynoteplenary",
            "TX_PESSIMISTIC_CSPCORSHARDENING",
            "RoboticsSociety_CspCorsHardening",
            49,
            2,
            1.9,
            97.0,
            "CspCorsHardening_KeynotePlenary_origin_exact_match_Evt006"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_strict_csp_nonce_007",
            "strict_csp_nonce_paneldebate",
            "INDEX_COVERED_CSPCORSHARDENING",
            "DataScienceClub_CspCorsHardening",
            68,
            3,
            2.05,
            96.0,
            "CspCorsHardening_PanelDebate_strict_csp_nonce_Evt007"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_hsts_preload_ttl_008",
            "hsts_preload_ttl_campushackathon",
            "WS_FANOUT_SHARD_CSPCORSHARDENING",
            "AthleticsCouncil_CspCorsHardening",
            97,
            4,
            1.0,
            92.6,
            "CspCorsHardening_CampusHackathon_hsts_preload_ttl_Evt008"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_cookie_samesite_009",
            "cookie_samesite_workshoplab",
            "BATCH_ASYNC_JOB_CSPCORSHARDENING",
            "FinTechForum_CspCorsHardening",
            156,
            5,
            1.15,
            88.8,
            "CspCorsHardening_WorkshopLab_cookie_samesite_Evt009"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_frame_ancestors_010",
            "frame_ancestors_careerexpo",
            "SANDBOX_WEBHOOK_CSPCORSHARDENING",
            "EntrepreneurCell_CspCorsHardening",
            220,
            1,
            1.3,
            84.8,
            "CspCorsHardening_CareerExpo_frame_ancestors_Evt010"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_origin_exact_match_011",
            "origin_exact_match_alumnisummit",
            "PDF_RENDER_POOL_CSPCORSHARDENING",
            "RoboticsSociety_CspCorsHardening",
            284,
            2,
            1.45,
            79.8,
            "CspCorsHardening_AlumniSummit_origin_exact_match_Evt011"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_strict_csp_nonce_012",
            "strict_csp_nonce_founderpitch",
            "TX_PESSIMISTIC_CSPCORSHARDENING",
            "DataScienceClub_CspCorsHardening",
            73,
            3,
            1.6,
            97.0,
            "CspCorsHardening_FounderPitch_strict_csp_nonce_Evt012"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_hsts_preload_ttl_013",
            "hsts_preload_ttl_volunteerdrive",
            "INDEX_COVERED_CSPCORSHARDENING",
            "AthleticsCouncil_CspCorsHardening",
            92,
            4,
            1.75,
            96.0,
            "CspCorsHardening_VolunteerDrive_hsts_preload_ttl_Evt013"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_cookie_samesite_014",
            "cookie_samesite_cluborientation",
            "WS_FANOUT_SHARD_CSPCORSHARDENING",
            "FinTechForum_CspCorsHardening",
            121,
            5,
            1.9,
            92.6,
            "CspCorsHardening_ClubOrientation_cookie_samesite_Evt014"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_frame_ancestors_015",
            "frame_ancestors_certificationexam",
            "BATCH_ASYNC_JOB_CSPCORSHARDENING",
            "EntrepreneurCell_CspCorsHardening",
            180,
            1,
            2.05,
            88.8,
            "CspCorsHardening_CertificationExam_frame_ancestors_Evt015"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_origin_exact_match_016",
            "origin_exact_match_techsymposium",
            "SANDBOX_WEBHOOK_CSPCORSHARDENING",
            "RoboticsSociety_CspCorsHardening",
            244,
            2,
            1.0,
            84.8,
            "CspCorsHardening_TechSymposium_origin_exact_match_Evt016"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_strict_csp_nonce_017",
            "strict_csp_nonce_culturalfest",
            "PDF_RENDER_POOL_CSPCORSHARDENING",
            "DataScienceClub_CspCorsHardening",
            308,
            3,
            1.15,
            79.8,
            "CspCorsHardening_CulturalFest_strict_csp_nonce_Evt017"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_hsts_preload_ttl_018",
            "hsts_preload_ttl_sportsleague",
            "TX_PESSIMISTIC_CSPCORSHARDENING",
            "AthleticsCouncil_CspCorsHardening",
            97,
            4,
            1.3,
            97.0,
            "CspCorsHardening_SportsLeague_hsts_preload_ttl_Evt018"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_cookie_samesite_019",
            "cookie_samesite_researchcolloquium",
            "INDEX_COVERED_CSPCORSHARDENING",
            "FinTechForum_CspCorsHardening",
            116,
            5,
            1.45,
            96.0,
            "CspCorsHardening_ResearchColloquium_cookie_samesite_Evt019"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_frame_ancestors_020",
            "frame_ancestors_opensourceday",
            "WS_FANOUT_SHARD_CSPCORSHARDENING",
            "EntrepreneurCell_CspCorsHardening",
            145,
            1,
            1.6,
            92.6,
            "CspCorsHardening_OpenSourceDay_frame_ancestors_Evt020"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_origin_exact_match_021",
            "origin_exact_match_keynoteplenary",
            "BATCH_ASYNC_JOB_CSPCORSHARDENING",
            "RoboticsSociety_CspCorsHardening",
            120,
            2,
            1.75,
            88.8,
            "CspCorsHardening_KeynotePlenary_origin_exact_match_Evt021"
        ));
        return entries;
    }

    private static List<CspCorsHardeningPolicyRule> loadStageBetaPolicies() {
        List<CspCorsHardeningPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_strict_csp_nonce_022",
            "strict_csp_nonce_researchcolloquium",
            "PDF_RENDER_POOL_CSPCORSHARDENING",
            "DesignCollective_CspCorsHardening",
            244,
            3,
            1.9,
            81.0,
            "CspCorsHardening_ResearchColloquium_strict_csp_nonce_Evt022"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_hsts_preload_ttl_023",
            "hsts_preload_ttl_opensourceday",
            "TX_PESSIMISTIC_CSPCORSHARDENING",
            "CloudNativeChapter_CspCorsHardening",
            33,
            4,
            2.05,
            93.5,
            "CspCorsHardening_OpenSourceDay_hsts_preload_ttl_Evt023"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_cookie_samesite_024",
            "cookie_samesite_keynoteplenary",
            "INDEX_COVERED_CSPCORSHARDENING",
            "EngineeringGuild_CspCorsHardening",
            52,
            5,
            1.0,
            97.0,
            "CspCorsHardening_KeynotePlenary_cookie_samesite_Evt024"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_frame_ancestors_025",
            "frame_ancestors_paneldebate",
            "WS_FANOUT_SHARD_CSPCORSHARDENING",
            "CyberDefenseLab_CspCorsHardening",
            81,
            1,
            1.15,
            93.8,
            "CspCorsHardening_PanelDebate_frame_ancestors_Evt025"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_origin_exact_match_026",
            "origin_exact_match_campushackathon",
            "BATCH_ASYNC_JOB_CSPCORSHARDENING",
            "DebateUnion_CspCorsHardening",
            140,
            2,
            1.3,
            90.0,
            "CspCorsHardening_CampusHackathon_origin_exact_match_Evt026"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_strict_csp_nonce_027",
            "strict_csp_nonce_workshoplab",
            "SANDBOX_WEBHOOK_CSPCORSHARDENING",
            "DesignCollective_CspCorsHardening",
            204,
            3,
            1.45,
            86.0,
            "CspCorsHardening_WorkshopLab_strict_csp_nonce_Evt027"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_hsts_preload_ttl_028",
            "hsts_preload_ttl_careerexpo",
            "PDF_RENDER_POOL_CSPCORSHARDENING",
            "CloudNativeChapter_CspCorsHardening",
            268,
            4,
            1.6,
            81.0,
            "CspCorsHardening_CareerExpo_hsts_preload_ttl_Evt028"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_cookie_samesite_029",
            "cookie_samesite_alumnisummit",
            "TX_PESSIMISTIC_CSPCORSHARDENING",
            "EngineeringGuild_CspCorsHardening",
            57,
            5,
            1.75,
            93.5,
            "CspCorsHardening_AlumniSummit_cookie_samesite_Evt029"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_frame_ancestors_030",
            "frame_ancestors_founderpitch",
            "INDEX_COVERED_CSPCORSHARDENING",
            "CyberDefenseLab_CspCorsHardening",
            76,
            1,
            1.9,
            97.0,
            "CspCorsHardening_FounderPitch_frame_ancestors_Evt030"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_origin_exact_match_031",
            "origin_exact_match_volunteerdrive",
            "WS_FANOUT_SHARD_CSPCORSHARDENING",
            "DebateUnion_CspCorsHardening",
            105,
            2,
            2.05,
            93.8,
            "CspCorsHardening_VolunteerDrive_origin_exact_match_Evt031"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_strict_csp_nonce_032",
            "strict_csp_nonce_cluborientation",
            "BATCH_ASYNC_JOB_CSPCORSHARDENING",
            "DesignCollective_CspCorsHardening",
            164,
            3,
            1.0,
            90.0,
            "CspCorsHardening_ClubOrientation_strict_csp_nonce_Evt032"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_hsts_preload_ttl_033",
            "hsts_preload_ttl_certificationexam",
            "SANDBOX_WEBHOOK_CSPCORSHARDENING",
            "CloudNativeChapter_CspCorsHardening",
            228,
            4,
            1.15,
            86.0,
            "CspCorsHardening_CertificationExam_hsts_preload_ttl_Evt033"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_cookie_samesite_034",
            "cookie_samesite_techsymposium",
            "PDF_RENDER_POOL_CSPCORSHARDENING",
            "EngineeringGuild_CspCorsHardening",
            292,
            5,
            1.3,
            81.0,
            "CspCorsHardening_TechSymposium_cookie_samesite_Evt034"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_frame_ancestors_035",
            "frame_ancestors_culturalfest",
            "TX_PESSIMISTIC_CSPCORSHARDENING",
            "CyberDefenseLab_CspCorsHardening",
            81,
            1,
            1.45,
            93.5,
            "CspCorsHardening_CulturalFest_frame_ancestors_Evt035"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_origin_exact_match_036",
            "origin_exact_match_sportsleague",
            "INDEX_COVERED_CSPCORSHARDENING",
            "DebateUnion_CspCorsHardening",
            100,
            2,
            1.6,
            97.0,
            "CspCorsHardening_SportsLeague_origin_exact_match_Evt036"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_strict_csp_nonce_037",
            "strict_csp_nonce_researchcolloquium",
            "WS_FANOUT_SHARD_CSPCORSHARDENING",
            "DesignCollective_CspCorsHardening",
            129,
            3,
            1.75,
            93.8,
            "CspCorsHardening_ResearchColloquium_strict_csp_nonce_Evt037"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_hsts_preload_ttl_038",
            "hsts_preload_ttl_opensourceday",
            "BATCH_ASYNC_JOB_CSPCORSHARDENING",
            "CloudNativeChapter_CspCorsHardening",
            188,
            4,
            1.9,
            90.0,
            "CspCorsHardening_OpenSourceDay_hsts_preload_ttl_Evt038"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_cookie_samesite_039",
            "cookie_samesite_keynoteplenary",
            "SANDBOX_WEBHOOK_CSPCORSHARDENING",
            "EngineeringGuild_CspCorsHardening",
            252,
            5,
            2.05,
            86.0,
            "CspCorsHardening_KeynotePlenary_cookie_samesite_Evt039"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_frame_ancestors_040",
            "frame_ancestors_paneldebate",
            "PDF_RENDER_POOL_CSPCORSHARDENING",
            "CyberDefenseLab_CspCorsHardening",
            316,
            1,
            1.0,
            81.0,
            "CspCorsHardening_PanelDebate_frame_ancestors_Evt040"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_origin_exact_match_041",
            "origin_exact_match_campushackathon",
            "TX_PESSIMISTIC_CSPCORSHARDENING",
            "DebateUnion_CspCorsHardening",
            105,
            2,
            1.15,
            93.5,
            "CspCorsHardening_CampusHackathon_origin_exact_match_Evt041"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_strict_csp_nonce_042",
            "strict_csp_nonce_workshoplab",
            "INDEX_COVERED_CSPCORSHARDENING",
            "DesignCollective_CspCorsHardening",
            40,
            3,
            1.3,
            97.0,
            "CspCorsHardening_WorkshopLab_strict_csp_nonce_Evt042"
        ));
        return entries;
    }

    private static List<CspCorsHardeningPolicyRule> loadStageGammaPolicies() {
        List<CspCorsHardeningPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_hsts_preload_ttl_043",
            "hsts_preload_ttl_paneldebate",
            "BATCH_ASYNC_JOB_CSPCORSHARDENING",
            "FinTechForum_CspCorsHardening",
            124,
            4,
            1.45,
            91.2,
            "CspCorsHardening_PanelDebate_hsts_preload_ttl_Evt043"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_cookie_samesite_044",
            "cookie_samesite_campushackathon",
            "SANDBOX_WEBHOOK_CSPCORSHARDENING",
            "EntrepreneurCell_CspCorsHardening",
            188,
            5,
            1.6,
            87.2,
            "CspCorsHardening_CampusHackathon_cookie_samesite_Evt044"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_frame_ancestors_045",
            "frame_ancestors_workshoplab",
            "PDF_RENDER_POOL_CSPCORSHARDENING",
            "RoboticsSociety_CspCorsHardening",
            252,
            1,
            1.75,
            82.2,
            "CspCorsHardening_WorkshopLab_frame_ancestors_Evt045"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_origin_exact_match_046",
            "origin_exact_match_careerexpo",
            "TX_PESSIMISTIC_CSPCORSHARDENING",
            "DataScienceClub_CspCorsHardening",
            41,
            2,
            1.9,
            94.7,
            "CspCorsHardening_CareerExpo_origin_exact_match_Evt046"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_strict_csp_nonce_047",
            "strict_csp_nonce_alumnisummit",
            "INDEX_COVERED_CSPCORSHARDENING",
            "AthleticsCouncil_CspCorsHardening",
            60,
            3,
            2.05,
            91.2,
            "CspCorsHardening_AlumniSummit_strict_csp_nonce_Evt047"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_hsts_preload_ttl_048",
            "hsts_preload_ttl_founderpitch",
            "WS_FANOUT_SHARD_CSPCORSHARDENING",
            "FinTechForum_CspCorsHardening",
            89,
            4,
            1.0,
            95.0,
            "CspCorsHardening_FounderPitch_hsts_preload_ttl_Evt048"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_cookie_samesite_049",
            "cookie_samesite_volunteerdrive",
            "BATCH_ASYNC_JOB_CSPCORSHARDENING",
            "EntrepreneurCell_CspCorsHardening",
            148,
            5,
            1.15,
            91.2,
            "CspCorsHardening_VolunteerDrive_cookie_samesite_Evt049"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_frame_ancestors_050",
            "frame_ancestors_cluborientation",
            "SANDBOX_WEBHOOK_CSPCORSHARDENING",
            "RoboticsSociety_CspCorsHardening",
            212,
            1,
            1.3,
            87.2,
            "CspCorsHardening_ClubOrientation_frame_ancestors_Evt050"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_origin_exact_match_051",
            "origin_exact_match_certificationexam",
            "PDF_RENDER_POOL_CSPCORSHARDENING",
            "DataScienceClub_CspCorsHardening",
            276,
            2,
            1.45,
            82.2,
            "CspCorsHardening_CertificationExam_origin_exact_match_Evt051"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_strict_csp_nonce_052",
            "strict_csp_nonce_techsymposium",
            "TX_PESSIMISTIC_CSPCORSHARDENING",
            "AthleticsCouncil_CspCorsHardening",
            65,
            3,
            1.6,
            94.7,
            "CspCorsHardening_TechSymposium_strict_csp_nonce_Evt052"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_hsts_preload_ttl_053",
            "hsts_preload_ttl_culturalfest",
            "INDEX_COVERED_CSPCORSHARDENING",
            "FinTechForum_CspCorsHardening",
            84,
            4,
            1.75,
            91.2,
            "CspCorsHardening_CulturalFest_hsts_preload_ttl_Evt053"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_cookie_samesite_054",
            "cookie_samesite_sportsleague",
            "WS_FANOUT_SHARD_CSPCORSHARDENING",
            "EntrepreneurCell_CspCorsHardening",
            113,
            5,
            1.9,
            95.0,
            "CspCorsHardening_SportsLeague_cookie_samesite_Evt054"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_frame_ancestors_055",
            "frame_ancestors_researchcolloquium",
            "BATCH_ASYNC_JOB_CSPCORSHARDENING",
            "RoboticsSociety_CspCorsHardening",
            172,
            1,
            2.05,
            91.2,
            "CspCorsHardening_ResearchColloquium_frame_ancestors_Evt055"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_origin_exact_match_056",
            "origin_exact_match_opensourceday",
            "SANDBOX_WEBHOOK_CSPCORSHARDENING",
            "DataScienceClub_CspCorsHardening",
            236,
            2,
            1.0,
            87.2,
            "CspCorsHardening_OpenSourceDay_origin_exact_match_Evt056"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_strict_csp_nonce_057",
            "strict_csp_nonce_keynoteplenary",
            "PDF_RENDER_POOL_CSPCORSHARDENING",
            "AthleticsCouncil_CspCorsHardening",
            300,
            3,
            1.15,
            82.2,
            "CspCorsHardening_KeynotePlenary_strict_csp_nonce_Evt057"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_hsts_preload_ttl_058",
            "hsts_preload_ttl_paneldebate",
            "TX_PESSIMISTIC_CSPCORSHARDENING",
            "FinTechForum_CspCorsHardening",
            89,
            4,
            1.3,
            94.7,
            "CspCorsHardening_PanelDebate_hsts_preload_ttl_Evt058"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_cookie_samesite_059",
            "cookie_samesite_campushackathon",
            "INDEX_COVERED_CSPCORSHARDENING",
            "EntrepreneurCell_CspCorsHardening",
            108,
            5,
            1.45,
            91.2,
            "CspCorsHardening_CampusHackathon_cookie_samesite_Evt059"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_frame_ancestors_060",
            "frame_ancestors_workshoplab",
            "WS_FANOUT_SHARD_CSPCORSHARDENING",
            "RoboticsSociety_CspCorsHardening",
            137,
            1,
            1.6,
            95.0,
            "CspCorsHardening_WorkshopLab_frame_ancestors_Evt060"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_origin_exact_match_061",
            "origin_exact_match_careerexpo",
            "BATCH_ASYNC_JOB_CSPCORSHARDENING",
            "DataScienceClub_CspCorsHardening",
            196,
            2,
            1.75,
            91.2,
            "CspCorsHardening_CareerExpo_origin_exact_match_Evt061"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_strict_csp_nonce_062",
            "strict_csp_nonce_alumnisummit",
            "SANDBOX_WEBHOOK_CSPCORSHARDENING",
            "AthleticsCouncil_CspCorsHardening",
            260,
            3,
            1.9,
            87.2,
            "CspCorsHardening_AlumniSummit_strict_csp_nonce_Evt062"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_hsts_preload_ttl_063",
            "hsts_preload_ttl_founderpitch",
            "PDF_RENDER_POOL_CSPCORSHARDENING",
            "FinTechForum_CspCorsHardening",
            240,
            4,
            2.05,
            82.2,
            "CspCorsHardening_FounderPitch_hsts_preload_ttl_Evt063"
        ));
        return entries;
    }

    private static List<CspCorsHardeningPolicyRule> loadStageDeltaPolicies() {
        List<CspCorsHardeningPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_cookie_samesite_064",
            "cookie_samesite_careerexpo",
            "INDEX_COVERED_CSPCORSHARDENING",
            "CyberDefenseLab_CspCorsHardening",
            44,
            5,
            1.0,
            92.4,
            "CspCorsHardening_CareerExpo_cookie_samesite_Evt064"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_frame_ancestors_065",
            "frame_ancestors_alumnisummit",
            "WS_FANOUT_SHARD_CSPCORSHARDENING",
            "DebateUnion_CspCorsHardening",
            73,
            1,
            1.15,
            89.0,
            "CspCorsHardening_AlumniSummit_frame_ancestors_Evt065"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_origin_exact_match_066",
            "origin_exact_match_founderpitch",
            "BATCH_ASYNC_JOB_CSPCORSHARDENING",
            "DesignCollective_CspCorsHardening",
            132,
            2,
            1.3,
            92.4,
            "CspCorsHardening_FounderPitch_origin_exact_match_Evt066"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_strict_csp_nonce_067",
            "strict_csp_nonce_volunteerdrive",
            "SANDBOX_WEBHOOK_CSPCORSHARDENING",
            "CloudNativeChapter_CspCorsHardening",
            196,
            3,
            1.45,
            88.4,
            "CspCorsHardening_VolunteerDrive_strict_csp_nonce_Evt067"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_hsts_preload_ttl_068",
            "hsts_preload_ttl_cluborientation",
            "PDF_RENDER_POOL_CSPCORSHARDENING",
            "EngineeringGuild_CspCorsHardening",
            260,
            4,
            1.6,
            83.4,
            "CspCorsHardening_ClubOrientation_hsts_preload_ttl_Evt068"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_cookie_samesite_069",
            "cookie_samesite_certificationexam",
            "TX_PESSIMISTIC_CSPCORSHARDENING",
            "CyberDefenseLab_CspCorsHardening",
            49,
            5,
            1.75,
            95.9,
            "CspCorsHardening_CertificationExam_cookie_samesite_Evt069"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_frame_ancestors_070",
            "frame_ancestors_techsymposium",
            "INDEX_COVERED_CSPCORSHARDENING",
            "DebateUnion_CspCorsHardening",
            68,
            1,
            1.9,
            92.4,
            "CspCorsHardening_TechSymposium_frame_ancestors_Evt070"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_origin_exact_match_071",
            "origin_exact_match_culturalfest",
            "WS_FANOUT_SHARD_CSPCORSHARDENING",
            "DesignCollective_CspCorsHardening",
            97,
            2,
            2.05,
            89.0,
            "CspCorsHardening_CulturalFest_origin_exact_match_Evt071"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_strict_csp_nonce_072",
            "strict_csp_nonce_sportsleague",
            "BATCH_ASYNC_JOB_CSPCORSHARDENING",
            "CloudNativeChapter_CspCorsHardening",
            156,
            3,
            1.0,
            92.4,
            "CspCorsHardening_SportsLeague_strict_csp_nonce_Evt072"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_hsts_preload_ttl_073",
            "hsts_preload_ttl_researchcolloquium",
            "SANDBOX_WEBHOOK_CSPCORSHARDENING",
            "EngineeringGuild_CspCorsHardening",
            220,
            4,
            1.15,
            88.4,
            "CspCorsHardening_ResearchColloquium_hsts_preload_ttl_Evt073"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_cookie_samesite_074",
            "cookie_samesite_opensourceday",
            "PDF_RENDER_POOL_CSPCORSHARDENING",
            "CyberDefenseLab_CspCorsHardening",
            284,
            5,
            1.3,
            83.4,
            "CspCorsHardening_OpenSourceDay_cookie_samesite_Evt074"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_frame_ancestors_075",
            "frame_ancestors_keynoteplenary",
            "TX_PESSIMISTIC_CSPCORSHARDENING",
            "DebateUnion_CspCorsHardening",
            73,
            1,
            1.45,
            95.9,
            "CspCorsHardening_KeynotePlenary_frame_ancestors_Evt075"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_origin_exact_match_076",
            "origin_exact_match_paneldebate",
            "INDEX_COVERED_CSPCORSHARDENING",
            "DesignCollective_CspCorsHardening",
            92,
            2,
            1.6,
            92.4,
            "CspCorsHardening_PanelDebate_origin_exact_match_Evt076"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_strict_csp_nonce_077",
            "strict_csp_nonce_campushackathon",
            "WS_FANOUT_SHARD_CSPCORSHARDENING",
            "CloudNativeChapter_CspCorsHardening",
            121,
            3,
            1.75,
            89.0,
            "CspCorsHardening_CampusHackathon_strict_csp_nonce_Evt077"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_hsts_preload_ttl_078",
            "hsts_preload_ttl_workshoplab",
            "BATCH_ASYNC_JOB_CSPCORSHARDENING",
            "EngineeringGuild_CspCorsHardening",
            180,
            4,
            1.9,
            92.4,
            "CspCorsHardening_WorkshopLab_hsts_preload_ttl_Evt078"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_cookie_samesite_079",
            "cookie_samesite_careerexpo",
            "SANDBOX_WEBHOOK_CSPCORSHARDENING",
            "CyberDefenseLab_CspCorsHardening",
            244,
            5,
            2.05,
            88.4,
            "CspCorsHardening_CareerExpo_cookie_samesite_Evt079"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_frame_ancestors_080",
            "frame_ancestors_alumnisummit",
            "PDF_RENDER_POOL_CSPCORSHARDENING",
            "DebateUnion_CspCorsHardening",
            308,
            1,
            1.0,
            83.4,
            "CspCorsHardening_AlumniSummit_frame_ancestors_Evt080"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_origin_exact_match_081",
            "origin_exact_match_founderpitch",
            "TX_PESSIMISTIC_CSPCORSHARDENING",
            "DesignCollective_CspCorsHardening",
            97,
            2,
            1.15,
            95.9,
            "CspCorsHardening_FounderPitch_origin_exact_match_Evt081"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_strict_csp_nonce_082",
            "strict_csp_nonce_volunteerdrive",
            "INDEX_COVERED_CSPCORSHARDENING",
            "CloudNativeChapter_CspCorsHardening",
            116,
            3,
            1.3,
            92.4,
            "CspCorsHardening_VolunteerDrive_strict_csp_nonce_Evt082"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_hsts_preload_ttl_083",
            "hsts_preload_ttl_cluborientation",
            "WS_FANOUT_SHARD_CSPCORSHARDENING",
            "EngineeringGuild_CspCorsHardening",
            145,
            4,
            1.45,
            89.0,
            "CspCorsHardening_ClubOrientation_hsts_preload_ttl_Evt083"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_cookie_samesite_084",
            "cookie_samesite_certificationexam",
            "BATCH_ASYNC_JOB_CSPCORSHARDENING",
            "CyberDefenseLab_CspCorsHardening",
            120,
            5,
            1.6,
            92.4,
            "CspCorsHardening_CertificationExam_cookie_samesite_Evt084"
        ));
        return entries;
    }

    private static List<CspCorsHardeningPolicyRule> loadStageEpsilonPolicies() {
        List<CspCorsHardeningPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_frame_ancestors_085",
            "frame_ancestors_volunteerdrive",
            "PDF_RENDER_POOL_CSPCORSHARDENING",
            "DataScienceClub_CspCorsHardening",
            244,
            1,
            1.75,
            84.6,
            "CspCorsHardening_VolunteerDrive_frame_ancestors_Evt085"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_origin_exact_match_086",
            "origin_exact_match_cluborientation",
            "TX_PESSIMISTIC_CSPCORSHARDENING",
            "AthleticsCouncil_CspCorsHardening",
            33,
            2,
            1.9,
            97.0,
            "CspCorsHardening_ClubOrientation_origin_exact_match_Evt086"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_strict_csp_nonce_087",
            "strict_csp_nonce_certificationexam",
            "INDEX_COVERED_CSPCORSHARDENING",
            "FinTechForum_CspCorsHardening",
            52,
            3,
            2.05,
            93.6,
            "CspCorsHardening_CertificationExam_strict_csp_nonce_Evt087"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_hsts_preload_ttl_088",
            "hsts_preload_ttl_techsymposium",
            "WS_FANOUT_SHARD_CSPCORSHARDENING",
            "EntrepreneurCell_CspCorsHardening",
            81,
            4,
            1.0,
            90.2,
            "CspCorsHardening_TechSymposium_hsts_preload_ttl_Evt088"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_cookie_samesite_089",
            "cookie_samesite_culturalfest",
            "BATCH_ASYNC_JOB_CSPCORSHARDENING",
            "RoboticsSociety_CspCorsHardening",
            140,
            5,
            1.15,
            86.4,
            "CspCorsHardening_CulturalFest_cookie_samesite_Evt089"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_frame_ancestors_090",
            "frame_ancestors_sportsleague",
            "SANDBOX_WEBHOOK_CSPCORSHARDENING",
            "DataScienceClub_CspCorsHardening",
            204,
            1,
            1.3,
            89.6,
            "CspCorsHardening_SportsLeague_frame_ancestors_Evt090"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_origin_exact_match_091",
            "origin_exact_match_researchcolloquium",
            "PDF_RENDER_POOL_CSPCORSHARDENING",
            "AthleticsCouncil_CspCorsHardening",
            268,
            2,
            1.45,
            84.6,
            "CspCorsHardening_ResearchColloquium_origin_exact_match_Evt091"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_strict_csp_nonce_092",
            "strict_csp_nonce_opensourceday",
            "TX_PESSIMISTIC_CSPCORSHARDENING",
            "FinTechForum_CspCorsHardening",
            57,
            3,
            1.6,
            97.0,
            "CspCorsHardening_OpenSourceDay_strict_csp_nonce_Evt092"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_hsts_preload_ttl_093",
            "hsts_preload_ttl_keynoteplenary",
            "INDEX_COVERED_CSPCORSHARDENING",
            "EntrepreneurCell_CspCorsHardening",
            76,
            4,
            1.75,
            93.6,
            "CspCorsHardening_KeynotePlenary_hsts_preload_ttl_Evt093"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_cookie_samesite_094",
            "cookie_samesite_paneldebate",
            "WS_FANOUT_SHARD_CSPCORSHARDENING",
            "RoboticsSociety_CspCorsHardening",
            105,
            5,
            1.9,
            90.2,
            "CspCorsHardening_PanelDebate_cookie_samesite_Evt094"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_frame_ancestors_095",
            "frame_ancestors_campushackathon",
            "BATCH_ASYNC_JOB_CSPCORSHARDENING",
            "DataScienceClub_CspCorsHardening",
            164,
            1,
            2.05,
            86.4,
            "CspCorsHardening_CampusHackathon_frame_ancestors_Evt095"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_origin_exact_match_096",
            "origin_exact_match_workshoplab",
            "SANDBOX_WEBHOOK_CSPCORSHARDENING",
            "AthleticsCouncil_CspCorsHardening",
            228,
            2,
            1.0,
            89.6,
            "CspCorsHardening_WorkshopLab_origin_exact_match_Evt096"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_strict_csp_nonce_097",
            "strict_csp_nonce_careerexpo",
            "PDF_RENDER_POOL_CSPCORSHARDENING",
            "FinTechForum_CspCorsHardening",
            292,
            3,
            1.15,
            84.6,
            "CspCorsHardening_CareerExpo_strict_csp_nonce_Evt097"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_hsts_preload_ttl_098",
            "hsts_preload_ttl_alumnisummit",
            "TX_PESSIMISTIC_CSPCORSHARDENING",
            "EntrepreneurCell_CspCorsHardening",
            81,
            4,
            1.3,
            97.0,
            "CspCorsHardening_AlumniSummit_hsts_preload_ttl_Evt098"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_cookie_samesite_099",
            "cookie_samesite_founderpitch",
            "INDEX_COVERED_CSPCORSHARDENING",
            "RoboticsSociety_CspCorsHardening",
            100,
            5,
            1.45,
            93.6,
            "CspCorsHardening_FounderPitch_cookie_samesite_Evt099"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_frame_ancestors_100",
            "frame_ancestors_volunteerdrive",
            "WS_FANOUT_SHARD_CSPCORSHARDENING",
            "DataScienceClub_CspCorsHardening",
            129,
            1,
            1.6,
            90.2,
            "CspCorsHardening_VolunteerDrive_frame_ancestors_Evt100"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_origin_exact_match_101",
            "origin_exact_match_cluborientation",
            "BATCH_ASYNC_JOB_CSPCORSHARDENING",
            "AthleticsCouncil_CspCorsHardening",
            188,
            2,
            1.75,
            86.4,
            "CspCorsHardening_ClubOrientation_origin_exact_match_Evt101"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_strict_csp_nonce_102",
            "strict_csp_nonce_certificationexam",
            "SANDBOX_WEBHOOK_CSPCORSHARDENING",
            "FinTechForum_CspCorsHardening",
            252,
            3,
            1.9,
            89.6,
            "CspCorsHardening_CertificationExam_strict_csp_nonce_Evt102"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_hsts_preload_ttl_103",
            "hsts_preload_ttl_techsymposium",
            "PDF_RENDER_POOL_CSPCORSHARDENING",
            "EntrepreneurCell_CspCorsHardening",
            316,
            4,
            2.05,
            84.6,
            "CspCorsHardening_TechSymposium_hsts_preload_ttl_Evt103"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_cookie_samesite_104",
            "cookie_samesite_culturalfest",
            "TX_PESSIMISTIC_CSPCORSHARDENING",
            "RoboticsSociety_CspCorsHardening",
            105,
            5,
            1.0,
            97.0,
            "CspCorsHardening_CulturalFest_cookie_samesite_Evt104"
        ));
        entries.add(new CspCorsHardeningPolicyRule(
            "es_csp_cors_hardening_frame_ancestors_105",
            "frame_ancestors_sportsleague",
            "INDEX_COVERED_CSPCORSHARDENING",
            "DataScienceClub_CspCorsHardening",
            40,
            1,
            1.15,
            93.6,
            "CspCorsHardening_SportsLeague_frame_ancestors_Evt105"
        ));
        return entries;
    }

    public double computeCspCorsHardeningOriginExactMatchSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CspCorsHardening.origin_exact_match");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeCspCorsHardeningStrictCspNonceSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CspCorsHardening.strict_csp_nonce");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeCspCorsHardeningHstsPreloadTtlSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CspCorsHardening.hsts_preload_ttl");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeCspCorsHardeningCookieSamesiteSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CspCorsHardening.cookie_samesite");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeCspCorsHardeningFrameAncestorsSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CspCorsHardening.frame_ancestors");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
