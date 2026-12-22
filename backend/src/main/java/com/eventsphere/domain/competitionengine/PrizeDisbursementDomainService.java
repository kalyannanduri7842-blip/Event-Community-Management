package com.eventsphere.domain.competitionengine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class PrizeDisbursementDomainService {

    public record PrizeDisbursementPolicyRule(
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

    public record PrizeDisbursementAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<PrizeDisbursementPolicyRule> violations
    ) {}

    private final Map<String, PrizeDisbursementPolicyRule> policyCatalog = new LinkedHashMap<>();

    public PrizeDisbursementDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<PrizeDisbursementPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public PrizeDisbursementAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<PrizeDisbursementPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new PrizeDisbursementAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<PrizeDisbursementPolicyRule> loadStageAlphaPolicies() {
        List<PrizeDisbursementPolicyRule> entries = new ArrayList<>(22);
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_team_split_equal_001",
            "team_split_equal_techsymposium",
            "INDEX_COVERED_PRIZEDISBURSEMENT",
            "RoboticsSociety_PrizeDisbursement",
            44,
            2,
            1.15,
            96.0,
            "PrizeDisbursement_TechSymposium_team_split_equal_Evt001"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_kyc_pan_tax_tds_002",
            "kyc_pan_tax_tds_culturalfest",
            "WS_FANOUT_SHARD_PRIZEDISBURSEMENT",
            "DataScienceClub_PrizeDisbursement",
            73,
            3,
            1.3,
            92.6,
            "PrizeDisbursement_CulturalFest_kyc_pan_tax_tds_Evt002"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_sponsor_bounty_003",
            "sponsor_bounty_sportsleague",
            "BATCH_ASYNC_JOB_PRIZEDISBURSEMENT",
            "AthleticsCouncil_PrizeDisbursement",
            132,
            4,
            1.45,
            88.8,
            "PrizeDisbursement_SportsLeague_sponsor_bounty_Evt003"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_grant_milestone_004",
            "grant_milestone_researchcolloquium",
            "SANDBOX_WEBHOOK_PRIZEDISBURSEMENT",
            "FinTechForum_PrizeDisbursement",
            196,
            5,
            1.6,
            84.8,
            "PrizeDisbursement_ResearchColloquium_grant_milestone_Evt004"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_winner_cert_mint_005",
            "winner_cert_mint_opensourceday",
            "PDF_RENDER_POOL_PRIZEDISBURSEMENT",
            "EntrepreneurCell_PrizeDisbursement",
            260,
            1,
            1.75,
            79.8,
            "PrizeDisbursement_OpenSourceDay_winner_cert_mint_Evt005"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_team_split_equal_006",
            "team_split_equal_keynoteplenary",
            "TX_PESSIMISTIC_PRIZEDISBURSEMENT",
            "RoboticsSociety_PrizeDisbursement",
            49,
            2,
            1.9,
            97.0,
            "PrizeDisbursement_KeynotePlenary_team_split_equal_Evt006"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_kyc_pan_tax_tds_007",
            "kyc_pan_tax_tds_paneldebate",
            "INDEX_COVERED_PRIZEDISBURSEMENT",
            "DataScienceClub_PrizeDisbursement",
            68,
            3,
            2.05,
            96.0,
            "PrizeDisbursement_PanelDebate_kyc_pan_tax_tds_Evt007"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_sponsor_bounty_008",
            "sponsor_bounty_campushackathon",
            "WS_FANOUT_SHARD_PRIZEDISBURSEMENT",
            "AthleticsCouncil_PrizeDisbursement",
            97,
            4,
            1.0,
            92.6,
            "PrizeDisbursement_CampusHackathon_sponsor_bounty_Evt008"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_grant_milestone_009",
            "grant_milestone_workshoplab",
            "BATCH_ASYNC_JOB_PRIZEDISBURSEMENT",
            "FinTechForum_PrizeDisbursement",
            156,
            5,
            1.15,
            88.8,
            "PrizeDisbursement_WorkshopLab_grant_milestone_Evt009"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_winner_cert_mint_010",
            "winner_cert_mint_careerexpo",
            "SANDBOX_WEBHOOK_PRIZEDISBURSEMENT",
            "EntrepreneurCell_PrizeDisbursement",
            220,
            1,
            1.3,
            84.8,
            "PrizeDisbursement_CareerExpo_winner_cert_mint_Evt010"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_team_split_equal_011",
            "team_split_equal_alumnisummit",
            "PDF_RENDER_POOL_PRIZEDISBURSEMENT",
            "RoboticsSociety_PrizeDisbursement",
            284,
            2,
            1.45,
            79.8,
            "PrizeDisbursement_AlumniSummit_team_split_equal_Evt011"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_kyc_pan_tax_tds_012",
            "kyc_pan_tax_tds_founderpitch",
            "TX_PESSIMISTIC_PRIZEDISBURSEMENT",
            "DataScienceClub_PrizeDisbursement",
            73,
            3,
            1.6,
            97.0,
            "PrizeDisbursement_FounderPitch_kyc_pan_tax_tds_Evt012"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_sponsor_bounty_013",
            "sponsor_bounty_volunteerdrive",
            "INDEX_COVERED_PRIZEDISBURSEMENT",
            "AthleticsCouncil_PrizeDisbursement",
            92,
            4,
            1.75,
            96.0,
            "PrizeDisbursement_VolunteerDrive_sponsor_bounty_Evt013"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_grant_milestone_014",
            "grant_milestone_cluborientation",
            "WS_FANOUT_SHARD_PRIZEDISBURSEMENT",
            "FinTechForum_PrizeDisbursement",
            121,
            5,
            1.9,
            92.6,
            "PrizeDisbursement_ClubOrientation_grant_milestone_Evt014"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_winner_cert_mint_015",
            "winner_cert_mint_certificationexam",
            "BATCH_ASYNC_JOB_PRIZEDISBURSEMENT",
            "EntrepreneurCell_PrizeDisbursement",
            180,
            1,
            2.05,
            88.8,
            "PrizeDisbursement_CertificationExam_winner_cert_mint_Evt015"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_team_split_equal_016",
            "team_split_equal_techsymposium",
            "SANDBOX_WEBHOOK_PRIZEDISBURSEMENT",
            "RoboticsSociety_PrizeDisbursement",
            244,
            2,
            1.0,
            84.8,
            "PrizeDisbursement_TechSymposium_team_split_equal_Evt016"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_kyc_pan_tax_tds_017",
            "kyc_pan_tax_tds_culturalfest",
            "PDF_RENDER_POOL_PRIZEDISBURSEMENT",
            "DataScienceClub_PrizeDisbursement",
            308,
            3,
            1.15,
            79.8,
            "PrizeDisbursement_CulturalFest_kyc_pan_tax_tds_Evt017"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_sponsor_bounty_018",
            "sponsor_bounty_sportsleague",
            "TX_PESSIMISTIC_PRIZEDISBURSEMENT",
            "AthleticsCouncil_PrizeDisbursement",
            97,
            4,
            1.3,
            97.0,
            "PrizeDisbursement_SportsLeague_sponsor_bounty_Evt018"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_grant_milestone_019",
            "grant_milestone_researchcolloquium",
            "INDEX_COVERED_PRIZEDISBURSEMENT",
            "FinTechForum_PrizeDisbursement",
            116,
            5,
            1.45,
            96.0,
            "PrizeDisbursement_ResearchColloquium_grant_milestone_Evt019"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_winner_cert_mint_020",
            "winner_cert_mint_opensourceday",
            "WS_FANOUT_SHARD_PRIZEDISBURSEMENT",
            "EntrepreneurCell_PrizeDisbursement",
            145,
            1,
            1.6,
            92.6,
            "PrizeDisbursement_OpenSourceDay_winner_cert_mint_Evt020"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_team_split_equal_021",
            "team_split_equal_keynoteplenary",
            "BATCH_ASYNC_JOB_PRIZEDISBURSEMENT",
            "RoboticsSociety_PrizeDisbursement",
            120,
            2,
            1.75,
            88.8,
            "PrizeDisbursement_KeynotePlenary_team_split_equal_Evt021"
        ));
        return entries;
    }

    private static List<PrizeDisbursementPolicyRule> loadStageBetaPolicies() {
        List<PrizeDisbursementPolicyRule> entries = new ArrayList<>(22);
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_kyc_pan_tax_tds_022",
            "kyc_pan_tax_tds_researchcolloquium",
            "PDF_RENDER_POOL_PRIZEDISBURSEMENT",
            "DesignCollective_PrizeDisbursement",
            244,
            3,
            1.9,
            81.0,
            "PrizeDisbursement_ResearchColloquium_kyc_pan_tax_tds_Evt022"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_sponsor_bounty_023",
            "sponsor_bounty_opensourceday",
            "TX_PESSIMISTIC_PRIZEDISBURSEMENT",
            "CloudNativeChapter_PrizeDisbursement",
            33,
            4,
            2.05,
            93.5,
            "PrizeDisbursement_OpenSourceDay_sponsor_bounty_Evt023"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_grant_milestone_024",
            "grant_milestone_keynoteplenary",
            "INDEX_COVERED_PRIZEDISBURSEMENT",
            "EngineeringGuild_PrizeDisbursement",
            52,
            5,
            1.0,
            97.0,
            "PrizeDisbursement_KeynotePlenary_grant_milestone_Evt024"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_winner_cert_mint_025",
            "winner_cert_mint_paneldebate",
            "WS_FANOUT_SHARD_PRIZEDISBURSEMENT",
            "CyberDefenseLab_PrizeDisbursement",
            81,
            1,
            1.15,
            93.8,
            "PrizeDisbursement_PanelDebate_winner_cert_mint_Evt025"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_team_split_equal_026",
            "team_split_equal_campushackathon",
            "BATCH_ASYNC_JOB_PRIZEDISBURSEMENT",
            "DebateUnion_PrizeDisbursement",
            140,
            2,
            1.3,
            90.0,
            "PrizeDisbursement_CampusHackathon_team_split_equal_Evt026"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_kyc_pan_tax_tds_027",
            "kyc_pan_tax_tds_workshoplab",
            "SANDBOX_WEBHOOK_PRIZEDISBURSEMENT",
            "DesignCollective_PrizeDisbursement",
            204,
            3,
            1.45,
            86.0,
            "PrizeDisbursement_WorkshopLab_kyc_pan_tax_tds_Evt027"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_sponsor_bounty_028",
            "sponsor_bounty_careerexpo",
            "PDF_RENDER_POOL_PRIZEDISBURSEMENT",
            "CloudNativeChapter_PrizeDisbursement",
            268,
            4,
            1.6,
            81.0,
            "PrizeDisbursement_CareerExpo_sponsor_bounty_Evt028"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_grant_milestone_029",
            "grant_milestone_alumnisummit",
            "TX_PESSIMISTIC_PRIZEDISBURSEMENT",
            "EngineeringGuild_PrizeDisbursement",
            57,
            5,
            1.75,
            93.5,
            "PrizeDisbursement_AlumniSummit_grant_milestone_Evt029"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_winner_cert_mint_030",
            "winner_cert_mint_founderpitch",
            "INDEX_COVERED_PRIZEDISBURSEMENT",
            "CyberDefenseLab_PrizeDisbursement",
            76,
            1,
            1.9,
            97.0,
            "PrizeDisbursement_FounderPitch_winner_cert_mint_Evt030"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_team_split_equal_031",
            "team_split_equal_volunteerdrive",
            "WS_FANOUT_SHARD_PRIZEDISBURSEMENT",
            "DebateUnion_PrizeDisbursement",
            105,
            2,
            2.05,
            93.8,
            "PrizeDisbursement_VolunteerDrive_team_split_equal_Evt031"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_kyc_pan_tax_tds_032",
            "kyc_pan_tax_tds_cluborientation",
            "BATCH_ASYNC_JOB_PRIZEDISBURSEMENT",
            "DesignCollective_PrizeDisbursement",
            164,
            3,
            1.0,
            90.0,
            "PrizeDisbursement_ClubOrientation_kyc_pan_tax_tds_Evt032"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_sponsor_bounty_033",
            "sponsor_bounty_certificationexam",
            "SANDBOX_WEBHOOK_PRIZEDISBURSEMENT",
            "CloudNativeChapter_PrizeDisbursement",
            228,
            4,
            1.15,
            86.0,
            "PrizeDisbursement_CertificationExam_sponsor_bounty_Evt033"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_grant_milestone_034",
            "grant_milestone_techsymposium",
            "PDF_RENDER_POOL_PRIZEDISBURSEMENT",
            "EngineeringGuild_PrizeDisbursement",
            292,
            5,
            1.3,
            81.0,
            "PrizeDisbursement_TechSymposium_grant_milestone_Evt034"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_winner_cert_mint_035",
            "winner_cert_mint_culturalfest",
            "TX_PESSIMISTIC_PRIZEDISBURSEMENT",
            "CyberDefenseLab_PrizeDisbursement",
            81,
            1,
            1.45,
            93.5,
            "PrizeDisbursement_CulturalFest_winner_cert_mint_Evt035"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_team_split_equal_036",
            "team_split_equal_sportsleague",
            "INDEX_COVERED_PRIZEDISBURSEMENT",
            "DebateUnion_PrizeDisbursement",
            100,
            2,
            1.6,
            97.0,
            "PrizeDisbursement_SportsLeague_team_split_equal_Evt036"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_kyc_pan_tax_tds_037",
            "kyc_pan_tax_tds_researchcolloquium",
            "WS_FANOUT_SHARD_PRIZEDISBURSEMENT",
            "DesignCollective_PrizeDisbursement",
            129,
            3,
            1.75,
            93.8,
            "PrizeDisbursement_ResearchColloquium_kyc_pan_tax_tds_Evt037"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_sponsor_bounty_038",
            "sponsor_bounty_opensourceday",
            "BATCH_ASYNC_JOB_PRIZEDISBURSEMENT",
            "CloudNativeChapter_PrizeDisbursement",
            188,
            4,
            1.9,
            90.0,
            "PrizeDisbursement_OpenSourceDay_sponsor_bounty_Evt038"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_grant_milestone_039",
            "grant_milestone_keynoteplenary",
            "SANDBOX_WEBHOOK_PRIZEDISBURSEMENT",
            "EngineeringGuild_PrizeDisbursement",
            252,
            5,
            2.05,
            86.0,
            "PrizeDisbursement_KeynotePlenary_grant_milestone_Evt039"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_winner_cert_mint_040",
            "winner_cert_mint_paneldebate",
            "PDF_RENDER_POOL_PRIZEDISBURSEMENT",
            "CyberDefenseLab_PrizeDisbursement",
            316,
            1,
            1.0,
            81.0,
            "PrizeDisbursement_PanelDebate_winner_cert_mint_Evt040"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_team_split_equal_041",
            "team_split_equal_campushackathon",
            "TX_PESSIMISTIC_PRIZEDISBURSEMENT",
            "DebateUnion_PrizeDisbursement",
            105,
            2,
            1.15,
            93.5,
            "PrizeDisbursement_CampusHackathon_team_split_equal_Evt041"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_kyc_pan_tax_tds_042",
            "kyc_pan_tax_tds_workshoplab",
            "INDEX_COVERED_PRIZEDISBURSEMENT",
            "DesignCollective_PrizeDisbursement",
            40,
            3,
            1.3,
            97.0,
            "PrizeDisbursement_WorkshopLab_kyc_pan_tax_tds_Evt042"
        ));
        return entries;
    }

    private static List<PrizeDisbursementPolicyRule> loadStageGammaPolicies() {
        List<PrizeDisbursementPolicyRule> entries = new ArrayList<>(22);
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_sponsor_bounty_043",
            "sponsor_bounty_paneldebate",
            "BATCH_ASYNC_JOB_PRIZEDISBURSEMENT",
            "FinTechForum_PrizeDisbursement",
            124,
            4,
            1.45,
            91.2,
            "PrizeDisbursement_PanelDebate_sponsor_bounty_Evt043"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_grant_milestone_044",
            "grant_milestone_campushackathon",
            "SANDBOX_WEBHOOK_PRIZEDISBURSEMENT",
            "EntrepreneurCell_PrizeDisbursement",
            188,
            5,
            1.6,
            87.2,
            "PrizeDisbursement_CampusHackathon_grant_milestone_Evt044"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_winner_cert_mint_045",
            "winner_cert_mint_workshoplab",
            "PDF_RENDER_POOL_PRIZEDISBURSEMENT",
            "RoboticsSociety_PrizeDisbursement",
            252,
            1,
            1.75,
            82.2,
            "PrizeDisbursement_WorkshopLab_winner_cert_mint_Evt045"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_team_split_equal_046",
            "team_split_equal_careerexpo",
            "TX_PESSIMISTIC_PRIZEDISBURSEMENT",
            "DataScienceClub_PrizeDisbursement",
            41,
            2,
            1.9,
            94.7,
            "PrizeDisbursement_CareerExpo_team_split_equal_Evt046"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_kyc_pan_tax_tds_047",
            "kyc_pan_tax_tds_alumnisummit",
            "INDEX_COVERED_PRIZEDISBURSEMENT",
            "AthleticsCouncil_PrizeDisbursement",
            60,
            3,
            2.05,
            91.2,
            "PrizeDisbursement_AlumniSummit_kyc_pan_tax_tds_Evt047"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_sponsor_bounty_048",
            "sponsor_bounty_founderpitch",
            "WS_FANOUT_SHARD_PRIZEDISBURSEMENT",
            "FinTechForum_PrizeDisbursement",
            89,
            4,
            1.0,
            95.0,
            "PrizeDisbursement_FounderPitch_sponsor_bounty_Evt048"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_grant_milestone_049",
            "grant_milestone_volunteerdrive",
            "BATCH_ASYNC_JOB_PRIZEDISBURSEMENT",
            "EntrepreneurCell_PrizeDisbursement",
            148,
            5,
            1.15,
            91.2,
            "PrizeDisbursement_VolunteerDrive_grant_milestone_Evt049"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_winner_cert_mint_050",
            "winner_cert_mint_cluborientation",
            "SANDBOX_WEBHOOK_PRIZEDISBURSEMENT",
            "RoboticsSociety_PrizeDisbursement",
            212,
            1,
            1.3,
            87.2,
            "PrizeDisbursement_ClubOrientation_winner_cert_mint_Evt050"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_team_split_equal_051",
            "team_split_equal_certificationexam",
            "PDF_RENDER_POOL_PRIZEDISBURSEMENT",
            "DataScienceClub_PrizeDisbursement",
            276,
            2,
            1.45,
            82.2,
            "PrizeDisbursement_CertificationExam_team_split_equal_Evt051"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_kyc_pan_tax_tds_052",
            "kyc_pan_tax_tds_techsymposium",
            "TX_PESSIMISTIC_PRIZEDISBURSEMENT",
            "AthleticsCouncil_PrizeDisbursement",
            65,
            3,
            1.6,
            94.7,
            "PrizeDisbursement_TechSymposium_kyc_pan_tax_tds_Evt052"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_sponsor_bounty_053",
            "sponsor_bounty_culturalfest",
            "INDEX_COVERED_PRIZEDISBURSEMENT",
            "FinTechForum_PrizeDisbursement",
            84,
            4,
            1.75,
            91.2,
            "PrizeDisbursement_CulturalFest_sponsor_bounty_Evt053"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_grant_milestone_054",
            "grant_milestone_sportsleague",
            "WS_FANOUT_SHARD_PRIZEDISBURSEMENT",
            "EntrepreneurCell_PrizeDisbursement",
            113,
            5,
            1.9,
            95.0,
            "PrizeDisbursement_SportsLeague_grant_milestone_Evt054"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_winner_cert_mint_055",
            "winner_cert_mint_researchcolloquium",
            "BATCH_ASYNC_JOB_PRIZEDISBURSEMENT",
            "RoboticsSociety_PrizeDisbursement",
            172,
            1,
            2.05,
            91.2,
            "PrizeDisbursement_ResearchColloquium_winner_cert_mint_Evt055"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_team_split_equal_056",
            "team_split_equal_opensourceday",
            "SANDBOX_WEBHOOK_PRIZEDISBURSEMENT",
            "DataScienceClub_PrizeDisbursement",
            236,
            2,
            1.0,
            87.2,
            "PrizeDisbursement_OpenSourceDay_team_split_equal_Evt056"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_kyc_pan_tax_tds_057",
            "kyc_pan_tax_tds_keynoteplenary",
            "PDF_RENDER_POOL_PRIZEDISBURSEMENT",
            "AthleticsCouncil_PrizeDisbursement",
            300,
            3,
            1.15,
            82.2,
            "PrizeDisbursement_KeynotePlenary_kyc_pan_tax_tds_Evt057"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_sponsor_bounty_058",
            "sponsor_bounty_paneldebate",
            "TX_PESSIMISTIC_PRIZEDISBURSEMENT",
            "FinTechForum_PrizeDisbursement",
            89,
            4,
            1.3,
            94.7,
            "PrizeDisbursement_PanelDebate_sponsor_bounty_Evt058"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_grant_milestone_059",
            "grant_milestone_campushackathon",
            "INDEX_COVERED_PRIZEDISBURSEMENT",
            "EntrepreneurCell_PrizeDisbursement",
            108,
            5,
            1.45,
            91.2,
            "PrizeDisbursement_CampusHackathon_grant_milestone_Evt059"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_winner_cert_mint_060",
            "winner_cert_mint_workshoplab",
            "WS_FANOUT_SHARD_PRIZEDISBURSEMENT",
            "RoboticsSociety_PrizeDisbursement",
            137,
            1,
            1.6,
            95.0,
            "PrizeDisbursement_WorkshopLab_winner_cert_mint_Evt060"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_team_split_equal_061",
            "team_split_equal_careerexpo",
            "BATCH_ASYNC_JOB_PRIZEDISBURSEMENT",
            "DataScienceClub_PrizeDisbursement",
            196,
            2,
            1.75,
            91.2,
            "PrizeDisbursement_CareerExpo_team_split_equal_Evt061"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_kyc_pan_tax_tds_062",
            "kyc_pan_tax_tds_alumnisummit",
            "SANDBOX_WEBHOOK_PRIZEDISBURSEMENT",
            "AthleticsCouncil_PrizeDisbursement",
            260,
            3,
            1.9,
            87.2,
            "PrizeDisbursement_AlumniSummit_kyc_pan_tax_tds_Evt062"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_sponsor_bounty_063",
            "sponsor_bounty_founderpitch",
            "PDF_RENDER_POOL_PRIZEDISBURSEMENT",
            "FinTechForum_PrizeDisbursement",
            240,
            4,
            2.05,
            82.2,
            "PrizeDisbursement_FounderPitch_sponsor_bounty_Evt063"
        ));
        return entries;
    }

    private static List<PrizeDisbursementPolicyRule> loadStageDeltaPolicies() {
        List<PrizeDisbursementPolicyRule> entries = new ArrayList<>(22);
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_grant_milestone_064",
            "grant_milestone_careerexpo",
            "INDEX_COVERED_PRIZEDISBURSEMENT",
            "CyberDefenseLab_PrizeDisbursement",
            44,
            5,
            1.0,
            92.4,
            "PrizeDisbursement_CareerExpo_grant_milestone_Evt064"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_winner_cert_mint_065",
            "winner_cert_mint_alumnisummit",
            "WS_FANOUT_SHARD_PRIZEDISBURSEMENT",
            "DebateUnion_PrizeDisbursement",
            73,
            1,
            1.15,
            89.0,
            "PrizeDisbursement_AlumniSummit_winner_cert_mint_Evt065"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_team_split_equal_066",
            "team_split_equal_founderpitch",
            "BATCH_ASYNC_JOB_PRIZEDISBURSEMENT",
            "DesignCollective_PrizeDisbursement",
            132,
            2,
            1.3,
            92.4,
            "PrizeDisbursement_FounderPitch_team_split_equal_Evt066"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_kyc_pan_tax_tds_067",
            "kyc_pan_tax_tds_volunteerdrive",
            "SANDBOX_WEBHOOK_PRIZEDISBURSEMENT",
            "CloudNativeChapter_PrizeDisbursement",
            196,
            3,
            1.45,
            88.4,
            "PrizeDisbursement_VolunteerDrive_kyc_pan_tax_tds_Evt067"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_sponsor_bounty_068",
            "sponsor_bounty_cluborientation",
            "PDF_RENDER_POOL_PRIZEDISBURSEMENT",
            "EngineeringGuild_PrizeDisbursement",
            260,
            4,
            1.6,
            83.4,
            "PrizeDisbursement_ClubOrientation_sponsor_bounty_Evt068"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_grant_milestone_069",
            "grant_milestone_certificationexam",
            "TX_PESSIMISTIC_PRIZEDISBURSEMENT",
            "CyberDefenseLab_PrizeDisbursement",
            49,
            5,
            1.75,
            95.9,
            "PrizeDisbursement_CertificationExam_grant_milestone_Evt069"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_winner_cert_mint_070",
            "winner_cert_mint_techsymposium",
            "INDEX_COVERED_PRIZEDISBURSEMENT",
            "DebateUnion_PrizeDisbursement",
            68,
            1,
            1.9,
            92.4,
            "PrizeDisbursement_TechSymposium_winner_cert_mint_Evt070"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_team_split_equal_071",
            "team_split_equal_culturalfest",
            "WS_FANOUT_SHARD_PRIZEDISBURSEMENT",
            "DesignCollective_PrizeDisbursement",
            97,
            2,
            2.05,
            89.0,
            "PrizeDisbursement_CulturalFest_team_split_equal_Evt071"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_kyc_pan_tax_tds_072",
            "kyc_pan_tax_tds_sportsleague",
            "BATCH_ASYNC_JOB_PRIZEDISBURSEMENT",
            "CloudNativeChapter_PrizeDisbursement",
            156,
            3,
            1.0,
            92.4,
            "PrizeDisbursement_SportsLeague_kyc_pan_tax_tds_Evt072"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_sponsor_bounty_073",
            "sponsor_bounty_researchcolloquium",
            "SANDBOX_WEBHOOK_PRIZEDISBURSEMENT",
            "EngineeringGuild_PrizeDisbursement",
            220,
            4,
            1.15,
            88.4,
            "PrizeDisbursement_ResearchColloquium_sponsor_bounty_Evt073"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_grant_milestone_074",
            "grant_milestone_opensourceday",
            "PDF_RENDER_POOL_PRIZEDISBURSEMENT",
            "CyberDefenseLab_PrizeDisbursement",
            284,
            5,
            1.3,
            83.4,
            "PrizeDisbursement_OpenSourceDay_grant_milestone_Evt074"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_winner_cert_mint_075",
            "winner_cert_mint_keynoteplenary",
            "TX_PESSIMISTIC_PRIZEDISBURSEMENT",
            "DebateUnion_PrizeDisbursement",
            73,
            1,
            1.45,
            95.9,
            "PrizeDisbursement_KeynotePlenary_winner_cert_mint_Evt075"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_team_split_equal_076",
            "team_split_equal_paneldebate",
            "INDEX_COVERED_PRIZEDISBURSEMENT",
            "DesignCollective_PrizeDisbursement",
            92,
            2,
            1.6,
            92.4,
            "PrizeDisbursement_PanelDebate_team_split_equal_Evt076"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_kyc_pan_tax_tds_077",
            "kyc_pan_tax_tds_campushackathon",
            "WS_FANOUT_SHARD_PRIZEDISBURSEMENT",
            "CloudNativeChapter_PrizeDisbursement",
            121,
            3,
            1.75,
            89.0,
            "PrizeDisbursement_CampusHackathon_kyc_pan_tax_tds_Evt077"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_sponsor_bounty_078",
            "sponsor_bounty_workshoplab",
            "BATCH_ASYNC_JOB_PRIZEDISBURSEMENT",
            "EngineeringGuild_PrizeDisbursement",
            180,
            4,
            1.9,
            92.4,
            "PrizeDisbursement_WorkshopLab_sponsor_bounty_Evt078"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_grant_milestone_079",
            "grant_milestone_careerexpo",
            "SANDBOX_WEBHOOK_PRIZEDISBURSEMENT",
            "CyberDefenseLab_PrizeDisbursement",
            244,
            5,
            2.05,
            88.4,
            "PrizeDisbursement_CareerExpo_grant_milestone_Evt079"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_winner_cert_mint_080",
            "winner_cert_mint_alumnisummit",
            "PDF_RENDER_POOL_PRIZEDISBURSEMENT",
            "DebateUnion_PrizeDisbursement",
            308,
            1,
            1.0,
            83.4,
            "PrizeDisbursement_AlumniSummit_winner_cert_mint_Evt080"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_team_split_equal_081",
            "team_split_equal_founderpitch",
            "TX_PESSIMISTIC_PRIZEDISBURSEMENT",
            "DesignCollective_PrizeDisbursement",
            97,
            2,
            1.15,
            95.9,
            "PrizeDisbursement_FounderPitch_team_split_equal_Evt081"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_kyc_pan_tax_tds_082",
            "kyc_pan_tax_tds_volunteerdrive",
            "INDEX_COVERED_PRIZEDISBURSEMENT",
            "CloudNativeChapter_PrizeDisbursement",
            116,
            3,
            1.3,
            92.4,
            "PrizeDisbursement_VolunteerDrive_kyc_pan_tax_tds_Evt082"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_sponsor_bounty_083",
            "sponsor_bounty_cluborientation",
            "WS_FANOUT_SHARD_PRIZEDISBURSEMENT",
            "EngineeringGuild_PrizeDisbursement",
            145,
            4,
            1.45,
            89.0,
            "PrizeDisbursement_ClubOrientation_sponsor_bounty_Evt083"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_grant_milestone_084",
            "grant_milestone_certificationexam",
            "BATCH_ASYNC_JOB_PRIZEDISBURSEMENT",
            "CyberDefenseLab_PrizeDisbursement",
            120,
            5,
            1.6,
            92.4,
            "PrizeDisbursement_CertificationExam_grant_milestone_Evt084"
        ));
        return entries;
    }

    private static List<PrizeDisbursementPolicyRule> loadStageEpsilonPolicies() {
        List<PrizeDisbursementPolicyRule> entries = new ArrayList<>(22);
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_winner_cert_mint_085",
            "winner_cert_mint_volunteerdrive",
            "PDF_RENDER_POOL_PRIZEDISBURSEMENT",
            "DataScienceClub_PrizeDisbursement",
            244,
            1,
            1.75,
            84.6,
            "PrizeDisbursement_VolunteerDrive_winner_cert_mint_Evt085"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_team_split_equal_086",
            "team_split_equal_cluborientation",
            "TX_PESSIMISTIC_PRIZEDISBURSEMENT",
            "AthleticsCouncil_PrizeDisbursement",
            33,
            2,
            1.9,
            97.0,
            "PrizeDisbursement_ClubOrientation_team_split_equal_Evt086"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_kyc_pan_tax_tds_087",
            "kyc_pan_tax_tds_certificationexam",
            "INDEX_COVERED_PRIZEDISBURSEMENT",
            "FinTechForum_PrizeDisbursement",
            52,
            3,
            2.05,
            93.6,
            "PrizeDisbursement_CertificationExam_kyc_pan_tax_tds_Evt087"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_sponsor_bounty_088",
            "sponsor_bounty_techsymposium",
            "WS_FANOUT_SHARD_PRIZEDISBURSEMENT",
            "EntrepreneurCell_PrizeDisbursement",
            81,
            4,
            1.0,
            90.2,
            "PrizeDisbursement_TechSymposium_sponsor_bounty_Evt088"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_grant_milestone_089",
            "grant_milestone_culturalfest",
            "BATCH_ASYNC_JOB_PRIZEDISBURSEMENT",
            "RoboticsSociety_PrizeDisbursement",
            140,
            5,
            1.15,
            86.4,
            "PrizeDisbursement_CulturalFest_grant_milestone_Evt089"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_winner_cert_mint_090",
            "winner_cert_mint_sportsleague",
            "SANDBOX_WEBHOOK_PRIZEDISBURSEMENT",
            "DataScienceClub_PrizeDisbursement",
            204,
            1,
            1.3,
            89.6,
            "PrizeDisbursement_SportsLeague_winner_cert_mint_Evt090"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_team_split_equal_091",
            "team_split_equal_researchcolloquium",
            "PDF_RENDER_POOL_PRIZEDISBURSEMENT",
            "AthleticsCouncil_PrizeDisbursement",
            268,
            2,
            1.45,
            84.6,
            "PrizeDisbursement_ResearchColloquium_team_split_equal_Evt091"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_kyc_pan_tax_tds_092",
            "kyc_pan_tax_tds_opensourceday",
            "TX_PESSIMISTIC_PRIZEDISBURSEMENT",
            "FinTechForum_PrizeDisbursement",
            57,
            3,
            1.6,
            97.0,
            "PrizeDisbursement_OpenSourceDay_kyc_pan_tax_tds_Evt092"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_sponsor_bounty_093",
            "sponsor_bounty_keynoteplenary",
            "INDEX_COVERED_PRIZEDISBURSEMENT",
            "EntrepreneurCell_PrizeDisbursement",
            76,
            4,
            1.75,
            93.6,
            "PrizeDisbursement_KeynotePlenary_sponsor_bounty_Evt093"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_grant_milestone_094",
            "grant_milestone_paneldebate",
            "WS_FANOUT_SHARD_PRIZEDISBURSEMENT",
            "RoboticsSociety_PrizeDisbursement",
            105,
            5,
            1.9,
            90.2,
            "PrizeDisbursement_PanelDebate_grant_milestone_Evt094"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_winner_cert_mint_095",
            "winner_cert_mint_campushackathon",
            "BATCH_ASYNC_JOB_PRIZEDISBURSEMENT",
            "DataScienceClub_PrizeDisbursement",
            164,
            1,
            2.05,
            86.4,
            "PrizeDisbursement_CampusHackathon_winner_cert_mint_Evt095"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_team_split_equal_096",
            "team_split_equal_workshoplab",
            "SANDBOX_WEBHOOK_PRIZEDISBURSEMENT",
            "AthleticsCouncil_PrizeDisbursement",
            228,
            2,
            1.0,
            89.6,
            "PrizeDisbursement_WorkshopLab_team_split_equal_Evt096"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_kyc_pan_tax_tds_097",
            "kyc_pan_tax_tds_careerexpo",
            "PDF_RENDER_POOL_PRIZEDISBURSEMENT",
            "FinTechForum_PrizeDisbursement",
            292,
            3,
            1.15,
            84.6,
            "PrizeDisbursement_CareerExpo_kyc_pan_tax_tds_Evt097"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_sponsor_bounty_098",
            "sponsor_bounty_alumnisummit",
            "TX_PESSIMISTIC_PRIZEDISBURSEMENT",
            "EntrepreneurCell_PrizeDisbursement",
            81,
            4,
            1.3,
            97.0,
            "PrizeDisbursement_AlumniSummit_sponsor_bounty_Evt098"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_grant_milestone_099",
            "grant_milestone_founderpitch",
            "INDEX_COVERED_PRIZEDISBURSEMENT",
            "RoboticsSociety_PrizeDisbursement",
            100,
            5,
            1.45,
            93.6,
            "PrizeDisbursement_FounderPitch_grant_milestone_Evt099"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_winner_cert_mint_100",
            "winner_cert_mint_volunteerdrive",
            "WS_FANOUT_SHARD_PRIZEDISBURSEMENT",
            "DataScienceClub_PrizeDisbursement",
            129,
            1,
            1.6,
            90.2,
            "PrizeDisbursement_VolunteerDrive_winner_cert_mint_Evt100"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_team_split_equal_101",
            "team_split_equal_cluborientation",
            "BATCH_ASYNC_JOB_PRIZEDISBURSEMENT",
            "AthleticsCouncil_PrizeDisbursement",
            188,
            2,
            1.75,
            86.4,
            "PrizeDisbursement_ClubOrientation_team_split_equal_Evt101"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_kyc_pan_tax_tds_102",
            "kyc_pan_tax_tds_certificationexam",
            "SANDBOX_WEBHOOK_PRIZEDISBURSEMENT",
            "FinTechForum_PrizeDisbursement",
            252,
            3,
            1.9,
            89.6,
            "PrizeDisbursement_CertificationExam_kyc_pan_tax_tds_Evt102"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_sponsor_bounty_103",
            "sponsor_bounty_techsymposium",
            "PDF_RENDER_POOL_PRIZEDISBURSEMENT",
            "EntrepreneurCell_PrizeDisbursement",
            316,
            4,
            2.05,
            84.6,
            "PrizeDisbursement_TechSymposium_sponsor_bounty_Evt103"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_grant_milestone_104",
            "grant_milestone_culturalfest",
            "TX_PESSIMISTIC_PRIZEDISBURSEMENT",
            "RoboticsSociety_PrizeDisbursement",
            105,
            5,
            1.0,
            97.0,
            "PrizeDisbursement_CulturalFest_grant_milestone_Evt104"
        ));
        entries.add(new PrizeDisbursementPolicyRule(
            "es_prize_disbursement_winner_cert_mint_105",
            "winner_cert_mint_sportsleague",
            "INDEX_COVERED_PRIZEDISBURSEMENT",
            "DataScienceClub_PrizeDisbursement",
            40,
            1,
            1.15,
            93.6,
            "PrizeDisbursement_SportsLeague_winner_cert_mint_Evt105"
        ));
        return entries;
    }

    public double computePrizeDisbursementTeamSplitEqualSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for PrizeDisbursement.team_split_equal");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computePrizeDisbursementKycPanTaxTdsSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for PrizeDisbursement.kyc_pan_tax_tds");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computePrizeDisbursementSponsorBountySlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for PrizeDisbursement.sponsor_bounty");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computePrizeDisbursementGrantMilestoneSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for PrizeDisbursement.grant_milestone");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computePrizeDisbursementWinnerCertMintSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for PrizeDisbursement.winner_cert_mint");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
