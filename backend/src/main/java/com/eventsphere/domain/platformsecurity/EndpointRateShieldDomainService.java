package com.eventsphere.domain.platformsecurity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class EndpointRateShieldDomainService {

    public record EndpointRateShieldPolicyRule(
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

    public record EndpointRateShieldAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<EndpointRateShieldPolicyRule> violations
    ) {}

    private final Map<String, EndpointRateShieldPolicyRule> policyCatalog = new LinkedHashMap<>();

    public EndpointRateShieldDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<EndpointRateShieldPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public EndpointRateShieldAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<EndpointRateShieldPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new EndpointRateShieldAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<EndpointRateShieldPolicyRule> loadStageAlphaPolicies() {
        List<EndpointRateShieldPolicyRule> entries = new ArrayList<>(22);
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_login_5_per_min_001",
            "login_5_per_min_techsymposium",
            "INDEX_COVERED_ENDPOINTRATESHIELD",
            "RoboticsSociety_EndpointRateShield",
            44,
            2,
            1.15,
            96.0,
            "EndpointRateShield_TechSymposium_login_5_per_min_Evt001"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_booking_lock_burst_002",
            "booking_lock_burst_culturalfest",
            "WS_FANOUT_SHARD_ENDPOINTRATESHIELD",
            "DataScienceClub_EndpointRateShield",
            73,
            3,
            1.3,
            92.6,
            "EndpointRateShield_CulturalFest_booking_lock_burst_Evt002"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_qr_scan_kiosk_tps_003",
            "qr_scan_kiosk_tps_sportsleague",
            "BATCH_ASYNC_JOB_ENDPOINTRATESHIELD",
            "AthleticsCouncil_EndpointRateShield",
            132,
            4,
            1.45,
            88.8,
            "EndpointRateShield_SportsLeague_qr_scan_kiosk_tps_Evt003"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_sliding_window_key_004",
            "sliding_window_key_researchcolloquium",
            "SANDBOX_WEBHOOK_ENDPOINTRATESHIELD",
            "FinTechForum_EndpointRateShield",
            196,
            5,
            1.6,
            84.8,
            "EndpointRateShield_ResearchColloquium_sliding_window_key_Evt004"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_retry_after_hdr_005",
            "retry_after_hdr_opensourceday",
            "PDF_RENDER_POOL_ENDPOINTRATESHIELD",
            "EntrepreneurCell_EndpointRateShield",
            260,
            1,
            1.75,
            79.8,
            "EndpointRateShield_OpenSourceDay_retry_after_hdr_Evt005"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_login_5_per_min_006",
            "login_5_per_min_keynoteplenary",
            "TX_PESSIMISTIC_ENDPOINTRATESHIELD",
            "RoboticsSociety_EndpointRateShield",
            49,
            2,
            1.9,
            97.0,
            "EndpointRateShield_KeynotePlenary_login_5_per_min_Evt006"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_booking_lock_burst_007",
            "booking_lock_burst_paneldebate",
            "INDEX_COVERED_ENDPOINTRATESHIELD",
            "DataScienceClub_EndpointRateShield",
            68,
            3,
            2.05,
            96.0,
            "EndpointRateShield_PanelDebate_booking_lock_burst_Evt007"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_qr_scan_kiosk_tps_008",
            "qr_scan_kiosk_tps_campushackathon",
            "WS_FANOUT_SHARD_ENDPOINTRATESHIELD",
            "AthleticsCouncil_EndpointRateShield",
            97,
            4,
            1.0,
            92.6,
            "EndpointRateShield_CampusHackathon_qr_scan_kiosk_tps_Evt008"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_sliding_window_key_009",
            "sliding_window_key_workshoplab",
            "BATCH_ASYNC_JOB_ENDPOINTRATESHIELD",
            "FinTechForum_EndpointRateShield",
            156,
            5,
            1.15,
            88.8,
            "EndpointRateShield_WorkshopLab_sliding_window_key_Evt009"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_retry_after_hdr_010",
            "retry_after_hdr_careerexpo",
            "SANDBOX_WEBHOOK_ENDPOINTRATESHIELD",
            "EntrepreneurCell_EndpointRateShield",
            220,
            1,
            1.3,
            84.8,
            "EndpointRateShield_CareerExpo_retry_after_hdr_Evt010"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_login_5_per_min_011",
            "login_5_per_min_alumnisummit",
            "PDF_RENDER_POOL_ENDPOINTRATESHIELD",
            "RoboticsSociety_EndpointRateShield",
            284,
            2,
            1.45,
            79.8,
            "EndpointRateShield_AlumniSummit_login_5_per_min_Evt011"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_booking_lock_burst_012",
            "booking_lock_burst_founderpitch",
            "TX_PESSIMISTIC_ENDPOINTRATESHIELD",
            "DataScienceClub_EndpointRateShield",
            73,
            3,
            1.6,
            97.0,
            "EndpointRateShield_FounderPitch_booking_lock_burst_Evt012"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_qr_scan_kiosk_tps_013",
            "qr_scan_kiosk_tps_volunteerdrive",
            "INDEX_COVERED_ENDPOINTRATESHIELD",
            "AthleticsCouncil_EndpointRateShield",
            92,
            4,
            1.75,
            96.0,
            "EndpointRateShield_VolunteerDrive_qr_scan_kiosk_tps_Evt013"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_sliding_window_key_014",
            "sliding_window_key_cluborientation",
            "WS_FANOUT_SHARD_ENDPOINTRATESHIELD",
            "FinTechForum_EndpointRateShield",
            121,
            5,
            1.9,
            92.6,
            "EndpointRateShield_ClubOrientation_sliding_window_key_Evt014"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_retry_after_hdr_015",
            "retry_after_hdr_certificationexam",
            "BATCH_ASYNC_JOB_ENDPOINTRATESHIELD",
            "EntrepreneurCell_EndpointRateShield",
            180,
            1,
            2.05,
            88.8,
            "EndpointRateShield_CertificationExam_retry_after_hdr_Evt015"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_login_5_per_min_016",
            "login_5_per_min_techsymposium",
            "SANDBOX_WEBHOOK_ENDPOINTRATESHIELD",
            "RoboticsSociety_EndpointRateShield",
            244,
            2,
            1.0,
            84.8,
            "EndpointRateShield_TechSymposium_login_5_per_min_Evt016"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_booking_lock_burst_017",
            "booking_lock_burst_culturalfest",
            "PDF_RENDER_POOL_ENDPOINTRATESHIELD",
            "DataScienceClub_EndpointRateShield",
            308,
            3,
            1.15,
            79.8,
            "EndpointRateShield_CulturalFest_booking_lock_burst_Evt017"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_qr_scan_kiosk_tps_018",
            "qr_scan_kiosk_tps_sportsleague",
            "TX_PESSIMISTIC_ENDPOINTRATESHIELD",
            "AthleticsCouncil_EndpointRateShield",
            97,
            4,
            1.3,
            97.0,
            "EndpointRateShield_SportsLeague_qr_scan_kiosk_tps_Evt018"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_sliding_window_key_019",
            "sliding_window_key_researchcolloquium",
            "INDEX_COVERED_ENDPOINTRATESHIELD",
            "FinTechForum_EndpointRateShield",
            116,
            5,
            1.45,
            96.0,
            "EndpointRateShield_ResearchColloquium_sliding_window_key_Evt019"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_retry_after_hdr_020",
            "retry_after_hdr_opensourceday",
            "WS_FANOUT_SHARD_ENDPOINTRATESHIELD",
            "EntrepreneurCell_EndpointRateShield",
            145,
            1,
            1.6,
            92.6,
            "EndpointRateShield_OpenSourceDay_retry_after_hdr_Evt020"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_login_5_per_min_021",
            "login_5_per_min_keynoteplenary",
            "BATCH_ASYNC_JOB_ENDPOINTRATESHIELD",
            "RoboticsSociety_EndpointRateShield",
            120,
            2,
            1.75,
            88.8,
            "EndpointRateShield_KeynotePlenary_login_5_per_min_Evt021"
        ));
        return entries;
    }

    private static List<EndpointRateShieldPolicyRule> loadStageBetaPolicies() {
        List<EndpointRateShieldPolicyRule> entries = new ArrayList<>(22);
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_booking_lock_burst_022",
            "booking_lock_burst_researchcolloquium",
            "PDF_RENDER_POOL_ENDPOINTRATESHIELD",
            "DesignCollective_EndpointRateShield",
            244,
            3,
            1.9,
            81.0,
            "EndpointRateShield_ResearchColloquium_booking_lock_burst_Evt022"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_qr_scan_kiosk_tps_023",
            "qr_scan_kiosk_tps_opensourceday",
            "TX_PESSIMISTIC_ENDPOINTRATESHIELD",
            "CloudNativeChapter_EndpointRateShield",
            33,
            4,
            2.05,
            93.5,
            "EndpointRateShield_OpenSourceDay_qr_scan_kiosk_tps_Evt023"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_sliding_window_key_024",
            "sliding_window_key_keynoteplenary",
            "INDEX_COVERED_ENDPOINTRATESHIELD",
            "EngineeringGuild_EndpointRateShield",
            52,
            5,
            1.0,
            97.0,
            "EndpointRateShield_KeynotePlenary_sliding_window_key_Evt024"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_retry_after_hdr_025",
            "retry_after_hdr_paneldebate",
            "WS_FANOUT_SHARD_ENDPOINTRATESHIELD",
            "CyberDefenseLab_EndpointRateShield",
            81,
            1,
            1.15,
            93.8,
            "EndpointRateShield_PanelDebate_retry_after_hdr_Evt025"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_login_5_per_min_026",
            "login_5_per_min_campushackathon",
            "BATCH_ASYNC_JOB_ENDPOINTRATESHIELD",
            "DebateUnion_EndpointRateShield",
            140,
            2,
            1.3,
            90.0,
            "EndpointRateShield_CampusHackathon_login_5_per_min_Evt026"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_booking_lock_burst_027",
            "booking_lock_burst_workshoplab",
            "SANDBOX_WEBHOOK_ENDPOINTRATESHIELD",
            "DesignCollective_EndpointRateShield",
            204,
            3,
            1.45,
            86.0,
            "EndpointRateShield_WorkshopLab_booking_lock_burst_Evt027"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_qr_scan_kiosk_tps_028",
            "qr_scan_kiosk_tps_careerexpo",
            "PDF_RENDER_POOL_ENDPOINTRATESHIELD",
            "CloudNativeChapter_EndpointRateShield",
            268,
            4,
            1.6,
            81.0,
            "EndpointRateShield_CareerExpo_qr_scan_kiosk_tps_Evt028"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_sliding_window_key_029",
            "sliding_window_key_alumnisummit",
            "TX_PESSIMISTIC_ENDPOINTRATESHIELD",
            "EngineeringGuild_EndpointRateShield",
            57,
            5,
            1.75,
            93.5,
            "EndpointRateShield_AlumniSummit_sliding_window_key_Evt029"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_retry_after_hdr_030",
            "retry_after_hdr_founderpitch",
            "INDEX_COVERED_ENDPOINTRATESHIELD",
            "CyberDefenseLab_EndpointRateShield",
            76,
            1,
            1.9,
            97.0,
            "EndpointRateShield_FounderPitch_retry_after_hdr_Evt030"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_login_5_per_min_031",
            "login_5_per_min_volunteerdrive",
            "WS_FANOUT_SHARD_ENDPOINTRATESHIELD",
            "DebateUnion_EndpointRateShield",
            105,
            2,
            2.05,
            93.8,
            "EndpointRateShield_VolunteerDrive_login_5_per_min_Evt031"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_booking_lock_burst_032",
            "booking_lock_burst_cluborientation",
            "BATCH_ASYNC_JOB_ENDPOINTRATESHIELD",
            "DesignCollective_EndpointRateShield",
            164,
            3,
            1.0,
            90.0,
            "EndpointRateShield_ClubOrientation_booking_lock_burst_Evt032"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_qr_scan_kiosk_tps_033",
            "qr_scan_kiosk_tps_certificationexam",
            "SANDBOX_WEBHOOK_ENDPOINTRATESHIELD",
            "CloudNativeChapter_EndpointRateShield",
            228,
            4,
            1.15,
            86.0,
            "EndpointRateShield_CertificationExam_qr_scan_kiosk_tps_Evt033"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_sliding_window_key_034",
            "sliding_window_key_techsymposium",
            "PDF_RENDER_POOL_ENDPOINTRATESHIELD",
            "EngineeringGuild_EndpointRateShield",
            292,
            5,
            1.3,
            81.0,
            "EndpointRateShield_TechSymposium_sliding_window_key_Evt034"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_retry_after_hdr_035",
            "retry_after_hdr_culturalfest",
            "TX_PESSIMISTIC_ENDPOINTRATESHIELD",
            "CyberDefenseLab_EndpointRateShield",
            81,
            1,
            1.45,
            93.5,
            "EndpointRateShield_CulturalFest_retry_after_hdr_Evt035"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_login_5_per_min_036",
            "login_5_per_min_sportsleague",
            "INDEX_COVERED_ENDPOINTRATESHIELD",
            "DebateUnion_EndpointRateShield",
            100,
            2,
            1.6,
            97.0,
            "EndpointRateShield_SportsLeague_login_5_per_min_Evt036"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_booking_lock_burst_037",
            "booking_lock_burst_researchcolloquium",
            "WS_FANOUT_SHARD_ENDPOINTRATESHIELD",
            "DesignCollective_EndpointRateShield",
            129,
            3,
            1.75,
            93.8,
            "EndpointRateShield_ResearchColloquium_booking_lock_burst_Evt037"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_qr_scan_kiosk_tps_038",
            "qr_scan_kiosk_tps_opensourceday",
            "BATCH_ASYNC_JOB_ENDPOINTRATESHIELD",
            "CloudNativeChapter_EndpointRateShield",
            188,
            4,
            1.9,
            90.0,
            "EndpointRateShield_OpenSourceDay_qr_scan_kiosk_tps_Evt038"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_sliding_window_key_039",
            "sliding_window_key_keynoteplenary",
            "SANDBOX_WEBHOOK_ENDPOINTRATESHIELD",
            "EngineeringGuild_EndpointRateShield",
            252,
            5,
            2.05,
            86.0,
            "EndpointRateShield_KeynotePlenary_sliding_window_key_Evt039"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_retry_after_hdr_040",
            "retry_after_hdr_paneldebate",
            "PDF_RENDER_POOL_ENDPOINTRATESHIELD",
            "CyberDefenseLab_EndpointRateShield",
            316,
            1,
            1.0,
            81.0,
            "EndpointRateShield_PanelDebate_retry_after_hdr_Evt040"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_login_5_per_min_041",
            "login_5_per_min_campushackathon",
            "TX_PESSIMISTIC_ENDPOINTRATESHIELD",
            "DebateUnion_EndpointRateShield",
            105,
            2,
            1.15,
            93.5,
            "EndpointRateShield_CampusHackathon_login_5_per_min_Evt041"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_booking_lock_burst_042",
            "booking_lock_burst_workshoplab",
            "INDEX_COVERED_ENDPOINTRATESHIELD",
            "DesignCollective_EndpointRateShield",
            40,
            3,
            1.3,
            97.0,
            "EndpointRateShield_WorkshopLab_booking_lock_burst_Evt042"
        ));
        return entries;
    }

    private static List<EndpointRateShieldPolicyRule> loadStageGammaPolicies() {
        List<EndpointRateShieldPolicyRule> entries = new ArrayList<>(22);
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_qr_scan_kiosk_tps_043",
            "qr_scan_kiosk_tps_paneldebate",
            "BATCH_ASYNC_JOB_ENDPOINTRATESHIELD",
            "FinTechForum_EndpointRateShield",
            124,
            4,
            1.45,
            91.2,
            "EndpointRateShield_PanelDebate_qr_scan_kiosk_tps_Evt043"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_sliding_window_key_044",
            "sliding_window_key_campushackathon",
            "SANDBOX_WEBHOOK_ENDPOINTRATESHIELD",
            "EntrepreneurCell_EndpointRateShield",
            188,
            5,
            1.6,
            87.2,
            "EndpointRateShield_CampusHackathon_sliding_window_key_Evt044"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_retry_after_hdr_045",
            "retry_after_hdr_workshoplab",
            "PDF_RENDER_POOL_ENDPOINTRATESHIELD",
            "RoboticsSociety_EndpointRateShield",
            252,
            1,
            1.75,
            82.2,
            "EndpointRateShield_WorkshopLab_retry_after_hdr_Evt045"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_login_5_per_min_046",
            "login_5_per_min_careerexpo",
            "TX_PESSIMISTIC_ENDPOINTRATESHIELD",
            "DataScienceClub_EndpointRateShield",
            41,
            2,
            1.9,
            94.7,
            "EndpointRateShield_CareerExpo_login_5_per_min_Evt046"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_booking_lock_burst_047",
            "booking_lock_burst_alumnisummit",
            "INDEX_COVERED_ENDPOINTRATESHIELD",
            "AthleticsCouncil_EndpointRateShield",
            60,
            3,
            2.05,
            91.2,
            "EndpointRateShield_AlumniSummit_booking_lock_burst_Evt047"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_qr_scan_kiosk_tps_048",
            "qr_scan_kiosk_tps_founderpitch",
            "WS_FANOUT_SHARD_ENDPOINTRATESHIELD",
            "FinTechForum_EndpointRateShield",
            89,
            4,
            1.0,
            95.0,
            "EndpointRateShield_FounderPitch_qr_scan_kiosk_tps_Evt048"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_sliding_window_key_049",
            "sliding_window_key_volunteerdrive",
            "BATCH_ASYNC_JOB_ENDPOINTRATESHIELD",
            "EntrepreneurCell_EndpointRateShield",
            148,
            5,
            1.15,
            91.2,
            "EndpointRateShield_VolunteerDrive_sliding_window_key_Evt049"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_retry_after_hdr_050",
            "retry_after_hdr_cluborientation",
            "SANDBOX_WEBHOOK_ENDPOINTRATESHIELD",
            "RoboticsSociety_EndpointRateShield",
            212,
            1,
            1.3,
            87.2,
            "EndpointRateShield_ClubOrientation_retry_after_hdr_Evt050"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_login_5_per_min_051",
            "login_5_per_min_certificationexam",
            "PDF_RENDER_POOL_ENDPOINTRATESHIELD",
            "DataScienceClub_EndpointRateShield",
            276,
            2,
            1.45,
            82.2,
            "EndpointRateShield_CertificationExam_login_5_per_min_Evt051"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_booking_lock_burst_052",
            "booking_lock_burst_techsymposium",
            "TX_PESSIMISTIC_ENDPOINTRATESHIELD",
            "AthleticsCouncil_EndpointRateShield",
            65,
            3,
            1.6,
            94.7,
            "EndpointRateShield_TechSymposium_booking_lock_burst_Evt052"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_qr_scan_kiosk_tps_053",
            "qr_scan_kiosk_tps_culturalfest",
            "INDEX_COVERED_ENDPOINTRATESHIELD",
            "FinTechForum_EndpointRateShield",
            84,
            4,
            1.75,
            91.2,
            "EndpointRateShield_CulturalFest_qr_scan_kiosk_tps_Evt053"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_sliding_window_key_054",
            "sliding_window_key_sportsleague",
            "WS_FANOUT_SHARD_ENDPOINTRATESHIELD",
            "EntrepreneurCell_EndpointRateShield",
            113,
            5,
            1.9,
            95.0,
            "EndpointRateShield_SportsLeague_sliding_window_key_Evt054"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_retry_after_hdr_055",
            "retry_after_hdr_researchcolloquium",
            "BATCH_ASYNC_JOB_ENDPOINTRATESHIELD",
            "RoboticsSociety_EndpointRateShield",
            172,
            1,
            2.05,
            91.2,
            "EndpointRateShield_ResearchColloquium_retry_after_hdr_Evt055"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_login_5_per_min_056",
            "login_5_per_min_opensourceday",
            "SANDBOX_WEBHOOK_ENDPOINTRATESHIELD",
            "DataScienceClub_EndpointRateShield",
            236,
            2,
            1.0,
            87.2,
            "EndpointRateShield_OpenSourceDay_login_5_per_min_Evt056"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_booking_lock_burst_057",
            "booking_lock_burst_keynoteplenary",
            "PDF_RENDER_POOL_ENDPOINTRATESHIELD",
            "AthleticsCouncil_EndpointRateShield",
            300,
            3,
            1.15,
            82.2,
            "EndpointRateShield_KeynotePlenary_booking_lock_burst_Evt057"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_qr_scan_kiosk_tps_058",
            "qr_scan_kiosk_tps_paneldebate",
            "TX_PESSIMISTIC_ENDPOINTRATESHIELD",
            "FinTechForum_EndpointRateShield",
            89,
            4,
            1.3,
            94.7,
            "EndpointRateShield_PanelDebate_qr_scan_kiosk_tps_Evt058"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_sliding_window_key_059",
            "sliding_window_key_campushackathon",
            "INDEX_COVERED_ENDPOINTRATESHIELD",
            "EntrepreneurCell_EndpointRateShield",
            108,
            5,
            1.45,
            91.2,
            "EndpointRateShield_CampusHackathon_sliding_window_key_Evt059"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_retry_after_hdr_060",
            "retry_after_hdr_workshoplab",
            "WS_FANOUT_SHARD_ENDPOINTRATESHIELD",
            "RoboticsSociety_EndpointRateShield",
            137,
            1,
            1.6,
            95.0,
            "EndpointRateShield_WorkshopLab_retry_after_hdr_Evt060"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_login_5_per_min_061",
            "login_5_per_min_careerexpo",
            "BATCH_ASYNC_JOB_ENDPOINTRATESHIELD",
            "DataScienceClub_EndpointRateShield",
            196,
            2,
            1.75,
            91.2,
            "EndpointRateShield_CareerExpo_login_5_per_min_Evt061"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_booking_lock_burst_062",
            "booking_lock_burst_alumnisummit",
            "SANDBOX_WEBHOOK_ENDPOINTRATESHIELD",
            "AthleticsCouncil_EndpointRateShield",
            260,
            3,
            1.9,
            87.2,
            "EndpointRateShield_AlumniSummit_booking_lock_burst_Evt062"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_qr_scan_kiosk_tps_063",
            "qr_scan_kiosk_tps_founderpitch",
            "PDF_RENDER_POOL_ENDPOINTRATESHIELD",
            "FinTechForum_EndpointRateShield",
            240,
            4,
            2.05,
            82.2,
            "EndpointRateShield_FounderPitch_qr_scan_kiosk_tps_Evt063"
        ));
        return entries;
    }

    private static List<EndpointRateShieldPolicyRule> loadStageDeltaPolicies() {
        List<EndpointRateShieldPolicyRule> entries = new ArrayList<>(22);
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_sliding_window_key_064",
            "sliding_window_key_careerexpo",
            "INDEX_COVERED_ENDPOINTRATESHIELD",
            "CyberDefenseLab_EndpointRateShield",
            44,
            5,
            1.0,
            92.4,
            "EndpointRateShield_CareerExpo_sliding_window_key_Evt064"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_retry_after_hdr_065",
            "retry_after_hdr_alumnisummit",
            "WS_FANOUT_SHARD_ENDPOINTRATESHIELD",
            "DebateUnion_EndpointRateShield",
            73,
            1,
            1.15,
            89.0,
            "EndpointRateShield_AlumniSummit_retry_after_hdr_Evt065"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_login_5_per_min_066",
            "login_5_per_min_founderpitch",
            "BATCH_ASYNC_JOB_ENDPOINTRATESHIELD",
            "DesignCollective_EndpointRateShield",
            132,
            2,
            1.3,
            92.4,
            "EndpointRateShield_FounderPitch_login_5_per_min_Evt066"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_booking_lock_burst_067",
            "booking_lock_burst_volunteerdrive",
            "SANDBOX_WEBHOOK_ENDPOINTRATESHIELD",
            "CloudNativeChapter_EndpointRateShield",
            196,
            3,
            1.45,
            88.4,
            "EndpointRateShield_VolunteerDrive_booking_lock_burst_Evt067"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_qr_scan_kiosk_tps_068",
            "qr_scan_kiosk_tps_cluborientation",
            "PDF_RENDER_POOL_ENDPOINTRATESHIELD",
            "EngineeringGuild_EndpointRateShield",
            260,
            4,
            1.6,
            83.4,
            "EndpointRateShield_ClubOrientation_qr_scan_kiosk_tps_Evt068"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_sliding_window_key_069",
            "sliding_window_key_certificationexam",
            "TX_PESSIMISTIC_ENDPOINTRATESHIELD",
            "CyberDefenseLab_EndpointRateShield",
            49,
            5,
            1.75,
            95.9,
            "EndpointRateShield_CertificationExam_sliding_window_key_Evt069"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_retry_after_hdr_070",
            "retry_after_hdr_techsymposium",
            "INDEX_COVERED_ENDPOINTRATESHIELD",
            "DebateUnion_EndpointRateShield",
            68,
            1,
            1.9,
            92.4,
            "EndpointRateShield_TechSymposium_retry_after_hdr_Evt070"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_login_5_per_min_071",
            "login_5_per_min_culturalfest",
            "WS_FANOUT_SHARD_ENDPOINTRATESHIELD",
            "DesignCollective_EndpointRateShield",
            97,
            2,
            2.05,
            89.0,
            "EndpointRateShield_CulturalFest_login_5_per_min_Evt071"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_booking_lock_burst_072",
            "booking_lock_burst_sportsleague",
            "BATCH_ASYNC_JOB_ENDPOINTRATESHIELD",
            "CloudNativeChapter_EndpointRateShield",
            156,
            3,
            1.0,
            92.4,
            "EndpointRateShield_SportsLeague_booking_lock_burst_Evt072"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_qr_scan_kiosk_tps_073",
            "qr_scan_kiosk_tps_researchcolloquium",
            "SANDBOX_WEBHOOK_ENDPOINTRATESHIELD",
            "EngineeringGuild_EndpointRateShield",
            220,
            4,
            1.15,
            88.4,
            "EndpointRateShield_ResearchColloquium_qr_scan_kiosk_tps_Evt073"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_sliding_window_key_074",
            "sliding_window_key_opensourceday",
            "PDF_RENDER_POOL_ENDPOINTRATESHIELD",
            "CyberDefenseLab_EndpointRateShield",
            284,
            5,
            1.3,
            83.4,
            "EndpointRateShield_OpenSourceDay_sliding_window_key_Evt074"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_retry_after_hdr_075",
            "retry_after_hdr_keynoteplenary",
            "TX_PESSIMISTIC_ENDPOINTRATESHIELD",
            "DebateUnion_EndpointRateShield",
            73,
            1,
            1.45,
            95.9,
            "EndpointRateShield_KeynotePlenary_retry_after_hdr_Evt075"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_login_5_per_min_076",
            "login_5_per_min_paneldebate",
            "INDEX_COVERED_ENDPOINTRATESHIELD",
            "DesignCollective_EndpointRateShield",
            92,
            2,
            1.6,
            92.4,
            "EndpointRateShield_PanelDebate_login_5_per_min_Evt076"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_booking_lock_burst_077",
            "booking_lock_burst_campushackathon",
            "WS_FANOUT_SHARD_ENDPOINTRATESHIELD",
            "CloudNativeChapter_EndpointRateShield",
            121,
            3,
            1.75,
            89.0,
            "EndpointRateShield_CampusHackathon_booking_lock_burst_Evt077"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_qr_scan_kiosk_tps_078",
            "qr_scan_kiosk_tps_workshoplab",
            "BATCH_ASYNC_JOB_ENDPOINTRATESHIELD",
            "EngineeringGuild_EndpointRateShield",
            180,
            4,
            1.9,
            92.4,
            "EndpointRateShield_WorkshopLab_qr_scan_kiosk_tps_Evt078"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_sliding_window_key_079",
            "sliding_window_key_careerexpo",
            "SANDBOX_WEBHOOK_ENDPOINTRATESHIELD",
            "CyberDefenseLab_EndpointRateShield",
            244,
            5,
            2.05,
            88.4,
            "EndpointRateShield_CareerExpo_sliding_window_key_Evt079"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_retry_after_hdr_080",
            "retry_after_hdr_alumnisummit",
            "PDF_RENDER_POOL_ENDPOINTRATESHIELD",
            "DebateUnion_EndpointRateShield",
            308,
            1,
            1.0,
            83.4,
            "EndpointRateShield_AlumniSummit_retry_after_hdr_Evt080"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_login_5_per_min_081",
            "login_5_per_min_founderpitch",
            "TX_PESSIMISTIC_ENDPOINTRATESHIELD",
            "DesignCollective_EndpointRateShield",
            97,
            2,
            1.15,
            95.9,
            "EndpointRateShield_FounderPitch_login_5_per_min_Evt081"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_booking_lock_burst_082",
            "booking_lock_burst_volunteerdrive",
            "INDEX_COVERED_ENDPOINTRATESHIELD",
            "CloudNativeChapter_EndpointRateShield",
            116,
            3,
            1.3,
            92.4,
            "EndpointRateShield_VolunteerDrive_booking_lock_burst_Evt082"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_qr_scan_kiosk_tps_083",
            "qr_scan_kiosk_tps_cluborientation",
            "WS_FANOUT_SHARD_ENDPOINTRATESHIELD",
            "EngineeringGuild_EndpointRateShield",
            145,
            4,
            1.45,
            89.0,
            "EndpointRateShield_ClubOrientation_qr_scan_kiosk_tps_Evt083"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_sliding_window_key_084",
            "sliding_window_key_certificationexam",
            "BATCH_ASYNC_JOB_ENDPOINTRATESHIELD",
            "CyberDefenseLab_EndpointRateShield",
            120,
            5,
            1.6,
            92.4,
            "EndpointRateShield_CertificationExam_sliding_window_key_Evt084"
        ));
        return entries;
    }

    private static List<EndpointRateShieldPolicyRule> loadStageEpsilonPolicies() {
        List<EndpointRateShieldPolicyRule> entries = new ArrayList<>(22);
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_retry_after_hdr_085",
            "retry_after_hdr_volunteerdrive",
            "PDF_RENDER_POOL_ENDPOINTRATESHIELD",
            "DataScienceClub_EndpointRateShield",
            244,
            1,
            1.75,
            84.6,
            "EndpointRateShield_VolunteerDrive_retry_after_hdr_Evt085"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_login_5_per_min_086",
            "login_5_per_min_cluborientation",
            "TX_PESSIMISTIC_ENDPOINTRATESHIELD",
            "AthleticsCouncil_EndpointRateShield",
            33,
            2,
            1.9,
            97.0,
            "EndpointRateShield_ClubOrientation_login_5_per_min_Evt086"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_booking_lock_burst_087",
            "booking_lock_burst_certificationexam",
            "INDEX_COVERED_ENDPOINTRATESHIELD",
            "FinTechForum_EndpointRateShield",
            52,
            3,
            2.05,
            93.6,
            "EndpointRateShield_CertificationExam_booking_lock_burst_Evt087"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_qr_scan_kiosk_tps_088",
            "qr_scan_kiosk_tps_techsymposium",
            "WS_FANOUT_SHARD_ENDPOINTRATESHIELD",
            "EntrepreneurCell_EndpointRateShield",
            81,
            4,
            1.0,
            90.2,
            "EndpointRateShield_TechSymposium_qr_scan_kiosk_tps_Evt088"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_sliding_window_key_089",
            "sliding_window_key_culturalfest",
            "BATCH_ASYNC_JOB_ENDPOINTRATESHIELD",
            "RoboticsSociety_EndpointRateShield",
            140,
            5,
            1.15,
            86.4,
            "EndpointRateShield_CulturalFest_sliding_window_key_Evt089"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_retry_after_hdr_090",
            "retry_after_hdr_sportsleague",
            "SANDBOX_WEBHOOK_ENDPOINTRATESHIELD",
            "DataScienceClub_EndpointRateShield",
            204,
            1,
            1.3,
            89.6,
            "EndpointRateShield_SportsLeague_retry_after_hdr_Evt090"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_login_5_per_min_091",
            "login_5_per_min_researchcolloquium",
            "PDF_RENDER_POOL_ENDPOINTRATESHIELD",
            "AthleticsCouncil_EndpointRateShield",
            268,
            2,
            1.45,
            84.6,
            "EndpointRateShield_ResearchColloquium_login_5_per_min_Evt091"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_booking_lock_burst_092",
            "booking_lock_burst_opensourceday",
            "TX_PESSIMISTIC_ENDPOINTRATESHIELD",
            "FinTechForum_EndpointRateShield",
            57,
            3,
            1.6,
            97.0,
            "EndpointRateShield_OpenSourceDay_booking_lock_burst_Evt092"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_qr_scan_kiosk_tps_093",
            "qr_scan_kiosk_tps_keynoteplenary",
            "INDEX_COVERED_ENDPOINTRATESHIELD",
            "EntrepreneurCell_EndpointRateShield",
            76,
            4,
            1.75,
            93.6,
            "EndpointRateShield_KeynotePlenary_qr_scan_kiosk_tps_Evt093"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_sliding_window_key_094",
            "sliding_window_key_paneldebate",
            "WS_FANOUT_SHARD_ENDPOINTRATESHIELD",
            "RoboticsSociety_EndpointRateShield",
            105,
            5,
            1.9,
            90.2,
            "EndpointRateShield_PanelDebate_sliding_window_key_Evt094"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_retry_after_hdr_095",
            "retry_after_hdr_campushackathon",
            "BATCH_ASYNC_JOB_ENDPOINTRATESHIELD",
            "DataScienceClub_EndpointRateShield",
            164,
            1,
            2.05,
            86.4,
            "EndpointRateShield_CampusHackathon_retry_after_hdr_Evt095"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_login_5_per_min_096",
            "login_5_per_min_workshoplab",
            "SANDBOX_WEBHOOK_ENDPOINTRATESHIELD",
            "AthleticsCouncil_EndpointRateShield",
            228,
            2,
            1.0,
            89.6,
            "EndpointRateShield_WorkshopLab_login_5_per_min_Evt096"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_booking_lock_burst_097",
            "booking_lock_burst_careerexpo",
            "PDF_RENDER_POOL_ENDPOINTRATESHIELD",
            "FinTechForum_EndpointRateShield",
            292,
            3,
            1.15,
            84.6,
            "EndpointRateShield_CareerExpo_booking_lock_burst_Evt097"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_qr_scan_kiosk_tps_098",
            "qr_scan_kiosk_tps_alumnisummit",
            "TX_PESSIMISTIC_ENDPOINTRATESHIELD",
            "EntrepreneurCell_EndpointRateShield",
            81,
            4,
            1.3,
            97.0,
            "EndpointRateShield_AlumniSummit_qr_scan_kiosk_tps_Evt098"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_sliding_window_key_099",
            "sliding_window_key_founderpitch",
            "INDEX_COVERED_ENDPOINTRATESHIELD",
            "RoboticsSociety_EndpointRateShield",
            100,
            5,
            1.45,
            93.6,
            "EndpointRateShield_FounderPitch_sliding_window_key_Evt099"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_retry_after_hdr_100",
            "retry_after_hdr_volunteerdrive",
            "WS_FANOUT_SHARD_ENDPOINTRATESHIELD",
            "DataScienceClub_EndpointRateShield",
            129,
            1,
            1.6,
            90.2,
            "EndpointRateShield_VolunteerDrive_retry_after_hdr_Evt100"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_login_5_per_min_101",
            "login_5_per_min_cluborientation",
            "BATCH_ASYNC_JOB_ENDPOINTRATESHIELD",
            "AthleticsCouncil_EndpointRateShield",
            188,
            2,
            1.75,
            86.4,
            "EndpointRateShield_ClubOrientation_login_5_per_min_Evt101"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_booking_lock_burst_102",
            "booking_lock_burst_certificationexam",
            "SANDBOX_WEBHOOK_ENDPOINTRATESHIELD",
            "FinTechForum_EndpointRateShield",
            252,
            3,
            1.9,
            89.6,
            "EndpointRateShield_CertificationExam_booking_lock_burst_Evt102"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_qr_scan_kiosk_tps_103",
            "qr_scan_kiosk_tps_techsymposium",
            "PDF_RENDER_POOL_ENDPOINTRATESHIELD",
            "EntrepreneurCell_EndpointRateShield",
            316,
            4,
            2.05,
            84.6,
            "EndpointRateShield_TechSymposium_qr_scan_kiosk_tps_Evt103"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_sliding_window_key_104",
            "sliding_window_key_culturalfest",
            "TX_PESSIMISTIC_ENDPOINTRATESHIELD",
            "RoboticsSociety_EndpointRateShield",
            105,
            5,
            1.0,
            97.0,
            "EndpointRateShield_CulturalFest_sliding_window_key_Evt104"
        ));
        entries.add(new EndpointRateShieldPolicyRule(
            "es_endpoint_rate_shield_retry_after_hdr_105",
            "retry_after_hdr_sportsleague",
            "INDEX_COVERED_ENDPOINTRATESHIELD",
            "DataScienceClub_EndpointRateShield",
            40,
            1,
            1.15,
            93.6,
            "EndpointRateShield_SportsLeague_retry_after_hdr_Evt105"
        ));
        return entries;
    }

    public double computeEndpointRateShieldLogin5PerMinSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for EndpointRateShield.login_5_per_min");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeEndpointRateShieldBookingLockBurstSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for EndpointRateShield.booking_lock_burst");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeEndpointRateShieldQrScanKioskTpsSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for EndpointRateShield.qr_scan_kiosk_tps");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeEndpointRateShieldSlidingWindowKeySlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for EndpointRateShield.sliding_window_key");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeEndpointRateShieldRetryAfterHdrSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for EndpointRateShield.retry_after_hdr");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
