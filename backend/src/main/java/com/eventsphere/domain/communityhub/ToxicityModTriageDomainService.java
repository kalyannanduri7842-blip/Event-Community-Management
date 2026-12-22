package com.eventsphere.domain.communityhub;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ToxicityModTriageDomainService {

    public record ToxicityModTriagePolicyRule(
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

    public record ToxicityModTriageAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<ToxicityModTriagePolicyRule> violations
    ) {}

    private final Map<String, ToxicityModTriagePolicyRule> policyCatalog = new LinkedHashMap<>();

    public ToxicityModTriageDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<ToxicityModTriagePolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public ToxicityModTriageAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<ToxicityModTriagePolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new ToxicityModTriageAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<ToxicityModTriagePolicyRule> loadStageAlphaPolicies() {
        List<ToxicityModTriagePolicyRule> entries = new ArrayList<>(22);
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_slur_lexicon_scan_001",
            "slur_lexicon_scan_techsymposium",
            "INDEX_COVERED_TOXICITYMODTRIAGE",
            "RoboticsSociety_ToxicityModTriage",
            44,
            2,
            1.15,
            96.0,
            "ToxicityModTriage_TechSymposium_slur_lexicon_scan_Evt001"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_raid_burst_limit_002",
            "raid_burst_limit_culturalfest",
            "WS_FANOUT_SHARD_TOXICITYMODTRIAGE",
            "DataScienceClub_ToxicityModTriage",
            73,
            3,
            1.3,
            92.6,
            "ToxicityModTriage_CulturalFest_raid_burst_limit_Evt002"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_report_quorum_hide_003",
            "report_quorum_hide_sportsleague",
            "BATCH_ASYNC_JOB_TOXICITYMODTRIAGE",
            "AthleticsCouncil_ToxicityModTriage",
            132,
            4,
            1.45,
            88.8,
            "ToxicityModTriage_SportsLeague_report_quorum_hide_Evt003"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_appeal_review_sla_004",
            "appeal_review_sla_researchcolloquium",
            "SANDBOX_WEBHOOK_TOXICITYMODTRIAGE",
            "FinTechForum_ToxicityModTriage",
            196,
            5,
            1.6,
            84.8,
            "ToxicityModTriage_ResearchColloquium_appeal_review_sla_Evt004"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_strike_ladder_005",
            "strike_ladder_opensourceday",
            "PDF_RENDER_POOL_TOXICITYMODTRIAGE",
            "EntrepreneurCell_ToxicityModTriage",
            260,
            1,
            1.75,
            79.8,
            "ToxicityModTriage_OpenSourceDay_strike_ladder_Evt005"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_slur_lexicon_scan_006",
            "slur_lexicon_scan_keynoteplenary",
            "TX_PESSIMISTIC_TOXICITYMODTRIAGE",
            "RoboticsSociety_ToxicityModTriage",
            49,
            2,
            1.9,
            97.0,
            "ToxicityModTriage_KeynotePlenary_slur_lexicon_scan_Evt006"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_raid_burst_limit_007",
            "raid_burst_limit_paneldebate",
            "INDEX_COVERED_TOXICITYMODTRIAGE",
            "DataScienceClub_ToxicityModTriage",
            68,
            3,
            2.05,
            96.0,
            "ToxicityModTriage_PanelDebate_raid_burst_limit_Evt007"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_report_quorum_hide_008",
            "report_quorum_hide_campushackathon",
            "WS_FANOUT_SHARD_TOXICITYMODTRIAGE",
            "AthleticsCouncil_ToxicityModTriage",
            97,
            4,
            1.0,
            92.6,
            "ToxicityModTriage_CampusHackathon_report_quorum_hide_Evt008"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_appeal_review_sla_009",
            "appeal_review_sla_workshoplab",
            "BATCH_ASYNC_JOB_TOXICITYMODTRIAGE",
            "FinTechForum_ToxicityModTriage",
            156,
            5,
            1.15,
            88.8,
            "ToxicityModTriage_WorkshopLab_appeal_review_sla_Evt009"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_strike_ladder_010",
            "strike_ladder_careerexpo",
            "SANDBOX_WEBHOOK_TOXICITYMODTRIAGE",
            "EntrepreneurCell_ToxicityModTriage",
            220,
            1,
            1.3,
            84.8,
            "ToxicityModTriage_CareerExpo_strike_ladder_Evt010"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_slur_lexicon_scan_011",
            "slur_lexicon_scan_alumnisummit",
            "PDF_RENDER_POOL_TOXICITYMODTRIAGE",
            "RoboticsSociety_ToxicityModTriage",
            284,
            2,
            1.45,
            79.8,
            "ToxicityModTriage_AlumniSummit_slur_lexicon_scan_Evt011"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_raid_burst_limit_012",
            "raid_burst_limit_founderpitch",
            "TX_PESSIMISTIC_TOXICITYMODTRIAGE",
            "DataScienceClub_ToxicityModTriage",
            73,
            3,
            1.6,
            97.0,
            "ToxicityModTriage_FounderPitch_raid_burst_limit_Evt012"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_report_quorum_hide_013",
            "report_quorum_hide_volunteerdrive",
            "INDEX_COVERED_TOXICITYMODTRIAGE",
            "AthleticsCouncil_ToxicityModTriage",
            92,
            4,
            1.75,
            96.0,
            "ToxicityModTriage_VolunteerDrive_report_quorum_hide_Evt013"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_appeal_review_sla_014",
            "appeal_review_sla_cluborientation",
            "WS_FANOUT_SHARD_TOXICITYMODTRIAGE",
            "FinTechForum_ToxicityModTriage",
            121,
            5,
            1.9,
            92.6,
            "ToxicityModTriage_ClubOrientation_appeal_review_sla_Evt014"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_strike_ladder_015",
            "strike_ladder_certificationexam",
            "BATCH_ASYNC_JOB_TOXICITYMODTRIAGE",
            "EntrepreneurCell_ToxicityModTriage",
            180,
            1,
            2.05,
            88.8,
            "ToxicityModTriage_CertificationExam_strike_ladder_Evt015"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_slur_lexicon_scan_016",
            "slur_lexicon_scan_techsymposium",
            "SANDBOX_WEBHOOK_TOXICITYMODTRIAGE",
            "RoboticsSociety_ToxicityModTriage",
            244,
            2,
            1.0,
            84.8,
            "ToxicityModTriage_TechSymposium_slur_lexicon_scan_Evt016"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_raid_burst_limit_017",
            "raid_burst_limit_culturalfest",
            "PDF_RENDER_POOL_TOXICITYMODTRIAGE",
            "DataScienceClub_ToxicityModTriage",
            308,
            3,
            1.15,
            79.8,
            "ToxicityModTriage_CulturalFest_raid_burst_limit_Evt017"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_report_quorum_hide_018",
            "report_quorum_hide_sportsleague",
            "TX_PESSIMISTIC_TOXICITYMODTRIAGE",
            "AthleticsCouncil_ToxicityModTriage",
            97,
            4,
            1.3,
            97.0,
            "ToxicityModTriage_SportsLeague_report_quorum_hide_Evt018"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_appeal_review_sla_019",
            "appeal_review_sla_researchcolloquium",
            "INDEX_COVERED_TOXICITYMODTRIAGE",
            "FinTechForum_ToxicityModTriage",
            116,
            5,
            1.45,
            96.0,
            "ToxicityModTriage_ResearchColloquium_appeal_review_sla_Evt019"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_strike_ladder_020",
            "strike_ladder_opensourceday",
            "WS_FANOUT_SHARD_TOXICITYMODTRIAGE",
            "EntrepreneurCell_ToxicityModTriage",
            145,
            1,
            1.6,
            92.6,
            "ToxicityModTriage_OpenSourceDay_strike_ladder_Evt020"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_slur_lexicon_scan_021",
            "slur_lexicon_scan_keynoteplenary",
            "BATCH_ASYNC_JOB_TOXICITYMODTRIAGE",
            "RoboticsSociety_ToxicityModTriage",
            120,
            2,
            1.75,
            88.8,
            "ToxicityModTriage_KeynotePlenary_slur_lexicon_scan_Evt021"
        ));
        return entries;
    }

    private static List<ToxicityModTriagePolicyRule> loadStageBetaPolicies() {
        List<ToxicityModTriagePolicyRule> entries = new ArrayList<>(22);
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_raid_burst_limit_022",
            "raid_burst_limit_researchcolloquium",
            "PDF_RENDER_POOL_TOXICITYMODTRIAGE",
            "DesignCollective_ToxicityModTriage",
            244,
            3,
            1.9,
            81.0,
            "ToxicityModTriage_ResearchColloquium_raid_burst_limit_Evt022"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_report_quorum_hide_023",
            "report_quorum_hide_opensourceday",
            "TX_PESSIMISTIC_TOXICITYMODTRIAGE",
            "CloudNativeChapter_ToxicityModTriage",
            33,
            4,
            2.05,
            93.5,
            "ToxicityModTriage_OpenSourceDay_report_quorum_hide_Evt023"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_appeal_review_sla_024",
            "appeal_review_sla_keynoteplenary",
            "INDEX_COVERED_TOXICITYMODTRIAGE",
            "EngineeringGuild_ToxicityModTriage",
            52,
            5,
            1.0,
            97.0,
            "ToxicityModTriage_KeynotePlenary_appeal_review_sla_Evt024"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_strike_ladder_025",
            "strike_ladder_paneldebate",
            "WS_FANOUT_SHARD_TOXICITYMODTRIAGE",
            "CyberDefenseLab_ToxicityModTriage",
            81,
            1,
            1.15,
            93.8,
            "ToxicityModTriage_PanelDebate_strike_ladder_Evt025"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_slur_lexicon_scan_026",
            "slur_lexicon_scan_campushackathon",
            "BATCH_ASYNC_JOB_TOXICITYMODTRIAGE",
            "DebateUnion_ToxicityModTriage",
            140,
            2,
            1.3,
            90.0,
            "ToxicityModTriage_CampusHackathon_slur_lexicon_scan_Evt026"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_raid_burst_limit_027",
            "raid_burst_limit_workshoplab",
            "SANDBOX_WEBHOOK_TOXICITYMODTRIAGE",
            "DesignCollective_ToxicityModTriage",
            204,
            3,
            1.45,
            86.0,
            "ToxicityModTriage_WorkshopLab_raid_burst_limit_Evt027"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_report_quorum_hide_028",
            "report_quorum_hide_careerexpo",
            "PDF_RENDER_POOL_TOXICITYMODTRIAGE",
            "CloudNativeChapter_ToxicityModTriage",
            268,
            4,
            1.6,
            81.0,
            "ToxicityModTriage_CareerExpo_report_quorum_hide_Evt028"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_appeal_review_sla_029",
            "appeal_review_sla_alumnisummit",
            "TX_PESSIMISTIC_TOXICITYMODTRIAGE",
            "EngineeringGuild_ToxicityModTriage",
            57,
            5,
            1.75,
            93.5,
            "ToxicityModTriage_AlumniSummit_appeal_review_sla_Evt029"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_strike_ladder_030",
            "strike_ladder_founderpitch",
            "INDEX_COVERED_TOXICITYMODTRIAGE",
            "CyberDefenseLab_ToxicityModTriage",
            76,
            1,
            1.9,
            97.0,
            "ToxicityModTriage_FounderPitch_strike_ladder_Evt030"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_slur_lexicon_scan_031",
            "slur_lexicon_scan_volunteerdrive",
            "WS_FANOUT_SHARD_TOXICITYMODTRIAGE",
            "DebateUnion_ToxicityModTriage",
            105,
            2,
            2.05,
            93.8,
            "ToxicityModTriage_VolunteerDrive_slur_lexicon_scan_Evt031"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_raid_burst_limit_032",
            "raid_burst_limit_cluborientation",
            "BATCH_ASYNC_JOB_TOXICITYMODTRIAGE",
            "DesignCollective_ToxicityModTriage",
            164,
            3,
            1.0,
            90.0,
            "ToxicityModTriage_ClubOrientation_raid_burst_limit_Evt032"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_report_quorum_hide_033",
            "report_quorum_hide_certificationexam",
            "SANDBOX_WEBHOOK_TOXICITYMODTRIAGE",
            "CloudNativeChapter_ToxicityModTriage",
            228,
            4,
            1.15,
            86.0,
            "ToxicityModTriage_CertificationExam_report_quorum_hide_Evt033"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_appeal_review_sla_034",
            "appeal_review_sla_techsymposium",
            "PDF_RENDER_POOL_TOXICITYMODTRIAGE",
            "EngineeringGuild_ToxicityModTriage",
            292,
            5,
            1.3,
            81.0,
            "ToxicityModTriage_TechSymposium_appeal_review_sla_Evt034"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_strike_ladder_035",
            "strike_ladder_culturalfest",
            "TX_PESSIMISTIC_TOXICITYMODTRIAGE",
            "CyberDefenseLab_ToxicityModTriage",
            81,
            1,
            1.45,
            93.5,
            "ToxicityModTriage_CulturalFest_strike_ladder_Evt035"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_slur_lexicon_scan_036",
            "slur_lexicon_scan_sportsleague",
            "INDEX_COVERED_TOXICITYMODTRIAGE",
            "DebateUnion_ToxicityModTriage",
            100,
            2,
            1.6,
            97.0,
            "ToxicityModTriage_SportsLeague_slur_lexicon_scan_Evt036"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_raid_burst_limit_037",
            "raid_burst_limit_researchcolloquium",
            "WS_FANOUT_SHARD_TOXICITYMODTRIAGE",
            "DesignCollective_ToxicityModTriage",
            129,
            3,
            1.75,
            93.8,
            "ToxicityModTriage_ResearchColloquium_raid_burst_limit_Evt037"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_report_quorum_hide_038",
            "report_quorum_hide_opensourceday",
            "BATCH_ASYNC_JOB_TOXICITYMODTRIAGE",
            "CloudNativeChapter_ToxicityModTriage",
            188,
            4,
            1.9,
            90.0,
            "ToxicityModTriage_OpenSourceDay_report_quorum_hide_Evt038"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_appeal_review_sla_039",
            "appeal_review_sla_keynoteplenary",
            "SANDBOX_WEBHOOK_TOXICITYMODTRIAGE",
            "EngineeringGuild_ToxicityModTriage",
            252,
            5,
            2.05,
            86.0,
            "ToxicityModTriage_KeynotePlenary_appeal_review_sla_Evt039"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_strike_ladder_040",
            "strike_ladder_paneldebate",
            "PDF_RENDER_POOL_TOXICITYMODTRIAGE",
            "CyberDefenseLab_ToxicityModTriage",
            316,
            1,
            1.0,
            81.0,
            "ToxicityModTriage_PanelDebate_strike_ladder_Evt040"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_slur_lexicon_scan_041",
            "slur_lexicon_scan_campushackathon",
            "TX_PESSIMISTIC_TOXICITYMODTRIAGE",
            "DebateUnion_ToxicityModTriage",
            105,
            2,
            1.15,
            93.5,
            "ToxicityModTriage_CampusHackathon_slur_lexicon_scan_Evt041"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_raid_burst_limit_042",
            "raid_burst_limit_workshoplab",
            "INDEX_COVERED_TOXICITYMODTRIAGE",
            "DesignCollective_ToxicityModTriage",
            40,
            3,
            1.3,
            97.0,
            "ToxicityModTriage_WorkshopLab_raid_burst_limit_Evt042"
        ));
        return entries;
    }

    private static List<ToxicityModTriagePolicyRule> loadStageGammaPolicies() {
        List<ToxicityModTriagePolicyRule> entries = new ArrayList<>(22);
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_report_quorum_hide_043",
            "report_quorum_hide_paneldebate",
            "BATCH_ASYNC_JOB_TOXICITYMODTRIAGE",
            "FinTechForum_ToxicityModTriage",
            124,
            4,
            1.45,
            91.2,
            "ToxicityModTriage_PanelDebate_report_quorum_hide_Evt043"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_appeal_review_sla_044",
            "appeal_review_sla_campushackathon",
            "SANDBOX_WEBHOOK_TOXICITYMODTRIAGE",
            "EntrepreneurCell_ToxicityModTriage",
            188,
            5,
            1.6,
            87.2,
            "ToxicityModTriage_CampusHackathon_appeal_review_sla_Evt044"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_strike_ladder_045",
            "strike_ladder_workshoplab",
            "PDF_RENDER_POOL_TOXICITYMODTRIAGE",
            "RoboticsSociety_ToxicityModTriage",
            252,
            1,
            1.75,
            82.2,
            "ToxicityModTriage_WorkshopLab_strike_ladder_Evt045"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_slur_lexicon_scan_046",
            "slur_lexicon_scan_careerexpo",
            "TX_PESSIMISTIC_TOXICITYMODTRIAGE",
            "DataScienceClub_ToxicityModTriage",
            41,
            2,
            1.9,
            94.7,
            "ToxicityModTriage_CareerExpo_slur_lexicon_scan_Evt046"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_raid_burst_limit_047",
            "raid_burst_limit_alumnisummit",
            "INDEX_COVERED_TOXICITYMODTRIAGE",
            "AthleticsCouncil_ToxicityModTriage",
            60,
            3,
            2.05,
            91.2,
            "ToxicityModTriage_AlumniSummit_raid_burst_limit_Evt047"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_report_quorum_hide_048",
            "report_quorum_hide_founderpitch",
            "WS_FANOUT_SHARD_TOXICITYMODTRIAGE",
            "FinTechForum_ToxicityModTriage",
            89,
            4,
            1.0,
            95.0,
            "ToxicityModTriage_FounderPitch_report_quorum_hide_Evt048"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_appeal_review_sla_049",
            "appeal_review_sla_volunteerdrive",
            "BATCH_ASYNC_JOB_TOXICITYMODTRIAGE",
            "EntrepreneurCell_ToxicityModTriage",
            148,
            5,
            1.15,
            91.2,
            "ToxicityModTriage_VolunteerDrive_appeal_review_sla_Evt049"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_strike_ladder_050",
            "strike_ladder_cluborientation",
            "SANDBOX_WEBHOOK_TOXICITYMODTRIAGE",
            "RoboticsSociety_ToxicityModTriage",
            212,
            1,
            1.3,
            87.2,
            "ToxicityModTriage_ClubOrientation_strike_ladder_Evt050"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_slur_lexicon_scan_051",
            "slur_lexicon_scan_certificationexam",
            "PDF_RENDER_POOL_TOXICITYMODTRIAGE",
            "DataScienceClub_ToxicityModTriage",
            276,
            2,
            1.45,
            82.2,
            "ToxicityModTriage_CertificationExam_slur_lexicon_scan_Evt051"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_raid_burst_limit_052",
            "raid_burst_limit_techsymposium",
            "TX_PESSIMISTIC_TOXICITYMODTRIAGE",
            "AthleticsCouncil_ToxicityModTriage",
            65,
            3,
            1.6,
            94.7,
            "ToxicityModTriage_TechSymposium_raid_burst_limit_Evt052"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_report_quorum_hide_053",
            "report_quorum_hide_culturalfest",
            "INDEX_COVERED_TOXICITYMODTRIAGE",
            "FinTechForum_ToxicityModTriage",
            84,
            4,
            1.75,
            91.2,
            "ToxicityModTriage_CulturalFest_report_quorum_hide_Evt053"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_appeal_review_sla_054",
            "appeal_review_sla_sportsleague",
            "WS_FANOUT_SHARD_TOXICITYMODTRIAGE",
            "EntrepreneurCell_ToxicityModTriage",
            113,
            5,
            1.9,
            95.0,
            "ToxicityModTriage_SportsLeague_appeal_review_sla_Evt054"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_strike_ladder_055",
            "strike_ladder_researchcolloquium",
            "BATCH_ASYNC_JOB_TOXICITYMODTRIAGE",
            "RoboticsSociety_ToxicityModTriage",
            172,
            1,
            2.05,
            91.2,
            "ToxicityModTriage_ResearchColloquium_strike_ladder_Evt055"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_slur_lexicon_scan_056",
            "slur_lexicon_scan_opensourceday",
            "SANDBOX_WEBHOOK_TOXICITYMODTRIAGE",
            "DataScienceClub_ToxicityModTriage",
            236,
            2,
            1.0,
            87.2,
            "ToxicityModTriage_OpenSourceDay_slur_lexicon_scan_Evt056"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_raid_burst_limit_057",
            "raid_burst_limit_keynoteplenary",
            "PDF_RENDER_POOL_TOXICITYMODTRIAGE",
            "AthleticsCouncil_ToxicityModTriage",
            300,
            3,
            1.15,
            82.2,
            "ToxicityModTriage_KeynotePlenary_raid_burst_limit_Evt057"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_report_quorum_hide_058",
            "report_quorum_hide_paneldebate",
            "TX_PESSIMISTIC_TOXICITYMODTRIAGE",
            "FinTechForum_ToxicityModTriage",
            89,
            4,
            1.3,
            94.7,
            "ToxicityModTriage_PanelDebate_report_quorum_hide_Evt058"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_appeal_review_sla_059",
            "appeal_review_sla_campushackathon",
            "INDEX_COVERED_TOXICITYMODTRIAGE",
            "EntrepreneurCell_ToxicityModTriage",
            108,
            5,
            1.45,
            91.2,
            "ToxicityModTriage_CampusHackathon_appeal_review_sla_Evt059"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_strike_ladder_060",
            "strike_ladder_workshoplab",
            "WS_FANOUT_SHARD_TOXICITYMODTRIAGE",
            "RoboticsSociety_ToxicityModTriage",
            137,
            1,
            1.6,
            95.0,
            "ToxicityModTriage_WorkshopLab_strike_ladder_Evt060"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_slur_lexicon_scan_061",
            "slur_lexicon_scan_careerexpo",
            "BATCH_ASYNC_JOB_TOXICITYMODTRIAGE",
            "DataScienceClub_ToxicityModTriage",
            196,
            2,
            1.75,
            91.2,
            "ToxicityModTriage_CareerExpo_slur_lexicon_scan_Evt061"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_raid_burst_limit_062",
            "raid_burst_limit_alumnisummit",
            "SANDBOX_WEBHOOK_TOXICITYMODTRIAGE",
            "AthleticsCouncil_ToxicityModTriage",
            260,
            3,
            1.9,
            87.2,
            "ToxicityModTriage_AlumniSummit_raid_burst_limit_Evt062"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_report_quorum_hide_063",
            "report_quorum_hide_founderpitch",
            "PDF_RENDER_POOL_TOXICITYMODTRIAGE",
            "FinTechForum_ToxicityModTriage",
            240,
            4,
            2.05,
            82.2,
            "ToxicityModTriage_FounderPitch_report_quorum_hide_Evt063"
        ));
        return entries;
    }

    private static List<ToxicityModTriagePolicyRule> loadStageDeltaPolicies() {
        List<ToxicityModTriagePolicyRule> entries = new ArrayList<>(22);
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_appeal_review_sla_064",
            "appeal_review_sla_careerexpo",
            "INDEX_COVERED_TOXICITYMODTRIAGE",
            "CyberDefenseLab_ToxicityModTriage",
            44,
            5,
            1.0,
            92.4,
            "ToxicityModTriage_CareerExpo_appeal_review_sla_Evt064"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_strike_ladder_065",
            "strike_ladder_alumnisummit",
            "WS_FANOUT_SHARD_TOXICITYMODTRIAGE",
            "DebateUnion_ToxicityModTriage",
            73,
            1,
            1.15,
            89.0,
            "ToxicityModTriage_AlumniSummit_strike_ladder_Evt065"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_slur_lexicon_scan_066",
            "slur_lexicon_scan_founderpitch",
            "BATCH_ASYNC_JOB_TOXICITYMODTRIAGE",
            "DesignCollective_ToxicityModTriage",
            132,
            2,
            1.3,
            92.4,
            "ToxicityModTriage_FounderPitch_slur_lexicon_scan_Evt066"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_raid_burst_limit_067",
            "raid_burst_limit_volunteerdrive",
            "SANDBOX_WEBHOOK_TOXICITYMODTRIAGE",
            "CloudNativeChapter_ToxicityModTriage",
            196,
            3,
            1.45,
            88.4,
            "ToxicityModTriage_VolunteerDrive_raid_burst_limit_Evt067"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_report_quorum_hide_068",
            "report_quorum_hide_cluborientation",
            "PDF_RENDER_POOL_TOXICITYMODTRIAGE",
            "EngineeringGuild_ToxicityModTriage",
            260,
            4,
            1.6,
            83.4,
            "ToxicityModTriage_ClubOrientation_report_quorum_hide_Evt068"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_appeal_review_sla_069",
            "appeal_review_sla_certificationexam",
            "TX_PESSIMISTIC_TOXICITYMODTRIAGE",
            "CyberDefenseLab_ToxicityModTriage",
            49,
            5,
            1.75,
            95.9,
            "ToxicityModTriage_CertificationExam_appeal_review_sla_Evt069"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_strike_ladder_070",
            "strike_ladder_techsymposium",
            "INDEX_COVERED_TOXICITYMODTRIAGE",
            "DebateUnion_ToxicityModTriage",
            68,
            1,
            1.9,
            92.4,
            "ToxicityModTriage_TechSymposium_strike_ladder_Evt070"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_slur_lexicon_scan_071",
            "slur_lexicon_scan_culturalfest",
            "WS_FANOUT_SHARD_TOXICITYMODTRIAGE",
            "DesignCollective_ToxicityModTriage",
            97,
            2,
            2.05,
            89.0,
            "ToxicityModTriage_CulturalFest_slur_lexicon_scan_Evt071"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_raid_burst_limit_072",
            "raid_burst_limit_sportsleague",
            "BATCH_ASYNC_JOB_TOXICITYMODTRIAGE",
            "CloudNativeChapter_ToxicityModTriage",
            156,
            3,
            1.0,
            92.4,
            "ToxicityModTriage_SportsLeague_raid_burst_limit_Evt072"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_report_quorum_hide_073",
            "report_quorum_hide_researchcolloquium",
            "SANDBOX_WEBHOOK_TOXICITYMODTRIAGE",
            "EngineeringGuild_ToxicityModTriage",
            220,
            4,
            1.15,
            88.4,
            "ToxicityModTriage_ResearchColloquium_report_quorum_hide_Evt073"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_appeal_review_sla_074",
            "appeal_review_sla_opensourceday",
            "PDF_RENDER_POOL_TOXICITYMODTRIAGE",
            "CyberDefenseLab_ToxicityModTriage",
            284,
            5,
            1.3,
            83.4,
            "ToxicityModTriage_OpenSourceDay_appeal_review_sla_Evt074"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_strike_ladder_075",
            "strike_ladder_keynoteplenary",
            "TX_PESSIMISTIC_TOXICITYMODTRIAGE",
            "DebateUnion_ToxicityModTriage",
            73,
            1,
            1.45,
            95.9,
            "ToxicityModTriage_KeynotePlenary_strike_ladder_Evt075"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_slur_lexicon_scan_076",
            "slur_lexicon_scan_paneldebate",
            "INDEX_COVERED_TOXICITYMODTRIAGE",
            "DesignCollective_ToxicityModTriage",
            92,
            2,
            1.6,
            92.4,
            "ToxicityModTriage_PanelDebate_slur_lexicon_scan_Evt076"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_raid_burst_limit_077",
            "raid_burst_limit_campushackathon",
            "WS_FANOUT_SHARD_TOXICITYMODTRIAGE",
            "CloudNativeChapter_ToxicityModTriage",
            121,
            3,
            1.75,
            89.0,
            "ToxicityModTriage_CampusHackathon_raid_burst_limit_Evt077"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_report_quorum_hide_078",
            "report_quorum_hide_workshoplab",
            "BATCH_ASYNC_JOB_TOXICITYMODTRIAGE",
            "EngineeringGuild_ToxicityModTriage",
            180,
            4,
            1.9,
            92.4,
            "ToxicityModTriage_WorkshopLab_report_quorum_hide_Evt078"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_appeal_review_sla_079",
            "appeal_review_sla_careerexpo",
            "SANDBOX_WEBHOOK_TOXICITYMODTRIAGE",
            "CyberDefenseLab_ToxicityModTriage",
            244,
            5,
            2.05,
            88.4,
            "ToxicityModTriage_CareerExpo_appeal_review_sla_Evt079"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_strike_ladder_080",
            "strike_ladder_alumnisummit",
            "PDF_RENDER_POOL_TOXICITYMODTRIAGE",
            "DebateUnion_ToxicityModTriage",
            308,
            1,
            1.0,
            83.4,
            "ToxicityModTriage_AlumniSummit_strike_ladder_Evt080"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_slur_lexicon_scan_081",
            "slur_lexicon_scan_founderpitch",
            "TX_PESSIMISTIC_TOXICITYMODTRIAGE",
            "DesignCollective_ToxicityModTriage",
            97,
            2,
            1.15,
            95.9,
            "ToxicityModTriage_FounderPitch_slur_lexicon_scan_Evt081"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_raid_burst_limit_082",
            "raid_burst_limit_volunteerdrive",
            "INDEX_COVERED_TOXICITYMODTRIAGE",
            "CloudNativeChapter_ToxicityModTriage",
            116,
            3,
            1.3,
            92.4,
            "ToxicityModTriage_VolunteerDrive_raid_burst_limit_Evt082"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_report_quorum_hide_083",
            "report_quorum_hide_cluborientation",
            "WS_FANOUT_SHARD_TOXICITYMODTRIAGE",
            "EngineeringGuild_ToxicityModTriage",
            145,
            4,
            1.45,
            89.0,
            "ToxicityModTriage_ClubOrientation_report_quorum_hide_Evt083"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_appeal_review_sla_084",
            "appeal_review_sla_certificationexam",
            "BATCH_ASYNC_JOB_TOXICITYMODTRIAGE",
            "CyberDefenseLab_ToxicityModTriage",
            120,
            5,
            1.6,
            92.4,
            "ToxicityModTriage_CertificationExam_appeal_review_sla_Evt084"
        ));
        return entries;
    }

    private static List<ToxicityModTriagePolicyRule> loadStageEpsilonPolicies() {
        List<ToxicityModTriagePolicyRule> entries = new ArrayList<>(22);
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_strike_ladder_085",
            "strike_ladder_volunteerdrive",
            "PDF_RENDER_POOL_TOXICITYMODTRIAGE",
            "DataScienceClub_ToxicityModTriage",
            244,
            1,
            1.75,
            84.6,
            "ToxicityModTriage_VolunteerDrive_strike_ladder_Evt085"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_slur_lexicon_scan_086",
            "slur_lexicon_scan_cluborientation",
            "TX_PESSIMISTIC_TOXICITYMODTRIAGE",
            "AthleticsCouncil_ToxicityModTriage",
            33,
            2,
            1.9,
            97.0,
            "ToxicityModTriage_ClubOrientation_slur_lexicon_scan_Evt086"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_raid_burst_limit_087",
            "raid_burst_limit_certificationexam",
            "INDEX_COVERED_TOXICITYMODTRIAGE",
            "FinTechForum_ToxicityModTriage",
            52,
            3,
            2.05,
            93.6,
            "ToxicityModTriage_CertificationExam_raid_burst_limit_Evt087"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_report_quorum_hide_088",
            "report_quorum_hide_techsymposium",
            "WS_FANOUT_SHARD_TOXICITYMODTRIAGE",
            "EntrepreneurCell_ToxicityModTriage",
            81,
            4,
            1.0,
            90.2,
            "ToxicityModTriage_TechSymposium_report_quorum_hide_Evt088"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_appeal_review_sla_089",
            "appeal_review_sla_culturalfest",
            "BATCH_ASYNC_JOB_TOXICITYMODTRIAGE",
            "RoboticsSociety_ToxicityModTriage",
            140,
            5,
            1.15,
            86.4,
            "ToxicityModTriage_CulturalFest_appeal_review_sla_Evt089"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_strike_ladder_090",
            "strike_ladder_sportsleague",
            "SANDBOX_WEBHOOK_TOXICITYMODTRIAGE",
            "DataScienceClub_ToxicityModTriage",
            204,
            1,
            1.3,
            89.6,
            "ToxicityModTriage_SportsLeague_strike_ladder_Evt090"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_slur_lexicon_scan_091",
            "slur_lexicon_scan_researchcolloquium",
            "PDF_RENDER_POOL_TOXICITYMODTRIAGE",
            "AthleticsCouncil_ToxicityModTriage",
            268,
            2,
            1.45,
            84.6,
            "ToxicityModTriage_ResearchColloquium_slur_lexicon_scan_Evt091"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_raid_burst_limit_092",
            "raid_burst_limit_opensourceday",
            "TX_PESSIMISTIC_TOXICITYMODTRIAGE",
            "FinTechForum_ToxicityModTriage",
            57,
            3,
            1.6,
            97.0,
            "ToxicityModTriage_OpenSourceDay_raid_burst_limit_Evt092"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_report_quorum_hide_093",
            "report_quorum_hide_keynoteplenary",
            "INDEX_COVERED_TOXICITYMODTRIAGE",
            "EntrepreneurCell_ToxicityModTriage",
            76,
            4,
            1.75,
            93.6,
            "ToxicityModTriage_KeynotePlenary_report_quorum_hide_Evt093"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_appeal_review_sla_094",
            "appeal_review_sla_paneldebate",
            "WS_FANOUT_SHARD_TOXICITYMODTRIAGE",
            "RoboticsSociety_ToxicityModTriage",
            105,
            5,
            1.9,
            90.2,
            "ToxicityModTriage_PanelDebate_appeal_review_sla_Evt094"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_strike_ladder_095",
            "strike_ladder_campushackathon",
            "BATCH_ASYNC_JOB_TOXICITYMODTRIAGE",
            "DataScienceClub_ToxicityModTriage",
            164,
            1,
            2.05,
            86.4,
            "ToxicityModTriage_CampusHackathon_strike_ladder_Evt095"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_slur_lexicon_scan_096",
            "slur_lexicon_scan_workshoplab",
            "SANDBOX_WEBHOOK_TOXICITYMODTRIAGE",
            "AthleticsCouncil_ToxicityModTriage",
            228,
            2,
            1.0,
            89.6,
            "ToxicityModTriage_WorkshopLab_slur_lexicon_scan_Evt096"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_raid_burst_limit_097",
            "raid_burst_limit_careerexpo",
            "PDF_RENDER_POOL_TOXICITYMODTRIAGE",
            "FinTechForum_ToxicityModTriage",
            292,
            3,
            1.15,
            84.6,
            "ToxicityModTriage_CareerExpo_raid_burst_limit_Evt097"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_report_quorum_hide_098",
            "report_quorum_hide_alumnisummit",
            "TX_PESSIMISTIC_TOXICITYMODTRIAGE",
            "EntrepreneurCell_ToxicityModTriage",
            81,
            4,
            1.3,
            97.0,
            "ToxicityModTriage_AlumniSummit_report_quorum_hide_Evt098"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_appeal_review_sla_099",
            "appeal_review_sla_founderpitch",
            "INDEX_COVERED_TOXICITYMODTRIAGE",
            "RoboticsSociety_ToxicityModTriage",
            100,
            5,
            1.45,
            93.6,
            "ToxicityModTriage_FounderPitch_appeal_review_sla_Evt099"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_strike_ladder_100",
            "strike_ladder_volunteerdrive",
            "WS_FANOUT_SHARD_TOXICITYMODTRIAGE",
            "DataScienceClub_ToxicityModTriage",
            129,
            1,
            1.6,
            90.2,
            "ToxicityModTriage_VolunteerDrive_strike_ladder_Evt100"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_slur_lexicon_scan_101",
            "slur_lexicon_scan_cluborientation",
            "BATCH_ASYNC_JOB_TOXICITYMODTRIAGE",
            "AthleticsCouncil_ToxicityModTriage",
            188,
            2,
            1.75,
            86.4,
            "ToxicityModTriage_ClubOrientation_slur_lexicon_scan_Evt101"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_raid_burst_limit_102",
            "raid_burst_limit_certificationexam",
            "SANDBOX_WEBHOOK_TOXICITYMODTRIAGE",
            "FinTechForum_ToxicityModTriage",
            252,
            3,
            1.9,
            89.6,
            "ToxicityModTriage_CertificationExam_raid_burst_limit_Evt102"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_report_quorum_hide_103",
            "report_quorum_hide_techsymposium",
            "PDF_RENDER_POOL_TOXICITYMODTRIAGE",
            "EntrepreneurCell_ToxicityModTriage",
            316,
            4,
            2.05,
            84.6,
            "ToxicityModTriage_TechSymposium_report_quorum_hide_Evt103"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_appeal_review_sla_104",
            "appeal_review_sla_culturalfest",
            "TX_PESSIMISTIC_TOXICITYMODTRIAGE",
            "RoboticsSociety_ToxicityModTriage",
            105,
            5,
            1.0,
            97.0,
            "ToxicityModTriage_CulturalFest_appeal_review_sla_Evt104"
        ));
        entries.add(new ToxicityModTriagePolicyRule(
            "es_toxicity_mod_triage_strike_ladder_105",
            "strike_ladder_sportsleague",
            "INDEX_COVERED_TOXICITYMODTRIAGE",
            "DataScienceClub_ToxicityModTriage",
            40,
            1,
            1.15,
            93.6,
            "ToxicityModTriage_SportsLeague_strike_ladder_Evt105"
        ));
        return entries;
    }

    public double computeToxicityModTriageSlurLexiconScanSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ToxicityModTriage.slur_lexicon_scan");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeToxicityModTriageRaidBurstLimitSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ToxicityModTriage.raid_burst_limit");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeToxicityModTriageReportQuorumHideSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ToxicityModTriage.report_quorum_hide");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeToxicityModTriageAppealReviewSlaSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ToxicityModTriage.appeal_review_sla");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeToxicityModTriageStrikeLadderSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ToxicityModTriage.strike_ladder");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
