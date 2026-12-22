package com.eventsphere.domain.platformsecurity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class WebhookHmacReplayDomainService {

    public record WebhookHmacReplayPolicyRule(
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

    public record WebhookHmacReplayAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<WebhookHmacReplayPolicyRule> violations
    ) {}

    private final Map<String, WebhookHmacReplayPolicyRule> policyCatalog = new LinkedHashMap<>();

    public WebhookHmacReplayDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<WebhookHmacReplayPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public WebhookHmacReplayAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<WebhookHmacReplayPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new WebhookHmacReplayAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<WebhookHmacReplayPolicyRule> loadStageAlphaPolicies() {
        List<WebhookHmacReplayPolicyRule> entries = new ArrayList<>(22);
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_timestamp_300s_cap_001",
            "timestamp_300s_cap_techsymposium",
            "INDEX_COVERED_WEBHOOKHMACREPLAY",
            "RoboticsSociety_WebhookHmacReplay",
            44,
            2,
            1.15,
            96.0,
            "WebhookHmacReplay_TechSymposium_timestamp_300s_cap_Evt001"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_nonce_cache_set_002",
            "nonce_cache_set_culturalfest",
            "WS_FANOUT_SHARD_WEBHOOKHMACREPLAY",
            "DataScienceClub_WebhookHmacReplay",
            73,
            3,
            1.3,
            92.6,
            "WebhookHmacReplay_CulturalFest_nonce_cache_set_Evt002"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_sha256_body_digest_003",
            "sha256_body_digest_sportsleague",
            "BATCH_ASYNC_JOB_WEBHOOKHMACREPLAY",
            "AthleticsCouncil_WebhookHmacReplay",
            132,
            4,
            1.45,
            88.8,
            "WebhookHmacReplay_SportsLeague_sha256_body_digest_Evt003"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_ip_cidr_allowlist_004",
            "ip_cidr_allowlist_researchcolloquium",
            "SANDBOX_WEBHOOK_WEBHOOKHMACREPLAY",
            "FinTechForum_WebhookHmacReplay",
            196,
            5,
            1.6,
            84.8,
            "WebhookHmacReplay_ResearchColloquium_ip_cidr_allowlist_Evt004"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_dlq_alert_005",
            "dlq_alert_opensourceday",
            "PDF_RENDER_POOL_WEBHOOKHMACREPLAY",
            "EntrepreneurCell_WebhookHmacReplay",
            260,
            1,
            1.75,
            79.8,
            "WebhookHmacReplay_OpenSourceDay_dlq_alert_Evt005"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_timestamp_300s_cap_006",
            "timestamp_300s_cap_keynoteplenary",
            "TX_PESSIMISTIC_WEBHOOKHMACREPLAY",
            "RoboticsSociety_WebhookHmacReplay",
            49,
            2,
            1.9,
            97.0,
            "WebhookHmacReplay_KeynotePlenary_timestamp_300s_cap_Evt006"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_nonce_cache_set_007",
            "nonce_cache_set_paneldebate",
            "INDEX_COVERED_WEBHOOKHMACREPLAY",
            "DataScienceClub_WebhookHmacReplay",
            68,
            3,
            2.05,
            96.0,
            "WebhookHmacReplay_PanelDebate_nonce_cache_set_Evt007"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_sha256_body_digest_008",
            "sha256_body_digest_campushackathon",
            "WS_FANOUT_SHARD_WEBHOOKHMACREPLAY",
            "AthleticsCouncil_WebhookHmacReplay",
            97,
            4,
            1.0,
            92.6,
            "WebhookHmacReplay_CampusHackathon_sha256_body_digest_Evt008"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_ip_cidr_allowlist_009",
            "ip_cidr_allowlist_workshoplab",
            "BATCH_ASYNC_JOB_WEBHOOKHMACREPLAY",
            "FinTechForum_WebhookHmacReplay",
            156,
            5,
            1.15,
            88.8,
            "WebhookHmacReplay_WorkshopLab_ip_cidr_allowlist_Evt009"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_dlq_alert_010",
            "dlq_alert_careerexpo",
            "SANDBOX_WEBHOOK_WEBHOOKHMACREPLAY",
            "EntrepreneurCell_WebhookHmacReplay",
            220,
            1,
            1.3,
            84.8,
            "WebhookHmacReplay_CareerExpo_dlq_alert_Evt010"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_timestamp_300s_cap_011",
            "timestamp_300s_cap_alumnisummit",
            "PDF_RENDER_POOL_WEBHOOKHMACREPLAY",
            "RoboticsSociety_WebhookHmacReplay",
            284,
            2,
            1.45,
            79.8,
            "WebhookHmacReplay_AlumniSummit_timestamp_300s_cap_Evt011"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_nonce_cache_set_012",
            "nonce_cache_set_founderpitch",
            "TX_PESSIMISTIC_WEBHOOKHMACREPLAY",
            "DataScienceClub_WebhookHmacReplay",
            73,
            3,
            1.6,
            97.0,
            "WebhookHmacReplay_FounderPitch_nonce_cache_set_Evt012"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_sha256_body_digest_013",
            "sha256_body_digest_volunteerdrive",
            "INDEX_COVERED_WEBHOOKHMACREPLAY",
            "AthleticsCouncil_WebhookHmacReplay",
            92,
            4,
            1.75,
            96.0,
            "WebhookHmacReplay_VolunteerDrive_sha256_body_digest_Evt013"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_ip_cidr_allowlist_014",
            "ip_cidr_allowlist_cluborientation",
            "WS_FANOUT_SHARD_WEBHOOKHMACREPLAY",
            "FinTechForum_WebhookHmacReplay",
            121,
            5,
            1.9,
            92.6,
            "WebhookHmacReplay_ClubOrientation_ip_cidr_allowlist_Evt014"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_dlq_alert_015",
            "dlq_alert_certificationexam",
            "BATCH_ASYNC_JOB_WEBHOOKHMACREPLAY",
            "EntrepreneurCell_WebhookHmacReplay",
            180,
            1,
            2.05,
            88.8,
            "WebhookHmacReplay_CertificationExam_dlq_alert_Evt015"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_timestamp_300s_cap_016",
            "timestamp_300s_cap_techsymposium",
            "SANDBOX_WEBHOOK_WEBHOOKHMACREPLAY",
            "RoboticsSociety_WebhookHmacReplay",
            244,
            2,
            1.0,
            84.8,
            "WebhookHmacReplay_TechSymposium_timestamp_300s_cap_Evt016"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_nonce_cache_set_017",
            "nonce_cache_set_culturalfest",
            "PDF_RENDER_POOL_WEBHOOKHMACREPLAY",
            "DataScienceClub_WebhookHmacReplay",
            308,
            3,
            1.15,
            79.8,
            "WebhookHmacReplay_CulturalFest_nonce_cache_set_Evt017"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_sha256_body_digest_018",
            "sha256_body_digest_sportsleague",
            "TX_PESSIMISTIC_WEBHOOKHMACREPLAY",
            "AthleticsCouncil_WebhookHmacReplay",
            97,
            4,
            1.3,
            97.0,
            "WebhookHmacReplay_SportsLeague_sha256_body_digest_Evt018"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_ip_cidr_allowlist_019",
            "ip_cidr_allowlist_researchcolloquium",
            "INDEX_COVERED_WEBHOOKHMACREPLAY",
            "FinTechForum_WebhookHmacReplay",
            116,
            5,
            1.45,
            96.0,
            "WebhookHmacReplay_ResearchColloquium_ip_cidr_allowlist_Evt019"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_dlq_alert_020",
            "dlq_alert_opensourceday",
            "WS_FANOUT_SHARD_WEBHOOKHMACREPLAY",
            "EntrepreneurCell_WebhookHmacReplay",
            145,
            1,
            1.6,
            92.6,
            "WebhookHmacReplay_OpenSourceDay_dlq_alert_Evt020"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_timestamp_300s_cap_021",
            "timestamp_300s_cap_keynoteplenary",
            "BATCH_ASYNC_JOB_WEBHOOKHMACREPLAY",
            "RoboticsSociety_WebhookHmacReplay",
            120,
            2,
            1.75,
            88.8,
            "WebhookHmacReplay_KeynotePlenary_timestamp_300s_cap_Evt021"
        ));
        return entries;
    }

    private static List<WebhookHmacReplayPolicyRule> loadStageBetaPolicies() {
        List<WebhookHmacReplayPolicyRule> entries = new ArrayList<>(22);
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_nonce_cache_set_022",
            "nonce_cache_set_researchcolloquium",
            "PDF_RENDER_POOL_WEBHOOKHMACREPLAY",
            "DesignCollective_WebhookHmacReplay",
            244,
            3,
            1.9,
            81.0,
            "WebhookHmacReplay_ResearchColloquium_nonce_cache_set_Evt022"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_sha256_body_digest_023",
            "sha256_body_digest_opensourceday",
            "TX_PESSIMISTIC_WEBHOOKHMACREPLAY",
            "CloudNativeChapter_WebhookHmacReplay",
            33,
            4,
            2.05,
            93.5,
            "WebhookHmacReplay_OpenSourceDay_sha256_body_digest_Evt023"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_ip_cidr_allowlist_024",
            "ip_cidr_allowlist_keynoteplenary",
            "INDEX_COVERED_WEBHOOKHMACREPLAY",
            "EngineeringGuild_WebhookHmacReplay",
            52,
            5,
            1.0,
            97.0,
            "WebhookHmacReplay_KeynotePlenary_ip_cidr_allowlist_Evt024"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_dlq_alert_025",
            "dlq_alert_paneldebate",
            "WS_FANOUT_SHARD_WEBHOOKHMACREPLAY",
            "CyberDefenseLab_WebhookHmacReplay",
            81,
            1,
            1.15,
            93.8,
            "WebhookHmacReplay_PanelDebate_dlq_alert_Evt025"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_timestamp_300s_cap_026",
            "timestamp_300s_cap_campushackathon",
            "BATCH_ASYNC_JOB_WEBHOOKHMACREPLAY",
            "DebateUnion_WebhookHmacReplay",
            140,
            2,
            1.3,
            90.0,
            "WebhookHmacReplay_CampusHackathon_timestamp_300s_cap_Evt026"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_nonce_cache_set_027",
            "nonce_cache_set_workshoplab",
            "SANDBOX_WEBHOOK_WEBHOOKHMACREPLAY",
            "DesignCollective_WebhookHmacReplay",
            204,
            3,
            1.45,
            86.0,
            "WebhookHmacReplay_WorkshopLab_nonce_cache_set_Evt027"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_sha256_body_digest_028",
            "sha256_body_digest_careerexpo",
            "PDF_RENDER_POOL_WEBHOOKHMACREPLAY",
            "CloudNativeChapter_WebhookHmacReplay",
            268,
            4,
            1.6,
            81.0,
            "WebhookHmacReplay_CareerExpo_sha256_body_digest_Evt028"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_ip_cidr_allowlist_029",
            "ip_cidr_allowlist_alumnisummit",
            "TX_PESSIMISTIC_WEBHOOKHMACREPLAY",
            "EngineeringGuild_WebhookHmacReplay",
            57,
            5,
            1.75,
            93.5,
            "WebhookHmacReplay_AlumniSummit_ip_cidr_allowlist_Evt029"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_dlq_alert_030",
            "dlq_alert_founderpitch",
            "INDEX_COVERED_WEBHOOKHMACREPLAY",
            "CyberDefenseLab_WebhookHmacReplay",
            76,
            1,
            1.9,
            97.0,
            "WebhookHmacReplay_FounderPitch_dlq_alert_Evt030"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_timestamp_300s_cap_031",
            "timestamp_300s_cap_volunteerdrive",
            "WS_FANOUT_SHARD_WEBHOOKHMACREPLAY",
            "DebateUnion_WebhookHmacReplay",
            105,
            2,
            2.05,
            93.8,
            "WebhookHmacReplay_VolunteerDrive_timestamp_300s_cap_Evt031"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_nonce_cache_set_032",
            "nonce_cache_set_cluborientation",
            "BATCH_ASYNC_JOB_WEBHOOKHMACREPLAY",
            "DesignCollective_WebhookHmacReplay",
            164,
            3,
            1.0,
            90.0,
            "WebhookHmacReplay_ClubOrientation_nonce_cache_set_Evt032"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_sha256_body_digest_033",
            "sha256_body_digest_certificationexam",
            "SANDBOX_WEBHOOK_WEBHOOKHMACREPLAY",
            "CloudNativeChapter_WebhookHmacReplay",
            228,
            4,
            1.15,
            86.0,
            "WebhookHmacReplay_CertificationExam_sha256_body_digest_Evt033"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_ip_cidr_allowlist_034",
            "ip_cidr_allowlist_techsymposium",
            "PDF_RENDER_POOL_WEBHOOKHMACREPLAY",
            "EngineeringGuild_WebhookHmacReplay",
            292,
            5,
            1.3,
            81.0,
            "WebhookHmacReplay_TechSymposium_ip_cidr_allowlist_Evt034"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_dlq_alert_035",
            "dlq_alert_culturalfest",
            "TX_PESSIMISTIC_WEBHOOKHMACREPLAY",
            "CyberDefenseLab_WebhookHmacReplay",
            81,
            1,
            1.45,
            93.5,
            "WebhookHmacReplay_CulturalFest_dlq_alert_Evt035"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_timestamp_300s_cap_036",
            "timestamp_300s_cap_sportsleague",
            "INDEX_COVERED_WEBHOOKHMACREPLAY",
            "DebateUnion_WebhookHmacReplay",
            100,
            2,
            1.6,
            97.0,
            "WebhookHmacReplay_SportsLeague_timestamp_300s_cap_Evt036"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_nonce_cache_set_037",
            "nonce_cache_set_researchcolloquium",
            "WS_FANOUT_SHARD_WEBHOOKHMACREPLAY",
            "DesignCollective_WebhookHmacReplay",
            129,
            3,
            1.75,
            93.8,
            "WebhookHmacReplay_ResearchColloquium_nonce_cache_set_Evt037"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_sha256_body_digest_038",
            "sha256_body_digest_opensourceday",
            "BATCH_ASYNC_JOB_WEBHOOKHMACREPLAY",
            "CloudNativeChapter_WebhookHmacReplay",
            188,
            4,
            1.9,
            90.0,
            "WebhookHmacReplay_OpenSourceDay_sha256_body_digest_Evt038"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_ip_cidr_allowlist_039",
            "ip_cidr_allowlist_keynoteplenary",
            "SANDBOX_WEBHOOK_WEBHOOKHMACREPLAY",
            "EngineeringGuild_WebhookHmacReplay",
            252,
            5,
            2.05,
            86.0,
            "WebhookHmacReplay_KeynotePlenary_ip_cidr_allowlist_Evt039"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_dlq_alert_040",
            "dlq_alert_paneldebate",
            "PDF_RENDER_POOL_WEBHOOKHMACREPLAY",
            "CyberDefenseLab_WebhookHmacReplay",
            316,
            1,
            1.0,
            81.0,
            "WebhookHmacReplay_PanelDebate_dlq_alert_Evt040"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_timestamp_300s_cap_041",
            "timestamp_300s_cap_campushackathon",
            "TX_PESSIMISTIC_WEBHOOKHMACREPLAY",
            "DebateUnion_WebhookHmacReplay",
            105,
            2,
            1.15,
            93.5,
            "WebhookHmacReplay_CampusHackathon_timestamp_300s_cap_Evt041"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_nonce_cache_set_042",
            "nonce_cache_set_workshoplab",
            "INDEX_COVERED_WEBHOOKHMACREPLAY",
            "DesignCollective_WebhookHmacReplay",
            40,
            3,
            1.3,
            97.0,
            "WebhookHmacReplay_WorkshopLab_nonce_cache_set_Evt042"
        ));
        return entries;
    }

    private static List<WebhookHmacReplayPolicyRule> loadStageGammaPolicies() {
        List<WebhookHmacReplayPolicyRule> entries = new ArrayList<>(22);
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_sha256_body_digest_043",
            "sha256_body_digest_paneldebate",
            "BATCH_ASYNC_JOB_WEBHOOKHMACREPLAY",
            "FinTechForum_WebhookHmacReplay",
            124,
            4,
            1.45,
            91.2,
            "WebhookHmacReplay_PanelDebate_sha256_body_digest_Evt043"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_ip_cidr_allowlist_044",
            "ip_cidr_allowlist_campushackathon",
            "SANDBOX_WEBHOOK_WEBHOOKHMACREPLAY",
            "EntrepreneurCell_WebhookHmacReplay",
            188,
            5,
            1.6,
            87.2,
            "WebhookHmacReplay_CampusHackathon_ip_cidr_allowlist_Evt044"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_dlq_alert_045",
            "dlq_alert_workshoplab",
            "PDF_RENDER_POOL_WEBHOOKHMACREPLAY",
            "RoboticsSociety_WebhookHmacReplay",
            252,
            1,
            1.75,
            82.2,
            "WebhookHmacReplay_WorkshopLab_dlq_alert_Evt045"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_timestamp_300s_cap_046",
            "timestamp_300s_cap_careerexpo",
            "TX_PESSIMISTIC_WEBHOOKHMACREPLAY",
            "DataScienceClub_WebhookHmacReplay",
            41,
            2,
            1.9,
            94.7,
            "WebhookHmacReplay_CareerExpo_timestamp_300s_cap_Evt046"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_nonce_cache_set_047",
            "nonce_cache_set_alumnisummit",
            "INDEX_COVERED_WEBHOOKHMACREPLAY",
            "AthleticsCouncil_WebhookHmacReplay",
            60,
            3,
            2.05,
            91.2,
            "WebhookHmacReplay_AlumniSummit_nonce_cache_set_Evt047"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_sha256_body_digest_048",
            "sha256_body_digest_founderpitch",
            "WS_FANOUT_SHARD_WEBHOOKHMACREPLAY",
            "FinTechForum_WebhookHmacReplay",
            89,
            4,
            1.0,
            95.0,
            "WebhookHmacReplay_FounderPitch_sha256_body_digest_Evt048"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_ip_cidr_allowlist_049",
            "ip_cidr_allowlist_volunteerdrive",
            "BATCH_ASYNC_JOB_WEBHOOKHMACREPLAY",
            "EntrepreneurCell_WebhookHmacReplay",
            148,
            5,
            1.15,
            91.2,
            "WebhookHmacReplay_VolunteerDrive_ip_cidr_allowlist_Evt049"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_dlq_alert_050",
            "dlq_alert_cluborientation",
            "SANDBOX_WEBHOOK_WEBHOOKHMACREPLAY",
            "RoboticsSociety_WebhookHmacReplay",
            212,
            1,
            1.3,
            87.2,
            "WebhookHmacReplay_ClubOrientation_dlq_alert_Evt050"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_timestamp_300s_cap_051",
            "timestamp_300s_cap_certificationexam",
            "PDF_RENDER_POOL_WEBHOOKHMACREPLAY",
            "DataScienceClub_WebhookHmacReplay",
            276,
            2,
            1.45,
            82.2,
            "WebhookHmacReplay_CertificationExam_timestamp_300s_cap_Evt051"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_nonce_cache_set_052",
            "nonce_cache_set_techsymposium",
            "TX_PESSIMISTIC_WEBHOOKHMACREPLAY",
            "AthleticsCouncil_WebhookHmacReplay",
            65,
            3,
            1.6,
            94.7,
            "WebhookHmacReplay_TechSymposium_nonce_cache_set_Evt052"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_sha256_body_digest_053",
            "sha256_body_digest_culturalfest",
            "INDEX_COVERED_WEBHOOKHMACREPLAY",
            "FinTechForum_WebhookHmacReplay",
            84,
            4,
            1.75,
            91.2,
            "WebhookHmacReplay_CulturalFest_sha256_body_digest_Evt053"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_ip_cidr_allowlist_054",
            "ip_cidr_allowlist_sportsleague",
            "WS_FANOUT_SHARD_WEBHOOKHMACREPLAY",
            "EntrepreneurCell_WebhookHmacReplay",
            113,
            5,
            1.9,
            95.0,
            "WebhookHmacReplay_SportsLeague_ip_cidr_allowlist_Evt054"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_dlq_alert_055",
            "dlq_alert_researchcolloquium",
            "BATCH_ASYNC_JOB_WEBHOOKHMACREPLAY",
            "RoboticsSociety_WebhookHmacReplay",
            172,
            1,
            2.05,
            91.2,
            "WebhookHmacReplay_ResearchColloquium_dlq_alert_Evt055"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_timestamp_300s_cap_056",
            "timestamp_300s_cap_opensourceday",
            "SANDBOX_WEBHOOK_WEBHOOKHMACREPLAY",
            "DataScienceClub_WebhookHmacReplay",
            236,
            2,
            1.0,
            87.2,
            "WebhookHmacReplay_OpenSourceDay_timestamp_300s_cap_Evt056"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_nonce_cache_set_057",
            "nonce_cache_set_keynoteplenary",
            "PDF_RENDER_POOL_WEBHOOKHMACREPLAY",
            "AthleticsCouncil_WebhookHmacReplay",
            300,
            3,
            1.15,
            82.2,
            "WebhookHmacReplay_KeynotePlenary_nonce_cache_set_Evt057"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_sha256_body_digest_058",
            "sha256_body_digest_paneldebate",
            "TX_PESSIMISTIC_WEBHOOKHMACREPLAY",
            "FinTechForum_WebhookHmacReplay",
            89,
            4,
            1.3,
            94.7,
            "WebhookHmacReplay_PanelDebate_sha256_body_digest_Evt058"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_ip_cidr_allowlist_059",
            "ip_cidr_allowlist_campushackathon",
            "INDEX_COVERED_WEBHOOKHMACREPLAY",
            "EntrepreneurCell_WebhookHmacReplay",
            108,
            5,
            1.45,
            91.2,
            "WebhookHmacReplay_CampusHackathon_ip_cidr_allowlist_Evt059"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_dlq_alert_060",
            "dlq_alert_workshoplab",
            "WS_FANOUT_SHARD_WEBHOOKHMACREPLAY",
            "RoboticsSociety_WebhookHmacReplay",
            137,
            1,
            1.6,
            95.0,
            "WebhookHmacReplay_WorkshopLab_dlq_alert_Evt060"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_timestamp_300s_cap_061",
            "timestamp_300s_cap_careerexpo",
            "BATCH_ASYNC_JOB_WEBHOOKHMACREPLAY",
            "DataScienceClub_WebhookHmacReplay",
            196,
            2,
            1.75,
            91.2,
            "WebhookHmacReplay_CareerExpo_timestamp_300s_cap_Evt061"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_nonce_cache_set_062",
            "nonce_cache_set_alumnisummit",
            "SANDBOX_WEBHOOK_WEBHOOKHMACREPLAY",
            "AthleticsCouncil_WebhookHmacReplay",
            260,
            3,
            1.9,
            87.2,
            "WebhookHmacReplay_AlumniSummit_nonce_cache_set_Evt062"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_sha256_body_digest_063",
            "sha256_body_digest_founderpitch",
            "PDF_RENDER_POOL_WEBHOOKHMACREPLAY",
            "FinTechForum_WebhookHmacReplay",
            240,
            4,
            2.05,
            82.2,
            "WebhookHmacReplay_FounderPitch_sha256_body_digest_Evt063"
        ));
        return entries;
    }

    private static List<WebhookHmacReplayPolicyRule> loadStageDeltaPolicies() {
        List<WebhookHmacReplayPolicyRule> entries = new ArrayList<>(22);
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_ip_cidr_allowlist_064",
            "ip_cidr_allowlist_careerexpo",
            "INDEX_COVERED_WEBHOOKHMACREPLAY",
            "CyberDefenseLab_WebhookHmacReplay",
            44,
            5,
            1.0,
            92.4,
            "WebhookHmacReplay_CareerExpo_ip_cidr_allowlist_Evt064"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_dlq_alert_065",
            "dlq_alert_alumnisummit",
            "WS_FANOUT_SHARD_WEBHOOKHMACREPLAY",
            "DebateUnion_WebhookHmacReplay",
            73,
            1,
            1.15,
            89.0,
            "WebhookHmacReplay_AlumniSummit_dlq_alert_Evt065"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_timestamp_300s_cap_066",
            "timestamp_300s_cap_founderpitch",
            "BATCH_ASYNC_JOB_WEBHOOKHMACREPLAY",
            "DesignCollective_WebhookHmacReplay",
            132,
            2,
            1.3,
            92.4,
            "WebhookHmacReplay_FounderPitch_timestamp_300s_cap_Evt066"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_nonce_cache_set_067",
            "nonce_cache_set_volunteerdrive",
            "SANDBOX_WEBHOOK_WEBHOOKHMACREPLAY",
            "CloudNativeChapter_WebhookHmacReplay",
            196,
            3,
            1.45,
            88.4,
            "WebhookHmacReplay_VolunteerDrive_nonce_cache_set_Evt067"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_sha256_body_digest_068",
            "sha256_body_digest_cluborientation",
            "PDF_RENDER_POOL_WEBHOOKHMACREPLAY",
            "EngineeringGuild_WebhookHmacReplay",
            260,
            4,
            1.6,
            83.4,
            "WebhookHmacReplay_ClubOrientation_sha256_body_digest_Evt068"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_ip_cidr_allowlist_069",
            "ip_cidr_allowlist_certificationexam",
            "TX_PESSIMISTIC_WEBHOOKHMACREPLAY",
            "CyberDefenseLab_WebhookHmacReplay",
            49,
            5,
            1.75,
            95.9,
            "WebhookHmacReplay_CertificationExam_ip_cidr_allowlist_Evt069"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_dlq_alert_070",
            "dlq_alert_techsymposium",
            "INDEX_COVERED_WEBHOOKHMACREPLAY",
            "DebateUnion_WebhookHmacReplay",
            68,
            1,
            1.9,
            92.4,
            "WebhookHmacReplay_TechSymposium_dlq_alert_Evt070"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_timestamp_300s_cap_071",
            "timestamp_300s_cap_culturalfest",
            "WS_FANOUT_SHARD_WEBHOOKHMACREPLAY",
            "DesignCollective_WebhookHmacReplay",
            97,
            2,
            2.05,
            89.0,
            "WebhookHmacReplay_CulturalFest_timestamp_300s_cap_Evt071"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_nonce_cache_set_072",
            "nonce_cache_set_sportsleague",
            "BATCH_ASYNC_JOB_WEBHOOKHMACREPLAY",
            "CloudNativeChapter_WebhookHmacReplay",
            156,
            3,
            1.0,
            92.4,
            "WebhookHmacReplay_SportsLeague_nonce_cache_set_Evt072"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_sha256_body_digest_073",
            "sha256_body_digest_researchcolloquium",
            "SANDBOX_WEBHOOK_WEBHOOKHMACREPLAY",
            "EngineeringGuild_WebhookHmacReplay",
            220,
            4,
            1.15,
            88.4,
            "WebhookHmacReplay_ResearchColloquium_sha256_body_digest_Evt073"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_ip_cidr_allowlist_074",
            "ip_cidr_allowlist_opensourceday",
            "PDF_RENDER_POOL_WEBHOOKHMACREPLAY",
            "CyberDefenseLab_WebhookHmacReplay",
            284,
            5,
            1.3,
            83.4,
            "WebhookHmacReplay_OpenSourceDay_ip_cidr_allowlist_Evt074"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_dlq_alert_075",
            "dlq_alert_keynoteplenary",
            "TX_PESSIMISTIC_WEBHOOKHMACREPLAY",
            "DebateUnion_WebhookHmacReplay",
            73,
            1,
            1.45,
            95.9,
            "WebhookHmacReplay_KeynotePlenary_dlq_alert_Evt075"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_timestamp_300s_cap_076",
            "timestamp_300s_cap_paneldebate",
            "INDEX_COVERED_WEBHOOKHMACREPLAY",
            "DesignCollective_WebhookHmacReplay",
            92,
            2,
            1.6,
            92.4,
            "WebhookHmacReplay_PanelDebate_timestamp_300s_cap_Evt076"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_nonce_cache_set_077",
            "nonce_cache_set_campushackathon",
            "WS_FANOUT_SHARD_WEBHOOKHMACREPLAY",
            "CloudNativeChapter_WebhookHmacReplay",
            121,
            3,
            1.75,
            89.0,
            "WebhookHmacReplay_CampusHackathon_nonce_cache_set_Evt077"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_sha256_body_digest_078",
            "sha256_body_digest_workshoplab",
            "BATCH_ASYNC_JOB_WEBHOOKHMACREPLAY",
            "EngineeringGuild_WebhookHmacReplay",
            180,
            4,
            1.9,
            92.4,
            "WebhookHmacReplay_WorkshopLab_sha256_body_digest_Evt078"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_ip_cidr_allowlist_079",
            "ip_cidr_allowlist_careerexpo",
            "SANDBOX_WEBHOOK_WEBHOOKHMACREPLAY",
            "CyberDefenseLab_WebhookHmacReplay",
            244,
            5,
            2.05,
            88.4,
            "WebhookHmacReplay_CareerExpo_ip_cidr_allowlist_Evt079"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_dlq_alert_080",
            "dlq_alert_alumnisummit",
            "PDF_RENDER_POOL_WEBHOOKHMACREPLAY",
            "DebateUnion_WebhookHmacReplay",
            308,
            1,
            1.0,
            83.4,
            "WebhookHmacReplay_AlumniSummit_dlq_alert_Evt080"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_timestamp_300s_cap_081",
            "timestamp_300s_cap_founderpitch",
            "TX_PESSIMISTIC_WEBHOOKHMACREPLAY",
            "DesignCollective_WebhookHmacReplay",
            97,
            2,
            1.15,
            95.9,
            "WebhookHmacReplay_FounderPitch_timestamp_300s_cap_Evt081"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_nonce_cache_set_082",
            "nonce_cache_set_volunteerdrive",
            "INDEX_COVERED_WEBHOOKHMACREPLAY",
            "CloudNativeChapter_WebhookHmacReplay",
            116,
            3,
            1.3,
            92.4,
            "WebhookHmacReplay_VolunteerDrive_nonce_cache_set_Evt082"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_sha256_body_digest_083",
            "sha256_body_digest_cluborientation",
            "WS_FANOUT_SHARD_WEBHOOKHMACREPLAY",
            "EngineeringGuild_WebhookHmacReplay",
            145,
            4,
            1.45,
            89.0,
            "WebhookHmacReplay_ClubOrientation_sha256_body_digest_Evt083"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_ip_cidr_allowlist_084",
            "ip_cidr_allowlist_certificationexam",
            "BATCH_ASYNC_JOB_WEBHOOKHMACREPLAY",
            "CyberDefenseLab_WebhookHmacReplay",
            120,
            5,
            1.6,
            92.4,
            "WebhookHmacReplay_CertificationExam_ip_cidr_allowlist_Evt084"
        ));
        return entries;
    }

    private static List<WebhookHmacReplayPolicyRule> loadStageEpsilonPolicies() {
        List<WebhookHmacReplayPolicyRule> entries = new ArrayList<>(22);
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_dlq_alert_085",
            "dlq_alert_volunteerdrive",
            "PDF_RENDER_POOL_WEBHOOKHMACREPLAY",
            "DataScienceClub_WebhookHmacReplay",
            244,
            1,
            1.75,
            84.6,
            "WebhookHmacReplay_VolunteerDrive_dlq_alert_Evt085"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_timestamp_300s_cap_086",
            "timestamp_300s_cap_cluborientation",
            "TX_PESSIMISTIC_WEBHOOKHMACREPLAY",
            "AthleticsCouncil_WebhookHmacReplay",
            33,
            2,
            1.9,
            97.0,
            "WebhookHmacReplay_ClubOrientation_timestamp_300s_cap_Evt086"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_nonce_cache_set_087",
            "nonce_cache_set_certificationexam",
            "INDEX_COVERED_WEBHOOKHMACREPLAY",
            "FinTechForum_WebhookHmacReplay",
            52,
            3,
            2.05,
            93.6,
            "WebhookHmacReplay_CertificationExam_nonce_cache_set_Evt087"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_sha256_body_digest_088",
            "sha256_body_digest_techsymposium",
            "WS_FANOUT_SHARD_WEBHOOKHMACREPLAY",
            "EntrepreneurCell_WebhookHmacReplay",
            81,
            4,
            1.0,
            90.2,
            "WebhookHmacReplay_TechSymposium_sha256_body_digest_Evt088"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_ip_cidr_allowlist_089",
            "ip_cidr_allowlist_culturalfest",
            "BATCH_ASYNC_JOB_WEBHOOKHMACREPLAY",
            "RoboticsSociety_WebhookHmacReplay",
            140,
            5,
            1.15,
            86.4,
            "WebhookHmacReplay_CulturalFest_ip_cidr_allowlist_Evt089"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_dlq_alert_090",
            "dlq_alert_sportsleague",
            "SANDBOX_WEBHOOK_WEBHOOKHMACREPLAY",
            "DataScienceClub_WebhookHmacReplay",
            204,
            1,
            1.3,
            89.6,
            "WebhookHmacReplay_SportsLeague_dlq_alert_Evt090"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_timestamp_300s_cap_091",
            "timestamp_300s_cap_researchcolloquium",
            "PDF_RENDER_POOL_WEBHOOKHMACREPLAY",
            "AthleticsCouncil_WebhookHmacReplay",
            268,
            2,
            1.45,
            84.6,
            "WebhookHmacReplay_ResearchColloquium_timestamp_300s_cap_Evt091"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_nonce_cache_set_092",
            "nonce_cache_set_opensourceday",
            "TX_PESSIMISTIC_WEBHOOKHMACREPLAY",
            "FinTechForum_WebhookHmacReplay",
            57,
            3,
            1.6,
            97.0,
            "WebhookHmacReplay_OpenSourceDay_nonce_cache_set_Evt092"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_sha256_body_digest_093",
            "sha256_body_digest_keynoteplenary",
            "INDEX_COVERED_WEBHOOKHMACREPLAY",
            "EntrepreneurCell_WebhookHmacReplay",
            76,
            4,
            1.75,
            93.6,
            "WebhookHmacReplay_KeynotePlenary_sha256_body_digest_Evt093"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_ip_cidr_allowlist_094",
            "ip_cidr_allowlist_paneldebate",
            "WS_FANOUT_SHARD_WEBHOOKHMACREPLAY",
            "RoboticsSociety_WebhookHmacReplay",
            105,
            5,
            1.9,
            90.2,
            "WebhookHmacReplay_PanelDebate_ip_cidr_allowlist_Evt094"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_dlq_alert_095",
            "dlq_alert_campushackathon",
            "BATCH_ASYNC_JOB_WEBHOOKHMACREPLAY",
            "DataScienceClub_WebhookHmacReplay",
            164,
            1,
            2.05,
            86.4,
            "WebhookHmacReplay_CampusHackathon_dlq_alert_Evt095"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_timestamp_300s_cap_096",
            "timestamp_300s_cap_workshoplab",
            "SANDBOX_WEBHOOK_WEBHOOKHMACREPLAY",
            "AthleticsCouncil_WebhookHmacReplay",
            228,
            2,
            1.0,
            89.6,
            "WebhookHmacReplay_WorkshopLab_timestamp_300s_cap_Evt096"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_nonce_cache_set_097",
            "nonce_cache_set_careerexpo",
            "PDF_RENDER_POOL_WEBHOOKHMACREPLAY",
            "FinTechForum_WebhookHmacReplay",
            292,
            3,
            1.15,
            84.6,
            "WebhookHmacReplay_CareerExpo_nonce_cache_set_Evt097"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_sha256_body_digest_098",
            "sha256_body_digest_alumnisummit",
            "TX_PESSIMISTIC_WEBHOOKHMACREPLAY",
            "EntrepreneurCell_WebhookHmacReplay",
            81,
            4,
            1.3,
            97.0,
            "WebhookHmacReplay_AlumniSummit_sha256_body_digest_Evt098"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_ip_cidr_allowlist_099",
            "ip_cidr_allowlist_founderpitch",
            "INDEX_COVERED_WEBHOOKHMACREPLAY",
            "RoboticsSociety_WebhookHmacReplay",
            100,
            5,
            1.45,
            93.6,
            "WebhookHmacReplay_FounderPitch_ip_cidr_allowlist_Evt099"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_dlq_alert_100",
            "dlq_alert_volunteerdrive",
            "WS_FANOUT_SHARD_WEBHOOKHMACREPLAY",
            "DataScienceClub_WebhookHmacReplay",
            129,
            1,
            1.6,
            90.2,
            "WebhookHmacReplay_VolunteerDrive_dlq_alert_Evt100"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_timestamp_300s_cap_101",
            "timestamp_300s_cap_cluborientation",
            "BATCH_ASYNC_JOB_WEBHOOKHMACREPLAY",
            "AthleticsCouncil_WebhookHmacReplay",
            188,
            2,
            1.75,
            86.4,
            "WebhookHmacReplay_ClubOrientation_timestamp_300s_cap_Evt101"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_nonce_cache_set_102",
            "nonce_cache_set_certificationexam",
            "SANDBOX_WEBHOOK_WEBHOOKHMACREPLAY",
            "FinTechForum_WebhookHmacReplay",
            252,
            3,
            1.9,
            89.6,
            "WebhookHmacReplay_CertificationExam_nonce_cache_set_Evt102"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_sha256_body_digest_103",
            "sha256_body_digest_techsymposium",
            "PDF_RENDER_POOL_WEBHOOKHMACREPLAY",
            "EntrepreneurCell_WebhookHmacReplay",
            316,
            4,
            2.05,
            84.6,
            "WebhookHmacReplay_TechSymposium_sha256_body_digest_Evt103"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_ip_cidr_allowlist_104",
            "ip_cidr_allowlist_culturalfest",
            "TX_PESSIMISTIC_WEBHOOKHMACREPLAY",
            "RoboticsSociety_WebhookHmacReplay",
            105,
            5,
            1.0,
            97.0,
            "WebhookHmacReplay_CulturalFest_ip_cidr_allowlist_Evt104"
        ));
        entries.add(new WebhookHmacReplayPolicyRule(
            "es_webhook_hmac_replay_dlq_alert_105",
            "dlq_alert_sportsleague",
            "INDEX_COVERED_WEBHOOKHMACREPLAY",
            "DataScienceClub_WebhookHmacReplay",
            40,
            1,
            1.15,
            93.6,
            "WebhookHmacReplay_SportsLeague_dlq_alert_Evt105"
        ));
        return entries;
    }

    public double computeWebhookHmacReplayTimestamp300sCapSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for WebhookHmacReplay.timestamp_300s_cap");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeWebhookHmacReplayNonceCacheSetSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for WebhookHmacReplay.nonce_cache_set");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeWebhookHmacReplaySha256BodyDigestSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for WebhookHmacReplay.sha256_body_digest");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeWebhookHmacReplayIpCidrAllowlistSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for WebhookHmacReplay.ip_cidr_allowlist");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeWebhookHmacReplayDlqAlertSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for WebhookHmacReplay.dlq_alert");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
