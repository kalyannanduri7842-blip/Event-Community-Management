package com.eventsphere.domain.platformgovernance;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class PayoutReconAuditDomainService {

    public record PayoutReconAuditPolicyRule(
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

    public record PayoutReconAuditAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<PayoutReconAuditPolicyRule> violations
    ) {}

    private final Map<String, PayoutReconAuditPolicyRule> policyCatalog = new LinkedHashMap<>();

    public PayoutReconAuditDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<PayoutReconAuditPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public PayoutReconAuditAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<PayoutReconAuditPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new PayoutReconAuditAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<PayoutReconAuditPolicyRule> loadStageAlphaPolicies() {
        List<PayoutReconAuditPolicyRule> entries = new ArrayList<>(22);
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_gateway_settlement_001",
            "gateway_settlement_techsymposium",
            "INDEX_COVERED_PAYOUTRECONAUDIT",
            "RoboticsSociety_PayoutReconAudit",
            44,
            2,
            1.15,
            96.0,
            "PayoutReconAudit_TechSymposium_gateway_settlement_Evt001"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_orphan_webhook_002",
            "orphan_webhook_culturalfest",
            "WS_FANOUT_SHARD_PAYOUTRECONAUDIT",
            "DataScienceClub_PayoutReconAudit",
            73,
            3,
            1.3,
            92.6,
            "PayoutReconAudit_CulturalFest_orphan_webhook_Evt002"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_refund_variance_003",
            "refund_variance_sportsleague",
            "BATCH_ASYNC_JOB_PAYOUTRECONAUDIT",
            "AthleticsCouncil_PayoutReconAudit",
            132,
            4,
            1.45,
            88.8,
            "PayoutReconAudit_SportsLeague_refund_variance_Evt003"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_ledger_zero_sum_004",
            "ledger_zero_sum_researchcolloquium",
            "SANDBOX_WEBHOOK_PAYOUTRECONAUDIT",
            "FinTechForum_PayoutReconAudit",
            196,
            5,
            1.6,
            84.8,
            "PayoutReconAudit_ResearchColloquium_ledger_zero_sum_Evt004"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_tax_summary_gst_005",
            "tax_summary_gst_opensourceday",
            "PDF_RENDER_POOL_PAYOUTRECONAUDIT",
            "EntrepreneurCell_PayoutReconAudit",
            260,
            1,
            1.75,
            79.8,
            "PayoutReconAudit_OpenSourceDay_tax_summary_gst_Evt005"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_gateway_settlement_006",
            "gateway_settlement_keynoteplenary",
            "TX_PESSIMISTIC_PAYOUTRECONAUDIT",
            "RoboticsSociety_PayoutReconAudit",
            49,
            2,
            1.9,
            97.0,
            "PayoutReconAudit_KeynotePlenary_gateway_settlement_Evt006"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_orphan_webhook_007",
            "orphan_webhook_paneldebate",
            "INDEX_COVERED_PAYOUTRECONAUDIT",
            "DataScienceClub_PayoutReconAudit",
            68,
            3,
            2.05,
            96.0,
            "PayoutReconAudit_PanelDebate_orphan_webhook_Evt007"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_refund_variance_008",
            "refund_variance_campushackathon",
            "WS_FANOUT_SHARD_PAYOUTRECONAUDIT",
            "AthleticsCouncil_PayoutReconAudit",
            97,
            4,
            1.0,
            92.6,
            "PayoutReconAudit_CampusHackathon_refund_variance_Evt008"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_ledger_zero_sum_009",
            "ledger_zero_sum_workshoplab",
            "BATCH_ASYNC_JOB_PAYOUTRECONAUDIT",
            "FinTechForum_PayoutReconAudit",
            156,
            5,
            1.15,
            88.8,
            "PayoutReconAudit_WorkshopLab_ledger_zero_sum_Evt009"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_tax_summary_gst_010",
            "tax_summary_gst_careerexpo",
            "SANDBOX_WEBHOOK_PAYOUTRECONAUDIT",
            "EntrepreneurCell_PayoutReconAudit",
            220,
            1,
            1.3,
            84.8,
            "PayoutReconAudit_CareerExpo_tax_summary_gst_Evt010"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_gateway_settlement_011",
            "gateway_settlement_alumnisummit",
            "PDF_RENDER_POOL_PAYOUTRECONAUDIT",
            "RoboticsSociety_PayoutReconAudit",
            284,
            2,
            1.45,
            79.8,
            "PayoutReconAudit_AlumniSummit_gateway_settlement_Evt011"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_orphan_webhook_012",
            "orphan_webhook_founderpitch",
            "TX_PESSIMISTIC_PAYOUTRECONAUDIT",
            "DataScienceClub_PayoutReconAudit",
            73,
            3,
            1.6,
            97.0,
            "PayoutReconAudit_FounderPitch_orphan_webhook_Evt012"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_refund_variance_013",
            "refund_variance_volunteerdrive",
            "INDEX_COVERED_PAYOUTRECONAUDIT",
            "AthleticsCouncil_PayoutReconAudit",
            92,
            4,
            1.75,
            96.0,
            "PayoutReconAudit_VolunteerDrive_refund_variance_Evt013"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_ledger_zero_sum_014",
            "ledger_zero_sum_cluborientation",
            "WS_FANOUT_SHARD_PAYOUTRECONAUDIT",
            "FinTechForum_PayoutReconAudit",
            121,
            5,
            1.9,
            92.6,
            "PayoutReconAudit_ClubOrientation_ledger_zero_sum_Evt014"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_tax_summary_gst_015",
            "tax_summary_gst_certificationexam",
            "BATCH_ASYNC_JOB_PAYOUTRECONAUDIT",
            "EntrepreneurCell_PayoutReconAudit",
            180,
            1,
            2.05,
            88.8,
            "PayoutReconAudit_CertificationExam_tax_summary_gst_Evt015"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_gateway_settlement_016",
            "gateway_settlement_techsymposium",
            "SANDBOX_WEBHOOK_PAYOUTRECONAUDIT",
            "RoboticsSociety_PayoutReconAudit",
            244,
            2,
            1.0,
            84.8,
            "PayoutReconAudit_TechSymposium_gateway_settlement_Evt016"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_orphan_webhook_017",
            "orphan_webhook_culturalfest",
            "PDF_RENDER_POOL_PAYOUTRECONAUDIT",
            "DataScienceClub_PayoutReconAudit",
            308,
            3,
            1.15,
            79.8,
            "PayoutReconAudit_CulturalFest_orphan_webhook_Evt017"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_refund_variance_018",
            "refund_variance_sportsleague",
            "TX_PESSIMISTIC_PAYOUTRECONAUDIT",
            "AthleticsCouncil_PayoutReconAudit",
            97,
            4,
            1.3,
            97.0,
            "PayoutReconAudit_SportsLeague_refund_variance_Evt018"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_ledger_zero_sum_019",
            "ledger_zero_sum_researchcolloquium",
            "INDEX_COVERED_PAYOUTRECONAUDIT",
            "FinTechForum_PayoutReconAudit",
            116,
            5,
            1.45,
            96.0,
            "PayoutReconAudit_ResearchColloquium_ledger_zero_sum_Evt019"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_tax_summary_gst_020",
            "tax_summary_gst_opensourceday",
            "WS_FANOUT_SHARD_PAYOUTRECONAUDIT",
            "EntrepreneurCell_PayoutReconAudit",
            145,
            1,
            1.6,
            92.6,
            "PayoutReconAudit_OpenSourceDay_tax_summary_gst_Evt020"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_gateway_settlement_021",
            "gateway_settlement_keynoteplenary",
            "BATCH_ASYNC_JOB_PAYOUTRECONAUDIT",
            "RoboticsSociety_PayoutReconAudit",
            120,
            2,
            1.75,
            88.8,
            "PayoutReconAudit_KeynotePlenary_gateway_settlement_Evt021"
        ));
        return entries;
    }

    private static List<PayoutReconAuditPolicyRule> loadStageBetaPolicies() {
        List<PayoutReconAuditPolicyRule> entries = new ArrayList<>(22);
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_orphan_webhook_022",
            "orphan_webhook_researchcolloquium",
            "PDF_RENDER_POOL_PAYOUTRECONAUDIT",
            "DesignCollective_PayoutReconAudit",
            244,
            3,
            1.9,
            81.0,
            "PayoutReconAudit_ResearchColloquium_orphan_webhook_Evt022"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_refund_variance_023",
            "refund_variance_opensourceday",
            "TX_PESSIMISTIC_PAYOUTRECONAUDIT",
            "CloudNativeChapter_PayoutReconAudit",
            33,
            4,
            2.05,
            93.5,
            "PayoutReconAudit_OpenSourceDay_refund_variance_Evt023"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_ledger_zero_sum_024",
            "ledger_zero_sum_keynoteplenary",
            "INDEX_COVERED_PAYOUTRECONAUDIT",
            "EngineeringGuild_PayoutReconAudit",
            52,
            5,
            1.0,
            97.0,
            "PayoutReconAudit_KeynotePlenary_ledger_zero_sum_Evt024"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_tax_summary_gst_025",
            "tax_summary_gst_paneldebate",
            "WS_FANOUT_SHARD_PAYOUTRECONAUDIT",
            "CyberDefenseLab_PayoutReconAudit",
            81,
            1,
            1.15,
            93.8,
            "PayoutReconAudit_PanelDebate_tax_summary_gst_Evt025"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_gateway_settlement_026",
            "gateway_settlement_campushackathon",
            "BATCH_ASYNC_JOB_PAYOUTRECONAUDIT",
            "DebateUnion_PayoutReconAudit",
            140,
            2,
            1.3,
            90.0,
            "PayoutReconAudit_CampusHackathon_gateway_settlement_Evt026"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_orphan_webhook_027",
            "orphan_webhook_workshoplab",
            "SANDBOX_WEBHOOK_PAYOUTRECONAUDIT",
            "DesignCollective_PayoutReconAudit",
            204,
            3,
            1.45,
            86.0,
            "PayoutReconAudit_WorkshopLab_orphan_webhook_Evt027"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_refund_variance_028",
            "refund_variance_careerexpo",
            "PDF_RENDER_POOL_PAYOUTRECONAUDIT",
            "CloudNativeChapter_PayoutReconAudit",
            268,
            4,
            1.6,
            81.0,
            "PayoutReconAudit_CareerExpo_refund_variance_Evt028"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_ledger_zero_sum_029",
            "ledger_zero_sum_alumnisummit",
            "TX_PESSIMISTIC_PAYOUTRECONAUDIT",
            "EngineeringGuild_PayoutReconAudit",
            57,
            5,
            1.75,
            93.5,
            "PayoutReconAudit_AlumniSummit_ledger_zero_sum_Evt029"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_tax_summary_gst_030",
            "tax_summary_gst_founderpitch",
            "INDEX_COVERED_PAYOUTRECONAUDIT",
            "CyberDefenseLab_PayoutReconAudit",
            76,
            1,
            1.9,
            97.0,
            "PayoutReconAudit_FounderPitch_tax_summary_gst_Evt030"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_gateway_settlement_031",
            "gateway_settlement_volunteerdrive",
            "WS_FANOUT_SHARD_PAYOUTRECONAUDIT",
            "DebateUnion_PayoutReconAudit",
            105,
            2,
            2.05,
            93.8,
            "PayoutReconAudit_VolunteerDrive_gateway_settlement_Evt031"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_orphan_webhook_032",
            "orphan_webhook_cluborientation",
            "BATCH_ASYNC_JOB_PAYOUTRECONAUDIT",
            "DesignCollective_PayoutReconAudit",
            164,
            3,
            1.0,
            90.0,
            "PayoutReconAudit_ClubOrientation_orphan_webhook_Evt032"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_refund_variance_033",
            "refund_variance_certificationexam",
            "SANDBOX_WEBHOOK_PAYOUTRECONAUDIT",
            "CloudNativeChapter_PayoutReconAudit",
            228,
            4,
            1.15,
            86.0,
            "PayoutReconAudit_CertificationExam_refund_variance_Evt033"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_ledger_zero_sum_034",
            "ledger_zero_sum_techsymposium",
            "PDF_RENDER_POOL_PAYOUTRECONAUDIT",
            "EngineeringGuild_PayoutReconAudit",
            292,
            5,
            1.3,
            81.0,
            "PayoutReconAudit_TechSymposium_ledger_zero_sum_Evt034"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_tax_summary_gst_035",
            "tax_summary_gst_culturalfest",
            "TX_PESSIMISTIC_PAYOUTRECONAUDIT",
            "CyberDefenseLab_PayoutReconAudit",
            81,
            1,
            1.45,
            93.5,
            "PayoutReconAudit_CulturalFest_tax_summary_gst_Evt035"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_gateway_settlement_036",
            "gateway_settlement_sportsleague",
            "INDEX_COVERED_PAYOUTRECONAUDIT",
            "DebateUnion_PayoutReconAudit",
            100,
            2,
            1.6,
            97.0,
            "PayoutReconAudit_SportsLeague_gateway_settlement_Evt036"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_orphan_webhook_037",
            "orphan_webhook_researchcolloquium",
            "WS_FANOUT_SHARD_PAYOUTRECONAUDIT",
            "DesignCollective_PayoutReconAudit",
            129,
            3,
            1.75,
            93.8,
            "PayoutReconAudit_ResearchColloquium_orphan_webhook_Evt037"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_refund_variance_038",
            "refund_variance_opensourceday",
            "BATCH_ASYNC_JOB_PAYOUTRECONAUDIT",
            "CloudNativeChapter_PayoutReconAudit",
            188,
            4,
            1.9,
            90.0,
            "PayoutReconAudit_OpenSourceDay_refund_variance_Evt038"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_ledger_zero_sum_039",
            "ledger_zero_sum_keynoteplenary",
            "SANDBOX_WEBHOOK_PAYOUTRECONAUDIT",
            "EngineeringGuild_PayoutReconAudit",
            252,
            5,
            2.05,
            86.0,
            "PayoutReconAudit_KeynotePlenary_ledger_zero_sum_Evt039"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_tax_summary_gst_040",
            "tax_summary_gst_paneldebate",
            "PDF_RENDER_POOL_PAYOUTRECONAUDIT",
            "CyberDefenseLab_PayoutReconAudit",
            316,
            1,
            1.0,
            81.0,
            "PayoutReconAudit_PanelDebate_tax_summary_gst_Evt040"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_gateway_settlement_041",
            "gateway_settlement_campushackathon",
            "TX_PESSIMISTIC_PAYOUTRECONAUDIT",
            "DebateUnion_PayoutReconAudit",
            105,
            2,
            1.15,
            93.5,
            "PayoutReconAudit_CampusHackathon_gateway_settlement_Evt041"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_orphan_webhook_042",
            "orphan_webhook_workshoplab",
            "INDEX_COVERED_PAYOUTRECONAUDIT",
            "DesignCollective_PayoutReconAudit",
            40,
            3,
            1.3,
            97.0,
            "PayoutReconAudit_WorkshopLab_orphan_webhook_Evt042"
        ));
        return entries;
    }

    private static List<PayoutReconAuditPolicyRule> loadStageGammaPolicies() {
        List<PayoutReconAuditPolicyRule> entries = new ArrayList<>(22);
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_refund_variance_043",
            "refund_variance_paneldebate",
            "BATCH_ASYNC_JOB_PAYOUTRECONAUDIT",
            "FinTechForum_PayoutReconAudit",
            124,
            4,
            1.45,
            91.2,
            "PayoutReconAudit_PanelDebate_refund_variance_Evt043"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_ledger_zero_sum_044",
            "ledger_zero_sum_campushackathon",
            "SANDBOX_WEBHOOK_PAYOUTRECONAUDIT",
            "EntrepreneurCell_PayoutReconAudit",
            188,
            5,
            1.6,
            87.2,
            "PayoutReconAudit_CampusHackathon_ledger_zero_sum_Evt044"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_tax_summary_gst_045",
            "tax_summary_gst_workshoplab",
            "PDF_RENDER_POOL_PAYOUTRECONAUDIT",
            "RoboticsSociety_PayoutReconAudit",
            252,
            1,
            1.75,
            82.2,
            "PayoutReconAudit_WorkshopLab_tax_summary_gst_Evt045"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_gateway_settlement_046",
            "gateway_settlement_careerexpo",
            "TX_PESSIMISTIC_PAYOUTRECONAUDIT",
            "DataScienceClub_PayoutReconAudit",
            41,
            2,
            1.9,
            94.7,
            "PayoutReconAudit_CareerExpo_gateway_settlement_Evt046"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_orphan_webhook_047",
            "orphan_webhook_alumnisummit",
            "INDEX_COVERED_PAYOUTRECONAUDIT",
            "AthleticsCouncil_PayoutReconAudit",
            60,
            3,
            2.05,
            91.2,
            "PayoutReconAudit_AlumniSummit_orphan_webhook_Evt047"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_refund_variance_048",
            "refund_variance_founderpitch",
            "WS_FANOUT_SHARD_PAYOUTRECONAUDIT",
            "FinTechForum_PayoutReconAudit",
            89,
            4,
            1.0,
            95.0,
            "PayoutReconAudit_FounderPitch_refund_variance_Evt048"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_ledger_zero_sum_049",
            "ledger_zero_sum_volunteerdrive",
            "BATCH_ASYNC_JOB_PAYOUTRECONAUDIT",
            "EntrepreneurCell_PayoutReconAudit",
            148,
            5,
            1.15,
            91.2,
            "PayoutReconAudit_VolunteerDrive_ledger_zero_sum_Evt049"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_tax_summary_gst_050",
            "tax_summary_gst_cluborientation",
            "SANDBOX_WEBHOOK_PAYOUTRECONAUDIT",
            "RoboticsSociety_PayoutReconAudit",
            212,
            1,
            1.3,
            87.2,
            "PayoutReconAudit_ClubOrientation_tax_summary_gst_Evt050"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_gateway_settlement_051",
            "gateway_settlement_certificationexam",
            "PDF_RENDER_POOL_PAYOUTRECONAUDIT",
            "DataScienceClub_PayoutReconAudit",
            276,
            2,
            1.45,
            82.2,
            "PayoutReconAudit_CertificationExam_gateway_settlement_Evt051"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_orphan_webhook_052",
            "orphan_webhook_techsymposium",
            "TX_PESSIMISTIC_PAYOUTRECONAUDIT",
            "AthleticsCouncil_PayoutReconAudit",
            65,
            3,
            1.6,
            94.7,
            "PayoutReconAudit_TechSymposium_orphan_webhook_Evt052"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_refund_variance_053",
            "refund_variance_culturalfest",
            "INDEX_COVERED_PAYOUTRECONAUDIT",
            "FinTechForum_PayoutReconAudit",
            84,
            4,
            1.75,
            91.2,
            "PayoutReconAudit_CulturalFest_refund_variance_Evt053"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_ledger_zero_sum_054",
            "ledger_zero_sum_sportsleague",
            "WS_FANOUT_SHARD_PAYOUTRECONAUDIT",
            "EntrepreneurCell_PayoutReconAudit",
            113,
            5,
            1.9,
            95.0,
            "PayoutReconAudit_SportsLeague_ledger_zero_sum_Evt054"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_tax_summary_gst_055",
            "tax_summary_gst_researchcolloquium",
            "BATCH_ASYNC_JOB_PAYOUTRECONAUDIT",
            "RoboticsSociety_PayoutReconAudit",
            172,
            1,
            2.05,
            91.2,
            "PayoutReconAudit_ResearchColloquium_tax_summary_gst_Evt055"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_gateway_settlement_056",
            "gateway_settlement_opensourceday",
            "SANDBOX_WEBHOOK_PAYOUTRECONAUDIT",
            "DataScienceClub_PayoutReconAudit",
            236,
            2,
            1.0,
            87.2,
            "PayoutReconAudit_OpenSourceDay_gateway_settlement_Evt056"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_orphan_webhook_057",
            "orphan_webhook_keynoteplenary",
            "PDF_RENDER_POOL_PAYOUTRECONAUDIT",
            "AthleticsCouncil_PayoutReconAudit",
            300,
            3,
            1.15,
            82.2,
            "PayoutReconAudit_KeynotePlenary_orphan_webhook_Evt057"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_refund_variance_058",
            "refund_variance_paneldebate",
            "TX_PESSIMISTIC_PAYOUTRECONAUDIT",
            "FinTechForum_PayoutReconAudit",
            89,
            4,
            1.3,
            94.7,
            "PayoutReconAudit_PanelDebate_refund_variance_Evt058"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_ledger_zero_sum_059",
            "ledger_zero_sum_campushackathon",
            "INDEX_COVERED_PAYOUTRECONAUDIT",
            "EntrepreneurCell_PayoutReconAudit",
            108,
            5,
            1.45,
            91.2,
            "PayoutReconAudit_CampusHackathon_ledger_zero_sum_Evt059"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_tax_summary_gst_060",
            "tax_summary_gst_workshoplab",
            "WS_FANOUT_SHARD_PAYOUTRECONAUDIT",
            "RoboticsSociety_PayoutReconAudit",
            137,
            1,
            1.6,
            95.0,
            "PayoutReconAudit_WorkshopLab_tax_summary_gst_Evt060"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_gateway_settlement_061",
            "gateway_settlement_careerexpo",
            "BATCH_ASYNC_JOB_PAYOUTRECONAUDIT",
            "DataScienceClub_PayoutReconAudit",
            196,
            2,
            1.75,
            91.2,
            "PayoutReconAudit_CareerExpo_gateway_settlement_Evt061"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_orphan_webhook_062",
            "orphan_webhook_alumnisummit",
            "SANDBOX_WEBHOOK_PAYOUTRECONAUDIT",
            "AthleticsCouncil_PayoutReconAudit",
            260,
            3,
            1.9,
            87.2,
            "PayoutReconAudit_AlumniSummit_orphan_webhook_Evt062"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_refund_variance_063",
            "refund_variance_founderpitch",
            "PDF_RENDER_POOL_PAYOUTRECONAUDIT",
            "FinTechForum_PayoutReconAudit",
            240,
            4,
            2.05,
            82.2,
            "PayoutReconAudit_FounderPitch_refund_variance_Evt063"
        ));
        return entries;
    }

    private static List<PayoutReconAuditPolicyRule> loadStageDeltaPolicies() {
        List<PayoutReconAuditPolicyRule> entries = new ArrayList<>(22);
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_ledger_zero_sum_064",
            "ledger_zero_sum_careerexpo",
            "INDEX_COVERED_PAYOUTRECONAUDIT",
            "CyberDefenseLab_PayoutReconAudit",
            44,
            5,
            1.0,
            92.4,
            "PayoutReconAudit_CareerExpo_ledger_zero_sum_Evt064"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_tax_summary_gst_065",
            "tax_summary_gst_alumnisummit",
            "WS_FANOUT_SHARD_PAYOUTRECONAUDIT",
            "DebateUnion_PayoutReconAudit",
            73,
            1,
            1.15,
            89.0,
            "PayoutReconAudit_AlumniSummit_tax_summary_gst_Evt065"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_gateway_settlement_066",
            "gateway_settlement_founderpitch",
            "BATCH_ASYNC_JOB_PAYOUTRECONAUDIT",
            "DesignCollective_PayoutReconAudit",
            132,
            2,
            1.3,
            92.4,
            "PayoutReconAudit_FounderPitch_gateway_settlement_Evt066"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_orphan_webhook_067",
            "orphan_webhook_volunteerdrive",
            "SANDBOX_WEBHOOK_PAYOUTRECONAUDIT",
            "CloudNativeChapter_PayoutReconAudit",
            196,
            3,
            1.45,
            88.4,
            "PayoutReconAudit_VolunteerDrive_orphan_webhook_Evt067"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_refund_variance_068",
            "refund_variance_cluborientation",
            "PDF_RENDER_POOL_PAYOUTRECONAUDIT",
            "EngineeringGuild_PayoutReconAudit",
            260,
            4,
            1.6,
            83.4,
            "PayoutReconAudit_ClubOrientation_refund_variance_Evt068"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_ledger_zero_sum_069",
            "ledger_zero_sum_certificationexam",
            "TX_PESSIMISTIC_PAYOUTRECONAUDIT",
            "CyberDefenseLab_PayoutReconAudit",
            49,
            5,
            1.75,
            95.9,
            "PayoutReconAudit_CertificationExam_ledger_zero_sum_Evt069"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_tax_summary_gst_070",
            "tax_summary_gst_techsymposium",
            "INDEX_COVERED_PAYOUTRECONAUDIT",
            "DebateUnion_PayoutReconAudit",
            68,
            1,
            1.9,
            92.4,
            "PayoutReconAudit_TechSymposium_tax_summary_gst_Evt070"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_gateway_settlement_071",
            "gateway_settlement_culturalfest",
            "WS_FANOUT_SHARD_PAYOUTRECONAUDIT",
            "DesignCollective_PayoutReconAudit",
            97,
            2,
            2.05,
            89.0,
            "PayoutReconAudit_CulturalFest_gateway_settlement_Evt071"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_orphan_webhook_072",
            "orphan_webhook_sportsleague",
            "BATCH_ASYNC_JOB_PAYOUTRECONAUDIT",
            "CloudNativeChapter_PayoutReconAudit",
            156,
            3,
            1.0,
            92.4,
            "PayoutReconAudit_SportsLeague_orphan_webhook_Evt072"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_refund_variance_073",
            "refund_variance_researchcolloquium",
            "SANDBOX_WEBHOOK_PAYOUTRECONAUDIT",
            "EngineeringGuild_PayoutReconAudit",
            220,
            4,
            1.15,
            88.4,
            "PayoutReconAudit_ResearchColloquium_refund_variance_Evt073"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_ledger_zero_sum_074",
            "ledger_zero_sum_opensourceday",
            "PDF_RENDER_POOL_PAYOUTRECONAUDIT",
            "CyberDefenseLab_PayoutReconAudit",
            284,
            5,
            1.3,
            83.4,
            "PayoutReconAudit_OpenSourceDay_ledger_zero_sum_Evt074"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_tax_summary_gst_075",
            "tax_summary_gst_keynoteplenary",
            "TX_PESSIMISTIC_PAYOUTRECONAUDIT",
            "DebateUnion_PayoutReconAudit",
            73,
            1,
            1.45,
            95.9,
            "PayoutReconAudit_KeynotePlenary_tax_summary_gst_Evt075"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_gateway_settlement_076",
            "gateway_settlement_paneldebate",
            "INDEX_COVERED_PAYOUTRECONAUDIT",
            "DesignCollective_PayoutReconAudit",
            92,
            2,
            1.6,
            92.4,
            "PayoutReconAudit_PanelDebate_gateway_settlement_Evt076"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_orphan_webhook_077",
            "orphan_webhook_campushackathon",
            "WS_FANOUT_SHARD_PAYOUTRECONAUDIT",
            "CloudNativeChapter_PayoutReconAudit",
            121,
            3,
            1.75,
            89.0,
            "PayoutReconAudit_CampusHackathon_orphan_webhook_Evt077"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_refund_variance_078",
            "refund_variance_workshoplab",
            "BATCH_ASYNC_JOB_PAYOUTRECONAUDIT",
            "EngineeringGuild_PayoutReconAudit",
            180,
            4,
            1.9,
            92.4,
            "PayoutReconAudit_WorkshopLab_refund_variance_Evt078"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_ledger_zero_sum_079",
            "ledger_zero_sum_careerexpo",
            "SANDBOX_WEBHOOK_PAYOUTRECONAUDIT",
            "CyberDefenseLab_PayoutReconAudit",
            244,
            5,
            2.05,
            88.4,
            "PayoutReconAudit_CareerExpo_ledger_zero_sum_Evt079"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_tax_summary_gst_080",
            "tax_summary_gst_alumnisummit",
            "PDF_RENDER_POOL_PAYOUTRECONAUDIT",
            "DebateUnion_PayoutReconAudit",
            308,
            1,
            1.0,
            83.4,
            "PayoutReconAudit_AlumniSummit_tax_summary_gst_Evt080"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_gateway_settlement_081",
            "gateway_settlement_founderpitch",
            "TX_PESSIMISTIC_PAYOUTRECONAUDIT",
            "DesignCollective_PayoutReconAudit",
            97,
            2,
            1.15,
            95.9,
            "PayoutReconAudit_FounderPitch_gateway_settlement_Evt081"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_orphan_webhook_082",
            "orphan_webhook_volunteerdrive",
            "INDEX_COVERED_PAYOUTRECONAUDIT",
            "CloudNativeChapter_PayoutReconAudit",
            116,
            3,
            1.3,
            92.4,
            "PayoutReconAudit_VolunteerDrive_orphan_webhook_Evt082"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_refund_variance_083",
            "refund_variance_cluborientation",
            "WS_FANOUT_SHARD_PAYOUTRECONAUDIT",
            "EngineeringGuild_PayoutReconAudit",
            145,
            4,
            1.45,
            89.0,
            "PayoutReconAudit_ClubOrientation_refund_variance_Evt083"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_ledger_zero_sum_084",
            "ledger_zero_sum_certificationexam",
            "BATCH_ASYNC_JOB_PAYOUTRECONAUDIT",
            "CyberDefenseLab_PayoutReconAudit",
            120,
            5,
            1.6,
            92.4,
            "PayoutReconAudit_CertificationExam_ledger_zero_sum_Evt084"
        ));
        return entries;
    }

    private static List<PayoutReconAuditPolicyRule> loadStageEpsilonPolicies() {
        List<PayoutReconAuditPolicyRule> entries = new ArrayList<>(22);
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_tax_summary_gst_085",
            "tax_summary_gst_volunteerdrive",
            "PDF_RENDER_POOL_PAYOUTRECONAUDIT",
            "DataScienceClub_PayoutReconAudit",
            244,
            1,
            1.75,
            84.6,
            "PayoutReconAudit_VolunteerDrive_tax_summary_gst_Evt085"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_gateway_settlement_086",
            "gateway_settlement_cluborientation",
            "TX_PESSIMISTIC_PAYOUTRECONAUDIT",
            "AthleticsCouncil_PayoutReconAudit",
            33,
            2,
            1.9,
            97.0,
            "PayoutReconAudit_ClubOrientation_gateway_settlement_Evt086"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_orphan_webhook_087",
            "orphan_webhook_certificationexam",
            "INDEX_COVERED_PAYOUTRECONAUDIT",
            "FinTechForum_PayoutReconAudit",
            52,
            3,
            2.05,
            93.6,
            "PayoutReconAudit_CertificationExam_orphan_webhook_Evt087"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_refund_variance_088",
            "refund_variance_techsymposium",
            "WS_FANOUT_SHARD_PAYOUTRECONAUDIT",
            "EntrepreneurCell_PayoutReconAudit",
            81,
            4,
            1.0,
            90.2,
            "PayoutReconAudit_TechSymposium_refund_variance_Evt088"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_ledger_zero_sum_089",
            "ledger_zero_sum_culturalfest",
            "BATCH_ASYNC_JOB_PAYOUTRECONAUDIT",
            "RoboticsSociety_PayoutReconAudit",
            140,
            5,
            1.15,
            86.4,
            "PayoutReconAudit_CulturalFest_ledger_zero_sum_Evt089"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_tax_summary_gst_090",
            "tax_summary_gst_sportsleague",
            "SANDBOX_WEBHOOK_PAYOUTRECONAUDIT",
            "DataScienceClub_PayoutReconAudit",
            204,
            1,
            1.3,
            89.6,
            "PayoutReconAudit_SportsLeague_tax_summary_gst_Evt090"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_gateway_settlement_091",
            "gateway_settlement_researchcolloquium",
            "PDF_RENDER_POOL_PAYOUTRECONAUDIT",
            "AthleticsCouncil_PayoutReconAudit",
            268,
            2,
            1.45,
            84.6,
            "PayoutReconAudit_ResearchColloquium_gateway_settlement_Evt091"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_orphan_webhook_092",
            "orphan_webhook_opensourceday",
            "TX_PESSIMISTIC_PAYOUTRECONAUDIT",
            "FinTechForum_PayoutReconAudit",
            57,
            3,
            1.6,
            97.0,
            "PayoutReconAudit_OpenSourceDay_orphan_webhook_Evt092"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_refund_variance_093",
            "refund_variance_keynoteplenary",
            "INDEX_COVERED_PAYOUTRECONAUDIT",
            "EntrepreneurCell_PayoutReconAudit",
            76,
            4,
            1.75,
            93.6,
            "PayoutReconAudit_KeynotePlenary_refund_variance_Evt093"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_ledger_zero_sum_094",
            "ledger_zero_sum_paneldebate",
            "WS_FANOUT_SHARD_PAYOUTRECONAUDIT",
            "RoboticsSociety_PayoutReconAudit",
            105,
            5,
            1.9,
            90.2,
            "PayoutReconAudit_PanelDebate_ledger_zero_sum_Evt094"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_tax_summary_gst_095",
            "tax_summary_gst_campushackathon",
            "BATCH_ASYNC_JOB_PAYOUTRECONAUDIT",
            "DataScienceClub_PayoutReconAudit",
            164,
            1,
            2.05,
            86.4,
            "PayoutReconAudit_CampusHackathon_tax_summary_gst_Evt095"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_gateway_settlement_096",
            "gateway_settlement_workshoplab",
            "SANDBOX_WEBHOOK_PAYOUTRECONAUDIT",
            "AthleticsCouncil_PayoutReconAudit",
            228,
            2,
            1.0,
            89.6,
            "PayoutReconAudit_WorkshopLab_gateway_settlement_Evt096"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_orphan_webhook_097",
            "orphan_webhook_careerexpo",
            "PDF_RENDER_POOL_PAYOUTRECONAUDIT",
            "FinTechForum_PayoutReconAudit",
            292,
            3,
            1.15,
            84.6,
            "PayoutReconAudit_CareerExpo_orphan_webhook_Evt097"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_refund_variance_098",
            "refund_variance_alumnisummit",
            "TX_PESSIMISTIC_PAYOUTRECONAUDIT",
            "EntrepreneurCell_PayoutReconAudit",
            81,
            4,
            1.3,
            97.0,
            "PayoutReconAudit_AlumniSummit_refund_variance_Evt098"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_ledger_zero_sum_099",
            "ledger_zero_sum_founderpitch",
            "INDEX_COVERED_PAYOUTRECONAUDIT",
            "RoboticsSociety_PayoutReconAudit",
            100,
            5,
            1.45,
            93.6,
            "PayoutReconAudit_FounderPitch_ledger_zero_sum_Evt099"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_tax_summary_gst_100",
            "tax_summary_gst_volunteerdrive",
            "WS_FANOUT_SHARD_PAYOUTRECONAUDIT",
            "DataScienceClub_PayoutReconAudit",
            129,
            1,
            1.6,
            90.2,
            "PayoutReconAudit_VolunteerDrive_tax_summary_gst_Evt100"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_gateway_settlement_101",
            "gateway_settlement_cluborientation",
            "BATCH_ASYNC_JOB_PAYOUTRECONAUDIT",
            "AthleticsCouncil_PayoutReconAudit",
            188,
            2,
            1.75,
            86.4,
            "PayoutReconAudit_ClubOrientation_gateway_settlement_Evt101"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_orphan_webhook_102",
            "orphan_webhook_certificationexam",
            "SANDBOX_WEBHOOK_PAYOUTRECONAUDIT",
            "FinTechForum_PayoutReconAudit",
            252,
            3,
            1.9,
            89.6,
            "PayoutReconAudit_CertificationExam_orphan_webhook_Evt102"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_refund_variance_103",
            "refund_variance_techsymposium",
            "PDF_RENDER_POOL_PAYOUTRECONAUDIT",
            "EntrepreneurCell_PayoutReconAudit",
            316,
            4,
            2.05,
            84.6,
            "PayoutReconAudit_TechSymposium_refund_variance_Evt103"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_ledger_zero_sum_104",
            "ledger_zero_sum_culturalfest",
            "TX_PESSIMISTIC_PAYOUTRECONAUDIT",
            "RoboticsSociety_PayoutReconAudit",
            105,
            5,
            1.0,
            97.0,
            "PayoutReconAudit_CulturalFest_ledger_zero_sum_Evt104"
        ));
        entries.add(new PayoutReconAuditPolicyRule(
            "es_payout_recon_audit_tax_summary_gst_105",
            "tax_summary_gst_sportsleague",
            "INDEX_COVERED_PAYOUTRECONAUDIT",
            "DataScienceClub_PayoutReconAudit",
            40,
            1,
            1.15,
            93.6,
            "PayoutReconAudit_SportsLeague_tax_summary_gst_Evt105"
        ));
        return entries;
    }

    public double computePayoutReconAuditGatewaySettlementSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for PayoutReconAudit.gateway_settlement");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computePayoutReconAuditOrphanWebhookSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for PayoutReconAudit.orphan_webhook");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computePayoutReconAuditRefundVarianceSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for PayoutReconAudit.refund_variance");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computePayoutReconAuditLedgerZeroSumSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for PayoutReconAudit.ledger_zero_sum");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computePayoutReconAuditTaxSummaryGstSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for PayoutReconAudit.tax_summary_gst");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
