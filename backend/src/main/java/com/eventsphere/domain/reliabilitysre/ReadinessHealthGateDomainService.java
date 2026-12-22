package com.eventsphere.domain.reliabilitysre;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ReadinessHealthGateDomainService {

    public record ReadinessHealthGatePolicyRule(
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

    public record ReadinessHealthGateAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<ReadinessHealthGatePolicyRule> violations
    ) {}

    private final Map<String, ReadinessHealthGatePolicyRule> policyCatalog = new LinkedHashMap<>();

    public ReadinessHealthGateDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<ReadinessHealthGatePolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public ReadinessHealthGateAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<ReadinessHealthGatePolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new ReadinessHealthGateAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<ReadinessHealthGatePolicyRule> loadStageAlphaPolicies() {
        List<ReadinessHealthGatePolicyRule> entries = new ArrayList<>(22);
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_mysql_ping_select1_001",
            "mysql_ping_select1_techsymposium",
            "INDEX_COVERED_READINESSHEALTHGATE",
            "RoboticsSociety_ReadinessHealthGate",
            44,
            2,
            1.15,
            96.0,
            "ReadinessHealthGate_TechSymposium_mysql_ping_select1_Evt001"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_redis_ws_broker_002",
            "redis_ws_broker_culturalfest",
            "WS_FANOUT_SHARD_READINESSHEALTHGATE",
            "DataScienceClub_ReadinessHealthGate",
            73,
            3,
            1.3,
            92.6,
            "ReadinessHealthGate_CulturalFest_redis_ws_broker_Evt002"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_disk_headroom_15_003",
            "disk_headroom_15_sportsleague",
            "BATCH_ASYNC_JOB_READINESSHEALTHGATE",
            "AthleticsCouncil_ReadinessHealthGate",
            132,
            4,
            1.45,
            88.8,
            "ReadinessHealthGate_SportsLeague_disk_headroom_15_Evt003"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_warmup_cache_ok_004",
            "warmup_cache_ok_researchcolloquium",
            "SANDBOX_WEBHOOK_READINESSHEALTHGATE",
            "FinTechForum_ReadinessHealthGate",
            196,
            5,
            1.6,
            84.8,
            "ReadinessHealthGate_ResearchColloquium_warmup_cache_ok_Evt004"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_graceful_drain_005",
            "graceful_drain_opensourceday",
            "PDF_RENDER_POOL_READINESSHEALTHGATE",
            "EntrepreneurCell_ReadinessHealthGate",
            260,
            1,
            1.75,
            79.8,
            "ReadinessHealthGate_OpenSourceDay_graceful_drain_Evt005"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_mysql_ping_select1_006",
            "mysql_ping_select1_keynoteplenary",
            "TX_PESSIMISTIC_READINESSHEALTHGATE",
            "RoboticsSociety_ReadinessHealthGate",
            49,
            2,
            1.9,
            97.0,
            "ReadinessHealthGate_KeynotePlenary_mysql_ping_select1_Evt006"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_redis_ws_broker_007",
            "redis_ws_broker_paneldebate",
            "INDEX_COVERED_READINESSHEALTHGATE",
            "DataScienceClub_ReadinessHealthGate",
            68,
            3,
            2.05,
            96.0,
            "ReadinessHealthGate_PanelDebate_redis_ws_broker_Evt007"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_disk_headroom_15_008",
            "disk_headroom_15_campushackathon",
            "WS_FANOUT_SHARD_READINESSHEALTHGATE",
            "AthleticsCouncil_ReadinessHealthGate",
            97,
            4,
            1.0,
            92.6,
            "ReadinessHealthGate_CampusHackathon_disk_headroom_15_Evt008"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_warmup_cache_ok_009",
            "warmup_cache_ok_workshoplab",
            "BATCH_ASYNC_JOB_READINESSHEALTHGATE",
            "FinTechForum_ReadinessHealthGate",
            156,
            5,
            1.15,
            88.8,
            "ReadinessHealthGate_WorkshopLab_warmup_cache_ok_Evt009"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_graceful_drain_010",
            "graceful_drain_careerexpo",
            "SANDBOX_WEBHOOK_READINESSHEALTHGATE",
            "EntrepreneurCell_ReadinessHealthGate",
            220,
            1,
            1.3,
            84.8,
            "ReadinessHealthGate_CareerExpo_graceful_drain_Evt010"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_mysql_ping_select1_011",
            "mysql_ping_select1_alumnisummit",
            "PDF_RENDER_POOL_READINESSHEALTHGATE",
            "RoboticsSociety_ReadinessHealthGate",
            284,
            2,
            1.45,
            79.8,
            "ReadinessHealthGate_AlumniSummit_mysql_ping_select1_Evt011"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_redis_ws_broker_012",
            "redis_ws_broker_founderpitch",
            "TX_PESSIMISTIC_READINESSHEALTHGATE",
            "DataScienceClub_ReadinessHealthGate",
            73,
            3,
            1.6,
            97.0,
            "ReadinessHealthGate_FounderPitch_redis_ws_broker_Evt012"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_disk_headroom_15_013",
            "disk_headroom_15_volunteerdrive",
            "INDEX_COVERED_READINESSHEALTHGATE",
            "AthleticsCouncil_ReadinessHealthGate",
            92,
            4,
            1.75,
            96.0,
            "ReadinessHealthGate_VolunteerDrive_disk_headroom_15_Evt013"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_warmup_cache_ok_014",
            "warmup_cache_ok_cluborientation",
            "WS_FANOUT_SHARD_READINESSHEALTHGATE",
            "FinTechForum_ReadinessHealthGate",
            121,
            5,
            1.9,
            92.6,
            "ReadinessHealthGate_ClubOrientation_warmup_cache_ok_Evt014"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_graceful_drain_015",
            "graceful_drain_certificationexam",
            "BATCH_ASYNC_JOB_READINESSHEALTHGATE",
            "EntrepreneurCell_ReadinessHealthGate",
            180,
            1,
            2.05,
            88.8,
            "ReadinessHealthGate_CertificationExam_graceful_drain_Evt015"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_mysql_ping_select1_016",
            "mysql_ping_select1_techsymposium",
            "SANDBOX_WEBHOOK_READINESSHEALTHGATE",
            "RoboticsSociety_ReadinessHealthGate",
            244,
            2,
            1.0,
            84.8,
            "ReadinessHealthGate_TechSymposium_mysql_ping_select1_Evt016"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_redis_ws_broker_017",
            "redis_ws_broker_culturalfest",
            "PDF_RENDER_POOL_READINESSHEALTHGATE",
            "DataScienceClub_ReadinessHealthGate",
            308,
            3,
            1.15,
            79.8,
            "ReadinessHealthGate_CulturalFest_redis_ws_broker_Evt017"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_disk_headroom_15_018",
            "disk_headroom_15_sportsleague",
            "TX_PESSIMISTIC_READINESSHEALTHGATE",
            "AthleticsCouncil_ReadinessHealthGate",
            97,
            4,
            1.3,
            97.0,
            "ReadinessHealthGate_SportsLeague_disk_headroom_15_Evt018"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_warmup_cache_ok_019",
            "warmup_cache_ok_researchcolloquium",
            "INDEX_COVERED_READINESSHEALTHGATE",
            "FinTechForum_ReadinessHealthGate",
            116,
            5,
            1.45,
            96.0,
            "ReadinessHealthGate_ResearchColloquium_warmup_cache_ok_Evt019"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_graceful_drain_020",
            "graceful_drain_opensourceday",
            "WS_FANOUT_SHARD_READINESSHEALTHGATE",
            "EntrepreneurCell_ReadinessHealthGate",
            145,
            1,
            1.6,
            92.6,
            "ReadinessHealthGate_OpenSourceDay_graceful_drain_Evt020"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_mysql_ping_select1_021",
            "mysql_ping_select1_keynoteplenary",
            "BATCH_ASYNC_JOB_READINESSHEALTHGATE",
            "RoboticsSociety_ReadinessHealthGate",
            120,
            2,
            1.75,
            88.8,
            "ReadinessHealthGate_KeynotePlenary_mysql_ping_select1_Evt021"
        ));
        return entries;
    }

    private static List<ReadinessHealthGatePolicyRule> loadStageBetaPolicies() {
        List<ReadinessHealthGatePolicyRule> entries = new ArrayList<>(22);
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_redis_ws_broker_022",
            "redis_ws_broker_researchcolloquium",
            "PDF_RENDER_POOL_READINESSHEALTHGATE",
            "DesignCollective_ReadinessHealthGate",
            244,
            3,
            1.9,
            81.0,
            "ReadinessHealthGate_ResearchColloquium_redis_ws_broker_Evt022"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_disk_headroom_15_023",
            "disk_headroom_15_opensourceday",
            "TX_PESSIMISTIC_READINESSHEALTHGATE",
            "CloudNativeChapter_ReadinessHealthGate",
            33,
            4,
            2.05,
            93.5,
            "ReadinessHealthGate_OpenSourceDay_disk_headroom_15_Evt023"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_warmup_cache_ok_024",
            "warmup_cache_ok_keynoteplenary",
            "INDEX_COVERED_READINESSHEALTHGATE",
            "EngineeringGuild_ReadinessHealthGate",
            52,
            5,
            1.0,
            97.0,
            "ReadinessHealthGate_KeynotePlenary_warmup_cache_ok_Evt024"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_graceful_drain_025",
            "graceful_drain_paneldebate",
            "WS_FANOUT_SHARD_READINESSHEALTHGATE",
            "CyberDefenseLab_ReadinessHealthGate",
            81,
            1,
            1.15,
            93.8,
            "ReadinessHealthGate_PanelDebate_graceful_drain_Evt025"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_mysql_ping_select1_026",
            "mysql_ping_select1_campushackathon",
            "BATCH_ASYNC_JOB_READINESSHEALTHGATE",
            "DebateUnion_ReadinessHealthGate",
            140,
            2,
            1.3,
            90.0,
            "ReadinessHealthGate_CampusHackathon_mysql_ping_select1_Evt026"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_redis_ws_broker_027",
            "redis_ws_broker_workshoplab",
            "SANDBOX_WEBHOOK_READINESSHEALTHGATE",
            "DesignCollective_ReadinessHealthGate",
            204,
            3,
            1.45,
            86.0,
            "ReadinessHealthGate_WorkshopLab_redis_ws_broker_Evt027"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_disk_headroom_15_028",
            "disk_headroom_15_careerexpo",
            "PDF_RENDER_POOL_READINESSHEALTHGATE",
            "CloudNativeChapter_ReadinessHealthGate",
            268,
            4,
            1.6,
            81.0,
            "ReadinessHealthGate_CareerExpo_disk_headroom_15_Evt028"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_warmup_cache_ok_029",
            "warmup_cache_ok_alumnisummit",
            "TX_PESSIMISTIC_READINESSHEALTHGATE",
            "EngineeringGuild_ReadinessHealthGate",
            57,
            5,
            1.75,
            93.5,
            "ReadinessHealthGate_AlumniSummit_warmup_cache_ok_Evt029"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_graceful_drain_030",
            "graceful_drain_founderpitch",
            "INDEX_COVERED_READINESSHEALTHGATE",
            "CyberDefenseLab_ReadinessHealthGate",
            76,
            1,
            1.9,
            97.0,
            "ReadinessHealthGate_FounderPitch_graceful_drain_Evt030"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_mysql_ping_select1_031",
            "mysql_ping_select1_volunteerdrive",
            "WS_FANOUT_SHARD_READINESSHEALTHGATE",
            "DebateUnion_ReadinessHealthGate",
            105,
            2,
            2.05,
            93.8,
            "ReadinessHealthGate_VolunteerDrive_mysql_ping_select1_Evt031"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_redis_ws_broker_032",
            "redis_ws_broker_cluborientation",
            "BATCH_ASYNC_JOB_READINESSHEALTHGATE",
            "DesignCollective_ReadinessHealthGate",
            164,
            3,
            1.0,
            90.0,
            "ReadinessHealthGate_ClubOrientation_redis_ws_broker_Evt032"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_disk_headroom_15_033",
            "disk_headroom_15_certificationexam",
            "SANDBOX_WEBHOOK_READINESSHEALTHGATE",
            "CloudNativeChapter_ReadinessHealthGate",
            228,
            4,
            1.15,
            86.0,
            "ReadinessHealthGate_CertificationExam_disk_headroom_15_Evt033"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_warmup_cache_ok_034",
            "warmup_cache_ok_techsymposium",
            "PDF_RENDER_POOL_READINESSHEALTHGATE",
            "EngineeringGuild_ReadinessHealthGate",
            292,
            5,
            1.3,
            81.0,
            "ReadinessHealthGate_TechSymposium_warmup_cache_ok_Evt034"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_graceful_drain_035",
            "graceful_drain_culturalfest",
            "TX_PESSIMISTIC_READINESSHEALTHGATE",
            "CyberDefenseLab_ReadinessHealthGate",
            81,
            1,
            1.45,
            93.5,
            "ReadinessHealthGate_CulturalFest_graceful_drain_Evt035"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_mysql_ping_select1_036",
            "mysql_ping_select1_sportsleague",
            "INDEX_COVERED_READINESSHEALTHGATE",
            "DebateUnion_ReadinessHealthGate",
            100,
            2,
            1.6,
            97.0,
            "ReadinessHealthGate_SportsLeague_mysql_ping_select1_Evt036"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_redis_ws_broker_037",
            "redis_ws_broker_researchcolloquium",
            "WS_FANOUT_SHARD_READINESSHEALTHGATE",
            "DesignCollective_ReadinessHealthGate",
            129,
            3,
            1.75,
            93.8,
            "ReadinessHealthGate_ResearchColloquium_redis_ws_broker_Evt037"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_disk_headroom_15_038",
            "disk_headroom_15_opensourceday",
            "BATCH_ASYNC_JOB_READINESSHEALTHGATE",
            "CloudNativeChapter_ReadinessHealthGate",
            188,
            4,
            1.9,
            90.0,
            "ReadinessHealthGate_OpenSourceDay_disk_headroom_15_Evt038"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_warmup_cache_ok_039",
            "warmup_cache_ok_keynoteplenary",
            "SANDBOX_WEBHOOK_READINESSHEALTHGATE",
            "EngineeringGuild_ReadinessHealthGate",
            252,
            5,
            2.05,
            86.0,
            "ReadinessHealthGate_KeynotePlenary_warmup_cache_ok_Evt039"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_graceful_drain_040",
            "graceful_drain_paneldebate",
            "PDF_RENDER_POOL_READINESSHEALTHGATE",
            "CyberDefenseLab_ReadinessHealthGate",
            316,
            1,
            1.0,
            81.0,
            "ReadinessHealthGate_PanelDebate_graceful_drain_Evt040"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_mysql_ping_select1_041",
            "mysql_ping_select1_campushackathon",
            "TX_PESSIMISTIC_READINESSHEALTHGATE",
            "DebateUnion_ReadinessHealthGate",
            105,
            2,
            1.15,
            93.5,
            "ReadinessHealthGate_CampusHackathon_mysql_ping_select1_Evt041"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_redis_ws_broker_042",
            "redis_ws_broker_workshoplab",
            "INDEX_COVERED_READINESSHEALTHGATE",
            "DesignCollective_ReadinessHealthGate",
            40,
            3,
            1.3,
            97.0,
            "ReadinessHealthGate_WorkshopLab_redis_ws_broker_Evt042"
        ));
        return entries;
    }

    private static List<ReadinessHealthGatePolicyRule> loadStageGammaPolicies() {
        List<ReadinessHealthGatePolicyRule> entries = new ArrayList<>(22);
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_disk_headroom_15_043",
            "disk_headroom_15_paneldebate",
            "BATCH_ASYNC_JOB_READINESSHEALTHGATE",
            "FinTechForum_ReadinessHealthGate",
            124,
            4,
            1.45,
            91.2,
            "ReadinessHealthGate_PanelDebate_disk_headroom_15_Evt043"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_warmup_cache_ok_044",
            "warmup_cache_ok_campushackathon",
            "SANDBOX_WEBHOOK_READINESSHEALTHGATE",
            "EntrepreneurCell_ReadinessHealthGate",
            188,
            5,
            1.6,
            87.2,
            "ReadinessHealthGate_CampusHackathon_warmup_cache_ok_Evt044"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_graceful_drain_045",
            "graceful_drain_workshoplab",
            "PDF_RENDER_POOL_READINESSHEALTHGATE",
            "RoboticsSociety_ReadinessHealthGate",
            252,
            1,
            1.75,
            82.2,
            "ReadinessHealthGate_WorkshopLab_graceful_drain_Evt045"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_mysql_ping_select1_046",
            "mysql_ping_select1_careerexpo",
            "TX_PESSIMISTIC_READINESSHEALTHGATE",
            "DataScienceClub_ReadinessHealthGate",
            41,
            2,
            1.9,
            94.7,
            "ReadinessHealthGate_CareerExpo_mysql_ping_select1_Evt046"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_redis_ws_broker_047",
            "redis_ws_broker_alumnisummit",
            "INDEX_COVERED_READINESSHEALTHGATE",
            "AthleticsCouncil_ReadinessHealthGate",
            60,
            3,
            2.05,
            91.2,
            "ReadinessHealthGate_AlumniSummit_redis_ws_broker_Evt047"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_disk_headroom_15_048",
            "disk_headroom_15_founderpitch",
            "WS_FANOUT_SHARD_READINESSHEALTHGATE",
            "FinTechForum_ReadinessHealthGate",
            89,
            4,
            1.0,
            95.0,
            "ReadinessHealthGate_FounderPitch_disk_headroom_15_Evt048"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_warmup_cache_ok_049",
            "warmup_cache_ok_volunteerdrive",
            "BATCH_ASYNC_JOB_READINESSHEALTHGATE",
            "EntrepreneurCell_ReadinessHealthGate",
            148,
            5,
            1.15,
            91.2,
            "ReadinessHealthGate_VolunteerDrive_warmup_cache_ok_Evt049"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_graceful_drain_050",
            "graceful_drain_cluborientation",
            "SANDBOX_WEBHOOK_READINESSHEALTHGATE",
            "RoboticsSociety_ReadinessHealthGate",
            212,
            1,
            1.3,
            87.2,
            "ReadinessHealthGate_ClubOrientation_graceful_drain_Evt050"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_mysql_ping_select1_051",
            "mysql_ping_select1_certificationexam",
            "PDF_RENDER_POOL_READINESSHEALTHGATE",
            "DataScienceClub_ReadinessHealthGate",
            276,
            2,
            1.45,
            82.2,
            "ReadinessHealthGate_CertificationExam_mysql_ping_select1_Evt051"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_redis_ws_broker_052",
            "redis_ws_broker_techsymposium",
            "TX_PESSIMISTIC_READINESSHEALTHGATE",
            "AthleticsCouncil_ReadinessHealthGate",
            65,
            3,
            1.6,
            94.7,
            "ReadinessHealthGate_TechSymposium_redis_ws_broker_Evt052"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_disk_headroom_15_053",
            "disk_headroom_15_culturalfest",
            "INDEX_COVERED_READINESSHEALTHGATE",
            "FinTechForum_ReadinessHealthGate",
            84,
            4,
            1.75,
            91.2,
            "ReadinessHealthGate_CulturalFest_disk_headroom_15_Evt053"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_warmup_cache_ok_054",
            "warmup_cache_ok_sportsleague",
            "WS_FANOUT_SHARD_READINESSHEALTHGATE",
            "EntrepreneurCell_ReadinessHealthGate",
            113,
            5,
            1.9,
            95.0,
            "ReadinessHealthGate_SportsLeague_warmup_cache_ok_Evt054"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_graceful_drain_055",
            "graceful_drain_researchcolloquium",
            "BATCH_ASYNC_JOB_READINESSHEALTHGATE",
            "RoboticsSociety_ReadinessHealthGate",
            172,
            1,
            2.05,
            91.2,
            "ReadinessHealthGate_ResearchColloquium_graceful_drain_Evt055"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_mysql_ping_select1_056",
            "mysql_ping_select1_opensourceday",
            "SANDBOX_WEBHOOK_READINESSHEALTHGATE",
            "DataScienceClub_ReadinessHealthGate",
            236,
            2,
            1.0,
            87.2,
            "ReadinessHealthGate_OpenSourceDay_mysql_ping_select1_Evt056"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_redis_ws_broker_057",
            "redis_ws_broker_keynoteplenary",
            "PDF_RENDER_POOL_READINESSHEALTHGATE",
            "AthleticsCouncil_ReadinessHealthGate",
            300,
            3,
            1.15,
            82.2,
            "ReadinessHealthGate_KeynotePlenary_redis_ws_broker_Evt057"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_disk_headroom_15_058",
            "disk_headroom_15_paneldebate",
            "TX_PESSIMISTIC_READINESSHEALTHGATE",
            "FinTechForum_ReadinessHealthGate",
            89,
            4,
            1.3,
            94.7,
            "ReadinessHealthGate_PanelDebate_disk_headroom_15_Evt058"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_warmup_cache_ok_059",
            "warmup_cache_ok_campushackathon",
            "INDEX_COVERED_READINESSHEALTHGATE",
            "EntrepreneurCell_ReadinessHealthGate",
            108,
            5,
            1.45,
            91.2,
            "ReadinessHealthGate_CampusHackathon_warmup_cache_ok_Evt059"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_graceful_drain_060",
            "graceful_drain_workshoplab",
            "WS_FANOUT_SHARD_READINESSHEALTHGATE",
            "RoboticsSociety_ReadinessHealthGate",
            137,
            1,
            1.6,
            95.0,
            "ReadinessHealthGate_WorkshopLab_graceful_drain_Evt060"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_mysql_ping_select1_061",
            "mysql_ping_select1_careerexpo",
            "BATCH_ASYNC_JOB_READINESSHEALTHGATE",
            "DataScienceClub_ReadinessHealthGate",
            196,
            2,
            1.75,
            91.2,
            "ReadinessHealthGate_CareerExpo_mysql_ping_select1_Evt061"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_redis_ws_broker_062",
            "redis_ws_broker_alumnisummit",
            "SANDBOX_WEBHOOK_READINESSHEALTHGATE",
            "AthleticsCouncil_ReadinessHealthGate",
            260,
            3,
            1.9,
            87.2,
            "ReadinessHealthGate_AlumniSummit_redis_ws_broker_Evt062"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_disk_headroom_15_063",
            "disk_headroom_15_founderpitch",
            "PDF_RENDER_POOL_READINESSHEALTHGATE",
            "FinTechForum_ReadinessHealthGate",
            240,
            4,
            2.05,
            82.2,
            "ReadinessHealthGate_FounderPitch_disk_headroom_15_Evt063"
        ));
        return entries;
    }

    private static List<ReadinessHealthGatePolicyRule> loadStageDeltaPolicies() {
        List<ReadinessHealthGatePolicyRule> entries = new ArrayList<>(22);
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_warmup_cache_ok_064",
            "warmup_cache_ok_careerexpo",
            "INDEX_COVERED_READINESSHEALTHGATE",
            "CyberDefenseLab_ReadinessHealthGate",
            44,
            5,
            1.0,
            92.4,
            "ReadinessHealthGate_CareerExpo_warmup_cache_ok_Evt064"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_graceful_drain_065",
            "graceful_drain_alumnisummit",
            "WS_FANOUT_SHARD_READINESSHEALTHGATE",
            "DebateUnion_ReadinessHealthGate",
            73,
            1,
            1.15,
            89.0,
            "ReadinessHealthGate_AlumniSummit_graceful_drain_Evt065"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_mysql_ping_select1_066",
            "mysql_ping_select1_founderpitch",
            "BATCH_ASYNC_JOB_READINESSHEALTHGATE",
            "DesignCollective_ReadinessHealthGate",
            132,
            2,
            1.3,
            92.4,
            "ReadinessHealthGate_FounderPitch_mysql_ping_select1_Evt066"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_redis_ws_broker_067",
            "redis_ws_broker_volunteerdrive",
            "SANDBOX_WEBHOOK_READINESSHEALTHGATE",
            "CloudNativeChapter_ReadinessHealthGate",
            196,
            3,
            1.45,
            88.4,
            "ReadinessHealthGate_VolunteerDrive_redis_ws_broker_Evt067"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_disk_headroom_15_068",
            "disk_headroom_15_cluborientation",
            "PDF_RENDER_POOL_READINESSHEALTHGATE",
            "EngineeringGuild_ReadinessHealthGate",
            260,
            4,
            1.6,
            83.4,
            "ReadinessHealthGate_ClubOrientation_disk_headroom_15_Evt068"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_warmup_cache_ok_069",
            "warmup_cache_ok_certificationexam",
            "TX_PESSIMISTIC_READINESSHEALTHGATE",
            "CyberDefenseLab_ReadinessHealthGate",
            49,
            5,
            1.75,
            95.9,
            "ReadinessHealthGate_CertificationExam_warmup_cache_ok_Evt069"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_graceful_drain_070",
            "graceful_drain_techsymposium",
            "INDEX_COVERED_READINESSHEALTHGATE",
            "DebateUnion_ReadinessHealthGate",
            68,
            1,
            1.9,
            92.4,
            "ReadinessHealthGate_TechSymposium_graceful_drain_Evt070"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_mysql_ping_select1_071",
            "mysql_ping_select1_culturalfest",
            "WS_FANOUT_SHARD_READINESSHEALTHGATE",
            "DesignCollective_ReadinessHealthGate",
            97,
            2,
            2.05,
            89.0,
            "ReadinessHealthGate_CulturalFest_mysql_ping_select1_Evt071"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_redis_ws_broker_072",
            "redis_ws_broker_sportsleague",
            "BATCH_ASYNC_JOB_READINESSHEALTHGATE",
            "CloudNativeChapter_ReadinessHealthGate",
            156,
            3,
            1.0,
            92.4,
            "ReadinessHealthGate_SportsLeague_redis_ws_broker_Evt072"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_disk_headroom_15_073",
            "disk_headroom_15_researchcolloquium",
            "SANDBOX_WEBHOOK_READINESSHEALTHGATE",
            "EngineeringGuild_ReadinessHealthGate",
            220,
            4,
            1.15,
            88.4,
            "ReadinessHealthGate_ResearchColloquium_disk_headroom_15_Evt073"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_warmup_cache_ok_074",
            "warmup_cache_ok_opensourceday",
            "PDF_RENDER_POOL_READINESSHEALTHGATE",
            "CyberDefenseLab_ReadinessHealthGate",
            284,
            5,
            1.3,
            83.4,
            "ReadinessHealthGate_OpenSourceDay_warmup_cache_ok_Evt074"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_graceful_drain_075",
            "graceful_drain_keynoteplenary",
            "TX_PESSIMISTIC_READINESSHEALTHGATE",
            "DebateUnion_ReadinessHealthGate",
            73,
            1,
            1.45,
            95.9,
            "ReadinessHealthGate_KeynotePlenary_graceful_drain_Evt075"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_mysql_ping_select1_076",
            "mysql_ping_select1_paneldebate",
            "INDEX_COVERED_READINESSHEALTHGATE",
            "DesignCollective_ReadinessHealthGate",
            92,
            2,
            1.6,
            92.4,
            "ReadinessHealthGate_PanelDebate_mysql_ping_select1_Evt076"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_redis_ws_broker_077",
            "redis_ws_broker_campushackathon",
            "WS_FANOUT_SHARD_READINESSHEALTHGATE",
            "CloudNativeChapter_ReadinessHealthGate",
            121,
            3,
            1.75,
            89.0,
            "ReadinessHealthGate_CampusHackathon_redis_ws_broker_Evt077"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_disk_headroom_15_078",
            "disk_headroom_15_workshoplab",
            "BATCH_ASYNC_JOB_READINESSHEALTHGATE",
            "EngineeringGuild_ReadinessHealthGate",
            180,
            4,
            1.9,
            92.4,
            "ReadinessHealthGate_WorkshopLab_disk_headroom_15_Evt078"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_warmup_cache_ok_079",
            "warmup_cache_ok_careerexpo",
            "SANDBOX_WEBHOOK_READINESSHEALTHGATE",
            "CyberDefenseLab_ReadinessHealthGate",
            244,
            5,
            2.05,
            88.4,
            "ReadinessHealthGate_CareerExpo_warmup_cache_ok_Evt079"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_graceful_drain_080",
            "graceful_drain_alumnisummit",
            "PDF_RENDER_POOL_READINESSHEALTHGATE",
            "DebateUnion_ReadinessHealthGate",
            308,
            1,
            1.0,
            83.4,
            "ReadinessHealthGate_AlumniSummit_graceful_drain_Evt080"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_mysql_ping_select1_081",
            "mysql_ping_select1_founderpitch",
            "TX_PESSIMISTIC_READINESSHEALTHGATE",
            "DesignCollective_ReadinessHealthGate",
            97,
            2,
            1.15,
            95.9,
            "ReadinessHealthGate_FounderPitch_mysql_ping_select1_Evt081"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_redis_ws_broker_082",
            "redis_ws_broker_volunteerdrive",
            "INDEX_COVERED_READINESSHEALTHGATE",
            "CloudNativeChapter_ReadinessHealthGate",
            116,
            3,
            1.3,
            92.4,
            "ReadinessHealthGate_VolunteerDrive_redis_ws_broker_Evt082"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_disk_headroom_15_083",
            "disk_headroom_15_cluborientation",
            "WS_FANOUT_SHARD_READINESSHEALTHGATE",
            "EngineeringGuild_ReadinessHealthGate",
            145,
            4,
            1.45,
            89.0,
            "ReadinessHealthGate_ClubOrientation_disk_headroom_15_Evt083"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_warmup_cache_ok_084",
            "warmup_cache_ok_certificationexam",
            "BATCH_ASYNC_JOB_READINESSHEALTHGATE",
            "CyberDefenseLab_ReadinessHealthGate",
            120,
            5,
            1.6,
            92.4,
            "ReadinessHealthGate_CertificationExam_warmup_cache_ok_Evt084"
        ));
        return entries;
    }

    private static List<ReadinessHealthGatePolicyRule> loadStageEpsilonPolicies() {
        List<ReadinessHealthGatePolicyRule> entries = new ArrayList<>(22);
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_graceful_drain_085",
            "graceful_drain_volunteerdrive",
            "PDF_RENDER_POOL_READINESSHEALTHGATE",
            "DataScienceClub_ReadinessHealthGate",
            244,
            1,
            1.75,
            84.6,
            "ReadinessHealthGate_VolunteerDrive_graceful_drain_Evt085"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_mysql_ping_select1_086",
            "mysql_ping_select1_cluborientation",
            "TX_PESSIMISTIC_READINESSHEALTHGATE",
            "AthleticsCouncil_ReadinessHealthGate",
            33,
            2,
            1.9,
            97.0,
            "ReadinessHealthGate_ClubOrientation_mysql_ping_select1_Evt086"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_redis_ws_broker_087",
            "redis_ws_broker_certificationexam",
            "INDEX_COVERED_READINESSHEALTHGATE",
            "FinTechForum_ReadinessHealthGate",
            52,
            3,
            2.05,
            93.6,
            "ReadinessHealthGate_CertificationExam_redis_ws_broker_Evt087"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_disk_headroom_15_088",
            "disk_headroom_15_techsymposium",
            "WS_FANOUT_SHARD_READINESSHEALTHGATE",
            "EntrepreneurCell_ReadinessHealthGate",
            81,
            4,
            1.0,
            90.2,
            "ReadinessHealthGate_TechSymposium_disk_headroom_15_Evt088"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_warmup_cache_ok_089",
            "warmup_cache_ok_culturalfest",
            "BATCH_ASYNC_JOB_READINESSHEALTHGATE",
            "RoboticsSociety_ReadinessHealthGate",
            140,
            5,
            1.15,
            86.4,
            "ReadinessHealthGate_CulturalFest_warmup_cache_ok_Evt089"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_graceful_drain_090",
            "graceful_drain_sportsleague",
            "SANDBOX_WEBHOOK_READINESSHEALTHGATE",
            "DataScienceClub_ReadinessHealthGate",
            204,
            1,
            1.3,
            89.6,
            "ReadinessHealthGate_SportsLeague_graceful_drain_Evt090"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_mysql_ping_select1_091",
            "mysql_ping_select1_researchcolloquium",
            "PDF_RENDER_POOL_READINESSHEALTHGATE",
            "AthleticsCouncil_ReadinessHealthGate",
            268,
            2,
            1.45,
            84.6,
            "ReadinessHealthGate_ResearchColloquium_mysql_ping_select1_Evt091"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_redis_ws_broker_092",
            "redis_ws_broker_opensourceday",
            "TX_PESSIMISTIC_READINESSHEALTHGATE",
            "FinTechForum_ReadinessHealthGate",
            57,
            3,
            1.6,
            97.0,
            "ReadinessHealthGate_OpenSourceDay_redis_ws_broker_Evt092"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_disk_headroom_15_093",
            "disk_headroom_15_keynoteplenary",
            "INDEX_COVERED_READINESSHEALTHGATE",
            "EntrepreneurCell_ReadinessHealthGate",
            76,
            4,
            1.75,
            93.6,
            "ReadinessHealthGate_KeynotePlenary_disk_headroom_15_Evt093"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_warmup_cache_ok_094",
            "warmup_cache_ok_paneldebate",
            "WS_FANOUT_SHARD_READINESSHEALTHGATE",
            "RoboticsSociety_ReadinessHealthGate",
            105,
            5,
            1.9,
            90.2,
            "ReadinessHealthGate_PanelDebate_warmup_cache_ok_Evt094"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_graceful_drain_095",
            "graceful_drain_campushackathon",
            "BATCH_ASYNC_JOB_READINESSHEALTHGATE",
            "DataScienceClub_ReadinessHealthGate",
            164,
            1,
            2.05,
            86.4,
            "ReadinessHealthGate_CampusHackathon_graceful_drain_Evt095"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_mysql_ping_select1_096",
            "mysql_ping_select1_workshoplab",
            "SANDBOX_WEBHOOK_READINESSHEALTHGATE",
            "AthleticsCouncil_ReadinessHealthGate",
            228,
            2,
            1.0,
            89.6,
            "ReadinessHealthGate_WorkshopLab_mysql_ping_select1_Evt096"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_redis_ws_broker_097",
            "redis_ws_broker_careerexpo",
            "PDF_RENDER_POOL_READINESSHEALTHGATE",
            "FinTechForum_ReadinessHealthGate",
            292,
            3,
            1.15,
            84.6,
            "ReadinessHealthGate_CareerExpo_redis_ws_broker_Evt097"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_disk_headroom_15_098",
            "disk_headroom_15_alumnisummit",
            "TX_PESSIMISTIC_READINESSHEALTHGATE",
            "EntrepreneurCell_ReadinessHealthGate",
            81,
            4,
            1.3,
            97.0,
            "ReadinessHealthGate_AlumniSummit_disk_headroom_15_Evt098"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_warmup_cache_ok_099",
            "warmup_cache_ok_founderpitch",
            "INDEX_COVERED_READINESSHEALTHGATE",
            "RoboticsSociety_ReadinessHealthGate",
            100,
            5,
            1.45,
            93.6,
            "ReadinessHealthGate_FounderPitch_warmup_cache_ok_Evt099"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_graceful_drain_100",
            "graceful_drain_volunteerdrive",
            "WS_FANOUT_SHARD_READINESSHEALTHGATE",
            "DataScienceClub_ReadinessHealthGate",
            129,
            1,
            1.6,
            90.2,
            "ReadinessHealthGate_VolunteerDrive_graceful_drain_Evt100"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_mysql_ping_select1_101",
            "mysql_ping_select1_cluborientation",
            "BATCH_ASYNC_JOB_READINESSHEALTHGATE",
            "AthleticsCouncil_ReadinessHealthGate",
            188,
            2,
            1.75,
            86.4,
            "ReadinessHealthGate_ClubOrientation_mysql_ping_select1_Evt101"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_redis_ws_broker_102",
            "redis_ws_broker_certificationexam",
            "SANDBOX_WEBHOOK_READINESSHEALTHGATE",
            "FinTechForum_ReadinessHealthGate",
            252,
            3,
            1.9,
            89.6,
            "ReadinessHealthGate_CertificationExam_redis_ws_broker_Evt102"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_disk_headroom_15_103",
            "disk_headroom_15_techsymposium",
            "PDF_RENDER_POOL_READINESSHEALTHGATE",
            "EntrepreneurCell_ReadinessHealthGate",
            316,
            4,
            2.05,
            84.6,
            "ReadinessHealthGate_TechSymposium_disk_headroom_15_Evt103"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_warmup_cache_ok_104",
            "warmup_cache_ok_culturalfest",
            "TX_PESSIMISTIC_READINESSHEALTHGATE",
            "RoboticsSociety_ReadinessHealthGate",
            105,
            5,
            1.0,
            97.0,
            "ReadinessHealthGate_CulturalFest_warmup_cache_ok_Evt104"
        ));
        entries.add(new ReadinessHealthGatePolicyRule(
            "es_readiness_health_gate_graceful_drain_105",
            "graceful_drain_sportsleague",
            "INDEX_COVERED_READINESSHEALTHGATE",
            "DataScienceClub_ReadinessHealthGate",
            40,
            1,
            1.15,
            93.6,
            "ReadinessHealthGate_SportsLeague_graceful_drain_Evt105"
        ));
        return entries;
    }

    public double computeReadinessHealthGateMysqlPingSelect1SlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ReadinessHealthGate.mysql_ping_select1");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeReadinessHealthGateRedisWsBrokerSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ReadinessHealthGate.redis_ws_broker");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeReadinessHealthGateDiskHeadroom15SlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ReadinessHealthGate.disk_headroom_15");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeReadinessHealthGateWarmupCacheOkSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ReadinessHealthGate.warmup_cache_ok");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeReadinessHealthGateGracefulDrainSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ReadinessHealthGate.graceful_drain");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
