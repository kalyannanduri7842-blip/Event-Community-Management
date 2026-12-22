package com.eventsphere.domain.notificationhub;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class InappBellRetentionDomainService {

    public record InappBellRetentionPolicyRule(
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

    public record InappBellRetentionAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<InappBellRetentionPolicyRule> violations
    ) {}

    private final Map<String, InappBellRetentionPolicyRule> policyCatalog = new LinkedHashMap<>();

    public InappBellRetentionDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<InappBellRetentionPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public InappBellRetentionAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<InappBellRetentionPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new InappBellRetentionAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<InappBellRetentionPolicyRule> loadStageAlphaPolicies() {
        List<InappBellRetentionPolicyRule> entries = new ArrayList<>(22);
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_unread_ttl_prune_001",
            "unread_ttl_prune_techsymposium",
            "INDEX_COVERED_INAPPBELLRETENTION",
            "RoboticsSociety_InappBellRetention",
            44,
            2,
            1.15,
            96.0,
            "InappBellRetention_TechSymposium_unread_ttl_prune_Evt001"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_action_deep_link_002",
            "action_deep_link_culturalfest",
            "WS_FANOUT_SHARD_INAPPBELLRETENTION",
            "DataScienceClub_InappBellRetention",
            73,
            3,
            1.3,
            92.6,
            "InappBellRetention_CulturalFest_action_deep_link_Evt002"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_group_collapse_003",
            "group_collapse_sportsleague",
            "BATCH_ASYNC_JOB_INAPPBELLRETENTION",
            "AthleticsCouncil_InappBellRetention",
            132,
            4,
            1.45,
            88.8,
            "InappBellRetention_SportsLeague_group_collapse_Evt003"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_mark_all_atomic_004",
            "mark_all_atomic_researchcolloquium",
            "SANDBOX_WEBHOOK_INAPPBELLRETENTION",
            "FinTechForum_InappBellRetention",
            196,
            5,
            1.6,
            84.8,
            "InappBellRetention_ResearchColloquium_mark_all_atomic_Evt004"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_archive_export_005",
            "archive_export_opensourceday",
            "PDF_RENDER_POOL_INAPPBELLRETENTION",
            "EntrepreneurCell_InappBellRetention",
            260,
            1,
            1.75,
            79.8,
            "InappBellRetention_OpenSourceDay_archive_export_Evt005"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_unread_ttl_prune_006",
            "unread_ttl_prune_keynoteplenary",
            "TX_PESSIMISTIC_INAPPBELLRETENTION",
            "RoboticsSociety_InappBellRetention",
            49,
            2,
            1.9,
            97.0,
            "InappBellRetention_KeynotePlenary_unread_ttl_prune_Evt006"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_action_deep_link_007",
            "action_deep_link_paneldebate",
            "INDEX_COVERED_INAPPBELLRETENTION",
            "DataScienceClub_InappBellRetention",
            68,
            3,
            2.05,
            96.0,
            "InappBellRetention_PanelDebate_action_deep_link_Evt007"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_group_collapse_008",
            "group_collapse_campushackathon",
            "WS_FANOUT_SHARD_INAPPBELLRETENTION",
            "AthleticsCouncil_InappBellRetention",
            97,
            4,
            1.0,
            92.6,
            "InappBellRetention_CampusHackathon_group_collapse_Evt008"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_mark_all_atomic_009",
            "mark_all_atomic_workshoplab",
            "BATCH_ASYNC_JOB_INAPPBELLRETENTION",
            "FinTechForum_InappBellRetention",
            156,
            5,
            1.15,
            88.8,
            "InappBellRetention_WorkshopLab_mark_all_atomic_Evt009"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_archive_export_010",
            "archive_export_careerexpo",
            "SANDBOX_WEBHOOK_INAPPBELLRETENTION",
            "EntrepreneurCell_InappBellRetention",
            220,
            1,
            1.3,
            84.8,
            "InappBellRetention_CareerExpo_archive_export_Evt010"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_unread_ttl_prune_011",
            "unread_ttl_prune_alumnisummit",
            "PDF_RENDER_POOL_INAPPBELLRETENTION",
            "RoboticsSociety_InappBellRetention",
            284,
            2,
            1.45,
            79.8,
            "InappBellRetention_AlumniSummit_unread_ttl_prune_Evt011"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_action_deep_link_012",
            "action_deep_link_founderpitch",
            "TX_PESSIMISTIC_INAPPBELLRETENTION",
            "DataScienceClub_InappBellRetention",
            73,
            3,
            1.6,
            97.0,
            "InappBellRetention_FounderPitch_action_deep_link_Evt012"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_group_collapse_013",
            "group_collapse_volunteerdrive",
            "INDEX_COVERED_INAPPBELLRETENTION",
            "AthleticsCouncil_InappBellRetention",
            92,
            4,
            1.75,
            96.0,
            "InappBellRetention_VolunteerDrive_group_collapse_Evt013"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_mark_all_atomic_014",
            "mark_all_atomic_cluborientation",
            "WS_FANOUT_SHARD_INAPPBELLRETENTION",
            "FinTechForum_InappBellRetention",
            121,
            5,
            1.9,
            92.6,
            "InappBellRetention_ClubOrientation_mark_all_atomic_Evt014"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_archive_export_015",
            "archive_export_certificationexam",
            "BATCH_ASYNC_JOB_INAPPBELLRETENTION",
            "EntrepreneurCell_InappBellRetention",
            180,
            1,
            2.05,
            88.8,
            "InappBellRetention_CertificationExam_archive_export_Evt015"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_unread_ttl_prune_016",
            "unread_ttl_prune_techsymposium",
            "SANDBOX_WEBHOOK_INAPPBELLRETENTION",
            "RoboticsSociety_InappBellRetention",
            244,
            2,
            1.0,
            84.8,
            "InappBellRetention_TechSymposium_unread_ttl_prune_Evt016"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_action_deep_link_017",
            "action_deep_link_culturalfest",
            "PDF_RENDER_POOL_INAPPBELLRETENTION",
            "DataScienceClub_InappBellRetention",
            308,
            3,
            1.15,
            79.8,
            "InappBellRetention_CulturalFest_action_deep_link_Evt017"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_group_collapse_018",
            "group_collapse_sportsleague",
            "TX_PESSIMISTIC_INAPPBELLRETENTION",
            "AthleticsCouncil_InappBellRetention",
            97,
            4,
            1.3,
            97.0,
            "InappBellRetention_SportsLeague_group_collapse_Evt018"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_mark_all_atomic_019",
            "mark_all_atomic_researchcolloquium",
            "INDEX_COVERED_INAPPBELLRETENTION",
            "FinTechForum_InappBellRetention",
            116,
            5,
            1.45,
            96.0,
            "InappBellRetention_ResearchColloquium_mark_all_atomic_Evt019"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_archive_export_020",
            "archive_export_opensourceday",
            "WS_FANOUT_SHARD_INAPPBELLRETENTION",
            "EntrepreneurCell_InappBellRetention",
            145,
            1,
            1.6,
            92.6,
            "InappBellRetention_OpenSourceDay_archive_export_Evt020"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_unread_ttl_prune_021",
            "unread_ttl_prune_keynoteplenary",
            "BATCH_ASYNC_JOB_INAPPBELLRETENTION",
            "RoboticsSociety_InappBellRetention",
            120,
            2,
            1.75,
            88.8,
            "InappBellRetention_KeynotePlenary_unread_ttl_prune_Evt021"
        ));
        return entries;
    }

    private static List<InappBellRetentionPolicyRule> loadStageBetaPolicies() {
        List<InappBellRetentionPolicyRule> entries = new ArrayList<>(22);
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_action_deep_link_022",
            "action_deep_link_researchcolloquium",
            "PDF_RENDER_POOL_INAPPBELLRETENTION",
            "DesignCollective_InappBellRetention",
            244,
            3,
            1.9,
            81.0,
            "InappBellRetention_ResearchColloquium_action_deep_link_Evt022"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_group_collapse_023",
            "group_collapse_opensourceday",
            "TX_PESSIMISTIC_INAPPBELLRETENTION",
            "CloudNativeChapter_InappBellRetention",
            33,
            4,
            2.05,
            93.5,
            "InappBellRetention_OpenSourceDay_group_collapse_Evt023"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_mark_all_atomic_024",
            "mark_all_atomic_keynoteplenary",
            "INDEX_COVERED_INAPPBELLRETENTION",
            "EngineeringGuild_InappBellRetention",
            52,
            5,
            1.0,
            97.0,
            "InappBellRetention_KeynotePlenary_mark_all_atomic_Evt024"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_archive_export_025",
            "archive_export_paneldebate",
            "WS_FANOUT_SHARD_INAPPBELLRETENTION",
            "CyberDefenseLab_InappBellRetention",
            81,
            1,
            1.15,
            93.8,
            "InappBellRetention_PanelDebate_archive_export_Evt025"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_unread_ttl_prune_026",
            "unread_ttl_prune_campushackathon",
            "BATCH_ASYNC_JOB_INAPPBELLRETENTION",
            "DebateUnion_InappBellRetention",
            140,
            2,
            1.3,
            90.0,
            "InappBellRetention_CampusHackathon_unread_ttl_prune_Evt026"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_action_deep_link_027",
            "action_deep_link_workshoplab",
            "SANDBOX_WEBHOOK_INAPPBELLRETENTION",
            "DesignCollective_InappBellRetention",
            204,
            3,
            1.45,
            86.0,
            "InappBellRetention_WorkshopLab_action_deep_link_Evt027"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_group_collapse_028",
            "group_collapse_careerexpo",
            "PDF_RENDER_POOL_INAPPBELLRETENTION",
            "CloudNativeChapter_InappBellRetention",
            268,
            4,
            1.6,
            81.0,
            "InappBellRetention_CareerExpo_group_collapse_Evt028"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_mark_all_atomic_029",
            "mark_all_atomic_alumnisummit",
            "TX_PESSIMISTIC_INAPPBELLRETENTION",
            "EngineeringGuild_InappBellRetention",
            57,
            5,
            1.75,
            93.5,
            "InappBellRetention_AlumniSummit_mark_all_atomic_Evt029"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_archive_export_030",
            "archive_export_founderpitch",
            "INDEX_COVERED_INAPPBELLRETENTION",
            "CyberDefenseLab_InappBellRetention",
            76,
            1,
            1.9,
            97.0,
            "InappBellRetention_FounderPitch_archive_export_Evt030"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_unread_ttl_prune_031",
            "unread_ttl_prune_volunteerdrive",
            "WS_FANOUT_SHARD_INAPPBELLRETENTION",
            "DebateUnion_InappBellRetention",
            105,
            2,
            2.05,
            93.8,
            "InappBellRetention_VolunteerDrive_unread_ttl_prune_Evt031"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_action_deep_link_032",
            "action_deep_link_cluborientation",
            "BATCH_ASYNC_JOB_INAPPBELLRETENTION",
            "DesignCollective_InappBellRetention",
            164,
            3,
            1.0,
            90.0,
            "InappBellRetention_ClubOrientation_action_deep_link_Evt032"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_group_collapse_033",
            "group_collapse_certificationexam",
            "SANDBOX_WEBHOOK_INAPPBELLRETENTION",
            "CloudNativeChapter_InappBellRetention",
            228,
            4,
            1.15,
            86.0,
            "InappBellRetention_CertificationExam_group_collapse_Evt033"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_mark_all_atomic_034",
            "mark_all_atomic_techsymposium",
            "PDF_RENDER_POOL_INAPPBELLRETENTION",
            "EngineeringGuild_InappBellRetention",
            292,
            5,
            1.3,
            81.0,
            "InappBellRetention_TechSymposium_mark_all_atomic_Evt034"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_archive_export_035",
            "archive_export_culturalfest",
            "TX_PESSIMISTIC_INAPPBELLRETENTION",
            "CyberDefenseLab_InappBellRetention",
            81,
            1,
            1.45,
            93.5,
            "InappBellRetention_CulturalFest_archive_export_Evt035"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_unread_ttl_prune_036",
            "unread_ttl_prune_sportsleague",
            "INDEX_COVERED_INAPPBELLRETENTION",
            "DebateUnion_InappBellRetention",
            100,
            2,
            1.6,
            97.0,
            "InappBellRetention_SportsLeague_unread_ttl_prune_Evt036"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_action_deep_link_037",
            "action_deep_link_researchcolloquium",
            "WS_FANOUT_SHARD_INAPPBELLRETENTION",
            "DesignCollective_InappBellRetention",
            129,
            3,
            1.75,
            93.8,
            "InappBellRetention_ResearchColloquium_action_deep_link_Evt037"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_group_collapse_038",
            "group_collapse_opensourceday",
            "BATCH_ASYNC_JOB_INAPPBELLRETENTION",
            "CloudNativeChapter_InappBellRetention",
            188,
            4,
            1.9,
            90.0,
            "InappBellRetention_OpenSourceDay_group_collapse_Evt038"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_mark_all_atomic_039",
            "mark_all_atomic_keynoteplenary",
            "SANDBOX_WEBHOOK_INAPPBELLRETENTION",
            "EngineeringGuild_InappBellRetention",
            252,
            5,
            2.05,
            86.0,
            "InappBellRetention_KeynotePlenary_mark_all_atomic_Evt039"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_archive_export_040",
            "archive_export_paneldebate",
            "PDF_RENDER_POOL_INAPPBELLRETENTION",
            "CyberDefenseLab_InappBellRetention",
            316,
            1,
            1.0,
            81.0,
            "InappBellRetention_PanelDebate_archive_export_Evt040"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_unread_ttl_prune_041",
            "unread_ttl_prune_campushackathon",
            "TX_PESSIMISTIC_INAPPBELLRETENTION",
            "DebateUnion_InappBellRetention",
            105,
            2,
            1.15,
            93.5,
            "InappBellRetention_CampusHackathon_unread_ttl_prune_Evt041"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_action_deep_link_042",
            "action_deep_link_workshoplab",
            "INDEX_COVERED_INAPPBELLRETENTION",
            "DesignCollective_InappBellRetention",
            40,
            3,
            1.3,
            97.0,
            "InappBellRetention_WorkshopLab_action_deep_link_Evt042"
        ));
        return entries;
    }

    private static List<InappBellRetentionPolicyRule> loadStageGammaPolicies() {
        List<InappBellRetentionPolicyRule> entries = new ArrayList<>(22);
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_group_collapse_043",
            "group_collapse_paneldebate",
            "BATCH_ASYNC_JOB_INAPPBELLRETENTION",
            "FinTechForum_InappBellRetention",
            124,
            4,
            1.45,
            91.2,
            "InappBellRetention_PanelDebate_group_collapse_Evt043"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_mark_all_atomic_044",
            "mark_all_atomic_campushackathon",
            "SANDBOX_WEBHOOK_INAPPBELLRETENTION",
            "EntrepreneurCell_InappBellRetention",
            188,
            5,
            1.6,
            87.2,
            "InappBellRetention_CampusHackathon_mark_all_atomic_Evt044"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_archive_export_045",
            "archive_export_workshoplab",
            "PDF_RENDER_POOL_INAPPBELLRETENTION",
            "RoboticsSociety_InappBellRetention",
            252,
            1,
            1.75,
            82.2,
            "InappBellRetention_WorkshopLab_archive_export_Evt045"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_unread_ttl_prune_046",
            "unread_ttl_prune_careerexpo",
            "TX_PESSIMISTIC_INAPPBELLRETENTION",
            "DataScienceClub_InappBellRetention",
            41,
            2,
            1.9,
            94.7,
            "InappBellRetention_CareerExpo_unread_ttl_prune_Evt046"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_action_deep_link_047",
            "action_deep_link_alumnisummit",
            "INDEX_COVERED_INAPPBELLRETENTION",
            "AthleticsCouncil_InappBellRetention",
            60,
            3,
            2.05,
            91.2,
            "InappBellRetention_AlumniSummit_action_deep_link_Evt047"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_group_collapse_048",
            "group_collapse_founderpitch",
            "WS_FANOUT_SHARD_INAPPBELLRETENTION",
            "FinTechForum_InappBellRetention",
            89,
            4,
            1.0,
            95.0,
            "InappBellRetention_FounderPitch_group_collapse_Evt048"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_mark_all_atomic_049",
            "mark_all_atomic_volunteerdrive",
            "BATCH_ASYNC_JOB_INAPPBELLRETENTION",
            "EntrepreneurCell_InappBellRetention",
            148,
            5,
            1.15,
            91.2,
            "InappBellRetention_VolunteerDrive_mark_all_atomic_Evt049"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_archive_export_050",
            "archive_export_cluborientation",
            "SANDBOX_WEBHOOK_INAPPBELLRETENTION",
            "RoboticsSociety_InappBellRetention",
            212,
            1,
            1.3,
            87.2,
            "InappBellRetention_ClubOrientation_archive_export_Evt050"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_unread_ttl_prune_051",
            "unread_ttl_prune_certificationexam",
            "PDF_RENDER_POOL_INAPPBELLRETENTION",
            "DataScienceClub_InappBellRetention",
            276,
            2,
            1.45,
            82.2,
            "InappBellRetention_CertificationExam_unread_ttl_prune_Evt051"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_action_deep_link_052",
            "action_deep_link_techsymposium",
            "TX_PESSIMISTIC_INAPPBELLRETENTION",
            "AthleticsCouncil_InappBellRetention",
            65,
            3,
            1.6,
            94.7,
            "InappBellRetention_TechSymposium_action_deep_link_Evt052"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_group_collapse_053",
            "group_collapse_culturalfest",
            "INDEX_COVERED_INAPPBELLRETENTION",
            "FinTechForum_InappBellRetention",
            84,
            4,
            1.75,
            91.2,
            "InappBellRetention_CulturalFest_group_collapse_Evt053"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_mark_all_atomic_054",
            "mark_all_atomic_sportsleague",
            "WS_FANOUT_SHARD_INAPPBELLRETENTION",
            "EntrepreneurCell_InappBellRetention",
            113,
            5,
            1.9,
            95.0,
            "InappBellRetention_SportsLeague_mark_all_atomic_Evt054"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_archive_export_055",
            "archive_export_researchcolloquium",
            "BATCH_ASYNC_JOB_INAPPBELLRETENTION",
            "RoboticsSociety_InappBellRetention",
            172,
            1,
            2.05,
            91.2,
            "InappBellRetention_ResearchColloquium_archive_export_Evt055"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_unread_ttl_prune_056",
            "unread_ttl_prune_opensourceday",
            "SANDBOX_WEBHOOK_INAPPBELLRETENTION",
            "DataScienceClub_InappBellRetention",
            236,
            2,
            1.0,
            87.2,
            "InappBellRetention_OpenSourceDay_unread_ttl_prune_Evt056"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_action_deep_link_057",
            "action_deep_link_keynoteplenary",
            "PDF_RENDER_POOL_INAPPBELLRETENTION",
            "AthleticsCouncil_InappBellRetention",
            300,
            3,
            1.15,
            82.2,
            "InappBellRetention_KeynotePlenary_action_deep_link_Evt057"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_group_collapse_058",
            "group_collapse_paneldebate",
            "TX_PESSIMISTIC_INAPPBELLRETENTION",
            "FinTechForum_InappBellRetention",
            89,
            4,
            1.3,
            94.7,
            "InappBellRetention_PanelDebate_group_collapse_Evt058"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_mark_all_atomic_059",
            "mark_all_atomic_campushackathon",
            "INDEX_COVERED_INAPPBELLRETENTION",
            "EntrepreneurCell_InappBellRetention",
            108,
            5,
            1.45,
            91.2,
            "InappBellRetention_CampusHackathon_mark_all_atomic_Evt059"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_archive_export_060",
            "archive_export_workshoplab",
            "WS_FANOUT_SHARD_INAPPBELLRETENTION",
            "RoboticsSociety_InappBellRetention",
            137,
            1,
            1.6,
            95.0,
            "InappBellRetention_WorkshopLab_archive_export_Evt060"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_unread_ttl_prune_061",
            "unread_ttl_prune_careerexpo",
            "BATCH_ASYNC_JOB_INAPPBELLRETENTION",
            "DataScienceClub_InappBellRetention",
            196,
            2,
            1.75,
            91.2,
            "InappBellRetention_CareerExpo_unread_ttl_prune_Evt061"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_action_deep_link_062",
            "action_deep_link_alumnisummit",
            "SANDBOX_WEBHOOK_INAPPBELLRETENTION",
            "AthleticsCouncil_InappBellRetention",
            260,
            3,
            1.9,
            87.2,
            "InappBellRetention_AlumniSummit_action_deep_link_Evt062"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_group_collapse_063",
            "group_collapse_founderpitch",
            "PDF_RENDER_POOL_INAPPBELLRETENTION",
            "FinTechForum_InappBellRetention",
            240,
            4,
            2.05,
            82.2,
            "InappBellRetention_FounderPitch_group_collapse_Evt063"
        ));
        return entries;
    }

    private static List<InappBellRetentionPolicyRule> loadStageDeltaPolicies() {
        List<InappBellRetentionPolicyRule> entries = new ArrayList<>(22);
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_mark_all_atomic_064",
            "mark_all_atomic_careerexpo",
            "INDEX_COVERED_INAPPBELLRETENTION",
            "CyberDefenseLab_InappBellRetention",
            44,
            5,
            1.0,
            92.4,
            "InappBellRetention_CareerExpo_mark_all_atomic_Evt064"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_archive_export_065",
            "archive_export_alumnisummit",
            "WS_FANOUT_SHARD_INAPPBELLRETENTION",
            "DebateUnion_InappBellRetention",
            73,
            1,
            1.15,
            89.0,
            "InappBellRetention_AlumniSummit_archive_export_Evt065"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_unread_ttl_prune_066",
            "unread_ttl_prune_founderpitch",
            "BATCH_ASYNC_JOB_INAPPBELLRETENTION",
            "DesignCollective_InappBellRetention",
            132,
            2,
            1.3,
            92.4,
            "InappBellRetention_FounderPitch_unread_ttl_prune_Evt066"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_action_deep_link_067",
            "action_deep_link_volunteerdrive",
            "SANDBOX_WEBHOOK_INAPPBELLRETENTION",
            "CloudNativeChapter_InappBellRetention",
            196,
            3,
            1.45,
            88.4,
            "InappBellRetention_VolunteerDrive_action_deep_link_Evt067"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_group_collapse_068",
            "group_collapse_cluborientation",
            "PDF_RENDER_POOL_INAPPBELLRETENTION",
            "EngineeringGuild_InappBellRetention",
            260,
            4,
            1.6,
            83.4,
            "InappBellRetention_ClubOrientation_group_collapse_Evt068"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_mark_all_atomic_069",
            "mark_all_atomic_certificationexam",
            "TX_PESSIMISTIC_INAPPBELLRETENTION",
            "CyberDefenseLab_InappBellRetention",
            49,
            5,
            1.75,
            95.9,
            "InappBellRetention_CertificationExam_mark_all_atomic_Evt069"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_archive_export_070",
            "archive_export_techsymposium",
            "INDEX_COVERED_INAPPBELLRETENTION",
            "DebateUnion_InappBellRetention",
            68,
            1,
            1.9,
            92.4,
            "InappBellRetention_TechSymposium_archive_export_Evt070"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_unread_ttl_prune_071",
            "unread_ttl_prune_culturalfest",
            "WS_FANOUT_SHARD_INAPPBELLRETENTION",
            "DesignCollective_InappBellRetention",
            97,
            2,
            2.05,
            89.0,
            "InappBellRetention_CulturalFest_unread_ttl_prune_Evt071"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_action_deep_link_072",
            "action_deep_link_sportsleague",
            "BATCH_ASYNC_JOB_INAPPBELLRETENTION",
            "CloudNativeChapter_InappBellRetention",
            156,
            3,
            1.0,
            92.4,
            "InappBellRetention_SportsLeague_action_deep_link_Evt072"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_group_collapse_073",
            "group_collapse_researchcolloquium",
            "SANDBOX_WEBHOOK_INAPPBELLRETENTION",
            "EngineeringGuild_InappBellRetention",
            220,
            4,
            1.15,
            88.4,
            "InappBellRetention_ResearchColloquium_group_collapse_Evt073"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_mark_all_atomic_074",
            "mark_all_atomic_opensourceday",
            "PDF_RENDER_POOL_INAPPBELLRETENTION",
            "CyberDefenseLab_InappBellRetention",
            284,
            5,
            1.3,
            83.4,
            "InappBellRetention_OpenSourceDay_mark_all_atomic_Evt074"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_archive_export_075",
            "archive_export_keynoteplenary",
            "TX_PESSIMISTIC_INAPPBELLRETENTION",
            "DebateUnion_InappBellRetention",
            73,
            1,
            1.45,
            95.9,
            "InappBellRetention_KeynotePlenary_archive_export_Evt075"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_unread_ttl_prune_076",
            "unread_ttl_prune_paneldebate",
            "INDEX_COVERED_INAPPBELLRETENTION",
            "DesignCollective_InappBellRetention",
            92,
            2,
            1.6,
            92.4,
            "InappBellRetention_PanelDebate_unread_ttl_prune_Evt076"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_action_deep_link_077",
            "action_deep_link_campushackathon",
            "WS_FANOUT_SHARD_INAPPBELLRETENTION",
            "CloudNativeChapter_InappBellRetention",
            121,
            3,
            1.75,
            89.0,
            "InappBellRetention_CampusHackathon_action_deep_link_Evt077"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_group_collapse_078",
            "group_collapse_workshoplab",
            "BATCH_ASYNC_JOB_INAPPBELLRETENTION",
            "EngineeringGuild_InappBellRetention",
            180,
            4,
            1.9,
            92.4,
            "InappBellRetention_WorkshopLab_group_collapse_Evt078"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_mark_all_atomic_079",
            "mark_all_atomic_careerexpo",
            "SANDBOX_WEBHOOK_INAPPBELLRETENTION",
            "CyberDefenseLab_InappBellRetention",
            244,
            5,
            2.05,
            88.4,
            "InappBellRetention_CareerExpo_mark_all_atomic_Evt079"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_archive_export_080",
            "archive_export_alumnisummit",
            "PDF_RENDER_POOL_INAPPBELLRETENTION",
            "DebateUnion_InappBellRetention",
            308,
            1,
            1.0,
            83.4,
            "InappBellRetention_AlumniSummit_archive_export_Evt080"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_unread_ttl_prune_081",
            "unread_ttl_prune_founderpitch",
            "TX_PESSIMISTIC_INAPPBELLRETENTION",
            "DesignCollective_InappBellRetention",
            97,
            2,
            1.15,
            95.9,
            "InappBellRetention_FounderPitch_unread_ttl_prune_Evt081"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_action_deep_link_082",
            "action_deep_link_volunteerdrive",
            "INDEX_COVERED_INAPPBELLRETENTION",
            "CloudNativeChapter_InappBellRetention",
            116,
            3,
            1.3,
            92.4,
            "InappBellRetention_VolunteerDrive_action_deep_link_Evt082"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_group_collapse_083",
            "group_collapse_cluborientation",
            "WS_FANOUT_SHARD_INAPPBELLRETENTION",
            "EngineeringGuild_InappBellRetention",
            145,
            4,
            1.45,
            89.0,
            "InappBellRetention_ClubOrientation_group_collapse_Evt083"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_mark_all_atomic_084",
            "mark_all_atomic_certificationexam",
            "BATCH_ASYNC_JOB_INAPPBELLRETENTION",
            "CyberDefenseLab_InappBellRetention",
            120,
            5,
            1.6,
            92.4,
            "InappBellRetention_CertificationExam_mark_all_atomic_Evt084"
        ));
        return entries;
    }

    private static List<InappBellRetentionPolicyRule> loadStageEpsilonPolicies() {
        List<InappBellRetentionPolicyRule> entries = new ArrayList<>(22);
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_archive_export_085",
            "archive_export_volunteerdrive",
            "PDF_RENDER_POOL_INAPPBELLRETENTION",
            "DataScienceClub_InappBellRetention",
            244,
            1,
            1.75,
            84.6,
            "InappBellRetention_VolunteerDrive_archive_export_Evt085"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_unread_ttl_prune_086",
            "unread_ttl_prune_cluborientation",
            "TX_PESSIMISTIC_INAPPBELLRETENTION",
            "AthleticsCouncil_InappBellRetention",
            33,
            2,
            1.9,
            97.0,
            "InappBellRetention_ClubOrientation_unread_ttl_prune_Evt086"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_action_deep_link_087",
            "action_deep_link_certificationexam",
            "INDEX_COVERED_INAPPBELLRETENTION",
            "FinTechForum_InappBellRetention",
            52,
            3,
            2.05,
            93.6,
            "InappBellRetention_CertificationExam_action_deep_link_Evt087"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_group_collapse_088",
            "group_collapse_techsymposium",
            "WS_FANOUT_SHARD_INAPPBELLRETENTION",
            "EntrepreneurCell_InappBellRetention",
            81,
            4,
            1.0,
            90.2,
            "InappBellRetention_TechSymposium_group_collapse_Evt088"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_mark_all_atomic_089",
            "mark_all_atomic_culturalfest",
            "BATCH_ASYNC_JOB_INAPPBELLRETENTION",
            "RoboticsSociety_InappBellRetention",
            140,
            5,
            1.15,
            86.4,
            "InappBellRetention_CulturalFest_mark_all_atomic_Evt089"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_archive_export_090",
            "archive_export_sportsleague",
            "SANDBOX_WEBHOOK_INAPPBELLRETENTION",
            "DataScienceClub_InappBellRetention",
            204,
            1,
            1.3,
            89.6,
            "InappBellRetention_SportsLeague_archive_export_Evt090"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_unread_ttl_prune_091",
            "unread_ttl_prune_researchcolloquium",
            "PDF_RENDER_POOL_INAPPBELLRETENTION",
            "AthleticsCouncil_InappBellRetention",
            268,
            2,
            1.45,
            84.6,
            "InappBellRetention_ResearchColloquium_unread_ttl_prune_Evt091"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_action_deep_link_092",
            "action_deep_link_opensourceday",
            "TX_PESSIMISTIC_INAPPBELLRETENTION",
            "FinTechForum_InappBellRetention",
            57,
            3,
            1.6,
            97.0,
            "InappBellRetention_OpenSourceDay_action_deep_link_Evt092"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_group_collapse_093",
            "group_collapse_keynoteplenary",
            "INDEX_COVERED_INAPPBELLRETENTION",
            "EntrepreneurCell_InappBellRetention",
            76,
            4,
            1.75,
            93.6,
            "InappBellRetention_KeynotePlenary_group_collapse_Evt093"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_mark_all_atomic_094",
            "mark_all_atomic_paneldebate",
            "WS_FANOUT_SHARD_INAPPBELLRETENTION",
            "RoboticsSociety_InappBellRetention",
            105,
            5,
            1.9,
            90.2,
            "InappBellRetention_PanelDebate_mark_all_atomic_Evt094"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_archive_export_095",
            "archive_export_campushackathon",
            "BATCH_ASYNC_JOB_INAPPBELLRETENTION",
            "DataScienceClub_InappBellRetention",
            164,
            1,
            2.05,
            86.4,
            "InappBellRetention_CampusHackathon_archive_export_Evt095"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_unread_ttl_prune_096",
            "unread_ttl_prune_workshoplab",
            "SANDBOX_WEBHOOK_INAPPBELLRETENTION",
            "AthleticsCouncil_InappBellRetention",
            228,
            2,
            1.0,
            89.6,
            "InappBellRetention_WorkshopLab_unread_ttl_prune_Evt096"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_action_deep_link_097",
            "action_deep_link_careerexpo",
            "PDF_RENDER_POOL_INAPPBELLRETENTION",
            "FinTechForum_InappBellRetention",
            292,
            3,
            1.15,
            84.6,
            "InappBellRetention_CareerExpo_action_deep_link_Evt097"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_group_collapse_098",
            "group_collapse_alumnisummit",
            "TX_PESSIMISTIC_INAPPBELLRETENTION",
            "EntrepreneurCell_InappBellRetention",
            81,
            4,
            1.3,
            97.0,
            "InappBellRetention_AlumniSummit_group_collapse_Evt098"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_mark_all_atomic_099",
            "mark_all_atomic_founderpitch",
            "INDEX_COVERED_INAPPBELLRETENTION",
            "RoboticsSociety_InappBellRetention",
            100,
            5,
            1.45,
            93.6,
            "InappBellRetention_FounderPitch_mark_all_atomic_Evt099"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_archive_export_100",
            "archive_export_volunteerdrive",
            "WS_FANOUT_SHARD_INAPPBELLRETENTION",
            "DataScienceClub_InappBellRetention",
            129,
            1,
            1.6,
            90.2,
            "InappBellRetention_VolunteerDrive_archive_export_Evt100"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_unread_ttl_prune_101",
            "unread_ttl_prune_cluborientation",
            "BATCH_ASYNC_JOB_INAPPBELLRETENTION",
            "AthleticsCouncil_InappBellRetention",
            188,
            2,
            1.75,
            86.4,
            "InappBellRetention_ClubOrientation_unread_ttl_prune_Evt101"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_action_deep_link_102",
            "action_deep_link_certificationexam",
            "SANDBOX_WEBHOOK_INAPPBELLRETENTION",
            "FinTechForum_InappBellRetention",
            252,
            3,
            1.9,
            89.6,
            "InappBellRetention_CertificationExam_action_deep_link_Evt102"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_group_collapse_103",
            "group_collapse_techsymposium",
            "PDF_RENDER_POOL_INAPPBELLRETENTION",
            "EntrepreneurCell_InappBellRetention",
            316,
            4,
            2.05,
            84.6,
            "InappBellRetention_TechSymposium_group_collapse_Evt103"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_mark_all_atomic_104",
            "mark_all_atomic_culturalfest",
            "TX_PESSIMISTIC_INAPPBELLRETENTION",
            "RoboticsSociety_InappBellRetention",
            105,
            5,
            1.0,
            97.0,
            "InappBellRetention_CulturalFest_mark_all_atomic_Evt104"
        ));
        entries.add(new InappBellRetentionPolicyRule(
            "es_inapp_bell_retention_archive_export_105",
            "archive_export_sportsleague",
            "INDEX_COVERED_INAPPBELLRETENTION",
            "DataScienceClub_InappBellRetention",
            40,
            1,
            1.15,
            93.6,
            "InappBellRetention_SportsLeague_archive_export_Evt105"
        ));
        return entries;
    }

    public double computeInappBellRetentionUnreadTtlPruneSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for InappBellRetention.unread_ttl_prune");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeInappBellRetentionActionDeepLinkSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for InappBellRetention.action_deep_link");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeInappBellRetentionGroupCollapseSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for InappBellRetention.group_collapse");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeInappBellRetentionMarkAllAtomicSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for InappBellRetention.mark_all_atomic");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeInappBellRetentionArchiveExportSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for InappBellRetention.archive_export");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
