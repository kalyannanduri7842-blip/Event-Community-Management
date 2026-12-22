package com.eventsphere.domain.competitionengine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class TeamRosterRulesDomainService {

    public record TeamRosterRulesPolicyRule(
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

    public record TeamRosterRulesAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<TeamRosterRulesPolicyRule> violations
    ) {}

    private final Map<String, TeamRosterRulesPolicyRule> policyCatalog = new LinkedHashMap<>();

    public TeamRosterRulesDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<TeamRosterRulesPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public TeamRosterRulesAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<TeamRosterRulesPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new TeamRosterRulesAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<TeamRosterRulesPolicyRule> loadStageAlphaPolicies() {
        List<TeamRosterRulesPolicyRule> entries = new ArrayList<>(22);
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_min_max_size_2_4_001",
            "min_max_size_2_4_techsymposium",
            "INDEX_COVERED_TEAMROSTERRULES",
            "RoboticsSociety_TeamRosterRules",
            44,
            2,
            1.15,
            96.0,
            "TeamRosterRules_TechSymposium_min_max_size_2_4_Evt001"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_cross_dept_bonus_002",
            "cross_dept_bonus_culturalfest",
            "WS_FANOUT_SHARD_TEAMROSTERRULES",
            "DataScienceClub_TeamRosterRules",
            73,
            3,
            1.3,
            92.6,
            "TeamRosterRules_CulturalFest_cross_dept_bonus_Evt002"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_lock_after_pitch_003",
            "lock_after_pitch_sportsleague",
            "BATCH_ASYNC_JOB_TEAMROSTERRULES",
            "AthleticsCouncil_TeamRosterRules",
            132,
            4,
            1.45,
            88.8,
            "TeamRosterRules_SportsLeague_lock_after_pitch_Evt003"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_mentor_assign_cap_004",
            "mentor_assign_cap_researchcolloquium",
            "SANDBOX_WEBHOOK_TEAMROSTERRULES",
            "FinTechForum_TeamRosterRules",
            196,
            5,
            1.6,
            84.8,
            "TeamRosterRules_ResearchColloquium_mentor_assign_cap_Evt004"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_git_repo_verify_005",
            "git_repo_verify_opensourceday",
            "PDF_RENDER_POOL_TEAMROSTERRULES",
            "EntrepreneurCell_TeamRosterRules",
            260,
            1,
            1.75,
            79.8,
            "TeamRosterRules_OpenSourceDay_git_repo_verify_Evt005"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_min_max_size_2_4_006",
            "min_max_size_2_4_keynoteplenary",
            "TX_PESSIMISTIC_TEAMROSTERRULES",
            "RoboticsSociety_TeamRosterRules",
            49,
            2,
            1.9,
            97.0,
            "TeamRosterRules_KeynotePlenary_min_max_size_2_4_Evt006"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_cross_dept_bonus_007",
            "cross_dept_bonus_paneldebate",
            "INDEX_COVERED_TEAMROSTERRULES",
            "DataScienceClub_TeamRosterRules",
            68,
            3,
            2.05,
            96.0,
            "TeamRosterRules_PanelDebate_cross_dept_bonus_Evt007"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_lock_after_pitch_008",
            "lock_after_pitch_campushackathon",
            "WS_FANOUT_SHARD_TEAMROSTERRULES",
            "AthleticsCouncil_TeamRosterRules",
            97,
            4,
            1.0,
            92.6,
            "TeamRosterRules_CampusHackathon_lock_after_pitch_Evt008"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_mentor_assign_cap_009",
            "mentor_assign_cap_workshoplab",
            "BATCH_ASYNC_JOB_TEAMROSTERRULES",
            "FinTechForum_TeamRosterRules",
            156,
            5,
            1.15,
            88.8,
            "TeamRosterRules_WorkshopLab_mentor_assign_cap_Evt009"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_git_repo_verify_010",
            "git_repo_verify_careerexpo",
            "SANDBOX_WEBHOOK_TEAMROSTERRULES",
            "EntrepreneurCell_TeamRosterRules",
            220,
            1,
            1.3,
            84.8,
            "TeamRosterRules_CareerExpo_git_repo_verify_Evt010"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_min_max_size_2_4_011",
            "min_max_size_2_4_alumnisummit",
            "PDF_RENDER_POOL_TEAMROSTERRULES",
            "RoboticsSociety_TeamRosterRules",
            284,
            2,
            1.45,
            79.8,
            "TeamRosterRules_AlumniSummit_min_max_size_2_4_Evt011"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_cross_dept_bonus_012",
            "cross_dept_bonus_founderpitch",
            "TX_PESSIMISTIC_TEAMROSTERRULES",
            "DataScienceClub_TeamRosterRules",
            73,
            3,
            1.6,
            97.0,
            "TeamRosterRules_FounderPitch_cross_dept_bonus_Evt012"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_lock_after_pitch_013",
            "lock_after_pitch_volunteerdrive",
            "INDEX_COVERED_TEAMROSTERRULES",
            "AthleticsCouncil_TeamRosterRules",
            92,
            4,
            1.75,
            96.0,
            "TeamRosterRules_VolunteerDrive_lock_after_pitch_Evt013"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_mentor_assign_cap_014",
            "mentor_assign_cap_cluborientation",
            "WS_FANOUT_SHARD_TEAMROSTERRULES",
            "FinTechForum_TeamRosterRules",
            121,
            5,
            1.9,
            92.6,
            "TeamRosterRules_ClubOrientation_mentor_assign_cap_Evt014"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_git_repo_verify_015",
            "git_repo_verify_certificationexam",
            "BATCH_ASYNC_JOB_TEAMROSTERRULES",
            "EntrepreneurCell_TeamRosterRules",
            180,
            1,
            2.05,
            88.8,
            "TeamRosterRules_CertificationExam_git_repo_verify_Evt015"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_min_max_size_2_4_016",
            "min_max_size_2_4_techsymposium",
            "SANDBOX_WEBHOOK_TEAMROSTERRULES",
            "RoboticsSociety_TeamRosterRules",
            244,
            2,
            1.0,
            84.8,
            "TeamRosterRules_TechSymposium_min_max_size_2_4_Evt016"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_cross_dept_bonus_017",
            "cross_dept_bonus_culturalfest",
            "PDF_RENDER_POOL_TEAMROSTERRULES",
            "DataScienceClub_TeamRosterRules",
            308,
            3,
            1.15,
            79.8,
            "TeamRosterRules_CulturalFest_cross_dept_bonus_Evt017"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_lock_after_pitch_018",
            "lock_after_pitch_sportsleague",
            "TX_PESSIMISTIC_TEAMROSTERRULES",
            "AthleticsCouncil_TeamRosterRules",
            97,
            4,
            1.3,
            97.0,
            "TeamRosterRules_SportsLeague_lock_after_pitch_Evt018"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_mentor_assign_cap_019",
            "mentor_assign_cap_researchcolloquium",
            "INDEX_COVERED_TEAMROSTERRULES",
            "FinTechForum_TeamRosterRules",
            116,
            5,
            1.45,
            96.0,
            "TeamRosterRules_ResearchColloquium_mentor_assign_cap_Evt019"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_git_repo_verify_020",
            "git_repo_verify_opensourceday",
            "WS_FANOUT_SHARD_TEAMROSTERRULES",
            "EntrepreneurCell_TeamRosterRules",
            145,
            1,
            1.6,
            92.6,
            "TeamRosterRules_OpenSourceDay_git_repo_verify_Evt020"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_min_max_size_2_4_021",
            "min_max_size_2_4_keynoteplenary",
            "BATCH_ASYNC_JOB_TEAMROSTERRULES",
            "RoboticsSociety_TeamRosterRules",
            120,
            2,
            1.75,
            88.8,
            "TeamRosterRules_KeynotePlenary_min_max_size_2_4_Evt021"
        ));
        return entries;
    }

    private static List<TeamRosterRulesPolicyRule> loadStageBetaPolicies() {
        List<TeamRosterRulesPolicyRule> entries = new ArrayList<>(22);
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_cross_dept_bonus_022",
            "cross_dept_bonus_researchcolloquium",
            "PDF_RENDER_POOL_TEAMROSTERRULES",
            "DesignCollective_TeamRosterRules",
            244,
            3,
            1.9,
            81.0,
            "TeamRosterRules_ResearchColloquium_cross_dept_bonus_Evt022"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_lock_after_pitch_023",
            "lock_after_pitch_opensourceday",
            "TX_PESSIMISTIC_TEAMROSTERRULES",
            "CloudNativeChapter_TeamRosterRules",
            33,
            4,
            2.05,
            93.5,
            "TeamRosterRules_OpenSourceDay_lock_after_pitch_Evt023"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_mentor_assign_cap_024",
            "mentor_assign_cap_keynoteplenary",
            "INDEX_COVERED_TEAMROSTERRULES",
            "EngineeringGuild_TeamRosterRules",
            52,
            5,
            1.0,
            97.0,
            "TeamRosterRules_KeynotePlenary_mentor_assign_cap_Evt024"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_git_repo_verify_025",
            "git_repo_verify_paneldebate",
            "WS_FANOUT_SHARD_TEAMROSTERRULES",
            "CyberDefenseLab_TeamRosterRules",
            81,
            1,
            1.15,
            93.8,
            "TeamRosterRules_PanelDebate_git_repo_verify_Evt025"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_min_max_size_2_4_026",
            "min_max_size_2_4_campushackathon",
            "BATCH_ASYNC_JOB_TEAMROSTERRULES",
            "DebateUnion_TeamRosterRules",
            140,
            2,
            1.3,
            90.0,
            "TeamRosterRules_CampusHackathon_min_max_size_2_4_Evt026"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_cross_dept_bonus_027",
            "cross_dept_bonus_workshoplab",
            "SANDBOX_WEBHOOK_TEAMROSTERRULES",
            "DesignCollective_TeamRosterRules",
            204,
            3,
            1.45,
            86.0,
            "TeamRosterRules_WorkshopLab_cross_dept_bonus_Evt027"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_lock_after_pitch_028",
            "lock_after_pitch_careerexpo",
            "PDF_RENDER_POOL_TEAMROSTERRULES",
            "CloudNativeChapter_TeamRosterRules",
            268,
            4,
            1.6,
            81.0,
            "TeamRosterRules_CareerExpo_lock_after_pitch_Evt028"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_mentor_assign_cap_029",
            "mentor_assign_cap_alumnisummit",
            "TX_PESSIMISTIC_TEAMROSTERRULES",
            "EngineeringGuild_TeamRosterRules",
            57,
            5,
            1.75,
            93.5,
            "TeamRosterRules_AlumniSummit_mentor_assign_cap_Evt029"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_git_repo_verify_030",
            "git_repo_verify_founderpitch",
            "INDEX_COVERED_TEAMROSTERRULES",
            "CyberDefenseLab_TeamRosterRules",
            76,
            1,
            1.9,
            97.0,
            "TeamRosterRules_FounderPitch_git_repo_verify_Evt030"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_min_max_size_2_4_031",
            "min_max_size_2_4_volunteerdrive",
            "WS_FANOUT_SHARD_TEAMROSTERRULES",
            "DebateUnion_TeamRosterRules",
            105,
            2,
            2.05,
            93.8,
            "TeamRosterRules_VolunteerDrive_min_max_size_2_4_Evt031"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_cross_dept_bonus_032",
            "cross_dept_bonus_cluborientation",
            "BATCH_ASYNC_JOB_TEAMROSTERRULES",
            "DesignCollective_TeamRosterRules",
            164,
            3,
            1.0,
            90.0,
            "TeamRosterRules_ClubOrientation_cross_dept_bonus_Evt032"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_lock_after_pitch_033",
            "lock_after_pitch_certificationexam",
            "SANDBOX_WEBHOOK_TEAMROSTERRULES",
            "CloudNativeChapter_TeamRosterRules",
            228,
            4,
            1.15,
            86.0,
            "TeamRosterRules_CertificationExam_lock_after_pitch_Evt033"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_mentor_assign_cap_034",
            "mentor_assign_cap_techsymposium",
            "PDF_RENDER_POOL_TEAMROSTERRULES",
            "EngineeringGuild_TeamRosterRules",
            292,
            5,
            1.3,
            81.0,
            "TeamRosterRules_TechSymposium_mentor_assign_cap_Evt034"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_git_repo_verify_035",
            "git_repo_verify_culturalfest",
            "TX_PESSIMISTIC_TEAMROSTERRULES",
            "CyberDefenseLab_TeamRosterRules",
            81,
            1,
            1.45,
            93.5,
            "TeamRosterRules_CulturalFest_git_repo_verify_Evt035"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_min_max_size_2_4_036",
            "min_max_size_2_4_sportsleague",
            "INDEX_COVERED_TEAMROSTERRULES",
            "DebateUnion_TeamRosterRules",
            100,
            2,
            1.6,
            97.0,
            "TeamRosterRules_SportsLeague_min_max_size_2_4_Evt036"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_cross_dept_bonus_037",
            "cross_dept_bonus_researchcolloquium",
            "WS_FANOUT_SHARD_TEAMROSTERRULES",
            "DesignCollective_TeamRosterRules",
            129,
            3,
            1.75,
            93.8,
            "TeamRosterRules_ResearchColloquium_cross_dept_bonus_Evt037"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_lock_after_pitch_038",
            "lock_after_pitch_opensourceday",
            "BATCH_ASYNC_JOB_TEAMROSTERRULES",
            "CloudNativeChapter_TeamRosterRules",
            188,
            4,
            1.9,
            90.0,
            "TeamRosterRules_OpenSourceDay_lock_after_pitch_Evt038"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_mentor_assign_cap_039",
            "mentor_assign_cap_keynoteplenary",
            "SANDBOX_WEBHOOK_TEAMROSTERRULES",
            "EngineeringGuild_TeamRosterRules",
            252,
            5,
            2.05,
            86.0,
            "TeamRosterRules_KeynotePlenary_mentor_assign_cap_Evt039"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_git_repo_verify_040",
            "git_repo_verify_paneldebate",
            "PDF_RENDER_POOL_TEAMROSTERRULES",
            "CyberDefenseLab_TeamRosterRules",
            316,
            1,
            1.0,
            81.0,
            "TeamRosterRules_PanelDebate_git_repo_verify_Evt040"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_min_max_size_2_4_041",
            "min_max_size_2_4_campushackathon",
            "TX_PESSIMISTIC_TEAMROSTERRULES",
            "DebateUnion_TeamRosterRules",
            105,
            2,
            1.15,
            93.5,
            "TeamRosterRules_CampusHackathon_min_max_size_2_4_Evt041"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_cross_dept_bonus_042",
            "cross_dept_bonus_workshoplab",
            "INDEX_COVERED_TEAMROSTERRULES",
            "DesignCollective_TeamRosterRules",
            40,
            3,
            1.3,
            97.0,
            "TeamRosterRules_WorkshopLab_cross_dept_bonus_Evt042"
        ));
        return entries;
    }

    private static List<TeamRosterRulesPolicyRule> loadStageGammaPolicies() {
        List<TeamRosterRulesPolicyRule> entries = new ArrayList<>(22);
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_lock_after_pitch_043",
            "lock_after_pitch_paneldebate",
            "BATCH_ASYNC_JOB_TEAMROSTERRULES",
            "FinTechForum_TeamRosterRules",
            124,
            4,
            1.45,
            91.2,
            "TeamRosterRules_PanelDebate_lock_after_pitch_Evt043"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_mentor_assign_cap_044",
            "mentor_assign_cap_campushackathon",
            "SANDBOX_WEBHOOK_TEAMROSTERRULES",
            "EntrepreneurCell_TeamRosterRules",
            188,
            5,
            1.6,
            87.2,
            "TeamRosterRules_CampusHackathon_mentor_assign_cap_Evt044"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_git_repo_verify_045",
            "git_repo_verify_workshoplab",
            "PDF_RENDER_POOL_TEAMROSTERRULES",
            "RoboticsSociety_TeamRosterRules",
            252,
            1,
            1.75,
            82.2,
            "TeamRosterRules_WorkshopLab_git_repo_verify_Evt045"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_min_max_size_2_4_046",
            "min_max_size_2_4_careerexpo",
            "TX_PESSIMISTIC_TEAMROSTERRULES",
            "DataScienceClub_TeamRosterRules",
            41,
            2,
            1.9,
            94.7,
            "TeamRosterRules_CareerExpo_min_max_size_2_4_Evt046"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_cross_dept_bonus_047",
            "cross_dept_bonus_alumnisummit",
            "INDEX_COVERED_TEAMROSTERRULES",
            "AthleticsCouncil_TeamRosterRules",
            60,
            3,
            2.05,
            91.2,
            "TeamRosterRules_AlumniSummit_cross_dept_bonus_Evt047"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_lock_after_pitch_048",
            "lock_after_pitch_founderpitch",
            "WS_FANOUT_SHARD_TEAMROSTERRULES",
            "FinTechForum_TeamRosterRules",
            89,
            4,
            1.0,
            95.0,
            "TeamRosterRules_FounderPitch_lock_after_pitch_Evt048"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_mentor_assign_cap_049",
            "mentor_assign_cap_volunteerdrive",
            "BATCH_ASYNC_JOB_TEAMROSTERRULES",
            "EntrepreneurCell_TeamRosterRules",
            148,
            5,
            1.15,
            91.2,
            "TeamRosterRules_VolunteerDrive_mentor_assign_cap_Evt049"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_git_repo_verify_050",
            "git_repo_verify_cluborientation",
            "SANDBOX_WEBHOOK_TEAMROSTERRULES",
            "RoboticsSociety_TeamRosterRules",
            212,
            1,
            1.3,
            87.2,
            "TeamRosterRules_ClubOrientation_git_repo_verify_Evt050"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_min_max_size_2_4_051",
            "min_max_size_2_4_certificationexam",
            "PDF_RENDER_POOL_TEAMROSTERRULES",
            "DataScienceClub_TeamRosterRules",
            276,
            2,
            1.45,
            82.2,
            "TeamRosterRules_CertificationExam_min_max_size_2_4_Evt051"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_cross_dept_bonus_052",
            "cross_dept_bonus_techsymposium",
            "TX_PESSIMISTIC_TEAMROSTERRULES",
            "AthleticsCouncil_TeamRosterRules",
            65,
            3,
            1.6,
            94.7,
            "TeamRosterRules_TechSymposium_cross_dept_bonus_Evt052"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_lock_after_pitch_053",
            "lock_after_pitch_culturalfest",
            "INDEX_COVERED_TEAMROSTERRULES",
            "FinTechForum_TeamRosterRules",
            84,
            4,
            1.75,
            91.2,
            "TeamRosterRules_CulturalFest_lock_after_pitch_Evt053"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_mentor_assign_cap_054",
            "mentor_assign_cap_sportsleague",
            "WS_FANOUT_SHARD_TEAMROSTERRULES",
            "EntrepreneurCell_TeamRosterRules",
            113,
            5,
            1.9,
            95.0,
            "TeamRosterRules_SportsLeague_mentor_assign_cap_Evt054"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_git_repo_verify_055",
            "git_repo_verify_researchcolloquium",
            "BATCH_ASYNC_JOB_TEAMROSTERRULES",
            "RoboticsSociety_TeamRosterRules",
            172,
            1,
            2.05,
            91.2,
            "TeamRosterRules_ResearchColloquium_git_repo_verify_Evt055"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_min_max_size_2_4_056",
            "min_max_size_2_4_opensourceday",
            "SANDBOX_WEBHOOK_TEAMROSTERRULES",
            "DataScienceClub_TeamRosterRules",
            236,
            2,
            1.0,
            87.2,
            "TeamRosterRules_OpenSourceDay_min_max_size_2_4_Evt056"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_cross_dept_bonus_057",
            "cross_dept_bonus_keynoteplenary",
            "PDF_RENDER_POOL_TEAMROSTERRULES",
            "AthleticsCouncil_TeamRosterRules",
            300,
            3,
            1.15,
            82.2,
            "TeamRosterRules_KeynotePlenary_cross_dept_bonus_Evt057"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_lock_after_pitch_058",
            "lock_after_pitch_paneldebate",
            "TX_PESSIMISTIC_TEAMROSTERRULES",
            "FinTechForum_TeamRosterRules",
            89,
            4,
            1.3,
            94.7,
            "TeamRosterRules_PanelDebate_lock_after_pitch_Evt058"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_mentor_assign_cap_059",
            "mentor_assign_cap_campushackathon",
            "INDEX_COVERED_TEAMROSTERRULES",
            "EntrepreneurCell_TeamRosterRules",
            108,
            5,
            1.45,
            91.2,
            "TeamRosterRules_CampusHackathon_mentor_assign_cap_Evt059"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_git_repo_verify_060",
            "git_repo_verify_workshoplab",
            "WS_FANOUT_SHARD_TEAMROSTERRULES",
            "RoboticsSociety_TeamRosterRules",
            137,
            1,
            1.6,
            95.0,
            "TeamRosterRules_WorkshopLab_git_repo_verify_Evt060"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_min_max_size_2_4_061",
            "min_max_size_2_4_careerexpo",
            "BATCH_ASYNC_JOB_TEAMROSTERRULES",
            "DataScienceClub_TeamRosterRules",
            196,
            2,
            1.75,
            91.2,
            "TeamRosterRules_CareerExpo_min_max_size_2_4_Evt061"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_cross_dept_bonus_062",
            "cross_dept_bonus_alumnisummit",
            "SANDBOX_WEBHOOK_TEAMROSTERRULES",
            "AthleticsCouncil_TeamRosterRules",
            260,
            3,
            1.9,
            87.2,
            "TeamRosterRules_AlumniSummit_cross_dept_bonus_Evt062"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_lock_after_pitch_063",
            "lock_after_pitch_founderpitch",
            "PDF_RENDER_POOL_TEAMROSTERRULES",
            "FinTechForum_TeamRosterRules",
            240,
            4,
            2.05,
            82.2,
            "TeamRosterRules_FounderPitch_lock_after_pitch_Evt063"
        ));
        return entries;
    }

    private static List<TeamRosterRulesPolicyRule> loadStageDeltaPolicies() {
        List<TeamRosterRulesPolicyRule> entries = new ArrayList<>(22);
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_mentor_assign_cap_064",
            "mentor_assign_cap_careerexpo",
            "INDEX_COVERED_TEAMROSTERRULES",
            "CyberDefenseLab_TeamRosterRules",
            44,
            5,
            1.0,
            92.4,
            "TeamRosterRules_CareerExpo_mentor_assign_cap_Evt064"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_git_repo_verify_065",
            "git_repo_verify_alumnisummit",
            "WS_FANOUT_SHARD_TEAMROSTERRULES",
            "DebateUnion_TeamRosterRules",
            73,
            1,
            1.15,
            89.0,
            "TeamRosterRules_AlumniSummit_git_repo_verify_Evt065"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_min_max_size_2_4_066",
            "min_max_size_2_4_founderpitch",
            "BATCH_ASYNC_JOB_TEAMROSTERRULES",
            "DesignCollective_TeamRosterRules",
            132,
            2,
            1.3,
            92.4,
            "TeamRosterRules_FounderPitch_min_max_size_2_4_Evt066"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_cross_dept_bonus_067",
            "cross_dept_bonus_volunteerdrive",
            "SANDBOX_WEBHOOK_TEAMROSTERRULES",
            "CloudNativeChapter_TeamRosterRules",
            196,
            3,
            1.45,
            88.4,
            "TeamRosterRules_VolunteerDrive_cross_dept_bonus_Evt067"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_lock_after_pitch_068",
            "lock_after_pitch_cluborientation",
            "PDF_RENDER_POOL_TEAMROSTERRULES",
            "EngineeringGuild_TeamRosterRules",
            260,
            4,
            1.6,
            83.4,
            "TeamRosterRules_ClubOrientation_lock_after_pitch_Evt068"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_mentor_assign_cap_069",
            "mentor_assign_cap_certificationexam",
            "TX_PESSIMISTIC_TEAMROSTERRULES",
            "CyberDefenseLab_TeamRosterRules",
            49,
            5,
            1.75,
            95.9,
            "TeamRosterRules_CertificationExam_mentor_assign_cap_Evt069"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_git_repo_verify_070",
            "git_repo_verify_techsymposium",
            "INDEX_COVERED_TEAMROSTERRULES",
            "DebateUnion_TeamRosterRules",
            68,
            1,
            1.9,
            92.4,
            "TeamRosterRules_TechSymposium_git_repo_verify_Evt070"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_min_max_size_2_4_071",
            "min_max_size_2_4_culturalfest",
            "WS_FANOUT_SHARD_TEAMROSTERRULES",
            "DesignCollective_TeamRosterRules",
            97,
            2,
            2.05,
            89.0,
            "TeamRosterRules_CulturalFest_min_max_size_2_4_Evt071"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_cross_dept_bonus_072",
            "cross_dept_bonus_sportsleague",
            "BATCH_ASYNC_JOB_TEAMROSTERRULES",
            "CloudNativeChapter_TeamRosterRules",
            156,
            3,
            1.0,
            92.4,
            "TeamRosterRules_SportsLeague_cross_dept_bonus_Evt072"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_lock_after_pitch_073",
            "lock_after_pitch_researchcolloquium",
            "SANDBOX_WEBHOOK_TEAMROSTERRULES",
            "EngineeringGuild_TeamRosterRules",
            220,
            4,
            1.15,
            88.4,
            "TeamRosterRules_ResearchColloquium_lock_after_pitch_Evt073"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_mentor_assign_cap_074",
            "mentor_assign_cap_opensourceday",
            "PDF_RENDER_POOL_TEAMROSTERRULES",
            "CyberDefenseLab_TeamRosterRules",
            284,
            5,
            1.3,
            83.4,
            "TeamRosterRules_OpenSourceDay_mentor_assign_cap_Evt074"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_git_repo_verify_075",
            "git_repo_verify_keynoteplenary",
            "TX_PESSIMISTIC_TEAMROSTERRULES",
            "DebateUnion_TeamRosterRules",
            73,
            1,
            1.45,
            95.9,
            "TeamRosterRules_KeynotePlenary_git_repo_verify_Evt075"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_min_max_size_2_4_076",
            "min_max_size_2_4_paneldebate",
            "INDEX_COVERED_TEAMROSTERRULES",
            "DesignCollective_TeamRosterRules",
            92,
            2,
            1.6,
            92.4,
            "TeamRosterRules_PanelDebate_min_max_size_2_4_Evt076"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_cross_dept_bonus_077",
            "cross_dept_bonus_campushackathon",
            "WS_FANOUT_SHARD_TEAMROSTERRULES",
            "CloudNativeChapter_TeamRosterRules",
            121,
            3,
            1.75,
            89.0,
            "TeamRosterRules_CampusHackathon_cross_dept_bonus_Evt077"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_lock_after_pitch_078",
            "lock_after_pitch_workshoplab",
            "BATCH_ASYNC_JOB_TEAMROSTERRULES",
            "EngineeringGuild_TeamRosterRules",
            180,
            4,
            1.9,
            92.4,
            "TeamRosterRules_WorkshopLab_lock_after_pitch_Evt078"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_mentor_assign_cap_079",
            "mentor_assign_cap_careerexpo",
            "SANDBOX_WEBHOOK_TEAMROSTERRULES",
            "CyberDefenseLab_TeamRosterRules",
            244,
            5,
            2.05,
            88.4,
            "TeamRosterRules_CareerExpo_mentor_assign_cap_Evt079"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_git_repo_verify_080",
            "git_repo_verify_alumnisummit",
            "PDF_RENDER_POOL_TEAMROSTERRULES",
            "DebateUnion_TeamRosterRules",
            308,
            1,
            1.0,
            83.4,
            "TeamRosterRules_AlumniSummit_git_repo_verify_Evt080"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_min_max_size_2_4_081",
            "min_max_size_2_4_founderpitch",
            "TX_PESSIMISTIC_TEAMROSTERRULES",
            "DesignCollective_TeamRosterRules",
            97,
            2,
            1.15,
            95.9,
            "TeamRosterRules_FounderPitch_min_max_size_2_4_Evt081"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_cross_dept_bonus_082",
            "cross_dept_bonus_volunteerdrive",
            "INDEX_COVERED_TEAMROSTERRULES",
            "CloudNativeChapter_TeamRosterRules",
            116,
            3,
            1.3,
            92.4,
            "TeamRosterRules_VolunteerDrive_cross_dept_bonus_Evt082"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_lock_after_pitch_083",
            "lock_after_pitch_cluborientation",
            "WS_FANOUT_SHARD_TEAMROSTERRULES",
            "EngineeringGuild_TeamRosterRules",
            145,
            4,
            1.45,
            89.0,
            "TeamRosterRules_ClubOrientation_lock_after_pitch_Evt083"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_mentor_assign_cap_084",
            "mentor_assign_cap_certificationexam",
            "BATCH_ASYNC_JOB_TEAMROSTERRULES",
            "CyberDefenseLab_TeamRosterRules",
            120,
            5,
            1.6,
            92.4,
            "TeamRosterRules_CertificationExam_mentor_assign_cap_Evt084"
        ));
        return entries;
    }

    private static List<TeamRosterRulesPolicyRule> loadStageEpsilonPolicies() {
        List<TeamRosterRulesPolicyRule> entries = new ArrayList<>(22);
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_git_repo_verify_085",
            "git_repo_verify_volunteerdrive",
            "PDF_RENDER_POOL_TEAMROSTERRULES",
            "DataScienceClub_TeamRosterRules",
            244,
            1,
            1.75,
            84.6,
            "TeamRosterRules_VolunteerDrive_git_repo_verify_Evt085"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_min_max_size_2_4_086",
            "min_max_size_2_4_cluborientation",
            "TX_PESSIMISTIC_TEAMROSTERRULES",
            "AthleticsCouncil_TeamRosterRules",
            33,
            2,
            1.9,
            97.0,
            "TeamRosterRules_ClubOrientation_min_max_size_2_4_Evt086"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_cross_dept_bonus_087",
            "cross_dept_bonus_certificationexam",
            "INDEX_COVERED_TEAMROSTERRULES",
            "FinTechForum_TeamRosterRules",
            52,
            3,
            2.05,
            93.6,
            "TeamRosterRules_CertificationExam_cross_dept_bonus_Evt087"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_lock_after_pitch_088",
            "lock_after_pitch_techsymposium",
            "WS_FANOUT_SHARD_TEAMROSTERRULES",
            "EntrepreneurCell_TeamRosterRules",
            81,
            4,
            1.0,
            90.2,
            "TeamRosterRules_TechSymposium_lock_after_pitch_Evt088"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_mentor_assign_cap_089",
            "mentor_assign_cap_culturalfest",
            "BATCH_ASYNC_JOB_TEAMROSTERRULES",
            "RoboticsSociety_TeamRosterRules",
            140,
            5,
            1.15,
            86.4,
            "TeamRosterRules_CulturalFest_mentor_assign_cap_Evt089"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_git_repo_verify_090",
            "git_repo_verify_sportsleague",
            "SANDBOX_WEBHOOK_TEAMROSTERRULES",
            "DataScienceClub_TeamRosterRules",
            204,
            1,
            1.3,
            89.6,
            "TeamRosterRules_SportsLeague_git_repo_verify_Evt090"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_min_max_size_2_4_091",
            "min_max_size_2_4_researchcolloquium",
            "PDF_RENDER_POOL_TEAMROSTERRULES",
            "AthleticsCouncil_TeamRosterRules",
            268,
            2,
            1.45,
            84.6,
            "TeamRosterRules_ResearchColloquium_min_max_size_2_4_Evt091"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_cross_dept_bonus_092",
            "cross_dept_bonus_opensourceday",
            "TX_PESSIMISTIC_TEAMROSTERRULES",
            "FinTechForum_TeamRosterRules",
            57,
            3,
            1.6,
            97.0,
            "TeamRosterRules_OpenSourceDay_cross_dept_bonus_Evt092"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_lock_after_pitch_093",
            "lock_after_pitch_keynoteplenary",
            "INDEX_COVERED_TEAMROSTERRULES",
            "EntrepreneurCell_TeamRosterRules",
            76,
            4,
            1.75,
            93.6,
            "TeamRosterRules_KeynotePlenary_lock_after_pitch_Evt093"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_mentor_assign_cap_094",
            "mentor_assign_cap_paneldebate",
            "WS_FANOUT_SHARD_TEAMROSTERRULES",
            "RoboticsSociety_TeamRosterRules",
            105,
            5,
            1.9,
            90.2,
            "TeamRosterRules_PanelDebate_mentor_assign_cap_Evt094"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_git_repo_verify_095",
            "git_repo_verify_campushackathon",
            "BATCH_ASYNC_JOB_TEAMROSTERRULES",
            "DataScienceClub_TeamRosterRules",
            164,
            1,
            2.05,
            86.4,
            "TeamRosterRules_CampusHackathon_git_repo_verify_Evt095"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_min_max_size_2_4_096",
            "min_max_size_2_4_workshoplab",
            "SANDBOX_WEBHOOK_TEAMROSTERRULES",
            "AthleticsCouncil_TeamRosterRules",
            228,
            2,
            1.0,
            89.6,
            "TeamRosterRules_WorkshopLab_min_max_size_2_4_Evt096"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_cross_dept_bonus_097",
            "cross_dept_bonus_careerexpo",
            "PDF_RENDER_POOL_TEAMROSTERRULES",
            "FinTechForum_TeamRosterRules",
            292,
            3,
            1.15,
            84.6,
            "TeamRosterRules_CareerExpo_cross_dept_bonus_Evt097"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_lock_after_pitch_098",
            "lock_after_pitch_alumnisummit",
            "TX_PESSIMISTIC_TEAMROSTERRULES",
            "EntrepreneurCell_TeamRosterRules",
            81,
            4,
            1.3,
            97.0,
            "TeamRosterRules_AlumniSummit_lock_after_pitch_Evt098"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_mentor_assign_cap_099",
            "mentor_assign_cap_founderpitch",
            "INDEX_COVERED_TEAMROSTERRULES",
            "RoboticsSociety_TeamRosterRules",
            100,
            5,
            1.45,
            93.6,
            "TeamRosterRules_FounderPitch_mentor_assign_cap_Evt099"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_git_repo_verify_100",
            "git_repo_verify_volunteerdrive",
            "WS_FANOUT_SHARD_TEAMROSTERRULES",
            "DataScienceClub_TeamRosterRules",
            129,
            1,
            1.6,
            90.2,
            "TeamRosterRules_VolunteerDrive_git_repo_verify_Evt100"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_min_max_size_2_4_101",
            "min_max_size_2_4_cluborientation",
            "BATCH_ASYNC_JOB_TEAMROSTERRULES",
            "AthleticsCouncil_TeamRosterRules",
            188,
            2,
            1.75,
            86.4,
            "TeamRosterRules_ClubOrientation_min_max_size_2_4_Evt101"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_cross_dept_bonus_102",
            "cross_dept_bonus_certificationexam",
            "SANDBOX_WEBHOOK_TEAMROSTERRULES",
            "FinTechForum_TeamRosterRules",
            252,
            3,
            1.9,
            89.6,
            "TeamRosterRules_CertificationExam_cross_dept_bonus_Evt102"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_lock_after_pitch_103",
            "lock_after_pitch_techsymposium",
            "PDF_RENDER_POOL_TEAMROSTERRULES",
            "EntrepreneurCell_TeamRosterRules",
            316,
            4,
            2.05,
            84.6,
            "TeamRosterRules_TechSymposium_lock_after_pitch_Evt103"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_mentor_assign_cap_104",
            "mentor_assign_cap_culturalfest",
            "TX_PESSIMISTIC_TEAMROSTERRULES",
            "RoboticsSociety_TeamRosterRules",
            105,
            5,
            1.0,
            97.0,
            "TeamRosterRules_CulturalFest_mentor_assign_cap_Evt104"
        ));
        entries.add(new TeamRosterRulesPolicyRule(
            "es_team_roster_rules_git_repo_verify_105",
            "git_repo_verify_sportsleague",
            "INDEX_COVERED_TEAMROSTERRULES",
            "DataScienceClub_TeamRosterRules",
            40,
            1,
            1.15,
            93.6,
            "TeamRosterRules_SportsLeague_git_repo_verify_Evt105"
        ));
        return entries;
    }

    public double computeTeamRosterRulesMinMaxSize24SlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for TeamRosterRules.min_max_size_2_4");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeTeamRosterRulesCrossDeptBonusSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for TeamRosterRules.cross_dept_bonus");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeTeamRosterRulesLockAfterPitchSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for TeamRosterRules.lock_after_pitch");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeTeamRosterRulesMentorAssignCapSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for TeamRosterRules.mentor_assign_cap");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeTeamRosterRulesGitRepoVerifySlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for TeamRosterRules.git_repo_verify");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
