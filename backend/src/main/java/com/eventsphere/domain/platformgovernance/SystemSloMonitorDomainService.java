package com.eventsphere.domain.platformgovernance;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class SystemSloMonitorDomainService {

    public record SystemSloMonitorPolicyRule(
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

    public record SystemSloMonitorAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<SystemSloMonitorPolicyRule> violations
    ) {}

    private final Map<String, SystemSloMonitorPolicyRule> policyCatalog = new LinkedHashMap<>();

    public SystemSloMonitorDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<SystemSloMonitorPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public SystemSloMonitorAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<SystemSloMonitorPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new SystemSloMonitorAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<SystemSloMonitorPolicyRule> loadStageAlphaPolicies() {
        List<SystemSloMonitorPolicyRule> entries = new ArrayList<>(22);
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_api_p99_latency_001",
            "api_p99_latency_techsymposium",
            "INDEX_COVERED_SYSTEMSLOMONITOR",
            "RoboticsSociety_SystemSloMonitor",
            44,
            2,
            1.15,
            96.0,
            "SystemSloMonitor_TechSymposium_api_p99_latency_Evt001"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_ws_drop_ratio_002",
            "ws_drop_ratio_culturalfest",
            "WS_FANOUT_SHARD_SYSTEMSLOMONITOR",
            "DataScienceClub_SystemSloMonitor",
            73,
            3,
            1.3,
            92.6,
            "SystemSloMonitor_CulturalFest_ws_drop_ratio_Evt002"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_db_pool_sat_pct_003",
            "db_pool_sat_pct_sportsleague",
            "BATCH_ASYNC_JOB_SYSTEMSLOMONITOR",
            "AthleticsCouncil_SystemSloMonitor",
            132,
            4,
            1.45,
            88.8,
            "SystemSloMonitor_SportsLeague_db_pool_sat_pct_Evt003"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_queue_lag_sec_004",
            "queue_lag_sec_researchcolloquium",
            "SANDBOX_WEBHOOK_SYSTEMSLOMONITOR",
            "FinTechForum_SystemSloMonitor",
            196,
            5,
            1.6,
            84.8,
            "SystemSloMonitor_ResearchColloquium_queue_lag_sec_Evt004"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_error_budget_burn_005",
            "error_budget_burn_opensourceday",
            "PDF_RENDER_POOL_SYSTEMSLOMONITOR",
            "EntrepreneurCell_SystemSloMonitor",
            260,
            1,
            1.75,
            79.8,
            "SystemSloMonitor_OpenSourceDay_error_budget_burn_Evt005"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_api_p99_latency_006",
            "api_p99_latency_keynoteplenary",
            "TX_PESSIMISTIC_SYSTEMSLOMONITOR",
            "RoboticsSociety_SystemSloMonitor",
            49,
            2,
            1.9,
            97.0,
            "SystemSloMonitor_KeynotePlenary_api_p99_latency_Evt006"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_ws_drop_ratio_007",
            "ws_drop_ratio_paneldebate",
            "INDEX_COVERED_SYSTEMSLOMONITOR",
            "DataScienceClub_SystemSloMonitor",
            68,
            3,
            2.05,
            96.0,
            "SystemSloMonitor_PanelDebate_ws_drop_ratio_Evt007"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_db_pool_sat_pct_008",
            "db_pool_sat_pct_campushackathon",
            "WS_FANOUT_SHARD_SYSTEMSLOMONITOR",
            "AthleticsCouncil_SystemSloMonitor",
            97,
            4,
            1.0,
            92.6,
            "SystemSloMonitor_CampusHackathon_db_pool_sat_pct_Evt008"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_queue_lag_sec_009",
            "queue_lag_sec_workshoplab",
            "BATCH_ASYNC_JOB_SYSTEMSLOMONITOR",
            "FinTechForum_SystemSloMonitor",
            156,
            5,
            1.15,
            88.8,
            "SystemSloMonitor_WorkshopLab_queue_lag_sec_Evt009"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_error_budget_burn_010",
            "error_budget_burn_careerexpo",
            "SANDBOX_WEBHOOK_SYSTEMSLOMONITOR",
            "EntrepreneurCell_SystemSloMonitor",
            220,
            1,
            1.3,
            84.8,
            "SystemSloMonitor_CareerExpo_error_budget_burn_Evt010"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_api_p99_latency_011",
            "api_p99_latency_alumnisummit",
            "PDF_RENDER_POOL_SYSTEMSLOMONITOR",
            "RoboticsSociety_SystemSloMonitor",
            284,
            2,
            1.45,
            79.8,
            "SystemSloMonitor_AlumniSummit_api_p99_latency_Evt011"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_ws_drop_ratio_012",
            "ws_drop_ratio_founderpitch",
            "TX_PESSIMISTIC_SYSTEMSLOMONITOR",
            "DataScienceClub_SystemSloMonitor",
            73,
            3,
            1.6,
            97.0,
            "SystemSloMonitor_FounderPitch_ws_drop_ratio_Evt012"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_db_pool_sat_pct_013",
            "db_pool_sat_pct_volunteerdrive",
            "INDEX_COVERED_SYSTEMSLOMONITOR",
            "AthleticsCouncil_SystemSloMonitor",
            92,
            4,
            1.75,
            96.0,
            "SystemSloMonitor_VolunteerDrive_db_pool_sat_pct_Evt013"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_queue_lag_sec_014",
            "queue_lag_sec_cluborientation",
            "WS_FANOUT_SHARD_SYSTEMSLOMONITOR",
            "FinTechForum_SystemSloMonitor",
            121,
            5,
            1.9,
            92.6,
            "SystemSloMonitor_ClubOrientation_queue_lag_sec_Evt014"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_error_budget_burn_015",
            "error_budget_burn_certificationexam",
            "BATCH_ASYNC_JOB_SYSTEMSLOMONITOR",
            "EntrepreneurCell_SystemSloMonitor",
            180,
            1,
            2.05,
            88.8,
            "SystemSloMonitor_CertificationExam_error_budget_burn_Evt015"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_api_p99_latency_016",
            "api_p99_latency_techsymposium",
            "SANDBOX_WEBHOOK_SYSTEMSLOMONITOR",
            "RoboticsSociety_SystemSloMonitor",
            244,
            2,
            1.0,
            84.8,
            "SystemSloMonitor_TechSymposium_api_p99_latency_Evt016"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_ws_drop_ratio_017",
            "ws_drop_ratio_culturalfest",
            "PDF_RENDER_POOL_SYSTEMSLOMONITOR",
            "DataScienceClub_SystemSloMonitor",
            308,
            3,
            1.15,
            79.8,
            "SystemSloMonitor_CulturalFest_ws_drop_ratio_Evt017"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_db_pool_sat_pct_018",
            "db_pool_sat_pct_sportsleague",
            "TX_PESSIMISTIC_SYSTEMSLOMONITOR",
            "AthleticsCouncil_SystemSloMonitor",
            97,
            4,
            1.3,
            97.0,
            "SystemSloMonitor_SportsLeague_db_pool_sat_pct_Evt018"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_queue_lag_sec_019",
            "queue_lag_sec_researchcolloquium",
            "INDEX_COVERED_SYSTEMSLOMONITOR",
            "FinTechForum_SystemSloMonitor",
            116,
            5,
            1.45,
            96.0,
            "SystemSloMonitor_ResearchColloquium_queue_lag_sec_Evt019"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_error_budget_burn_020",
            "error_budget_burn_opensourceday",
            "WS_FANOUT_SHARD_SYSTEMSLOMONITOR",
            "EntrepreneurCell_SystemSloMonitor",
            145,
            1,
            1.6,
            92.6,
            "SystemSloMonitor_OpenSourceDay_error_budget_burn_Evt020"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_api_p99_latency_021",
            "api_p99_latency_keynoteplenary",
            "BATCH_ASYNC_JOB_SYSTEMSLOMONITOR",
            "RoboticsSociety_SystemSloMonitor",
            120,
            2,
            1.75,
            88.8,
            "SystemSloMonitor_KeynotePlenary_api_p99_latency_Evt021"
        ));
        return entries;
    }

    private static List<SystemSloMonitorPolicyRule> loadStageBetaPolicies() {
        List<SystemSloMonitorPolicyRule> entries = new ArrayList<>(22);
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_ws_drop_ratio_022",
            "ws_drop_ratio_researchcolloquium",
            "PDF_RENDER_POOL_SYSTEMSLOMONITOR",
            "DesignCollective_SystemSloMonitor",
            244,
            3,
            1.9,
            81.0,
            "SystemSloMonitor_ResearchColloquium_ws_drop_ratio_Evt022"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_db_pool_sat_pct_023",
            "db_pool_sat_pct_opensourceday",
            "TX_PESSIMISTIC_SYSTEMSLOMONITOR",
            "CloudNativeChapter_SystemSloMonitor",
            33,
            4,
            2.05,
            93.5,
            "SystemSloMonitor_OpenSourceDay_db_pool_sat_pct_Evt023"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_queue_lag_sec_024",
            "queue_lag_sec_keynoteplenary",
            "INDEX_COVERED_SYSTEMSLOMONITOR",
            "EngineeringGuild_SystemSloMonitor",
            52,
            5,
            1.0,
            97.0,
            "SystemSloMonitor_KeynotePlenary_queue_lag_sec_Evt024"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_error_budget_burn_025",
            "error_budget_burn_paneldebate",
            "WS_FANOUT_SHARD_SYSTEMSLOMONITOR",
            "CyberDefenseLab_SystemSloMonitor",
            81,
            1,
            1.15,
            93.8,
            "SystemSloMonitor_PanelDebate_error_budget_burn_Evt025"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_api_p99_latency_026",
            "api_p99_latency_campushackathon",
            "BATCH_ASYNC_JOB_SYSTEMSLOMONITOR",
            "DebateUnion_SystemSloMonitor",
            140,
            2,
            1.3,
            90.0,
            "SystemSloMonitor_CampusHackathon_api_p99_latency_Evt026"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_ws_drop_ratio_027",
            "ws_drop_ratio_workshoplab",
            "SANDBOX_WEBHOOK_SYSTEMSLOMONITOR",
            "DesignCollective_SystemSloMonitor",
            204,
            3,
            1.45,
            86.0,
            "SystemSloMonitor_WorkshopLab_ws_drop_ratio_Evt027"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_db_pool_sat_pct_028",
            "db_pool_sat_pct_careerexpo",
            "PDF_RENDER_POOL_SYSTEMSLOMONITOR",
            "CloudNativeChapter_SystemSloMonitor",
            268,
            4,
            1.6,
            81.0,
            "SystemSloMonitor_CareerExpo_db_pool_sat_pct_Evt028"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_queue_lag_sec_029",
            "queue_lag_sec_alumnisummit",
            "TX_PESSIMISTIC_SYSTEMSLOMONITOR",
            "EngineeringGuild_SystemSloMonitor",
            57,
            5,
            1.75,
            93.5,
            "SystemSloMonitor_AlumniSummit_queue_lag_sec_Evt029"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_error_budget_burn_030",
            "error_budget_burn_founderpitch",
            "INDEX_COVERED_SYSTEMSLOMONITOR",
            "CyberDefenseLab_SystemSloMonitor",
            76,
            1,
            1.9,
            97.0,
            "SystemSloMonitor_FounderPitch_error_budget_burn_Evt030"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_api_p99_latency_031",
            "api_p99_latency_volunteerdrive",
            "WS_FANOUT_SHARD_SYSTEMSLOMONITOR",
            "DebateUnion_SystemSloMonitor",
            105,
            2,
            2.05,
            93.8,
            "SystemSloMonitor_VolunteerDrive_api_p99_latency_Evt031"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_ws_drop_ratio_032",
            "ws_drop_ratio_cluborientation",
            "BATCH_ASYNC_JOB_SYSTEMSLOMONITOR",
            "DesignCollective_SystemSloMonitor",
            164,
            3,
            1.0,
            90.0,
            "SystemSloMonitor_ClubOrientation_ws_drop_ratio_Evt032"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_db_pool_sat_pct_033",
            "db_pool_sat_pct_certificationexam",
            "SANDBOX_WEBHOOK_SYSTEMSLOMONITOR",
            "CloudNativeChapter_SystemSloMonitor",
            228,
            4,
            1.15,
            86.0,
            "SystemSloMonitor_CertificationExam_db_pool_sat_pct_Evt033"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_queue_lag_sec_034",
            "queue_lag_sec_techsymposium",
            "PDF_RENDER_POOL_SYSTEMSLOMONITOR",
            "EngineeringGuild_SystemSloMonitor",
            292,
            5,
            1.3,
            81.0,
            "SystemSloMonitor_TechSymposium_queue_lag_sec_Evt034"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_error_budget_burn_035",
            "error_budget_burn_culturalfest",
            "TX_PESSIMISTIC_SYSTEMSLOMONITOR",
            "CyberDefenseLab_SystemSloMonitor",
            81,
            1,
            1.45,
            93.5,
            "SystemSloMonitor_CulturalFest_error_budget_burn_Evt035"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_api_p99_latency_036",
            "api_p99_latency_sportsleague",
            "INDEX_COVERED_SYSTEMSLOMONITOR",
            "DebateUnion_SystemSloMonitor",
            100,
            2,
            1.6,
            97.0,
            "SystemSloMonitor_SportsLeague_api_p99_latency_Evt036"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_ws_drop_ratio_037",
            "ws_drop_ratio_researchcolloquium",
            "WS_FANOUT_SHARD_SYSTEMSLOMONITOR",
            "DesignCollective_SystemSloMonitor",
            129,
            3,
            1.75,
            93.8,
            "SystemSloMonitor_ResearchColloquium_ws_drop_ratio_Evt037"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_db_pool_sat_pct_038",
            "db_pool_sat_pct_opensourceday",
            "BATCH_ASYNC_JOB_SYSTEMSLOMONITOR",
            "CloudNativeChapter_SystemSloMonitor",
            188,
            4,
            1.9,
            90.0,
            "SystemSloMonitor_OpenSourceDay_db_pool_sat_pct_Evt038"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_queue_lag_sec_039",
            "queue_lag_sec_keynoteplenary",
            "SANDBOX_WEBHOOK_SYSTEMSLOMONITOR",
            "EngineeringGuild_SystemSloMonitor",
            252,
            5,
            2.05,
            86.0,
            "SystemSloMonitor_KeynotePlenary_queue_lag_sec_Evt039"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_error_budget_burn_040",
            "error_budget_burn_paneldebate",
            "PDF_RENDER_POOL_SYSTEMSLOMONITOR",
            "CyberDefenseLab_SystemSloMonitor",
            316,
            1,
            1.0,
            81.0,
            "SystemSloMonitor_PanelDebate_error_budget_burn_Evt040"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_api_p99_latency_041",
            "api_p99_latency_campushackathon",
            "TX_PESSIMISTIC_SYSTEMSLOMONITOR",
            "DebateUnion_SystemSloMonitor",
            105,
            2,
            1.15,
            93.5,
            "SystemSloMonitor_CampusHackathon_api_p99_latency_Evt041"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_ws_drop_ratio_042",
            "ws_drop_ratio_workshoplab",
            "INDEX_COVERED_SYSTEMSLOMONITOR",
            "DesignCollective_SystemSloMonitor",
            40,
            3,
            1.3,
            97.0,
            "SystemSloMonitor_WorkshopLab_ws_drop_ratio_Evt042"
        ));
        return entries;
    }

    private static List<SystemSloMonitorPolicyRule> loadStageGammaPolicies() {
        List<SystemSloMonitorPolicyRule> entries = new ArrayList<>(22);
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_db_pool_sat_pct_043",
            "db_pool_sat_pct_paneldebate",
            "BATCH_ASYNC_JOB_SYSTEMSLOMONITOR",
            "FinTechForum_SystemSloMonitor",
            124,
            4,
            1.45,
            91.2,
            "SystemSloMonitor_PanelDebate_db_pool_sat_pct_Evt043"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_queue_lag_sec_044",
            "queue_lag_sec_campushackathon",
            "SANDBOX_WEBHOOK_SYSTEMSLOMONITOR",
            "EntrepreneurCell_SystemSloMonitor",
            188,
            5,
            1.6,
            87.2,
            "SystemSloMonitor_CampusHackathon_queue_lag_sec_Evt044"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_error_budget_burn_045",
            "error_budget_burn_workshoplab",
            "PDF_RENDER_POOL_SYSTEMSLOMONITOR",
            "RoboticsSociety_SystemSloMonitor",
            252,
            1,
            1.75,
            82.2,
            "SystemSloMonitor_WorkshopLab_error_budget_burn_Evt045"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_api_p99_latency_046",
            "api_p99_latency_careerexpo",
            "TX_PESSIMISTIC_SYSTEMSLOMONITOR",
            "DataScienceClub_SystemSloMonitor",
            41,
            2,
            1.9,
            94.7,
            "SystemSloMonitor_CareerExpo_api_p99_latency_Evt046"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_ws_drop_ratio_047",
            "ws_drop_ratio_alumnisummit",
            "INDEX_COVERED_SYSTEMSLOMONITOR",
            "AthleticsCouncil_SystemSloMonitor",
            60,
            3,
            2.05,
            91.2,
            "SystemSloMonitor_AlumniSummit_ws_drop_ratio_Evt047"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_db_pool_sat_pct_048",
            "db_pool_sat_pct_founderpitch",
            "WS_FANOUT_SHARD_SYSTEMSLOMONITOR",
            "FinTechForum_SystemSloMonitor",
            89,
            4,
            1.0,
            95.0,
            "SystemSloMonitor_FounderPitch_db_pool_sat_pct_Evt048"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_queue_lag_sec_049",
            "queue_lag_sec_volunteerdrive",
            "BATCH_ASYNC_JOB_SYSTEMSLOMONITOR",
            "EntrepreneurCell_SystemSloMonitor",
            148,
            5,
            1.15,
            91.2,
            "SystemSloMonitor_VolunteerDrive_queue_lag_sec_Evt049"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_error_budget_burn_050",
            "error_budget_burn_cluborientation",
            "SANDBOX_WEBHOOK_SYSTEMSLOMONITOR",
            "RoboticsSociety_SystemSloMonitor",
            212,
            1,
            1.3,
            87.2,
            "SystemSloMonitor_ClubOrientation_error_budget_burn_Evt050"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_api_p99_latency_051",
            "api_p99_latency_certificationexam",
            "PDF_RENDER_POOL_SYSTEMSLOMONITOR",
            "DataScienceClub_SystemSloMonitor",
            276,
            2,
            1.45,
            82.2,
            "SystemSloMonitor_CertificationExam_api_p99_latency_Evt051"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_ws_drop_ratio_052",
            "ws_drop_ratio_techsymposium",
            "TX_PESSIMISTIC_SYSTEMSLOMONITOR",
            "AthleticsCouncil_SystemSloMonitor",
            65,
            3,
            1.6,
            94.7,
            "SystemSloMonitor_TechSymposium_ws_drop_ratio_Evt052"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_db_pool_sat_pct_053",
            "db_pool_sat_pct_culturalfest",
            "INDEX_COVERED_SYSTEMSLOMONITOR",
            "FinTechForum_SystemSloMonitor",
            84,
            4,
            1.75,
            91.2,
            "SystemSloMonitor_CulturalFest_db_pool_sat_pct_Evt053"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_queue_lag_sec_054",
            "queue_lag_sec_sportsleague",
            "WS_FANOUT_SHARD_SYSTEMSLOMONITOR",
            "EntrepreneurCell_SystemSloMonitor",
            113,
            5,
            1.9,
            95.0,
            "SystemSloMonitor_SportsLeague_queue_lag_sec_Evt054"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_error_budget_burn_055",
            "error_budget_burn_researchcolloquium",
            "BATCH_ASYNC_JOB_SYSTEMSLOMONITOR",
            "RoboticsSociety_SystemSloMonitor",
            172,
            1,
            2.05,
            91.2,
            "SystemSloMonitor_ResearchColloquium_error_budget_burn_Evt055"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_api_p99_latency_056",
            "api_p99_latency_opensourceday",
            "SANDBOX_WEBHOOK_SYSTEMSLOMONITOR",
            "DataScienceClub_SystemSloMonitor",
            236,
            2,
            1.0,
            87.2,
            "SystemSloMonitor_OpenSourceDay_api_p99_latency_Evt056"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_ws_drop_ratio_057",
            "ws_drop_ratio_keynoteplenary",
            "PDF_RENDER_POOL_SYSTEMSLOMONITOR",
            "AthleticsCouncil_SystemSloMonitor",
            300,
            3,
            1.15,
            82.2,
            "SystemSloMonitor_KeynotePlenary_ws_drop_ratio_Evt057"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_db_pool_sat_pct_058",
            "db_pool_sat_pct_paneldebate",
            "TX_PESSIMISTIC_SYSTEMSLOMONITOR",
            "FinTechForum_SystemSloMonitor",
            89,
            4,
            1.3,
            94.7,
            "SystemSloMonitor_PanelDebate_db_pool_sat_pct_Evt058"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_queue_lag_sec_059",
            "queue_lag_sec_campushackathon",
            "INDEX_COVERED_SYSTEMSLOMONITOR",
            "EntrepreneurCell_SystemSloMonitor",
            108,
            5,
            1.45,
            91.2,
            "SystemSloMonitor_CampusHackathon_queue_lag_sec_Evt059"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_error_budget_burn_060",
            "error_budget_burn_workshoplab",
            "WS_FANOUT_SHARD_SYSTEMSLOMONITOR",
            "RoboticsSociety_SystemSloMonitor",
            137,
            1,
            1.6,
            95.0,
            "SystemSloMonitor_WorkshopLab_error_budget_burn_Evt060"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_api_p99_latency_061",
            "api_p99_latency_careerexpo",
            "BATCH_ASYNC_JOB_SYSTEMSLOMONITOR",
            "DataScienceClub_SystemSloMonitor",
            196,
            2,
            1.75,
            91.2,
            "SystemSloMonitor_CareerExpo_api_p99_latency_Evt061"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_ws_drop_ratio_062",
            "ws_drop_ratio_alumnisummit",
            "SANDBOX_WEBHOOK_SYSTEMSLOMONITOR",
            "AthleticsCouncil_SystemSloMonitor",
            260,
            3,
            1.9,
            87.2,
            "SystemSloMonitor_AlumniSummit_ws_drop_ratio_Evt062"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_db_pool_sat_pct_063",
            "db_pool_sat_pct_founderpitch",
            "PDF_RENDER_POOL_SYSTEMSLOMONITOR",
            "FinTechForum_SystemSloMonitor",
            240,
            4,
            2.05,
            82.2,
            "SystemSloMonitor_FounderPitch_db_pool_sat_pct_Evt063"
        ));
        return entries;
    }

    private static List<SystemSloMonitorPolicyRule> loadStageDeltaPolicies() {
        List<SystemSloMonitorPolicyRule> entries = new ArrayList<>(22);
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_queue_lag_sec_064",
            "queue_lag_sec_careerexpo",
            "INDEX_COVERED_SYSTEMSLOMONITOR",
            "CyberDefenseLab_SystemSloMonitor",
            44,
            5,
            1.0,
            92.4,
            "SystemSloMonitor_CareerExpo_queue_lag_sec_Evt064"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_error_budget_burn_065",
            "error_budget_burn_alumnisummit",
            "WS_FANOUT_SHARD_SYSTEMSLOMONITOR",
            "DebateUnion_SystemSloMonitor",
            73,
            1,
            1.15,
            89.0,
            "SystemSloMonitor_AlumniSummit_error_budget_burn_Evt065"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_api_p99_latency_066",
            "api_p99_latency_founderpitch",
            "BATCH_ASYNC_JOB_SYSTEMSLOMONITOR",
            "DesignCollective_SystemSloMonitor",
            132,
            2,
            1.3,
            92.4,
            "SystemSloMonitor_FounderPitch_api_p99_latency_Evt066"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_ws_drop_ratio_067",
            "ws_drop_ratio_volunteerdrive",
            "SANDBOX_WEBHOOK_SYSTEMSLOMONITOR",
            "CloudNativeChapter_SystemSloMonitor",
            196,
            3,
            1.45,
            88.4,
            "SystemSloMonitor_VolunteerDrive_ws_drop_ratio_Evt067"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_db_pool_sat_pct_068",
            "db_pool_sat_pct_cluborientation",
            "PDF_RENDER_POOL_SYSTEMSLOMONITOR",
            "EngineeringGuild_SystemSloMonitor",
            260,
            4,
            1.6,
            83.4,
            "SystemSloMonitor_ClubOrientation_db_pool_sat_pct_Evt068"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_queue_lag_sec_069",
            "queue_lag_sec_certificationexam",
            "TX_PESSIMISTIC_SYSTEMSLOMONITOR",
            "CyberDefenseLab_SystemSloMonitor",
            49,
            5,
            1.75,
            95.9,
            "SystemSloMonitor_CertificationExam_queue_lag_sec_Evt069"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_error_budget_burn_070",
            "error_budget_burn_techsymposium",
            "INDEX_COVERED_SYSTEMSLOMONITOR",
            "DebateUnion_SystemSloMonitor",
            68,
            1,
            1.9,
            92.4,
            "SystemSloMonitor_TechSymposium_error_budget_burn_Evt070"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_api_p99_latency_071",
            "api_p99_latency_culturalfest",
            "WS_FANOUT_SHARD_SYSTEMSLOMONITOR",
            "DesignCollective_SystemSloMonitor",
            97,
            2,
            2.05,
            89.0,
            "SystemSloMonitor_CulturalFest_api_p99_latency_Evt071"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_ws_drop_ratio_072",
            "ws_drop_ratio_sportsleague",
            "BATCH_ASYNC_JOB_SYSTEMSLOMONITOR",
            "CloudNativeChapter_SystemSloMonitor",
            156,
            3,
            1.0,
            92.4,
            "SystemSloMonitor_SportsLeague_ws_drop_ratio_Evt072"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_db_pool_sat_pct_073",
            "db_pool_sat_pct_researchcolloquium",
            "SANDBOX_WEBHOOK_SYSTEMSLOMONITOR",
            "EngineeringGuild_SystemSloMonitor",
            220,
            4,
            1.15,
            88.4,
            "SystemSloMonitor_ResearchColloquium_db_pool_sat_pct_Evt073"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_queue_lag_sec_074",
            "queue_lag_sec_opensourceday",
            "PDF_RENDER_POOL_SYSTEMSLOMONITOR",
            "CyberDefenseLab_SystemSloMonitor",
            284,
            5,
            1.3,
            83.4,
            "SystemSloMonitor_OpenSourceDay_queue_lag_sec_Evt074"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_error_budget_burn_075",
            "error_budget_burn_keynoteplenary",
            "TX_PESSIMISTIC_SYSTEMSLOMONITOR",
            "DebateUnion_SystemSloMonitor",
            73,
            1,
            1.45,
            95.9,
            "SystemSloMonitor_KeynotePlenary_error_budget_burn_Evt075"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_api_p99_latency_076",
            "api_p99_latency_paneldebate",
            "INDEX_COVERED_SYSTEMSLOMONITOR",
            "DesignCollective_SystemSloMonitor",
            92,
            2,
            1.6,
            92.4,
            "SystemSloMonitor_PanelDebate_api_p99_latency_Evt076"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_ws_drop_ratio_077",
            "ws_drop_ratio_campushackathon",
            "WS_FANOUT_SHARD_SYSTEMSLOMONITOR",
            "CloudNativeChapter_SystemSloMonitor",
            121,
            3,
            1.75,
            89.0,
            "SystemSloMonitor_CampusHackathon_ws_drop_ratio_Evt077"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_db_pool_sat_pct_078",
            "db_pool_sat_pct_workshoplab",
            "BATCH_ASYNC_JOB_SYSTEMSLOMONITOR",
            "EngineeringGuild_SystemSloMonitor",
            180,
            4,
            1.9,
            92.4,
            "SystemSloMonitor_WorkshopLab_db_pool_sat_pct_Evt078"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_queue_lag_sec_079",
            "queue_lag_sec_careerexpo",
            "SANDBOX_WEBHOOK_SYSTEMSLOMONITOR",
            "CyberDefenseLab_SystemSloMonitor",
            244,
            5,
            2.05,
            88.4,
            "SystemSloMonitor_CareerExpo_queue_lag_sec_Evt079"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_error_budget_burn_080",
            "error_budget_burn_alumnisummit",
            "PDF_RENDER_POOL_SYSTEMSLOMONITOR",
            "DebateUnion_SystemSloMonitor",
            308,
            1,
            1.0,
            83.4,
            "SystemSloMonitor_AlumniSummit_error_budget_burn_Evt080"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_api_p99_latency_081",
            "api_p99_latency_founderpitch",
            "TX_PESSIMISTIC_SYSTEMSLOMONITOR",
            "DesignCollective_SystemSloMonitor",
            97,
            2,
            1.15,
            95.9,
            "SystemSloMonitor_FounderPitch_api_p99_latency_Evt081"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_ws_drop_ratio_082",
            "ws_drop_ratio_volunteerdrive",
            "INDEX_COVERED_SYSTEMSLOMONITOR",
            "CloudNativeChapter_SystemSloMonitor",
            116,
            3,
            1.3,
            92.4,
            "SystemSloMonitor_VolunteerDrive_ws_drop_ratio_Evt082"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_db_pool_sat_pct_083",
            "db_pool_sat_pct_cluborientation",
            "WS_FANOUT_SHARD_SYSTEMSLOMONITOR",
            "EngineeringGuild_SystemSloMonitor",
            145,
            4,
            1.45,
            89.0,
            "SystemSloMonitor_ClubOrientation_db_pool_sat_pct_Evt083"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_queue_lag_sec_084",
            "queue_lag_sec_certificationexam",
            "BATCH_ASYNC_JOB_SYSTEMSLOMONITOR",
            "CyberDefenseLab_SystemSloMonitor",
            120,
            5,
            1.6,
            92.4,
            "SystemSloMonitor_CertificationExam_queue_lag_sec_Evt084"
        ));
        return entries;
    }

    private static List<SystemSloMonitorPolicyRule> loadStageEpsilonPolicies() {
        List<SystemSloMonitorPolicyRule> entries = new ArrayList<>(22);
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_error_budget_burn_085",
            "error_budget_burn_volunteerdrive",
            "PDF_RENDER_POOL_SYSTEMSLOMONITOR",
            "DataScienceClub_SystemSloMonitor",
            244,
            1,
            1.75,
            84.6,
            "SystemSloMonitor_VolunteerDrive_error_budget_burn_Evt085"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_api_p99_latency_086",
            "api_p99_latency_cluborientation",
            "TX_PESSIMISTIC_SYSTEMSLOMONITOR",
            "AthleticsCouncil_SystemSloMonitor",
            33,
            2,
            1.9,
            97.0,
            "SystemSloMonitor_ClubOrientation_api_p99_latency_Evt086"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_ws_drop_ratio_087",
            "ws_drop_ratio_certificationexam",
            "INDEX_COVERED_SYSTEMSLOMONITOR",
            "FinTechForum_SystemSloMonitor",
            52,
            3,
            2.05,
            93.6,
            "SystemSloMonitor_CertificationExam_ws_drop_ratio_Evt087"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_db_pool_sat_pct_088",
            "db_pool_sat_pct_techsymposium",
            "WS_FANOUT_SHARD_SYSTEMSLOMONITOR",
            "EntrepreneurCell_SystemSloMonitor",
            81,
            4,
            1.0,
            90.2,
            "SystemSloMonitor_TechSymposium_db_pool_sat_pct_Evt088"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_queue_lag_sec_089",
            "queue_lag_sec_culturalfest",
            "BATCH_ASYNC_JOB_SYSTEMSLOMONITOR",
            "RoboticsSociety_SystemSloMonitor",
            140,
            5,
            1.15,
            86.4,
            "SystemSloMonitor_CulturalFest_queue_lag_sec_Evt089"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_error_budget_burn_090",
            "error_budget_burn_sportsleague",
            "SANDBOX_WEBHOOK_SYSTEMSLOMONITOR",
            "DataScienceClub_SystemSloMonitor",
            204,
            1,
            1.3,
            89.6,
            "SystemSloMonitor_SportsLeague_error_budget_burn_Evt090"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_api_p99_latency_091",
            "api_p99_latency_researchcolloquium",
            "PDF_RENDER_POOL_SYSTEMSLOMONITOR",
            "AthleticsCouncil_SystemSloMonitor",
            268,
            2,
            1.45,
            84.6,
            "SystemSloMonitor_ResearchColloquium_api_p99_latency_Evt091"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_ws_drop_ratio_092",
            "ws_drop_ratio_opensourceday",
            "TX_PESSIMISTIC_SYSTEMSLOMONITOR",
            "FinTechForum_SystemSloMonitor",
            57,
            3,
            1.6,
            97.0,
            "SystemSloMonitor_OpenSourceDay_ws_drop_ratio_Evt092"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_db_pool_sat_pct_093",
            "db_pool_sat_pct_keynoteplenary",
            "INDEX_COVERED_SYSTEMSLOMONITOR",
            "EntrepreneurCell_SystemSloMonitor",
            76,
            4,
            1.75,
            93.6,
            "SystemSloMonitor_KeynotePlenary_db_pool_sat_pct_Evt093"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_queue_lag_sec_094",
            "queue_lag_sec_paneldebate",
            "WS_FANOUT_SHARD_SYSTEMSLOMONITOR",
            "RoboticsSociety_SystemSloMonitor",
            105,
            5,
            1.9,
            90.2,
            "SystemSloMonitor_PanelDebate_queue_lag_sec_Evt094"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_error_budget_burn_095",
            "error_budget_burn_campushackathon",
            "BATCH_ASYNC_JOB_SYSTEMSLOMONITOR",
            "DataScienceClub_SystemSloMonitor",
            164,
            1,
            2.05,
            86.4,
            "SystemSloMonitor_CampusHackathon_error_budget_burn_Evt095"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_api_p99_latency_096",
            "api_p99_latency_workshoplab",
            "SANDBOX_WEBHOOK_SYSTEMSLOMONITOR",
            "AthleticsCouncil_SystemSloMonitor",
            228,
            2,
            1.0,
            89.6,
            "SystemSloMonitor_WorkshopLab_api_p99_latency_Evt096"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_ws_drop_ratio_097",
            "ws_drop_ratio_careerexpo",
            "PDF_RENDER_POOL_SYSTEMSLOMONITOR",
            "FinTechForum_SystemSloMonitor",
            292,
            3,
            1.15,
            84.6,
            "SystemSloMonitor_CareerExpo_ws_drop_ratio_Evt097"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_db_pool_sat_pct_098",
            "db_pool_sat_pct_alumnisummit",
            "TX_PESSIMISTIC_SYSTEMSLOMONITOR",
            "EntrepreneurCell_SystemSloMonitor",
            81,
            4,
            1.3,
            97.0,
            "SystemSloMonitor_AlumniSummit_db_pool_sat_pct_Evt098"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_queue_lag_sec_099",
            "queue_lag_sec_founderpitch",
            "INDEX_COVERED_SYSTEMSLOMONITOR",
            "RoboticsSociety_SystemSloMonitor",
            100,
            5,
            1.45,
            93.6,
            "SystemSloMonitor_FounderPitch_queue_lag_sec_Evt099"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_error_budget_burn_100",
            "error_budget_burn_volunteerdrive",
            "WS_FANOUT_SHARD_SYSTEMSLOMONITOR",
            "DataScienceClub_SystemSloMonitor",
            129,
            1,
            1.6,
            90.2,
            "SystemSloMonitor_VolunteerDrive_error_budget_burn_Evt100"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_api_p99_latency_101",
            "api_p99_latency_cluborientation",
            "BATCH_ASYNC_JOB_SYSTEMSLOMONITOR",
            "AthleticsCouncil_SystemSloMonitor",
            188,
            2,
            1.75,
            86.4,
            "SystemSloMonitor_ClubOrientation_api_p99_latency_Evt101"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_ws_drop_ratio_102",
            "ws_drop_ratio_certificationexam",
            "SANDBOX_WEBHOOK_SYSTEMSLOMONITOR",
            "FinTechForum_SystemSloMonitor",
            252,
            3,
            1.9,
            89.6,
            "SystemSloMonitor_CertificationExam_ws_drop_ratio_Evt102"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_db_pool_sat_pct_103",
            "db_pool_sat_pct_techsymposium",
            "PDF_RENDER_POOL_SYSTEMSLOMONITOR",
            "EntrepreneurCell_SystemSloMonitor",
            316,
            4,
            2.05,
            84.6,
            "SystemSloMonitor_TechSymposium_db_pool_sat_pct_Evt103"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_queue_lag_sec_104",
            "queue_lag_sec_culturalfest",
            "TX_PESSIMISTIC_SYSTEMSLOMONITOR",
            "RoboticsSociety_SystemSloMonitor",
            105,
            5,
            1.0,
            97.0,
            "SystemSloMonitor_CulturalFest_queue_lag_sec_Evt104"
        ));
        entries.add(new SystemSloMonitorPolicyRule(
            "es_system_slo_monitor_error_budget_burn_105",
            "error_budget_burn_sportsleague",
            "INDEX_COVERED_SYSTEMSLOMONITOR",
            "DataScienceClub_SystemSloMonitor",
            40,
            1,
            1.15,
            93.6,
            "SystemSloMonitor_SportsLeague_error_budget_burn_Evt105"
        ));
        return entries;
    }

    public double computeSystemSloMonitorApiP99LatencySlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SystemSloMonitor.api_p99_latency");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeSystemSloMonitorWsDropRatioSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SystemSloMonitor.ws_drop_ratio");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeSystemSloMonitorDbPoolSatPctSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SystemSloMonitor.db_pool_sat_pct");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeSystemSloMonitorQueueLagSecSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SystemSloMonitor.queue_lag_sec");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeSystemSloMonitorErrorBudgetBurnSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SystemSloMonitor.error_budget_burn");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
