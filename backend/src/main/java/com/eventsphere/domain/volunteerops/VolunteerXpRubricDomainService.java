package com.eventsphere.domain.volunteerops;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class VolunteerXpRubricDomainService {

    public record VolunteerXpRubricPolicyRule(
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

    public record VolunteerXpRubricAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<VolunteerXpRubricPolicyRule> violations
    ) {}

    private final Map<String, VolunteerXpRubricPolicyRule> policyCatalog = new LinkedHashMap<>();

    public VolunteerXpRubricDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<VolunteerXpRubricPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public VolunteerXpRubricAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<VolunteerXpRubricPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new VolunteerXpRubricAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<VolunteerXpRubricPolicyRule> loadStageAlphaPolicies() {
        List<VolunteerXpRubricPolicyRule> entries = new ArrayList<>(22);
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_reliability_streak_001",
            "reliability_streak_techsymposium",
            "INDEX_COVERED_VOLUNTEERXPRUBRIC",
            "RoboticsSociety_VolunteerXpRubric",
            44,
            2,
            1.15,
            96.0,
            "VolunteerXpRubric_TechSymposium_reliability_streak_Evt001"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_task_completion_002",
            "task_completion_culturalfest",
            "WS_FANOUT_SHARD_VOLUNTEERXPRUBRIC",
            "DataScienceClub_VolunteerXpRubric",
            73,
            3,
            1.3,
            92.6,
            "VolunteerXpRubric_CulturalFest_task_completion_Evt002"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_peer_kudos_pts_003",
            "peer_kudos_pts_sportsleague",
            "BATCH_ASYNC_JOB_VOLUNTEERXPRUBRIC",
            "AthleticsCouncil_VolunteerXpRubric",
            132,
            4,
            1.45,
            88.8,
            "VolunteerXpRubric_SportsLeague_peer_kudos_pts_Evt003"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_incident_calm_tag_004",
            "incident_calm_tag_researchcolloquium",
            "SANDBOX_WEBHOOK_VOLUNTEERXPRUBRIC",
            "FinTechForum_VolunteerXpRubric",
            196,
            5,
            1.6,
            84.8,
            "VolunteerXpRubric_ResearchColloquium_incident_calm_tag_Evt004"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_gold_tier_thresh_005",
            "gold_tier_thresh_opensourceday",
            "PDF_RENDER_POOL_VOLUNTEERXPRUBRIC",
            "EntrepreneurCell_VolunteerXpRubric",
            260,
            1,
            1.75,
            79.8,
            "VolunteerXpRubric_OpenSourceDay_gold_tier_thresh_Evt005"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_reliability_streak_006",
            "reliability_streak_keynoteplenary",
            "TX_PESSIMISTIC_VOLUNTEERXPRUBRIC",
            "RoboticsSociety_VolunteerXpRubric",
            49,
            2,
            1.9,
            97.0,
            "VolunteerXpRubric_KeynotePlenary_reliability_streak_Evt006"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_task_completion_007",
            "task_completion_paneldebate",
            "INDEX_COVERED_VOLUNTEERXPRUBRIC",
            "DataScienceClub_VolunteerXpRubric",
            68,
            3,
            2.05,
            96.0,
            "VolunteerXpRubric_PanelDebate_task_completion_Evt007"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_peer_kudos_pts_008",
            "peer_kudos_pts_campushackathon",
            "WS_FANOUT_SHARD_VOLUNTEERXPRUBRIC",
            "AthleticsCouncil_VolunteerXpRubric",
            97,
            4,
            1.0,
            92.6,
            "VolunteerXpRubric_CampusHackathon_peer_kudos_pts_Evt008"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_incident_calm_tag_009",
            "incident_calm_tag_workshoplab",
            "BATCH_ASYNC_JOB_VOLUNTEERXPRUBRIC",
            "FinTechForum_VolunteerXpRubric",
            156,
            5,
            1.15,
            88.8,
            "VolunteerXpRubric_WorkshopLab_incident_calm_tag_Evt009"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_gold_tier_thresh_010",
            "gold_tier_thresh_careerexpo",
            "SANDBOX_WEBHOOK_VOLUNTEERXPRUBRIC",
            "EntrepreneurCell_VolunteerXpRubric",
            220,
            1,
            1.3,
            84.8,
            "VolunteerXpRubric_CareerExpo_gold_tier_thresh_Evt010"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_reliability_streak_011",
            "reliability_streak_alumnisummit",
            "PDF_RENDER_POOL_VOLUNTEERXPRUBRIC",
            "RoboticsSociety_VolunteerXpRubric",
            284,
            2,
            1.45,
            79.8,
            "VolunteerXpRubric_AlumniSummit_reliability_streak_Evt011"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_task_completion_012",
            "task_completion_founderpitch",
            "TX_PESSIMISTIC_VOLUNTEERXPRUBRIC",
            "DataScienceClub_VolunteerXpRubric",
            73,
            3,
            1.6,
            97.0,
            "VolunteerXpRubric_FounderPitch_task_completion_Evt012"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_peer_kudos_pts_013",
            "peer_kudos_pts_volunteerdrive",
            "INDEX_COVERED_VOLUNTEERXPRUBRIC",
            "AthleticsCouncil_VolunteerXpRubric",
            92,
            4,
            1.75,
            96.0,
            "VolunteerXpRubric_VolunteerDrive_peer_kudos_pts_Evt013"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_incident_calm_tag_014",
            "incident_calm_tag_cluborientation",
            "WS_FANOUT_SHARD_VOLUNTEERXPRUBRIC",
            "FinTechForum_VolunteerXpRubric",
            121,
            5,
            1.9,
            92.6,
            "VolunteerXpRubric_ClubOrientation_incident_calm_tag_Evt014"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_gold_tier_thresh_015",
            "gold_tier_thresh_certificationexam",
            "BATCH_ASYNC_JOB_VOLUNTEERXPRUBRIC",
            "EntrepreneurCell_VolunteerXpRubric",
            180,
            1,
            2.05,
            88.8,
            "VolunteerXpRubric_CertificationExam_gold_tier_thresh_Evt015"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_reliability_streak_016",
            "reliability_streak_techsymposium",
            "SANDBOX_WEBHOOK_VOLUNTEERXPRUBRIC",
            "RoboticsSociety_VolunteerXpRubric",
            244,
            2,
            1.0,
            84.8,
            "VolunteerXpRubric_TechSymposium_reliability_streak_Evt016"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_task_completion_017",
            "task_completion_culturalfest",
            "PDF_RENDER_POOL_VOLUNTEERXPRUBRIC",
            "DataScienceClub_VolunteerXpRubric",
            308,
            3,
            1.15,
            79.8,
            "VolunteerXpRubric_CulturalFest_task_completion_Evt017"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_peer_kudos_pts_018",
            "peer_kudos_pts_sportsleague",
            "TX_PESSIMISTIC_VOLUNTEERXPRUBRIC",
            "AthleticsCouncil_VolunteerXpRubric",
            97,
            4,
            1.3,
            97.0,
            "VolunteerXpRubric_SportsLeague_peer_kudos_pts_Evt018"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_incident_calm_tag_019",
            "incident_calm_tag_researchcolloquium",
            "INDEX_COVERED_VOLUNTEERXPRUBRIC",
            "FinTechForum_VolunteerXpRubric",
            116,
            5,
            1.45,
            96.0,
            "VolunteerXpRubric_ResearchColloquium_incident_calm_tag_Evt019"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_gold_tier_thresh_020",
            "gold_tier_thresh_opensourceday",
            "WS_FANOUT_SHARD_VOLUNTEERXPRUBRIC",
            "EntrepreneurCell_VolunteerXpRubric",
            145,
            1,
            1.6,
            92.6,
            "VolunteerXpRubric_OpenSourceDay_gold_tier_thresh_Evt020"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_reliability_streak_021",
            "reliability_streak_keynoteplenary",
            "BATCH_ASYNC_JOB_VOLUNTEERXPRUBRIC",
            "RoboticsSociety_VolunteerXpRubric",
            120,
            2,
            1.75,
            88.8,
            "VolunteerXpRubric_KeynotePlenary_reliability_streak_Evt021"
        ));
        return entries;
    }

    private static List<VolunteerXpRubricPolicyRule> loadStageBetaPolicies() {
        List<VolunteerXpRubricPolicyRule> entries = new ArrayList<>(22);
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_task_completion_022",
            "task_completion_researchcolloquium",
            "PDF_RENDER_POOL_VOLUNTEERXPRUBRIC",
            "DesignCollective_VolunteerXpRubric",
            244,
            3,
            1.9,
            81.0,
            "VolunteerXpRubric_ResearchColloquium_task_completion_Evt022"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_peer_kudos_pts_023",
            "peer_kudos_pts_opensourceday",
            "TX_PESSIMISTIC_VOLUNTEERXPRUBRIC",
            "CloudNativeChapter_VolunteerXpRubric",
            33,
            4,
            2.05,
            93.5,
            "VolunteerXpRubric_OpenSourceDay_peer_kudos_pts_Evt023"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_incident_calm_tag_024",
            "incident_calm_tag_keynoteplenary",
            "INDEX_COVERED_VOLUNTEERXPRUBRIC",
            "EngineeringGuild_VolunteerXpRubric",
            52,
            5,
            1.0,
            97.0,
            "VolunteerXpRubric_KeynotePlenary_incident_calm_tag_Evt024"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_gold_tier_thresh_025",
            "gold_tier_thresh_paneldebate",
            "WS_FANOUT_SHARD_VOLUNTEERXPRUBRIC",
            "CyberDefenseLab_VolunteerXpRubric",
            81,
            1,
            1.15,
            93.8,
            "VolunteerXpRubric_PanelDebate_gold_tier_thresh_Evt025"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_reliability_streak_026",
            "reliability_streak_campushackathon",
            "BATCH_ASYNC_JOB_VOLUNTEERXPRUBRIC",
            "DebateUnion_VolunteerXpRubric",
            140,
            2,
            1.3,
            90.0,
            "VolunteerXpRubric_CampusHackathon_reliability_streak_Evt026"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_task_completion_027",
            "task_completion_workshoplab",
            "SANDBOX_WEBHOOK_VOLUNTEERXPRUBRIC",
            "DesignCollective_VolunteerXpRubric",
            204,
            3,
            1.45,
            86.0,
            "VolunteerXpRubric_WorkshopLab_task_completion_Evt027"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_peer_kudos_pts_028",
            "peer_kudos_pts_careerexpo",
            "PDF_RENDER_POOL_VOLUNTEERXPRUBRIC",
            "CloudNativeChapter_VolunteerXpRubric",
            268,
            4,
            1.6,
            81.0,
            "VolunteerXpRubric_CareerExpo_peer_kudos_pts_Evt028"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_incident_calm_tag_029",
            "incident_calm_tag_alumnisummit",
            "TX_PESSIMISTIC_VOLUNTEERXPRUBRIC",
            "EngineeringGuild_VolunteerXpRubric",
            57,
            5,
            1.75,
            93.5,
            "VolunteerXpRubric_AlumniSummit_incident_calm_tag_Evt029"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_gold_tier_thresh_030",
            "gold_tier_thresh_founderpitch",
            "INDEX_COVERED_VOLUNTEERXPRUBRIC",
            "CyberDefenseLab_VolunteerXpRubric",
            76,
            1,
            1.9,
            97.0,
            "VolunteerXpRubric_FounderPitch_gold_tier_thresh_Evt030"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_reliability_streak_031",
            "reliability_streak_volunteerdrive",
            "WS_FANOUT_SHARD_VOLUNTEERXPRUBRIC",
            "DebateUnion_VolunteerXpRubric",
            105,
            2,
            2.05,
            93.8,
            "VolunteerXpRubric_VolunteerDrive_reliability_streak_Evt031"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_task_completion_032",
            "task_completion_cluborientation",
            "BATCH_ASYNC_JOB_VOLUNTEERXPRUBRIC",
            "DesignCollective_VolunteerXpRubric",
            164,
            3,
            1.0,
            90.0,
            "VolunteerXpRubric_ClubOrientation_task_completion_Evt032"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_peer_kudos_pts_033",
            "peer_kudos_pts_certificationexam",
            "SANDBOX_WEBHOOK_VOLUNTEERXPRUBRIC",
            "CloudNativeChapter_VolunteerXpRubric",
            228,
            4,
            1.15,
            86.0,
            "VolunteerXpRubric_CertificationExam_peer_kudos_pts_Evt033"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_incident_calm_tag_034",
            "incident_calm_tag_techsymposium",
            "PDF_RENDER_POOL_VOLUNTEERXPRUBRIC",
            "EngineeringGuild_VolunteerXpRubric",
            292,
            5,
            1.3,
            81.0,
            "VolunteerXpRubric_TechSymposium_incident_calm_tag_Evt034"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_gold_tier_thresh_035",
            "gold_tier_thresh_culturalfest",
            "TX_PESSIMISTIC_VOLUNTEERXPRUBRIC",
            "CyberDefenseLab_VolunteerXpRubric",
            81,
            1,
            1.45,
            93.5,
            "VolunteerXpRubric_CulturalFest_gold_tier_thresh_Evt035"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_reliability_streak_036",
            "reliability_streak_sportsleague",
            "INDEX_COVERED_VOLUNTEERXPRUBRIC",
            "DebateUnion_VolunteerXpRubric",
            100,
            2,
            1.6,
            97.0,
            "VolunteerXpRubric_SportsLeague_reliability_streak_Evt036"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_task_completion_037",
            "task_completion_researchcolloquium",
            "WS_FANOUT_SHARD_VOLUNTEERXPRUBRIC",
            "DesignCollective_VolunteerXpRubric",
            129,
            3,
            1.75,
            93.8,
            "VolunteerXpRubric_ResearchColloquium_task_completion_Evt037"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_peer_kudos_pts_038",
            "peer_kudos_pts_opensourceday",
            "BATCH_ASYNC_JOB_VOLUNTEERXPRUBRIC",
            "CloudNativeChapter_VolunteerXpRubric",
            188,
            4,
            1.9,
            90.0,
            "VolunteerXpRubric_OpenSourceDay_peer_kudos_pts_Evt038"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_incident_calm_tag_039",
            "incident_calm_tag_keynoteplenary",
            "SANDBOX_WEBHOOK_VOLUNTEERXPRUBRIC",
            "EngineeringGuild_VolunteerXpRubric",
            252,
            5,
            2.05,
            86.0,
            "VolunteerXpRubric_KeynotePlenary_incident_calm_tag_Evt039"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_gold_tier_thresh_040",
            "gold_tier_thresh_paneldebate",
            "PDF_RENDER_POOL_VOLUNTEERXPRUBRIC",
            "CyberDefenseLab_VolunteerXpRubric",
            316,
            1,
            1.0,
            81.0,
            "VolunteerXpRubric_PanelDebate_gold_tier_thresh_Evt040"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_reliability_streak_041",
            "reliability_streak_campushackathon",
            "TX_PESSIMISTIC_VOLUNTEERXPRUBRIC",
            "DebateUnion_VolunteerXpRubric",
            105,
            2,
            1.15,
            93.5,
            "VolunteerXpRubric_CampusHackathon_reliability_streak_Evt041"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_task_completion_042",
            "task_completion_workshoplab",
            "INDEX_COVERED_VOLUNTEERXPRUBRIC",
            "DesignCollective_VolunteerXpRubric",
            40,
            3,
            1.3,
            97.0,
            "VolunteerXpRubric_WorkshopLab_task_completion_Evt042"
        ));
        return entries;
    }

    private static List<VolunteerXpRubricPolicyRule> loadStageGammaPolicies() {
        List<VolunteerXpRubricPolicyRule> entries = new ArrayList<>(22);
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_peer_kudos_pts_043",
            "peer_kudos_pts_paneldebate",
            "BATCH_ASYNC_JOB_VOLUNTEERXPRUBRIC",
            "FinTechForum_VolunteerXpRubric",
            124,
            4,
            1.45,
            91.2,
            "VolunteerXpRubric_PanelDebate_peer_kudos_pts_Evt043"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_incident_calm_tag_044",
            "incident_calm_tag_campushackathon",
            "SANDBOX_WEBHOOK_VOLUNTEERXPRUBRIC",
            "EntrepreneurCell_VolunteerXpRubric",
            188,
            5,
            1.6,
            87.2,
            "VolunteerXpRubric_CampusHackathon_incident_calm_tag_Evt044"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_gold_tier_thresh_045",
            "gold_tier_thresh_workshoplab",
            "PDF_RENDER_POOL_VOLUNTEERXPRUBRIC",
            "RoboticsSociety_VolunteerXpRubric",
            252,
            1,
            1.75,
            82.2,
            "VolunteerXpRubric_WorkshopLab_gold_tier_thresh_Evt045"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_reliability_streak_046",
            "reliability_streak_careerexpo",
            "TX_PESSIMISTIC_VOLUNTEERXPRUBRIC",
            "DataScienceClub_VolunteerXpRubric",
            41,
            2,
            1.9,
            94.7,
            "VolunteerXpRubric_CareerExpo_reliability_streak_Evt046"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_task_completion_047",
            "task_completion_alumnisummit",
            "INDEX_COVERED_VOLUNTEERXPRUBRIC",
            "AthleticsCouncil_VolunteerXpRubric",
            60,
            3,
            2.05,
            91.2,
            "VolunteerXpRubric_AlumniSummit_task_completion_Evt047"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_peer_kudos_pts_048",
            "peer_kudos_pts_founderpitch",
            "WS_FANOUT_SHARD_VOLUNTEERXPRUBRIC",
            "FinTechForum_VolunteerXpRubric",
            89,
            4,
            1.0,
            95.0,
            "VolunteerXpRubric_FounderPitch_peer_kudos_pts_Evt048"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_incident_calm_tag_049",
            "incident_calm_tag_volunteerdrive",
            "BATCH_ASYNC_JOB_VOLUNTEERXPRUBRIC",
            "EntrepreneurCell_VolunteerXpRubric",
            148,
            5,
            1.15,
            91.2,
            "VolunteerXpRubric_VolunteerDrive_incident_calm_tag_Evt049"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_gold_tier_thresh_050",
            "gold_tier_thresh_cluborientation",
            "SANDBOX_WEBHOOK_VOLUNTEERXPRUBRIC",
            "RoboticsSociety_VolunteerXpRubric",
            212,
            1,
            1.3,
            87.2,
            "VolunteerXpRubric_ClubOrientation_gold_tier_thresh_Evt050"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_reliability_streak_051",
            "reliability_streak_certificationexam",
            "PDF_RENDER_POOL_VOLUNTEERXPRUBRIC",
            "DataScienceClub_VolunteerXpRubric",
            276,
            2,
            1.45,
            82.2,
            "VolunteerXpRubric_CertificationExam_reliability_streak_Evt051"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_task_completion_052",
            "task_completion_techsymposium",
            "TX_PESSIMISTIC_VOLUNTEERXPRUBRIC",
            "AthleticsCouncil_VolunteerXpRubric",
            65,
            3,
            1.6,
            94.7,
            "VolunteerXpRubric_TechSymposium_task_completion_Evt052"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_peer_kudos_pts_053",
            "peer_kudos_pts_culturalfest",
            "INDEX_COVERED_VOLUNTEERXPRUBRIC",
            "FinTechForum_VolunteerXpRubric",
            84,
            4,
            1.75,
            91.2,
            "VolunteerXpRubric_CulturalFest_peer_kudos_pts_Evt053"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_incident_calm_tag_054",
            "incident_calm_tag_sportsleague",
            "WS_FANOUT_SHARD_VOLUNTEERXPRUBRIC",
            "EntrepreneurCell_VolunteerXpRubric",
            113,
            5,
            1.9,
            95.0,
            "VolunteerXpRubric_SportsLeague_incident_calm_tag_Evt054"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_gold_tier_thresh_055",
            "gold_tier_thresh_researchcolloquium",
            "BATCH_ASYNC_JOB_VOLUNTEERXPRUBRIC",
            "RoboticsSociety_VolunteerXpRubric",
            172,
            1,
            2.05,
            91.2,
            "VolunteerXpRubric_ResearchColloquium_gold_tier_thresh_Evt055"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_reliability_streak_056",
            "reliability_streak_opensourceday",
            "SANDBOX_WEBHOOK_VOLUNTEERXPRUBRIC",
            "DataScienceClub_VolunteerXpRubric",
            236,
            2,
            1.0,
            87.2,
            "VolunteerXpRubric_OpenSourceDay_reliability_streak_Evt056"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_task_completion_057",
            "task_completion_keynoteplenary",
            "PDF_RENDER_POOL_VOLUNTEERXPRUBRIC",
            "AthleticsCouncil_VolunteerXpRubric",
            300,
            3,
            1.15,
            82.2,
            "VolunteerXpRubric_KeynotePlenary_task_completion_Evt057"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_peer_kudos_pts_058",
            "peer_kudos_pts_paneldebate",
            "TX_PESSIMISTIC_VOLUNTEERXPRUBRIC",
            "FinTechForum_VolunteerXpRubric",
            89,
            4,
            1.3,
            94.7,
            "VolunteerXpRubric_PanelDebate_peer_kudos_pts_Evt058"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_incident_calm_tag_059",
            "incident_calm_tag_campushackathon",
            "INDEX_COVERED_VOLUNTEERXPRUBRIC",
            "EntrepreneurCell_VolunteerXpRubric",
            108,
            5,
            1.45,
            91.2,
            "VolunteerXpRubric_CampusHackathon_incident_calm_tag_Evt059"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_gold_tier_thresh_060",
            "gold_tier_thresh_workshoplab",
            "WS_FANOUT_SHARD_VOLUNTEERXPRUBRIC",
            "RoboticsSociety_VolunteerXpRubric",
            137,
            1,
            1.6,
            95.0,
            "VolunteerXpRubric_WorkshopLab_gold_tier_thresh_Evt060"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_reliability_streak_061",
            "reliability_streak_careerexpo",
            "BATCH_ASYNC_JOB_VOLUNTEERXPRUBRIC",
            "DataScienceClub_VolunteerXpRubric",
            196,
            2,
            1.75,
            91.2,
            "VolunteerXpRubric_CareerExpo_reliability_streak_Evt061"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_task_completion_062",
            "task_completion_alumnisummit",
            "SANDBOX_WEBHOOK_VOLUNTEERXPRUBRIC",
            "AthleticsCouncil_VolunteerXpRubric",
            260,
            3,
            1.9,
            87.2,
            "VolunteerXpRubric_AlumniSummit_task_completion_Evt062"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_peer_kudos_pts_063",
            "peer_kudos_pts_founderpitch",
            "PDF_RENDER_POOL_VOLUNTEERXPRUBRIC",
            "FinTechForum_VolunteerXpRubric",
            240,
            4,
            2.05,
            82.2,
            "VolunteerXpRubric_FounderPitch_peer_kudos_pts_Evt063"
        ));
        return entries;
    }

    private static List<VolunteerXpRubricPolicyRule> loadStageDeltaPolicies() {
        List<VolunteerXpRubricPolicyRule> entries = new ArrayList<>(22);
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_incident_calm_tag_064",
            "incident_calm_tag_careerexpo",
            "INDEX_COVERED_VOLUNTEERXPRUBRIC",
            "CyberDefenseLab_VolunteerXpRubric",
            44,
            5,
            1.0,
            92.4,
            "VolunteerXpRubric_CareerExpo_incident_calm_tag_Evt064"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_gold_tier_thresh_065",
            "gold_tier_thresh_alumnisummit",
            "WS_FANOUT_SHARD_VOLUNTEERXPRUBRIC",
            "DebateUnion_VolunteerXpRubric",
            73,
            1,
            1.15,
            89.0,
            "VolunteerXpRubric_AlumniSummit_gold_tier_thresh_Evt065"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_reliability_streak_066",
            "reliability_streak_founderpitch",
            "BATCH_ASYNC_JOB_VOLUNTEERXPRUBRIC",
            "DesignCollective_VolunteerXpRubric",
            132,
            2,
            1.3,
            92.4,
            "VolunteerXpRubric_FounderPitch_reliability_streak_Evt066"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_task_completion_067",
            "task_completion_volunteerdrive",
            "SANDBOX_WEBHOOK_VOLUNTEERXPRUBRIC",
            "CloudNativeChapter_VolunteerXpRubric",
            196,
            3,
            1.45,
            88.4,
            "VolunteerXpRubric_VolunteerDrive_task_completion_Evt067"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_peer_kudos_pts_068",
            "peer_kudos_pts_cluborientation",
            "PDF_RENDER_POOL_VOLUNTEERXPRUBRIC",
            "EngineeringGuild_VolunteerXpRubric",
            260,
            4,
            1.6,
            83.4,
            "VolunteerXpRubric_ClubOrientation_peer_kudos_pts_Evt068"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_incident_calm_tag_069",
            "incident_calm_tag_certificationexam",
            "TX_PESSIMISTIC_VOLUNTEERXPRUBRIC",
            "CyberDefenseLab_VolunteerXpRubric",
            49,
            5,
            1.75,
            95.9,
            "VolunteerXpRubric_CertificationExam_incident_calm_tag_Evt069"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_gold_tier_thresh_070",
            "gold_tier_thresh_techsymposium",
            "INDEX_COVERED_VOLUNTEERXPRUBRIC",
            "DebateUnion_VolunteerXpRubric",
            68,
            1,
            1.9,
            92.4,
            "VolunteerXpRubric_TechSymposium_gold_tier_thresh_Evt070"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_reliability_streak_071",
            "reliability_streak_culturalfest",
            "WS_FANOUT_SHARD_VOLUNTEERXPRUBRIC",
            "DesignCollective_VolunteerXpRubric",
            97,
            2,
            2.05,
            89.0,
            "VolunteerXpRubric_CulturalFest_reliability_streak_Evt071"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_task_completion_072",
            "task_completion_sportsleague",
            "BATCH_ASYNC_JOB_VOLUNTEERXPRUBRIC",
            "CloudNativeChapter_VolunteerXpRubric",
            156,
            3,
            1.0,
            92.4,
            "VolunteerXpRubric_SportsLeague_task_completion_Evt072"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_peer_kudos_pts_073",
            "peer_kudos_pts_researchcolloquium",
            "SANDBOX_WEBHOOK_VOLUNTEERXPRUBRIC",
            "EngineeringGuild_VolunteerXpRubric",
            220,
            4,
            1.15,
            88.4,
            "VolunteerXpRubric_ResearchColloquium_peer_kudos_pts_Evt073"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_incident_calm_tag_074",
            "incident_calm_tag_opensourceday",
            "PDF_RENDER_POOL_VOLUNTEERXPRUBRIC",
            "CyberDefenseLab_VolunteerXpRubric",
            284,
            5,
            1.3,
            83.4,
            "VolunteerXpRubric_OpenSourceDay_incident_calm_tag_Evt074"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_gold_tier_thresh_075",
            "gold_tier_thresh_keynoteplenary",
            "TX_PESSIMISTIC_VOLUNTEERXPRUBRIC",
            "DebateUnion_VolunteerXpRubric",
            73,
            1,
            1.45,
            95.9,
            "VolunteerXpRubric_KeynotePlenary_gold_tier_thresh_Evt075"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_reliability_streak_076",
            "reliability_streak_paneldebate",
            "INDEX_COVERED_VOLUNTEERXPRUBRIC",
            "DesignCollective_VolunteerXpRubric",
            92,
            2,
            1.6,
            92.4,
            "VolunteerXpRubric_PanelDebate_reliability_streak_Evt076"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_task_completion_077",
            "task_completion_campushackathon",
            "WS_FANOUT_SHARD_VOLUNTEERXPRUBRIC",
            "CloudNativeChapter_VolunteerXpRubric",
            121,
            3,
            1.75,
            89.0,
            "VolunteerXpRubric_CampusHackathon_task_completion_Evt077"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_peer_kudos_pts_078",
            "peer_kudos_pts_workshoplab",
            "BATCH_ASYNC_JOB_VOLUNTEERXPRUBRIC",
            "EngineeringGuild_VolunteerXpRubric",
            180,
            4,
            1.9,
            92.4,
            "VolunteerXpRubric_WorkshopLab_peer_kudos_pts_Evt078"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_incident_calm_tag_079",
            "incident_calm_tag_careerexpo",
            "SANDBOX_WEBHOOK_VOLUNTEERXPRUBRIC",
            "CyberDefenseLab_VolunteerXpRubric",
            244,
            5,
            2.05,
            88.4,
            "VolunteerXpRubric_CareerExpo_incident_calm_tag_Evt079"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_gold_tier_thresh_080",
            "gold_tier_thresh_alumnisummit",
            "PDF_RENDER_POOL_VOLUNTEERXPRUBRIC",
            "DebateUnion_VolunteerXpRubric",
            308,
            1,
            1.0,
            83.4,
            "VolunteerXpRubric_AlumniSummit_gold_tier_thresh_Evt080"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_reliability_streak_081",
            "reliability_streak_founderpitch",
            "TX_PESSIMISTIC_VOLUNTEERXPRUBRIC",
            "DesignCollective_VolunteerXpRubric",
            97,
            2,
            1.15,
            95.9,
            "VolunteerXpRubric_FounderPitch_reliability_streak_Evt081"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_task_completion_082",
            "task_completion_volunteerdrive",
            "INDEX_COVERED_VOLUNTEERXPRUBRIC",
            "CloudNativeChapter_VolunteerXpRubric",
            116,
            3,
            1.3,
            92.4,
            "VolunteerXpRubric_VolunteerDrive_task_completion_Evt082"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_peer_kudos_pts_083",
            "peer_kudos_pts_cluborientation",
            "WS_FANOUT_SHARD_VOLUNTEERXPRUBRIC",
            "EngineeringGuild_VolunteerXpRubric",
            145,
            4,
            1.45,
            89.0,
            "VolunteerXpRubric_ClubOrientation_peer_kudos_pts_Evt083"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_incident_calm_tag_084",
            "incident_calm_tag_certificationexam",
            "BATCH_ASYNC_JOB_VOLUNTEERXPRUBRIC",
            "CyberDefenseLab_VolunteerXpRubric",
            120,
            5,
            1.6,
            92.4,
            "VolunteerXpRubric_CertificationExam_incident_calm_tag_Evt084"
        ));
        return entries;
    }

    private static List<VolunteerXpRubricPolicyRule> loadStageEpsilonPolicies() {
        List<VolunteerXpRubricPolicyRule> entries = new ArrayList<>(22);
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_gold_tier_thresh_085",
            "gold_tier_thresh_volunteerdrive",
            "PDF_RENDER_POOL_VOLUNTEERXPRUBRIC",
            "DataScienceClub_VolunteerXpRubric",
            244,
            1,
            1.75,
            84.6,
            "VolunteerXpRubric_VolunteerDrive_gold_tier_thresh_Evt085"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_reliability_streak_086",
            "reliability_streak_cluborientation",
            "TX_PESSIMISTIC_VOLUNTEERXPRUBRIC",
            "AthleticsCouncil_VolunteerXpRubric",
            33,
            2,
            1.9,
            97.0,
            "VolunteerXpRubric_ClubOrientation_reliability_streak_Evt086"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_task_completion_087",
            "task_completion_certificationexam",
            "INDEX_COVERED_VOLUNTEERXPRUBRIC",
            "FinTechForum_VolunteerXpRubric",
            52,
            3,
            2.05,
            93.6,
            "VolunteerXpRubric_CertificationExam_task_completion_Evt087"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_peer_kudos_pts_088",
            "peer_kudos_pts_techsymposium",
            "WS_FANOUT_SHARD_VOLUNTEERXPRUBRIC",
            "EntrepreneurCell_VolunteerXpRubric",
            81,
            4,
            1.0,
            90.2,
            "VolunteerXpRubric_TechSymposium_peer_kudos_pts_Evt088"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_incident_calm_tag_089",
            "incident_calm_tag_culturalfest",
            "BATCH_ASYNC_JOB_VOLUNTEERXPRUBRIC",
            "RoboticsSociety_VolunteerXpRubric",
            140,
            5,
            1.15,
            86.4,
            "VolunteerXpRubric_CulturalFest_incident_calm_tag_Evt089"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_gold_tier_thresh_090",
            "gold_tier_thresh_sportsleague",
            "SANDBOX_WEBHOOK_VOLUNTEERXPRUBRIC",
            "DataScienceClub_VolunteerXpRubric",
            204,
            1,
            1.3,
            89.6,
            "VolunteerXpRubric_SportsLeague_gold_tier_thresh_Evt090"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_reliability_streak_091",
            "reliability_streak_researchcolloquium",
            "PDF_RENDER_POOL_VOLUNTEERXPRUBRIC",
            "AthleticsCouncil_VolunteerXpRubric",
            268,
            2,
            1.45,
            84.6,
            "VolunteerXpRubric_ResearchColloquium_reliability_streak_Evt091"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_task_completion_092",
            "task_completion_opensourceday",
            "TX_PESSIMISTIC_VOLUNTEERXPRUBRIC",
            "FinTechForum_VolunteerXpRubric",
            57,
            3,
            1.6,
            97.0,
            "VolunteerXpRubric_OpenSourceDay_task_completion_Evt092"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_peer_kudos_pts_093",
            "peer_kudos_pts_keynoteplenary",
            "INDEX_COVERED_VOLUNTEERXPRUBRIC",
            "EntrepreneurCell_VolunteerXpRubric",
            76,
            4,
            1.75,
            93.6,
            "VolunteerXpRubric_KeynotePlenary_peer_kudos_pts_Evt093"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_incident_calm_tag_094",
            "incident_calm_tag_paneldebate",
            "WS_FANOUT_SHARD_VOLUNTEERXPRUBRIC",
            "RoboticsSociety_VolunteerXpRubric",
            105,
            5,
            1.9,
            90.2,
            "VolunteerXpRubric_PanelDebate_incident_calm_tag_Evt094"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_gold_tier_thresh_095",
            "gold_tier_thresh_campushackathon",
            "BATCH_ASYNC_JOB_VOLUNTEERXPRUBRIC",
            "DataScienceClub_VolunteerXpRubric",
            164,
            1,
            2.05,
            86.4,
            "VolunteerXpRubric_CampusHackathon_gold_tier_thresh_Evt095"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_reliability_streak_096",
            "reliability_streak_workshoplab",
            "SANDBOX_WEBHOOK_VOLUNTEERXPRUBRIC",
            "AthleticsCouncil_VolunteerXpRubric",
            228,
            2,
            1.0,
            89.6,
            "VolunteerXpRubric_WorkshopLab_reliability_streak_Evt096"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_task_completion_097",
            "task_completion_careerexpo",
            "PDF_RENDER_POOL_VOLUNTEERXPRUBRIC",
            "FinTechForum_VolunteerXpRubric",
            292,
            3,
            1.15,
            84.6,
            "VolunteerXpRubric_CareerExpo_task_completion_Evt097"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_peer_kudos_pts_098",
            "peer_kudos_pts_alumnisummit",
            "TX_PESSIMISTIC_VOLUNTEERXPRUBRIC",
            "EntrepreneurCell_VolunteerXpRubric",
            81,
            4,
            1.3,
            97.0,
            "VolunteerXpRubric_AlumniSummit_peer_kudos_pts_Evt098"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_incident_calm_tag_099",
            "incident_calm_tag_founderpitch",
            "INDEX_COVERED_VOLUNTEERXPRUBRIC",
            "RoboticsSociety_VolunteerXpRubric",
            100,
            5,
            1.45,
            93.6,
            "VolunteerXpRubric_FounderPitch_incident_calm_tag_Evt099"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_gold_tier_thresh_100",
            "gold_tier_thresh_volunteerdrive",
            "WS_FANOUT_SHARD_VOLUNTEERXPRUBRIC",
            "DataScienceClub_VolunteerXpRubric",
            129,
            1,
            1.6,
            90.2,
            "VolunteerXpRubric_VolunteerDrive_gold_tier_thresh_Evt100"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_reliability_streak_101",
            "reliability_streak_cluborientation",
            "BATCH_ASYNC_JOB_VOLUNTEERXPRUBRIC",
            "AthleticsCouncil_VolunteerXpRubric",
            188,
            2,
            1.75,
            86.4,
            "VolunteerXpRubric_ClubOrientation_reliability_streak_Evt101"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_task_completion_102",
            "task_completion_certificationexam",
            "SANDBOX_WEBHOOK_VOLUNTEERXPRUBRIC",
            "FinTechForum_VolunteerXpRubric",
            252,
            3,
            1.9,
            89.6,
            "VolunteerXpRubric_CertificationExam_task_completion_Evt102"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_peer_kudos_pts_103",
            "peer_kudos_pts_techsymposium",
            "PDF_RENDER_POOL_VOLUNTEERXPRUBRIC",
            "EntrepreneurCell_VolunteerXpRubric",
            316,
            4,
            2.05,
            84.6,
            "VolunteerXpRubric_TechSymposium_peer_kudos_pts_Evt103"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_incident_calm_tag_104",
            "incident_calm_tag_culturalfest",
            "TX_PESSIMISTIC_VOLUNTEERXPRUBRIC",
            "RoboticsSociety_VolunteerXpRubric",
            105,
            5,
            1.0,
            97.0,
            "VolunteerXpRubric_CulturalFest_incident_calm_tag_Evt104"
        ));
        entries.add(new VolunteerXpRubricPolicyRule(
            "es_volunteer_xp_rubric_gold_tier_thresh_105",
            "gold_tier_thresh_sportsleague",
            "INDEX_COVERED_VOLUNTEERXPRUBRIC",
            "DataScienceClub_VolunteerXpRubric",
            40,
            1,
            1.15,
            93.6,
            "VolunteerXpRubric_SportsLeague_gold_tier_thresh_Evt105"
        ));
        return entries;
    }

    public double computeVolunteerXpRubricReliabilityStreakSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for VolunteerXpRubric.reliability_streak");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeVolunteerXpRubricTaskCompletionSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for VolunteerXpRubric.task_completion");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeVolunteerXpRubricPeerKudosPtsSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for VolunteerXpRubric.peer_kudos_pts");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeVolunteerXpRubricIncidentCalmTagSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for VolunteerXpRubric.incident_calm_tag");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeVolunteerXpRubricGoldTierThreshSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for VolunteerXpRubric.gold_tier_thresh");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
