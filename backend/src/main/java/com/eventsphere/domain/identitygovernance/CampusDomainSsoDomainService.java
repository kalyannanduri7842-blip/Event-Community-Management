package com.eventsphere.domain.identitygovernance;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class CampusDomainSsoDomainService {

    public record CampusDomainSsoPolicyRule(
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

    public record CampusDomainSsoAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<CampusDomainSsoPolicyRule> violations
    ) {}

    private final Map<String, CampusDomainSsoPolicyRule> policyCatalog = new LinkedHashMap<>();

    public CampusDomainSsoDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<CampusDomainSsoPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public CampusDomainSsoAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<CampusDomainSsoPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new CampusDomainSsoAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<CampusDomainSsoPolicyRule> loadStageAlphaPolicies() {
        List<CampusDomainSsoPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_edu_domain_verify_001",
            "edu_domain_verify_techsymposium",
            "INDEX_COVERED_CAMPUSDOMAINSSO",
            "RoboticsSociety_CampusDomainSso",
            44,
            2,
            1.15,
            96.0,
            "CampusDomainSso_TechSymposium_edu_domain_verify_Evt001"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_saml_group_map_002",
            "saml_group_map_culturalfest",
            "WS_FANOUT_SHARD_CAMPUSDOMAINSSO",
            "DataScienceClub_CampusDomainSso",
            73,
            3,
            1.3,
            92.6,
            "CampusDomainSso_CulturalFest_saml_group_map_Evt002"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_alumni_grace_ttl_003",
            "alumni_grace_ttl_sportsleague",
            "BATCH_ASYNC_JOB_CAMPUSDOMAINSSO",
            "AthleticsCouncil_CampusDomainSso",
            132,
            4,
            1.45,
            88.8,
            "CampusDomainSso_SportsLeague_alumni_grace_ttl_Evt003"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_mfa_stepup_otp_004",
            "mfa_stepup_otp_researchcolloquium",
            "SANDBOX_WEBHOOK_CAMPUSDOMAINSSO",
            "FinTechForum_CampusDomainSso",
            196,
            5,
            1.6,
            84.8,
            "CampusDomainSso_ResearchColloquium_mfa_stepup_otp_Evt004"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_device_trust_005",
            "device_trust_opensourceday",
            "PDF_RENDER_POOL_CAMPUSDOMAINSSO",
            "EntrepreneurCell_CampusDomainSso",
            260,
            1,
            1.75,
            79.8,
            "CampusDomainSso_OpenSourceDay_device_trust_Evt005"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_edu_domain_verify_006",
            "edu_domain_verify_keynoteplenary",
            "TX_PESSIMISTIC_CAMPUSDOMAINSSO",
            "RoboticsSociety_CampusDomainSso",
            49,
            2,
            1.9,
            97.0,
            "CampusDomainSso_KeynotePlenary_edu_domain_verify_Evt006"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_saml_group_map_007",
            "saml_group_map_paneldebate",
            "INDEX_COVERED_CAMPUSDOMAINSSO",
            "DataScienceClub_CampusDomainSso",
            68,
            3,
            2.05,
            96.0,
            "CampusDomainSso_PanelDebate_saml_group_map_Evt007"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_alumni_grace_ttl_008",
            "alumni_grace_ttl_campushackathon",
            "WS_FANOUT_SHARD_CAMPUSDOMAINSSO",
            "AthleticsCouncil_CampusDomainSso",
            97,
            4,
            1.0,
            92.6,
            "CampusDomainSso_CampusHackathon_alumni_grace_ttl_Evt008"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_mfa_stepup_otp_009",
            "mfa_stepup_otp_workshoplab",
            "BATCH_ASYNC_JOB_CAMPUSDOMAINSSO",
            "FinTechForum_CampusDomainSso",
            156,
            5,
            1.15,
            88.8,
            "CampusDomainSso_WorkshopLab_mfa_stepup_otp_Evt009"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_device_trust_010",
            "device_trust_careerexpo",
            "SANDBOX_WEBHOOK_CAMPUSDOMAINSSO",
            "EntrepreneurCell_CampusDomainSso",
            220,
            1,
            1.3,
            84.8,
            "CampusDomainSso_CareerExpo_device_trust_Evt010"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_edu_domain_verify_011",
            "edu_domain_verify_alumnisummit",
            "PDF_RENDER_POOL_CAMPUSDOMAINSSO",
            "RoboticsSociety_CampusDomainSso",
            284,
            2,
            1.45,
            79.8,
            "CampusDomainSso_AlumniSummit_edu_domain_verify_Evt011"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_saml_group_map_012",
            "saml_group_map_founderpitch",
            "TX_PESSIMISTIC_CAMPUSDOMAINSSO",
            "DataScienceClub_CampusDomainSso",
            73,
            3,
            1.6,
            97.0,
            "CampusDomainSso_FounderPitch_saml_group_map_Evt012"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_alumni_grace_ttl_013",
            "alumni_grace_ttl_volunteerdrive",
            "INDEX_COVERED_CAMPUSDOMAINSSO",
            "AthleticsCouncil_CampusDomainSso",
            92,
            4,
            1.75,
            96.0,
            "CampusDomainSso_VolunteerDrive_alumni_grace_ttl_Evt013"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_mfa_stepup_otp_014",
            "mfa_stepup_otp_cluborientation",
            "WS_FANOUT_SHARD_CAMPUSDOMAINSSO",
            "FinTechForum_CampusDomainSso",
            121,
            5,
            1.9,
            92.6,
            "CampusDomainSso_ClubOrientation_mfa_stepup_otp_Evt014"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_device_trust_015",
            "device_trust_certificationexam",
            "BATCH_ASYNC_JOB_CAMPUSDOMAINSSO",
            "EntrepreneurCell_CampusDomainSso",
            180,
            1,
            2.05,
            88.8,
            "CampusDomainSso_CertificationExam_device_trust_Evt015"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_edu_domain_verify_016",
            "edu_domain_verify_techsymposium",
            "SANDBOX_WEBHOOK_CAMPUSDOMAINSSO",
            "RoboticsSociety_CampusDomainSso",
            244,
            2,
            1.0,
            84.8,
            "CampusDomainSso_TechSymposium_edu_domain_verify_Evt016"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_saml_group_map_017",
            "saml_group_map_culturalfest",
            "PDF_RENDER_POOL_CAMPUSDOMAINSSO",
            "DataScienceClub_CampusDomainSso",
            308,
            3,
            1.15,
            79.8,
            "CampusDomainSso_CulturalFest_saml_group_map_Evt017"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_alumni_grace_ttl_018",
            "alumni_grace_ttl_sportsleague",
            "TX_PESSIMISTIC_CAMPUSDOMAINSSO",
            "AthleticsCouncil_CampusDomainSso",
            97,
            4,
            1.3,
            97.0,
            "CampusDomainSso_SportsLeague_alumni_grace_ttl_Evt018"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_mfa_stepup_otp_019",
            "mfa_stepup_otp_researchcolloquium",
            "INDEX_COVERED_CAMPUSDOMAINSSO",
            "FinTechForum_CampusDomainSso",
            116,
            5,
            1.45,
            96.0,
            "CampusDomainSso_ResearchColloquium_mfa_stepup_otp_Evt019"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_device_trust_020",
            "device_trust_opensourceday",
            "WS_FANOUT_SHARD_CAMPUSDOMAINSSO",
            "EntrepreneurCell_CampusDomainSso",
            145,
            1,
            1.6,
            92.6,
            "CampusDomainSso_OpenSourceDay_device_trust_Evt020"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_edu_domain_verify_021",
            "edu_domain_verify_keynoteplenary",
            "BATCH_ASYNC_JOB_CAMPUSDOMAINSSO",
            "RoboticsSociety_CampusDomainSso",
            120,
            2,
            1.75,
            88.8,
            "CampusDomainSso_KeynotePlenary_edu_domain_verify_Evt021"
        ));
        return entries;
    }

    private static List<CampusDomainSsoPolicyRule> loadStageBetaPolicies() {
        List<CampusDomainSsoPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_saml_group_map_022",
            "saml_group_map_researchcolloquium",
            "PDF_RENDER_POOL_CAMPUSDOMAINSSO",
            "DesignCollective_CampusDomainSso",
            244,
            3,
            1.9,
            81.0,
            "CampusDomainSso_ResearchColloquium_saml_group_map_Evt022"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_alumni_grace_ttl_023",
            "alumni_grace_ttl_opensourceday",
            "TX_PESSIMISTIC_CAMPUSDOMAINSSO",
            "CloudNativeChapter_CampusDomainSso",
            33,
            4,
            2.05,
            93.5,
            "CampusDomainSso_OpenSourceDay_alumni_grace_ttl_Evt023"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_mfa_stepup_otp_024",
            "mfa_stepup_otp_keynoteplenary",
            "INDEX_COVERED_CAMPUSDOMAINSSO",
            "EngineeringGuild_CampusDomainSso",
            52,
            5,
            1.0,
            97.0,
            "CampusDomainSso_KeynotePlenary_mfa_stepup_otp_Evt024"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_device_trust_025",
            "device_trust_paneldebate",
            "WS_FANOUT_SHARD_CAMPUSDOMAINSSO",
            "CyberDefenseLab_CampusDomainSso",
            81,
            1,
            1.15,
            93.8,
            "CampusDomainSso_PanelDebate_device_trust_Evt025"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_edu_domain_verify_026",
            "edu_domain_verify_campushackathon",
            "BATCH_ASYNC_JOB_CAMPUSDOMAINSSO",
            "DebateUnion_CampusDomainSso",
            140,
            2,
            1.3,
            90.0,
            "CampusDomainSso_CampusHackathon_edu_domain_verify_Evt026"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_saml_group_map_027",
            "saml_group_map_workshoplab",
            "SANDBOX_WEBHOOK_CAMPUSDOMAINSSO",
            "DesignCollective_CampusDomainSso",
            204,
            3,
            1.45,
            86.0,
            "CampusDomainSso_WorkshopLab_saml_group_map_Evt027"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_alumni_grace_ttl_028",
            "alumni_grace_ttl_careerexpo",
            "PDF_RENDER_POOL_CAMPUSDOMAINSSO",
            "CloudNativeChapter_CampusDomainSso",
            268,
            4,
            1.6,
            81.0,
            "CampusDomainSso_CareerExpo_alumni_grace_ttl_Evt028"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_mfa_stepup_otp_029",
            "mfa_stepup_otp_alumnisummit",
            "TX_PESSIMISTIC_CAMPUSDOMAINSSO",
            "EngineeringGuild_CampusDomainSso",
            57,
            5,
            1.75,
            93.5,
            "CampusDomainSso_AlumniSummit_mfa_stepup_otp_Evt029"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_device_trust_030",
            "device_trust_founderpitch",
            "INDEX_COVERED_CAMPUSDOMAINSSO",
            "CyberDefenseLab_CampusDomainSso",
            76,
            1,
            1.9,
            97.0,
            "CampusDomainSso_FounderPitch_device_trust_Evt030"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_edu_domain_verify_031",
            "edu_domain_verify_volunteerdrive",
            "WS_FANOUT_SHARD_CAMPUSDOMAINSSO",
            "DebateUnion_CampusDomainSso",
            105,
            2,
            2.05,
            93.8,
            "CampusDomainSso_VolunteerDrive_edu_domain_verify_Evt031"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_saml_group_map_032",
            "saml_group_map_cluborientation",
            "BATCH_ASYNC_JOB_CAMPUSDOMAINSSO",
            "DesignCollective_CampusDomainSso",
            164,
            3,
            1.0,
            90.0,
            "CampusDomainSso_ClubOrientation_saml_group_map_Evt032"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_alumni_grace_ttl_033",
            "alumni_grace_ttl_certificationexam",
            "SANDBOX_WEBHOOK_CAMPUSDOMAINSSO",
            "CloudNativeChapter_CampusDomainSso",
            228,
            4,
            1.15,
            86.0,
            "CampusDomainSso_CertificationExam_alumni_grace_ttl_Evt033"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_mfa_stepup_otp_034",
            "mfa_stepup_otp_techsymposium",
            "PDF_RENDER_POOL_CAMPUSDOMAINSSO",
            "EngineeringGuild_CampusDomainSso",
            292,
            5,
            1.3,
            81.0,
            "CampusDomainSso_TechSymposium_mfa_stepup_otp_Evt034"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_device_trust_035",
            "device_trust_culturalfest",
            "TX_PESSIMISTIC_CAMPUSDOMAINSSO",
            "CyberDefenseLab_CampusDomainSso",
            81,
            1,
            1.45,
            93.5,
            "CampusDomainSso_CulturalFest_device_trust_Evt035"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_edu_domain_verify_036",
            "edu_domain_verify_sportsleague",
            "INDEX_COVERED_CAMPUSDOMAINSSO",
            "DebateUnion_CampusDomainSso",
            100,
            2,
            1.6,
            97.0,
            "CampusDomainSso_SportsLeague_edu_domain_verify_Evt036"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_saml_group_map_037",
            "saml_group_map_researchcolloquium",
            "WS_FANOUT_SHARD_CAMPUSDOMAINSSO",
            "DesignCollective_CampusDomainSso",
            129,
            3,
            1.75,
            93.8,
            "CampusDomainSso_ResearchColloquium_saml_group_map_Evt037"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_alumni_grace_ttl_038",
            "alumni_grace_ttl_opensourceday",
            "BATCH_ASYNC_JOB_CAMPUSDOMAINSSO",
            "CloudNativeChapter_CampusDomainSso",
            188,
            4,
            1.9,
            90.0,
            "CampusDomainSso_OpenSourceDay_alumni_grace_ttl_Evt038"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_mfa_stepup_otp_039",
            "mfa_stepup_otp_keynoteplenary",
            "SANDBOX_WEBHOOK_CAMPUSDOMAINSSO",
            "EngineeringGuild_CampusDomainSso",
            252,
            5,
            2.05,
            86.0,
            "CampusDomainSso_KeynotePlenary_mfa_stepup_otp_Evt039"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_device_trust_040",
            "device_trust_paneldebate",
            "PDF_RENDER_POOL_CAMPUSDOMAINSSO",
            "CyberDefenseLab_CampusDomainSso",
            316,
            1,
            1.0,
            81.0,
            "CampusDomainSso_PanelDebate_device_trust_Evt040"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_edu_domain_verify_041",
            "edu_domain_verify_campushackathon",
            "TX_PESSIMISTIC_CAMPUSDOMAINSSO",
            "DebateUnion_CampusDomainSso",
            105,
            2,
            1.15,
            93.5,
            "CampusDomainSso_CampusHackathon_edu_domain_verify_Evt041"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_saml_group_map_042",
            "saml_group_map_workshoplab",
            "INDEX_COVERED_CAMPUSDOMAINSSO",
            "DesignCollective_CampusDomainSso",
            40,
            3,
            1.3,
            97.0,
            "CampusDomainSso_WorkshopLab_saml_group_map_Evt042"
        ));
        return entries;
    }

    private static List<CampusDomainSsoPolicyRule> loadStageGammaPolicies() {
        List<CampusDomainSsoPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_alumni_grace_ttl_043",
            "alumni_grace_ttl_paneldebate",
            "BATCH_ASYNC_JOB_CAMPUSDOMAINSSO",
            "FinTechForum_CampusDomainSso",
            124,
            4,
            1.45,
            91.2,
            "CampusDomainSso_PanelDebate_alumni_grace_ttl_Evt043"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_mfa_stepup_otp_044",
            "mfa_stepup_otp_campushackathon",
            "SANDBOX_WEBHOOK_CAMPUSDOMAINSSO",
            "EntrepreneurCell_CampusDomainSso",
            188,
            5,
            1.6,
            87.2,
            "CampusDomainSso_CampusHackathon_mfa_stepup_otp_Evt044"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_device_trust_045",
            "device_trust_workshoplab",
            "PDF_RENDER_POOL_CAMPUSDOMAINSSO",
            "RoboticsSociety_CampusDomainSso",
            252,
            1,
            1.75,
            82.2,
            "CampusDomainSso_WorkshopLab_device_trust_Evt045"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_edu_domain_verify_046",
            "edu_domain_verify_careerexpo",
            "TX_PESSIMISTIC_CAMPUSDOMAINSSO",
            "DataScienceClub_CampusDomainSso",
            41,
            2,
            1.9,
            94.7,
            "CampusDomainSso_CareerExpo_edu_domain_verify_Evt046"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_saml_group_map_047",
            "saml_group_map_alumnisummit",
            "INDEX_COVERED_CAMPUSDOMAINSSO",
            "AthleticsCouncil_CampusDomainSso",
            60,
            3,
            2.05,
            91.2,
            "CampusDomainSso_AlumniSummit_saml_group_map_Evt047"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_alumni_grace_ttl_048",
            "alumni_grace_ttl_founderpitch",
            "WS_FANOUT_SHARD_CAMPUSDOMAINSSO",
            "FinTechForum_CampusDomainSso",
            89,
            4,
            1.0,
            95.0,
            "CampusDomainSso_FounderPitch_alumni_grace_ttl_Evt048"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_mfa_stepup_otp_049",
            "mfa_stepup_otp_volunteerdrive",
            "BATCH_ASYNC_JOB_CAMPUSDOMAINSSO",
            "EntrepreneurCell_CampusDomainSso",
            148,
            5,
            1.15,
            91.2,
            "CampusDomainSso_VolunteerDrive_mfa_stepup_otp_Evt049"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_device_trust_050",
            "device_trust_cluborientation",
            "SANDBOX_WEBHOOK_CAMPUSDOMAINSSO",
            "RoboticsSociety_CampusDomainSso",
            212,
            1,
            1.3,
            87.2,
            "CampusDomainSso_ClubOrientation_device_trust_Evt050"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_edu_domain_verify_051",
            "edu_domain_verify_certificationexam",
            "PDF_RENDER_POOL_CAMPUSDOMAINSSO",
            "DataScienceClub_CampusDomainSso",
            276,
            2,
            1.45,
            82.2,
            "CampusDomainSso_CertificationExam_edu_domain_verify_Evt051"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_saml_group_map_052",
            "saml_group_map_techsymposium",
            "TX_PESSIMISTIC_CAMPUSDOMAINSSO",
            "AthleticsCouncil_CampusDomainSso",
            65,
            3,
            1.6,
            94.7,
            "CampusDomainSso_TechSymposium_saml_group_map_Evt052"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_alumni_grace_ttl_053",
            "alumni_grace_ttl_culturalfest",
            "INDEX_COVERED_CAMPUSDOMAINSSO",
            "FinTechForum_CampusDomainSso",
            84,
            4,
            1.75,
            91.2,
            "CampusDomainSso_CulturalFest_alumni_grace_ttl_Evt053"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_mfa_stepup_otp_054",
            "mfa_stepup_otp_sportsleague",
            "WS_FANOUT_SHARD_CAMPUSDOMAINSSO",
            "EntrepreneurCell_CampusDomainSso",
            113,
            5,
            1.9,
            95.0,
            "CampusDomainSso_SportsLeague_mfa_stepup_otp_Evt054"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_device_trust_055",
            "device_trust_researchcolloquium",
            "BATCH_ASYNC_JOB_CAMPUSDOMAINSSO",
            "RoboticsSociety_CampusDomainSso",
            172,
            1,
            2.05,
            91.2,
            "CampusDomainSso_ResearchColloquium_device_trust_Evt055"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_edu_domain_verify_056",
            "edu_domain_verify_opensourceday",
            "SANDBOX_WEBHOOK_CAMPUSDOMAINSSO",
            "DataScienceClub_CampusDomainSso",
            236,
            2,
            1.0,
            87.2,
            "CampusDomainSso_OpenSourceDay_edu_domain_verify_Evt056"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_saml_group_map_057",
            "saml_group_map_keynoteplenary",
            "PDF_RENDER_POOL_CAMPUSDOMAINSSO",
            "AthleticsCouncil_CampusDomainSso",
            300,
            3,
            1.15,
            82.2,
            "CampusDomainSso_KeynotePlenary_saml_group_map_Evt057"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_alumni_grace_ttl_058",
            "alumni_grace_ttl_paneldebate",
            "TX_PESSIMISTIC_CAMPUSDOMAINSSO",
            "FinTechForum_CampusDomainSso",
            89,
            4,
            1.3,
            94.7,
            "CampusDomainSso_PanelDebate_alumni_grace_ttl_Evt058"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_mfa_stepup_otp_059",
            "mfa_stepup_otp_campushackathon",
            "INDEX_COVERED_CAMPUSDOMAINSSO",
            "EntrepreneurCell_CampusDomainSso",
            108,
            5,
            1.45,
            91.2,
            "CampusDomainSso_CampusHackathon_mfa_stepup_otp_Evt059"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_device_trust_060",
            "device_trust_workshoplab",
            "WS_FANOUT_SHARD_CAMPUSDOMAINSSO",
            "RoboticsSociety_CampusDomainSso",
            137,
            1,
            1.6,
            95.0,
            "CampusDomainSso_WorkshopLab_device_trust_Evt060"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_edu_domain_verify_061",
            "edu_domain_verify_careerexpo",
            "BATCH_ASYNC_JOB_CAMPUSDOMAINSSO",
            "DataScienceClub_CampusDomainSso",
            196,
            2,
            1.75,
            91.2,
            "CampusDomainSso_CareerExpo_edu_domain_verify_Evt061"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_saml_group_map_062",
            "saml_group_map_alumnisummit",
            "SANDBOX_WEBHOOK_CAMPUSDOMAINSSO",
            "AthleticsCouncil_CampusDomainSso",
            260,
            3,
            1.9,
            87.2,
            "CampusDomainSso_AlumniSummit_saml_group_map_Evt062"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_alumni_grace_ttl_063",
            "alumni_grace_ttl_founderpitch",
            "PDF_RENDER_POOL_CAMPUSDOMAINSSO",
            "FinTechForum_CampusDomainSso",
            240,
            4,
            2.05,
            82.2,
            "CampusDomainSso_FounderPitch_alumni_grace_ttl_Evt063"
        ));
        return entries;
    }

    private static List<CampusDomainSsoPolicyRule> loadStageDeltaPolicies() {
        List<CampusDomainSsoPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_mfa_stepup_otp_064",
            "mfa_stepup_otp_careerexpo",
            "INDEX_COVERED_CAMPUSDOMAINSSO",
            "CyberDefenseLab_CampusDomainSso",
            44,
            5,
            1.0,
            92.4,
            "CampusDomainSso_CareerExpo_mfa_stepup_otp_Evt064"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_device_trust_065",
            "device_trust_alumnisummit",
            "WS_FANOUT_SHARD_CAMPUSDOMAINSSO",
            "DebateUnion_CampusDomainSso",
            73,
            1,
            1.15,
            89.0,
            "CampusDomainSso_AlumniSummit_device_trust_Evt065"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_edu_domain_verify_066",
            "edu_domain_verify_founderpitch",
            "BATCH_ASYNC_JOB_CAMPUSDOMAINSSO",
            "DesignCollective_CampusDomainSso",
            132,
            2,
            1.3,
            92.4,
            "CampusDomainSso_FounderPitch_edu_domain_verify_Evt066"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_saml_group_map_067",
            "saml_group_map_volunteerdrive",
            "SANDBOX_WEBHOOK_CAMPUSDOMAINSSO",
            "CloudNativeChapter_CampusDomainSso",
            196,
            3,
            1.45,
            88.4,
            "CampusDomainSso_VolunteerDrive_saml_group_map_Evt067"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_alumni_grace_ttl_068",
            "alumni_grace_ttl_cluborientation",
            "PDF_RENDER_POOL_CAMPUSDOMAINSSO",
            "EngineeringGuild_CampusDomainSso",
            260,
            4,
            1.6,
            83.4,
            "CampusDomainSso_ClubOrientation_alumni_grace_ttl_Evt068"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_mfa_stepup_otp_069",
            "mfa_stepup_otp_certificationexam",
            "TX_PESSIMISTIC_CAMPUSDOMAINSSO",
            "CyberDefenseLab_CampusDomainSso",
            49,
            5,
            1.75,
            95.9,
            "CampusDomainSso_CertificationExam_mfa_stepup_otp_Evt069"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_device_trust_070",
            "device_trust_techsymposium",
            "INDEX_COVERED_CAMPUSDOMAINSSO",
            "DebateUnion_CampusDomainSso",
            68,
            1,
            1.9,
            92.4,
            "CampusDomainSso_TechSymposium_device_trust_Evt070"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_edu_domain_verify_071",
            "edu_domain_verify_culturalfest",
            "WS_FANOUT_SHARD_CAMPUSDOMAINSSO",
            "DesignCollective_CampusDomainSso",
            97,
            2,
            2.05,
            89.0,
            "CampusDomainSso_CulturalFest_edu_domain_verify_Evt071"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_saml_group_map_072",
            "saml_group_map_sportsleague",
            "BATCH_ASYNC_JOB_CAMPUSDOMAINSSO",
            "CloudNativeChapter_CampusDomainSso",
            156,
            3,
            1.0,
            92.4,
            "CampusDomainSso_SportsLeague_saml_group_map_Evt072"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_alumni_grace_ttl_073",
            "alumni_grace_ttl_researchcolloquium",
            "SANDBOX_WEBHOOK_CAMPUSDOMAINSSO",
            "EngineeringGuild_CampusDomainSso",
            220,
            4,
            1.15,
            88.4,
            "CampusDomainSso_ResearchColloquium_alumni_grace_ttl_Evt073"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_mfa_stepup_otp_074",
            "mfa_stepup_otp_opensourceday",
            "PDF_RENDER_POOL_CAMPUSDOMAINSSO",
            "CyberDefenseLab_CampusDomainSso",
            284,
            5,
            1.3,
            83.4,
            "CampusDomainSso_OpenSourceDay_mfa_stepup_otp_Evt074"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_device_trust_075",
            "device_trust_keynoteplenary",
            "TX_PESSIMISTIC_CAMPUSDOMAINSSO",
            "DebateUnion_CampusDomainSso",
            73,
            1,
            1.45,
            95.9,
            "CampusDomainSso_KeynotePlenary_device_trust_Evt075"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_edu_domain_verify_076",
            "edu_domain_verify_paneldebate",
            "INDEX_COVERED_CAMPUSDOMAINSSO",
            "DesignCollective_CampusDomainSso",
            92,
            2,
            1.6,
            92.4,
            "CampusDomainSso_PanelDebate_edu_domain_verify_Evt076"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_saml_group_map_077",
            "saml_group_map_campushackathon",
            "WS_FANOUT_SHARD_CAMPUSDOMAINSSO",
            "CloudNativeChapter_CampusDomainSso",
            121,
            3,
            1.75,
            89.0,
            "CampusDomainSso_CampusHackathon_saml_group_map_Evt077"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_alumni_grace_ttl_078",
            "alumni_grace_ttl_workshoplab",
            "BATCH_ASYNC_JOB_CAMPUSDOMAINSSO",
            "EngineeringGuild_CampusDomainSso",
            180,
            4,
            1.9,
            92.4,
            "CampusDomainSso_WorkshopLab_alumni_grace_ttl_Evt078"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_mfa_stepup_otp_079",
            "mfa_stepup_otp_careerexpo",
            "SANDBOX_WEBHOOK_CAMPUSDOMAINSSO",
            "CyberDefenseLab_CampusDomainSso",
            244,
            5,
            2.05,
            88.4,
            "CampusDomainSso_CareerExpo_mfa_stepup_otp_Evt079"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_device_trust_080",
            "device_trust_alumnisummit",
            "PDF_RENDER_POOL_CAMPUSDOMAINSSO",
            "DebateUnion_CampusDomainSso",
            308,
            1,
            1.0,
            83.4,
            "CampusDomainSso_AlumniSummit_device_trust_Evt080"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_edu_domain_verify_081",
            "edu_domain_verify_founderpitch",
            "TX_PESSIMISTIC_CAMPUSDOMAINSSO",
            "DesignCollective_CampusDomainSso",
            97,
            2,
            1.15,
            95.9,
            "CampusDomainSso_FounderPitch_edu_domain_verify_Evt081"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_saml_group_map_082",
            "saml_group_map_volunteerdrive",
            "INDEX_COVERED_CAMPUSDOMAINSSO",
            "CloudNativeChapter_CampusDomainSso",
            116,
            3,
            1.3,
            92.4,
            "CampusDomainSso_VolunteerDrive_saml_group_map_Evt082"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_alumni_grace_ttl_083",
            "alumni_grace_ttl_cluborientation",
            "WS_FANOUT_SHARD_CAMPUSDOMAINSSO",
            "EngineeringGuild_CampusDomainSso",
            145,
            4,
            1.45,
            89.0,
            "CampusDomainSso_ClubOrientation_alumni_grace_ttl_Evt083"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_mfa_stepup_otp_084",
            "mfa_stepup_otp_certificationexam",
            "BATCH_ASYNC_JOB_CAMPUSDOMAINSSO",
            "CyberDefenseLab_CampusDomainSso",
            120,
            5,
            1.6,
            92.4,
            "CampusDomainSso_CertificationExam_mfa_stepup_otp_Evt084"
        ));
        return entries;
    }

    private static List<CampusDomainSsoPolicyRule> loadStageEpsilonPolicies() {
        List<CampusDomainSsoPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_device_trust_085",
            "device_trust_volunteerdrive",
            "PDF_RENDER_POOL_CAMPUSDOMAINSSO",
            "DataScienceClub_CampusDomainSso",
            244,
            1,
            1.75,
            84.6,
            "CampusDomainSso_VolunteerDrive_device_trust_Evt085"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_edu_domain_verify_086",
            "edu_domain_verify_cluborientation",
            "TX_PESSIMISTIC_CAMPUSDOMAINSSO",
            "AthleticsCouncil_CampusDomainSso",
            33,
            2,
            1.9,
            97.0,
            "CampusDomainSso_ClubOrientation_edu_domain_verify_Evt086"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_saml_group_map_087",
            "saml_group_map_certificationexam",
            "INDEX_COVERED_CAMPUSDOMAINSSO",
            "FinTechForum_CampusDomainSso",
            52,
            3,
            2.05,
            93.6,
            "CampusDomainSso_CertificationExam_saml_group_map_Evt087"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_alumni_grace_ttl_088",
            "alumni_grace_ttl_techsymposium",
            "WS_FANOUT_SHARD_CAMPUSDOMAINSSO",
            "EntrepreneurCell_CampusDomainSso",
            81,
            4,
            1.0,
            90.2,
            "CampusDomainSso_TechSymposium_alumni_grace_ttl_Evt088"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_mfa_stepup_otp_089",
            "mfa_stepup_otp_culturalfest",
            "BATCH_ASYNC_JOB_CAMPUSDOMAINSSO",
            "RoboticsSociety_CampusDomainSso",
            140,
            5,
            1.15,
            86.4,
            "CampusDomainSso_CulturalFest_mfa_stepup_otp_Evt089"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_device_trust_090",
            "device_trust_sportsleague",
            "SANDBOX_WEBHOOK_CAMPUSDOMAINSSO",
            "DataScienceClub_CampusDomainSso",
            204,
            1,
            1.3,
            89.6,
            "CampusDomainSso_SportsLeague_device_trust_Evt090"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_edu_domain_verify_091",
            "edu_domain_verify_researchcolloquium",
            "PDF_RENDER_POOL_CAMPUSDOMAINSSO",
            "AthleticsCouncil_CampusDomainSso",
            268,
            2,
            1.45,
            84.6,
            "CampusDomainSso_ResearchColloquium_edu_domain_verify_Evt091"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_saml_group_map_092",
            "saml_group_map_opensourceday",
            "TX_PESSIMISTIC_CAMPUSDOMAINSSO",
            "FinTechForum_CampusDomainSso",
            57,
            3,
            1.6,
            97.0,
            "CampusDomainSso_OpenSourceDay_saml_group_map_Evt092"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_alumni_grace_ttl_093",
            "alumni_grace_ttl_keynoteplenary",
            "INDEX_COVERED_CAMPUSDOMAINSSO",
            "EntrepreneurCell_CampusDomainSso",
            76,
            4,
            1.75,
            93.6,
            "CampusDomainSso_KeynotePlenary_alumni_grace_ttl_Evt093"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_mfa_stepup_otp_094",
            "mfa_stepup_otp_paneldebate",
            "WS_FANOUT_SHARD_CAMPUSDOMAINSSO",
            "RoboticsSociety_CampusDomainSso",
            105,
            5,
            1.9,
            90.2,
            "CampusDomainSso_PanelDebate_mfa_stepup_otp_Evt094"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_device_trust_095",
            "device_trust_campushackathon",
            "BATCH_ASYNC_JOB_CAMPUSDOMAINSSO",
            "DataScienceClub_CampusDomainSso",
            164,
            1,
            2.05,
            86.4,
            "CampusDomainSso_CampusHackathon_device_trust_Evt095"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_edu_domain_verify_096",
            "edu_domain_verify_workshoplab",
            "SANDBOX_WEBHOOK_CAMPUSDOMAINSSO",
            "AthleticsCouncil_CampusDomainSso",
            228,
            2,
            1.0,
            89.6,
            "CampusDomainSso_WorkshopLab_edu_domain_verify_Evt096"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_saml_group_map_097",
            "saml_group_map_careerexpo",
            "PDF_RENDER_POOL_CAMPUSDOMAINSSO",
            "FinTechForum_CampusDomainSso",
            292,
            3,
            1.15,
            84.6,
            "CampusDomainSso_CareerExpo_saml_group_map_Evt097"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_alumni_grace_ttl_098",
            "alumni_grace_ttl_alumnisummit",
            "TX_PESSIMISTIC_CAMPUSDOMAINSSO",
            "EntrepreneurCell_CampusDomainSso",
            81,
            4,
            1.3,
            97.0,
            "CampusDomainSso_AlumniSummit_alumni_grace_ttl_Evt098"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_mfa_stepup_otp_099",
            "mfa_stepup_otp_founderpitch",
            "INDEX_COVERED_CAMPUSDOMAINSSO",
            "RoboticsSociety_CampusDomainSso",
            100,
            5,
            1.45,
            93.6,
            "CampusDomainSso_FounderPitch_mfa_stepup_otp_Evt099"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_device_trust_100",
            "device_trust_volunteerdrive",
            "WS_FANOUT_SHARD_CAMPUSDOMAINSSO",
            "DataScienceClub_CampusDomainSso",
            129,
            1,
            1.6,
            90.2,
            "CampusDomainSso_VolunteerDrive_device_trust_Evt100"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_edu_domain_verify_101",
            "edu_domain_verify_cluborientation",
            "BATCH_ASYNC_JOB_CAMPUSDOMAINSSO",
            "AthleticsCouncil_CampusDomainSso",
            188,
            2,
            1.75,
            86.4,
            "CampusDomainSso_ClubOrientation_edu_domain_verify_Evt101"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_saml_group_map_102",
            "saml_group_map_certificationexam",
            "SANDBOX_WEBHOOK_CAMPUSDOMAINSSO",
            "FinTechForum_CampusDomainSso",
            252,
            3,
            1.9,
            89.6,
            "CampusDomainSso_CertificationExam_saml_group_map_Evt102"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_alumni_grace_ttl_103",
            "alumni_grace_ttl_techsymposium",
            "PDF_RENDER_POOL_CAMPUSDOMAINSSO",
            "EntrepreneurCell_CampusDomainSso",
            316,
            4,
            2.05,
            84.6,
            "CampusDomainSso_TechSymposium_alumni_grace_ttl_Evt103"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_mfa_stepup_otp_104",
            "mfa_stepup_otp_culturalfest",
            "TX_PESSIMISTIC_CAMPUSDOMAINSSO",
            "RoboticsSociety_CampusDomainSso",
            105,
            5,
            1.0,
            97.0,
            "CampusDomainSso_CulturalFest_mfa_stepup_otp_Evt104"
        ));
        entries.add(new CampusDomainSsoPolicyRule(
            "es_campus_domain_sso_device_trust_105",
            "device_trust_sportsleague",
            "INDEX_COVERED_CAMPUSDOMAINSSO",
            "DataScienceClub_CampusDomainSso",
            40,
            1,
            1.15,
            93.6,
            "CampusDomainSso_SportsLeague_device_trust_Evt105"
        ));
        return entries;
    }

    public double computeCampusDomainSsoEduDomainVerifySlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CampusDomainSso.edu_domain_verify");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeCampusDomainSsoSamlGroupMapSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CampusDomainSso.saml_group_map");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeCampusDomainSsoAlumniGraceTtlSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CampusDomainSso.alumni_grace_ttl");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeCampusDomainSsoMfaStepupOtpSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CampusDomainSso.mfa_stepup_otp");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeCampusDomainSsoDeviceTrustSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CampusDomainSso.device_trust");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
