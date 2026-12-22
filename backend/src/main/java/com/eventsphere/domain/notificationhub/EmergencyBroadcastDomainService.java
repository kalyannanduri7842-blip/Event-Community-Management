package com.eventsphere.domain.notificationhub;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class EmergencyBroadcastDomainService {

    public record EmergencyBroadcastPolicyRule(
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

    public record EmergencyBroadcastAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<EmergencyBroadcastPolicyRule> violations
    ) {}

    private final Map<String, EmergencyBroadcastPolicyRule> policyCatalog = new LinkedHashMap<>();

    public EmergencyBroadcastDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<EmergencyBroadcastPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public EmergencyBroadcastAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<EmergencyBroadcastPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new EmergencyBroadcastAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<EmergencyBroadcastPolicyRule> loadStageAlphaPolicies() {
        List<EmergencyBroadcastPolicyRule> entries = new ArrayList<>(22);
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_evacuation_banner_001",
            "evacuation_banner_techsymposium",
            "INDEX_COVERED_EMERGENCYBROADCAST",
            "RoboticsSociety_EmergencyBroadcast",
            44,
            2,
            1.15,
            96.0,
            "EmergencyBroadcast_TechSymposium_evacuation_banner_Evt001"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_weather_relocate_002",
            "weather_relocate_culturalfest",
            "WS_FANOUT_SHARD_EMERGENCYBROADCAST",
            "DataScienceClub_EmergencyBroadcast",
            73,
            3,
            1.3,
            92.6,
            "EmergencyBroadcast_CulturalFest_weather_relocate_Evt002"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_sms_fallback_hit_003",
            "sms_fallback_hit_sportsleague",
            "BATCH_ASYNC_JOB_EMERGENCYBROADCAST",
            "AthleticsCouncil_EmergencyBroadcast",
            132,
            4,
            1.45,
            88.8,
            "EmergencyBroadcast_SportsLeague_sms_fallback_hit_Evt003"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_ack_read_receipt_004",
            "ack_read_receipt_researchcolloquium",
            "SANDBOX_WEBHOOK_EMERGENCYBROADCAST",
            "FinTechForum_EmergencyBroadcast",
            196,
            5,
            1.6,
            84.8,
            "EmergencyBroadcast_ResearchColloquium_ack_read_receipt_Evt004"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_incident_thread_005",
            "incident_thread_opensourceday",
            "PDF_RENDER_POOL_EMERGENCYBROADCAST",
            "EntrepreneurCell_EmergencyBroadcast",
            260,
            1,
            1.75,
            79.8,
            "EmergencyBroadcast_OpenSourceDay_incident_thread_Evt005"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_evacuation_banner_006",
            "evacuation_banner_keynoteplenary",
            "TX_PESSIMISTIC_EMERGENCYBROADCAST",
            "RoboticsSociety_EmergencyBroadcast",
            49,
            2,
            1.9,
            97.0,
            "EmergencyBroadcast_KeynotePlenary_evacuation_banner_Evt006"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_weather_relocate_007",
            "weather_relocate_paneldebate",
            "INDEX_COVERED_EMERGENCYBROADCAST",
            "DataScienceClub_EmergencyBroadcast",
            68,
            3,
            2.05,
            96.0,
            "EmergencyBroadcast_PanelDebate_weather_relocate_Evt007"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_sms_fallback_hit_008",
            "sms_fallback_hit_campushackathon",
            "WS_FANOUT_SHARD_EMERGENCYBROADCAST",
            "AthleticsCouncil_EmergencyBroadcast",
            97,
            4,
            1.0,
            92.6,
            "EmergencyBroadcast_CampusHackathon_sms_fallback_hit_Evt008"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_ack_read_receipt_009",
            "ack_read_receipt_workshoplab",
            "BATCH_ASYNC_JOB_EMERGENCYBROADCAST",
            "FinTechForum_EmergencyBroadcast",
            156,
            5,
            1.15,
            88.8,
            "EmergencyBroadcast_WorkshopLab_ack_read_receipt_Evt009"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_incident_thread_010",
            "incident_thread_careerexpo",
            "SANDBOX_WEBHOOK_EMERGENCYBROADCAST",
            "EntrepreneurCell_EmergencyBroadcast",
            220,
            1,
            1.3,
            84.8,
            "EmergencyBroadcast_CareerExpo_incident_thread_Evt010"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_evacuation_banner_011",
            "evacuation_banner_alumnisummit",
            "PDF_RENDER_POOL_EMERGENCYBROADCAST",
            "RoboticsSociety_EmergencyBroadcast",
            284,
            2,
            1.45,
            79.8,
            "EmergencyBroadcast_AlumniSummit_evacuation_banner_Evt011"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_weather_relocate_012",
            "weather_relocate_founderpitch",
            "TX_PESSIMISTIC_EMERGENCYBROADCAST",
            "DataScienceClub_EmergencyBroadcast",
            73,
            3,
            1.6,
            97.0,
            "EmergencyBroadcast_FounderPitch_weather_relocate_Evt012"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_sms_fallback_hit_013",
            "sms_fallback_hit_volunteerdrive",
            "INDEX_COVERED_EMERGENCYBROADCAST",
            "AthleticsCouncil_EmergencyBroadcast",
            92,
            4,
            1.75,
            96.0,
            "EmergencyBroadcast_VolunteerDrive_sms_fallback_hit_Evt013"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_ack_read_receipt_014",
            "ack_read_receipt_cluborientation",
            "WS_FANOUT_SHARD_EMERGENCYBROADCAST",
            "FinTechForum_EmergencyBroadcast",
            121,
            5,
            1.9,
            92.6,
            "EmergencyBroadcast_ClubOrientation_ack_read_receipt_Evt014"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_incident_thread_015",
            "incident_thread_certificationexam",
            "BATCH_ASYNC_JOB_EMERGENCYBROADCAST",
            "EntrepreneurCell_EmergencyBroadcast",
            180,
            1,
            2.05,
            88.8,
            "EmergencyBroadcast_CertificationExam_incident_thread_Evt015"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_evacuation_banner_016",
            "evacuation_banner_techsymposium",
            "SANDBOX_WEBHOOK_EMERGENCYBROADCAST",
            "RoboticsSociety_EmergencyBroadcast",
            244,
            2,
            1.0,
            84.8,
            "EmergencyBroadcast_TechSymposium_evacuation_banner_Evt016"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_weather_relocate_017",
            "weather_relocate_culturalfest",
            "PDF_RENDER_POOL_EMERGENCYBROADCAST",
            "DataScienceClub_EmergencyBroadcast",
            308,
            3,
            1.15,
            79.8,
            "EmergencyBroadcast_CulturalFest_weather_relocate_Evt017"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_sms_fallback_hit_018",
            "sms_fallback_hit_sportsleague",
            "TX_PESSIMISTIC_EMERGENCYBROADCAST",
            "AthleticsCouncil_EmergencyBroadcast",
            97,
            4,
            1.3,
            97.0,
            "EmergencyBroadcast_SportsLeague_sms_fallback_hit_Evt018"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_ack_read_receipt_019",
            "ack_read_receipt_researchcolloquium",
            "INDEX_COVERED_EMERGENCYBROADCAST",
            "FinTechForum_EmergencyBroadcast",
            116,
            5,
            1.45,
            96.0,
            "EmergencyBroadcast_ResearchColloquium_ack_read_receipt_Evt019"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_incident_thread_020",
            "incident_thread_opensourceday",
            "WS_FANOUT_SHARD_EMERGENCYBROADCAST",
            "EntrepreneurCell_EmergencyBroadcast",
            145,
            1,
            1.6,
            92.6,
            "EmergencyBroadcast_OpenSourceDay_incident_thread_Evt020"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_evacuation_banner_021",
            "evacuation_banner_keynoteplenary",
            "BATCH_ASYNC_JOB_EMERGENCYBROADCAST",
            "RoboticsSociety_EmergencyBroadcast",
            120,
            2,
            1.75,
            88.8,
            "EmergencyBroadcast_KeynotePlenary_evacuation_banner_Evt021"
        ));
        return entries;
    }

    private static List<EmergencyBroadcastPolicyRule> loadStageBetaPolicies() {
        List<EmergencyBroadcastPolicyRule> entries = new ArrayList<>(22);
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_weather_relocate_022",
            "weather_relocate_researchcolloquium",
            "PDF_RENDER_POOL_EMERGENCYBROADCAST",
            "DesignCollective_EmergencyBroadcast",
            244,
            3,
            1.9,
            81.0,
            "EmergencyBroadcast_ResearchColloquium_weather_relocate_Evt022"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_sms_fallback_hit_023",
            "sms_fallback_hit_opensourceday",
            "TX_PESSIMISTIC_EMERGENCYBROADCAST",
            "CloudNativeChapter_EmergencyBroadcast",
            33,
            4,
            2.05,
            93.5,
            "EmergencyBroadcast_OpenSourceDay_sms_fallback_hit_Evt023"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_ack_read_receipt_024",
            "ack_read_receipt_keynoteplenary",
            "INDEX_COVERED_EMERGENCYBROADCAST",
            "EngineeringGuild_EmergencyBroadcast",
            52,
            5,
            1.0,
            97.0,
            "EmergencyBroadcast_KeynotePlenary_ack_read_receipt_Evt024"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_incident_thread_025",
            "incident_thread_paneldebate",
            "WS_FANOUT_SHARD_EMERGENCYBROADCAST",
            "CyberDefenseLab_EmergencyBroadcast",
            81,
            1,
            1.15,
            93.8,
            "EmergencyBroadcast_PanelDebate_incident_thread_Evt025"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_evacuation_banner_026",
            "evacuation_banner_campushackathon",
            "BATCH_ASYNC_JOB_EMERGENCYBROADCAST",
            "DebateUnion_EmergencyBroadcast",
            140,
            2,
            1.3,
            90.0,
            "EmergencyBroadcast_CampusHackathon_evacuation_banner_Evt026"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_weather_relocate_027",
            "weather_relocate_workshoplab",
            "SANDBOX_WEBHOOK_EMERGENCYBROADCAST",
            "DesignCollective_EmergencyBroadcast",
            204,
            3,
            1.45,
            86.0,
            "EmergencyBroadcast_WorkshopLab_weather_relocate_Evt027"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_sms_fallback_hit_028",
            "sms_fallback_hit_careerexpo",
            "PDF_RENDER_POOL_EMERGENCYBROADCAST",
            "CloudNativeChapter_EmergencyBroadcast",
            268,
            4,
            1.6,
            81.0,
            "EmergencyBroadcast_CareerExpo_sms_fallback_hit_Evt028"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_ack_read_receipt_029",
            "ack_read_receipt_alumnisummit",
            "TX_PESSIMISTIC_EMERGENCYBROADCAST",
            "EngineeringGuild_EmergencyBroadcast",
            57,
            5,
            1.75,
            93.5,
            "EmergencyBroadcast_AlumniSummit_ack_read_receipt_Evt029"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_incident_thread_030",
            "incident_thread_founderpitch",
            "INDEX_COVERED_EMERGENCYBROADCAST",
            "CyberDefenseLab_EmergencyBroadcast",
            76,
            1,
            1.9,
            97.0,
            "EmergencyBroadcast_FounderPitch_incident_thread_Evt030"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_evacuation_banner_031",
            "evacuation_banner_volunteerdrive",
            "WS_FANOUT_SHARD_EMERGENCYBROADCAST",
            "DebateUnion_EmergencyBroadcast",
            105,
            2,
            2.05,
            93.8,
            "EmergencyBroadcast_VolunteerDrive_evacuation_banner_Evt031"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_weather_relocate_032",
            "weather_relocate_cluborientation",
            "BATCH_ASYNC_JOB_EMERGENCYBROADCAST",
            "DesignCollective_EmergencyBroadcast",
            164,
            3,
            1.0,
            90.0,
            "EmergencyBroadcast_ClubOrientation_weather_relocate_Evt032"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_sms_fallback_hit_033",
            "sms_fallback_hit_certificationexam",
            "SANDBOX_WEBHOOK_EMERGENCYBROADCAST",
            "CloudNativeChapter_EmergencyBroadcast",
            228,
            4,
            1.15,
            86.0,
            "EmergencyBroadcast_CertificationExam_sms_fallback_hit_Evt033"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_ack_read_receipt_034",
            "ack_read_receipt_techsymposium",
            "PDF_RENDER_POOL_EMERGENCYBROADCAST",
            "EngineeringGuild_EmergencyBroadcast",
            292,
            5,
            1.3,
            81.0,
            "EmergencyBroadcast_TechSymposium_ack_read_receipt_Evt034"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_incident_thread_035",
            "incident_thread_culturalfest",
            "TX_PESSIMISTIC_EMERGENCYBROADCAST",
            "CyberDefenseLab_EmergencyBroadcast",
            81,
            1,
            1.45,
            93.5,
            "EmergencyBroadcast_CulturalFest_incident_thread_Evt035"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_evacuation_banner_036",
            "evacuation_banner_sportsleague",
            "INDEX_COVERED_EMERGENCYBROADCAST",
            "DebateUnion_EmergencyBroadcast",
            100,
            2,
            1.6,
            97.0,
            "EmergencyBroadcast_SportsLeague_evacuation_banner_Evt036"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_weather_relocate_037",
            "weather_relocate_researchcolloquium",
            "WS_FANOUT_SHARD_EMERGENCYBROADCAST",
            "DesignCollective_EmergencyBroadcast",
            129,
            3,
            1.75,
            93.8,
            "EmergencyBroadcast_ResearchColloquium_weather_relocate_Evt037"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_sms_fallback_hit_038",
            "sms_fallback_hit_opensourceday",
            "BATCH_ASYNC_JOB_EMERGENCYBROADCAST",
            "CloudNativeChapter_EmergencyBroadcast",
            188,
            4,
            1.9,
            90.0,
            "EmergencyBroadcast_OpenSourceDay_sms_fallback_hit_Evt038"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_ack_read_receipt_039",
            "ack_read_receipt_keynoteplenary",
            "SANDBOX_WEBHOOK_EMERGENCYBROADCAST",
            "EngineeringGuild_EmergencyBroadcast",
            252,
            5,
            2.05,
            86.0,
            "EmergencyBroadcast_KeynotePlenary_ack_read_receipt_Evt039"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_incident_thread_040",
            "incident_thread_paneldebate",
            "PDF_RENDER_POOL_EMERGENCYBROADCAST",
            "CyberDefenseLab_EmergencyBroadcast",
            316,
            1,
            1.0,
            81.0,
            "EmergencyBroadcast_PanelDebate_incident_thread_Evt040"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_evacuation_banner_041",
            "evacuation_banner_campushackathon",
            "TX_PESSIMISTIC_EMERGENCYBROADCAST",
            "DebateUnion_EmergencyBroadcast",
            105,
            2,
            1.15,
            93.5,
            "EmergencyBroadcast_CampusHackathon_evacuation_banner_Evt041"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_weather_relocate_042",
            "weather_relocate_workshoplab",
            "INDEX_COVERED_EMERGENCYBROADCAST",
            "DesignCollective_EmergencyBroadcast",
            40,
            3,
            1.3,
            97.0,
            "EmergencyBroadcast_WorkshopLab_weather_relocate_Evt042"
        ));
        return entries;
    }

    private static List<EmergencyBroadcastPolicyRule> loadStageGammaPolicies() {
        List<EmergencyBroadcastPolicyRule> entries = new ArrayList<>(22);
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_sms_fallback_hit_043",
            "sms_fallback_hit_paneldebate",
            "BATCH_ASYNC_JOB_EMERGENCYBROADCAST",
            "FinTechForum_EmergencyBroadcast",
            124,
            4,
            1.45,
            91.2,
            "EmergencyBroadcast_PanelDebate_sms_fallback_hit_Evt043"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_ack_read_receipt_044",
            "ack_read_receipt_campushackathon",
            "SANDBOX_WEBHOOK_EMERGENCYBROADCAST",
            "EntrepreneurCell_EmergencyBroadcast",
            188,
            5,
            1.6,
            87.2,
            "EmergencyBroadcast_CampusHackathon_ack_read_receipt_Evt044"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_incident_thread_045",
            "incident_thread_workshoplab",
            "PDF_RENDER_POOL_EMERGENCYBROADCAST",
            "RoboticsSociety_EmergencyBroadcast",
            252,
            1,
            1.75,
            82.2,
            "EmergencyBroadcast_WorkshopLab_incident_thread_Evt045"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_evacuation_banner_046",
            "evacuation_banner_careerexpo",
            "TX_PESSIMISTIC_EMERGENCYBROADCAST",
            "DataScienceClub_EmergencyBroadcast",
            41,
            2,
            1.9,
            94.7,
            "EmergencyBroadcast_CareerExpo_evacuation_banner_Evt046"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_weather_relocate_047",
            "weather_relocate_alumnisummit",
            "INDEX_COVERED_EMERGENCYBROADCAST",
            "AthleticsCouncil_EmergencyBroadcast",
            60,
            3,
            2.05,
            91.2,
            "EmergencyBroadcast_AlumniSummit_weather_relocate_Evt047"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_sms_fallback_hit_048",
            "sms_fallback_hit_founderpitch",
            "WS_FANOUT_SHARD_EMERGENCYBROADCAST",
            "FinTechForum_EmergencyBroadcast",
            89,
            4,
            1.0,
            95.0,
            "EmergencyBroadcast_FounderPitch_sms_fallback_hit_Evt048"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_ack_read_receipt_049",
            "ack_read_receipt_volunteerdrive",
            "BATCH_ASYNC_JOB_EMERGENCYBROADCAST",
            "EntrepreneurCell_EmergencyBroadcast",
            148,
            5,
            1.15,
            91.2,
            "EmergencyBroadcast_VolunteerDrive_ack_read_receipt_Evt049"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_incident_thread_050",
            "incident_thread_cluborientation",
            "SANDBOX_WEBHOOK_EMERGENCYBROADCAST",
            "RoboticsSociety_EmergencyBroadcast",
            212,
            1,
            1.3,
            87.2,
            "EmergencyBroadcast_ClubOrientation_incident_thread_Evt050"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_evacuation_banner_051",
            "evacuation_banner_certificationexam",
            "PDF_RENDER_POOL_EMERGENCYBROADCAST",
            "DataScienceClub_EmergencyBroadcast",
            276,
            2,
            1.45,
            82.2,
            "EmergencyBroadcast_CertificationExam_evacuation_banner_Evt051"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_weather_relocate_052",
            "weather_relocate_techsymposium",
            "TX_PESSIMISTIC_EMERGENCYBROADCAST",
            "AthleticsCouncil_EmergencyBroadcast",
            65,
            3,
            1.6,
            94.7,
            "EmergencyBroadcast_TechSymposium_weather_relocate_Evt052"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_sms_fallback_hit_053",
            "sms_fallback_hit_culturalfest",
            "INDEX_COVERED_EMERGENCYBROADCAST",
            "FinTechForum_EmergencyBroadcast",
            84,
            4,
            1.75,
            91.2,
            "EmergencyBroadcast_CulturalFest_sms_fallback_hit_Evt053"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_ack_read_receipt_054",
            "ack_read_receipt_sportsleague",
            "WS_FANOUT_SHARD_EMERGENCYBROADCAST",
            "EntrepreneurCell_EmergencyBroadcast",
            113,
            5,
            1.9,
            95.0,
            "EmergencyBroadcast_SportsLeague_ack_read_receipt_Evt054"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_incident_thread_055",
            "incident_thread_researchcolloquium",
            "BATCH_ASYNC_JOB_EMERGENCYBROADCAST",
            "RoboticsSociety_EmergencyBroadcast",
            172,
            1,
            2.05,
            91.2,
            "EmergencyBroadcast_ResearchColloquium_incident_thread_Evt055"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_evacuation_banner_056",
            "evacuation_banner_opensourceday",
            "SANDBOX_WEBHOOK_EMERGENCYBROADCAST",
            "DataScienceClub_EmergencyBroadcast",
            236,
            2,
            1.0,
            87.2,
            "EmergencyBroadcast_OpenSourceDay_evacuation_banner_Evt056"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_weather_relocate_057",
            "weather_relocate_keynoteplenary",
            "PDF_RENDER_POOL_EMERGENCYBROADCAST",
            "AthleticsCouncil_EmergencyBroadcast",
            300,
            3,
            1.15,
            82.2,
            "EmergencyBroadcast_KeynotePlenary_weather_relocate_Evt057"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_sms_fallback_hit_058",
            "sms_fallback_hit_paneldebate",
            "TX_PESSIMISTIC_EMERGENCYBROADCAST",
            "FinTechForum_EmergencyBroadcast",
            89,
            4,
            1.3,
            94.7,
            "EmergencyBroadcast_PanelDebate_sms_fallback_hit_Evt058"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_ack_read_receipt_059",
            "ack_read_receipt_campushackathon",
            "INDEX_COVERED_EMERGENCYBROADCAST",
            "EntrepreneurCell_EmergencyBroadcast",
            108,
            5,
            1.45,
            91.2,
            "EmergencyBroadcast_CampusHackathon_ack_read_receipt_Evt059"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_incident_thread_060",
            "incident_thread_workshoplab",
            "WS_FANOUT_SHARD_EMERGENCYBROADCAST",
            "RoboticsSociety_EmergencyBroadcast",
            137,
            1,
            1.6,
            95.0,
            "EmergencyBroadcast_WorkshopLab_incident_thread_Evt060"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_evacuation_banner_061",
            "evacuation_banner_careerexpo",
            "BATCH_ASYNC_JOB_EMERGENCYBROADCAST",
            "DataScienceClub_EmergencyBroadcast",
            196,
            2,
            1.75,
            91.2,
            "EmergencyBroadcast_CareerExpo_evacuation_banner_Evt061"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_weather_relocate_062",
            "weather_relocate_alumnisummit",
            "SANDBOX_WEBHOOK_EMERGENCYBROADCAST",
            "AthleticsCouncil_EmergencyBroadcast",
            260,
            3,
            1.9,
            87.2,
            "EmergencyBroadcast_AlumniSummit_weather_relocate_Evt062"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_sms_fallback_hit_063",
            "sms_fallback_hit_founderpitch",
            "PDF_RENDER_POOL_EMERGENCYBROADCAST",
            "FinTechForum_EmergencyBroadcast",
            240,
            4,
            2.05,
            82.2,
            "EmergencyBroadcast_FounderPitch_sms_fallback_hit_Evt063"
        ));
        return entries;
    }

    private static List<EmergencyBroadcastPolicyRule> loadStageDeltaPolicies() {
        List<EmergencyBroadcastPolicyRule> entries = new ArrayList<>(22);
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_ack_read_receipt_064",
            "ack_read_receipt_careerexpo",
            "INDEX_COVERED_EMERGENCYBROADCAST",
            "CyberDefenseLab_EmergencyBroadcast",
            44,
            5,
            1.0,
            92.4,
            "EmergencyBroadcast_CareerExpo_ack_read_receipt_Evt064"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_incident_thread_065",
            "incident_thread_alumnisummit",
            "WS_FANOUT_SHARD_EMERGENCYBROADCAST",
            "DebateUnion_EmergencyBroadcast",
            73,
            1,
            1.15,
            89.0,
            "EmergencyBroadcast_AlumniSummit_incident_thread_Evt065"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_evacuation_banner_066",
            "evacuation_banner_founderpitch",
            "BATCH_ASYNC_JOB_EMERGENCYBROADCAST",
            "DesignCollective_EmergencyBroadcast",
            132,
            2,
            1.3,
            92.4,
            "EmergencyBroadcast_FounderPitch_evacuation_banner_Evt066"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_weather_relocate_067",
            "weather_relocate_volunteerdrive",
            "SANDBOX_WEBHOOK_EMERGENCYBROADCAST",
            "CloudNativeChapter_EmergencyBroadcast",
            196,
            3,
            1.45,
            88.4,
            "EmergencyBroadcast_VolunteerDrive_weather_relocate_Evt067"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_sms_fallback_hit_068",
            "sms_fallback_hit_cluborientation",
            "PDF_RENDER_POOL_EMERGENCYBROADCAST",
            "EngineeringGuild_EmergencyBroadcast",
            260,
            4,
            1.6,
            83.4,
            "EmergencyBroadcast_ClubOrientation_sms_fallback_hit_Evt068"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_ack_read_receipt_069",
            "ack_read_receipt_certificationexam",
            "TX_PESSIMISTIC_EMERGENCYBROADCAST",
            "CyberDefenseLab_EmergencyBroadcast",
            49,
            5,
            1.75,
            95.9,
            "EmergencyBroadcast_CertificationExam_ack_read_receipt_Evt069"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_incident_thread_070",
            "incident_thread_techsymposium",
            "INDEX_COVERED_EMERGENCYBROADCAST",
            "DebateUnion_EmergencyBroadcast",
            68,
            1,
            1.9,
            92.4,
            "EmergencyBroadcast_TechSymposium_incident_thread_Evt070"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_evacuation_banner_071",
            "evacuation_banner_culturalfest",
            "WS_FANOUT_SHARD_EMERGENCYBROADCAST",
            "DesignCollective_EmergencyBroadcast",
            97,
            2,
            2.05,
            89.0,
            "EmergencyBroadcast_CulturalFest_evacuation_banner_Evt071"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_weather_relocate_072",
            "weather_relocate_sportsleague",
            "BATCH_ASYNC_JOB_EMERGENCYBROADCAST",
            "CloudNativeChapter_EmergencyBroadcast",
            156,
            3,
            1.0,
            92.4,
            "EmergencyBroadcast_SportsLeague_weather_relocate_Evt072"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_sms_fallback_hit_073",
            "sms_fallback_hit_researchcolloquium",
            "SANDBOX_WEBHOOK_EMERGENCYBROADCAST",
            "EngineeringGuild_EmergencyBroadcast",
            220,
            4,
            1.15,
            88.4,
            "EmergencyBroadcast_ResearchColloquium_sms_fallback_hit_Evt073"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_ack_read_receipt_074",
            "ack_read_receipt_opensourceday",
            "PDF_RENDER_POOL_EMERGENCYBROADCAST",
            "CyberDefenseLab_EmergencyBroadcast",
            284,
            5,
            1.3,
            83.4,
            "EmergencyBroadcast_OpenSourceDay_ack_read_receipt_Evt074"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_incident_thread_075",
            "incident_thread_keynoteplenary",
            "TX_PESSIMISTIC_EMERGENCYBROADCAST",
            "DebateUnion_EmergencyBroadcast",
            73,
            1,
            1.45,
            95.9,
            "EmergencyBroadcast_KeynotePlenary_incident_thread_Evt075"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_evacuation_banner_076",
            "evacuation_banner_paneldebate",
            "INDEX_COVERED_EMERGENCYBROADCAST",
            "DesignCollective_EmergencyBroadcast",
            92,
            2,
            1.6,
            92.4,
            "EmergencyBroadcast_PanelDebate_evacuation_banner_Evt076"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_weather_relocate_077",
            "weather_relocate_campushackathon",
            "WS_FANOUT_SHARD_EMERGENCYBROADCAST",
            "CloudNativeChapter_EmergencyBroadcast",
            121,
            3,
            1.75,
            89.0,
            "EmergencyBroadcast_CampusHackathon_weather_relocate_Evt077"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_sms_fallback_hit_078",
            "sms_fallback_hit_workshoplab",
            "BATCH_ASYNC_JOB_EMERGENCYBROADCAST",
            "EngineeringGuild_EmergencyBroadcast",
            180,
            4,
            1.9,
            92.4,
            "EmergencyBroadcast_WorkshopLab_sms_fallback_hit_Evt078"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_ack_read_receipt_079",
            "ack_read_receipt_careerexpo",
            "SANDBOX_WEBHOOK_EMERGENCYBROADCAST",
            "CyberDefenseLab_EmergencyBroadcast",
            244,
            5,
            2.05,
            88.4,
            "EmergencyBroadcast_CareerExpo_ack_read_receipt_Evt079"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_incident_thread_080",
            "incident_thread_alumnisummit",
            "PDF_RENDER_POOL_EMERGENCYBROADCAST",
            "DebateUnion_EmergencyBroadcast",
            308,
            1,
            1.0,
            83.4,
            "EmergencyBroadcast_AlumniSummit_incident_thread_Evt080"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_evacuation_banner_081",
            "evacuation_banner_founderpitch",
            "TX_PESSIMISTIC_EMERGENCYBROADCAST",
            "DesignCollective_EmergencyBroadcast",
            97,
            2,
            1.15,
            95.9,
            "EmergencyBroadcast_FounderPitch_evacuation_banner_Evt081"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_weather_relocate_082",
            "weather_relocate_volunteerdrive",
            "INDEX_COVERED_EMERGENCYBROADCAST",
            "CloudNativeChapter_EmergencyBroadcast",
            116,
            3,
            1.3,
            92.4,
            "EmergencyBroadcast_VolunteerDrive_weather_relocate_Evt082"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_sms_fallback_hit_083",
            "sms_fallback_hit_cluborientation",
            "WS_FANOUT_SHARD_EMERGENCYBROADCAST",
            "EngineeringGuild_EmergencyBroadcast",
            145,
            4,
            1.45,
            89.0,
            "EmergencyBroadcast_ClubOrientation_sms_fallback_hit_Evt083"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_ack_read_receipt_084",
            "ack_read_receipt_certificationexam",
            "BATCH_ASYNC_JOB_EMERGENCYBROADCAST",
            "CyberDefenseLab_EmergencyBroadcast",
            120,
            5,
            1.6,
            92.4,
            "EmergencyBroadcast_CertificationExam_ack_read_receipt_Evt084"
        ));
        return entries;
    }

    private static List<EmergencyBroadcastPolicyRule> loadStageEpsilonPolicies() {
        List<EmergencyBroadcastPolicyRule> entries = new ArrayList<>(22);
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_incident_thread_085",
            "incident_thread_volunteerdrive",
            "PDF_RENDER_POOL_EMERGENCYBROADCAST",
            "DataScienceClub_EmergencyBroadcast",
            244,
            1,
            1.75,
            84.6,
            "EmergencyBroadcast_VolunteerDrive_incident_thread_Evt085"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_evacuation_banner_086",
            "evacuation_banner_cluborientation",
            "TX_PESSIMISTIC_EMERGENCYBROADCAST",
            "AthleticsCouncil_EmergencyBroadcast",
            33,
            2,
            1.9,
            97.0,
            "EmergencyBroadcast_ClubOrientation_evacuation_banner_Evt086"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_weather_relocate_087",
            "weather_relocate_certificationexam",
            "INDEX_COVERED_EMERGENCYBROADCAST",
            "FinTechForum_EmergencyBroadcast",
            52,
            3,
            2.05,
            93.6,
            "EmergencyBroadcast_CertificationExam_weather_relocate_Evt087"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_sms_fallback_hit_088",
            "sms_fallback_hit_techsymposium",
            "WS_FANOUT_SHARD_EMERGENCYBROADCAST",
            "EntrepreneurCell_EmergencyBroadcast",
            81,
            4,
            1.0,
            90.2,
            "EmergencyBroadcast_TechSymposium_sms_fallback_hit_Evt088"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_ack_read_receipt_089",
            "ack_read_receipt_culturalfest",
            "BATCH_ASYNC_JOB_EMERGENCYBROADCAST",
            "RoboticsSociety_EmergencyBroadcast",
            140,
            5,
            1.15,
            86.4,
            "EmergencyBroadcast_CulturalFest_ack_read_receipt_Evt089"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_incident_thread_090",
            "incident_thread_sportsleague",
            "SANDBOX_WEBHOOK_EMERGENCYBROADCAST",
            "DataScienceClub_EmergencyBroadcast",
            204,
            1,
            1.3,
            89.6,
            "EmergencyBroadcast_SportsLeague_incident_thread_Evt090"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_evacuation_banner_091",
            "evacuation_banner_researchcolloquium",
            "PDF_RENDER_POOL_EMERGENCYBROADCAST",
            "AthleticsCouncil_EmergencyBroadcast",
            268,
            2,
            1.45,
            84.6,
            "EmergencyBroadcast_ResearchColloquium_evacuation_banner_Evt091"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_weather_relocate_092",
            "weather_relocate_opensourceday",
            "TX_PESSIMISTIC_EMERGENCYBROADCAST",
            "FinTechForum_EmergencyBroadcast",
            57,
            3,
            1.6,
            97.0,
            "EmergencyBroadcast_OpenSourceDay_weather_relocate_Evt092"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_sms_fallback_hit_093",
            "sms_fallback_hit_keynoteplenary",
            "INDEX_COVERED_EMERGENCYBROADCAST",
            "EntrepreneurCell_EmergencyBroadcast",
            76,
            4,
            1.75,
            93.6,
            "EmergencyBroadcast_KeynotePlenary_sms_fallback_hit_Evt093"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_ack_read_receipt_094",
            "ack_read_receipt_paneldebate",
            "WS_FANOUT_SHARD_EMERGENCYBROADCAST",
            "RoboticsSociety_EmergencyBroadcast",
            105,
            5,
            1.9,
            90.2,
            "EmergencyBroadcast_PanelDebate_ack_read_receipt_Evt094"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_incident_thread_095",
            "incident_thread_campushackathon",
            "BATCH_ASYNC_JOB_EMERGENCYBROADCAST",
            "DataScienceClub_EmergencyBroadcast",
            164,
            1,
            2.05,
            86.4,
            "EmergencyBroadcast_CampusHackathon_incident_thread_Evt095"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_evacuation_banner_096",
            "evacuation_banner_workshoplab",
            "SANDBOX_WEBHOOK_EMERGENCYBROADCAST",
            "AthleticsCouncil_EmergencyBroadcast",
            228,
            2,
            1.0,
            89.6,
            "EmergencyBroadcast_WorkshopLab_evacuation_banner_Evt096"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_weather_relocate_097",
            "weather_relocate_careerexpo",
            "PDF_RENDER_POOL_EMERGENCYBROADCAST",
            "FinTechForum_EmergencyBroadcast",
            292,
            3,
            1.15,
            84.6,
            "EmergencyBroadcast_CareerExpo_weather_relocate_Evt097"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_sms_fallback_hit_098",
            "sms_fallback_hit_alumnisummit",
            "TX_PESSIMISTIC_EMERGENCYBROADCAST",
            "EntrepreneurCell_EmergencyBroadcast",
            81,
            4,
            1.3,
            97.0,
            "EmergencyBroadcast_AlumniSummit_sms_fallback_hit_Evt098"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_ack_read_receipt_099",
            "ack_read_receipt_founderpitch",
            "INDEX_COVERED_EMERGENCYBROADCAST",
            "RoboticsSociety_EmergencyBroadcast",
            100,
            5,
            1.45,
            93.6,
            "EmergencyBroadcast_FounderPitch_ack_read_receipt_Evt099"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_incident_thread_100",
            "incident_thread_volunteerdrive",
            "WS_FANOUT_SHARD_EMERGENCYBROADCAST",
            "DataScienceClub_EmergencyBroadcast",
            129,
            1,
            1.6,
            90.2,
            "EmergencyBroadcast_VolunteerDrive_incident_thread_Evt100"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_evacuation_banner_101",
            "evacuation_banner_cluborientation",
            "BATCH_ASYNC_JOB_EMERGENCYBROADCAST",
            "AthleticsCouncil_EmergencyBroadcast",
            188,
            2,
            1.75,
            86.4,
            "EmergencyBroadcast_ClubOrientation_evacuation_banner_Evt101"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_weather_relocate_102",
            "weather_relocate_certificationexam",
            "SANDBOX_WEBHOOK_EMERGENCYBROADCAST",
            "FinTechForum_EmergencyBroadcast",
            252,
            3,
            1.9,
            89.6,
            "EmergencyBroadcast_CertificationExam_weather_relocate_Evt102"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_sms_fallback_hit_103",
            "sms_fallback_hit_techsymposium",
            "PDF_RENDER_POOL_EMERGENCYBROADCAST",
            "EntrepreneurCell_EmergencyBroadcast",
            316,
            4,
            2.05,
            84.6,
            "EmergencyBroadcast_TechSymposium_sms_fallback_hit_Evt103"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_ack_read_receipt_104",
            "ack_read_receipt_culturalfest",
            "TX_PESSIMISTIC_EMERGENCYBROADCAST",
            "RoboticsSociety_EmergencyBroadcast",
            105,
            5,
            1.0,
            97.0,
            "EmergencyBroadcast_CulturalFest_ack_read_receipt_Evt104"
        ));
        entries.add(new EmergencyBroadcastPolicyRule(
            "es_emergency_broadcast_incident_thread_105",
            "incident_thread_sportsleague",
            "INDEX_COVERED_EMERGENCYBROADCAST",
            "DataScienceClub_EmergencyBroadcast",
            40,
            1,
            1.15,
            93.6,
            "EmergencyBroadcast_SportsLeague_incident_thread_Evt105"
        ));
        return entries;
    }

    public double computeEmergencyBroadcastEvacuationBannerSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for EmergencyBroadcast.evacuation_banner");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeEmergencyBroadcastWeatherRelocateSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for EmergencyBroadcast.weather_relocate");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeEmergencyBroadcastSmsFallbackHitSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for EmergencyBroadcast.sms_fallback_hit");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeEmergencyBroadcastAckReadReceiptSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for EmergencyBroadcast.ack_read_receipt");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeEmergencyBroadcastIncidentThreadSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for EmergencyBroadcast.incident_thread");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
