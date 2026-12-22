package com.eventsphere.domain.credentialengine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class CredentialHashMintDomainService {

    public record CredentialHashMintPolicyRule(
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

    public record CredentialHashMintAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<CredentialHashMintPolicyRule> violations
    ) {}

    private final Map<String, CredentialHashMintPolicyRule> policyCatalog = new LinkedHashMap<>();

    public CredentialHashMintDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<CredentialHashMintPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public CredentialHashMintAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<CredentialHashMintPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new CredentialHashMintAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<CredentialHashMintPolicyRule> loadStageAlphaPolicies() {
        List<CredentialHashMintPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_merkle_batch_seal_001",
            "merkle_batch_seal_techsymposium",
            "INDEX_COVERED_CREDENTIALHASHMINT",
            "RoboticsSociety_CredentialHashMint",
            44,
            2,
            1.15,
            96.0,
            "CredentialHashMint_TechSymposium_merkle_batch_seal_Evt001"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_slug_check_digit_002",
            "slug_check_digit_culturalfest",
            "WS_FANOUT_SHARD_CREDENTIALHASHMINT",
            "DataScienceClub_CredentialHashMint",
            73,
            3,
            1.3,
            92.6,
            "CredentialHashMint_CulturalFest_slug_check_digit_Evt002"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_role_template_bind_003",
            "role_template_bind_sportsleague",
            "BATCH_ASYNC_JOB_CREDENTIALHASHMINT",
            "AthleticsCouncil_CredentialHashMint",
            132,
            4,
            1.45,
            88.8,
            "CredentialHashMint_SportsLeague_role_template_bind_Evt003"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_qr_verify_url_004",
            "qr_verify_url_researchcolloquium",
            "SANDBOX_WEBHOOK_CREDENTIALHASHMINT",
            "FinTechForum_CredentialHashMint",
            196,
            5,
            1.6,
            84.8,
            "CredentialHashMint_ResearchColloquium_qr_verify_url_Evt004"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_immutable_snap_005",
            "immutable_snap_opensourceday",
            "PDF_RENDER_POOL_CREDENTIALHASHMINT",
            "EntrepreneurCell_CredentialHashMint",
            260,
            1,
            1.75,
            79.8,
            "CredentialHashMint_OpenSourceDay_immutable_snap_Evt005"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_merkle_batch_seal_006",
            "merkle_batch_seal_keynoteplenary",
            "TX_PESSIMISTIC_CREDENTIALHASHMINT",
            "RoboticsSociety_CredentialHashMint",
            49,
            2,
            1.9,
            97.0,
            "CredentialHashMint_KeynotePlenary_merkle_batch_seal_Evt006"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_slug_check_digit_007",
            "slug_check_digit_paneldebate",
            "INDEX_COVERED_CREDENTIALHASHMINT",
            "DataScienceClub_CredentialHashMint",
            68,
            3,
            2.05,
            96.0,
            "CredentialHashMint_PanelDebate_slug_check_digit_Evt007"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_role_template_bind_008",
            "role_template_bind_campushackathon",
            "WS_FANOUT_SHARD_CREDENTIALHASHMINT",
            "AthleticsCouncil_CredentialHashMint",
            97,
            4,
            1.0,
            92.6,
            "CredentialHashMint_CampusHackathon_role_template_bind_Evt008"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_qr_verify_url_009",
            "qr_verify_url_workshoplab",
            "BATCH_ASYNC_JOB_CREDENTIALHASHMINT",
            "FinTechForum_CredentialHashMint",
            156,
            5,
            1.15,
            88.8,
            "CredentialHashMint_WorkshopLab_qr_verify_url_Evt009"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_immutable_snap_010",
            "immutable_snap_careerexpo",
            "SANDBOX_WEBHOOK_CREDENTIALHASHMINT",
            "EntrepreneurCell_CredentialHashMint",
            220,
            1,
            1.3,
            84.8,
            "CredentialHashMint_CareerExpo_immutable_snap_Evt010"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_merkle_batch_seal_011",
            "merkle_batch_seal_alumnisummit",
            "PDF_RENDER_POOL_CREDENTIALHASHMINT",
            "RoboticsSociety_CredentialHashMint",
            284,
            2,
            1.45,
            79.8,
            "CredentialHashMint_AlumniSummit_merkle_batch_seal_Evt011"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_slug_check_digit_012",
            "slug_check_digit_founderpitch",
            "TX_PESSIMISTIC_CREDENTIALHASHMINT",
            "DataScienceClub_CredentialHashMint",
            73,
            3,
            1.6,
            97.0,
            "CredentialHashMint_FounderPitch_slug_check_digit_Evt012"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_role_template_bind_013",
            "role_template_bind_volunteerdrive",
            "INDEX_COVERED_CREDENTIALHASHMINT",
            "AthleticsCouncil_CredentialHashMint",
            92,
            4,
            1.75,
            96.0,
            "CredentialHashMint_VolunteerDrive_role_template_bind_Evt013"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_qr_verify_url_014",
            "qr_verify_url_cluborientation",
            "WS_FANOUT_SHARD_CREDENTIALHASHMINT",
            "FinTechForum_CredentialHashMint",
            121,
            5,
            1.9,
            92.6,
            "CredentialHashMint_ClubOrientation_qr_verify_url_Evt014"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_immutable_snap_015",
            "immutable_snap_certificationexam",
            "BATCH_ASYNC_JOB_CREDENTIALHASHMINT",
            "EntrepreneurCell_CredentialHashMint",
            180,
            1,
            2.05,
            88.8,
            "CredentialHashMint_CertificationExam_immutable_snap_Evt015"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_merkle_batch_seal_016",
            "merkle_batch_seal_techsymposium",
            "SANDBOX_WEBHOOK_CREDENTIALHASHMINT",
            "RoboticsSociety_CredentialHashMint",
            244,
            2,
            1.0,
            84.8,
            "CredentialHashMint_TechSymposium_merkle_batch_seal_Evt016"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_slug_check_digit_017",
            "slug_check_digit_culturalfest",
            "PDF_RENDER_POOL_CREDENTIALHASHMINT",
            "DataScienceClub_CredentialHashMint",
            308,
            3,
            1.15,
            79.8,
            "CredentialHashMint_CulturalFest_slug_check_digit_Evt017"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_role_template_bind_018",
            "role_template_bind_sportsleague",
            "TX_PESSIMISTIC_CREDENTIALHASHMINT",
            "AthleticsCouncil_CredentialHashMint",
            97,
            4,
            1.3,
            97.0,
            "CredentialHashMint_SportsLeague_role_template_bind_Evt018"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_qr_verify_url_019",
            "qr_verify_url_researchcolloquium",
            "INDEX_COVERED_CREDENTIALHASHMINT",
            "FinTechForum_CredentialHashMint",
            116,
            5,
            1.45,
            96.0,
            "CredentialHashMint_ResearchColloquium_qr_verify_url_Evt019"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_immutable_snap_020",
            "immutable_snap_opensourceday",
            "WS_FANOUT_SHARD_CREDENTIALHASHMINT",
            "EntrepreneurCell_CredentialHashMint",
            145,
            1,
            1.6,
            92.6,
            "CredentialHashMint_OpenSourceDay_immutable_snap_Evt020"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_merkle_batch_seal_021",
            "merkle_batch_seal_keynoteplenary",
            "BATCH_ASYNC_JOB_CREDENTIALHASHMINT",
            "RoboticsSociety_CredentialHashMint",
            120,
            2,
            1.75,
            88.8,
            "CredentialHashMint_KeynotePlenary_merkle_batch_seal_Evt021"
        ));
        return entries;
    }

    private static List<CredentialHashMintPolicyRule> loadStageBetaPolicies() {
        List<CredentialHashMintPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_slug_check_digit_022",
            "slug_check_digit_researchcolloquium",
            "PDF_RENDER_POOL_CREDENTIALHASHMINT",
            "DesignCollective_CredentialHashMint",
            244,
            3,
            1.9,
            81.0,
            "CredentialHashMint_ResearchColloquium_slug_check_digit_Evt022"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_role_template_bind_023",
            "role_template_bind_opensourceday",
            "TX_PESSIMISTIC_CREDENTIALHASHMINT",
            "CloudNativeChapter_CredentialHashMint",
            33,
            4,
            2.05,
            93.5,
            "CredentialHashMint_OpenSourceDay_role_template_bind_Evt023"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_qr_verify_url_024",
            "qr_verify_url_keynoteplenary",
            "INDEX_COVERED_CREDENTIALHASHMINT",
            "EngineeringGuild_CredentialHashMint",
            52,
            5,
            1.0,
            97.0,
            "CredentialHashMint_KeynotePlenary_qr_verify_url_Evt024"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_immutable_snap_025",
            "immutable_snap_paneldebate",
            "WS_FANOUT_SHARD_CREDENTIALHASHMINT",
            "CyberDefenseLab_CredentialHashMint",
            81,
            1,
            1.15,
            93.8,
            "CredentialHashMint_PanelDebate_immutable_snap_Evt025"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_merkle_batch_seal_026",
            "merkle_batch_seal_campushackathon",
            "BATCH_ASYNC_JOB_CREDENTIALHASHMINT",
            "DebateUnion_CredentialHashMint",
            140,
            2,
            1.3,
            90.0,
            "CredentialHashMint_CampusHackathon_merkle_batch_seal_Evt026"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_slug_check_digit_027",
            "slug_check_digit_workshoplab",
            "SANDBOX_WEBHOOK_CREDENTIALHASHMINT",
            "DesignCollective_CredentialHashMint",
            204,
            3,
            1.45,
            86.0,
            "CredentialHashMint_WorkshopLab_slug_check_digit_Evt027"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_role_template_bind_028",
            "role_template_bind_careerexpo",
            "PDF_RENDER_POOL_CREDENTIALHASHMINT",
            "CloudNativeChapter_CredentialHashMint",
            268,
            4,
            1.6,
            81.0,
            "CredentialHashMint_CareerExpo_role_template_bind_Evt028"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_qr_verify_url_029",
            "qr_verify_url_alumnisummit",
            "TX_PESSIMISTIC_CREDENTIALHASHMINT",
            "EngineeringGuild_CredentialHashMint",
            57,
            5,
            1.75,
            93.5,
            "CredentialHashMint_AlumniSummit_qr_verify_url_Evt029"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_immutable_snap_030",
            "immutable_snap_founderpitch",
            "INDEX_COVERED_CREDENTIALHASHMINT",
            "CyberDefenseLab_CredentialHashMint",
            76,
            1,
            1.9,
            97.0,
            "CredentialHashMint_FounderPitch_immutable_snap_Evt030"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_merkle_batch_seal_031",
            "merkle_batch_seal_volunteerdrive",
            "WS_FANOUT_SHARD_CREDENTIALHASHMINT",
            "DebateUnion_CredentialHashMint",
            105,
            2,
            2.05,
            93.8,
            "CredentialHashMint_VolunteerDrive_merkle_batch_seal_Evt031"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_slug_check_digit_032",
            "slug_check_digit_cluborientation",
            "BATCH_ASYNC_JOB_CREDENTIALHASHMINT",
            "DesignCollective_CredentialHashMint",
            164,
            3,
            1.0,
            90.0,
            "CredentialHashMint_ClubOrientation_slug_check_digit_Evt032"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_role_template_bind_033",
            "role_template_bind_certificationexam",
            "SANDBOX_WEBHOOK_CREDENTIALHASHMINT",
            "CloudNativeChapter_CredentialHashMint",
            228,
            4,
            1.15,
            86.0,
            "CredentialHashMint_CertificationExam_role_template_bind_Evt033"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_qr_verify_url_034",
            "qr_verify_url_techsymposium",
            "PDF_RENDER_POOL_CREDENTIALHASHMINT",
            "EngineeringGuild_CredentialHashMint",
            292,
            5,
            1.3,
            81.0,
            "CredentialHashMint_TechSymposium_qr_verify_url_Evt034"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_immutable_snap_035",
            "immutable_snap_culturalfest",
            "TX_PESSIMISTIC_CREDENTIALHASHMINT",
            "CyberDefenseLab_CredentialHashMint",
            81,
            1,
            1.45,
            93.5,
            "CredentialHashMint_CulturalFest_immutable_snap_Evt035"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_merkle_batch_seal_036",
            "merkle_batch_seal_sportsleague",
            "INDEX_COVERED_CREDENTIALHASHMINT",
            "DebateUnion_CredentialHashMint",
            100,
            2,
            1.6,
            97.0,
            "CredentialHashMint_SportsLeague_merkle_batch_seal_Evt036"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_slug_check_digit_037",
            "slug_check_digit_researchcolloquium",
            "WS_FANOUT_SHARD_CREDENTIALHASHMINT",
            "DesignCollective_CredentialHashMint",
            129,
            3,
            1.75,
            93.8,
            "CredentialHashMint_ResearchColloquium_slug_check_digit_Evt037"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_role_template_bind_038",
            "role_template_bind_opensourceday",
            "BATCH_ASYNC_JOB_CREDENTIALHASHMINT",
            "CloudNativeChapter_CredentialHashMint",
            188,
            4,
            1.9,
            90.0,
            "CredentialHashMint_OpenSourceDay_role_template_bind_Evt038"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_qr_verify_url_039",
            "qr_verify_url_keynoteplenary",
            "SANDBOX_WEBHOOK_CREDENTIALHASHMINT",
            "EngineeringGuild_CredentialHashMint",
            252,
            5,
            2.05,
            86.0,
            "CredentialHashMint_KeynotePlenary_qr_verify_url_Evt039"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_immutable_snap_040",
            "immutable_snap_paneldebate",
            "PDF_RENDER_POOL_CREDENTIALHASHMINT",
            "CyberDefenseLab_CredentialHashMint",
            316,
            1,
            1.0,
            81.0,
            "CredentialHashMint_PanelDebate_immutable_snap_Evt040"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_merkle_batch_seal_041",
            "merkle_batch_seal_campushackathon",
            "TX_PESSIMISTIC_CREDENTIALHASHMINT",
            "DebateUnion_CredentialHashMint",
            105,
            2,
            1.15,
            93.5,
            "CredentialHashMint_CampusHackathon_merkle_batch_seal_Evt041"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_slug_check_digit_042",
            "slug_check_digit_workshoplab",
            "INDEX_COVERED_CREDENTIALHASHMINT",
            "DesignCollective_CredentialHashMint",
            40,
            3,
            1.3,
            97.0,
            "CredentialHashMint_WorkshopLab_slug_check_digit_Evt042"
        ));
        return entries;
    }

    private static List<CredentialHashMintPolicyRule> loadStageGammaPolicies() {
        List<CredentialHashMintPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_role_template_bind_043",
            "role_template_bind_paneldebate",
            "BATCH_ASYNC_JOB_CREDENTIALHASHMINT",
            "FinTechForum_CredentialHashMint",
            124,
            4,
            1.45,
            91.2,
            "CredentialHashMint_PanelDebate_role_template_bind_Evt043"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_qr_verify_url_044",
            "qr_verify_url_campushackathon",
            "SANDBOX_WEBHOOK_CREDENTIALHASHMINT",
            "EntrepreneurCell_CredentialHashMint",
            188,
            5,
            1.6,
            87.2,
            "CredentialHashMint_CampusHackathon_qr_verify_url_Evt044"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_immutable_snap_045",
            "immutable_snap_workshoplab",
            "PDF_RENDER_POOL_CREDENTIALHASHMINT",
            "RoboticsSociety_CredentialHashMint",
            252,
            1,
            1.75,
            82.2,
            "CredentialHashMint_WorkshopLab_immutable_snap_Evt045"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_merkle_batch_seal_046",
            "merkle_batch_seal_careerexpo",
            "TX_PESSIMISTIC_CREDENTIALHASHMINT",
            "DataScienceClub_CredentialHashMint",
            41,
            2,
            1.9,
            94.7,
            "CredentialHashMint_CareerExpo_merkle_batch_seal_Evt046"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_slug_check_digit_047",
            "slug_check_digit_alumnisummit",
            "INDEX_COVERED_CREDENTIALHASHMINT",
            "AthleticsCouncil_CredentialHashMint",
            60,
            3,
            2.05,
            91.2,
            "CredentialHashMint_AlumniSummit_slug_check_digit_Evt047"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_role_template_bind_048",
            "role_template_bind_founderpitch",
            "WS_FANOUT_SHARD_CREDENTIALHASHMINT",
            "FinTechForum_CredentialHashMint",
            89,
            4,
            1.0,
            95.0,
            "CredentialHashMint_FounderPitch_role_template_bind_Evt048"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_qr_verify_url_049",
            "qr_verify_url_volunteerdrive",
            "BATCH_ASYNC_JOB_CREDENTIALHASHMINT",
            "EntrepreneurCell_CredentialHashMint",
            148,
            5,
            1.15,
            91.2,
            "CredentialHashMint_VolunteerDrive_qr_verify_url_Evt049"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_immutable_snap_050",
            "immutable_snap_cluborientation",
            "SANDBOX_WEBHOOK_CREDENTIALHASHMINT",
            "RoboticsSociety_CredentialHashMint",
            212,
            1,
            1.3,
            87.2,
            "CredentialHashMint_ClubOrientation_immutable_snap_Evt050"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_merkle_batch_seal_051",
            "merkle_batch_seal_certificationexam",
            "PDF_RENDER_POOL_CREDENTIALHASHMINT",
            "DataScienceClub_CredentialHashMint",
            276,
            2,
            1.45,
            82.2,
            "CredentialHashMint_CertificationExam_merkle_batch_seal_Evt051"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_slug_check_digit_052",
            "slug_check_digit_techsymposium",
            "TX_PESSIMISTIC_CREDENTIALHASHMINT",
            "AthleticsCouncil_CredentialHashMint",
            65,
            3,
            1.6,
            94.7,
            "CredentialHashMint_TechSymposium_slug_check_digit_Evt052"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_role_template_bind_053",
            "role_template_bind_culturalfest",
            "INDEX_COVERED_CREDENTIALHASHMINT",
            "FinTechForum_CredentialHashMint",
            84,
            4,
            1.75,
            91.2,
            "CredentialHashMint_CulturalFest_role_template_bind_Evt053"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_qr_verify_url_054",
            "qr_verify_url_sportsleague",
            "WS_FANOUT_SHARD_CREDENTIALHASHMINT",
            "EntrepreneurCell_CredentialHashMint",
            113,
            5,
            1.9,
            95.0,
            "CredentialHashMint_SportsLeague_qr_verify_url_Evt054"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_immutable_snap_055",
            "immutable_snap_researchcolloquium",
            "BATCH_ASYNC_JOB_CREDENTIALHASHMINT",
            "RoboticsSociety_CredentialHashMint",
            172,
            1,
            2.05,
            91.2,
            "CredentialHashMint_ResearchColloquium_immutable_snap_Evt055"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_merkle_batch_seal_056",
            "merkle_batch_seal_opensourceday",
            "SANDBOX_WEBHOOK_CREDENTIALHASHMINT",
            "DataScienceClub_CredentialHashMint",
            236,
            2,
            1.0,
            87.2,
            "CredentialHashMint_OpenSourceDay_merkle_batch_seal_Evt056"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_slug_check_digit_057",
            "slug_check_digit_keynoteplenary",
            "PDF_RENDER_POOL_CREDENTIALHASHMINT",
            "AthleticsCouncil_CredentialHashMint",
            300,
            3,
            1.15,
            82.2,
            "CredentialHashMint_KeynotePlenary_slug_check_digit_Evt057"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_role_template_bind_058",
            "role_template_bind_paneldebate",
            "TX_PESSIMISTIC_CREDENTIALHASHMINT",
            "FinTechForum_CredentialHashMint",
            89,
            4,
            1.3,
            94.7,
            "CredentialHashMint_PanelDebate_role_template_bind_Evt058"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_qr_verify_url_059",
            "qr_verify_url_campushackathon",
            "INDEX_COVERED_CREDENTIALHASHMINT",
            "EntrepreneurCell_CredentialHashMint",
            108,
            5,
            1.45,
            91.2,
            "CredentialHashMint_CampusHackathon_qr_verify_url_Evt059"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_immutable_snap_060",
            "immutable_snap_workshoplab",
            "WS_FANOUT_SHARD_CREDENTIALHASHMINT",
            "RoboticsSociety_CredentialHashMint",
            137,
            1,
            1.6,
            95.0,
            "CredentialHashMint_WorkshopLab_immutable_snap_Evt060"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_merkle_batch_seal_061",
            "merkle_batch_seal_careerexpo",
            "BATCH_ASYNC_JOB_CREDENTIALHASHMINT",
            "DataScienceClub_CredentialHashMint",
            196,
            2,
            1.75,
            91.2,
            "CredentialHashMint_CareerExpo_merkle_batch_seal_Evt061"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_slug_check_digit_062",
            "slug_check_digit_alumnisummit",
            "SANDBOX_WEBHOOK_CREDENTIALHASHMINT",
            "AthleticsCouncil_CredentialHashMint",
            260,
            3,
            1.9,
            87.2,
            "CredentialHashMint_AlumniSummit_slug_check_digit_Evt062"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_role_template_bind_063",
            "role_template_bind_founderpitch",
            "PDF_RENDER_POOL_CREDENTIALHASHMINT",
            "FinTechForum_CredentialHashMint",
            240,
            4,
            2.05,
            82.2,
            "CredentialHashMint_FounderPitch_role_template_bind_Evt063"
        ));
        return entries;
    }

    private static List<CredentialHashMintPolicyRule> loadStageDeltaPolicies() {
        List<CredentialHashMintPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_qr_verify_url_064",
            "qr_verify_url_careerexpo",
            "INDEX_COVERED_CREDENTIALHASHMINT",
            "CyberDefenseLab_CredentialHashMint",
            44,
            5,
            1.0,
            92.4,
            "CredentialHashMint_CareerExpo_qr_verify_url_Evt064"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_immutable_snap_065",
            "immutable_snap_alumnisummit",
            "WS_FANOUT_SHARD_CREDENTIALHASHMINT",
            "DebateUnion_CredentialHashMint",
            73,
            1,
            1.15,
            89.0,
            "CredentialHashMint_AlumniSummit_immutable_snap_Evt065"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_merkle_batch_seal_066",
            "merkle_batch_seal_founderpitch",
            "BATCH_ASYNC_JOB_CREDENTIALHASHMINT",
            "DesignCollective_CredentialHashMint",
            132,
            2,
            1.3,
            92.4,
            "CredentialHashMint_FounderPitch_merkle_batch_seal_Evt066"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_slug_check_digit_067",
            "slug_check_digit_volunteerdrive",
            "SANDBOX_WEBHOOK_CREDENTIALHASHMINT",
            "CloudNativeChapter_CredentialHashMint",
            196,
            3,
            1.45,
            88.4,
            "CredentialHashMint_VolunteerDrive_slug_check_digit_Evt067"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_role_template_bind_068",
            "role_template_bind_cluborientation",
            "PDF_RENDER_POOL_CREDENTIALHASHMINT",
            "EngineeringGuild_CredentialHashMint",
            260,
            4,
            1.6,
            83.4,
            "CredentialHashMint_ClubOrientation_role_template_bind_Evt068"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_qr_verify_url_069",
            "qr_verify_url_certificationexam",
            "TX_PESSIMISTIC_CREDENTIALHASHMINT",
            "CyberDefenseLab_CredentialHashMint",
            49,
            5,
            1.75,
            95.9,
            "CredentialHashMint_CertificationExam_qr_verify_url_Evt069"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_immutable_snap_070",
            "immutable_snap_techsymposium",
            "INDEX_COVERED_CREDENTIALHASHMINT",
            "DebateUnion_CredentialHashMint",
            68,
            1,
            1.9,
            92.4,
            "CredentialHashMint_TechSymposium_immutable_snap_Evt070"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_merkle_batch_seal_071",
            "merkle_batch_seal_culturalfest",
            "WS_FANOUT_SHARD_CREDENTIALHASHMINT",
            "DesignCollective_CredentialHashMint",
            97,
            2,
            2.05,
            89.0,
            "CredentialHashMint_CulturalFest_merkle_batch_seal_Evt071"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_slug_check_digit_072",
            "slug_check_digit_sportsleague",
            "BATCH_ASYNC_JOB_CREDENTIALHASHMINT",
            "CloudNativeChapter_CredentialHashMint",
            156,
            3,
            1.0,
            92.4,
            "CredentialHashMint_SportsLeague_slug_check_digit_Evt072"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_role_template_bind_073",
            "role_template_bind_researchcolloquium",
            "SANDBOX_WEBHOOK_CREDENTIALHASHMINT",
            "EngineeringGuild_CredentialHashMint",
            220,
            4,
            1.15,
            88.4,
            "CredentialHashMint_ResearchColloquium_role_template_bind_Evt073"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_qr_verify_url_074",
            "qr_verify_url_opensourceday",
            "PDF_RENDER_POOL_CREDENTIALHASHMINT",
            "CyberDefenseLab_CredentialHashMint",
            284,
            5,
            1.3,
            83.4,
            "CredentialHashMint_OpenSourceDay_qr_verify_url_Evt074"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_immutable_snap_075",
            "immutable_snap_keynoteplenary",
            "TX_PESSIMISTIC_CREDENTIALHASHMINT",
            "DebateUnion_CredentialHashMint",
            73,
            1,
            1.45,
            95.9,
            "CredentialHashMint_KeynotePlenary_immutable_snap_Evt075"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_merkle_batch_seal_076",
            "merkle_batch_seal_paneldebate",
            "INDEX_COVERED_CREDENTIALHASHMINT",
            "DesignCollective_CredentialHashMint",
            92,
            2,
            1.6,
            92.4,
            "CredentialHashMint_PanelDebate_merkle_batch_seal_Evt076"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_slug_check_digit_077",
            "slug_check_digit_campushackathon",
            "WS_FANOUT_SHARD_CREDENTIALHASHMINT",
            "CloudNativeChapter_CredentialHashMint",
            121,
            3,
            1.75,
            89.0,
            "CredentialHashMint_CampusHackathon_slug_check_digit_Evt077"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_role_template_bind_078",
            "role_template_bind_workshoplab",
            "BATCH_ASYNC_JOB_CREDENTIALHASHMINT",
            "EngineeringGuild_CredentialHashMint",
            180,
            4,
            1.9,
            92.4,
            "CredentialHashMint_WorkshopLab_role_template_bind_Evt078"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_qr_verify_url_079",
            "qr_verify_url_careerexpo",
            "SANDBOX_WEBHOOK_CREDENTIALHASHMINT",
            "CyberDefenseLab_CredentialHashMint",
            244,
            5,
            2.05,
            88.4,
            "CredentialHashMint_CareerExpo_qr_verify_url_Evt079"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_immutable_snap_080",
            "immutable_snap_alumnisummit",
            "PDF_RENDER_POOL_CREDENTIALHASHMINT",
            "DebateUnion_CredentialHashMint",
            308,
            1,
            1.0,
            83.4,
            "CredentialHashMint_AlumniSummit_immutable_snap_Evt080"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_merkle_batch_seal_081",
            "merkle_batch_seal_founderpitch",
            "TX_PESSIMISTIC_CREDENTIALHASHMINT",
            "DesignCollective_CredentialHashMint",
            97,
            2,
            1.15,
            95.9,
            "CredentialHashMint_FounderPitch_merkle_batch_seal_Evt081"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_slug_check_digit_082",
            "slug_check_digit_volunteerdrive",
            "INDEX_COVERED_CREDENTIALHASHMINT",
            "CloudNativeChapter_CredentialHashMint",
            116,
            3,
            1.3,
            92.4,
            "CredentialHashMint_VolunteerDrive_slug_check_digit_Evt082"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_role_template_bind_083",
            "role_template_bind_cluborientation",
            "WS_FANOUT_SHARD_CREDENTIALHASHMINT",
            "EngineeringGuild_CredentialHashMint",
            145,
            4,
            1.45,
            89.0,
            "CredentialHashMint_ClubOrientation_role_template_bind_Evt083"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_qr_verify_url_084",
            "qr_verify_url_certificationexam",
            "BATCH_ASYNC_JOB_CREDENTIALHASHMINT",
            "CyberDefenseLab_CredentialHashMint",
            120,
            5,
            1.6,
            92.4,
            "CredentialHashMint_CertificationExam_qr_verify_url_Evt084"
        ));
        return entries;
    }

    private static List<CredentialHashMintPolicyRule> loadStageEpsilonPolicies() {
        List<CredentialHashMintPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_immutable_snap_085",
            "immutable_snap_volunteerdrive",
            "PDF_RENDER_POOL_CREDENTIALHASHMINT",
            "DataScienceClub_CredentialHashMint",
            244,
            1,
            1.75,
            84.6,
            "CredentialHashMint_VolunteerDrive_immutable_snap_Evt085"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_merkle_batch_seal_086",
            "merkle_batch_seal_cluborientation",
            "TX_PESSIMISTIC_CREDENTIALHASHMINT",
            "AthleticsCouncil_CredentialHashMint",
            33,
            2,
            1.9,
            97.0,
            "CredentialHashMint_ClubOrientation_merkle_batch_seal_Evt086"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_slug_check_digit_087",
            "slug_check_digit_certificationexam",
            "INDEX_COVERED_CREDENTIALHASHMINT",
            "FinTechForum_CredentialHashMint",
            52,
            3,
            2.05,
            93.6,
            "CredentialHashMint_CertificationExam_slug_check_digit_Evt087"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_role_template_bind_088",
            "role_template_bind_techsymposium",
            "WS_FANOUT_SHARD_CREDENTIALHASHMINT",
            "EntrepreneurCell_CredentialHashMint",
            81,
            4,
            1.0,
            90.2,
            "CredentialHashMint_TechSymposium_role_template_bind_Evt088"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_qr_verify_url_089",
            "qr_verify_url_culturalfest",
            "BATCH_ASYNC_JOB_CREDENTIALHASHMINT",
            "RoboticsSociety_CredentialHashMint",
            140,
            5,
            1.15,
            86.4,
            "CredentialHashMint_CulturalFest_qr_verify_url_Evt089"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_immutable_snap_090",
            "immutable_snap_sportsleague",
            "SANDBOX_WEBHOOK_CREDENTIALHASHMINT",
            "DataScienceClub_CredentialHashMint",
            204,
            1,
            1.3,
            89.6,
            "CredentialHashMint_SportsLeague_immutable_snap_Evt090"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_merkle_batch_seal_091",
            "merkle_batch_seal_researchcolloquium",
            "PDF_RENDER_POOL_CREDENTIALHASHMINT",
            "AthleticsCouncil_CredentialHashMint",
            268,
            2,
            1.45,
            84.6,
            "CredentialHashMint_ResearchColloquium_merkle_batch_seal_Evt091"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_slug_check_digit_092",
            "slug_check_digit_opensourceday",
            "TX_PESSIMISTIC_CREDENTIALHASHMINT",
            "FinTechForum_CredentialHashMint",
            57,
            3,
            1.6,
            97.0,
            "CredentialHashMint_OpenSourceDay_slug_check_digit_Evt092"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_role_template_bind_093",
            "role_template_bind_keynoteplenary",
            "INDEX_COVERED_CREDENTIALHASHMINT",
            "EntrepreneurCell_CredentialHashMint",
            76,
            4,
            1.75,
            93.6,
            "CredentialHashMint_KeynotePlenary_role_template_bind_Evt093"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_qr_verify_url_094",
            "qr_verify_url_paneldebate",
            "WS_FANOUT_SHARD_CREDENTIALHASHMINT",
            "RoboticsSociety_CredentialHashMint",
            105,
            5,
            1.9,
            90.2,
            "CredentialHashMint_PanelDebate_qr_verify_url_Evt094"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_immutable_snap_095",
            "immutable_snap_campushackathon",
            "BATCH_ASYNC_JOB_CREDENTIALHASHMINT",
            "DataScienceClub_CredentialHashMint",
            164,
            1,
            2.05,
            86.4,
            "CredentialHashMint_CampusHackathon_immutable_snap_Evt095"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_merkle_batch_seal_096",
            "merkle_batch_seal_workshoplab",
            "SANDBOX_WEBHOOK_CREDENTIALHASHMINT",
            "AthleticsCouncil_CredentialHashMint",
            228,
            2,
            1.0,
            89.6,
            "CredentialHashMint_WorkshopLab_merkle_batch_seal_Evt096"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_slug_check_digit_097",
            "slug_check_digit_careerexpo",
            "PDF_RENDER_POOL_CREDENTIALHASHMINT",
            "FinTechForum_CredentialHashMint",
            292,
            3,
            1.15,
            84.6,
            "CredentialHashMint_CareerExpo_slug_check_digit_Evt097"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_role_template_bind_098",
            "role_template_bind_alumnisummit",
            "TX_PESSIMISTIC_CREDENTIALHASHMINT",
            "EntrepreneurCell_CredentialHashMint",
            81,
            4,
            1.3,
            97.0,
            "CredentialHashMint_AlumniSummit_role_template_bind_Evt098"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_qr_verify_url_099",
            "qr_verify_url_founderpitch",
            "INDEX_COVERED_CREDENTIALHASHMINT",
            "RoboticsSociety_CredentialHashMint",
            100,
            5,
            1.45,
            93.6,
            "CredentialHashMint_FounderPitch_qr_verify_url_Evt099"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_immutable_snap_100",
            "immutable_snap_volunteerdrive",
            "WS_FANOUT_SHARD_CREDENTIALHASHMINT",
            "DataScienceClub_CredentialHashMint",
            129,
            1,
            1.6,
            90.2,
            "CredentialHashMint_VolunteerDrive_immutable_snap_Evt100"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_merkle_batch_seal_101",
            "merkle_batch_seal_cluborientation",
            "BATCH_ASYNC_JOB_CREDENTIALHASHMINT",
            "AthleticsCouncil_CredentialHashMint",
            188,
            2,
            1.75,
            86.4,
            "CredentialHashMint_ClubOrientation_merkle_batch_seal_Evt101"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_slug_check_digit_102",
            "slug_check_digit_certificationexam",
            "SANDBOX_WEBHOOK_CREDENTIALHASHMINT",
            "FinTechForum_CredentialHashMint",
            252,
            3,
            1.9,
            89.6,
            "CredentialHashMint_CertificationExam_slug_check_digit_Evt102"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_role_template_bind_103",
            "role_template_bind_techsymposium",
            "PDF_RENDER_POOL_CREDENTIALHASHMINT",
            "EntrepreneurCell_CredentialHashMint",
            316,
            4,
            2.05,
            84.6,
            "CredentialHashMint_TechSymposium_role_template_bind_Evt103"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_qr_verify_url_104",
            "qr_verify_url_culturalfest",
            "TX_PESSIMISTIC_CREDENTIALHASHMINT",
            "RoboticsSociety_CredentialHashMint",
            105,
            5,
            1.0,
            97.0,
            "CredentialHashMint_CulturalFest_qr_verify_url_Evt104"
        ));
        entries.add(new CredentialHashMintPolicyRule(
            "es_credential_hash_mint_immutable_snap_105",
            "immutable_snap_sportsleague",
            "INDEX_COVERED_CREDENTIALHASHMINT",
            "DataScienceClub_CredentialHashMint",
            40,
            1,
            1.15,
            93.6,
            "CredentialHashMint_SportsLeague_immutable_snap_Evt105"
        ));
        return entries;
    }

    public double computeCredentialHashMintMerkleBatchSealSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CredentialHashMint.merkle_batch_seal");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeCredentialHashMintSlugCheckDigitSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CredentialHashMint.slug_check_digit");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeCredentialHashMintRoleTemplateBindSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CredentialHashMint.role_template_bind");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeCredentialHashMintQrVerifyUrlSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CredentialHashMint.qr_verify_url");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeCredentialHashMintImmutableSnapSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CredentialHashMint.immutable_snap");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
