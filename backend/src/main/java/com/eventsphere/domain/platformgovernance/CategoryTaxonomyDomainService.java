package com.eventsphere.domain.platformgovernance;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class CategoryTaxonomyDomainService {

    public record CategoryTaxonomyPolicyRule(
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

    public record CategoryTaxonomyAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<CategoryTaxonomyPolicyRule> violations
    ) {}

    private final Map<String, CategoryTaxonomyPolicyRule> policyCatalog = new LinkedHashMap<>();

    public CategoryTaxonomyDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<CategoryTaxonomyPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public CategoryTaxonomyAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<CategoryTaxonomyPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new CategoryTaxonomyAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<CategoryTaxonomyPolicyRule> loadStageAlphaPolicies() {
        List<CategoryTaxonomyPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_slug_canonical_001",
            "slug_canonical_techsymposium",
            "INDEX_COVERED_CATEGORYTAXONOMY",
            "RoboticsSociety_CategoryTaxonomy",
            44,
            2,
            1.15,
            96.0,
            "CategoryTaxonomy_TechSymposium_slug_canonical_Evt001"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_icon_theme_token_002",
            "icon_theme_token_culturalfest",
            "WS_FANOUT_SHARD_CATEGORYTAXONOMY",
            "DataScienceClub_CategoryTaxonomy",
            73,
            3,
            1.3,
            92.6,
            "CategoryTaxonomy_CulturalFest_icon_theme_token_Evt002"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_featured_boost_003",
            "featured_boost_sportsleague",
            "BATCH_ASYNC_JOB_CATEGORYTAXONOMY",
            "AthleticsCouncil_CategoryTaxonomy",
            132,
            4,
            1.45,
            88.8,
            "CategoryTaxonomy_SportsLeague_featured_boost_Evt003"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_archive_remap_004",
            "archive_remap_researchcolloquium",
            "SANDBOX_WEBHOOK_CATEGORYTAXONOMY",
            "FinTechForum_CategoryTaxonomy",
            196,
            5,
            1.6,
            84.8,
            "CategoryTaxonomy_ResearchColloquium_archive_remap_Evt004"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_locale_label_map_005",
            "locale_label_map_opensourceday",
            "PDF_RENDER_POOL_CATEGORYTAXONOMY",
            "EntrepreneurCell_CategoryTaxonomy",
            260,
            1,
            1.75,
            79.8,
            "CategoryTaxonomy_OpenSourceDay_locale_label_map_Evt005"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_slug_canonical_006",
            "slug_canonical_keynoteplenary",
            "TX_PESSIMISTIC_CATEGORYTAXONOMY",
            "RoboticsSociety_CategoryTaxonomy",
            49,
            2,
            1.9,
            97.0,
            "CategoryTaxonomy_KeynotePlenary_slug_canonical_Evt006"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_icon_theme_token_007",
            "icon_theme_token_paneldebate",
            "INDEX_COVERED_CATEGORYTAXONOMY",
            "DataScienceClub_CategoryTaxonomy",
            68,
            3,
            2.05,
            96.0,
            "CategoryTaxonomy_PanelDebate_icon_theme_token_Evt007"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_featured_boost_008",
            "featured_boost_campushackathon",
            "WS_FANOUT_SHARD_CATEGORYTAXONOMY",
            "AthleticsCouncil_CategoryTaxonomy",
            97,
            4,
            1.0,
            92.6,
            "CategoryTaxonomy_CampusHackathon_featured_boost_Evt008"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_archive_remap_009",
            "archive_remap_workshoplab",
            "BATCH_ASYNC_JOB_CATEGORYTAXONOMY",
            "FinTechForum_CategoryTaxonomy",
            156,
            5,
            1.15,
            88.8,
            "CategoryTaxonomy_WorkshopLab_archive_remap_Evt009"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_locale_label_map_010",
            "locale_label_map_careerexpo",
            "SANDBOX_WEBHOOK_CATEGORYTAXONOMY",
            "EntrepreneurCell_CategoryTaxonomy",
            220,
            1,
            1.3,
            84.8,
            "CategoryTaxonomy_CareerExpo_locale_label_map_Evt010"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_slug_canonical_011",
            "slug_canonical_alumnisummit",
            "PDF_RENDER_POOL_CATEGORYTAXONOMY",
            "RoboticsSociety_CategoryTaxonomy",
            284,
            2,
            1.45,
            79.8,
            "CategoryTaxonomy_AlumniSummit_slug_canonical_Evt011"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_icon_theme_token_012",
            "icon_theme_token_founderpitch",
            "TX_PESSIMISTIC_CATEGORYTAXONOMY",
            "DataScienceClub_CategoryTaxonomy",
            73,
            3,
            1.6,
            97.0,
            "CategoryTaxonomy_FounderPitch_icon_theme_token_Evt012"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_featured_boost_013",
            "featured_boost_volunteerdrive",
            "INDEX_COVERED_CATEGORYTAXONOMY",
            "AthleticsCouncil_CategoryTaxonomy",
            92,
            4,
            1.75,
            96.0,
            "CategoryTaxonomy_VolunteerDrive_featured_boost_Evt013"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_archive_remap_014",
            "archive_remap_cluborientation",
            "WS_FANOUT_SHARD_CATEGORYTAXONOMY",
            "FinTechForum_CategoryTaxonomy",
            121,
            5,
            1.9,
            92.6,
            "CategoryTaxonomy_ClubOrientation_archive_remap_Evt014"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_locale_label_map_015",
            "locale_label_map_certificationexam",
            "BATCH_ASYNC_JOB_CATEGORYTAXONOMY",
            "EntrepreneurCell_CategoryTaxonomy",
            180,
            1,
            2.05,
            88.8,
            "CategoryTaxonomy_CertificationExam_locale_label_map_Evt015"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_slug_canonical_016",
            "slug_canonical_techsymposium",
            "SANDBOX_WEBHOOK_CATEGORYTAXONOMY",
            "RoboticsSociety_CategoryTaxonomy",
            244,
            2,
            1.0,
            84.8,
            "CategoryTaxonomy_TechSymposium_slug_canonical_Evt016"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_icon_theme_token_017",
            "icon_theme_token_culturalfest",
            "PDF_RENDER_POOL_CATEGORYTAXONOMY",
            "DataScienceClub_CategoryTaxonomy",
            308,
            3,
            1.15,
            79.8,
            "CategoryTaxonomy_CulturalFest_icon_theme_token_Evt017"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_featured_boost_018",
            "featured_boost_sportsleague",
            "TX_PESSIMISTIC_CATEGORYTAXONOMY",
            "AthleticsCouncil_CategoryTaxonomy",
            97,
            4,
            1.3,
            97.0,
            "CategoryTaxonomy_SportsLeague_featured_boost_Evt018"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_archive_remap_019",
            "archive_remap_researchcolloquium",
            "INDEX_COVERED_CATEGORYTAXONOMY",
            "FinTechForum_CategoryTaxonomy",
            116,
            5,
            1.45,
            96.0,
            "CategoryTaxonomy_ResearchColloquium_archive_remap_Evt019"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_locale_label_map_020",
            "locale_label_map_opensourceday",
            "WS_FANOUT_SHARD_CATEGORYTAXONOMY",
            "EntrepreneurCell_CategoryTaxonomy",
            145,
            1,
            1.6,
            92.6,
            "CategoryTaxonomy_OpenSourceDay_locale_label_map_Evt020"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_slug_canonical_021",
            "slug_canonical_keynoteplenary",
            "BATCH_ASYNC_JOB_CATEGORYTAXONOMY",
            "RoboticsSociety_CategoryTaxonomy",
            120,
            2,
            1.75,
            88.8,
            "CategoryTaxonomy_KeynotePlenary_slug_canonical_Evt021"
        ));
        return entries;
    }

    private static List<CategoryTaxonomyPolicyRule> loadStageBetaPolicies() {
        List<CategoryTaxonomyPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_icon_theme_token_022",
            "icon_theme_token_researchcolloquium",
            "PDF_RENDER_POOL_CATEGORYTAXONOMY",
            "DesignCollective_CategoryTaxonomy",
            244,
            3,
            1.9,
            81.0,
            "CategoryTaxonomy_ResearchColloquium_icon_theme_token_Evt022"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_featured_boost_023",
            "featured_boost_opensourceday",
            "TX_PESSIMISTIC_CATEGORYTAXONOMY",
            "CloudNativeChapter_CategoryTaxonomy",
            33,
            4,
            2.05,
            93.5,
            "CategoryTaxonomy_OpenSourceDay_featured_boost_Evt023"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_archive_remap_024",
            "archive_remap_keynoteplenary",
            "INDEX_COVERED_CATEGORYTAXONOMY",
            "EngineeringGuild_CategoryTaxonomy",
            52,
            5,
            1.0,
            97.0,
            "CategoryTaxonomy_KeynotePlenary_archive_remap_Evt024"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_locale_label_map_025",
            "locale_label_map_paneldebate",
            "WS_FANOUT_SHARD_CATEGORYTAXONOMY",
            "CyberDefenseLab_CategoryTaxonomy",
            81,
            1,
            1.15,
            93.8,
            "CategoryTaxonomy_PanelDebate_locale_label_map_Evt025"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_slug_canonical_026",
            "slug_canonical_campushackathon",
            "BATCH_ASYNC_JOB_CATEGORYTAXONOMY",
            "DebateUnion_CategoryTaxonomy",
            140,
            2,
            1.3,
            90.0,
            "CategoryTaxonomy_CampusHackathon_slug_canonical_Evt026"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_icon_theme_token_027",
            "icon_theme_token_workshoplab",
            "SANDBOX_WEBHOOK_CATEGORYTAXONOMY",
            "DesignCollective_CategoryTaxonomy",
            204,
            3,
            1.45,
            86.0,
            "CategoryTaxonomy_WorkshopLab_icon_theme_token_Evt027"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_featured_boost_028",
            "featured_boost_careerexpo",
            "PDF_RENDER_POOL_CATEGORYTAXONOMY",
            "CloudNativeChapter_CategoryTaxonomy",
            268,
            4,
            1.6,
            81.0,
            "CategoryTaxonomy_CareerExpo_featured_boost_Evt028"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_archive_remap_029",
            "archive_remap_alumnisummit",
            "TX_PESSIMISTIC_CATEGORYTAXONOMY",
            "EngineeringGuild_CategoryTaxonomy",
            57,
            5,
            1.75,
            93.5,
            "CategoryTaxonomy_AlumniSummit_archive_remap_Evt029"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_locale_label_map_030",
            "locale_label_map_founderpitch",
            "INDEX_COVERED_CATEGORYTAXONOMY",
            "CyberDefenseLab_CategoryTaxonomy",
            76,
            1,
            1.9,
            97.0,
            "CategoryTaxonomy_FounderPitch_locale_label_map_Evt030"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_slug_canonical_031",
            "slug_canonical_volunteerdrive",
            "WS_FANOUT_SHARD_CATEGORYTAXONOMY",
            "DebateUnion_CategoryTaxonomy",
            105,
            2,
            2.05,
            93.8,
            "CategoryTaxonomy_VolunteerDrive_slug_canonical_Evt031"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_icon_theme_token_032",
            "icon_theme_token_cluborientation",
            "BATCH_ASYNC_JOB_CATEGORYTAXONOMY",
            "DesignCollective_CategoryTaxonomy",
            164,
            3,
            1.0,
            90.0,
            "CategoryTaxonomy_ClubOrientation_icon_theme_token_Evt032"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_featured_boost_033",
            "featured_boost_certificationexam",
            "SANDBOX_WEBHOOK_CATEGORYTAXONOMY",
            "CloudNativeChapter_CategoryTaxonomy",
            228,
            4,
            1.15,
            86.0,
            "CategoryTaxonomy_CertificationExam_featured_boost_Evt033"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_archive_remap_034",
            "archive_remap_techsymposium",
            "PDF_RENDER_POOL_CATEGORYTAXONOMY",
            "EngineeringGuild_CategoryTaxonomy",
            292,
            5,
            1.3,
            81.0,
            "CategoryTaxonomy_TechSymposium_archive_remap_Evt034"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_locale_label_map_035",
            "locale_label_map_culturalfest",
            "TX_PESSIMISTIC_CATEGORYTAXONOMY",
            "CyberDefenseLab_CategoryTaxonomy",
            81,
            1,
            1.45,
            93.5,
            "CategoryTaxonomy_CulturalFest_locale_label_map_Evt035"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_slug_canonical_036",
            "slug_canonical_sportsleague",
            "INDEX_COVERED_CATEGORYTAXONOMY",
            "DebateUnion_CategoryTaxonomy",
            100,
            2,
            1.6,
            97.0,
            "CategoryTaxonomy_SportsLeague_slug_canonical_Evt036"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_icon_theme_token_037",
            "icon_theme_token_researchcolloquium",
            "WS_FANOUT_SHARD_CATEGORYTAXONOMY",
            "DesignCollective_CategoryTaxonomy",
            129,
            3,
            1.75,
            93.8,
            "CategoryTaxonomy_ResearchColloquium_icon_theme_token_Evt037"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_featured_boost_038",
            "featured_boost_opensourceday",
            "BATCH_ASYNC_JOB_CATEGORYTAXONOMY",
            "CloudNativeChapter_CategoryTaxonomy",
            188,
            4,
            1.9,
            90.0,
            "CategoryTaxonomy_OpenSourceDay_featured_boost_Evt038"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_archive_remap_039",
            "archive_remap_keynoteplenary",
            "SANDBOX_WEBHOOK_CATEGORYTAXONOMY",
            "EngineeringGuild_CategoryTaxonomy",
            252,
            5,
            2.05,
            86.0,
            "CategoryTaxonomy_KeynotePlenary_archive_remap_Evt039"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_locale_label_map_040",
            "locale_label_map_paneldebate",
            "PDF_RENDER_POOL_CATEGORYTAXONOMY",
            "CyberDefenseLab_CategoryTaxonomy",
            316,
            1,
            1.0,
            81.0,
            "CategoryTaxonomy_PanelDebate_locale_label_map_Evt040"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_slug_canonical_041",
            "slug_canonical_campushackathon",
            "TX_PESSIMISTIC_CATEGORYTAXONOMY",
            "DebateUnion_CategoryTaxonomy",
            105,
            2,
            1.15,
            93.5,
            "CategoryTaxonomy_CampusHackathon_slug_canonical_Evt041"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_icon_theme_token_042",
            "icon_theme_token_workshoplab",
            "INDEX_COVERED_CATEGORYTAXONOMY",
            "DesignCollective_CategoryTaxonomy",
            40,
            3,
            1.3,
            97.0,
            "CategoryTaxonomy_WorkshopLab_icon_theme_token_Evt042"
        ));
        return entries;
    }

    private static List<CategoryTaxonomyPolicyRule> loadStageGammaPolicies() {
        List<CategoryTaxonomyPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_featured_boost_043",
            "featured_boost_paneldebate",
            "BATCH_ASYNC_JOB_CATEGORYTAXONOMY",
            "FinTechForum_CategoryTaxonomy",
            124,
            4,
            1.45,
            91.2,
            "CategoryTaxonomy_PanelDebate_featured_boost_Evt043"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_archive_remap_044",
            "archive_remap_campushackathon",
            "SANDBOX_WEBHOOK_CATEGORYTAXONOMY",
            "EntrepreneurCell_CategoryTaxonomy",
            188,
            5,
            1.6,
            87.2,
            "CategoryTaxonomy_CampusHackathon_archive_remap_Evt044"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_locale_label_map_045",
            "locale_label_map_workshoplab",
            "PDF_RENDER_POOL_CATEGORYTAXONOMY",
            "RoboticsSociety_CategoryTaxonomy",
            252,
            1,
            1.75,
            82.2,
            "CategoryTaxonomy_WorkshopLab_locale_label_map_Evt045"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_slug_canonical_046",
            "slug_canonical_careerexpo",
            "TX_PESSIMISTIC_CATEGORYTAXONOMY",
            "DataScienceClub_CategoryTaxonomy",
            41,
            2,
            1.9,
            94.7,
            "CategoryTaxonomy_CareerExpo_slug_canonical_Evt046"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_icon_theme_token_047",
            "icon_theme_token_alumnisummit",
            "INDEX_COVERED_CATEGORYTAXONOMY",
            "AthleticsCouncil_CategoryTaxonomy",
            60,
            3,
            2.05,
            91.2,
            "CategoryTaxonomy_AlumniSummit_icon_theme_token_Evt047"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_featured_boost_048",
            "featured_boost_founderpitch",
            "WS_FANOUT_SHARD_CATEGORYTAXONOMY",
            "FinTechForum_CategoryTaxonomy",
            89,
            4,
            1.0,
            95.0,
            "CategoryTaxonomy_FounderPitch_featured_boost_Evt048"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_archive_remap_049",
            "archive_remap_volunteerdrive",
            "BATCH_ASYNC_JOB_CATEGORYTAXONOMY",
            "EntrepreneurCell_CategoryTaxonomy",
            148,
            5,
            1.15,
            91.2,
            "CategoryTaxonomy_VolunteerDrive_archive_remap_Evt049"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_locale_label_map_050",
            "locale_label_map_cluborientation",
            "SANDBOX_WEBHOOK_CATEGORYTAXONOMY",
            "RoboticsSociety_CategoryTaxonomy",
            212,
            1,
            1.3,
            87.2,
            "CategoryTaxonomy_ClubOrientation_locale_label_map_Evt050"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_slug_canonical_051",
            "slug_canonical_certificationexam",
            "PDF_RENDER_POOL_CATEGORYTAXONOMY",
            "DataScienceClub_CategoryTaxonomy",
            276,
            2,
            1.45,
            82.2,
            "CategoryTaxonomy_CertificationExam_slug_canonical_Evt051"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_icon_theme_token_052",
            "icon_theme_token_techsymposium",
            "TX_PESSIMISTIC_CATEGORYTAXONOMY",
            "AthleticsCouncil_CategoryTaxonomy",
            65,
            3,
            1.6,
            94.7,
            "CategoryTaxonomy_TechSymposium_icon_theme_token_Evt052"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_featured_boost_053",
            "featured_boost_culturalfest",
            "INDEX_COVERED_CATEGORYTAXONOMY",
            "FinTechForum_CategoryTaxonomy",
            84,
            4,
            1.75,
            91.2,
            "CategoryTaxonomy_CulturalFest_featured_boost_Evt053"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_archive_remap_054",
            "archive_remap_sportsleague",
            "WS_FANOUT_SHARD_CATEGORYTAXONOMY",
            "EntrepreneurCell_CategoryTaxonomy",
            113,
            5,
            1.9,
            95.0,
            "CategoryTaxonomy_SportsLeague_archive_remap_Evt054"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_locale_label_map_055",
            "locale_label_map_researchcolloquium",
            "BATCH_ASYNC_JOB_CATEGORYTAXONOMY",
            "RoboticsSociety_CategoryTaxonomy",
            172,
            1,
            2.05,
            91.2,
            "CategoryTaxonomy_ResearchColloquium_locale_label_map_Evt055"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_slug_canonical_056",
            "slug_canonical_opensourceday",
            "SANDBOX_WEBHOOK_CATEGORYTAXONOMY",
            "DataScienceClub_CategoryTaxonomy",
            236,
            2,
            1.0,
            87.2,
            "CategoryTaxonomy_OpenSourceDay_slug_canonical_Evt056"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_icon_theme_token_057",
            "icon_theme_token_keynoteplenary",
            "PDF_RENDER_POOL_CATEGORYTAXONOMY",
            "AthleticsCouncil_CategoryTaxonomy",
            300,
            3,
            1.15,
            82.2,
            "CategoryTaxonomy_KeynotePlenary_icon_theme_token_Evt057"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_featured_boost_058",
            "featured_boost_paneldebate",
            "TX_PESSIMISTIC_CATEGORYTAXONOMY",
            "FinTechForum_CategoryTaxonomy",
            89,
            4,
            1.3,
            94.7,
            "CategoryTaxonomy_PanelDebate_featured_boost_Evt058"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_archive_remap_059",
            "archive_remap_campushackathon",
            "INDEX_COVERED_CATEGORYTAXONOMY",
            "EntrepreneurCell_CategoryTaxonomy",
            108,
            5,
            1.45,
            91.2,
            "CategoryTaxonomy_CampusHackathon_archive_remap_Evt059"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_locale_label_map_060",
            "locale_label_map_workshoplab",
            "WS_FANOUT_SHARD_CATEGORYTAXONOMY",
            "RoboticsSociety_CategoryTaxonomy",
            137,
            1,
            1.6,
            95.0,
            "CategoryTaxonomy_WorkshopLab_locale_label_map_Evt060"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_slug_canonical_061",
            "slug_canonical_careerexpo",
            "BATCH_ASYNC_JOB_CATEGORYTAXONOMY",
            "DataScienceClub_CategoryTaxonomy",
            196,
            2,
            1.75,
            91.2,
            "CategoryTaxonomy_CareerExpo_slug_canonical_Evt061"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_icon_theme_token_062",
            "icon_theme_token_alumnisummit",
            "SANDBOX_WEBHOOK_CATEGORYTAXONOMY",
            "AthleticsCouncil_CategoryTaxonomy",
            260,
            3,
            1.9,
            87.2,
            "CategoryTaxonomy_AlumniSummit_icon_theme_token_Evt062"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_featured_boost_063",
            "featured_boost_founderpitch",
            "PDF_RENDER_POOL_CATEGORYTAXONOMY",
            "FinTechForum_CategoryTaxonomy",
            240,
            4,
            2.05,
            82.2,
            "CategoryTaxonomy_FounderPitch_featured_boost_Evt063"
        ));
        return entries;
    }

    private static List<CategoryTaxonomyPolicyRule> loadStageDeltaPolicies() {
        List<CategoryTaxonomyPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_archive_remap_064",
            "archive_remap_careerexpo",
            "INDEX_COVERED_CATEGORYTAXONOMY",
            "CyberDefenseLab_CategoryTaxonomy",
            44,
            5,
            1.0,
            92.4,
            "CategoryTaxonomy_CareerExpo_archive_remap_Evt064"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_locale_label_map_065",
            "locale_label_map_alumnisummit",
            "WS_FANOUT_SHARD_CATEGORYTAXONOMY",
            "DebateUnion_CategoryTaxonomy",
            73,
            1,
            1.15,
            89.0,
            "CategoryTaxonomy_AlumniSummit_locale_label_map_Evt065"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_slug_canonical_066",
            "slug_canonical_founderpitch",
            "BATCH_ASYNC_JOB_CATEGORYTAXONOMY",
            "DesignCollective_CategoryTaxonomy",
            132,
            2,
            1.3,
            92.4,
            "CategoryTaxonomy_FounderPitch_slug_canonical_Evt066"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_icon_theme_token_067",
            "icon_theme_token_volunteerdrive",
            "SANDBOX_WEBHOOK_CATEGORYTAXONOMY",
            "CloudNativeChapter_CategoryTaxonomy",
            196,
            3,
            1.45,
            88.4,
            "CategoryTaxonomy_VolunteerDrive_icon_theme_token_Evt067"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_featured_boost_068",
            "featured_boost_cluborientation",
            "PDF_RENDER_POOL_CATEGORYTAXONOMY",
            "EngineeringGuild_CategoryTaxonomy",
            260,
            4,
            1.6,
            83.4,
            "CategoryTaxonomy_ClubOrientation_featured_boost_Evt068"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_archive_remap_069",
            "archive_remap_certificationexam",
            "TX_PESSIMISTIC_CATEGORYTAXONOMY",
            "CyberDefenseLab_CategoryTaxonomy",
            49,
            5,
            1.75,
            95.9,
            "CategoryTaxonomy_CertificationExam_archive_remap_Evt069"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_locale_label_map_070",
            "locale_label_map_techsymposium",
            "INDEX_COVERED_CATEGORYTAXONOMY",
            "DebateUnion_CategoryTaxonomy",
            68,
            1,
            1.9,
            92.4,
            "CategoryTaxonomy_TechSymposium_locale_label_map_Evt070"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_slug_canonical_071",
            "slug_canonical_culturalfest",
            "WS_FANOUT_SHARD_CATEGORYTAXONOMY",
            "DesignCollective_CategoryTaxonomy",
            97,
            2,
            2.05,
            89.0,
            "CategoryTaxonomy_CulturalFest_slug_canonical_Evt071"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_icon_theme_token_072",
            "icon_theme_token_sportsleague",
            "BATCH_ASYNC_JOB_CATEGORYTAXONOMY",
            "CloudNativeChapter_CategoryTaxonomy",
            156,
            3,
            1.0,
            92.4,
            "CategoryTaxonomy_SportsLeague_icon_theme_token_Evt072"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_featured_boost_073",
            "featured_boost_researchcolloquium",
            "SANDBOX_WEBHOOK_CATEGORYTAXONOMY",
            "EngineeringGuild_CategoryTaxonomy",
            220,
            4,
            1.15,
            88.4,
            "CategoryTaxonomy_ResearchColloquium_featured_boost_Evt073"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_archive_remap_074",
            "archive_remap_opensourceday",
            "PDF_RENDER_POOL_CATEGORYTAXONOMY",
            "CyberDefenseLab_CategoryTaxonomy",
            284,
            5,
            1.3,
            83.4,
            "CategoryTaxonomy_OpenSourceDay_archive_remap_Evt074"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_locale_label_map_075",
            "locale_label_map_keynoteplenary",
            "TX_PESSIMISTIC_CATEGORYTAXONOMY",
            "DebateUnion_CategoryTaxonomy",
            73,
            1,
            1.45,
            95.9,
            "CategoryTaxonomy_KeynotePlenary_locale_label_map_Evt075"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_slug_canonical_076",
            "slug_canonical_paneldebate",
            "INDEX_COVERED_CATEGORYTAXONOMY",
            "DesignCollective_CategoryTaxonomy",
            92,
            2,
            1.6,
            92.4,
            "CategoryTaxonomy_PanelDebate_slug_canonical_Evt076"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_icon_theme_token_077",
            "icon_theme_token_campushackathon",
            "WS_FANOUT_SHARD_CATEGORYTAXONOMY",
            "CloudNativeChapter_CategoryTaxonomy",
            121,
            3,
            1.75,
            89.0,
            "CategoryTaxonomy_CampusHackathon_icon_theme_token_Evt077"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_featured_boost_078",
            "featured_boost_workshoplab",
            "BATCH_ASYNC_JOB_CATEGORYTAXONOMY",
            "EngineeringGuild_CategoryTaxonomy",
            180,
            4,
            1.9,
            92.4,
            "CategoryTaxonomy_WorkshopLab_featured_boost_Evt078"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_archive_remap_079",
            "archive_remap_careerexpo",
            "SANDBOX_WEBHOOK_CATEGORYTAXONOMY",
            "CyberDefenseLab_CategoryTaxonomy",
            244,
            5,
            2.05,
            88.4,
            "CategoryTaxonomy_CareerExpo_archive_remap_Evt079"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_locale_label_map_080",
            "locale_label_map_alumnisummit",
            "PDF_RENDER_POOL_CATEGORYTAXONOMY",
            "DebateUnion_CategoryTaxonomy",
            308,
            1,
            1.0,
            83.4,
            "CategoryTaxonomy_AlumniSummit_locale_label_map_Evt080"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_slug_canonical_081",
            "slug_canonical_founderpitch",
            "TX_PESSIMISTIC_CATEGORYTAXONOMY",
            "DesignCollective_CategoryTaxonomy",
            97,
            2,
            1.15,
            95.9,
            "CategoryTaxonomy_FounderPitch_slug_canonical_Evt081"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_icon_theme_token_082",
            "icon_theme_token_volunteerdrive",
            "INDEX_COVERED_CATEGORYTAXONOMY",
            "CloudNativeChapter_CategoryTaxonomy",
            116,
            3,
            1.3,
            92.4,
            "CategoryTaxonomy_VolunteerDrive_icon_theme_token_Evt082"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_featured_boost_083",
            "featured_boost_cluborientation",
            "WS_FANOUT_SHARD_CATEGORYTAXONOMY",
            "EngineeringGuild_CategoryTaxonomy",
            145,
            4,
            1.45,
            89.0,
            "CategoryTaxonomy_ClubOrientation_featured_boost_Evt083"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_archive_remap_084",
            "archive_remap_certificationexam",
            "BATCH_ASYNC_JOB_CATEGORYTAXONOMY",
            "CyberDefenseLab_CategoryTaxonomy",
            120,
            5,
            1.6,
            92.4,
            "CategoryTaxonomy_CertificationExam_archive_remap_Evt084"
        ));
        return entries;
    }

    private static List<CategoryTaxonomyPolicyRule> loadStageEpsilonPolicies() {
        List<CategoryTaxonomyPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_locale_label_map_085",
            "locale_label_map_volunteerdrive",
            "PDF_RENDER_POOL_CATEGORYTAXONOMY",
            "DataScienceClub_CategoryTaxonomy",
            244,
            1,
            1.75,
            84.6,
            "CategoryTaxonomy_VolunteerDrive_locale_label_map_Evt085"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_slug_canonical_086",
            "slug_canonical_cluborientation",
            "TX_PESSIMISTIC_CATEGORYTAXONOMY",
            "AthleticsCouncil_CategoryTaxonomy",
            33,
            2,
            1.9,
            97.0,
            "CategoryTaxonomy_ClubOrientation_slug_canonical_Evt086"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_icon_theme_token_087",
            "icon_theme_token_certificationexam",
            "INDEX_COVERED_CATEGORYTAXONOMY",
            "FinTechForum_CategoryTaxonomy",
            52,
            3,
            2.05,
            93.6,
            "CategoryTaxonomy_CertificationExam_icon_theme_token_Evt087"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_featured_boost_088",
            "featured_boost_techsymposium",
            "WS_FANOUT_SHARD_CATEGORYTAXONOMY",
            "EntrepreneurCell_CategoryTaxonomy",
            81,
            4,
            1.0,
            90.2,
            "CategoryTaxonomy_TechSymposium_featured_boost_Evt088"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_archive_remap_089",
            "archive_remap_culturalfest",
            "BATCH_ASYNC_JOB_CATEGORYTAXONOMY",
            "RoboticsSociety_CategoryTaxonomy",
            140,
            5,
            1.15,
            86.4,
            "CategoryTaxonomy_CulturalFest_archive_remap_Evt089"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_locale_label_map_090",
            "locale_label_map_sportsleague",
            "SANDBOX_WEBHOOK_CATEGORYTAXONOMY",
            "DataScienceClub_CategoryTaxonomy",
            204,
            1,
            1.3,
            89.6,
            "CategoryTaxonomy_SportsLeague_locale_label_map_Evt090"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_slug_canonical_091",
            "slug_canonical_researchcolloquium",
            "PDF_RENDER_POOL_CATEGORYTAXONOMY",
            "AthleticsCouncil_CategoryTaxonomy",
            268,
            2,
            1.45,
            84.6,
            "CategoryTaxonomy_ResearchColloquium_slug_canonical_Evt091"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_icon_theme_token_092",
            "icon_theme_token_opensourceday",
            "TX_PESSIMISTIC_CATEGORYTAXONOMY",
            "FinTechForum_CategoryTaxonomy",
            57,
            3,
            1.6,
            97.0,
            "CategoryTaxonomy_OpenSourceDay_icon_theme_token_Evt092"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_featured_boost_093",
            "featured_boost_keynoteplenary",
            "INDEX_COVERED_CATEGORYTAXONOMY",
            "EntrepreneurCell_CategoryTaxonomy",
            76,
            4,
            1.75,
            93.6,
            "CategoryTaxonomy_KeynotePlenary_featured_boost_Evt093"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_archive_remap_094",
            "archive_remap_paneldebate",
            "WS_FANOUT_SHARD_CATEGORYTAXONOMY",
            "RoboticsSociety_CategoryTaxonomy",
            105,
            5,
            1.9,
            90.2,
            "CategoryTaxonomy_PanelDebate_archive_remap_Evt094"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_locale_label_map_095",
            "locale_label_map_campushackathon",
            "BATCH_ASYNC_JOB_CATEGORYTAXONOMY",
            "DataScienceClub_CategoryTaxonomy",
            164,
            1,
            2.05,
            86.4,
            "CategoryTaxonomy_CampusHackathon_locale_label_map_Evt095"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_slug_canonical_096",
            "slug_canonical_workshoplab",
            "SANDBOX_WEBHOOK_CATEGORYTAXONOMY",
            "AthleticsCouncil_CategoryTaxonomy",
            228,
            2,
            1.0,
            89.6,
            "CategoryTaxonomy_WorkshopLab_slug_canonical_Evt096"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_icon_theme_token_097",
            "icon_theme_token_careerexpo",
            "PDF_RENDER_POOL_CATEGORYTAXONOMY",
            "FinTechForum_CategoryTaxonomy",
            292,
            3,
            1.15,
            84.6,
            "CategoryTaxonomy_CareerExpo_icon_theme_token_Evt097"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_featured_boost_098",
            "featured_boost_alumnisummit",
            "TX_PESSIMISTIC_CATEGORYTAXONOMY",
            "EntrepreneurCell_CategoryTaxonomy",
            81,
            4,
            1.3,
            97.0,
            "CategoryTaxonomy_AlumniSummit_featured_boost_Evt098"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_archive_remap_099",
            "archive_remap_founderpitch",
            "INDEX_COVERED_CATEGORYTAXONOMY",
            "RoboticsSociety_CategoryTaxonomy",
            100,
            5,
            1.45,
            93.6,
            "CategoryTaxonomy_FounderPitch_archive_remap_Evt099"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_locale_label_map_100",
            "locale_label_map_volunteerdrive",
            "WS_FANOUT_SHARD_CATEGORYTAXONOMY",
            "DataScienceClub_CategoryTaxonomy",
            129,
            1,
            1.6,
            90.2,
            "CategoryTaxonomy_VolunteerDrive_locale_label_map_Evt100"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_slug_canonical_101",
            "slug_canonical_cluborientation",
            "BATCH_ASYNC_JOB_CATEGORYTAXONOMY",
            "AthleticsCouncil_CategoryTaxonomy",
            188,
            2,
            1.75,
            86.4,
            "CategoryTaxonomy_ClubOrientation_slug_canonical_Evt101"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_icon_theme_token_102",
            "icon_theme_token_certificationexam",
            "SANDBOX_WEBHOOK_CATEGORYTAXONOMY",
            "FinTechForum_CategoryTaxonomy",
            252,
            3,
            1.9,
            89.6,
            "CategoryTaxonomy_CertificationExam_icon_theme_token_Evt102"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_featured_boost_103",
            "featured_boost_techsymposium",
            "PDF_RENDER_POOL_CATEGORYTAXONOMY",
            "EntrepreneurCell_CategoryTaxonomy",
            316,
            4,
            2.05,
            84.6,
            "CategoryTaxonomy_TechSymposium_featured_boost_Evt103"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_archive_remap_104",
            "archive_remap_culturalfest",
            "TX_PESSIMISTIC_CATEGORYTAXONOMY",
            "RoboticsSociety_CategoryTaxonomy",
            105,
            5,
            1.0,
            97.0,
            "CategoryTaxonomy_CulturalFest_archive_remap_Evt104"
        ));
        entries.add(new CategoryTaxonomyPolicyRule(
            "es_category_taxonomy_locale_label_map_105",
            "locale_label_map_sportsleague",
            "INDEX_COVERED_CATEGORYTAXONOMY",
            "DataScienceClub_CategoryTaxonomy",
            40,
            1,
            1.15,
            93.6,
            "CategoryTaxonomy_SportsLeague_locale_label_map_Evt105"
        ));
        return entries;
    }

    public double computeCategoryTaxonomySlugCanonicalSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CategoryTaxonomy.slug_canonical");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeCategoryTaxonomyIconThemeTokenSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CategoryTaxonomy.icon_theme_token");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeCategoryTaxonomyFeaturedBoostSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CategoryTaxonomy.featured_boost");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeCategoryTaxonomyArchiveRemapSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CategoryTaxonomy.archive_remap");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeCategoryTaxonomyLocaleLabelMapSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CategoryTaxonomy.locale_label_map");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
