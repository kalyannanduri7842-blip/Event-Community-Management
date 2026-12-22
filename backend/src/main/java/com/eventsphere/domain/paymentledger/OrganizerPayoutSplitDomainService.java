package com.eventsphere.domain.paymentledger;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class OrganizerPayoutSplitDomainService {

    public record OrganizerPayoutSplitPolicyRule(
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

    public record OrganizerPayoutSplitAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<OrganizerPayoutSplitPolicyRule> violations
    ) {}

    private final Map<String, OrganizerPayoutSplitPolicyRule> policyCatalog = new LinkedHashMap<>();

    public OrganizerPayoutSplitDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<OrganizerPayoutSplitPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public OrganizerPayoutSplitAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<OrganizerPayoutSplitPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new OrganizerPayoutSplitAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<OrganizerPayoutSplitPolicyRule> loadStageAlphaPolicies() {
        List<OrganizerPayoutSplitPolicyRule> entries = new ArrayList<>(22);
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_platform_fee_pct_001",
            "platform_fee_pct_techsymposium",
            "INDEX_COVERED_ORGANIZERPAYOUTSPLIT",
            "RoboticsSociety_OrganizerPayoutSplit",
            44,
            2,
            1.15,
            96.0,
            "OrganizerPayoutSplit_TechSymposium_platform_fee_pct_Evt001"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_gst_tax_reserve_002",
            "gst_tax_reserve_culturalfest",
            "WS_FANOUT_SHARD_ORGANIZERPAYOUTSPLIT",
            "DataScienceClub_OrganizerPayoutSplit",
            73,
            3,
            1.3,
            92.6,
            "OrganizerPayoutSplit_CulturalFest_gst_tax_reserve_Evt002"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_escrow_t_plus_2_003",
            "escrow_t_plus_2_sportsleague",
            "BATCH_ASYNC_JOB_ORGANIZERPAYOUTSPLIT",
            "AthleticsCouncil_OrganizerPayoutSplit",
            132,
            4,
            1.45,
            88.8,
            "OrganizerPayoutSplit_SportsLeague_escrow_t_plus_2_Evt003"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_chargeback_hold_004",
            "chargeback_hold_researchcolloquium",
            "SANDBOX_WEBHOOK_ORGANIZERPAYOUTSPLIT",
            "FinTechForum_OrganizerPayoutSplit",
            196,
            5,
            1.6,
            84.8,
            "OrganizerPayoutSplit_ResearchColloquium_chargeback_hold_Evt004"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_tds_withholding_005",
            "tds_withholding_opensourceday",
            "PDF_RENDER_POOL_ORGANIZERPAYOUTSPLIT",
            "EntrepreneurCell_OrganizerPayoutSplit",
            260,
            1,
            1.75,
            79.8,
            "OrganizerPayoutSplit_OpenSourceDay_tds_withholding_Evt005"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_platform_fee_pct_006",
            "platform_fee_pct_keynoteplenary",
            "TX_PESSIMISTIC_ORGANIZERPAYOUTSPLIT",
            "RoboticsSociety_OrganizerPayoutSplit",
            49,
            2,
            1.9,
            97.0,
            "OrganizerPayoutSplit_KeynotePlenary_platform_fee_pct_Evt006"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_gst_tax_reserve_007",
            "gst_tax_reserve_paneldebate",
            "INDEX_COVERED_ORGANIZERPAYOUTSPLIT",
            "DataScienceClub_OrganizerPayoutSplit",
            68,
            3,
            2.05,
            96.0,
            "OrganizerPayoutSplit_PanelDebate_gst_tax_reserve_Evt007"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_escrow_t_plus_2_008",
            "escrow_t_plus_2_campushackathon",
            "WS_FANOUT_SHARD_ORGANIZERPAYOUTSPLIT",
            "AthleticsCouncil_OrganizerPayoutSplit",
            97,
            4,
            1.0,
            92.6,
            "OrganizerPayoutSplit_CampusHackathon_escrow_t_plus_2_Evt008"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_chargeback_hold_009",
            "chargeback_hold_workshoplab",
            "BATCH_ASYNC_JOB_ORGANIZERPAYOUTSPLIT",
            "FinTechForum_OrganizerPayoutSplit",
            156,
            5,
            1.15,
            88.8,
            "OrganizerPayoutSplit_WorkshopLab_chargeback_hold_Evt009"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_tds_withholding_010",
            "tds_withholding_careerexpo",
            "SANDBOX_WEBHOOK_ORGANIZERPAYOUTSPLIT",
            "EntrepreneurCell_OrganizerPayoutSplit",
            220,
            1,
            1.3,
            84.8,
            "OrganizerPayoutSplit_CareerExpo_tds_withholding_Evt010"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_platform_fee_pct_011",
            "platform_fee_pct_alumnisummit",
            "PDF_RENDER_POOL_ORGANIZERPAYOUTSPLIT",
            "RoboticsSociety_OrganizerPayoutSplit",
            284,
            2,
            1.45,
            79.8,
            "OrganizerPayoutSplit_AlumniSummit_platform_fee_pct_Evt011"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_gst_tax_reserve_012",
            "gst_tax_reserve_founderpitch",
            "TX_PESSIMISTIC_ORGANIZERPAYOUTSPLIT",
            "DataScienceClub_OrganizerPayoutSplit",
            73,
            3,
            1.6,
            97.0,
            "OrganizerPayoutSplit_FounderPitch_gst_tax_reserve_Evt012"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_escrow_t_plus_2_013",
            "escrow_t_plus_2_volunteerdrive",
            "INDEX_COVERED_ORGANIZERPAYOUTSPLIT",
            "AthleticsCouncil_OrganizerPayoutSplit",
            92,
            4,
            1.75,
            96.0,
            "OrganizerPayoutSplit_VolunteerDrive_escrow_t_plus_2_Evt013"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_chargeback_hold_014",
            "chargeback_hold_cluborientation",
            "WS_FANOUT_SHARD_ORGANIZERPAYOUTSPLIT",
            "FinTechForum_OrganizerPayoutSplit",
            121,
            5,
            1.9,
            92.6,
            "OrganizerPayoutSplit_ClubOrientation_chargeback_hold_Evt014"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_tds_withholding_015",
            "tds_withholding_certificationexam",
            "BATCH_ASYNC_JOB_ORGANIZERPAYOUTSPLIT",
            "EntrepreneurCell_OrganizerPayoutSplit",
            180,
            1,
            2.05,
            88.8,
            "OrganizerPayoutSplit_CertificationExam_tds_withholding_Evt015"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_platform_fee_pct_016",
            "platform_fee_pct_techsymposium",
            "SANDBOX_WEBHOOK_ORGANIZERPAYOUTSPLIT",
            "RoboticsSociety_OrganizerPayoutSplit",
            244,
            2,
            1.0,
            84.8,
            "OrganizerPayoutSplit_TechSymposium_platform_fee_pct_Evt016"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_gst_tax_reserve_017",
            "gst_tax_reserve_culturalfest",
            "PDF_RENDER_POOL_ORGANIZERPAYOUTSPLIT",
            "DataScienceClub_OrganizerPayoutSplit",
            308,
            3,
            1.15,
            79.8,
            "OrganizerPayoutSplit_CulturalFest_gst_tax_reserve_Evt017"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_escrow_t_plus_2_018",
            "escrow_t_plus_2_sportsleague",
            "TX_PESSIMISTIC_ORGANIZERPAYOUTSPLIT",
            "AthleticsCouncil_OrganizerPayoutSplit",
            97,
            4,
            1.3,
            97.0,
            "OrganizerPayoutSplit_SportsLeague_escrow_t_plus_2_Evt018"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_chargeback_hold_019",
            "chargeback_hold_researchcolloquium",
            "INDEX_COVERED_ORGANIZERPAYOUTSPLIT",
            "FinTechForum_OrganizerPayoutSplit",
            116,
            5,
            1.45,
            96.0,
            "OrganizerPayoutSplit_ResearchColloquium_chargeback_hold_Evt019"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_tds_withholding_020",
            "tds_withholding_opensourceday",
            "WS_FANOUT_SHARD_ORGANIZERPAYOUTSPLIT",
            "EntrepreneurCell_OrganizerPayoutSplit",
            145,
            1,
            1.6,
            92.6,
            "OrganizerPayoutSplit_OpenSourceDay_tds_withholding_Evt020"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_platform_fee_pct_021",
            "platform_fee_pct_keynoteplenary",
            "BATCH_ASYNC_JOB_ORGANIZERPAYOUTSPLIT",
            "RoboticsSociety_OrganizerPayoutSplit",
            120,
            2,
            1.75,
            88.8,
            "OrganizerPayoutSplit_KeynotePlenary_platform_fee_pct_Evt021"
        ));
        return entries;
    }

    private static List<OrganizerPayoutSplitPolicyRule> loadStageBetaPolicies() {
        List<OrganizerPayoutSplitPolicyRule> entries = new ArrayList<>(22);
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_gst_tax_reserve_022",
            "gst_tax_reserve_researchcolloquium",
            "PDF_RENDER_POOL_ORGANIZERPAYOUTSPLIT",
            "DesignCollective_OrganizerPayoutSplit",
            244,
            3,
            1.9,
            81.0,
            "OrganizerPayoutSplit_ResearchColloquium_gst_tax_reserve_Evt022"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_escrow_t_plus_2_023",
            "escrow_t_plus_2_opensourceday",
            "TX_PESSIMISTIC_ORGANIZERPAYOUTSPLIT",
            "CloudNativeChapter_OrganizerPayoutSplit",
            33,
            4,
            2.05,
            93.5,
            "OrganizerPayoutSplit_OpenSourceDay_escrow_t_plus_2_Evt023"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_chargeback_hold_024",
            "chargeback_hold_keynoteplenary",
            "INDEX_COVERED_ORGANIZERPAYOUTSPLIT",
            "EngineeringGuild_OrganizerPayoutSplit",
            52,
            5,
            1.0,
            97.0,
            "OrganizerPayoutSplit_KeynotePlenary_chargeback_hold_Evt024"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_tds_withholding_025",
            "tds_withholding_paneldebate",
            "WS_FANOUT_SHARD_ORGANIZERPAYOUTSPLIT",
            "CyberDefenseLab_OrganizerPayoutSplit",
            81,
            1,
            1.15,
            93.8,
            "OrganizerPayoutSplit_PanelDebate_tds_withholding_Evt025"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_platform_fee_pct_026",
            "platform_fee_pct_campushackathon",
            "BATCH_ASYNC_JOB_ORGANIZERPAYOUTSPLIT",
            "DebateUnion_OrganizerPayoutSplit",
            140,
            2,
            1.3,
            90.0,
            "OrganizerPayoutSplit_CampusHackathon_platform_fee_pct_Evt026"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_gst_tax_reserve_027",
            "gst_tax_reserve_workshoplab",
            "SANDBOX_WEBHOOK_ORGANIZERPAYOUTSPLIT",
            "DesignCollective_OrganizerPayoutSplit",
            204,
            3,
            1.45,
            86.0,
            "OrganizerPayoutSplit_WorkshopLab_gst_tax_reserve_Evt027"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_escrow_t_plus_2_028",
            "escrow_t_plus_2_careerexpo",
            "PDF_RENDER_POOL_ORGANIZERPAYOUTSPLIT",
            "CloudNativeChapter_OrganizerPayoutSplit",
            268,
            4,
            1.6,
            81.0,
            "OrganizerPayoutSplit_CareerExpo_escrow_t_plus_2_Evt028"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_chargeback_hold_029",
            "chargeback_hold_alumnisummit",
            "TX_PESSIMISTIC_ORGANIZERPAYOUTSPLIT",
            "EngineeringGuild_OrganizerPayoutSplit",
            57,
            5,
            1.75,
            93.5,
            "OrganizerPayoutSplit_AlumniSummit_chargeback_hold_Evt029"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_tds_withholding_030",
            "tds_withholding_founderpitch",
            "INDEX_COVERED_ORGANIZERPAYOUTSPLIT",
            "CyberDefenseLab_OrganizerPayoutSplit",
            76,
            1,
            1.9,
            97.0,
            "OrganizerPayoutSplit_FounderPitch_tds_withholding_Evt030"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_platform_fee_pct_031",
            "platform_fee_pct_volunteerdrive",
            "WS_FANOUT_SHARD_ORGANIZERPAYOUTSPLIT",
            "DebateUnion_OrganizerPayoutSplit",
            105,
            2,
            2.05,
            93.8,
            "OrganizerPayoutSplit_VolunteerDrive_platform_fee_pct_Evt031"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_gst_tax_reserve_032",
            "gst_tax_reserve_cluborientation",
            "BATCH_ASYNC_JOB_ORGANIZERPAYOUTSPLIT",
            "DesignCollective_OrganizerPayoutSplit",
            164,
            3,
            1.0,
            90.0,
            "OrganizerPayoutSplit_ClubOrientation_gst_tax_reserve_Evt032"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_escrow_t_plus_2_033",
            "escrow_t_plus_2_certificationexam",
            "SANDBOX_WEBHOOK_ORGANIZERPAYOUTSPLIT",
            "CloudNativeChapter_OrganizerPayoutSplit",
            228,
            4,
            1.15,
            86.0,
            "OrganizerPayoutSplit_CertificationExam_escrow_t_plus_2_Evt033"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_chargeback_hold_034",
            "chargeback_hold_techsymposium",
            "PDF_RENDER_POOL_ORGANIZERPAYOUTSPLIT",
            "EngineeringGuild_OrganizerPayoutSplit",
            292,
            5,
            1.3,
            81.0,
            "OrganizerPayoutSplit_TechSymposium_chargeback_hold_Evt034"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_tds_withholding_035",
            "tds_withholding_culturalfest",
            "TX_PESSIMISTIC_ORGANIZERPAYOUTSPLIT",
            "CyberDefenseLab_OrganizerPayoutSplit",
            81,
            1,
            1.45,
            93.5,
            "OrganizerPayoutSplit_CulturalFest_tds_withholding_Evt035"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_platform_fee_pct_036",
            "platform_fee_pct_sportsleague",
            "INDEX_COVERED_ORGANIZERPAYOUTSPLIT",
            "DebateUnion_OrganizerPayoutSplit",
            100,
            2,
            1.6,
            97.0,
            "OrganizerPayoutSplit_SportsLeague_platform_fee_pct_Evt036"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_gst_tax_reserve_037",
            "gst_tax_reserve_researchcolloquium",
            "WS_FANOUT_SHARD_ORGANIZERPAYOUTSPLIT",
            "DesignCollective_OrganizerPayoutSplit",
            129,
            3,
            1.75,
            93.8,
            "OrganizerPayoutSplit_ResearchColloquium_gst_tax_reserve_Evt037"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_escrow_t_plus_2_038",
            "escrow_t_plus_2_opensourceday",
            "BATCH_ASYNC_JOB_ORGANIZERPAYOUTSPLIT",
            "CloudNativeChapter_OrganizerPayoutSplit",
            188,
            4,
            1.9,
            90.0,
            "OrganizerPayoutSplit_OpenSourceDay_escrow_t_plus_2_Evt038"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_chargeback_hold_039",
            "chargeback_hold_keynoteplenary",
            "SANDBOX_WEBHOOK_ORGANIZERPAYOUTSPLIT",
            "EngineeringGuild_OrganizerPayoutSplit",
            252,
            5,
            2.05,
            86.0,
            "OrganizerPayoutSplit_KeynotePlenary_chargeback_hold_Evt039"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_tds_withholding_040",
            "tds_withholding_paneldebate",
            "PDF_RENDER_POOL_ORGANIZERPAYOUTSPLIT",
            "CyberDefenseLab_OrganizerPayoutSplit",
            316,
            1,
            1.0,
            81.0,
            "OrganizerPayoutSplit_PanelDebate_tds_withholding_Evt040"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_platform_fee_pct_041",
            "platform_fee_pct_campushackathon",
            "TX_PESSIMISTIC_ORGANIZERPAYOUTSPLIT",
            "DebateUnion_OrganizerPayoutSplit",
            105,
            2,
            1.15,
            93.5,
            "OrganizerPayoutSplit_CampusHackathon_platform_fee_pct_Evt041"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_gst_tax_reserve_042",
            "gst_tax_reserve_workshoplab",
            "INDEX_COVERED_ORGANIZERPAYOUTSPLIT",
            "DesignCollective_OrganizerPayoutSplit",
            40,
            3,
            1.3,
            97.0,
            "OrganizerPayoutSplit_WorkshopLab_gst_tax_reserve_Evt042"
        ));
        return entries;
    }

    private static List<OrganizerPayoutSplitPolicyRule> loadStageGammaPolicies() {
        List<OrganizerPayoutSplitPolicyRule> entries = new ArrayList<>(22);
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_escrow_t_plus_2_043",
            "escrow_t_plus_2_paneldebate",
            "BATCH_ASYNC_JOB_ORGANIZERPAYOUTSPLIT",
            "FinTechForum_OrganizerPayoutSplit",
            124,
            4,
            1.45,
            91.2,
            "OrganizerPayoutSplit_PanelDebate_escrow_t_plus_2_Evt043"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_chargeback_hold_044",
            "chargeback_hold_campushackathon",
            "SANDBOX_WEBHOOK_ORGANIZERPAYOUTSPLIT",
            "EntrepreneurCell_OrganizerPayoutSplit",
            188,
            5,
            1.6,
            87.2,
            "OrganizerPayoutSplit_CampusHackathon_chargeback_hold_Evt044"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_tds_withholding_045",
            "tds_withholding_workshoplab",
            "PDF_RENDER_POOL_ORGANIZERPAYOUTSPLIT",
            "RoboticsSociety_OrganizerPayoutSplit",
            252,
            1,
            1.75,
            82.2,
            "OrganizerPayoutSplit_WorkshopLab_tds_withholding_Evt045"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_platform_fee_pct_046",
            "platform_fee_pct_careerexpo",
            "TX_PESSIMISTIC_ORGANIZERPAYOUTSPLIT",
            "DataScienceClub_OrganizerPayoutSplit",
            41,
            2,
            1.9,
            94.7,
            "OrganizerPayoutSplit_CareerExpo_platform_fee_pct_Evt046"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_gst_tax_reserve_047",
            "gst_tax_reserve_alumnisummit",
            "INDEX_COVERED_ORGANIZERPAYOUTSPLIT",
            "AthleticsCouncil_OrganizerPayoutSplit",
            60,
            3,
            2.05,
            91.2,
            "OrganizerPayoutSplit_AlumniSummit_gst_tax_reserve_Evt047"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_escrow_t_plus_2_048",
            "escrow_t_plus_2_founderpitch",
            "WS_FANOUT_SHARD_ORGANIZERPAYOUTSPLIT",
            "FinTechForum_OrganizerPayoutSplit",
            89,
            4,
            1.0,
            95.0,
            "OrganizerPayoutSplit_FounderPitch_escrow_t_plus_2_Evt048"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_chargeback_hold_049",
            "chargeback_hold_volunteerdrive",
            "BATCH_ASYNC_JOB_ORGANIZERPAYOUTSPLIT",
            "EntrepreneurCell_OrganizerPayoutSplit",
            148,
            5,
            1.15,
            91.2,
            "OrganizerPayoutSplit_VolunteerDrive_chargeback_hold_Evt049"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_tds_withholding_050",
            "tds_withholding_cluborientation",
            "SANDBOX_WEBHOOK_ORGANIZERPAYOUTSPLIT",
            "RoboticsSociety_OrganizerPayoutSplit",
            212,
            1,
            1.3,
            87.2,
            "OrganizerPayoutSplit_ClubOrientation_tds_withholding_Evt050"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_platform_fee_pct_051",
            "platform_fee_pct_certificationexam",
            "PDF_RENDER_POOL_ORGANIZERPAYOUTSPLIT",
            "DataScienceClub_OrganizerPayoutSplit",
            276,
            2,
            1.45,
            82.2,
            "OrganizerPayoutSplit_CertificationExam_platform_fee_pct_Evt051"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_gst_tax_reserve_052",
            "gst_tax_reserve_techsymposium",
            "TX_PESSIMISTIC_ORGANIZERPAYOUTSPLIT",
            "AthleticsCouncil_OrganizerPayoutSplit",
            65,
            3,
            1.6,
            94.7,
            "OrganizerPayoutSplit_TechSymposium_gst_tax_reserve_Evt052"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_escrow_t_plus_2_053",
            "escrow_t_plus_2_culturalfest",
            "INDEX_COVERED_ORGANIZERPAYOUTSPLIT",
            "FinTechForum_OrganizerPayoutSplit",
            84,
            4,
            1.75,
            91.2,
            "OrganizerPayoutSplit_CulturalFest_escrow_t_plus_2_Evt053"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_chargeback_hold_054",
            "chargeback_hold_sportsleague",
            "WS_FANOUT_SHARD_ORGANIZERPAYOUTSPLIT",
            "EntrepreneurCell_OrganizerPayoutSplit",
            113,
            5,
            1.9,
            95.0,
            "OrganizerPayoutSplit_SportsLeague_chargeback_hold_Evt054"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_tds_withholding_055",
            "tds_withholding_researchcolloquium",
            "BATCH_ASYNC_JOB_ORGANIZERPAYOUTSPLIT",
            "RoboticsSociety_OrganizerPayoutSplit",
            172,
            1,
            2.05,
            91.2,
            "OrganizerPayoutSplit_ResearchColloquium_tds_withholding_Evt055"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_platform_fee_pct_056",
            "platform_fee_pct_opensourceday",
            "SANDBOX_WEBHOOK_ORGANIZERPAYOUTSPLIT",
            "DataScienceClub_OrganizerPayoutSplit",
            236,
            2,
            1.0,
            87.2,
            "OrganizerPayoutSplit_OpenSourceDay_platform_fee_pct_Evt056"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_gst_tax_reserve_057",
            "gst_tax_reserve_keynoteplenary",
            "PDF_RENDER_POOL_ORGANIZERPAYOUTSPLIT",
            "AthleticsCouncil_OrganizerPayoutSplit",
            300,
            3,
            1.15,
            82.2,
            "OrganizerPayoutSplit_KeynotePlenary_gst_tax_reserve_Evt057"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_escrow_t_plus_2_058",
            "escrow_t_plus_2_paneldebate",
            "TX_PESSIMISTIC_ORGANIZERPAYOUTSPLIT",
            "FinTechForum_OrganizerPayoutSplit",
            89,
            4,
            1.3,
            94.7,
            "OrganizerPayoutSplit_PanelDebate_escrow_t_plus_2_Evt058"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_chargeback_hold_059",
            "chargeback_hold_campushackathon",
            "INDEX_COVERED_ORGANIZERPAYOUTSPLIT",
            "EntrepreneurCell_OrganizerPayoutSplit",
            108,
            5,
            1.45,
            91.2,
            "OrganizerPayoutSplit_CampusHackathon_chargeback_hold_Evt059"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_tds_withholding_060",
            "tds_withholding_workshoplab",
            "WS_FANOUT_SHARD_ORGANIZERPAYOUTSPLIT",
            "RoboticsSociety_OrganizerPayoutSplit",
            137,
            1,
            1.6,
            95.0,
            "OrganizerPayoutSplit_WorkshopLab_tds_withholding_Evt060"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_platform_fee_pct_061",
            "platform_fee_pct_careerexpo",
            "BATCH_ASYNC_JOB_ORGANIZERPAYOUTSPLIT",
            "DataScienceClub_OrganizerPayoutSplit",
            196,
            2,
            1.75,
            91.2,
            "OrganizerPayoutSplit_CareerExpo_platform_fee_pct_Evt061"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_gst_tax_reserve_062",
            "gst_tax_reserve_alumnisummit",
            "SANDBOX_WEBHOOK_ORGANIZERPAYOUTSPLIT",
            "AthleticsCouncil_OrganizerPayoutSplit",
            260,
            3,
            1.9,
            87.2,
            "OrganizerPayoutSplit_AlumniSummit_gst_tax_reserve_Evt062"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_escrow_t_plus_2_063",
            "escrow_t_plus_2_founderpitch",
            "PDF_RENDER_POOL_ORGANIZERPAYOUTSPLIT",
            "FinTechForum_OrganizerPayoutSplit",
            240,
            4,
            2.05,
            82.2,
            "OrganizerPayoutSplit_FounderPitch_escrow_t_plus_2_Evt063"
        ));
        return entries;
    }

    private static List<OrganizerPayoutSplitPolicyRule> loadStageDeltaPolicies() {
        List<OrganizerPayoutSplitPolicyRule> entries = new ArrayList<>(22);
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_chargeback_hold_064",
            "chargeback_hold_careerexpo",
            "INDEX_COVERED_ORGANIZERPAYOUTSPLIT",
            "CyberDefenseLab_OrganizerPayoutSplit",
            44,
            5,
            1.0,
            92.4,
            "OrganizerPayoutSplit_CareerExpo_chargeback_hold_Evt064"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_tds_withholding_065",
            "tds_withholding_alumnisummit",
            "WS_FANOUT_SHARD_ORGANIZERPAYOUTSPLIT",
            "DebateUnion_OrganizerPayoutSplit",
            73,
            1,
            1.15,
            89.0,
            "OrganizerPayoutSplit_AlumniSummit_tds_withholding_Evt065"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_platform_fee_pct_066",
            "platform_fee_pct_founderpitch",
            "BATCH_ASYNC_JOB_ORGANIZERPAYOUTSPLIT",
            "DesignCollective_OrganizerPayoutSplit",
            132,
            2,
            1.3,
            92.4,
            "OrganizerPayoutSplit_FounderPitch_platform_fee_pct_Evt066"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_gst_tax_reserve_067",
            "gst_tax_reserve_volunteerdrive",
            "SANDBOX_WEBHOOK_ORGANIZERPAYOUTSPLIT",
            "CloudNativeChapter_OrganizerPayoutSplit",
            196,
            3,
            1.45,
            88.4,
            "OrganizerPayoutSplit_VolunteerDrive_gst_tax_reserve_Evt067"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_escrow_t_plus_2_068",
            "escrow_t_plus_2_cluborientation",
            "PDF_RENDER_POOL_ORGANIZERPAYOUTSPLIT",
            "EngineeringGuild_OrganizerPayoutSplit",
            260,
            4,
            1.6,
            83.4,
            "OrganizerPayoutSplit_ClubOrientation_escrow_t_plus_2_Evt068"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_chargeback_hold_069",
            "chargeback_hold_certificationexam",
            "TX_PESSIMISTIC_ORGANIZERPAYOUTSPLIT",
            "CyberDefenseLab_OrganizerPayoutSplit",
            49,
            5,
            1.75,
            95.9,
            "OrganizerPayoutSplit_CertificationExam_chargeback_hold_Evt069"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_tds_withholding_070",
            "tds_withholding_techsymposium",
            "INDEX_COVERED_ORGANIZERPAYOUTSPLIT",
            "DebateUnion_OrganizerPayoutSplit",
            68,
            1,
            1.9,
            92.4,
            "OrganizerPayoutSplit_TechSymposium_tds_withholding_Evt070"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_platform_fee_pct_071",
            "platform_fee_pct_culturalfest",
            "WS_FANOUT_SHARD_ORGANIZERPAYOUTSPLIT",
            "DesignCollective_OrganizerPayoutSplit",
            97,
            2,
            2.05,
            89.0,
            "OrganizerPayoutSplit_CulturalFest_platform_fee_pct_Evt071"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_gst_tax_reserve_072",
            "gst_tax_reserve_sportsleague",
            "BATCH_ASYNC_JOB_ORGANIZERPAYOUTSPLIT",
            "CloudNativeChapter_OrganizerPayoutSplit",
            156,
            3,
            1.0,
            92.4,
            "OrganizerPayoutSplit_SportsLeague_gst_tax_reserve_Evt072"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_escrow_t_plus_2_073",
            "escrow_t_plus_2_researchcolloquium",
            "SANDBOX_WEBHOOK_ORGANIZERPAYOUTSPLIT",
            "EngineeringGuild_OrganizerPayoutSplit",
            220,
            4,
            1.15,
            88.4,
            "OrganizerPayoutSplit_ResearchColloquium_escrow_t_plus_2_Evt073"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_chargeback_hold_074",
            "chargeback_hold_opensourceday",
            "PDF_RENDER_POOL_ORGANIZERPAYOUTSPLIT",
            "CyberDefenseLab_OrganizerPayoutSplit",
            284,
            5,
            1.3,
            83.4,
            "OrganizerPayoutSplit_OpenSourceDay_chargeback_hold_Evt074"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_tds_withholding_075",
            "tds_withholding_keynoteplenary",
            "TX_PESSIMISTIC_ORGANIZERPAYOUTSPLIT",
            "DebateUnion_OrganizerPayoutSplit",
            73,
            1,
            1.45,
            95.9,
            "OrganizerPayoutSplit_KeynotePlenary_tds_withholding_Evt075"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_platform_fee_pct_076",
            "platform_fee_pct_paneldebate",
            "INDEX_COVERED_ORGANIZERPAYOUTSPLIT",
            "DesignCollective_OrganizerPayoutSplit",
            92,
            2,
            1.6,
            92.4,
            "OrganizerPayoutSplit_PanelDebate_platform_fee_pct_Evt076"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_gst_tax_reserve_077",
            "gst_tax_reserve_campushackathon",
            "WS_FANOUT_SHARD_ORGANIZERPAYOUTSPLIT",
            "CloudNativeChapter_OrganizerPayoutSplit",
            121,
            3,
            1.75,
            89.0,
            "OrganizerPayoutSplit_CampusHackathon_gst_tax_reserve_Evt077"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_escrow_t_plus_2_078",
            "escrow_t_plus_2_workshoplab",
            "BATCH_ASYNC_JOB_ORGANIZERPAYOUTSPLIT",
            "EngineeringGuild_OrganizerPayoutSplit",
            180,
            4,
            1.9,
            92.4,
            "OrganizerPayoutSplit_WorkshopLab_escrow_t_plus_2_Evt078"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_chargeback_hold_079",
            "chargeback_hold_careerexpo",
            "SANDBOX_WEBHOOK_ORGANIZERPAYOUTSPLIT",
            "CyberDefenseLab_OrganizerPayoutSplit",
            244,
            5,
            2.05,
            88.4,
            "OrganizerPayoutSplit_CareerExpo_chargeback_hold_Evt079"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_tds_withholding_080",
            "tds_withholding_alumnisummit",
            "PDF_RENDER_POOL_ORGANIZERPAYOUTSPLIT",
            "DebateUnion_OrganizerPayoutSplit",
            308,
            1,
            1.0,
            83.4,
            "OrganizerPayoutSplit_AlumniSummit_tds_withholding_Evt080"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_platform_fee_pct_081",
            "platform_fee_pct_founderpitch",
            "TX_PESSIMISTIC_ORGANIZERPAYOUTSPLIT",
            "DesignCollective_OrganizerPayoutSplit",
            97,
            2,
            1.15,
            95.9,
            "OrganizerPayoutSplit_FounderPitch_platform_fee_pct_Evt081"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_gst_tax_reserve_082",
            "gst_tax_reserve_volunteerdrive",
            "INDEX_COVERED_ORGANIZERPAYOUTSPLIT",
            "CloudNativeChapter_OrganizerPayoutSplit",
            116,
            3,
            1.3,
            92.4,
            "OrganizerPayoutSplit_VolunteerDrive_gst_tax_reserve_Evt082"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_escrow_t_plus_2_083",
            "escrow_t_plus_2_cluborientation",
            "WS_FANOUT_SHARD_ORGANIZERPAYOUTSPLIT",
            "EngineeringGuild_OrganizerPayoutSplit",
            145,
            4,
            1.45,
            89.0,
            "OrganizerPayoutSplit_ClubOrientation_escrow_t_plus_2_Evt083"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_chargeback_hold_084",
            "chargeback_hold_certificationexam",
            "BATCH_ASYNC_JOB_ORGANIZERPAYOUTSPLIT",
            "CyberDefenseLab_OrganizerPayoutSplit",
            120,
            5,
            1.6,
            92.4,
            "OrganizerPayoutSplit_CertificationExam_chargeback_hold_Evt084"
        ));
        return entries;
    }

    private static List<OrganizerPayoutSplitPolicyRule> loadStageEpsilonPolicies() {
        List<OrganizerPayoutSplitPolicyRule> entries = new ArrayList<>(22);
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_tds_withholding_085",
            "tds_withholding_volunteerdrive",
            "PDF_RENDER_POOL_ORGANIZERPAYOUTSPLIT",
            "DataScienceClub_OrganizerPayoutSplit",
            244,
            1,
            1.75,
            84.6,
            "OrganizerPayoutSplit_VolunteerDrive_tds_withholding_Evt085"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_platform_fee_pct_086",
            "platform_fee_pct_cluborientation",
            "TX_PESSIMISTIC_ORGANIZERPAYOUTSPLIT",
            "AthleticsCouncil_OrganizerPayoutSplit",
            33,
            2,
            1.9,
            97.0,
            "OrganizerPayoutSplit_ClubOrientation_platform_fee_pct_Evt086"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_gst_tax_reserve_087",
            "gst_tax_reserve_certificationexam",
            "INDEX_COVERED_ORGANIZERPAYOUTSPLIT",
            "FinTechForum_OrganizerPayoutSplit",
            52,
            3,
            2.05,
            93.6,
            "OrganizerPayoutSplit_CertificationExam_gst_tax_reserve_Evt087"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_escrow_t_plus_2_088",
            "escrow_t_plus_2_techsymposium",
            "WS_FANOUT_SHARD_ORGANIZERPAYOUTSPLIT",
            "EntrepreneurCell_OrganizerPayoutSplit",
            81,
            4,
            1.0,
            90.2,
            "OrganizerPayoutSplit_TechSymposium_escrow_t_plus_2_Evt088"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_chargeback_hold_089",
            "chargeback_hold_culturalfest",
            "BATCH_ASYNC_JOB_ORGANIZERPAYOUTSPLIT",
            "RoboticsSociety_OrganizerPayoutSplit",
            140,
            5,
            1.15,
            86.4,
            "OrganizerPayoutSplit_CulturalFest_chargeback_hold_Evt089"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_tds_withholding_090",
            "tds_withholding_sportsleague",
            "SANDBOX_WEBHOOK_ORGANIZERPAYOUTSPLIT",
            "DataScienceClub_OrganizerPayoutSplit",
            204,
            1,
            1.3,
            89.6,
            "OrganizerPayoutSplit_SportsLeague_tds_withholding_Evt090"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_platform_fee_pct_091",
            "platform_fee_pct_researchcolloquium",
            "PDF_RENDER_POOL_ORGANIZERPAYOUTSPLIT",
            "AthleticsCouncil_OrganizerPayoutSplit",
            268,
            2,
            1.45,
            84.6,
            "OrganizerPayoutSplit_ResearchColloquium_platform_fee_pct_Evt091"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_gst_tax_reserve_092",
            "gst_tax_reserve_opensourceday",
            "TX_PESSIMISTIC_ORGANIZERPAYOUTSPLIT",
            "FinTechForum_OrganizerPayoutSplit",
            57,
            3,
            1.6,
            97.0,
            "OrganizerPayoutSplit_OpenSourceDay_gst_tax_reserve_Evt092"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_escrow_t_plus_2_093",
            "escrow_t_plus_2_keynoteplenary",
            "INDEX_COVERED_ORGANIZERPAYOUTSPLIT",
            "EntrepreneurCell_OrganizerPayoutSplit",
            76,
            4,
            1.75,
            93.6,
            "OrganizerPayoutSplit_KeynotePlenary_escrow_t_plus_2_Evt093"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_chargeback_hold_094",
            "chargeback_hold_paneldebate",
            "WS_FANOUT_SHARD_ORGANIZERPAYOUTSPLIT",
            "RoboticsSociety_OrganizerPayoutSplit",
            105,
            5,
            1.9,
            90.2,
            "OrganizerPayoutSplit_PanelDebate_chargeback_hold_Evt094"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_tds_withholding_095",
            "tds_withholding_campushackathon",
            "BATCH_ASYNC_JOB_ORGANIZERPAYOUTSPLIT",
            "DataScienceClub_OrganizerPayoutSplit",
            164,
            1,
            2.05,
            86.4,
            "OrganizerPayoutSplit_CampusHackathon_tds_withholding_Evt095"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_platform_fee_pct_096",
            "platform_fee_pct_workshoplab",
            "SANDBOX_WEBHOOK_ORGANIZERPAYOUTSPLIT",
            "AthleticsCouncil_OrganizerPayoutSplit",
            228,
            2,
            1.0,
            89.6,
            "OrganizerPayoutSplit_WorkshopLab_platform_fee_pct_Evt096"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_gst_tax_reserve_097",
            "gst_tax_reserve_careerexpo",
            "PDF_RENDER_POOL_ORGANIZERPAYOUTSPLIT",
            "FinTechForum_OrganizerPayoutSplit",
            292,
            3,
            1.15,
            84.6,
            "OrganizerPayoutSplit_CareerExpo_gst_tax_reserve_Evt097"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_escrow_t_plus_2_098",
            "escrow_t_plus_2_alumnisummit",
            "TX_PESSIMISTIC_ORGANIZERPAYOUTSPLIT",
            "EntrepreneurCell_OrganizerPayoutSplit",
            81,
            4,
            1.3,
            97.0,
            "OrganizerPayoutSplit_AlumniSummit_escrow_t_plus_2_Evt098"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_chargeback_hold_099",
            "chargeback_hold_founderpitch",
            "INDEX_COVERED_ORGANIZERPAYOUTSPLIT",
            "RoboticsSociety_OrganizerPayoutSplit",
            100,
            5,
            1.45,
            93.6,
            "OrganizerPayoutSplit_FounderPitch_chargeback_hold_Evt099"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_tds_withholding_100",
            "tds_withholding_volunteerdrive",
            "WS_FANOUT_SHARD_ORGANIZERPAYOUTSPLIT",
            "DataScienceClub_OrganizerPayoutSplit",
            129,
            1,
            1.6,
            90.2,
            "OrganizerPayoutSplit_VolunteerDrive_tds_withholding_Evt100"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_platform_fee_pct_101",
            "platform_fee_pct_cluborientation",
            "BATCH_ASYNC_JOB_ORGANIZERPAYOUTSPLIT",
            "AthleticsCouncil_OrganizerPayoutSplit",
            188,
            2,
            1.75,
            86.4,
            "OrganizerPayoutSplit_ClubOrientation_platform_fee_pct_Evt101"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_gst_tax_reserve_102",
            "gst_tax_reserve_certificationexam",
            "SANDBOX_WEBHOOK_ORGANIZERPAYOUTSPLIT",
            "FinTechForum_OrganizerPayoutSplit",
            252,
            3,
            1.9,
            89.6,
            "OrganizerPayoutSplit_CertificationExam_gst_tax_reserve_Evt102"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_escrow_t_plus_2_103",
            "escrow_t_plus_2_techsymposium",
            "PDF_RENDER_POOL_ORGANIZERPAYOUTSPLIT",
            "EntrepreneurCell_OrganizerPayoutSplit",
            316,
            4,
            2.05,
            84.6,
            "OrganizerPayoutSplit_TechSymposium_escrow_t_plus_2_Evt103"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_chargeback_hold_104",
            "chargeback_hold_culturalfest",
            "TX_PESSIMISTIC_ORGANIZERPAYOUTSPLIT",
            "RoboticsSociety_OrganizerPayoutSplit",
            105,
            5,
            1.0,
            97.0,
            "OrganizerPayoutSplit_CulturalFest_chargeback_hold_Evt104"
        ));
        entries.add(new OrganizerPayoutSplitPolicyRule(
            "es_organizer_payout_split_tds_withholding_105",
            "tds_withholding_sportsleague",
            "INDEX_COVERED_ORGANIZERPAYOUTSPLIT",
            "DataScienceClub_OrganizerPayoutSplit",
            40,
            1,
            1.15,
            93.6,
            "OrganizerPayoutSplit_SportsLeague_tds_withholding_Evt105"
        ));
        return entries;
    }

    public double computeOrganizerPayoutSplitPlatformFeePctSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for OrganizerPayoutSplit.platform_fee_pct");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeOrganizerPayoutSplitGstTaxReserveSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for OrganizerPayoutSplit.gst_tax_reserve");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeOrganizerPayoutSplitEscrowTPlus2SlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for OrganizerPayoutSplit.escrow_t_plus_2");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeOrganizerPayoutSplitChargebackHoldSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for OrganizerPayoutSplit.chargeback_hold");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeOrganizerPayoutSplitTdsWithholdingSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for OrganizerPayoutSplit.tds_withholding");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
