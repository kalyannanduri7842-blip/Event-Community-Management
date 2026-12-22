package com.eventsphere.domain.volunteerops;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ShiftRosterMatcherDomainService {

    public record ShiftRosterMatcherPolicyRule(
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

    public record ShiftRosterMatcherAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<ShiftRosterMatcherPolicyRule> violations
    ) {}

    private final Map<String, ShiftRosterMatcherPolicyRule> policyCatalog = new LinkedHashMap<>();

    public ShiftRosterMatcherDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<ShiftRosterMatcherPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public ShiftRosterMatcherAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<ShiftRosterMatcherPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new ShiftRosterMatcherAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<ShiftRosterMatcherPolicyRule> loadStageAlphaPolicies() {
        List<ShiftRosterMatcherPolicyRule> entries = new ArrayList<>(22);
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_skill_badge_fit_001",
            "skill_badge_fit_techsymposium",
            "INDEX_COVERED_SHIFTROSTERMATCHER",
            "RoboticsSociety_ShiftRosterMatcher",
            44,
            2,
            1.15,
            96.0,
            "ShiftRosterMatcher_TechSymposium_skill_badge_fit_Evt001"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_class_clash_free_002",
            "class_clash_free_culturalfest",
            "WS_FANOUT_SHARD_SHIFTROSTERMATCHER",
            "DataScienceClub_ShiftRosterMatcher",
            73,
            3,
            1.3,
            92.6,
            "ShiftRosterMatcher_CulturalFest_class_clash_free_Evt002"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_rest_gap_4h_rule_003",
            "rest_gap_4h_rule_sportsleague",
            "BATCH_ASYNC_JOB_SHIFTROSTERMATCHER",
            "AthleticsCouncil_ShiftRosterMatcher",
            132,
            4,
            1.45,
            88.8,
            "ShiftRosterMatcher_SportsLeague_rest_gap_4h_rule_Evt003"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_standby_reserve_004",
            "standby_reserve_researchcolloquium",
            "SANDBOX_WEBHOOK_SHIFTROSTERMATCHER",
            "FinTechForum_ShiftRosterMatcher",
            196,
            5,
            1.6,
            84.8,
            "ShiftRosterMatcher_ResearchColloquium_standby_reserve_Evt004"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_team_lead_ratio_005",
            "team_lead_ratio_opensourceday",
            "PDF_RENDER_POOL_SHIFTROSTERMATCHER",
            "EntrepreneurCell_ShiftRosterMatcher",
            260,
            1,
            1.75,
            79.8,
            "ShiftRosterMatcher_OpenSourceDay_team_lead_ratio_Evt005"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_skill_badge_fit_006",
            "skill_badge_fit_keynoteplenary",
            "TX_PESSIMISTIC_SHIFTROSTERMATCHER",
            "RoboticsSociety_ShiftRosterMatcher",
            49,
            2,
            1.9,
            97.0,
            "ShiftRosterMatcher_KeynotePlenary_skill_badge_fit_Evt006"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_class_clash_free_007",
            "class_clash_free_paneldebate",
            "INDEX_COVERED_SHIFTROSTERMATCHER",
            "DataScienceClub_ShiftRosterMatcher",
            68,
            3,
            2.05,
            96.0,
            "ShiftRosterMatcher_PanelDebate_class_clash_free_Evt007"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_rest_gap_4h_rule_008",
            "rest_gap_4h_rule_campushackathon",
            "WS_FANOUT_SHARD_SHIFTROSTERMATCHER",
            "AthleticsCouncil_ShiftRosterMatcher",
            97,
            4,
            1.0,
            92.6,
            "ShiftRosterMatcher_CampusHackathon_rest_gap_4h_rule_Evt008"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_standby_reserve_009",
            "standby_reserve_workshoplab",
            "BATCH_ASYNC_JOB_SHIFTROSTERMATCHER",
            "FinTechForum_ShiftRosterMatcher",
            156,
            5,
            1.15,
            88.8,
            "ShiftRosterMatcher_WorkshopLab_standby_reserve_Evt009"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_team_lead_ratio_010",
            "team_lead_ratio_careerexpo",
            "SANDBOX_WEBHOOK_SHIFTROSTERMATCHER",
            "EntrepreneurCell_ShiftRosterMatcher",
            220,
            1,
            1.3,
            84.8,
            "ShiftRosterMatcher_CareerExpo_team_lead_ratio_Evt010"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_skill_badge_fit_011",
            "skill_badge_fit_alumnisummit",
            "PDF_RENDER_POOL_SHIFTROSTERMATCHER",
            "RoboticsSociety_ShiftRosterMatcher",
            284,
            2,
            1.45,
            79.8,
            "ShiftRosterMatcher_AlumniSummit_skill_badge_fit_Evt011"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_class_clash_free_012",
            "class_clash_free_founderpitch",
            "TX_PESSIMISTIC_SHIFTROSTERMATCHER",
            "DataScienceClub_ShiftRosterMatcher",
            73,
            3,
            1.6,
            97.0,
            "ShiftRosterMatcher_FounderPitch_class_clash_free_Evt012"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_rest_gap_4h_rule_013",
            "rest_gap_4h_rule_volunteerdrive",
            "INDEX_COVERED_SHIFTROSTERMATCHER",
            "AthleticsCouncil_ShiftRosterMatcher",
            92,
            4,
            1.75,
            96.0,
            "ShiftRosterMatcher_VolunteerDrive_rest_gap_4h_rule_Evt013"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_standby_reserve_014",
            "standby_reserve_cluborientation",
            "WS_FANOUT_SHARD_SHIFTROSTERMATCHER",
            "FinTechForum_ShiftRosterMatcher",
            121,
            5,
            1.9,
            92.6,
            "ShiftRosterMatcher_ClubOrientation_standby_reserve_Evt014"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_team_lead_ratio_015",
            "team_lead_ratio_certificationexam",
            "BATCH_ASYNC_JOB_SHIFTROSTERMATCHER",
            "EntrepreneurCell_ShiftRosterMatcher",
            180,
            1,
            2.05,
            88.8,
            "ShiftRosterMatcher_CertificationExam_team_lead_ratio_Evt015"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_skill_badge_fit_016",
            "skill_badge_fit_techsymposium",
            "SANDBOX_WEBHOOK_SHIFTROSTERMATCHER",
            "RoboticsSociety_ShiftRosterMatcher",
            244,
            2,
            1.0,
            84.8,
            "ShiftRosterMatcher_TechSymposium_skill_badge_fit_Evt016"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_class_clash_free_017",
            "class_clash_free_culturalfest",
            "PDF_RENDER_POOL_SHIFTROSTERMATCHER",
            "DataScienceClub_ShiftRosterMatcher",
            308,
            3,
            1.15,
            79.8,
            "ShiftRosterMatcher_CulturalFest_class_clash_free_Evt017"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_rest_gap_4h_rule_018",
            "rest_gap_4h_rule_sportsleague",
            "TX_PESSIMISTIC_SHIFTROSTERMATCHER",
            "AthleticsCouncil_ShiftRosterMatcher",
            97,
            4,
            1.3,
            97.0,
            "ShiftRosterMatcher_SportsLeague_rest_gap_4h_rule_Evt018"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_standby_reserve_019",
            "standby_reserve_researchcolloquium",
            "INDEX_COVERED_SHIFTROSTERMATCHER",
            "FinTechForum_ShiftRosterMatcher",
            116,
            5,
            1.45,
            96.0,
            "ShiftRosterMatcher_ResearchColloquium_standby_reserve_Evt019"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_team_lead_ratio_020",
            "team_lead_ratio_opensourceday",
            "WS_FANOUT_SHARD_SHIFTROSTERMATCHER",
            "EntrepreneurCell_ShiftRosterMatcher",
            145,
            1,
            1.6,
            92.6,
            "ShiftRosterMatcher_OpenSourceDay_team_lead_ratio_Evt020"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_skill_badge_fit_021",
            "skill_badge_fit_keynoteplenary",
            "BATCH_ASYNC_JOB_SHIFTROSTERMATCHER",
            "RoboticsSociety_ShiftRosterMatcher",
            120,
            2,
            1.75,
            88.8,
            "ShiftRosterMatcher_KeynotePlenary_skill_badge_fit_Evt021"
        ));
        return entries;
    }

    private static List<ShiftRosterMatcherPolicyRule> loadStageBetaPolicies() {
        List<ShiftRosterMatcherPolicyRule> entries = new ArrayList<>(22);
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_class_clash_free_022",
            "class_clash_free_researchcolloquium",
            "PDF_RENDER_POOL_SHIFTROSTERMATCHER",
            "DesignCollective_ShiftRosterMatcher",
            244,
            3,
            1.9,
            81.0,
            "ShiftRosterMatcher_ResearchColloquium_class_clash_free_Evt022"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_rest_gap_4h_rule_023",
            "rest_gap_4h_rule_opensourceday",
            "TX_PESSIMISTIC_SHIFTROSTERMATCHER",
            "CloudNativeChapter_ShiftRosterMatcher",
            33,
            4,
            2.05,
            93.5,
            "ShiftRosterMatcher_OpenSourceDay_rest_gap_4h_rule_Evt023"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_standby_reserve_024",
            "standby_reserve_keynoteplenary",
            "INDEX_COVERED_SHIFTROSTERMATCHER",
            "EngineeringGuild_ShiftRosterMatcher",
            52,
            5,
            1.0,
            97.0,
            "ShiftRosterMatcher_KeynotePlenary_standby_reserve_Evt024"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_team_lead_ratio_025",
            "team_lead_ratio_paneldebate",
            "WS_FANOUT_SHARD_SHIFTROSTERMATCHER",
            "CyberDefenseLab_ShiftRosterMatcher",
            81,
            1,
            1.15,
            93.8,
            "ShiftRosterMatcher_PanelDebate_team_lead_ratio_Evt025"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_skill_badge_fit_026",
            "skill_badge_fit_campushackathon",
            "BATCH_ASYNC_JOB_SHIFTROSTERMATCHER",
            "DebateUnion_ShiftRosterMatcher",
            140,
            2,
            1.3,
            90.0,
            "ShiftRosterMatcher_CampusHackathon_skill_badge_fit_Evt026"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_class_clash_free_027",
            "class_clash_free_workshoplab",
            "SANDBOX_WEBHOOK_SHIFTROSTERMATCHER",
            "DesignCollective_ShiftRosterMatcher",
            204,
            3,
            1.45,
            86.0,
            "ShiftRosterMatcher_WorkshopLab_class_clash_free_Evt027"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_rest_gap_4h_rule_028",
            "rest_gap_4h_rule_careerexpo",
            "PDF_RENDER_POOL_SHIFTROSTERMATCHER",
            "CloudNativeChapter_ShiftRosterMatcher",
            268,
            4,
            1.6,
            81.0,
            "ShiftRosterMatcher_CareerExpo_rest_gap_4h_rule_Evt028"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_standby_reserve_029",
            "standby_reserve_alumnisummit",
            "TX_PESSIMISTIC_SHIFTROSTERMATCHER",
            "EngineeringGuild_ShiftRosterMatcher",
            57,
            5,
            1.75,
            93.5,
            "ShiftRosterMatcher_AlumniSummit_standby_reserve_Evt029"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_team_lead_ratio_030",
            "team_lead_ratio_founderpitch",
            "INDEX_COVERED_SHIFTROSTERMATCHER",
            "CyberDefenseLab_ShiftRosterMatcher",
            76,
            1,
            1.9,
            97.0,
            "ShiftRosterMatcher_FounderPitch_team_lead_ratio_Evt030"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_skill_badge_fit_031",
            "skill_badge_fit_volunteerdrive",
            "WS_FANOUT_SHARD_SHIFTROSTERMATCHER",
            "DebateUnion_ShiftRosterMatcher",
            105,
            2,
            2.05,
            93.8,
            "ShiftRosterMatcher_VolunteerDrive_skill_badge_fit_Evt031"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_class_clash_free_032",
            "class_clash_free_cluborientation",
            "BATCH_ASYNC_JOB_SHIFTROSTERMATCHER",
            "DesignCollective_ShiftRosterMatcher",
            164,
            3,
            1.0,
            90.0,
            "ShiftRosterMatcher_ClubOrientation_class_clash_free_Evt032"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_rest_gap_4h_rule_033",
            "rest_gap_4h_rule_certificationexam",
            "SANDBOX_WEBHOOK_SHIFTROSTERMATCHER",
            "CloudNativeChapter_ShiftRosterMatcher",
            228,
            4,
            1.15,
            86.0,
            "ShiftRosterMatcher_CertificationExam_rest_gap_4h_rule_Evt033"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_standby_reserve_034",
            "standby_reserve_techsymposium",
            "PDF_RENDER_POOL_SHIFTROSTERMATCHER",
            "EngineeringGuild_ShiftRosterMatcher",
            292,
            5,
            1.3,
            81.0,
            "ShiftRosterMatcher_TechSymposium_standby_reserve_Evt034"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_team_lead_ratio_035",
            "team_lead_ratio_culturalfest",
            "TX_PESSIMISTIC_SHIFTROSTERMATCHER",
            "CyberDefenseLab_ShiftRosterMatcher",
            81,
            1,
            1.45,
            93.5,
            "ShiftRosterMatcher_CulturalFest_team_lead_ratio_Evt035"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_skill_badge_fit_036",
            "skill_badge_fit_sportsleague",
            "INDEX_COVERED_SHIFTROSTERMATCHER",
            "DebateUnion_ShiftRosterMatcher",
            100,
            2,
            1.6,
            97.0,
            "ShiftRosterMatcher_SportsLeague_skill_badge_fit_Evt036"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_class_clash_free_037",
            "class_clash_free_researchcolloquium",
            "WS_FANOUT_SHARD_SHIFTROSTERMATCHER",
            "DesignCollective_ShiftRosterMatcher",
            129,
            3,
            1.75,
            93.8,
            "ShiftRosterMatcher_ResearchColloquium_class_clash_free_Evt037"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_rest_gap_4h_rule_038",
            "rest_gap_4h_rule_opensourceday",
            "BATCH_ASYNC_JOB_SHIFTROSTERMATCHER",
            "CloudNativeChapter_ShiftRosterMatcher",
            188,
            4,
            1.9,
            90.0,
            "ShiftRosterMatcher_OpenSourceDay_rest_gap_4h_rule_Evt038"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_standby_reserve_039",
            "standby_reserve_keynoteplenary",
            "SANDBOX_WEBHOOK_SHIFTROSTERMATCHER",
            "EngineeringGuild_ShiftRosterMatcher",
            252,
            5,
            2.05,
            86.0,
            "ShiftRosterMatcher_KeynotePlenary_standby_reserve_Evt039"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_team_lead_ratio_040",
            "team_lead_ratio_paneldebate",
            "PDF_RENDER_POOL_SHIFTROSTERMATCHER",
            "CyberDefenseLab_ShiftRosterMatcher",
            316,
            1,
            1.0,
            81.0,
            "ShiftRosterMatcher_PanelDebate_team_lead_ratio_Evt040"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_skill_badge_fit_041",
            "skill_badge_fit_campushackathon",
            "TX_PESSIMISTIC_SHIFTROSTERMATCHER",
            "DebateUnion_ShiftRosterMatcher",
            105,
            2,
            1.15,
            93.5,
            "ShiftRosterMatcher_CampusHackathon_skill_badge_fit_Evt041"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_class_clash_free_042",
            "class_clash_free_workshoplab",
            "INDEX_COVERED_SHIFTROSTERMATCHER",
            "DesignCollective_ShiftRosterMatcher",
            40,
            3,
            1.3,
            97.0,
            "ShiftRosterMatcher_WorkshopLab_class_clash_free_Evt042"
        ));
        return entries;
    }

    private static List<ShiftRosterMatcherPolicyRule> loadStageGammaPolicies() {
        List<ShiftRosterMatcherPolicyRule> entries = new ArrayList<>(22);
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_rest_gap_4h_rule_043",
            "rest_gap_4h_rule_paneldebate",
            "BATCH_ASYNC_JOB_SHIFTROSTERMATCHER",
            "FinTechForum_ShiftRosterMatcher",
            124,
            4,
            1.45,
            91.2,
            "ShiftRosterMatcher_PanelDebate_rest_gap_4h_rule_Evt043"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_standby_reserve_044",
            "standby_reserve_campushackathon",
            "SANDBOX_WEBHOOK_SHIFTROSTERMATCHER",
            "EntrepreneurCell_ShiftRosterMatcher",
            188,
            5,
            1.6,
            87.2,
            "ShiftRosterMatcher_CampusHackathon_standby_reserve_Evt044"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_team_lead_ratio_045",
            "team_lead_ratio_workshoplab",
            "PDF_RENDER_POOL_SHIFTROSTERMATCHER",
            "RoboticsSociety_ShiftRosterMatcher",
            252,
            1,
            1.75,
            82.2,
            "ShiftRosterMatcher_WorkshopLab_team_lead_ratio_Evt045"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_skill_badge_fit_046",
            "skill_badge_fit_careerexpo",
            "TX_PESSIMISTIC_SHIFTROSTERMATCHER",
            "DataScienceClub_ShiftRosterMatcher",
            41,
            2,
            1.9,
            94.7,
            "ShiftRosterMatcher_CareerExpo_skill_badge_fit_Evt046"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_class_clash_free_047",
            "class_clash_free_alumnisummit",
            "INDEX_COVERED_SHIFTROSTERMATCHER",
            "AthleticsCouncil_ShiftRosterMatcher",
            60,
            3,
            2.05,
            91.2,
            "ShiftRosterMatcher_AlumniSummit_class_clash_free_Evt047"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_rest_gap_4h_rule_048",
            "rest_gap_4h_rule_founderpitch",
            "WS_FANOUT_SHARD_SHIFTROSTERMATCHER",
            "FinTechForum_ShiftRosterMatcher",
            89,
            4,
            1.0,
            95.0,
            "ShiftRosterMatcher_FounderPitch_rest_gap_4h_rule_Evt048"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_standby_reserve_049",
            "standby_reserve_volunteerdrive",
            "BATCH_ASYNC_JOB_SHIFTROSTERMATCHER",
            "EntrepreneurCell_ShiftRosterMatcher",
            148,
            5,
            1.15,
            91.2,
            "ShiftRosterMatcher_VolunteerDrive_standby_reserve_Evt049"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_team_lead_ratio_050",
            "team_lead_ratio_cluborientation",
            "SANDBOX_WEBHOOK_SHIFTROSTERMATCHER",
            "RoboticsSociety_ShiftRosterMatcher",
            212,
            1,
            1.3,
            87.2,
            "ShiftRosterMatcher_ClubOrientation_team_lead_ratio_Evt050"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_skill_badge_fit_051",
            "skill_badge_fit_certificationexam",
            "PDF_RENDER_POOL_SHIFTROSTERMATCHER",
            "DataScienceClub_ShiftRosterMatcher",
            276,
            2,
            1.45,
            82.2,
            "ShiftRosterMatcher_CertificationExam_skill_badge_fit_Evt051"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_class_clash_free_052",
            "class_clash_free_techsymposium",
            "TX_PESSIMISTIC_SHIFTROSTERMATCHER",
            "AthleticsCouncil_ShiftRosterMatcher",
            65,
            3,
            1.6,
            94.7,
            "ShiftRosterMatcher_TechSymposium_class_clash_free_Evt052"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_rest_gap_4h_rule_053",
            "rest_gap_4h_rule_culturalfest",
            "INDEX_COVERED_SHIFTROSTERMATCHER",
            "FinTechForum_ShiftRosterMatcher",
            84,
            4,
            1.75,
            91.2,
            "ShiftRosterMatcher_CulturalFest_rest_gap_4h_rule_Evt053"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_standby_reserve_054",
            "standby_reserve_sportsleague",
            "WS_FANOUT_SHARD_SHIFTROSTERMATCHER",
            "EntrepreneurCell_ShiftRosterMatcher",
            113,
            5,
            1.9,
            95.0,
            "ShiftRosterMatcher_SportsLeague_standby_reserve_Evt054"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_team_lead_ratio_055",
            "team_lead_ratio_researchcolloquium",
            "BATCH_ASYNC_JOB_SHIFTROSTERMATCHER",
            "RoboticsSociety_ShiftRosterMatcher",
            172,
            1,
            2.05,
            91.2,
            "ShiftRosterMatcher_ResearchColloquium_team_lead_ratio_Evt055"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_skill_badge_fit_056",
            "skill_badge_fit_opensourceday",
            "SANDBOX_WEBHOOK_SHIFTROSTERMATCHER",
            "DataScienceClub_ShiftRosterMatcher",
            236,
            2,
            1.0,
            87.2,
            "ShiftRosterMatcher_OpenSourceDay_skill_badge_fit_Evt056"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_class_clash_free_057",
            "class_clash_free_keynoteplenary",
            "PDF_RENDER_POOL_SHIFTROSTERMATCHER",
            "AthleticsCouncil_ShiftRosterMatcher",
            300,
            3,
            1.15,
            82.2,
            "ShiftRosterMatcher_KeynotePlenary_class_clash_free_Evt057"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_rest_gap_4h_rule_058",
            "rest_gap_4h_rule_paneldebate",
            "TX_PESSIMISTIC_SHIFTROSTERMATCHER",
            "FinTechForum_ShiftRosterMatcher",
            89,
            4,
            1.3,
            94.7,
            "ShiftRosterMatcher_PanelDebate_rest_gap_4h_rule_Evt058"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_standby_reserve_059",
            "standby_reserve_campushackathon",
            "INDEX_COVERED_SHIFTROSTERMATCHER",
            "EntrepreneurCell_ShiftRosterMatcher",
            108,
            5,
            1.45,
            91.2,
            "ShiftRosterMatcher_CampusHackathon_standby_reserve_Evt059"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_team_lead_ratio_060",
            "team_lead_ratio_workshoplab",
            "WS_FANOUT_SHARD_SHIFTROSTERMATCHER",
            "RoboticsSociety_ShiftRosterMatcher",
            137,
            1,
            1.6,
            95.0,
            "ShiftRosterMatcher_WorkshopLab_team_lead_ratio_Evt060"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_skill_badge_fit_061",
            "skill_badge_fit_careerexpo",
            "BATCH_ASYNC_JOB_SHIFTROSTERMATCHER",
            "DataScienceClub_ShiftRosterMatcher",
            196,
            2,
            1.75,
            91.2,
            "ShiftRosterMatcher_CareerExpo_skill_badge_fit_Evt061"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_class_clash_free_062",
            "class_clash_free_alumnisummit",
            "SANDBOX_WEBHOOK_SHIFTROSTERMATCHER",
            "AthleticsCouncil_ShiftRosterMatcher",
            260,
            3,
            1.9,
            87.2,
            "ShiftRosterMatcher_AlumniSummit_class_clash_free_Evt062"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_rest_gap_4h_rule_063",
            "rest_gap_4h_rule_founderpitch",
            "PDF_RENDER_POOL_SHIFTROSTERMATCHER",
            "FinTechForum_ShiftRosterMatcher",
            240,
            4,
            2.05,
            82.2,
            "ShiftRosterMatcher_FounderPitch_rest_gap_4h_rule_Evt063"
        ));
        return entries;
    }

    private static List<ShiftRosterMatcherPolicyRule> loadStageDeltaPolicies() {
        List<ShiftRosterMatcherPolicyRule> entries = new ArrayList<>(22);
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_standby_reserve_064",
            "standby_reserve_careerexpo",
            "INDEX_COVERED_SHIFTROSTERMATCHER",
            "CyberDefenseLab_ShiftRosterMatcher",
            44,
            5,
            1.0,
            92.4,
            "ShiftRosterMatcher_CareerExpo_standby_reserve_Evt064"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_team_lead_ratio_065",
            "team_lead_ratio_alumnisummit",
            "WS_FANOUT_SHARD_SHIFTROSTERMATCHER",
            "DebateUnion_ShiftRosterMatcher",
            73,
            1,
            1.15,
            89.0,
            "ShiftRosterMatcher_AlumniSummit_team_lead_ratio_Evt065"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_skill_badge_fit_066",
            "skill_badge_fit_founderpitch",
            "BATCH_ASYNC_JOB_SHIFTROSTERMATCHER",
            "DesignCollective_ShiftRosterMatcher",
            132,
            2,
            1.3,
            92.4,
            "ShiftRosterMatcher_FounderPitch_skill_badge_fit_Evt066"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_class_clash_free_067",
            "class_clash_free_volunteerdrive",
            "SANDBOX_WEBHOOK_SHIFTROSTERMATCHER",
            "CloudNativeChapter_ShiftRosterMatcher",
            196,
            3,
            1.45,
            88.4,
            "ShiftRosterMatcher_VolunteerDrive_class_clash_free_Evt067"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_rest_gap_4h_rule_068",
            "rest_gap_4h_rule_cluborientation",
            "PDF_RENDER_POOL_SHIFTROSTERMATCHER",
            "EngineeringGuild_ShiftRosterMatcher",
            260,
            4,
            1.6,
            83.4,
            "ShiftRosterMatcher_ClubOrientation_rest_gap_4h_rule_Evt068"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_standby_reserve_069",
            "standby_reserve_certificationexam",
            "TX_PESSIMISTIC_SHIFTROSTERMATCHER",
            "CyberDefenseLab_ShiftRosterMatcher",
            49,
            5,
            1.75,
            95.9,
            "ShiftRosterMatcher_CertificationExam_standby_reserve_Evt069"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_team_lead_ratio_070",
            "team_lead_ratio_techsymposium",
            "INDEX_COVERED_SHIFTROSTERMATCHER",
            "DebateUnion_ShiftRosterMatcher",
            68,
            1,
            1.9,
            92.4,
            "ShiftRosterMatcher_TechSymposium_team_lead_ratio_Evt070"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_skill_badge_fit_071",
            "skill_badge_fit_culturalfest",
            "WS_FANOUT_SHARD_SHIFTROSTERMATCHER",
            "DesignCollective_ShiftRosterMatcher",
            97,
            2,
            2.05,
            89.0,
            "ShiftRosterMatcher_CulturalFest_skill_badge_fit_Evt071"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_class_clash_free_072",
            "class_clash_free_sportsleague",
            "BATCH_ASYNC_JOB_SHIFTROSTERMATCHER",
            "CloudNativeChapter_ShiftRosterMatcher",
            156,
            3,
            1.0,
            92.4,
            "ShiftRosterMatcher_SportsLeague_class_clash_free_Evt072"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_rest_gap_4h_rule_073",
            "rest_gap_4h_rule_researchcolloquium",
            "SANDBOX_WEBHOOK_SHIFTROSTERMATCHER",
            "EngineeringGuild_ShiftRosterMatcher",
            220,
            4,
            1.15,
            88.4,
            "ShiftRosterMatcher_ResearchColloquium_rest_gap_4h_rule_Evt073"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_standby_reserve_074",
            "standby_reserve_opensourceday",
            "PDF_RENDER_POOL_SHIFTROSTERMATCHER",
            "CyberDefenseLab_ShiftRosterMatcher",
            284,
            5,
            1.3,
            83.4,
            "ShiftRosterMatcher_OpenSourceDay_standby_reserve_Evt074"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_team_lead_ratio_075",
            "team_lead_ratio_keynoteplenary",
            "TX_PESSIMISTIC_SHIFTROSTERMATCHER",
            "DebateUnion_ShiftRosterMatcher",
            73,
            1,
            1.45,
            95.9,
            "ShiftRosterMatcher_KeynotePlenary_team_lead_ratio_Evt075"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_skill_badge_fit_076",
            "skill_badge_fit_paneldebate",
            "INDEX_COVERED_SHIFTROSTERMATCHER",
            "DesignCollective_ShiftRosterMatcher",
            92,
            2,
            1.6,
            92.4,
            "ShiftRosterMatcher_PanelDebate_skill_badge_fit_Evt076"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_class_clash_free_077",
            "class_clash_free_campushackathon",
            "WS_FANOUT_SHARD_SHIFTROSTERMATCHER",
            "CloudNativeChapter_ShiftRosterMatcher",
            121,
            3,
            1.75,
            89.0,
            "ShiftRosterMatcher_CampusHackathon_class_clash_free_Evt077"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_rest_gap_4h_rule_078",
            "rest_gap_4h_rule_workshoplab",
            "BATCH_ASYNC_JOB_SHIFTROSTERMATCHER",
            "EngineeringGuild_ShiftRosterMatcher",
            180,
            4,
            1.9,
            92.4,
            "ShiftRosterMatcher_WorkshopLab_rest_gap_4h_rule_Evt078"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_standby_reserve_079",
            "standby_reserve_careerexpo",
            "SANDBOX_WEBHOOK_SHIFTROSTERMATCHER",
            "CyberDefenseLab_ShiftRosterMatcher",
            244,
            5,
            2.05,
            88.4,
            "ShiftRosterMatcher_CareerExpo_standby_reserve_Evt079"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_team_lead_ratio_080",
            "team_lead_ratio_alumnisummit",
            "PDF_RENDER_POOL_SHIFTROSTERMATCHER",
            "DebateUnion_ShiftRosterMatcher",
            308,
            1,
            1.0,
            83.4,
            "ShiftRosterMatcher_AlumniSummit_team_lead_ratio_Evt080"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_skill_badge_fit_081",
            "skill_badge_fit_founderpitch",
            "TX_PESSIMISTIC_SHIFTROSTERMATCHER",
            "DesignCollective_ShiftRosterMatcher",
            97,
            2,
            1.15,
            95.9,
            "ShiftRosterMatcher_FounderPitch_skill_badge_fit_Evt081"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_class_clash_free_082",
            "class_clash_free_volunteerdrive",
            "INDEX_COVERED_SHIFTROSTERMATCHER",
            "CloudNativeChapter_ShiftRosterMatcher",
            116,
            3,
            1.3,
            92.4,
            "ShiftRosterMatcher_VolunteerDrive_class_clash_free_Evt082"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_rest_gap_4h_rule_083",
            "rest_gap_4h_rule_cluborientation",
            "WS_FANOUT_SHARD_SHIFTROSTERMATCHER",
            "EngineeringGuild_ShiftRosterMatcher",
            145,
            4,
            1.45,
            89.0,
            "ShiftRosterMatcher_ClubOrientation_rest_gap_4h_rule_Evt083"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_standby_reserve_084",
            "standby_reserve_certificationexam",
            "BATCH_ASYNC_JOB_SHIFTROSTERMATCHER",
            "CyberDefenseLab_ShiftRosterMatcher",
            120,
            5,
            1.6,
            92.4,
            "ShiftRosterMatcher_CertificationExam_standby_reserve_Evt084"
        ));
        return entries;
    }

    private static List<ShiftRosterMatcherPolicyRule> loadStageEpsilonPolicies() {
        List<ShiftRosterMatcherPolicyRule> entries = new ArrayList<>(22);
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_team_lead_ratio_085",
            "team_lead_ratio_volunteerdrive",
            "PDF_RENDER_POOL_SHIFTROSTERMATCHER",
            "DataScienceClub_ShiftRosterMatcher",
            244,
            1,
            1.75,
            84.6,
            "ShiftRosterMatcher_VolunteerDrive_team_lead_ratio_Evt085"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_skill_badge_fit_086",
            "skill_badge_fit_cluborientation",
            "TX_PESSIMISTIC_SHIFTROSTERMATCHER",
            "AthleticsCouncil_ShiftRosterMatcher",
            33,
            2,
            1.9,
            97.0,
            "ShiftRosterMatcher_ClubOrientation_skill_badge_fit_Evt086"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_class_clash_free_087",
            "class_clash_free_certificationexam",
            "INDEX_COVERED_SHIFTROSTERMATCHER",
            "FinTechForum_ShiftRosterMatcher",
            52,
            3,
            2.05,
            93.6,
            "ShiftRosterMatcher_CertificationExam_class_clash_free_Evt087"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_rest_gap_4h_rule_088",
            "rest_gap_4h_rule_techsymposium",
            "WS_FANOUT_SHARD_SHIFTROSTERMATCHER",
            "EntrepreneurCell_ShiftRosterMatcher",
            81,
            4,
            1.0,
            90.2,
            "ShiftRosterMatcher_TechSymposium_rest_gap_4h_rule_Evt088"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_standby_reserve_089",
            "standby_reserve_culturalfest",
            "BATCH_ASYNC_JOB_SHIFTROSTERMATCHER",
            "RoboticsSociety_ShiftRosterMatcher",
            140,
            5,
            1.15,
            86.4,
            "ShiftRosterMatcher_CulturalFest_standby_reserve_Evt089"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_team_lead_ratio_090",
            "team_lead_ratio_sportsleague",
            "SANDBOX_WEBHOOK_SHIFTROSTERMATCHER",
            "DataScienceClub_ShiftRosterMatcher",
            204,
            1,
            1.3,
            89.6,
            "ShiftRosterMatcher_SportsLeague_team_lead_ratio_Evt090"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_skill_badge_fit_091",
            "skill_badge_fit_researchcolloquium",
            "PDF_RENDER_POOL_SHIFTROSTERMATCHER",
            "AthleticsCouncil_ShiftRosterMatcher",
            268,
            2,
            1.45,
            84.6,
            "ShiftRosterMatcher_ResearchColloquium_skill_badge_fit_Evt091"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_class_clash_free_092",
            "class_clash_free_opensourceday",
            "TX_PESSIMISTIC_SHIFTROSTERMATCHER",
            "FinTechForum_ShiftRosterMatcher",
            57,
            3,
            1.6,
            97.0,
            "ShiftRosterMatcher_OpenSourceDay_class_clash_free_Evt092"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_rest_gap_4h_rule_093",
            "rest_gap_4h_rule_keynoteplenary",
            "INDEX_COVERED_SHIFTROSTERMATCHER",
            "EntrepreneurCell_ShiftRosterMatcher",
            76,
            4,
            1.75,
            93.6,
            "ShiftRosterMatcher_KeynotePlenary_rest_gap_4h_rule_Evt093"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_standby_reserve_094",
            "standby_reserve_paneldebate",
            "WS_FANOUT_SHARD_SHIFTROSTERMATCHER",
            "RoboticsSociety_ShiftRosterMatcher",
            105,
            5,
            1.9,
            90.2,
            "ShiftRosterMatcher_PanelDebate_standby_reserve_Evt094"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_team_lead_ratio_095",
            "team_lead_ratio_campushackathon",
            "BATCH_ASYNC_JOB_SHIFTROSTERMATCHER",
            "DataScienceClub_ShiftRosterMatcher",
            164,
            1,
            2.05,
            86.4,
            "ShiftRosterMatcher_CampusHackathon_team_lead_ratio_Evt095"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_skill_badge_fit_096",
            "skill_badge_fit_workshoplab",
            "SANDBOX_WEBHOOK_SHIFTROSTERMATCHER",
            "AthleticsCouncil_ShiftRosterMatcher",
            228,
            2,
            1.0,
            89.6,
            "ShiftRosterMatcher_WorkshopLab_skill_badge_fit_Evt096"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_class_clash_free_097",
            "class_clash_free_careerexpo",
            "PDF_RENDER_POOL_SHIFTROSTERMATCHER",
            "FinTechForum_ShiftRosterMatcher",
            292,
            3,
            1.15,
            84.6,
            "ShiftRosterMatcher_CareerExpo_class_clash_free_Evt097"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_rest_gap_4h_rule_098",
            "rest_gap_4h_rule_alumnisummit",
            "TX_PESSIMISTIC_SHIFTROSTERMATCHER",
            "EntrepreneurCell_ShiftRosterMatcher",
            81,
            4,
            1.3,
            97.0,
            "ShiftRosterMatcher_AlumniSummit_rest_gap_4h_rule_Evt098"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_standby_reserve_099",
            "standby_reserve_founderpitch",
            "INDEX_COVERED_SHIFTROSTERMATCHER",
            "RoboticsSociety_ShiftRosterMatcher",
            100,
            5,
            1.45,
            93.6,
            "ShiftRosterMatcher_FounderPitch_standby_reserve_Evt099"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_team_lead_ratio_100",
            "team_lead_ratio_volunteerdrive",
            "WS_FANOUT_SHARD_SHIFTROSTERMATCHER",
            "DataScienceClub_ShiftRosterMatcher",
            129,
            1,
            1.6,
            90.2,
            "ShiftRosterMatcher_VolunteerDrive_team_lead_ratio_Evt100"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_skill_badge_fit_101",
            "skill_badge_fit_cluborientation",
            "BATCH_ASYNC_JOB_SHIFTROSTERMATCHER",
            "AthleticsCouncil_ShiftRosterMatcher",
            188,
            2,
            1.75,
            86.4,
            "ShiftRosterMatcher_ClubOrientation_skill_badge_fit_Evt101"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_class_clash_free_102",
            "class_clash_free_certificationexam",
            "SANDBOX_WEBHOOK_SHIFTROSTERMATCHER",
            "FinTechForum_ShiftRosterMatcher",
            252,
            3,
            1.9,
            89.6,
            "ShiftRosterMatcher_CertificationExam_class_clash_free_Evt102"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_rest_gap_4h_rule_103",
            "rest_gap_4h_rule_techsymposium",
            "PDF_RENDER_POOL_SHIFTROSTERMATCHER",
            "EntrepreneurCell_ShiftRosterMatcher",
            316,
            4,
            2.05,
            84.6,
            "ShiftRosterMatcher_TechSymposium_rest_gap_4h_rule_Evt103"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_standby_reserve_104",
            "standby_reserve_culturalfest",
            "TX_PESSIMISTIC_SHIFTROSTERMATCHER",
            "RoboticsSociety_ShiftRosterMatcher",
            105,
            5,
            1.0,
            97.0,
            "ShiftRosterMatcher_CulturalFest_standby_reserve_Evt104"
        ));
        entries.add(new ShiftRosterMatcherPolicyRule(
            "es_shift_roster_matcher_team_lead_ratio_105",
            "team_lead_ratio_sportsleague",
            "INDEX_COVERED_SHIFTROSTERMATCHER",
            "DataScienceClub_ShiftRosterMatcher",
            40,
            1,
            1.15,
            93.6,
            "ShiftRosterMatcher_SportsLeague_team_lead_ratio_Evt105"
        ));
        return entries;
    }

    public double computeShiftRosterMatcherSkillBadgeFitSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ShiftRosterMatcher.skill_badge_fit");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeShiftRosterMatcherClassClashFreeSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ShiftRosterMatcher.class_clash_free");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeShiftRosterMatcherRestGap4hRuleSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ShiftRosterMatcher.rest_gap_4h_rule");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeShiftRosterMatcherStandbyReserveSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ShiftRosterMatcher.standby_reserve");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeShiftRosterMatcherTeamLeadRatioSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ShiftRosterMatcher.team_lead_ratio");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
