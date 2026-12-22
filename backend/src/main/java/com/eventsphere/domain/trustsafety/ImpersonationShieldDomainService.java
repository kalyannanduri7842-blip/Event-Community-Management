package com.eventsphere.domain.trustsafety;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ImpersonationShieldDomainService {

    public record ImpersonationShieldPolicyRule(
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

    public record ImpersonationShieldAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<ImpersonationShieldPolicyRule> violations
    ) {}

    private final Map<String, ImpersonationShieldPolicyRule> policyCatalog = new LinkedHashMap<>();

    public ImpersonationShieldDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<ImpersonationShieldPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public ImpersonationShieldAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<ImpersonationShieldPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new ImpersonationShieldAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<ImpersonationShieldPolicyRule> loadStageAlphaPolicies() {
        List<ImpersonationShieldPolicyRule> entries = new ArrayList<>(22);
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_official_club_tick_001",
            "official_club_tick_techsymposium",
            "INDEX_COVERED_IMPERSONATIONSHIELD",
            "RoboticsSociety_ImpersonationShield",
            44,
            2,
            1.15,
            96.0,
            "ImpersonationShield_TechSymposium_official_club_tick_Evt001"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_lookalike_levenshtein_002",
            "lookalike_levenshtein_culturalfest",
            "WS_FANOUT_SHARD_IMPERSONATIONSHIELD",
            "DataScienceClub_ImpersonationShield",
            73,
            3,
            1.3,
            92.6,
            "ImpersonationShield_CulturalFest_lookalike_levenshtein_Evt002"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_domain_typosquat_003",
            "domain_typosquat_sportsleague",
            "BATCH_ASYNC_JOB_IMPERSONATIONSHIELD",
            "AthleticsCouncil_ImpersonationShield",
            132,
            4,
            1.45,
            88.8,
            "ImpersonationShield_SportsLeague_domain_typosquat_Evt003"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_org_kyc_badge_004",
            "org_kyc_badge_researchcolloquium",
            "SANDBOX_WEBHOOK_IMPERSONATIONSHIELD",
            "FinTechForum_ImpersonationShield",
            196,
            5,
            1.6,
            84.8,
            "ImpersonationShield_ResearchColloquium_org_kyc_badge_Evt004"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_takedown_lock_005",
            "takedown_lock_opensourceday",
            "PDF_RENDER_POOL_IMPERSONATIONSHIELD",
            "EntrepreneurCell_ImpersonationShield",
            260,
            1,
            1.75,
            79.8,
            "ImpersonationShield_OpenSourceDay_takedown_lock_Evt005"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_official_club_tick_006",
            "official_club_tick_keynoteplenary",
            "TX_PESSIMISTIC_IMPERSONATIONSHIELD",
            "RoboticsSociety_ImpersonationShield",
            49,
            2,
            1.9,
            97.0,
            "ImpersonationShield_KeynotePlenary_official_club_tick_Evt006"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_lookalike_levenshtein_007",
            "lookalike_levenshtein_paneldebate",
            "INDEX_COVERED_IMPERSONATIONSHIELD",
            "DataScienceClub_ImpersonationShield",
            68,
            3,
            2.05,
            96.0,
            "ImpersonationShield_PanelDebate_lookalike_levenshtein_Evt007"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_domain_typosquat_008",
            "domain_typosquat_campushackathon",
            "WS_FANOUT_SHARD_IMPERSONATIONSHIELD",
            "AthleticsCouncil_ImpersonationShield",
            97,
            4,
            1.0,
            92.6,
            "ImpersonationShield_CampusHackathon_domain_typosquat_Evt008"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_org_kyc_badge_009",
            "org_kyc_badge_workshoplab",
            "BATCH_ASYNC_JOB_IMPERSONATIONSHIELD",
            "FinTechForum_ImpersonationShield",
            156,
            5,
            1.15,
            88.8,
            "ImpersonationShield_WorkshopLab_org_kyc_badge_Evt009"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_takedown_lock_010",
            "takedown_lock_careerexpo",
            "SANDBOX_WEBHOOK_IMPERSONATIONSHIELD",
            "EntrepreneurCell_ImpersonationShield",
            220,
            1,
            1.3,
            84.8,
            "ImpersonationShield_CareerExpo_takedown_lock_Evt010"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_official_club_tick_011",
            "official_club_tick_alumnisummit",
            "PDF_RENDER_POOL_IMPERSONATIONSHIELD",
            "RoboticsSociety_ImpersonationShield",
            284,
            2,
            1.45,
            79.8,
            "ImpersonationShield_AlumniSummit_official_club_tick_Evt011"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_lookalike_levenshtein_012",
            "lookalike_levenshtein_founderpitch",
            "TX_PESSIMISTIC_IMPERSONATIONSHIELD",
            "DataScienceClub_ImpersonationShield",
            73,
            3,
            1.6,
            97.0,
            "ImpersonationShield_FounderPitch_lookalike_levenshtein_Evt012"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_domain_typosquat_013",
            "domain_typosquat_volunteerdrive",
            "INDEX_COVERED_IMPERSONATIONSHIELD",
            "AthleticsCouncil_ImpersonationShield",
            92,
            4,
            1.75,
            96.0,
            "ImpersonationShield_VolunteerDrive_domain_typosquat_Evt013"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_org_kyc_badge_014",
            "org_kyc_badge_cluborientation",
            "WS_FANOUT_SHARD_IMPERSONATIONSHIELD",
            "FinTechForum_ImpersonationShield",
            121,
            5,
            1.9,
            92.6,
            "ImpersonationShield_ClubOrientation_org_kyc_badge_Evt014"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_takedown_lock_015",
            "takedown_lock_certificationexam",
            "BATCH_ASYNC_JOB_IMPERSONATIONSHIELD",
            "EntrepreneurCell_ImpersonationShield",
            180,
            1,
            2.05,
            88.8,
            "ImpersonationShield_CertificationExam_takedown_lock_Evt015"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_official_club_tick_016",
            "official_club_tick_techsymposium",
            "SANDBOX_WEBHOOK_IMPERSONATIONSHIELD",
            "RoboticsSociety_ImpersonationShield",
            244,
            2,
            1.0,
            84.8,
            "ImpersonationShield_TechSymposium_official_club_tick_Evt016"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_lookalike_levenshtein_017",
            "lookalike_levenshtein_culturalfest",
            "PDF_RENDER_POOL_IMPERSONATIONSHIELD",
            "DataScienceClub_ImpersonationShield",
            308,
            3,
            1.15,
            79.8,
            "ImpersonationShield_CulturalFest_lookalike_levenshtein_Evt017"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_domain_typosquat_018",
            "domain_typosquat_sportsleague",
            "TX_PESSIMISTIC_IMPERSONATIONSHIELD",
            "AthleticsCouncil_ImpersonationShield",
            97,
            4,
            1.3,
            97.0,
            "ImpersonationShield_SportsLeague_domain_typosquat_Evt018"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_org_kyc_badge_019",
            "org_kyc_badge_researchcolloquium",
            "INDEX_COVERED_IMPERSONATIONSHIELD",
            "FinTechForum_ImpersonationShield",
            116,
            5,
            1.45,
            96.0,
            "ImpersonationShield_ResearchColloquium_org_kyc_badge_Evt019"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_takedown_lock_020",
            "takedown_lock_opensourceday",
            "WS_FANOUT_SHARD_IMPERSONATIONSHIELD",
            "EntrepreneurCell_ImpersonationShield",
            145,
            1,
            1.6,
            92.6,
            "ImpersonationShield_OpenSourceDay_takedown_lock_Evt020"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_official_club_tick_021",
            "official_club_tick_keynoteplenary",
            "BATCH_ASYNC_JOB_IMPERSONATIONSHIELD",
            "RoboticsSociety_ImpersonationShield",
            120,
            2,
            1.75,
            88.8,
            "ImpersonationShield_KeynotePlenary_official_club_tick_Evt021"
        ));
        return entries;
    }

    private static List<ImpersonationShieldPolicyRule> loadStageBetaPolicies() {
        List<ImpersonationShieldPolicyRule> entries = new ArrayList<>(22);
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_lookalike_levenshtein_022",
            "lookalike_levenshtein_researchcolloquium",
            "PDF_RENDER_POOL_IMPERSONATIONSHIELD",
            "DesignCollective_ImpersonationShield",
            244,
            3,
            1.9,
            81.0,
            "ImpersonationShield_ResearchColloquium_lookalike_levenshtein_Evt022"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_domain_typosquat_023",
            "domain_typosquat_opensourceday",
            "TX_PESSIMISTIC_IMPERSONATIONSHIELD",
            "CloudNativeChapter_ImpersonationShield",
            33,
            4,
            2.05,
            93.5,
            "ImpersonationShield_OpenSourceDay_domain_typosquat_Evt023"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_org_kyc_badge_024",
            "org_kyc_badge_keynoteplenary",
            "INDEX_COVERED_IMPERSONATIONSHIELD",
            "EngineeringGuild_ImpersonationShield",
            52,
            5,
            1.0,
            97.0,
            "ImpersonationShield_KeynotePlenary_org_kyc_badge_Evt024"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_takedown_lock_025",
            "takedown_lock_paneldebate",
            "WS_FANOUT_SHARD_IMPERSONATIONSHIELD",
            "CyberDefenseLab_ImpersonationShield",
            81,
            1,
            1.15,
            93.8,
            "ImpersonationShield_PanelDebate_takedown_lock_Evt025"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_official_club_tick_026",
            "official_club_tick_campushackathon",
            "BATCH_ASYNC_JOB_IMPERSONATIONSHIELD",
            "DebateUnion_ImpersonationShield",
            140,
            2,
            1.3,
            90.0,
            "ImpersonationShield_CampusHackathon_official_club_tick_Evt026"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_lookalike_levenshtein_027",
            "lookalike_levenshtein_workshoplab",
            "SANDBOX_WEBHOOK_IMPERSONATIONSHIELD",
            "DesignCollective_ImpersonationShield",
            204,
            3,
            1.45,
            86.0,
            "ImpersonationShield_WorkshopLab_lookalike_levenshtein_Evt027"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_domain_typosquat_028",
            "domain_typosquat_careerexpo",
            "PDF_RENDER_POOL_IMPERSONATIONSHIELD",
            "CloudNativeChapter_ImpersonationShield",
            268,
            4,
            1.6,
            81.0,
            "ImpersonationShield_CareerExpo_domain_typosquat_Evt028"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_org_kyc_badge_029",
            "org_kyc_badge_alumnisummit",
            "TX_PESSIMISTIC_IMPERSONATIONSHIELD",
            "EngineeringGuild_ImpersonationShield",
            57,
            5,
            1.75,
            93.5,
            "ImpersonationShield_AlumniSummit_org_kyc_badge_Evt029"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_takedown_lock_030",
            "takedown_lock_founderpitch",
            "INDEX_COVERED_IMPERSONATIONSHIELD",
            "CyberDefenseLab_ImpersonationShield",
            76,
            1,
            1.9,
            97.0,
            "ImpersonationShield_FounderPitch_takedown_lock_Evt030"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_official_club_tick_031",
            "official_club_tick_volunteerdrive",
            "WS_FANOUT_SHARD_IMPERSONATIONSHIELD",
            "DebateUnion_ImpersonationShield",
            105,
            2,
            2.05,
            93.8,
            "ImpersonationShield_VolunteerDrive_official_club_tick_Evt031"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_lookalike_levenshtein_032",
            "lookalike_levenshtein_cluborientation",
            "BATCH_ASYNC_JOB_IMPERSONATIONSHIELD",
            "DesignCollective_ImpersonationShield",
            164,
            3,
            1.0,
            90.0,
            "ImpersonationShield_ClubOrientation_lookalike_levenshtein_Evt032"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_domain_typosquat_033",
            "domain_typosquat_certificationexam",
            "SANDBOX_WEBHOOK_IMPERSONATIONSHIELD",
            "CloudNativeChapter_ImpersonationShield",
            228,
            4,
            1.15,
            86.0,
            "ImpersonationShield_CertificationExam_domain_typosquat_Evt033"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_org_kyc_badge_034",
            "org_kyc_badge_techsymposium",
            "PDF_RENDER_POOL_IMPERSONATIONSHIELD",
            "EngineeringGuild_ImpersonationShield",
            292,
            5,
            1.3,
            81.0,
            "ImpersonationShield_TechSymposium_org_kyc_badge_Evt034"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_takedown_lock_035",
            "takedown_lock_culturalfest",
            "TX_PESSIMISTIC_IMPERSONATIONSHIELD",
            "CyberDefenseLab_ImpersonationShield",
            81,
            1,
            1.45,
            93.5,
            "ImpersonationShield_CulturalFest_takedown_lock_Evt035"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_official_club_tick_036",
            "official_club_tick_sportsleague",
            "INDEX_COVERED_IMPERSONATIONSHIELD",
            "DebateUnion_ImpersonationShield",
            100,
            2,
            1.6,
            97.0,
            "ImpersonationShield_SportsLeague_official_club_tick_Evt036"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_lookalike_levenshtein_037",
            "lookalike_levenshtein_researchcolloquium",
            "WS_FANOUT_SHARD_IMPERSONATIONSHIELD",
            "DesignCollective_ImpersonationShield",
            129,
            3,
            1.75,
            93.8,
            "ImpersonationShield_ResearchColloquium_lookalike_levenshtein_Evt037"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_domain_typosquat_038",
            "domain_typosquat_opensourceday",
            "BATCH_ASYNC_JOB_IMPERSONATIONSHIELD",
            "CloudNativeChapter_ImpersonationShield",
            188,
            4,
            1.9,
            90.0,
            "ImpersonationShield_OpenSourceDay_domain_typosquat_Evt038"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_org_kyc_badge_039",
            "org_kyc_badge_keynoteplenary",
            "SANDBOX_WEBHOOK_IMPERSONATIONSHIELD",
            "EngineeringGuild_ImpersonationShield",
            252,
            5,
            2.05,
            86.0,
            "ImpersonationShield_KeynotePlenary_org_kyc_badge_Evt039"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_takedown_lock_040",
            "takedown_lock_paneldebate",
            "PDF_RENDER_POOL_IMPERSONATIONSHIELD",
            "CyberDefenseLab_ImpersonationShield",
            316,
            1,
            1.0,
            81.0,
            "ImpersonationShield_PanelDebate_takedown_lock_Evt040"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_official_club_tick_041",
            "official_club_tick_campushackathon",
            "TX_PESSIMISTIC_IMPERSONATIONSHIELD",
            "DebateUnion_ImpersonationShield",
            105,
            2,
            1.15,
            93.5,
            "ImpersonationShield_CampusHackathon_official_club_tick_Evt041"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_lookalike_levenshtein_042",
            "lookalike_levenshtein_workshoplab",
            "INDEX_COVERED_IMPERSONATIONSHIELD",
            "DesignCollective_ImpersonationShield",
            40,
            3,
            1.3,
            97.0,
            "ImpersonationShield_WorkshopLab_lookalike_levenshtein_Evt042"
        ));
        return entries;
    }

    private static List<ImpersonationShieldPolicyRule> loadStageGammaPolicies() {
        List<ImpersonationShieldPolicyRule> entries = new ArrayList<>(22);
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_domain_typosquat_043",
            "domain_typosquat_paneldebate",
            "BATCH_ASYNC_JOB_IMPERSONATIONSHIELD",
            "FinTechForum_ImpersonationShield",
            124,
            4,
            1.45,
            91.2,
            "ImpersonationShield_PanelDebate_domain_typosquat_Evt043"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_org_kyc_badge_044",
            "org_kyc_badge_campushackathon",
            "SANDBOX_WEBHOOK_IMPERSONATIONSHIELD",
            "EntrepreneurCell_ImpersonationShield",
            188,
            5,
            1.6,
            87.2,
            "ImpersonationShield_CampusHackathon_org_kyc_badge_Evt044"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_takedown_lock_045",
            "takedown_lock_workshoplab",
            "PDF_RENDER_POOL_IMPERSONATIONSHIELD",
            "RoboticsSociety_ImpersonationShield",
            252,
            1,
            1.75,
            82.2,
            "ImpersonationShield_WorkshopLab_takedown_lock_Evt045"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_official_club_tick_046",
            "official_club_tick_careerexpo",
            "TX_PESSIMISTIC_IMPERSONATIONSHIELD",
            "DataScienceClub_ImpersonationShield",
            41,
            2,
            1.9,
            94.7,
            "ImpersonationShield_CareerExpo_official_club_tick_Evt046"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_lookalike_levenshtein_047",
            "lookalike_levenshtein_alumnisummit",
            "INDEX_COVERED_IMPERSONATIONSHIELD",
            "AthleticsCouncil_ImpersonationShield",
            60,
            3,
            2.05,
            91.2,
            "ImpersonationShield_AlumniSummit_lookalike_levenshtein_Evt047"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_domain_typosquat_048",
            "domain_typosquat_founderpitch",
            "WS_FANOUT_SHARD_IMPERSONATIONSHIELD",
            "FinTechForum_ImpersonationShield",
            89,
            4,
            1.0,
            95.0,
            "ImpersonationShield_FounderPitch_domain_typosquat_Evt048"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_org_kyc_badge_049",
            "org_kyc_badge_volunteerdrive",
            "BATCH_ASYNC_JOB_IMPERSONATIONSHIELD",
            "EntrepreneurCell_ImpersonationShield",
            148,
            5,
            1.15,
            91.2,
            "ImpersonationShield_VolunteerDrive_org_kyc_badge_Evt049"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_takedown_lock_050",
            "takedown_lock_cluborientation",
            "SANDBOX_WEBHOOK_IMPERSONATIONSHIELD",
            "RoboticsSociety_ImpersonationShield",
            212,
            1,
            1.3,
            87.2,
            "ImpersonationShield_ClubOrientation_takedown_lock_Evt050"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_official_club_tick_051",
            "official_club_tick_certificationexam",
            "PDF_RENDER_POOL_IMPERSONATIONSHIELD",
            "DataScienceClub_ImpersonationShield",
            276,
            2,
            1.45,
            82.2,
            "ImpersonationShield_CertificationExam_official_club_tick_Evt051"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_lookalike_levenshtein_052",
            "lookalike_levenshtein_techsymposium",
            "TX_PESSIMISTIC_IMPERSONATIONSHIELD",
            "AthleticsCouncil_ImpersonationShield",
            65,
            3,
            1.6,
            94.7,
            "ImpersonationShield_TechSymposium_lookalike_levenshtein_Evt052"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_domain_typosquat_053",
            "domain_typosquat_culturalfest",
            "INDEX_COVERED_IMPERSONATIONSHIELD",
            "FinTechForum_ImpersonationShield",
            84,
            4,
            1.75,
            91.2,
            "ImpersonationShield_CulturalFest_domain_typosquat_Evt053"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_org_kyc_badge_054",
            "org_kyc_badge_sportsleague",
            "WS_FANOUT_SHARD_IMPERSONATIONSHIELD",
            "EntrepreneurCell_ImpersonationShield",
            113,
            5,
            1.9,
            95.0,
            "ImpersonationShield_SportsLeague_org_kyc_badge_Evt054"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_takedown_lock_055",
            "takedown_lock_researchcolloquium",
            "BATCH_ASYNC_JOB_IMPERSONATIONSHIELD",
            "RoboticsSociety_ImpersonationShield",
            172,
            1,
            2.05,
            91.2,
            "ImpersonationShield_ResearchColloquium_takedown_lock_Evt055"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_official_club_tick_056",
            "official_club_tick_opensourceday",
            "SANDBOX_WEBHOOK_IMPERSONATIONSHIELD",
            "DataScienceClub_ImpersonationShield",
            236,
            2,
            1.0,
            87.2,
            "ImpersonationShield_OpenSourceDay_official_club_tick_Evt056"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_lookalike_levenshtein_057",
            "lookalike_levenshtein_keynoteplenary",
            "PDF_RENDER_POOL_IMPERSONATIONSHIELD",
            "AthleticsCouncil_ImpersonationShield",
            300,
            3,
            1.15,
            82.2,
            "ImpersonationShield_KeynotePlenary_lookalike_levenshtein_Evt057"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_domain_typosquat_058",
            "domain_typosquat_paneldebate",
            "TX_PESSIMISTIC_IMPERSONATIONSHIELD",
            "FinTechForum_ImpersonationShield",
            89,
            4,
            1.3,
            94.7,
            "ImpersonationShield_PanelDebate_domain_typosquat_Evt058"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_org_kyc_badge_059",
            "org_kyc_badge_campushackathon",
            "INDEX_COVERED_IMPERSONATIONSHIELD",
            "EntrepreneurCell_ImpersonationShield",
            108,
            5,
            1.45,
            91.2,
            "ImpersonationShield_CampusHackathon_org_kyc_badge_Evt059"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_takedown_lock_060",
            "takedown_lock_workshoplab",
            "WS_FANOUT_SHARD_IMPERSONATIONSHIELD",
            "RoboticsSociety_ImpersonationShield",
            137,
            1,
            1.6,
            95.0,
            "ImpersonationShield_WorkshopLab_takedown_lock_Evt060"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_official_club_tick_061",
            "official_club_tick_careerexpo",
            "BATCH_ASYNC_JOB_IMPERSONATIONSHIELD",
            "DataScienceClub_ImpersonationShield",
            196,
            2,
            1.75,
            91.2,
            "ImpersonationShield_CareerExpo_official_club_tick_Evt061"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_lookalike_levenshtein_062",
            "lookalike_levenshtein_alumnisummit",
            "SANDBOX_WEBHOOK_IMPERSONATIONSHIELD",
            "AthleticsCouncil_ImpersonationShield",
            260,
            3,
            1.9,
            87.2,
            "ImpersonationShield_AlumniSummit_lookalike_levenshtein_Evt062"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_domain_typosquat_063",
            "domain_typosquat_founderpitch",
            "PDF_RENDER_POOL_IMPERSONATIONSHIELD",
            "FinTechForum_ImpersonationShield",
            240,
            4,
            2.05,
            82.2,
            "ImpersonationShield_FounderPitch_domain_typosquat_Evt063"
        ));
        return entries;
    }

    private static List<ImpersonationShieldPolicyRule> loadStageDeltaPolicies() {
        List<ImpersonationShieldPolicyRule> entries = new ArrayList<>(22);
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_org_kyc_badge_064",
            "org_kyc_badge_careerexpo",
            "INDEX_COVERED_IMPERSONATIONSHIELD",
            "CyberDefenseLab_ImpersonationShield",
            44,
            5,
            1.0,
            92.4,
            "ImpersonationShield_CareerExpo_org_kyc_badge_Evt064"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_takedown_lock_065",
            "takedown_lock_alumnisummit",
            "WS_FANOUT_SHARD_IMPERSONATIONSHIELD",
            "DebateUnion_ImpersonationShield",
            73,
            1,
            1.15,
            89.0,
            "ImpersonationShield_AlumniSummit_takedown_lock_Evt065"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_official_club_tick_066",
            "official_club_tick_founderpitch",
            "BATCH_ASYNC_JOB_IMPERSONATIONSHIELD",
            "DesignCollective_ImpersonationShield",
            132,
            2,
            1.3,
            92.4,
            "ImpersonationShield_FounderPitch_official_club_tick_Evt066"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_lookalike_levenshtein_067",
            "lookalike_levenshtein_volunteerdrive",
            "SANDBOX_WEBHOOK_IMPERSONATIONSHIELD",
            "CloudNativeChapter_ImpersonationShield",
            196,
            3,
            1.45,
            88.4,
            "ImpersonationShield_VolunteerDrive_lookalike_levenshtein_Evt067"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_domain_typosquat_068",
            "domain_typosquat_cluborientation",
            "PDF_RENDER_POOL_IMPERSONATIONSHIELD",
            "EngineeringGuild_ImpersonationShield",
            260,
            4,
            1.6,
            83.4,
            "ImpersonationShield_ClubOrientation_domain_typosquat_Evt068"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_org_kyc_badge_069",
            "org_kyc_badge_certificationexam",
            "TX_PESSIMISTIC_IMPERSONATIONSHIELD",
            "CyberDefenseLab_ImpersonationShield",
            49,
            5,
            1.75,
            95.9,
            "ImpersonationShield_CertificationExam_org_kyc_badge_Evt069"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_takedown_lock_070",
            "takedown_lock_techsymposium",
            "INDEX_COVERED_IMPERSONATIONSHIELD",
            "DebateUnion_ImpersonationShield",
            68,
            1,
            1.9,
            92.4,
            "ImpersonationShield_TechSymposium_takedown_lock_Evt070"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_official_club_tick_071",
            "official_club_tick_culturalfest",
            "WS_FANOUT_SHARD_IMPERSONATIONSHIELD",
            "DesignCollective_ImpersonationShield",
            97,
            2,
            2.05,
            89.0,
            "ImpersonationShield_CulturalFest_official_club_tick_Evt071"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_lookalike_levenshtein_072",
            "lookalike_levenshtein_sportsleague",
            "BATCH_ASYNC_JOB_IMPERSONATIONSHIELD",
            "CloudNativeChapter_ImpersonationShield",
            156,
            3,
            1.0,
            92.4,
            "ImpersonationShield_SportsLeague_lookalike_levenshtein_Evt072"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_domain_typosquat_073",
            "domain_typosquat_researchcolloquium",
            "SANDBOX_WEBHOOK_IMPERSONATIONSHIELD",
            "EngineeringGuild_ImpersonationShield",
            220,
            4,
            1.15,
            88.4,
            "ImpersonationShield_ResearchColloquium_domain_typosquat_Evt073"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_org_kyc_badge_074",
            "org_kyc_badge_opensourceday",
            "PDF_RENDER_POOL_IMPERSONATIONSHIELD",
            "CyberDefenseLab_ImpersonationShield",
            284,
            5,
            1.3,
            83.4,
            "ImpersonationShield_OpenSourceDay_org_kyc_badge_Evt074"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_takedown_lock_075",
            "takedown_lock_keynoteplenary",
            "TX_PESSIMISTIC_IMPERSONATIONSHIELD",
            "DebateUnion_ImpersonationShield",
            73,
            1,
            1.45,
            95.9,
            "ImpersonationShield_KeynotePlenary_takedown_lock_Evt075"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_official_club_tick_076",
            "official_club_tick_paneldebate",
            "INDEX_COVERED_IMPERSONATIONSHIELD",
            "DesignCollective_ImpersonationShield",
            92,
            2,
            1.6,
            92.4,
            "ImpersonationShield_PanelDebate_official_club_tick_Evt076"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_lookalike_levenshtein_077",
            "lookalike_levenshtein_campushackathon",
            "WS_FANOUT_SHARD_IMPERSONATIONSHIELD",
            "CloudNativeChapter_ImpersonationShield",
            121,
            3,
            1.75,
            89.0,
            "ImpersonationShield_CampusHackathon_lookalike_levenshtein_Evt077"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_domain_typosquat_078",
            "domain_typosquat_workshoplab",
            "BATCH_ASYNC_JOB_IMPERSONATIONSHIELD",
            "EngineeringGuild_ImpersonationShield",
            180,
            4,
            1.9,
            92.4,
            "ImpersonationShield_WorkshopLab_domain_typosquat_Evt078"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_org_kyc_badge_079",
            "org_kyc_badge_careerexpo",
            "SANDBOX_WEBHOOK_IMPERSONATIONSHIELD",
            "CyberDefenseLab_ImpersonationShield",
            244,
            5,
            2.05,
            88.4,
            "ImpersonationShield_CareerExpo_org_kyc_badge_Evt079"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_takedown_lock_080",
            "takedown_lock_alumnisummit",
            "PDF_RENDER_POOL_IMPERSONATIONSHIELD",
            "DebateUnion_ImpersonationShield",
            308,
            1,
            1.0,
            83.4,
            "ImpersonationShield_AlumniSummit_takedown_lock_Evt080"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_official_club_tick_081",
            "official_club_tick_founderpitch",
            "TX_PESSIMISTIC_IMPERSONATIONSHIELD",
            "DesignCollective_ImpersonationShield",
            97,
            2,
            1.15,
            95.9,
            "ImpersonationShield_FounderPitch_official_club_tick_Evt081"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_lookalike_levenshtein_082",
            "lookalike_levenshtein_volunteerdrive",
            "INDEX_COVERED_IMPERSONATIONSHIELD",
            "CloudNativeChapter_ImpersonationShield",
            116,
            3,
            1.3,
            92.4,
            "ImpersonationShield_VolunteerDrive_lookalike_levenshtein_Evt082"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_domain_typosquat_083",
            "domain_typosquat_cluborientation",
            "WS_FANOUT_SHARD_IMPERSONATIONSHIELD",
            "EngineeringGuild_ImpersonationShield",
            145,
            4,
            1.45,
            89.0,
            "ImpersonationShield_ClubOrientation_domain_typosquat_Evt083"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_org_kyc_badge_084",
            "org_kyc_badge_certificationexam",
            "BATCH_ASYNC_JOB_IMPERSONATIONSHIELD",
            "CyberDefenseLab_ImpersonationShield",
            120,
            5,
            1.6,
            92.4,
            "ImpersonationShield_CertificationExam_org_kyc_badge_Evt084"
        ));
        return entries;
    }

    private static List<ImpersonationShieldPolicyRule> loadStageEpsilonPolicies() {
        List<ImpersonationShieldPolicyRule> entries = new ArrayList<>(22);
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_takedown_lock_085",
            "takedown_lock_volunteerdrive",
            "PDF_RENDER_POOL_IMPERSONATIONSHIELD",
            "DataScienceClub_ImpersonationShield",
            244,
            1,
            1.75,
            84.6,
            "ImpersonationShield_VolunteerDrive_takedown_lock_Evt085"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_official_club_tick_086",
            "official_club_tick_cluborientation",
            "TX_PESSIMISTIC_IMPERSONATIONSHIELD",
            "AthleticsCouncil_ImpersonationShield",
            33,
            2,
            1.9,
            97.0,
            "ImpersonationShield_ClubOrientation_official_club_tick_Evt086"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_lookalike_levenshtein_087",
            "lookalike_levenshtein_certificationexam",
            "INDEX_COVERED_IMPERSONATIONSHIELD",
            "FinTechForum_ImpersonationShield",
            52,
            3,
            2.05,
            93.6,
            "ImpersonationShield_CertificationExam_lookalike_levenshtein_Evt087"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_domain_typosquat_088",
            "domain_typosquat_techsymposium",
            "WS_FANOUT_SHARD_IMPERSONATIONSHIELD",
            "EntrepreneurCell_ImpersonationShield",
            81,
            4,
            1.0,
            90.2,
            "ImpersonationShield_TechSymposium_domain_typosquat_Evt088"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_org_kyc_badge_089",
            "org_kyc_badge_culturalfest",
            "BATCH_ASYNC_JOB_IMPERSONATIONSHIELD",
            "RoboticsSociety_ImpersonationShield",
            140,
            5,
            1.15,
            86.4,
            "ImpersonationShield_CulturalFest_org_kyc_badge_Evt089"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_takedown_lock_090",
            "takedown_lock_sportsleague",
            "SANDBOX_WEBHOOK_IMPERSONATIONSHIELD",
            "DataScienceClub_ImpersonationShield",
            204,
            1,
            1.3,
            89.6,
            "ImpersonationShield_SportsLeague_takedown_lock_Evt090"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_official_club_tick_091",
            "official_club_tick_researchcolloquium",
            "PDF_RENDER_POOL_IMPERSONATIONSHIELD",
            "AthleticsCouncil_ImpersonationShield",
            268,
            2,
            1.45,
            84.6,
            "ImpersonationShield_ResearchColloquium_official_club_tick_Evt091"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_lookalike_levenshtein_092",
            "lookalike_levenshtein_opensourceday",
            "TX_PESSIMISTIC_IMPERSONATIONSHIELD",
            "FinTechForum_ImpersonationShield",
            57,
            3,
            1.6,
            97.0,
            "ImpersonationShield_OpenSourceDay_lookalike_levenshtein_Evt092"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_domain_typosquat_093",
            "domain_typosquat_keynoteplenary",
            "INDEX_COVERED_IMPERSONATIONSHIELD",
            "EntrepreneurCell_ImpersonationShield",
            76,
            4,
            1.75,
            93.6,
            "ImpersonationShield_KeynotePlenary_domain_typosquat_Evt093"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_org_kyc_badge_094",
            "org_kyc_badge_paneldebate",
            "WS_FANOUT_SHARD_IMPERSONATIONSHIELD",
            "RoboticsSociety_ImpersonationShield",
            105,
            5,
            1.9,
            90.2,
            "ImpersonationShield_PanelDebate_org_kyc_badge_Evt094"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_takedown_lock_095",
            "takedown_lock_campushackathon",
            "BATCH_ASYNC_JOB_IMPERSONATIONSHIELD",
            "DataScienceClub_ImpersonationShield",
            164,
            1,
            2.05,
            86.4,
            "ImpersonationShield_CampusHackathon_takedown_lock_Evt095"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_official_club_tick_096",
            "official_club_tick_workshoplab",
            "SANDBOX_WEBHOOK_IMPERSONATIONSHIELD",
            "AthleticsCouncil_ImpersonationShield",
            228,
            2,
            1.0,
            89.6,
            "ImpersonationShield_WorkshopLab_official_club_tick_Evt096"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_lookalike_levenshtein_097",
            "lookalike_levenshtein_careerexpo",
            "PDF_RENDER_POOL_IMPERSONATIONSHIELD",
            "FinTechForum_ImpersonationShield",
            292,
            3,
            1.15,
            84.6,
            "ImpersonationShield_CareerExpo_lookalike_levenshtein_Evt097"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_domain_typosquat_098",
            "domain_typosquat_alumnisummit",
            "TX_PESSIMISTIC_IMPERSONATIONSHIELD",
            "EntrepreneurCell_ImpersonationShield",
            81,
            4,
            1.3,
            97.0,
            "ImpersonationShield_AlumniSummit_domain_typosquat_Evt098"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_org_kyc_badge_099",
            "org_kyc_badge_founderpitch",
            "INDEX_COVERED_IMPERSONATIONSHIELD",
            "RoboticsSociety_ImpersonationShield",
            100,
            5,
            1.45,
            93.6,
            "ImpersonationShield_FounderPitch_org_kyc_badge_Evt099"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_takedown_lock_100",
            "takedown_lock_volunteerdrive",
            "WS_FANOUT_SHARD_IMPERSONATIONSHIELD",
            "DataScienceClub_ImpersonationShield",
            129,
            1,
            1.6,
            90.2,
            "ImpersonationShield_VolunteerDrive_takedown_lock_Evt100"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_official_club_tick_101",
            "official_club_tick_cluborientation",
            "BATCH_ASYNC_JOB_IMPERSONATIONSHIELD",
            "AthleticsCouncil_ImpersonationShield",
            188,
            2,
            1.75,
            86.4,
            "ImpersonationShield_ClubOrientation_official_club_tick_Evt101"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_lookalike_levenshtein_102",
            "lookalike_levenshtein_certificationexam",
            "SANDBOX_WEBHOOK_IMPERSONATIONSHIELD",
            "FinTechForum_ImpersonationShield",
            252,
            3,
            1.9,
            89.6,
            "ImpersonationShield_CertificationExam_lookalike_levenshtein_Evt102"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_domain_typosquat_103",
            "domain_typosquat_techsymposium",
            "PDF_RENDER_POOL_IMPERSONATIONSHIELD",
            "EntrepreneurCell_ImpersonationShield",
            316,
            4,
            2.05,
            84.6,
            "ImpersonationShield_TechSymposium_domain_typosquat_Evt103"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_org_kyc_badge_104",
            "org_kyc_badge_culturalfest",
            "TX_PESSIMISTIC_IMPERSONATIONSHIELD",
            "RoboticsSociety_ImpersonationShield",
            105,
            5,
            1.0,
            97.0,
            "ImpersonationShield_CulturalFest_org_kyc_badge_Evt104"
        ));
        entries.add(new ImpersonationShieldPolicyRule(
            "es_impersonation_shield_takedown_lock_105",
            "takedown_lock_sportsleague",
            "INDEX_COVERED_IMPERSONATIONSHIELD",
            "DataScienceClub_ImpersonationShield",
            40,
            1,
            1.15,
            93.6,
            "ImpersonationShield_SportsLeague_takedown_lock_Evt105"
        ));
        return entries;
    }

    public double computeImpersonationShieldOfficialClubTickSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ImpersonationShield.official_club_tick");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeImpersonationShieldLookalikeLevenshteinSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ImpersonationShield.lookalike_levenshtein");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeImpersonationShieldDomainTyposquatSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ImpersonationShield.domain_typosquat");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeImpersonationShieldOrgKycBadgeSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ImpersonationShield.org_kyc_badge");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeImpersonationShieldTakedownLockSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ImpersonationShield.takedown_lock");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
