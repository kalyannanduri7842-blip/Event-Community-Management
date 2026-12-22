package com.eventsphere.domain.trustsafety;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ScalperBotDetectorDomainService {

    public record ScalperBotDetectorPolicyRule(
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

    public record ScalperBotDetectorAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<ScalperBotDetectorPolicyRule> violations
    ) {}

    private final Map<String, ScalperBotDetectorPolicyRule> policyCatalog = new LinkedHashMap<>();

    public ScalperBotDetectorDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<ScalperBotDetectorPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public ScalperBotDetectorAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<ScalperBotDetectorPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new ScalperBotDetectorAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<ScalperBotDetectorPolicyRule> loadStageAlphaPolicies() {
        List<ScalperBotDetectorPolicyRule> entries = new ArrayList<>(22);
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ua_fingerprint_dup_001",
            "ua_fingerprint_dup_techsymposium",
            "INDEX_COVERED_SCALPERBOTDETECTOR",
            "RoboticsSociety_ScalperBotDetector",
            44,
            2,
            1.15,
            96.0,
            "ScalperBotDetector_TechSymposium_ua_fingerprint_dup_Evt001"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_checkout_speed_ms_002",
            "checkout_speed_ms_culturalfest",
            "WS_FANOUT_SHARD_SCALPERBOTDETECTOR",
            "DataScienceClub_ScalperBotDetector",
            73,
            3,
            1.3,
            92.6,
            "ScalperBotDetector_CulturalFest_checkout_speed_ms_Evt002"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_bulk_ip_subnet_003",
            "bulk_ip_subnet_sportsleague",
            "BATCH_ASYNC_JOB_SCALPERBOTDETECTOR",
            "AthleticsCouncil_ScalperBotDetector",
            132,
            4,
            1.45,
            88.8,
            "ScalperBotDetector_SportsLeague_bulk_ip_subnet_Evt003"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_resale_pattern_004",
            "resale_pattern_researchcolloquium",
            "SANDBOX_WEBHOOK_SCALPERBOTDETECTOR",
            "FinTechForum_ScalperBotDetector",
            196,
            5,
            1.6,
            84.8,
            "ScalperBotDetector_ResearchColloquium_resale_pattern_Evt004"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ticket_void_flag_005",
            "ticket_void_flag_opensourceday",
            "PDF_RENDER_POOL_SCALPERBOTDETECTOR",
            "EntrepreneurCell_ScalperBotDetector",
            260,
            1,
            1.75,
            79.8,
            "ScalperBotDetector_OpenSourceDay_ticket_void_flag_Evt005"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ua_fingerprint_dup_006",
            "ua_fingerprint_dup_keynoteplenary",
            "TX_PESSIMISTIC_SCALPERBOTDETECTOR",
            "RoboticsSociety_ScalperBotDetector",
            49,
            2,
            1.9,
            97.0,
            "ScalperBotDetector_KeynotePlenary_ua_fingerprint_dup_Evt006"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_checkout_speed_ms_007",
            "checkout_speed_ms_paneldebate",
            "INDEX_COVERED_SCALPERBOTDETECTOR",
            "DataScienceClub_ScalperBotDetector",
            68,
            3,
            2.05,
            96.0,
            "ScalperBotDetector_PanelDebate_checkout_speed_ms_Evt007"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_bulk_ip_subnet_008",
            "bulk_ip_subnet_campushackathon",
            "WS_FANOUT_SHARD_SCALPERBOTDETECTOR",
            "AthleticsCouncil_ScalperBotDetector",
            97,
            4,
            1.0,
            92.6,
            "ScalperBotDetector_CampusHackathon_bulk_ip_subnet_Evt008"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_resale_pattern_009",
            "resale_pattern_workshoplab",
            "BATCH_ASYNC_JOB_SCALPERBOTDETECTOR",
            "FinTechForum_ScalperBotDetector",
            156,
            5,
            1.15,
            88.8,
            "ScalperBotDetector_WorkshopLab_resale_pattern_Evt009"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ticket_void_flag_010",
            "ticket_void_flag_careerexpo",
            "SANDBOX_WEBHOOK_SCALPERBOTDETECTOR",
            "EntrepreneurCell_ScalperBotDetector",
            220,
            1,
            1.3,
            84.8,
            "ScalperBotDetector_CareerExpo_ticket_void_flag_Evt010"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ua_fingerprint_dup_011",
            "ua_fingerprint_dup_alumnisummit",
            "PDF_RENDER_POOL_SCALPERBOTDETECTOR",
            "RoboticsSociety_ScalperBotDetector",
            284,
            2,
            1.45,
            79.8,
            "ScalperBotDetector_AlumniSummit_ua_fingerprint_dup_Evt011"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_checkout_speed_ms_012",
            "checkout_speed_ms_founderpitch",
            "TX_PESSIMISTIC_SCALPERBOTDETECTOR",
            "DataScienceClub_ScalperBotDetector",
            73,
            3,
            1.6,
            97.0,
            "ScalperBotDetector_FounderPitch_checkout_speed_ms_Evt012"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_bulk_ip_subnet_013",
            "bulk_ip_subnet_volunteerdrive",
            "INDEX_COVERED_SCALPERBOTDETECTOR",
            "AthleticsCouncil_ScalperBotDetector",
            92,
            4,
            1.75,
            96.0,
            "ScalperBotDetector_VolunteerDrive_bulk_ip_subnet_Evt013"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_resale_pattern_014",
            "resale_pattern_cluborientation",
            "WS_FANOUT_SHARD_SCALPERBOTDETECTOR",
            "FinTechForum_ScalperBotDetector",
            121,
            5,
            1.9,
            92.6,
            "ScalperBotDetector_ClubOrientation_resale_pattern_Evt014"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ticket_void_flag_015",
            "ticket_void_flag_certificationexam",
            "BATCH_ASYNC_JOB_SCALPERBOTDETECTOR",
            "EntrepreneurCell_ScalperBotDetector",
            180,
            1,
            2.05,
            88.8,
            "ScalperBotDetector_CertificationExam_ticket_void_flag_Evt015"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ua_fingerprint_dup_016",
            "ua_fingerprint_dup_techsymposium",
            "SANDBOX_WEBHOOK_SCALPERBOTDETECTOR",
            "RoboticsSociety_ScalperBotDetector",
            244,
            2,
            1.0,
            84.8,
            "ScalperBotDetector_TechSymposium_ua_fingerprint_dup_Evt016"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_checkout_speed_ms_017",
            "checkout_speed_ms_culturalfest",
            "PDF_RENDER_POOL_SCALPERBOTDETECTOR",
            "DataScienceClub_ScalperBotDetector",
            308,
            3,
            1.15,
            79.8,
            "ScalperBotDetector_CulturalFest_checkout_speed_ms_Evt017"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_bulk_ip_subnet_018",
            "bulk_ip_subnet_sportsleague",
            "TX_PESSIMISTIC_SCALPERBOTDETECTOR",
            "AthleticsCouncil_ScalperBotDetector",
            97,
            4,
            1.3,
            97.0,
            "ScalperBotDetector_SportsLeague_bulk_ip_subnet_Evt018"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_resale_pattern_019",
            "resale_pattern_researchcolloquium",
            "INDEX_COVERED_SCALPERBOTDETECTOR",
            "FinTechForum_ScalperBotDetector",
            116,
            5,
            1.45,
            96.0,
            "ScalperBotDetector_ResearchColloquium_resale_pattern_Evt019"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ticket_void_flag_020",
            "ticket_void_flag_opensourceday",
            "WS_FANOUT_SHARD_SCALPERBOTDETECTOR",
            "EntrepreneurCell_ScalperBotDetector",
            145,
            1,
            1.6,
            92.6,
            "ScalperBotDetector_OpenSourceDay_ticket_void_flag_Evt020"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ua_fingerprint_dup_021",
            "ua_fingerprint_dup_keynoteplenary",
            "BATCH_ASYNC_JOB_SCALPERBOTDETECTOR",
            "RoboticsSociety_ScalperBotDetector",
            120,
            2,
            1.75,
            88.8,
            "ScalperBotDetector_KeynotePlenary_ua_fingerprint_dup_Evt021"
        ));
        return entries;
    }

    private static List<ScalperBotDetectorPolicyRule> loadStageBetaPolicies() {
        List<ScalperBotDetectorPolicyRule> entries = new ArrayList<>(22);
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_checkout_speed_ms_022",
            "checkout_speed_ms_researchcolloquium",
            "PDF_RENDER_POOL_SCALPERBOTDETECTOR",
            "DesignCollective_ScalperBotDetector",
            244,
            3,
            1.9,
            81.0,
            "ScalperBotDetector_ResearchColloquium_checkout_speed_ms_Evt022"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_bulk_ip_subnet_023",
            "bulk_ip_subnet_opensourceday",
            "TX_PESSIMISTIC_SCALPERBOTDETECTOR",
            "CloudNativeChapter_ScalperBotDetector",
            33,
            4,
            2.05,
            93.5,
            "ScalperBotDetector_OpenSourceDay_bulk_ip_subnet_Evt023"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_resale_pattern_024",
            "resale_pattern_keynoteplenary",
            "INDEX_COVERED_SCALPERBOTDETECTOR",
            "EngineeringGuild_ScalperBotDetector",
            52,
            5,
            1.0,
            97.0,
            "ScalperBotDetector_KeynotePlenary_resale_pattern_Evt024"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ticket_void_flag_025",
            "ticket_void_flag_paneldebate",
            "WS_FANOUT_SHARD_SCALPERBOTDETECTOR",
            "CyberDefenseLab_ScalperBotDetector",
            81,
            1,
            1.15,
            93.8,
            "ScalperBotDetector_PanelDebate_ticket_void_flag_Evt025"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ua_fingerprint_dup_026",
            "ua_fingerprint_dup_campushackathon",
            "BATCH_ASYNC_JOB_SCALPERBOTDETECTOR",
            "DebateUnion_ScalperBotDetector",
            140,
            2,
            1.3,
            90.0,
            "ScalperBotDetector_CampusHackathon_ua_fingerprint_dup_Evt026"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_checkout_speed_ms_027",
            "checkout_speed_ms_workshoplab",
            "SANDBOX_WEBHOOK_SCALPERBOTDETECTOR",
            "DesignCollective_ScalperBotDetector",
            204,
            3,
            1.45,
            86.0,
            "ScalperBotDetector_WorkshopLab_checkout_speed_ms_Evt027"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_bulk_ip_subnet_028",
            "bulk_ip_subnet_careerexpo",
            "PDF_RENDER_POOL_SCALPERBOTDETECTOR",
            "CloudNativeChapter_ScalperBotDetector",
            268,
            4,
            1.6,
            81.0,
            "ScalperBotDetector_CareerExpo_bulk_ip_subnet_Evt028"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_resale_pattern_029",
            "resale_pattern_alumnisummit",
            "TX_PESSIMISTIC_SCALPERBOTDETECTOR",
            "EngineeringGuild_ScalperBotDetector",
            57,
            5,
            1.75,
            93.5,
            "ScalperBotDetector_AlumniSummit_resale_pattern_Evt029"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ticket_void_flag_030",
            "ticket_void_flag_founderpitch",
            "INDEX_COVERED_SCALPERBOTDETECTOR",
            "CyberDefenseLab_ScalperBotDetector",
            76,
            1,
            1.9,
            97.0,
            "ScalperBotDetector_FounderPitch_ticket_void_flag_Evt030"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ua_fingerprint_dup_031",
            "ua_fingerprint_dup_volunteerdrive",
            "WS_FANOUT_SHARD_SCALPERBOTDETECTOR",
            "DebateUnion_ScalperBotDetector",
            105,
            2,
            2.05,
            93.8,
            "ScalperBotDetector_VolunteerDrive_ua_fingerprint_dup_Evt031"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_checkout_speed_ms_032",
            "checkout_speed_ms_cluborientation",
            "BATCH_ASYNC_JOB_SCALPERBOTDETECTOR",
            "DesignCollective_ScalperBotDetector",
            164,
            3,
            1.0,
            90.0,
            "ScalperBotDetector_ClubOrientation_checkout_speed_ms_Evt032"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_bulk_ip_subnet_033",
            "bulk_ip_subnet_certificationexam",
            "SANDBOX_WEBHOOK_SCALPERBOTDETECTOR",
            "CloudNativeChapter_ScalperBotDetector",
            228,
            4,
            1.15,
            86.0,
            "ScalperBotDetector_CertificationExam_bulk_ip_subnet_Evt033"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_resale_pattern_034",
            "resale_pattern_techsymposium",
            "PDF_RENDER_POOL_SCALPERBOTDETECTOR",
            "EngineeringGuild_ScalperBotDetector",
            292,
            5,
            1.3,
            81.0,
            "ScalperBotDetector_TechSymposium_resale_pattern_Evt034"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ticket_void_flag_035",
            "ticket_void_flag_culturalfest",
            "TX_PESSIMISTIC_SCALPERBOTDETECTOR",
            "CyberDefenseLab_ScalperBotDetector",
            81,
            1,
            1.45,
            93.5,
            "ScalperBotDetector_CulturalFest_ticket_void_flag_Evt035"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ua_fingerprint_dup_036",
            "ua_fingerprint_dup_sportsleague",
            "INDEX_COVERED_SCALPERBOTDETECTOR",
            "DebateUnion_ScalperBotDetector",
            100,
            2,
            1.6,
            97.0,
            "ScalperBotDetector_SportsLeague_ua_fingerprint_dup_Evt036"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_checkout_speed_ms_037",
            "checkout_speed_ms_researchcolloquium",
            "WS_FANOUT_SHARD_SCALPERBOTDETECTOR",
            "DesignCollective_ScalperBotDetector",
            129,
            3,
            1.75,
            93.8,
            "ScalperBotDetector_ResearchColloquium_checkout_speed_ms_Evt037"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_bulk_ip_subnet_038",
            "bulk_ip_subnet_opensourceday",
            "BATCH_ASYNC_JOB_SCALPERBOTDETECTOR",
            "CloudNativeChapter_ScalperBotDetector",
            188,
            4,
            1.9,
            90.0,
            "ScalperBotDetector_OpenSourceDay_bulk_ip_subnet_Evt038"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_resale_pattern_039",
            "resale_pattern_keynoteplenary",
            "SANDBOX_WEBHOOK_SCALPERBOTDETECTOR",
            "EngineeringGuild_ScalperBotDetector",
            252,
            5,
            2.05,
            86.0,
            "ScalperBotDetector_KeynotePlenary_resale_pattern_Evt039"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ticket_void_flag_040",
            "ticket_void_flag_paneldebate",
            "PDF_RENDER_POOL_SCALPERBOTDETECTOR",
            "CyberDefenseLab_ScalperBotDetector",
            316,
            1,
            1.0,
            81.0,
            "ScalperBotDetector_PanelDebate_ticket_void_flag_Evt040"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ua_fingerprint_dup_041",
            "ua_fingerprint_dup_campushackathon",
            "TX_PESSIMISTIC_SCALPERBOTDETECTOR",
            "DebateUnion_ScalperBotDetector",
            105,
            2,
            1.15,
            93.5,
            "ScalperBotDetector_CampusHackathon_ua_fingerprint_dup_Evt041"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_checkout_speed_ms_042",
            "checkout_speed_ms_workshoplab",
            "INDEX_COVERED_SCALPERBOTDETECTOR",
            "DesignCollective_ScalperBotDetector",
            40,
            3,
            1.3,
            97.0,
            "ScalperBotDetector_WorkshopLab_checkout_speed_ms_Evt042"
        ));
        return entries;
    }

    private static List<ScalperBotDetectorPolicyRule> loadStageGammaPolicies() {
        List<ScalperBotDetectorPolicyRule> entries = new ArrayList<>(22);
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_bulk_ip_subnet_043",
            "bulk_ip_subnet_paneldebate",
            "BATCH_ASYNC_JOB_SCALPERBOTDETECTOR",
            "FinTechForum_ScalperBotDetector",
            124,
            4,
            1.45,
            91.2,
            "ScalperBotDetector_PanelDebate_bulk_ip_subnet_Evt043"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_resale_pattern_044",
            "resale_pattern_campushackathon",
            "SANDBOX_WEBHOOK_SCALPERBOTDETECTOR",
            "EntrepreneurCell_ScalperBotDetector",
            188,
            5,
            1.6,
            87.2,
            "ScalperBotDetector_CampusHackathon_resale_pattern_Evt044"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ticket_void_flag_045",
            "ticket_void_flag_workshoplab",
            "PDF_RENDER_POOL_SCALPERBOTDETECTOR",
            "RoboticsSociety_ScalperBotDetector",
            252,
            1,
            1.75,
            82.2,
            "ScalperBotDetector_WorkshopLab_ticket_void_flag_Evt045"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ua_fingerprint_dup_046",
            "ua_fingerprint_dup_careerexpo",
            "TX_PESSIMISTIC_SCALPERBOTDETECTOR",
            "DataScienceClub_ScalperBotDetector",
            41,
            2,
            1.9,
            94.7,
            "ScalperBotDetector_CareerExpo_ua_fingerprint_dup_Evt046"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_checkout_speed_ms_047",
            "checkout_speed_ms_alumnisummit",
            "INDEX_COVERED_SCALPERBOTDETECTOR",
            "AthleticsCouncil_ScalperBotDetector",
            60,
            3,
            2.05,
            91.2,
            "ScalperBotDetector_AlumniSummit_checkout_speed_ms_Evt047"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_bulk_ip_subnet_048",
            "bulk_ip_subnet_founderpitch",
            "WS_FANOUT_SHARD_SCALPERBOTDETECTOR",
            "FinTechForum_ScalperBotDetector",
            89,
            4,
            1.0,
            95.0,
            "ScalperBotDetector_FounderPitch_bulk_ip_subnet_Evt048"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_resale_pattern_049",
            "resale_pattern_volunteerdrive",
            "BATCH_ASYNC_JOB_SCALPERBOTDETECTOR",
            "EntrepreneurCell_ScalperBotDetector",
            148,
            5,
            1.15,
            91.2,
            "ScalperBotDetector_VolunteerDrive_resale_pattern_Evt049"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ticket_void_flag_050",
            "ticket_void_flag_cluborientation",
            "SANDBOX_WEBHOOK_SCALPERBOTDETECTOR",
            "RoboticsSociety_ScalperBotDetector",
            212,
            1,
            1.3,
            87.2,
            "ScalperBotDetector_ClubOrientation_ticket_void_flag_Evt050"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ua_fingerprint_dup_051",
            "ua_fingerprint_dup_certificationexam",
            "PDF_RENDER_POOL_SCALPERBOTDETECTOR",
            "DataScienceClub_ScalperBotDetector",
            276,
            2,
            1.45,
            82.2,
            "ScalperBotDetector_CertificationExam_ua_fingerprint_dup_Evt051"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_checkout_speed_ms_052",
            "checkout_speed_ms_techsymposium",
            "TX_PESSIMISTIC_SCALPERBOTDETECTOR",
            "AthleticsCouncil_ScalperBotDetector",
            65,
            3,
            1.6,
            94.7,
            "ScalperBotDetector_TechSymposium_checkout_speed_ms_Evt052"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_bulk_ip_subnet_053",
            "bulk_ip_subnet_culturalfest",
            "INDEX_COVERED_SCALPERBOTDETECTOR",
            "FinTechForum_ScalperBotDetector",
            84,
            4,
            1.75,
            91.2,
            "ScalperBotDetector_CulturalFest_bulk_ip_subnet_Evt053"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_resale_pattern_054",
            "resale_pattern_sportsleague",
            "WS_FANOUT_SHARD_SCALPERBOTDETECTOR",
            "EntrepreneurCell_ScalperBotDetector",
            113,
            5,
            1.9,
            95.0,
            "ScalperBotDetector_SportsLeague_resale_pattern_Evt054"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ticket_void_flag_055",
            "ticket_void_flag_researchcolloquium",
            "BATCH_ASYNC_JOB_SCALPERBOTDETECTOR",
            "RoboticsSociety_ScalperBotDetector",
            172,
            1,
            2.05,
            91.2,
            "ScalperBotDetector_ResearchColloquium_ticket_void_flag_Evt055"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ua_fingerprint_dup_056",
            "ua_fingerprint_dup_opensourceday",
            "SANDBOX_WEBHOOK_SCALPERBOTDETECTOR",
            "DataScienceClub_ScalperBotDetector",
            236,
            2,
            1.0,
            87.2,
            "ScalperBotDetector_OpenSourceDay_ua_fingerprint_dup_Evt056"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_checkout_speed_ms_057",
            "checkout_speed_ms_keynoteplenary",
            "PDF_RENDER_POOL_SCALPERBOTDETECTOR",
            "AthleticsCouncil_ScalperBotDetector",
            300,
            3,
            1.15,
            82.2,
            "ScalperBotDetector_KeynotePlenary_checkout_speed_ms_Evt057"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_bulk_ip_subnet_058",
            "bulk_ip_subnet_paneldebate",
            "TX_PESSIMISTIC_SCALPERBOTDETECTOR",
            "FinTechForum_ScalperBotDetector",
            89,
            4,
            1.3,
            94.7,
            "ScalperBotDetector_PanelDebate_bulk_ip_subnet_Evt058"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_resale_pattern_059",
            "resale_pattern_campushackathon",
            "INDEX_COVERED_SCALPERBOTDETECTOR",
            "EntrepreneurCell_ScalperBotDetector",
            108,
            5,
            1.45,
            91.2,
            "ScalperBotDetector_CampusHackathon_resale_pattern_Evt059"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ticket_void_flag_060",
            "ticket_void_flag_workshoplab",
            "WS_FANOUT_SHARD_SCALPERBOTDETECTOR",
            "RoboticsSociety_ScalperBotDetector",
            137,
            1,
            1.6,
            95.0,
            "ScalperBotDetector_WorkshopLab_ticket_void_flag_Evt060"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ua_fingerprint_dup_061",
            "ua_fingerprint_dup_careerexpo",
            "BATCH_ASYNC_JOB_SCALPERBOTDETECTOR",
            "DataScienceClub_ScalperBotDetector",
            196,
            2,
            1.75,
            91.2,
            "ScalperBotDetector_CareerExpo_ua_fingerprint_dup_Evt061"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_checkout_speed_ms_062",
            "checkout_speed_ms_alumnisummit",
            "SANDBOX_WEBHOOK_SCALPERBOTDETECTOR",
            "AthleticsCouncil_ScalperBotDetector",
            260,
            3,
            1.9,
            87.2,
            "ScalperBotDetector_AlumniSummit_checkout_speed_ms_Evt062"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_bulk_ip_subnet_063",
            "bulk_ip_subnet_founderpitch",
            "PDF_RENDER_POOL_SCALPERBOTDETECTOR",
            "FinTechForum_ScalperBotDetector",
            240,
            4,
            2.05,
            82.2,
            "ScalperBotDetector_FounderPitch_bulk_ip_subnet_Evt063"
        ));
        return entries;
    }

    private static List<ScalperBotDetectorPolicyRule> loadStageDeltaPolicies() {
        List<ScalperBotDetectorPolicyRule> entries = new ArrayList<>(22);
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_resale_pattern_064",
            "resale_pattern_careerexpo",
            "INDEX_COVERED_SCALPERBOTDETECTOR",
            "CyberDefenseLab_ScalperBotDetector",
            44,
            5,
            1.0,
            92.4,
            "ScalperBotDetector_CareerExpo_resale_pattern_Evt064"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ticket_void_flag_065",
            "ticket_void_flag_alumnisummit",
            "WS_FANOUT_SHARD_SCALPERBOTDETECTOR",
            "DebateUnion_ScalperBotDetector",
            73,
            1,
            1.15,
            89.0,
            "ScalperBotDetector_AlumniSummit_ticket_void_flag_Evt065"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ua_fingerprint_dup_066",
            "ua_fingerprint_dup_founderpitch",
            "BATCH_ASYNC_JOB_SCALPERBOTDETECTOR",
            "DesignCollective_ScalperBotDetector",
            132,
            2,
            1.3,
            92.4,
            "ScalperBotDetector_FounderPitch_ua_fingerprint_dup_Evt066"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_checkout_speed_ms_067",
            "checkout_speed_ms_volunteerdrive",
            "SANDBOX_WEBHOOK_SCALPERBOTDETECTOR",
            "CloudNativeChapter_ScalperBotDetector",
            196,
            3,
            1.45,
            88.4,
            "ScalperBotDetector_VolunteerDrive_checkout_speed_ms_Evt067"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_bulk_ip_subnet_068",
            "bulk_ip_subnet_cluborientation",
            "PDF_RENDER_POOL_SCALPERBOTDETECTOR",
            "EngineeringGuild_ScalperBotDetector",
            260,
            4,
            1.6,
            83.4,
            "ScalperBotDetector_ClubOrientation_bulk_ip_subnet_Evt068"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_resale_pattern_069",
            "resale_pattern_certificationexam",
            "TX_PESSIMISTIC_SCALPERBOTDETECTOR",
            "CyberDefenseLab_ScalperBotDetector",
            49,
            5,
            1.75,
            95.9,
            "ScalperBotDetector_CertificationExam_resale_pattern_Evt069"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ticket_void_flag_070",
            "ticket_void_flag_techsymposium",
            "INDEX_COVERED_SCALPERBOTDETECTOR",
            "DebateUnion_ScalperBotDetector",
            68,
            1,
            1.9,
            92.4,
            "ScalperBotDetector_TechSymposium_ticket_void_flag_Evt070"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ua_fingerprint_dup_071",
            "ua_fingerprint_dup_culturalfest",
            "WS_FANOUT_SHARD_SCALPERBOTDETECTOR",
            "DesignCollective_ScalperBotDetector",
            97,
            2,
            2.05,
            89.0,
            "ScalperBotDetector_CulturalFest_ua_fingerprint_dup_Evt071"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_checkout_speed_ms_072",
            "checkout_speed_ms_sportsleague",
            "BATCH_ASYNC_JOB_SCALPERBOTDETECTOR",
            "CloudNativeChapter_ScalperBotDetector",
            156,
            3,
            1.0,
            92.4,
            "ScalperBotDetector_SportsLeague_checkout_speed_ms_Evt072"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_bulk_ip_subnet_073",
            "bulk_ip_subnet_researchcolloquium",
            "SANDBOX_WEBHOOK_SCALPERBOTDETECTOR",
            "EngineeringGuild_ScalperBotDetector",
            220,
            4,
            1.15,
            88.4,
            "ScalperBotDetector_ResearchColloquium_bulk_ip_subnet_Evt073"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_resale_pattern_074",
            "resale_pattern_opensourceday",
            "PDF_RENDER_POOL_SCALPERBOTDETECTOR",
            "CyberDefenseLab_ScalperBotDetector",
            284,
            5,
            1.3,
            83.4,
            "ScalperBotDetector_OpenSourceDay_resale_pattern_Evt074"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ticket_void_flag_075",
            "ticket_void_flag_keynoteplenary",
            "TX_PESSIMISTIC_SCALPERBOTDETECTOR",
            "DebateUnion_ScalperBotDetector",
            73,
            1,
            1.45,
            95.9,
            "ScalperBotDetector_KeynotePlenary_ticket_void_flag_Evt075"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ua_fingerprint_dup_076",
            "ua_fingerprint_dup_paneldebate",
            "INDEX_COVERED_SCALPERBOTDETECTOR",
            "DesignCollective_ScalperBotDetector",
            92,
            2,
            1.6,
            92.4,
            "ScalperBotDetector_PanelDebate_ua_fingerprint_dup_Evt076"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_checkout_speed_ms_077",
            "checkout_speed_ms_campushackathon",
            "WS_FANOUT_SHARD_SCALPERBOTDETECTOR",
            "CloudNativeChapter_ScalperBotDetector",
            121,
            3,
            1.75,
            89.0,
            "ScalperBotDetector_CampusHackathon_checkout_speed_ms_Evt077"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_bulk_ip_subnet_078",
            "bulk_ip_subnet_workshoplab",
            "BATCH_ASYNC_JOB_SCALPERBOTDETECTOR",
            "EngineeringGuild_ScalperBotDetector",
            180,
            4,
            1.9,
            92.4,
            "ScalperBotDetector_WorkshopLab_bulk_ip_subnet_Evt078"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_resale_pattern_079",
            "resale_pattern_careerexpo",
            "SANDBOX_WEBHOOK_SCALPERBOTDETECTOR",
            "CyberDefenseLab_ScalperBotDetector",
            244,
            5,
            2.05,
            88.4,
            "ScalperBotDetector_CareerExpo_resale_pattern_Evt079"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ticket_void_flag_080",
            "ticket_void_flag_alumnisummit",
            "PDF_RENDER_POOL_SCALPERBOTDETECTOR",
            "DebateUnion_ScalperBotDetector",
            308,
            1,
            1.0,
            83.4,
            "ScalperBotDetector_AlumniSummit_ticket_void_flag_Evt080"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ua_fingerprint_dup_081",
            "ua_fingerprint_dup_founderpitch",
            "TX_PESSIMISTIC_SCALPERBOTDETECTOR",
            "DesignCollective_ScalperBotDetector",
            97,
            2,
            1.15,
            95.9,
            "ScalperBotDetector_FounderPitch_ua_fingerprint_dup_Evt081"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_checkout_speed_ms_082",
            "checkout_speed_ms_volunteerdrive",
            "INDEX_COVERED_SCALPERBOTDETECTOR",
            "CloudNativeChapter_ScalperBotDetector",
            116,
            3,
            1.3,
            92.4,
            "ScalperBotDetector_VolunteerDrive_checkout_speed_ms_Evt082"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_bulk_ip_subnet_083",
            "bulk_ip_subnet_cluborientation",
            "WS_FANOUT_SHARD_SCALPERBOTDETECTOR",
            "EngineeringGuild_ScalperBotDetector",
            145,
            4,
            1.45,
            89.0,
            "ScalperBotDetector_ClubOrientation_bulk_ip_subnet_Evt083"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_resale_pattern_084",
            "resale_pattern_certificationexam",
            "BATCH_ASYNC_JOB_SCALPERBOTDETECTOR",
            "CyberDefenseLab_ScalperBotDetector",
            120,
            5,
            1.6,
            92.4,
            "ScalperBotDetector_CertificationExam_resale_pattern_Evt084"
        ));
        return entries;
    }

    private static List<ScalperBotDetectorPolicyRule> loadStageEpsilonPolicies() {
        List<ScalperBotDetectorPolicyRule> entries = new ArrayList<>(22);
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ticket_void_flag_085",
            "ticket_void_flag_volunteerdrive",
            "PDF_RENDER_POOL_SCALPERBOTDETECTOR",
            "DataScienceClub_ScalperBotDetector",
            244,
            1,
            1.75,
            84.6,
            "ScalperBotDetector_VolunteerDrive_ticket_void_flag_Evt085"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ua_fingerprint_dup_086",
            "ua_fingerprint_dup_cluborientation",
            "TX_PESSIMISTIC_SCALPERBOTDETECTOR",
            "AthleticsCouncil_ScalperBotDetector",
            33,
            2,
            1.9,
            97.0,
            "ScalperBotDetector_ClubOrientation_ua_fingerprint_dup_Evt086"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_checkout_speed_ms_087",
            "checkout_speed_ms_certificationexam",
            "INDEX_COVERED_SCALPERBOTDETECTOR",
            "FinTechForum_ScalperBotDetector",
            52,
            3,
            2.05,
            93.6,
            "ScalperBotDetector_CertificationExam_checkout_speed_ms_Evt087"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_bulk_ip_subnet_088",
            "bulk_ip_subnet_techsymposium",
            "WS_FANOUT_SHARD_SCALPERBOTDETECTOR",
            "EntrepreneurCell_ScalperBotDetector",
            81,
            4,
            1.0,
            90.2,
            "ScalperBotDetector_TechSymposium_bulk_ip_subnet_Evt088"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_resale_pattern_089",
            "resale_pattern_culturalfest",
            "BATCH_ASYNC_JOB_SCALPERBOTDETECTOR",
            "RoboticsSociety_ScalperBotDetector",
            140,
            5,
            1.15,
            86.4,
            "ScalperBotDetector_CulturalFest_resale_pattern_Evt089"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ticket_void_flag_090",
            "ticket_void_flag_sportsleague",
            "SANDBOX_WEBHOOK_SCALPERBOTDETECTOR",
            "DataScienceClub_ScalperBotDetector",
            204,
            1,
            1.3,
            89.6,
            "ScalperBotDetector_SportsLeague_ticket_void_flag_Evt090"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ua_fingerprint_dup_091",
            "ua_fingerprint_dup_researchcolloquium",
            "PDF_RENDER_POOL_SCALPERBOTDETECTOR",
            "AthleticsCouncil_ScalperBotDetector",
            268,
            2,
            1.45,
            84.6,
            "ScalperBotDetector_ResearchColloquium_ua_fingerprint_dup_Evt091"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_checkout_speed_ms_092",
            "checkout_speed_ms_opensourceday",
            "TX_PESSIMISTIC_SCALPERBOTDETECTOR",
            "FinTechForum_ScalperBotDetector",
            57,
            3,
            1.6,
            97.0,
            "ScalperBotDetector_OpenSourceDay_checkout_speed_ms_Evt092"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_bulk_ip_subnet_093",
            "bulk_ip_subnet_keynoteplenary",
            "INDEX_COVERED_SCALPERBOTDETECTOR",
            "EntrepreneurCell_ScalperBotDetector",
            76,
            4,
            1.75,
            93.6,
            "ScalperBotDetector_KeynotePlenary_bulk_ip_subnet_Evt093"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_resale_pattern_094",
            "resale_pattern_paneldebate",
            "WS_FANOUT_SHARD_SCALPERBOTDETECTOR",
            "RoboticsSociety_ScalperBotDetector",
            105,
            5,
            1.9,
            90.2,
            "ScalperBotDetector_PanelDebate_resale_pattern_Evt094"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ticket_void_flag_095",
            "ticket_void_flag_campushackathon",
            "BATCH_ASYNC_JOB_SCALPERBOTDETECTOR",
            "DataScienceClub_ScalperBotDetector",
            164,
            1,
            2.05,
            86.4,
            "ScalperBotDetector_CampusHackathon_ticket_void_flag_Evt095"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ua_fingerprint_dup_096",
            "ua_fingerprint_dup_workshoplab",
            "SANDBOX_WEBHOOK_SCALPERBOTDETECTOR",
            "AthleticsCouncil_ScalperBotDetector",
            228,
            2,
            1.0,
            89.6,
            "ScalperBotDetector_WorkshopLab_ua_fingerprint_dup_Evt096"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_checkout_speed_ms_097",
            "checkout_speed_ms_careerexpo",
            "PDF_RENDER_POOL_SCALPERBOTDETECTOR",
            "FinTechForum_ScalperBotDetector",
            292,
            3,
            1.15,
            84.6,
            "ScalperBotDetector_CareerExpo_checkout_speed_ms_Evt097"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_bulk_ip_subnet_098",
            "bulk_ip_subnet_alumnisummit",
            "TX_PESSIMISTIC_SCALPERBOTDETECTOR",
            "EntrepreneurCell_ScalperBotDetector",
            81,
            4,
            1.3,
            97.0,
            "ScalperBotDetector_AlumniSummit_bulk_ip_subnet_Evt098"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_resale_pattern_099",
            "resale_pattern_founderpitch",
            "INDEX_COVERED_SCALPERBOTDETECTOR",
            "RoboticsSociety_ScalperBotDetector",
            100,
            5,
            1.45,
            93.6,
            "ScalperBotDetector_FounderPitch_resale_pattern_Evt099"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ticket_void_flag_100",
            "ticket_void_flag_volunteerdrive",
            "WS_FANOUT_SHARD_SCALPERBOTDETECTOR",
            "DataScienceClub_ScalperBotDetector",
            129,
            1,
            1.6,
            90.2,
            "ScalperBotDetector_VolunteerDrive_ticket_void_flag_Evt100"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ua_fingerprint_dup_101",
            "ua_fingerprint_dup_cluborientation",
            "BATCH_ASYNC_JOB_SCALPERBOTDETECTOR",
            "AthleticsCouncil_ScalperBotDetector",
            188,
            2,
            1.75,
            86.4,
            "ScalperBotDetector_ClubOrientation_ua_fingerprint_dup_Evt101"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_checkout_speed_ms_102",
            "checkout_speed_ms_certificationexam",
            "SANDBOX_WEBHOOK_SCALPERBOTDETECTOR",
            "FinTechForum_ScalperBotDetector",
            252,
            3,
            1.9,
            89.6,
            "ScalperBotDetector_CertificationExam_checkout_speed_ms_Evt102"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_bulk_ip_subnet_103",
            "bulk_ip_subnet_techsymposium",
            "PDF_RENDER_POOL_SCALPERBOTDETECTOR",
            "EntrepreneurCell_ScalperBotDetector",
            316,
            4,
            2.05,
            84.6,
            "ScalperBotDetector_TechSymposium_bulk_ip_subnet_Evt103"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_resale_pattern_104",
            "resale_pattern_culturalfest",
            "TX_PESSIMISTIC_SCALPERBOTDETECTOR",
            "RoboticsSociety_ScalperBotDetector",
            105,
            5,
            1.0,
            97.0,
            "ScalperBotDetector_CulturalFest_resale_pattern_Evt104"
        ));
        entries.add(new ScalperBotDetectorPolicyRule(
            "es_scalper_bot_detector_ticket_void_flag_105",
            "ticket_void_flag_sportsleague",
            "INDEX_COVERED_SCALPERBOTDETECTOR",
            "DataScienceClub_ScalperBotDetector",
            40,
            1,
            1.15,
            93.6,
            "ScalperBotDetector_SportsLeague_ticket_void_flag_Evt105"
        ));
        return entries;
    }

    public double computeScalperBotDetectorUaFingerprintDupSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ScalperBotDetector.ua_fingerprint_dup");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeScalperBotDetectorCheckoutSpeedMsSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ScalperBotDetector.checkout_speed_ms");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeScalperBotDetectorBulkIpSubnetSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ScalperBotDetector.bulk_ip_subnet");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeScalperBotDetectorResalePatternSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ScalperBotDetector.resale_pattern");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeScalperBotDetectorTicketVoidFlagSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ScalperBotDetector.ticket_void_flag");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
