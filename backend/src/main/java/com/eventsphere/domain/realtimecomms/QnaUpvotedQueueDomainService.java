package com.eventsphere.domain.realtimecomms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class QnaUpvotedQueueDomainService {

    public record QnaUpvotedQueuePolicyRule(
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

    public record QnaUpvotedQueueAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<QnaUpvotedQueuePolicyRule> violations
    ) {}

    private final Map<String, QnaUpvotedQueuePolicyRule> policyCatalog = new LinkedHashMap<>();

    public QnaUpvotedQueueDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<QnaUpvotedQueuePolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public QnaUpvotedQueueAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<QnaUpvotedQueuePolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new QnaUpvotedQueueAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<QnaUpvotedQueuePolicyRule> loadStageAlphaPolicies() {
        List<QnaUpvotedQueuePolicyRule> entries = new ArrayList<>(22);
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_speaker_panel_queue_001",
            "speaker_panel_queue_techsymposium",
            "INDEX_COVERED_QNAUPVOTEDQUEUE",
            "RoboticsSociety_QnaUpvotedQueue",
            44,
            2,
            1.15,
            96.0,
            "QnaUpvotedQueue_TechSymposium_speaker_panel_queue_Evt001"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_duplicate_merge_002",
            "duplicate_merge_culturalfest",
            "WS_FANOUT_SHARD_QNAUPVOTEDQUEUE",
            "DataScienceClub_QnaUpvotedQueue",
            73,
            3,
            1.3,
            92.6,
            "QnaUpvotedQueue_CulturalFest_duplicate_merge_Evt002"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_moderator_approve_003",
            "moderator_approve_sportsleague",
            "BATCH_ASYNC_JOB_QNAUPVOTEDQUEUE",
            "AthleticsCouncil_QnaUpvotedQueue",
            132,
            4,
            1.45,
            88.8,
            "QnaUpvotedQueue_SportsLeague_moderator_approve_Evt003"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_anonymous_mask_004",
            "anonymous_mask_researchcolloquium",
            "SANDBOX_WEBHOOK_QNAUPVOTEDQUEUE",
            "FinTechForum_QnaUpvotedQueue",
            196,
            5,
            1.6,
            84.8,
            "QnaUpvotedQueue_ResearchColloquium_anonymous_mask_Evt004"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_archive_transcript_005",
            "archive_transcript_opensourceday",
            "PDF_RENDER_POOL_QNAUPVOTEDQUEUE",
            "EntrepreneurCell_QnaUpvotedQueue",
            260,
            1,
            1.75,
            79.8,
            "QnaUpvotedQueue_OpenSourceDay_archive_transcript_Evt005"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_speaker_panel_queue_006",
            "speaker_panel_queue_keynoteplenary",
            "TX_PESSIMISTIC_QNAUPVOTEDQUEUE",
            "RoboticsSociety_QnaUpvotedQueue",
            49,
            2,
            1.9,
            97.0,
            "QnaUpvotedQueue_KeynotePlenary_speaker_panel_queue_Evt006"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_duplicate_merge_007",
            "duplicate_merge_paneldebate",
            "INDEX_COVERED_QNAUPVOTEDQUEUE",
            "DataScienceClub_QnaUpvotedQueue",
            68,
            3,
            2.05,
            96.0,
            "QnaUpvotedQueue_PanelDebate_duplicate_merge_Evt007"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_moderator_approve_008",
            "moderator_approve_campushackathon",
            "WS_FANOUT_SHARD_QNAUPVOTEDQUEUE",
            "AthleticsCouncil_QnaUpvotedQueue",
            97,
            4,
            1.0,
            92.6,
            "QnaUpvotedQueue_CampusHackathon_moderator_approve_Evt008"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_anonymous_mask_009",
            "anonymous_mask_workshoplab",
            "BATCH_ASYNC_JOB_QNAUPVOTEDQUEUE",
            "FinTechForum_QnaUpvotedQueue",
            156,
            5,
            1.15,
            88.8,
            "QnaUpvotedQueue_WorkshopLab_anonymous_mask_Evt009"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_archive_transcript_010",
            "archive_transcript_careerexpo",
            "SANDBOX_WEBHOOK_QNAUPVOTEDQUEUE",
            "EntrepreneurCell_QnaUpvotedQueue",
            220,
            1,
            1.3,
            84.8,
            "QnaUpvotedQueue_CareerExpo_archive_transcript_Evt010"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_speaker_panel_queue_011",
            "speaker_panel_queue_alumnisummit",
            "PDF_RENDER_POOL_QNAUPVOTEDQUEUE",
            "RoboticsSociety_QnaUpvotedQueue",
            284,
            2,
            1.45,
            79.8,
            "QnaUpvotedQueue_AlumniSummit_speaker_panel_queue_Evt011"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_duplicate_merge_012",
            "duplicate_merge_founderpitch",
            "TX_PESSIMISTIC_QNAUPVOTEDQUEUE",
            "DataScienceClub_QnaUpvotedQueue",
            73,
            3,
            1.6,
            97.0,
            "QnaUpvotedQueue_FounderPitch_duplicate_merge_Evt012"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_moderator_approve_013",
            "moderator_approve_volunteerdrive",
            "INDEX_COVERED_QNAUPVOTEDQUEUE",
            "AthleticsCouncil_QnaUpvotedQueue",
            92,
            4,
            1.75,
            96.0,
            "QnaUpvotedQueue_VolunteerDrive_moderator_approve_Evt013"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_anonymous_mask_014",
            "anonymous_mask_cluborientation",
            "WS_FANOUT_SHARD_QNAUPVOTEDQUEUE",
            "FinTechForum_QnaUpvotedQueue",
            121,
            5,
            1.9,
            92.6,
            "QnaUpvotedQueue_ClubOrientation_anonymous_mask_Evt014"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_archive_transcript_015",
            "archive_transcript_certificationexam",
            "BATCH_ASYNC_JOB_QNAUPVOTEDQUEUE",
            "EntrepreneurCell_QnaUpvotedQueue",
            180,
            1,
            2.05,
            88.8,
            "QnaUpvotedQueue_CertificationExam_archive_transcript_Evt015"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_speaker_panel_queue_016",
            "speaker_panel_queue_techsymposium",
            "SANDBOX_WEBHOOK_QNAUPVOTEDQUEUE",
            "RoboticsSociety_QnaUpvotedQueue",
            244,
            2,
            1.0,
            84.8,
            "QnaUpvotedQueue_TechSymposium_speaker_panel_queue_Evt016"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_duplicate_merge_017",
            "duplicate_merge_culturalfest",
            "PDF_RENDER_POOL_QNAUPVOTEDQUEUE",
            "DataScienceClub_QnaUpvotedQueue",
            308,
            3,
            1.15,
            79.8,
            "QnaUpvotedQueue_CulturalFest_duplicate_merge_Evt017"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_moderator_approve_018",
            "moderator_approve_sportsleague",
            "TX_PESSIMISTIC_QNAUPVOTEDQUEUE",
            "AthleticsCouncil_QnaUpvotedQueue",
            97,
            4,
            1.3,
            97.0,
            "QnaUpvotedQueue_SportsLeague_moderator_approve_Evt018"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_anonymous_mask_019",
            "anonymous_mask_researchcolloquium",
            "INDEX_COVERED_QNAUPVOTEDQUEUE",
            "FinTechForum_QnaUpvotedQueue",
            116,
            5,
            1.45,
            96.0,
            "QnaUpvotedQueue_ResearchColloquium_anonymous_mask_Evt019"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_archive_transcript_020",
            "archive_transcript_opensourceday",
            "WS_FANOUT_SHARD_QNAUPVOTEDQUEUE",
            "EntrepreneurCell_QnaUpvotedQueue",
            145,
            1,
            1.6,
            92.6,
            "QnaUpvotedQueue_OpenSourceDay_archive_transcript_Evt020"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_speaker_panel_queue_021",
            "speaker_panel_queue_keynoteplenary",
            "BATCH_ASYNC_JOB_QNAUPVOTEDQUEUE",
            "RoboticsSociety_QnaUpvotedQueue",
            120,
            2,
            1.75,
            88.8,
            "QnaUpvotedQueue_KeynotePlenary_speaker_panel_queue_Evt021"
        ));
        return entries;
    }

    private static List<QnaUpvotedQueuePolicyRule> loadStageBetaPolicies() {
        List<QnaUpvotedQueuePolicyRule> entries = new ArrayList<>(22);
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_duplicate_merge_022",
            "duplicate_merge_researchcolloquium",
            "PDF_RENDER_POOL_QNAUPVOTEDQUEUE",
            "DesignCollective_QnaUpvotedQueue",
            244,
            3,
            1.9,
            81.0,
            "QnaUpvotedQueue_ResearchColloquium_duplicate_merge_Evt022"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_moderator_approve_023",
            "moderator_approve_opensourceday",
            "TX_PESSIMISTIC_QNAUPVOTEDQUEUE",
            "CloudNativeChapter_QnaUpvotedQueue",
            33,
            4,
            2.05,
            93.5,
            "QnaUpvotedQueue_OpenSourceDay_moderator_approve_Evt023"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_anonymous_mask_024",
            "anonymous_mask_keynoteplenary",
            "INDEX_COVERED_QNAUPVOTEDQUEUE",
            "EngineeringGuild_QnaUpvotedQueue",
            52,
            5,
            1.0,
            97.0,
            "QnaUpvotedQueue_KeynotePlenary_anonymous_mask_Evt024"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_archive_transcript_025",
            "archive_transcript_paneldebate",
            "WS_FANOUT_SHARD_QNAUPVOTEDQUEUE",
            "CyberDefenseLab_QnaUpvotedQueue",
            81,
            1,
            1.15,
            93.8,
            "QnaUpvotedQueue_PanelDebate_archive_transcript_Evt025"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_speaker_panel_queue_026",
            "speaker_panel_queue_campushackathon",
            "BATCH_ASYNC_JOB_QNAUPVOTEDQUEUE",
            "DebateUnion_QnaUpvotedQueue",
            140,
            2,
            1.3,
            90.0,
            "QnaUpvotedQueue_CampusHackathon_speaker_panel_queue_Evt026"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_duplicate_merge_027",
            "duplicate_merge_workshoplab",
            "SANDBOX_WEBHOOK_QNAUPVOTEDQUEUE",
            "DesignCollective_QnaUpvotedQueue",
            204,
            3,
            1.45,
            86.0,
            "QnaUpvotedQueue_WorkshopLab_duplicate_merge_Evt027"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_moderator_approve_028",
            "moderator_approve_careerexpo",
            "PDF_RENDER_POOL_QNAUPVOTEDQUEUE",
            "CloudNativeChapter_QnaUpvotedQueue",
            268,
            4,
            1.6,
            81.0,
            "QnaUpvotedQueue_CareerExpo_moderator_approve_Evt028"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_anonymous_mask_029",
            "anonymous_mask_alumnisummit",
            "TX_PESSIMISTIC_QNAUPVOTEDQUEUE",
            "EngineeringGuild_QnaUpvotedQueue",
            57,
            5,
            1.75,
            93.5,
            "QnaUpvotedQueue_AlumniSummit_anonymous_mask_Evt029"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_archive_transcript_030",
            "archive_transcript_founderpitch",
            "INDEX_COVERED_QNAUPVOTEDQUEUE",
            "CyberDefenseLab_QnaUpvotedQueue",
            76,
            1,
            1.9,
            97.0,
            "QnaUpvotedQueue_FounderPitch_archive_transcript_Evt030"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_speaker_panel_queue_031",
            "speaker_panel_queue_volunteerdrive",
            "WS_FANOUT_SHARD_QNAUPVOTEDQUEUE",
            "DebateUnion_QnaUpvotedQueue",
            105,
            2,
            2.05,
            93.8,
            "QnaUpvotedQueue_VolunteerDrive_speaker_panel_queue_Evt031"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_duplicate_merge_032",
            "duplicate_merge_cluborientation",
            "BATCH_ASYNC_JOB_QNAUPVOTEDQUEUE",
            "DesignCollective_QnaUpvotedQueue",
            164,
            3,
            1.0,
            90.0,
            "QnaUpvotedQueue_ClubOrientation_duplicate_merge_Evt032"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_moderator_approve_033",
            "moderator_approve_certificationexam",
            "SANDBOX_WEBHOOK_QNAUPVOTEDQUEUE",
            "CloudNativeChapter_QnaUpvotedQueue",
            228,
            4,
            1.15,
            86.0,
            "QnaUpvotedQueue_CertificationExam_moderator_approve_Evt033"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_anonymous_mask_034",
            "anonymous_mask_techsymposium",
            "PDF_RENDER_POOL_QNAUPVOTEDQUEUE",
            "EngineeringGuild_QnaUpvotedQueue",
            292,
            5,
            1.3,
            81.0,
            "QnaUpvotedQueue_TechSymposium_anonymous_mask_Evt034"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_archive_transcript_035",
            "archive_transcript_culturalfest",
            "TX_PESSIMISTIC_QNAUPVOTEDQUEUE",
            "CyberDefenseLab_QnaUpvotedQueue",
            81,
            1,
            1.45,
            93.5,
            "QnaUpvotedQueue_CulturalFest_archive_transcript_Evt035"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_speaker_panel_queue_036",
            "speaker_panel_queue_sportsleague",
            "INDEX_COVERED_QNAUPVOTEDQUEUE",
            "DebateUnion_QnaUpvotedQueue",
            100,
            2,
            1.6,
            97.0,
            "QnaUpvotedQueue_SportsLeague_speaker_panel_queue_Evt036"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_duplicate_merge_037",
            "duplicate_merge_researchcolloquium",
            "WS_FANOUT_SHARD_QNAUPVOTEDQUEUE",
            "DesignCollective_QnaUpvotedQueue",
            129,
            3,
            1.75,
            93.8,
            "QnaUpvotedQueue_ResearchColloquium_duplicate_merge_Evt037"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_moderator_approve_038",
            "moderator_approve_opensourceday",
            "BATCH_ASYNC_JOB_QNAUPVOTEDQUEUE",
            "CloudNativeChapter_QnaUpvotedQueue",
            188,
            4,
            1.9,
            90.0,
            "QnaUpvotedQueue_OpenSourceDay_moderator_approve_Evt038"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_anonymous_mask_039",
            "anonymous_mask_keynoteplenary",
            "SANDBOX_WEBHOOK_QNAUPVOTEDQUEUE",
            "EngineeringGuild_QnaUpvotedQueue",
            252,
            5,
            2.05,
            86.0,
            "QnaUpvotedQueue_KeynotePlenary_anonymous_mask_Evt039"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_archive_transcript_040",
            "archive_transcript_paneldebate",
            "PDF_RENDER_POOL_QNAUPVOTEDQUEUE",
            "CyberDefenseLab_QnaUpvotedQueue",
            316,
            1,
            1.0,
            81.0,
            "QnaUpvotedQueue_PanelDebate_archive_transcript_Evt040"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_speaker_panel_queue_041",
            "speaker_panel_queue_campushackathon",
            "TX_PESSIMISTIC_QNAUPVOTEDQUEUE",
            "DebateUnion_QnaUpvotedQueue",
            105,
            2,
            1.15,
            93.5,
            "QnaUpvotedQueue_CampusHackathon_speaker_panel_queue_Evt041"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_duplicate_merge_042",
            "duplicate_merge_workshoplab",
            "INDEX_COVERED_QNAUPVOTEDQUEUE",
            "DesignCollective_QnaUpvotedQueue",
            40,
            3,
            1.3,
            97.0,
            "QnaUpvotedQueue_WorkshopLab_duplicate_merge_Evt042"
        ));
        return entries;
    }

    private static List<QnaUpvotedQueuePolicyRule> loadStageGammaPolicies() {
        List<QnaUpvotedQueuePolicyRule> entries = new ArrayList<>(22);
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_moderator_approve_043",
            "moderator_approve_paneldebate",
            "BATCH_ASYNC_JOB_QNAUPVOTEDQUEUE",
            "FinTechForum_QnaUpvotedQueue",
            124,
            4,
            1.45,
            91.2,
            "QnaUpvotedQueue_PanelDebate_moderator_approve_Evt043"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_anonymous_mask_044",
            "anonymous_mask_campushackathon",
            "SANDBOX_WEBHOOK_QNAUPVOTEDQUEUE",
            "EntrepreneurCell_QnaUpvotedQueue",
            188,
            5,
            1.6,
            87.2,
            "QnaUpvotedQueue_CampusHackathon_anonymous_mask_Evt044"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_archive_transcript_045",
            "archive_transcript_workshoplab",
            "PDF_RENDER_POOL_QNAUPVOTEDQUEUE",
            "RoboticsSociety_QnaUpvotedQueue",
            252,
            1,
            1.75,
            82.2,
            "QnaUpvotedQueue_WorkshopLab_archive_transcript_Evt045"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_speaker_panel_queue_046",
            "speaker_panel_queue_careerexpo",
            "TX_PESSIMISTIC_QNAUPVOTEDQUEUE",
            "DataScienceClub_QnaUpvotedQueue",
            41,
            2,
            1.9,
            94.7,
            "QnaUpvotedQueue_CareerExpo_speaker_panel_queue_Evt046"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_duplicate_merge_047",
            "duplicate_merge_alumnisummit",
            "INDEX_COVERED_QNAUPVOTEDQUEUE",
            "AthleticsCouncil_QnaUpvotedQueue",
            60,
            3,
            2.05,
            91.2,
            "QnaUpvotedQueue_AlumniSummit_duplicate_merge_Evt047"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_moderator_approve_048",
            "moderator_approve_founderpitch",
            "WS_FANOUT_SHARD_QNAUPVOTEDQUEUE",
            "FinTechForum_QnaUpvotedQueue",
            89,
            4,
            1.0,
            95.0,
            "QnaUpvotedQueue_FounderPitch_moderator_approve_Evt048"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_anonymous_mask_049",
            "anonymous_mask_volunteerdrive",
            "BATCH_ASYNC_JOB_QNAUPVOTEDQUEUE",
            "EntrepreneurCell_QnaUpvotedQueue",
            148,
            5,
            1.15,
            91.2,
            "QnaUpvotedQueue_VolunteerDrive_anonymous_mask_Evt049"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_archive_transcript_050",
            "archive_transcript_cluborientation",
            "SANDBOX_WEBHOOK_QNAUPVOTEDQUEUE",
            "RoboticsSociety_QnaUpvotedQueue",
            212,
            1,
            1.3,
            87.2,
            "QnaUpvotedQueue_ClubOrientation_archive_transcript_Evt050"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_speaker_panel_queue_051",
            "speaker_panel_queue_certificationexam",
            "PDF_RENDER_POOL_QNAUPVOTEDQUEUE",
            "DataScienceClub_QnaUpvotedQueue",
            276,
            2,
            1.45,
            82.2,
            "QnaUpvotedQueue_CertificationExam_speaker_panel_queue_Evt051"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_duplicate_merge_052",
            "duplicate_merge_techsymposium",
            "TX_PESSIMISTIC_QNAUPVOTEDQUEUE",
            "AthleticsCouncil_QnaUpvotedQueue",
            65,
            3,
            1.6,
            94.7,
            "QnaUpvotedQueue_TechSymposium_duplicate_merge_Evt052"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_moderator_approve_053",
            "moderator_approve_culturalfest",
            "INDEX_COVERED_QNAUPVOTEDQUEUE",
            "FinTechForum_QnaUpvotedQueue",
            84,
            4,
            1.75,
            91.2,
            "QnaUpvotedQueue_CulturalFest_moderator_approve_Evt053"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_anonymous_mask_054",
            "anonymous_mask_sportsleague",
            "WS_FANOUT_SHARD_QNAUPVOTEDQUEUE",
            "EntrepreneurCell_QnaUpvotedQueue",
            113,
            5,
            1.9,
            95.0,
            "QnaUpvotedQueue_SportsLeague_anonymous_mask_Evt054"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_archive_transcript_055",
            "archive_transcript_researchcolloquium",
            "BATCH_ASYNC_JOB_QNAUPVOTEDQUEUE",
            "RoboticsSociety_QnaUpvotedQueue",
            172,
            1,
            2.05,
            91.2,
            "QnaUpvotedQueue_ResearchColloquium_archive_transcript_Evt055"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_speaker_panel_queue_056",
            "speaker_panel_queue_opensourceday",
            "SANDBOX_WEBHOOK_QNAUPVOTEDQUEUE",
            "DataScienceClub_QnaUpvotedQueue",
            236,
            2,
            1.0,
            87.2,
            "QnaUpvotedQueue_OpenSourceDay_speaker_panel_queue_Evt056"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_duplicate_merge_057",
            "duplicate_merge_keynoteplenary",
            "PDF_RENDER_POOL_QNAUPVOTEDQUEUE",
            "AthleticsCouncil_QnaUpvotedQueue",
            300,
            3,
            1.15,
            82.2,
            "QnaUpvotedQueue_KeynotePlenary_duplicate_merge_Evt057"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_moderator_approve_058",
            "moderator_approve_paneldebate",
            "TX_PESSIMISTIC_QNAUPVOTEDQUEUE",
            "FinTechForum_QnaUpvotedQueue",
            89,
            4,
            1.3,
            94.7,
            "QnaUpvotedQueue_PanelDebate_moderator_approve_Evt058"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_anonymous_mask_059",
            "anonymous_mask_campushackathon",
            "INDEX_COVERED_QNAUPVOTEDQUEUE",
            "EntrepreneurCell_QnaUpvotedQueue",
            108,
            5,
            1.45,
            91.2,
            "QnaUpvotedQueue_CampusHackathon_anonymous_mask_Evt059"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_archive_transcript_060",
            "archive_transcript_workshoplab",
            "WS_FANOUT_SHARD_QNAUPVOTEDQUEUE",
            "RoboticsSociety_QnaUpvotedQueue",
            137,
            1,
            1.6,
            95.0,
            "QnaUpvotedQueue_WorkshopLab_archive_transcript_Evt060"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_speaker_panel_queue_061",
            "speaker_panel_queue_careerexpo",
            "BATCH_ASYNC_JOB_QNAUPVOTEDQUEUE",
            "DataScienceClub_QnaUpvotedQueue",
            196,
            2,
            1.75,
            91.2,
            "QnaUpvotedQueue_CareerExpo_speaker_panel_queue_Evt061"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_duplicate_merge_062",
            "duplicate_merge_alumnisummit",
            "SANDBOX_WEBHOOK_QNAUPVOTEDQUEUE",
            "AthleticsCouncil_QnaUpvotedQueue",
            260,
            3,
            1.9,
            87.2,
            "QnaUpvotedQueue_AlumniSummit_duplicate_merge_Evt062"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_moderator_approve_063",
            "moderator_approve_founderpitch",
            "PDF_RENDER_POOL_QNAUPVOTEDQUEUE",
            "FinTechForum_QnaUpvotedQueue",
            240,
            4,
            2.05,
            82.2,
            "QnaUpvotedQueue_FounderPitch_moderator_approve_Evt063"
        ));
        return entries;
    }

    private static List<QnaUpvotedQueuePolicyRule> loadStageDeltaPolicies() {
        List<QnaUpvotedQueuePolicyRule> entries = new ArrayList<>(22);
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_anonymous_mask_064",
            "anonymous_mask_careerexpo",
            "INDEX_COVERED_QNAUPVOTEDQUEUE",
            "CyberDefenseLab_QnaUpvotedQueue",
            44,
            5,
            1.0,
            92.4,
            "QnaUpvotedQueue_CareerExpo_anonymous_mask_Evt064"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_archive_transcript_065",
            "archive_transcript_alumnisummit",
            "WS_FANOUT_SHARD_QNAUPVOTEDQUEUE",
            "DebateUnion_QnaUpvotedQueue",
            73,
            1,
            1.15,
            89.0,
            "QnaUpvotedQueue_AlumniSummit_archive_transcript_Evt065"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_speaker_panel_queue_066",
            "speaker_panel_queue_founderpitch",
            "BATCH_ASYNC_JOB_QNAUPVOTEDQUEUE",
            "DesignCollective_QnaUpvotedQueue",
            132,
            2,
            1.3,
            92.4,
            "QnaUpvotedQueue_FounderPitch_speaker_panel_queue_Evt066"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_duplicate_merge_067",
            "duplicate_merge_volunteerdrive",
            "SANDBOX_WEBHOOK_QNAUPVOTEDQUEUE",
            "CloudNativeChapter_QnaUpvotedQueue",
            196,
            3,
            1.45,
            88.4,
            "QnaUpvotedQueue_VolunteerDrive_duplicate_merge_Evt067"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_moderator_approve_068",
            "moderator_approve_cluborientation",
            "PDF_RENDER_POOL_QNAUPVOTEDQUEUE",
            "EngineeringGuild_QnaUpvotedQueue",
            260,
            4,
            1.6,
            83.4,
            "QnaUpvotedQueue_ClubOrientation_moderator_approve_Evt068"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_anonymous_mask_069",
            "anonymous_mask_certificationexam",
            "TX_PESSIMISTIC_QNAUPVOTEDQUEUE",
            "CyberDefenseLab_QnaUpvotedQueue",
            49,
            5,
            1.75,
            95.9,
            "QnaUpvotedQueue_CertificationExam_anonymous_mask_Evt069"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_archive_transcript_070",
            "archive_transcript_techsymposium",
            "INDEX_COVERED_QNAUPVOTEDQUEUE",
            "DebateUnion_QnaUpvotedQueue",
            68,
            1,
            1.9,
            92.4,
            "QnaUpvotedQueue_TechSymposium_archive_transcript_Evt070"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_speaker_panel_queue_071",
            "speaker_panel_queue_culturalfest",
            "WS_FANOUT_SHARD_QNAUPVOTEDQUEUE",
            "DesignCollective_QnaUpvotedQueue",
            97,
            2,
            2.05,
            89.0,
            "QnaUpvotedQueue_CulturalFest_speaker_panel_queue_Evt071"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_duplicate_merge_072",
            "duplicate_merge_sportsleague",
            "BATCH_ASYNC_JOB_QNAUPVOTEDQUEUE",
            "CloudNativeChapter_QnaUpvotedQueue",
            156,
            3,
            1.0,
            92.4,
            "QnaUpvotedQueue_SportsLeague_duplicate_merge_Evt072"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_moderator_approve_073",
            "moderator_approve_researchcolloquium",
            "SANDBOX_WEBHOOK_QNAUPVOTEDQUEUE",
            "EngineeringGuild_QnaUpvotedQueue",
            220,
            4,
            1.15,
            88.4,
            "QnaUpvotedQueue_ResearchColloquium_moderator_approve_Evt073"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_anonymous_mask_074",
            "anonymous_mask_opensourceday",
            "PDF_RENDER_POOL_QNAUPVOTEDQUEUE",
            "CyberDefenseLab_QnaUpvotedQueue",
            284,
            5,
            1.3,
            83.4,
            "QnaUpvotedQueue_OpenSourceDay_anonymous_mask_Evt074"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_archive_transcript_075",
            "archive_transcript_keynoteplenary",
            "TX_PESSIMISTIC_QNAUPVOTEDQUEUE",
            "DebateUnion_QnaUpvotedQueue",
            73,
            1,
            1.45,
            95.9,
            "QnaUpvotedQueue_KeynotePlenary_archive_transcript_Evt075"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_speaker_panel_queue_076",
            "speaker_panel_queue_paneldebate",
            "INDEX_COVERED_QNAUPVOTEDQUEUE",
            "DesignCollective_QnaUpvotedQueue",
            92,
            2,
            1.6,
            92.4,
            "QnaUpvotedQueue_PanelDebate_speaker_panel_queue_Evt076"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_duplicate_merge_077",
            "duplicate_merge_campushackathon",
            "WS_FANOUT_SHARD_QNAUPVOTEDQUEUE",
            "CloudNativeChapter_QnaUpvotedQueue",
            121,
            3,
            1.75,
            89.0,
            "QnaUpvotedQueue_CampusHackathon_duplicate_merge_Evt077"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_moderator_approve_078",
            "moderator_approve_workshoplab",
            "BATCH_ASYNC_JOB_QNAUPVOTEDQUEUE",
            "EngineeringGuild_QnaUpvotedQueue",
            180,
            4,
            1.9,
            92.4,
            "QnaUpvotedQueue_WorkshopLab_moderator_approve_Evt078"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_anonymous_mask_079",
            "anonymous_mask_careerexpo",
            "SANDBOX_WEBHOOK_QNAUPVOTEDQUEUE",
            "CyberDefenseLab_QnaUpvotedQueue",
            244,
            5,
            2.05,
            88.4,
            "QnaUpvotedQueue_CareerExpo_anonymous_mask_Evt079"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_archive_transcript_080",
            "archive_transcript_alumnisummit",
            "PDF_RENDER_POOL_QNAUPVOTEDQUEUE",
            "DebateUnion_QnaUpvotedQueue",
            308,
            1,
            1.0,
            83.4,
            "QnaUpvotedQueue_AlumniSummit_archive_transcript_Evt080"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_speaker_panel_queue_081",
            "speaker_panel_queue_founderpitch",
            "TX_PESSIMISTIC_QNAUPVOTEDQUEUE",
            "DesignCollective_QnaUpvotedQueue",
            97,
            2,
            1.15,
            95.9,
            "QnaUpvotedQueue_FounderPitch_speaker_panel_queue_Evt081"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_duplicate_merge_082",
            "duplicate_merge_volunteerdrive",
            "INDEX_COVERED_QNAUPVOTEDQUEUE",
            "CloudNativeChapter_QnaUpvotedQueue",
            116,
            3,
            1.3,
            92.4,
            "QnaUpvotedQueue_VolunteerDrive_duplicate_merge_Evt082"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_moderator_approve_083",
            "moderator_approve_cluborientation",
            "WS_FANOUT_SHARD_QNAUPVOTEDQUEUE",
            "EngineeringGuild_QnaUpvotedQueue",
            145,
            4,
            1.45,
            89.0,
            "QnaUpvotedQueue_ClubOrientation_moderator_approve_Evt083"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_anonymous_mask_084",
            "anonymous_mask_certificationexam",
            "BATCH_ASYNC_JOB_QNAUPVOTEDQUEUE",
            "CyberDefenseLab_QnaUpvotedQueue",
            120,
            5,
            1.6,
            92.4,
            "QnaUpvotedQueue_CertificationExam_anonymous_mask_Evt084"
        ));
        return entries;
    }

    private static List<QnaUpvotedQueuePolicyRule> loadStageEpsilonPolicies() {
        List<QnaUpvotedQueuePolicyRule> entries = new ArrayList<>(22);
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_archive_transcript_085",
            "archive_transcript_volunteerdrive",
            "PDF_RENDER_POOL_QNAUPVOTEDQUEUE",
            "DataScienceClub_QnaUpvotedQueue",
            244,
            1,
            1.75,
            84.6,
            "QnaUpvotedQueue_VolunteerDrive_archive_transcript_Evt085"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_speaker_panel_queue_086",
            "speaker_panel_queue_cluborientation",
            "TX_PESSIMISTIC_QNAUPVOTEDQUEUE",
            "AthleticsCouncil_QnaUpvotedQueue",
            33,
            2,
            1.9,
            97.0,
            "QnaUpvotedQueue_ClubOrientation_speaker_panel_queue_Evt086"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_duplicate_merge_087",
            "duplicate_merge_certificationexam",
            "INDEX_COVERED_QNAUPVOTEDQUEUE",
            "FinTechForum_QnaUpvotedQueue",
            52,
            3,
            2.05,
            93.6,
            "QnaUpvotedQueue_CertificationExam_duplicate_merge_Evt087"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_moderator_approve_088",
            "moderator_approve_techsymposium",
            "WS_FANOUT_SHARD_QNAUPVOTEDQUEUE",
            "EntrepreneurCell_QnaUpvotedQueue",
            81,
            4,
            1.0,
            90.2,
            "QnaUpvotedQueue_TechSymposium_moderator_approve_Evt088"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_anonymous_mask_089",
            "anonymous_mask_culturalfest",
            "BATCH_ASYNC_JOB_QNAUPVOTEDQUEUE",
            "RoboticsSociety_QnaUpvotedQueue",
            140,
            5,
            1.15,
            86.4,
            "QnaUpvotedQueue_CulturalFest_anonymous_mask_Evt089"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_archive_transcript_090",
            "archive_transcript_sportsleague",
            "SANDBOX_WEBHOOK_QNAUPVOTEDQUEUE",
            "DataScienceClub_QnaUpvotedQueue",
            204,
            1,
            1.3,
            89.6,
            "QnaUpvotedQueue_SportsLeague_archive_transcript_Evt090"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_speaker_panel_queue_091",
            "speaker_panel_queue_researchcolloquium",
            "PDF_RENDER_POOL_QNAUPVOTEDQUEUE",
            "AthleticsCouncil_QnaUpvotedQueue",
            268,
            2,
            1.45,
            84.6,
            "QnaUpvotedQueue_ResearchColloquium_speaker_panel_queue_Evt091"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_duplicate_merge_092",
            "duplicate_merge_opensourceday",
            "TX_PESSIMISTIC_QNAUPVOTEDQUEUE",
            "FinTechForum_QnaUpvotedQueue",
            57,
            3,
            1.6,
            97.0,
            "QnaUpvotedQueue_OpenSourceDay_duplicate_merge_Evt092"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_moderator_approve_093",
            "moderator_approve_keynoteplenary",
            "INDEX_COVERED_QNAUPVOTEDQUEUE",
            "EntrepreneurCell_QnaUpvotedQueue",
            76,
            4,
            1.75,
            93.6,
            "QnaUpvotedQueue_KeynotePlenary_moderator_approve_Evt093"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_anonymous_mask_094",
            "anonymous_mask_paneldebate",
            "WS_FANOUT_SHARD_QNAUPVOTEDQUEUE",
            "RoboticsSociety_QnaUpvotedQueue",
            105,
            5,
            1.9,
            90.2,
            "QnaUpvotedQueue_PanelDebate_anonymous_mask_Evt094"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_archive_transcript_095",
            "archive_transcript_campushackathon",
            "BATCH_ASYNC_JOB_QNAUPVOTEDQUEUE",
            "DataScienceClub_QnaUpvotedQueue",
            164,
            1,
            2.05,
            86.4,
            "QnaUpvotedQueue_CampusHackathon_archive_transcript_Evt095"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_speaker_panel_queue_096",
            "speaker_panel_queue_workshoplab",
            "SANDBOX_WEBHOOK_QNAUPVOTEDQUEUE",
            "AthleticsCouncil_QnaUpvotedQueue",
            228,
            2,
            1.0,
            89.6,
            "QnaUpvotedQueue_WorkshopLab_speaker_panel_queue_Evt096"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_duplicate_merge_097",
            "duplicate_merge_careerexpo",
            "PDF_RENDER_POOL_QNAUPVOTEDQUEUE",
            "FinTechForum_QnaUpvotedQueue",
            292,
            3,
            1.15,
            84.6,
            "QnaUpvotedQueue_CareerExpo_duplicate_merge_Evt097"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_moderator_approve_098",
            "moderator_approve_alumnisummit",
            "TX_PESSIMISTIC_QNAUPVOTEDQUEUE",
            "EntrepreneurCell_QnaUpvotedQueue",
            81,
            4,
            1.3,
            97.0,
            "QnaUpvotedQueue_AlumniSummit_moderator_approve_Evt098"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_anonymous_mask_099",
            "anonymous_mask_founderpitch",
            "INDEX_COVERED_QNAUPVOTEDQUEUE",
            "RoboticsSociety_QnaUpvotedQueue",
            100,
            5,
            1.45,
            93.6,
            "QnaUpvotedQueue_FounderPitch_anonymous_mask_Evt099"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_archive_transcript_100",
            "archive_transcript_volunteerdrive",
            "WS_FANOUT_SHARD_QNAUPVOTEDQUEUE",
            "DataScienceClub_QnaUpvotedQueue",
            129,
            1,
            1.6,
            90.2,
            "QnaUpvotedQueue_VolunteerDrive_archive_transcript_Evt100"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_speaker_panel_queue_101",
            "speaker_panel_queue_cluborientation",
            "BATCH_ASYNC_JOB_QNAUPVOTEDQUEUE",
            "AthleticsCouncil_QnaUpvotedQueue",
            188,
            2,
            1.75,
            86.4,
            "QnaUpvotedQueue_ClubOrientation_speaker_panel_queue_Evt101"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_duplicate_merge_102",
            "duplicate_merge_certificationexam",
            "SANDBOX_WEBHOOK_QNAUPVOTEDQUEUE",
            "FinTechForum_QnaUpvotedQueue",
            252,
            3,
            1.9,
            89.6,
            "QnaUpvotedQueue_CertificationExam_duplicate_merge_Evt102"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_moderator_approve_103",
            "moderator_approve_techsymposium",
            "PDF_RENDER_POOL_QNAUPVOTEDQUEUE",
            "EntrepreneurCell_QnaUpvotedQueue",
            316,
            4,
            2.05,
            84.6,
            "QnaUpvotedQueue_TechSymposium_moderator_approve_Evt103"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_anonymous_mask_104",
            "anonymous_mask_culturalfest",
            "TX_PESSIMISTIC_QNAUPVOTEDQUEUE",
            "RoboticsSociety_QnaUpvotedQueue",
            105,
            5,
            1.0,
            97.0,
            "QnaUpvotedQueue_CulturalFest_anonymous_mask_Evt104"
        ));
        entries.add(new QnaUpvotedQueuePolicyRule(
            "es_qna_upvoted_queue_archive_transcript_105",
            "archive_transcript_sportsleague",
            "INDEX_COVERED_QNAUPVOTEDQUEUE",
            "DataScienceClub_QnaUpvotedQueue",
            40,
            1,
            1.15,
            93.6,
            "QnaUpvotedQueue_SportsLeague_archive_transcript_Evt105"
        ));
        return entries;
    }

    public double computeQnaUpvotedQueueSpeakerPanelQueueSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for QnaUpvotedQueue.speaker_panel_queue");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeQnaUpvotedQueueDuplicateMergeSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for QnaUpvotedQueue.duplicate_merge");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeQnaUpvotedQueueModeratorApproveSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for QnaUpvotedQueue.moderator_approve");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeQnaUpvotedQueueAnonymousMaskSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for QnaUpvotedQueue.anonymous_mask");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeQnaUpvotedQueueArchiveTranscriptSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for QnaUpvotedQueue.archive_transcript");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
