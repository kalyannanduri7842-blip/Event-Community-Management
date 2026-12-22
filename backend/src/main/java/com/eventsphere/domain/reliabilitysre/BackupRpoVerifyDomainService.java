package com.eventsphere.domain.reliabilitysre;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class BackupRpoVerifyDomainService {

    public record BackupRpoVerifyPolicyRule(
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

    public record BackupRpoVerifyAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<BackupRpoVerifyPolicyRule> violations
    ) {}

    private final Map<String, BackupRpoVerifyPolicyRule> policyCatalog = new LinkedHashMap<>();

    public BackupRpoVerifyDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<BackupRpoVerifyPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public BackupRpoVerifyAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<BackupRpoVerifyPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new BackupRpoVerifyAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<BackupRpoVerifyPolicyRule> loadStageAlphaPolicies() {
        List<BackupRpoVerifyPolicyRule> entries = new ArrayList<>(22);
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_binlog_pitr_check_001",
            "binlog_pitr_check_techsymposium",
            "INDEX_COVERED_BACKUPRPOVERIFY",
            "RoboticsSociety_BackupRpoVerify",
            44,
            2,
            1.15,
            96.0,
            "BackupRpoVerify_TechSymposium_binlog_pitr_check_Evt001"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_restore_drill_age_002",
            "restore_drill_age_culturalfest",
            "WS_FANOUT_SHARD_BACKUPRPOVERIFY",
            "DataScienceClub_BackupRpoVerify",
            73,
            3,
            1.3,
            92.6,
            "BackupRpoVerify_CulturalFest_restore_drill_age_Evt002"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_aes_encrypt_snap_003",
            "aes_encrypt_snap_sportsleague",
            "BATCH_ASYNC_JOB_BACKUPRPOVERIFY",
            "AthleticsCouncil_BackupRpoVerify",
            132,
            4,
            1.45,
            88.8,
            "BackupRpoVerify_SportsLeague_aes_encrypt_snap_Evt003"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_cross_region_copy_004",
            "cross_region_copy_researchcolloquium",
            "SANDBOX_WEBHOOK_BACKUPRPOVERIFY",
            "FinTechForum_BackupRpoVerify",
            196,
            5,
            1.6,
            84.8,
            "BackupRpoVerify_ResearchColloquium_cross_region_copy_Evt004"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_rto_sla_15m_005",
            "rto_sla_15m_opensourceday",
            "PDF_RENDER_POOL_BACKUPRPOVERIFY",
            "EntrepreneurCell_BackupRpoVerify",
            260,
            1,
            1.75,
            79.8,
            "BackupRpoVerify_OpenSourceDay_rto_sla_15m_Evt005"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_binlog_pitr_check_006",
            "binlog_pitr_check_keynoteplenary",
            "TX_PESSIMISTIC_BACKUPRPOVERIFY",
            "RoboticsSociety_BackupRpoVerify",
            49,
            2,
            1.9,
            97.0,
            "BackupRpoVerify_KeynotePlenary_binlog_pitr_check_Evt006"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_restore_drill_age_007",
            "restore_drill_age_paneldebate",
            "INDEX_COVERED_BACKUPRPOVERIFY",
            "DataScienceClub_BackupRpoVerify",
            68,
            3,
            2.05,
            96.0,
            "BackupRpoVerify_PanelDebate_restore_drill_age_Evt007"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_aes_encrypt_snap_008",
            "aes_encrypt_snap_campushackathon",
            "WS_FANOUT_SHARD_BACKUPRPOVERIFY",
            "AthleticsCouncil_BackupRpoVerify",
            97,
            4,
            1.0,
            92.6,
            "BackupRpoVerify_CampusHackathon_aes_encrypt_snap_Evt008"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_cross_region_copy_009",
            "cross_region_copy_workshoplab",
            "BATCH_ASYNC_JOB_BACKUPRPOVERIFY",
            "FinTechForum_BackupRpoVerify",
            156,
            5,
            1.15,
            88.8,
            "BackupRpoVerify_WorkshopLab_cross_region_copy_Evt009"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_rto_sla_15m_010",
            "rto_sla_15m_careerexpo",
            "SANDBOX_WEBHOOK_BACKUPRPOVERIFY",
            "EntrepreneurCell_BackupRpoVerify",
            220,
            1,
            1.3,
            84.8,
            "BackupRpoVerify_CareerExpo_rto_sla_15m_Evt010"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_binlog_pitr_check_011",
            "binlog_pitr_check_alumnisummit",
            "PDF_RENDER_POOL_BACKUPRPOVERIFY",
            "RoboticsSociety_BackupRpoVerify",
            284,
            2,
            1.45,
            79.8,
            "BackupRpoVerify_AlumniSummit_binlog_pitr_check_Evt011"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_restore_drill_age_012",
            "restore_drill_age_founderpitch",
            "TX_PESSIMISTIC_BACKUPRPOVERIFY",
            "DataScienceClub_BackupRpoVerify",
            73,
            3,
            1.6,
            97.0,
            "BackupRpoVerify_FounderPitch_restore_drill_age_Evt012"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_aes_encrypt_snap_013",
            "aes_encrypt_snap_volunteerdrive",
            "INDEX_COVERED_BACKUPRPOVERIFY",
            "AthleticsCouncil_BackupRpoVerify",
            92,
            4,
            1.75,
            96.0,
            "BackupRpoVerify_VolunteerDrive_aes_encrypt_snap_Evt013"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_cross_region_copy_014",
            "cross_region_copy_cluborientation",
            "WS_FANOUT_SHARD_BACKUPRPOVERIFY",
            "FinTechForum_BackupRpoVerify",
            121,
            5,
            1.9,
            92.6,
            "BackupRpoVerify_ClubOrientation_cross_region_copy_Evt014"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_rto_sla_15m_015",
            "rto_sla_15m_certificationexam",
            "BATCH_ASYNC_JOB_BACKUPRPOVERIFY",
            "EntrepreneurCell_BackupRpoVerify",
            180,
            1,
            2.05,
            88.8,
            "BackupRpoVerify_CertificationExam_rto_sla_15m_Evt015"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_binlog_pitr_check_016",
            "binlog_pitr_check_techsymposium",
            "SANDBOX_WEBHOOK_BACKUPRPOVERIFY",
            "RoboticsSociety_BackupRpoVerify",
            244,
            2,
            1.0,
            84.8,
            "BackupRpoVerify_TechSymposium_binlog_pitr_check_Evt016"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_restore_drill_age_017",
            "restore_drill_age_culturalfest",
            "PDF_RENDER_POOL_BACKUPRPOVERIFY",
            "DataScienceClub_BackupRpoVerify",
            308,
            3,
            1.15,
            79.8,
            "BackupRpoVerify_CulturalFest_restore_drill_age_Evt017"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_aes_encrypt_snap_018",
            "aes_encrypt_snap_sportsleague",
            "TX_PESSIMISTIC_BACKUPRPOVERIFY",
            "AthleticsCouncil_BackupRpoVerify",
            97,
            4,
            1.3,
            97.0,
            "BackupRpoVerify_SportsLeague_aes_encrypt_snap_Evt018"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_cross_region_copy_019",
            "cross_region_copy_researchcolloquium",
            "INDEX_COVERED_BACKUPRPOVERIFY",
            "FinTechForum_BackupRpoVerify",
            116,
            5,
            1.45,
            96.0,
            "BackupRpoVerify_ResearchColloquium_cross_region_copy_Evt019"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_rto_sla_15m_020",
            "rto_sla_15m_opensourceday",
            "WS_FANOUT_SHARD_BACKUPRPOVERIFY",
            "EntrepreneurCell_BackupRpoVerify",
            145,
            1,
            1.6,
            92.6,
            "BackupRpoVerify_OpenSourceDay_rto_sla_15m_Evt020"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_binlog_pitr_check_021",
            "binlog_pitr_check_keynoteplenary",
            "BATCH_ASYNC_JOB_BACKUPRPOVERIFY",
            "RoboticsSociety_BackupRpoVerify",
            120,
            2,
            1.75,
            88.8,
            "BackupRpoVerify_KeynotePlenary_binlog_pitr_check_Evt021"
        ));
        return entries;
    }

    private static List<BackupRpoVerifyPolicyRule> loadStageBetaPolicies() {
        List<BackupRpoVerifyPolicyRule> entries = new ArrayList<>(22);
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_restore_drill_age_022",
            "restore_drill_age_researchcolloquium",
            "PDF_RENDER_POOL_BACKUPRPOVERIFY",
            "DesignCollective_BackupRpoVerify",
            244,
            3,
            1.9,
            81.0,
            "BackupRpoVerify_ResearchColloquium_restore_drill_age_Evt022"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_aes_encrypt_snap_023",
            "aes_encrypt_snap_opensourceday",
            "TX_PESSIMISTIC_BACKUPRPOVERIFY",
            "CloudNativeChapter_BackupRpoVerify",
            33,
            4,
            2.05,
            93.5,
            "BackupRpoVerify_OpenSourceDay_aes_encrypt_snap_Evt023"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_cross_region_copy_024",
            "cross_region_copy_keynoteplenary",
            "INDEX_COVERED_BACKUPRPOVERIFY",
            "EngineeringGuild_BackupRpoVerify",
            52,
            5,
            1.0,
            97.0,
            "BackupRpoVerify_KeynotePlenary_cross_region_copy_Evt024"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_rto_sla_15m_025",
            "rto_sla_15m_paneldebate",
            "WS_FANOUT_SHARD_BACKUPRPOVERIFY",
            "CyberDefenseLab_BackupRpoVerify",
            81,
            1,
            1.15,
            93.8,
            "BackupRpoVerify_PanelDebate_rto_sla_15m_Evt025"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_binlog_pitr_check_026",
            "binlog_pitr_check_campushackathon",
            "BATCH_ASYNC_JOB_BACKUPRPOVERIFY",
            "DebateUnion_BackupRpoVerify",
            140,
            2,
            1.3,
            90.0,
            "BackupRpoVerify_CampusHackathon_binlog_pitr_check_Evt026"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_restore_drill_age_027",
            "restore_drill_age_workshoplab",
            "SANDBOX_WEBHOOK_BACKUPRPOVERIFY",
            "DesignCollective_BackupRpoVerify",
            204,
            3,
            1.45,
            86.0,
            "BackupRpoVerify_WorkshopLab_restore_drill_age_Evt027"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_aes_encrypt_snap_028",
            "aes_encrypt_snap_careerexpo",
            "PDF_RENDER_POOL_BACKUPRPOVERIFY",
            "CloudNativeChapter_BackupRpoVerify",
            268,
            4,
            1.6,
            81.0,
            "BackupRpoVerify_CareerExpo_aes_encrypt_snap_Evt028"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_cross_region_copy_029",
            "cross_region_copy_alumnisummit",
            "TX_PESSIMISTIC_BACKUPRPOVERIFY",
            "EngineeringGuild_BackupRpoVerify",
            57,
            5,
            1.75,
            93.5,
            "BackupRpoVerify_AlumniSummit_cross_region_copy_Evt029"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_rto_sla_15m_030",
            "rto_sla_15m_founderpitch",
            "INDEX_COVERED_BACKUPRPOVERIFY",
            "CyberDefenseLab_BackupRpoVerify",
            76,
            1,
            1.9,
            97.0,
            "BackupRpoVerify_FounderPitch_rto_sla_15m_Evt030"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_binlog_pitr_check_031",
            "binlog_pitr_check_volunteerdrive",
            "WS_FANOUT_SHARD_BACKUPRPOVERIFY",
            "DebateUnion_BackupRpoVerify",
            105,
            2,
            2.05,
            93.8,
            "BackupRpoVerify_VolunteerDrive_binlog_pitr_check_Evt031"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_restore_drill_age_032",
            "restore_drill_age_cluborientation",
            "BATCH_ASYNC_JOB_BACKUPRPOVERIFY",
            "DesignCollective_BackupRpoVerify",
            164,
            3,
            1.0,
            90.0,
            "BackupRpoVerify_ClubOrientation_restore_drill_age_Evt032"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_aes_encrypt_snap_033",
            "aes_encrypt_snap_certificationexam",
            "SANDBOX_WEBHOOK_BACKUPRPOVERIFY",
            "CloudNativeChapter_BackupRpoVerify",
            228,
            4,
            1.15,
            86.0,
            "BackupRpoVerify_CertificationExam_aes_encrypt_snap_Evt033"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_cross_region_copy_034",
            "cross_region_copy_techsymposium",
            "PDF_RENDER_POOL_BACKUPRPOVERIFY",
            "EngineeringGuild_BackupRpoVerify",
            292,
            5,
            1.3,
            81.0,
            "BackupRpoVerify_TechSymposium_cross_region_copy_Evt034"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_rto_sla_15m_035",
            "rto_sla_15m_culturalfest",
            "TX_PESSIMISTIC_BACKUPRPOVERIFY",
            "CyberDefenseLab_BackupRpoVerify",
            81,
            1,
            1.45,
            93.5,
            "BackupRpoVerify_CulturalFest_rto_sla_15m_Evt035"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_binlog_pitr_check_036",
            "binlog_pitr_check_sportsleague",
            "INDEX_COVERED_BACKUPRPOVERIFY",
            "DebateUnion_BackupRpoVerify",
            100,
            2,
            1.6,
            97.0,
            "BackupRpoVerify_SportsLeague_binlog_pitr_check_Evt036"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_restore_drill_age_037",
            "restore_drill_age_researchcolloquium",
            "WS_FANOUT_SHARD_BACKUPRPOVERIFY",
            "DesignCollective_BackupRpoVerify",
            129,
            3,
            1.75,
            93.8,
            "BackupRpoVerify_ResearchColloquium_restore_drill_age_Evt037"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_aes_encrypt_snap_038",
            "aes_encrypt_snap_opensourceday",
            "BATCH_ASYNC_JOB_BACKUPRPOVERIFY",
            "CloudNativeChapter_BackupRpoVerify",
            188,
            4,
            1.9,
            90.0,
            "BackupRpoVerify_OpenSourceDay_aes_encrypt_snap_Evt038"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_cross_region_copy_039",
            "cross_region_copy_keynoteplenary",
            "SANDBOX_WEBHOOK_BACKUPRPOVERIFY",
            "EngineeringGuild_BackupRpoVerify",
            252,
            5,
            2.05,
            86.0,
            "BackupRpoVerify_KeynotePlenary_cross_region_copy_Evt039"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_rto_sla_15m_040",
            "rto_sla_15m_paneldebate",
            "PDF_RENDER_POOL_BACKUPRPOVERIFY",
            "CyberDefenseLab_BackupRpoVerify",
            316,
            1,
            1.0,
            81.0,
            "BackupRpoVerify_PanelDebate_rto_sla_15m_Evt040"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_binlog_pitr_check_041",
            "binlog_pitr_check_campushackathon",
            "TX_PESSIMISTIC_BACKUPRPOVERIFY",
            "DebateUnion_BackupRpoVerify",
            105,
            2,
            1.15,
            93.5,
            "BackupRpoVerify_CampusHackathon_binlog_pitr_check_Evt041"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_restore_drill_age_042",
            "restore_drill_age_workshoplab",
            "INDEX_COVERED_BACKUPRPOVERIFY",
            "DesignCollective_BackupRpoVerify",
            40,
            3,
            1.3,
            97.0,
            "BackupRpoVerify_WorkshopLab_restore_drill_age_Evt042"
        ));
        return entries;
    }

    private static List<BackupRpoVerifyPolicyRule> loadStageGammaPolicies() {
        List<BackupRpoVerifyPolicyRule> entries = new ArrayList<>(22);
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_aes_encrypt_snap_043",
            "aes_encrypt_snap_paneldebate",
            "BATCH_ASYNC_JOB_BACKUPRPOVERIFY",
            "FinTechForum_BackupRpoVerify",
            124,
            4,
            1.45,
            91.2,
            "BackupRpoVerify_PanelDebate_aes_encrypt_snap_Evt043"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_cross_region_copy_044",
            "cross_region_copy_campushackathon",
            "SANDBOX_WEBHOOK_BACKUPRPOVERIFY",
            "EntrepreneurCell_BackupRpoVerify",
            188,
            5,
            1.6,
            87.2,
            "BackupRpoVerify_CampusHackathon_cross_region_copy_Evt044"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_rto_sla_15m_045",
            "rto_sla_15m_workshoplab",
            "PDF_RENDER_POOL_BACKUPRPOVERIFY",
            "RoboticsSociety_BackupRpoVerify",
            252,
            1,
            1.75,
            82.2,
            "BackupRpoVerify_WorkshopLab_rto_sla_15m_Evt045"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_binlog_pitr_check_046",
            "binlog_pitr_check_careerexpo",
            "TX_PESSIMISTIC_BACKUPRPOVERIFY",
            "DataScienceClub_BackupRpoVerify",
            41,
            2,
            1.9,
            94.7,
            "BackupRpoVerify_CareerExpo_binlog_pitr_check_Evt046"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_restore_drill_age_047",
            "restore_drill_age_alumnisummit",
            "INDEX_COVERED_BACKUPRPOVERIFY",
            "AthleticsCouncil_BackupRpoVerify",
            60,
            3,
            2.05,
            91.2,
            "BackupRpoVerify_AlumniSummit_restore_drill_age_Evt047"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_aes_encrypt_snap_048",
            "aes_encrypt_snap_founderpitch",
            "WS_FANOUT_SHARD_BACKUPRPOVERIFY",
            "FinTechForum_BackupRpoVerify",
            89,
            4,
            1.0,
            95.0,
            "BackupRpoVerify_FounderPitch_aes_encrypt_snap_Evt048"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_cross_region_copy_049",
            "cross_region_copy_volunteerdrive",
            "BATCH_ASYNC_JOB_BACKUPRPOVERIFY",
            "EntrepreneurCell_BackupRpoVerify",
            148,
            5,
            1.15,
            91.2,
            "BackupRpoVerify_VolunteerDrive_cross_region_copy_Evt049"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_rto_sla_15m_050",
            "rto_sla_15m_cluborientation",
            "SANDBOX_WEBHOOK_BACKUPRPOVERIFY",
            "RoboticsSociety_BackupRpoVerify",
            212,
            1,
            1.3,
            87.2,
            "BackupRpoVerify_ClubOrientation_rto_sla_15m_Evt050"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_binlog_pitr_check_051",
            "binlog_pitr_check_certificationexam",
            "PDF_RENDER_POOL_BACKUPRPOVERIFY",
            "DataScienceClub_BackupRpoVerify",
            276,
            2,
            1.45,
            82.2,
            "BackupRpoVerify_CertificationExam_binlog_pitr_check_Evt051"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_restore_drill_age_052",
            "restore_drill_age_techsymposium",
            "TX_PESSIMISTIC_BACKUPRPOVERIFY",
            "AthleticsCouncil_BackupRpoVerify",
            65,
            3,
            1.6,
            94.7,
            "BackupRpoVerify_TechSymposium_restore_drill_age_Evt052"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_aes_encrypt_snap_053",
            "aes_encrypt_snap_culturalfest",
            "INDEX_COVERED_BACKUPRPOVERIFY",
            "FinTechForum_BackupRpoVerify",
            84,
            4,
            1.75,
            91.2,
            "BackupRpoVerify_CulturalFest_aes_encrypt_snap_Evt053"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_cross_region_copy_054",
            "cross_region_copy_sportsleague",
            "WS_FANOUT_SHARD_BACKUPRPOVERIFY",
            "EntrepreneurCell_BackupRpoVerify",
            113,
            5,
            1.9,
            95.0,
            "BackupRpoVerify_SportsLeague_cross_region_copy_Evt054"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_rto_sla_15m_055",
            "rto_sla_15m_researchcolloquium",
            "BATCH_ASYNC_JOB_BACKUPRPOVERIFY",
            "RoboticsSociety_BackupRpoVerify",
            172,
            1,
            2.05,
            91.2,
            "BackupRpoVerify_ResearchColloquium_rto_sla_15m_Evt055"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_binlog_pitr_check_056",
            "binlog_pitr_check_opensourceday",
            "SANDBOX_WEBHOOK_BACKUPRPOVERIFY",
            "DataScienceClub_BackupRpoVerify",
            236,
            2,
            1.0,
            87.2,
            "BackupRpoVerify_OpenSourceDay_binlog_pitr_check_Evt056"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_restore_drill_age_057",
            "restore_drill_age_keynoteplenary",
            "PDF_RENDER_POOL_BACKUPRPOVERIFY",
            "AthleticsCouncil_BackupRpoVerify",
            300,
            3,
            1.15,
            82.2,
            "BackupRpoVerify_KeynotePlenary_restore_drill_age_Evt057"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_aes_encrypt_snap_058",
            "aes_encrypt_snap_paneldebate",
            "TX_PESSIMISTIC_BACKUPRPOVERIFY",
            "FinTechForum_BackupRpoVerify",
            89,
            4,
            1.3,
            94.7,
            "BackupRpoVerify_PanelDebate_aes_encrypt_snap_Evt058"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_cross_region_copy_059",
            "cross_region_copy_campushackathon",
            "INDEX_COVERED_BACKUPRPOVERIFY",
            "EntrepreneurCell_BackupRpoVerify",
            108,
            5,
            1.45,
            91.2,
            "BackupRpoVerify_CampusHackathon_cross_region_copy_Evt059"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_rto_sla_15m_060",
            "rto_sla_15m_workshoplab",
            "WS_FANOUT_SHARD_BACKUPRPOVERIFY",
            "RoboticsSociety_BackupRpoVerify",
            137,
            1,
            1.6,
            95.0,
            "BackupRpoVerify_WorkshopLab_rto_sla_15m_Evt060"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_binlog_pitr_check_061",
            "binlog_pitr_check_careerexpo",
            "BATCH_ASYNC_JOB_BACKUPRPOVERIFY",
            "DataScienceClub_BackupRpoVerify",
            196,
            2,
            1.75,
            91.2,
            "BackupRpoVerify_CareerExpo_binlog_pitr_check_Evt061"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_restore_drill_age_062",
            "restore_drill_age_alumnisummit",
            "SANDBOX_WEBHOOK_BACKUPRPOVERIFY",
            "AthleticsCouncil_BackupRpoVerify",
            260,
            3,
            1.9,
            87.2,
            "BackupRpoVerify_AlumniSummit_restore_drill_age_Evt062"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_aes_encrypt_snap_063",
            "aes_encrypt_snap_founderpitch",
            "PDF_RENDER_POOL_BACKUPRPOVERIFY",
            "FinTechForum_BackupRpoVerify",
            240,
            4,
            2.05,
            82.2,
            "BackupRpoVerify_FounderPitch_aes_encrypt_snap_Evt063"
        ));
        return entries;
    }

    private static List<BackupRpoVerifyPolicyRule> loadStageDeltaPolicies() {
        List<BackupRpoVerifyPolicyRule> entries = new ArrayList<>(22);
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_cross_region_copy_064",
            "cross_region_copy_careerexpo",
            "INDEX_COVERED_BACKUPRPOVERIFY",
            "CyberDefenseLab_BackupRpoVerify",
            44,
            5,
            1.0,
            92.4,
            "BackupRpoVerify_CareerExpo_cross_region_copy_Evt064"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_rto_sla_15m_065",
            "rto_sla_15m_alumnisummit",
            "WS_FANOUT_SHARD_BACKUPRPOVERIFY",
            "DebateUnion_BackupRpoVerify",
            73,
            1,
            1.15,
            89.0,
            "BackupRpoVerify_AlumniSummit_rto_sla_15m_Evt065"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_binlog_pitr_check_066",
            "binlog_pitr_check_founderpitch",
            "BATCH_ASYNC_JOB_BACKUPRPOVERIFY",
            "DesignCollective_BackupRpoVerify",
            132,
            2,
            1.3,
            92.4,
            "BackupRpoVerify_FounderPitch_binlog_pitr_check_Evt066"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_restore_drill_age_067",
            "restore_drill_age_volunteerdrive",
            "SANDBOX_WEBHOOK_BACKUPRPOVERIFY",
            "CloudNativeChapter_BackupRpoVerify",
            196,
            3,
            1.45,
            88.4,
            "BackupRpoVerify_VolunteerDrive_restore_drill_age_Evt067"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_aes_encrypt_snap_068",
            "aes_encrypt_snap_cluborientation",
            "PDF_RENDER_POOL_BACKUPRPOVERIFY",
            "EngineeringGuild_BackupRpoVerify",
            260,
            4,
            1.6,
            83.4,
            "BackupRpoVerify_ClubOrientation_aes_encrypt_snap_Evt068"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_cross_region_copy_069",
            "cross_region_copy_certificationexam",
            "TX_PESSIMISTIC_BACKUPRPOVERIFY",
            "CyberDefenseLab_BackupRpoVerify",
            49,
            5,
            1.75,
            95.9,
            "BackupRpoVerify_CertificationExam_cross_region_copy_Evt069"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_rto_sla_15m_070",
            "rto_sla_15m_techsymposium",
            "INDEX_COVERED_BACKUPRPOVERIFY",
            "DebateUnion_BackupRpoVerify",
            68,
            1,
            1.9,
            92.4,
            "BackupRpoVerify_TechSymposium_rto_sla_15m_Evt070"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_binlog_pitr_check_071",
            "binlog_pitr_check_culturalfest",
            "WS_FANOUT_SHARD_BACKUPRPOVERIFY",
            "DesignCollective_BackupRpoVerify",
            97,
            2,
            2.05,
            89.0,
            "BackupRpoVerify_CulturalFest_binlog_pitr_check_Evt071"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_restore_drill_age_072",
            "restore_drill_age_sportsleague",
            "BATCH_ASYNC_JOB_BACKUPRPOVERIFY",
            "CloudNativeChapter_BackupRpoVerify",
            156,
            3,
            1.0,
            92.4,
            "BackupRpoVerify_SportsLeague_restore_drill_age_Evt072"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_aes_encrypt_snap_073",
            "aes_encrypt_snap_researchcolloquium",
            "SANDBOX_WEBHOOK_BACKUPRPOVERIFY",
            "EngineeringGuild_BackupRpoVerify",
            220,
            4,
            1.15,
            88.4,
            "BackupRpoVerify_ResearchColloquium_aes_encrypt_snap_Evt073"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_cross_region_copy_074",
            "cross_region_copy_opensourceday",
            "PDF_RENDER_POOL_BACKUPRPOVERIFY",
            "CyberDefenseLab_BackupRpoVerify",
            284,
            5,
            1.3,
            83.4,
            "BackupRpoVerify_OpenSourceDay_cross_region_copy_Evt074"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_rto_sla_15m_075",
            "rto_sla_15m_keynoteplenary",
            "TX_PESSIMISTIC_BACKUPRPOVERIFY",
            "DebateUnion_BackupRpoVerify",
            73,
            1,
            1.45,
            95.9,
            "BackupRpoVerify_KeynotePlenary_rto_sla_15m_Evt075"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_binlog_pitr_check_076",
            "binlog_pitr_check_paneldebate",
            "INDEX_COVERED_BACKUPRPOVERIFY",
            "DesignCollective_BackupRpoVerify",
            92,
            2,
            1.6,
            92.4,
            "BackupRpoVerify_PanelDebate_binlog_pitr_check_Evt076"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_restore_drill_age_077",
            "restore_drill_age_campushackathon",
            "WS_FANOUT_SHARD_BACKUPRPOVERIFY",
            "CloudNativeChapter_BackupRpoVerify",
            121,
            3,
            1.75,
            89.0,
            "BackupRpoVerify_CampusHackathon_restore_drill_age_Evt077"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_aes_encrypt_snap_078",
            "aes_encrypt_snap_workshoplab",
            "BATCH_ASYNC_JOB_BACKUPRPOVERIFY",
            "EngineeringGuild_BackupRpoVerify",
            180,
            4,
            1.9,
            92.4,
            "BackupRpoVerify_WorkshopLab_aes_encrypt_snap_Evt078"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_cross_region_copy_079",
            "cross_region_copy_careerexpo",
            "SANDBOX_WEBHOOK_BACKUPRPOVERIFY",
            "CyberDefenseLab_BackupRpoVerify",
            244,
            5,
            2.05,
            88.4,
            "BackupRpoVerify_CareerExpo_cross_region_copy_Evt079"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_rto_sla_15m_080",
            "rto_sla_15m_alumnisummit",
            "PDF_RENDER_POOL_BACKUPRPOVERIFY",
            "DebateUnion_BackupRpoVerify",
            308,
            1,
            1.0,
            83.4,
            "BackupRpoVerify_AlumniSummit_rto_sla_15m_Evt080"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_binlog_pitr_check_081",
            "binlog_pitr_check_founderpitch",
            "TX_PESSIMISTIC_BACKUPRPOVERIFY",
            "DesignCollective_BackupRpoVerify",
            97,
            2,
            1.15,
            95.9,
            "BackupRpoVerify_FounderPitch_binlog_pitr_check_Evt081"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_restore_drill_age_082",
            "restore_drill_age_volunteerdrive",
            "INDEX_COVERED_BACKUPRPOVERIFY",
            "CloudNativeChapter_BackupRpoVerify",
            116,
            3,
            1.3,
            92.4,
            "BackupRpoVerify_VolunteerDrive_restore_drill_age_Evt082"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_aes_encrypt_snap_083",
            "aes_encrypt_snap_cluborientation",
            "WS_FANOUT_SHARD_BACKUPRPOVERIFY",
            "EngineeringGuild_BackupRpoVerify",
            145,
            4,
            1.45,
            89.0,
            "BackupRpoVerify_ClubOrientation_aes_encrypt_snap_Evt083"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_cross_region_copy_084",
            "cross_region_copy_certificationexam",
            "BATCH_ASYNC_JOB_BACKUPRPOVERIFY",
            "CyberDefenseLab_BackupRpoVerify",
            120,
            5,
            1.6,
            92.4,
            "BackupRpoVerify_CertificationExam_cross_region_copy_Evt084"
        ));
        return entries;
    }

    private static List<BackupRpoVerifyPolicyRule> loadStageEpsilonPolicies() {
        List<BackupRpoVerifyPolicyRule> entries = new ArrayList<>(22);
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_rto_sla_15m_085",
            "rto_sla_15m_volunteerdrive",
            "PDF_RENDER_POOL_BACKUPRPOVERIFY",
            "DataScienceClub_BackupRpoVerify",
            244,
            1,
            1.75,
            84.6,
            "BackupRpoVerify_VolunteerDrive_rto_sla_15m_Evt085"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_binlog_pitr_check_086",
            "binlog_pitr_check_cluborientation",
            "TX_PESSIMISTIC_BACKUPRPOVERIFY",
            "AthleticsCouncil_BackupRpoVerify",
            33,
            2,
            1.9,
            97.0,
            "BackupRpoVerify_ClubOrientation_binlog_pitr_check_Evt086"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_restore_drill_age_087",
            "restore_drill_age_certificationexam",
            "INDEX_COVERED_BACKUPRPOVERIFY",
            "FinTechForum_BackupRpoVerify",
            52,
            3,
            2.05,
            93.6,
            "BackupRpoVerify_CertificationExam_restore_drill_age_Evt087"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_aes_encrypt_snap_088",
            "aes_encrypt_snap_techsymposium",
            "WS_FANOUT_SHARD_BACKUPRPOVERIFY",
            "EntrepreneurCell_BackupRpoVerify",
            81,
            4,
            1.0,
            90.2,
            "BackupRpoVerify_TechSymposium_aes_encrypt_snap_Evt088"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_cross_region_copy_089",
            "cross_region_copy_culturalfest",
            "BATCH_ASYNC_JOB_BACKUPRPOVERIFY",
            "RoboticsSociety_BackupRpoVerify",
            140,
            5,
            1.15,
            86.4,
            "BackupRpoVerify_CulturalFest_cross_region_copy_Evt089"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_rto_sla_15m_090",
            "rto_sla_15m_sportsleague",
            "SANDBOX_WEBHOOK_BACKUPRPOVERIFY",
            "DataScienceClub_BackupRpoVerify",
            204,
            1,
            1.3,
            89.6,
            "BackupRpoVerify_SportsLeague_rto_sla_15m_Evt090"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_binlog_pitr_check_091",
            "binlog_pitr_check_researchcolloquium",
            "PDF_RENDER_POOL_BACKUPRPOVERIFY",
            "AthleticsCouncil_BackupRpoVerify",
            268,
            2,
            1.45,
            84.6,
            "BackupRpoVerify_ResearchColloquium_binlog_pitr_check_Evt091"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_restore_drill_age_092",
            "restore_drill_age_opensourceday",
            "TX_PESSIMISTIC_BACKUPRPOVERIFY",
            "FinTechForum_BackupRpoVerify",
            57,
            3,
            1.6,
            97.0,
            "BackupRpoVerify_OpenSourceDay_restore_drill_age_Evt092"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_aes_encrypt_snap_093",
            "aes_encrypt_snap_keynoteplenary",
            "INDEX_COVERED_BACKUPRPOVERIFY",
            "EntrepreneurCell_BackupRpoVerify",
            76,
            4,
            1.75,
            93.6,
            "BackupRpoVerify_KeynotePlenary_aes_encrypt_snap_Evt093"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_cross_region_copy_094",
            "cross_region_copy_paneldebate",
            "WS_FANOUT_SHARD_BACKUPRPOVERIFY",
            "RoboticsSociety_BackupRpoVerify",
            105,
            5,
            1.9,
            90.2,
            "BackupRpoVerify_PanelDebate_cross_region_copy_Evt094"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_rto_sla_15m_095",
            "rto_sla_15m_campushackathon",
            "BATCH_ASYNC_JOB_BACKUPRPOVERIFY",
            "DataScienceClub_BackupRpoVerify",
            164,
            1,
            2.05,
            86.4,
            "BackupRpoVerify_CampusHackathon_rto_sla_15m_Evt095"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_binlog_pitr_check_096",
            "binlog_pitr_check_workshoplab",
            "SANDBOX_WEBHOOK_BACKUPRPOVERIFY",
            "AthleticsCouncil_BackupRpoVerify",
            228,
            2,
            1.0,
            89.6,
            "BackupRpoVerify_WorkshopLab_binlog_pitr_check_Evt096"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_restore_drill_age_097",
            "restore_drill_age_careerexpo",
            "PDF_RENDER_POOL_BACKUPRPOVERIFY",
            "FinTechForum_BackupRpoVerify",
            292,
            3,
            1.15,
            84.6,
            "BackupRpoVerify_CareerExpo_restore_drill_age_Evt097"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_aes_encrypt_snap_098",
            "aes_encrypt_snap_alumnisummit",
            "TX_PESSIMISTIC_BACKUPRPOVERIFY",
            "EntrepreneurCell_BackupRpoVerify",
            81,
            4,
            1.3,
            97.0,
            "BackupRpoVerify_AlumniSummit_aes_encrypt_snap_Evt098"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_cross_region_copy_099",
            "cross_region_copy_founderpitch",
            "INDEX_COVERED_BACKUPRPOVERIFY",
            "RoboticsSociety_BackupRpoVerify",
            100,
            5,
            1.45,
            93.6,
            "BackupRpoVerify_FounderPitch_cross_region_copy_Evt099"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_rto_sla_15m_100",
            "rto_sla_15m_volunteerdrive",
            "WS_FANOUT_SHARD_BACKUPRPOVERIFY",
            "DataScienceClub_BackupRpoVerify",
            129,
            1,
            1.6,
            90.2,
            "BackupRpoVerify_VolunteerDrive_rto_sla_15m_Evt100"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_binlog_pitr_check_101",
            "binlog_pitr_check_cluborientation",
            "BATCH_ASYNC_JOB_BACKUPRPOVERIFY",
            "AthleticsCouncil_BackupRpoVerify",
            188,
            2,
            1.75,
            86.4,
            "BackupRpoVerify_ClubOrientation_binlog_pitr_check_Evt101"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_restore_drill_age_102",
            "restore_drill_age_certificationexam",
            "SANDBOX_WEBHOOK_BACKUPRPOVERIFY",
            "FinTechForum_BackupRpoVerify",
            252,
            3,
            1.9,
            89.6,
            "BackupRpoVerify_CertificationExam_restore_drill_age_Evt102"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_aes_encrypt_snap_103",
            "aes_encrypt_snap_techsymposium",
            "PDF_RENDER_POOL_BACKUPRPOVERIFY",
            "EntrepreneurCell_BackupRpoVerify",
            316,
            4,
            2.05,
            84.6,
            "BackupRpoVerify_TechSymposium_aes_encrypt_snap_Evt103"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_cross_region_copy_104",
            "cross_region_copy_culturalfest",
            "TX_PESSIMISTIC_BACKUPRPOVERIFY",
            "RoboticsSociety_BackupRpoVerify",
            105,
            5,
            1.0,
            97.0,
            "BackupRpoVerify_CulturalFest_cross_region_copy_Evt104"
        ));
        entries.add(new BackupRpoVerifyPolicyRule(
            "es_backup_rpo_verify_rto_sla_15m_105",
            "rto_sla_15m_sportsleague",
            "INDEX_COVERED_BACKUPRPOVERIFY",
            "DataScienceClub_BackupRpoVerify",
            40,
            1,
            1.15,
            93.6,
            "BackupRpoVerify_SportsLeague_rto_sla_15m_Evt105"
        ));
        return entries;
    }

    public double computeBackupRpoVerifyBinlogPitrCheckSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for BackupRpoVerify.binlog_pitr_check");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeBackupRpoVerifyRestoreDrillAgeSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for BackupRpoVerify.restore_drill_age");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeBackupRpoVerifyAesEncryptSnapSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for BackupRpoVerify.aes_encrypt_snap");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeBackupRpoVerifyCrossRegionCopySlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for BackupRpoVerify.cross_region_copy");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeBackupRpoVerifyRtoSla15mSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for BackupRpoVerify.rto_sla_15m");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
