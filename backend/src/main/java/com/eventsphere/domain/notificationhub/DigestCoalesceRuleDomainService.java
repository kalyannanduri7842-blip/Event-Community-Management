package com.eventsphere.domain.notificationhub;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class DigestCoalesceRuleDomainService {

    public record DigestCoalesceRulePolicyRule(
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

    public record DigestCoalesceRuleAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<DigestCoalesceRulePolicyRule> violations
    ) {}

    private final Map<String, DigestCoalesceRulePolicyRule> policyCatalog = new LinkedHashMap<>();

    public DigestCoalesceRuleDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<DigestCoalesceRulePolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public DigestCoalesceRuleAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<DigestCoalesceRulePolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new DigestCoalesceRuleAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<DigestCoalesceRulePolicyRule> loadStageAlphaPolicies() {
        List<DigestCoalesceRulePolicyRule> entries = new ArrayList<>(22);
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_burst_batch_5m_001",
            "burst_batch_5m_techsymposium",
            "INDEX_COVERED_DIGESTCOALESCERULE",
            "RoboticsSociety_DigestCoalesceRule",
            44,
            2,
            1.15,
            96.0,
            "DigestCoalesceRule_TechSymposium_burst_batch_5m_Evt001"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_quiet_hours_tz_002",
            "quiet_hours_tz_culturalfest",
            "WS_FANOUT_SHARD_DIGESTCOALESCERULE",
            "DataScienceClub_DigestCoalesceRule",
            73,
            3,
            1.3,
            92.6,
            "DigestCoalesceRule_CulturalFest_quiet_hours_tz_Evt002"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_channel_fallback_003",
            "channel_fallback_sportsleague",
            "BATCH_ASYNC_JOB_DIGESTCOALESCERULE",
            "AthleticsCouncil_DigestCoalesceRule",
            132,
            4,
            1.45,
            88.8,
            "DigestCoalesceRule_SportsLeague_channel_fallback_Evt003"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_unsubscribe_token_004",
            "unsubscribe_token_researchcolloquium",
            "SANDBOX_WEBHOOK_DIGESTCOALESCERULE",
            "FinTechForum_DigestCoalesceRule",
            196,
            5,
            1.6,
            84.8,
            "DigestCoalesceRule_ResearchColloquium_unsubscribe_token_Evt004"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_priority_bypass_005",
            "priority_bypass_opensourceday",
            "PDF_RENDER_POOL_DIGESTCOALESCERULE",
            "EntrepreneurCell_DigestCoalesceRule",
            260,
            1,
            1.75,
            79.8,
            "DigestCoalesceRule_OpenSourceDay_priority_bypass_Evt005"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_burst_batch_5m_006",
            "burst_batch_5m_keynoteplenary",
            "TX_PESSIMISTIC_DIGESTCOALESCERULE",
            "RoboticsSociety_DigestCoalesceRule",
            49,
            2,
            1.9,
            97.0,
            "DigestCoalesceRule_KeynotePlenary_burst_batch_5m_Evt006"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_quiet_hours_tz_007",
            "quiet_hours_tz_paneldebate",
            "INDEX_COVERED_DIGESTCOALESCERULE",
            "DataScienceClub_DigestCoalesceRule",
            68,
            3,
            2.05,
            96.0,
            "DigestCoalesceRule_PanelDebate_quiet_hours_tz_Evt007"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_channel_fallback_008",
            "channel_fallback_campushackathon",
            "WS_FANOUT_SHARD_DIGESTCOALESCERULE",
            "AthleticsCouncil_DigestCoalesceRule",
            97,
            4,
            1.0,
            92.6,
            "DigestCoalesceRule_CampusHackathon_channel_fallback_Evt008"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_unsubscribe_token_009",
            "unsubscribe_token_workshoplab",
            "BATCH_ASYNC_JOB_DIGESTCOALESCERULE",
            "FinTechForum_DigestCoalesceRule",
            156,
            5,
            1.15,
            88.8,
            "DigestCoalesceRule_WorkshopLab_unsubscribe_token_Evt009"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_priority_bypass_010",
            "priority_bypass_careerexpo",
            "SANDBOX_WEBHOOK_DIGESTCOALESCERULE",
            "EntrepreneurCell_DigestCoalesceRule",
            220,
            1,
            1.3,
            84.8,
            "DigestCoalesceRule_CareerExpo_priority_bypass_Evt010"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_burst_batch_5m_011",
            "burst_batch_5m_alumnisummit",
            "PDF_RENDER_POOL_DIGESTCOALESCERULE",
            "RoboticsSociety_DigestCoalesceRule",
            284,
            2,
            1.45,
            79.8,
            "DigestCoalesceRule_AlumniSummit_burst_batch_5m_Evt011"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_quiet_hours_tz_012",
            "quiet_hours_tz_founderpitch",
            "TX_PESSIMISTIC_DIGESTCOALESCERULE",
            "DataScienceClub_DigestCoalesceRule",
            73,
            3,
            1.6,
            97.0,
            "DigestCoalesceRule_FounderPitch_quiet_hours_tz_Evt012"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_channel_fallback_013",
            "channel_fallback_volunteerdrive",
            "INDEX_COVERED_DIGESTCOALESCERULE",
            "AthleticsCouncil_DigestCoalesceRule",
            92,
            4,
            1.75,
            96.0,
            "DigestCoalesceRule_VolunteerDrive_channel_fallback_Evt013"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_unsubscribe_token_014",
            "unsubscribe_token_cluborientation",
            "WS_FANOUT_SHARD_DIGESTCOALESCERULE",
            "FinTechForum_DigestCoalesceRule",
            121,
            5,
            1.9,
            92.6,
            "DigestCoalesceRule_ClubOrientation_unsubscribe_token_Evt014"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_priority_bypass_015",
            "priority_bypass_certificationexam",
            "BATCH_ASYNC_JOB_DIGESTCOALESCERULE",
            "EntrepreneurCell_DigestCoalesceRule",
            180,
            1,
            2.05,
            88.8,
            "DigestCoalesceRule_CertificationExam_priority_bypass_Evt015"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_burst_batch_5m_016",
            "burst_batch_5m_techsymposium",
            "SANDBOX_WEBHOOK_DIGESTCOALESCERULE",
            "RoboticsSociety_DigestCoalesceRule",
            244,
            2,
            1.0,
            84.8,
            "DigestCoalesceRule_TechSymposium_burst_batch_5m_Evt016"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_quiet_hours_tz_017",
            "quiet_hours_tz_culturalfest",
            "PDF_RENDER_POOL_DIGESTCOALESCERULE",
            "DataScienceClub_DigestCoalesceRule",
            308,
            3,
            1.15,
            79.8,
            "DigestCoalesceRule_CulturalFest_quiet_hours_tz_Evt017"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_channel_fallback_018",
            "channel_fallback_sportsleague",
            "TX_PESSIMISTIC_DIGESTCOALESCERULE",
            "AthleticsCouncil_DigestCoalesceRule",
            97,
            4,
            1.3,
            97.0,
            "DigestCoalesceRule_SportsLeague_channel_fallback_Evt018"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_unsubscribe_token_019",
            "unsubscribe_token_researchcolloquium",
            "INDEX_COVERED_DIGESTCOALESCERULE",
            "FinTechForum_DigestCoalesceRule",
            116,
            5,
            1.45,
            96.0,
            "DigestCoalesceRule_ResearchColloquium_unsubscribe_token_Evt019"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_priority_bypass_020",
            "priority_bypass_opensourceday",
            "WS_FANOUT_SHARD_DIGESTCOALESCERULE",
            "EntrepreneurCell_DigestCoalesceRule",
            145,
            1,
            1.6,
            92.6,
            "DigestCoalesceRule_OpenSourceDay_priority_bypass_Evt020"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_burst_batch_5m_021",
            "burst_batch_5m_keynoteplenary",
            "BATCH_ASYNC_JOB_DIGESTCOALESCERULE",
            "RoboticsSociety_DigestCoalesceRule",
            120,
            2,
            1.75,
            88.8,
            "DigestCoalesceRule_KeynotePlenary_burst_batch_5m_Evt021"
        ));
        return entries;
    }

    private static List<DigestCoalesceRulePolicyRule> loadStageBetaPolicies() {
        List<DigestCoalesceRulePolicyRule> entries = new ArrayList<>(22);
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_quiet_hours_tz_022",
            "quiet_hours_tz_researchcolloquium",
            "PDF_RENDER_POOL_DIGESTCOALESCERULE",
            "DesignCollective_DigestCoalesceRule",
            244,
            3,
            1.9,
            81.0,
            "DigestCoalesceRule_ResearchColloquium_quiet_hours_tz_Evt022"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_channel_fallback_023",
            "channel_fallback_opensourceday",
            "TX_PESSIMISTIC_DIGESTCOALESCERULE",
            "CloudNativeChapter_DigestCoalesceRule",
            33,
            4,
            2.05,
            93.5,
            "DigestCoalesceRule_OpenSourceDay_channel_fallback_Evt023"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_unsubscribe_token_024",
            "unsubscribe_token_keynoteplenary",
            "INDEX_COVERED_DIGESTCOALESCERULE",
            "EngineeringGuild_DigestCoalesceRule",
            52,
            5,
            1.0,
            97.0,
            "DigestCoalesceRule_KeynotePlenary_unsubscribe_token_Evt024"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_priority_bypass_025",
            "priority_bypass_paneldebate",
            "WS_FANOUT_SHARD_DIGESTCOALESCERULE",
            "CyberDefenseLab_DigestCoalesceRule",
            81,
            1,
            1.15,
            93.8,
            "DigestCoalesceRule_PanelDebate_priority_bypass_Evt025"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_burst_batch_5m_026",
            "burst_batch_5m_campushackathon",
            "BATCH_ASYNC_JOB_DIGESTCOALESCERULE",
            "DebateUnion_DigestCoalesceRule",
            140,
            2,
            1.3,
            90.0,
            "DigestCoalesceRule_CampusHackathon_burst_batch_5m_Evt026"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_quiet_hours_tz_027",
            "quiet_hours_tz_workshoplab",
            "SANDBOX_WEBHOOK_DIGESTCOALESCERULE",
            "DesignCollective_DigestCoalesceRule",
            204,
            3,
            1.45,
            86.0,
            "DigestCoalesceRule_WorkshopLab_quiet_hours_tz_Evt027"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_channel_fallback_028",
            "channel_fallback_careerexpo",
            "PDF_RENDER_POOL_DIGESTCOALESCERULE",
            "CloudNativeChapter_DigestCoalesceRule",
            268,
            4,
            1.6,
            81.0,
            "DigestCoalesceRule_CareerExpo_channel_fallback_Evt028"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_unsubscribe_token_029",
            "unsubscribe_token_alumnisummit",
            "TX_PESSIMISTIC_DIGESTCOALESCERULE",
            "EngineeringGuild_DigestCoalesceRule",
            57,
            5,
            1.75,
            93.5,
            "DigestCoalesceRule_AlumniSummit_unsubscribe_token_Evt029"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_priority_bypass_030",
            "priority_bypass_founderpitch",
            "INDEX_COVERED_DIGESTCOALESCERULE",
            "CyberDefenseLab_DigestCoalesceRule",
            76,
            1,
            1.9,
            97.0,
            "DigestCoalesceRule_FounderPitch_priority_bypass_Evt030"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_burst_batch_5m_031",
            "burst_batch_5m_volunteerdrive",
            "WS_FANOUT_SHARD_DIGESTCOALESCERULE",
            "DebateUnion_DigestCoalesceRule",
            105,
            2,
            2.05,
            93.8,
            "DigestCoalesceRule_VolunteerDrive_burst_batch_5m_Evt031"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_quiet_hours_tz_032",
            "quiet_hours_tz_cluborientation",
            "BATCH_ASYNC_JOB_DIGESTCOALESCERULE",
            "DesignCollective_DigestCoalesceRule",
            164,
            3,
            1.0,
            90.0,
            "DigestCoalesceRule_ClubOrientation_quiet_hours_tz_Evt032"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_channel_fallback_033",
            "channel_fallback_certificationexam",
            "SANDBOX_WEBHOOK_DIGESTCOALESCERULE",
            "CloudNativeChapter_DigestCoalesceRule",
            228,
            4,
            1.15,
            86.0,
            "DigestCoalesceRule_CertificationExam_channel_fallback_Evt033"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_unsubscribe_token_034",
            "unsubscribe_token_techsymposium",
            "PDF_RENDER_POOL_DIGESTCOALESCERULE",
            "EngineeringGuild_DigestCoalesceRule",
            292,
            5,
            1.3,
            81.0,
            "DigestCoalesceRule_TechSymposium_unsubscribe_token_Evt034"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_priority_bypass_035",
            "priority_bypass_culturalfest",
            "TX_PESSIMISTIC_DIGESTCOALESCERULE",
            "CyberDefenseLab_DigestCoalesceRule",
            81,
            1,
            1.45,
            93.5,
            "DigestCoalesceRule_CulturalFest_priority_bypass_Evt035"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_burst_batch_5m_036",
            "burst_batch_5m_sportsleague",
            "INDEX_COVERED_DIGESTCOALESCERULE",
            "DebateUnion_DigestCoalesceRule",
            100,
            2,
            1.6,
            97.0,
            "DigestCoalesceRule_SportsLeague_burst_batch_5m_Evt036"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_quiet_hours_tz_037",
            "quiet_hours_tz_researchcolloquium",
            "WS_FANOUT_SHARD_DIGESTCOALESCERULE",
            "DesignCollective_DigestCoalesceRule",
            129,
            3,
            1.75,
            93.8,
            "DigestCoalesceRule_ResearchColloquium_quiet_hours_tz_Evt037"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_channel_fallback_038",
            "channel_fallback_opensourceday",
            "BATCH_ASYNC_JOB_DIGESTCOALESCERULE",
            "CloudNativeChapter_DigestCoalesceRule",
            188,
            4,
            1.9,
            90.0,
            "DigestCoalesceRule_OpenSourceDay_channel_fallback_Evt038"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_unsubscribe_token_039",
            "unsubscribe_token_keynoteplenary",
            "SANDBOX_WEBHOOK_DIGESTCOALESCERULE",
            "EngineeringGuild_DigestCoalesceRule",
            252,
            5,
            2.05,
            86.0,
            "DigestCoalesceRule_KeynotePlenary_unsubscribe_token_Evt039"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_priority_bypass_040",
            "priority_bypass_paneldebate",
            "PDF_RENDER_POOL_DIGESTCOALESCERULE",
            "CyberDefenseLab_DigestCoalesceRule",
            316,
            1,
            1.0,
            81.0,
            "DigestCoalesceRule_PanelDebate_priority_bypass_Evt040"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_burst_batch_5m_041",
            "burst_batch_5m_campushackathon",
            "TX_PESSIMISTIC_DIGESTCOALESCERULE",
            "DebateUnion_DigestCoalesceRule",
            105,
            2,
            1.15,
            93.5,
            "DigestCoalesceRule_CampusHackathon_burst_batch_5m_Evt041"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_quiet_hours_tz_042",
            "quiet_hours_tz_workshoplab",
            "INDEX_COVERED_DIGESTCOALESCERULE",
            "DesignCollective_DigestCoalesceRule",
            40,
            3,
            1.3,
            97.0,
            "DigestCoalesceRule_WorkshopLab_quiet_hours_tz_Evt042"
        ));
        return entries;
    }

    private static List<DigestCoalesceRulePolicyRule> loadStageGammaPolicies() {
        List<DigestCoalesceRulePolicyRule> entries = new ArrayList<>(22);
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_channel_fallback_043",
            "channel_fallback_paneldebate",
            "BATCH_ASYNC_JOB_DIGESTCOALESCERULE",
            "FinTechForum_DigestCoalesceRule",
            124,
            4,
            1.45,
            91.2,
            "DigestCoalesceRule_PanelDebate_channel_fallback_Evt043"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_unsubscribe_token_044",
            "unsubscribe_token_campushackathon",
            "SANDBOX_WEBHOOK_DIGESTCOALESCERULE",
            "EntrepreneurCell_DigestCoalesceRule",
            188,
            5,
            1.6,
            87.2,
            "DigestCoalesceRule_CampusHackathon_unsubscribe_token_Evt044"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_priority_bypass_045",
            "priority_bypass_workshoplab",
            "PDF_RENDER_POOL_DIGESTCOALESCERULE",
            "RoboticsSociety_DigestCoalesceRule",
            252,
            1,
            1.75,
            82.2,
            "DigestCoalesceRule_WorkshopLab_priority_bypass_Evt045"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_burst_batch_5m_046",
            "burst_batch_5m_careerexpo",
            "TX_PESSIMISTIC_DIGESTCOALESCERULE",
            "DataScienceClub_DigestCoalesceRule",
            41,
            2,
            1.9,
            94.7,
            "DigestCoalesceRule_CareerExpo_burst_batch_5m_Evt046"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_quiet_hours_tz_047",
            "quiet_hours_tz_alumnisummit",
            "INDEX_COVERED_DIGESTCOALESCERULE",
            "AthleticsCouncil_DigestCoalesceRule",
            60,
            3,
            2.05,
            91.2,
            "DigestCoalesceRule_AlumniSummit_quiet_hours_tz_Evt047"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_channel_fallback_048",
            "channel_fallback_founderpitch",
            "WS_FANOUT_SHARD_DIGESTCOALESCERULE",
            "FinTechForum_DigestCoalesceRule",
            89,
            4,
            1.0,
            95.0,
            "DigestCoalesceRule_FounderPitch_channel_fallback_Evt048"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_unsubscribe_token_049",
            "unsubscribe_token_volunteerdrive",
            "BATCH_ASYNC_JOB_DIGESTCOALESCERULE",
            "EntrepreneurCell_DigestCoalesceRule",
            148,
            5,
            1.15,
            91.2,
            "DigestCoalesceRule_VolunteerDrive_unsubscribe_token_Evt049"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_priority_bypass_050",
            "priority_bypass_cluborientation",
            "SANDBOX_WEBHOOK_DIGESTCOALESCERULE",
            "RoboticsSociety_DigestCoalesceRule",
            212,
            1,
            1.3,
            87.2,
            "DigestCoalesceRule_ClubOrientation_priority_bypass_Evt050"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_burst_batch_5m_051",
            "burst_batch_5m_certificationexam",
            "PDF_RENDER_POOL_DIGESTCOALESCERULE",
            "DataScienceClub_DigestCoalesceRule",
            276,
            2,
            1.45,
            82.2,
            "DigestCoalesceRule_CertificationExam_burst_batch_5m_Evt051"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_quiet_hours_tz_052",
            "quiet_hours_tz_techsymposium",
            "TX_PESSIMISTIC_DIGESTCOALESCERULE",
            "AthleticsCouncil_DigestCoalesceRule",
            65,
            3,
            1.6,
            94.7,
            "DigestCoalesceRule_TechSymposium_quiet_hours_tz_Evt052"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_channel_fallback_053",
            "channel_fallback_culturalfest",
            "INDEX_COVERED_DIGESTCOALESCERULE",
            "FinTechForum_DigestCoalesceRule",
            84,
            4,
            1.75,
            91.2,
            "DigestCoalesceRule_CulturalFest_channel_fallback_Evt053"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_unsubscribe_token_054",
            "unsubscribe_token_sportsleague",
            "WS_FANOUT_SHARD_DIGESTCOALESCERULE",
            "EntrepreneurCell_DigestCoalesceRule",
            113,
            5,
            1.9,
            95.0,
            "DigestCoalesceRule_SportsLeague_unsubscribe_token_Evt054"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_priority_bypass_055",
            "priority_bypass_researchcolloquium",
            "BATCH_ASYNC_JOB_DIGESTCOALESCERULE",
            "RoboticsSociety_DigestCoalesceRule",
            172,
            1,
            2.05,
            91.2,
            "DigestCoalesceRule_ResearchColloquium_priority_bypass_Evt055"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_burst_batch_5m_056",
            "burst_batch_5m_opensourceday",
            "SANDBOX_WEBHOOK_DIGESTCOALESCERULE",
            "DataScienceClub_DigestCoalesceRule",
            236,
            2,
            1.0,
            87.2,
            "DigestCoalesceRule_OpenSourceDay_burst_batch_5m_Evt056"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_quiet_hours_tz_057",
            "quiet_hours_tz_keynoteplenary",
            "PDF_RENDER_POOL_DIGESTCOALESCERULE",
            "AthleticsCouncil_DigestCoalesceRule",
            300,
            3,
            1.15,
            82.2,
            "DigestCoalesceRule_KeynotePlenary_quiet_hours_tz_Evt057"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_channel_fallback_058",
            "channel_fallback_paneldebate",
            "TX_PESSIMISTIC_DIGESTCOALESCERULE",
            "FinTechForum_DigestCoalesceRule",
            89,
            4,
            1.3,
            94.7,
            "DigestCoalesceRule_PanelDebate_channel_fallback_Evt058"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_unsubscribe_token_059",
            "unsubscribe_token_campushackathon",
            "INDEX_COVERED_DIGESTCOALESCERULE",
            "EntrepreneurCell_DigestCoalesceRule",
            108,
            5,
            1.45,
            91.2,
            "DigestCoalesceRule_CampusHackathon_unsubscribe_token_Evt059"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_priority_bypass_060",
            "priority_bypass_workshoplab",
            "WS_FANOUT_SHARD_DIGESTCOALESCERULE",
            "RoboticsSociety_DigestCoalesceRule",
            137,
            1,
            1.6,
            95.0,
            "DigestCoalesceRule_WorkshopLab_priority_bypass_Evt060"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_burst_batch_5m_061",
            "burst_batch_5m_careerexpo",
            "BATCH_ASYNC_JOB_DIGESTCOALESCERULE",
            "DataScienceClub_DigestCoalesceRule",
            196,
            2,
            1.75,
            91.2,
            "DigestCoalesceRule_CareerExpo_burst_batch_5m_Evt061"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_quiet_hours_tz_062",
            "quiet_hours_tz_alumnisummit",
            "SANDBOX_WEBHOOK_DIGESTCOALESCERULE",
            "AthleticsCouncil_DigestCoalesceRule",
            260,
            3,
            1.9,
            87.2,
            "DigestCoalesceRule_AlumniSummit_quiet_hours_tz_Evt062"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_channel_fallback_063",
            "channel_fallback_founderpitch",
            "PDF_RENDER_POOL_DIGESTCOALESCERULE",
            "FinTechForum_DigestCoalesceRule",
            240,
            4,
            2.05,
            82.2,
            "DigestCoalesceRule_FounderPitch_channel_fallback_Evt063"
        ));
        return entries;
    }

    private static List<DigestCoalesceRulePolicyRule> loadStageDeltaPolicies() {
        List<DigestCoalesceRulePolicyRule> entries = new ArrayList<>(22);
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_unsubscribe_token_064",
            "unsubscribe_token_careerexpo",
            "INDEX_COVERED_DIGESTCOALESCERULE",
            "CyberDefenseLab_DigestCoalesceRule",
            44,
            5,
            1.0,
            92.4,
            "DigestCoalesceRule_CareerExpo_unsubscribe_token_Evt064"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_priority_bypass_065",
            "priority_bypass_alumnisummit",
            "WS_FANOUT_SHARD_DIGESTCOALESCERULE",
            "DebateUnion_DigestCoalesceRule",
            73,
            1,
            1.15,
            89.0,
            "DigestCoalesceRule_AlumniSummit_priority_bypass_Evt065"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_burst_batch_5m_066",
            "burst_batch_5m_founderpitch",
            "BATCH_ASYNC_JOB_DIGESTCOALESCERULE",
            "DesignCollective_DigestCoalesceRule",
            132,
            2,
            1.3,
            92.4,
            "DigestCoalesceRule_FounderPitch_burst_batch_5m_Evt066"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_quiet_hours_tz_067",
            "quiet_hours_tz_volunteerdrive",
            "SANDBOX_WEBHOOK_DIGESTCOALESCERULE",
            "CloudNativeChapter_DigestCoalesceRule",
            196,
            3,
            1.45,
            88.4,
            "DigestCoalesceRule_VolunteerDrive_quiet_hours_tz_Evt067"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_channel_fallback_068",
            "channel_fallback_cluborientation",
            "PDF_RENDER_POOL_DIGESTCOALESCERULE",
            "EngineeringGuild_DigestCoalesceRule",
            260,
            4,
            1.6,
            83.4,
            "DigestCoalesceRule_ClubOrientation_channel_fallback_Evt068"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_unsubscribe_token_069",
            "unsubscribe_token_certificationexam",
            "TX_PESSIMISTIC_DIGESTCOALESCERULE",
            "CyberDefenseLab_DigestCoalesceRule",
            49,
            5,
            1.75,
            95.9,
            "DigestCoalesceRule_CertificationExam_unsubscribe_token_Evt069"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_priority_bypass_070",
            "priority_bypass_techsymposium",
            "INDEX_COVERED_DIGESTCOALESCERULE",
            "DebateUnion_DigestCoalesceRule",
            68,
            1,
            1.9,
            92.4,
            "DigestCoalesceRule_TechSymposium_priority_bypass_Evt070"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_burst_batch_5m_071",
            "burst_batch_5m_culturalfest",
            "WS_FANOUT_SHARD_DIGESTCOALESCERULE",
            "DesignCollective_DigestCoalesceRule",
            97,
            2,
            2.05,
            89.0,
            "DigestCoalesceRule_CulturalFest_burst_batch_5m_Evt071"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_quiet_hours_tz_072",
            "quiet_hours_tz_sportsleague",
            "BATCH_ASYNC_JOB_DIGESTCOALESCERULE",
            "CloudNativeChapter_DigestCoalesceRule",
            156,
            3,
            1.0,
            92.4,
            "DigestCoalesceRule_SportsLeague_quiet_hours_tz_Evt072"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_channel_fallback_073",
            "channel_fallback_researchcolloquium",
            "SANDBOX_WEBHOOK_DIGESTCOALESCERULE",
            "EngineeringGuild_DigestCoalesceRule",
            220,
            4,
            1.15,
            88.4,
            "DigestCoalesceRule_ResearchColloquium_channel_fallback_Evt073"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_unsubscribe_token_074",
            "unsubscribe_token_opensourceday",
            "PDF_RENDER_POOL_DIGESTCOALESCERULE",
            "CyberDefenseLab_DigestCoalesceRule",
            284,
            5,
            1.3,
            83.4,
            "DigestCoalesceRule_OpenSourceDay_unsubscribe_token_Evt074"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_priority_bypass_075",
            "priority_bypass_keynoteplenary",
            "TX_PESSIMISTIC_DIGESTCOALESCERULE",
            "DebateUnion_DigestCoalesceRule",
            73,
            1,
            1.45,
            95.9,
            "DigestCoalesceRule_KeynotePlenary_priority_bypass_Evt075"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_burst_batch_5m_076",
            "burst_batch_5m_paneldebate",
            "INDEX_COVERED_DIGESTCOALESCERULE",
            "DesignCollective_DigestCoalesceRule",
            92,
            2,
            1.6,
            92.4,
            "DigestCoalesceRule_PanelDebate_burst_batch_5m_Evt076"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_quiet_hours_tz_077",
            "quiet_hours_tz_campushackathon",
            "WS_FANOUT_SHARD_DIGESTCOALESCERULE",
            "CloudNativeChapter_DigestCoalesceRule",
            121,
            3,
            1.75,
            89.0,
            "DigestCoalesceRule_CampusHackathon_quiet_hours_tz_Evt077"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_channel_fallback_078",
            "channel_fallback_workshoplab",
            "BATCH_ASYNC_JOB_DIGESTCOALESCERULE",
            "EngineeringGuild_DigestCoalesceRule",
            180,
            4,
            1.9,
            92.4,
            "DigestCoalesceRule_WorkshopLab_channel_fallback_Evt078"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_unsubscribe_token_079",
            "unsubscribe_token_careerexpo",
            "SANDBOX_WEBHOOK_DIGESTCOALESCERULE",
            "CyberDefenseLab_DigestCoalesceRule",
            244,
            5,
            2.05,
            88.4,
            "DigestCoalesceRule_CareerExpo_unsubscribe_token_Evt079"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_priority_bypass_080",
            "priority_bypass_alumnisummit",
            "PDF_RENDER_POOL_DIGESTCOALESCERULE",
            "DebateUnion_DigestCoalesceRule",
            308,
            1,
            1.0,
            83.4,
            "DigestCoalesceRule_AlumniSummit_priority_bypass_Evt080"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_burst_batch_5m_081",
            "burst_batch_5m_founderpitch",
            "TX_PESSIMISTIC_DIGESTCOALESCERULE",
            "DesignCollective_DigestCoalesceRule",
            97,
            2,
            1.15,
            95.9,
            "DigestCoalesceRule_FounderPitch_burst_batch_5m_Evt081"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_quiet_hours_tz_082",
            "quiet_hours_tz_volunteerdrive",
            "INDEX_COVERED_DIGESTCOALESCERULE",
            "CloudNativeChapter_DigestCoalesceRule",
            116,
            3,
            1.3,
            92.4,
            "DigestCoalesceRule_VolunteerDrive_quiet_hours_tz_Evt082"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_channel_fallback_083",
            "channel_fallback_cluborientation",
            "WS_FANOUT_SHARD_DIGESTCOALESCERULE",
            "EngineeringGuild_DigestCoalesceRule",
            145,
            4,
            1.45,
            89.0,
            "DigestCoalesceRule_ClubOrientation_channel_fallback_Evt083"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_unsubscribe_token_084",
            "unsubscribe_token_certificationexam",
            "BATCH_ASYNC_JOB_DIGESTCOALESCERULE",
            "CyberDefenseLab_DigestCoalesceRule",
            120,
            5,
            1.6,
            92.4,
            "DigestCoalesceRule_CertificationExam_unsubscribe_token_Evt084"
        ));
        return entries;
    }

    private static List<DigestCoalesceRulePolicyRule> loadStageEpsilonPolicies() {
        List<DigestCoalesceRulePolicyRule> entries = new ArrayList<>(22);
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_priority_bypass_085",
            "priority_bypass_volunteerdrive",
            "PDF_RENDER_POOL_DIGESTCOALESCERULE",
            "DataScienceClub_DigestCoalesceRule",
            244,
            1,
            1.75,
            84.6,
            "DigestCoalesceRule_VolunteerDrive_priority_bypass_Evt085"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_burst_batch_5m_086",
            "burst_batch_5m_cluborientation",
            "TX_PESSIMISTIC_DIGESTCOALESCERULE",
            "AthleticsCouncil_DigestCoalesceRule",
            33,
            2,
            1.9,
            97.0,
            "DigestCoalesceRule_ClubOrientation_burst_batch_5m_Evt086"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_quiet_hours_tz_087",
            "quiet_hours_tz_certificationexam",
            "INDEX_COVERED_DIGESTCOALESCERULE",
            "FinTechForum_DigestCoalesceRule",
            52,
            3,
            2.05,
            93.6,
            "DigestCoalesceRule_CertificationExam_quiet_hours_tz_Evt087"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_channel_fallback_088",
            "channel_fallback_techsymposium",
            "WS_FANOUT_SHARD_DIGESTCOALESCERULE",
            "EntrepreneurCell_DigestCoalesceRule",
            81,
            4,
            1.0,
            90.2,
            "DigestCoalesceRule_TechSymposium_channel_fallback_Evt088"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_unsubscribe_token_089",
            "unsubscribe_token_culturalfest",
            "BATCH_ASYNC_JOB_DIGESTCOALESCERULE",
            "RoboticsSociety_DigestCoalesceRule",
            140,
            5,
            1.15,
            86.4,
            "DigestCoalesceRule_CulturalFest_unsubscribe_token_Evt089"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_priority_bypass_090",
            "priority_bypass_sportsleague",
            "SANDBOX_WEBHOOK_DIGESTCOALESCERULE",
            "DataScienceClub_DigestCoalesceRule",
            204,
            1,
            1.3,
            89.6,
            "DigestCoalesceRule_SportsLeague_priority_bypass_Evt090"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_burst_batch_5m_091",
            "burst_batch_5m_researchcolloquium",
            "PDF_RENDER_POOL_DIGESTCOALESCERULE",
            "AthleticsCouncil_DigestCoalesceRule",
            268,
            2,
            1.45,
            84.6,
            "DigestCoalesceRule_ResearchColloquium_burst_batch_5m_Evt091"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_quiet_hours_tz_092",
            "quiet_hours_tz_opensourceday",
            "TX_PESSIMISTIC_DIGESTCOALESCERULE",
            "FinTechForum_DigestCoalesceRule",
            57,
            3,
            1.6,
            97.0,
            "DigestCoalesceRule_OpenSourceDay_quiet_hours_tz_Evt092"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_channel_fallback_093",
            "channel_fallback_keynoteplenary",
            "INDEX_COVERED_DIGESTCOALESCERULE",
            "EntrepreneurCell_DigestCoalesceRule",
            76,
            4,
            1.75,
            93.6,
            "DigestCoalesceRule_KeynotePlenary_channel_fallback_Evt093"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_unsubscribe_token_094",
            "unsubscribe_token_paneldebate",
            "WS_FANOUT_SHARD_DIGESTCOALESCERULE",
            "RoboticsSociety_DigestCoalesceRule",
            105,
            5,
            1.9,
            90.2,
            "DigestCoalesceRule_PanelDebate_unsubscribe_token_Evt094"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_priority_bypass_095",
            "priority_bypass_campushackathon",
            "BATCH_ASYNC_JOB_DIGESTCOALESCERULE",
            "DataScienceClub_DigestCoalesceRule",
            164,
            1,
            2.05,
            86.4,
            "DigestCoalesceRule_CampusHackathon_priority_bypass_Evt095"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_burst_batch_5m_096",
            "burst_batch_5m_workshoplab",
            "SANDBOX_WEBHOOK_DIGESTCOALESCERULE",
            "AthleticsCouncil_DigestCoalesceRule",
            228,
            2,
            1.0,
            89.6,
            "DigestCoalesceRule_WorkshopLab_burst_batch_5m_Evt096"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_quiet_hours_tz_097",
            "quiet_hours_tz_careerexpo",
            "PDF_RENDER_POOL_DIGESTCOALESCERULE",
            "FinTechForum_DigestCoalesceRule",
            292,
            3,
            1.15,
            84.6,
            "DigestCoalesceRule_CareerExpo_quiet_hours_tz_Evt097"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_channel_fallback_098",
            "channel_fallback_alumnisummit",
            "TX_PESSIMISTIC_DIGESTCOALESCERULE",
            "EntrepreneurCell_DigestCoalesceRule",
            81,
            4,
            1.3,
            97.0,
            "DigestCoalesceRule_AlumniSummit_channel_fallback_Evt098"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_unsubscribe_token_099",
            "unsubscribe_token_founderpitch",
            "INDEX_COVERED_DIGESTCOALESCERULE",
            "RoboticsSociety_DigestCoalesceRule",
            100,
            5,
            1.45,
            93.6,
            "DigestCoalesceRule_FounderPitch_unsubscribe_token_Evt099"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_priority_bypass_100",
            "priority_bypass_volunteerdrive",
            "WS_FANOUT_SHARD_DIGESTCOALESCERULE",
            "DataScienceClub_DigestCoalesceRule",
            129,
            1,
            1.6,
            90.2,
            "DigestCoalesceRule_VolunteerDrive_priority_bypass_Evt100"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_burst_batch_5m_101",
            "burst_batch_5m_cluborientation",
            "BATCH_ASYNC_JOB_DIGESTCOALESCERULE",
            "AthleticsCouncil_DigestCoalesceRule",
            188,
            2,
            1.75,
            86.4,
            "DigestCoalesceRule_ClubOrientation_burst_batch_5m_Evt101"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_quiet_hours_tz_102",
            "quiet_hours_tz_certificationexam",
            "SANDBOX_WEBHOOK_DIGESTCOALESCERULE",
            "FinTechForum_DigestCoalesceRule",
            252,
            3,
            1.9,
            89.6,
            "DigestCoalesceRule_CertificationExam_quiet_hours_tz_Evt102"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_channel_fallback_103",
            "channel_fallback_techsymposium",
            "PDF_RENDER_POOL_DIGESTCOALESCERULE",
            "EntrepreneurCell_DigestCoalesceRule",
            316,
            4,
            2.05,
            84.6,
            "DigestCoalesceRule_TechSymposium_channel_fallback_Evt103"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_unsubscribe_token_104",
            "unsubscribe_token_culturalfest",
            "TX_PESSIMISTIC_DIGESTCOALESCERULE",
            "RoboticsSociety_DigestCoalesceRule",
            105,
            5,
            1.0,
            97.0,
            "DigestCoalesceRule_CulturalFest_unsubscribe_token_Evt104"
        ));
        entries.add(new DigestCoalesceRulePolicyRule(
            "es_digest_coalesce_rule_priority_bypass_105",
            "priority_bypass_sportsleague",
            "INDEX_COVERED_DIGESTCOALESCERULE",
            "DataScienceClub_DigestCoalesceRule",
            40,
            1,
            1.15,
            93.6,
            "DigestCoalesceRule_SportsLeague_priority_bypass_Evt105"
        ));
        return entries;
    }

    public double computeDigestCoalesceRuleBurstBatch5mSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for DigestCoalesceRule.burst_batch_5m");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeDigestCoalesceRuleQuietHoursTzSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for DigestCoalesceRule.quiet_hours_tz");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeDigestCoalesceRuleChannelFallbackSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for DigestCoalesceRule.channel_fallback");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeDigestCoalesceRuleUnsubscribeTokenSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for DigestCoalesceRule.unsubscribe_token");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeDigestCoalesceRulePriorityBypassSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for DigestCoalesceRule.priority_bypass");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
