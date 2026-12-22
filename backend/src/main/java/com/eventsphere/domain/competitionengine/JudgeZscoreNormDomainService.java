package com.eventsphere.domain.competitionengine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class JudgeZscoreNormDomainService {

    public record JudgeZscoreNormPolicyRule(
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

    public record JudgeZscoreNormAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<JudgeZscoreNormPolicyRule> violations
    ) {}

    private final Map<String, JudgeZscoreNormPolicyRule> policyCatalog = new LinkedHashMap<>();

    public JudgeZscoreNormDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<JudgeZscoreNormPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public JudgeZscoreNormAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<JudgeZscoreNormPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new JudgeZscoreNormAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<JudgeZscoreNormPolicyRule> loadStageAlphaPolicies() {
        List<JudgeZscoreNormPolicyRule> entries = new ArrayList<>(22);
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_harsh_judge_bias_001",
            "harsh_judge_bias_techsymposium",
            "INDEX_COVERED_JUDGEZSCORENORM",
            "RoboticsSociety_JudgeZscoreNorm",
            44,
            2,
            1.15,
            96.0,
            "JudgeZscoreNorm_TechSymposium_harsh_judge_bias_Evt001"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_weighted_criteria_002",
            "weighted_criteria_culturalfest",
            "WS_FANOUT_SHARD_JUDGEZSCORENORM",
            "DataScienceClub_JudgeZscoreNorm",
            73,
            3,
            1.3,
            92.6,
            "JudgeZscoreNorm_CulturalFest_weighted_criteria_Evt002"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_conflict_recusal_003",
            "conflict_recusal_sportsleague",
            "BATCH_ASYNC_JOB_JUDGEZSCORENORM",
            "AthleticsCouncil_JudgeZscoreNorm",
            132,
            4,
            1.45,
            88.8,
            "JudgeZscoreNorm_SportsLeague_conflict_recusal_Evt003"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_tie_break_impact_004",
            "tie_break_impact_researchcolloquium",
            "SANDBOX_WEBHOOK_JUDGEZSCORENORM",
            "FinTechForum_JudgeZscoreNorm",
            196,
            5,
            1.6,
            84.8,
            "JudgeZscoreNorm_ResearchColloquium_tie_break_impact_Evt004"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_finalist_cutoff_005",
            "finalist_cutoff_opensourceday",
            "PDF_RENDER_POOL_JUDGEZSCORENORM",
            "EntrepreneurCell_JudgeZscoreNorm",
            260,
            1,
            1.75,
            79.8,
            "JudgeZscoreNorm_OpenSourceDay_finalist_cutoff_Evt005"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_harsh_judge_bias_006",
            "harsh_judge_bias_keynoteplenary",
            "TX_PESSIMISTIC_JUDGEZSCORENORM",
            "RoboticsSociety_JudgeZscoreNorm",
            49,
            2,
            1.9,
            97.0,
            "JudgeZscoreNorm_KeynotePlenary_harsh_judge_bias_Evt006"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_weighted_criteria_007",
            "weighted_criteria_paneldebate",
            "INDEX_COVERED_JUDGEZSCORENORM",
            "DataScienceClub_JudgeZscoreNorm",
            68,
            3,
            2.05,
            96.0,
            "JudgeZscoreNorm_PanelDebate_weighted_criteria_Evt007"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_conflict_recusal_008",
            "conflict_recusal_campushackathon",
            "WS_FANOUT_SHARD_JUDGEZSCORENORM",
            "AthleticsCouncil_JudgeZscoreNorm",
            97,
            4,
            1.0,
            92.6,
            "JudgeZscoreNorm_CampusHackathon_conflict_recusal_Evt008"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_tie_break_impact_009",
            "tie_break_impact_workshoplab",
            "BATCH_ASYNC_JOB_JUDGEZSCORENORM",
            "FinTechForum_JudgeZscoreNorm",
            156,
            5,
            1.15,
            88.8,
            "JudgeZscoreNorm_WorkshopLab_tie_break_impact_Evt009"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_finalist_cutoff_010",
            "finalist_cutoff_careerexpo",
            "SANDBOX_WEBHOOK_JUDGEZSCORENORM",
            "EntrepreneurCell_JudgeZscoreNorm",
            220,
            1,
            1.3,
            84.8,
            "JudgeZscoreNorm_CareerExpo_finalist_cutoff_Evt010"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_harsh_judge_bias_011",
            "harsh_judge_bias_alumnisummit",
            "PDF_RENDER_POOL_JUDGEZSCORENORM",
            "RoboticsSociety_JudgeZscoreNorm",
            284,
            2,
            1.45,
            79.8,
            "JudgeZscoreNorm_AlumniSummit_harsh_judge_bias_Evt011"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_weighted_criteria_012",
            "weighted_criteria_founderpitch",
            "TX_PESSIMISTIC_JUDGEZSCORENORM",
            "DataScienceClub_JudgeZscoreNorm",
            73,
            3,
            1.6,
            97.0,
            "JudgeZscoreNorm_FounderPitch_weighted_criteria_Evt012"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_conflict_recusal_013",
            "conflict_recusal_volunteerdrive",
            "INDEX_COVERED_JUDGEZSCORENORM",
            "AthleticsCouncil_JudgeZscoreNorm",
            92,
            4,
            1.75,
            96.0,
            "JudgeZscoreNorm_VolunteerDrive_conflict_recusal_Evt013"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_tie_break_impact_014",
            "tie_break_impact_cluborientation",
            "WS_FANOUT_SHARD_JUDGEZSCORENORM",
            "FinTechForum_JudgeZscoreNorm",
            121,
            5,
            1.9,
            92.6,
            "JudgeZscoreNorm_ClubOrientation_tie_break_impact_Evt014"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_finalist_cutoff_015",
            "finalist_cutoff_certificationexam",
            "BATCH_ASYNC_JOB_JUDGEZSCORENORM",
            "EntrepreneurCell_JudgeZscoreNorm",
            180,
            1,
            2.05,
            88.8,
            "JudgeZscoreNorm_CertificationExam_finalist_cutoff_Evt015"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_harsh_judge_bias_016",
            "harsh_judge_bias_techsymposium",
            "SANDBOX_WEBHOOK_JUDGEZSCORENORM",
            "RoboticsSociety_JudgeZscoreNorm",
            244,
            2,
            1.0,
            84.8,
            "JudgeZscoreNorm_TechSymposium_harsh_judge_bias_Evt016"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_weighted_criteria_017",
            "weighted_criteria_culturalfest",
            "PDF_RENDER_POOL_JUDGEZSCORENORM",
            "DataScienceClub_JudgeZscoreNorm",
            308,
            3,
            1.15,
            79.8,
            "JudgeZscoreNorm_CulturalFest_weighted_criteria_Evt017"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_conflict_recusal_018",
            "conflict_recusal_sportsleague",
            "TX_PESSIMISTIC_JUDGEZSCORENORM",
            "AthleticsCouncil_JudgeZscoreNorm",
            97,
            4,
            1.3,
            97.0,
            "JudgeZscoreNorm_SportsLeague_conflict_recusal_Evt018"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_tie_break_impact_019",
            "tie_break_impact_researchcolloquium",
            "INDEX_COVERED_JUDGEZSCORENORM",
            "FinTechForum_JudgeZscoreNorm",
            116,
            5,
            1.45,
            96.0,
            "JudgeZscoreNorm_ResearchColloquium_tie_break_impact_Evt019"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_finalist_cutoff_020",
            "finalist_cutoff_opensourceday",
            "WS_FANOUT_SHARD_JUDGEZSCORENORM",
            "EntrepreneurCell_JudgeZscoreNorm",
            145,
            1,
            1.6,
            92.6,
            "JudgeZscoreNorm_OpenSourceDay_finalist_cutoff_Evt020"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_harsh_judge_bias_021",
            "harsh_judge_bias_keynoteplenary",
            "BATCH_ASYNC_JOB_JUDGEZSCORENORM",
            "RoboticsSociety_JudgeZscoreNorm",
            120,
            2,
            1.75,
            88.8,
            "JudgeZscoreNorm_KeynotePlenary_harsh_judge_bias_Evt021"
        ));
        return entries;
    }

    private static List<JudgeZscoreNormPolicyRule> loadStageBetaPolicies() {
        List<JudgeZscoreNormPolicyRule> entries = new ArrayList<>(22);
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_weighted_criteria_022",
            "weighted_criteria_researchcolloquium",
            "PDF_RENDER_POOL_JUDGEZSCORENORM",
            "DesignCollective_JudgeZscoreNorm",
            244,
            3,
            1.9,
            81.0,
            "JudgeZscoreNorm_ResearchColloquium_weighted_criteria_Evt022"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_conflict_recusal_023",
            "conflict_recusal_opensourceday",
            "TX_PESSIMISTIC_JUDGEZSCORENORM",
            "CloudNativeChapter_JudgeZscoreNorm",
            33,
            4,
            2.05,
            93.5,
            "JudgeZscoreNorm_OpenSourceDay_conflict_recusal_Evt023"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_tie_break_impact_024",
            "tie_break_impact_keynoteplenary",
            "INDEX_COVERED_JUDGEZSCORENORM",
            "EngineeringGuild_JudgeZscoreNorm",
            52,
            5,
            1.0,
            97.0,
            "JudgeZscoreNorm_KeynotePlenary_tie_break_impact_Evt024"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_finalist_cutoff_025",
            "finalist_cutoff_paneldebate",
            "WS_FANOUT_SHARD_JUDGEZSCORENORM",
            "CyberDefenseLab_JudgeZscoreNorm",
            81,
            1,
            1.15,
            93.8,
            "JudgeZscoreNorm_PanelDebate_finalist_cutoff_Evt025"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_harsh_judge_bias_026",
            "harsh_judge_bias_campushackathon",
            "BATCH_ASYNC_JOB_JUDGEZSCORENORM",
            "DebateUnion_JudgeZscoreNorm",
            140,
            2,
            1.3,
            90.0,
            "JudgeZscoreNorm_CampusHackathon_harsh_judge_bias_Evt026"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_weighted_criteria_027",
            "weighted_criteria_workshoplab",
            "SANDBOX_WEBHOOK_JUDGEZSCORENORM",
            "DesignCollective_JudgeZscoreNorm",
            204,
            3,
            1.45,
            86.0,
            "JudgeZscoreNorm_WorkshopLab_weighted_criteria_Evt027"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_conflict_recusal_028",
            "conflict_recusal_careerexpo",
            "PDF_RENDER_POOL_JUDGEZSCORENORM",
            "CloudNativeChapter_JudgeZscoreNorm",
            268,
            4,
            1.6,
            81.0,
            "JudgeZscoreNorm_CareerExpo_conflict_recusal_Evt028"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_tie_break_impact_029",
            "tie_break_impact_alumnisummit",
            "TX_PESSIMISTIC_JUDGEZSCORENORM",
            "EngineeringGuild_JudgeZscoreNorm",
            57,
            5,
            1.75,
            93.5,
            "JudgeZscoreNorm_AlumniSummit_tie_break_impact_Evt029"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_finalist_cutoff_030",
            "finalist_cutoff_founderpitch",
            "INDEX_COVERED_JUDGEZSCORENORM",
            "CyberDefenseLab_JudgeZscoreNorm",
            76,
            1,
            1.9,
            97.0,
            "JudgeZscoreNorm_FounderPitch_finalist_cutoff_Evt030"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_harsh_judge_bias_031",
            "harsh_judge_bias_volunteerdrive",
            "WS_FANOUT_SHARD_JUDGEZSCORENORM",
            "DebateUnion_JudgeZscoreNorm",
            105,
            2,
            2.05,
            93.8,
            "JudgeZscoreNorm_VolunteerDrive_harsh_judge_bias_Evt031"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_weighted_criteria_032",
            "weighted_criteria_cluborientation",
            "BATCH_ASYNC_JOB_JUDGEZSCORENORM",
            "DesignCollective_JudgeZscoreNorm",
            164,
            3,
            1.0,
            90.0,
            "JudgeZscoreNorm_ClubOrientation_weighted_criteria_Evt032"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_conflict_recusal_033",
            "conflict_recusal_certificationexam",
            "SANDBOX_WEBHOOK_JUDGEZSCORENORM",
            "CloudNativeChapter_JudgeZscoreNorm",
            228,
            4,
            1.15,
            86.0,
            "JudgeZscoreNorm_CertificationExam_conflict_recusal_Evt033"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_tie_break_impact_034",
            "tie_break_impact_techsymposium",
            "PDF_RENDER_POOL_JUDGEZSCORENORM",
            "EngineeringGuild_JudgeZscoreNorm",
            292,
            5,
            1.3,
            81.0,
            "JudgeZscoreNorm_TechSymposium_tie_break_impact_Evt034"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_finalist_cutoff_035",
            "finalist_cutoff_culturalfest",
            "TX_PESSIMISTIC_JUDGEZSCORENORM",
            "CyberDefenseLab_JudgeZscoreNorm",
            81,
            1,
            1.45,
            93.5,
            "JudgeZscoreNorm_CulturalFest_finalist_cutoff_Evt035"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_harsh_judge_bias_036",
            "harsh_judge_bias_sportsleague",
            "INDEX_COVERED_JUDGEZSCORENORM",
            "DebateUnion_JudgeZscoreNorm",
            100,
            2,
            1.6,
            97.0,
            "JudgeZscoreNorm_SportsLeague_harsh_judge_bias_Evt036"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_weighted_criteria_037",
            "weighted_criteria_researchcolloquium",
            "WS_FANOUT_SHARD_JUDGEZSCORENORM",
            "DesignCollective_JudgeZscoreNorm",
            129,
            3,
            1.75,
            93.8,
            "JudgeZscoreNorm_ResearchColloquium_weighted_criteria_Evt037"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_conflict_recusal_038",
            "conflict_recusal_opensourceday",
            "BATCH_ASYNC_JOB_JUDGEZSCORENORM",
            "CloudNativeChapter_JudgeZscoreNorm",
            188,
            4,
            1.9,
            90.0,
            "JudgeZscoreNorm_OpenSourceDay_conflict_recusal_Evt038"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_tie_break_impact_039",
            "tie_break_impact_keynoteplenary",
            "SANDBOX_WEBHOOK_JUDGEZSCORENORM",
            "EngineeringGuild_JudgeZscoreNorm",
            252,
            5,
            2.05,
            86.0,
            "JudgeZscoreNorm_KeynotePlenary_tie_break_impact_Evt039"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_finalist_cutoff_040",
            "finalist_cutoff_paneldebate",
            "PDF_RENDER_POOL_JUDGEZSCORENORM",
            "CyberDefenseLab_JudgeZscoreNorm",
            316,
            1,
            1.0,
            81.0,
            "JudgeZscoreNorm_PanelDebate_finalist_cutoff_Evt040"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_harsh_judge_bias_041",
            "harsh_judge_bias_campushackathon",
            "TX_PESSIMISTIC_JUDGEZSCORENORM",
            "DebateUnion_JudgeZscoreNorm",
            105,
            2,
            1.15,
            93.5,
            "JudgeZscoreNorm_CampusHackathon_harsh_judge_bias_Evt041"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_weighted_criteria_042",
            "weighted_criteria_workshoplab",
            "INDEX_COVERED_JUDGEZSCORENORM",
            "DesignCollective_JudgeZscoreNorm",
            40,
            3,
            1.3,
            97.0,
            "JudgeZscoreNorm_WorkshopLab_weighted_criteria_Evt042"
        ));
        return entries;
    }

    private static List<JudgeZscoreNormPolicyRule> loadStageGammaPolicies() {
        List<JudgeZscoreNormPolicyRule> entries = new ArrayList<>(22);
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_conflict_recusal_043",
            "conflict_recusal_paneldebate",
            "BATCH_ASYNC_JOB_JUDGEZSCORENORM",
            "FinTechForum_JudgeZscoreNorm",
            124,
            4,
            1.45,
            91.2,
            "JudgeZscoreNorm_PanelDebate_conflict_recusal_Evt043"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_tie_break_impact_044",
            "tie_break_impact_campushackathon",
            "SANDBOX_WEBHOOK_JUDGEZSCORENORM",
            "EntrepreneurCell_JudgeZscoreNorm",
            188,
            5,
            1.6,
            87.2,
            "JudgeZscoreNorm_CampusHackathon_tie_break_impact_Evt044"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_finalist_cutoff_045",
            "finalist_cutoff_workshoplab",
            "PDF_RENDER_POOL_JUDGEZSCORENORM",
            "RoboticsSociety_JudgeZscoreNorm",
            252,
            1,
            1.75,
            82.2,
            "JudgeZscoreNorm_WorkshopLab_finalist_cutoff_Evt045"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_harsh_judge_bias_046",
            "harsh_judge_bias_careerexpo",
            "TX_PESSIMISTIC_JUDGEZSCORENORM",
            "DataScienceClub_JudgeZscoreNorm",
            41,
            2,
            1.9,
            94.7,
            "JudgeZscoreNorm_CareerExpo_harsh_judge_bias_Evt046"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_weighted_criteria_047",
            "weighted_criteria_alumnisummit",
            "INDEX_COVERED_JUDGEZSCORENORM",
            "AthleticsCouncil_JudgeZscoreNorm",
            60,
            3,
            2.05,
            91.2,
            "JudgeZscoreNorm_AlumniSummit_weighted_criteria_Evt047"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_conflict_recusal_048",
            "conflict_recusal_founderpitch",
            "WS_FANOUT_SHARD_JUDGEZSCORENORM",
            "FinTechForum_JudgeZscoreNorm",
            89,
            4,
            1.0,
            95.0,
            "JudgeZscoreNorm_FounderPitch_conflict_recusal_Evt048"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_tie_break_impact_049",
            "tie_break_impact_volunteerdrive",
            "BATCH_ASYNC_JOB_JUDGEZSCORENORM",
            "EntrepreneurCell_JudgeZscoreNorm",
            148,
            5,
            1.15,
            91.2,
            "JudgeZscoreNorm_VolunteerDrive_tie_break_impact_Evt049"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_finalist_cutoff_050",
            "finalist_cutoff_cluborientation",
            "SANDBOX_WEBHOOK_JUDGEZSCORENORM",
            "RoboticsSociety_JudgeZscoreNorm",
            212,
            1,
            1.3,
            87.2,
            "JudgeZscoreNorm_ClubOrientation_finalist_cutoff_Evt050"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_harsh_judge_bias_051",
            "harsh_judge_bias_certificationexam",
            "PDF_RENDER_POOL_JUDGEZSCORENORM",
            "DataScienceClub_JudgeZscoreNorm",
            276,
            2,
            1.45,
            82.2,
            "JudgeZscoreNorm_CertificationExam_harsh_judge_bias_Evt051"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_weighted_criteria_052",
            "weighted_criteria_techsymposium",
            "TX_PESSIMISTIC_JUDGEZSCORENORM",
            "AthleticsCouncil_JudgeZscoreNorm",
            65,
            3,
            1.6,
            94.7,
            "JudgeZscoreNorm_TechSymposium_weighted_criteria_Evt052"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_conflict_recusal_053",
            "conflict_recusal_culturalfest",
            "INDEX_COVERED_JUDGEZSCORENORM",
            "FinTechForum_JudgeZscoreNorm",
            84,
            4,
            1.75,
            91.2,
            "JudgeZscoreNorm_CulturalFest_conflict_recusal_Evt053"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_tie_break_impact_054",
            "tie_break_impact_sportsleague",
            "WS_FANOUT_SHARD_JUDGEZSCORENORM",
            "EntrepreneurCell_JudgeZscoreNorm",
            113,
            5,
            1.9,
            95.0,
            "JudgeZscoreNorm_SportsLeague_tie_break_impact_Evt054"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_finalist_cutoff_055",
            "finalist_cutoff_researchcolloquium",
            "BATCH_ASYNC_JOB_JUDGEZSCORENORM",
            "RoboticsSociety_JudgeZscoreNorm",
            172,
            1,
            2.05,
            91.2,
            "JudgeZscoreNorm_ResearchColloquium_finalist_cutoff_Evt055"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_harsh_judge_bias_056",
            "harsh_judge_bias_opensourceday",
            "SANDBOX_WEBHOOK_JUDGEZSCORENORM",
            "DataScienceClub_JudgeZscoreNorm",
            236,
            2,
            1.0,
            87.2,
            "JudgeZscoreNorm_OpenSourceDay_harsh_judge_bias_Evt056"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_weighted_criteria_057",
            "weighted_criteria_keynoteplenary",
            "PDF_RENDER_POOL_JUDGEZSCORENORM",
            "AthleticsCouncil_JudgeZscoreNorm",
            300,
            3,
            1.15,
            82.2,
            "JudgeZscoreNorm_KeynotePlenary_weighted_criteria_Evt057"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_conflict_recusal_058",
            "conflict_recusal_paneldebate",
            "TX_PESSIMISTIC_JUDGEZSCORENORM",
            "FinTechForum_JudgeZscoreNorm",
            89,
            4,
            1.3,
            94.7,
            "JudgeZscoreNorm_PanelDebate_conflict_recusal_Evt058"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_tie_break_impact_059",
            "tie_break_impact_campushackathon",
            "INDEX_COVERED_JUDGEZSCORENORM",
            "EntrepreneurCell_JudgeZscoreNorm",
            108,
            5,
            1.45,
            91.2,
            "JudgeZscoreNorm_CampusHackathon_tie_break_impact_Evt059"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_finalist_cutoff_060",
            "finalist_cutoff_workshoplab",
            "WS_FANOUT_SHARD_JUDGEZSCORENORM",
            "RoboticsSociety_JudgeZscoreNorm",
            137,
            1,
            1.6,
            95.0,
            "JudgeZscoreNorm_WorkshopLab_finalist_cutoff_Evt060"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_harsh_judge_bias_061",
            "harsh_judge_bias_careerexpo",
            "BATCH_ASYNC_JOB_JUDGEZSCORENORM",
            "DataScienceClub_JudgeZscoreNorm",
            196,
            2,
            1.75,
            91.2,
            "JudgeZscoreNorm_CareerExpo_harsh_judge_bias_Evt061"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_weighted_criteria_062",
            "weighted_criteria_alumnisummit",
            "SANDBOX_WEBHOOK_JUDGEZSCORENORM",
            "AthleticsCouncil_JudgeZscoreNorm",
            260,
            3,
            1.9,
            87.2,
            "JudgeZscoreNorm_AlumniSummit_weighted_criteria_Evt062"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_conflict_recusal_063",
            "conflict_recusal_founderpitch",
            "PDF_RENDER_POOL_JUDGEZSCORENORM",
            "FinTechForum_JudgeZscoreNorm",
            240,
            4,
            2.05,
            82.2,
            "JudgeZscoreNorm_FounderPitch_conflict_recusal_Evt063"
        ));
        return entries;
    }

    private static List<JudgeZscoreNormPolicyRule> loadStageDeltaPolicies() {
        List<JudgeZscoreNormPolicyRule> entries = new ArrayList<>(22);
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_tie_break_impact_064",
            "tie_break_impact_careerexpo",
            "INDEX_COVERED_JUDGEZSCORENORM",
            "CyberDefenseLab_JudgeZscoreNorm",
            44,
            5,
            1.0,
            92.4,
            "JudgeZscoreNorm_CareerExpo_tie_break_impact_Evt064"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_finalist_cutoff_065",
            "finalist_cutoff_alumnisummit",
            "WS_FANOUT_SHARD_JUDGEZSCORENORM",
            "DebateUnion_JudgeZscoreNorm",
            73,
            1,
            1.15,
            89.0,
            "JudgeZscoreNorm_AlumniSummit_finalist_cutoff_Evt065"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_harsh_judge_bias_066",
            "harsh_judge_bias_founderpitch",
            "BATCH_ASYNC_JOB_JUDGEZSCORENORM",
            "DesignCollective_JudgeZscoreNorm",
            132,
            2,
            1.3,
            92.4,
            "JudgeZscoreNorm_FounderPitch_harsh_judge_bias_Evt066"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_weighted_criteria_067",
            "weighted_criteria_volunteerdrive",
            "SANDBOX_WEBHOOK_JUDGEZSCORENORM",
            "CloudNativeChapter_JudgeZscoreNorm",
            196,
            3,
            1.45,
            88.4,
            "JudgeZscoreNorm_VolunteerDrive_weighted_criteria_Evt067"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_conflict_recusal_068",
            "conflict_recusal_cluborientation",
            "PDF_RENDER_POOL_JUDGEZSCORENORM",
            "EngineeringGuild_JudgeZscoreNorm",
            260,
            4,
            1.6,
            83.4,
            "JudgeZscoreNorm_ClubOrientation_conflict_recusal_Evt068"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_tie_break_impact_069",
            "tie_break_impact_certificationexam",
            "TX_PESSIMISTIC_JUDGEZSCORENORM",
            "CyberDefenseLab_JudgeZscoreNorm",
            49,
            5,
            1.75,
            95.9,
            "JudgeZscoreNorm_CertificationExam_tie_break_impact_Evt069"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_finalist_cutoff_070",
            "finalist_cutoff_techsymposium",
            "INDEX_COVERED_JUDGEZSCORENORM",
            "DebateUnion_JudgeZscoreNorm",
            68,
            1,
            1.9,
            92.4,
            "JudgeZscoreNorm_TechSymposium_finalist_cutoff_Evt070"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_harsh_judge_bias_071",
            "harsh_judge_bias_culturalfest",
            "WS_FANOUT_SHARD_JUDGEZSCORENORM",
            "DesignCollective_JudgeZscoreNorm",
            97,
            2,
            2.05,
            89.0,
            "JudgeZscoreNorm_CulturalFest_harsh_judge_bias_Evt071"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_weighted_criteria_072",
            "weighted_criteria_sportsleague",
            "BATCH_ASYNC_JOB_JUDGEZSCORENORM",
            "CloudNativeChapter_JudgeZscoreNorm",
            156,
            3,
            1.0,
            92.4,
            "JudgeZscoreNorm_SportsLeague_weighted_criteria_Evt072"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_conflict_recusal_073",
            "conflict_recusal_researchcolloquium",
            "SANDBOX_WEBHOOK_JUDGEZSCORENORM",
            "EngineeringGuild_JudgeZscoreNorm",
            220,
            4,
            1.15,
            88.4,
            "JudgeZscoreNorm_ResearchColloquium_conflict_recusal_Evt073"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_tie_break_impact_074",
            "tie_break_impact_opensourceday",
            "PDF_RENDER_POOL_JUDGEZSCORENORM",
            "CyberDefenseLab_JudgeZscoreNorm",
            284,
            5,
            1.3,
            83.4,
            "JudgeZscoreNorm_OpenSourceDay_tie_break_impact_Evt074"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_finalist_cutoff_075",
            "finalist_cutoff_keynoteplenary",
            "TX_PESSIMISTIC_JUDGEZSCORENORM",
            "DebateUnion_JudgeZscoreNorm",
            73,
            1,
            1.45,
            95.9,
            "JudgeZscoreNorm_KeynotePlenary_finalist_cutoff_Evt075"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_harsh_judge_bias_076",
            "harsh_judge_bias_paneldebate",
            "INDEX_COVERED_JUDGEZSCORENORM",
            "DesignCollective_JudgeZscoreNorm",
            92,
            2,
            1.6,
            92.4,
            "JudgeZscoreNorm_PanelDebate_harsh_judge_bias_Evt076"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_weighted_criteria_077",
            "weighted_criteria_campushackathon",
            "WS_FANOUT_SHARD_JUDGEZSCORENORM",
            "CloudNativeChapter_JudgeZscoreNorm",
            121,
            3,
            1.75,
            89.0,
            "JudgeZscoreNorm_CampusHackathon_weighted_criteria_Evt077"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_conflict_recusal_078",
            "conflict_recusal_workshoplab",
            "BATCH_ASYNC_JOB_JUDGEZSCORENORM",
            "EngineeringGuild_JudgeZscoreNorm",
            180,
            4,
            1.9,
            92.4,
            "JudgeZscoreNorm_WorkshopLab_conflict_recusal_Evt078"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_tie_break_impact_079",
            "tie_break_impact_careerexpo",
            "SANDBOX_WEBHOOK_JUDGEZSCORENORM",
            "CyberDefenseLab_JudgeZscoreNorm",
            244,
            5,
            2.05,
            88.4,
            "JudgeZscoreNorm_CareerExpo_tie_break_impact_Evt079"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_finalist_cutoff_080",
            "finalist_cutoff_alumnisummit",
            "PDF_RENDER_POOL_JUDGEZSCORENORM",
            "DebateUnion_JudgeZscoreNorm",
            308,
            1,
            1.0,
            83.4,
            "JudgeZscoreNorm_AlumniSummit_finalist_cutoff_Evt080"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_harsh_judge_bias_081",
            "harsh_judge_bias_founderpitch",
            "TX_PESSIMISTIC_JUDGEZSCORENORM",
            "DesignCollective_JudgeZscoreNorm",
            97,
            2,
            1.15,
            95.9,
            "JudgeZscoreNorm_FounderPitch_harsh_judge_bias_Evt081"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_weighted_criteria_082",
            "weighted_criteria_volunteerdrive",
            "INDEX_COVERED_JUDGEZSCORENORM",
            "CloudNativeChapter_JudgeZscoreNorm",
            116,
            3,
            1.3,
            92.4,
            "JudgeZscoreNorm_VolunteerDrive_weighted_criteria_Evt082"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_conflict_recusal_083",
            "conflict_recusal_cluborientation",
            "WS_FANOUT_SHARD_JUDGEZSCORENORM",
            "EngineeringGuild_JudgeZscoreNorm",
            145,
            4,
            1.45,
            89.0,
            "JudgeZscoreNorm_ClubOrientation_conflict_recusal_Evt083"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_tie_break_impact_084",
            "tie_break_impact_certificationexam",
            "BATCH_ASYNC_JOB_JUDGEZSCORENORM",
            "CyberDefenseLab_JudgeZscoreNorm",
            120,
            5,
            1.6,
            92.4,
            "JudgeZscoreNorm_CertificationExam_tie_break_impact_Evt084"
        ));
        return entries;
    }

    private static List<JudgeZscoreNormPolicyRule> loadStageEpsilonPolicies() {
        List<JudgeZscoreNormPolicyRule> entries = new ArrayList<>(22);
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_finalist_cutoff_085",
            "finalist_cutoff_volunteerdrive",
            "PDF_RENDER_POOL_JUDGEZSCORENORM",
            "DataScienceClub_JudgeZscoreNorm",
            244,
            1,
            1.75,
            84.6,
            "JudgeZscoreNorm_VolunteerDrive_finalist_cutoff_Evt085"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_harsh_judge_bias_086",
            "harsh_judge_bias_cluborientation",
            "TX_PESSIMISTIC_JUDGEZSCORENORM",
            "AthleticsCouncil_JudgeZscoreNorm",
            33,
            2,
            1.9,
            97.0,
            "JudgeZscoreNorm_ClubOrientation_harsh_judge_bias_Evt086"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_weighted_criteria_087",
            "weighted_criteria_certificationexam",
            "INDEX_COVERED_JUDGEZSCORENORM",
            "FinTechForum_JudgeZscoreNorm",
            52,
            3,
            2.05,
            93.6,
            "JudgeZscoreNorm_CertificationExam_weighted_criteria_Evt087"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_conflict_recusal_088",
            "conflict_recusal_techsymposium",
            "WS_FANOUT_SHARD_JUDGEZSCORENORM",
            "EntrepreneurCell_JudgeZscoreNorm",
            81,
            4,
            1.0,
            90.2,
            "JudgeZscoreNorm_TechSymposium_conflict_recusal_Evt088"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_tie_break_impact_089",
            "tie_break_impact_culturalfest",
            "BATCH_ASYNC_JOB_JUDGEZSCORENORM",
            "RoboticsSociety_JudgeZscoreNorm",
            140,
            5,
            1.15,
            86.4,
            "JudgeZscoreNorm_CulturalFest_tie_break_impact_Evt089"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_finalist_cutoff_090",
            "finalist_cutoff_sportsleague",
            "SANDBOX_WEBHOOK_JUDGEZSCORENORM",
            "DataScienceClub_JudgeZscoreNorm",
            204,
            1,
            1.3,
            89.6,
            "JudgeZscoreNorm_SportsLeague_finalist_cutoff_Evt090"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_harsh_judge_bias_091",
            "harsh_judge_bias_researchcolloquium",
            "PDF_RENDER_POOL_JUDGEZSCORENORM",
            "AthleticsCouncil_JudgeZscoreNorm",
            268,
            2,
            1.45,
            84.6,
            "JudgeZscoreNorm_ResearchColloquium_harsh_judge_bias_Evt091"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_weighted_criteria_092",
            "weighted_criteria_opensourceday",
            "TX_PESSIMISTIC_JUDGEZSCORENORM",
            "FinTechForum_JudgeZscoreNorm",
            57,
            3,
            1.6,
            97.0,
            "JudgeZscoreNorm_OpenSourceDay_weighted_criteria_Evt092"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_conflict_recusal_093",
            "conflict_recusal_keynoteplenary",
            "INDEX_COVERED_JUDGEZSCORENORM",
            "EntrepreneurCell_JudgeZscoreNorm",
            76,
            4,
            1.75,
            93.6,
            "JudgeZscoreNorm_KeynotePlenary_conflict_recusal_Evt093"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_tie_break_impact_094",
            "tie_break_impact_paneldebate",
            "WS_FANOUT_SHARD_JUDGEZSCORENORM",
            "RoboticsSociety_JudgeZscoreNorm",
            105,
            5,
            1.9,
            90.2,
            "JudgeZscoreNorm_PanelDebate_tie_break_impact_Evt094"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_finalist_cutoff_095",
            "finalist_cutoff_campushackathon",
            "BATCH_ASYNC_JOB_JUDGEZSCORENORM",
            "DataScienceClub_JudgeZscoreNorm",
            164,
            1,
            2.05,
            86.4,
            "JudgeZscoreNorm_CampusHackathon_finalist_cutoff_Evt095"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_harsh_judge_bias_096",
            "harsh_judge_bias_workshoplab",
            "SANDBOX_WEBHOOK_JUDGEZSCORENORM",
            "AthleticsCouncil_JudgeZscoreNorm",
            228,
            2,
            1.0,
            89.6,
            "JudgeZscoreNorm_WorkshopLab_harsh_judge_bias_Evt096"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_weighted_criteria_097",
            "weighted_criteria_careerexpo",
            "PDF_RENDER_POOL_JUDGEZSCORENORM",
            "FinTechForum_JudgeZscoreNorm",
            292,
            3,
            1.15,
            84.6,
            "JudgeZscoreNorm_CareerExpo_weighted_criteria_Evt097"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_conflict_recusal_098",
            "conflict_recusal_alumnisummit",
            "TX_PESSIMISTIC_JUDGEZSCORENORM",
            "EntrepreneurCell_JudgeZscoreNorm",
            81,
            4,
            1.3,
            97.0,
            "JudgeZscoreNorm_AlumniSummit_conflict_recusal_Evt098"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_tie_break_impact_099",
            "tie_break_impact_founderpitch",
            "INDEX_COVERED_JUDGEZSCORENORM",
            "RoboticsSociety_JudgeZscoreNorm",
            100,
            5,
            1.45,
            93.6,
            "JudgeZscoreNorm_FounderPitch_tie_break_impact_Evt099"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_finalist_cutoff_100",
            "finalist_cutoff_volunteerdrive",
            "WS_FANOUT_SHARD_JUDGEZSCORENORM",
            "DataScienceClub_JudgeZscoreNorm",
            129,
            1,
            1.6,
            90.2,
            "JudgeZscoreNorm_VolunteerDrive_finalist_cutoff_Evt100"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_harsh_judge_bias_101",
            "harsh_judge_bias_cluborientation",
            "BATCH_ASYNC_JOB_JUDGEZSCORENORM",
            "AthleticsCouncil_JudgeZscoreNorm",
            188,
            2,
            1.75,
            86.4,
            "JudgeZscoreNorm_ClubOrientation_harsh_judge_bias_Evt101"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_weighted_criteria_102",
            "weighted_criteria_certificationexam",
            "SANDBOX_WEBHOOK_JUDGEZSCORENORM",
            "FinTechForum_JudgeZscoreNorm",
            252,
            3,
            1.9,
            89.6,
            "JudgeZscoreNorm_CertificationExam_weighted_criteria_Evt102"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_conflict_recusal_103",
            "conflict_recusal_techsymposium",
            "PDF_RENDER_POOL_JUDGEZSCORENORM",
            "EntrepreneurCell_JudgeZscoreNorm",
            316,
            4,
            2.05,
            84.6,
            "JudgeZscoreNorm_TechSymposium_conflict_recusal_Evt103"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_tie_break_impact_104",
            "tie_break_impact_culturalfest",
            "TX_PESSIMISTIC_JUDGEZSCORENORM",
            "RoboticsSociety_JudgeZscoreNorm",
            105,
            5,
            1.0,
            97.0,
            "JudgeZscoreNorm_CulturalFest_tie_break_impact_Evt104"
        ));
        entries.add(new JudgeZscoreNormPolicyRule(
            "es_judge_zscore_norm_finalist_cutoff_105",
            "finalist_cutoff_sportsleague",
            "INDEX_COVERED_JUDGEZSCORENORM",
            "DataScienceClub_JudgeZscoreNorm",
            40,
            1,
            1.15,
            93.6,
            "JudgeZscoreNorm_SportsLeague_finalist_cutoff_Evt105"
        ));
        return entries;
    }

    public double computeJudgeZscoreNormHarshJudgeBiasSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for JudgeZscoreNorm.harsh_judge_bias");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeJudgeZscoreNormWeightedCriteriaSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for JudgeZscoreNorm.weighted_criteria");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeJudgeZscoreNormConflictRecusalSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for JudgeZscoreNorm.conflict_recusal");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeJudgeZscoreNormTieBreakImpactSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for JudgeZscoreNorm.tie_break_impact");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeJudgeZscoreNormFinalistCutoffSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for JudgeZscoreNorm.finalist_cutoff");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
