package com.eventsphere.domain.paymentledger;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class RefundWindowPolicyDomainService {

    public record RefundWindowPolicyPolicyRule(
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

    public record RefundWindowPolicyAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<RefundWindowPolicyPolicyRule> violations
    ) {}

    private final Map<String, RefundWindowPolicyPolicyRule> policyCatalog = new LinkedHashMap<>();

    public RefundWindowPolicyDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<RefundWindowPolicyPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public RefundWindowPolicyAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<RefundWindowPolicyPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new RefundWindowPolicyAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<RefundWindowPolicyPolicyRule> loadStageAlphaPolicies() {
        List<RefundWindowPolicyPolicyRule> entries = new ArrayList<>(22);
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_tier_cutoff_48h_001",
            "tier_cutoff_48h_techsymposium",
            "INDEX_COVERED_REFUNDWINDOWPOLICY",
            "RoboticsSociety_RefundWindowPolicy",
            44,
            2,
            1.15,
            96.0,
            "RefundWindowPolicy_TechSymposium_tier_cutoff_48h_Evt001"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_gateway_fee_rule_002",
            "gateway_fee_rule_culturalfest",
            "WS_FANOUT_SHARD_REFUNDWINDOWPOLICY",
            "DataScienceClub_RefundWindowPolicy",
            73,
            3,
            1.3,
            92.6,
            "RefundWindowPolicy_CulturalFest_gateway_fee_rule_Evt002"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_event_cancel_full_003",
            "event_cancel_full_sportsleague",
            "BATCH_ASYNC_JOB_REFUNDWINDOWPOLICY",
            "AthleticsCouncil_RefundWindowPolicy",
            132,
            4,
            1.45,
            88.8,
            "RefundWindowPolicy_SportsLeague_event_cancel_full_Evt003"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_partial_seat_calc_004",
            "partial_seat_calc_researchcolloquium",
            "SANDBOX_WEBHOOK_REFUNDWINDOWPOLICY",
            "FinTechForum_RefundWindowPolicy",
            196,
            5,
            1.6,
            84.8,
            "RefundWindowPolicy_ResearchColloquium_partial_seat_calc_Evt004"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_ledger_reversal_005",
            "ledger_reversal_opensourceday",
            "PDF_RENDER_POOL_REFUNDWINDOWPOLICY",
            "EntrepreneurCell_RefundWindowPolicy",
            260,
            1,
            1.75,
            79.8,
            "RefundWindowPolicy_OpenSourceDay_ledger_reversal_Evt005"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_tier_cutoff_48h_006",
            "tier_cutoff_48h_keynoteplenary",
            "TX_PESSIMISTIC_REFUNDWINDOWPOLICY",
            "RoboticsSociety_RefundWindowPolicy",
            49,
            2,
            1.9,
            97.0,
            "RefundWindowPolicy_KeynotePlenary_tier_cutoff_48h_Evt006"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_gateway_fee_rule_007",
            "gateway_fee_rule_paneldebate",
            "INDEX_COVERED_REFUNDWINDOWPOLICY",
            "DataScienceClub_RefundWindowPolicy",
            68,
            3,
            2.05,
            96.0,
            "RefundWindowPolicy_PanelDebate_gateway_fee_rule_Evt007"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_event_cancel_full_008",
            "event_cancel_full_campushackathon",
            "WS_FANOUT_SHARD_REFUNDWINDOWPOLICY",
            "AthleticsCouncil_RefundWindowPolicy",
            97,
            4,
            1.0,
            92.6,
            "RefundWindowPolicy_CampusHackathon_event_cancel_full_Evt008"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_partial_seat_calc_009",
            "partial_seat_calc_workshoplab",
            "BATCH_ASYNC_JOB_REFUNDWINDOWPOLICY",
            "FinTechForum_RefundWindowPolicy",
            156,
            5,
            1.15,
            88.8,
            "RefundWindowPolicy_WorkshopLab_partial_seat_calc_Evt009"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_ledger_reversal_010",
            "ledger_reversal_careerexpo",
            "SANDBOX_WEBHOOK_REFUNDWINDOWPOLICY",
            "EntrepreneurCell_RefundWindowPolicy",
            220,
            1,
            1.3,
            84.8,
            "RefundWindowPolicy_CareerExpo_ledger_reversal_Evt010"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_tier_cutoff_48h_011",
            "tier_cutoff_48h_alumnisummit",
            "PDF_RENDER_POOL_REFUNDWINDOWPOLICY",
            "RoboticsSociety_RefundWindowPolicy",
            284,
            2,
            1.45,
            79.8,
            "RefundWindowPolicy_AlumniSummit_tier_cutoff_48h_Evt011"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_gateway_fee_rule_012",
            "gateway_fee_rule_founderpitch",
            "TX_PESSIMISTIC_REFUNDWINDOWPOLICY",
            "DataScienceClub_RefundWindowPolicy",
            73,
            3,
            1.6,
            97.0,
            "RefundWindowPolicy_FounderPitch_gateway_fee_rule_Evt012"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_event_cancel_full_013",
            "event_cancel_full_volunteerdrive",
            "INDEX_COVERED_REFUNDWINDOWPOLICY",
            "AthleticsCouncil_RefundWindowPolicy",
            92,
            4,
            1.75,
            96.0,
            "RefundWindowPolicy_VolunteerDrive_event_cancel_full_Evt013"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_partial_seat_calc_014",
            "partial_seat_calc_cluborientation",
            "WS_FANOUT_SHARD_REFUNDWINDOWPOLICY",
            "FinTechForum_RefundWindowPolicy",
            121,
            5,
            1.9,
            92.6,
            "RefundWindowPolicy_ClubOrientation_partial_seat_calc_Evt014"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_ledger_reversal_015",
            "ledger_reversal_certificationexam",
            "BATCH_ASYNC_JOB_REFUNDWINDOWPOLICY",
            "EntrepreneurCell_RefundWindowPolicy",
            180,
            1,
            2.05,
            88.8,
            "RefundWindowPolicy_CertificationExam_ledger_reversal_Evt015"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_tier_cutoff_48h_016",
            "tier_cutoff_48h_techsymposium",
            "SANDBOX_WEBHOOK_REFUNDWINDOWPOLICY",
            "RoboticsSociety_RefundWindowPolicy",
            244,
            2,
            1.0,
            84.8,
            "RefundWindowPolicy_TechSymposium_tier_cutoff_48h_Evt016"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_gateway_fee_rule_017",
            "gateway_fee_rule_culturalfest",
            "PDF_RENDER_POOL_REFUNDWINDOWPOLICY",
            "DataScienceClub_RefundWindowPolicy",
            308,
            3,
            1.15,
            79.8,
            "RefundWindowPolicy_CulturalFest_gateway_fee_rule_Evt017"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_event_cancel_full_018",
            "event_cancel_full_sportsleague",
            "TX_PESSIMISTIC_REFUNDWINDOWPOLICY",
            "AthleticsCouncil_RefundWindowPolicy",
            97,
            4,
            1.3,
            97.0,
            "RefundWindowPolicy_SportsLeague_event_cancel_full_Evt018"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_partial_seat_calc_019",
            "partial_seat_calc_researchcolloquium",
            "INDEX_COVERED_REFUNDWINDOWPOLICY",
            "FinTechForum_RefundWindowPolicy",
            116,
            5,
            1.45,
            96.0,
            "RefundWindowPolicy_ResearchColloquium_partial_seat_calc_Evt019"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_ledger_reversal_020",
            "ledger_reversal_opensourceday",
            "WS_FANOUT_SHARD_REFUNDWINDOWPOLICY",
            "EntrepreneurCell_RefundWindowPolicy",
            145,
            1,
            1.6,
            92.6,
            "RefundWindowPolicy_OpenSourceDay_ledger_reversal_Evt020"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_tier_cutoff_48h_021",
            "tier_cutoff_48h_keynoteplenary",
            "BATCH_ASYNC_JOB_REFUNDWINDOWPOLICY",
            "RoboticsSociety_RefundWindowPolicy",
            120,
            2,
            1.75,
            88.8,
            "RefundWindowPolicy_KeynotePlenary_tier_cutoff_48h_Evt021"
        ));
        return entries;
    }

    private static List<RefundWindowPolicyPolicyRule> loadStageBetaPolicies() {
        List<RefundWindowPolicyPolicyRule> entries = new ArrayList<>(22);
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_gateway_fee_rule_022",
            "gateway_fee_rule_researchcolloquium",
            "PDF_RENDER_POOL_REFUNDWINDOWPOLICY",
            "DesignCollective_RefundWindowPolicy",
            244,
            3,
            1.9,
            81.0,
            "RefundWindowPolicy_ResearchColloquium_gateway_fee_rule_Evt022"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_event_cancel_full_023",
            "event_cancel_full_opensourceday",
            "TX_PESSIMISTIC_REFUNDWINDOWPOLICY",
            "CloudNativeChapter_RefundWindowPolicy",
            33,
            4,
            2.05,
            93.5,
            "RefundWindowPolicy_OpenSourceDay_event_cancel_full_Evt023"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_partial_seat_calc_024",
            "partial_seat_calc_keynoteplenary",
            "INDEX_COVERED_REFUNDWINDOWPOLICY",
            "EngineeringGuild_RefundWindowPolicy",
            52,
            5,
            1.0,
            97.0,
            "RefundWindowPolicy_KeynotePlenary_partial_seat_calc_Evt024"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_ledger_reversal_025",
            "ledger_reversal_paneldebate",
            "WS_FANOUT_SHARD_REFUNDWINDOWPOLICY",
            "CyberDefenseLab_RefundWindowPolicy",
            81,
            1,
            1.15,
            93.8,
            "RefundWindowPolicy_PanelDebate_ledger_reversal_Evt025"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_tier_cutoff_48h_026",
            "tier_cutoff_48h_campushackathon",
            "BATCH_ASYNC_JOB_REFUNDWINDOWPOLICY",
            "DebateUnion_RefundWindowPolicy",
            140,
            2,
            1.3,
            90.0,
            "RefundWindowPolicy_CampusHackathon_tier_cutoff_48h_Evt026"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_gateway_fee_rule_027",
            "gateway_fee_rule_workshoplab",
            "SANDBOX_WEBHOOK_REFUNDWINDOWPOLICY",
            "DesignCollective_RefundWindowPolicy",
            204,
            3,
            1.45,
            86.0,
            "RefundWindowPolicy_WorkshopLab_gateway_fee_rule_Evt027"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_event_cancel_full_028",
            "event_cancel_full_careerexpo",
            "PDF_RENDER_POOL_REFUNDWINDOWPOLICY",
            "CloudNativeChapter_RefundWindowPolicy",
            268,
            4,
            1.6,
            81.0,
            "RefundWindowPolicy_CareerExpo_event_cancel_full_Evt028"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_partial_seat_calc_029",
            "partial_seat_calc_alumnisummit",
            "TX_PESSIMISTIC_REFUNDWINDOWPOLICY",
            "EngineeringGuild_RefundWindowPolicy",
            57,
            5,
            1.75,
            93.5,
            "RefundWindowPolicy_AlumniSummit_partial_seat_calc_Evt029"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_ledger_reversal_030",
            "ledger_reversal_founderpitch",
            "INDEX_COVERED_REFUNDWINDOWPOLICY",
            "CyberDefenseLab_RefundWindowPolicy",
            76,
            1,
            1.9,
            97.0,
            "RefundWindowPolicy_FounderPitch_ledger_reversal_Evt030"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_tier_cutoff_48h_031",
            "tier_cutoff_48h_volunteerdrive",
            "WS_FANOUT_SHARD_REFUNDWINDOWPOLICY",
            "DebateUnion_RefundWindowPolicy",
            105,
            2,
            2.05,
            93.8,
            "RefundWindowPolicy_VolunteerDrive_tier_cutoff_48h_Evt031"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_gateway_fee_rule_032",
            "gateway_fee_rule_cluborientation",
            "BATCH_ASYNC_JOB_REFUNDWINDOWPOLICY",
            "DesignCollective_RefundWindowPolicy",
            164,
            3,
            1.0,
            90.0,
            "RefundWindowPolicy_ClubOrientation_gateway_fee_rule_Evt032"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_event_cancel_full_033",
            "event_cancel_full_certificationexam",
            "SANDBOX_WEBHOOK_REFUNDWINDOWPOLICY",
            "CloudNativeChapter_RefundWindowPolicy",
            228,
            4,
            1.15,
            86.0,
            "RefundWindowPolicy_CertificationExam_event_cancel_full_Evt033"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_partial_seat_calc_034",
            "partial_seat_calc_techsymposium",
            "PDF_RENDER_POOL_REFUNDWINDOWPOLICY",
            "EngineeringGuild_RefundWindowPolicy",
            292,
            5,
            1.3,
            81.0,
            "RefundWindowPolicy_TechSymposium_partial_seat_calc_Evt034"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_ledger_reversal_035",
            "ledger_reversal_culturalfest",
            "TX_PESSIMISTIC_REFUNDWINDOWPOLICY",
            "CyberDefenseLab_RefundWindowPolicy",
            81,
            1,
            1.45,
            93.5,
            "RefundWindowPolicy_CulturalFest_ledger_reversal_Evt035"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_tier_cutoff_48h_036",
            "tier_cutoff_48h_sportsleague",
            "INDEX_COVERED_REFUNDWINDOWPOLICY",
            "DebateUnion_RefundWindowPolicy",
            100,
            2,
            1.6,
            97.0,
            "RefundWindowPolicy_SportsLeague_tier_cutoff_48h_Evt036"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_gateway_fee_rule_037",
            "gateway_fee_rule_researchcolloquium",
            "WS_FANOUT_SHARD_REFUNDWINDOWPOLICY",
            "DesignCollective_RefundWindowPolicy",
            129,
            3,
            1.75,
            93.8,
            "RefundWindowPolicy_ResearchColloquium_gateway_fee_rule_Evt037"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_event_cancel_full_038",
            "event_cancel_full_opensourceday",
            "BATCH_ASYNC_JOB_REFUNDWINDOWPOLICY",
            "CloudNativeChapter_RefundWindowPolicy",
            188,
            4,
            1.9,
            90.0,
            "RefundWindowPolicy_OpenSourceDay_event_cancel_full_Evt038"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_partial_seat_calc_039",
            "partial_seat_calc_keynoteplenary",
            "SANDBOX_WEBHOOK_REFUNDWINDOWPOLICY",
            "EngineeringGuild_RefundWindowPolicy",
            252,
            5,
            2.05,
            86.0,
            "RefundWindowPolicy_KeynotePlenary_partial_seat_calc_Evt039"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_ledger_reversal_040",
            "ledger_reversal_paneldebate",
            "PDF_RENDER_POOL_REFUNDWINDOWPOLICY",
            "CyberDefenseLab_RefundWindowPolicy",
            316,
            1,
            1.0,
            81.0,
            "RefundWindowPolicy_PanelDebate_ledger_reversal_Evt040"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_tier_cutoff_48h_041",
            "tier_cutoff_48h_campushackathon",
            "TX_PESSIMISTIC_REFUNDWINDOWPOLICY",
            "DebateUnion_RefundWindowPolicy",
            105,
            2,
            1.15,
            93.5,
            "RefundWindowPolicy_CampusHackathon_tier_cutoff_48h_Evt041"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_gateway_fee_rule_042",
            "gateway_fee_rule_workshoplab",
            "INDEX_COVERED_REFUNDWINDOWPOLICY",
            "DesignCollective_RefundWindowPolicy",
            40,
            3,
            1.3,
            97.0,
            "RefundWindowPolicy_WorkshopLab_gateway_fee_rule_Evt042"
        ));
        return entries;
    }

    private static List<RefundWindowPolicyPolicyRule> loadStageGammaPolicies() {
        List<RefundWindowPolicyPolicyRule> entries = new ArrayList<>(22);
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_event_cancel_full_043",
            "event_cancel_full_paneldebate",
            "BATCH_ASYNC_JOB_REFUNDWINDOWPOLICY",
            "FinTechForum_RefundWindowPolicy",
            124,
            4,
            1.45,
            91.2,
            "RefundWindowPolicy_PanelDebate_event_cancel_full_Evt043"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_partial_seat_calc_044",
            "partial_seat_calc_campushackathon",
            "SANDBOX_WEBHOOK_REFUNDWINDOWPOLICY",
            "EntrepreneurCell_RefundWindowPolicy",
            188,
            5,
            1.6,
            87.2,
            "RefundWindowPolicy_CampusHackathon_partial_seat_calc_Evt044"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_ledger_reversal_045",
            "ledger_reversal_workshoplab",
            "PDF_RENDER_POOL_REFUNDWINDOWPOLICY",
            "RoboticsSociety_RefundWindowPolicy",
            252,
            1,
            1.75,
            82.2,
            "RefundWindowPolicy_WorkshopLab_ledger_reversal_Evt045"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_tier_cutoff_48h_046",
            "tier_cutoff_48h_careerexpo",
            "TX_PESSIMISTIC_REFUNDWINDOWPOLICY",
            "DataScienceClub_RefundWindowPolicy",
            41,
            2,
            1.9,
            94.7,
            "RefundWindowPolicy_CareerExpo_tier_cutoff_48h_Evt046"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_gateway_fee_rule_047",
            "gateway_fee_rule_alumnisummit",
            "INDEX_COVERED_REFUNDWINDOWPOLICY",
            "AthleticsCouncil_RefundWindowPolicy",
            60,
            3,
            2.05,
            91.2,
            "RefundWindowPolicy_AlumniSummit_gateway_fee_rule_Evt047"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_event_cancel_full_048",
            "event_cancel_full_founderpitch",
            "WS_FANOUT_SHARD_REFUNDWINDOWPOLICY",
            "FinTechForum_RefundWindowPolicy",
            89,
            4,
            1.0,
            95.0,
            "RefundWindowPolicy_FounderPitch_event_cancel_full_Evt048"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_partial_seat_calc_049",
            "partial_seat_calc_volunteerdrive",
            "BATCH_ASYNC_JOB_REFUNDWINDOWPOLICY",
            "EntrepreneurCell_RefundWindowPolicy",
            148,
            5,
            1.15,
            91.2,
            "RefundWindowPolicy_VolunteerDrive_partial_seat_calc_Evt049"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_ledger_reversal_050",
            "ledger_reversal_cluborientation",
            "SANDBOX_WEBHOOK_REFUNDWINDOWPOLICY",
            "RoboticsSociety_RefundWindowPolicy",
            212,
            1,
            1.3,
            87.2,
            "RefundWindowPolicy_ClubOrientation_ledger_reversal_Evt050"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_tier_cutoff_48h_051",
            "tier_cutoff_48h_certificationexam",
            "PDF_RENDER_POOL_REFUNDWINDOWPOLICY",
            "DataScienceClub_RefundWindowPolicy",
            276,
            2,
            1.45,
            82.2,
            "RefundWindowPolicy_CertificationExam_tier_cutoff_48h_Evt051"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_gateway_fee_rule_052",
            "gateway_fee_rule_techsymposium",
            "TX_PESSIMISTIC_REFUNDWINDOWPOLICY",
            "AthleticsCouncil_RefundWindowPolicy",
            65,
            3,
            1.6,
            94.7,
            "RefundWindowPolicy_TechSymposium_gateway_fee_rule_Evt052"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_event_cancel_full_053",
            "event_cancel_full_culturalfest",
            "INDEX_COVERED_REFUNDWINDOWPOLICY",
            "FinTechForum_RefundWindowPolicy",
            84,
            4,
            1.75,
            91.2,
            "RefundWindowPolicy_CulturalFest_event_cancel_full_Evt053"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_partial_seat_calc_054",
            "partial_seat_calc_sportsleague",
            "WS_FANOUT_SHARD_REFUNDWINDOWPOLICY",
            "EntrepreneurCell_RefundWindowPolicy",
            113,
            5,
            1.9,
            95.0,
            "RefundWindowPolicy_SportsLeague_partial_seat_calc_Evt054"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_ledger_reversal_055",
            "ledger_reversal_researchcolloquium",
            "BATCH_ASYNC_JOB_REFUNDWINDOWPOLICY",
            "RoboticsSociety_RefundWindowPolicy",
            172,
            1,
            2.05,
            91.2,
            "RefundWindowPolicy_ResearchColloquium_ledger_reversal_Evt055"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_tier_cutoff_48h_056",
            "tier_cutoff_48h_opensourceday",
            "SANDBOX_WEBHOOK_REFUNDWINDOWPOLICY",
            "DataScienceClub_RefundWindowPolicy",
            236,
            2,
            1.0,
            87.2,
            "RefundWindowPolicy_OpenSourceDay_tier_cutoff_48h_Evt056"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_gateway_fee_rule_057",
            "gateway_fee_rule_keynoteplenary",
            "PDF_RENDER_POOL_REFUNDWINDOWPOLICY",
            "AthleticsCouncil_RefundWindowPolicy",
            300,
            3,
            1.15,
            82.2,
            "RefundWindowPolicy_KeynotePlenary_gateway_fee_rule_Evt057"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_event_cancel_full_058",
            "event_cancel_full_paneldebate",
            "TX_PESSIMISTIC_REFUNDWINDOWPOLICY",
            "FinTechForum_RefundWindowPolicy",
            89,
            4,
            1.3,
            94.7,
            "RefundWindowPolicy_PanelDebate_event_cancel_full_Evt058"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_partial_seat_calc_059",
            "partial_seat_calc_campushackathon",
            "INDEX_COVERED_REFUNDWINDOWPOLICY",
            "EntrepreneurCell_RefundWindowPolicy",
            108,
            5,
            1.45,
            91.2,
            "RefundWindowPolicy_CampusHackathon_partial_seat_calc_Evt059"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_ledger_reversal_060",
            "ledger_reversal_workshoplab",
            "WS_FANOUT_SHARD_REFUNDWINDOWPOLICY",
            "RoboticsSociety_RefundWindowPolicy",
            137,
            1,
            1.6,
            95.0,
            "RefundWindowPolicy_WorkshopLab_ledger_reversal_Evt060"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_tier_cutoff_48h_061",
            "tier_cutoff_48h_careerexpo",
            "BATCH_ASYNC_JOB_REFUNDWINDOWPOLICY",
            "DataScienceClub_RefundWindowPolicy",
            196,
            2,
            1.75,
            91.2,
            "RefundWindowPolicy_CareerExpo_tier_cutoff_48h_Evt061"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_gateway_fee_rule_062",
            "gateway_fee_rule_alumnisummit",
            "SANDBOX_WEBHOOK_REFUNDWINDOWPOLICY",
            "AthleticsCouncil_RefundWindowPolicy",
            260,
            3,
            1.9,
            87.2,
            "RefundWindowPolicy_AlumniSummit_gateway_fee_rule_Evt062"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_event_cancel_full_063",
            "event_cancel_full_founderpitch",
            "PDF_RENDER_POOL_REFUNDWINDOWPOLICY",
            "FinTechForum_RefundWindowPolicy",
            240,
            4,
            2.05,
            82.2,
            "RefundWindowPolicy_FounderPitch_event_cancel_full_Evt063"
        ));
        return entries;
    }

    private static List<RefundWindowPolicyPolicyRule> loadStageDeltaPolicies() {
        List<RefundWindowPolicyPolicyRule> entries = new ArrayList<>(22);
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_partial_seat_calc_064",
            "partial_seat_calc_careerexpo",
            "INDEX_COVERED_REFUNDWINDOWPOLICY",
            "CyberDefenseLab_RefundWindowPolicy",
            44,
            5,
            1.0,
            92.4,
            "RefundWindowPolicy_CareerExpo_partial_seat_calc_Evt064"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_ledger_reversal_065",
            "ledger_reversal_alumnisummit",
            "WS_FANOUT_SHARD_REFUNDWINDOWPOLICY",
            "DebateUnion_RefundWindowPolicy",
            73,
            1,
            1.15,
            89.0,
            "RefundWindowPolicy_AlumniSummit_ledger_reversal_Evt065"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_tier_cutoff_48h_066",
            "tier_cutoff_48h_founderpitch",
            "BATCH_ASYNC_JOB_REFUNDWINDOWPOLICY",
            "DesignCollective_RefundWindowPolicy",
            132,
            2,
            1.3,
            92.4,
            "RefundWindowPolicy_FounderPitch_tier_cutoff_48h_Evt066"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_gateway_fee_rule_067",
            "gateway_fee_rule_volunteerdrive",
            "SANDBOX_WEBHOOK_REFUNDWINDOWPOLICY",
            "CloudNativeChapter_RefundWindowPolicy",
            196,
            3,
            1.45,
            88.4,
            "RefundWindowPolicy_VolunteerDrive_gateway_fee_rule_Evt067"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_event_cancel_full_068",
            "event_cancel_full_cluborientation",
            "PDF_RENDER_POOL_REFUNDWINDOWPOLICY",
            "EngineeringGuild_RefundWindowPolicy",
            260,
            4,
            1.6,
            83.4,
            "RefundWindowPolicy_ClubOrientation_event_cancel_full_Evt068"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_partial_seat_calc_069",
            "partial_seat_calc_certificationexam",
            "TX_PESSIMISTIC_REFUNDWINDOWPOLICY",
            "CyberDefenseLab_RefundWindowPolicy",
            49,
            5,
            1.75,
            95.9,
            "RefundWindowPolicy_CertificationExam_partial_seat_calc_Evt069"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_ledger_reversal_070",
            "ledger_reversal_techsymposium",
            "INDEX_COVERED_REFUNDWINDOWPOLICY",
            "DebateUnion_RefundWindowPolicy",
            68,
            1,
            1.9,
            92.4,
            "RefundWindowPolicy_TechSymposium_ledger_reversal_Evt070"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_tier_cutoff_48h_071",
            "tier_cutoff_48h_culturalfest",
            "WS_FANOUT_SHARD_REFUNDWINDOWPOLICY",
            "DesignCollective_RefundWindowPolicy",
            97,
            2,
            2.05,
            89.0,
            "RefundWindowPolicy_CulturalFest_tier_cutoff_48h_Evt071"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_gateway_fee_rule_072",
            "gateway_fee_rule_sportsleague",
            "BATCH_ASYNC_JOB_REFUNDWINDOWPOLICY",
            "CloudNativeChapter_RefundWindowPolicy",
            156,
            3,
            1.0,
            92.4,
            "RefundWindowPolicy_SportsLeague_gateway_fee_rule_Evt072"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_event_cancel_full_073",
            "event_cancel_full_researchcolloquium",
            "SANDBOX_WEBHOOK_REFUNDWINDOWPOLICY",
            "EngineeringGuild_RefundWindowPolicy",
            220,
            4,
            1.15,
            88.4,
            "RefundWindowPolicy_ResearchColloquium_event_cancel_full_Evt073"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_partial_seat_calc_074",
            "partial_seat_calc_opensourceday",
            "PDF_RENDER_POOL_REFUNDWINDOWPOLICY",
            "CyberDefenseLab_RefundWindowPolicy",
            284,
            5,
            1.3,
            83.4,
            "RefundWindowPolicy_OpenSourceDay_partial_seat_calc_Evt074"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_ledger_reversal_075",
            "ledger_reversal_keynoteplenary",
            "TX_PESSIMISTIC_REFUNDWINDOWPOLICY",
            "DebateUnion_RefundWindowPolicy",
            73,
            1,
            1.45,
            95.9,
            "RefundWindowPolicy_KeynotePlenary_ledger_reversal_Evt075"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_tier_cutoff_48h_076",
            "tier_cutoff_48h_paneldebate",
            "INDEX_COVERED_REFUNDWINDOWPOLICY",
            "DesignCollective_RefundWindowPolicy",
            92,
            2,
            1.6,
            92.4,
            "RefundWindowPolicy_PanelDebate_tier_cutoff_48h_Evt076"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_gateway_fee_rule_077",
            "gateway_fee_rule_campushackathon",
            "WS_FANOUT_SHARD_REFUNDWINDOWPOLICY",
            "CloudNativeChapter_RefundWindowPolicy",
            121,
            3,
            1.75,
            89.0,
            "RefundWindowPolicy_CampusHackathon_gateway_fee_rule_Evt077"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_event_cancel_full_078",
            "event_cancel_full_workshoplab",
            "BATCH_ASYNC_JOB_REFUNDWINDOWPOLICY",
            "EngineeringGuild_RefundWindowPolicy",
            180,
            4,
            1.9,
            92.4,
            "RefundWindowPolicy_WorkshopLab_event_cancel_full_Evt078"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_partial_seat_calc_079",
            "partial_seat_calc_careerexpo",
            "SANDBOX_WEBHOOK_REFUNDWINDOWPOLICY",
            "CyberDefenseLab_RefundWindowPolicy",
            244,
            5,
            2.05,
            88.4,
            "RefundWindowPolicy_CareerExpo_partial_seat_calc_Evt079"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_ledger_reversal_080",
            "ledger_reversal_alumnisummit",
            "PDF_RENDER_POOL_REFUNDWINDOWPOLICY",
            "DebateUnion_RefundWindowPolicy",
            308,
            1,
            1.0,
            83.4,
            "RefundWindowPolicy_AlumniSummit_ledger_reversal_Evt080"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_tier_cutoff_48h_081",
            "tier_cutoff_48h_founderpitch",
            "TX_PESSIMISTIC_REFUNDWINDOWPOLICY",
            "DesignCollective_RefundWindowPolicy",
            97,
            2,
            1.15,
            95.9,
            "RefundWindowPolicy_FounderPitch_tier_cutoff_48h_Evt081"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_gateway_fee_rule_082",
            "gateway_fee_rule_volunteerdrive",
            "INDEX_COVERED_REFUNDWINDOWPOLICY",
            "CloudNativeChapter_RefundWindowPolicy",
            116,
            3,
            1.3,
            92.4,
            "RefundWindowPolicy_VolunteerDrive_gateway_fee_rule_Evt082"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_event_cancel_full_083",
            "event_cancel_full_cluborientation",
            "WS_FANOUT_SHARD_REFUNDWINDOWPOLICY",
            "EngineeringGuild_RefundWindowPolicy",
            145,
            4,
            1.45,
            89.0,
            "RefundWindowPolicy_ClubOrientation_event_cancel_full_Evt083"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_partial_seat_calc_084",
            "partial_seat_calc_certificationexam",
            "BATCH_ASYNC_JOB_REFUNDWINDOWPOLICY",
            "CyberDefenseLab_RefundWindowPolicy",
            120,
            5,
            1.6,
            92.4,
            "RefundWindowPolicy_CertificationExam_partial_seat_calc_Evt084"
        ));
        return entries;
    }

    private static List<RefundWindowPolicyPolicyRule> loadStageEpsilonPolicies() {
        List<RefundWindowPolicyPolicyRule> entries = new ArrayList<>(22);
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_ledger_reversal_085",
            "ledger_reversal_volunteerdrive",
            "PDF_RENDER_POOL_REFUNDWINDOWPOLICY",
            "DataScienceClub_RefundWindowPolicy",
            244,
            1,
            1.75,
            84.6,
            "RefundWindowPolicy_VolunteerDrive_ledger_reversal_Evt085"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_tier_cutoff_48h_086",
            "tier_cutoff_48h_cluborientation",
            "TX_PESSIMISTIC_REFUNDWINDOWPOLICY",
            "AthleticsCouncil_RefundWindowPolicy",
            33,
            2,
            1.9,
            97.0,
            "RefundWindowPolicy_ClubOrientation_tier_cutoff_48h_Evt086"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_gateway_fee_rule_087",
            "gateway_fee_rule_certificationexam",
            "INDEX_COVERED_REFUNDWINDOWPOLICY",
            "FinTechForum_RefundWindowPolicy",
            52,
            3,
            2.05,
            93.6,
            "RefundWindowPolicy_CertificationExam_gateway_fee_rule_Evt087"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_event_cancel_full_088",
            "event_cancel_full_techsymposium",
            "WS_FANOUT_SHARD_REFUNDWINDOWPOLICY",
            "EntrepreneurCell_RefundWindowPolicy",
            81,
            4,
            1.0,
            90.2,
            "RefundWindowPolicy_TechSymposium_event_cancel_full_Evt088"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_partial_seat_calc_089",
            "partial_seat_calc_culturalfest",
            "BATCH_ASYNC_JOB_REFUNDWINDOWPOLICY",
            "RoboticsSociety_RefundWindowPolicy",
            140,
            5,
            1.15,
            86.4,
            "RefundWindowPolicy_CulturalFest_partial_seat_calc_Evt089"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_ledger_reversal_090",
            "ledger_reversal_sportsleague",
            "SANDBOX_WEBHOOK_REFUNDWINDOWPOLICY",
            "DataScienceClub_RefundWindowPolicy",
            204,
            1,
            1.3,
            89.6,
            "RefundWindowPolicy_SportsLeague_ledger_reversal_Evt090"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_tier_cutoff_48h_091",
            "tier_cutoff_48h_researchcolloquium",
            "PDF_RENDER_POOL_REFUNDWINDOWPOLICY",
            "AthleticsCouncil_RefundWindowPolicy",
            268,
            2,
            1.45,
            84.6,
            "RefundWindowPolicy_ResearchColloquium_tier_cutoff_48h_Evt091"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_gateway_fee_rule_092",
            "gateway_fee_rule_opensourceday",
            "TX_PESSIMISTIC_REFUNDWINDOWPOLICY",
            "FinTechForum_RefundWindowPolicy",
            57,
            3,
            1.6,
            97.0,
            "RefundWindowPolicy_OpenSourceDay_gateway_fee_rule_Evt092"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_event_cancel_full_093",
            "event_cancel_full_keynoteplenary",
            "INDEX_COVERED_REFUNDWINDOWPOLICY",
            "EntrepreneurCell_RefundWindowPolicy",
            76,
            4,
            1.75,
            93.6,
            "RefundWindowPolicy_KeynotePlenary_event_cancel_full_Evt093"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_partial_seat_calc_094",
            "partial_seat_calc_paneldebate",
            "WS_FANOUT_SHARD_REFUNDWINDOWPOLICY",
            "RoboticsSociety_RefundWindowPolicy",
            105,
            5,
            1.9,
            90.2,
            "RefundWindowPolicy_PanelDebate_partial_seat_calc_Evt094"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_ledger_reversal_095",
            "ledger_reversal_campushackathon",
            "BATCH_ASYNC_JOB_REFUNDWINDOWPOLICY",
            "DataScienceClub_RefundWindowPolicy",
            164,
            1,
            2.05,
            86.4,
            "RefundWindowPolicy_CampusHackathon_ledger_reversal_Evt095"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_tier_cutoff_48h_096",
            "tier_cutoff_48h_workshoplab",
            "SANDBOX_WEBHOOK_REFUNDWINDOWPOLICY",
            "AthleticsCouncil_RefundWindowPolicy",
            228,
            2,
            1.0,
            89.6,
            "RefundWindowPolicy_WorkshopLab_tier_cutoff_48h_Evt096"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_gateway_fee_rule_097",
            "gateway_fee_rule_careerexpo",
            "PDF_RENDER_POOL_REFUNDWINDOWPOLICY",
            "FinTechForum_RefundWindowPolicy",
            292,
            3,
            1.15,
            84.6,
            "RefundWindowPolicy_CareerExpo_gateway_fee_rule_Evt097"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_event_cancel_full_098",
            "event_cancel_full_alumnisummit",
            "TX_PESSIMISTIC_REFUNDWINDOWPOLICY",
            "EntrepreneurCell_RefundWindowPolicy",
            81,
            4,
            1.3,
            97.0,
            "RefundWindowPolicy_AlumniSummit_event_cancel_full_Evt098"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_partial_seat_calc_099",
            "partial_seat_calc_founderpitch",
            "INDEX_COVERED_REFUNDWINDOWPOLICY",
            "RoboticsSociety_RefundWindowPolicy",
            100,
            5,
            1.45,
            93.6,
            "RefundWindowPolicy_FounderPitch_partial_seat_calc_Evt099"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_ledger_reversal_100",
            "ledger_reversal_volunteerdrive",
            "WS_FANOUT_SHARD_REFUNDWINDOWPOLICY",
            "DataScienceClub_RefundWindowPolicy",
            129,
            1,
            1.6,
            90.2,
            "RefundWindowPolicy_VolunteerDrive_ledger_reversal_Evt100"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_tier_cutoff_48h_101",
            "tier_cutoff_48h_cluborientation",
            "BATCH_ASYNC_JOB_REFUNDWINDOWPOLICY",
            "AthleticsCouncil_RefundWindowPolicy",
            188,
            2,
            1.75,
            86.4,
            "RefundWindowPolicy_ClubOrientation_tier_cutoff_48h_Evt101"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_gateway_fee_rule_102",
            "gateway_fee_rule_certificationexam",
            "SANDBOX_WEBHOOK_REFUNDWINDOWPOLICY",
            "FinTechForum_RefundWindowPolicy",
            252,
            3,
            1.9,
            89.6,
            "RefundWindowPolicy_CertificationExam_gateway_fee_rule_Evt102"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_event_cancel_full_103",
            "event_cancel_full_techsymposium",
            "PDF_RENDER_POOL_REFUNDWINDOWPOLICY",
            "EntrepreneurCell_RefundWindowPolicy",
            316,
            4,
            2.05,
            84.6,
            "RefundWindowPolicy_TechSymposium_event_cancel_full_Evt103"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_partial_seat_calc_104",
            "partial_seat_calc_culturalfest",
            "TX_PESSIMISTIC_REFUNDWINDOWPOLICY",
            "RoboticsSociety_RefundWindowPolicy",
            105,
            5,
            1.0,
            97.0,
            "RefundWindowPolicy_CulturalFest_partial_seat_calc_Evt104"
        ));
        entries.add(new RefundWindowPolicyPolicyRule(
            "es_refund_window_policy_ledger_reversal_105",
            "ledger_reversal_sportsleague",
            "INDEX_COVERED_REFUNDWINDOWPOLICY",
            "DataScienceClub_RefundWindowPolicy",
            40,
            1,
            1.15,
            93.6,
            "RefundWindowPolicy_SportsLeague_ledger_reversal_Evt105"
        ));
        return entries;
    }

    public double computeRefundWindowPolicyTierCutoff48hSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for RefundWindowPolicy.tier_cutoff_48h");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeRefundWindowPolicyGatewayFeeRuleSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for RefundWindowPolicy.gateway_fee_rule");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeRefundWindowPolicyEventCancelFullSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for RefundWindowPolicy.event_cancel_full");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeRefundWindowPolicyPartialSeatCalcSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for RefundWindowPolicy.partial_seat_calc");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeRefundWindowPolicyLedgerReversalSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for RefundWindowPolicy.ledger_reversal");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
