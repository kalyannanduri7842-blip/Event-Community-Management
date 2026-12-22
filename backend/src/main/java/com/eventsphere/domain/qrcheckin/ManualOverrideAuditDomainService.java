package com.eventsphere.domain.qrcheckin;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ManualOverrideAuditDomainService {

    public record ManualOverrideAuditPolicyRule(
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

    public record ManualOverrideAuditAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<ManualOverrideAuditPolicyRule> violations
    ) {}

    private final Map<String, ManualOverrideAuditPolicyRule> policyCatalog = new LinkedHashMap<>();

    public ManualOverrideAuditDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<ManualOverrideAuditPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public ManualOverrideAuditAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<ManualOverrideAuditPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new ManualOverrideAuditAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<ManualOverrideAuditPolicyRule> loadStageAlphaPolicies() {
        List<ManualOverrideAuditPolicyRule> entries = new ArrayList<>(22);
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_gov_id_fallback_001",
            "gov_id_fallback_techsymposium",
            "INDEX_COVERED_MANUALOVERRIDEAUDIT",
            "RoboticsSociety_ManualOverrideAudit",
            44,
            2,
            1.15,
            96.0,
            "ManualOverrideAudit_TechSymposium_gov_id_fallback_Evt001"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_supervisor_pin_req_002",
            "supervisor_pin_req_culturalfest",
            "WS_FANOUT_SHARD_MANUALOVERRIDEAUDIT",
            "DataScienceClub_ManualOverrideAudit",
            73,
            3,
            1.3,
            92.6,
            "ManualOverrideAudit_CulturalFest_supervisor_pin_req_Evt002"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reason_code_log_003",
            "reason_code_log_sportsleague",
            "BATCH_ASYNC_JOB_MANUALOVERRIDEAUDIT",
            "AthleticsCouncil_ManualOverrideAudit",
            132,
            4,
            1.45,
            88.8,
            "ManualOverrideAudit_SportsLeague_reason_code_log_Evt003"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_dispute_snapshot_004",
            "dispute_snapshot_researchcolloquium",
            "SANDBOX_WEBHOOK_MANUALOVERRIDEAUDIT",
            "FinTechForum_ManualOverrideAudit",
            196,
            5,
            1.6,
            84.8,
            "ManualOverrideAudit_ResearchColloquium_dispute_snapshot_Evt004"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reconcile_count_005",
            "reconcile_count_opensourceday",
            "PDF_RENDER_POOL_MANUALOVERRIDEAUDIT",
            "EntrepreneurCell_ManualOverrideAudit",
            260,
            1,
            1.75,
            79.8,
            "ManualOverrideAudit_OpenSourceDay_reconcile_count_Evt005"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_gov_id_fallback_006",
            "gov_id_fallback_keynoteplenary",
            "TX_PESSIMISTIC_MANUALOVERRIDEAUDIT",
            "RoboticsSociety_ManualOverrideAudit",
            49,
            2,
            1.9,
            97.0,
            "ManualOverrideAudit_KeynotePlenary_gov_id_fallback_Evt006"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_supervisor_pin_req_007",
            "supervisor_pin_req_paneldebate",
            "INDEX_COVERED_MANUALOVERRIDEAUDIT",
            "DataScienceClub_ManualOverrideAudit",
            68,
            3,
            2.05,
            96.0,
            "ManualOverrideAudit_PanelDebate_supervisor_pin_req_Evt007"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reason_code_log_008",
            "reason_code_log_campushackathon",
            "WS_FANOUT_SHARD_MANUALOVERRIDEAUDIT",
            "AthleticsCouncil_ManualOverrideAudit",
            97,
            4,
            1.0,
            92.6,
            "ManualOverrideAudit_CampusHackathon_reason_code_log_Evt008"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_dispute_snapshot_009",
            "dispute_snapshot_workshoplab",
            "BATCH_ASYNC_JOB_MANUALOVERRIDEAUDIT",
            "FinTechForum_ManualOverrideAudit",
            156,
            5,
            1.15,
            88.8,
            "ManualOverrideAudit_WorkshopLab_dispute_snapshot_Evt009"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reconcile_count_010",
            "reconcile_count_careerexpo",
            "SANDBOX_WEBHOOK_MANUALOVERRIDEAUDIT",
            "EntrepreneurCell_ManualOverrideAudit",
            220,
            1,
            1.3,
            84.8,
            "ManualOverrideAudit_CareerExpo_reconcile_count_Evt010"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_gov_id_fallback_011",
            "gov_id_fallback_alumnisummit",
            "PDF_RENDER_POOL_MANUALOVERRIDEAUDIT",
            "RoboticsSociety_ManualOverrideAudit",
            284,
            2,
            1.45,
            79.8,
            "ManualOverrideAudit_AlumniSummit_gov_id_fallback_Evt011"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_supervisor_pin_req_012",
            "supervisor_pin_req_founderpitch",
            "TX_PESSIMISTIC_MANUALOVERRIDEAUDIT",
            "DataScienceClub_ManualOverrideAudit",
            73,
            3,
            1.6,
            97.0,
            "ManualOverrideAudit_FounderPitch_supervisor_pin_req_Evt012"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reason_code_log_013",
            "reason_code_log_volunteerdrive",
            "INDEX_COVERED_MANUALOVERRIDEAUDIT",
            "AthleticsCouncil_ManualOverrideAudit",
            92,
            4,
            1.75,
            96.0,
            "ManualOverrideAudit_VolunteerDrive_reason_code_log_Evt013"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_dispute_snapshot_014",
            "dispute_snapshot_cluborientation",
            "WS_FANOUT_SHARD_MANUALOVERRIDEAUDIT",
            "FinTechForum_ManualOverrideAudit",
            121,
            5,
            1.9,
            92.6,
            "ManualOverrideAudit_ClubOrientation_dispute_snapshot_Evt014"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reconcile_count_015",
            "reconcile_count_certificationexam",
            "BATCH_ASYNC_JOB_MANUALOVERRIDEAUDIT",
            "EntrepreneurCell_ManualOverrideAudit",
            180,
            1,
            2.05,
            88.8,
            "ManualOverrideAudit_CertificationExam_reconcile_count_Evt015"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_gov_id_fallback_016",
            "gov_id_fallback_techsymposium",
            "SANDBOX_WEBHOOK_MANUALOVERRIDEAUDIT",
            "RoboticsSociety_ManualOverrideAudit",
            244,
            2,
            1.0,
            84.8,
            "ManualOverrideAudit_TechSymposium_gov_id_fallback_Evt016"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_supervisor_pin_req_017",
            "supervisor_pin_req_culturalfest",
            "PDF_RENDER_POOL_MANUALOVERRIDEAUDIT",
            "DataScienceClub_ManualOverrideAudit",
            308,
            3,
            1.15,
            79.8,
            "ManualOverrideAudit_CulturalFest_supervisor_pin_req_Evt017"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reason_code_log_018",
            "reason_code_log_sportsleague",
            "TX_PESSIMISTIC_MANUALOVERRIDEAUDIT",
            "AthleticsCouncil_ManualOverrideAudit",
            97,
            4,
            1.3,
            97.0,
            "ManualOverrideAudit_SportsLeague_reason_code_log_Evt018"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_dispute_snapshot_019",
            "dispute_snapshot_researchcolloquium",
            "INDEX_COVERED_MANUALOVERRIDEAUDIT",
            "FinTechForum_ManualOverrideAudit",
            116,
            5,
            1.45,
            96.0,
            "ManualOverrideAudit_ResearchColloquium_dispute_snapshot_Evt019"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reconcile_count_020",
            "reconcile_count_opensourceday",
            "WS_FANOUT_SHARD_MANUALOVERRIDEAUDIT",
            "EntrepreneurCell_ManualOverrideAudit",
            145,
            1,
            1.6,
            92.6,
            "ManualOverrideAudit_OpenSourceDay_reconcile_count_Evt020"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_gov_id_fallback_021",
            "gov_id_fallback_keynoteplenary",
            "BATCH_ASYNC_JOB_MANUALOVERRIDEAUDIT",
            "RoboticsSociety_ManualOverrideAudit",
            120,
            2,
            1.75,
            88.8,
            "ManualOverrideAudit_KeynotePlenary_gov_id_fallback_Evt021"
        ));
        return entries;
    }

    private static List<ManualOverrideAuditPolicyRule> loadStageBetaPolicies() {
        List<ManualOverrideAuditPolicyRule> entries = new ArrayList<>(22);
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_supervisor_pin_req_022",
            "supervisor_pin_req_researchcolloquium",
            "PDF_RENDER_POOL_MANUALOVERRIDEAUDIT",
            "DesignCollective_ManualOverrideAudit",
            244,
            3,
            1.9,
            81.0,
            "ManualOverrideAudit_ResearchColloquium_supervisor_pin_req_Evt022"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reason_code_log_023",
            "reason_code_log_opensourceday",
            "TX_PESSIMISTIC_MANUALOVERRIDEAUDIT",
            "CloudNativeChapter_ManualOverrideAudit",
            33,
            4,
            2.05,
            93.5,
            "ManualOverrideAudit_OpenSourceDay_reason_code_log_Evt023"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_dispute_snapshot_024",
            "dispute_snapshot_keynoteplenary",
            "INDEX_COVERED_MANUALOVERRIDEAUDIT",
            "EngineeringGuild_ManualOverrideAudit",
            52,
            5,
            1.0,
            97.0,
            "ManualOverrideAudit_KeynotePlenary_dispute_snapshot_Evt024"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reconcile_count_025",
            "reconcile_count_paneldebate",
            "WS_FANOUT_SHARD_MANUALOVERRIDEAUDIT",
            "CyberDefenseLab_ManualOverrideAudit",
            81,
            1,
            1.15,
            93.8,
            "ManualOverrideAudit_PanelDebate_reconcile_count_Evt025"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_gov_id_fallback_026",
            "gov_id_fallback_campushackathon",
            "BATCH_ASYNC_JOB_MANUALOVERRIDEAUDIT",
            "DebateUnion_ManualOverrideAudit",
            140,
            2,
            1.3,
            90.0,
            "ManualOverrideAudit_CampusHackathon_gov_id_fallback_Evt026"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_supervisor_pin_req_027",
            "supervisor_pin_req_workshoplab",
            "SANDBOX_WEBHOOK_MANUALOVERRIDEAUDIT",
            "DesignCollective_ManualOverrideAudit",
            204,
            3,
            1.45,
            86.0,
            "ManualOverrideAudit_WorkshopLab_supervisor_pin_req_Evt027"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reason_code_log_028",
            "reason_code_log_careerexpo",
            "PDF_RENDER_POOL_MANUALOVERRIDEAUDIT",
            "CloudNativeChapter_ManualOverrideAudit",
            268,
            4,
            1.6,
            81.0,
            "ManualOverrideAudit_CareerExpo_reason_code_log_Evt028"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_dispute_snapshot_029",
            "dispute_snapshot_alumnisummit",
            "TX_PESSIMISTIC_MANUALOVERRIDEAUDIT",
            "EngineeringGuild_ManualOverrideAudit",
            57,
            5,
            1.75,
            93.5,
            "ManualOverrideAudit_AlumniSummit_dispute_snapshot_Evt029"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reconcile_count_030",
            "reconcile_count_founderpitch",
            "INDEX_COVERED_MANUALOVERRIDEAUDIT",
            "CyberDefenseLab_ManualOverrideAudit",
            76,
            1,
            1.9,
            97.0,
            "ManualOverrideAudit_FounderPitch_reconcile_count_Evt030"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_gov_id_fallback_031",
            "gov_id_fallback_volunteerdrive",
            "WS_FANOUT_SHARD_MANUALOVERRIDEAUDIT",
            "DebateUnion_ManualOverrideAudit",
            105,
            2,
            2.05,
            93.8,
            "ManualOverrideAudit_VolunteerDrive_gov_id_fallback_Evt031"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_supervisor_pin_req_032",
            "supervisor_pin_req_cluborientation",
            "BATCH_ASYNC_JOB_MANUALOVERRIDEAUDIT",
            "DesignCollective_ManualOverrideAudit",
            164,
            3,
            1.0,
            90.0,
            "ManualOverrideAudit_ClubOrientation_supervisor_pin_req_Evt032"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reason_code_log_033",
            "reason_code_log_certificationexam",
            "SANDBOX_WEBHOOK_MANUALOVERRIDEAUDIT",
            "CloudNativeChapter_ManualOverrideAudit",
            228,
            4,
            1.15,
            86.0,
            "ManualOverrideAudit_CertificationExam_reason_code_log_Evt033"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_dispute_snapshot_034",
            "dispute_snapshot_techsymposium",
            "PDF_RENDER_POOL_MANUALOVERRIDEAUDIT",
            "EngineeringGuild_ManualOverrideAudit",
            292,
            5,
            1.3,
            81.0,
            "ManualOverrideAudit_TechSymposium_dispute_snapshot_Evt034"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reconcile_count_035",
            "reconcile_count_culturalfest",
            "TX_PESSIMISTIC_MANUALOVERRIDEAUDIT",
            "CyberDefenseLab_ManualOverrideAudit",
            81,
            1,
            1.45,
            93.5,
            "ManualOverrideAudit_CulturalFest_reconcile_count_Evt035"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_gov_id_fallback_036",
            "gov_id_fallback_sportsleague",
            "INDEX_COVERED_MANUALOVERRIDEAUDIT",
            "DebateUnion_ManualOverrideAudit",
            100,
            2,
            1.6,
            97.0,
            "ManualOverrideAudit_SportsLeague_gov_id_fallback_Evt036"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_supervisor_pin_req_037",
            "supervisor_pin_req_researchcolloquium",
            "WS_FANOUT_SHARD_MANUALOVERRIDEAUDIT",
            "DesignCollective_ManualOverrideAudit",
            129,
            3,
            1.75,
            93.8,
            "ManualOverrideAudit_ResearchColloquium_supervisor_pin_req_Evt037"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reason_code_log_038",
            "reason_code_log_opensourceday",
            "BATCH_ASYNC_JOB_MANUALOVERRIDEAUDIT",
            "CloudNativeChapter_ManualOverrideAudit",
            188,
            4,
            1.9,
            90.0,
            "ManualOverrideAudit_OpenSourceDay_reason_code_log_Evt038"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_dispute_snapshot_039",
            "dispute_snapshot_keynoteplenary",
            "SANDBOX_WEBHOOK_MANUALOVERRIDEAUDIT",
            "EngineeringGuild_ManualOverrideAudit",
            252,
            5,
            2.05,
            86.0,
            "ManualOverrideAudit_KeynotePlenary_dispute_snapshot_Evt039"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reconcile_count_040",
            "reconcile_count_paneldebate",
            "PDF_RENDER_POOL_MANUALOVERRIDEAUDIT",
            "CyberDefenseLab_ManualOverrideAudit",
            316,
            1,
            1.0,
            81.0,
            "ManualOverrideAudit_PanelDebate_reconcile_count_Evt040"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_gov_id_fallback_041",
            "gov_id_fallback_campushackathon",
            "TX_PESSIMISTIC_MANUALOVERRIDEAUDIT",
            "DebateUnion_ManualOverrideAudit",
            105,
            2,
            1.15,
            93.5,
            "ManualOverrideAudit_CampusHackathon_gov_id_fallback_Evt041"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_supervisor_pin_req_042",
            "supervisor_pin_req_workshoplab",
            "INDEX_COVERED_MANUALOVERRIDEAUDIT",
            "DesignCollective_ManualOverrideAudit",
            40,
            3,
            1.3,
            97.0,
            "ManualOverrideAudit_WorkshopLab_supervisor_pin_req_Evt042"
        ));
        return entries;
    }

    private static List<ManualOverrideAuditPolicyRule> loadStageGammaPolicies() {
        List<ManualOverrideAuditPolicyRule> entries = new ArrayList<>(22);
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reason_code_log_043",
            "reason_code_log_paneldebate",
            "BATCH_ASYNC_JOB_MANUALOVERRIDEAUDIT",
            "FinTechForum_ManualOverrideAudit",
            124,
            4,
            1.45,
            91.2,
            "ManualOverrideAudit_PanelDebate_reason_code_log_Evt043"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_dispute_snapshot_044",
            "dispute_snapshot_campushackathon",
            "SANDBOX_WEBHOOK_MANUALOVERRIDEAUDIT",
            "EntrepreneurCell_ManualOverrideAudit",
            188,
            5,
            1.6,
            87.2,
            "ManualOverrideAudit_CampusHackathon_dispute_snapshot_Evt044"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reconcile_count_045",
            "reconcile_count_workshoplab",
            "PDF_RENDER_POOL_MANUALOVERRIDEAUDIT",
            "RoboticsSociety_ManualOverrideAudit",
            252,
            1,
            1.75,
            82.2,
            "ManualOverrideAudit_WorkshopLab_reconcile_count_Evt045"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_gov_id_fallback_046",
            "gov_id_fallback_careerexpo",
            "TX_PESSIMISTIC_MANUALOVERRIDEAUDIT",
            "DataScienceClub_ManualOverrideAudit",
            41,
            2,
            1.9,
            94.7,
            "ManualOverrideAudit_CareerExpo_gov_id_fallback_Evt046"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_supervisor_pin_req_047",
            "supervisor_pin_req_alumnisummit",
            "INDEX_COVERED_MANUALOVERRIDEAUDIT",
            "AthleticsCouncil_ManualOverrideAudit",
            60,
            3,
            2.05,
            91.2,
            "ManualOverrideAudit_AlumniSummit_supervisor_pin_req_Evt047"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reason_code_log_048",
            "reason_code_log_founderpitch",
            "WS_FANOUT_SHARD_MANUALOVERRIDEAUDIT",
            "FinTechForum_ManualOverrideAudit",
            89,
            4,
            1.0,
            95.0,
            "ManualOverrideAudit_FounderPitch_reason_code_log_Evt048"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_dispute_snapshot_049",
            "dispute_snapshot_volunteerdrive",
            "BATCH_ASYNC_JOB_MANUALOVERRIDEAUDIT",
            "EntrepreneurCell_ManualOverrideAudit",
            148,
            5,
            1.15,
            91.2,
            "ManualOverrideAudit_VolunteerDrive_dispute_snapshot_Evt049"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reconcile_count_050",
            "reconcile_count_cluborientation",
            "SANDBOX_WEBHOOK_MANUALOVERRIDEAUDIT",
            "RoboticsSociety_ManualOverrideAudit",
            212,
            1,
            1.3,
            87.2,
            "ManualOverrideAudit_ClubOrientation_reconcile_count_Evt050"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_gov_id_fallback_051",
            "gov_id_fallback_certificationexam",
            "PDF_RENDER_POOL_MANUALOVERRIDEAUDIT",
            "DataScienceClub_ManualOverrideAudit",
            276,
            2,
            1.45,
            82.2,
            "ManualOverrideAudit_CertificationExam_gov_id_fallback_Evt051"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_supervisor_pin_req_052",
            "supervisor_pin_req_techsymposium",
            "TX_PESSIMISTIC_MANUALOVERRIDEAUDIT",
            "AthleticsCouncil_ManualOverrideAudit",
            65,
            3,
            1.6,
            94.7,
            "ManualOverrideAudit_TechSymposium_supervisor_pin_req_Evt052"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reason_code_log_053",
            "reason_code_log_culturalfest",
            "INDEX_COVERED_MANUALOVERRIDEAUDIT",
            "FinTechForum_ManualOverrideAudit",
            84,
            4,
            1.75,
            91.2,
            "ManualOverrideAudit_CulturalFest_reason_code_log_Evt053"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_dispute_snapshot_054",
            "dispute_snapshot_sportsleague",
            "WS_FANOUT_SHARD_MANUALOVERRIDEAUDIT",
            "EntrepreneurCell_ManualOverrideAudit",
            113,
            5,
            1.9,
            95.0,
            "ManualOverrideAudit_SportsLeague_dispute_snapshot_Evt054"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reconcile_count_055",
            "reconcile_count_researchcolloquium",
            "BATCH_ASYNC_JOB_MANUALOVERRIDEAUDIT",
            "RoboticsSociety_ManualOverrideAudit",
            172,
            1,
            2.05,
            91.2,
            "ManualOverrideAudit_ResearchColloquium_reconcile_count_Evt055"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_gov_id_fallback_056",
            "gov_id_fallback_opensourceday",
            "SANDBOX_WEBHOOK_MANUALOVERRIDEAUDIT",
            "DataScienceClub_ManualOverrideAudit",
            236,
            2,
            1.0,
            87.2,
            "ManualOverrideAudit_OpenSourceDay_gov_id_fallback_Evt056"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_supervisor_pin_req_057",
            "supervisor_pin_req_keynoteplenary",
            "PDF_RENDER_POOL_MANUALOVERRIDEAUDIT",
            "AthleticsCouncil_ManualOverrideAudit",
            300,
            3,
            1.15,
            82.2,
            "ManualOverrideAudit_KeynotePlenary_supervisor_pin_req_Evt057"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reason_code_log_058",
            "reason_code_log_paneldebate",
            "TX_PESSIMISTIC_MANUALOVERRIDEAUDIT",
            "FinTechForum_ManualOverrideAudit",
            89,
            4,
            1.3,
            94.7,
            "ManualOverrideAudit_PanelDebate_reason_code_log_Evt058"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_dispute_snapshot_059",
            "dispute_snapshot_campushackathon",
            "INDEX_COVERED_MANUALOVERRIDEAUDIT",
            "EntrepreneurCell_ManualOverrideAudit",
            108,
            5,
            1.45,
            91.2,
            "ManualOverrideAudit_CampusHackathon_dispute_snapshot_Evt059"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reconcile_count_060",
            "reconcile_count_workshoplab",
            "WS_FANOUT_SHARD_MANUALOVERRIDEAUDIT",
            "RoboticsSociety_ManualOverrideAudit",
            137,
            1,
            1.6,
            95.0,
            "ManualOverrideAudit_WorkshopLab_reconcile_count_Evt060"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_gov_id_fallback_061",
            "gov_id_fallback_careerexpo",
            "BATCH_ASYNC_JOB_MANUALOVERRIDEAUDIT",
            "DataScienceClub_ManualOverrideAudit",
            196,
            2,
            1.75,
            91.2,
            "ManualOverrideAudit_CareerExpo_gov_id_fallback_Evt061"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_supervisor_pin_req_062",
            "supervisor_pin_req_alumnisummit",
            "SANDBOX_WEBHOOK_MANUALOVERRIDEAUDIT",
            "AthleticsCouncil_ManualOverrideAudit",
            260,
            3,
            1.9,
            87.2,
            "ManualOverrideAudit_AlumniSummit_supervisor_pin_req_Evt062"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reason_code_log_063",
            "reason_code_log_founderpitch",
            "PDF_RENDER_POOL_MANUALOVERRIDEAUDIT",
            "FinTechForum_ManualOverrideAudit",
            240,
            4,
            2.05,
            82.2,
            "ManualOverrideAudit_FounderPitch_reason_code_log_Evt063"
        ));
        return entries;
    }

    private static List<ManualOverrideAuditPolicyRule> loadStageDeltaPolicies() {
        List<ManualOverrideAuditPolicyRule> entries = new ArrayList<>(22);
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_dispute_snapshot_064",
            "dispute_snapshot_careerexpo",
            "INDEX_COVERED_MANUALOVERRIDEAUDIT",
            "CyberDefenseLab_ManualOverrideAudit",
            44,
            5,
            1.0,
            92.4,
            "ManualOverrideAudit_CareerExpo_dispute_snapshot_Evt064"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reconcile_count_065",
            "reconcile_count_alumnisummit",
            "WS_FANOUT_SHARD_MANUALOVERRIDEAUDIT",
            "DebateUnion_ManualOverrideAudit",
            73,
            1,
            1.15,
            89.0,
            "ManualOverrideAudit_AlumniSummit_reconcile_count_Evt065"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_gov_id_fallback_066",
            "gov_id_fallback_founderpitch",
            "BATCH_ASYNC_JOB_MANUALOVERRIDEAUDIT",
            "DesignCollective_ManualOverrideAudit",
            132,
            2,
            1.3,
            92.4,
            "ManualOverrideAudit_FounderPitch_gov_id_fallback_Evt066"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_supervisor_pin_req_067",
            "supervisor_pin_req_volunteerdrive",
            "SANDBOX_WEBHOOK_MANUALOVERRIDEAUDIT",
            "CloudNativeChapter_ManualOverrideAudit",
            196,
            3,
            1.45,
            88.4,
            "ManualOverrideAudit_VolunteerDrive_supervisor_pin_req_Evt067"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reason_code_log_068",
            "reason_code_log_cluborientation",
            "PDF_RENDER_POOL_MANUALOVERRIDEAUDIT",
            "EngineeringGuild_ManualOverrideAudit",
            260,
            4,
            1.6,
            83.4,
            "ManualOverrideAudit_ClubOrientation_reason_code_log_Evt068"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_dispute_snapshot_069",
            "dispute_snapshot_certificationexam",
            "TX_PESSIMISTIC_MANUALOVERRIDEAUDIT",
            "CyberDefenseLab_ManualOverrideAudit",
            49,
            5,
            1.75,
            95.9,
            "ManualOverrideAudit_CertificationExam_dispute_snapshot_Evt069"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reconcile_count_070",
            "reconcile_count_techsymposium",
            "INDEX_COVERED_MANUALOVERRIDEAUDIT",
            "DebateUnion_ManualOverrideAudit",
            68,
            1,
            1.9,
            92.4,
            "ManualOverrideAudit_TechSymposium_reconcile_count_Evt070"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_gov_id_fallback_071",
            "gov_id_fallback_culturalfest",
            "WS_FANOUT_SHARD_MANUALOVERRIDEAUDIT",
            "DesignCollective_ManualOverrideAudit",
            97,
            2,
            2.05,
            89.0,
            "ManualOverrideAudit_CulturalFest_gov_id_fallback_Evt071"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_supervisor_pin_req_072",
            "supervisor_pin_req_sportsleague",
            "BATCH_ASYNC_JOB_MANUALOVERRIDEAUDIT",
            "CloudNativeChapter_ManualOverrideAudit",
            156,
            3,
            1.0,
            92.4,
            "ManualOverrideAudit_SportsLeague_supervisor_pin_req_Evt072"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reason_code_log_073",
            "reason_code_log_researchcolloquium",
            "SANDBOX_WEBHOOK_MANUALOVERRIDEAUDIT",
            "EngineeringGuild_ManualOverrideAudit",
            220,
            4,
            1.15,
            88.4,
            "ManualOverrideAudit_ResearchColloquium_reason_code_log_Evt073"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_dispute_snapshot_074",
            "dispute_snapshot_opensourceday",
            "PDF_RENDER_POOL_MANUALOVERRIDEAUDIT",
            "CyberDefenseLab_ManualOverrideAudit",
            284,
            5,
            1.3,
            83.4,
            "ManualOverrideAudit_OpenSourceDay_dispute_snapshot_Evt074"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reconcile_count_075",
            "reconcile_count_keynoteplenary",
            "TX_PESSIMISTIC_MANUALOVERRIDEAUDIT",
            "DebateUnion_ManualOverrideAudit",
            73,
            1,
            1.45,
            95.9,
            "ManualOverrideAudit_KeynotePlenary_reconcile_count_Evt075"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_gov_id_fallback_076",
            "gov_id_fallback_paneldebate",
            "INDEX_COVERED_MANUALOVERRIDEAUDIT",
            "DesignCollective_ManualOverrideAudit",
            92,
            2,
            1.6,
            92.4,
            "ManualOverrideAudit_PanelDebate_gov_id_fallback_Evt076"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_supervisor_pin_req_077",
            "supervisor_pin_req_campushackathon",
            "WS_FANOUT_SHARD_MANUALOVERRIDEAUDIT",
            "CloudNativeChapter_ManualOverrideAudit",
            121,
            3,
            1.75,
            89.0,
            "ManualOverrideAudit_CampusHackathon_supervisor_pin_req_Evt077"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reason_code_log_078",
            "reason_code_log_workshoplab",
            "BATCH_ASYNC_JOB_MANUALOVERRIDEAUDIT",
            "EngineeringGuild_ManualOverrideAudit",
            180,
            4,
            1.9,
            92.4,
            "ManualOverrideAudit_WorkshopLab_reason_code_log_Evt078"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_dispute_snapshot_079",
            "dispute_snapshot_careerexpo",
            "SANDBOX_WEBHOOK_MANUALOVERRIDEAUDIT",
            "CyberDefenseLab_ManualOverrideAudit",
            244,
            5,
            2.05,
            88.4,
            "ManualOverrideAudit_CareerExpo_dispute_snapshot_Evt079"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reconcile_count_080",
            "reconcile_count_alumnisummit",
            "PDF_RENDER_POOL_MANUALOVERRIDEAUDIT",
            "DebateUnion_ManualOverrideAudit",
            308,
            1,
            1.0,
            83.4,
            "ManualOverrideAudit_AlumniSummit_reconcile_count_Evt080"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_gov_id_fallback_081",
            "gov_id_fallback_founderpitch",
            "TX_PESSIMISTIC_MANUALOVERRIDEAUDIT",
            "DesignCollective_ManualOverrideAudit",
            97,
            2,
            1.15,
            95.9,
            "ManualOverrideAudit_FounderPitch_gov_id_fallback_Evt081"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_supervisor_pin_req_082",
            "supervisor_pin_req_volunteerdrive",
            "INDEX_COVERED_MANUALOVERRIDEAUDIT",
            "CloudNativeChapter_ManualOverrideAudit",
            116,
            3,
            1.3,
            92.4,
            "ManualOverrideAudit_VolunteerDrive_supervisor_pin_req_Evt082"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reason_code_log_083",
            "reason_code_log_cluborientation",
            "WS_FANOUT_SHARD_MANUALOVERRIDEAUDIT",
            "EngineeringGuild_ManualOverrideAudit",
            145,
            4,
            1.45,
            89.0,
            "ManualOverrideAudit_ClubOrientation_reason_code_log_Evt083"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_dispute_snapshot_084",
            "dispute_snapshot_certificationexam",
            "BATCH_ASYNC_JOB_MANUALOVERRIDEAUDIT",
            "CyberDefenseLab_ManualOverrideAudit",
            120,
            5,
            1.6,
            92.4,
            "ManualOverrideAudit_CertificationExam_dispute_snapshot_Evt084"
        ));
        return entries;
    }

    private static List<ManualOverrideAuditPolicyRule> loadStageEpsilonPolicies() {
        List<ManualOverrideAuditPolicyRule> entries = new ArrayList<>(22);
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reconcile_count_085",
            "reconcile_count_volunteerdrive",
            "PDF_RENDER_POOL_MANUALOVERRIDEAUDIT",
            "DataScienceClub_ManualOverrideAudit",
            244,
            1,
            1.75,
            84.6,
            "ManualOverrideAudit_VolunteerDrive_reconcile_count_Evt085"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_gov_id_fallback_086",
            "gov_id_fallback_cluborientation",
            "TX_PESSIMISTIC_MANUALOVERRIDEAUDIT",
            "AthleticsCouncil_ManualOverrideAudit",
            33,
            2,
            1.9,
            97.0,
            "ManualOverrideAudit_ClubOrientation_gov_id_fallback_Evt086"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_supervisor_pin_req_087",
            "supervisor_pin_req_certificationexam",
            "INDEX_COVERED_MANUALOVERRIDEAUDIT",
            "FinTechForum_ManualOverrideAudit",
            52,
            3,
            2.05,
            93.6,
            "ManualOverrideAudit_CertificationExam_supervisor_pin_req_Evt087"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reason_code_log_088",
            "reason_code_log_techsymposium",
            "WS_FANOUT_SHARD_MANUALOVERRIDEAUDIT",
            "EntrepreneurCell_ManualOverrideAudit",
            81,
            4,
            1.0,
            90.2,
            "ManualOverrideAudit_TechSymposium_reason_code_log_Evt088"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_dispute_snapshot_089",
            "dispute_snapshot_culturalfest",
            "BATCH_ASYNC_JOB_MANUALOVERRIDEAUDIT",
            "RoboticsSociety_ManualOverrideAudit",
            140,
            5,
            1.15,
            86.4,
            "ManualOverrideAudit_CulturalFest_dispute_snapshot_Evt089"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reconcile_count_090",
            "reconcile_count_sportsleague",
            "SANDBOX_WEBHOOK_MANUALOVERRIDEAUDIT",
            "DataScienceClub_ManualOverrideAudit",
            204,
            1,
            1.3,
            89.6,
            "ManualOverrideAudit_SportsLeague_reconcile_count_Evt090"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_gov_id_fallback_091",
            "gov_id_fallback_researchcolloquium",
            "PDF_RENDER_POOL_MANUALOVERRIDEAUDIT",
            "AthleticsCouncil_ManualOverrideAudit",
            268,
            2,
            1.45,
            84.6,
            "ManualOverrideAudit_ResearchColloquium_gov_id_fallback_Evt091"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_supervisor_pin_req_092",
            "supervisor_pin_req_opensourceday",
            "TX_PESSIMISTIC_MANUALOVERRIDEAUDIT",
            "FinTechForum_ManualOverrideAudit",
            57,
            3,
            1.6,
            97.0,
            "ManualOverrideAudit_OpenSourceDay_supervisor_pin_req_Evt092"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reason_code_log_093",
            "reason_code_log_keynoteplenary",
            "INDEX_COVERED_MANUALOVERRIDEAUDIT",
            "EntrepreneurCell_ManualOverrideAudit",
            76,
            4,
            1.75,
            93.6,
            "ManualOverrideAudit_KeynotePlenary_reason_code_log_Evt093"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_dispute_snapshot_094",
            "dispute_snapshot_paneldebate",
            "WS_FANOUT_SHARD_MANUALOVERRIDEAUDIT",
            "RoboticsSociety_ManualOverrideAudit",
            105,
            5,
            1.9,
            90.2,
            "ManualOverrideAudit_PanelDebate_dispute_snapshot_Evt094"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reconcile_count_095",
            "reconcile_count_campushackathon",
            "BATCH_ASYNC_JOB_MANUALOVERRIDEAUDIT",
            "DataScienceClub_ManualOverrideAudit",
            164,
            1,
            2.05,
            86.4,
            "ManualOverrideAudit_CampusHackathon_reconcile_count_Evt095"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_gov_id_fallback_096",
            "gov_id_fallback_workshoplab",
            "SANDBOX_WEBHOOK_MANUALOVERRIDEAUDIT",
            "AthleticsCouncil_ManualOverrideAudit",
            228,
            2,
            1.0,
            89.6,
            "ManualOverrideAudit_WorkshopLab_gov_id_fallback_Evt096"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_supervisor_pin_req_097",
            "supervisor_pin_req_careerexpo",
            "PDF_RENDER_POOL_MANUALOVERRIDEAUDIT",
            "FinTechForum_ManualOverrideAudit",
            292,
            3,
            1.15,
            84.6,
            "ManualOverrideAudit_CareerExpo_supervisor_pin_req_Evt097"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reason_code_log_098",
            "reason_code_log_alumnisummit",
            "TX_PESSIMISTIC_MANUALOVERRIDEAUDIT",
            "EntrepreneurCell_ManualOverrideAudit",
            81,
            4,
            1.3,
            97.0,
            "ManualOverrideAudit_AlumniSummit_reason_code_log_Evt098"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_dispute_snapshot_099",
            "dispute_snapshot_founderpitch",
            "INDEX_COVERED_MANUALOVERRIDEAUDIT",
            "RoboticsSociety_ManualOverrideAudit",
            100,
            5,
            1.45,
            93.6,
            "ManualOverrideAudit_FounderPitch_dispute_snapshot_Evt099"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reconcile_count_100",
            "reconcile_count_volunteerdrive",
            "WS_FANOUT_SHARD_MANUALOVERRIDEAUDIT",
            "DataScienceClub_ManualOverrideAudit",
            129,
            1,
            1.6,
            90.2,
            "ManualOverrideAudit_VolunteerDrive_reconcile_count_Evt100"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_gov_id_fallback_101",
            "gov_id_fallback_cluborientation",
            "BATCH_ASYNC_JOB_MANUALOVERRIDEAUDIT",
            "AthleticsCouncil_ManualOverrideAudit",
            188,
            2,
            1.75,
            86.4,
            "ManualOverrideAudit_ClubOrientation_gov_id_fallback_Evt101"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_supervisor_pin_req_102",
            "supervisor_pin_req_certificationexam",
            "SANDBOX_WEBHOOK_MANUALOVERRIDEAUDIT",
            "FinTechForum_ManualOverrideAudit",
            252,
            3,
            1.9,
            89.6,
            "ManualOverrideAudit_CertificationExam_supervisor_pin_req_Evt102"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reason_code_log_103",
            "reason_code_log_techsymposium",
            "PDF_RENDER_POOL_MANUALOVERRIDEAUDIT",
            "EntrepreneurCell_ManualOverrideAudit",
            316,
            4,
            2.05,
            84.6,
            "ManualOverrideAudit_TechSymposium_reason_code_log_Evt103"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_dispute_snapshot_104",
            "dispute_snapshot_culturalfest",
            "TX_PESSIMISTIC_MANUALOVERRIDEAUDIT",
            "RoboticsSociety_ManualOverrideAudit",
            105,
            5,
            1.0,
            97.0,
            "ManualOverrideAudit_CulturalFest_dispute_snapshot_Evt104"
        ));
        entries.add(new ManualOverrideAuditPolicyRule(
            "es_manual_override_audit_reconcile_count_105",
            "reconcile_count_sportsleague",
            "INDEX_COVERED_MANUALOVERRIDEAUDIT",
            "DataScienceClub_ManualOverrideAudit",
            40,
            1,
            1.15,
            93.6,
            "ManualOverrideAudit_SportsLeague_reconcile_count_Evt105"
        ));
        return entries;
    }

    public double computeManualOverrideAuditGovIdFallbackSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ManualOverrideAudit.gov_id_fallback");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeManualOverrideAuditSupervisorPinReqSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ManualOverrideAudit.supervisor_pin_req");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeManualOverrideAuditReasonCodeLogSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ManualOverrideAudit.reason_code_log");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeManualOverrideAuditDisputeSnapshotSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ManualOverrideAudit.dispute_snapshot");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeManualOverrideAuditReconcileCountSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ManualOverrideAudit.reconcile_count");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
