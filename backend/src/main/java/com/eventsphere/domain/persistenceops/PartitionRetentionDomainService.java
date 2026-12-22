package com.eventsphere.domain.persistenceops;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class PartitionRetentionDomainService {

    public record PartitionRetentionPolicyRule(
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

    public record PartitionRetentionAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<PartitionRetentionPolicyRule> violations
    ) {}

    private final Map<String, PartitionRetentionPolicyRule> policyCatalog = new LinkedHashMap<>();

    public PartitionRetentionDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<PartitionRetentionPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public PartitionRetentionAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<PartitionRetentionPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new PartitionRetentionAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<PartitionRetentionPolicyRule> loadStageAlphaPolicies() {
        List<PartitionRetentionPolicyRule> entries = new ArrayList<>(22);
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_monthly_range_drop_001",
            "monthly_range_drop_techsymposium",
            "INDEX_COVERED_PARTITIONRETENTION",
            "RoboticsSociety_PartitionRetention",
            44,
            2,
            1.15,
            96.0,
            "PartitionRetention_TechSymposium_monthly_range_drop_Evt001"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_audit_cold_archive_002",
            "audit_cold_archive_culturalfest",
            "WS_FANOUT_SHARD_PARTITIONRETENTION",
            "DataScienceClub_PartitionRetention",
            73,
            3,
            1.3,
            92.6,
            "PartitionRetention_CulturalFest_audit_cold_archive_Evt002"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_qr_log_compress_003",
            "qr_log_compress_sportsleague",
            "BATCH_ASYNC_JOB_PARTITIONRETENTION",
            "AthleticsCouncil_PartitionRetention",
            132,
            4,
            1.45,
            88.8,
            "PartitionRetention_SportsLeague_qr_log_compress_Evt003"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_orphan_blob_gc_004",
            "orphan_blob_gc_researchcolloquium",
            "SANDBOX_WEBHOOK_PARTITIONRETENTION",
            "FinTechForum_PartitionRetention",
            196,
            5,
            1.6,
            84.8,
            "PartitionRetention_ResearchColloquium_orphan_blob_gc_Evt004"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_vacuum_stats_opt_005",
            "vacuum_stats_opt_opensourceday",
            "PDF_RENDER_POOL_PARTITIONRETENTION",
            "EntrepreneurCell_PartitionRetention",
            260,
            1,
            1.75,
            79.8,
            "PartitionRetention_OpenSourceDay_vacuum_stats_opt_Evt005"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_monthly_range_drop_006",
            "monthly_range_drop_keynoteplenary",
            "TX_PESSIMISTIC_PARTITIONRETENTION",
            "RoboticsSociety_PartitionRetention",
            49,
            2,
            1.9,
            97.0,
            "PartitionRetention_KeynotePlenary_monthly_range_drop_Evt006"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_audit_cold_archive_007",
            "audit_cold_archive_paneldebate",
            "INDEX_COVERED_PARTITIONRETENTION",
            "DataScienceClub_PartitionRetention",
            68,
            3,
            2.05,
            96.0,
            "PartitionRetention_PanelDebate_audit_cold_archive_Evt007"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_qr_log_compress_008",
            "qr_log_compress_campushackathon",
            "WS_FANOUT_SHARD_PARTITIONRETENTION",
            "AthleticsCouncil_PartitionRetention",
            97,
            4,
            1.0,
            92.6,
            "PartitionRetention_CampusHackathon_qr_log_compress_Evt008"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_orphan_blob_gc_009",
            "orphan_blob_gc_workshoplab",
            "BATCH_ASYNC_JOB_PARTITIONRETENTION",
            "FinTechForum_PartitionRetention",
            156,
            5,
            1.15,
            88.8,
            "PartitionRetention_WorkshopLab_orphan_blob_gc_Evt009"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_vacuum_stats_opt_010",
            "vacuum_stats_opt_careerexpo",
            "SANDBOX_WEBHOOK_PARTITIONRETENTION",
            "EntrepreneurCell_PartitionRetention",
            220,
            1,
            1.3,
            84.8,
            "PartitionRetention_CareerExpo_vacuum_stats_opt_Evt010"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_monthly_range_drop_011",
            "monthly_range_drop_alumnisummit",
            "PDF_RENDER_POOL_PARTITIONRETENTION",
            "RoboticsSociety_PartitionRetention",
            284,
            2,
            1.45,
            79.8,
            "PartitionRetention_AlumniSummit_monthly_range_drop_Evt011"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_audit_cold_archive_012",
            "audit_cold_archive_founderpitch",
            "TX_PESSIMISTIC_PARTITIONRETENTION",
            "DataScienceClub_PartitionRetention",
            73,
            3,
            1.6,
            97.0,
            "PartitionRetention_FounderPitch_audit_cold_archive_Evt012"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_qr_log_compress_013",
            "qr_log_compress_volunteerdrive",
            "INDEX_COVERED_PARTITIONRETENTION",
            "AthleticsCouncil_PartitionRetention",
            92,
            4,
            1.75,
            96.0,
            "PartitionRetention_VolunteerDrive_qr_log_compress_Evt013"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_orphan_blob_gc_014",
            "orphan_blob_gc_cluborientation",
            "WS_FANOUT_SHARD_PARTITIONRETENTION",
            "FinTechForum_PartitionRetention",
            121,
            5,
            1.9,
            92.6,
            "PartitionRetention_ClubOrientation_orphan_blob_gc_Evt014"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_vacuum_stats_opt_015",
            "vacuum_stats_opt_certificationexam",
            "BATCH_ASYNC_JOB_PARTITIONRETENTION",
            "EntrepreneurCell_PartitionRetention",
            180,
            1,
            2.05,
            88.8,
            "PartitionRetention_CertificationExam_vacuum_stats_opt_Evt015"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_monthly_range_drop_016",
            "monthly_range_drop_techsymposium",
            "SANDBOX_WEBHOOK_PARTITIONRETENTION",
            "RoboticsSociety_PartitionRetention",
            244,
            2,
            1.0,
            84.8,
            "PartitionRetention_TechSymposium_monthly_range_drop_Evt016"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_audit_cold_archive_017",
            "audit_cold_archive_culturalfest",
            "PDF_RENDER_POOL_PARTITIONRETENTION",
            "DataScienceClub_PartitionRetention",
            308,
            3,
            1.15,
            79.8,
            "PartitionRetention_CulturalFest_audit_cold_archive_Evt017"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_qr_log_compress_018",
            "qr_log_compress_sportsleague",
            "TX_PESSIMISTIC_PARTITIONRETENTION",
            "AthleticsCouncil_PartitionRetention",
            97,
            4,
            1.3,
            97.0,
            "PartitionRetention_SportsLeague_qr_log_compress_Evt018"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_orphan_blob_gc_019",
            "orphan_blob_gc_researchcolloquium",
            "INDEX_COVERED_PARTITIONRETENTION",
            "FinTechForum_PartitionRetention",
            116,
            5,
            1.45,
            96.0,
            "PartitionRetention_ResearchColloquium_orphan_blob_gc_Evt019"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_vacuum_stats_opt_020",
            "vacuum_stats_opt_opensourceday",
            "WS_FANOUT_SHARD_PARTITIONRETENTION",
            "EntrepreneurCell_PartitionRetention",
            145,
            1,
            1.6,
            92.6,
            "PartitionRetention_OpenSourceDay_vacuum_stats_opt_Evt020"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_monthly_range_drop_021",
            "monthly_range_drop_keynoteplenary",
            "BATCH_ASYNC_JOB_PARTITIONRETENTION",
            "RoboticsSociety_PartitionRetention",
            120,
            2,
            1.75,
            88.8,
            "PartitionRetention_KeynotePlenary_monthly_range_drop_Evt021"
        ));
        return entries;
    }

    private static List<PartitionRetentionPolicyRule> loadStageBetaPolicies() {
        List<PartitionRetentionPolicyRule> entries = new ArrayList<>(22);
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_audit_cold_archive_022",
            "audit_cold_archive_researchcolloquium",
            "PDF_RENDER_POOL_PARTITIONRETENTION",
            "DesignCollective_PartitionRetention",
            244,
            3,
            1.9,
            81.0,
            "PartitionRetention_ResearchColloquium_audit_cold_archive_Evt022"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_qr_log_compress_023",
            "qr_log_compress_opensourceday",
            "TX_PESSIMISTIC_PARTITIONRETENTION",
            "CloudNativeChapter_PartitionRetention",
            33,
            4,
            2.05,
            93.5,
            "PartitionRetention_OpenSourceDay_qr_log_compress_Evt023"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_orphan_blob_gc_024",
            "orphan_blob_gc_keynoteplenary",
            "INDEX_COVERED_PARTITIONRETENTION",
            "EngineeringGuild_PartitionRetention",
            52,
            5,
            1.0,
            97.0,
            "PartitionRetention_KeynotePlenary_orphan_blob_gc_Evt024"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_vacuum_stats_opt_025",
            "vacuum_stats_opt_paneldebate",
            "WS_FANOUT_SHARD_PARTITIONRETENTION",
            "CyberDefenseLab_PartitionRetention",
            81,
            1,
            1.15,
            93.8,
            "PartitionRetention_PanelDebate_vacuum_stats_opt_Evt025"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_monthly_range_drop_026",
            "monthly_range_drop_campushackathon",
            "BATCH_ASYNC_JOB_PARTITIONRETENTION",
            "DebateUnion_PartitionRetention",
            140,
            2,
            1.3,
            90.0,
            "PartitionRetention_CampusHackathon_monthly_range_drop_Evt026"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_audit_cold_archive_027",
            "audit_cold_archive_workshoplab",
            "SANDBOX_WEBHOOK_PARTITIONRETENTION",
            "DesignCollective_PartitionRetention",
            204,
            3,
            1.45,
            86.0,
            "PartitionRetention_WorkshopLab_audit_cold_archive_Evt027"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_qr_log_compress_028",
            "qr_log_compress_careerexpo",
            "PDF_RENDER_POOL_PARTITIONRETENTION",
            "CloudNativeChapter_PartitionRetention",
            268,
            4,
            1.6,
            81.0,
            "PartitionRetention_CareerExpo_qr_log_compress_Evt028"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_orphan_blob_gc_029",
            "orphan_blob_gc_alumnisummit",
            "TX_PESSIMISTIC_PARTITIONRETENTION",
            "EngineeringGuild_PartitionRetention",
            57,
            5,
            1.75,
            93.5,
            "PartitionRetention_AlumniSummit_orphan_blob_gc_Evt029"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_vacuum_stats_opt_030",
            "vacuum_stats_opt_founderpitch",
            "INDEX_COVERED_PARTITIONRETENTION",
            "CyberDefenseLab_PartitionRetention",
            76,
            1,
            1.9,
            97.0,
            "PartitionRetention_FounderPitch_vacuum_stats_opt_Evt030"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_monthly_range_drop_031",
            "monthly_range_drop_volunteerdrive",
            "WS_FANOUT_SHARD_PARTITIONRETENTION",
            "DebateUnion_PartitionRetention",
            105,
            2,
            2.05,
            93.8,
            "PartitionRetention_VolunteerDrive_monthly_range_drop_Evt031"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_audit_cold_archive_032",
            "audit_cold_archive_cluborientation",
            "BATCH_ASYNC_JOB_PARTITIONRETENTION",
            "DesignCollective_PartitionRetention",
            164,
            3,
            1.0,
            90.0,
            "PartitionRetention_ClubOrientation_audit_cold_archive_Evt032"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_qr_log_compress_033",
            "qr_log_compress_certificationexam",
            "SANDBOX_WEBHOOK_PARTITIONRETENTION",
            "CloudNativeChapter_PartitionRetention",
            228,
            4,
            1.15,
            86.0,
            "PartitionRetention_CertificationExam_qr_log_compress_Evt033"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_orphan_blob_gc_034",
            "orphan_blob_gc_techsymposium",
            "PDF_RENDER_POOL_PARTITIONRETENTION",
            "EngineeringGuild_PartitionRetention",
            292,
            5,
            1.3,
            81.0,
            "PartitionRetention_TechSymposium_orphan_blob_gc_Evt034"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_vacuum_stats_opt_035",
            "vacuum_stats_opt_culturalfest",
            "TX_PESSIMISTIC_PARTITIONRETENTION",
            "CyberDefenseLab_PartitionRetention",
            81,
            1,
            1.45,
            93.5,
            "PartitionRetention_CulturalFest_vacuum_stats_opt_Evt035"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_monthly_range_drop_036",
            "monthly_range_drop_sportsleague",
            "INDEX_COVERED_PARTITIONRETENTION",
            "DebateUnion_PartitionRetention",
            100,
            2,
            1.6,
            97.0,
            "PartitionRetention_SportsLeague_monthly_range_drop_Evt036"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_audit_cold_archive_037",
            "audit_cold_archive_researchcolloquium",
            "WS_FANOUT_SHARD_PARTITIONRETENTION",
            "DesignCollective_PartitionRetention",
            129,
            3,
            1.75,
            93.8,
            "PartitionRetention_ResearchColloquium_audit_cold_archive_Evt037"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_qr_log_compress_038",
            "qr_log_compress_opensourceday",
            "BATCH_ASYNC_JOB_PARTITIONRETENTION",
            "CloudNativeChapter_PartitionRetention",
            188,
            4,
            1.9,
            90.0,
            "PartitionRetention_OpenSourceDay_qr_log_compress_Evt038"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_orphan_blob_gc_039",
            "orphan_blob_gc_keynoteplenary",
            "SANDBOX_WEBHOOK_PARTITIONRETENTION",
            "EngineeringGuild_PartitionRetention",
            252,
            5,
            2.05,
            86.0,
            "PartitionRetention_KeynotePlenary_orphan_blob_gc_Evt039"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_vacuum_stats_opt_040",
            "vacuum_stats_opt_paneldebate",
            "PDF_RENDER_POOL_PARTITIONRETENTION",
            "CyberDefenseLab_PartitionRetention",
            316,
            1,
            1.0,
            81.0,
            "PartitionRetention_PanelDebate_vacuum_stats_opt_Evt040"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_monthly_range_drop_041",
            "monthly_range_drop_campushackathon",
            "TX_PESSIMISTIC_PARTITIONRETENTION",
            "DebateUnion_PartitionRetention",
            105,
            2,
            1.15,
            93.5,
            "PartitionRetention_CampusHackathon_monthly_range_drop_Evt041"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_audit_cold_archive_042",
            "audit_cold_archive_workshoplab",
            "INDEX_COVERED_PARTITIONRETENTION",
            "DesignCollective_PartitionRetention",
            40,
            3,
            1.3,
            97.0,
            "PartitionRetention_WorkshopLab_audit_cold_archive_Evt042"
        ));
        return entries;
    }

    private static List<PartitionRetentionPolicyRule> loadStageGammaPolicies() {
        List<PartitionRetentionPolicyRule> entries = new ArrayList<>(22);
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_qr_log_compress_043",
            "qr_log_compress_paneldebate",
            "BATCH_ASYNC_JOB_PARTITIONRETENTION",
            "FinTechForum_PartitionRetention",
            124,
            4,
            1.45,
            91.2,
            "PartitionRetention_PanelDebate_qr_log_compress_Evt043"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_orphan_blob_gc_044",
            "orphan_blob_gc_campushackathon",
            "SANDBOX_WEBHOOK_PARTITIONRETENTION",
            "EntrepreneurCell_PartitionRetention",
            188,
            5,
            1.6,
            87.2,
            "PartitionRetention_CampusHackathon_orphan_blob_gc_Evt044"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_vacuum_stats_opt_045",
            "vacuum_stats_opt_workshoplab",
            "PDF_RENDER_POOL_PARTITIONRETENTION",
            "RoboticsSociety_PartitionRetention",
            252,
            1,
            1.75,
            82.2,
            "PartitionRetention_WorkshopLab_vacuum_stats_opt_Evt045"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_monthly_range_drop_046",
            "monthly_range_drop_careerexpo",
            "TX_PESSIMISTIC_PARTITIONRETENTION",
            "DataScienceClub_PartitionRetention",
            41,
            2,
            1.9,
            94.7,
            "PartitionRetention_CareerExpo_monthly_range_drop_Evt046"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_audit_cold_archive_047",
            "audit_cold_archive_alumnisummit",
            "INDEX_COVERED_PARTITIONRETENTION",
            "AthleticsCouncil_PartitionRetention",
            60,
            3,
            2.05,
            91.2,
            "PartitionRetention_AlumniSummit_audit_cold_archive_Evt047"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_qr_log_compress_048",
            "qr_log_compress_founderpitch",
            "WS_FANOUT_SHARD_PARTITIONRETENTION",
            "FinTechForum_PartitionRetention",
            89,
            4,
            1.0,
            95.0,
            "PartitionRetention_FounderPitch_qr_log_compress_Evt048"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_orphan_blob_gc_049",
            "orphan_blob_gc_volunteerdrive",
            "BATCH_ASYNC_JOB_PARTITIONRETENTION",
            "EntrepreneurCell_PartitionRetention",
            148,
            5,
            1.15,
            91.2,
            "PartitionRetention_VolunteerDrive_orphan_blob_gc_Evt049"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_vacuum_stats_opt_050",
            "vacuum_stats_opt_cluborientation",
            "SANDBOX_WEBHOOK_PARTITIONRETENTION",
            "RoboticsSociety_PartitionRetention",
            212,
            1,
            1.3,
            87.2,
            "PartitionRetention_ClubOrientation_vacuum_stats_opt_Evt050"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_monthly_range_drop_051",
            "monthly_range_drop_certificationexam",
            "PDF_RENDER_POOL_PARTITIONRETENTION",
            "DataScienceClub_PartitionRetention",
            276,
            2,
            1.45,
            82.2,
            "PartitionRetention_CertificationExam_monthly_range_drop_Evt051"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_audit_cold_archive_052",
            "audit_cold_archive_techsymposium",
            "TX_PESSIMISTIC_PARTITIONRETENTION",
            "AthleticsCouncil_PartitionRetention",
            65,
            3,
            1.6,
            94.7,
            "PartitionRetention_TechSymposium_audit_cold_archive_Evt052"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_qr_log_compress_053",
            "qr_log_compress_culturalfest",
            "INDEX_COVERED_PARTITIONRETENTION",
            "FinTechForum_PartitionRetention",
            84,
            4,
            1.75,
            91.2,
            "PartitionRetention_CulturalFest_qr_log_compress_Evt053"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_orphan_blob_gc_054",
            "orphan_blob_gc_sportsleague",
            "WS_FANOUT_SHARD_PARTITIONRETENTION",
            "EntrepreneurCell_PartitionRetention",
            113,
            5,
            1.9,
            95.0,
            "PartitionRetention_SportsLeague_orphan_blob_gc_Evt054"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_vacuum_stats_opt_055",
            "vacuum_stats_opt_researchcolloquium",
            "BATCH_ASYNC_JOB_PARTITIONRETENTION",
            "RoboticsSociety_PartitionRetention",
            172,
            1,
            2.05,
            91.2,
            "PartitionRetention_ResearchColloquium_vacuum_stats_opt_Evt055"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_monthly_range_drop_056",
            "monthly_range_drop_opensourceday",
            "SANDBOX_WEBHOOK_PARTITIONRETENTION",
            "DataScienceClub_PartitionRetention",
            236,
            2,
            1.0,
            87.2,
            "PartitionRetention_OpenSourceDay_monthly_range_drop_Evt056"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_audit_cold_archive_057",
            "audit_cold_archive_keynoteplenary",
            "PDF_RENDER_POOL_PARTITIONRETENTION",
            "AthleticsCouncil_PartitionRetention",
            300,
            3,
            1.15,
            82.2,
            "PartitionRetention_KeynotePlenary_audit_cold_archive_Evt057"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_qr_log_compress_058",
            "qr_log_compress_paneldebate",
            "TX_PESSIMISTIC_PARTITIONRETENTION",
            "FinTechForum_PartitionRetention",
            89,
            4,
            1.3,
            94.7,
            "PartitionRetention_PanelDebate_qr_log_compress_Evt058"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_orphan_blob_gc_059",
            "orphan_blob_gc_campushackathon",
            "INDEX_COVERED_PARTITIONRETENTION",
            "EntrepreneurCell_PartitionRetention",
            108,
            5,
            1.45,
            91.2,
            "PartitionRetention_CampusHackathon_orphan_blob_gc_Evt059"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_vacuum_stats_opt_060",
            "vacuum_stats_opt_workshoplab",
            "WS_FANOUT_SHARD_PARTITIONRETENTION",
            "RoboticsSociety_PartitionRetention",
            137,
            1,
            1.6,
            95.0,
            "PartitionRetention_WorkshopLab_vacuum_stats_opt_Evt060"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_monthly_range_drop_061",
            "monthly_range_drop_careerexpo",
            "BATCH_ASYNC_JOB_PARTITIONRETENTION",
            "DataScienceClub_PartitionRetention",
            196,
            2,
            1.75,
            91.2,
            "PartitionRetention_CareerExpo_monthly_range_drop_Evt061"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_audit_cold_archive_062",
            "audit_cold_archive_alumnisummit",
            "SANDBOX_WEBHOOK_PARTITIONRETENTION",
            "AthleticsCouncil_PartitionRetention",
            260,
            3,
            1.9,
            87.2,
            "PartitionRetention_AlumniSummit_audit_cold_archive_Evt062"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_qr_log_compress_063",
            "qr_log_compress_founderpitch",
            "PDF_RENDER_POOL_PARTITIONRETENTION",
            "FinTechForum_PartitionRetention",
            240,
            4,
            2.05,
            82.2,
            "PartitionRetention_FounderPitch_qr_log_compress_Evt063"
        ));
        return entries;
    }

    private static List<PartitionRetentionPolicyRule> loadStageDeltaPolicies() {
        List<PartitionRetentionPolicyRule> entries = new ArrayList<>(22);
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_orphan_blob_gc_064",
            "orphan_blob_gc_careerexpo",
            "INDEX_COVERED_PARTITIONRETENTION",
            "CyberDefenseLab_PartitionRetention",
            44,
            5,
            1.0,
            92.4,
            "PartitionRetention_CareerExpo_orphan_blob_gc_Evt064"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_vacuum_stats_opt_065",
            "vacuum_stats_opt_alumnisummit",
            "WS_FANOUT_SHARD_PARTITIONRETENTION",
            "DebateUnion_PartitionRetention",
            73,
            1,
            1.15,
            89.0,
            "PartitionRetention_AlumniSummit_vacuum_stats_opt_Evt065"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_monthly_range_drop_066",
            "monthly_range_drop_founderpitch",
            "BATCH_ASYNC_JOB_PARTITIONRETENTION",
            "DesignCollective_PartitionRetention",
            132,
            2,
            1.3,
            92.4,
            "PartitionRetention_FounderPitch_monthly_range_drop_Evt066"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_audit_cold_archive_067",
            "audit_cold_archive_volunteerdrive",
            "SANDBOX_WEBHOOK_PARTITIONRETENTION",
            "CloudNativeChapter_PartitionRetention",
            196,
            3,
            1.45,
            88.4,
            "PartitionRetention_VolunteerDrive_audit_cold_archive_Evt067"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_qr_log_compress_068",
            "qr_log_compress_cluborientation",
            "PDF_RENDER_POOL_PARTITIONRETENTION",
            "EngineeringGuild_PartitionRetention",
            260,
            4,
            1.6,
            83.4,
            "PartitionRetention_ClubOrientation_qr_log_compress_Evt068"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_orphan_blob_gc_069",
            "orphan_blob_gc_certificationexam",
            "TX_PESSIMISTIC_PARTITIONRETENTION",
            "CyberDefenseLab_PartitionRetention",
            49,
            5,
            1.75,
            95.9,
            "PartitionRetention_CertificationExam_orphan_blob_gc_Evt069"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_vacuum_stats_opt_070",
            "vacuum_stats_opt_techsymposium",
            "INDEX_COVERED_PARTITIONRETENTION",
            "DebateUnion_PartitionRetention",
            68,
            1,
            1.9,
            92.4,
            "PartitionRetention_TechSymposium_vacuum_stats_opt_Evt070"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_monthly_range_drop_071",
            "monthly_range_drop_culturalfest",
            "WS_FANOUT_SHARD_PARTITIONRETENTION",
            "DesignCollective_PartitionRetention",
            97,
            2,
            2.05,
            89.0,
            "PartitionRetention_CulturalFest_monthly_range_drop_Evt071"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_audit_cold_archive_072",
            "audit_cold_archive_sportsleague",
            "BATCH_ASYNC_JOB_PARTITIONRETENTION",
            "CloudNativeChapter_PartitionRetention",
            156,
            3,
            1.0,
            92.4,
            "PartitionRetention_SportsLeague_audit_cold_archive_Evt072"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_qr_log_compress_073",
            "qr_log_compress_researchcolloquium",
            "SANDBOX_WEBHOOK_PARTITIONRETENTION",
            "EngineeringGuild_PartitionRetention",
            220,
            4,
            1.15,
            88.4,
            "PartitionRetention_ResearchColloquium_qr_log_compress_Evt073"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_orphan_blob_gc_074",
            "orphan_blob_gc_opensourceday",
            "PDF_RENDER_POOL_PARTITIONRETENTION",
            "CyberDefenseLab_PartitionRetention",
            284,
            5,
            1.3,
            83.4,
            "PartitionRetention_OpenSourceDay_orphan_blob_gc_Evt074"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_vacuum_stats_opt_075",
            "vacuum_stats_opt_keynoteplenary",
            "TX_PESSIMISTIC_PARTITIONRETENTION",
            "DebateUnion_PartitionRetention",
            73,
            1,
            1.45,
            95.9,
            "PartitionRetention_KeynotePlenary_vacuum_stats_opt_Evt075"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_monthly_range_drop_076",
            "monthly_range_drop_paneldebate",
            "INDEX_COVERED_PARTITIONRETENTION",
            "DesignCollective_PartitionRetention",
            92,
            2,
            1.6,
            92.4,
            "PartitionRetention_PanelDebate_monthly_range_drop_Evt076"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_audit_cold_archive_077",
            "audit_cold_archive_campushackathon",
            "WS_FANOUT_SHARD_PARTITIONRETENTION",
            "CloudNativeChapter_PartitionRetention",
            121,
            3,
            1.75,
            89.0,
            "PartitionRetention_CampusHackathon_audit_cold_archive_Evt077"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_qr_log_compress_078",
            "qr_log_compress_workshoplab",
            "BATCH_ASYNC_JOB_PARTITIONRETENTION",
            "EngineeringGuild_PartitionRetention",
            180,
            4,
            1.9,
            92.4,
            "PartitionRetention_WorkshopLab_qr_log_compress_Evt078"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_orphan_blob_gc_079",
            "orphan_blob_gc_careerexpo",
            "SANDBOX_WEBHOOK_PARTITIONRETENTION",
            "CyberDefenseLab_PartitionRetention",
            244,
            5,
            2.05,
            88.4,
            "PartitionRetention_CareerExpo_orphan_blob_gc_Evt079"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_vacuum_stats_opt_080",
            "vacuum_stats_opt_alumnisummit",
            "PDF_RENDER_POOL_PARTITIONRETENTION",
            "DebateUnion_PartitionRetention",
            308,
            1,
            1.0,
            83.4,
            "PartitionRetention_AlumniSummit_vacuum_stats_opt_Evt080"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_monthly_range_drop_081",
            "monthly_range_drop_founderpitch",
            "TX_PESSIMISTIC_PARTITIONRETENTION",
            "DesignCollective_PartitionRetention",
            97,
            2,
            1.15,
            95.9,
            "PartitionRetention_FounderPitch_monthly_range_drop_Evt081"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_audit_cold_archive_082",
            "audit_cold_archive_volunteerdrive",
            "INDEX_COVERED_PARTITIONRETENTION",
            "CloudNativeChapter_PartitionRetention",
            116,
            3,
            1.3,
            92.4,
            "PartitionRetention_VolunteerDrive_audit_cold_archive_Evt082"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_qr_log_compress_083",
            "qr_log_compress_cluborientation",
            "WS_FANOUT_SHARD_PARTITIONRETENTION",
            "EngineeringGuild_PartitionRetention",
            145,
            4,
            1.45,
            89.0,
            "PartitionRetention_ClubOrientation_qr_log_compress_Evt083"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_orphan_blob_gc_084",
            "orphan_blob_gc_certificationexam",
            "BATCH_ASYNC_JOB_PARTITIONRETENTION",
            "CyberDefenseLab_PartitionRetention",
            120,
            5,
            1.6,
            92.4,
            "PartitionRetention_CertificationExam_orphan_blob_gc_Evt084"
        ));
        return entries;
    }

    private static List<PartitionRetentionPolicyRule> loadStageEpsilonPolicies() {
        List<PartitionRetentionPolicyRule> entries = new ArrayList<>(22);
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_vacuum_stats_opt_085",
            "vacuum_stats_opt_volunteerdrive",
            "PDF_RENDER_POOL_PARTITIONRETENTION",
            "DataScienceClub_PartitionRetention",
            244,
            1,
            1.75,
            84.6,
            "PartitionRetention_VolunteerDrive_vacuum_stats_opt_Evt085"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_monthly_range_drop_086",
            "monthly_range_drop_cluborientation",
            "TX_PESSIMISTIC_PARTITIONRETENTION",
            "AthleticsCouncil_PartitionRetention",
            33,
            2,
            1.9,
            97.0,
            "PartitionRetention_ClubOrientation_monthly_range_drop_Evt086"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_audit_cold_archive_087",
            "audit_cold_archive_certificationexam",
            "INDEX_COVERED_PARTITIONRETENTION",
            "FinTechForum_PartitionRetention",
            52,
            3,
            2.05,
            93.6,
            "PartitionRetention_CertificationExam_audit_cold_archive_Evt087"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_qr_log_compress_088",
            "qr_log_compress_techsymposium",
            "WS_FANOUT_SHARD_PARTITIONRETENTION",
            "EntrepreneurCell_PartitionRetention",
            81,
            4,
            1.0,
            90.2,
            "PartitionRetention_TechSymposium_qr_log_compress_Evt088"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_orphan_blob_gc_089",
            "orphan_blob_gc_culturalfest",
            "BATCH_ASYNC_JOB_PARTITIONRETENTION",
            "RoboticsSociety_PartitionRetention",
            140,
            5,
            1.15,
            86.4,
            "PartitionRetention_CulturalFest_orphan_blob_gc_Evt089"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_vacuum_stats_opt_090",
            "vacuum_stats_opt_sportsleague",
            "SANDBOX_WEBHOOK_PARTITIONRETENTION",
            "DataScienceClub_PartitionRetention",
            204,
            1,
            1.3,
            89.6,
            "PartitionRetention_SportsLeague_vacuum_stats_opt_Evt090"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_monthly_range_drop_091",
            "monthly_range_drop_researchcolloquium",
            "PDF_RENDER_POOL_PARTITIONRETENTION",
            "AthleticsCouncil_PartitionRetention",
            268,
            2,
            1.45,
            84.6,
            "PartitionRetention_ResearchColloquium_monthly_range_drop_Evt091"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_audit_cold_archive_092",
            "audit_cold_archive_opensourceday",
            "TX_PESSIMISTIC_PARTITIONRETENTION",
            "FinTechForum_PartitionRetention",
            57,
            3,
            1.6,
            97.0,
            "PartitionRetention_OpenSourceDay_audit_cold_archive_Evt092"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_qr_log_compress_093",
            "qr_log_compress_keynoteplenary",
            "INDEX_COVERED_PARTITIONRETENTION",
            "EntrepreneurCell_PartitionRetention",
            76,
            4,
            1.75,
            93.6,
            "PartitionRetention_KeynotePlenary_qr_log_compress_Evt093"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_orphan_blob_gc_094",
            "orphan_blob_gc_paneldebate",
            "WS_FANOUT_SHARD_PARTITIONRETENTION",
            "RoboticsSociety_PartitionRetention",
            105,
            5,
            1.9,
            90.2,
            "PartitionRetention_PanelDebate_orphan_blob_gc_Evt094"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_vacuum_stats_opt_095",
            "vacuum_stats_opt_campushackathon",
            "BATCH_ASYNC_JOB_PARTITIONRETENTION",
            "DataScienceClub_PartitionRetention",
            164,
            1,
            2.05,
            86.4,
            "PartitionRetention_CampusHackathon_vacuum_stats_opt_Evt095"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_monthly_range_drop_096",
            "monthly_range_drop_workshoplab",
            "SANDBOX_WEBHOOK_PARTITIONRETENTION",
            "AthleticsCouncil_PartitionRetention",
            228,
            2,
            1.0,
            89.6,
            "PartitionRetention_WorkshopLab_monthly_range_drop_Evt096"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_audit_cold_archive_097",
            "audit_cold_archive_careerexpo",
            "PDF_RENDER_POOL_PARTITIONRETENTION",
            "FinTechForum_PartitionRetention",
            292,
            3,
            1.15,
            84.6,
            "PartitionRetention_CareerExpo_audit_cold_archive_Evt097"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_qr_log_compress_098",
            "qr_log_compress_alumnisummit",
            "TX_PESSIMISTIC_PARTITIONRETENTION",
            "EntrepreneurCell_PartitionRetention",
            81,
            4,
            1.3,
            97.0,
            "PartitionRetention_AlumniSummit_qr_log_compress_Evt098"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_orphan_blob_gc_099",
            "orphan_blob_gc_founderpitch",
            "INDEX_COVERED_PARTITIONRETENTION",
            "RoboticsSociety_PartitionRetention",
            100,
            5,
            1.45,
            93.6,
            "PartitionRetention_FounderPitch_orphan_blob_gc_Evt099"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_vacuum_stats_opt_100",
            "vacuum_stats_opt_volunteerdrive",
            "WS_FANOUT_SHARD_PARTITIONRETENTION",
            "DataScienceClub_PartitionRetention",
            129,
            1,
            1.6,
            90.2,
            "PartitionRetention_VolunteerDrive_vacuum_stats_opt_Evt100"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_monthly_range_drop_101",
            "monthly_range_drop_cluborientation",
            "BATCH_ASYNC_JOB_PARTITIONRETENTION",
            "AthleticsCouncil_PartitionRetention",
            188,
            2,
            1.75,
            86.4,
            "PartitionRetention_ClubOrientation_monthly_range_drop_Evt101"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_audit_cold_archive_102",
            "audit_cold_archive_certificationexam",
            "SANDBOX_WEBHOOK_PARTITIONRETENTION",
            "FinTechForum_PartitionRetention",
            252,
            3,
            1.9,
            89.6,
            "PartitionRetention_CertificationExam_audit_cold_archive_Evt102"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_qr_log_compress_103",
            "qr_log_compress_techsymposium",
            "PDF_RENDER_POOL_PARTITIONRETENTION",
            "EntrepreneurCell_PartitionRetention",
            316,
            4,
            2.05,
            84.6,
            "PartitionRetention_TechSymposium_qr_log_compress_Evt103"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_orphan_blob_gc_104",
            "orphan_blob_gc_culturalfest",
            "TX_PESSIMISTIC_PARTITIONRETENTION",
            "RoboticsSociety_PartitionRetention",
            105,
            5,
            1.0,
            97.0,
            "PartitionRetention_CulturalFest_orphan_blob_gc_Evt104"
        ));
        entries.add(new PartitionRetentionPolicyRule(
            "es_partition_retention_vacuum_stats_opt_105",
            "vacuum_stats_opt_sportsleague",
            "INDEX_COVERED_PARTITIONRETENTION",
            "DataScienceClub_PartitionRetention",
            40,
            1,
            1.15,
            93.6,
            "PartitionRetention_SportsLeague_vacuum_stats_opt_Evt105"
        ));
        return entries;
    }

    public double computePartitionRetentionMonthlyRangeDropSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for PartitionRetention.monthly_range_drop");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computePartitionRetentionAuditColdArchiveSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for PartitionRetention.audit_cold_archive");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computePartitionRetentionQrLogCompressSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for PartitionRetention.qr_log_compress");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computePartitionRetentionOrphanBlobGcSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for PartitionRetention.orphan_blob_gc");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computePartitionRetentionVacuumStatsOptSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for PartitionRetention.vacuum_stats_opt");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
