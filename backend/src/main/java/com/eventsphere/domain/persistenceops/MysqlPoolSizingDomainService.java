package com.eventsphere.domain.persistenceops;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class MysqlPoolSizingDomainService {

    public record MysqlPoolSizingPolicyRule(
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

    public record MysqlPoolSizingAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<MysqlPoolSizingPolicyRule> violations
    ) {}

    private final Map<String, MysqlPoolSizingPolicyRule> policyCatalog = new LinkedHashMap<>();

    public MysqlPoolSizingDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<MysqlPoolSizingPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public MysqlPoolSizingAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<MysqlPoolSizingPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new MysqlPoolSizingAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<MysqlPoolSizingPolicyRule> loadStageAlphaPolicies() {
        List<MysqlPoolSizingPolicyRule> entries = new ArrayList<>(22);
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_hikari_max_active_001",
            "hikari_max_active_techsymposium",
            "INDEX_COVERED_MYSQLPOOLSIZING",
            "RoboticsSociety_MysqlPoolSizing",
            44,
            2,
            1.15,
            96.0,
            "MysqlPoolSizing_TechSymposium_hikari_max_active_Evt001"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_leak_detect_2s_002",
            "leak_detect_2s_culturalfest",
            "WS_FANOUT_SHARD_MYSQLPOOLSIZING",
            "DataScienceClub_MysqlPoolSizing",
            73,
            3,
            1.3,
            92.6,
            "MysqlPoolSizing_CulturalFest_leak_detect_2s_Evt002"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_prep_stmt_cache_003",
            "prep_stmt_cache_sportsleague",
            "BATCH_ASYNC_JOB_MYSQLPOOLSIZING",
            "AthleticsCouncil_MysqlPoolSizing",
            132,
            4,
            1.45,
            88.8,
            "MysqlPoolSizing_SportsLeague_prep_stmt_cache_Evt003"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_idle_timeout_ms_004",
            "idle_timeout_ms_researchcolloquium",
            "SANDBOX_WEBHOOK_MYSQLPOOLSIZING",
            "FinTechForum_MysqlPoolSizing",
            196,
            5,
            1.6,
            84.8,
            "MysqlPoolSizing_ResearchColloquium_idle_timeout_ms_Evt004"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_read_replica_lag_005",
            "read_replica_lag_opensourceday",
            "PDF_RENDER_POOL_MYSQLPOOLSIZING",
            "EntrepreneurCell_MysqlPoolSizing",
            260,
            1,
            1.75,
            79.8,
            "MysqlPoolSizing_OpenSourceDay_read_replica_lag_Evt005"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_hikari_max_active_006",
            "hikari_max_active_keynoteplenary",
            "TX_PESSIMISTIC_MYSQLPOOLSIZING",
            "RoboticsSociety_MysqlPoolSizing",
            49,
            2,
            1.9,
            97.0,
            "MysqlPoolSizing_KeynotePlenary_hikari_max_active_Evt006"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_leak_detect_2s_007",
            "leak_detect_2s_paneldebate",
            "INDEX_COVERED_MYSQLPOOLSIZING",
            "DataScienceClub_MysqlPoolSizing",
            68,
            3,
            2.05,
            96.0,
            "MysqlPoolSizing_PanelDebate_leak_detect_2s_Evt007"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_prep_stmt_cache_008",
            "prep_stmt_cache_campushackathon",
            "WS_FANOUT_SHARD_MYSQLPOOLSIZING",
            "AthleticsCouncil_MysqlPoolSizing",
            97,
            4,
            1.0,
            92.6,
            "MysqlPoolSizing_CampusHackathon_prep_stmt_cache_Evt008"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_idle_timeout_ms_009",
            "idle_timeout_ms_workshoplab",
            "BATCH_ASYNC_JOB_MYSQLPOOLSIZING",
            "FinTechForum_MysqlPoolSizing",
            156,
            5,
            1.15,
            88.8,
            "MysqlPoolSizing_WorkshopLab_idle_timeout_ms_Evt009"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_read_replica_lag_010",
            "read_replica_lag_careerexpo",
            "SANDBOX_WEBHOOK_MYSQLPOOLSIZING",
            "EntrepreneurCell_MysqlPoolSizing",
            220,
            1,
            1.3,
            84.8,
            "MysqlPoolSizing_CareerExpo_read_replica_lag_Evt010"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_hikari_max_active_011",
            "hikari_max_active_alumnisummit",
            "PDF_RENDER_POOL_MYSQLPOOLSIZING",
            "RoboticsSociety_MysqlPoolSizing",
            284,
            2,
            1.45,
            79.8,
            "MysqlPoolSizing_AlumniSummit_hikari_max_active_Evt011"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_leak_detect_2s_012",
            "leak_detect_2s_founderpitch",
            "TX_PESSIMISTIC_MYSQLPOOLSIZING",
            "DataScienceClub_MysqlPoolSizing",
            73,
            3,
            1.6,
            97.0,
            "MysqlPoolSizing_FounderPitch_leak_detect_2s_Evt012"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_prep_stmt_cache_013",
            "prep_stmt_cache_volunteerdrive",
            "INDEX_COVERED_MYSQLPOOLSIZING",
            "AthleticsCouncil_MysqlPoolSizing",
            92,
            4,
            1.75,
            96.0,
            "MysqlPoolSizing_VolunteerDrive_prep_stmt_cache_Evt013"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_idle_timeout_ms_014",
            "idle_timeout_ms_cluborientation",
            "WS_FANOUT_SHARD_MYSQLPOOLSIZING",
            "FinTechForum_MysqlPoolSizing",
            121,
            5,
            1.9,
            92.6,
            "MysqlPoolSizing_ClubOrientation_idle_timeout_ms_Evt014"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_read_replica_lag_015",
            "read_replica_lag_certificationexam",
            "BATCH_ASYNC_JOB_MYSQLPOOLSIZING",
            "EntrepreneurCell_MysqlPoolSizing",
            180,
            1,
            2.05,
            88.8,
            "MysqlPoolSizing_CertificationExam_read_replica_lag_Evt015"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_hikari_max_active_016",
            "hikari_max_active_techsymposium",
            "SANDBOX_WEBHOOK_MYSQLPOOLSIZING",
            "RoboticsSociety_MysqlPoolSizing",
            244,
            2,
            1.0,
            84.8,
            "MysqlPoolSizing_TechSymposium_hikari_max_active_Evt016"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_leak_detect_2s_017",
            "leak_detect_2s_culturalfest",
            "PDF_RENDER_POOL_MYSQLPOOLSIZING",
            "DataScienceClub_MysqlPoolSizing",
            308,
            3,
            1.15,
            79.8,
            "MysqlPoolSizing_CulturalFest_leak_detect_2s_Evt017"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_prep_stmt_cache_018",
            "prep_stmt_cache_sportsleague",
            "TX_PESSIMISTIC_MYSQLPOOLSIZING",
            "AthleticsCouncil_MysqlPoolSizing",
            97,
            4,
            1.3,
            97.0,
            "MysqlPoolSizing_SportsLeague_prep_stmt_cache_Evt018"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_idle_timeout_ms_019",
            "idle_timeout_ms_researchcolloquium",
            "INDEX_COVERED_MYSQLPOOLSIZING",
            "FinTechForum_MysqlPoolSizing",
            116,
            5,
            1.45,
            96.0,
            "MysqlPoolSizing_ResearchColloquium_idle_timeout_ms_Evt019"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_read_replica_lag_020",
            "read_replica_lag_opensourceday",
            "WS_FANOUT_SHARD_MYSQLPOOLSIZING",
            "EntrepreneurCell_MysqlPoolSizing",
            145,
            1,
            1.6,
            92.6,
            "MysqlPoolSizing_OpenSourceDay_read_replica_lag_Evt020"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_hikari_max_active_021",
            "hikari_max_active_keynoteplenary",
            "BATCH_ASYNC_JOB_MYSQLPOOLSIZING",
            "RoboticsSociety_MysqlPoolSizing",
            120,
            2,
            1.75,
            88.8,
            "MysqlPoolSizing_KeynotePlenary_hikari_max_active_Evt021"
        ));
        return entries;
    }

    private static List<MysqlPoolSizingPolicyRule> loadStageBetaPolicies() {
        List<MysqlPoolSizingPolicyRule> entries = new ArrayList<>(22);
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_leak_detect_2s_022",
            "leak_detect_2s_researchcolloquium",
            "PDF_RENDER_POOL_MYSQLPOOLSIZING",
            "DesignCollective_MysqlPoolSizing",
            244,
            3,
            1.9,
            81.0,
            "MysqlPoolSizing_ResearchColloquium_leak_detect_2s_Evt022"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_prep_stmt_cache_023",
            "prep_stmt_cache_opensourceday",
            "TX_PESSIMISTIC_MYSQLPOOLSIZING",
            "CloudNativeChapter_MysqlPoolSizing",
            33,
            4,
            2.05,
            93.5,
            "MysqlPoolSizing_OpenSourceDay_prep_stmt_cache_Evt023"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_idle_timeout_ms_024",
            "idle_timeout_ms_keynoteplenary",
            "INDEX_COVERED_MYSQLPOOLSIZING",
            "EngineeringGuild_MysqlPoolSizing",
            52,
            5,
            1.0,
            97.0,
            "MysqlPoolSizing_KeynotePlenary_idle_timeout_ms_Evt024"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_read_replica_lag_025",
            "read_replica_lag_paneldebate",
            "WS_FANOUT_SHARD_MYSQLPOOLSIZING",
            "CyberDefenseLab_MysqlPoolSizing",
            81,
            1,
            1.15,
            93.8,
            "MysqlPoolSizing_PanelDebate_read_replica_lag_Evt025"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_hikari_max_active_026",
            "hikari_max_active_campushackathon",
            "BATCH_ASYNC_JOB_MYSQLPOOLSIZING",
            "DebateUnion_MysqlPoolSizing",
            140,
            2,
            1.3,
            90.0,
            "MysqlPoolSizing_CampusHackathon_hikari_max_active_Evt026"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_leak_detect_2s_027",
            "leak_detect_2s_workshoplab",
            "SANDBOX_WEBHOOK_MYSQLPOOLSIZING",
            "DesignCollective_MysqlPoolSizing",
            204,
            3,
            1.45,
            86.0,
            "MysqlPoolSizing_WorkshopLab_leak_detect_2s_Evt027"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_prep_stmt_cache_028",
            "prep_stmt_cache_careerexpo",
            "PDF_RENDER_POOL_MYSQLPOOLSIZING",
            "CloudNativeChapter_MysqlPoolSizing",
            268,
            4,
            1.6,
            81.0,
            "MysqlPoolSizing_CareerExpo_prep_stmt_cache_Evt028"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_idle_timeout_ms_029",
            "idle_timeout_ms_alumnisummit",
            "TX_PESSIMISTIC_MYSQLPOOLSIZING",
            "EngineeringGuild_MysqlPoolSizing",
            57,
            5,
            1.75,
            93.5,
            "MysqlPoolSizing_AlumniSummit_idle_timeout_ms_Evt029"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_read_replica_lag_030",
            "read_replica_lag_founderpitch",
            "INDEX_COVERED_MYSQLPOOLSIZING",
            "CyberDefenseLab_MysqlPoolSizing",
            76,
            1,
            1.9,
            97.0,
            "MysqlPoolSizing_FounderPitch_read_replica_lag_Evt030"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_hikari_max_active_031",
            "hikari_max_active_volunteerdrive",
            "WS_FANOUT_SHARD_MYSQLPOOLSIZING",
            "DebateUnion_MysqlPoolSizing",
            105,
            2,
            2.05,
            93.8,
            "MysqlPoolSizing_VolunteerDrive_hikari_max_active_Evt031"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_leak_detect_2s_032",
            "leak_detect_2s_cluborientation",
            "BATCH_ASYNC_JOB_MYSQLPOOLSIZING",
            "DesignCollective_MysqlPoolSizing",
            164,
            3,
            1.0,
            90.0,
            "MysqlPoolSizing_ClubOrientation_leak_detect_2s_Evt032"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_prep_stmt_cache_033",
            "prep_stmt_cache_certificationexam",
            "SANDBOX_WEBHOOK_MYSQLPOOLSIZING",
            "CloudNativeChapter_MysqlPoolSizing",
            228,
            4,
            1.15,
            86.0,
            "MysqlPoolSizing_CertificationExam_prep_stmt_cache_Evt033"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_idle_timeout_ms_034",
            "idle_timeout_ms_techsymposium",
            "PDF_RENDER_POOL_MYSQLPOOLSIZING",
            "EngineeringGuild_MysqlPoolSizing",
            292,
            5,
            1.3,
            81.0,
            "MysqlPoolSizing_TechSymposium_idle_timeout_ms_Evt034"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_read_replica_lag_035",
            "read_replica_lag_culturalfest",
            "TX_PESSIMISTIC_MYSQLPOOLSIZING",
            "CyberDefenseLab_MysqlPoolSizing",
            81,
            1,
            1.45,
            93.5,
            "MysqlPoolSizing_CulturalFest_read_replica_lag_Evt035"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_hikari_max_active_036",
            "hikari_max_active_sportsleague",
            "INDEX_COVERED_MYSQLPOOLSIZING",
            "DebateUnion_MysqlPoolSizing",
            100,
            2,
            1.6,
            97.0,
            "MysqlPoolSizing_SportsLeague_hikari_max_active_Evt036"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_leak_detect_2s_037",
            "leak_detect_2s_researchcolloquium",
            "WS_FANOUT_SHARD_MYSQLPOOLSIZING",
            "DesignCollective_MysqlPoolSizing",
            129,
            3,
            1.75,
            93.8,
            "MysqlPoolSizing_ResearchColloquium_leak_detect_2s_Evt037"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_prep_stmt_cache_038",
            "prep_stmt_cache_opensourceday",
            "BATCH_ASYNC_JOB_MYSQLPOOLSIZING",
            "CloudNativeChapter_MysqlPoolSizing",
            188,
            4,
            1.9,
            90.0,
            "MysqlPoolSizing_OpenSourceDay_prep_stmt_cache_Evt038"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_idle_timeout_ms_039",
            "idle_timeout_ms_keynoteplenary",
            "SANDBOX_WEBHOOK_MYSQLPOOLSIZING",
            "EngineeringGuild_MysqlPoolSizing",
            252,
            5,
            2.05,
            86.0,
            "MysqlPoolSizing_KeynotePlenary_idle_timeout_ms_Evt039"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_read_replica_lag_040",
            "read_replica_lag_paneldebate",
            "PDF_RENDER_POOL_MYSQLPOOLSIZING",
            "CyberDefenseLab_MysqlPoolSizing",
            316,
            1,
            1.0,
            81.0,
            "MysqlPoolSizing_PanelDebate_read_replica_lag_Evt040"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_hikari_max_active_041",
            "hikari_max_active_campushackathon",
            "TX_PESSIMISTIC_MYSQLPOOLSIZING",
            "DebateUnion_MysqlPoolSizing",
            105,
            2,
            1.15,
            93.5,
            "MysqlPoolSizing_CampusHackathon_hikari_max_active_Evt041"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_leak_detect_2s_042",
            "leak_detect_2s_workshoplab",
            "INDEX_COVERED_MYSQLPOOLSIZING",
            "DesignCollective_MysqlPoolSizing",
            40,
            3,
            1.3,
            97.0,
            "MysqlPoolSizing_WorkshopLab_leak_detect_2s_Evt042"
        ));
        return entries;
    }

    private static List<MysqlPoolSizingPolicyRule> loadStageGammaPolicies() {
        List<MysqlPoolSizingPolicyRule> entries = new ArrayList<>(22);
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_prep_stmt_cache_043",
            "prep_stmt_cache_paneldebate",
            "BATCH_ASYNC_JOB_MYSQLPOOLSIZING",
            "FinTechForum_MysqlPoolSizing",
            124,
            4,
            1.45,
            91.2,
            "MysqlPoolSizing_PanelDebate_prep_stmt_cache_Evt043"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_idle_timeout_ms_044",
            "idle_timeout_ms_campushackathon",
            "SANDBOX_WEBHOOK_MYSQLPOOLSIZING",
            "EntrepreneurCell_MysqlPoolSizing",
            188,
            5,
            1.6,
            87.2,
            "MysqlPoolSizing_CampusHackathon_idle_timeout_ms_Evt044"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_read_replica_lag_045",
            "read_replica_lag_workshoplab",
            "PDF_RENDER_POOL_MYSQLPOOLSIZING",
            "RoboticsSociety_MysqlPoolSizing",
            252,
            1,
            1.75,
            82.2,
            "MysqlPoolSizing_WorkshopLab_read_replica_lag_Evt045"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_hikari_max_active_046",
            "hikari_max_active_careerexpo",
            "TX_PESSIMISTIC_MYSQLPOOLSIZING",
            "DataScienceClub_MysqlPoolSizing",
            41,
            2,
            1.9,
            94.7,
            "MysqlPoolSizing_CareerExpo_hikari_max_active_Evt046"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_leak_detect_2s_047",
            "leak_detect_2s_alumnisummit",
            "INDEX_COVERED_MYSQLPOOLSIZING",
            "AthleticsCouncil_MysqlPoolSizing",
            60,
            3,
            2.05,
            91.2,
            "MysqlPoolSizing_AlumniSummit_leak_detect_2s_Evt047"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_prep_stmt_cache_048",
            "prep_stmt_cache_founderpitch",
            "WS_FANOUT_SHARD_MYSQLPOOLSIZING",
            "FinTechForum_MysqlPoolSizing",
            89,
            4,
            1.0,
            95.0,
            "MysqlPoolSizing_FounderPitch_prep_stmt_cache_Evt048"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_idle_timeout_ms_049",
            "idle_timeout_ms_volunteerdrive",
            "BATCH_ASYNC_JOB_MYSQLPOOLSIZING",
            "EntrepreneurCell_MysqlPoolSizing",
            148,
            5,
            1.15,
            91.2,
            "MysqlPoolSizing_VolunteerDrive_idle_timeout_ms_Evt049"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_read_replica_lag_050",
            "read_replica_lag_cluborientation",
            "SANDBOX_WEBHOOK_MYSQLPOOLSIZING",
            "RoboticsSociety_MysqlPoolSizing",
            212,
            1,
            1.3,
            87.2,
            "MysqlPoolSizing_ClubOrientation_read_replica_lag_Evt050"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_hikari_max_active_051",
            "hikari_max_active_certificationexam",
            "PDF_RENDER_POOL_MYSQLPOOLSIZING",
            "DataScienceClub_MysqlPoolSizing",
            276,
            2,
            1.45,
            82.2,
            "MysqlPoolSizing_CertificationExam_hikari_max_active_Evt051"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_leak_detect_2s_052",
            "leak_detect_2s_techsymposium",
            "TX_PESSIMISTIC_MYSQLPOOLSIZING",
            "AthleticsCouncil_MysqlPoolSizing",
            65,
            3,
            1.6,
            94.7,
            "MysqlPoolSizing_TechSymposium_leak_detect_2s_Evt052"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_prep_stmt_cache_053",
            "prep_stmt_cache_culturalfest",
            "INDEX_COVERED_MYSQLPOOLSIZING",
            "FinTechForum_MysqlPoolSizing",
            84,
            4,
            1.75,
            91.2,
            "MysqlPoolSizing_CulturalFest_prep_stmt_cache_Evt053"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_idle_timeout_ms_054",
            "idle_timeout_ms_sportsleague",
            "WS_FANOUT_SHARD_MYSQLPOOLSIZING",
            "EntrepreneurCell_MysqlPoolSizing",
            113,
            5,
            1.9,
            95.0,
            "MysqlPoolSizing_SportsLeague_idle_timeout_ms_Evt054"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_read_replica_lag_055",
            "read_replica_lag_researchcolloquium",
            "BATCH_ASYNC_JOB_MYSQLPOOLSIZING",
            "RoboticsSociety_MysqlPoolSizing",
            172,
            1,
            2.05,
            91.2,
            "MysqlPoolSizing_ResearchColloquium_read_replica_lag_Evt055"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_hikari_max_active_056",
            "hikari_max_active_opensourceday",
            "SANDBOX_WEBHOOK_MYSQLPOOLSIZING",
            "DataScienceClub_MysqlPoolSizing",
            236,
            2,
            1.0,
            87.2,
            "MysqlPoolSizing_OpenSourceDay_hikari_max_active_Evt056"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_leak_detect_2s_057",
            "leak_detect_2s_keynoteplenary",
            "PDF_RENDER_POOL_MYSQLPOOLSIZING",
            "AthleticsCouncil_MysqlPoolSizing",
            300,
            3,
            1.15,
            82.2,
            "MysqlPoolSizing_KeynotePlenary_leak_detect_2s_Evt057"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_prep_stmt_cache_058",
            "prep_stmt_cache_paneldebate",
            "TX_PESSIMISTIC_MYSQLPOOLSIZING",
            "FinTechForum_MysqlPoolSizing",
            89,
            4,
            1.3,
            94.7,
            "MysqlPoolSizing_PanelDebate_prep_stmt_cache_Evt058"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_idle_timeout_ms_059",
            "idle_timeout_ms_campushackathon",
            "INDEX_COVERED_MYSQLPOOLSIZING",
            "EntrepreneurCell_MysqlPoolSizing",
            108,
            5,
            1.45,
            91.2,
            "MysqlPoolSizing_CampusHackathon_idle_timeout_ms_Evt059"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_read_replica_lag_060",
            "read_replica_lag_workshoplab",
            "WS_FANOUT_SHARD_MYSQLPOOLSIZING",
            "RoboticsSociety_MysqlPoolSizing",
            137,
            1,
            1.6,
            95.0,
            "MysqlPoolSizing_WorkshopLab_read_replica_lag_Evt060"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_hikari_max_active_061",
            "hikari_max_active_careerexpo",
            "BATCH_ASYNC_JOB_MYSQLPOOLSIZING",
            "DataScienceClub_MysqlPoolSizing",
            196,
            2,
            1.75,
            91.2,
            "MysqlPoolSizing_CareerExpo_hikari_max_active_Evt061"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_leak_detect_2s_062",
            "leak_detect_2s_alumnisummit",
            "SANDBOX_WEBHOOK_MYSQLPOOLSIZING",
            "AthleticsCouncil_MysqlPoolSizing",
            260,
            3,
            1.9,
            87.2,
            "MysqlPoolSizing_AlumniSummit_leak_detect_2s_Evt062"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_prep_stmt_cache_063",
            "prep_stmt_cache_founderpitch",
            "PDF_RENDER_POOL_MYSQLPOOLSIZING",
            "FinTechForum_MysqlPoolSizing",
            240,
            4,
            2.05,
            82.2,
            "MysqlPoolSizing_FounderPitch_prep_stmt_cache_Evt063"
        ));
        return entries;
    }

    private static List<MysqlPoolSizingPolicyRule> loadStageDeltaPolicies() {
        List<MysqlPoolSizingPolicyRule> entries = new ArrayList<>(22);
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_idle_timeout_ms_064",
            "idle_timeout_ms_careerexpo",
            "INDEX_COVERED_MYSQLPOOLSIZING",
            "CyberDefenseLab_MysqlPoolSizing",
            44,
            5,
            1.0,
            92.4,
            "MysqlPoolSizing_CareerExpo_idle_timeout_ms_Evt064"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_read_replica_lag_065",
            "read_replica_lag_alumnisummit",
            "WS_FANOUT_SHARD_MYSQLPOOLSIZING",
            "DebateUnion_MysqlPoolSizing",
            73,
            1,
            1.15,
            89.0,
            "MysqlPoolSizing_AlumniSummit_read_replica_lag_Evt065"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_hikari_max_active_066",
            "hikari_max_active_founderpitch",
            "BATCH_ASYNC_JOB_MYSQLPOOLSIZING",
            "DesignCollective_MysqlPoolSizing",
            132,
            2,
            1.3,
            92.4,
            "MysqlPoolSizing_FounderPitch_hikari_max_active_Evt066"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_leak_detect_2s_067",
            "leak_detect_2s_volunteerdrive",
            "SANDBOX_WEBHOOK_MYSQLPOOLSIZING",
            "CloudNativeChapter_MysqlPoolSizing",
            196,
            3,
            1.45,
            88.4,
            "MysqlPoolSizing_VolunteerDrive_leak_detect_2s_Evt067"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_prep_stmt_cache_068",
            "prep_stmt_cache_cluborientation",
            "PDF_RENDER_POOL_MYSQLPOOLSIZING",
            "EngineeringGuild_MysqlPoolSizing",
            260,
            4,
            1.6,
            83.4,
            "MysqlPoolSizing_ClubOrientation_prep_stmt_cache_Evt068"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_idle_timeout_ms_069",
            "idle_timeout_ms_certificationexam",
            "TX_PESSIMISTIC_MYSQLPOOLSIZING",
            "CyberDefenseLab_MysqlPoolSizing",
            49,
            5,
            1.75,
            95.9,
            "MysqlPoolSizing_CertificationExam_idle_timeout_ms_Evt069"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_read_replica_lag_070",
            "read_replica_lag_techsymposium",
            "INDEX_COVERED_MYSQLPOOLSIZING",
            "DebateUnion_MysqlPoolSizing",
            68,
            1,
            1.9,
            92.4,
            "MysqlPoolSizing_TechSymposium_read_replica_lag_Evt070"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_hikari_max_active_071",
            "hikari_max_active_culturalfest",
            "WS_FANOUT_SHARD_MYSQLPOOLSIZING",
            "DesignCollective_MysqlPoolSizing",
            97,
            2,
            2.05,
            89.0,
            "MysqlPoolSizing_CulturalFest_hikari_max_active_Evt071"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_leak_detect_2s_072",
            "leak_detect_2s_sportsleague",
            "BATCH_ASYNC_JOB_MYSQLPOOLSIZING",
            "CloudNativeChapter_MysqlPoolSizing",
            156,
            3,
            1.0,
            92.4,
            "MysqlPoolSizing_SportsLeague_leak_detect_2s_Evt072"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_prep_stmt_cache_073",
            "prep_stmt_cache_researchcolloquium",
            "SANDBOX_WEBHOOK_MYSQLPOOLSIZING",
            "EngineeringGuild_MysqlPoolSizing",
            220,
            4,
            1.15,
            88.4,
            "MysqlPoolSizing_ResearchColloquium_prep_stmt_cache_Evt073"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_idle_timeout_ms_074",
            "idle_timeout_ms_opensourceday",
            "PDF_RENDER_POOL_MYSQLPOOLSIZING",
            "CyberDefenseLab_MysqlPoolSizing",
            284,
            5,
            1.3,
            83.4,
            "MysqlPoolSizing_OpenSourceDay_idle_timeout_ms_Evt074"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_read_replica_lag_075",
            "read_replica_lag_keynoteplenary",
            "TX_PESSIMISTIC_MYSQLPOOLSIZING",
            "DebateUnion_MysqlPoolSizing",
            73,
            1,
            1.45,
            95.9,
            "MysqlPoolSizing_KeynotePlenary_read_replica_lag_Evt075"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_hikari_max_active_076",
            "hikari_max_active_paneldebate",
            "INDEX_COVERED_MYSQLPOOLSIZING",
            "DesignCollective_MysqlPoolSizing",
            92,
            2,
            1.6,
            92.4,
            "MysqlPoolSizing_PanelDebate_hikari_max_active_Evt076"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_leak_detect_2s_077",
            "leak_detect_2s_campushackathon",
            "WS_FANOUT_SHARD_MYSQLPOOLSIZING",
            "CloudNativeChapter_MysqlPoolSizing",
            121,
            3,
            1.75,
            89.0,
            "MysqlPoolSizing_CampusHackathon_leak_detect_2s_Evt077"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_prep_stmt_cache_078",
            "prep_stmt_cache_workshoplab",
            "BATCH_ASYNC_JOB_MYSQLPOOLSIZING",
            "EngineeringGuild_MysqlPoolSizing",
            180,
            4,
            1.9,
            92.4,
            "MysqlPoolSizing_WorkshopLab_prep_stmt_cache_Evt078"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_idle_timeout_ms_079",
            "idle_timeout_ms_careerexpo",
            "SANDBOX_WEBHOOK_MYSQLPOOLSIZING",
            "CyberDefenseLab_MysqlPoolSizing",
            244,
            5,
            2.05,
            88.4,
            "MysqlPoolSizing_CareerExpo_idle_timeout_ms_Evt079"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_read_replica_lag_080",
            "read_replica_lag_alumnisummit",
            "PDF_RENDER_POOL_MYSQLPOOLSIZING",
            "DebateUnion_MysqlPoolSizing",
            308,
            1,
            1.0,
            83.4,
            "MysqlPoolSizing_AlumniSummit_read_replica_lag_Evt080"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_hikari_max_active_081",
            "hikari_max_active_founderpitch",
            "TX_PESSIMISTIC_MYSQLPOOLSIZING",
            "DesignCollective_MysqlPoolSizing",
            97,
            2,
            1.15,
            95.9,
            "MysqlPoolSizing_FounderPitch_hikari_max_active_Evt081"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_leak_detect_2s_082",
            "leak_detect_2s_volunteerdrive",
            "INDEX_COVERED_MYSQLPOOLSIZING",
            "CloudNativeChapter_MysqlPoolSizing",
            116,
            3,
            1.3,
            92.4,
            "MysqlPoolSizing_VolunteerDrive_leak_detect_2s_Evt082"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_prep_stmt_cache_083",
            "prep_stmt_cache_cluborientation",
            "WS_FANOUT_SHARD_MYSQLPOOLSIZING",
            "EngineeringGuild_MysqlPoolSizing",
            145,
            4,
            1.45,
            89.0,
            "MysqlPoolSizing_ClubOrientation_prep_stmt_cache_Evt083"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_idle_timeout_ms_084",
            "idle_timeout_ms_certificationexam",
            "BATCH_ASYNC_JOB_MYSQLPOOLSIZING",
            "CyberDefenseLab_MysqlPoolSizing",
            120,
            5,
            1.6,
            92.4,
            "MysqlPoolSizing_CertificationExam_idle_timeout_ms_Evt084"
        ));
        return entries;
    }

    private static List<MysqlPoolSizingPolicyRule> loadStageEpsilonPolicies() {
        List<MysqlPoolSizingPolicyRule> entries = new ArrayList<>(22);
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_read_replica_lag_085",
            "read_replica_lag_volunteerdrive",
            "PDF_RENDER_POOL_MYSQLPOOLSIZING",
            "DataScienceClub_MysqlPoolSizing",
            244,
            1,
            1.75,
            84.6,
            "MysqlPoolSizing_VolunteerDrive_read_replica_lag_Evt085"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_hikari_max_active_086",
            "hikari_max_active_cluborientation",
            "TX_PESSIMISTIC_MYSQLPOOLSIZING",
            "AthleticsCouncil_MysqlPoolSizing",
            33,
            2,
            1.9,
            97.0,
            "MysqlPoolSizing_ClubOrientation_hikari_max_active_Evt086"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_leak_detect_2s_087",
            "leak_detect_2s_certificationexam",
            "INDEX_COVERED_MYSQLPOOLSIZING",
            "FinTechForum_MysqlPoolSizing",
            52,
            3,
            2.05,
            93.6,
            "MysqlPoolSizing_CertificationExam_leak_detect_2s_Evt087"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_prep_stmt_cache_088",
            "prep_stmt_cache_techsymposium",
            "WS_FANOUT_SHARD_MYSQLPOOLSIZING",
            "EntrepreneurCell_MysqlPoolSizing",
            81,
            4,
            1.0,
            90.2,
            "MysqlPoolSizing_TechSymposium_prep_stmt_cache_Evt088"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_idle_timeout_ms_089",
            "idle_timeout_ms_culturalfest",
            "BATCH_ASYNC_JOB_MYSQLPOOLSIZING",
            "RoboticsSociety_MysqlPoolSizing",
            140,
            5,
            1.15,
            86.4,
            "MysqlPoolSizing_CulturalFest_idle_timeout_ms_Evt089"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_read_replica_lag_090",
            "read_replica_lag_sportsleague",
            "SANDBOX_WEBHOOK_MYSQLPOOLSIZING",
            "DataScienceClub_MysqlPoolSizing",
            204,
            1,
            1.3,
            89.6,
            "MysqlPoolSizing_SportsLeague_read_replica_lag_Evt090"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_hikari_max_active_091",
            "hikari_max_active_researchcolloquium",
            "PDF_RENDER_POOL_MYSQLPOOLSIZING",
            "AthleticsCouncil_MysqlPoolSizing",
            268,
            2,
            1.45,
            84.6,
            "MysqlPoolSizing_ResearchColloquium_hikari_max_active_Evt091"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_leak_detect_2s_092",
            "leak_detect_2s_opensourceday",
            "TX_PESSIMISTIC_MYSQLPOOLSIZING",
            "FinTechForum_MysqlPoolSizing",
            57,
            3,
            1.6,
            97.0,
            "MysqlPoolSizing_OpenSourceDay_leak_detect_2s_Evt092"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_prep_stmt_cache_093",
            "prep_stmt_cache_keynoteplenary",
            "INDEX_COVERED_MYSQLPOOLSIZING",
            "EntrepreneurCell_MysqlPoolSizing",
            76,
            4,
            1.75,
            93.6,
            "MysqlPoolSizing_KeynotePlenary_prep_stmt_cache_Evt093"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_idle_timeout_ms_094",
            "idle_timeout_ms_paneldebate",
            "WS_FANOUT_SHARD_MYSQLPOOLSIZING",
            "RoboticsSociety_MysqlPoolSizing",
            105,
            5,
            1.9,
            90.2,
            "MysqlPoolSizing_PanelDebate_idle_timeout_ms_Evt094"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_read_replica_lag_095",
            "read_replica_lag_campushackathon",
            "BATCH_ASYNC_JOB_MYSQLPOOLSIZING",
            "DataScienceClub_MysqlPoolSizing",
            164,
            1,
            2.05,
            86.4,
            "MysqlPoolSizing_CampusHackathon_read_replica_lag_Evt095"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_hikari_max_active_096",
            "hikari_max_active_workshoplab",
            "SANDBOX_WEBHOOK_MYSQLPOOLSIZING",
            "AthleticsCouncil_MysqlPoolSizing",
            228,
            2,
            1.0,
            89.6,
            "MysqlPoolSizing_WorkshopLab_hikari_max_active_Evt096"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_leak_detect_2s_097",
            "leak_detect_2s_careerexpo",
            "PDF_RENDER_POOL_MYSQLPOOLSIZING",
            "FinTechForum_MysqlPoolSizing",
            292,
            3,
            1.15,
            84.6,
            "MysqlPoolSizing_CareerExpo_leak_detect_2s_Evt097"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_prep_stmt_cache_098",
            "prep_stmt_cache_alumnisummit",
            "TX_PESSIMISTIC_MYSQLPOOLSIZING",
            "EntrepreneurCell_MysqlPoolSizing",
            81,
            4,
            1.3,
            97.0,
            "MysqlPoolSizing_AlumniSummit_prep_stmt_cache_Evt098"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_idle_timeout_ms_099",
            "idle_timeout_ms_founderpitch",
            "INDEX_COVERED_MYSQLPOOLSIZING",
            "RoboticsSociety_MysqlPoolSizing",
            100,
            5,
            1.45,
            93.6,
            "MysqlPoolSizing_FounderPitch_idle_timeout_ms_Evt099"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_read_replica_lag_100",
            "read_replica_lag_volunteerdrive",
            "WS_FANOUT_SHARD_MYSQLPOOLSIZING",
            "DataScienceClub_MysqlPoolSizing",
            129,
            1,
            1.6,
            90.2,
            "MysqlPoolSizing_VolunteerDrive_read_replica_lag_Evt100"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_hikari_max_active_101",
            "hikari_max_active_cluborientation",
            "BATCH_ASYNC_JOB_MYSQLPOOLSIZING",
            "AthleticsCouncil_MysqlPoolSizing",
            188,
            2,
            1.75,
            86.4,
            "MysqlPoolSizing_ClubOrientation_hikari_max_active_Evt101"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_leak_detect_2s_102",
            "leak_detect_2s_certificationexam",
            "SANDBOX_WEBHOOK_MYSQLPOOLSIZING",
            "FinTechForum_MysqlPoolSizing",
            252,
            3,
            1.9,
            89.6,
            "MysqlPoolSizing_CertificationExam_leak_detect_2s_Evt102"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_prep_stmt_cache_103",
            "prep_stmt_cache_techsymposium",
            "PDF_RENDER_POOL_MYSQLPOOLSIZING",
            "EntrepreneurCell_MysqlPoolSizing",
            316,
            4,
            2.05,
            84.6,
            "MysqlPoolSizing_TechSymposium_prep_stmt_cache_Evt103"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_idle_timeout_ms_104",
            "idle_timeout_ms_culturalfest",
            "TX_PESSIMISTIC_MYSQLPOOLSIZING",
            "RoboticsSociety_MysqlPoolSizing",
            105,
            5,
            1.0,
            97.0,
            "MysqlPoolSizing_CulturalFest_idle_timeout_ms_Evt104"
        ));
        entries.add(new MysqlPoolSizingPolicyRule(
            "es_mysql_pool_sizing_read_replica_lag_105",
            "read_replica_lag_sportsleague",
            "INDEX_COVERED_MYSQLPOOLSIZING",
            "DataScienceClub_MysqlPoolSizing",
            40,
            1,
            1.15,
            93.6,
            "MysqlPoolSizing_SportsLeague_read_replica_lag_Evt105"
        ));
        return entries;
    }

    public double computeMysqlPoolSizingHikariMaxActiveSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for MysqlPoolSizing.hikari_max_active");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeMysqlPoolSizingLeakDetect2sSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for MysqlPoolSizing.leak_detect_2s");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeMysqlPoolSizingPrepStmtCacheSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for MysqlPoolSizing.prep_stmt_cache");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeMysqlPoolSizingIdleTimeoutMsSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for MysqlPoolSizing.idle_timeout_ms");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeMysqlPoolSizingReadReplicaLagSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for MysqlPoolSizing.read_replica_lag");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
