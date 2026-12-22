package com.eventsphere.domain.persistenceops;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class FlywayDriftCheckDomainService {

    public record FlywayDriftCheckPolicyRule(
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

    public record FlywayDriftCheckAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<FlywayDriftCheckPolicyRule> violations
    ) {}

    private final Map<String, FlywayDriftCheckPolicyRule> policyCatalog = new LinkedHashMap<>();

    public FlywayDriftCheckDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<FlywayDriftCheckPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public FlywayDriftCheckAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<FlywayDriftCheckPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new FlywayDriftCheckAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<FlywayDriftCheckPolicyRule> loadStageAlphaPolicies() {
        List<FlywayDriftCheckPolicyRule> entries = new ArrayList<>(22);
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_checksum_immutable_001",
            "checksum_immutable_techsymposium",
            "INDEX_COVERED_FLYWAYDRIFTCHECK",
            "RoboticsSociety_FlywayDriftCheck",
            44,
            2,
            1.15,
            96.0,
            "FlywayDriftCheck_TechSymposium_checksum_immutable_Evt001"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_fk_index_present_002",
            "fk_index_present_culturalfest",
            "WS_FANOUT_SHARD_FLYWAYDRIFTCHECK",
            "DataScienceClub_FlywayDriftCheck",
            73,
            3,
            1.3,
            92.6,
            "FlywayDriftCheck_CulturalFest_fk_index_present_Evt002"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_nullable_safe_add_003",
            "nullable_safe_add_sportsleague",
            "BATCH_ASYNC_JOB_FLYWAYDRIFTCHECK",
            "AthleticsCouncil_FlywayDriftCheck",
            132,
            4,
            1.45,
            88.8,
            "FlywayDriftCheck_SportsLeague_nullable_safe_add_Evt003"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_cascade_rule_audit_004",
            "cascade_rule_audit_researchcolloquium",
            "SANDBOX_WEBHOOK_FLYWAYDRIFTCHECK",
            "FinTechForum_FlywayDriftCheck",
            196,
            5,
            1.6,
            84.8,
            "FlywayDriftCheck_ResearchColloquium_cascade_rule_audit_Evt004"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_enum_compat_005",
            "enum_compat_opensourceday",
            "PDF_RENDER_POOL_FLYWAYDRIFTCHECK",
            "EntrepreneurCell_FlywayDriftCheck",
            260,
            1,
            1.75,
            79.8,
            "FlywayDriftCheck_OpenSourceDay_enum_compat_Evt005"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_checksum_immutable_006",
            "checksum_immutable_keynoteplenary",
            "TX_PESSIMISTIC_FLYWAYDRIFTCHECK",
            "RoboticsSociety_FlywayDriftCheck",
            49,
            2,
            1.9,
            97.0,
            "FlywayDriftCheck_KeynotePlenary_checksum_immutable_Evt006"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_fk_index_present_007",
            "fk_index_present_paneldebate",
            "INDEX_COVERED_FLYWAYDRIFTCHECK",
            "DataScienceClub_FlywayDriftCheck",
            68,
            3,
            2.05,
            96.0,
            "FlywayDriftCheck_PanelDebate_fk_index_present_Evt007"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_nullable_safe_add_008",
            "nullable_safe_add_campushackathon",
            "WS_FANOUT_SHARD_FLYWAYDRIFTCHECK",
            "AthleticsCouncil_FlywayDriftCheck",
            97,
            4,
            1.0,
            92.6,
            "FlywayDriftCheck_CampusHackathon_nullable_safe_add_Evt008"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_cascade_rule_audit_009",
            "cascade_rule_audit_workshoplab",
            "BATCH_ASYNC_JOB_FLYWAYDRIFTCHECK",
            "FinTechForum_FlywayDriftCheck",
            156,
            5,
            1.15,
            88.8,
            "FlywayDriftCheck_WorkshopLab_cascade_rule_audit_Evt009"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_enum_compat_010",
            "enum_compat_careerexpo",
            "SANDBOX_WEBHOOK_FLYWAYDRIFTCHECK",
            "EntrepreneurCell_FlywayDriftCheck",
            220,
            1,
            1.3,
            84.8,
            "FlywayDriftCheck_CareerExpo_enum_compat_Evt010"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_checksum_immutable_011",
            "checksum_immutable_alumnisummit",
            "PDF_RENDER_POOL_FLYWAYDRIFTCHECK",
            "RoboticsSociety_FlywayDriftCheck",
            284,
            2,
            1.45,
            79.8,
            "FlywayDriftCheck_AlumniSummit_checksum_immutable_Evt011"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_fk_index_present_012",
            "fk_index_present_founderpitch",
            "TX_PESSIMISTIC_FLYWAYDRIFTCHECK",
            "DataScienceClub_FlywayDriftCheck",
            73,
            3,
            1.6,
            97.0,
            "FlywayDriftCheck_FounderPitch_fk_index_present_Evt012"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_nullable_safe_add_013",
            "nullable_safe_add_volunteerdrive",
            "INDEX_COVERED_FLYWAYDRIFTCHECK",
            "AthleticsCouncil_FlywayDriftCheck",
            92,
            4,
            1.75,
            96.0,
            "FlywayDriftCheck_VolunteerDrive_nullable_safe_add_Evt013"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_cascade_rule_audit_014",
            "cascade_rule_audit_cluborientation",
            "WS_FANOUT_SHARD_FLYWAYDRIFTCHECK",
            "FinTechForum_FlywayDriftCheck",
            121,
            5,
            1.9,
            92.6,
            "FlywayDriftCheck_ClubOrientation_cascade_rule_audit_Evt014"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_enum_compat_015",
            "enum_compat_certificationexam",
            "BATCH_ASYNC_JOB_FLYWAYDRIFTCHECK",
            "EntrepreneurCell_FlywayDriftCheck",
            180,
            1,
            2.05,
            88.8,
            "FlywayDriftCheck_CertificationExam_enum_compat_Evt015"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_checksum_immutable_016",
            "checksum_immutable_techsymposium",
            "SANDBOX_WEBHOOK_FLYWAYDRIFTCHECK",
            "RoboticsSociety_FlywayDriftCheck",
            244,
            2,
            1.0,
            84.8,
            "FlywayDriftCheck_TechSymposium_checksum_immutable_Evt016"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_fk_index_present_017",
            "fk_index_present_culturalfest",
            "PDF_RENDER_POOL_FLYWAYDRIFTCHECK",
            "DataScienceClub_FlywayDriftCheck",
            308,
            3,
            1.15,
            79.8,
            "FlywayDriftCheck_CulturalFest_fk_index_present_Evt017"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_nullable_safe_add_018",
            "nullable_safe_add_sportsleague",
            "TX_PESSIMISTIC_FLYWAYDRIFTCHECK",
            "AthleticsCouncil_FlywayDriftCheck",
            97,
            4,
            1.3,
            97.0,
            "FlywayDriftCheck_SportsLeague_nullable_safe_add_Evt018"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_cascade_rule_audit_019",
            "cascade_rule_audit_researchcolloquium",
            "INDEX_COVERED_FLYWAYDRIFTCHECK",
            "FinTechForum_FlywayDriftCheck",
            116,
            5,
            1.45,
            96.0,
            "FlywayDriftCheck_ResearchColloquium_cascade_rule_audit_Evt019"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_enum_compat_020",
            "enum_compat_opensourceday",
            "WS_FANOUT_SHARD_FLYWAYDRIFTCHECK",
            "EntrepreneurCell_FlywayDriftCheck",
            145,
            1,
            1.6,
            92.6,
            "FlywayDriftCheck_OpenSourceDay_enum_compat_Evt020"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_checksum_immutable_021",
            "checksum_immutable_keynoteplenary",
            "BATCH_ASYNC_JOB_FLYWAYDRIFTCHECK",
            "RoboticsSociety_FlywayDriftCheck",
            120,
            2,
            1.75,
            88.8,
            "FlywayDriftCheck_KeynotePlenary_checksum_immutable_Evt021"
        ));
        return entries;
    }

    private static List<FlywayDriftCheckPolicyRule> loadStageBetaPolicies() {
        List<FlywayDriftCheckPolicyRule> entries = new ArrayList<>(22);
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_fk_index_present_022",
            "fk_index_present_researchcolloquium",
            "PDF_RENDER_POOL_FLYWAYDRIFTCHECK",
            "DesignCollective_FlywayDriftCheck",
            244,
            3,
            1.9,
            81.0,
            "FlywayDriftCheck_ResearchColloquium_fk_index_present_Evt022"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_nullable_safe_add_023",
            "nullable_safe_add_opensourceday",
            "TX_PESSIMISTIC_FLYWAYDRIFTCHECK",
            "CloudNativeChapter_FlywayDriftCheck",
            33,
            4,
            2.05,
            93.5,
            "FlywayDriftCheck_OpenSourceDay_nullable_safe_add_Evt023"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_cascade_rule_audit_024",
            "cascade_rule_audit_keynoteplenary",
            "INDEX_COVERED_FLYWAYDRIFTCHECK",
            "EngineeringGuild_FlywayDriftCheck",
            52,
            5,
            1.0,
            97.0,
            "FlywayDriftCheck_KeynotePlenary_cascade_rule_audit_Evt024"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_enum_compat_025",
            "enum_compat_paneldebate",
            "WS_FANOUT_SHARD_FLYWAYDRIFTCHECK",
            "CyberDefenseLab_FlywayDriftCheck",
            81,
            1,
            1.15,
            93.8,
            "FlywayDriftCheck_PanelDebate_enum_compat_Evt025"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_checksum_immutable_026",
            "checksum_immutable_campushackathon",
            "BATCH_ASYNC_JOB_FLYWAYDRIFTCHECK",
            "DebateUnion_FlywayDriftCheck",
            140,
            2,
            1.3,
            90.0,
            "FlywayDriftCheck_CampusHackathon_checksum_immutable_Evt026"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_fk_index_present_027",
            "fk_index_present_workshoplab",
            "SANDBOX_WEBHOOK_FLYWAYDRIFTCHECK",
            "DesignCollective_FlywayDriftCheck",
            204,
            3,
            1.45,
            86.0,
            "FlywayDriftCheck_WorkshopLab_fk_index_present_Evt027"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_nullable_safe_add_028",
            "nullable_safe_add_careerexpo",
            "PDF_RENDER_POOL_FLYWAYDRIFTCHECK",
            "CloudNativeChapter_FlywayDriftCheck",
            268,
            4,
            1.6,
            81.0,
            "FlywayDriftCheck_CareerExpo_nullable_safe_add_Evt028"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_cascade_rule_audit_029",
            "cascade_rule_audit_alumnisummit",
            "TX_PESSIMISTIC_FLYWAYDRIFTCHECK",
            "EngineeringGuild_FlywayDriftCheck",
            57,
            5,
            1.75,
            93.5,
            "FlywayDriftCheck_AlumniSummit_cascade_rule_audit_Evt029"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_enum_compat_030",
            "enum_compat_founderpitch",
            "INDEX_COVERED_FLYWAYDRIFTCHECK",
            "CyberDefenseLab_FlywayDriftCheck",
            76,
            1,
            1.9,
            97.0,
            "FlywayDriftCheck_FounderPitch_enum_compat_Evt030"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_checksum_immutable_031",
            "checksum_immutable_volunteerdrive",
            "WS_FANOUT_SHARD_FLYWAYDRIFTCHECK",
            "DebateUnion_FlywayDriftCheck",
            105,
            2,
            2.05,
            93.8,
            "FlywayDriftCheck_VolunteerDrive_checksum_immutable_Evt031"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_fk_index_present_032",
            "fk_index_present_cluborientation",
            "BATCH_ASYNC_JOB_FLYWAYDRIFTCHECK",
            "DesignCollective_FlywayDriftCheck",
            164,
            3,
            1.0,
            90.0,
            "FlywayDriftCheck_ClubOrientation_fk_index_present_Evt032"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_nullable_safe_add_033",
            "nullable_safe_add_certificationexam",
            "SANDBOX_WEBHOOK_FLYWAYDRIFTCHECK",
            "CloudNativeChapter_FlywayDriftCheck",
            228,
            4,
            1.15,
            86.0,
            "FlywayDriftCheck_CertificationExam_nullable_safe_add_Evt033"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_cascade_rule_audit_034",
            "cascade_rule_audit_techsymposium",
            "PDF_RENDER_POOL_FLYWAYDRIFTCHECK",
            "EngineeringGuild_FlywayDriftCheck",
            292,
            5,
            1.3,
            81.0,
            "FlywayDriftCheck_TechSymposium_cascade_rule_audit_Evt034"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_enum_compat_035",
            "enum_compat_culturalfest",
            "TX_PESSIMISTIC_FLYWAYDRIFTCHECK",
            "CyberDefenseLab_FlywayDriftCheck",
            81,
            1,
            1.45,
            93.5,
            "FlywayDriftCheck_CulturalFest_enum_compat_Evt035"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_checksum_immutable_036",
            "checksum_immutable_sportsleague",
            "INDEX_COVERED_FLYWAYDRIFTCHECK",
            "DebateUnion_FlywayDriftCheck",
            100,
            2,
            1.6,
            97.0,
            "FlywayDriftCheck_SportsLeague_checksum_immutable_Evt036"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_fk_index_present_037",
            "fk_index_present_researchcolloquium",
            "WS_FANOUT_SHARD_FLYWAYDRIFTCHECK",
            "DesignCollective_FlywayDriftCheck",
            129,
            3,
            1.75,
            93.8,
            "FlywayDriftCheck_ResearchColloquium_fk_index_present_Evt037"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_nullable_safe_add_038",
            "nullable_safe_add_opensourceday",
            "BATCH_ASYNC_JOB_FLYWAYDRIFTCHECK",
            "CloudNativeChapter_FlywayDriftCheck",
            188,
            4,
            1.9,
            90.0,
            "FlywayDriftCheck_OpenSourceDay_nullable_safe_add_Evt038"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_cascade_rule_audit_039",
            "cascade_rule_audit_keynoteplenary",
            "SANDBOX_WEBHOOK_FLYWAYDRIFTCHECK",
            "EngineeringGuild_FlywayDriftCheck",
            252,
            5,
            2.05,
            86.0,
            "FlywayDriftCheck_KeynotePlenary_cascade_rule_audit_Evt039"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_enum_compat_040",
            "enum_compat_paneldebate",
            "PDF_RENDER_POOL_FLYWAYDRIFTCHECK",
            "CyberDefenseLab_FlywayDriftCheck",
            316,
            1,
            1.0,
            81.0,
            "FlywayDriftCheck_PanelDebate_enum_compat_Evt040"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_checksum_immutable_041",
            "checksum_immutable_campushackathon",
            "TX_PESSIMISTIC_FLYWAYDRIFTCHECK",
            "DebateUnion_FlywayDriftCheck",
            105,
            2,
            1.15,
            93.5,
            "FlywayDriftCheck_CampusHackathon_checksum_immutable_Evt041"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_fk_index_present_042",
            "fk_index_present_workshoplab",
            "INDEX_COVERED_FLYWAYDRIFTCHECK",
            "DesignCollective_FlywayDriftCheck",
            40,
            3,
            1.3,
            97.0,
            "FlywayDriftCheck_WorkshopLab_fk_index_present_Evt042"
        ));
        return entries;
    }

    private static List<FlywayDriftCheckPolicyRule> loadStageGammaPolicies() {
        List<FlywayDriftCheckPolicyRule> entries = new ArrayList<>(22);
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_nullable_safe_add_043",
            "nullable_safe_add_paneldebate",
            "BATCH_ASYNC_JOB_FLYWAYDRIFTCHECK",
            "FinTechForum_FlywayDriftCheck",
            124,
            4,
            1.45,
            91.2,
            "FlywayDriftCheck_PanelDebate_nullable_safe_add_Evt043"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_cascade_rule_audit_044",
            "cascade_rule_audit_campushackathon",
            "SANDBOX_WEBHOOK_FLYWAYDRIFTCHECK",
            "EntrepreneurCell_FlywayDriftCheck",
            188,
            5,
            1.6,
            87.2,
            "FlywayDriftCheck_CampusHackathon_cascade_rule_audit_Evt044"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_enum_compat_045",
            "enum_compat_workshoplab",
            "PDF_RENDER_POOL_FLYWAYDRIFTCHECK",
            "RoboticsSociety_FlywayDriftCheck",
            252,
            1,
            1.75,
            82.2,
            "FlywayDriftCheck_WorkshopLab_enum_compat_Evt045"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_checksum_immutable_046",
            "checksum_immutable_careerexpo",
            "TX_PESSIMISTIC_FLYWAYDRIFTCHECK",
            "DataScienceClub_FlywayDriftCheck",
            41,
            2,
            1.9,
            94.7,
            "FlywayDriftCheck_CareerExpo_checksum_immutable_Evt046"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_fk_index_present_047",
            "fk_index_present_alumnisummit",
            "INDEX_COVERED_FLYWAYDRIFTCHECK",
            "AthleticsCouncil_FlywayDriftCheck",
            60,
            3,
            2.05,
            91.2,
            "FlywayDriftCheck_AlumniSummit_fk_index_present_Evt047"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_nullable_safe_add_048",
            "nullable_safe_add_founderpitch",
            "WS_FANOUT_SHARD_FLYWAYDRIFTCHECK",
            "FinTechForum_FlywayDriftCheck",
            89,
            4,
            1.0,
            95.0,
            "FlywayDriftCheck_FounderPitch_nullable_safe_add_Evt048"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_cascade_rule_audit_049",
            "cascade_rule_audit_volunteerdrive",
            "BATCH_ASYNC_JOB_FLYWAYDRIFTCHECK",
            "EntrepreneurCell_FlywayDriftCheck",
            148,
            5,
            1.15,
            91.2,
            "FlywayDriftCheck_VolunteerDrive_cascade_rule_audit_Evt049"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_enum_compat_050",
            "enum_compat_cluborientation",
            "SANDBOX_WEBHOOK_FLYWAYDRIFTCHECK",
            "RoboticsSociety_FlywayDriftCheck",
            212,
            1,
            1.3,
            87.2,
            "FlywayDriftCheck_ClubOrientation_enum_compat_Evt050"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_checksum_immutable_051",
            "checksum_immutable_certificationexam",
            "PDF_RENDER_POOL_FLYWAYDRIFTCHECK",
            "DataScienceClub_FlywayDriftCheck",
            276,
            2,
            1.45,
            82.2,
            "FlywayDriftCheck_CertificationExam_checksum_immutable_Evt051"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_fk_index_present_052",
            "fk_index_present_techsymposium",
            "TX_PESSIMISTIC_FLYWAYDRIFTCHECK",
            "AthleticsCouncil_FlywayDriftCheck",
            65,
            3,
            1.6,
            94.7,
            "FlywayDriftCheck_TechSymposium_fk_index_present_Evt052"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_nullable_safe_add_053",
            "nullable_safe_add_culturalfest",
            "INDEX_COVERED_FLYWAYDRIFTCHECK",
            "FinTechForum_FlywayDriftCheck",
            84,
            4,
            1.75,
            91.2,
            "FlywayDriftCheck_CulturalFest_nullable_safe_add_Evt053"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_cascade_rule_audit_054",
            "cascade_rule_audit_sportsleague",
            "WS_FANOUT_SHARD_FLYWAYDRIFTCHECK",
            "EntrepreneurCell_FlywayDriftCheck",
            113,
            5,
            1.9,
            95.0,
            "FlywayDriftCheck_SportsLeague_cascade_rule_audit_Evt054"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_enum_compat_055",
            "enum_compat_researchcolloquium",
            "BATCH_ASYNC_JOB_FLYWAYDRIFTCHECK",
            "RoboticsSociety_FlywayDriftCheck",
            172,
            1,
            2.05,
            91.2,
            "FlywayDriftCheck_ResearchColloquium_enum_compat_Evt055"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_checksum_immutable_056",
            "checksum_immutable_opensourceday",
            "SANDBOX_WEBHOOK_FLYWAYDRIFTCHECK",
            "DataScienceClub_FlywayDriftCheck",
            236,
            2,
            1.0,
            87.2,
            "FlywayDriftCheck_OpenSourceDay_checksum_immutable_Evt056"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_fk_index_present_057",
            "fk_index_present_keynoteplenary",
            "PDF_RENDER_POOL_FLYWAYDRIFTCHECK",
            "AthleticsCouncil_FlywayDriftCheck",
            300,
            3,
            1.15,
            82.2,
            "FlywayDriftCheck_KeynotePlenary_fk_index_present_Evt057"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_nullable_safe_add_058",
            "nullable_safe_add_paneldebate",
            "TX_PESSIMISTIC_FLYWAYDRIFTCHECK",
            "FinTechForum_FlywayDriftCheck",
            89,
            4,
            1.3,
            94.7,
            "FlywayDriftCheck_PanelDebate_nullable_safe_add_Evt058"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_cascade_rule_audit_059",
            "cascade_rule_audit_campushackathon",
            "INDEX_COVERED_FLYWAYDRIFTCHECK",
            "EntrepreneurCell_FlywayDriftCheck",
            108,
            5,
            1.45,
            91.2,
            "FlywayDriftCheck_CampusHackathon_cascade_rule_audit_Evt059"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_enum_compat_060",
            "enum_compat_workshoplab",
            "WS_FANOUT_SHARD_FLYWAYDRIFTCHECK",
            "RoboticsSociety_FlywayDriftCheck",
            137,
            1,
            1.6,
            95.0,
            "FlywayDriftCheck_WorkshopLab_enum_compat_Evt060"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_checksum_immutable_061",
            "checksum_immutable_careerexpo",
            "BATCH_ASYNC_JOB_FLYWAYDRIFTCHECK",
            "DataScienceClub_FlywayDriftCheck",
            196,
            2,
            1.75,
            91.2,
            "FlywayDriftCheck_CareerExpo_checksum_immutable_Evt061"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_fk_index_present_062",
            "fk_index_present_alumnisummit",
            "SANDBOX_WEBHOOK_FLYWAYDRIFTCHECK",
            "AthleticsCouncil_FlywayDriftCheck",
            260,
            3,
            1.9,
            87.2,
            "FlywayDriftCheck_AlumniSummit_fk_index_present_Evt062"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_nullable_safe_add_063",
            "nullable_safe_add_founderpitch",
            "PDF_RENDER_POOL_FLYWAYDRIFTCHECK",
            "FinTechForum_FlywayDriftCheck",
            240,
            4,
            2.05,
            82.2,
            "FlywayDriftCheck_FounderPitch_nullable_safe_add_Evt063"
        ));
        return entries;
    }

    private static List<FlywayDriftCheckPolicyRule> loadStageDeltaPolicies() {
        List<FlywayDriftCheckPolicyRule> entries = new ArrayList<>(22);
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_cascade_rule_audit_064",
            "cascade_rule_audit_careerexpo",
            "INDEX_COVERED_FLYWAYDRIFTCHECK",
            "CyberDefenseLab_FlywayDriftCheck",
            44,
            5,
            1.0,
            92.4,
            "FlywayDriftCheck_CareerExpo_cascade_rule_audit_Evt064"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_enum_compat_065",
            "enum_compat_alumnisummit",
            "WS_FANOUT_SHARD_FLYWAYDRIFTCHECK",
            "DebateUnion_FlywayDriftCheck",
            73,
            1,
            1.15,
            89.0,
            "FlywayDriftCheck_AlumniSummit_enum_compat_Evt065"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_checksum_immutable_066",
            "checksum_immutable_founderpitch",
            "BATCH_ASYNC_JOB_FLYWAYDRIFTCHECK",
            "DesignCollective_FlywayDriftCheck",
            132,
            2,
            1.3,
            92.4,
            "FlywayDriftCheck_FounderPitch_checksum_immutable_Evt066"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_fk_index_present_067",
            "fk_index_present_volunteerdrive",
            "SANDBOX_WEBHOOK_FLYWAYDRIFTCHECK",
            "CloudNativeChapter_FlywayDriftCheck",
            196,
            3,
            1.45,
            88.4,
            "FlywayDriftCheck_VolunteerDrive_fk_index_present_Evt067"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_nullable_safe_add_068",
            "nullable_safe_add_cluborientation",
            "PDF_RENDER_POOL_FLYWAYDRIFTCHECK",
            "EngineeringGuild_FlywayDriftCheck",
            260,
            4,
            1.6,
            83.4,
            "FlywayDriftCheck_ClubOrientation_nullable_safe_add_Evt068"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_cascade_rule_audit_069",
            "cascade_rule_audit_certificationexam",
            "TX_PESSIMISTIC_FLYWAYDRIFTCHECK",
            "CyberDefenseLab_FlywayDriftCheck",
            49,
            5,
            1.75,
            95.9,
            "FlywayDriftCheck_CertificationExam_cascade_rule_audit_Evt069"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_enum_compat_070",
            "enum_compat_techsymposium",
            "INDEX_COVERED_FLYWAYDRIFTCHECK",
            "DebateUnion_FlywayDriftCheck",
            68,
            1,
            1.9,
            92.4,
            "FlywayDriftCheck_TechSymposium_enum_compat_Evt070"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_checksum_immutable_071",
            "checksum_immutable_culturalfest",
            "WS_FANOUT_SHARD_FLYWAYDRIFTCHECK",
            "DesignCollective_FlywayDriftCheck",
            97,
            2,
            2.05,
            89.0,
            "FlywayDriftCheck_CulturalFest_checksum_immutable_Evt071"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_fk_index_present_072",
            "fk_index_present_sportsleague",
            "BATCH_ASYNC_JOB_FLYWAYDRIFTCHECK",
            "CloudNativeChapter_FlywayDriftCheck",
            156,
            3,
            1.0,
            92.4,
            "FlywayDriftCheck_SportsLeague_fk_index_present_Evt072"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_nullable_safe_add_073",
            "nullable_safe_add_researchcolloquium",
            "SANDBOX_WEBHOOK_FLYWAYDRIFTCHECK",
            "EngineeringGuild_FlywayDriftCheck",
            220,
            4,
            1.15,
            88.4,
            "FlywayDriftCheck_ResearchColloquium_nullable_safe_add_Evt073"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_cascade_rule_audit_074",
            "cascade_rule_audit_opensourceday",
            "PDF_RENDER_POOL_FLYWAYDRIFTCHECK",
            "CyberDefenseLab_FlywayDriftCheck",
            284,
            5,
            1.3,
            83.4,
            "FlywayDriftCheck_OpenSourceDay_cascade_rule_audit_Evt074"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_enum_compat_075",
            "enum_compat_keynoteplenary",
            "TX_PESSIMISTIC_FLYWAYDRIFTCHECK",
            "DebateUnion_FlywayDriftCheck",
            73,
            1,
            1.45,
            95.9,
            "FlywayDriftCheck_KeynotePlenary_enum_compat_Evt075"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_checksum_immutable_076",
            "checksum_immutable_paneldebate",
            "INDEX_COVERED_FLYWAYDRIFTCHECK",
            "DesignCollective_FlywayDriftCheck",
            92,
            2,
            1.6,
            92.4,
            "FlywayDriftCheck_PanelDebate_checksum_immutable_Evt076"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_fk_index_present_077",
            "fk_index_present_campushackathon",
            "WS_FANOUT_SHARD_FLYWAYDRIFTCHECK",
            "CloudNativeChapter_FlywayDriftCheck",
            121,
            3,
            1.75,
            89.0,
            "FlywayDriftCheck_CampusHackathon_fk_index_present_Evt077"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_nullable_safe_add_078",
            "nullable_safe_add_workshoplab",
            "BATCH_ASYNC_JOB_FLYWAYDRIFTCHECK",
            "EngineeringGuild_FlywayDriftCheck",
            180,
            4,
            1.9,
            92.4,
            "FlywayDriftCheck_WorkshopLab_nullable_safe_add_Evt078"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_cascade_rule_audit_079",
            "cascade_rule_audit_careerexpo",
            "SANDBOX_WEBHOOK_FLYWAYDRIFTCHECK",
            "CyberDefenseLab_FlywayDriftCheck",
            244,
            5,
            2.05,
            88.4,
            "FlywayDriftCheck_CareerExpo_cascade_rule_audit_Evt079"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_enum_compat_080",
            "enum_compat_alumnisummit",
            "PDF_RENDER_POOL_FLYWAYDRIFTCHECK",
            "DebateUnion_FlywayDriftCheck",
            308,
            1,
            1.0,
            83.4,
            "FlywayDriftCheck_AlumniSummit_enum_compat_Evt080"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_checksum_immutable_081",
            "checksum_immutable_founderpitch",
            "TX_PESSIMISTIC_FLYWAYDRIFTCHECK",
            "DesignCollective_FlywayDriftCheck",
            97,
            2,
            1.15,
            95.9,
            "FlywayDriftCheck_FounderPitch_checksum_immutable_Evt081"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_fk_index_present_082",
            "fk_index_present_volunteerdrive",
            "INDEX_COVERED_FLYWAYDRIFTCHECK",
            "CloudNativeChapter_FlywayDriftCheck",
            116,
            3,
            1.3,
            92.4,
            "FlywayDriftCheck_VolunteerDrive_fk_index_present_Evt082"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_nullable_safe_add_083",
            "nullable_safe_add_cluborientation",
            "WS_FANOUT_SHARD_FLYWAYDRIFTCHECK",
            "EngineeringGuild_FlywayDriftCheck",
            145,
            4,
            1.45,
            89.0,
            "FlywayDriftCheck_ClubOrientation_nullable_safe_add_Evt083"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_cascade_rule_audit_084",
            "cascade_rule_audit_certificationexam",
            "BATCH_ASYNC_JOB_FLYWAYDRIFTCHECK",
            "CyberDefenseLab_FlywayDriftCheck",
            120,
            5,
            1.6,
            92.4,
            "FlywayDriftCheck_CertificationExam_cascade_rule_audit_Evt084"
        ));
        return entries;
    }

    private static List<FlywayDriftCheckPolicyRule> loadStageEpsilonPolicies() {
        List<FlywayDriftCheckPolicyRule> entries = new ArrayList<>(22);
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_enum_compat_085",
            "enum_compat_volunteerdrive",
            "PDF_RENDER_POOL_FLYWAYDRIFTCHECK",
            "DataScienceClub_FlywayDriftCheck",
            244,
            1,
            1.75,
            84.6,
            "FlywayDriftCheck_VolunteerDrive_enum_compat_Evt085"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_checksum_immutable_086",
            "checksum_immutable_cluborientation",
            "TX_PESSIMISTIC_FLYWAYDRIFTCHECK",
            "AthleticsCouncil_FlywayDriftCheck",
            33,
            2,
            1.9,
            97.0,
            "FlywayDriftCheck_ClubOrientation_checksum_immutable_Evt086"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_fk_index_present_087",
            "fk_index_present_certificationexam",
            "INDEX_COVERED_FLYWAYDRIFTCHECK",
            "FinTechForum_FlywayDriftCheck",
            52,
            3,
            2.05,
            93.6,
            "FlywayDriftCheck_CertificationExam_fk_index_present_Evt087"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_nullable_safe_add_088",
            "nullable_safe_add_techsymposium",
            "WS_FANOUT_SHARD_FLYWAYDRIFTCHECK",
            "EntrepreneurCell_FlywayDriftCheck",
            81,
            4,
            1.0,
            90.2,
            "FlywayDriftCheck_TechSymposium_nullable_safe_add_Evt088"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_cascade_rule_audit_089",
            "cascade_rule_audit_culturalfest",
            "BATCH_ASYNC_JOB_FLYWAYDRIFTCHECK",
            "RoboticsSociety_FlywayDriftCheck",
            140,
            5,
            1.15,
            86.4,
            "FlywayDriftCheck_CulturalFest_cascade_rule_audit_Evt089"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_enum_compat_090",
            "enum_compat_sportsleague",
            "SANDBOX_WEBHOOK_FLYWAYDRIFTCHECK",
            "DataScienceClub_FlywayDriftCheck",
            204,
            1,
            1.3,
            89.6,
            "FlywayDriftCheck_SportsLeague_enum_compat_Evt090"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_checksum_immutable_091",
            "checksum_immutable_researchcolloquium",
            "PDF_RENDER_POOL_FLYWAYDRIFTCHECK",
            "AthleticsCouncil_FlywayDriftCheck",
            268,
            2,
            1.45,
            84.6,
            "FlywayDriftCheck_ResearchColloquium_checksum_immutable_Evt091"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_fk_index_present_092",
            "fk_index_present_opensourceday",
            "TX_PESSIMISTIC_FLYWAYDRIFTCHECK",
            "FinTechForum_FlywayDriftCheck",
            57,
            3,
            1.6,
            97.0,
            "FlywayDriftCheck_OpenSourceDay_fk_index_present_Evt092"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_nullable_safe_add_093",
            "nullable_safe_add_keynoteplenary",
            "INDEX_COVERED_FLYWAYDRIFTCHECK",
            "EntrepreneurCell_FlywayDriftCheck",
            76,
            4,
            1.75,
            93.6,
            "FlywayDriftCheck_KeynotePlenary_nullable_safe_add_Evt093"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_cascade_rule_audit_094",
            "cascade_rule_audit_paneldebate",
            "WS_FANOUT_SHARD_FLYWAYDRIFTCHECK",
            "RoboticsSociety_FlywayDriftCheck",
            105,
            5,
            1.9,
            90.2,
            "FlywayDriftCheck_PanelDebate_cascade_rule_audit_Evt094"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_enum_compat_095",
            "enum_compat_campushackathon",
            "BATCH_ASYNC_JOB_FLYWAYDRIFTCHECK",
            "DataScienceClub_FlywayDriftCheck",
            164,
            1,
            2.05,
            86.4,
            "FlywayDriftCheck_CampusHackathon_enum_compat_Evt095"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_checksum_immutable_096",
            "checksum_immutable_workshoplab",
            "SANDBOX_WEBHOOK_FLYWAYDRIFTCHECK",
            "AthleticsCouncil_FlywayDriftCheck",
            228,
            2,
            1.0,
            89.6,
            "FlywayDriftCheck_WorkshopLab_checksum_immutable_Evt096"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_fk_index_present_097",
            "fk_index_present_careerexpo",
            "PDF_RENDER_POOL_FLYWAYDRIFTCHECK",
            "FinTechForum_FlywayDriftCheck",
            292,
            3,
            1.15,
            84.6,
            "FlywayDriftCheck_CareerExpo_fk_index_present_Evt097"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_nullable_safe_add_098",
            "nullable_safe_add_alumnisummit",
            "TX_PESSIMISTIC_FLYWAYDRIFTCHECK",
            "EntrepreneurCell_FlywayDriftCheck",
            81,
            4,
            1.3,
            97.0,
            "FlywayDriftCheck_AlumniSummit_nullable_safe_add_Evt098"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_cascade_rule_audit_099",
            "cascade_rule_audit_founderpitch",
            "INDEX_COVERED_FLYWAYDRIFTCHECK",
            "RoboticsSociety_FlywayDriftCheck",
            100,
            5,
            1.45,
            93.6,
            "FlywayDriftCheck_FounderPitch_cascade_rule_audit_Evt099"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_enum_compat_100",
            "enum_compat_volunteerdrive",
            "WS_FANOUT_SHARD_FLYWAYDRIFTCHECK",
            "DataScienceClub_FlywayDriftCheck",
            129,
            1,
            1.6,
            90.2,
            "FlywayDriftCheck_VolunteerDrive_enum_compat_Evt100"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_checksum_immutable_101",
            "checksum_immutable_cluborientation",
            "BATCH_ASYNC_JOB_FLYWAYDRIFTCHECK",
            "AthleticsCouncil_FlywayDriftCheck",
            188,
            2,
            1.75,
            86.4,
            "FlywayDriftCheck_ClubOrientation_checksum_immutable_Evt101"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_fk_index_present_102",
            "fk_index_present_certificationexam",
            "SANDBOX_WEBHOOK_FLYWAYDRIFTCHECK",
            "FinTechForum_FlywayDriftCheck",
            252,
            3,
            1.9,
            89.6,
            "FlywayDriftCheck_CertificationExam_fk_index_present_Evt102"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_nullable_safe_add_103",
            "nullable_safe_add_techsymposium",
            "PDF_RENDER_POOL_FLYWAYDRIFTCHECK",
            "EntrepreneurCell_FlywayDriftCheck",
            316,
            4,
            2.05,
            84.6,
            "FlywayDriftCheck_TechSymposium_nullable_safe_add_Evt103"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_cascade_rule_audit_104",
            "cascade_rule_audit_culturalfest",
            "TX_PESSIMISTIC_FLYWAYDRIFTCHECK",
            "RoboticsSociety_FlywayDriftCheck",
            105,
            5,
            1.0,
            97.0,
            "FlywayDriftCheck_CulturalFest_cascade_rule_audit_Evt104"
        ));
        entries.add(new FlywayDriftCheckPolicyRule(
            "es_flyway_drift_check_enum_compat_105",
            "enum_compat_sportsleague",
            "INDEX_COVERED_FLYWAYDRIFTCHECK",
            "DataScienceClub_FlywayDriftCheck",
            40,
            1,
            1.15,
            93.6,
            "FlywayDriftCheck_SportsLeague_enum_compat_Evt105"
        ));
        return entries;
    }

    public double computeFlywayDriftCheckChecksumImmutableSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for FlywayDriftCheck.checksum_immutable");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeFlywayDriftCheckFkIndexPresentSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for FlywayDriftCheck.fk_index_present");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeFlywayDriftCheckNullableSafeAddSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for FlywayDriftCheck.nullable_safe_add");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeFlywayDriftCheckCascadeRuleAuditSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for FlywayDriftCheck.cascade_rule_audit");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeFlywayDriftCheckEnumCompatSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for FlywayDriftCheck.enum_compat");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
