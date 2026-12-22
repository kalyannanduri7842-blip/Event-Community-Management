package com.eventsphere.domain.realtimecomms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class UnreadWatermarkSyncDomainService {

    public record UnreadWatermarkSyncPolicyRule(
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

    public record UnreadWatermarkSyncAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<UnreadWatermarkSyncPolicyRule> violations
    ) {}

    private final Map<String, UnreadWatermarkSyncPolicyRule> policyCatalog = new LinkedHashMap<>();

    public UnreadWatermarkSyncDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<UnreadWatermarkSyncPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public UnreadWatermarkSyncAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<UnreadWatermarkSyncPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new UnreadWatermarkSyncAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<UnreadWatermarkSyncPolicyRule> loadStageAlphaPolicies() {
        List<UnreadWatermarkSyncPolicyRule> entries = new ArrayList<>(22);
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_cursor_seq_ack_001",
            "cursor_seq_ack_techsymposium",
            "INDEX_COVERED_UNREADWATERMARKSYNC",
            "RoboticsSociety_UnreadWatermarkSync",
            44,
            2,
            1.15,
            96.0,
            "UnreadWatermarkSync_TechSymposium_cursor_seq_ack_Evt001"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mention_badge_pri_002",
            "mention_badge_pri_culturalfest",
            "WS_FANOUT_SHARD_UNREADWATERMARKSYNC",
            "DataScienceClub_UnreadWatermarkSync",
            73,
            3,
            1.3,
            92.6,
            "UnreadWatermarkSync_CulturalFest_mention_badge_pri_Evt002"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mute_digest_window_003",
            "mute_digest_window_sportsleague",
            "BATCH_ASYNC_JOB_UNREADWATERMARKSYNC",
            "AthleticsCouncil_UnreadWatermarkSync",
            132,
            4,
            1.45,
            88.8,
            "UnreadWatermarkSync_SportsLeague_mute_digest_window_Evt003"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_batch_mark_read_004",
            "batch_mark_read_researchcolloquium",
            "SANDBOX_WEBHOOK_UNREADWATERMARKSYNC",
            "FinTechForum_UnreadWatermarkSync",
            196,
            5,
            1.6,
            84.8,
            "UnreadWatermarkSync_ResearchColloquium_batch_mark_read_Evt004"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_multi_device_sync_005",
            "multi_device_sync_opensourceday",
            "PDF_RENDER_POOL_UNREADWATERMARKSYNC",
            "EntrepreneurCell_UnreadWatermarkSync",
            260,
            1,
            1.75,
            79.8,
            "UnreadWatermarkSync_OpenSourceDay_multi_device_sync_Evt005"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_cursor_seq_ack_006",
            "cursor_seq_ack_keynoteplenary",
            "TX_PESSIMISTIC_UNREADWATERMARKSYNC",
            "RoboticsSociety_UnreadWatermarkSync",
            49,
            2,
            1.9,
            97.0,
            "UnreadWatermarkSync_KeynotePlenary_cursor_seq_ack_Evt006"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mention_badge_pri_007",
            "mention_badge_pri_paneldebate",
            "INDEX_COVERED_UNREADWATERMARKSYNC",
            "DataScienceClub_UnreadWatermarkSync",
            68,
            3,
            2.05,
            96.0,
            "UnreadWatermarkSync_PanelDebate_mention_badge_pri_Evt007"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mute_digest_window_008",
            "mute_digest_window_campushackathon",
            "WS_FANOUT_SHARD_UNREADWATERMARKSYNC",
            "AthleticsCouncil_UnreadWatermarkSync",
            97,
            4,
            1.0,
            92.6,
            "UnreadWatermarkSync_CampusHackathon_mute_digest_window_Evt008"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_batch_mark_read_009",
            "batch_mark_read_workshoplab",
            "BATCH_ASYNC_JOB_UNREADWATERMARKSYNC",
            "FinTechForum_UnreadWatermarkSync",
            156,
            5,
            1.15,
            88.8,
            "UnreadWatermarkSync_WorkshopLab_batch_mark_read_Evt009"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_multi_device_sync_010",
            "multi_device_sync_careerexpo",
            "SANDBOX_WEBHOOK_UNREADWATERMARKSYNC",
            "EntrepreneurCell_UnreadWatermarkSync",
            220,
            1,
            1.3,
            84.8,
            "UnreadWatermarkSync_CareerExpo_multi_device_sync_Evt010"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_cursor_seq_ack_011",
            "cursor_seq_ack_alumnisummit",
            "PDF_RENDER_POOL_UNREADWATERMARKSYNC",
            "RoboticsSociety_UnreadWatermarkSync",
            284,
            2,
            1.45,
            79.8,
            "UnreadWatermarkSync_AlumniSummit_cursor_seq_ack_Evt011"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mention_badge_pri_012",
            "mention_badge_pri_founderpitch",
            "TX_PESSIMISTIC_UNREADWATERMARKSYNC",
            "DataScienceClub_UnreadWatermarkSync",
            73,
            3,
            1.6,
            97.0,
            "UnreadWatermarkSync_FounderPitch_mention_badge_pri_Evt012"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mute_digest_window_013",
            "mute_digest_window_volunteerdrive",
            "INDEX_COVERED_UNREADWATERMARKSYNC",
            "AthleticsCouncil_UnreadWatermarkSync",
            92,
            4,
            1.75,
            96.0,
            "UnreadWatermarkSync_VolunteerDrive_mute_digest_window_Evt013"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_batch_mark_read_014",
            "batch_mark_read_cluborientation",
            "WS_FANOUT_SHARD_UNREADWATERMARKSYNC",
            "FinTechForum_UnreadWatermarkSync",
            121,
            5,
            1.9,
            92.6,
            "UnreadWatermarkSync_ClubOrientation_batch_mark_read_Evt014"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_multi_device_sync_015",
            "multi_device_sync_certificationexam",
            "BATCH_ASYNC_JOB_UNREADWATERMARKSYNC",
            "EntrepreneurCell_UnreadWatermarkSync",
            180,
            1,
            2.05,
            88.8,
            "UnreadWatermarkSync_CertificationExam_multi_device_sync_Evt015"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_cursor_seq_ack_016",
            "cursor_seq_ack_techsymposium",
            "SANDBOX_WEBHOOK_UNREADWATERMARKSYNC",
            "RoboticsSociety_UnreadWatermarkSync",
            244,
            2,
            1.0,
            84.8,
            "UnreadWatermarkSync_TechSymposium_cursor_seq_ack_Evt016"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mention_badge_pri_017",
            "mention_badge_pri_culturalfest",
            "PDF_RENDER_POOL_UNREADWATERMARKSYNC",
            "DataScienceClub_UnreadWatermarkSync",
            308,
            3,
            1.15,
            79.8,
            "UnreadWatermarkSync_CulturalFest_mention_badge_pri_Evt017"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mute_digest_window_018",
            "mute_digest_window_sportsleague",
            "TX_PESSIMISTIC_UNREADWATERMARKSYNC",
            "AthleticsCouncil_UnreadWatermarkSync",
            97,
            4,
            1.3,
            97.0,
            "UnreadWatermarkSync_SportsLeague_mute_digest_window_Evt018"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_batch_mark_read_019",
            "batch_mark_read_researchcolloquium",
            "INDEX_COVERED_UNREADWATERMARKSYNC",
            "FinTechForum_UnreadWatermarkSync",
            116,
            5,
            1.45,
            96.0,
            "UnreadWatermarkSync_ResearchColloquium_batch_mark_read_Evt019"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_multi_device_sync_020",
            "multi_device_sync_opensourceday",
            "WS_FANOUT_SHARD_UNREADWATERMARKSYNC",
            "EntrepreneurCell_UnreadWatermarkSync",
            145,
            1,
            1.6,
            92.6,
            "UnreadWatermarkSync_OpenSourceDay_multi_device_sync_Evt020"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_cursor_seq_ack_021",
            "cursor_seq_ack_keynoteplenary",
            "BATCH_ASYNC_JOB_UNREADWATERMARKSYNC",
            "RoboticsSociety_UnreadWatermarkSync",
            120,
            2,
            1.75,
            88.8,
            "UnreadWatermarkSync_KeynotePlenary_cursor_seq_ack_Evt021"
        ));
        return entries;
    }

    private static List<UnreadWatermarkSyncPolicyRule> loadStageBetaPolicies() {
        List<UnreadWatermarkSyncPolicyRule> entries = new ArrayList<>(22);
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mention_badge_pri_022",
            "mention_badge_pri_researchcolloquium",
            "PDF_RENDER_POOL_UNREADWATERMARKSYNC",
            "DesignCollective_UnreadWatermarkSync",
            244,
            3,
            1.9,
            81.0,
            "UnreadWatermarkSync_ResearchColloquium_mention_badge_pri_Evt022"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mute_digest_window_023",
            "mute_digest_window_opensourceday",
            "TX_PESSIMISTIC_UNREADWATERMARKSYNC",
            "CloudNativeChapter_UnreadWatermarkSync",
            33,
            4,
            2.05,
            93.5,
            "UnreadWatermarkSync_OpenSourceDay_mute_digest_window_Evt023"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_batch_mark_read_024",
            "batch_mark_read_keynoteplenary",
            "INDEX_COVERED_UNREADWATERMARKSYNC",
            "EngineeringGuild_UnreadWatermarkSync",
            52,
            5,
            1.0,
            97.0,
            "UnreadWatermarkSync_KeynotePlenary_batch_mark_read_Evt024"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_multi_device_sync_025",
            "multi_device_sync_paneldebate",
            "WS_FANOUT_SHARD_UNREADWATERMARKSYNC",
            "CyberDefenseLab_UnreadWatermarkSync",
            81,
            1,
            1.15,
            93.8,
            "UnreadWatermarkSync_PanelDebate_multi_device_sync_Evt025"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_cursor_seq_ack_026",
            "cursor_seq_ack_campushackathon",
            "BATCH_ASYNC_JOB_UNREADWATERMARKSYNC",
            "DebateUnion_UnreadWatermarkSync",
            140,
            2,
            1.3,
            90.0,
            "UnreadWatermarkSync_CampusHackathon_cursor_seq_ack_Evt026"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mention_badge_pri_027",
            "mention_badge_pri_workshoplab",
            "SANDBOX_WEBHOOK_UNREADWATERMARKSYNC",
            "DesignCollective_UnreadWatermarkSync",
            204,
            3,
            1.45,
            86.0,
            "UnreadWatermarkSync_WorkshopLab_mention_badge_pri_Evt027"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mute_digest_window_028",
            "mute_digest_window_careerexpo",
            "PDF_RENDER_POOL_UNREADWATERMARKSYNC",
            "CloudNativeChapter_UnreadWatermarkSync",
            268,
            4,
            1.6,
            81.0,
            "UnreadWatermarkSync_CareerExpo_mute_digest_window_Evt028"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_batch_mark_read_029",
            "batch_mark_read_alumnisummit",
            "TX_PESSIMISTIC_UNREADWATERMARKSYNC",
            "EngineeringGuild_UnreadWatermarkSync",
            57,
            5,
            1.75,
            93.5,
            "UnreadWatermarkSync_AlumniSummit_batch_mark_read_Evt029"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_multi_device_sync_030",
            "multi_device_sync_founderpitch",
            "INDEX_COVERED_UNREADWATERMARKSYNC",
            "CyberDefenseLab_UnreadWatermarkSync",
            76,
            1,
            1.9,
            97.0,
            "UnreadWatermarkSync_FounderPitch_multi_device_sync_Evt030"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_cursor_seq_ack_031",
            "cursor_seq_ack_volunteerdrive",
            "WS_FANOUT_SHARD_UNREADWATERMARKSYNC",
            "DebateUnion_UnreadWatermarkSync",
            105,
            2,
            2.05,
            93.8,
            "UnreadWatermarkSync_VolunteerDrive_cursor_seq_ack_Evt031"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mention_badge_pri_032",
            "mention_badge_pri_cluborientation",
            "BATCH_ASYNC_JOB_UNREADWATERMARKSYNC",
            "DesignCollective_UnreadWatermarkSync",
            164,
            3,
            1.0,
            90.0,
            "UnreadWatermarkSync_ClubOrientation_mention_badge_pri_Evt032"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mute_digest_window_033",
            "mute_digest_window_certificationexam",
            "SANDBOX_WEBHOOK_UNREADWATERMARKSYNC",
            "CloudNativeChapter_UnreadWatermarkSync",
            228,
            4,
            1.15,
            86.0,
            "UnreadWatermarkSync_CertificationExam_mute_digest_window_Evt033"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_batch_mark_read_034",
            "batch_mark_read_techsymposium",
            "PDF_RENDER_POOL_UNREADWATERMARKSYNC",
            "EngineeringGuild_UnreadWatermarkSync",
            292,
            5,
            1.3,
            81.0,
            "UnreadWatermarkSync_TechSymposium_batch_mark_read_Evt034"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_multi_device_sync_035",
            "multi_device_sync_culturalfest",
            "TX_PESSIMISTIC_UNREADWATERMARKSYNC",
            "CyberDefenseLab_UnreadWatermarkSync",
            81,
            1,
            1.45,
            93.5,
            "UnreadWatermarkSync_CulturalFest_multi_device_sync_Evt035"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_cursor_seq_ack_036",
            "cursor_seq_ack_sportsleague",
            "INDEX_COVERED_UNREADWATERMARKSYNC",
            "DebateUnion_UnreadWatermarkSync",
            100,
            2,
            1.6,
            97.0,
            "UnreadWatermarkSync_SportsLeague_cursor_seq_ack_Evt036"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mention_badge_pri_037",
            "mention_badge_pri_researchcolloquium",
            "WS_FANOUT_SHARD_UNREADWATERMARKSYNC",
            "DesignCollective_UnreadWatermarkSync",
            129,
            3,
            1.75,
            93.8,
            "UnreadWatermarkSync_ResearchColloquium_mention_badge_pri_Evt037"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mute_digest_window_038",
            "mute_digest_window_opensourceday",
            "BATCH_ASYNC_JOB_UNREADWATERMARKSYNC",
            "CloudNativeChapter_UnreadWatermarkSync",
            188,
            4,
            1.9,
            90.0,
            "UnreadWatermarkSync_OpenSourceDay_mute_digest_window_Evt038"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_batch_mark_read_039",
            "batch_mark_read_keynoteplenary",
            "SANDBOX_WEBHOOK_UNREADWATERMARKSYNC",
            "EngineeringGuild_UnreadWatermarkSync",
            252,
            5,
            2.05,
            86.0,
            "UnreadWatermarkSync_KeynotePlenary_batch_mark_read_Evt039"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_multi_device_sync_040",
            "multi_device_sync_paneldebate",
            "PDF_RENDER_POOL_UNREADWATERMARKSYNC",
            "CyberDefenseLab_UnreadWatermarkSync",
            316,
            1,
            1.0,
            81.0,
            "UnreadWatermarkSync_PanelDebate_multi_device_sync_Evt040"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_cursor_seq_ack_041",
            "cursor_seq_ack_campushackathon",
            "TX_PESSIMISTIC_UNREADWATERMARKSYNC",
            "DebateUnion_UnreadWatermarkSync",
            105,
            2,
            1.15,
            93.5,
            "UnreadWatermarkSync_CampusHackathon_cursor_seq_ack_Evt041"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mention_badge_pri_042",
            "mention_badge_pri_workshoplab",
            "INDEX_COVERED_UNREADWATERMARKSYNC",
            "DesignCollective_UnreadWatermarkSync",
            40,
            3,
            1.3,
            97.0,
            "UnreadWatermarkSync_WorkshopLab_mention_badge_pri_Evt042"
        ));
        return entries;
    }

    private static List<UnreadWatermarkSyncPolicyRule> loadStageGammaPolicies() {
        List<UnreadWatermarkSyncPolicyRule> entries = new ArrayList<>(22);
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mute_digest_window_043",
            "mute_digest_window_paneldebate",
            "BATCH_ASYNC_JOB_UNREADWATERMARKSYNC",
            "FinTechForum_UnreadWatermarkSync",
            124,
            4,
            1.45,
            91.2,
            "UnreadWatermarkSync_PanelDebate_mute_digest_window_Evt043"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_batch_mark_read_044",
            "batch_mark_read_campushackathon",
            "SANDBOX_WEBHOOK_UNREADWATERMARKSYNC",
            "EntrepreneurCell_UnreadWatermarkSync",
            188,
            5,
            1.6,
            87.2,
            "UnreadWatermarkSync_CampusHackathon_batch_mark_read_Evt044"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_multi_device_sync_045",
            "multi_device_sync_workshoplab",
            "PDF_RENDER_POOL_UNREADWATERMARKSYNC",
            "RoboticsSociety_UnreadWatermarkSync",
            252,
            1,
            1.75,
            82.2,
            "UnreadWatermarkSync_WorkshopLab_multi_device_sync_Evt045"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_cursor_seq_ack_046",
            "cursor_seq_ack_careerexpo",
            "TX_PESSIMISTIC_UNREADWATERMARKSYNC",
            "DataScienceClub_UnreadWatermarkSync",
            41,
            2,
            1.9,
            94.7,
            "UnreadWatermarkSync_CareerExpo_cursor_seq_ack_Evt046"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mention_badge_pri_047",
            "mention_badge_pri_alumnisummit",
            "INDEX_COVERED_UNREADWATERMARKSYNC",
            "AthleticsCouncil_UnreadWatermarkSync",
            60,
            3,
            2.05,
            91.2,
            "UnreadWatermarkSync_AlumniSummit_mention_badge_pri_Evt047"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mute_digest_window_048",
            "mute_digest_window_founderpitch",
            "WS_FANOUT_SHARD_UNREADWATERMARKSYNC",
            "FinTechForum_UnreadWatermarkSync",
            89,
            4,
            1.0,
            95.0,
            "UnreadWatermarkSync_FounderPitch_mute_digest_window_Evt048"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_batch_mark_read_049",
            "batch_mark_read_volunteerdrive",
            "BATCH_ASYNC_JOB_UNREADWATERMARKSYNC",
            "EntrepreneurCell_UnreadWatermarkSync",
            148,
            5,
            1.15,
            91.2,
            "UnreadWatermarkSync_VolunteerDrive_batch_mark_read_Evt049"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_multi_device_sync_050",
            "multi_device_sync_cluborientation",
            "SANDBOX_WEBHOOK_UNREADWATERMARKSYNC",
            "RoboticsSociety_UnreadWatermarkSync",
            212,
            1,
            1.3,
            87.2,
            "UnreadWatermarkSync_ClubOrientation_multi_device_sync_Evt050"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_cursor_seq_ack_051",
            "cursor_seq_ack_certificationexam",
            "PDF_RENDER_POOL_UNREADWATERMARKSYNC",
            "DataScienceClub_UnreadWatermarkSync",
            276,
            2,
            1.45,
            82.2,
            "UnreadWatermarkSync_CertificationExam_cursor_seq_ack_Evt051"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mention_badge_pri_052",
            "mention_badge_pri_techsymposium",
            "TX_PESSIMISTIC_UNREADWATERMARKSYNC",
            "AthleticsCouncil_UnreadWatermarkSync",
            65,
            3,
            1.6,
            94.7,
            "UnreadWatermarkSync_TechSymposium_mention_badge_pri_Evt052"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mute_digest_window_053",
            "mute_digest_window_culturalfest",
            "INDEX_COVERED_UNREADWATERMARKSYNC",
            "FinTechForum_UnreadWatermarkSync",
            84,
            4,
            1.75,
            91.2,
            "UnreadWatermarkSync_CulturalFest_mute_digest_window_Evt053"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_batch_mark_read_054",
            "batch_mark_read_sportsleague",
            "WS_FANOUT_SHARD_UNREADWATERMARKSYNC",
            "EntrepreneurCell_UnreadWatermarkSync",
            113,
            5,
            1.9,
            95.0,
            "UnreadWatermarkSync_SportsLeague_batch_mark_read_Evt054"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_multi_device_sync_055",
            "multi_device_sync_researchcolloquium",
            "BATCH_ASYNC_JOB_UNREADWATERMARKSYNC",
            "RoboticsSociety_UnreadWatermarkSync",
            172,
            1,
            2.05,
            91.2,
            "UnreadWatermarkSync_ResearchColloquium_multi_device_sync_Evt055"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_cursor_seq_ack_056",
            "cursor_seq_ack_opensourceday",
            "SANDBOX_WEBHOOK_UNREADWATERMARKSYNC",
            "DataScienceClub_UnreadWatermarkSync",
            236,
            2,
            1.0,
            87.2,
            "UnreadWatermarkSync_OpenSourceDay_cursor_seq_ack_Evt056"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mention_badge_pri_057",
            "mention_badge_pri_keynoteplenary",
            "PDF_RENDER_POOL_UNREADWATERMARKSYNC",
            "AthleticsCouncil_UnreadWatermarkSync",
            300,
            3,
            1.15,
            82.2,
            "UnreadWatermarkSync_KeynotePlenary_mention_badge_pri_Evt057"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mute_digest_window_058",
            "mute_digest_window_paneldebate",
            "TX_PESSIMISTIC_UNREADWATERMARKSYNC",
            "FinTechForum_UnreadWatermarkSync",
            89,
            4,
            1.3,
            94.7,
            "UnreadWatermarkSync_PanelDebate_mute_digest_window_Evt058"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_batch_mark_read_059",
            "batch_mark_read_campushackathon",
            "INDEX_COVERED_UNREADWATERMARKSYNC",
            "EntrepreneurCell_UnreadWatermarkSync",
            108,
            5,
            1.45,
            91.2,
            "UnreadWatermarkSync_CampusHackathon_batch_mark_read_Evt059"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_multi_device_sync_060",
            "multi_device_sync_workshoplab",
            "WS_FANOUT_SHARD_UNREADWATERMARKSYNC",
            "RoboticsSociety_UnreadWatermarkSync",
            137,
            1,
            1.6,
            95.0,
            "UnreadWatermarkSync_WorkshopLab_multi_device_sync_Evt060"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_cursor_seq_ack_061",
            "cursor_seq_ack_careerexpo",
            "BATCH_ASYNC_JOB_UNREADWATERMARKSYNC",
            "DataScienceClub_UnreadWatermarkSync",
            196,
            2,
            1.75,
            91.2,
            "UnreadWatermarkSync_CareerExpo_cursor_seq_ack_Evt061"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mention_badge_pri_062",
            "mention_badge_pri_alumnisummit",
            "SANDBOX_WEBHOOK_UNREADWATERMARKSYNC",
            "AthleticsCouncil_UnreadWatermarkSync",
            260,
            3,
            1.9,
            87.2,
            "UnreadWatermarkSync_AlumniSummit_mention_badge_pri_Evt062"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mute_digest_window_063",
            "mute_digest_window_founderpitch",
            "PDF_RENDER_POOL_UNREADWATERMARKSYNC",
            "FinTechForum_UnreadWatermarkSync",
            240,
            4,
            2.05,
            82.2,
            "UnreadWatermarkSync_FounderPitch_mute_digest_window_Evt063"
        ));
        return entries;
    }

    private static List<UnreadWatermarkSyncPolicyRule> loadStageDeltaPolicies() {
        List<UnreadWatermarkSyncPolicyRule> entries = new ArrayList<>(22);
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_batch_mark_read_064",
            "batch_mark_read_careerexpo",
            "INDEX_COVERED_UNREADWATERMARKSYNC",
            "CyberDefenseLab_UnreadWatermarkSync",
            44,
            5,
            1.0,
            92.4,
            "UnreadWatermarkSync_CareerExpo_batch_mark_read_Evt064"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_multi_device_sync_065",
            "multi_device_sync_alumnisummit",
            "WS_FANOUT_SHARD_UNREADWATERMARKSYNC",
            "DebateUnion_UnreadWatermarkSync",
            73,
            1,
            1.15,
            89.0,
            "UnreadWatermarkSync_AlumniSummit_multi_device_sync_Evt065"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_cursor_seq_ack_066",
            "cursor_seq_ack_founderpitch",
            "BATCH_ASYNC_JOB_UNREADWATERMARKSYNC",
            "DesignCollective_UnreadWatermarkSync",
            132,
            2,
            1.3,
            92.4,
            "UnreadWatermarkSync_FounderPitch_cursor_seq_ack_Evt066"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mention_badge_pri_067",
            "mention_badge_pri_volunteerdrive",
            "SANDBOX_WEBHOOK_UNREADWATERMARKSYNC",
            "CloudNativeChapter_UnreadWatermarkSync",
            196,
            3,
            1.45,
            88.4,
            "UnreadWatermarkSync_VolunteerDrive_mention_badge_pri_Evt067"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mute_digest_window_068",
            "mute_digest_window_cluborientation",
            "PDF_RENDER_POOL_UNREADWATERMARKSYNC",
            "EngineeringGuild_UnreadWatermarkSync",
            260,
            4,
            1.6,
            83.4,
            "UnreadWatermarkSync_ClubOrientation_mute_digest_window_Evt068"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_batch_mark_read_069",
            "batch_mark_read_certificationexam",
            "TX_PESSIMISTIC_UNREADWATERMARKSYNC",
            "CyberDefenseLab_UnreadWatermarkSync",
            49,
            5,
            1.75,
            95.9,
            "UnreadWatermarkSync_CertificationExam_batch_mark_read_Evt069"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_multi_device_sync_070",
            "multi_device_sync_techsymposium",
            "INDEX_COVERED_UNREADWATERMARKSYNC",
            "DebateUnion_UnreadWatermarkSync",
            68,
            1,
            1.9,
            92.4,
            "UnreadWatermarkSync_TechSymposium_multi_device_sync_Evt070"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_cursor_seq_ack_071",
            "cursor_seq_ack_culturalfest",
            "WS_FANOUT_SHARD_UNREADWATERMARKSYNC",
            "DesignCollective_UnreadWatermarkSync",
            97,
            2,
            2.05,
            89.0,
            "UnreadWatermarkSync_CulturalFest_cursor_seq_ack_Evt071"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mention_badge_pri_072",
            "mention_badge_pri_sportsleague",
            "BATCH_ASYNC_JOB_UNREADWATERMARKSYNC",
            "CloudNativeChapter_UnreadWatermarkSync",
            156,
            3,
            1.0,
            92.4,
            "UnreadWatermarkSync_SportsLeague_mention_badge_pri_Evt072"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mute_digest_window_073",
            "mute_digest_window_researchcolloquium",
            "SANDBOX_WEBHOOK_UNREADWATERMARKSYNC",
            "EngineeringGuild_UnreadWatermarkSync",
            220,
            4,
            1.15,
            88.4,
            "UnreadWatermarkSync_ResearchColloquium_mute_digest_window_Evt073"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_batch_mark_read_074",
            "batch_mark_read_opensourceday",
            "PDF_RENDER_POOL_UNREADWATERMARKSYNC",
            "CyberDefenseLab_UnreadWatermarkSync",
            284,
            5,
            1.3,
            83.4,
            "UnreadWatermarkSync_OpenSourceDay_batch_mark_read_Evt074"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_multi_device_sync_075",
            "multi_device_sync_keynoteplenary",
            "TX_PESSIMISTIC_UNREADWATERMARKSYNC",
            "DebateUnion_UnreadWatermarkSync",
            73,
            1,
            1.45,
            95.9,
            "UnreadWatermarkSync_KeynotePlenary_multi_device_sync_Evt075"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_cursor_seq_ack_076",
            "cursor_seq_ack_paneldebate",
            "INDEX_COVERED_UNREADWATERMARKSYNC",
            "DesignCollective_UnreadWatermarkSync",
            92,
            2,
            1.6,
            92.4,
            "UnreadWatermarkSync_PanelDebate_cursor_seq_ack_Evt076"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mention_badge_pri_077",
            "mention_badge_pri_campushackathon",
            "WS_FANOUT_SHARD_UNREADWATERMARKSYNC",
            "CloudNativeChapter_UnreadWatermarkSync",
            121,
            3,
            1.75,
            89.0,
            "UnreadWatermarkSync_CampusHackathon_mention_badge_pri_Evt077"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mute_digest_window_078",
            "mute_digest_window_workshoplab",
            "BATCH_ASYNC_JOB_UNREADWATERMARKSYNC",
            "EngineeringGuild_UnreadWatermarkSync",
            180,
            4,
            1.9,
            92.4,
            "UnreadWatermarkSync_WorkshopLab_mute_digest_window_Evt078"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_batch_mark_read_079",
            "batch_mark_read_careerexpo",
            "SANDBOX_WEBHOOK_UNREADWATERMARKSYNC",
            "CyberDefenseLab_UnreadWatermarkSync",
            244,
            5,
            2.05,
            88.4,
            "UnreadWatermarkSync_CareerExpo_batch_mark_read_Evt079"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_multi_device_sync_080",
            "multi_device_sync_alumnisummit",
            "PDF_RENDER_POOL_UNREADWATERMARKSYNC",
            "DebateUnion_UnreadWatermarkSync",
            308,
            1,
            1.0,
            83.4,
            "UnreadWatermarkSync_AlumniSummit_multi_device_sync_Evt080"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_cursor_seq_ack_081",
            "cursor_seq_ack_founderpitch",
            "TX_PESSIMISTIC_UNREADWATERMARKSYNC",
            "DesignCollective_UnreadWatermarkSync",
            97,
            2,
            1.15,
            95.9,
            "UnreadWatermarkSync_FounderPitch_cursor_seq_ack_Evt081"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mention_badge_pri_082",
            "mention_badge_pri_volunteerdrive",
            "INDEX_COVERED_UNREADWATERMARKSYNC",
            "CloudNativeChapter_UnreadWatermarkSync",
            116,
            3,
            1.3,
            92.4,
            "UnreadWatermarkSync_VolunteerDrive_mention_badge_pri_Evt082"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mute_digest_window_083",
            "mute_digest_window_cluborientation",
            "WS_FANOUT_SHARD_UNREADWATERMARKSYNC",
            "EngineeringGuild_UnreadWatermarkSync",
            145,
            4,
            1.45,
            89.0,
            "UnreadWatermarkSync_ClubOrientation_mute_digest_window_Evt083"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_batch_mark_read_084",
            "batch_mark_read_certificationexam",
            "BATCH_ASYNC_JOB_UNREADWATERMARKSYNC",
            "CyberDefenseLab_UnreadWatermarkSync",
            120,
            5,
            1.6,
            92.4,
            "UnreadWatermarkSync_CertificationExam_batch_mark_read_Evt084"
        ));
        return entries;
    }

    private static List<UnreadWatermarkSyncPolicyRule> loadStageEpsilonPolicies() {
        List<UnreadWatermarkSyncPolicyRule> entries = new ArrayList<>(22);
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_multi_device_sync_085",
            "multi_device_sync_volunteerdrive",
            "PDF_RENDER_POOL_UNREADWATERMARKSYNC",
            "DataScienceClub_UnreadWatermarkSync",
            244,
            1,
            1.75,
            84.6,
            "UnreadWatermarkSync_VolunteerDrive_multi_device_sync_Evt085"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_cursor_seq_ack_086",
            "cursor_seq_ack_cluborientation",
            "TX_PESSIMISTIC_UNREADWATERMARKSYNC",
            "AthleticsCouncil_UnreadWatermarkSync",
            33,
            2,
            1.9,
            97.0,
            "UnreadWatermarkSync_ClubOrientation_cursor_seq_ack_Evt086"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mention_badge_pri_087",
            "mention_badge_pri_certificationexam",
            "INDEX_COVERED_UNREADWATERMARKSYNC",
            "FinTechForum_UnreadWatermarkSync",
            52,
            3,
            2.05,
            93.6,
            "UnreadWatermarkSync_CertificationExam_mention_badge_pri_Evt087"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mute_digest_window_088",
            "mute_digest_window_techsymposium",
            "WS_FANOUT_SHARD_UNREADWATERMARKSYNC",
            "EntrepreneurCell_UnreadWatermarkSync",
            81,
            4,
            1.0,
            90.2,
            "UnreadWatermarkSync_TechSymposium_mute_digest_window_Evt088"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_batch_mark_read_089",
            "batch_mark_read_culturalfest",
            "BATCH_ASYNC_JOB_UNREADWATERMARKSYNC",
            "RoboticsSociety_UnreadWatermarkSync",
            140,
            5,
            1.15,
            86.4,
            "UnreadWatermarkSync_CulturalFest_batch_mark_read_Evt089"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_multi_device_sync_090",
            "multi_device_sync_sportsleague",
            "SANDBOX_WEBHOOK_UNREADWATERMARKSYNC",
            "DataScienceClub_UnreadWatermarkSync",
            204,
            1,
            1.3,
            89.6,
            "UnreadWatermarkSync_SportsLeague_multi_device_sync_Evt090"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_cursor_seq_ack_091",
            "cursor_seq_ack_researchcolloquium",
            "PDF_RENDER_POOL_UNREADWATERMARKSYNC",
            "AthleticsCouncil_UnreadWatermarkSync",
            268,
            2,
            1.45,
            84.6,
            "UnreadWatermarkSync_ResearchColloquium_cursor_seq_ack_Evt091"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mention_badge_pri_092",
            "mention_badge_pri_opensourceday",
            "TX_PESSIMISTIC_UNREADWATERMARKSYNC",
            "FinTechForum_UnreadWatermarkSync",
            57,
            3,
            1.6,
            97.0,
            "UnreadWatermarkSync_OpenSourceDay_mention_badge_pri_Evt092"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mute_digest_window_093",
            "mute_digest_window_keynoteplenary",
            "INDEX_COVERED_UNREADWATERMARKSYNC",
            "EntrepreneurCell_UnreadWatermarkSync",
            76,
            4,
            1.75,
            93.6,
            "UnreadWatermarkSync_KeynotePlenary_mute_digest_window_Evt093"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_batch_mark_read_094",
            "batch_mark_read_paneldebate",
            "WS_FANOUT_SHARD_UNREADWATERMARKSYNC",
            "RoboticsSociety_UnreadWatermarkSync",
            105,
            5,
            1.9,
            90.2,
            "UnreadWatermarkSync_PanelDebate_batch_mark_read_Evt094"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_multi_device_sync_095",
            "multi_device_sync_campushackathon",
            "BATCH_ASYNC_JOB_UNREADWATERMARKSYNC",
            "DataScienceClub_UnreadWatermarkSync",
            164,
            1,
            2.05,
            86.4,
            "UnreadWatermarkSync_CampusHackathon_multi_device_sync_Evt095"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_cursor_seq_ack_096",
            "cursor_seq_ack_workshoplab",
            "SANDBOX_WEBHOOK_UNREADWATERMARKSYNC",
            "AthleticsCouncil_UnreadWatermarkSync",
            228,
            2,
            1.0,
            89.6,
            "UnreadWatermarkSync_WorkshopLab_cursor_seq_ack_Evt096"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mention_badge_pri_097",
            "mention_badge_pri_careerexpo",
            "PDF_RENDER_POOL_UNREADWATERMARKSYNC",
            "FinTechForum_UnreadWatermarkSync",
            292,
            3,
            1.15,
            84.6,
            "UnreadWatermarkSync_CareerExpo_mention_badge_pri_Evt097"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mute_digest_window_098",
            "mute_digest_window_alumnisummit",
            "TX_PESSIMISTIC_UNREADWATERMARKSYNC",
            "EntrepreneurCell_UnreadWatermarkSync",
            81,
            4,
            1.3,
            97.0,
            "UnreadWatermarkSync_AlumniSummit_mute_digest_window_Evt098"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_batch_mark_read_099",
            "batch_mark_read_founderpitch",
            "INDEX_COVERED_UNREADWATERMARKSYNC",
            "RoboticsSociety_UnreadWatermarkSync",
            100,
            5,
            1.45,
            93.6,
            "UnreadWatermarkSync_FounderPitch_batch_mark_read_Evt099"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_multi_device_sync_100",
            "multi_device_sync_volunteerdrive",
            "WS_FANOUT_SHARD_UNREADWATERMARKSYNC",
            "DataScienceClub_UnreadWatermarkSync",
            129,
            1,
            1.6,
            90.2,
            "UnreadWatermarkSync_VolunteerDrive_multi_device_sync_Evt100"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_cursor_seq_ack_101",
            "cursor_seq_ack_cluborientation",
            "BATCH_ASYNC_JOB_UNREADWATERMARKSYNC",
            "AthleticsCouncil_UnreadWatermarkSync",
            188,
            2,
            1.75,
            86.4,
            "UnreadWatermarkSync_ClubOrientation_cursor_seq_ack_Evt101"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mention_badge_pri_102",
            "mention_badge_pri_certificationexam",
            "SANDBOX_WEBHOOK_UNREADWATERMARKSYNC",
            "FinTechForum_UnreadWatermarkSync",
            252,
            3,
            1.9,
            89.6,
            "UnreadWatermarkSync_CertificationExam_mention_badge_pri_Evt102"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_mute_digest_window_103",
            "mute_digest_window_techsymposium",
            "PDF_RENDER_POOL_UNREADWATERMARKSYNC",
            "EntrepreneurCell_UnreadWatermarkSync",
            316,
            4,
            2.05,
            84.6,
            "UnreadWatermarkSync_TechSymposium_mute_digest_window_Evt103"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_batch_mark_read_104",
            "batch_mark_read_culturalfest",
            "TX_PESSIMISTIC_UNREADWATERMARKSYNC",
            "RoboticsSociety_UnreadWatermarkSync",
            105,
            5,
            1.0,
            97.0,
            "UnreadWatermarkSync_CulturalFest_batch_mark_read_Evt104"
        ));
        entries.add(new UnreadWatermarkSyncPolicyRule(
            "es_unread_watermark_sync_multi_device_sync_105",
            "multi_device_sync_sportsleague",
            "INDEX_COVERED_UNREADWATERMARKSYNC",
            "DataScienceClub_UnreadWatermarkSync",
            40,
            1,
            1.15,
            93.6,
            "UnreadWatermarkSync_SportsLeague_multi_device_sync_Evt105"
        ));
        return entries;
    }

    public double computeUnreadWatermarkSyncCursorSeqAckSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for UnreadWatermarkSync.cursor_seq_ack");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeUnreadWatermarkSyncMentionBadgePriSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for UnreadWatermarkSync.mention_badge_pri");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeUnreadWatermarkSyncMuteDigestWindowSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for UnreadWatermarkSync.mute_digest_window");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeUnreadWatermarkSyncBatchMarkReadSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for UnreadWatermarkSync.batch_mark_read");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeUnreadWatermarkSyncMultiDeviceSyncSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for UnreadWatermarkSync.multi_device_sync");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
