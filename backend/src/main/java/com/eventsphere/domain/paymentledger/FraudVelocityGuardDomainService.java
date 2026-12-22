package com.eventsphere.domain.paymentledger;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class FraudVelocityGuardDomainService {

    public record FraudVelocityGuardPolicyRule(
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

    public record FraudVelocityGuardAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<FraudVelocityGuardPolicyRule> violations
    ) {}

    private final Map<String, FraudVelocityGuardPolicyRule> policyCatalog = new LinkedHashMap<>();

    public FraudVelocityGuardDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<FraudVelocityGuardPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public FraudVelocityGuardAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<FraudVelocityGuardPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new FraudVelocityGuardAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<FraudVelocityGuardPolicyRule> loadStageAlphaPolicies() {
        List<FraudVelocityGuardPolicyRule> entries = new ArrayList<>(22);
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_card_bin_burst_001",
            "card_bin_burst_techsymposium",
            "INDEX_COVERED_FRAUDVELOCITYGUARD",
            "RoboticsSociety_FraudVelocityGuard",
            44,
            2,
            1.15,
            96.0,
            "FraudVelocityGuard_TechSymposium_card_bin_burst_Evt001"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_disposable_mail_002",
            "disposable_mail_culturalfest",
            "WS_FANOUT_SHARD_FRAUDVELOCITYGUARD",
            "DataScienceClub_FraudVelocityGuard",
            73,
            3,
            1.3,
            92.6,
            "FraudVelocityGuard_CulturalFest_disposable_mail_Evt002"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_proxy_ip_mismatch_003",
            "proxy_ip_mismatch_sportsleague",
            "BATCH_ASYNC_JOB_FRAUDVELOCITYGUARD",
            "AthleticsCouncil_FraudVelocityGuard",
            132,
            4,
            1.45,
            88.8,
            "FraudVelocityGuard_SportsLeague_proxy_ip_mismatch_Evt003"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_scalper_bulk_cap_004",
            "scalper_bulk_cap_researchcolloquium",
            "SANDBOX_WEBHOOK_FRAUDVELOCITYGUARD",
            "FinTechForum_FraudVelocityGuard",
            196,
            5,
            1.6,
            84.8,
            "FraudVelocityGuard_ResearchColloquium_scalper_bulk_cap_Evt004"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_manual_hold_gate_005",
            "manual_hold_gate_opensourceday",
            "PDF_RENDER_POOL_FRAUDVELOCITYGUARD",
            "EntrepreneurCell_FraudVelocityGuard",
            260,
            1,
            1.75,
            79.8,
            "FraudVelocityGuard_OpenSourceDay_manual_hold_gate_Evt005"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_card_bin_burst_006",
            "card_bin_burst_keynoteplenary",
            "TX_PESSIMISTIC_FRAUDVELOCITYGUARD",
            "RoboticsSociety_FraudVelocityGuard",
            49,
            2,
            1.9,
            97.0,
            "FraudVelocityGuard_KeynotePlenary_card_bin_burst_Evt006"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_disposable_mail_007",
            "disposable_mail_paneldebate",
            "INDEX_COVERED_FRAUDVELOCITYGUARD",
            "DataScienceClub_FraudVelocityGuard",
            68,
            3,
            2.05,
            96.0,
            "FraudVelocityGuard_PanelDebate_disposable_mail_Evt007"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_proxy_ip_mismatch_008",
            "proxy_ip_mismatch_campushackathon",
            "WS_FANOUT_SHARD_FRAUDVELOCITYGUARD",
            "AthleticsCouncil_FraudVelocityGuard",
            97,
            4,
            1.0,
            92.6,
            "FraudVelocityGuard_CampusHackathon_proxy_ip_mismatch_Evt008"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_scalper_bulk_cap_009",
            "scalper_bulk_cap_workshoplab",
            "BATCH_ASYNC_JOB_FRAUDVELOCITYGUARD",
            "FinTechForum_FraudVelocityGuard",
            156,
            5,
            1.15,
            88.8,
            "FraudVelocityGuard_WorkshopLab_scalper_bulk_cap_Evt009"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_manual_hold_gate_010",
            "manual_hold_gate_careerexpo",
            "SANDBOX_WEBHOOK_FRAUDVELOCITYGUARD",
            "EntrepreneurCell_FraudVelocityGuard",
            220,
            1,
            1.3,
            84.8,
            "FraudVelocityGuard_CareerExpo_manual_hold_gate_Evt010"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_card_bin_burst_011",
            "card_bin_burst_alumnisummit",
            "PDF_RENDER_POOL_FRAUDVELOCITYGUARD",
            "RoboticsSociety_FraudVelocityGuard",
            284,
            2,
            1.45,
            79.8,
            "FraudVelocityGuard_AlumniSummit_card_bin_burst_Evt011"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_disposable_mail_012",
            "disposable_mail_founderpitch",
            "TX_PESSIMISTIC_FRAUDVELOCITYGUARD",
            "DataScienceClub_FraudVelocityGuard",
            73,
            3,
            1.6,
            97.0,
            "FraudVelocityGuard_FounderPitch_disposable_mail_Evt012"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_proxy_ip_mismatch_013",
            "proxy_ip_mismatch_volunteerdrive",
            "INDEX_COVERED_FRAUDVELOCITYGUARD",
            "AthleticsCouncil_FraudVelocityGuard",
            92,
            4,
            1.75,
            96.0,
            "FraudVelocityGuard_VolunteerDrive_proxy_ip_mismatch_Evt013"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_scalper_bulk_cap_014",
            "scalper_bulk_cap_cluborientation",
            "WS_FANOUT_SHARD_FRAUDVELOCITYGUARD",
            "FinTechForum_FraudVelocityGuard",
            121,
            5,
            1.9,
            92.6,
            "FraudVelocityGuard_ClubOrientation_scalper_bulk_cap_Evt014"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_manual_hold_gate_015",
            "manual_hold_gate_certificationexam",
            "BATCH_ASYNC_JOB_FRAUDVELOCITYGUARD",
            "EntrepreneurCell_FraudVelocityGuard",
            180,
            1,
            2.05,
            88.8,
            "FraudVelocityGuard_CertificationExam_manual_hold_gate_Evt015"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_card_bin_burst_016",
            "card_bin_burst_techsymposium",
            "SANDBOX_WEBHOOK_FRAUDVELOCITYGUARD",
            "RoboticsSociety_FraudVelocityGuard",
            244,
            2,
            1.0,
            84.8,
            "FraudVelocityGuard_TechSymposium_card_bin_burst_Evt016"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_disposable_mail_017",
            "disposable_mail_culturalfest",
            "PDF_RENDER_POOL_FRAUDVELOCITYGUARD",
            "DataScienceClub_FraudVelocityGuard",
            308,
            3,
            1.15,
            79.8,
            "FraudVelocityGuard_CulturalFest_disposable_mail_Evt017"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_proxy_ip_mismatch_018",
            "proxy_ip_mismatch_sportsleague",
            "TX_PESSIMISTIC_FRAUDVELOCITYGUARD",
            "AthleticsCouncil_FraudVelocityGuard",
            97,
            4,
            1.3,
            97.0,
            "FraudVelocityGuard_SportsLeague_proxy_ip_mismatch_Evt018"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_scalper_bulk_cap_019",
            "scalper_bulk_cap_researchcolloquium",
            "INDEX_COVERED_FRAUDVELOCITYGUARD",
            "FinTechForum_FraudVelocityGuard",
            116,
            5,
            1.45,
            96.0,
            "FraudVelocityGuard_ResearchColloquium_scalper_bulk_cap_Evt019"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_manual_hold_gate_020",
            "manual_hold_gate_opensourceday",
            "WS_FANOUT_SHARD_FRAUDVELOCITYGUARD",
            "EntrepreneurCell_FraudVelocityGuard",
            145,
            1,
            1.6,
            92.6,
            "FraudVelocityGuard_OpenSourceDay_manual_hold_gate_Evt020"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_card_bin_burst_021",
            "card_bin_burst_keynoteplenary",
            "BATCH_ASYNC_JOB_FRAUDVELOCITYGUARD",
            "RoboticsSociety_FraudVelocityGuard",
            120,
            2,
            1.75,
            88.8,
            "FraudVelocityGuard_KeynotePlenary_card_bin_burst_Evt021"
        ));
        return entries;
    }

    private static List<FraudVelocityGuardPolicyRule> loadStageBetaPolicies() {
        List<FraudVelocityGuardPolicyRule> entries = new ArrayList<>(22);
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_disposable_mail_022",
            "disposable_mail_researchcolloquium",
            "PDF_RENDER_POOL_FRAUDVELOCITYGUARD",
            "DesignCollective_FraudVelocityGuard",
            244,
            3,
            1.9,
            81.0,
            "FraudVelocityGuard_ResearchColloquium_disposable_mail_Evt022"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_proxy_ip_mismatch_023",
            "proxy_ip_mismatch_opensourceday",
            "TX_PESSIMISTIC_FRAUDVELOCITYGUARD",
            "CloudNativeChapter_FraudVelocityGuard",
            33,
            4,
            2.05,
            93.5,
            "FraudVelocityGuard_OpenSourceDay_proxy_ip_mismatch_Evt023"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_scalper_bulk_cap_024",
            "scalper_bulk_cap_keynoteplenary",
            "INDEX_COVERED_FRAUDVELOCITYGUARD",
            "EngineeringGuild_FraudVelocityGuard",
            52,
            5,
            1.0,
            97.0,
            "FraudVelocityGuard_KeynotePlenary_scalper_bulk_cap_Evt024"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_manual_hold_gate_025",
            "manual_hold_gate_paneldebate",
            "WS_FANOUT_SHARD_FRAUDVELOCITYGUARD",
            "CyberDefenseLab_FraudVelocityGuard",
            81,
            1,
            1.15,
            93.8,
            "FraudVelocityGuard_PanelDebate_manual_hold_gate_Evt025"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_card_bin_burst_026",
            "card_bin_burst_campushackathon",
            "BATCH_ASYNC_JOB_FRAUDVELOCITYGUARD",
            "DebateUnion_FraudVelocityGuard",
            140,
            2,
            1.3,
            90.0,
            "FraudVelocityGuard_CampusHackathon_card_bin_burst_Evt026"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_disposable_mail_027",
            "disposable_mail_workshoplab",
            "SANDBOX_WEBHOOK_FRAUDVELOCITYGUARD",
            "DesignCollective_FraudVelocityGuard",
            204,
            3,
            1.45,
            86.0,
            "FraudVelocityGuard_WorkshopLab_disposable_mail_Evt027"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_proxy_ip_mismatch_028",
            "proxy_ip_mismatch_careerexpo",
            "PDF_RENDER_POOL_FRAUDVELOCITYGUARD",
            "CloudNativeChapter_FraudVelocityGuard",
            268,
            4,
            1.6,
            81.0,
            "FraudVelocityGuard_CareerExpo_proxy_ip_mismatch_Evt028"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_scalper_bulk_cap_029",
            "scalper_bulk_cap_alumnisummit",
            "TX_PESSIMISTIC_FRAUDVELOCITYGUARD",
            "EngineeringGuild_FraudVelocityGuard",
            57,
            5,
            1.75,
            93.5,
            "FraudVelocityGuard_AlumniSummit_scalper_bulk_cap_Evt029"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_manual_hold_gate_030",
            "manual_hold_gate_founderpitch",
            "INDEX_COVERED_FRAUDVELOCITYGUARD",
            "CyberDefenseLab_FraudVelocityGuard",
            76,
            1,
            1.9,
            97.0,
            "FraudVelocityGuard_FounderPitch_manual_hold_gate_Evt030"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_card_bin_burst_031",
            "card_bin_burst_volunteerdrive",
            "WS_FANOUT_SHARD_FRAUDVELOCITYGUARD",
            "DebateUnion_FraudVelocityGuard",
            105,
            2,
            2.05,
            93.8,
            "FraudVelocityGuard_VolunteerDrive_card_bin_burst_Evt031"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_disposable_mail_032",
            "disposable_mail_cluborientation",
            "BATCH_ASYNC_JOB_FRAUDVELOCITYGUARD",
            "DesignCollective_FraudVelocityGuard",
            164,
            3,
            1.0,
            90.0,
            "FraudVelocityGuard_ClubOrientation_disposable_mail_Evt032"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_proxy_ip_mismatch_033",
            "proxy_ip_mismatch_certificationexam",
            "SANDBOX_WEBHOOK_FRAUDVELOCITYGUARD",
            "CloudNativeChapter_FraudVelocityGuard",
            228,
            4,
            1.15,
            86.0,
            "FraudVelocityGuard_CertificationExam_proxy_ip_mismatch_Evt033"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_scalper_bulk_cap_034",
            "scalper_bulk_cap_techsymposium",
            "PDF_RENDER_POOL_FRAUDVELOCITYGUARD",
            "EngineeringGuild_FraudVelocityGuard",
            292,
            5,
            1.3,
            81.0,
            "FraudVelocityGuard_TechSymposium_scalper_bulk_cap_Evt034"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_manual_hold_gate_035",
            "manual_hold_gate_culturalfest",
            "TX_PESSIMISTIC_FRAUDVELOCITYGUARD",
            "CyberDefenseLab_FraudVelocityGuard",
            81,
            1,
            1.45,
            93.5,
            "FraudVelocityGuard_CulturalFest_manual_hold_gate_Evt035"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_card_bin_burst_036",
            "card_bin_burst_sportsleague",
            "INDEX_COVERED_FRAUDVELOCITYGUARD",
            "DebateUnion_FraudVelocityGuard",
            100,
            2,
            1.6,
            97.0,
            "FraudVelocityGuard_SportsLeague_card_bin_burst_Evt036"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_disposable_mail_037",
            "disposable_mail_researchcolloquium",
            "WS_FANOUT_SHARD_FRAUDVELOCITYGUARD",
            "DesignCollective_FraudVelocityGuard",
            129,
            3,
            1.75,
            93.8,
            "FraudVelocityGuard_ResearchColloquium_disposable_mail_Evt037"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_proxy_ip_mismatch_038",
            "proxy_ip_mismatch_opensourceday",
            "BATCH_ASYNC_JOB_FRAUDVELOCITYGUARD",
            "CloudNativeChapter_FraudVelocityGuard",
            188,
            4,
            1.9,
            90.0,
            "FraudVelocityGuard_OpenSourceDay_proxy_ip_mismatch_Evt038"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_scalper_bulk_cap_039",
            "scalper_bulk_cap_keynoteplenary",
            "SANDBOX_WEBHOOK_FRAUDVELOCITYGUARD",
            "EngineeringGuild_FraudVelocityGuard",
            252,
            5,
            2.05,
            86.0,
            "FraudVelocityGuard_KeynotePlenary_scalper_bulk_cap_Evt039"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_manual_hold_gate_040",
            "manual_hold_gate_paneldebate",
            "PDF_RENDER_POOL_FRAUDVELOCITYGUARD",
            "CyberDefenseLab_FraudVelocityGuard",
            316,
            1,
            1.0,
            81.0,
            "FraudVelocityGuard_PanelDebate_manual_hold_gate_Evt040"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_card_bin_burst_041",
            "card_bin_burst_campushackathon",
            "TX_PESSIMISTIC_FRAUDVELOCITYGUARD",
            "DebateUnion_FraudVelocityGuard",
            105,
            2,
            1.15,
            93.5,
            "FraudVelocityGuard_CampusHackathon_card_bin_burst_Evt041"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_disposable_mail_042",
            "disposable_mail_workshoplab",
            "INDEX_COVERED_FRAUDVELOCITYGUARD",
            "DesignCollective_FraudVelocityGuard",
            40,
            3,
            1.3,
            97.0,
            "FraudVelocityGuard_WorkshopLab_disposable_mail_Evt042"
        ));
        return entries;
    }

    private static List<FraudVelocityGuardPolicyRule> loadStageGammaPolicies() {
        List<FraudVelocityGuardPolicyRule> entries = new ArrayList<>(22);
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_proxy_ip_mismatch_043",
            "proxy_ip_mismatch_paneldebate",
            "BATCH_ASYNC_JOB_FRAUDVELOCITYGUARD",
            "FinTechForum_FraudVelocityGuard",
            124,
            4,
            1.45,
            91.2,
            "FraudVelocityGuard_PanelDebate_proxy_ip_mismatch_Evt043"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_scalper_bulk_cap_044",
            "scalper_bulk_cap_campushackathon",
            "SANDBOX_WEBHOOK_FRAUDVELOCITYGUARD",
            "EntrepreneurCell_FraudVelocityGuard",
            188,
            5,
            1.6,
            87.2,
            "FraudVelocityGuard_CampusHackathon_scalper_bulk_cap_Evt044"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_manual_hold_gate_045",
            "manual_hold_gate_workshoplab",
            "PDF_RENDER_POOL_FRAUDVELOCITYGUARD",
            "RoboticsSociety_FraudVelocityGuard",
            252,
            1,
            1.75,
            82.2,
            "FraudVelocityGuard_WorkshopLab_manual_hold_gate_Evt045"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_card_bin_burst_046",
            "card_bin_burst_careerexpo",
            "TX_PESSIMISTIC_FRAUDVELOCITYGUARD",
            "DataScienceClub_FraudVelocityGuard",
            41,
            2,
            1.9,
            94.7,
            "FraudVelocityGuard_CareerExpo_card_bin_burst_Evt046"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_disposable_mail_047",
            "disposable_mail_alumnisummit",
            "INDEX_COVERED_FRAUDVELOCITYGUARD",
            "AthleticsCouncil_FraudVelocityGuard",
            60,
            3,
            2.05,
            91.2,
            "FraudVelocityGuard_AlumniSummit_disposable_mail_Evt047"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_proxy_ip_mismatch_048",
            "proxy_ip_mismatch_founderpitch",
            "WS_FANOUT_SHARD_FRAUDVELOCITYGUARD",
            "FinTechForum_FraudVelocityGuard",
            89,
            4,
            1.0,
            95.0,
            "FraudVelocityGuard_FounderPitch_proxy_ip_mismatch_Evt048"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_scalper_bulk_cap_049",
            "scalper_bulk_cap_volunteerdrive",
            "BATCH_ASYNC_JOB_FRAUDVELOCITYGUARD",
            "EntrepreneurCell_FraudVelocityGuard",
            148,
            5,
            1.15,
            91.2,
            "FraudVelocityGuard_VolunteerDrive_scalper_bulk_cap_Evt049"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_manual_hold_gate_050",
            "manual_hold_gate_cluborientation",
            "SANDBOX_WEBHOOK_FRAUDVELOCITYGUARD",
            "RoboticsSociety_FraudVelocityGuard",
            212,
            1,
            1.3,
            87.2,
            "FraudVelocityGuard_ClubOrientation_manual_hold_gate_Evt050"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_card_bin_burst_051",
            "card_bin_burst_certificationexam",
            "PDF_RENDER_POOL_FRAUDVELOCITYGUARD",
            "DataScienceClub_FraudVelocityGuard",
            276,
            2,
            1.45,
            82.2,
            "FraudVelocityGuard_CertificationExam_card_bin_burst_Evt051"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_disposable_mail_052",
            "disposable_mail_techsymposium",
            "TX_PESSIMISTIC_FRAUDVELOCITYGUARD",
            "AthleticsCouncil_FraudVelocityGuard",
            65,
            3,
            1.6,
            94.7,
            "FraudVelocityGuard_TechSymposium_disposable_mail_Evt052"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_proxy_ip_mismatch_053",
            "proxy_ip_mismatch_culturalfest",
            "INDEX_COVERED_FRAUDVELOCITYGUARD",
            "FinTechForum_FraudVelocityGuard",
            84,
            4,
            1.75,
            91.2,
            "FraudVelocityGuard_CulturalFest_proxy_ip_mismatch_Evt053"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_scalper_bulk_cap_054",
            "scalper_bulk_cap_sportsleague",
            "WS_FANOUT_SHARD_FRAUDVELOCITYGUARD",
            "EntrepreneurCell_FraudVelocityGuard",
            113,
            5,
            1.9,
            95.0,
            "FraudVelocityGuard_SportsLeague_scalper_bulk_cap_Evt054"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_manual_hold_gate_055",
            "manual_hold_gate_researchcolloquium",
            "BATCH_ASYNC_JOB_FRAUDVELOCITYGUARD",
            "RoboticsSociety_FraudVelocityGuard",
            172,
            1,
            2.05,
            91.2,
            "FraudVelocityGuard_ResearchColloquium_manual_hold_gate_Evt055"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_card_bin_burst_056",
            "card_bin_burst_opensourceday",
            "SANDBOX_WEBHOOK_FRAUDVELOCITYGUARD",
            "DataScienceClub_FraudVelocityGuard",
            236,
            2,
            1.0,
            87.2,
            "FraudVelocityGuard_OpenSourceDay_card_bin_burst_Evt056"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_disposable_mail_057",
            "disposable_mail_keynoteplenary",
            "PDF_RENDER_POOL_FRAUDVELOCITYGUARD",
            "AthleticsCouncil_FraudVelocityGuard",
            300,
            3,
            1.15,
            82.2,
            "FraudVelocityGuard_KeynotePlenary_disposable_mail_Evt057"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_proxy_ip_mismatch_058",
            "proxy_ip_mismatch_paneldebate",
            "TX_PESSIMISTIC_FRAUDVELOCITYGUARD",
            "FinTechForum_FraudVelocityGuard",
            89,
            4,
            1.3,
            94.7,
            "FraudVelocityGuard_PanelDebate_proxy_ip_mismatch_Evt058"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_scalper_bulk_cap_059",
            "scalper_bulk_cap_campushackathon",
            "INDEX_COVERED_FRAUDVELOCITYGUARD",
            "EntrepreneurCell_FraudVelocityGuard",
            108,
            5,
            1.45,
            91.2,
            "FraudVelocityGuard_CampusHackathon_scalper_bulk_cap_Evt059"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_manual_hold_gate_060",
            "manual_hold_gate_workshoplab",
            "WS_FANOUT_SHARD_FRAUDVELOCITYGUARD",
            "RoboticsSociety_FraudVelocityGuard",
            137,
            1,
            1.6,
            95.0,
            "FraudVelocityGuard_WorkshopLab_manual_hold_gate_Evt060"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_card_bin_burst_061",
            "card_bin_burst_careerexpo",
            "BATCH_ASYNC_JOB_FRAUDVELOCITYGUARD",
            "DataScienceClub_FraudVelocityGuard",
            196,
            2,
            1.75,
            91.2,
            "FraudVelocityGuard_CareerExpo_card_bin_burst_Evt061"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_disposable_mail_062",
            "disposable_mail_alumnisummit",
            "SANDBOX_WEBHOOK_FRAUDVELOCITYGUARD",
            "AthleticsCouncil_FraudVelocityGuard",
            260,
            3,
            1.9,
            87.2,
            "FraudVelocityGuard_AlumniSummit_disposable_mail_Evt062"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_proxy_ip_mismatch_063",
            "proxy_ip_mismatch_founderpitch",
            "PDF_RENDER_POOL_FRAUDVELOCITYGUARD",
            "FinTechForum_FraudVelocityGuard",
            240,
            4,
            2.05,
            82.2,
            "FraudVelocityGuard_FounderPitch_proxy_ip_mismatch_Evt063"
        ));
        return entries;
    }

    private static List<FraudVelocityGuardPolicyRule> loadStageDeltaPolicies() {
        List<FraudVelocityGuardPolicyRule> entries = new ArrayList<>(22);
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_scalper_bulk_cap_064",
            "scalper_bulk_cap_careerexpo",
            "INDEX_COVERED_FRAUDVELOCITYGUARD",
            "CyberDefenseLab_FraudVelocityGuard",
            44,
            5,
            1.0,
            92.4,
            "FraudVelocityGuard_CareerExpo_scalper_bulk_cap_Evt064"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_manual_hold_gate_065",
            "manual_hold_gate_alumnisummit",
            "WS_FANOUT_SHARD_FRAUDVELOCITYGUARD",
            "DebateUnion_FraudVelocityGuard",
            73,
            1,
            1.15,
            89.0,
            "FraudVelocityGuard_AlumniSummit_manual_hold_gate_Evt065"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_card_bin_burst_066",
            "card_bin_burst_founderpitch",
            "BATCH_ASYNC_JOB_FRAUDVELOCITYGUARD",
            "DesignCollective_FraudVelocityGuard",
            132,
            2,
            1.3,
            92.4,
            "FraudVelocityGuard_FounderPitch_card_bin_burst_Evt066"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_disposable_mail_067",
            "disposable_mail_volunteerdrive",
            "SANDBOX_WEBHOOK_FRAUDVELOCITYGUARD",
            "CloudNativeChapter_FraudVelocityGuard",
            196,
            3,
            1.45,
            88.4,
            "FraudVelocityGuard_VolunteerDrive_disposable_mail_Evt067"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_proxy_ip_mismatch_068",
            "proxy_ip_mismatch_cluborientation",
            "PDF_RENDER_POOL_FRAUDVELOCITYGUARD",
            "EngineeringGuild_FraudVelocityGuard",
            260,
            4,
            1.6,
            83.4,
            "FraudVelocityGuard_ClubOrientation_proxy_ip_mismatch_Evt068"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_scalper_bulk_cap_069",
            "scalper_bulk_cap_certificationexam",
            "TX_PESSIMISTIC_FRAUDVELOCITYGUARD",
            "CyberDefenseLab_FraudVelocityGuard",
            49,
            5,
            1.75,
            95.9,
            "FraudVelocityGuard_CertificationExam_scalper_bulk_cap_Evt069"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_manual_hold_gate_070",
            "manual_hold_gate_techsymposium",
            "INDEX_COVERED_FRAUDVELOCITYGUARD",
            "DebateUnion_FraudVelocityGuard",
            68,
            1,
            1.9,
            92.4,
            "FraudVelocityGuard_TechSymposium_manual_hold_gate_Evt070"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_card_bin_burst_071",
            "card_bin_burst_culturalfest",
            "WS_FANOUT_SHARD_FRAUDVELOCITYGUARD",
            "DesignCollective_FraudVelocityGuard",
            97,
            2,
            2.05,
            89.0,
            "FraudVelocityGuard_CulturalFest_card_bin_burst_Evt071"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_disposable_mail_072",
            "disposable_mail_sportsleague",
            "BATCH_ASYNC_JOB_FRAUDVELOCITYGUARD",
            "CloudNativeChapter_FraudVelocityGuard",
            156,
            3,
            1.0,
            92.4,
            "FraudVelocityGuard_SportsLeague_disposable_mail_Evt072"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_proxy_ip_mismatch_073",
            "proxy_ip_mismatch_researchcolloquium",
            "SANDBOX_WEBHOOK_FRAUDVELOCITYGUARD",
            "EngineeringGuild_FraudVelocityGuard",
            220,
            4,
            1.15,
            88.4,
            "FraudVelocityGuard_ResearchColloquium_proxy_ip_mismatch_Evt073"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_scalper_bulk_cap_074",
            "scalper_bulk_cap_opensourceday",
            "PDF_RENDER_POOL_FRAUDVELOCITYGUARD",
            "CyberDefenseLab_FraudVelocityGuard",
            284,
            5,
            1.3,
            83.4,
            "FraudVelocityGuard_OpenSourceDay_scalper_bulk_cap_Evt074"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_manual_hold_gate_075",
            "manual_hold_gate_keynoteplenary",
            "TX_PESSIMISTIC_FRAUDVELOCITYGUARD",
            "DebateUnion_FraudVelocityGuard",
            73,
            1,
            1.45,
            95.9,
            "FraudVelocityGuard_KeynotePlenary_manual_hold_gate_Evt075"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_card_bin_burst_076",
            "card_bin_burst_paneldebate",
            "INDEX_COVERED_FRAUDVELOCITYGUARD",
            "DesignCollective_FraudVelocityGuard",
            92,
            2,
            1.6,
            92.4,
            "FraudVelocityGuard_PanelDebate_card_bin_burst_Evt076"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_disposable_mail_077",
            "disposable_mail_campushackathon",
            "WS_FANOUT_SHARD_FRAUDVELOCITYGUARD",
            "CloudNativeChapter_FraudVelocityGuard",
            121,
            3,
            1.75,
            89.0,
            "FraudVelocityGuard_CampusHackathon_disposable_mail_Evt077"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_proxy_ip_mismatch_078",
            "proxy_ip_mismatch_workshoplab",
            "BATCH_ASYNC_JOB_FRAUDVELOCITYGUARD",
            "EngineeringGuild_FraudVelocityGuard",
            180,
            4,
            1.9,
            92.4,
            "FraudVelocityGuard_WorkshopLab_proxy_ip_mismatch_Evt078"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_scalper_bulk_cap_079",
            "scalper_bulk_cap_careerexpo",
            "SANDBOX_WEBHOOK_FRAUDVELOCITYGUARD",
            "CyberDefenseLab_FraudVelocityGuard",
            244,
            5,
            2.05,
            88.4,
            "FraudVelocityGuard_CareerExpo_scalper_bulk_cap_Evt079"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_manual_hold_gate_080",
            "manual_hold_gate_alumnisummit",
            "PDF_RENDER_POOL_FRAUDVELOCITYGUARD",
            "DebateUnion_FraudVelocityGuard",
            308,
            1,
            1.0,
            83.4,
            "FraudVelocityGuard_AlumniSummit_manual_hold_gate_Evt080"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_card_bin_burst_081",
            "card_bin_burst_founderpitch",
            "TX_PESSIMISTIC_FRAUDVELOCITYGUARD",
            "DesignCollective_FraudVelocityGuard",
            97,
            2,
            1.15,
            95.9,
            "FraudVelocityGuard_FounderPitch_card_bin_burst_Evt081"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_disposable_mail_082",
            "disposable_mail_volunteerdrive",
            "INDEX_COVERED_FRAUDVELOCITYGUARD",
            "CloudNativeChapter_FraudVelocityGuard",
            116,
            3,
            1.3,
            92.4,
            "FraudVelocityGuard_VolunteerDrive_disposable_mail_Evt082"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_proxy_ip_mismatch_083",
            "proxy_ip_mismatch_cluborientation",
            "WS_FANOUT_SHARD_FRAUDVELOCITYGUARD",
            "EngineeringGuild_FraudVelocityGuard",
            145,
            4,
            1.45,
            89.0,
            "FraudVelocityGuard_ClubOrientation_proxy_ip_mismatch_Evt083"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_scalper_bulk_cap_084",
            "scalper_bulk_cap_certificationexam",
            "BATCH_ASYNC_JOB_FRAUDVELOCITYGUARD",
            "CyberDefenseLab_FraudVelocityGuard",
            120,
            5,
            1.6,
            92.4,
            "FraudVelocityGuard_CertificationExam_scalper_bulk_cap_Evt084"
        ));
        return entries;
    }

    private static List<FraudVelocityGuardPolicyRule> loadStageEpsilonPolicies() {
        List<FraudVelocityGuardPolicyRule> entries = new ArrayList<>(22);
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_manual_hold_gate_085",
            "manual_hold_gate_volunteerdrive",
            "PDF_RENDER_POOL_FRAUDVELOCITYGUARD",
            "DataScienceClub_FraudVelocityGuard",
            244,
            1,
            1.75,
            84.6,
            "FraudVelocityGuard_VolunteerDrive_manual_hold_gate_Evt085"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_card_bin_burst_086",
            "card_bin_burst_cluborientation",
            "TX_PESSIMISTIC_FRAUDVELOCITYGUARD",
            "AthleticsCouncil_FraudVelocityGuard",
            33,
            2,
            1.9,
            97.0,
            "FraudVelocityGuard_ClubOrientation_card_bin_burst_Evt086"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_disposable_mail_087",
            "disposable_mail_certificationexam",
            "INDEX_COVERED_FRAUDVELOCITYGUARD",
            "FinTechForum_FraudVelocityGuard",
            52,
            3,
            2.05,
            93.6,
            "FraudVelocityGuard_CertificationExam_disposable_mail_Evt087"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_proxy_ip_mismatch_088",
            "proxy_ip_mismatch_techsymposium",
            "WS_FANOUT_SHARD_FRAUDVELOCITYGUARD",
            "EntrepreneurCell_FraudVelocityGuard",
            81,
            4,
            1.0,
            90.2,
            "FraudVelocityGuard_TechSymposium_proxy_ip_mismatch_Evt088"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_scalper_bulk_cap_089",
            "scalper_bulk_cap_culturalfest",
            "BATCH_ASYNC_JOB_FRAUDVELOCITYGUARD",
            "RoboticsSociety_FraudVelocityGuard",
            140,
            5,
            1.15,
            86.4,
            "FraudVelocityGuard_CulturalFest_scalper_bulk_cap_Evt089"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_manual_hold_gate_090",
            "manual_hold_gate_sportsleague",
            "SANDBOX_WEBHOOK_FRAUDVELOCITYGUARD",
            "DataScienceClub_FraudVelocityGuard",
            204,
            1,
            1.3,
            89.6,
            "FraudVelocityGuard_SportsLeague_manual_hold_gate_Evt090"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_card_bin_burst_091",
            "card_bin_burst_researchcolloquium",
            "PDF_RENDER_POOL_FRAUDVELOCITYGUARD",
            "AthleticsCouncil_FraudVelocityGuard",
            268,
            2,
            1.45,
            84.6,
            "FraudVelocityGuard_ResearchColloquium_card_bin_burst_Evt091"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_disposable_mail_092",
            "disposable_mail_opensourceday",
            "TX_PESSIMISTIC_FRAUDVELOCITYGUARD",
            "FinTechForum_FraudVelocityGuard",
            57,
            3,
            1.6,
            97.0,
            "FraudVelocityGuard_OpenSourceDay_disposable_mail_Evt092"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_proxy_ip_mismatch_093",
            "proxy_ip_mismatch_keynoteplenary",
            "INDEX_COVERED_FRAUDVELOCITYGUARD",
            "EntrepreneurCell_FraudVelocityGuard",
            76,
            4,
            1.75,
            93.6,
            "FraudVelocityGuard_KeynotePlenary_proxy_ip_mismatch_Evt093"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_scalper_bulk_cap_094",
            "scalper_bulk_cap_paneldebate",
            "WS_FANOUT_SHARD_FRAUDVELOCITYGUARD",
            "RoboticsSociety_FraudVelocityGuard",
            105,
            5,
            1.9,
            90.2,
            "FraudVelocityGuard_PanelDebate_scalper_bulk_cap_Evt094"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_manual_hold_gate_095",
            "manual_hold_gate_campushackathon",
            "BATCH_ASYNC_JOB_FRAUDVELOCITYGUARD",
            "DataScienceClub_FraudVelocityGuard",
            164,
            1,
            2.05,
            86.4,
            "FraudVelocityGuard_CampusHackathon_manual_hold_gate_Evt095"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_card_bin_burst_096",
            "card_bin_burst_workshoplab",
            "SANDBOX_WEBHOOK_FRAUDVELOCITYGUARD",
            "AthleticsCouncil_FraudVelocityGuard",
            228,
            2,
            1.0,
            89.6,
            "FraudVelocityGuard_WorkshopLab_card_bin_burst_Evt096"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_disposable_mail_097",
            "disposable_mail_careerexpo",
            "PDF_RENDER_POOL_FRAUDVELOCITYGUARD",
            "FinTechForum_FraudVelocityGuard",
            292,
            3,
            1.15,
            84.6,
            "FraudVelocityGuard_CareerExpo_disposable_mail_Evt097"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_proxy_ip_mismatch_098",
            "proxy_ip_mismatch_alumnisummit",
            "TX_PESSIMISTIC_FRAUDVELOCITYGUARD",
            "EntrepreneurCell_FraudVelocityGuard",
            81,
            4,
            1.3,
            97.0,
            "FraudVelocityGuard_AlumniSummit_proxy_ip_mismatch_Evt098"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_scalper_bulk_cap_099",
            "scalper_bulk_cap_founderpitch",
            "INDEX_COVERED_FRAUDVELOCITYGUARD",
            "RoboticsSociety_FraudVelocityGuard",
            100,
            5,
            1.45,
            93.6,
            "FraudVelocityGuard_FounderPitch_scalper_bulk_cap_Evt099"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_manual_hold_gate_100",
            "manual_hold_gate_volunteerdrive",
            "WS_FANOUT_SHARD_FRAUDVELOCITYGUARD",
            "DataScienceClub_FraudVelocityGuard",
            129,
            1,
            1.6,
            90.2,
            "FraudVelocityGuard_VolunteerDrive_manual_hold_gate_Evt100"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_card_bin_burst_101",
            "card_bin_burst_cluborientation",
            "BATCH_ASYNC_JOB_FRAUDVELOCITYGUARD",
            "AthleticsCouncil_FraudVelocityGuard",
            188,
            2,
            1.75,
            86.4,
            "FraudVelocityGuard_ClubOrientation_card_bin_burst_Evt101"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_disposable_mail_102",
            "disposable_mail_certificationexam",
            "SANDBOX_WEBHOOK_FRAUDVELOCITYGUARD",
            "FinTechForum_FraudVelocityGuard",
            252,
            3,
            1.9,
            89.6,
            "FraudVelocityGuard_CertificationExam_disposable_mail_Evt102"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_proxy_ip_mismatch_103",
            "proxy_ip_mismatch_techsymposium",
            "PDF_RENDER_POOL_FRAUDVELOCITYGUARD",
            "EntrepreneurCell_FraudVelocityGuard",
            316,
            4,
            2.05,
            84.6,
            "FraudVelocityGuard_TechSymposium_proxy_ip_mismatch_Evt103"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_scalper_bulk_cap_104",
            "scalper_bulk_cap_culturalfest",
            "TX_PESSIMISTIC_FRAUDVELOCITYGUARD",
            "RoboticsSociety_FraudVelocityGuard",
            105,
            5,
            1.0,
            97.0,
            "FraudVelocityGuard_CulturalFest_scalper_bulk_cap_Evt104"
        ));
        entries.add(new FraudVelocityGuardPolicyRule(
            "es_fraud_velocity_guard_manual_hold_gate_105",
            "manual_hold_gate_sportsleague",
            "INDEX_COVERED_FRAUDVELOCITYGUARD",
            "DataScienceClub_FraudVelocityGuard",
            40,
            1,
            1.15,
            93.6,
            "FraudVelocityGuard_SportsLeague_manual_hold_gate_Evt105"
        ));
        return entries;
    }

    public double computeFraudVelocityGuardCardBinBurstSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for FraudVelocityGuard.card_bin_burst");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeFraudVelocityGuardDisposableMailSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for FraudVelocityGuard.disposable_mail");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeFraudVelocityGuardProxyIpMismatchSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for FraudVelocityGuard.proxy_ip_mismatch");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeFraudVelocityGuardScalperBulkCapSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for FraudVelocityGuard.scalper_bulk_cap");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeFraudVelocityGuardManualHoldGateSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for FraudVelocityGuard.manual_hold_gate");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
