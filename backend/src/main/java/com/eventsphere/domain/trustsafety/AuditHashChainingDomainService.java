package com.eventsphere.domain.trustsafety;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class AuditHashChainingDomainService {

    public record AuditHashChainingPolicyRule(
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

    public record AuditHashChainingAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<AuditHashChainingPolicyRule> violations
    ) {}

    private final Map<String, AuditHashChainingPolicyRule> policyCatalog = new LinkedHashMap<>();

    public AuditHashChainingDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<AuditHashChainingPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public AuditHashChainingAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<AuditHashChainingPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new AuditHashChainingAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<AuditHashChainingPolicyRule> loadStageAlphaPolicies() {
        List<AuditHashChainingPolicyRule> entries = new ArrayList<>(22);
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_prev_sha256_link_001",
            "prev_sha256_link_techsymposium",
            "INDEX_COVERED_AUDITHASHCHAINING",
            "RoboticsSociety_AuditHashChaining",
            44,
            2,
            1.15,
            96.0,
            "AuditHashChaining_TechSymposium_prev_sha256_link_Evt001"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_actor_role_stamp_002",
            "actor_role_stamp_culturalfest",
            "WS_FANOUT_SHARD_AUDITHASHCHAINING",
            "DataScienceClub_AuditHashChaining",
            73,
            3,
            1.3,
            92.6,
            "AuditHashChaining_CulturalFest_actor_role_stamp_Evt002"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_before_after_diff_003",
            "before_after_diff_sportsleague",
            "BATCH_ASYNC_JOB_AUDITHASHCHAINING",
            "AthleticsCouncil_AuditHashChaining",
            132,
            4,
            1.45,
            88.8,
            "AuditHashChaining_SportsLeague_before_after_diff_Evt003"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_tamper_verify_cli_004",
            "tamper_verify_cli_researchcolloquium",
            "SANDBOX_WEBHOOK_AUDITHASHCHAINING",
            "FinTechForum_AuditHashChaining",
            196,
            5,
            1.6,
            84.8,
            "AuditHashChaining_ResearchColloquium_tamper_verify_cli_Evt004"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_retention_7yr_005",
            "retention_7yr_opensourceday",
            "PDF_RENDER_POOL_AUDITHASHCHAINING",
            "EntrepreneurCell_AuditHashChaining",
            260,
            1,
            1.75,
            79.8,
            "AuditHashChaining_OpenSourceDay_retention_7yr_Evt005"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_prev_sha256_link_006",
            "prev_sha256_link_keynoteplenary",
            "TX_PESSIMISTIC_AUDITHASHCHAINING",
            "RoboticsSociety_AuditHashChaining",
            49,
            2,
            1.9,
            97.0,
            "AuditHashChaining_KeynotePlenary_prev_sha256_link_Evt006"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_actor_role_stamp_007",
            "actor_role_stamp_paneldebate",
            "INDEX_COVERED_AUDITHASHCHAINING",
            "DataScienceClub_AuditHashChaining",
            68,
            3,
            2.05,
            96.0,
            "AuditHashChaining_PanelDebate_actor_role_stamp_Evt007"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_before_after_diff_008",
            "before_after_diff_campushackathon",
            "WS_FANOUT_SHARD_AUDITHASHCHAINING",
            "AthleticsCouncil_AuditHashChaining",
            97,
            4,
            1.0,
            92.6,
            "AuditHashChaining_CampusHackathon_before_after_diff_Evt008"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_tamper_verify_cli_009",
            "tamper_verify_cli_workshoplab",
            "BATCH_ASYNC_JOB_AUDITHASHCHAINING",
            "FinTechForum_AuditHashChaining",
            156,
            5,
            1.15,
            88.8,
            "AuditHashChaining_WorkshopLab_tamper_verify_cli_Evt009"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_retention_7yr_010",
            "retention_7yr_careerexpo",
            "SANDBOX_WEBHOOK_AUDITHASHCHAINING",
            "EntrepreneurCell_AuditHashChaining",
            220,
            1,
            1.3,
            84.8,
            "AuditHashChaining_CareerExpo_retention_7yr_Evt010"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_prev_sha256_link_011",
            "prev_sha256_link_alumnisummit",
            "PDF_RENDER_POOL_AUDITHASHCHAINING",
            "RoboticsSociety_AuditHashChaining",
            284,
            2,
            1.45,
            79.8,
            "AuditHashChaining_AlumniSummit_prev_sha256_link_Evt011"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_actor_role_stamp_012",
            "actor_role_stamp_founderpitch",
            "TX_PESSIMISTIC_AUDITHASHCHAINING",
            "DataScienceClub_AuditHashChaining",
            73,
            3,
            1.6,
            97.0,
            "AuditHashChaining_FounderPitch_actor_role_stamp_Evt012"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_before_after_diff_013",
            "before_after_diff_volunteerdrive",
            "INDEX_COVERED_AUDITHASHCHAINING",
            "AthleticsCouncil_AuditHashChaining",
            92,
            4,
            1.75,
            96.0,
            "AuditHashChaining_VolunteerDrive_before_after_diff_Evt013"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_tamper_verify_cli_014",
            "tamper_verify_cli_cluborientation",
            "WS_FANOUT_SHARD_AUDITHASHCHAINING",
            "FinTechForum_AuditHashChaining",
            121,
            5,
            1.9,
            92.6,
            "AuditHashChaining_ClubOrientation_tamper_verify_cli_Evt014"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_retention_7yr_015",
            "retention_7yr_certificationexam",
            "BATCH_ASYNC_JOB_AUDITHASHCHAINING",
            "EntrepreneurCell_AuditHashChaining",
            180,
            1,
            2.05,
            88.8,
            "AuditHashChaining_CertificationExam_retention_7yr_Evt015"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_prev_sha256_link_016",
            "prev_sha256_link_techsymposium",
            "SANDBOX_WEBHOOK_AUDITHASHCHAINING",
            "RoboticsSociety_AuditHashChaining",
            244,
            2,
            1.0,
            84.8,
            "AuditHashChaining_TechSymposium_prev_sha256_link_Evt016"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_actor_role_stamp_017",
            "actor_role_stamp_culturalfest",
            "PDF_RENDER_POOL_AUDITHASHCHAINING",
            "DataScienceClub_AuditHashChaining",
            308,
            3,
            1.15,
            79.8,
            "AuditHashChaining_CulturalFest_actor_role_stamp_Evt017"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_before_after_diff_018",
            "before_after_diff_sportsleague",
            "TX_PESSIMISTIC_AUDITHASHCHAINING",
            "AthleticsCouncil_AuditHashChaining",
            97,
            4,
            1.3,
            97.0,
            "AuditHashChaining_SportsLeague_before_after_diff_Evt018"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_tamper_verify_cli_019",
            "tamper_verify_cli_researchcolloquium",
            "INDEX_COVERED_AUDITHASHCHAINING",
            "FinTechForum_AuditHashChaining",
            116,
            5,
            1.45,
            96.0,
            "AuditHashChaining_ResearchColloquium_tamper_verify_cli_Evt019"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_retention_7yr_020",
            "retention_7yr_opensourceday",
            "WS_FANOUT_SHARD_AUDITHASHCHAINING",
            "EntrepreneurCell_AuditHashChaining",
            145,
            1,
            1.6,
            92.6,
            "AuditHashChaining_OpenSourceDay_retention_7yr_Evt020"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_prev_sha256_link_021",
            "prev_sha256_link_keynoteplenary",
            "BATCH_ASYNC_JOB_AUDITHASHCHAINING",
            "RoboticsSociety_AuditHashChaining",
            120,
            2,
            1.75,
            88.8,
            "AuditHashChaining_KeynotePlenary_prev_sha256_link_Evt021"
        ));
        return entries;
    }

    private static List<AuditHashChainingPolicyRule> loadStageBetaPolicies() {
        List<AuditHashChainingPolicyRule> entries = new ArrayList<>(22);
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_actor_role_stamp_022",
            "actor_role_stamp_researchcolloquium",
            "PDF_RENDER_POOL_AUDITHASHCHAINING",
            "DesignCollective_AuditHashChaining",
            244,
            3,
            1.9,
            81.0,
            "AuditHashChaining_ResearchColloquium_actor_role_stamp_Evt022"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_before_after_diff_023",
            "before_after_diff_opensourceday",
            "TX_PESSIMISTIC_AUDITHASHCHAINING",
            "CloudNativeChapter_AuditHashChaining",
            33,
            4,
            2.05,
            93.5,
            "AuditHashChaining_OpenSourceDay_before_after_diff_Evt023"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_tamper_verify_cli_024",
            "tamper_verify_cli_keynoteplenary",
            "INDEX_COVERED_AUDITHASHCHAINING",
            "EngineeringGuild_AuditHashChaining",
            52,
            5,
            1.0,
            97.0,
            "AuditHashChaining_KeynotePlenary_tamper_verify_cli_Evt024"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_retention_7yr_025",
            "retention_7yr_paneldebate",
            "WS_FANOUT_SHARD_AUDITHASHCHAINING",
            "CyberDefenseLab_AuditHashChaining",
            81,
            1,
            1.15,
            93.8,
            "AuditHashChaining_PanelDebate_retention_7yr_Evt025"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_prev_sha256_link_026",
            "prev_sha256_link_campushackathon",
            "BATCH_ASYNC_JOB_AUDITHASHCHAINING",
            "DebateUnion_AuditHashChaining",
            140,
            2,
            1.3,
            90.0,
            "AuditHashChaining_CampusHackathon_prev_sha256_link_Evt026"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_actor_role_stamp_027",
            "actor_role_stamp_workshoplab",
            "SANDBOX_WEBHOOK_AUDITHASHCHAINING",
            "DesignCollective_AuditHashChaining",
            204,
            3,
            1.45,
            86.0,
            "AuditHashChaining_WorkshopLab_actor_role_stamp_Evt027"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_before_after_diff_028",
            "before_after_diff_careerexpo",
            "PDF_RENDER_POOL_AUDITHASHCHAINING",
            "CloudNativeChapter_AuditHashChaining",
            268,
            4,
            1.6,
            81.0,
            "AuditHashChaining_CareerExpo_before_after_diff_Evt028"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_tamper_verify_cli_029",
            "tamper_verify_cli_alumnisummit",
            "TX_PESSIMISTIC_AUDITHASHCHAINING",
            "EngineeringGuild_AuditHashChaining",
            57,
            5,
            1.75,
            93.5,
            "AuditHashChaining_AlumniSummit_tamper_verify_cli_Evt029"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_retention_7yr_030",
            "retention_7yr_founderpitch",
            "INDEX_COVERED_AUDITHASHCHAINING",
            "CyberDefenseLab_AuditHashChaining",
            76,
            1,
            1.9,
            97.0,
            "AuditHashChaining_FounderPitch_retention_7yr_Evt030"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_prev_sha256_link_031",
            "prev_sha256_link_volunteerdrive",
            "WS_FANOUT_SHARD_AUDITHASHCHAINING",
            "DebateUnion_AuditHashChaining",
            105,
            2,
            2.05,
            93.8,
            "AuditHashChaining_VolunteerDrive_prev_sha256_link_Evt031"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_actor_role_stamp_032",
            "actor_role_stamp_cluborientation",
            "BATCH_ASYNC_JOB_AUDITHASHCHAINING",
            "DesignCollective_AuditHashChaining",
            164,
            3,
            1.0,
            90.0,
            "AuditHashChaining_ClubOrientation_actor_role_stamp_Evt032"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_before_after_diff_033",
            "before_after_diff_certificationexam",
            "SANDBOX_WEBHOOK_AUDITHASHCHAINING",
            "CloudNativeChapter_AuditHashChaining",
            228,
            4,
            1.15,
            86.0,
            "AuditHashChaining_CertificationExam_before_after_diff_Evt033"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_tamper_verify_cli_034",
            "tamper_verify_cli_techsymposium",
            "PDF_RENDER_POOL_AUDITHASHCHAINING",
            "EngineeringGuild_AuditHashChaining",
            292,
            5,
            1.3,
            81.0,
            "AuditHashChaining_TechSymposium_tamper_verify_cli_Evt034"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_retention_7yr_035",
            "retention_7yr_culturalfest",
            "TX_PESSIMISTIC_AUDITHASHCHAINING",
            "CyberDefenseLab_AuditHashChaining",
            81,
            1,
            1.45,
            93.5,
            "AuditHashChaining_CulturalFest_retention_7yr_Evt035"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_prev_sha256_link_036",
            "prev_sha256_link_sportsleague",
            "INDEX_COVERED_AUDITHASHCHAINING",
            "DebateUnion_AuditHashChaining",
            100,
            2,
            1.6,
            97.0,
            "AuditHashChaining_SportsLeague_prev_sha256_link_Evt036"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_actor_role_stamp_037",
            "actor_role_stamp_researchcolloquium",
            "WS_FANOUT_SHARD_AUDITHASHCHAINING",
            "DesignCollective_AuditHashChaining",
            129,
            3,
            1.75,
            93.8,
            "AuditHashChaining_ResearchColloquium_actor_role_stamp_Evt037"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_before_after_diff_038",
            "before_after_diff_opensourceday",
            "BATCH_ASYNC_JOB_AUDITHASHCHAINING",
            "CloudNativeChapter_AuditHashChaining",
            188,
            4,
            1.9,
            90.0,
            "AuditHashChaining_OpenSourceDay_before_after_diff_Evt038"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_tamper_verify_cli_039",
            "tamper_verify_cli_keynoteplenary",
            "SANDBOX_WEBHOOK_AUDITHASHCHAINING",
            "EngineeringGuild_AuditHashChaining",
            252,
            5,
            2.05,
            86.0,
            "AuditHashChaining_KeynotePlenary_tamper_verify_cli_Evt039"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_retention_7yr_040",
            "retention_7yr_paneldebate",
            "PDF_RENDER_POOL_AUDITHASHCHAINING",
            "CyberDefenseLab_AuditHashChaining",
            316,
            1,
            1.0,
            81.0,
            "AuditHashChaining_PanelDebate_retention_7yr_Evt040"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_prev_sha256_link_041",
            "prev_sha256_link_campushackathon",
            "TX_PESSIMISTIC_AUDITHASHCHAINING",
            "DebateUnion_AuditHashChaining",
            105,
            2,
            1.15,
            93.5,
            "AuditHashChaining_CampusHackathon_prev_sha256_link_Evt041"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_actor_role_stamp_042",
            "actor_role_stamp_workshoplab",
            "INDEX_COVERED_AUDITHASHCHAINING",
            "DesignCollective_AuditHashChaining",
            40,
            3,
            1.3,
            97.0,
            "AuditHashChaining_WorkshopLab_actor_role_stamp_Evt042"
        ));
        return entries;
    }

    private static List<AuditHashChainingPolicyRule> loadStageGammaPolicies() {
        List<AuditHashChainingPolicyRule> entries = new ArrayList<>(22);
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_before_after_diff_043",
            "before_after_diff_paneldebate",
            "BATCH_ASYNC_JOB_AUDITHASHCHAINING",
            "FinTechForum_AuditHashChaining",
            124,
            4,
            1.45,
            91.2,
            "AuditHashChaining_PanelDebate_before_after_diff_Evt043"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_tamper_verify_cli_044",
            "tamper_verify_cli_campushackathon",
            "SANDBOX_WEBHOOK_AUDITHASHCHAINING",
            "EntrepreneurCell_AuditHashChaining",
            188,
            5,
            1.6,
            87.2,
            "AuditHashChaining_CampusHackathon_tamper_verify_cli_Evt044"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_retention_7yr_045",
            "retention_7yr_workshoplab",
            "PDF_RENDER_POOL_AUDITHASHCHAINING",
            "RoboticsSociety_AuditHashChaining",
            252,
            1,
            1.75,
            82.2,
            "AuditHashChaining_WorkshopLab_retention_7yr_Evt045"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_prev_sha256_link_046",
            "prev_sha256_link_careerexpo",
            "TX_PESSIMISTIC_AUDITHASHCHAINING",
            "DataScienceClub_AuditHashChaining",
            41,
            2,
            1.9,
            94.7,
            "AuditHashChaining_CareerExpo_prev_sha256_link_Evt046"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_actor_role_stamp_047",
            "actor_role_stamp_alumnisummit",
            "INDEX_COVERED_AUDITHASHCHAINING",
            "AthleticsCouncil_AuditHashChaining",
            60,
            3,
            2.05,
            91.2,
            "AuditHashChaining_AlumniSummit_actor_role_stamp_Evt047"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_before_after_diff_048",
            "before_after_diff_founderpitch",
            "WS_FANOUT_SHARD_AUDITHASHCHAINING",
            "FinTechForum_AuditHashChaining",
            89,
            4,
            1.0,
            95.0,
            "AuditHashChaining_FounderPitch_before_after_diff_Evt048"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_tamper_verify_cli_049",
            "tamper_verify_cli_volunteerdrive",
            "BATCH_ASYNC_JOB_AUDITHASHCHAINING",
            "EntrepreneurCell_AuditHashChaining",
            148,
            5,
            1.15,
            91.2,
            "AuditHashChaining_VolunteerDrive_tamper_verify_cli_Evt049"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_retention_7yr_050",
            "retention_7yr_cluborientation",
            "SANDBOX_WEBHOOK_AUDITHASHCHAINING",
            "RoboticsSociety_AuditHashChaining",
            212,
            1,
            1.3,
            87.2,
            "AuditHashChaining_ClubOrientation_retention_7yr_Evt050"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_prev_sha256_link_051",
            "prev_sha256_link_certificationexam",
            "PDF_RENDER_POOL_AUDITHASHCHAINING",
            "DataScienceClub_AuditHashChaining",
            276,
            2,
            1.45,
            82.2,
            "AuditHashChaining_CertificationExam_prev_sha256_link_Evt051"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_actor_role_stamp_052",
            "actor_role_stamp_techsymposium",
            "TX_PESSIMISTIC_AUDITHASHCHAINING",
            "AthleticsCouncil_AuditHashChaining",
            65,
            3,
            1.6,
            94.7,
            "AuditHashChaining_TechSymposium_actor_role_stamp_Evt052"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_before_after_diff_053",
            "before_after_diff_culturalfest",
            "INDEX_COVERED_AUDITHASHCHAINING",
            "FinTechForum_AuditHashChaining",
            84,
            4,
            1.75,
            91.2,
            "AuditHashChaining_CulturalFest_before_after_diff_Evt053"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_tamper_verify_cli_054",
            "tamper_verify_cli_sportsleague",
            "WS_FANOUT_SHARD_AUDITHASHCHAINING",
            "EntrepreneurCell_AuditHashChaining",
            113,
            5,
            1.9,
            95.0,
            "AuditHashChaining_SportsLeague_tamper_verify_cli_Evt054"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_retention_7yr_055",
            "retention_7yr_researchcolloquium",
            "BATCH_ASYNC_JOB_AUDITHASHCHAINING",
            "RoboticsSociety_AuditHashChaining",
            172,
            1,
            2.05,
            91.2,
            "AuditHashChaining_ResearchColloquium_retention_7yr_Evt055"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_prev_sha256_link_056",
            "prev_sha256_link_opensourceday",
            "SANDBOX_WEBHOOK_AUDITHASHCHAINING",
            "DataScienceClub_AuditHashChaining",
            236,
            2,
            1.0,
            87.2,
            "AuditHashChaining_OpenSourceDay_prev_sha256_link_Evt056"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_actor_role_stamp_057",
            "actor_role_stamp_keynoteplenary",
            "PDF_RENDER_POOL_AUDITHASHCHAINING",
            "AthleticsCouncil_AuditHashChaining",
            300,
            3,
            1.15,
            82.2,
            "AuditHashChaining_KeynotePlenary_actor_role_stamp_Evt057"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_before_after_diff_058",
            "before_after_diff_paneldebate",
            "TX_PESSIMISTIC_AUDITHASHCHAINING",
            "FinTechForum_AuditHashChaining",
            89,
            4,
            1.3,
            94.7,
            "AuditHashChaining_PanelDebate_before_after_diff_Evt058"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_tamper_verify_cli_059",
            "tamper_verify_cli_campushackathon",
            "INDEX_COVERED_AUDITHASHCHAINING",
            "EntrepreneurCell_AuditHashChaining",
            108,
            5,
            1.45,
            91.2,
            "AuditHashChaining_CampusHackathon_tamper_verify_cli_Evt059"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_retention_7yr_060",
            "retention_7yr_workshoplab",
            "WS_FANOUT_SHARD_AUDITHASHCHAINING",
            "RoboticsSociety_AuditHashChaining",
            137,
            1,
            1.6,
            95.0,
            "AuditHashChaining_WorkshopLab_retention_7yr_Evt060"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_prev_sha256_link_061",
            "prev_sha256_link_careerexpo",
            "BATCH_ASYNC_JOB_AUDITHASHCHAINING",
            "DataScienceClub_AuditHashChaining",
            196,
            2,
            1.75,
            91.2,
            "AuditHashChaining_CareerExpo_prev_sha256_link_Evt061"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_actor_role_stamp_062",
            "actor_role_stamp_alumnisummit",
            "SANDBOX_WEBHOOK_AUDITHASHCHAINING",
            "AthleticsCouncil_AuditHashChaining",
            260,
            3,
            1.9,
            87.2,
            "AuditHashChaining_AlumniSummit_actor_role_stamp_Evt062"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_before_after_diff_063",
            "before_after_diff_founderpitch",
            "PDF_RENDER_POOL_AUDITHASHCHAINING",
            "FinTechForum_AuditHashChaining",
            240,
            4,
            2.05,
            82.2,
            "AuditHashChaining_FounderPitch_before_after_diff_Evt063"
        ));
        return entries;
    }

    private static List<AuditHashChainingPolicyRule> loadStageDeltaPolicies() {
        List<AuditHashChainingPolicyRule> entries = new ArrayList<>(22);
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_tamper_verify_cli_064",
            "tamper_verify_cli_careerexpo",
            "INDEX_COVERED_AUDITHASHCHAINING",
            "CyberDefenseLab_AuditHashChaining",
            44,
            5,
            1.0,
            92.4,
            "AuditHashChaining_CareerExpo_tamper_verify_cli_Evt064"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_retention_7yr_065",
            "retention_7yr_alumnisummit",
            "WS_FANOUT_SHARD_AUDITHASHCHAINING",
            "DebateUnion_AuditHashChaining",
            73,
            1,
            1.15,
            89.0,
            "AuditHashChaining_AlumniSummit_retention_7yr_Evt065"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_prev_sha256_link_066",
            "prev_sha256_link_founderpitch",
            "BATCH_ASYNC_JOB_AUDITHASHCHAINING",
            "DesignCollective_AuditHashChaining",
            132,
            2,
            1.3,
            92.4,
            "AuditHashChaining_FounderPitch_prev_sha256_link_Evt066"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_actor_role_stamp_067",
            "actor_role_stamp_volunteerdrive",
            "SANDBOX_WEBHOOK_AUDITHASHCHAINING",
            "CloudNativeChapter_AuditHashChaining",
            196,
            3,
            1.45,
            88.4,
            "AuditHashChaining_VolunteerDrive_actor_role_stamp_Evt067"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_before_after_diff_068",
            "before_after_diff_cluborientation",
            "PDF_RENDER_POOL_AUDITHASHCHAINING",
            "EngineeringGuild_AuditHashChaining",
            260,
            4,
            1.6,
            83.4,
            "AuditHashChaining_ClubOrientation_before_after_diff_Evt068"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_tamper_verify_cli_069",
            "tamper_verify_cli_certificationexam",
            "TX_PESSIMISTIC_AUDITHASHCHAINING",
            "CyberDefenseLab_AuditHashChaining",
            49,
            5,
            1.75,
            95.9,
            "AuditHashChaining_CertificationExam_tamper_verify_cli_Evt069"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_retention_7yr_070",
            "retention_7yr_techsymposium",
            "INDEX_COVERED_AUDITHASHCHAINING",
            "DebateUnion_AuditHashChaining",
            68,
            1,
            1.9,
            92.4,
            "AuditHashChaining_TechSymposium_retention_7yr_Evt070"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_prev_sha256_link_071",
            "prev_sha256_link_culturalfest",
            "WS_FANOUT_SHARD_AUDITHASHCHAINING",
            "DesignCollective_AuditHashChaining",
            97,
            2,
            2.05,
            89.0,
            "AuditHashChaining_CulturalFest_prev_sha256_link_Evt071"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_actor_role_stamp_072",
            "actor_role_stamp_sportsleague",
            "BATCH_ASYNC_JOB_AUDITHASHCHAINING",
            "CloudNativeChapter_AuditHashChaining",
            156,
            3,
            1.0,
            92.4,
            "AuditHashChaining_SportsLeague_actor_role_stamp_Evt072"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_before_after_diff_073",
            "before_after_diff_researchcolloquium",
            "SANDBOX_WEBHOOK_AUDITHASHCHAINING",
            "EngineeringGuild_AuditHashChaining",
            220,
            4,
            1.15,
            88.4,
            "AuditHashChaining_ResearchColloquium_before_after_diff_Evt073"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_tamper_verify_cli_074",
            "tamper_verify_cli_opensourceday",
            "PDF_RENDER_POOL_AUDITHASHCHAINING",
            "CyberDefenseLab_AuditHashChaining",
            284,
            5,
            1.3,
            83.4,
            "AuditHashChaining_OpenSourceDay_tamper_verify_cli_Evt074"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_retention_7yr_075",
            "retention_7yr_keynoteplenary",
            "TX_PESSIMISTIC_AUDITHASHCHAINING",
            "DebateUnion_AuditHashChaining",
            73,
            1,
            1.45,
            95.9,
            "AuditHashChaining_KeynotePlenary_retention_7yr_Evt075"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_prev_sha256_link_076",
            "prev_sha256_link_paneldebate",
            "INDEX_COVERED_AUDITHASHCHAINING",
            "DesignCollective_AuditHashChaining",
            92,
            2,
            1.6,
            92.4,
            "AuditHashChaining_PanelDebate_prev_sha256_link_Evt076"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_actor_role_stamp_077",
            "actor_role_stamp_campushackathon",
            "WS_FANOUT_SHARD_AUDITHASHCHAINING",
            "CloudNativeChapter_AuditHashChaining",
            121,
            3,
            1.75,
            89.0,
            "AuditHashChaining_CampusHackathon_actor_role_stamp_Evt077"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_before_after_diff_078",
            "before_after_diff_workshoplab",
            "BATCH_ASYNC_JOB_AUDITHASHCHAINING",
            "EngineeringGuild_AuditHashChaining",
            180,
            4,
            1.9,
            92.4,
            "AuditHashChaining_WorkshopLab_before_after_diff_Evt078"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_tamper_verify_cli_079",
            "tamper_verify_cli_careerexpo",
            "SANDBOX_WEBHOOK_AUDITHASHCHAINING",
            "CyberDefenseLab_AuditHashChaining",
            244,
            5,
            2.05,
            88.4,
            "AuditHashChaining_CareerExpo_tamper_verify_cli_Evt079"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_retention_7yr_080",
            "retention_7yr_alumnisummit",
            "PDF_RENDER_POOL_AUDITHASHCHAINING",
            "DebateUnion_AuditHashChaining",
            308,
            1,
            1.0,
            83.4,
            "AuditHashChaining_AlumniSummit_retention_7yr_Evt080"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_prev_sha256_link_081",
            "prev_sha256_link_founderpitch",
            "TX_PESSIMISTIC_AUDITHASHCHAINING",
            "DesignCollective_AuditHashChaining",
            97,
            2,
            1.15,
            95.9,
            "AuditHashChaining_FounderPitch_prev_sha256_link_Evt081"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_actor_role_stamp_082",
            "actor_role_stamp_volunteerdrive",
            "INDEX_COVERED_AUDITHASHCHAINING",
            "CloudNativeChapter_AuditHashChaining",
            116,
            3,
            1.3,
            92.4,
            "AuditHashChaining_VolunteerDrive_actor_role_stamp_Evt082"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_before_after_diff_083",
            "before_after_diff_cluborientation",
            "WS_FANOUT_SHARD_AUDITHASHCHAINING",
            "EngineeringGuild_AuditHashChaining",
            145,
            4,
            1.45,
            89.0,
            "AuditHashChaining_ClubOrientation_before_after_diff_Evt083"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_tamper_verify_cli_084",
            "tamper_verify_cli_certificationexam",
            "BATCH_ASYNC_JOB_AUDITHASHCHAINING",
            "CyberDefenseLab_AuditHashChaining",
            120,
            5,
            1.6,
            92.4,
            "AuditHashChaining_CertificationExam_tamper_verify_cli_Evt084"
        ));
        return entries;
    }

    private static List<AuditHashChainingPolicyRule> loadStageEpsilonPolicies() {
        List<AuditHashChainingPolicyRule> entries = new ArrayList<>(22);
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_retention_7yr_085",
            "retention_7yr_volunteerdrive",
            "PDF_RENDER_POOL_AUDITHASHCHAINING",
            "DataScienceClub_AuditHashChaining",
            244,
            1,
            1.75,
            84.6,
            "AuditHashChaining_VolunteerDrive_retention_7yr_Evt085"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_prev_sha256_link_086",
            "prev_sha256_link_cluborientation",
            "TX_PESSIMISTIC_AUDITHASHCHAINING",
            "AthleticsCouncil_AuditHashChaining",
            33,
            2,
            1.9,
            97.0,
            "AuditHashChaining_ClubOrientation_prev_sha256_link_Evt086"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_actor_role_stamp_087",
            "actor_role_stamp_certificationexam",
            "INDEX_COVERED_AUDITHASHCHAINING",
            "FinTechForum_AuditHashChaining",
            52,
            3,
            2.05,
            93.6,
            "AuditHashChaining_CertificationExam_actor_role_stamp_Evt087"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_before_after_diff_088",
            "before_after_diff_techsymposium",
            "WS_FANOUT_SHARD_AUDITHASHCHAINING",
            "EntrepreneurCell_AuditHashChaining",
            81,
            4,
            1.0,
            90.2,
            "AuditHashChaining_TechSymposium_before_after_diff_Evt088"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_tamper_verify_cli_089",
            "tamper_verify_cli_culturalfest",
            "BATCH_ASYNC_JOB_AUDITHASHCHAINING",
            "RoboticsSociety_AuditHashChaining",
            140,
            5,
            1.15,
            86.4,
            "AuditHashChaining_CulturalFest_tamper_verify_cli_Evt089"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_retention_7yr_090",
            "retention_7yr_sportsleague",
            "SANDBOX_WEBHOOK_AUDITHASHCHAINING",
            "DataScienceClub_AuditHashChaining",
            204,
            1,
            1.3,
            89.6,
            "AuditHashChaining_SportsLeague_retention_7yr_Evt090"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_prev_sha256_link_091",
            "prev_sha256_link_researchcolloquium",
            "PDF_RENDER_POOL_AUDITHASHCHAINING",
            "AthleticsCouncil_AuditHashChaining",
            268,
            2,
            1.45,
            84.6,
            "AuditHashChaining_ResearchColloquium_prev_sha256_link_Evt091"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_actor_role_stamp_092",
            "actor_role_stamp_opensourceday",
            "TX_PESSIMISTIC_AUDITHASHCHAINING",
            "FinTechForum_AuditHashChaining",
            57,
            3,
            1.6,
            97.0,
            "AuditHashChaining_OpenSourceDay_actor_role_stamp_Evt092"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_before_after_diff_093",
            "before_after_diff_keynoteplenary",
            "INDEX_COVERED_AUDITHASHCHAINING",
            "EntrepreneurCell_AuditHashChaining",
            76,
            4,
            1.75,
            93.6,
            "AuditHashChaining_KeynotePlenary_before_after_diff_Evt093"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_tamper_verify_cli_094",
            "tamper_verify_cli_paneldebate",
            "WS_FANOUT_SHARD_AUDITHASHCHAINING",
            "RoboticsSociety_AuditHashChaining",
            105,
            5,
            1.9,
            90.2,
            "AuditHashChaining_PanelDebate_tamper_verify_cli_Evt094"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_retention_7yr_095",
            "retention_7yr_campushackathon",
            "BATCH_ASYNC_JOB_AUDITHASHCHAINING",
            "DataScienceClub_AuditHashChaining",
            164,
            1,
            2.05,
            86.4,
            "AuditHashChaining_CampusHackathon_retention_7yr_Evt095"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_prev_sha256_link_096",
            "prev_sha256_link_workshoplab",
            "SANDBOX_WEBHOOK_AUDITHASHCHAINING",
            "AthleticsCouncil_AuditHashChaining",
            228,
            2,
            1.0,
            89.6,
            "AuditHashChaining_WorkshopLab_prev_sha256_link_Evt096"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_actor_role_stamp_097",
            "actor_role_stamp_careerexpo",
            "PDF_RENDER_POOL_AUDITHASHCHAINING",
            "FinTechForum_AuditHashChaining",
            292,
            3,
            1.15,
            84.6,
            "AuditHashChaining_CareerExpo_actor_role_stamp_Evt097"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_before_after_diff_098",
            "before_after_diff_alumnisummit",
            "TX_PESSIMISTIC_AUDITHASHCHAINING",
            "EntrepreneurCell_AuditHashChaining",
            81,
            4,
            1.3,
            97.0,
            "AuditHashChaining_AlumniSummit_before_after_diff_Evt098"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_tamper_verify_cli_099",
            "tamper_verify_cli_founderpitch",
            "INDEX_COVERED_AUDITHASHCHAINING",
            "RoboticsSociety_AuditHashChaining",
            100,
            5,
            1.45,
            93.6,
            "AuditHashChaining_FounderPitch_tamper_verify_cli_Evt099"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_retention_7yr_100",
            "retention_7yr_volunteerdrive",
            "WS_FANOUT_SHARD_AUDITHASHCHAINING",
            "DataScienceClub_AuditHashChaining",
            129,
            1,
            1.6,
            90.2,
            "AuditHashChaining_VolunteerDrive_retention_7yr_Evt100"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_prev_sha256_link_101",
            "prev_sha256_link_cluborientation",
            "BATCH_ASYNC_JOB_AUDITHASHCHAINING",
            "AthleticsCouncil_AuditHashChaining",
            188,
            2,
            1.75,
            86.4,
            "AuditHashChaining_ClubOrientation_prev_sha256_link_Evt101"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_actor_role_stamp_102",
            "actor_role_stamp_certificationexam",
            "SANDBOX_WEBHOOK_AUDITHASHCHAINING",
            "FinTechForum_AuditHashChaining",
            252,
            3,
            1.9,
            89.6,
            "AuditHashChaining_CertificationExam_actor_role_stamp_Evt102"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_before_after_diff_103",
            "before_after_diff_techsymposium",
            "PDF_RENDER_POOL_AUDITHASHCHAINING",
            "EntrepreneurCell_AuditHashChaining",
            316,
            4,
            2.05,
            84.6,
            "AuditHashChaining_TechSymposium_before_after_diff_Evt103"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_tamper_verify_cli_104",
            "tamper_verify_cli_culturalfest",
            "TX_PESSIMISTIC_AUDITHASHCHAINING",
            "RoboticsSociety_AuditHashChaining",
            105,
            5,
            1.0,
            97.0,
            "AuditHashChaining_CulturalFest_tamper_verify_cli_Evt104"
        ));
        entries.add(new AuditHashChainingPolicyRule(
            "es_audit_hash_chaining_retention_7yr_105",
            "retention_7yr_sportsleague",
            "INDEX_COVERED_AUDITHASHCHAINING",
            "DataScienceClub_AuditHashChaining",
            40,
            1,
            1.15,
            93.6,
            "AuditHashChaining_SportsLeague_retention_7yr_Evt105"
        ));
        return entries;
    }

    public double computeAuditHashChainingPrevSha256LinkSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AuditHashChaining.prev_sha256_link");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeAuditHashChainingActorRoleStampSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AuditHashChaining.actor_role_stamp");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeAuditHashChainingBeforeAfterDiffSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AuditHashChaining.before_after_diff");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeAuditHashChainingTamperVerifyCliSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AuditHashChaining.tamper_verify_cli");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeAuditHashChainingRetention7yrSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AuditHashChaining.retention_7yr");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
