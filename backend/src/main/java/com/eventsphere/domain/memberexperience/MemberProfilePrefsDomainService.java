package com.eventsphere.domain.memberexperience;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class MemberProfilePrefsDomainService {

    public record MemberProfilePrefsPolicyRule(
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

    public record MemberProfilePrefsAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<MemberProfilePrefsPolicyRule> violations
    ) {}

    private final Map<String, MemberProfilePrefsPolicyRule> policyCatalog = new LinkedHashMap<>();

    public MemberProfilePrefsDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<MemberProfilePrefsPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public MemberProfilePrefsAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<MemberProfilePrefsPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new MemberProfilePrefsAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<MemberProfilePrefsPolicyRule> loadStageAlphaPolicies() {
        List<MemberProfilePrefsPolicyRule> entries = new ArrayList<>(22);
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_accessibility_need_001",
            "accessibility_need_techsymposium",
            "INDEX_COVERED_MEMBERPROFILEPREFS",
            "RoboticsSociety_MemberProfilePrefs",
            44,
            2,
            1.15,
            96.0,
            "MemberProfilePrefs_TechSymposium_accessibility_need_Evt001"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_dietary_allergens_002",
            "dietary_allergens_culturalfest",
            "WS_FANOUT_SHARD_MEMBERPROFILEPREFS",
            "DataScienceClub_MemberProfilePrefs",
            73,
            3,
            1.3,
            92.6,
            "MemberProfilePrefs_CulturalFest_dietary_allergens_Evt002"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_tshirt_size_norm_003",
            "tshirt_size_norm_sportsleague",
            "BATCH_ASYNC_JOB_MEMBERPROFILEPREFS",
            "AthleticsCouncil_MemberProfilePrefs",
            132,
            4,
            1.45,
            88.8,
            "MemberProfilePrefs_SportsLeague_tshirt_size_norm_Evt003"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_privacy_directory_004",
            "privacy_directory_researchcolloquium",
            "SANDBOX_WEBHOOK_MEMBERPROFILEPREFS",
            "FinTechForum_MemberProfilePrefs",
            196,
            5,
            1.6,
            84.8,
            "MemberProfilePrefs_ResearchColloquium_privacy_directory_Evt004"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_skill_tag_chips_005",
            "skill_tag_chips_opensourceday",
            "PDF_RENDER_POOL_MEMBERPROFILEPREFS",
            "EntrepreneurCell_MemberProfilePrefs",
            260,
            1,
            1.75,
            79.8,
            "MemberProfilePrefs_OpenSourceDay_skill_tag_chips_Evt005"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_accessibility_need_006",
            "accessibility_need_keynoteplenary",
            "TX_PESSIMISTIC_MEMBERPROFILEPREFS",
            "RoboticsSociety_MemberProfilePrefs",
            49,
            2,
            1.9,
            97.0,
            "MemberProfilePrefs_KeynotePlenary_accessibility_need_Evt006"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_dietary_allergens_007",
            "dietary_allergens_paneldebate",
            "INDEX_COVERED_MEMBERPROFILEPREFS",
            "DataScienceClub_MemberProfilePrefs",
            68,
            3,
            2.05,
            96.0,
            "MemberProfilePrefs_PanelDebate_dietary_allergens_Evt007"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_tshirt_size_norm_008",
            "tshirt_size_norm_campushackathon",
            "WS_FANOUT_SHARD_MEMBERPROFILEPREFS",
            "AthleticsCouncil_MemberProfilePrefs",
            97,
            4,
            1.0,
            92.6,
            "MemberProfilePrefs_CampusHackathon_tshirt_size_norm_Evt008"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_privacy_directory_009",
            "privacy_directory_workshoplab",
            "BATCH_ASYNC_JOB_MEMBERPROFILEPREFS",
            "FinTechForum_MemberProfilePrefs",
            156,
            5,
            1.15,
            88.8,
            "MemberProfilePrefs_WorkshopLab_privacy_directory_Evt009"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_skill_tag_chips_010",
            "skill_tag_chips_careerexpo",
            "SANDBOX_WEBHOOK_MEMBERPROFILEPREFS",
            "EntrepreneurCell_MemberProfilePrefs",
            220,
            1,
            1.3,
            84.8,
            "MemberProfilePrefs_CareerExpo_skill_tag_chips_Evt010"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_accessibility_need_011",
            "accessibility_need_alumnisummit",
            "PDF_RENDER_POOL_MEMBERPROFILEPREFS",
            "RoboticsSociety_MemberProfilePrefs",
            284,
            2,
            1.45,
            79.8,
            "MemberProfilePrefs_AlumniSummit_accessibility_need_Evt011"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_dietary_allergens_012",
            "dietary_allergens_founderpitch",
            "TX_PESSIMISTIC_MEMBERPROFILEPREFS",
            "DataScienceClub_MemberProfilePrefs",
            73,
            3,
            1.6,
            97.0,
            "MemberProfilePrefs_FounderPitch_dietary_allergens_Evt012"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_tshirt_size_norm_013",
            "tshirt_size_norm_volunteerdrive",
            "INDEX_COVERED_MEMBERPROFILEPREFS",
            "AthleticsCouncil_MemberProfilePrefs",
            92,
            4,
            1.75,
            96.0,
            "MemberProfilePrefs_VolunteerDrive_tshirt_size_norm_Evt013"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_privacy_directory_014",
            "privacy_directory_cluborientation",
            "WS_FANOUT_SHARD_MEMBERPROFILEPREFS",
            "FinTechForum_MemberProfilePrefs",
            121,
            5,
            1.9,
            92.6,
            "MemberProfilePrefs_ClubOrientation_privacy_directory_Evt014"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_skill_tag_chips_015",
            "skill_tag_chips_certificationexam",
            "BATCH_ASYNC_JOB_MEMBERPROFILEPREFS",
            "EntrepreneurCell_MemberProfilePrefs",
            180,
            1,
            2.05,
            88.8,
            "MemberProfilePrefs_CertificationExam_skill_tag_chips_Evt015"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_accessibility_need_016",
            "accessibility_need_techsymposium",
            "SANDBOX_WEBHOOK_MEMBERPROFILEPREFS",
            "RoboticsSociety_MemberProfilePrefs",
            244,
            2,
            1.0,
            84.8,
            "MemberProfilePrefs_TechSymposium_accessibility_need_Evt016"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_dietary_allergens_017",
            "dietary_allergens_culturalfest",
            "PDF_RENDER_POOL_MEMBERPROFILEPREFS",
            "DataScienceClub_MemberProfilePrefs",
            308,
            3,
            1.15,
            79.8,
            "MemberProfilePrefs_CulturalFest_dietary_allergens_Evt017"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_tshirt_size_norm_018",
            "tshirt_size_norm_sportsleague",
            "TX_PESSIMISTIC_MEMBERPROFILEPREFS",
            "AthleticsCouncil_MemberProfilePrefs",
            97,
            4,
            1.3,
            97.0,
            "MemberProfilePrefs_SportsLeague_tshirt_size_norm_Evt018"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_privacy_directory_019",
            "privacy_directory_researchcolloquium",
            "INDEX_COVERED_MEMBERPROFILEPREFS",
            "FinTechForum_MemberProfilePrefs",
            116,
            5,
            1.45,
            96.0,
            "MemberProfilePrefs_ResearchColloquium_privacy_directory_Evt019"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_skill_tag_chips_020",
            "skill_tag_chips_opensourceday",
            "WS_FANOUT_SHARD_MEMBERPROFILEPREFS",
            "EntrepreneurCell_MemberProfilePrefs",
            145,
            1,
            1.6,
            92.6,
            "MemberProfilePrefs_OpenSourceDay_skill_tag_chips_Evt020"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_accessibility_need_021",
            "accessibility_need_keynoteplenary",
            "BATCH_ASYNC_JOB_MEMBERPROFILEPREFS",
            "RoboticsSociety_MemberProfilePrefs",
            120,
            2,
            1.75,
            88.8,
            "MemberProfilePrefs_KeynotePlenary_accessibility_need_Evt021"
        ));
        return entries;
    }

    private static List<MemberProfilePrefsPolicyRule> loadStageBetaPolicies() {
        List<MemberProfilePrefsPolicyRule> entries = new ArrayList<>(22);
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_dietary_allergens_022",
            "dietary_allergens_researchcolloquium",
            "PDF_RENDER_POOL_MEMBERPROFILEPREFS",
            "DesignCollective_MemberProfilePrefs",
            244,
            3,
            1.9,
            81.0,
            "MemberProfilePrefs_ResearchColloquium_dietary_allergens_Evt022"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_tshirt_size_norm_023",
            "tshirt_size_norm_opensourceday",
            "TX_PESSIMISTIC_MEMBERPROFILEPREFS",
            "CloudNativeChapter_MemberProfilePrefs",
            33,
            4,
            2.05,
            93.5,
            "MemberProfilePrefs_OpenSourceDay_tshirt_size_norm_Evt023"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_privacy_directory_024",
            "privacy_directory_keynoteplenary",
            "INDEX_COVERED_MEMBERPROFILEPREFS",
            "EngineeringGuild_MemberProfilePrefs",
            52,
            5,
            1.0,
            97.0,
            "MemberProfilePrefs_KeynotePlenary_privacy_directory_Evt024"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_skill_tag_chips_025",
            "skill_tag_chips_paneldebate",
            "WS_FANOUT_SHARD_MEMBERPROFILEPREFS",
            "CyberDefenseLab_MemberProfilePrefs",
            81,
            1,
            1.15,
            93.8,
            "MemberProfilePrefs_PanelDebate_skill_tag_chips_Evt025"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_accessibility_need_026",
            "accessibility_need_campushackathon",
            "BATCH_ASYNC_JOB_MEMBERPROFILEPREFS",
            "DebateUnion_MemberProfilePrefs",
            140,
            2,
            1.3,
            90.0,
            "MemberProfilePrefs_CampusHackathon_accessibility_need_Evt026"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_dietary_allergens_027",
            "dietary_allergens_workshoplab",
            "SANDBOX_WEBHOOK_MEMBERPROFILEPREFS",
            "DesignCollective_MemberProfilePrefs",
            204,
            3,
            1.45,
            86.0,
            "MemberProfilePrefs_WorkshopLab_dietary_allergens_Evt027"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_tshirt_size_norm_028",
            "tshirt_size_norm_careerexpo",
            "PDF_RENDER_POOL_MEMBERPROFILEPREFS",
            "CloudNativeChapter_MemberProfilePrefs",
            268,
            4,
            1.6,
            81.0,
            "MemberProfilePrefs_CareerExpo_tshirt_size_norm_Evt028"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_privacy_directory_029",
            "privacy_directory_alumnisummit",
            "TX_PESSIMISTIC_MEMBERPROFILEPREFS",
            "EngineeringGuild_MemberProfilePrefs",
            57,
            5,
            1.75,
            93.5,
            "MemberProfilePrefs_AlumniSummit_privacy_directory_Evt029"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_skill_tag_chips_030",
            "skill_tag_chips_founderpitch",
            "INDEX_COVERED_MEMBERPROFILEPREFS",
            "CyberDefenseLab_MemberProfilePrefs",
            76,
            1,
            1.9,
            97.0,
            "MemberProfilePrefs_FounderPitch_skill_tag_chips_Evt030"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_accessibility_need_031",
            "accessibility_need_volunteerdrive",
            "WS_FANOUT_SHARD_MEMBERPROFILEPREFS",
            "DebateUnion_MemberProfilePrefs",
            105,
            2,
            2.05,
            93.8,
            "MemberProfilePrefs_VolunteerDrive_accessibility_need_Evt031"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_dietary_allergens_032",
            "dietary_allergens_cluborientation",
            "BATCH_ASYNC_JOB_MEMBERPROFILEPREFS",
            "DesignCollective_MemberProfilePrefs",
            164,
            3,
            1.0,
            90.0,
            "MemberProfilePrefs_ClubOrientation_dietary_allergens_Evt032"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_tshirt_size_norm_033",
            "tshirt_size_norm_certificationexam",
            "SANDBOX_WEBHOOK_MEMBERPROFILEPREFS",
            "CloudNativeChapter_MemberProfilePrefs",
            228,
            4,
            1.15,
            86.0,
            "MemberProfilePrefs_CertificationExam_tshirt_size_norm_Evt033"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_privacy_directory_034",
            "privacy_directory_techsymposium",
            "PDF_RENDER_POOL_MEMBERPROFILEPREFS",
            "EngineeringGuild_MemberProfilePrefs",
            292,
            5,
            1.3,
            81.0,
            "MemberProfilePrefs_TechSymposium_privacy_directory_Evt034"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_skill_tag_chips_035",
            "skill_tag_chips_culturalfest",
            "TX_PESSIMISTIC_MEMBERPROFILEPREFS",
            "CyberDefenseLab_MemberProfilePrefs",
            81,
            1,
            1.45,
            93.5,
            "MemberProfilePrefs_CulturalFest_skill_tag_chips_Evt035"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_accessibility_need_036",
            "accessibility_need_sportsleague",
            "INDEX_COVERED_MEMBERPROFILEPREFS",
            "DebateUnion_MemberProfilePrefs",
            100,
            2,
            1.6,
            97.0,
            "MemberProfilePrefs_SportsLeague_accessibility_need_Evt036"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_dietary_allergens_037",
            "dietary_allergens_researchcolloquium",
            "WS_FANOUT_SHARD_MEMBERPROFILEPREFS",
            "DesignCollective_MemberProfilePrefs",
            129,
            3,
            1.75,
            93.8,
            "MemberProfilePrefs_ResearchColloquium_dietary_allergens_Evt037"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_tshirt_size_norm_038",
            "tshirt_size_norm_opensourceday",
            "BATCH_ASYNC_JOB_MEMBERPROFILEPREFS",
            "CloudNativeChapter_MemberProfilePrefs",
            188,
            4,
            1.9,
            90.0,
            "MemberProfilePrefs_OpenSourceDay_tshirt_size_norm_Evt038"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_privacy_directory_039",
            "privacy_directory_keynoteplenary",
            "SANDBOX_WEBHOOK_MEMBERPROFILEPREFS",
            "EngineeringGuild_MemberProfilePrefs",
            252,
            5,
            2.05,
            86.0,
            "MemberProfilePrefs_KeynotePlenary_privacy_directory_Evt039"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_skill_tag_chips_040",
            "skill_tag_chips_paneldebate",
            "PDF_RENDER_POOL_MEMBERPROFILEPREFS",
            "CyberDefenseLab_MemberProfilePrefs",
            316,
            1,
            1.0,
            81.0,
            "MemberProfilePrefs_PanelDebate_skill_tag_chips_Evt040"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_accessibility_need_041",
            "accessibility_need_campushackathon",
            "TX_PESSIMISTIC_MEMBERPROFILEPREFS",
            "DebateUnion_MemberProfilePrefs",
            105,
            2,
            1.15,
            93.5,
            "MemberProfilePrefs_CampusHackathon_accessibility_need_Evt041"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_dietary_allergens_042",
            "dietary_allergens_workshoplab",
            "INDEX_COVERED_MEMBERPROFILEPREFS",
            "DesignCollective_MemberProfilePrefs",
            40,
            3,
            1.3,
            97.0,
            "MemberProfilePrefs_WorkshopLab_dietary_allergens_Evt042"
        ));
        return entries;
    }

    private static List<MemberProfilePrefsPolicyRule> loadStageGammaPolicies() {
        List<MemberProfilePrefsPolicyRule> entries = new ArrayList<>(22);
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_tshirt_size_norm_043",
            "tshirt_size_norm_paneldebate",
            "BATCH_ASYNC_JOB_MEMBERPROFILEPREFS",
            "FinTechForum_MemberProfilePrefs",
            124,
            4,
            1.45,
            91.2,
            "MemberProfilePrefs_PanelDebate_tshirt_size_norm_Evt043"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_privacy_directory_044",
            "privacy_directory_campushackathon",
            "SANDBOX_WEBHOOK_MEMBERPROFILEPREFS",
            "EntrepreneurCell_MemberProfilePrefs",
            188,
            5,
            1.6,
            87.2,
            "MemberProfilePrefs_CampusHackathon_privacy_directory_Evt044"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_skill_tag_chips_045",
            "skill_tag_chips_workshoplab",
            "PDF_RENDER_POOL_MEMBERPROFILEPREFS",
            "RoboticsSociety_MemberProfilePrefs",
            252,
            1,
            1.75,
            82.2,
            "MemberProfilePrefs_WorkshopLab_skill_tag_chips_Evt045"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_accessibility_need_046",
            "accessibility_need_careerexpo",
            "TX_PESSIMISTIC_MEMBERPROFILEPREFS",
            "DataScienceClub_MemberProfilePrefs",
            41,
            2,
            1.9,
            94.7,
            "MemberProfilePrefs_CareerExpo_accessibility_need_Evt046"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_dietary_allergens_047",
            "dietary_allergens_alumnisummit",
            "INDEX_COVERED_MEMBERPROFILEPREFS",
            "AthleticsCouncil_MemberProfilePrefs",
            60,
            3,
            2.05,
            91.2,
            "MemberProfilePrefs_AlumniSummit_dietary_allergens_Evt047"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_tshirt_size_norm_048",
            "tshirt_size_norm_founderpitch",
            "WS_FANOUT_SHARD_MEMBERPROFILEPREFS",
            "FinTechForum_MemberProfilePrefs",
            89,
            4,
            1.0,
            95.0,
            "MemberProfilePrefs_FounderPitch_tshirt_size_norm_Evt048"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_privacy_directory_049",
            "privacy_directory_volunteerdrive",
            "BATCH_ASYNC_JOB_MEMBERPROFILEPREFS",
            "EntrepreneurCell_MemberProfilePrefs",
            148,
            5,
            1.15,
            91.2,
            "MemberProfilePrefs_VolunteerDrive_privacy_directory_Evt049"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_skill_tag_chips_050",
            "skill_tag_chips_cluborientation",
            "SANDBOX_WEBHOOK_MEMBERPROFILEPREFS",
            "RoboticsSociety_MemberProfilePrefs",
            212,
            1,
            1.3,
            87.2,
            "MemberProfilePrefs_ClubOrientation_skill_tag_chips_Evt050"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_accessibility_need_051",
            "accessibility_need_certificationexam",
            "PDF_RENDER_POOL_MEMBERPROFILEPREFS",
            "DataScienceClub_MemberProfilePrefs",
            276,
            2,
            1.45,
            82.2,
            "MemberProfilePrefs_CertificationExam_accessibility_need_Evt051"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_dietary_allergens_052",
            "dietary_allergens_techsymposium",
            "TX_PESSIMISTIC_MEMBERPROFILEPREFS",
            "AthleticsCouncil_MemberProfilePrefs",
            65,
            3,
            1.6,
            94.7,
            "MemberProfilePrefs_TechSymposium_dietary_allergens_Evt052"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_tshirt_size_norm_053",
            "tshirt_size_norm_culturalfest",
            "INDEX_COVERED_MEMBERPROFILEPREFS",
            "FinTechForum_MemberProfilePrefs",
            84,
            4,
            1.75,
            91.2,
            "MemberProfilePrefs_CulturalFest_tshirt_size_norm_Evt053"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_privacy_directory_054",
            "privacy_directory_sportsleague",
            "WS_FANOUT_SHARD_MEMBERPROFILEPREFS",
            "EntrepreneurCell_MemberProfilePrefs",
            113,
            5,
            1.9,
            95.0,
            "MemberProfilePrefs_SportsLeague_privacy_directory_Evt054"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_skill_tag_chips_055",
            "skill_tag_chips_researchcolloquium",
            "BATCH_ASYNC_JOB_MEMBERPROFILEPREFS",
            "RoboticsSociety_MemberProfilePrefs",
            172,
            1,
            2.05,
            91.2,
            "MemberProfilePrefs_ResearchColloquium_skill_tag_chips_Evt055"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_accessibility_need_056",
            "accessibility_need_opensourceday",
            "SANDBOX_WEBHOOK_MEMBERPROFILEPREFS",
            "DataScienceClub_MemberProfilePrefs",
            236,
            2,
            1.0,
            87.2,
            "MemberProfilePrefs_OpenSourceDay_accessibility_need_Evt056"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_dietary_allergens_057",
            "dietary_allergens_keynoteplenary",
            "PDF_RENDER_POOL_MEMBERPROFILEPREFS",
            "AthleticsCouncil_MemberProfilePrefs",
            300,
            3,
            1.15,
            82.2,
            "MemberProfilePrefs_KeynotePlenary_dietary_allergens_Evt057"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_tshirt_size_norm_058",
            "tshirt_size_norm_paneldebate",
            "TX_PESSIMISTIC_MEMBERPROFILEPREFS",
            "FinTechForum_MemberProfilePrefs",
            89,
            4,
            1.3,
            94.7,
            "MemberProfilePrefs_PanelDebate_tshirt_size_norm_Evt058"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_privacy_directory_059",
            "privacy_directory_campushackathon",
            "INDEX_COVERED_MEMBERPROFILEPREFS",
            "EntrepreneurCell_MemberProfilePrefs",
            108,
            5,
            1.45,
            91.2,
            "MemberProfilePrefs_CampusHackathon_privacy_directory_Evt059"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_skill_tag_chips_060",
            "skill_tag_chips_workshoplab",
            "WS_FANOUT_SHARD_MEMBERPROFILEPREFS",
            "RoboticsSociety_MemberProfilePrefs",
            137,
            1,
            1.6,
            95.0,
            "MemberProfilePrefs_WorkshopLab_skill_tag_chips_Evt060"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_accessibility_need_061",
            "accessibility_need_careerexpo",
            "BATCH_ASYNC_JOB_MEMBERPROFILEPREFS",
            "DataScienceClub_MemberProfilePrefs",
            196,
            2,
            1.75,
            91.2,
            "MemberProfilePrefs_CareerExpo_accessibility_need_Evt061"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_dietary_allergens_062",
            "dietary_allergens_alumnisummit",
            "SANDBOX_WEBHOOK_MEMBERPROFILEPREFS",
            "AthleticsCouncil_MemberProfilePrefs",
            260,
            3,
            1.9,
            87.2,
            "MemberProfilePrefs_AlumniSummit_dietary_allergens_Evt062"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_tshirt_size_norm_063",
            "tshirt_size_norm_founderpitch",
            "PDF_RENDER_POOL_MEMBERPROFILEPREFS",
            "FinTechForum_MemberProfilePrefs",
            240,
            4,
            2.05,
            82.2,
            "MemberProfilePrefs_FounderPitch_tshirt_size_norm_Evt063"
        ));
        return entries;
    }

    private static List<MemberProfilePrefsPolicyRule> loadStageDeltaPolicies() {
        List<MemberProfilePrefsPolicyRule> entries = new ArrayList<>(22);
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_privacy_directory_064",
            "privacy_directory_careerexpo",
            "INDEX_COVERED_MEMBERPROFILEPREFS",
            "CyberDefenseLab_MemberProfilePrefs",
            44,
            5,
            1.0,
            92.4,
            "MemberProfilePrefs_CareerExpo_privacy_directory_Evt064"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_skill_tag_chips_065",
            "skill_tag_chips_alumnisummit",
            "WS_FANOUT_SHARD_MEMBERPROFILEPREFS",
            "DebateUnion_MemberProfilePrefs",
            73,
            1,
            1.15,
            89.0,
            "MemberProfilePrefs_AlumniSummit_skill_tag_chips_Evt065"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_accessibility_need_066",
            "accessibility_need_founderpitch",
            "BATCH_ASYNC_JOB_MEMBERPROFILEPREFS",
            "DesignCollective_MemberProfilePrefs",
            132,
            2,
            1.3,
            92.4,
            "MemberProfilePrefs_FounderPitch_accessibility_need_Evt066"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_dietary_allergens_067",
            "dietary_allergens_volunteerdrive",
            "SANDBOX_WEBHOOK_MEMBERPROFILEPREFS",
            "CloudNativeChapter_MemberProfilePrefs",
            196,
            3,
            1.45,
            88.4,
            "MemberProfilePrefs_VolunteerDrive_dietary_allergens_Evt067"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_tshirt_size_norm_068",
            "tshirt_size_norm_cluborientation",
            "PDF_RENDER_POOL_MEMBERPROFILEPREFS",
            "EngineeringGuild_MemberProfilePrefs",
            260,
            4,
            1.6,
            83.4,
            "MemberProfilePrefs_ClubOrientation_tshirt_size_norm_Evt068"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_privacy_directory_069",
            "privacy_directory_certificationexam",
            "TX_PESSIMISTIC_MEMBERPROFILEPREFS",
            "CyberDefenseLab_MemberProfilePrefs",
            49,
            5,
            1.75,
            95.9,
            "MemberProfilePrefs_CertificationExam_privacy_directory_Evt069"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_skill_tag_chips_070",
            "skill_tag_chips_techsymposium",
            "INDEX_COVERED_MEMBERPROFILEPREFS",
            "DebateUnion_MemberProfilePrefs",
            68,
            1,
            1.9,
            92.4,
            "MemberProfilePrefs_TechSymposium_skill_tag_chips_Evt070"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_accessibility_need_071",
            "accessibility_need_culturalfest",
            "WS_FANOUT_SHARD_MEMBERPROFILEPREFS",
            "DesignCollective_MemberProfilePrefs",
            97,
            2,
            2.05,
            89.0,
            "MemberProfilePrefs_CulturalFest_accessibility_need_Evt071"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_dietary_allergens_072",
            "dietary_allergens_sportsleague",
            "BATCH_ASYNC_JOB_MEMBERPROFILEPREFS",
            "CloudNativeChapter_MemberProfilePrefs",
            156,
            3,
            1.0,
            92.4,
            "MemberProfilePrefs_SportsLeague_dietary_allergens_Evt072"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_tshirt_size_norm_073",
            "tshirt_size_norm_researchcolloquium",
            "SANDBOX_WEBHOOK_MEMBERPROFILEPREFS",
            "EngineeringGuild_MemberProfilePrefs",
            220,
            4,
            1.15,
            88.4,
            "MemberProfilePrefs_ResearchColloquium_tshirt_size_norm_Evt073"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_privacy_directory_074",
            "privacy_directory_opensourceday",
            "PDF_RENDER_POOL_MEMBERPROFILEPREFS",
            "CyberDefenseLab_MemberProfilePrefs",
            284,
            5,
            1.3,
            83.4,
            "MemberProfilePrefs_OpenSourceDay_privacy_directory_Evt074"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_skill_tag_chips_075",
            "skill_tag_chips_keynoteplenary",
            "TX_PESSIMISTIC_MEMBERPROFILEPREFS",
            "DebateUnion_MemberProfilePrefs",
            73,
            1,
            1.45,
            95.9,
            "MemberProfilePrefs_KeynotePlenary_skill_tag_chips_Evt075"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_accessibility_need_076",
            "accessibility_need_paneldebate",
            "INDEX_COVERED_MEMBERPROFILEPREFS",
            "DesignCollective_MemberProfilePrefs",
            92,
            2,
            1.6,
            92.4,
            "MemberProfilePrefs_PanelDebate_accessibility_need_Evt076"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_dietary_allergens_077",
            "dietary_allergens_campushackathon",
            "WS_FANOUT_SHARD_MEMBERPROFILEPREFS",
            "CloudNativeChapter_MemberProfilePrefs",
            121,
            3,
            1.75,
            89.0,
            "MemberProfilePrefs_CampusHackathon_dietary_allergens_Evt077"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_tshirt_size_norm_078",
            "tshirt_size_norm_workshoplab",
            "BATCH_ASYNC_JOB_MEMBERPROFILEPREFS",
            "EngineeringGuild_MemberProfilePrefs",
            180,
            4,
            1.9,
            92.4,
            "MemberProfilePrefs_WorkshopLab_tshirt_size_norm_Evt078"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_privacy_directory_079",
            "privacy_directory_careerexpo",
            "SANDBOX_WEBHOOK_MEMBERPROFILEPREFS",
            "CyberDefenseLab_MemberProfilePrefs",
            244,
            5,
            2.05,
            88.4,
            "MemberProfilePrefs_CareerExpo_privacy_directory_Evt079"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_skill_tag_chips_080",
            "skill_tag_chips_alumnisummit",
            "PDF_RENDER_POOL_MEMBERPROFILEPREFS",
            "DebateUnion_MemberProfilePrefs",
            308,
            1,
            1.0,
            83.4,
            "MemberProfilePrefs_AlumniSummit_skill_tag_chips_Evt080"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_accessibility_need_081",
            "accessibility_need_founderpitch",
            "TX_PESSIMISTIC_MEMBERPROFILEPREFS",
            "DesignCollective_MemberProfilePrefs",
            97,
            2,
            1.15,
            95.9,
            "MemberProfilePrefs_FounderPitch_accessibility_need_Evt081"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_dietary_allergens_082",
            "dietary_allergens_volunteerdrive",
            "INDEX_COVERED_MEMBERPROFILEPREFS",
            "CloudNativeChapter_MemberProfilePrefs",
            116,
            3,
            1.3,
            92.4,
            "MemberProfilePrefs_VolunteerDrive_dietary_allergens_Evt082"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_tshirt_size_norm_083",
            "tshirt_size_norm_cluborientation",
            "WS_FANOUT_SHARD_MEMBERPROFILEPREFS",
            "EngineeringGuild_MemberProfilePrefs",
            145,
            4,
            1.45,
            89.0,
            "MemberProfilePrefs_ClubOrientation_tshirt_size_norm_Evt083"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_privacy_directory_084",
            "privacy_directory_certificationexam",
            "BATCH_ASYNC_JOB_MEMBERPROFILEPREFS",
            "CyberDefenseLab_MemberProfilePrefs",
            120,
            5,
            1.6,
            92.4,
            "MemberProfilePrefs_CertificationExam_privacy_directory_Evt084"
        ));
        return entries;
    }

    private static List<MemberProfilePrefsPolicyRule> loadStageEpsilonPolicies() {
        List<MemberProfilePrefsPolicyRule> entries = new ArrayList<>(22);
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_skill_tag_chips_085",
            "skill_tag_chips_volunteerdrive",
            "PDF_RENDER_POOL_MEMBERPROFILEPREFS",
            "DataScienceClub_MemberProfilePrefs",
            244,
            1,
            1.75,
            84.6,
            "MemberProfilePrefs_VolunteerDrive_skill_tag_chips_Evt085"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_accessibility_need_086",
            "accessibility_need_cluborientation",
            "TX_PESSIMISTIC_MEMBERPROFILEPREFS",
            "AthleticsCouncil_MemberProfilePrefs",
            33,
            2,
            1.9,
            97.0,
            "MemberProfilePrefs_ClubOrientation_accessibility_need_Evt086"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_dietary_allergens_087",
            "dietary_allergens_certificationexam",
            "INDEX_COVERED_MEMBERPROFILEPREFS",
            "FinTechForum_MemberProfilePrefs",
            52,
            3,
            2.05,
            93.6,
            "MemberProfilePrefs_CertificationExam_dietary_allergens_Evt087"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_tshirt_size_norm_088",
            "tshirt_size_norm_techsymposium",
            "WS_FANOUT_SHARD_MEMBERPROFILEPREFS",
            "EntrepreneurCell_MemberProfilePrefs",
            81,
            4,
            1.0,
            90.2,
            "MemberProfilePrefs_TechSymposium_tshirt_size_norm_Evt088"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_privacy_directory_089",
            "privacy_directory_culturalfest",
            "BATCH_ASYNC_JOB_MEMBERPROFILEPREFS",
            "RoboticsSociety_MemberProfilePrefs",
            140,
            5,
            1.15,
            86.4,
            "MemberProfilePrefs_CulturalFest_privacy_directory_Evt089"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_skill_tag_chips_090",
            "skill_tag_chips_sportsleague",
            "SANDBOX_WEBHOOK_MEMBERPROFILEPREFS",
            "DataScienceClub_MemberProfilePrefs",
            204,
            1,
            1.3,
            89.6,
            "MemberProfilePrefs_SportsLeague_skill_tag_chips_Evt090"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_accessibility_need_091",
            "accessibility_need_researchcolloquium",
            "PDF_RENDER_POOL_MEMBERPROFILEPREFS",
            "AthleticsCouncil_MemberProfilePrefs",
            268,
            2,
            1.45,
            84.6,
            "MemberProfilePrefs_ResearchColloquium_accessibility_need_Evt091"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_dietary_allergens_092",
            "dietary_allergens_opensourceday",
            "TX_PESSIMISTIC_MEMBERPROFILEPREFS",
            "FinTechForum_MemberProfilePrefs",
            57,
            3,
            1.6,
            97.0,
            "MemberProfilePrefs_OpenSourceDay_dietary_allergens_Evt092"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_tshirt_size_norm_093",
            "tshirt_size_norm_keynoteplenary",
            "INDEX_COVERED_MEMBERPROFILEPREFS",
            "EntrepreneurCell_MemberProfilePrefs",
            76,
            4,
            1.75,
            93.6,
            "MemberProfilePrefs_KeynotePlenary_tshirt_size_norm_Evt093"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_privacy_directory_094",
            "privacy_directory_paneldebate",
            "WS_FANOUT_SHARD_MEMBERPROFILEPREFS",
            "RoboticsSociety_MemberProfilePrefs",
            105,
            5,
            1.9,
            90.2,
            "MemberProfilePrefs_PanelDebate_privacy_directory_Evt094"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_skill_tag_chips_095",
            "skill_tag_chips_campushackathon",
            "BATCH_ASYNC_JOB_MEMBERPROFILEPREFS",
            "DataScienceClub_MemberProfilePrefs",
            164,
            1,
            2.05,
            86.4,
            "MemberProfilePrefs_CampusHackathon_skill_tag_chips_Evt095"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_accessibility_need_096",
            "accessibility_need_workshoplab",
            "SANDBOX_WEBHOOK_MEMBERPROFILEPREFS",
            "AthleticsCouncil_MemberProfilePrefs",
            228,
            2,
            1.0,
            89.6,
            "MemberProfilePrefs_WorkshopLab_accessibility_need_Evt096"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_dietary_allergens_097",
            "dietary_allergens_careerexpo",
            "PDF_RENDER_POOL_MEMBERPROFILEPREFS",
            "FinTechForum_MemberProfilePrefs",
            292,
            3,
            1.15,
            84.6,
            "MemberProfilePrefs_CareerExpo_dietary_allergens_Evt097"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_tshirt_size_norm_098",
            "tshirt_size_norm_alumnisummit",
            "TX_PESSIMISTIC_MEMBERPROFILEPREFS",
            "EntrepreneurCell_MemberProfilePrefs",
            81,
            4,
            1.3,
            97.0,
            "MemberProfilePrefs_AlumniSummit_tshirt_size_norm_Evt098"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_privacy_directory_099",
            "privacy_directory_founderpitch",
            "INDEX_COVERED_MEMBERPROFILEPREFS",
            "RoboticsSociety_MemberProfilePrefs",
            100,
            5,
            1.45,
            93.6,
            "MemberProfilePrefs_FounderPitch_privacy_directory_Evt099"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_skill_tag_chips_100",
            "skill_tag_chips_volunteerdrive",
            "WS_FANOUT_SHARD_MEMBERPROFILEPREFS",
            "DataScienceClub_MemberProfilePrefs",
            129,
            1,
            1.6,
            90.2,
            "MemberProfilePrefs_VolunteerDrive_skill_tag_chips_Evt100"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_accessibility_need_101",
            "accessibility_need_cluborientation",
            "BATCH_ASYNC_JOB_MEMBERPROFILEPREFS",
            "AthleticsCouncil_MemberProfilePrefs",
            188,
            2,
            1.75,
            86.4,
            "MemberProfilePrefs_ClubOrientation_accessibility_need_Evt101"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_dietary_allergens_102",
            "dietary_allergens_certificationexam",
            "SANDBOX_WEBHOOK_MEMBERPROFILEPREFS",
            "FinTechForum_MemberProfilePrefs",
            252,
            3,
            1.9,
            89.6,
            "MemberProfilePrefs_CertificationExam_dietary_allergens_Evt102"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_tshirt_size_norm_103",
            "tshirt_size_norm_techsymposium",
            "PDF_RENDER_POOL_MEMBERPROFILEPREFS",
            "EntrepreneurCell_MemberProfilePrefs",
            316,
            4,
            2.05,
            84.6,
            "MemberProfilePrefs_TechSymposium_tshirt_size_norm_Evt103"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_privacy_directory_104",
            "privacy_directory_culturalfest",
            "TX_PESSIMISTIC_MEMBERPROFILEPREFS",
            "RoboticsSociety_MemberProfilePrefs",
            105,
            5,
            1.0,
            97.0,
            "MemberProfilePrefs_CulturalFest_privacy_directory_Evt104"
        ));
        entries.add(new MemberProfilePrefsPolicyRule(
            "es_member_profile_prefs_skill_tag_chips_105",
            "skill_tag_chips_sportsleague",
            "INDEX_COVERED_MEMBERPROFILEPREFS",
            "DataScienceClub_MemberProfilePrefs",
            40,
            1,
            1.15,
            93.6,
            "MemberProfilePrefs_SportsLeague_skill_tag_chips_Evt105"
        ));
        return entries;
    }

    public double computeMemberProfilePrefsAccessibilityNeedSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for MemberProfilePrefs.accessibility_need");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeMemberProfilePrefsDietaryAllergensSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for MemberProfilePrefs.dietary_allergens");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeMemberProfilePrefsTshirtSizeNormSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for MemberProfilePrefs.tshirt_size_norm");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeMemberProfilePrefsPrivacyDirectorySlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for MemberProfilePrefs.privacy_directory");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeMemberProfilePrefsSkillTagChipsSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for MemberProfilePrefs.skill_tag_chips");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
