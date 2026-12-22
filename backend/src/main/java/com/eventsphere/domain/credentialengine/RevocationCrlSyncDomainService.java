package com.eventsphere.domain.credentialengine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class RevocationCrlSyncDomainService {

    public record RevocationCrlSyncPolicyRule(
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

    public record RevocationCrlSyncAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<RevocationCrlSyncPolicyRule> violations
    ) {}

    private final Map<String, RevocationCrlSyncPolicyRule> policyCatalog = new LinkedHashMap<>();

    public RevocationCrlSyncDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<RevocationCrlSyncPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public RevocationCrlSyncAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<RevocationCrlSyncPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new RevocationCrlSyncAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<RevocationCrlSyncPolicyRule> loadStageAlphaPolicies() {
        List<RevocationCrlSyncPolicyRule> entries = new ArrayList<>(22);
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_misconduct_revoke_001",
            "misconduct_revoke_techsymposium",
            "INDEX_COVERED_REVOCATIONCRLSYNC",
            "RoboticsSociety_RevocationCrlSync",
            44,
            2,
            1.15,
            96.0,
            "RevocationCrlSync_TechSymposium_misconduct_revoke_Evt001"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_reissue_supersede_002",
            "reissue_supersede_culturalfest",
            "WS_FANOUT_SHARD_REVOCATIONCRLSYNC",
            "DataScienceClub_RevocationCrlSync",
            73,
            3,
            1.3,
            92.6,
            "RevocationCrlSync_CulturalFest_reissue_supersede_Evt002"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_public_verify_hit_003",
            "public_verify_hit_sportsleague",
            "BATCH_ASYNC_JOB_REVOCATIONCRLSYNC",
            "AthleticsCouncil_RevocationCrlSync",
            132,
            4,
            1.45,
            88.8,
            "RevocationCrlSync_SportsLeague_public_verify_hit_Evt003"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_tamper_audit_log_004",
            "tamper_audit_log_researchcolloquium",
            "SANDBOX_WEBHOOK_REVOCATIONCRLSYNC",
            "FinTechForum_RevocationCrlSync",
            196,
            5,
            1.6,
            84.8,
            "RevocationCrlSync_ResearchColloquium_tamper_audit_log_Evt004"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_expiry_renewal_005",
            "expiry_renewal_opensourceday",
            "PDF_RENDER_POOL_REVOCATIONCRLSYNC",
            "EntrepreneurCell_RevocationCrlSync",
            260,
            1,
            1.75,
            79.8,
            "RevocationCrlSync_OpenSourceDay_expiry_renewal_Evt005"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_misconduct_revoke_006",
            "misconduct_revoke_keynoteplenary",
            "TX_PESSIMISTIC_REVOCATIONCRLSYNC",
            "RoboticsSociety_RevocationCrlSync",
            49,
            2,
            1.9,
            97.0,
            "RevocationCrlSync_KeynotePlenary_misconduct_revoke_Evt006"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_reissue_supersede_007",
            "reissue_supersede_paneldebate",
            "INDEX_COVERED_REVOCATIONCRLSYNC",
            "DataScienceClub_RevocationCrlSync",
            68,
            3,
            2.05,
            96.0,
            "RevocationCrlSync_PanelDebate_reissue_supersede_Evt007"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_public_verify_hit_008",
            "public_verify_hit_campushackathon",
            "WS_FANOUT_SHARD_REVOCATIONCRLSYNC",
            "AthleticsCouncil_RevocationCrlSync",
            97,
            4,
            1.0,
            92.6,
            "RevocationCrlSync_CampusHackathon_public_verify_hit_Evt008"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_tamper_audit_log_009",
            "tamper_audit_log_workshoplab",
            "BATCH_ASYNC_JOB_REVOCATIONCRLSYNC",
            "FinTechForum_RevocationCrlSync",
            156,
            5,
            1.15,
            88.8,
            "RevocationCrlSync_WorkshopLab_tamper_audit_log_Evt009"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_expiry_renewal_010",
            "expiry_renewal_careerexpo",
            "SANDBOX_WEBHOOK_REVOCATIONCRLSYNC",
            "EntrepreneurCell_RevocationCrlSync",
            220,
            1,
            1.3,
            84.8,
            "RevocationCrlSync_CareerExpo_expiry_renewal_Evt010"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_misconduct_revoke_011",
            "misconduct_revoke_alumnisummit",
            "PDF_RENDER_POOL_REVOCATIONCRLSYNC",
            "RoboticsSociety_RevocationCrlSync",
            284,
            2,
            1.45,
            79.8,
            "RevocationCrlSync_AlumniSummit_misconduct_revoke_Evt011"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_reissue_supersede_012",
            "reissue_supersede_founderpitch",
            "TX_PESSIMISTIC_REVOCATIONCRLSYNC",
            "DataScienceClub_RevocationCrlSync",
            73,
            3,
            1.6,
            97.0,
            "RevocationCrlSync_FounderPitch_reissue_supersede_Evt012"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_public_verify_hit_013",
            "public_verify_hit_volunteerdrive",
            "INDEX_COVERED_REVOCATIONCRLSYNC",
            "AthleticsCouncil_RevocationCrlSync",
            92,
            4,
            1.75,
            96.0,
            "RevocationCrlSync_VolunteerDrive_public_verify_hit_Evt013"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_tamper_audit_log_014",
            "tamper_audit_log_cluborientation",
            "WS_FANOUT_SHARD_REVOCATIONCRLSYNC",
            "FinTechForum_RevocationCrlSync",
            121,
            5,
            1.9,
            92.6,
            "RevocationCrlSync_ClubOrientation_tamper_audit_log_Evt014"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_expiry_renewal_015",
            "expiry_renewal_certificationexam",
            "BATCH_ASYNC_JOB_REVOCATIONCRLSYNC",
            "EntrepreneurCell_RevocationCrlSync",
            180,
            1,
            2.05,
            88.8,
            "RevocationCrlSync_CertificationExam_expiry_renewal_Evt015"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_misconduct_revoke_016",
            "misconduct_revoke_techsymposium",
            "SANDBOX_WEBHOOK_REVOCATIONCRLSYNC",
            "RoboticsSociety_RevocationCrlSync",
            244,
            2,
            1.0,
            84.8,
            "RevocationCrlSync_TechSymposium_misconduct_revoke_Evt016"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_reissue_supersede_017",
            "reissue_supersede_culturalfest",
            "PDF_RENDER_POOL_REVOCATIONCRLSYNC",
            "DataScienceClub_RevocationCrlSync",
            308,
            3,
            1.15,
            79.8,
            "RevocationCrlSync_CulturalFest_reissue_supersede_Evt017"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_public_verify_hit_018",
            "public_verify_hit_sportsleague",
            "TX_PESSIMISTIC_REVOCATIONCRLSYNC",
            "AthleticsCouncil_RevocationCrlSync",
            97,
            4,
            1.3,
            97.0,
            "RevocationCrlSync_SportsLeague_public_verify_hit_Evt018"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_tamper_audit_log_019",
            "tamper_audit_log_researchcolloquium",
            "INDEX_COVERED_REVOCATIONCRLSYNC",
            "FinTechForum_RevocationCrlSync",
            116,
            5,
            1.45,
            96.0,
            "RevocationCrlSync_ResearchColloquium_tamper_audit_log_Evt019"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_expiry_renewal_020",
            "expiry_renewal_opensourceday",
            "WS_FANOUT_SHARD_REVOCATIONCRLSYNC",
            "EntrepreneurCell_RevocationCrlSync",
            145,
            1,
            1.6,
            92.6,
            "RevocationCrlSync_OpenSourceDay_expiry_renewal_Evt020"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_misconduct_revoke_021",
            "misconduct_revoke_keynoteplenary",
            "BATCH_ASYNC_JOB_REVOCATIONCRLSYNC",
            "RoboticsSociety_RevocationCrlSync",
            120,
            2,
            1.75,
            88.8,
            "RevocationCrlSync_KeynotePlenary_misconduct_revoke_Evt021"
        ));
        return entries;
    }

    private static List<RevocationCrlSyncPolicyRule> loadStageBetaPolicies() {
        List<RevocationCrlSyncPolicyRule> entries = new ArrayList<>(22);
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_reissue_supersede_022",
            "reissue_supersede_researchcolloquium",
            "PDF_RENDER_POOL_REVOCATIONCRLSYNC",
            "DesignCollective_RevocationCrlSync",
            244,
            3,
            1.9,
            81.0,
            "RevocationCrlSync_ResearchColloquium_reissue_supersede_Evt022"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_public_verify_hit_023",
            "public_verify_hit_opensourceday",
            "TX_PESSIMISTIC_REVOCATIONCRLSYNC",
            "CloudNativeChapter_RevocationCrlSync",
            33,
            4,
            2.05,
            93.5,
            "RevocationCrlSync_OpenSourceDay_public_verify_hit_Evt023"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_tamper_audit_log_024",
            "tamper_audit_log_keynoteplenary",
            "INDEX_COVERED_REVOCATIONCRLSYNC",
            "EngineeringGuild_RevocationCrlSync",
            52,
            5,
            1.0,
            97.0,
            "RevocationCrlSync_KeynotePlenary_tamper_audit_log_Evt024"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_expiry_renewal_025",
            "expiry_renewal_paneldebate",
            "WS_FANOUT_SHARD_REVOCATIONCRLSYNC",
            "CyberDefenseLab_RevocationCrlSync",
            81,
            1,
            1.15,
            93.8,
            "RevocationCrlSync_PanelDebate_expiry_renewal_Evt025"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_misconduct_revoke_026",
            "misconduct_revoke_campushackathon",
            "BATCH_ASYNC_JOB_REVOCATIONCRLSYNC",
            "DebateUnion_RevocationCrlSync",
            140,
            2,
            1.3,
            90.0,
            "RevocationCrlSync_CampusHackathon_misconduct_revoke_Evt026"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_reissue_supersede_027",
            "reissue_supersede_workshoplab",
            "SANDBOX_WEBHOOK_REVOCATIONCRLSYNC",
            "DesignCollective_RevocationCrlSync",
            204,
            3,
            1.45,
            86.0,
            "RevocationCrlSync_WorkshopLab_reissue_supersede_Evt027"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_public_verify_hit_028",
            "public_verify_hit_careerexpo",
            "PDF_RENDER_POOL_REVOCATIONCRLSYNC",
            "CloudNativeChapter_RevocationCrlSync",
            268,
            4,
            1.6,
            81.0,
            "RevocationCrlSync_CareerExpo_public_verify_hit_Evt028"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_tamper_audit_log_029",
            "tamper_audit_log_alumnisummit",
            "TX_PESSIMISTIC_REVOCATIONCRLSYNC",
            "EngineeringGuild_RevocationCrlSync",
            57,
            5,
            1.75,
            93.5,
            "RevocationCrlSync_AlumniSummit_tamper_audit_log_Evt029"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_expiry_renewal_030",
            "expiry_renewal_founderpitch",
            "INDEX_COVERED_REVOCATIONCRLSYNC",
            "CyberDefenseLab_RevocationCrlSync",
            76,
            1,
            1.9,
            97.0,
            "RevocationCrlSync_FounderPitch_expiry_renewal_Evt030"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_misconduct_revoke_031",
            "misconduct_revoke_volunteerdrive",
            "WS_FANOUT_SHARD_REVOCATIONCRLSYNC",
            "DebateUnion_RevocationCrlSync",
            105,
            2,
            2.05,
            93.8,
            "RevocationCrlSync_VolunteerDrive_misconduct_revoke_Evt031"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_reissue_supersede_032",
            "reissue_supersede_cluborientation",
            "BATCH_ASYNC_JOB_REVOCATIONCRLSYNC",
            "DesignCollective_RevocationCrlSync",
            164,
            3,
            1.0,
            90.0,
            "RevocationCrlSync_ClubOrientation_reissue_supersede_Evt032"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_public_verify_hit_033",
            "public_verify_hit_certificationexam",
            "SANDBOX_WEBHOOK_REVOCATIONCRLSYNC",
            "CloudNativeChapter_RevocationCrlSync",
            228,
            4,
            1.15,
            86.0,
            "RevocationCrlSync_CertificationExam_public_verify_hit_Evt033"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_tamper_audit_log_034",
            "tamper_audit_log_techsymposium",
            "PDF_RENDER_POOL_REVOCATIONCRLSYNC",
            "EngineeringGuild_RevocationCrlSync",
            292,
            5,
            1.3,
            81.0,
            "RevocationCrlSync_TechSymposium_tamper_audit_log_Evt034"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_expiry_renewal_035",
            "expiry_renewal_culturalfest",
            "TX_PESSIMISTIC_REVOCATIONCRLSYNC",
            "CyberDefenseLab_RevocationCrlSync",
            81,
            1,
            1.45,
            93.5,
            "RevocationCrlSync_CulturalFest_expiry_renewal_Evt035"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_misconduct_revoke_036",
            "misconduct_revoke_sportsleague",
            "INDEX_COVERED_REVOCATIONCRLSYNC",
            "DebateUnion_RevocationCrlSync",
            100,
            2,
            1.6,
            97.0,
            "RevocationCrlSync_SportsLeague_misconduct_revoke_Evt036"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_reissue_supersede_037",
            "reissue_supersede_researchcolloquium",
            "WS_FANOUT_SHARD_REVOCATIONCRLSYNC",
            "DesignCollective_RevocationCrlSync",
            129,
            3,
            1.75,
            93.8,
            "RevocationCrlSync_ResearchColloquium_reissue_supersede_Evt037"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_public_verify_hit_038",
            "public_verify_hit_opensourceday",
            "BATCH_ASYNC_JOB_REVOCATIONCRLSYNC",
            "CloudNativeChapter_RevocationCrlSync",
            188,
            4,
            1.9,
            90.0,
            "RevocationCrlSync_OpenSourceDay_public_verify_hit_Evt038"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_tamper_audit_log_039",
            "tamper_audit_log_keynoteplenary",
            "SANDBOX_WEBHOOK_REVOCATIONCRLSYNC",
            "EngineeringGuild_RevocationCrlSync",
            252,
            5,
            2.05,
            86.0,
            "RevocationCrlSync_KeynotePlenary_tamper_audit_log_Evt039"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_expiry_renewal_040",
            "expiry_renewal_paneldebate",
            "PDF_RENDER_POOL_REVOCATIONCRLSYNC",
            "CyberDefenseLab_RevocationCrlSync",
            316,
            1,
            1.0,
            81.0,
            "RevocationCrlSync_PanelDebate_expiry_renewal_Evt040"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_misconduct_revoke_041",
            "misconduct_revoke_campushackathon",
            "TX_PESSIMISTIC_REVOCATIONCRLSYNC",
            "DebateUnion_RevocationCrlSync",
            105,
            2,
            1.15,
            93.5,
            "RevocationCrlSync_CampusHackathon_misconduct_revoke_Evt041"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_reissue_supersede_042",
            "reissue_supersede_workshoplab",
            "INDEX_COVERED_REVOCATIONCRLSYNC",
            "DesignCollective_RevocationCrlSync",
            40,
            3,
            1.3,
            97.0,
            "RevocationCrlSync_WorkshopLab_reissue_supersede_Evt042"
        ));
        return entries;
    }

    private static List<RevocationCrlSyncPolicyRule> loadStageGammaPolicies() {
        List<RevocationCrlSyncPolicyRule> entries = new ArrayList<>(22);
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_public_verify_hit_043",
            "public_verify_hit_paneldebate",
            "BATCH_ASYNC_JOB_REVOCATIONCRLSYNC",
            "FinTechForum_RevocationCrlSync",
            124,
            4,
            1.45,
            91.2,
            "RevocationCrlSync_PanelDebate_public_verify_hit_Evt043"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_tamper_audit_log_044",
            "tamper_audit_log_campushackathon",
            "SANDBOX_WEBHOOK_REVOCATIONCRLSYNC",
            "EntrepreneurCell_RevocationCrlSync",
            188,
            5,
            1.6,
            87.2,
            "RevocationCrlSync_CampusHackathon_tamper_audit_log_Evt044"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_expiry_renewal_045",
            "expiry_renewal_workshoplab",
            "PDF_RENDER_POOL_REVOCATIONCRLSYNC",
            "RoboticsSociety_RevocationCrlSync",
            252,
            1,
            1.75,
            82.2,
            "RevocationCrlSync_WorkshopLab_expiry_renewal_Evt045"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_misconduct_revoke_046",
            "misconduct_revoke_careerexpo",
            "TX_PESSIMISTIC_REVOCATIONCRLSYNC",
            "DataScienceClub_RevocationCrlSync",
            41,
            2,
            1.9,
            94.7,
            "RevocationCrlSync_CareerExpo_misconduct_revoke_Evt046"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_reissue_supersede_047",
            "reissue_supersede_alumnisummit",
            "INDEX_COVERED_REVOCATIONCRLSYNC",
            "AthleticsCouncil_RevocationCrlSync",
            60,
            3,
            2.05,
            91.2,
            "RevocationCrlSync_AlumniSummit_reissue_supersede_Evt047"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_public_verify_hit_048",
            "public_verify_hit_founderpitch",
            "WS_FANOUT_SHARD_REVOCATIONCRLSYNC",
            "FinTechForum_RevocationCrlSync",
            89,
            4,
            1.0,
            95.0,
            "RevocationCrlSync_FounderPitch_public_verify_hit_Evt048"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_tamper_audit_log_049",
            "tamper_audit_log_volunteerdrive",
            "BATCH_ASYNC_JOB_REVOCATIONCRLSYNC",
            "EntrepreneurCell_RevocationCrlSync",
            148,
            5,
            1.15,
            91.2,
            "RevocationCrlSync_VolunteerDrive_tamper_audit_log_Evt049"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_expiry_renewal_050",
            "expiry_renewal_cluborientation",
            "SANDBOX_WEBHOOK_REVOCATIONCRLSYNC",
            "RoboticsSociety_RevocationCrlSync",
            212,
            1,
            1.3,
            87.2,
            "RevocationCrlSync_ClubOrientation_expiry_renewal_Evt050"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_misconduct_revoke_051",
            "misconduct_revoke_certificationexam",
            "PDF_RENDER_POOL_REVOCATIONCRLSYNC",
            "DataScienceClub_RevocationCrlSync",
            276,
            2,
            1.45,
            82.2,
            "RevocationCrlSync_CertificationExam_misconduct_revoke_Evt051"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_reissue_supersede_052",
            "reissue_supersede_techsymposium",
            "TX_PESSIMISTIC_REVOCATIONCRLSYNC",
            "AthleticsCouncil_RevocationCrlSync",
            65,
            3,
            1.6,
            94.7,
            "RevocationCrlSync_TechSymposium_reissue_supersede_Evt052"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_public_verify_hit_053",
            "public_verify_hit_culturalfest",
            "INDEX_COVERED_REVOCATIONCRLSYNC",
            "FinTechForum_RevocationCrlSync",
            84,
            4,
            1.75,
            91.2,
            "RevocationCrlSync_CulturalFest_public_verify_hit_Evt053"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_tamper_audit_log_054",
            "tamper_audit_log_sportsleague",
            "WS_FANOUT_SHARD_REVOCATIONCRLSYNC",
            "EntrepreneurCell_RevocationCrlSync",
            113,
            5,
            1.9,
            95.0,
            "RevocationCrlSync_SportsLeague_tamper_audit_log_Evt054"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_expiry_renewal_055",
            "expiry_renewal_researchcolloquium",
            "BATCH_ASYNC_JOB_REVOCATIONCRLSYNC",
            "RoboticsSociety_RevocationCrlSync",
            172,
            1,
            2.05,
            91.2,
            "RevocationCrlSync_ResearchColloquium_expiry_renewal_Evt055"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_misconduct_revoke_056",
            "misconduct_revoke_opensourceday",
            "SANDBOX_WEBHOOK_REVOCATIONCRLSYNC",
            "DataScienceClub_RevocationCrlSync",
            236,
            2,
            1.0,
            87.2,
            "RevocationCrlSync_OpenSourceDay_misconduct_revoke_Evt056"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_reissue_supersede_057",
            "reissue_supersede_keynoteplenary",
            "PDF_RENDER_POOL_REVOCATIONCRLSYNC",
            "AthleticsCouncil_RevocationCrlSync",
            300,
            3,
            1.15,
            82.2,
            "RevocationCrlSync_KeynotePlenary_reissue_supersede_Evt057"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_public_verify_hit_058",
            "public_verify_hit_paneldebate",
            "TX_PESSIMISTIC_REVOCATIONCRLSYNC",
            "FinTechForum_RevocationCrlSync",
            89,
            4,
            1.3,
            94.7,
            "RevocationCrlSync_PanelDebate_public_verify_hit_Evt058"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_tamper_audit_log_059",
            "tamper_audit_log_campushackathon",
            "INDEX_COVERED_REVOCATIONCRLSYNC",
            "EntrepreneurCell_RevocationCrlSync",
            108,
            5,
            1.45,
            91.2,
            "RevocationCrlSync_CampusHackathon_tamper_audit_log_Evt059"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_expiry_renewal_060",
            "expiry_renewal_workshoplab",
            "WS_FANOUT_SHARD_REVOCATIONCRLSYNC",
            "RoboticsSociety_RevocationCrlSync",
            137,
            1,
            1.6,
            95.0,
            "RevocationCrlSync_WorkshopLab_expiry_renewal_Evt060"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_misconduct_revoke_061",
            "misconduct_revoke_careerexpo",
            "BATCH_ASYNC_JOB_REVOCATIONCRLSYNC",
            "DataScienceClub_RevocationCrlSync",
            196,
            2,
            1.75,
            91.2,
            "RevocationCrlSync_CareerExpo_misconduct_revoke_Evt061"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_reissue_supersede_062",
            "reissue_supersede_alumnisummit",
            "SANDBOX_WEBHOOK_REVOCATIONCRLSYNC",
            "AthleticsCouncil_RevocationCrlSync",
            260,
            3,
            1.9,
            87.2,
            "RevocationCrlSync_AlumniSummit_reissue_supersede_Evt062"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_public_verify_hit_063",
            "public_verify_hit_founderpitch",
            "PDF_RENDER_POOL_REVOCATIONCRLSYNC",
            "FinTechForum_RevocationCrlSync",
            240,
            4,
            2.05,
            82.2,
            "RevocationCrlSync_FounderPitch_public_verify_hit_Evt063"
        ));
        return entries;
    }

    private static List<RevocationCrlSyncPolicyRule> loadStageDeltaPolicies() {
        List<RevocationCrlSyncPolicyRule> entries = new ArrayList<>(22);
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_tamper_audit_log_064",
            "tamper_audit_log_careerexpo",
            "INDEX_COVERED_REVOCATIONCRLSYNC",
            "CyberDefenseLab_RevocationCrlSync",
            44,
            5,
            1.0,
            92.4,
            "RevocationCrlSync_CareerExpo_tamper_audit_log_Evt064"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_expiry_renewal_065",
            "expiry_renewal_alumnisummit",
            "WS_FANOUT_SHARD_REVOCATIONCRLSYNC",
            "DebateUnion_RevocationCrlSync",
            73,
            1,
            1.15,
            89.0,
            "RevocationCrlSync_AlumniSummit_expiry_renewal_Evt065"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_misconduct_revoke_066",
            "misconduct_revoke_founderpitch",
            "BATCH_ASYNC_JOB_REVOCATIONCRLSYNC",
            "DesignCollective_RevocationCrlSync",
            132,
            2,
            1.3,
            92.4,
            "RevocationCrlSync_FounderPitch_misconduct_revoke_Evt066"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_reissue_supersede_067",
            "reissue_supersede_volunteerdrive",
            "SANDBOX_WEBHOOK_REVOCATIONCRLSYNC",
            "CloudNativeChapter_RevocationCrlSync",
            196,
            3,
            1.45,
            88.4,
            "RevocationCrlSync_VolunteerDrive_reissue_supersede_Evt067"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_public_verify_hit_068",
            "public_verify_hit_cluborientation",
            "PDF_RENDER_POOL_REVOCATIONCRLSYNC",
            "EngineeringGuild_RevocationCrlSync",
            260,
            4,
            1.6,
            83.4,
            "RevocationCrlSync_ClubOrientation_public_verify_hit_Evt068"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_tamper_audit_log_069",
            "tamper_audit_log_certificationexam",
            "TX_PESSIMISTIC_REVOCATIONCRLSYNC",
            "CyberDefenseLab_RevocationCrlSync",
            49,
            5,
            1.75,
            95.9,
            "RevocationCrlSync_CertificationExam_tamper_audit_log_Evt069"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_expiry_renewal_070",
            "expiry_renewal_techsymposium",
            "INDEX_COVERED_REVOCATIONCRLSYNC",
            "DebateUnion_RevocationCrlSync",
            68,
            1,
            1.9,
            92.4,
            "RevocationCrlSync_TechSymposium_expiry_renewal_Evt070"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_misconduct_revoke_071",
            "misconduct_revoke_culturalfest",
            "WS_FANOUT_SHARD_REVOCATIONCRLSYNC",
            "DesignCollective_RevocationCrlSync",
            97,
            2,
            2.05,
            89.0,
            "RevocationCrlSync_CulturalFest_misconduct_revoke_Evt071"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_reissue_supersede_072",
            "reissue_supersede_sportsleague",
            "BATCH_ASYNC_JOB_REVOCATIONCRLSYNC",
            "CloudNativeChapter_RevocationCrlSync",
            156,
            3,
            1.0,
            92.4,
            "RevocationCrlSync_SportsLeague_reissue_supersede_Evt072"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_public_verify_hit_073",
            "public_verify_hit_researchcolloquium",
            "SANDBOX_WEBHOOK_REVOCATIONCRLSYNC",
            "EngineeringGuild_RevocationCrlSync",
            220,
            4,
            1.15,
            88.4,
            "RevocationCrlSync_ResearchColloquium_public_verify_hit_Evt073"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_tamper_audit_log_074",
            "tamper_audit_log_opensourceday",
            "PDF_RENDER_POOL_REVOCATIONCRLSYNC",
            "CyberDefenseLab_RevocationCrlSync",
            284,
            5,
            1.3,
            83.4,
            "RevocationCrlSync_OpenSourceDay_tamper_audit_log_Evt074"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_expiry_renewal_075",
            "expiry_renewal_keynoteplenary",
            "TX_PESSIMISTIC_REVOCATIONCRLSYNC",
            "DebateUnion_RevocationCrlSync",
            73,
            1,
            1.45,
            95.9,
            "RevocationCrlSync_KeynotePlenary_expiry_renewal_Evt075"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_misconduct_revoke_076",
            "misconduct_revoke_paneldebate",
            "INDEX_COVERED_REVOCATIONCRLSYNC",
            "DesignCollective_RevocationCrlSync",
            92,
            2,
            1.6,
            92.4,
            "RevocationCrlSync_PanelDebate_misconduct_revoke_Evt076"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_reissue_supersede_077",
            "reissue_supersede_campushackathon",
            "WS_FANOUT_SHARD_REVOCATIONCRLSYNC",
            "CloudNativeChapter_RevocationCrlSync",
            121,
            3,
            1.75,
            89.0,
            "RevocationCrlSync_CampusHackathon_reissue_supersede_Evt077"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_public_verify_hit_078",
            "public_verify_hit_workshoplab",
            "BATCH_ASYNC_JOB_REVOCATIONCRLSYNC",
            "EngineeringGuild_RevocationCrlSync",
            180,
            4,
            1.9,
            92.4,
            "RevocationCrlSync_WorkshopLab_public_verify_hit_Evt078"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_tamper_audit_log_079",
            "tamper_audit_log_careerexpo",
            "SANDBOX_WEBHOOK_REVOCATIONCRLSYNC",
            "CyberDefenseLab_RevocationCrlSync",
            244,
            5,
            2.05,
            88.4,
            "RevocationCrlSync_CareerExpo_tamper_audit_log_Evt079"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_expiry_renewal_080",
            "expiry_renewal_alumnisummit",
            "PDF_RENDER_POOL_REVOCATIONCRLSYNC",
            "DebateUnion_RevocationCrlSync",
            308,
            1,
            1.0,
            83.4,
            "RevocationCrlSync_AlumniSummit_expiry_renewal_Evt080"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_misconduct_revoke_081",
            "misconduct_revoke_founderpitch",
            "TX_PESSIMISTIC_REVOCATIONCRLSYNC",
            "DesignCollective_RevocationCrlSync",
            97,
            2,
            1.15,
            95.9,
            "RevocationCrlSync_FounderPitch_misconduct_revoke_Evt081"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_reissue_supersede_082",
            "reissue_supersede_volunteerdrive",
            "INDEX_COVERED_REVOCATIONCRLSYNC",
            "CloudNativeChapter_RevocationCrlSync",
            116,
            3,
            1.3,
            92.4,
            "RevocationCrlSync_VolunteerDrive_reissue_supersede_Evt082"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_public_verify_hit_083",
            "public_verify_hit_cluborientation",
            "WS_FANOUT_SHARD_REVOCATIONCRLSYNC",
            "EngineeringGuild_RevocationCrlSync",
            145,
            4,
            1.45,
            89.0,
            "RevocationCrlSync_ClubOrientation_public_verify_hit_Evt083"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_tamper_audit_log_084",
            "tamper_audit_log_certificationexam",
            "BATCH_ASYNC_JOB_REVOCATIONCRLSYNC",
            "CyberDefenseLab_RevocationCrlSync",
            120,
            5,
            1.6,
            92.4,
            "RevocationCrlSync_CertificationExam_tamper_audit_log_Evt084"
        ));
        return entries;
    }

    private static List<RevocationCrlSyncPolicyRule> loadStageEpsilonPolicies() {
        List<RevocationCrlSyncPolicyRule> entries = new ArrayList<>(22);
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_expiry_renewal_085",
            "expiry_renewal_volunteerdrive",
            "PDF_RENDER_POOL_REVOCATIONCRLSYNC",
            "DataScienceClub_RevocationCrlSync",
            244,
            1,
            1.75,
            84.6,
            "RevocationCrlSync_VolunteerDrive_expiry_renewal_Evt085"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_misconduct_revoke_086",
            "misconduct_revoke_cluborientation",
            "TX_PESSIMISTIC_REVOCATIONCRLSYNC",
            "AthleticsCouncil_RevocationCrlSync",
            33,
            2,
            1.9,
            97.0,
            "RevocationCrlSync_ClubOrientation_misconduct_revoke_Evt086"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_reissue_supersede_087",
            "reissue_supersede_certificationexam",
            "INDEX_COVERED_REVOCATIONCRLSYNC",
            "FinTechForum_RevocationCrlSync",
            52,
            3,
            2.05,
            93.6,
            "RevocationCrlSync_CertificationExam_reissue_supersede_Evt087"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_public_verify_hit_088",
            "public_verify_hit_techsymposium",
            "WS_FANOUT_SHARD_REVOCATIONCRLSYNC",
            "EntrepreneurCell_RevocationCrlSync",
            81,
            4,
            1.0,
            90.2,
            "RevocationCrlSync_TechSymposium_public_verify_hit_Evt088"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_tamper_audit_log_089",
            "tamper_audit_log_culturalfest",
            "BATCH_ASYNC_JOB_REVOCATIONCRLSYNC",
            "RoboticsSociety_RevocationCrlSync",
            140,
            5,
            1.15,
            86.4,
            "RevocationCrlSync_CulturalFest_tamper_audit_log_Evt089"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_expiry_renewal_090",
            "expiry_renewal_sportsleague",
            "SANDBOX_WEBHOOK_REVOCATIONCRLSYNC",
            "DataScienceClub_RevocationCrlSync",
            204,
            1,
            1.3,
            89.6,
            "RevocationCrlSync_SportsLeague_expiry_renewal_Evt090"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_misconduct_revoke_091",
            "misconduct_revoke_researchcolloquium",
            "PDF_RENDER_POOL_REVOCATIONCRLSYNC",
            "AthleticsCouncil_RevocationCrlSync",
            268,
            2,
            1.45,
            84.6,
            "RevocationCrlSync_ResearchColloquium_misconduct_revoke_Evt091"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_reissue_supersede_092",
            "reissue_supersede_opensourceday",
            "TX_PESSIMISTIC_REVOCATIONCRLSYNC",
            "FinTechForum_RevocationCrlSync",
            57,
            3,
            1.6,
            97.0,
            "RevocationCrlSync_OpenSourceDay_reissue_supersede_Evt092"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_public_verify_hit_093",
            "public_verify_hit_keynoteplenary",
            "INDEX_COVERED_REVOCATIONCRLSYNC",
            "EntrepreneurCell_RevocationCrlSync",
            76,
            4,
            1.75,
            93.6,
            "RevocationCrlSync_KeynotePlenary_public_verify_hit_Evt093"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_tamper_audit_log_094",
            "tamper_audit_log_paneldebate",
            "WS_FANOUT_SHARD_REVOCATIONCRLSYNC",
            "RoboticsSociety_RevocationCrlSync",
            105,
            5,
            1.9,
            90.2,
            "RevocationCrlSync_PanelDebate_tamper_audit_log_Evt094"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_expiry_renewal_095",
            "expiry_renewal_campushackathon",
            "BATCH_ASYNC_JOB_REVOCATIONCRLSYNC",
            "DataScienceClub_RevocationCrlSync",
            164,
            1,
            2.05,
            86.4,
            "RevocationCrlSync_CampusHackathon_expiry_renewal_Evt095"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_misconduct_revoke_096",
            "misconduct_revoke_workshoplab",
            "SANDBOX_WEBHOOK_REVOCATIONCRLSYNC",
            "AthleticsCouncil_RevocationCrlSync",
            228,
            2,
            1.0,
            89.6,
            "RevocationCrlSync_WorkshopLab_misconduct_revoke_Evt096"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_reissue_supersede_097",
            "reissue_supersede_careerexpo",
            "PDF_RENDER_POOL_REVOCATIONCRLSYNC",
            "FinTechForum_RevocationCrlSync",
            292,
            3,
            1.15,
            84.6,
            "RevocationCrlSync_CareerExpo_reissue_supersede_Evt097"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_public_verify_hit_098",
            "public_verify_hit_alumnisummit",
            "TX_PESSIMISTIC_REVOCATIONCRLSYNC",
            "EntrepreneurCell_RevocationCrlSync",
            81,
            4,
            1.3,
            97.0,
            "RevocationCrlSync_AlumniSummit_public_verify_hit_Evt098"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_tamper_audit_log_099",
            "tamper_audit_log_founderpitch",
            "INDEX_COVERED_REVOCATIONCRLSYNC",
            "RoboticsSociety_RevocationCrlSync",
            100,
            5,
            1.45,
            93.6,
            "RevocationCrlSync_FounderPitch_tamper_audit_log_Evt099"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_expiry_renewal_100",
            "expiry_renewal_volunteerdrive",
            "WS_FANOUT_SHARD_REVOCATIONCRLSYNC",
            "DataScienceClub_RevocationCrlSync",
            129,
            1,
            1.6,
            90.2,
            "RevocationCrlSync_VolunteerDrive_expiry_renewal_Evt100"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_misconduct_revoke_101",
            "misconduct_revoke_cluborientation",
            "BATCH_ASYNC_JOB_REVOCATIONCRLSYNC",
            "AthleticsCouncil_RevocationCrlSync",
            188,
            2,
            1.75,
            86.4,
            "RevocationCrlSync_ClubOrientation_misconduct_revoke_Evt101"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_reissue_supersede_102",
            "reissue_supersede_certificationexam",
            "SANDBOX_WEBHOOK_REVOCATIONCRLSYNC",
            "FinTechForum_RevocationCrlSync",
            252,
            3,
            1.9,
            89.6,
            "RevocationCrlSync_CertificationExam_reissue_supersede_Evt102"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_public_verify_hit_103",
            "public_verify_hit_techsymposium",
            "PDF_RENDER_POOL_REVOCATIONCRLSYNC",
            "EntrepreneurCell_RevocationCrlSync",
            316,
            4,
            2.05,
            84.6,
            "RevocationCrlSync_TechSymposium_public_verify_hit_Evt103"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_tamper_audit_log_104",
            "tamper_audit_log_culturalfest",
            "TX_PESSIMISTIC_REVOCATIONCRLSYNC",
            "RoboticsSociety_RevocationCrlSync",
            105,
            5,
            1.0,
            97.0,
            "RevocationCrlSync_CulturalFest_tamper_audit_log_Evt104"
        ));
        entries.add(new RevocationCrlSyncPolicyRule(
            "es_revocation_crl_sync_expiry_renewal_105",
            "expiry_renewal_sportsleague",
            "INDEX_COVERED_REVOCATIONCRLSYNC",
            "DataScienceClub_RevocationCrlSync",
            40,
            1,
            1.15,
            93.6,
            "RevocationCrlSync_SportsLeague_expiry_renewal_Evt105"
        ));
        return entries;
    }

    public double computeRevocationCrlSyncMisconductRevokeSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for RevocationCrlSync.misconduct_revoke");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeRevocationCrlSyncReissueSupersedeSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for RevocationCrlSync.reissue_supersede");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeRevocationCrlSyncPublicVerifyHitSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for RevocationCrlSync.public_verify_hit");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeRevocationCrlSyncTamperAuditLogSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for RevocationCrlSync.tamper_audit_log");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeRevocationCrlSyncExpiryRenewalSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for RevocationCrlSync.expiry_renewal");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
