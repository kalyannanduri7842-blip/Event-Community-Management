package com.eventsphere.domain.communityhub;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class PostRankingDecayDomainService {

    public record PostRankingDecayPolicyRule(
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

    public record PostRankingDecayAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<PostRankingDecayPolicyRule> violations
    ) {}

    private final Map<String, PostRankingDecayPolicyRule> policyCatalog = new LinkedHashMap<>();

    public PostRankingDecayDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<PostRankingDecayPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public PostRankingDecayAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<PostRankingDecayPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new PostRankingDecayAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<PostRankingDecayPolicyRule> loadStageAlphaPolicies() {
        List<PostRankingDecayPolicyRule> entries = new ArrayList<>(22);
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_reaction_velocity_001",
            "reaction_velocity_techsymposium",
            "INDEX_COVERED_POSTRANKINGDECAY",
            "RoboticsSociety_PostRankingDecay",
            44,
            2,
            1.15,
            96.0,
            "PostRankingDecay_TechSymposium_reaction_velocity_Evt001"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_comment_depth_wt_002",
            "comment_depth_wt_culturalfest",
            "WS_FANOUT_SHARD_POSTRANKINGDECAY",
            "DataScienceClub_PostRankingDecay",
            73,
            3,
            1.3,
            92.6,
            "PostRankingDecay_CulturalFest_comment_depth_wt_Evt002"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_pin_announcement_003",
            "pin_announcement_sportsleague",
            "BATCH_ASYNC_JOB_POSTRANKINGDECAY",
            "AthleticsCouncil_PostRankingDecay",
            132,
            4,
            1.45,
            88.8,
            "PostRankingDecay_SportsLeague_pin_announcement_Evt003"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_stale_gravity_exp_004",
            "stale_gravity_exp_researchcolloquium",
            "SANDBOX_WEBHOOK_POSTRANKINGDECAY",
            "FinTechForum_PostRankingDecay",
            196,
            5,
            1.6,
            84.8,
            "PostRankingDecay_ResearchColloquium_stale_gravity_exp_Evt004"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_spam_dampener_005",
            "spam_dampener_opensourceday",
            "PDF_RENDER_POOL_POSTRANKINGDECAY",
            "EntrepreneurCell_PostRankingDecay",
            260,
            1,
            1.75,
            79.8,
            "PostRankingDecay_OpenSourceDay_spam_dampener_Evt005"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_reaction_velocity_006",
            "reaction_velocity_keynoteplenary",
            "TX_PESSIMISTIC_POSTRANKINGDECAY",
            "RoboticsSociety_PostRankingDecay",
            49,
            2,
            1.9,
            97.0,
            "PostRankingDecay_KeynotePlenary_reaction_velocity_Evt006"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_comment_depth_wt_007",
            "comment_depth_wt_paneldebate",
            "INDEX_COVERED_POSTRANKINGDECAY",
            "DataScienceClub_PostRankingDecay",
            68,
            3,
            2.05,
            96.0,
            "PostRankingDecay_PanelDebate_comment_depth_wt_Evt007"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_pin_announcement_008",
            "pin_announcement_campushackathon",
            "WS_FANOUT_SHARD_POSTRANKINGDECAY",
            "AthleticsCouncil_PostRankingDecay",
            97,
            4,
            1.0,
            92.6,
            "PostRankingDecay_CampusHackathon_pin_announcement_Evt008"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_stale_gravity_exp_009",
            "stale_gravity_exp_workshoplab",
            "BATCH_ASYNC_JOB_POSTRANKINGDECAY",
            "FinTechForum_PostRankingDecay",
            156,
            5,
            1.15,
            88.8,
            "PostRankingDecay_WorkshopLab_stale_gravity_exp_Evt009"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_spam_dampener_010",
            "spam_dampener_careerexpo",
            "SANDBOX_WEBHOOK_POSTRANKINGDECAY",
            "EntrepreneurCell_PostRankingDecay",
            220,
            1,
            1.3,
            84.8,
            "PostRankingDecay_CareerExpo_spam_dampener_Evt010"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_reaction_velocity_011",
            "reaction_velocity_alumnisummit",
            "PDF_RENDER_POOL_POSTRANKINGDECAY",
            "RoboticsSociety_PostRankingDecay",
            284,
            2,
            1.45,
            79.8,
            "PostRankingDecay_AlumniSummit_reaction_velocity_Evt011"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_comment_depth_wt_012",
            "comment_depth_wt_founderpitch",
            "TX_PESSIMISTIC_POSTRANKINGDECAY",
            "DataScienceClub_PostRankingDecay",
            73,
            3,
            1.6,
            97.0,
            "PostRankingDecay_FounderPitch_comment_depth_wt_Evt012"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_pin_announcement_013",
            "pin_announcement_volunteerdrive",
            "INDEX_COVERED_POSTRANKINGDECAY",
            "AthleticsCouncil_PostRankingDecay",
            92,
            4,
            1.75,
            96.0,
            "PostRankingDecay_VolunteerDrive_pin_announcement_Evt013"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_stale_gravity_exp_014",
            "stale_gravity_exp_cluborientation",
            "WS_FANOUT_SHARD_POSTRANKINGDECAY",
            "FinTechForum_PostRankingDecay",
            121,
            5,
            1.9,
            92.6,
            "PostRankingDecay_ClubOrientation_stale_gravity_exp_Evt014"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_spam_dampener_015",
            "spam_dampener_certificationexam",
            "BATCH_ASYNC_JOB_POSTRANKINGDECAY",
            "EntrepreneurCell_PostRankingDecay",
            180,
            1,
            2.05,
            88.8,
            "PostRankingDecay_CertificationExam_spam_dampener_Evt015"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_reaction_velocity_016",
            "reaction_velocity_techsymposium",
            "SANDBOX_WEBHOOK_POSTRANKINGDECAY",
            "RoboticsSociety_PostRankingDecay",
            244,
            2,
            1.0,
            84.8,
            "PostRankingDecay_TechSymposium_reaction_velocity_Evt016"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_comment_depth_wt_017",
            "comment_depth_wt_culturalfest",
            "PDF_RENDER_POOL_POSTRANKINGDECAY",
            "DataScienceClub_PostRankingDecay",
            308,
            3,
            1.15,
            79.8,
            "PostRankingDecay_CulturalFest_comment_depth_wt_Evt017"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_pin_announcement_018",
            "pin_announcement_sportsleague",
            "TX_PESSIMISTIC_POSTRANKINGDECAY",
            "AthleticsCouncil_PostRankingDecay",
            97,
            4,
            1.3,
            97.0,
            "PostRankingDecay_SportsLeague_pin_announcement_Evt018"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_stale_gravity_exp_019",
            "stale_gravity_exp_researchcolloquium",
            "INDEX_COVERED_POSTRANKINGDECAY",
            "FinTechForum_PostRankingDecay",
            116,
            5,
            1.45,
            96.0,
            "PostRankingDecay_ResearchColloquium_stale_gravity_exp_Evt019"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_spam_dampener_020",
            "spam_dampener_opensourceday",
            "WS_FANOUT_SHARD_POSTRANKINGDECAY",
            "EntrepreneurCell_PostRankingDecay",
            145,
            1,
            1.6,
            92.6,
            "PostRankingDecay_OpenSourceDay_spam_dampener_Evt020"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_reaction_velocity_021",
            "reaction_velocity_keynoteplenary",
            "BATCH_ASYNC_JOB_POSTRANKINGDECAY",
            "RoboticsSociety_PostRankingDecay",
            120,
            2,
            1.75,
            88.8,
            "PostRankingDecay_KeynotePlenary_reaction_velocity_Evt021"
        ));
        return entries;
    }

    private static List<PostRankingDecayPolicyRule> loadStageBetaPolicies() {
        List<PostRankingDecayPolicyRule> entries = new ArrayList<>(22);
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_comment_depth_wt_022",
            "comment_depth_wt_researchcolloquium",
            "PDF_RENDER_POOL_POSTRANKINGDECAY",
            "DesignCollective_PostRankingDecay",
            244,
            3,
            1.9,
            81.0,
            "PostRankingDecay_ResearchColloquium_comment_depth_wt_Evt022"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_pin_announcement_023",
            "pin_announcement_opensourceday",
            "TX_PESSIMISTIC_POSTRANKINGDECAY",
            "CloudNativeChapter_PostRankingDecay",
            33,
            4,
            2.05,
            93.5,
            "PostRankingDecay_OpenSourceDay_pin_announcement_Evt023"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_stale_gravity_exp_024",
            "stale_gravity_exp_keynoteplenary",
            "INDEX_COVERED_POSTRANKINGDECAY",
            "EngineeringGuild_PostRankingDecay",
            52,
            5,
            1.0,
            97.0,
            "PostRankingDecay_KeynotePlenary_stale_gravity_exp_Evt024"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_spam_dampener_025",
            "spam_dampener_paneldebate",
            "WS_FANOUT_SHARD_POSTRANKINGDECAY",
            "CyberDefenseLab_PostRankingDecay",
            81,
            1,
            1.15,
            93.8,
            "PostRankingDecay_PanelDebate_spam_dampener_Evt025"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_reaction_velocity_026",
            "reaction_velocity_campushackathon",
            "BATCH_ASYNC_JOB_POSTRANKINGDECAY",
            "DebateUnion_PostRankingDecay",
            140,
            2,
            1.3,
            90.0,
            "PostRankingDecay_CampusHackathon_reaction_velocity_Evt026"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_comment_depth_wt_027",
            "comment_depth_wt_workshoplab",
            "SANDBOX_WEBHOOK_POSTRANKINGDECAY",
            "DesignCollective_PostRankingDecay",
            204,
            3,
            1.45,
            86.0,
            "PostRankingDecay_WorkshopLab_comment_depth_wt_Evt027"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_pin_announcement_028",
            "pin_announcement_careerexpo",
            "PDF_RENDER_POOL_POSTRANKINGDECAY",
            "CloudNativeChapter_PostRankingDecay",
            268,
            4,
            1.6,
            81.0,
            "PostRankingDecay_CareerExpo_pin_announcement_Evt028"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_stale_gravity_exp_029",
            "stale_gravity_exp_alumnisummit",
            "TX_PESSIMISTIC_POSTRANKINGDECAY",
            "EngineeringGuild_PostRankingDecay",
            57,
            5,
            1.75,
            93.5,
            "PostRankingDecay_AlumniSummit_stale_gravity_exp_Evt029"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_spam_dampener_030",
            "spam_dampener_founderpitch",
            "INDEX_COVERED_POSTRANKINGDECAY",
            "CyberDefenseLab_PostRankingDecay",
            76,
            1,
            1.9,
            97.0,
            "PostRankingDecay_FounderPitch_spam_dampener_Evt030"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_reaction_velocity_031",
            "reaction_velocity_volunteerdrive",
            "WS_FANOUT_SHARD_POSTRANKINGDECAY",
            "DebateUnion_PostRankingDecay",
            105,
            2,
            2.05,
            93.8,
            "PostRankingDecay_VolunteerDrive_reaction_velocity_Evt031"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_comment_depth_wt_032",
            "comment_depth_wt_cluborientation",
            "BATCH_ASYNC_JOB_POSTRANKINGDECAY",
            "DesignCollective_PostRankingDecay",
            164,
            3,
            1.0,
            90.0,
            "PostRankingDecay_ClubOrientation_comment_depth_wt_Evt032"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_pin_announcement_033",
            "pin_announcement_certificationexam",
            "SANDBOX_WEBHOOK_POSTRANKINGDECAY",
            "CloudNativeChapter_PostRankingDecay",
            228,
            4,
            1.15,
            86.0,
            "PostRankingDecay_CertificationExam_pin_announcement_Evt033"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_stale_gravity_exp_034",
            "stale_gravity_exp_techsymposium",
            "PDF_RENDER_POOL_POSTRANKINGDECAY",
            "EngineeringGuild_PostRankingDecay",
            292,
            5,
            1.3,
            81.0,
            "PostRankingDecay_TechSymposium_stale_gravity_exp_Evt034"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_spam_dampener_035",
            "spam_dampener_culturalfest",
            "TX_PESSIMISTIC_POSTRANKINGDECAY",
            "CyberDefenseLab_PostRankingDecay",
            81,
            1,
            1.45,
            93.5,
            "PostRankingDecay_CulturalFest_spam_dampener_Evt035"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_reaction_velocity_036",
            "reaction_velocity_sportsleague",
            "INDEX_COVERED_POSTRANKINGDECAY",
            "DebateUnion_PostRankingDecay",
            100,
            2,
            1.6,
            97.0,
            "PostRankingDecay_SportsLeague_reaction_velocity_Evt036"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_comment_depth_wt_037",
            "comment_depth_wt_researchcolloquium",
            "WS_FANOUT_SHARD_POSTRANKINGDECAY",
            "DesignCollective_PostRankingDecay",
            129,
            3,
            1.75,
            93.8,
            "PostRankingDecay_ResearchColloquium_comment_depth_wt_Evt037"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_pin_announcement_038",
            "pin_announcement_opensourceday",
            "BATCH_ASYNC_JOB_POSTRANKINGDECAY",
            "CloudNativeChapter_PostRankingDecay",
            188,
            4,
            1.9,
            90.0,
            "PostRankingDecay_OpenSourceDay_pin_announcement_Evt038"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_stale_gravity_exp_039",
            "stale_gravity_exp_keynoteplenary",
            "SANDBOX_WEBHOOK_POSTRANKINGDECAY",
            "EngineeringGuild_PostRankingDecay",
            252,
            5,
            2.05,
            86.0,
            "PostRankingDecay_KeynotePlenary_stale_gravity_exp_Evt039"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_spam_dampener_040",
            "spam_dampener_paneldebate",
            "PDF_RENDER_POOL_POSTRANKINGDECAY",
            "CyberDefenseLab_PostRankingDecay",
            316,
            1,
            1.0,
            81.0,
            "PostRankingDecay_PanelDebate_spam_dampener_Evt040"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_reaction_velocity_041",
            "reaction_velocity_campushackathon",
            "TX_PESSIMISTIC_POSTRANKINGDECAY",
            "DebateUnion_PostRankingDecay",
            105,
            2,
            1.15,
            93.5,
            "PostRankingDecay_CampusHackathon_reaction_velocity_Evt041"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_comment_depth_wt_042",
            "comment_depth_wt_workshoplab",
            "INDEX_COVERED_POSTRANKINGDECAY",
            "DesignCollective_PostRankingDecay",
            40,
            3,
            1.3,
            97.0,
            "PostRankingDecay_WorkshopLab_comment_depth_wt_Evt042"
        ));
        return entries;
    }

    private static List<PostRankingDecayPolicyRule> loadStageGammaPolicies() {
        List<PostRankingDecayPolicyRule> entries = new ArrayList<>(22);
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_pin_announcement_043",
            "pin_announcement_paneldebate",
            "BATCH_ASYNC_JOB_POSTRANKINGDECAY",
            "FinTechForum_PostRankingDecay",
            124,
            4,
            1.45,
            91.2,
            "PostRankingDecay_PanelDebate_pin_announcement_Evt043"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_stale_gravity_exp_044",
            "stale_gravity_exp_campushackathon",
            "SANDBOX_WEBHOOK_POSTRANKINGDECAY",
            "EntrepreneurCell_PostRankingDecay",
            188,
            5,
            1.6,
            87.2,
            "PostRankingDecay_CampusHackathon_stale_gravity_exp_Evt044"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_spam_dampener_045",
            "spam_dampener_workshoplab",
            "PDF_RENDER_POOL_POSTRANKINGDECAY",
            "RoboticsSociety_PostRankingDecay",
            252,
            1,
            1.75,
            82.2,
            "PostRankingDecay_WorkshopLab_spam_dampener_Evt045"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_reaction_velocity_046",
            "reaction_velocity_careerexpo",
            "TX_PESSIMISTIC_POSTRANKINGDECAY",
            "DataScienceClub_PostRankingDecay",
            41,
            2,
            1.9,
            94.7,
            "PostRankingDecay_CareerExpo_reaction_velocity_Evt046"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_comment_depth_wt_047",
            "comment_depth_wt_alumnisummit",
            "INDEX_COVERED_POSTRANKINGDECAY",
            "AthleticsCouncil_PostRankingDecay",
            60,
            3,
            2.05,
            91.2,
            "PostRankingDecay_AlumniSummit_comment_depth_wt_Evt047"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_pin_announcement_048",
            "pin_announcement_founderpitch",
            "WS_FANOUT_SHARD_POSTRANKINGDECAY",
            "FinTechForum_PostRankingDecay",
            89,
            4,
            1.0,
            95.0,
            "PostRankingDecay_FounderPitch_pin_announcement_Evt048"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_stale_gravity_exp_049",
            "stale_gravity_exp_volunteerdrive",
            "BATCH_ASYNC_JOB_POSTRANKINGDECAY",
            "EntrepreneurCell_PostRankingDecay",
            148,
            5,
            1.15,
            91.2,
            "PostRankingDecay_VolunteerDrive_stale_gravity_exp_Evt049"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_spam_dampener_050",
            "spam_dampener_cluborientation",
            "SANDBOX_WEBHOOK_POSTRANKINGDECAY",
            "RoboticsSociety_PostRankingDecay",
            212,
            1,
            1.3,
            87.2,
            "PostRankingDecay_ClubOrientation_spam_dampener_Evt050"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_reaction_velocity_051",
            "reaction_velocity_certificationexam",
            "PDF_RENDER_POOL_POSTRANKINGDECAY",
            "DataScienceClub_PostRankingDecay",
            276,
            2,
            1.45,
            82.2,
            "PostRankingDecay_CertificationExam_reaction_velocity_Evt051"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_comment_depth_wt_052",
            "comment_depth_wt_techsymposium",
            "TX_PESSIMISTIC_POSTRANKINGDECAY",
            "AthleticsCouncil_PostRankingDecay",
            65,
            3,
            1.6,
            94.7,
            "PostRankingDecay_TechSymposium_comment_depth_wt_Evt052"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_pin_announcement_053",
            "pin_announcement_culturalfest",
            "INDEX_COVERED_POSTRANKINGDECAY",
            "FinTechForum_PostRankingDecay",
            84,
            4,
            1.75,
            91.2,
            "PostRankingDecay_CulturalFest_pin_announcement_Evt053"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_stale_gravity_exp_054",
            "stale_gravity_exp_sportsleague",
            "WS_FANOUT_SHARD_POSTRANKINGDECAY",
            "EntrepreneurCell_PostRankingDecay",
            113,
            5,
            1.9,
            95.0,
            "PostRankingDecay_SportsLeague_stale_gravity_exp_Evt054"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_spam_dampener_055",
            "spam_dampener_researchcolloquium",
            "BATCH_ASYNC_JOB_POSTRANKINGDECAY",
            "RoboticsSociety_PostRankingDecay",
            172,
            1,
            2.05,
            91.2,
            "PostRankingDecay_ResearchColloquium_spam_dampener_Evt055"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_reaction_velocity_056",
            "reaction_velocity_opensourceday",
            "SANDBOX_WEBHOOK_POSTRANKINGDECAY",
            "DataScienceClub_PostRankingDecay",
            236,
            2,
            1.0,
            87.2,
            "PostRankingDecay_OpenSourceDay_reaction_velocity_Evt056"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_comment_depth_wt_057",
            "comment_depth_wt_keynoteplenary",
            "PDF_RENDER_POOL_POSTRANKINGDECAY",
            "AthleticsCouncil_PostRankingDecay",
            300,
            3,
            1.15,
            82.2,
            "PostRankingDecay_KeynotePlenary_comment_depth_wt_Evt057"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_pin_announcement_058",
            "pin_announcement_paneldebate",
            "TX_PESSIMISTIC_POSTRANKINGDECAY",
            "FinTechForum_PostRankingDecay",
            89,
            4,
            1.3,
            94.7,
            "PostRankingDecay_PanelDebate_pin_announcement_Evt058"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_stale_gravity_exp_059",
            "stale_gravity_exp_campushackathon",
            "INDEX_COVERED_POSTRANKINGDECAY",
            "EntrepreneurCell_PostRankingDecay",
            108,
            5,
            1.45,
            91.2,
            "PostRankingDecay_CampusHackathon_stale_gravity_exp_Evt059"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_spam_dampener_060",
            "spam_dampener_workshoplab",
            "WS_FANOUT_SHARD_POSTRANKINGDECAY",
            "RoboticsSociety_PostRankingDecay",
            137,
            1,
            1.6,
            95.0,
            "PostRankingDecay_WorkshopLab_spam_dampener_Evt060"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_reaction_velocity_061",
            "reaction_velocity_careerexpo",
            "BATCH_ASYNC_JOB_POSTRANKINGDECAY",
            "DataScienceClub_PostRankingDecay",
            196,
            2,
            1.75,
            91.2,
            "PostRankingDecay_CareerExpo_reaction_velocity_Evt061"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_comment_depth_wt_062",
            "comment_depth_wt_alumnisummit",
            "SANDBOX_WEBHOOK_POSTRANKINGDECAY",
            "AthleticsCouncil_PostRankingDecay",
            260,
            3,
            1.9,
            87.2,
            "PostRankingDecay_AlumniSummit_comment_depth_wt_Evt062"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_pin_announcement_063",
            "pin_announcement_founderpitch",
            "PDF_RENDER_POOL_POSTRANKINGDECAY",
            "FinTechForum_PostRankingDecay",
            240,
            4,
            2.05,
            82.2,
            "PostRankingDecay_FounderPitch_pin_announcement_Evt063"
        ));
        return entries;
    }

    private static List<PostRankingDecayPolicyRule> loadStageDeltaPolicies() {
        List<PostRankingDecayPolicyRule> entries = new ArrayList<>(22);
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_stale_gravity_exp_064",
            "stale_gravity_exp_careerexpo",
            "INDEX_COVERED_POSTRANKINGDECAY",
            "CyberDefenseLab_PostRankingDecay",
            44,
            5,
            1.0,
            92.4,
            "PostRankingDecay_CareerExpo_stale_gravity_exp_Evt064"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_spam_dampener_065",
            "spam_dampener_alumnisummit",
            "WS_FANOUT_SHARD_POSTRANKINGDECAY",
            "DebateUnion_PostRankingDecay",
            73,
            1,
            1.15,
            89.0,
            "PostRankingDecay_AlumniSummit_spam_dampener_Evt065"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_reaction_velocity_066",
            "reaction_velocity_founderpitch",
            "BATCH_ASYNC_JOB_POSTRANKINGDECAY",
            "DesignCollective_PostRankingDecay",
            132,
            2,
            1.3,
            92.4,
            "PostRankingDecay_FounderPitch_reaction_velocity_Evt066"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_comment_depth_wt_067",
            "comment_depth_wt_volunteerdrive",
            "SANDBOX_WEBHOOK_POSTRANKINGDECAY",
            "CloudNativeChapter_PostRankingDecay",
            196,
            3,
            1.45,
            88.4,
            "PostRankingDecay_VolunteerDrive_comment_depth_wt_Evt067"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_pin_announcement_068",
            "pin_announcement_cluborientation",
            "PDF_RENDER_POOL_POSTRANKINGDECAY",
            "EngineeringGuild_PostRankingDecay",
            260,
            4,
            1.6,
            83.4,
            "PostRankingDecay_ClubOrientation_pin_announcement_Evt068"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_stale_gravity_exp_069",
            "stale_gravity_exp_certificationexam",
            "TX_PESSIMISTIC_POSTRANKINGDECAY",
            "CyberDefenseLab_PostRankingDecay",
            49,
            5,
            1.75,
            95.9,
            "PostRankingDecay_CertificationExam_stale_gravity_exp_Evt069"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_spam_dampener_070",
            "spam_dampener_techsymposium",
            "INDEX_COVERED_POSTRANKINGDECAY",
            "DebateUnion_PostRankingDecay",
            68,
            1,
            1.9,
            92.4,
            "PostRankingDecay_TechSymposium_spam_dampener_Evt070"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_reaction_velocity_071",
            "reaction_velocity_culturalfest",
            "WS_FANOUT_SHARD_POSTRANKINGDECAY",
            "DesignCollective_PostRankingDecay",
            97,
            2,
            2.05,
            89.0,
            "PostRankingDecay_CulturalFest_reaction_velocity_Evt071"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_comment_depth_wt_072",
            "comment_depth_wt_sportsleague",
            "BATCH_ASYNC_JOB_POSTRANKINGDECAY",
            "CloudNativeChapter_PostRankingDecay",
            156,
            3,
            1.0,
            92.4,
            "PostRankingDecay_SportsLeague_comment_depth_wt_Evt072"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_pin_announcement_073",
            "pin_announcement_researchcolloquium",
            "SANDBOX_WEBHOOK_POSTRANKINGDECAY",
            "EngineeringGuild_PostRankingDecay",
            220,
            4,
            1.15,
            88.4,
            "PostRankingDecay_ResearchColloquium_pin_announcement_Evt073"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_stale_gravity_exp_074",
            "stale_gravity_exp_opensourceday",
            "PDF_RENDER_POOL_POSTRANKINGDECAY",
            "CyberDefenseLab_PostRankingDecay",
            284,
            5,
            1.3,
            83.4,
            "PostRankingDecay_OpenSourceDay_stale_gravity_exp_Evt074"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_spam_dampener_075",
            "spam_dampener_keynoteplenary",
            "TX_PESSIMISTIC_POSTRANKINGDECAY",
            "DebateUnion_PostRankingDecay",
            73,
            1,
            1.45,
            95.9,
            "PostRankingDecay_KeynotePlenary_spam_dampener_Evt075"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_reaction_velocity_076",
            "reaction_velocity_paneldebate",
            "INDEX_COVERED_POSTRANKINGDECAY",
            "DesignCollective_PostRankingDecay",
            92,
            2,
            1.6,
            92.4,
            "PostRankingDecay_PanelDebate_reaction_velocity_Evt076"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_comment_depth_wt_077",
            "comment_depth_wt_campushackathon",
            "WS_FANOUT_SHARD_POSTRANKINGDECAY",
            "CloudNativeChapter_PostRankingDecay",
            121,
            3,
            1.75,
            89.0,
            "PostRankingDecay_CampusHackathon_comment_depth_wt_Evt077"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_pin_announcement_078",
            "pin_announcement_workshoplab",
            "BATCH_ASYNC_JOB_POSTRANKINGDECAY",
            "EngineeringGuild_PostRankingDecay",
            180,
            4,
            1.9,
            92.4,
            "PostRankingDecay_WorkshopLab_pin_announcement_Evt078"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_stale_gravity_exp_079",
            "stale_gravity_exp_careerexpo",
            "SANDBOX_WEBHOOK_POSTRANKINGDECAY",
            "CyberDefenseLab_PostRankingDecay",
            244,
            5,
            2.05,
            88.4,
            "PostRankingDecay_CareerExpo_stale_gravity_exp_Evt079"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_spam_dampener_080",
            "spam_dampener_alumnisummit",
            "PDF_RENDER_POOL_POSTRANKINGDECAY",
            "DebateUnion_PostRankingDecay",
            308,
            1,
            1.0,
            83.4,
            "PostRankingDecay_AlumniSummit_spam_dampener_Evt080"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_reaction_velocity_081",
            "reaction_velocity_founderpitch",
            "TX_PESSIMISTIC_POSTRANKINGDECAY",
            "DesignCollective_PostRankingDecay",
            97,
            2,
            1.15,
            95.9,
            "PostRankingDecay_FounderPitch_reaction_velocity_Evt081"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_comment_depth_wt_082",
            "comment_depth_wt_volunteerdrive",
            "INDEX_COVERED_POSTRANKINGDECAY",
            "CloudNativeChapter_PostRankingDecay",
            116,
            3,
            1.3,
            92.4,
            "PostRankingDecay_VolunteerDrive_comment_depth_wt_Evt082"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_pin_announcement_083",
            "pin_announcement_cluborientation",
            "WS_FANOUT_SHARD_POSTRANKINGDECAY",
            "EngineeringGuild_PostRankingDecay",
            145,
            4,
            1.45,
            89.0,
            "PostRankingDecay_ClubOrientation_pin_announcement_Evt083"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_stale_gravity_exp_084",
            "stale_gravity_exp_certificationexam",
            "BATCH_ASYNC_JOB_POSTRANKINGDECAY",
            "CyberDefenseLab_PostRankingDecay",
            120,
            5,
            1.6,
            92.4,
            "PostRankingDecay_CertificationExam_stale_gravity_exp_Evt084"
        ));
        return entries;
    }

    private static List<PostRankingDecayPolicyRule> loadStageEpsilonPolicies() {
        List<PostRankingDecayPolicyRule> entries = new ArrayList<>(22);
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_spam_dampener_085",
            "spam_dampener_volunteerdrive",
            "PDF_RENDER_POOL_POSTRANKINGDECAY",
            "DataScienceClub_PostRankingDecay",
            244,
            1,
            1.75,
            84.6,
            "PostRankingDecay_VolunteerDrive_spam_dampener_Evt085"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_reaction_velocity_086",
            "reaction_velocity_cluborientation",
            "TX_PESSIMISTIC_POSTRANKINGDECAY",
            "AthleticsCouncil_PostRankingDecay",
            33,
            2,
            1.9,
            97.0,
            "PostRankingDecay_ClubOrientation_reaction_velocity_Evt086"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_comment_depth_wt_087",
            "comment_depth_wt_certificationexam",
            "INDEX_COVERED_POSTRANKINGDECAY",
            "FinTechForum_PostRankingDecay",
            52,
            3,
            2.05,
            93.6,
            "PostRankingDecay_CertificationExam_comment_depth_wt_Evt087"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_pin_announcement_088",
            "pin_announcement_techsymposium",
            "WS_FANOUT_SHARD_POSTRANKINGDECAY",
            "EntrepreneurCell_PostRankingDecay",
            81,
            4,
            1.0,
            90.2,
            "PostRankingDecay_TechSymposium_pin_announcement_Evt088"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_stale_gravity_exp_089",
            "stale_gravity_exp_culturalfest",
            "BATCH_ASYNC_JOB_POSTRANKINGDECAY",
            "RoboticsSociety_PostRankingDecay",
            140,
            5,
            1.15,
            86.4,
            "PostRankingDecay_CulturalFest_stale_gravity_exp_Evt089"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_spam_dampener_090",
            "spam_dampener_sportsleague",
            "SANDBOX_WEBHOOK_POSTRANKINGDECAY",
            "DataScienceClub_PostRankingDecay",
            204,
            1,
            1.3,
            89.6,
            "PostRankingDecay_SportsLeague_spam_dampener_Evt090"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_reaction_velocity_091",
            "reaction_velocity_researchcolloquium",
            "PDF_RENDER_POOL_POSTRANKINGDECAY",
            "AthleticsCouncil_PostRankingDecay",
            268,
            2,
            1.45,
            84.6,
            "PostRankingDecay_ResearchColloquium_reaction_velocity_Evt091"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_comment_depth_wt_092",
            "comment_depth_wt_opensourceday",
            "TX_PESSIMISTIC_POSTRANKINGDECAY",
            "FinTechForum_PostRankingDecay",
            57,
            3,
            1.6,
            97.0,
            "PostRankingDecay_OpenSourceDay_comment_depth_wt_Evt092"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_pin_announcement_093",
            "pin_announcement_keynoteplenary",
            "INDEX_COVERED_POSTRANKINGDECAY",
            "EntrepreneurCell_PostRankingDecay",
            76,
            4,
            1.75,
            93.6,
            "PostRankingDecay_KeynotePlenary_pin_announcement_Evt093"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_stale_gravity_exp_094",
            "stale_gravity_exp_paneldebate",
            "WS_FANOUT_SHARD_POSTRANKINGDECAY",
            "RoboticsSociety_PostRankingDecay",
            105,
            5,
            1.9,
            90.2,
            "PostRankingDecay_PanelDebate_stale_gravity_exp_Evt094"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_spam_dampener_095",
            "spam_dampener_campushackathon",
            "BATCH_ASYNC_JOB_POSTRANKINGDECAY",
            "DataScienceClub_PostRankingDecay",
            164,
            1,
            2.05,
            86.4,
            "PostRankingDecay_CampusHackathon_spam_dampener_Evt095"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_reaction_velocity_096",
            "reaction_velocity_workshoplab",
            "SANDBOX_WEBHOOK_POSTRANKINGDECAY",
            "AthleticsCouncil_PostRankingDecay",
            228,
            2,
            1.0,
            89.6,
            "PostRankingDecay_WorkshopLab_reaction_velocity_Evt096"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_comment_depth_wt_097",
            "comment_depth_wt_careerexpo",
            "PDF_RENDER_POOL_POSTRANKINGDECAY",
            "FinTechForum_PostRankingDecay",
            292,
            3,
            1.15,
            84.6,
            "PostRankingDecay_CareerExpo_comment_depth_wt_Evt097"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_pin_announcement_098",
            "pin_announcement_alumnisummit",
            "TX_PESSIMISTIC_POSTRANKINGDECAY",
            "EntrepreneurCell_PostRankingDecay",
            81,
            4,
            1.3,
            97.0,
            "PostRankingDecay_AlumniSummit_pin_announcement_Evt098"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_stale_gravity_exp_099",
            "stale_gravity_exp_founderpitch",
            "INDEX_COVERED_POSTRANKINGDECAY",
            "RoboticsSociety_PostRankingDecay",
            100,
            5,
            1.45,
            93.6,
            "PostRankingDecay_FounderPitch_stale_gravity_exp_Evt099"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_spam_dampener_100",
            "spam_dampener_volunteerdrive",
            "WS_FANOUT_SHARD_POSTRANKINGDECAY",
            "DataScienceClub_PostRankingDecay",
            129,
            1,
            1.6,
            90.2,
            "PostRankingDecay_VolunteerDrive_spam_dampener_Evt100"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_reaction_velocity_101",
            "reaction_velocity_cluborientation",
            "BATCH_ASYNC_JOB_POSTRANKINGDECAY",
            "AthleticsCouncil_PostRankingDecay",
            188,
            2,
            1.75,
            86.4,
            "PostRankingDecay_ClubOrientation_reaction_velocity_Evt101"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_comment_depth_wt_102",
            "comment_depth_wt_certificationexam",
            "SANDBOX_WEBHOOK_POSTRANKINGDECAY",
            "FinTechForum_PostRankingDecay",
            252,
            3,
            1.9,
            89.6,
            "PostRankingDecay_CertificationExam_comment_depth_wt_Evt102"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_pin_announcement_103",
            "pin_announcement_techsymposium",
            "PDF_RENDER_POOL_POSTRANKINGDECAY",
            "EntrepreneurCell_PostRankingDecay",
            316,
            4,
            2.05,
            84.6,
            "PostRankingDecay_TechSymposium_pin_announcement_Evt103"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_stale_gravity_exp_104",
            "stale_gravity_exp_culturalfest",
            "TX_PESSIMISTIC_POSTRANKINGDECAY",
            "RoboticsSociety_PostRankingDecay",
            105,
            5,
            1.0,
            97.0,
            "PostRankingDecay_CulturalFest_stale_gravity_exp_Evt104"
        ));
        entries.add(new PostRankingDecayPolicyRule(
            "es_post_ranking_decay_spam_dampener_105",
            "spam_dampener_sportsleague",
            "INDEX_COVERED_POSTRANKINGDECAY",
            "DataScienceClub_PostRankingDecay",
            40,
            1,
            1.15,
            93.6,
            "PostRankingDecay_SportsLeague_spam_dampener_Evt105"
        ));
        return entries;
    }

    public double computePostRankingDecayReactionVelocitySlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for PostRankingDecay.reaction_velocity");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computePostRankingDecayCommentDepthWtSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for PostRankingDecay.comment_depth_wt");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computePostRankingDecayPinAnnouncementSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for PostRankingDecay.pin_announcement");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computePostRankingDecayStaleGravityExpSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for PostRankingDecay.stale_gravity_exp");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computePostRankingDecaySpamDampenerSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for PostRankingDecay.spam_dampener");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
