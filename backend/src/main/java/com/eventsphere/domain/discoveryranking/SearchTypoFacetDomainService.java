package com.eventsphere.domain.discoveryranking;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class SearchTypoFacetDomainService {

    public record SearchTypoFacetPolicyRule(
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

    public record SearchTypoFacetAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<SearchTypoFacetPolicyRule> violations
    ) {}

    private final Map<String, SearchTypoFacetPolicyRule> policyCatalog = new LinkedHashMap<>();

    public SearchTypoFacetDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<SearchTypoFacetPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public SearchTypoFacetAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<SearchTypoFacetPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new SearchTypoFacetAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<SearchTypoFacetPolicyRule> loadStageAlphaPolicies() {
        List<SearchTypoFacetPolicyRule> entries = new ArrayList<>(22);
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_bm25_title_boost_001",
            "bm25_title_boost_techsymposium",
            "INDEX_COVERED_SEARCHTYPOFACET",
            "RoboticsSociety_SearchTypoFacet",
            44,
            2,
            1.15,
            96.0,
            "SearchTypoFacet_TechSymposium_bm25_title_boost_Evt001"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_synonym_hackathon_002",
            "synonym_hackathon_culturalfest",
            "WS_FANOUT_SHARD_SEARCHTYPOFACET",
            "DataScienceClub_SearchTypoFacet",
            73,
            3,
            1.3,
            92.6,
            "SearchTypoFacet_CulturalFest_synonym_hackathon_Evt002"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_date_window_slice_003",
            "date_window_slice_sportsleague",
            "BATCH_ASYNC_JOB_SEARCHTYPOFACET",
            "AthleticsCouncil_SearchTypoFacet",
            132,
            4,
            1.45,
            88.8,
            "SearchTypoFacet_SportsLeague_date_window_slice_Evt003"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_price_tier_filter_004",
            "price_tier_filter_researchcolloquium",
            "SANDBOX_WEBHOOK_SEARCHTYPOFACET",
            "FinTechForum_SearchTypoFacet",
            196,
            5,
            1.6,
            84.8,
            "SearchTypoFacet_ResearchColloquium_price_tier_filter_Evt004"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_tag_stemmer_005",
            "tag_stemmer_opensourceday",
            "PDF_RENDER_POOL_SEARCHTYPOFACET",
            "EntrepreneurCell_SearchTypoFacet",
            260,
            1,
            1.75,
            79.8,
            "SearchTypoFacet_OpenSourceDay_tag_stemmer_Evt005"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_bm25_title_boost_006",
            "bm25_title_boost_keynoteplenary",
            "TX_PESSIMISTIC_SEARCHTYPOFACET",
            "RoboticsSociety_SearchTypoFacet",
            49,
            2,
            1.9,
            97.0,
            "SearchTypoFacet_KeynotePlenary_bm25_title_boost_Evt006"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_synonym_hackathon_007",
            "synonym_hackathon_paneldebate",
            "INDEX_COVERED_SEARCHTYPOFACET",
            "DataScienceClub_SearchTypoFacet",
            68,
            3,
            2.05,
            96.0,
            "SearchTypoFacet_PanelDebate_synonym_hackathon_Evt007"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_date_window_slice_008",
            "date_window_slice_campushackathon",
            "WS_FANOUT_SHARD_SEARCHTYPOFACET",
            "AthleticsCouncil_SearchTypoFacet",
            97,
            4,
            1.0,
            92.6,
            "SearchTypoFacet_CampusHackathon_date_window_slice_Evt008"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_price_tier_filter_009",
            "price_tier_filter_workshoplab",
            "BATCH_ASYNC_JOB_SEARCHTYPOFACET",
            "FinTechForum_SearchTypoFacet",
            156,
            5,
            1.15,
            88.8,
            "SearchTypoFacet_WorkshopLab_price_tier_filter_Evt009"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_tag_stemmer_010",
            "tag_stemmer_careerexpo",
            "SANDBOX_WEBHOOK_SEARCHTYPOFACET",
            "EntrepreneurCell_SearchTypoFacet",
            220,
            1,
            1.3,
            84.8,
            "SearchTypoFacet_CareerExpo_tag_stemmer_Evt010"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_bm25_title_boost_011",
            "bm25_title_boost_alumnisummit",
            "PDF_RENDER_POOL_SEARCHTYPOFACET",
            "RoboticsSociety_SearchTypoFacet",
            284,
            2,
            1.45,
            79.8,
            "SearchTypoFacet_AlumniSummit_bm25_title_boost_Evt011"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_synonym_hackathon_012",
            "synonym_hackathon_founderpitch",
            "TX_PESSIMISTIC_SEARCHTYPOFACET",
            "DataScienceClub_SearchTypoFacet",
            73,
            3,
            1.6,
            97.0,
            "SearchTypoFacet_FounderPitch_synonym_hackathon_Evt012"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_date_window_slice_013",
            "date_window_slice_volunteerdrive",
            "INDEX_COVERED_SEARCHTYPOFACET",
            "AthleticsCouncil_SearchTypoFacet",
            92,
            4,
            1.75,
            96.0,
            "SearchTypoFacet_VolunteerDrive_date_window_slice_Evt013"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_price_tier_filter_014",
            "price_tier_filter_cluborientation",
            "WS_FANOUT_SHARD_SEARCHTYPOFACET",
            "FinTechForum_SearchTypoFacet",
            121,
            5,
            1.9,
            92.6,
            "SearchTypoFacet_ClubOrientation_price_tier_filter_Evt014"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_tag_stemmer_015",
            "tag_stemmer_certificationexam",
            "BATCH_ASYNC_JOB_SEARCHTYPOFACET",
            "EntrepreneurCell_SearchTypoFacet",
            180,
            1,
            2.05,
            88.8,
            "SearchTypoFacet_CertificationExam_tag_stemmer_Evt015"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_bm25_title_boost_016",
            "bm25_title_boost_techsymposium",
            "SANDBOX_WEBHOOK_SEARCHTYPOFACET",
            "RoboticsSociety_SearchTypoFacet",
            244,
            2,
            1.0,
            84.8,
            "SearchTypoFacet_TechSymposium_bm25_title_boost_Evt016"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_synonym_hackathon_017",
            "synonym_hackathon_culturalfest",
            "PDF_RENDER_POOL_SEARCHTYPOFACET",
            "DataScienceClub_SearchTypoFacet",
            308,
            3,
            1.15,
            79.8,
            "SearchTypoFacet_CulturalFest_synonym_hackathon_Evt017"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_date_window_slice_018",
            "date_window_slice_sportsleague",
            "TX_PESSIMISTIC_SEARCHTYPOFACET",
            "AthleticsCouncil_SearchTypoFacet",
            97,
            4,
            1.3,
            97.0,
            "SearchTypoFacet_SportsLeague_date_window_slice_Evt018"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_price_tier_filter_019",
            "price_tier_filter_researchcolloquium",
            "INDEX_COVERED_SEARCHTYPOFACET",
            "FinTechForum_SearchTypoFacet",
            116,
            5,
            1.45,
            96.0,
            "SearchTypoFacet_ResearchColloquium_price_tier_filter_Evt019"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_tag_stemmer_020",
            "tag_stemmer_opensourceday",
            "WS_FANOUT_SHARD_SEARCHTYPOFACET",
            "EntrepreneurCell_SearchTypoFacet",
            145,
            1,
            1.6,
            92.6,
            "SearchTypoFacet_OpenSourceDay_tag_stemmer_Evt020"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_bm25_title_boost_021",
            "bm25_title_boost_keynoteplenary",
            "BATCH_ASYNC_JOB_SEARCHTYPOFACET",
            "RoboticsSociety_SearchTypoFacet",
            120,
            2,
            1.75,
            88.8,
            "SearchTypoFacet_KeynotePlenary_bm25_title_boost_Evt021"
        ));
        return entries;
    }

    private static List<SearchTypoFacetPolicyRule> loadStageBetaPolicies() {
        List<SearchTypoFacetPolicyRule> entries = new ArrayList<>(22);
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_synonym_hackathon_022",
            "synonym_hackathon_researchcolloquium",
            "PDF_RENDER_POOL_SEARCHTYPOFACET",
            "DesignCollective_SearchTypoFacet",
            244,
            3,
            1.9,
            81.0,
            "SearchTypoFacet_ResearchColloquium_synonym_hackathon_Evt022"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_date_window_slice_023",
            "date_window_slice_opensourceday",
            "TX_PESSIMISTIC_SEARCHTYPOFACET",
            "CloudNativeChapter_SearchTypoFacet",
            33,
            4,
            2.05,
            93.5,
            "SearchTypoFacet_OpenSourceDay_date_window_slice_Evt023"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_price_tier_filter_024",
            "price_tier_filter_keynoteplenary",
            "INDEX_COVERED_SEARCHTYPOFACET",
            "EngineeringGuild_SearchTypoFacet",
            52,
            5,
            1.0,
            97.0,
            "SearchTypoFacet_KeynotePlenary_price_tier_filter_Evt024"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_tag_stemmer_025",
            "tag_stemmer_paneldebate",
            "WS_FANOUT_SHARD_SEARCHTYPOFACET",
            "CyberDefenseLab_SearchTypoFacet",
            81,
            1,
            1.15,
            93.8,
            "SearchTypoFacet_PanelDebate_tag_stemmer_Evt025"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_bm25_title_boost_026",
            "bm25_title_boost_campushackathon",
            "BATCH_ASYNC_JOB_SEARCHTYPOFACET",
            "DebateUnion_SearchTypoFacet",
            140,
            2,
            1.3,
            90.0,
            "SearchTypoFacet_CampusHackathon_bm25_title_boost_Evt026"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_synonym_hackathon_027",
            "synonym_hackathon_workshoplab",
            "SANDBOX_WEBHOOK_SEARCHTYPOFACET",
            "DesignCollective_SearchTypoFacet",
            204,
            3,
            1.45,
            86.0,
            "SearchTypoFacet_WorkshopLab_synonym_hackathon_Evt027"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_date_window_slice_028",
            "date_window_slice_careerexpo",
            "PDF_RENDER_POOL_SEARCHTYPOFACET",
            "CloudNativeChapter_SearchTypoFacet",
            268,
            4,
            1.6,
            81.0,
            "SearchTypoFacet_CareerExpo_date_window_slice_Evt028"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_price_tier_filter_029",
            "price_tier_filter_alumnisummit",
            "TX_PESSIMISTIC_SEARCHTYPOFACET",
            "EngineeringGuild_SearchTypoFacet",
            57,
            5,
            1.75,
            93.5,
            "SearchTypoFacet_AlumniSummit_price_tier_filter_Evt029"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_tag_stemmer_030",
            "tag_stemmer_founderpitch",
            "INDEX_COVERED_SEARCHTYPOFACET",
            "CyberDefenseLab_SearchTypoFacet",
            76,
            1,
            1.9,
            97.0,
            "SearchTypoFacet_FounderPitch_tag_stemmer_Evt030"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_bm25_title_boost_031",
            "bm25_title_boost_volunteerdrive",
            "WS_FANOUT_SHARD_SEARCHTYPOFACET",
            "DebateUnion_SearchTypoFacet",
            105,
            2,
            2.05,
            93.8,
            "SearchTypoFacet_VolunteerDrive_bm25_title_boost_Evt031"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_synonym_hackathon_032",
            "synonym_hackathon_cluborientation",
            "BATCH_ASYNC_JOB_SEARCHTYPOFACET",
            "DesignCollective_SearchTypoFacet",
            164,
            3,
            1.0,
            90.0,
            "SearchTypoFacet_ClubOrientation_synonym_hackathon_Evt032"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_date_window_slice_033",
            "date_window_slice_certificationexam",
            "SANDBOX_WEBHOOK_SEARCHTYPOFACET",
            "CloudNativeChapter_SearchTypoFacet",
            228,
            4,
            1.15,
            86.0,
            "SearchTypoFacet_CertificationExam_date_window_slice_Evt033"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_price_tier_filter_034",
            "price_tier_filter_techsymposium",
            "PDF_RENDER_POOL_SEARCHTYPOFACET",
            "EngineeringGuild_SearchTypoFacet",
            292,
            5,
            1.3,
            81.0,
            "SearchTypoFacet_TechSymposium_price_tier_filter_Evt034"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_tag_stemmer_035",
            "tag_stemmer_culturalfest",
            "TX_PESSIMISTIC_SEARCHTYPOFACET",
            "CyberDefenseLab_SearchTypoFacet",
            81,
            1,
            1.45,
            93.5,
            "SearchTypoFacet_CulturalFest_tag_stemmer_Evt035"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_bm25_title_boost_036",
            "bm25_title_boost_sportsleague",
            "INDEX_COVERED_SEARCHTYPOFACET",
            "DebateUnion_SearchTypoFacet",
            100,
            2,
            1.6,
            97.0,
            "SearchTypoFacet_SportsLeague_bm25_title_boost_Evt036"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_synonym_hackathon_037",
            "synonym_hackathon_researchcolloquium",
            "WS_FANOUT_SHARD_SEARCHTYPOFACET",
            "DesignCollective_SearchTypoFacet",
            129,
            3,
            1.75,
            93.8,
            "SearchTypoFacet_ResearchColloquium_synonym_hackathon_Evt037"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_date_window_slice_038",
            "date_window_slice_opensourceday",
            "BATCH_ASYNC_JOB_SEARCHTYPOFACET",
            "CloudNativeChapter_SearchTypoFacet",
            188,
            4,
            1.9,
            90.0,
            "SearchTypoFacet_OpenSourceDay_date_window_slice_Evt038"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_price_tier_filter_039",
            "price_tier_filter_keynoteplenary",
            "SANDBOX_WEBHOOK_SEARCHTYPOFACET",
            "EngineeringGuild_SearchTypoFacet",
            252,
            5,
            2.05,
            86.0,
            "SearchTypoFacet_KeynotePlenary_price_tier_filter_Evt039"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_tag_stemmer_040",
            "tag_stemmer_paneldebate",
            "PDF_RENDER_POOL_SEARCHTYPOFACET",
            "CyberDefenseLab_SearchTypoFacet",
            316,
            1,
            1.0,
            81.0,
            "SearchTypoFacet_PanelDebate_tag_stemmer_Evt040"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_bm25_title_boost_041",
            "bm25_title_boost_campushackathon",
            "TX_PESSIMISTIC_SEARCHTYPOFACET",
            "DebateUnion_SearchTypoFacet",
            105,
            2,
            1.15,
            93.5,
            "SearchTypoFacet_CampusHackathon_bm25_title_boost_Evt041"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_synonym_hackathon_042",
            "synonym_hackathon_workshoplab",
            "INDEX_COVERED_SEARCHTYPOFACET",
            "DesignCollective_SearchTypoFacet",
            40,
            3,
            1.3,
            97.0,
            "SearchTypoFacet_WorkshopLab_synonym_hackathon_Evt042"
        ));
        return entries;
    }

    private static List<SearchTypoFacetPolicyRule> loadStageGammaPolicies() {
        List<SearchTypoFacetPolicyRule> entries = new ArrayList<>(22);
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_date_window_slice_043",
            "date_window_slice_paneldebate",
            "BATCH_ASYNC_JOB_SEARCHTYPOFACET",
            "FinTechForum_SearchTypoFacet",
            124,
            4,
            1.45,
            91.2,
            "SearchTypoFacet_PanelDebate_date_window_slice_Evt043"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_price_tier_filter_044",
            "price_tier_filter_campushackathon",
            "SANDBOX_WEBHOOK_SEARCHTYPOFACET",
            "EntrepreneurCell_SearchTypoFacet",
            188,
            5,
            1.6,
            87.2,
            "SearchTypoFacet_CampusHackathon_price_tier_filter_Evt044"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_tag_stemmer_045",
            "tag_stemmer_workshoplab",
            "PDF_RENDER_POOL_SEARCHTYPOFACET",
            "RoboticsSociety_SearchTypoFacet",
            252,
            1,
            1.75,
            82.2,
            "SearchTypoFacet_WorkshopLab_tag_stemmer_Evt045"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_bm25_title_boost_046",
            "bm25_title_boost_careerexpo",
            "TX_PESSIMISTIC_SEARCHTYPOFACET",
            "DataScienceClub_SearchTypoFacet",
            41,
            2,
            1.9,
            94.7,
            "SearchTypoFacet_CareerExpo_bm25_title_boost_Evt046"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_synonym_hackathon_047",
            "synonym_hackathon_alumnisummit",
            "INDEX_COVERED_SEARCHTYPOFACET",
            "AthleticsCouncil_SearchTypoFacet",
            60,
            3,
            2.05,
            91.2,
            "SearchTypoFacet_AlumniSummit_synonym_hackathon_Evt047"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_date_window_slice_048",
            "date_window_slice_founderpitch",
            "WS_FANOUT_SHARD_SEARCHTYPOFACET",
            "FinTechForum_SearchTypoFacet",
            89,
            4,
            1.0,
            95.0,
            "SearchTypoFacet_FounderPitch_date_window_slice_Evt048"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_price_tier_filter_049",
            "price_tier_filter_volunteerdrive",
            "BATCH_ASYNC_JOB_SEARCHTYPOFACET",
            "EntrepreneurCell_SearchTypoFacet",
            148,
            5,
            1.15,
            91.2,
            "SearchTypoFacet_VolunteerDrive_price_tier_filter_Evt049"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_tag_stemmer_050",
            "tag_stemmer_cluborientation",
            "SANDBOX_WEBHOOK_SEARCHTYPOFACET",
            "RoboticsSociety_SearchTypoFacet",
            212,
            1,
            1.3,
            87.2,
            "SearchTypoFacet_ClubOrientation_tag_stemmer_Evt050"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_bm25_title_boost_051",
            "bm25_title_boost_certificationexam",
            "PDF_RENDER_POOL_SEARCHTYPOFACET",
            "DataScienceClub_SearchTypoFacet",
            276,
            2,
            1.45,
            82.2,
            "SearchTypoFacet_CertificationExam_bm25_title_boost_Evt051"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_synonym_hackathon_052",
            "synonym_hackathon_techsymposium",
            "TX_PESSIMISTIC_SEARCHTYPOFACET",
            "AthleticsCouncil_SearchTypoFacet",
            65,
            3,
            1.6,
            94.7,
            "SearchTypoFacet_TechSymposium_synonym_hackathon_Evt052"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_date_window_slice_053",
            "date_window_slice_culturalfest",
            "INDEX_COVERED_SEARCHTYPOFACET",
            "FinTechForum_SearchTypoFacet",
            84,
            4,
            1.75,
            91.2,
            "SearchTypoFacet_CulturalFest_date_window_slice_Evt053"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_price_tier_filter_054",
            "price_tier_filter_sportsleague",
            "WS_FANOUT_SHARD_SEARCHTYPOFACET",
            "EntrepreneurCell_SearchTypoFacet",
            113,
            5,
            1.9,
            95.0,
            "SearchTypoFacet_SportsLeague_price_tier_filter_Evt054"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_tag_stemmer_055",
            "tag_stemmer_researchcolloquium",
            "BATCH_ASYNC_JOB_SEARCHTYPOFACET",
            "RoboticsSociety_SearchTypoFacet",
            172,
            1,
            2.05,
            91.2,
            "SearchTypoFacet_ResearchColloquium_tag_stemmer_Evt055"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_bm25_title_boost_056",
            "bm25_title_boost_opensourceday",
            "SANDBOX_WEBHOOK_SEARCHTYPOFACET",
            "DataScienceClub_SearchTypoFacet",
            236,
            2,
            1.0,
            87.2,
            "SearchTypoFacet_OpenSourceDay_bm25_title_boost_Evt056"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_synonym_hackathon_057",
            "synonym_hackathon_keynoteplenary",
            "PDF_RENDER_POOL_SEARCHTYPOFACET",
            "AthleticsCouncil_SearchTypoFacet",
            300,
            3,
            1.15,
            82.2,
            "SearchTypoFacet_KeynotePlenary_synonym_hackathon_Evt057"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_date_window_slice_058",
            "date_window_slice_paneldebate",
            "TX_PESSIMISTIC_SEARCHTYPOFACET",
            "FinTechForum_SearchTypoFacet",
            89,
            4,
            1.3,
            94.7,
            "SearchTypoFacet_PanelDebate_date_window_slice_Evt058"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_price_tier_filter_059",
            "price_tier_filter_campushackathon",
            "INDEX_COVERED_SEARCHTYPOFACET",
            "EntrepreneurCell_SearchTypoFacet",
            108,
            5,
            1.45,
            91.2,
            "SearchTypoFacet_CampusHackathon_price_tier_filter_Evt059"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_tag_stemmer_060",
            "tag_stemmer_workshoplab",
            "WS_FANOUT_SHARD_SEARCHTYPOFACET",
            "RoboticsSociety_SearchTypoFacet",
            137,
            1,
            1.6,
            95.0,
            "SearchTypoFacet_WorkshopLab_tag_stemmer_Evt060"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_bm25_title_boost_061",
            "bm25_title_boost_careerexpo",
            "BATCH_ASYNC_JOB_SEARCHTYPOFACET",
            "DataScienceClub_SearchTypoFacet",
            196,
            2,
            1.75,
            91.2,
            "SearchTypoFacet_CareerExpo_bm25_title_boost_Evt061"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_synonym_hackathon_062",
            "synonym_hackathon_alumnisummit",
            "SANDBOX_WEBHOOK_SEARCHTYPOFACET",
            "AthleticsCouncil_SearchTypoFacet",
            260,
            3,
            1.9,
            87.2,
            "SearchTypoFacet_AlumniSummit_synonym_hackathon_Evt062"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_date_window_slice_063",
            "date_window_slice_founderpitch",
            "PDF_RENDER_POOL_SEARCHTYPOFACET",
            "FinTechForum_SearchTypoFacet",
            240,
            4,
            2.05,
            82.2,
            "SearchTypoFacet_FounderPitch_date_window_slice_Evt063"
        ));
        return entries;
    }

    private static List<SearchTypoFacetPolicyRule> loadStageDeltaPolicies() {
        List<SearchTypoFacetPolicyRule> entries = new ArrayList<>(22);
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_price_tier_filter_064",
            "price_tier_filter_careerexpo",
            "INDEX_COVERED_SEARCHTYPOFACET",
            "CyberDefenseLab_SearchTypoFacet",
            44,
            5,
            1.0,
            92.4,
            "SearchTypoFacet_CareerExpo_price_tier_filter_Evt064"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_tag_stemmer_065",
            "tag_stemmer_alumnisummit",
            "WS_FANOUT_SHARD_SEARCHTYPOFACET",
            "DebateUnion_SearchTypoFacet",
            73,
            1,
            1.15,
            89.0,
            "SearchTypoFacet_AlumniSummit_tag_stemmer_Evt065"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_bm25_title_boost_066",
            "bm25_title_boost_founderpitch",
            "BATCH_ASYNC_JOB_SEARCHTYPOFACET",
            "DesignCollective_SearchTypoFacet",
            132,
            2,
            1.3,
            92.4,
            "SearchTypoFacet_FounderPitch_bm25_title_boost_Evt066"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_synonym_hackathon_067",
            "synonym_hackathon_volunteerdrive",
            "SANDBOX_WEBHOOK_SEARCHTYPOFACET",
            "CloudNativeChapter_SearchTypoFacet",
            196,
            3,
            1.45,
            88.4,
            "SearchTypoFacet_VolunteerDrive_synonym_hackathon_Evt067"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_date_window_slice_068",
            "date_window_slice_cluborientation",
            "PDF_RENDER_POOL_SEARCHTYPOFACET",
            "EngineeringGuild_SearchTypoFacet",
            260,
            4,
            1.6,
            83.4,
            "SearchTypoFacet_ClubOrientation_date_window_slice_Evt068"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_price_tier_filter_069",
            "price_tier_filter_certificationexam",
            "TX_PESSIMISTIC_SEARCHTYPOFACET",
            "CyberDefenseLab_SearchTypoFacet",
            49,
            5,
            1.75,
            95.9,
            "SearchTypoFacet_CertificationExam_price_tier_filter_Evt069"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_tag_stemmer_070",
            "tag_stemmer_techsymposium",
            "INDEX_COVERED_SEARCHTYPOFACET",
            "DebateUnion_SearchTypoFacet",
            68,
            1,
            1.9,
            92.4,
            "SearchTypoFacet_TechSymposium_tag_stemmer_Evt070"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_bm25_title_boost_071",
            "bm25_title_boost_culturalfest",
            "WS_FANOUT_SHARD_SEARCHTYPOFACET",
            "DesignCollective_SearchTypoFacet",
            97,
            2,
            2.05,
            89.0,
            "SearchTypoFacet_CulturalFest_bm25_title_boost_Evt071"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_synonym_hackathon_072",
            "synonym_hackathon_sportsleague",
            "BATCH_ASYNC_JOB_SEARCHTYPOFACET",
            "CloudNativeChapter_SearchTypoFacet",
            156,
            3,
            1.0,
            92.4,
            "SearchTypoFacet_SportsLeague_synonym_hackathon_Evt072"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_date_window_slice_073",
            "date_window_slice_researchcolloquium",
            "SANDBOX_WEBHOOK_SEARCHTYPOFACET",
            "EngineeringGuild_SearchTypoFacet",
            220,
            4,
            1.15,
            88.4,
            "SearchTypoFacet_ResearchColloquium_date_window_slice_Evt073"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_price_tier_filter_074",
            "price_tier_filter_opensourceday",
            "PDF_RENDER_POOL_SEARCHTYPOFACET",
            "CyberDefenseLab_SearchTypoFacet",
            284,
            5,
            1.3,
            83.4,
            "SearchTypoFacet_OpenSourceDay_price_tier_filter_Evt074"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_tag_stemmer_075",
            "tag_stemmer_keynoteplenary",
            "TX_PESSIMISTIC_SEARCHTYPOFACET",
            "DebateUnion_SearchTypoFacet",
            73,
            1,
            1.45,
            95.9,
            "SearchTypoFacet_KeynotePlenary_tag_stemmer_Evt075"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_bm25_title_boost_076",
            "bm25_title_boost_paneldebate",
            "INDEX_COVERED_SEARCHTYPOFACET",
            "DesignCollective_SearchTypoFacet",
            92,
            2,
            1.6,
            92.4,
            "SearchTypoFacet_PanelDebate_bm25_title_boost_Evt076"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_synonym_hackathon_077",
            "synonym_hackathon_campushackathon",
            "WS_FANOUT_SHARD_SEARCHTYPOFACET",
            "CloudNativeChapter_SearchTypoFacet",
            121,
            3,
            1.75,
            89.0,
            "SearchTypoFacet_CampusHackathon_synonym_hackathon_Evt077"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_date_window_slice_078",
            "date_window_slice_workshoplab",
            "BATCH_ASYNC_JOB_SEARCHTYPOFACET",
            "EngineeringGuild_SearchTypoFacet",
            180,
            4,
            1.9,
            92.4,
            "SearchTypoFacet_WorkshopLab_date_window_slice_Evt078"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_price_tier_filter_079",
            "price_tier_filter_careerexpo",
            "SANDBOX_WEBHOOK_SEARCHTYPOFACET",
            "CyberDefenseLab_SearchTypoFacet",
            244,
            5,
            2.05,
            88.4,
            "SearchTypoFacet_CareerExpo_price_tier_filter_Evt079"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_tag_stemmer_080",
            "tag_stemmer_alumnisummit",
            "PDF_RENDER_POOL_SEARCHTYPOFACET",
            "DebateUnion_SearchTypoFacet",
            308,
            1,
            1.0,
            83.4,
            "SearchTypoFacet_AlumniSummit_tag_stemmer_Evt080"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_bm25_title_boost_081",
            "bm25_title_boost_founderpitch",
            "TX_PESSIMISTIC_SEARCHTYPOFACET",
            "DesignCollective_SearchTypoFacet",
            97,
            2,
            1.15,
            95.9,
            "SearchTypoFacet_FounderPitch_bm25_title_boost_Evt081"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_synonym_hackathon_082",
            "synonym_hackathon_volunteerdrive",
            "INDEX_COVERED_SEARCHTYPOFACET",
            "CloudNativeChapter_SearchTypoFacet",
            116,
            3,
            1.3,
            92.4,
            "SearchTypoFacet_VolunteerDrive_synonym_hackathon_Evt082"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_date_window_slice_083",
            "date_window_slice_cluborientation",
            "WS_FANOUT_SHARD_SEARCHTYPOFACET",
            "EngineeringGuild_SearchTypoFacet",
            145,
            4,
            1.45,
            89.0,
            "SearchTypoFacet_ClubOrientation_date_window_slice_Evt083"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_price_tier_filter_084",
            "price_tier_filter_certificationexam",
            "BATCH_ASYNC_JOB_SEARCHTYPOFACET",
            "CyberDefenseLab_SearchTypoFacet",
            120,
            5,
            1.6,
            92.4,
            "SearchTypoFacet_CertificationExam_price_tier_filter_Evt084"
        ));
        return entries;
    }

    private static List<SearchTypoFacetPolicyRule> loadStageEpsilonPolicies() {
        List<SearchTypoFacetPolicyRule> entries = new ArrayList<>(22);
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_tag_stemmer_085",
            "tag_stemmer_volunteerdrive",
            "PDF_RENDER_POOL_SEARCHTYPOFACET",
            "DataScienceClub_SearchTypoFacet",
            244,
            1,
            1.75,
            84.6,
            "SearchTypoFacet_VolunteerDrive_tag_stemmer_Evt085"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_bm25_title_boost_086",
            "bm25_title_boost_cluborientation",
            "TX_PESSIMISTIC_SEARCHTYPOFACET",
            "AthleticsCouncil_SearchTypoFacet",
            33,
            2,
            1.9,
            97.0,
            "SearchTypoFacet_ClubOrientation_bm25_title_boost_Evt086"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_synonym_hackathon_087",
            "synonym_hackathon_certificationexam",
            "INDEX_COVERED_SEARCHTYPOFACET",
            "FinTechForum_SearchTypoFacet",
            52,
            3,
            2.05,
            93.6,
            "SearchTypoFacet_CertificationExam_synonym_hackathon_Evt087"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_date_window_slice_088",
            "date_window_slice_techsymposium",
            "WS_FANOUT_SHARD_SEARCHTYPOFACET",
            "EntrepreneurCell_SearchTypoFacet",
            81,
            4,
            1.0,
            90.2,
            "SearchTypoFacet_TechSymposium_date_window_slice_Evt088"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_price_tier_filter_089",
            "price_tier_filter_culturalfest",
            "BATCH_ASYNC_JOB_SEARCHTYPOFACET",
            "RoboticsSociety_SearchTypoFacet",
            140,
            5,
            1.15,
            86.4,
            "SearchTypoFacet_CulturalFest_price_tier_filter_Evt089"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_tag_stemmer_090",
            "tag_stemmer_sportsleague",
            "SANDBOX_WEBHOOK_SEARCHTYPOFACET",
            "DataScienceClub_SearchTypoFacet",
            204,
            1,
            1.3,
            89.6,
            "SearchTypoFacet_SportsLeague_tag_stemmer_Evt090"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_bm25_title_boost_091",
            "bm25_title_boost_researchcolloquium",
            "PDF_RENDER_POOL_SEARCHTYPOFACET",
            "AthleticsCouncil_SearchTypoFacet",
            268,
            2,
            1.45,
            84.6,
            "SearchTypoFacet_ResearchColloquium_bm25_title_boost_Evt091"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_synonym_hackathon_092",
            "synonym_hackathon_opensourceday",
            "TX_PESSIMISTIC_SEARCHTYPOFACET",
            "FinTechForum_SearchTypoFacet",
            57,
            3,
            1.6,
            97.0,
            "SearchTypoFacet_OpenSourceDay_synonym_hackathon_Evt092"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_date_window_slice_093",
            "date_window_slice_keynoteplenary",
            "INDEX_COVERED_SEARCHTYPOFACET",
            "EntrepreneurCell_SearchTypoFacet",
            76,
            4,
            1.75,
            93.6,
            "SearchTypoFacet_KeynotePlenary_date_window_slice_Evt093"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_price_tier_filter_094",
            "price_tier_filter_paneldebate",
            "WS_FANOUT_SHARD_SEARCHTYPOFACET",
            "RoboticsSociety_SearchTypoFacet",
            105,
            5,
            1.9,
            90.2,
            "SearchTypoFacet_PanelDebate_price_tier_filter_Evt094"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_tag_stemmer_095",
            "tag_stemmer_campushackathon",
            "BATCH_ASYNC_JOB_SEARCHTYPOFACET",
            "DataScienceClub_SearchTypoFacet",
            164,
            1,
            2.05,
            86.4,
            "SearchTypoFacet_CampusHackathon_tag_stemmer_Evt095"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_bm25_title_boost_096",
            "bm25_title_boost_workshoplab",
            "SANDBOX_WEBHOOK_SEARCHTYPOFACET",
            "AthleticsCouncil_SearchTypoFacet",
            228,
            2,
            1.0,
            89.6,
            "SearchTypoFacet_WorkshopLab_bm25_title_boost_Evt096"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_synonym_hackathon_097",
            "synonym_hackathon_careerexpo",
            "PDF_RENDER_POOL_SEARCHTYPOFACET",
            "FinTechForum_SearchTypoFacet",
            292,
            3,
            1.15,
            84.6,
            "SearchTypoFacet_CareerExpo_synonym_hackathon_Evt097"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_date_window_slice_098",
            "date_window_slice_alumnisummit",
            "TX_PESSIMISTIC_SEARCHTYPOFACET",
            "EntrepreneurCell_SearchTypoFacet",
            81,
            4,
            1.3,
            97.0,
            "SearchTypoFacet_AlumniSummit_date_window_slice_Evt098"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_price_tier_filter_099",
            "price_tier_filter_founderpitch",
            "INDEX_COVERED_SEARCHTYPOFACET",
            "RoboticsSociety_SearchTypoFacet",
            100,
            5,
            1.45,
            93.6,
            "SearchTypoFacet_FounderPitch_price_tier_filter_Evt099"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_tag_stemmer_100",
            "tag_stemmer_volunteerdrive",
            "WS_FANOUT_SHARD_SEARCHTYPOFACET",
            "DataScienceClub_SearchTypoFacet",
            129,
            1,
            1.6,
            90.2,
            "SearchTypoFacet_VolunteerDrive_tag_stemmer_Evt100"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_bm25_title_boost_101",
            "bm25_title_boost_cluborientation",
            "BATCH_ASYNC_JOB_SEARCHTYPOFACET",
            "AthleticsCouncil_SearchTypoFacet",
            188,
            2,
            1.75,
            86.4,
            "SearchTypoFacet_ClubOrientation_bm25_title_boost_Evt101"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_synonym_hackathon_102",
            "synonym_hackathon_certificationexam",
            "SANDBOX_WEBHOOK_SEARCHTYPOFACET",
            "FinTechForum_SearchTypoFacet",
            252,
            3,
            1.9,
            89.6,
            "SearchTypoFacet_CertificationExam_synonym_hackathon_Evt102"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_date_window_slice_103",
            "date_window_slice_techsymposium",
            "PDF_RENDER_POOL_SEARCHTYPOFACET",
            "EntrepreneurCell_SearchTypoFacet",
            316,
            4,
            2.05,
            84.6,
            "SearchTypoFacet_TechSymposium_date_window_slice_Evt103"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_price_tier_filter_104",
            "price_tier_filter_culturalfest",
            "TX_PESSIMISTIC_SEARCHTYPOFACET",
            "RoboticsSociety_SearchTypoFacet",
            105,
            5,
            1.0,
            97.0,
            "SearchTypoFacet_CulturalFest_price_tier_filter_Evt104"
        ));
        entries.add(new SearchTypoFacetPolicyRule(
            "es_search_typo_facet_tag_stemmer_105",
            "tag_stemmer_sportsleague",
            "INDEX_COVERED_SEARCHTYPOFACET",
            "DataScienceClub_SearchTypoFacet",
            40,
            1,
            1.15,
            93.6,
            "SearchTypoFacet_SportsLeague_tag_stemmer_Evt105"
        ));
        return entries;
    }

    public double computeSearchTypoFacetBm25TitleBoostSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SearchTypoFacet.bm25_title_boost");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeSearchTypoFacetSynonymHackathonSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SearchTypoFacet.synonym_hackathon");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeSearchTypoFacetDateWindowSliceSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SearchTypoFacet.date_window_slice");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeSearchTypoFacetPriceTierFilterSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SearchTypoFacet.price_tier_filter");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeSearchTypoFacetTagStemmerSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SearchTypoFacet.tag_stemmer");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
