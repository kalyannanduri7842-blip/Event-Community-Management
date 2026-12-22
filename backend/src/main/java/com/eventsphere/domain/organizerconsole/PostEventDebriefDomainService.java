package com.eventsphere.domain.organizerconsole;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class PostEventDebriefDomainService {

    public record PostEventDebriefPolicyRule(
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

    public record PostEventDebriefAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<PostEventDebriefPolicyRule> violations
    ) {}

    private final Map<String, PostEventDebriefPolicyRule> policyCatalog = new LinkedHashMap<>();

    public PostEventDebriefDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<PostEventDebriefPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public PostEventDebriefAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<PostEventDebriefPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new PostEventDebriefAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<PostEventDebriefPolicyRule> loadStageAlphaPolicies() {
        List<PostEventDebriefPolicyRule> entries = new ArrayList<>(22);
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_feedback_sentiment_001",
            "feedback_sentiment_techsymposium",
            "INDEX_COVERED_POSTEVENTDEBRIEF",
            "RoboticsSociety_PostEventDebrief",
            44,
            2,
            1.15,
            96.0,
            "PostEventDebrief_TechSymposium_feedback_sentiment_Evt001"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_bottleneck_gate_002",
            "bottleneck_gate_culturalfest",
            "WS_FANOUT_SHARD_POSTEVENTDEBRIEF",
            "DataScienceClub_PostEventDebrief",
            73,
            3,
            1.3,
            92.6,
            "PostEventDebrief_CulturalFest_bottleneck_gate_Evt002"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_top_rated_talk_003",
            "top_rated_talk_sportsleague",
            "BATCH_ASYNC_JOB_POSTEVENTDEBRIEF",
            "AthleticsCouncil_PostEventDebrief",
            132,
            4,
            1.45,
            88.8,
            "PostEventDebrief_SportsLeague_top_rated_talk_Evt003"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_rebook_intent_pct_004",
            "rebook_intent_pct_researchcolloquium",
            "SANDBOX_WEBHOOK_POSTEVENTDEBRIEF",
            "FinTechForum_PostEventDebrief",
            196,
            5,
            1.6,
            84.8,
            "PostEventDebrief_ResearchColloquium_rebook_intent_pct_Evt004"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_action_followup_005",
            "action_followup_opensourceday",
            "PDF_RENDER_POOL_POSTEVENTDEBRIEF",
            "EntrepreneurCell_PostEventDebrief",
            260,
            1,
            1.75,
            79.8,
            "PostEventDebrief_OpenSourceDay_action_followup_Evt005"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_feedback_sentiment_006",
            "feedback_sentiment_keynoteplenary",
            "TX_PESSIMISTIC_POSTEVENTDEBRIEF",
            "RoboticsSociety_PostEventDebrief",
            49,
            2,
            1.9,
            97.0,
            "PostEventDebrief_KeynotePlenary_feedback_sentiment_Evt006"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_bottleneck_gate_007",
            "bottleneck_gate_paneldebate",
            "INDEX_COVERED_POSTEVENTDEBRIEF",
            "DataScienceClub_PostEventDebrief",
            68,
            3,
            2.05,
            96.0,
            "PostEventDebrief_PanelDebate_bottleneck_gate_Evt007"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_top_rated_talk_008",
            "top_rated_talk_campushackathon",
            "WS_FANOUT_SHARD_POSTEVENTDEBRIEF",
            "AthleticsCouncil_PostEventDebrief",
            97,
            4,
            1.0,
            92.6,
            "PostEventDebrief_CampusHackathon_top_rated_talk_Evt008"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_rebook_intent_pct_009",
            "rebook_intent_pct_workshoplab",
            "BATCH_ASYNC_JOB_POSTEVENTDEBRIEF",
            "FinTechForum_PostEventDebrief",
            156,
            5,
            1.15,
            88.8,
            "PostEventDebrief_WorkshopLab_rebook_intent_pct_Evt009"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_action_followup_010",
            "action_followup_careerexpo",
            "SANDBOX_WEBHOOK_POSTEVENTDEBRIEF",
            "EntrepreneurCell_PostEventDebrief",
            220,
            1,
            1.3,
            84.8,
            "PostEventDebrief_CareerExpo_action_followup_Evt010"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_feedback_sentiment_011",
            "feedback_sentiment_alumnisummit",
            "PDF_RENDER_POOL_POSTEVENTDEBRIEF",
            "RoboticsSociety_PostEventDebrief",
            284,
            2,
            1.45,
            79.8,
            "PostEventDebrief_AlumniSummit_feedback_sentiment_Evt011"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_bottleneck_gate_012",
            "bottleneck_gate_founderpitch",
            "TX_PESSIMISTIC_POSTEVENTDEBRIEF",
            "DataScienceClub_PostEventDebrief",
            73,
            3,
            1.6,
            97.0,
            "PostEventDebrief_FounderPitch_bottleneck_gate_Evt012"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_top_rated_talk_013",
            "top_rated_talk_volunteerdrive",
            "INDEX_COVERED_POSTEVENTDEBRIEF",
            "AthleticsCouncil_PostEventDebrief",
            92,
            4,
            1.75,
            96.0,
            "PostEventDebrief_VolunteerDrive_top_rated_talk_Evt013"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_rebook_intent_pct_014",
            "rebook_intent_pct_cluborientation",
            "WS_FANOUT_SHARD_POSTEVENTDEBRIEF",
            "FinTechForum_PostEventDebrief",
            121,
            5,
            1.9,
            92.6,
            "PostEventDebrief_ClubOrientation_rebook_intent_pct_Evt014"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_action_followup_015",
            "action_followup_certificationexam",
            "BATCH_ASYNC_JOB_POSTEVENTDEBRIEF",
            "EntrepreneurCell_PostEventDebrief",
            180,
            1,
            2.05,
            88.8,
            "PostEventDebrief_CertificationExam_action_followup_Evt015"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_feedback_sentiment_016",
            "feedback_sentiment_techsymposium",
            "SANDBOX_WEBHOOK_POSTEVENTDEBRIEF",
            "RoboticsSociety_PostEventDebrief",
            244,
            2,
            1.0,
            84.8,
            "PostEventDebrief_TechSymposium_feedback_sentiment_Evt016"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_bottleneck_gate_017",
            "bottleneck_gate_culturalfest",
            "PDF_RENDER_POOL_POSTEVENTDEBRIEF",
            "DataScienceClub_PostEventDebrief",
            308,
            3,
            1.15,
            79.8,
            "PostEventDebrief_CulturalFest_bottleneck_gate_Evt017"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_top_rated_talk_018",
            "top_rated_talk_sportsleague",
            "TX_PESSIMISTIC_POSTEVENTDEBRIEF",
            "AthleticsCouncil_PostEventDebrief",
            97,
            4,
            1.3,
            97.0,
            "PostEventDebrief_SportsLeague_top_rated_talk_Evt018"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_rebook_intent_pct_019",
            "rebook_intent_pct_researchcolloquium",
            "INDEX_COVERED_POSTEVENTDEBRIEF",
            "FinTechForum_PostEventDebrief",
            116,
            5,
            1.45,
            96.0,
            "PostEventDebrief_ResearchColloquium_rebook_intent_pct_Evt019"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_action_followup_020",
            "action_followup_opensourceday",
            "WS_FANOUT_SHARD_POSTEVENTDEBRIEF",
            "EntrepreneurCell_PostEventDebrief",
            145,
            1,
            1.6,
            92.6,
            "PostEventDebrief_OpenSourceDay_action_followup_Evt020"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_feedback_sentiment_021",
            "feedback_sentiment_keynoteplenary",
            "BATCH_ASYNC_JOB_POSTEVENTDEBRIEF",
            "RoboticsSociety_PostEventDebrief",
            120,
            2,
            1.75,
            88.8,
            "PostEventDebrief_KeynotePlenary_feedback_sentiment_Evt021"
        ));
        return entries;
    }

    private static List<PostEventDebriefPolicyRule> loadStageBetaPolicies() {
        List<PostEventDebriefPolicyRule> entries = new ArrayList<>(22);
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_bottleneck_gate_022",
            "bottleneck_gate_researchcolloquium",
            "PDF_RENDER_POOL_POSTEVENTDEBRIEF",
            "DesignCollective_PostEventDebrief",
            244,
            3,
            1.9,
            81.0,
            "PostEventDebrief_ResearchColloquium_bottleneck_gate_Evt022"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_top_rated_talk_023",
            "top_rated_talk_opensourceday",
            "TX_PESSIMISTIC_POSTEVENTDEBRIEF",
            "CloudNativeChapter_PostEventDebrief",
            33,
            4,
            2.05,
            93.5,
            "PostEventDebrief_OpenSourceDay_top_rated_talk_Evt023"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_rebook_intent_pct_024",
            "rebook_intent_pct_keynoteplenary",
            "INDEX_COVERED_POSTEVENTDEBRIEF",
            "EngineeringGuild_PostEventDebrief",
            52,
            5,
            1.0,
            97.0,
            "PostEventDebrief_KeynotePlenary_rebook_intent_pct_Evt024"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_action_followup_025",
            "action_followup_paneldebate",
            "WS_FANOUT_SHARD_POSTEVENTDEBRIEF",
            "CyberDefenseLab_PostEventDebrief",
            81,
            1,
            1.15,
            93.8,
            "PostEventDebrief_PanelDebate_action_followup_Evt025"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_feedback_sentiment_026",
            "feedback_sentiment_campushackathon",
            "BATCH_ASYNC_JOB_POSTEVENTDEBRIEF",
            "DebateUnion_PostEventDebrief",
            140,
            2,
            1.3,
            90.0,
            "PostEventDebrief_CampusHackathon_feedback_sentiment_Evt026"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_bottleneck_gate_027",
            "bottleneck_gate_workshoplab",
            "SANDBOX_WEBHOOK_POSTEVENTDEBRIEF",
            "DesignCollective_PostEventDebrief",
            204,
            3,
            1.45,
            86.0,
            "PostEventDebrief_WorkshopLab_bottleneck_gate_Evt027"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_top_rated_talk_028",
            "top_rated_talk_careerexpo",
            "PDF_RENDER_POOL_POSTEVENTDEBRIEF",
            "CloudNativeChapter_PostEventDebrief",
            268,
            4,
            1.6,
            81.0,
            "PostEventDebrief_CareerExpo_top_rated_talk_Evt028"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_rebook_intent_pct_029",
            "rebook_intent_pct_alumnisummit",
            "TX_PESSIMISTIC_POSTEVENTDEBRIEF",
            "EngineeringGuild_PostEventDebrief",
            57,
            5,
            1.75,
            93.5,
            "PostEventDebrief_AlumniSummit_rebook_intent_pct_Evt029"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_action_followup_030",
            "action_followup_founderpitch",
            "INDEX_COVERED_POSTEVENTDEBRIEF",
            "CyberDefenseLab_PostEventDebrief",
            76,
            1,
            1.9,
            97.0,
            "PostEventDebrief_FounderPitch_action_followup_Evt030"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_feedback_sentiment_031",
            "feedback_sentiment_volunteerdrive",
            "WS_FANOUT_SHARD_POSTEVENTDEBRIEF",
            "DebateUnion_PostEventDebrief",
            105,
            2,
            2.05,
            93.8,
            "PostEventDebrief_VolunteerDrive_feedback_sentiment_Evt031"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_bottleneck_gate_032",
            "bottleneck_gate_cluborientation",
            "BATCH_ASYNC_JOB_POSTEVENTDEBRIEF",
            "DesignCollective_PostEventDebrief",
            164,
            3,
            1.0,
            90.0,
            "PostEventDebrief_ClubOrientation_bottleneck_gate_Evt032"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_top_rated_talk_033",
            "top_rated_talk_certificationexam",
            "SANDBOX_WEBHOOK_POSTEVENTDEBRIEF",
            "CloudNativeChapter_PostEventDebrief",
            228,
            4,
            1.15,
            86.0,
            "PostEventDebrief_CertificationExam_top_rated_talk_Evt033"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_rebook_intent_pct_034",
            "rebook_intent_pct_techsymposium",
            "PDF_RENDER_POOL_POSTEVENTDEBRIEF",
            "EngineeringGuild_PostEventDebrief",
            292,
            5,
            1.3,
            81.0,
            "PostEventDebrief_TechSymposium_rebook_intent_pct_Evt034"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_action_followup_035",
            "action_followup_culturalfest",
            "TX_PESSIMISTIC_POSTEVENTDEBRIEF",
            "CyberDefenseLab_PostEventDebrief",
            81,
            1,
            1.45,
            93.5,
            "PostEventDebrief_CulturalFest_action_followup_Evt035"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_feedback_sentiment_036",
            "feedback_sentiment_sportsleague",
            "INDEX_COVERED_POSTEVENTDEBRIEF",
            "DebateUnion_PostEventDebrief",
            100,
            2,
            1.6,
            97.0,
            "PostEventDebrief_SportsLeague_feedback_sentiment_Evt036"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_bottleneck_gate_037",
            "bottleneck_gate_researchcolloquium",
            "WS_FANOUT_SHARD_POSTEVENTDEBRIEF",
            "DesignCollective_PostEventDebrief",
            129,
            3,
            1.75,
            93.8,
            "PostEventDebrief_ResearchColloquium_bottleneck_gate_Evt037"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_top_rated_talk_038",
            "top_rated_talk_opensourceday",
            "BATCH_ASYNC_JOB_POSTEVENTDEBRIEF",
            "CloudNativeChapter_PostEventDebrief",
            188,
            4,
            1.9,
            90.0,
            "PostEventDebrief_OpenSourceDay_top_rated_talk_Evt038"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_rebook_intent_pct_039",
            "rebook_intent_pct_keynoteplenary",
            "SANDBOX_WEBHOOK_POSTEVENTDEBRIEF",
            "EngineeringGuild_PostEventDebrief",
            252,
            5,
            2.05,
            86.0,
            "PostEventDebrief_KeynotePlenary_rebook_intent_pct_Evt039"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_action_followup_040",
            "action_followup_paneldebate",
            "PDF_RENDER_POOL_POSTEVENTDEBRIEF",
            "CyberDefenseLab_PostEventDebrief",
            316,
            1,
            1.0,
            81.0,
            "PostEventDebrief_PanelDebate_action_followup_Evt040"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_feedback_sentiment_041",
            "feedback_sentiment_campushackathon",
            "TX_PESSIMISTIC_POSTEVENTDEBRIEF",
            "DebateUnion_PostEventDebrief",
            105,
            2,
            1.15,
            93.5,
            "PostEventDebrief_CampusHackathon_feedback_sentiment_Evt041"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_bottleneck_gate_042",
            "bottleneck_gate_workshoplab",
            "INDEX_COVERED_POSTEVENTDEBRIEF",
            "DesignCollective_PostEventDebrief",
            40,
            3,
            1.3,
            97.0,
            "PostEventDebrief_WorkshopLab_bottleneck_gate_Evt042"
        ));
        return entries;
    }

    private static List<PostEventDebriefPolicyRule> loadStageGammaPolicies() {
        List<PostEventDebriefPolicyRule> entries = new ArrayList<>(22);
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_top_rated_talk_043",
            "top_rated_talk_paneldebate",
            "BATCH_ASYNC_JOB_POSTEVENTDEBRIEF",
            "FinTechForum_PostEventDebrief",
            124,
            4,
            1.45,
            91.2,
            "PostEventDebrief_PanelDebate_top_rated_talk_Evt043"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_rebook_intent_pct_044",
            "rebook_intent_pct_campushackathon",
            "SANDBOX_WEBHOOK_POSTEVENTDEBRIEF",
            "EntrepreneurCell_PostEventDebrief",
            188,
            5,
            1.6,
            87.2,
            "PostEventDebrief_CampusHackathon_rebook_intent_pct_Evt044"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_action_followup_045",
            "action_followup_workshoplab",
            "PDF_RENDER_POOL_POSTEVENTDEBRIEF",
            "RoboticsSociety_PostEventDebrief",
            252,
            1,
            1.75,
            82.2,
            "PostEventDebrief_WorkshopLab_action_followup_Evt045"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_feedback_sentiment_046",
            "feedback_sentiment_careerexpo",
            "TX_PESSIMISTIC_POSTEVENTDEBRIEF",
            "DataScienceClub_PostEventDebrief",
            41,
            2,
            1.9,
            94.7,
            "PostEventDebrief_CareerExpo_feedback_sentiment_Evt046"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_bottleneck_gate_047",
            "bottleneck_gate_alumnisummit",
            "INDEX_COVERED_POSTEVENTDEBRIEF",
            "AthleticsCouncil_PostEventDebrief",
            60,
            3,
            2.05,
            91.2,
            "PostEventDebrief_AlumniSummit_bottleneck_gate_Evt047"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_top_rated_talk_048",
            "top_rated_talk_founderpitch",
            "WS_FANOUT_SHARD_POSTEVENTDEBRIEF",
            "FinTechForum_PostEventDebrief",
            89,
            4,
            1.0,
            95.0,
            "PostEventDebrief_FounderPitch_top_rated_talk_Evt048"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_rebook_intent_pct_049",
            "rebook_intent_pct_volunteerdrive",
            "BATCH_ASYNC_JOB_POSTEVENTDEBRIEF",
            "EntrepreneurCell_PostEventDebrief",
            148,
            5,
            1.15,
            91.2,
            "PostEventDebrief_VolunteerDrive_rebook_intent_pct_Evt049"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_action_followup_050",
            "action_followup_cluborientation",
            "SANDBOX_WEBHOOK_POSTEVENTDEBRIEF",
            "RoboticsSociety_PostEventDebrief",
            212,
            1,
            1.3,
            87.2,
            "PostEventDebrief_ClubOrientation_action_followup_Evt050"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_feedback_sentiment_051",
            "feedback_sentiment_certificationexam",
            "PDF_RENDER_POOL_POSTEVENTDEBRIEF",
            "DataScienceClub_PostEventDebrief",
            276,
            2,
            1.45,
            82.2,
            "PostEventDebrief_CertificationExam_feedback_sentiment_Evt051"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_bottleneck_gate_052",
            "bottleneck_gate_techsymposium",
            "TX_PESSIMISTIC_POSTEVENTDEBRIEF",
            "AthleticsCouncil_PostEventDebrief",
            65,
            3,
            1.6,
            94.7,
            "PostEventDebrief_TechSymposium_bottleneck_gate_Evt052"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_top_rated_talk_053",
            "top_rated_talk_culturalfest",
            "INDEX_COVERED_POSTEVENTDEBRIEF",
            "FinTechForum_PostEventDebrief",
            84,
            4,
            1.75,
            91.2,
            "PostEventDebrief_CulturalFest_top_rated_talk_Evt053"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_rebook_intent_pct_054",
            "rebook_intent_pct_sportsleague",
            "WS_FANOUT_SHARD_POSTEVENTDEBRIEF",
            "EntrepreneurCell_PostEventDebrief",
            113,
            5,
            1.9,
            95.0,
            "PostEventDebrief_SportsLeague_rebook_intent_pct_Evt054"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_action_followup_055",
            "action_followup_researchcolloquium",
            "BATCH_ASYNC_JOB_POSTEVENTDEBRIEF",
            "RoboticsSociety_PostEventDebrief",
            172,
            1,
            2.05,
            91.2,
            "PostEventDebrief_ResearchColloquium_action_followup_Evt055"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_feedback_sentiment_056",
            "feedback_sentiment_opensourceday",
            "SANDBOX_WEBHOOK_POSTEVENTDEBRIEF",
            "DataScienceClub_PostEventDebrief",
            236,
            2,
            1.0,
            87.2,
            "PostEventDebrief_OpenSourceDay_feedback_sentiment_Evt056"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_bottleneck_gate_057",
            "bottleneck_gate_keynoteplenary",
            "PDF_RENDER_POOL_POSTEVENTDEBRIEF",
            "AthleticsCouncil_PostEventDebrief",
            300,
            3,
            1.15,
            82.2,
            "PostEventDebrief_KeynotePlenary_bottleneck_gate_Evt057"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_top_rated_talk_058",
            "top_rated_talk_paneldebate",
            "TX_PESSIMISTIC_POSTEVENTDEBRIEF",
            "FinTechForum_PostEventDebrief",
            89,
            4,
            1.3,
            94.7,
            "PostEventDebrief_PanelDebate_top_rated_talk_Evt058"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_rebook_intent_pct_059",
            "rebook_intent_pct_campushackathon",
            "INDEX_COVERED_POSTEVENTDEBRIEF",
            "EntrepreneurCell_PostEventDebrief",
            108,
            5,
            1.45,
            91.2,
            "PostEventDebrief_CampusHackathon_rebook_intent_pct_Evt059"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_action_followup_060",
            "action_followup_workshoplab",
            "WS_FANOUT_SHARD_POSTEVENTDEBRIEF",
            "RoboticsSociety_PostEventDebrief",
            137,
            1,
            1.6,
            95.0,
            "PostEventDebrief_WorkshopLab_action_followup_Evt060"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_feedback_sentiment_061",
            "feedback_sentiment_careerexpo",
            "BATCH_ASYNC_JOB_POSTEVENTDEBRIEF",
            "DataScienceClub_PostEventDebrief",
            196,
            2,
            1.75,
            91.2,
            "PostEventDebrief_CareerExpo_feedback_sentiment_Evt061"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_bottleneck_gate_062",
            "bottleneck_gate_alumnisummit",
            "SANDBOX_WEBHOOK_POSTEVENTDEBRIEF",
            "AthleticsCouncil_PostEventDebrief",
            260,
            3,
            1.9,
            87.2,
            "PostEventDebrief_AlumniSummit_bottleneck_gate_Evt062"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_top_rated_talk_063",
            "top_rated_talk_founderpitch",
            "PDF_RENDER_POOL_POSTEVENTDEBRIEF",
            "FinTechForum_PostEventDebrief",
            240,
            4,
            2.05,
            82.2,
            "PostEventDebrief_FounderPitch_top_rated_talk_Evt063"
        ));
        return entries;
    }

    private static List<PostEventDebriefPolicyRule> loadStageDeltaPolicies() {
        List<PostEventDebriefPolicyRule> entries = new ArrayList<>(22);
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_rebook_intent_pct_064",
            "rebook_intent_pct_careerexpo",
            "INDEX_COVERED_POSTEVENTDEBRIEF",
            "CyberDefenseLab_PostEventDebrief",
            44,
            5,
            1.0,
            92.4,
            "PostEventDebrief_CareerExpo_rebook_intent_pct_Evt064"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_action_followup_065",
            "action_followup_alumnisummit",
            "WS_FANOUT_SHARD_POSTEVENTDEBRIEF",
            "DebateUnion_PostEventDebrief",
            73,
            1,
            1.15,
            89.0,
            "PostEventDebrief_AlumniSummit_action_followup_Evt065"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_feedback_sentiment_066",
            "feedback_sentiment_founderpitch",
            "BATCH_ASYNC_JOB_POSTEVENTDEBRIEF",
            "DesignCollective_PostEventDebrief",
            132,
            2,
            1.3,
            92.4,
            "PostEventDebrief_FounderPitch_feedback_sentiment_Evt066"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_bottleneck_gate_067",
            "bottleneck_gate_volunteerdrive",
            "SANDBOX_WEBHOOK_POSTEVENTDEBRIEF",
            "CloudNativeChapter_PostEventDebrief",
            196,
            3,
            1.45,
            88.4,
            "PostEventDebrief_VolunteerDrive_bottleneck_gate_Evt067"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_top_rated_talk_068",
            "top_rated_talk_cluborientation",
            "PDF_RENDER_POOL_POSTEVENTDEBRIEF",
            "EngineeringGuild_PostEventDebrief",
            260,
            4,
            1.6,
            83.4,
            "PostEventDebrief_ClubOrientation_top_rated_talk_Evt068"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_rebook_intent_pct_069",
            "rebook_intent_pct_certificationexam",
            "TX_PESSIMISTIC_POSTEVENTDEBRIEF",
            "CyberDefenseLab_PostEventDebrief",
            49,
            5,
            1.75,
            95.9,
            "PostEventDebrief_CertificationExam_rebook_intent_pct_Evt069"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_action_followup_070",
            "action_followup_techsymposium",
            "INDEX_COVERED_POSTEVENTDEBRIEF",
            "DebateUnion_PostEventDebrief",
            68,
            1,
            1.9,
            92.4,
            "PostEventDebrief_TechSymposium_action_followup_Evt070"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_feedback_sentiment_071",
            "feedback_sentiment_culturalfest",
            "WS_FANOUT_SHARD_POSTEVENTDEBRIEF",
            "DesignCollective_PostEventDebrief",
            97,
            2,
            2.05,
            89.0,
            "PostEventDebrief_CulturalFest_feedback_sentiment_Evt071"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_bottleneck_gate_072",
            "bottleneck_gate_sportsleague",
            "BATCH_ASYNC_JOB_POSTEVENTDEBRIEF",
            "CloudNativeChapter_PostEventDebrief",
            156,
            3,
            1.0,
            92.4,
            "PostEventDebrief_SportsLeague_bottleneck_gate_Evt072"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_top_rated_talk_073",
            "top_rated_talk_researchcolloquium",
            "SANDBOX_WEBHOOK_POSTEVENTDEBRIEF",
            "EngineeringGuild_PostEventDebrief",
            220,
            4,
            1.15,
            88.4,
            "PostEventDebrief_ResearchColloquium_top_rated_talk_Evt073"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_rebook_intent_pct_074",
            "rebook_intent_pct_opensourceday",
            "PDF_RENDER_POOL_POSTEVENTDEBRIEF",
            "CyberDefenseLab_PostEventDebrief",
            284,
            5,
            1.3,
            83.4,
            "PostEventDebrief_OpenSourceDay_rebook_intent_pct_Evt074"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_action_followup_075",
            "action_followup_keynoteplenary",
            "TX_PESSIMISTIC_POSTEVENTDEBRIEF",
            "DebateUnion_PostEventDebrief",
            73,
            1,
            1.45,
            95.9,
            "PostEventDebrief_KeynotePlenary_action_followup_Evt075"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_feedback_sentiment_076",
            "feedback_sentiment_paneldebate",
            "INDEX_COVERED_POSTEVENTDEBRIEF",
            "DesignCollective_PostEventDebrief",
            92,
            2,
            1.6,
            92.4,
            "PostEventDebrief_PanelDebate_feedback_sentiment_Evt076"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_bottleneck_gate_077",
            "bottleneck_gate_campushackathon",
            "WS_FANOUT_SHARD_POSTEVENTDEBRIEF",
            "CloudNativeChapter_PostEventDebrief",
            121,
            3,
            1.75,
            89.0,
            "PostEventDebrief_CampusHackathon_bottleneck_gate_Evt077"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_top_rated_talk_078",
            "top_rated_talk_workshoplab",
            "BATCH_ASYNC_JOB_POSTEVENTDEBRIEF",
            "EngineeringGuild_PostEventDebrief",
            180,
            4,
            1.9,
            92.4,
            "PostEventDebrief_WorkshopLab_top_rated_talk_Evt078"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_rebook_intent_pct_079",
            "rebook_intent_pct_careerexpo",
            "SANDBOX_WEBHOOK_POSTEVENTDEBRIEF",
            "CyberDefenseLab_PostEventDebrief",
            244,
            5,
            2.05,
            88.4,
            "PostEventDebrief_CareerExpo_rebook_intent_pct_Evt079"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_action_followup_080",
            "action_followup_alumnisummit",
            "PDF_RENDER_POOL_POSTEVENTDEBRIEF",
            "DebateUnion_PostEventDebrief",
            308,
            1,
            1.0,
            83.4,
            "PostEventDebrief_AlumniSummit_action_followup_Evt080"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_feedback_sentiment_081",
            "feedback_sentiment_founderpitch",
            "TX_PESSIMISTIC_POSTEVENTDEBRIEF",
            "DesignCollective_PostEventDebrief",
            97,
            2,
            1.15,
            95.9,
            "PostEventDebrief_FounderPitch_feedback_sentiment_Evt081"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_bottleneck_gate_082",
            "bottleneck_gate_volunteerdrive",
            "INDEX_COVERED_POSTEVENTDEBRIEF",
            "CloudNativeChapter_PostEventDebrief",
            116,
            3,
            1.3,
            92.4,
            "PostEventDebrief_VolunteerDrive_bottleneck_gate_Evt082"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_top_rated_talk_083",
            "top_rated_talk_cluborientation",
            "WS_FANOUT_SHARD_POSTEVENTDEBRIEF",
            "EngineeringGuild_PostEventDebrief",
            145,
            4,
            1.45,
            89.0,
            "PostEventDebrief_ClubOrientation_top_rated_talk_Evt083"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_rebook_intent_pct_084",
            "rebook_intent_pct_certificationexam",
            "BATCH_ASYNC_JOB_POSTEVENTDEBRIEF",
            "CyberDefenseLab_PostEventDebrief",
            120,
            5,
            1.6,
            92.4,
            "PostEventDebrief_CertificationExam_rebook_intent_pct_Evt084"
        ));
        return entries;
    }

    private static List<PostEventDebriefPolicyRule> loadStageEpsilonPolicies() {
        List<PostEventDebriefPolicyRule> entries = new ArrayList<>(22);
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_action_followup_085",
            "action_followup_volunteerdrive",
            "PDF_RENDER_POOL_POSTEVENTDEBRIEF",
            "DataScienceClub_PostEventDebrief",
            244,
            1,
            1.75,
            84.6,
            "PostEventDebrief_VolunteerDrive_action_followup_Evt085"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_feedback_sentiment_086",
            "feedback_sentiment_cluborientation",
            "TX_PESSIMISTIC_POSTEVENTDEBRIEF",
            "AthleticsCouncil_PostEventDebrief",
            33,
            2,
            1.9,
            97.0,
            "PostEventDebrief_ClubOrientation_feedback_sentiment_Evt086"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_bottleneck_gate_087",
            "bottleneck_gate_certificationexam",
            "INDEX_COVERED_POSTEVENTDEBRIEF",
            "FinTechForum_PostEventDebrief",
            52,
            3,
            2.05,
            93.6,
            "PostEventDebrief_CertificationExam_bottleneck_gate_Evt087"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_top_rated_talk_088",
            "top_rated_talk_techsymposium",
            "WS_FANOUT_SHARD_POSTEVENTDEBRIEF",
            "EntrepreneurCell_PostEventDebrief",
            81,
            4,
            1.0,
            90.2,
            "PostEventDebrief_TechSymposium_top_rated_talk_Evt088"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_rebook_intent_pct_089",
            "rebook_intent_pct_culturalfest",
            "BATCH_ASYNC_JOB_POSTEVENTDEBRIEF",
            "RoboticsSociety_PostEventDebrief",
            140,
            5,
            1.15,
            86.4,
            "PostEventDebrief_CulturalFest_rebook_intent_pct_Evt089"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_action_followup_090",
            "action_followup_sportsleague",
            "SANDBOX_WEBHOOK_POSTEVENTDEBRIEF",
            "DataScienceClub_PostEventDebrief",
            204,
            1,
            1.3,
            89.6,
            "PostEventDebrief_SportsLeague_action_followup_Evt090"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_feedback_sentiment_091",
            "feedback_sentiment_researchcolloquium",
            "PDF_RENDER_POOL_POSTEVENTDEBRIEF",
            "AthleticsCouncil_PostEventDebrief",
            268,
            2,
            1.45,
            84.6,
            "PostEventDebrief_ResearchColloquium_feedback_sentiment_Evt091"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_bottleneck_gate_092",
            "bottleneck_gate_opensourceday",
            "TX_PESSIMISTIC_POSTEVENTDEBRIEF",
            "FinTechForum_PostEventDebrief",
            57,
            3,
            1.6,
            97.0,
            "PostEventDebrief_OpenSourceDay_bottleneck_gate_Evt092"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_top_rated_talk_093",
            "top_rated_talk_keynoteplenary",
            "INDEX_COVERED_POSTEVENTDEBRIEF",
            "EntrepreneurCell_PostEventDebrief",
            76,
            4,
            1.75,
            93.6,
            "PostEventDebrief_KeynotePlenary_top_rated_talk_Evt093"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_rebook_intent_pct_094",
            "rebook_intent_pct_paneldebate",
            "WS_FANOUT_SHARD_POSTEVENTDEBRIEF",
            "RoboticsSociety_PostEventDebrief",
            105,
            5,
            1.9,
            90.2,
            "PostEventDebrief_PanelDebate_rebook_intent_pct_Evt094"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_action_followup_095",
            "action_followup_campushackathon",
            "BATCH_ASYNC_JOB_POSTEVENTDEBRIEF",
            "DataScienceClub_PostEventDebrief",
            164,
            1,
            2.05,
            86.4,
            "PostEventDebrief_CampusHackathon_action_followup_Evt095"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_feedback_sentiment_096",
            "feedback_sentiment_workshoplab",
            "SANDBOX_WEBHOOK_POSTEVENTDEBRIEF",
            "AthleticsCouncil_PostEventDebrief",
            228,
            2,
            1.0,
            89.6,
            "PostEventDebrief_WorkshopLab_feedback_sentiment_Evt096"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_bottleneck_gate_097",
            "bottleneck_gate_careerexpo",
            "PDF_RENDER_POOL_POSTEVENTDEBRIEF",
            "FinTechForum_PostEventDebrief",
            292,
            3,
            1.15,
            84.6,
            "PostEventDebrief_CareerExpo_bottleneck_gate_Evt097"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_top_rated_talk_098",
            "top_rated_talk_alumnisummit",
            "TX_PESSIMISTIC_POSTEVENTDEBRIEF",
            "EntrepreneurCell_PostEventDebrief",
            81,
            4,
            1.3,
            97.0,
            "PostEventDebrief_AlumniSummit_top_rated_talk_Evt098"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_rebook_intent_pct_099",
            "rebook_intent_pct_founderpitch",
            "INDEX_COVERED_POSTEVENTDEBRIEF",
            "RoboticsSociety_PostEventDebrief",
            100,
            5,
            1.45,
            93.6,
            "PostEventDebrief_FounderPitch_rebook_intent_pct_Evt099"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_action_followup_100",
            "action_followup_volunteerdrive",
            "WS_FANOUT_SHARD_POSTEVENTDEBRIEF",
            "DataScienceClub_PostEventDebrief",
            129,
            1,
            1.6,
            90.2,
            "PostEventDebrief_VolunteerDrive_action_followup_Evt100"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_feedback_sentiment_101",
            "feedback_sentiment_cluborientation",
            "BATCH_ASYNC_JOB_POSTEVENTDEBRIEF",
            "AthleticsCouncil_PostEventDebrief",
            188,
            2,
            1.75,
            86.4,
            "PostEventDebrief_ClubOrientation_feedback_sentiment_Evt101"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_bottleneck_gate_102",
            "bottleneck_gate_certificationexam",
            "SANDBOX_WEBHOOK_POSTEVENTDEBRIEF",
            "FinTechForum_PostEventDebrief",
            252,
            3,
            1.9,
            89.6,
            "PostEventDebrief_CertificationExam_bottleneck_gate_Evt102"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_top_rated_talk_103",
            "top_rated_talk_techsymposium",
            "PDF_RENDER_POOL_POSTEVENTDEBRIEF",
            "EntrepreneurCell_PostEventDebrief",
            316,
            4,
            2.05,
            84.6,
            "PostEventDebrief_TechSymposium_top_rated_talk_Evt103"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_rebook_intent_pct_104",
            "rebook_intent_pct_culturalfest",
            "TX_PESSIMISTIC_POSTEVENTDEBRIEF",
            "RoboticsSociety_PostEventDebrief",
            105,
            5,
            1.0,
            97.0,
            "PostEventDebrief_CulturalFest_rebook_intent_pct_Evt104"
        ));
        entries.add(new PostEventDebriefPolicyRule(
            "es_post_event_debrief_action_followup_105",
            "action_followup_sportsleague",
            "INDEX_COVERED_POSTEVENTDEBRIEF",
            "DataScienceClub_PostEventDebrief",
            40,
            1,
            1.15,
            93.6,
            "PostEventDebrief_SportsLeague_action_followup_Evt105"
        ));
        return entries;
    }

    public double computePostEventDebriefFeedbackSentimentSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for PostEventDebrief.feedback_sentiment");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computePostEventDebriefBottleneckGateSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for PostEventDebrief.bottleneck_gate");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computePostEventDebriefTopRatedTalkSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for PostEventDebrief.top_rated_talk");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computePostEventDebriefRebookIntentPctSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for PostEventDebrief.rebook_intent_pct");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computePostEventDebriefActionFollowupSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for PostEventDebrief.action_followup");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
