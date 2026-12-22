package com.eventsphere.domain.qrcheckin;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class HmacTokenSignerDomainService {

    public record HmacTokenSignerPolicyRule(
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

    public record HmacTokenSignerAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<HmacTokenSignerPolicyRule> violations
    ) {}

    private final Map<String, HmacTokenSignerPolicyRule> policyCatalog = new LinkedHashMap<>();

    public HmacTokenSignerDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<HmacTokenSignerPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public HmacTokenSignerAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<HmacTokenSignerPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new HmacTokenSignerAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<HmacTokenSignerPolicyRule> loadStageAlphaPolicies() {
        List<HmacTokenSignerPolicyRule> entries = new ArrayList<>(22);
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_nonce_entropy_256_001",
            "nonce_entropy_256_techsymposium",
            "INDEX_COVERED_HMACTOKENSIGNER",
            "RoboticsSociety_HmacTokenSigner",
            44,
            2,
            1.15,
            96.0,
            "HmacTokenSigner_TechSymposium_nonce_entropy_256_Evt001"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_zero_pii_payload_002",
            "zero_pii_payload_culturalfest",
            "WS_FANOUT_SHARD_HMACTOKENSIGNER",
            "DataScienceClub_HmacTokenSigner",
            73,
            3,
            1.3,
            92.6,
            "HmacTokenSigner_CulturalFest_zero_pii_payload_Evt002"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_rotating_epoch_key_003",
            "rotating_epoch_key_sportsleague",
            "BATCH_ASYNC_JOB_HMACTOKENSIGNER",
            "AthleticsCouncil_HmacTokenSigner",
            132,
            4,
            1.45,
            88.8,
            "HmacTokenSigner_SportsLeague_rotating_epoch_key_Evt003"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_constant_time_cmp_004",
            "constant_time_cmp_researchcolloquium",
            "SANDBOX_WEBHOOK_HMACTOKENSIGNER",
            "FinTechForum_HmacTokenSigner",
            196,
            5,
            1.6,
            84.8,
            "HmacTokenSigner_ResearchColloquium_constant_time_cmp_Evt004"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_revocation_bloom_005",
            "revocation_bloom_opensourceday",
            "PDF_RENDER_POOL_HMACTOKENSIGNER",
            "EntrepreneurCell_HmacTokenSigner",
            260,
            1,
            1.75,
            79.8,
            "HmacTokenSigner_OpenSourceDay_revocation_bloom_Evt005"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_nonce_entropy_256_006",
            "nonce_entropy_256_keynoteplenary",
            "TX_PESSIMISTIC_HMACTOKENSIGNER",
            "RoboticsSociety_HmacTokenSigner",
            49,
            2,
            1.9,
            97.0,
            "HmacTokenSigner_KeynotePlenary_nonce_entropy_256_Evt006"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_zero_pii_payload_007",
            "zero_pii_payload_paneldebate",
            "INDEX_COVERED_HMACTOKENSIGNER",
            "DataScienceClub_HmacTokenSigner",
            68,
            3,
            2.05,
            96.0,
            "HmacTokenSigner_PanelDebate_zero_pii_payload_Evt007"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_rotating_epoch_key_008",
            "rotating_epoch_key_campushackathon",
            "WS_FANOUT_SHARD_HMACTOKENSIGNER",
            "AthleticsCouncil_HmacTokenSigner",
            97,
            4,
            1.0,
            92.6,
            "HmacTokenSigner_CampusHackathon_rotating_epoch_key_Evt008"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_constant_time_cmp_009",
            "constant_time_cmp_workshoplab",
            "BATCH_ASYNC_JOB_HMACTOKENSIGNER",
            "FinTechForum_HmacTokenSigner",
            156,
            5,
            1.15,
            88.8,
            "HmacTokenSigner_WorkshopLab_constant_time_cmp_Evt009"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_revocation_bloom_010",
            "revocation_bloom_careerexpo",
            "SANDBOX_WEBHOOK_HMACTOKENSIGNER",
            "EntrepreneurCell_HmacTokenSigner",
            220,
            1,
            1.3,
            84.8,
            "HmacTokenSigner_CareerExpo_revocation_bloom_Evt010"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_nonce_entropy_256_011",
            "nonce_entropy_256_alumnisummit",
            "PDF_RENDER_POOL_HMACTOKENSIGNER",
            "RoboticsSociety_HmacTokenSigner",
            284,
            2,
            1.45,
            79.8,
            "HmacTokenSigner_AlumniSummit_nonce_entropy_256_Evt011"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_zero_pii_payload_012",
            "zero_pii_payload_founderpitch",
            "TX_PESSIMISTIC_HMACTOKENSIGNER",
            "DataScienceClub_HmacTokenSigner",
            73,
            3,
            1.6,
            97.0,
            "HmacTokenSigner_FounderPitch_zero_pii_payload_Evt012"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_rotating_epoch_key_013",
            "rotating_epoch_key_volunteerdrive",
            "INDEX_COVERED_HMACTOKENSIGNER",
            "AthleticsCouncil_HmacTokenSigner",
            92,
            4,
            1.75,
            96.0,
            "HmacTokenSigner_VolunteerDrive_rotating_epoch_key_Evt013"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_constant_time_cmp_014",
            "constant_time_cmp_cluborientation",
            "WS_FANOUT_SHARD_HMACTOKENSIGNER",
            "FinTechForum_HmacTokenSigner",
            121,
            5,
            1.9,
            92.6,
            "HmacTokenSigner_ClubOrientation_constant_time_cmp_Evt014"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_revocation_bloom_015",
            "revocation_bloom_certificationexam",
            "BATCH_ASYNC_JOB_HMACTOKENSIGNER",
            "EntrepreneurCell_HmacTokenSigner",
            180,
            1,
            2.05,
            88.8,
            "HmacTokenSigner_CertificationExam_revocation_bloom_Evt015"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_nonce_entropy_256_016",
            "nonce_entropy_256_techsymposium",
            "SANDBOX_WEBHOOK_HMACTOKENSIGNER",
            "RoboticsSociety_HmacTokenSigner",
            244,
            2,
            1.0,
            84.8,
            "HmacTokenSigner_TechSymposium_nonce_entropy_256_Evt016"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_zero_pii_payload_017",
            "zero_pii_payload_culturalfest",
            "PDF_RENDER_POOL_HMACTOKENSIGNER",
            "DataScienceClub_HmacTokenSigner",
            308,
            3,
            1.15,
            79.8,
            "HmacTokenSigner_CulturalFest_zero_pii_payload_Evt017"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_rotating_epoch_key_018",
            "rotating_epoch_key_sportsleague",
            "TX_PESSIMISTIC_HMACTOKENSIGNER",
            "AthleticsCouncil_HmacTokenSigner",
            97,
            4,
            1.3,
            97.0,
            "HmacTokenSigner_SportsLeague_rotating_epoch_key_Evt018"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_constant_time_cmp_019",
            "constant_time_cmp_researchcolloquium",
            "INDEX_COVERED_HMACTOKENSIGNER",
            "FinTechForum_HmacTokenSigner",
            116,
            5,
            1.45,
            96.0,
            "HmacTokenSigner_ResearchColloquium_constant_time_cmp_Evt019"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_revocation_bloom_020",
            "revocation_bloom_opensourceday",
            "WS_FANOUT_SHARD_HMACTOKENSIGNER",
            "EntrepreneurCell_HmacTokenSigner",
            145,
            1,
            1.6,
            92.6,
            "HmacTokenSigner_OpenSourceDay_revocation_bloom_Evt020"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_nonce_entropy_256_021",
            "nonce_entropy_256_keynoteplenary",
            "BATCH_ASYNC_JOB_HMACTOKENSIGNER",
            "RoboticsSociety_HmacTokenSigner",
            120,
            2,
            1.75,
            88.8,
            "HmacTokenSigner_KeynotePlenary_nonce_entropy_256_Evt021"
        ));
        return entries;
    }

    private static List<HmacTokenSignerPolicyRule> loadStageBetaPolicies() {
        List<HmacTokenSignerPolicyRule> entries = new ArrayList<>(22);
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_zero_pii_payload_022",
            "zero_pii_payload_researchcolloquium",
            "PDF_RENDER_POOL_HMACTOKENSIGNER",
            "DesignCollective_HmacTokenSigner",
            244,
            3,
            1.9,
            81.0,
            "HmacTokenSigner_ResearchColloquium_zero_pii_payload_Evt022"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_rotating_epoch_key_023",
            "rotating_epoch_key_opensourceday",
            "TX_PESSIMISTIC_HMACTOKENSIGNER",
            "CloudNativeChapter_HmacTokenSigner",
            33,
            4,
            2.05,
            93.5,
            "HmacTokenSigner_OpenSourceDay_rotating_epoch_key_Evt023"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_constant_time_cmp_024",
            "constant_time_cmp_keynoteplenary",
            "INDEX_COVERED_HMACTOKENSIGNER",
            "EngineeringGuild_HmacTokenSigner",
            52,
            5,
            1.0,
            97.0,
            "HmacTokenSigner_KeynotePlenary_constant_time_cmp_Evt024"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_revocation_bloom_025",
            "revocation_bloom_paneldebate",
            "WS_FANOUT_SHARD_HMACTOKENSIGNER",
            "CyberDefenseLab_HmacTokenSigner",
            81,
            1,
            1.15,
            93.8,
            "HmacTokenSigner_PanelDebate_revocation_bloom_Evt025"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_nonce_entropy_256_026",
            "nonce_entropy_256_campushackathon",
            "BATCH_ASYNC_JOB_HMACTOKENSIGNER",
            "DebateUnion_HmacTokenSigner",
            140,
            2,
            1.3,
            90.0,
            "HmacTokenSigner_CampusHackathon_nonce_entropy_256_Evt026"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_zero_pii_payload_027",
            "zero_pii_payload_workshoplab",
            "SANDBOX_WEBHOOK_HMACTOKENSIGNER",
            "DesignCollective_HmacTokenSigner",
            204,
            3,
            1.45,
            86.0,
            "HmacTokenSigner_WorkshopLab_zero_pii_payload_Evt027"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_rotating_epoch_key_028",
            "rotating_epoch_key_careerexpo",
            "PDF_RENDER_POOL_HMACTOKENSIGNER",
            "CloudNativeChapter_HmacTokenSigner",
            268,
            4,
            1.6,
            81.0,
            "HmacTokenSigner_CareerExpo_rotating_epoch_key_Evt028"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_constant_time_cmp_029",
            "constant_time_cmp_alumnisummit",
            "TX_PESSIMISTIC_HMACTOKENSIGNER",
            "EngineeringGuild_HmacTokenSigner",
            57,
            5,
            1.75,
            93.5,
            "HmacTokenSigner_AlumniSummit_constant_time_cmp_Evt029"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_revocation_bloom_030",
            "revocation_bloom_founderpitch",
            "INDEX_COVERED_HMACTOKENSIGNER",
            "CyberDefenseLab_HmacTokenSigner",
            76,
            1,
            1.9,
            97.0,
            "HmacTokenSigner_FounderPitch_revocation_bloom_Evt030"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_nonce_entropy_256_031",
            "nonce_entropy_256_volunteerdrive",
            "WS_FANOUT_SHARD_HMACTOKENSIGNER",
            "DebateUnion_HmacTokenSigner",
            105,
            2,
            2.05,
            93.8,
            "HmacTokenSigner_VolunteerDrive_nonce_entropy_256_Evt031"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_zero_pii_payload_032",
            "zero_pii_payload_cluborientation",
            "BATCH_ASYNC_JOB_HMACTOKENSIGNER",
            "DesignCollective_HmacTokenSigner",
            164,
            3,
            1.0,
            90.0,
            "HmacTokenSigner_ClubOrientation_zero_pii_payload_Evt032"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_rotating_epoch_key_033",
            "rotating_epoch_key_certificationexam",
            "SANDBOX_WEBHOOK_HMACTOKENSIGNER",
            "CloudNativeChapter_HmacTokenSigner",
            228,
            4,
            1.15,
            86.0,
            "HmacTokenSigner_CertificationExam_rotating_epoch_key_Evt033"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_constant_time_cmp_034",
            "constant_time_cmp_techsymposium",
            "PDF_RENDER_POOL_HMACTOKENSIGNER",
            "EngineeringGuild_HmacTokenSigner",
            292,
            5,
            1.3,
            81.0,
            "HmacTokenSigner_TechSymposium_constant_time_cmp_Evt034"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_revocation_bloom_035",
            "revocation_bloom_culturalfest",
            "TX_PESSIMISTIC_HMACTOKENSIGNER",
            "CyberDefenseLab_HmacTokenSigner",
            81,
            1,
            1.45,
            93.5,
            "HmacTokenSigner_CulturalFest_revocation_bloom_Evt035"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_nonce_entropy_256_036",
            "nonce_entropy_256_sportsleague",
            "INDEX_COVERED_HMACTOKENSIGNER",
            "DebateUnion_HmacTokenSigner",
            100,
            2,
            1.6,
            97.0,
            "HmacTokenSigner_SportsLeague_nonce_entropy_256_Evt036"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_zero_pii_payload_037",
            "zero_pii_payload_researchcolloquium",
            "WS_FANOUT_SHARD_HMACTOKENSIGNER",
            "DesignCollective_HmacTokenSigner",
            129,
            3,
            1.75,
            93.8,
            "HmacTokenSigner_ResearchColloquium_zero_pii_payload_Evt037"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_rotating_epoch_key_038",
            "rotating_epoch_key_opensourceday",
            "BATCH_ASYNC_JOB_HMACTOKENSIGNER",
            "CloudNativeChapter_HmacTokenSigner",
            188,
            4,
            1.9,
            90.0,
            "HmacTokenSigner_OpenSourceDay_rotating_epoch_key_Evt038"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_constant_time_cmp_039",
            "constant_time_cmp_keynoteplenary",
            "SANDBOX_WEBHOOK_HMACTOKENSIGNER",
            "EngineeringGuild_HmacTokenSigner",
            252,
            5,
            2.05,
            86.0,
            "HmacTokenSigner_KeynotePlenary_constant_time_cmp_Evt039"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_revocation_bloom_040",
            "revocation_bloom_paneldebate",
            "PDF_RENDER_POOL_HMACTOKENSIGNER",
            "CyberDefenseLab_HmacTokenSigner",
            316,
            1,
            1.0,
            81.0,
            "HmacTokenSigner_PanelDebate_revocation_bloom_Evt040"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_nonce_entropy_256_041",
            "nonce_entropy_256_campushackathon",
            "TX_PESSIMISTIC_HMACTOKENSIGNER",
            "DebateUnion_HmacTokenSigner",
            105,
            2,
            1.15,
            93.5,
            "HmacTokenSigner_CampusHackathon_nonce_entropy_256_Evt041"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_zero_pii_payload_042",
            "zero_pii_payload_workshoplab",
            "INDEX_COVERED_HMACTOKENSIGNER",
            "DesignCollective_HmacTokenSigner",
            40,
            3,
            1.3,
            97.0,
            "HmacTokenSigner_WorkshopLab_zero_pii_payload_Evt042"
        ));
        return entries;
    }

    private static List<HmacTokenSignerPolicyRule> loadStageGammaPolicies() {
        List<HmacTokenSignerPolicyRule> entries = new ArrayList<>(22);
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_rotating_epoch_key_043",
            "rotating_epoch_key_paneldebate",
            "BATCH_ASYNC_JOB_HMACTOKENSIGNER",
            "FinTechForum_HmacTokenSigner",
            124,
            4,
            1.45,
            91.2,
            "HmacTokenSigner_PanelDebate_rotating_epoch_key_Evt043"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_constant_time_cmp_044",
            "constant_time_cmp_campushackathon",
            "SANDBOX_WEBHOOK_HMACTOKENSIGNER",
            "EntrepreneurCell_HmacTokenSigner",
            188,
            5,
            1.6,
            87.2,
            "HmacTokenSigner_CampusHackathon_constant_time_cmp_Evt044"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_revocation_bloom_045",
            "revocation_bloom_workshoplab",
            "PDF_RENDER_POOL_HMACTOKENSIGNER",
            "RoboticsSociety_HmacTokenSigner",
            252,
            1,
            1.75,
            82.2,
            "HmacTokenSigner_WorkshopLab_revocation_bloom_Evt045"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_nonce_entropy_256_046",
            "nonce_entropy_256_careerexpo",
            "TX_PESSIMISTIC_HMACTOKENSIGNER",
            "DataScienceClub_HmacTokenSigner",
            41,
            2,
            1.9,
            94.7,
            "HmacTokenSigner_CareerExpo_nonce_entropy_256_Evt046"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_zero_pii_payload_047",
            "zero_pii_payload_alumnisummit",
            "INDEX_COVERED_HMACTOKENSIGNER",
            "AthleticsCouncil_HmacTokenSigner",
            60,
            3,
            2.05,
            91.2,
            "HmacTokenSigner_AlumniSummit_zero_pii_payload_Evt047"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_rotating_epoch_key_048",
            "rotating_epoch_key_founderpitch",
            "WS_FANOUT_SHARD_HMACTOKENSIGNER",
            "FinTechForum_HmacTokenSigner",
            89,
            4,
            1.0,
            95.0,
            "HmacTokenSigner_FounderPitch_rotating_epoch_key_Evt048"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_constant_time_cmp_049",
            "constant_time_cmp_volunteerdrive",
            "BATCH_ASYNC_JOB_HMACTOKENSIGNER",
            "EntrepreneurCell_HmacTokenSigner",
            148,
            5,
            1.15,
            91.2,
            "HmacTokenSigner_VolunteerDrive_constant_time_cmp_Evt049"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_revocation_bloom_050",
            "revocation_bloom_cluborientation",
            "SANDBOX_WEBHOOK_HMACTOKENSIGNER",
            "RoboticsSociety_HmacTokenSigner",
            212,
            1,
            1.3,
            87.2,
            "HmacTokenSigner_ClubOrientation_revocation_bloom_Evt050"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_nonce_entropy_256_051",
            "nonce_entropy_256_certificationexam",
            "PDF_RENDER_POOL_HMACTOKENSIGNER",
            "DataScienceClub_HmacTokenSigner",
            276,
            2,
            1.45,
            82.2,
            "HmacTokenSigner_CertificationExam_nonce_entropy_256_Evt051"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_zero_pii_payload_052",
            "zero_pii_payload_techsymposium",
            "TX_PESSIMISTIC_HMACTOKENSIGNER",
            "AthleticsCouncil_HmacTokenSigner",
            65,
            3,
            1.6,
            94.7,
            "HmacTokenSigner_TechSymposium_zero_pii_payload_Evt052"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_rotating_epoch_key_053",
            "rotating_epoch_key_culturalfest",
            "INDEX_COVERED_HMACTOKENSIGNER",
            "FinTechForum_HmacTokenSigner",
            84,
            4,
            1.75,
            91.2,
            "HmacTokenSigner_CulturalFest_rotating_epoch_key_Evt053"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_constant_time_cmp_054",
            "constant_time_cmp_sportsleague",
            "WS_FANOUT_SHARD_HMACTOKENSIGNER",
            "EntrepreneurCell_HmacTokenSigner",
            113,
            5,
            1.9,
            95.0,
            "HmacTokenSigner_SportsLeague_constant_time_cmp_Evt054"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_revocation_bloom_055",
            "revocation_bloom_researchcolloquium",
            "BATCH_ASYNC_JOB_HMACTOKENSIGNER",
            "RoboticsSociety_HmacTokenSigner",
            172,
            1,
            2.05,
            91.2,
            "HmacTokenSigner_ResearchColloquium_revocation_bloom_Evt055"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_nonce_entropy_256_056",
            "nonce_entropy_256_opensourceday",
            "SANDBOX_WEBHOOK_HMACTOKENSIGNER",
            "DataScienceClub_HmacTokenSigner",
            236,
            2,
            1.0,
            87.2,
            "HmacTokenSigner_OpenSourceDay_nonce_entropy_256_Evt056"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_zero_pii_payload_057",
            "zero_pii_payload_keynoteplenary",
            "PDF_RENDER_POOL_HMACTOKENSIGNER",
            "AthleticsCouncil_HmacTokenSigner",
            300,
            3,
            1.15,
            82.2,
            "HmacTokenSigner_KeynotePlenary_zero_pii_payload_Evt057"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_rotating_epoch_key_058",
            "rotating_epoch_key_paneldebate",
            "TX_PESSIMISTIC_HMACTOKENSIGNER",
            "FinTechForum_HmacTokenSigner",
            89,
            4,
            1.3,
            94.7,
            "HmacTokenSigner_PanelDebate_rotating_epoch_key_Evt058"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_constant_time_cmp_059",
            "constant_time_cmp_campushackathon",
            "INDEX_COVERED_HMACTOKENSIGNER",
            "EntrepreneurCell_HmacTokenSigner",
            108,
            5,
            1.45,
            91.2,
            "HmacTokenSigner_CampusHackathon_constant_time_cmp_Evt059"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_revocation_bloom_060",
            "revocation_bloom_workshoplab",
            "WS_FANOUT_SHARD_HMACTOKENSIGNER",
            "RoboticsSociety_HmacTokenSigner",
            137,
            1,
            1.6,
            95.0,
            "HmacTokenSigner_WorkshopLab_revocation_bloom_Evt060"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_nonce_entropy_256_061",
            "nonce_entropy_256_careerexpo",
            "BATCH_ASYNC_JOB_HMACTOKENSIGNER",
            "DataScienceClub_HmacTokenSigner",
            196,
            2,
            1.75,
            91.2,
            "HmacTokenSigner_CareerExpo_nonce_entropy_256_Evt061"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_zero_pii_payload_062",
            "zero_pii_payload_alumnisummit",
            "SANDBOX_WEBHOOK_HMACTOKENSIGNER",
            "AthleticsCouncil_HmacTokenSigner",
            260,
            3,
            1.9,
            87.2,
            "HmacTokenSigner_AlumniSummit_zero_pii_payload_Evt062"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_rotating_epoch_key_063",
            "rotating_epoch_key_founderpitch",
            "PDF_RENDER_POOL_HMACTOKENSIGNER",
            "FinTechForum_HmacTokenSigner",
            240,
            4,
            2.05,
            82.2,
            "HmacTokenSigner_FounderPitch_rotating_epoch_key_Evt063"
        ));
        return entries;
    }

    private static List<HmacTokenSignerPolicyRule> loadStageDeltaPolicies() {
        List<HmacTokenSignerPolicyRule> entries = new ArrayList<>(22);
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_constant_time_cmp_064",
            "constant_time_cmp_careerexpo",
            "INDEX_COVERED_HMACTOKENSIGNER",
            "CyberDefenseLab_HmacTokenSigner",
            44,
            5,
            1.0,
            92.4,
            "HmacTokenSigner_CareerExpo_constant_time_cmp_Evt064"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_revocation_bloom_065",
            "revocation_bloom_alumnisummit",
            "WS_FANOUT_SHARD_HMACTOKENSIGNER",
            "DebateUnion_HmacTokenSigner",
            73,
            1,
            1.15,
            89.0,
            "HmacTokenSigner_AlumniSummit_revocation_bloom_Evt065"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_nonce_entropy_256_066",
            "nonce_entropy_256_founderpitch",
            "BATCH_ASYNC_JOB_HMACTOKENSIGNER",
            "DesignCollective_HmacTokenSigner",
            132,
            2,
            1.3,
            92.4,
            "HmacTokenSigner_FounderPitch_nonce_entropy_256_Evt066"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_zero_pii_payload_067",
            "zero_pii_payload_volunteerdrive",
            "SANDBOX_WEBHOOK_HMACTOKENSIGNER",
            "CloudNativeChapter_HmacTokenSigner",
            196,
            3,
            1.45,
            88.4,
            "HmacTokenSigner_VolunteerDrive_zero_pii_payload_Evt067"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_rotating_epoch_key_068",
            "rotating_epoch_key_cluborientation",
            "PDF_RENDER_POOL_HMACTOKENSIGNER",
            "EngineeringGuild_HmacTokenSigner",
            260,
            4,
            1.6,
            83.4,
            "HmacTokenSigner_ClubOrientation_rotating_epoch_key_Evt068"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_constant_time_cmp_069",
            "constant_time_cmp_certificationexam",
            "TX_PESSIMISTIC_HMACTOKENSIGNER",
            "CyberDefenseLab_HmacTokenSigner",
            49,
            5,
            1.75,
            95.9,
            "HmacTokenSigner_CertificationExam_constant_time_cmp_Evt069"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_revocation_bloom_070",
            "revocation_bloom_techsymposium",
            "INDEX_COVERED_HMACTOKENSIGNER",
            "DebateUnion_HmacTokenSigner",
            68,
            1,
            1.9,
            92.4,
            "HmacTokenSigner_TechSymposium_revocation_bloom_Evt070"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_nonce_entropy_256_071",
            "nonce_entropy_256_culturalfest",
            "WS_FANOUT_SHARD_HMACTOKENSIGNER",
            "DesignCollective_HmacTokenSigner",
            97,
            2,
            2.05,
            89.0,
            "HmacTokenSigner_CulturalFest_nonce_entropy_256_Evt071"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_zero_pii_payload_072",
            "zero_pii_payload_sportsleague",
            "BATCH_ASYNC_JOB_HMACTOKENSIGNER",
            "CloudNativeChapter_HmacTokenSigner",
            156,
            3,
            1.0,
            92.4,
            "HmacTokenSigner_SportsLeague_zero_pii_payload_Evt072"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_rotating_epoch_key_073",
            "rotating_epoch_key_researchcolloquium",
            "SANDBOX_WEBHOOK_HMACTOKENSIGNER",
            "EngineeringGuild_HmacTokenSigner",
            220,
            4,
            1.15,
            88.4,
            "HmacTokenSigner_ResearchColloquium_rotating_epoch_key_Evt073"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_constant_time_cmp_074",
            "constant_time_cmp_opensourceday",
            "PDF_RENDER_POOL_HMACTOKENSIGNER",
            "CyberDefenseLab_HmacTokenSigner",
            284,
            5,
            1.3,
            83.4,
            "HmacTokenSigner_OpenSourceDay_constant_time_cmp_Evt074"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_revocation_bloom_075",
            "revocation_bloom_keynoteplenary",
            "TX_PESSIMISTIC_HMACTOKENSIGNER",
            "DebateUnion_HmacTokenSigner",
            73,
            1,
            1.45,
            95.9,
            "HmacTokenSigner_KeynotePlenary_revocation_bloom_Evt075"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_nonce_entropy_256_076",
            "nonce_entropy_256_paneldebate",
            "INDEX_COVERED_HMACTOKENSIGNER",
            "DesignCollective_HmacTokenSigner",
            92,
            2,
            1.6,
            92.4,
            "HmacTokenSigner_PanelDebate_nonce_entropy_256_Evt076"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_zero_pii_payload_077",
            "zero_pii_payload_campushackathon",
            "WS_FANOUT_SHARD_HMACTOKENSIGNER",
            "CloudNativeChapter_HmacTokenSigner",
            121,
            3,
            1.75,
            89.0,
            "HmacTokenSigner_CampusHackathon_zero_pii_payload_Evt077"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_rotating_epoch_key_078",
            "rotating_epoch_key_workshoplab",
            "BATCH_ASYNC_JOB_HMACTOKENSIGNER",
            "EngineeringGuild_HmacTokenSigner",
            180,
            4,
            1.9,
            92.4,
            "HmacTokenSigner_WorkshopLab_rotating_epoch_key_Evt078"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_constant_time_cmp_079",
            "constant_time_cmp_careerexpo",
            "SANDBOX_WEBHOOK_HMACTOKENSIGNER",
            "CyberDefenseLab_HmacTokenSigner",
            244,
            5,
            2.05,
            88.4,
            "HmacTokenSigner_CareerExpo_constant_time_cmp_Evt079"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_revocation_bloom_080",
            "revocation_bloom_alumnisummit",
            "PDF_RENDER_POOL_HMACTOKENSIGNER",
            "DebateUnion_HmacTokenSigner",
            308,
            1,
            1.0,
            83.4,
            "HmacTokenSigner_AlumniSummit_revocation_bloom_Evt080"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_nonce_entropy_256_081",
            "nonce_entropy_256_founderpitch",
            "TX_PESSIMISTIC_HMACTOKENSIGNER",
            "DesignCollective_HmacTokenSigner",
            97,
            2,
            1.15,
            95.9,
            "HmacTokenSigner_FounderPitch_nonce_entropy_256_Evt081"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_zero_pii_payload_082",
            "zero_pii_payload_volunteerdrive",
            "INDEX_COVERED_HMACTOKENSIGNER",
            "CloudNativeChapter_HmacTokenSigner",
            116,
            3,
            1.3,
            92.4,
            "HmacTokenSigner_VolunteerDrive_zero_pii_payload_Evt082"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_rotating_epoch_key_083",
            "rotating_epoch_key_cluborientation",
            "WS_FANOUT_SHARD_HMACTOKENSIGNER",
            "EngineeringGuild_HmacTokenSigner",
            145,
            4,
            1.45,
            89.0,
            "HmacTokenSigner_ClubOrientation_rotating_epoch_key_Evt083"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_constant_time_cmp_084",
            "constant_time_cmp_certificationexam",
            "BATCH_ASYNC_JOB_HMACTOKENSIGNER",
            "CyberDefenseLab_HmacTokenSigner",
            120,
            5,
            1.6,
            92.4,
            "HmacTokenSigner_CertificationExam_constant_time_cmp_Evt084"
        ));
        return entries;
    }

    private static List<HmacTokenSignerPolicyRule> loadStageEpsilonPolicies() {
        List<HmacTokenSignerPolicyRule> entries = new ArrayList<>(22);
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_revocation_bloom_085",
            "revocation_bloom_volunteerdrive",
            "PDF_RENDER_POOL_HMACTOKENSIGNER",
            "DataScienceClub_HmacTokenSigner",
            244,
            1,
            1.75,
            84.6,
            "HmacTokenSigner_VolunteerDrive_revocation_bloom_Evt085"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_nonce_entropy_256_086",
            "nonce_entropy_256_cluborientation",
            "TX_PESSIMISTIC_HMACTOKENSIGNER",
            "AthleticsCouncil_HmacTokenSigner",
            33,
            2,
            1.9,
            97.0,
            "HmacTokenSigner_ClubOrientation_nonce_entropy_256_Evt086"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_zero_pii_payload_087",
            "zero_pii_payload_certificationexam",
            "INDEX_COVERED_HMACTOKENSIGNER",
            "FinTechForum_HmacTokenSigner",
            52,
            3,
            2.05,
            93.6,
            "HmacTokenSigner_CertificationExam_zero_pii_payload_Evt087"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_rotating_epoch_key_088",
            "rotating_epoch_key_techsymposium",
            "WS_FANOUT_SHARD_HMACTOKENSIGNER",
            "EntrepreneurCell_HmacTokenSigner",
            81,
            4,
            1.0,
            90.2,
            "HmacTokenSigner_TechSymposium_rotating_epoch_key_Evt088"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_constant_time_cmp_089",
            "constant_time_cmp_culturalfest",
            "BATCH_ASYNC_JOB_HMACTOKENSIGNER",
            "RoboticsSociety_HmacTokenSigner",
            140,
            5,
            1.15,
            86.4,
            "HmacTokenSigner_CulturalFest_constant_time_cmp_Evt089"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_revocation_bloom_090",
            "revocation_bloom_sportsleague",
            "SANDBOX_WEBHOOK_HMACTOKENSIGNER",
            "DataScienceClub_HmacTokenSigner",
            204,
            1,
            1.3,
            89.6,
            "HmacTokenSigner_SportsLeague_revocation_bloom_Evt090"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_nonce_entropy_256_091",
            "nonce_entropy_256_researchcolloquium",
            "PDF_RENDER_POOL_HMACTOKENSIGNER",
            "AthleticsCouncil_HmacTokenSigner",
            268,
            2,
            1.45,
            84.6,
            "HmacTokenSigner_ResearchColloquium_nonce_entropy_256_Evt091"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_zero_pii_payload_092",
            "zero_pii_payload_opensourceday",
            "TX_PESSIMISTIC_HMACTOKENSIGNER",
            "FinTechForum_HmacTokenSigner",
            57,
            3,
            1.6,
            97.0,
            "HmacTokenSigner_OpenSourceDay_zero_pii_payload_Evt092"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_rotating_epoch_key_093",
            "rotating_epoch_key_keynoteplenary",
            "INDEX_COVERED_HMACTOKENSIGNER",
            "EntrepreneurCell_HmacTokenSigner",
            76,
            4,
            1.75,
            93.6,
            "HmacTokenSigner_KeynotePlenary_rotating_epoch_key_Evt093"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_constant_time_cmp_094",
            "constant_time_cmp_paneldebate",
            "WS_FANOUT_SHARD_HMACTOKENSIGNER",
            "RoboticsSociety_HmacTokenSigner",
            105,
            5,
            1.9,
            90.2,
            "HmacTokenSigner_PanelDebate_constant_time_cmp_Evt094"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_revocation_bloom_095",
            "revocation_bloom_campushackathon",
            "BATCH_ASYNC_JOB_HMACTOKENSIGNER",
            "DataScienceClub_HmacTokenSigner",
            164,
            1,
            2.05,
            86.4,
            "HmacTokenSigner_CampusHackathon_revocation_bloom_Evt095"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_nonce_entropy_256_096",
            "nonce_entropy_256_workshoplab",
            "SANDBOX_WEBHOOK_HMACTOKENSIGNER",
            "AthleticsCouncil_HmacTokenSigner",
            228,
            2,
            1.0,
            89.6,
            "HmacTokenSigner_WorkshopLab_nonce_entropy_256_Evt096"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_zero_pii_payload_097",
            "zero_pii_payload_careerexpo",
            "PDF_RENDER_POOL_HMACTOKENSIGNER",
            "FinTechForum_HmacTokenSigner",
            292,
            3,
            1.15,
            84.6,
            "HmacTokenSigner_CareerExpo_zero_pii_payload_Evt097"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_rotating_epoch_key_098",
            "rotating_epoch_key_alumnisummit",
            "TX_PESSIMISTIC_HMACTOKENSIGNER",
            "EntrepreneurCell_HmacTokenSigner",
            81,
            4,
            1.3,
            97.0,
            "HmacTokenSigner_AlumniSummit_rotating_epoch_key_Evt098"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_constant_time_cmp_099",
            "constant_time_cmp_founderpitch",
            "INDEX_COVERED_HMACTOKENSIGNER",
            "RoboticsSociety_HmacTokenSigner",
            100,
            5,
            1.45,
            93.6,
            "HmacTokenSigner_FounderPitch_constant_time_cmp_Evt099"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_revocation_bloom_100",
            "revocation_bloom_volunteerdrive",
            "WS_FANOUT_SHARD_HMACTOKENSIGNER",
            "DataScienceClub_HmacTokenSigner",
            129,
            1,
            1.6,
            90.2,
            "HmacTokenSigner_VolunteerDrive_revocation_bloom_Evt100"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_nonce_entropy_256_101",
            "nonce_entropy_256_cluborientation",
            "BATCH_ASYNC_JOB_HMACTOKENSIGNER",
            "AthleticsCouncil_HmacTokenSigner",
            188,
            2,
            1.75,
            86.4,
            "HmacTokenSigner_ClubOrientation_nonce_entropy_256_Evt101"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_zero_pii_payload_102",
            "zero_pii_payload_certificationexam",
            "SANDBOX_WEBHOOK_HMACTOKENSIGNER",
            "FinTechForum_HmacTokenSigner",
            252,
            3,
            1.9,
            89.6,
            "HmacTokenSigner_CertificationExam_zero_pii_payload_Evt102"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_rotating_epoch_key_103",
            "rotating_epoch_key_techsymposium",
            "PDF_RENDER_POOL_HMACTOKENSIGNER",
            "EntrepreneurCell_HmacTokenSigner",
            316,
            4,
            2.05,
            84.6,
            "HmacTokenSigner_TechSymposium_rotating_epoch_key_Evt103"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_constant_time_cmp_104",
            "constant_time_cmp_culturalfest",
            "TX_PESSIMISTIC_HMACTOKENSIGNER",
            "RoboticsSociety_HmacTokenSigner",
            105,
            5,
            1.0,
            97.0,
            "HmacTokenSigner_CulturalFest_constant_time_cmp_Evt104"
        ));
        entries.add(new HmacTokenSignerPolicyRule(
            "es_hmac_token_signer_revocation_bloom_105",
            "revocation_bloom_sportsleague",
            "INDEX_COVERED_HMACTOKENSIGNER",
            "DataScienceClub_HmacTokenSigner",
            40,
            1,
            1.15,
            93.6,
            "HmacTokenSigner_SportsLeague_revocation_bloom_Evt105"
        ));
        return entries;
    }

    public double computeHmacTokenSignerNonceEntropy256SlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for HmacTokenSigner.nonce_entropy_256");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeHmacTokenSignerZeroPiiPayloadSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for HmacTokenSigner.zero_pii_payload");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeHmacTokenSignerRotatingEpochKeySlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for HmacTokenSigner.rotating_epoch_key");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeHmacTokenSignerConstantTimeCmpSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for HmacTokenSigner.constant_time_cmp");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeHmacTokenSignerRevocationBloomSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for HmacTokenSigner.revocation_bloom");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
