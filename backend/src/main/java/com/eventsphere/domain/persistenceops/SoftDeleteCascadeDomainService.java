package com.eventsphere.domain.persistenceops;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class SoftDeleteCascadeDomainService {

    public record SoftDeleteCascadePolicyRule(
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

    public record SoftDeleteCascadeAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<SoftDeleteCascadePolicyRule> violations
    ) {}

    private final Map<String, SoftDeleteCascadePolicyRule> policyCatalog = new LinkedHashMap<>();

    public SoftDeleteCascadeDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<SoftDeleteCascadePolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public SoftDeleteCascadeAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<SoftDeleteCascadePolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new SoftDeleteCascadeAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<SoftDeleteCascadePolicyRule> loadStageAlphaPolicies() {
        List<SoftDeleteCascadePolicyRule> entries = new ArrayList<>(22);
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_deleted_at_filter_001",
            "deleted_at_filter_techsymposium",
            "INDEX_COVERED_SOFTDELETECASCADE",
            "RoboticsSociety_SoftDeleteCascade",
            44,
            2,
            1.15,
            96.0,
            "SoftDeleteCascade_TechSymposium_deleted_at_filter_Evt001"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_unique_email_reuse_002",
            "unique_email_reuse_culturalfest",
            "WS_FANOUT_SHARD_SOFTDELETECASCADE",
            "DataScienceClub_SoftDeleteCascade",
            73,
            3,
            1.3,
            92.6,
            "SoftDeleteCascade_CulturalFest_unique_email_reuse_Evt002"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_child_tombstone_003",
            "child_tombstone_sportsleague",
            "BATCH_ASYNC_JOB_SOFTDELETECASCADE",
            "AthleticsCouncil_SoftDeleteCascade",
            132,
            4,
            1.45,
            88.8,
            "SoftDeleteCascade_SportsLeague_child_tombstone_Evt003"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_restore_window_30d_004",
            "restore_window_30d_researchcolloquium",
            "SANDBOX_WEBHOOK_SOFTDELETECASCADE",
            "FinTechForum_SoftDeleteCascade",
            196,
            5,
            1.6,
            84.8,
            "SoftDeleteCascade_ResearchColloquium_restore_window_30d_Evt004"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_fk_integrity_005",
            "fk_integrity_opensourceday",
            "PDF_RENDER_POOL_SOFTDELETECASCADE",
            "EntrepreneurCell_SoftDeleteCascade",
            260,
            1,
            1.75,
            79.8,
            "SoftDeleteCascade_OpenSourceDay_fk_integrity_Evt005"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_deleted_at_filter_006",
            "deleted_at_filter_keynoteplenary",
            "TX_PESSIMISTIC_SOFTDELETECASCADE",
            "RoboticsSociety_SoftDeleteCascade",
            49,
            2,
            1.9,
            97.0,
            "SoftDeleteCascade_KeynotePlenary_deleted_at_filter_Evt006"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_unique_email_reuse_007",
            "unique_email_reuse_paneldebate",
            "INDEX_COVERED_SOFTDELETECASCADE",
            "DataScienceClub_SoftDeleteCascade",
            68,
            3,
            2.05,
            96.0,
            "SoftDeleteCascade_PanelDebate_unique_email_reuse_Evt007"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_child_tombstone_008",
            "child_tombstone_campushackathon",
            "WS_FANOUT_SHARD_SOFTDELETECASCADE",
            "AthleticsCouncil_SoftDeleteCascade",
            97,
            4,
            1.0,
            92.6,
            "SoftDeleteCascade_CampusHackathon_child_tombstone_Evt008"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_restore_window_30d_009",
            "restore_window_30d_workshoplab",
            "BATCH_ASYNC_JOB_SOFTDELETECASCADE",
            "FinTechForum_SoftDeleteCascade",
            156,
            5,
            1.15,
            88.8,
            "SoftDeleteCascade_WorkshopLab_restore_window_30d_Evt009"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_fk_integrity_010",
            "fk_integrity_careerexpo",
            "SANDBOX_WEBHOOK_SOFTDELETECASCADE",
            "EntrepreneurCell_SoftDeleteCascade",
            220,
            1,
            1.3,
            84.8,
            "SoftDeleteCascade_CareerExpo_fk_integrity_Evt010"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_deleted_at_filter_011",
            "deleted_at_filter_alumnisummit",
            "PDF_RENDER_POOL_SOFTDELETECASCADE",
            "RoboticsSociety_SoftDeleteCascade",
            284,
            2,
            1.45,
            79.8,
            "SoftDeleteCascade_AlumniSummit_deleted_at_filter_Evt011"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_unique_email_reuse_012",
            "unique_email_reuse_founderpitch",
            "TX_PESSIMISTIC_SOFTDELETECASCADE",
            "DataScienceClub_SoftDeleteCascade",
            73,
            3,
            1.6,
            97.0,
            "SoftDeleteCascade_FounderPitch_unique_email_reuse_Evt012"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_child_tombstone_013",
            "child_tombstone_volunteerdrive",
            "INDEX_COVERED_SOFTDELETECASCADE",
            "AthleticsCouncil_SoftDeleteCascade",
            92,
            4,
            1.75,
            96.0,
            "SoftDeleteCascade_VolunteerDrive_child_tombstone_Evt013"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_restore_window_30d_014",
            "restore_window_30d_cluborientation",
            "WS_FANOUT_SHARD_SOFTDELETECASCADE",
            "FinTechForum_SoftDeleteCascade",
            121,
            5,
            1.9,
            92.6,
            "SoftDeleteCascade_ClubOrientation_restore_window_30d_Evt014"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_fk_integrity_015",
            "fk_integrity_certificationexam",
            "BATCH_ASYNC_JOB_SOFTDELETECASCADE",
            "EntrepreneurCell_SoftDeleteCascade",
            180,
            1,
            2.05,
            88.8,
            "SoftDeleteCascade_CertificationExam_fk_integrity_Evt015"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_deleted_at_filter_016",
            "deleted_at_filter_techsymposium",
            "SANDBOX_WEBHOOK_SOFTDELETECASCADE",
            "RoboticsSociety_SoftDeleteCascade",
            244,
            2,
            1.0,
            84.8,
            "SoftDeleteCascade_TechSymposium_deleted_at_filter_Evt016"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_unique_email_reuse_017",
            "unique_email_reuse_culturalfest",
            "PDF_RENDER_POOL_SOFTDELETECASCADE",
            "DataScienceClub_SoftDeleteCascade",
            308,
            3,
            1.15,
            79.8,
            "SoftDeleteCascade_CulturalFest_unique_email_reuse_Evt017"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_child_tombstone_018",
            "child_tombstone_sportsleague",
            "TX_PESSIMISTIC_SOFTDELETECASCADE",
            "AthleticsCouncil_SoftDeleteCascade",
            97,
            4,
            1.3,
            97.0,
            "SoftDeleteCascade_SportsLeague_child_tombstone_Evt018"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_restore_window_30d_019",
            "restore_window_30d_researchcolloquium",
            "INDEX_COVERED_SOFTDELETECASCADE",
            "FinTechForum_SoftDeleteCascade",
            116,
            5,
            1.45,
            96.0,
            "SoftDeleteCascade_ResearchColloquium_restore_window_30d_Evt019"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_fk_integrity_020",
            "fk_integrity_opensourceday",
            "WS_FANOUT_SHARD_SOFTDELETECASCADE",
            "EntrepreneurCell_SoftDeleteCascade",
            145,
            1,
            1.6,
            92.6,
            "SoftDeleteCascade_OpenSourceDay_fk_integrity_Evt020"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_deleted_at_filter_021",
            "deleted_at_filter_keynoteplenary",
            "BATCH_ASYNC_JOB_SOFTDELETECASCADE",
            "RoboticsSociety_SoftDeleteCascade",
            120,
            2,
            1.75,
            88.8,
            "SoftDeleteCascade_KeynotePlenary_deleted_at_filter_Evt021"
        ));
        return entries;
    }

    private static List<SoftDeleteCascadePolicyRule> loadStageBetaPolicies() {
        List<SoftDeleteCascadePolicyRule> entries = new ArrayList<>(22);
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_unique_email_reuse_022",
            "unique_email_reuse_researchcolloquium",
            "PDF_RENDER_POOL_SOFTDELETECASCADE",
            "DesignCollective_SoftDeleteCascade",
            244,
            3,
            1.9,
            81.0,
            "SoftDeleteCascade_ResearchColloquium_unique_email_reuse_Evt022"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_child_tombstone_023",
            "child_tombstone_opensourceday",
            "TX_PESSIMISTIC_SOFTDELETECASCADE",
            "CloudNativeChapter_SoftDeleteCascade",
            33,
            4,
            2.05,
            93.5,
            "SoftDeleteCascade_OpenSourceDay_child_tombstone_Evt023"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_restore_window_30d_024",
            "restore_window_30d_keynoteplenary",
            "INDEX_COVERED_SOFTDELETECASCADE",
            "EngineeringGuild_SoftDeleteCascade",
            52,
            5,
            1.0,
            97.0,
            "SoftDeleteCascade_KeynotePlenary_restore_window_30d_Evt024"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_fk_integrity_025",
            "fk_integrity_paneldebate",
            "WS_FANOUT_SHARD_SOFTDELETECASCADE",
            "CyberDefenseLab_SoftDeleteCascade",
            81,
            1,
            1.15,
            93.8,
            "SoftDeleteCascade_PanelDebate_fk_integrity_Evt025"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_deleted_at_filter_026",
            "deleted_at_filter_campushackathon",
            "BATCH_ASYNC_JOB_SOFTDELETECASCADE",
            "DebateUnion_SoftDeleteCascade",
            140,
            2,
            1.3,
            90.0,
            "SoftDeleteCascade_CampusHackathon_deleted_at_filter_Evt026"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_unique_email_reuse_027",
            "unique_email_reuse_workshoplab",
            "SANDBOX_WEBHOOK_SOFTDELETECASCADE",
            "DesignCollective_SoftDeleteCascade",
            204,
            3,
            1.45,
            86.0,
            "SoftDeleteCascade_WorkshopLab_unique_email_reuse_Evt027"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_child_tombstone_028",
            "child_tombstone_careerexpo",
            "PDF_RENDER_POOL_SOFTDELETECASCADE",
            "CloudNativeChapter_SoftDeleteCascade",
            268,
            4,
            1.6,
            81.0,
            "SoftDeleteCascade_CareerExpo_child_tombstone_Evt028"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_restore_window_30d_029",
            "restore_window_30d_alumnisummit",
            "TX_PESSIMISTIC_SOFTDELETECASCADE",
            "EngineeringGuild_SoftDeleteCascade",
            57,
            5,
            1.75,
            93.5,
            "SoftDeleteCascade_AlumniSummit_restore_window_30d_Evt029"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_fk_integrity_030",
            "fk_integrity_founderpitch",
            "INDEX_COVERED_SOFTDELETECASCADE",
            "CyberDefenseLab_SoftDeleteCascade",
            76,
            1,
            1.9,
            97.0,
            "SoftDeleteCascade_FounderPitch_fk_integrity_Evt030"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_deleted_at_filter_031",
            "deleted_at_filter_volunteerdrive",
            "WS_FANOUT_SHARD_SOFTDELETECASCADE",
            "DebateUnion_SoftDeleteCascade",
            105,
            2,
            2.05,
            93.8,
            "SoftDeleteCascade_VolunteerDrive_deleted_at_filter_Evt031"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_unique_email_reuse_032",
            "unique_email_reuse_cluborientation",
            "BATCH_ASYNC_JOB_SOFTDELETECASCADE",
            "DesignCollective_SoftDeleteCascade",
            164,
            3,
            1.0,
            90.0,
            "SoftDeleteCascade_ClubOrientation_unique_email_reuse_Evt032"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_child_tombstone_033",
            "child_tombstone_certificationexam",
            "SANDBOX_WEBHOOK_SOFTDELETECASCADE",
            "CloudNativeChapter_SoftDeleteCascade",
            228,
            4,
            1.15,
            86.0,
            "SoftDeleteCascade_CertificationExam_child_tombstone_Evt033"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_restore_window_30d_034",
            "restore_window_30d_techsymposium",
            "PDF_RENDER_POOL_SOFTDELETECASCADE",
            "EngineeringGuild_SoftDeleteCascade",
            292,
            5,
            1.3,
            81.0,
            "SoftDeleteCascade_TechSymposium_restore_window_30d_Evt034"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_fk_integrity_035",
            "fk_integrity_culturalfest",
            "TX_PESSIMISTIC_SOFTDELETECASCADE",
            "CyberDefenseLab_SoftDeleteCascade",
            81,
            1,
            1.45,
            93.5,
            "SoftDeleteCascade_CulturalFest_fk_integrity_Evt035"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_deleted_at_filter_036",
            "deleted_at_filter_sportsleague",
            "INDEX_COVERED_SOFTDELETECASCADE",
            "DebateUnion_SoftDeleteCascade",
            100,
            2,
            1.6,
            97.0,
            "SoftDeleteCascade_SportsLeague_deleted_at_filter_Evt036"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_unique_email_reuse_037",
            "unique_email_reuse_researchcolloquium",
            "WS_FANOUT_SHARD_SOFTDELETECASCADE",
            "DesignCollective_SoftDeleteCascade",
            129,
            3,
            1.75,
            93.8,
            "SoftDeleteCascade_ResearchColloquium_unique_email_reuse_Evt037"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_child_tombstone_038",
            "child_tombstone_opensourceday",
            "BATCH_ASYNC_JOB_SOFTDELETECASCADE",
            "CloudNativeChapter_SoftDeleteCascade",
            188,
            4,
            1.9,
            90.0,
            "SoftDeleteCascade_OpenSourceDay_child_tombstone_Evt038"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_restore_window_30d_039",
            "restore_window_30d_keynoteplenary",
            "SANDBOX_WEBHOOK_SOFTDELETECASCADE",
            "EngineeringGuild_SoftDeleteCascade",
            252,
            5,
            2.05,
            86.0,
            "SoftDeleteCascade_KeynotePlenary_restore_window_30d_Evt039"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_fk_integrity_040",
            "fk_integrity_paneldebate",
            "PDF_RENDER_POOL_SOFTDELETECASCADE",
            "CyberDefenseLab_SoftDeleteCascade",
            316,
            1,
            1.0,
            81.0,
            "SoftDeleteCascade_PanelDebate_fk_integrity_Evt040"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_deleted_at_filter_041",
            "deleted_at_filter_campushackathon",
            "TX_PESSIMISTIC_SOFTDELETECASCADE",
            "DebateUnion_SoftDeleteCascade",
            105,
            2,
            1.15,
            93.5,
            "SoftDeleteCascade_CampusHackathon_deleted_at_filter_Evt041"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_unique_email_reuse_042",
            "unique_email_reuse_workshoplab",
            "INDEX_COVERED_SOFTDELETECASCADE",
            "DesignCollective_SoftDeleteCascade",
            40,
            3,
            1.3,
            97.0,
            "SoftDeleteCascade_WorkshopLab_unique_email_reuse_Evt042"
        ));
        return entries;
    }

    private static List<SoftDeleteCascadePolicyRule> loadStageGammaPolicies() {
        List<SoftDeleteCascadePolicyRule> entries = new ArrayList<>(22);
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_child_tombstone_043",
            "child_tombstone_paneldebate",
            "BATCH_ASYNC_JOB_SOFTDELETECASCADE",
            "FinTechForum_SoftDeleteCascade",
            124,
            4,
            1.45,
            91.2,
            "SoftDeleteCascade_PanelDebate_child_tombstone_Evt043"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_restore_window_30d_044",
            "restore_window_30d_campushackathon",
            "SANDBOX_WEBHOOK_SOFTDELETECASCADE",
            "EntrepreneurCell_SoftDeleteCascade",
            188,
            5,
            1.6,
            87.2,
            "SoftDeleteCascade_CampusHackathon_restore_window_30d_Evt044"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_fk_integrity_045",
            "fk_integrity_workshoplab",
            "PDF_RENDER_POOL_SOFTDELETECASCADE",
            "RoboticsSociety_SoftDeleteCascade",
            252,
            1,
            1.75,
            82.2,
            "SoftDeleteCascade_WorkshopLab_fk_integrity_Evt045"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_deleted_at_filter_046",
            "deleted_at_filter_careerexpo",
            "TX_PESSIMISTIC_SOFTDELETECASCADE",
            "DataScienceClub_SoftDeleteCascade",
            41,
            2,
            1.9,
            94.7,
            "SoftDeleteCascade_CareerExpo_deleted_at_filter_Evt046"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_unique_email_reuse_047",
            "unique_email_reuse_alumnisummit",
            "INDEX_COVERED_SOFTDELETECASCADE",
            "AthleticsCouncil_SoftDeleteCascade",
            60,
            3,
            2.05,
            91.2,
            "SoftDeleteCascade_AlumniSummit_unique_email_reuse_Evt047"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_child_tombstone_048",
            "child_tombstone_founderpitch",
            "WS_FANOUT_SHARD_SOFTDELETECASCADE",
            "FinTechForum_SoftDeleteCascade",
            89,
            4,
            1.0,
            95.0,
            "SoftDeleteCascade_FounderPitch_child_tombstone_Evt048"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_restore_window_30d_049",
            "restore_window_30d_volunteerdrive",
            "BATCH_ASYNC_JOB_SOFTDELETECASCADE",
            "EntrepreneurCell_SoftDeleteCascade",
            148,
            5,
            1.15,
            91.2,
            "SoftDeleteCascade_VolunteerDrive_restore_window_30d_Evt049"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_fk_integrity_050",
            "fk_integrity_cluborientation",
            "SANDBOX_WEBHOOK_SOFTDELETECASCADE",
            "RoboticsSociety_SoftDeleteCascade",
            212,
            1,
            1.3,
            87.2,
            "SoftDeleteCascade_ClubOrientation_fk_integrity_Evt050"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_deleted_at_filter_051",
            "deleted_at_filter_certificationexam",
            "PDF_RENDER_POOL_SOFTDELETECASCADE",
            "DataScienceClub_SoftDeleteCascade",
            276,
            2,
            1.45,
            82.2,
            "SoftDeleteCascade_CertificationExam_deleted_at_filter_Evt051"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_unique_email_reuse_052",
            "unique_email_reuse_techsymposium",
            "TX_PESSIMISTIC_SOFTDELETECASCADE",
            "AthleticsCouncil_SoftDeleteCascade",
            65,
            3,
            1.6,
            94.7,
            "SoftDeleteCascade_TechSymposium_unique_email_reuse_Evt052"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_child_tombstone_053",
            "child_tombstone_culturalfest",
            "INDEX_COVERED_SOFTDELETECASCADE",
            "FinTechForum_SoftDeleteCascade",
            84,
            4,
            1.75,
            91.2,
            "SoftDeleteCascade_CulturalFest_child_tombstone_Evt053"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_restore_window_30d_054",
            "restore_window_30d_sportsleague",
            "WS_FANOUT_SHARD_SOFTDELETECASCADE",
            "EntrepreneurCell_SoftDeleteCascade",
            113,
            5,
            1.9,
            95.0,
            "SoftDeleteCascade_SportsLeague_restore_window_30d_Evt054"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_fk_integrity_055",
            "fk_integrity_researchcolloquium",
            "BATCH_ASYNC_JOB_SOFTDELETECASCADE",
            "RoboticsSociety_SoftDeleteCascade",
            172,
            1,
            2.05,
            91.2,
            "SoftDeleteCascade_ResearchColloquium_fk_integrity_Evt055"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_deleted_at_filter_056",
            "deleted_at_filter_opensourceday",
            "SANDBOX_WEBHOOK_SOFTDELETECASCADE",
            "DataScienceClub_SoftDeleteCascade",
            236,
            2,
            1.0,
            87.2,
            "SoftDeleteCascade_OpenSourceDay_deleted_at_filter_Evt056"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_unique_email_reuse_057",
            "unique_email_reuse_keynoteplenary",
            "PDF_RENDER_POOL_SOFTDELETECASCADE",
            "AthleticsCouncil_SoftDeleteCascade",
            300,
            3,
            1.15,
            82.2,
            "SoftDeleteCascade_KeynotePlenary_unique_email_reuse_Evt057"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_child_tombstone_058",
            "child_tombstone_paneldebate",
            "TX_PESSIMISTIC_SOFTDELETECASCADE",
            "FinTechForum_SoftDeleteCascade",
            89,
            4,
            1.3,
            94.7,
            "SoftDeleteCascade_PanelDebate_child_tombstone_Evt058"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_restore_window_30d_059",
            "restore_window_30d_campushackathon",
            "INDEX_COVERED_SOFTDELETECASCADE",
            "EntrepreneurCell_SoftDeleteCascade",
            108,
            5,
            1.45,
            91.2,
            "SoftDeleteCascade_CampusHackathon_restore_window_30d_Evt059"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_fk_integrity_060",
            "fk_integrity_workshoplab",
            "WS_FANOUT_SHARD_SOFTDELETECASCADE",
            "RoboticsSociety_SoftDeleteCascade",
            137,
            1,
            1.6,
            95.0,
            "SoftDeleteCascade_WorkshopLab_fk_integrity_Evt060"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_deleted_at_filter_061",
            "deleted_at_filter_careerexpo",
            "BATCH_ASYNC_JOB_SOFTDELETECASCADE",
            "DataScienceClub_SoftDeleteCascade",
            196,
            2,
            1.75,
            91.2,
            "SoftDeleteCascade_CareerExpo_deleted_at_filter_Evt061"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_unique_email_reuse_062",
            "unique_email_reuse_alumnisummit",
            "SANDBOX_WEBHOOK_SOFTDELETECASCADE",
            "AthleticsCouncil_SoftDeleteCascade",
            260,
            3,
            1.9,
            87.2,
            "SoftDeleteCascade_AlumniSummit_unique_email_reuse_Evt062"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_child_tombstone_063",
            "child_tombstone_founderpitch",
            "PDF_RENDER_POOL_SOFTDELETECASCADE",
            "FinTechForum_SoftDeleteCascade",
            240,
            4,
            2.05,
            82.2,
            "SoftDeleteCascade_FounderPitch_child_tombstone_Evt063"
        ));
        return entries;
    }

    private static List<SoftDeleteCascadePolicyRule> loadStageDeltaPolicies() {
        List<SoftDeleteCascadePolicyRule> entries = new ArrayList<>(22);
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_restore_window_30d_064",
            "restore_window_30d_careerexpo",
            "INDEX_COVERED_SOFTDELETECASCADE",
            "CyberDefenseLab_SoftDeleteCascade",
            44,
            5,
            1.0,
            92.4,
            "SoftDeleteCascade_CareerExpo_restore_window_30d_Evt064"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_fk_integrity_065",
            "fk_integrity_alumnisummit",
            "WS_FANOUT_SHARD_SOFTDELETECASCADE",
            "DebateUnion_SoftDeleteCascade",
            73,
            1,
            1.15,
            89.0,
            "SoftDeleteCascade_AlumniSummit_fk_integrity_Evt065"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_deleted_at_filter_066",
            "deleted_at_filter_founderpitch",
            "BATCH_ASYNC_JOB_SOFTDELETECASCADE",
            "DesignCollective_SoftDeleteCascade",
            132,
            2,
            1.3,
            92.4,
            "SoftDeleteCascade_FounderPitch_deleted_at_filter_Evt066"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_unique_email_reuse_067",
            "unique_email_reuse_volunteerdrive",
            "SANDBOX_WEBHOOK_SOFTDELETECASCADE",
            "CloudNativeChapter_SoftDeleteCascade",
            196,
            3,
            1.45,
            88.4,
            "SoftDeleteCascade_VolunteerDrive_unique_email_reuse_Evt067"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_child_tombstone_068",
            "child_tombstone_cluborientation",
            "PDF_RENDER_POOL_SOFTDELETECASCADE",
            "EngineeringGuild_SoftDeleteCascade",
            260,
            4,
            1.6,
            83.4,
            "SoftDeleteCascade_ClubOrientation_child_tombstone_Evt068"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_restore_window_30d_069",
            "restore_window_30d_certificationexam",
            "TX_PESSIMISTIC_SOFTDELETECASCADE",
            "CyberDefenseLab_SoftDeleteCascade",
            49,
            5,
            1.75,
            95.9,
            "SoftDeleteCascade_CertificationExam_restore_window_30d_Evt069"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_fk_integrity_070",
            "fk_integrity_techsymposium",
            "INDEX_COVERED_SOFTDELETECASCADE",
            "DebateUnion_SoftDeleteCascade",
            68,
            1,
            1.9,
            92.4,
            "SoftDeleteCascade_TechSymposium_fk_integrity_Evt070"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_deleted_at_filter_071",
            "deleted_at_filter_culturalfest",
            "WS_FANOUT_SHARD_SOFTDELETECASCADE",
            "DesignCollective_SoftDeleteCascade",
            97,
            2,
            2.05,
            89.0,
            "SoftDeleteCascade_CulturalFest_deleted_at_filter_Evt071"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_unique_email_reuse_072",
            "unique_email_reuse_sportsleague",
            "BATCH_ASYNC_JOB_SOFTDELETECASCADE",
            "CloudNativeChapter_SoftDeleteCascade",
            156,
            3,
            1.0,
            92.4,
            "SoftDeleteCascade_SportsLeague_unique_email_reuse_Evt072"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_child_tombstone_073",
            "child_tombstone_researchcolloquium",
            "SANDBOX_WEBHOOK_SOFTDELETECASCADE",
            "EngineeringGuild_SoftDeleteCascade",
            220,
            4,
            1.15,
            88.4,
            "SoftDeleteCascade_ResearchColloquium_child_tombstone_Evt073"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_restore_window_30d_074",
            "restore_window_30d_opensourceday",
            "PDF_RENDER_POOL_SOFTDELETECASCADE",
            "CyberDefenseLab_SoftDeleteCascade",
            284,
            5,
            1.3,
            83.4,
            "SoftDeleteCascade_OpenSourceDay_restore_window_30d_Evt074"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_fk_integrity_075",
            "fk_integrity_keynoteplenary",
            "TX_PESSIMISTIC_SOFTDELETECASCADE",
            "DebateUnion_SoftDeleteCascade",
            73,
            1,
            1.45,
            95.9,
            "SoftDeleteCascade_KeynotePlenary_fk_integrity_Evt075"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_deleted_at_filter_076",
            "deleted_at_filter_paneldebate",
            "INDEX_COVERED_SOFTDELETECASCADE",
            "DesignCollective_SoftDeleteCascade",
            92,
            2,
            1.6,
            92.4,
            "SoftDeleteCascade_PanelDebate_deleted_at_filter_Evt076"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_unique_email_reuse_077",
            "unique_email_reuse_campushackathon",
            "WS_FANOUT_SHARD_SOFTDELETECASCADE",
            "CloudNativeChapter_SoftDeleteCascade",
            121,
            3,
            1.75,
            89.0,
            "SoftDeleteCascade_CampusHackathon_unique_email_reuse_Evt077"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_child_tombstone_078",
            "child_tombstone_workshoplab",
            "BATCH_ASYNC_JOB_SOFTDELETECASCADE",
            "EngineeringGuild_SoftDeleteCascade",
            180,
            4,
            1.9,
            92.4,
            "SoftDeleteCascade_WorkshopLab_child_tombstone_Evt078"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_restore_window_30d_079",
            "restore_window_30d_careerexpo",
            "SANDBOX_WEBHOOK_SOFTDELETECASCADE",
            "CyberDefenseLab_SoftDeleteCascade",
            244,
            5,
            2.05,
            88.4,
            "SoftDeleteCascade_CareerExpo_restore_window_30d_Evt079"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_fk_integrity_080",
            "fk_integrity_alumnisummit",
            "PDF_RENDER_POOL_SOFTDELETECASCADE",
            "DebateUnion_SoftDeleteCascade",
            308,
            1,
            1.0,
            83.4,
            "SoftDeleteCascade_AlumniSummit_fk_integrity_Evt080"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_deleted_at_filter_081",
            "deleted_at_filter_founderpitch",
            "TX_PESSIMISTIC_SOFTDELETECASCADE",
            "DesignCollective_SoftDeleteCascade",
            97,
            2,
            1.15,
            95.9,
            "SoftDeleteCascade_FounderPitch_deleted_at_filter_Evt081"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_unique_email_reuse_082",
            "unique_email_reuse_volunteerdrive",
            "INDEX_COVERED_SOFTDELETECASCADE",
            "CloudNativeChapter_SoftDeleteCascade",
            116,
            3,
            1.3,
            92.4,
            "SoftDeleteCascade_VolunteerDrive_unique_email_reuse_Evt082"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_child_tombstone_083",
            "child_tombstone_cluborientation",
            "WS_FANOUT_SHARD_SOFTDELETECASCADE",
            "EngineeringGuild_SoftDeleteCascade",
            145,
            4,
            1.45,
            89.0,
            "SoftDeleteCascade_ClubOrientation_child_tombstone_Evt083"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_restore_window_30d_084",
            "restore_window_30d_certificationexam",
            "BATCH_ASYNC_JOB_SOFTDELETECASCADE",
            "CyberDefenseLab_SoftDeleteCascade",
            120,
            5,
            1.6,
            92.4,
            "SoftDeleteCascade_CertificationExam_restore_window_30d_Evt084"
        ));
        return entries;
    }

    private static List<SoftDeleteCascadePolicyRule> loadStageEpsilonPolicies() {
        List<SoftDeleteCascadePolicyRule> entries = new ArrayList<>(22);
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_fk_integrity_085",
            "fk_integrity_volunteerdrive",
            "PDF_RENDER_POOL_SOFTDELETECASCADE",
            "DataScienceClub_SoftDeleteCascade",
            244,
            1,
            1.75,
            84.6,
            "SoftDeleteCascade_VolunteerDrive_fk_integrity_Evt085"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_deleted_at_filter_086",
            "deleted_at_filter_cluborientation",
            "TX_PESSIMISTIC_SOFTDELETECASCADE",
            "AthleticsCouncil_SoftDeleteCascade",
            33,
            2,
            1.9,
            97.0,
            "SoftDeleteCascade_ClubOrientation_deleted_at_filter_Evt086"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_unique_email_reuse_087",
            "unique_email_reuse_certificationexam",
            "INDEX_COVERED_SOFTDELETECASCADE",
            "FinTechForum_SoftDeleteCascade",
            52,
            3,
            2.05,
            93.6,
            "SoftDeleteCascade_CertificationExam_unique_email_reuse_Evt087"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_child_tombstone_088",
            "child_tombstone_techsymposium",
            "WS_FANOUT_SHARD_SOFTDELETECASCADE",
            "EntrepreneurCell_SoftDeleteCascade",
            81,
            4,
            1.0,
            90.2,
            "SoftDeleteCascade_TechSymposium_child_tombstone_Evt088"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_restore_window_30d_089",
            "restore_window_30d_culturalfest",
            "BATCH_ASYNC_JOB_SOFTDELETECASCADE",
            "RoboticsSociety_SoftDeleteCascade",
            140,
            5,
            1.15,
            86.4,
            "SoftDeleteCascade_CulturalFest_restore_window_30d_Evt089"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_fk_integrity_090",
            "fk_integrity_sportsleague",
            "SANDBOX_WEBHOOK_SOFTDELETECASCADE",
            "DataScienceClub_SoftDeleteCascade",
            204,
            1,
            1.3,
            89.6,
            "SoftDeleteCascade_SportsLeague_fk_integrity_Evt090"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_deleted_at_filter_091",
            "deleted_at_filter_researchcolloquium",
            "PDF_RENDER_POOL_SOFTDELETECASCADE",
            "AthleticsCouncil_SoftDeleteCascade",
            268,
            2,
            1.45,
            84.6,
            "SoftDeleteCascade_ResearchColloquium_deleted_at_filter_Evt091"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_unique_email_reuse_092",
            "unique_email_reuse_opensourceday",
            "TX_PESSIMISTIC_SOFTDELETECASCADE",
            "FinTechForum_SoftDeleteCascade",
            57,
            3,
            1.6,
            97.0,
            "SoftDeleteCascade_OpenSourceDay_unique_email_reuse_Evt092"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_child_tombstone_093",
            "child_tombstone_keynoteplenary",
            "INDEX_COVERED_SOFTDELETECASCADE",
            "EntrepreneurCell_SoftDeleteCascade",
            76,
            4,
            1.75,
            93.6,
            "SoftDeleteCascade_KeynotePlenary_child_tombstone_Evt093"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_restore_window_30d_094",
            "restore_window_30d_paneldebate",
            "WS_FANOUT_SHARD_SOFTDELETECASCADE",
            "RoboticsSociety_SoftDeleteCascade",
            105,
            5,
            1.9,
            90.2,
            "SoftDeleteCascade_PanelDebate_restore_window_30d_Evt094"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_fk_integrity_095",
            "fk_integrity_campushackathon",
            "BATCH_ASYNC_JOB_SOFTDELETECASCADE",
            "DataScienceClub_SoftDeleteCascade",
            164,
            1,
            2.05,
            86.4,
            "SoftDeleteCascade_CampusHackathon_fk_integrity_Evt095"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_deleted_at_filter_096",
            "deleted_at_filter_workshoplab",
            "SANDBOX_WEBHOOK_SOFTDELETECASCADE",
            "AthleticsCouncil_SoftDeleteCascade",
            228,
            2,
            1.0,
            89.6,
            "SoftDeleteCascade_WorkshopLab_deleted_at_filter_Evt096"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_unique_email_reuse_097",
            "unique_email_reuse_careerexpo",
            "PDF_RENDER_POOL_SOFTDELETECASCADE",
            "FinTechForum_SoftDeleteCascade",
            292,
            3,
            1.15,
            84.6,
            "SoftDeleteCascade_CareerExpo_unique_email_reuse_Evt097"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_child_tombstone_098",
            "child_tombstone_alumnisummit",
            "TX_PESSIMISTIC_SOFTDELETECASCADE",
            "EntrepreneurCell_SoftDeleteCascade",
            81,
            4,
            1.3,
            97.0,
            "SoftDeleteCascade_AlumniSummit_child_tombstone_Evt098"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_restore_window_30d_099",
            "restore_window_30d_founderpitch",
            "INDEX_COVERED_SOFTDELETECASCADE",
            "RoboticsSociety_SoftDeleteCascade",
            100,
            5,
            1.45,
            93.6,
            "SoftDeleteCascade_FounderPitch_restore_window_30d_Evt099"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_fk_integrity_100",
            "fk_integrity_volunteerdrive",
            "WS_FANOUT_SHARD_SOFTDELETECASCADE",
            "DataScienceClub_SoftDeleteCascade",
            129,
            1,
            1.6,
            90.2,
            "SoftDeleteCascade_VolunteerDrive_fk_integrity_Evt100"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_deleted_at_filter_101",
            "deleted_at_filter_cluborientation",
            "BATCH_ASYNC_JOB_SOFTDELETECASCADE",
            "AthleticsCouncil_SoftDeleteCascade",
            188,
            2,
            1.75,
            86.4,
            "SoftDeleteCascade_ClubOrientation_deleted_at_filter_Evt101"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_unique_email_reuse_102",
            "unique_email_reuse_certificationexam",
            "SANDBOX_WEBHOOK_SOFTDELETECASCADE",
            "FinTechForum_SoftDeleteCascade",
            252,
            3,
            1.9,
            89.6,
            "SoftDeleteCascade_CertificationExam_unique_email_reuse_Evt102"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_child_tombstone_103",
            "child_tombstone_techsymposium",
            "PDF_RENDER_POOL_SOFTDELETECASCADE",
            "EntrepreneurCell_SoftDeleteCascade",
            316,
            4,
            2.05,
            84.6,
            "SoftDeleteCascade_TechSymposium_child_tombstone_Evt103"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_restore_window_30d_104",
            "restore_window_30d_culturalfest",
            "TX_PESSIMISTIC_SOFTDELETECASCADE",
            "RoboticsSociety_SoftDeleteCascade",
            105,
            5,
            1.0,
            97.0,
            "SoftDeleteCascade_CulturalFest_restore_window_30d_Evt104"
        ));
        entries.add(new SoftDeleteCascadePolicyRule(
            "es_soft_delete_cascade_fk_integrity_105",
            "fk_integrity_sportsleague",
            "INDEX_COVERED_SOFTDELETECASCADE",
            "DataScienceClub_SoftDeleteCascade",
            40,
            1,
            1.15,
            93.6,
            "SoftDeleteCascade_SportsLeague_fk_integrity_Evt105"
        ));
        return entries;
    }

    public double computeSoftDeleteCascadeDeletedAtFilterSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SoftDeleteCascade.deleted_at_filter");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeSoftDeleteCascadeUniqueEmailReuseSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SoftDeleteCascade.unique_email_reuse");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeSoftDeleteCascadeChildTombstoneSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SoftDeleteCascade.child_tombstone");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeSoftDeleteCascadeRestoreWindow30dSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SoftDeleteCascade.restore_window_30d");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeSoftDeleteCascadeFkIntegritySlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SoftDeleteCascade.fk_integrity");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
