package com.eventsphere.domain.discoveryranking;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class GeoRadiusMatcherDomainService {

    public record GeoRadiusMatcherPolicyRule(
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

    public record GeoRadiusMatcherAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<GeoRadiusMatcherPolicyRule> violations
    ) {}

    private final Map<String, GeoRadiusMatcherPolicyRule> policyCatalog = new LinkedHashMap<>();

    public GeoRadiusMatcherDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<GeoRadiusMatcherPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public GeoRadiusMatcherAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<GeoRadiusMatcherPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new GeoRadiusMatcherAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<GeoRadiusMatcherPolicyRule> loadStageAlphaPolicies() {
        List<GeoRadiusMatcherPolicyRule> entries = new ArrayList<>(22);
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_haversine_campus_001",
            "haversine_campus_techsymposium",
            "INDEX_COVERED_GEORADIUSMATCHER",
            "RoboticsSociety_GeoRadiusMatcher",
            44,
            2,
            1.15,
            96.0,
            "GeoRadiusMatcher_TechSymposium_haversine_campus_Evt001"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_transit_distance_002",
            "transit_distance_culturalfest",
            "WS_FANOUT_SHARD_GEORADIUSMATCHER",
            "DataScienceClub_GeoRadiusMatcher",
            73,
            3,
            1.3,
            92.6,
            "GeoRadiusMatcher_CulturalFest_transit_distance_Evt002"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_hybrid_stream_tag_003",
            "hybrid_stream_tag_sportsleague",
            "BATCH_ASYNC_JOB_GEORADIUSMATCHER",
            "AthleticsCouncil_GeoRadiusMatcher",
            132,
            4,
            1.45,
            88.8,
            "GeoRadiusMatcher_SportsLeague_hybrid_stream_tag_Evt003"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_venue_cluster_grid_004",
            "venue_cluster_grid_researchcolloquium",
            "SANDBOX_WEBHOOK_GEORADIUSMATCHER",
            "FinTechForum_GeoRadiusMatcher",
            196,
            5,
            1.6,
            84.8,
            "GeoRadiusMatcher_ResearchColloquium_venue_cluster_grid_Evt004"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_accessibility_pin_005",
            "accessibility_pin_opensourceday",
            "PDF_RENDER_POOL_GEORADIUSMATCHER",
            "EntrepreneurCell_GeoRadiusMatcher",
            260,
            1,
            1.75,
            79.8,
            "GeoRadiusMatcher_OpenSourceDay_accessibility_pin_Evt005"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_haversine_campus_006",
            "haversine_campus_keynoteplenary",
            "TX_PESSIMISTIC_GEORADIUSMATCHER",
            "RoboticsSociety_GeoRadiusMatcher",
            49,
            2,
            1.9,
            97.0,
            "GeoRadiusMatcher_KeynotePlenary_haversine_campus_Evt006"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_transit_distance_007",
            "transit_distance_paneldebate",
            "INDEX_COVERED_GEORADIUSMATCHER",
            "DataScienceClub_GeoRadiusMatcher",
            68,
            3,
            2.05,
            96.0,
            "GeoRadiusMatcher_PanelDebate_transit_distance_Evt007"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_hybrid_stream_tag_008",
            "hybrid_stream_tag_campushackathon",
            "WS_FANOUT_SHARD_GEORADIUSMATCHER",
            "AthleticsCouncil_GeoRadiusMatcher",
            97,
            4,
            1.0,
            92.6,
            "GeoRadiusMatcher_CampusHackathon_hybrid_stream_tag_Evt008"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_venue_cluster_grid_009",
            "venue_cluster_grid_workshoplab",
            "BATCH_ASYNC_JOB_GEORADIUSMATCHER",
            "FinTechForum_GeoRadiusMatcher",
            156,
            5,
            1.15,
            88.8,
            "GeoRadiusMatcher_WorkshopLab_venue_cluster_grid_Evt009"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_accessibility_pin_010",
            "accessibility_pin_careerexpo",
            "SANDBOX_WEBHOOK_GEORADIUSMATCHER",
            "EntrepreneurCell_GeoRadiusMatcher",
            220,
            1,
            1.3,
            84.8,
            "GeoRadiusMatcher_CareerExpo_accessibility_pin_Evt010"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_haversine_campus_011",
            "haversine_campus_alumnisummit",
            "PDF_RENDER_POOL_GEORADIUSMATCHER",
            "RoboticsSociety_GeoRadiusMatcher",
            284,
            2,
            1.45,
            79.8,
            "GeoRadiusMatcher_AlumniSummit_haversine_campus_Evt011"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_transit_distance_012",
            "transit_distance_founderpitch",
            "TX_PESSIMISTIC_GEORADIUSMATCHER",
            "DataScienceClub_GeoRadiusMatcher",
            73,
            3,
            1.6,
            97.0,
            "GeoRadiusMatcher_FounderPitch_transit_distance_Evt012"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_hybrid_stream_tag_013",
            "hybrid_stream_tag_volunteerdrive",
            "INDEX_COVERED_GEORADIUSMATCHER",
            "AthleticsCouncil_GeoRadiusMatcher",
            92,
            4,
            1.75,
            96.0,
            "GeoRadiusMatcher_VolunteerDrive_hybrid_stream_tag_Evt013"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_venue_cluster_grid_014",
            "venue_cluster_grid_cluborientation",
            "WS_FANOUT_SHARD_GEORADIUSMATCHER",
            "FinTechForum_GeoRadiusMatcher",
            121,
            5,
            1.9,
            92.6,
            "GeoRadiusMatcher_ClubOrientation_venue_cluster_grid_Evt014"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_accessibility_pin_015",
            "accessibility_pin_certificationexam",
            "BATCH_ASYNC_JOB_GEORADIUSMATCHER",
            "EntrepreneurCell_GeoRadiusMatcher",
            180,
            1,
            2.05,
            88.8,
            "GeoRadiusMatcher_CertificationExam_accessibility_pin_Evt015"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_haversine_campus_016",
            "haversine_campus_techsymposium",
            "SANDBOX_WEBHOOK_GEORADIUSMATCHER",
            "RoboticsSociety_GeoRadiusMatcher",
            244,
            2,
            1.0,
            84.8,
            "GeoRadiusMatcher_TechSymposium_haversine_campus_Evt016"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_transit_distance_017",
            "transit_distance_culturalfest",
            "PDF_RENDER_POOL_GEORADIUSMATCHER",
            "DataScienceClub_GeoRadiusMatcher",
            308,
            3,
            1.15,
            79.8,
            "GeoRadiusMatcher_CulturalFest_transit_distance_Evt017"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_hybrid_stream_tag_018",
            "hybrid_stream_tag_sportsleague",
            "TX_PESSIMISTIC_GEORADIUSMATCHER",
            "AthleticsCouncil_GeoRadiusMatcher",
            97,
            4,
            1.3,
            97.0,
            "GeoRadiusMatcher_SportsLeague_hybrid_stream_tag_Evt018"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_venue_cluster_grid_019",
            "venue_cluster_grid_researchcolloquium",
            "INDEX_COVERED_GEORADIUSMATCHER",
            "FinTechForum_GeoRadiusMatcher",
            116,
            5,
            1.45,
            96.0,
            "GeoRadiusMatcher_ResearchColloquium_venue_cluster_grid_Evt019"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_accessibility_pin_020",
            "accessibility_pin_opensourceday",
            "WS_FANOUT_SHARD_GEORADIUSMATCHER",
            "EntrepreneurCell_GeoRadiusMatcher",
            145,
            1,
            1.6,
            92.6,
            "GeoRadiusMatcher_OpenSourceDay_accessibility_pin_Evt020"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_haversine_campus_021",
            "haversine_campus_keynoteplenary",
            "BATCH_ASYNC_JOB_GEORADIUSMATCHER",
            "RoboticsSociety_GeoRadiusMatcher",
            120,
            2,
            1.75,
            88.8,
            "GeoRadiusMatcher_KeynotePlenary_haversine_campus_Evt021"
        ));
        return entries;
    }

    private static List<GeoRadiusMatcherPolicyRule> loadStageBetaPolicies() {
        List<GeoRadiusMatcherPolicyRule> entries = new ArrayList<>(22);
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_transit_distance_022",
            "transit_distance_researchcolloquium",
            "PDF_RENDER_POOL_GEORADIUSMATCHER",
            "DesignCollective_GeoRadiusMatcher",
            244,
            3,
            1.9,
            81.0,
            "GeoRadiusMatcher_ResearchColloquium_transit_distance_Evt022"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_hybrid_stream_tag_023",
            "hybrid_stream_tag_opensourceday",
            "TX_PESSIMISTIC_GEORADIUSMATCHER",
            "CloudNativeChapter_GeoRadiusMatcher",
            33,
            4,
            2.05,
            93.5,
            "GeoRadiusMatcher_OpenSourceDay_hybrid_stream_tag_Evt023"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_venue_cluster_grid_024",
            "venue_cluster_grid_keynoteplenary",
            "INDEX_COVERED_GEORADIUSMATCHER",
            "EngineeringGuild_GeoRadiusMatcher",
            52,
            5,
            1.0,
            97.0,
            "GeoRadiusMatcher_KeynotePlenary_venue_cluster_grid_Evt024"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_accessibility_pin_025",
            "accessibility_pin_paneldebate",
            "WS_FANOUT_SHARD_GEORADIUSMATCHER",
            "CyberDefenseLab_GeoRadiusMatcher",
            81,
            1,
            1.15,
            93.8,
            "GeoRadiusMatcher_PanelDebate_accessibility_pin_Evt025"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_haversine_campus_026",
            "haversine_campus_campushackathon",
            "BATCH_ASYNC_JOB_GEORADIUSMATCHER",
            "DebateUnion_GeoRadiusMatcher",
            140,
            2,
            1.3,
            90.0,
            "GeoRadiusMatcher_CampusHackathon_haversine_campus_Evt026"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_transit_distance_027",
            "transit_distance_workshoplab",
            "SANDBOX_WEBHOOK_GEORADIUSMATCHER",
            "DesignCollective_GeoRadiusMatcher",
            204,
            3,
            1.45,
            86.0,
            "GeoRadiusMatcher_WorkshopLab_transit_distance_Evt027"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_hybrid_stream_tag_028",
            "hybrid_stream_tag_careerexpo",
            "PDF_RENDER_POOL_GEORADIUSMATCHER",
            "CloudNativeChapter_GeoRadiusMatcher",
            268,
            4,
            1.6,
            81.0,
            "GeoRadiusMatcher_CareerExpo_hybrid_stream_tag_Evt028"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_venue_cluster_grid_029",
            "venue_cluster_grid_alumnisummit",
            "TX_PESSIMISTIC_GEORADIUSMATCHER",
            "EngineeringGuild_GeoRadiusMatcher",
            57,
            5,
            1.75,
            93.5,
            "GeoRadiusMatcher_AlumniSummit_venue_cluster_grid_Evt029"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_accessibility_pin_030",
            "accessibility_pin_founderpitch",
            "INDEX_COVERED_GEORADIUSMATCHER",
            "CyberDefenseLab_GeoRadiusMatcher",
            76,
            1,
            1.9,
            97.0,
            "GeoRadiusMatcher_FounderPitch_accessibility_pin_Evt030"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_haversine_campus_031",
            "haversine_campus_volunteerdrive",
            "WS_FANOUT_SHARD_GEORADIUSMATCHER",
            "DebateUnion_GeoRadiusMatcher",
            105,
            2,
            2.05,
            93.8,
            "GeoRadiusMatcher_VolunteerDrive_haversine_campus_Evt031"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_transit_distance_032",
            "transit_distance_cluborientation",
            "BATCH_ASYNC_JOB_GEORADIUSMATCHER",
            "DesignCollective_GeoRadiusMatcher",
            164,
            3,
            1.0,
            90.0,
            "GeoRadiusMatcher_ClubOrientation_transit_distance_Evt032"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_hybrid_stream_tag_033",
            "hybrid_stream_tag_certificationexam",
            "SANDBOX_WEBHOOK_GEORADIUSMATCHER",
            "CloudNativeChapter_GeoRadiusMatcher",
            228,
            4,
            1.15,
            86.0,
            "GeoRadiusMatcher_CertificationExam_hybrid_stream_tag_Evt033"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_venue_cluster_grid_034",
            "venue_cluster_grid_techsymposium",
            "PDF_RENDER_POOL_GEORADIUSMATCHER",
            "EngineeringGuild_GeoRadiusMatcher",
            292,
            5,
            1.3,
            81.0,
            "GeoRadiusMatcher_TechSymposium_venue_cluster_grid_Evt034"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_accessibility_pin_035",
            "accessibility_pin_culturalfest",
            "TX_PESSIMISTIC_GEORADIUSMATCHER",
            "CyberDefenseLab_GeoRadiusMatcher",
            81,
            1,
            1.45,
            93.5,
            "GeoRadiusMatcher_CulturalFest_accessibility_pin_Evt035"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_haversine_campus_036",
            "haversine_campus_sportsleague",
            "INDEX_COVERED_GEORADIUSMATCHER",
            "DebateUnion_GeoRadiusMatcher",
            100,
            2,
            1.6,
            97.0,
            "GeoRadiusMatcher_SportsLeague_haversine_campus_Evt036"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_transit_distance_037",
            "transit_distance_researchcolloquium",
            "WS_FANOUT_SHARD_GEORADIUSMATCHER",
            "DesignCollective_GeoRadiusMatcher",
            129,
            3,
            1.75,
            93.8,
            "GeoRadiusMatcher_ResearchColloquium_transit_distance_Evt037"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_hybrid_stream_tag_038",
            "hybrid_stream_tag_opensourceday",
            "BATCH_ASYNC_JOB_GEORADIUSMATCHER",
            "CloudNativeChapter_GeoRadiusMatcher",
            188,
            4,
            1.9,
            90.0,
            "GeoRadiusMatcher_OpenSourceDay_hybrid_stream_tag_Evt038"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_venue_cluster_grid_039",
            "venue_cluster_grid_keynoteplenary",
            "SANDBOX_WEBHOOK_GEORADIUSMATCHER",
            "EngineeringGuild_GeoRadiusMatcher",
            252,
            5,
            2.05,
            86.0,
            "GeoRadiusMatcher_KeynotePlenary_venue_cluster_grid_Evt039"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_accessibility_pin_040",
            "accessibility_pin_paneldebate",
            "PDF_RENDER_POOL_GEORADIUSMATCHER",
            "CyberDefenseLab_GeoRadiusMatcher",
            316,
            1,
            1.0,
            81.0,
            "GeoRadiusMatcher_PanelDebate_accessibility_pin_Evt040"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_haversine_campus_041",
            "haversine_campus_campushackathon",
            "TX_PESSIMISTIC_GEORADIUSMATCHER",
            "DebateUnion_GeoRadiusMatcher",
            105,
            2,
            1.15,
            93.5,
            "GeoRadiusMatcher_CampusHackathon_haversine_campus_Evt041"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_transit_distance_042",
            "transit_distance_workshoplab",
            "INDEX_COVERED_GEORADIUSMATCHER",
            "DesignCollective_GeoRadiusMatcher",
            40,
            3,
            1.3,
            97.0,
            "GeoRadiusMatcher_WorkshopLab_transit_distance_Evt042"
        ));
        return entries;
    }

    private static List<GeoRadiusMatcherPolicyRule> loadStageGammaPolicies() {
        List<GeoRadiusMatcherPolicyRule> entries = new ArrayList<>(22);
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_hybrid_stream_tag_043",
            "hybrid_stream_tag_paneldebate",
            "BATCH_ASYNC_JOB_GEORADIUSMATCHER",
            "FinTechForum_GeoRadiusMatcher",
            124,
            4,
            1.45,
            91.2,
            "GeoRadiusMatcher_PanelDebate_hybrid_stream_tag_Evt043"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_venue_cluster_grid_044",
            "venue_cluster_grid_campushackathon",
            "SANDBOX_WEBHOOK_GEORADIUSMATCHER",
            "EntrepreneurCell_GeoRadiusMatcher",
            188,
            5,
            1.6,
            87.2,
            "GeoRadiusMatcher_CampusHackathon_venue_cluster_grid_Evt044"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_accessibility_pin_045",
            "accessibility_pin_workshoplab",
            "PDF_RENDER_POOL_GEORADIUSMATCHER",
            "RoboticsSociety_GeoRadiusMatcher",
            252,
            1,
            1.75,
            82.2,
            "GeoRadiusMatcher_WorkshopLab_accessibility_pin_Evt045"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_haversine_campus_046",
            "haversine_campus_careerexpo",
            "TX_PESSIMISTIC_GEORADIUSMATCHER",
            "DataScienceClub_GeoRadiusMatcher",
            41,
            2,
            1.9,
            94.7,
            "GeoRadiusMatcher_CareerExpo_haversine_campus_Evt046"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_transit_distance_047",
            "transit_distance_alumnisummit",
            "INDEX_COVERED_GEORADIUSMATCHER",
            "AthleticsCouncil_GeoRadiusMatcher",
            60,
            3,
            2.05,
            91.2,
            "GeoRadiusMatcher_AlumniSummit_transit_distance_Evt047"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_hybrid_stream_tag_048",
            "hybrid_stream_tag_founderpitch",
            "WS_FANOUT_SHARD_GEORADIUSMATCHER",
            "FinTechForum_GeoRadiusMatcher",
            89,
            4,
            1.0,
            95.0,
            "GeoRadiusMatcher_FounderPitch_hybrid_stream_tag_Evt048"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_venue_cluster_grid_049",
            "venue_cluster_grid_volunteerdrive",
            "BATCH_ASYNC_JOB_GEORADIUSMATCHER",
            "EntrepreneurCell_GeoRadiusMatcher",
            148,
            5,
            1.15,
            91.2,
            "GeoRadiusMatcher_VolunteerDrive_venue_cluster_grid_Evt049"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_accessibility_pin_050",
            "accessibility_pin_cluborientation",
            "SANDBOX_WEBHOOK_GEORADIUSMATCHER",
            "RoboticsSociety_GeoRadiusMatcher",
            212,
            1,
            1.3,
            87.2,
            "GeoRadiusMatcher_ClubOrientation_accessibility_pin_Evt050"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_haversine_campus_051",
            "haversine_campus_certificationexam",
            "PDF_RENDER_POOL_GEORADIUSMATCHER",
            "DataScienceClub_GeoRadiusMatcher",
            276,
            2,
            1.45,
            82.2,
            "GeoRadiusMatcher_CertificationExam_haversine_campus_Evt051"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_transit_distance_052",
            "transit_distance_techsymposium",
            "TX_PESSIMISTIC_GEORADIUSMATCHER",
            "AthleticsCouncil_GeoRadiusMatcher",
            65,
            3,
            1.6,
            94.7,
            "GeoRadiusMatcher_TechSymposium_transit_distance_Evt052"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_hybrid_stream_tag_053",
            "hybrid_stream_tag_culturalfest",
            "INDEX_COVERED_GEORADIUSMATCHER",
            "FinTechForum_GeoRadiusMatcher",
            84,
            4,
            1.75,
            91.2,
            "GeoRadiusMatcher_CulturalFest_hybrid_stream_tag_Evt053"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_venue_cluster_grid_054",
            "venue_cluster_grid_sportsleague",
            "WS_FANOUT_SHARD_GEORADIUSMATCHER",
            "EntrepreneurCell_GeoRadiusMatcher",
            113,
            5,
            1.9,
            95.0,
            "GeoRadiusMatcher_SportsLeague_venue_cluster_grid_Evt054"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_accessibility_pin_055",
            "accessibility_pin_researchcolloquium",
            "BATCH_ASYNC_JOB_GEORADIUSMATCHER",
            "RoboticsSociety_GeoRadiusMatcher",
            172,
            1,
            2.05,
            91.2,
            "GeoRadiusMatcher_ResearchColloquium_accessibility_pin_Evt055"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_haversine_campus_056",
            "haversine_campus_opensourceday",
            "SANDBOX_WEBHOOK_GEORADIUSMATCHER",
            "DataScienceClub_GeoRadiusMatcher",
            236,
            2,
            1.0,
            87.2,
            "GeoRadiusMatcher_OpenSourceDay_haversine_campus_Evt056"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_transit_distance_057",
            "transit_distance_keynoteplenary",
            "PDF_RENDER_POOL_GEORADIUSMATCHER",
            "AthleticsCouncil_GeoRadiusMatcher",
            300,
            3,
            1.15,
            82.2,
            "GeoRadiusMatcher_KeynotePlenary_transit_distance_Evt057"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_hybrid_stream_tag_058",
            "hybrid_stream_tag_paneldebate",
            "TX_PESSIMISTIC_GEORADIUSMATCHER",
            "FinTechForum_GeoRadiusMatcher",
            89,
            4,
            1.3,
            94.7,
            "GeoRadiusMatcher_PanelDebate_hybrid_stream_tag_Evt058"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_venue_cluster_grid_059",
            "venue_cluster_grid_campushackathon",
            "INDEX_COVERED_GEORADIUSMATCHER",
            "EntrepreneurCell_GeoRadiusMatcher",
            108,
            5,
            1.45,
            91.2,
            "GeoRadiusMatcher_CampusHackathon_venue_cluster_grid_Evt059"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_accessibility_pin_060",
            "accessibility_pin_workshoplab",
            "WS_FANOUT_SHARD_GEORADIUSMATCHER",
            "RoboticsSociety_GeoRadiusMatcher",
            137,
            1,
            1.6,
            95.0,
            "GeoRadiusMatcher_WorkshopLab_accessibility_pin_Evt060"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_haversine_campus_061",
            "haversine_campus_careerexpo",
            "BATCH_ASYNC_JOB_GEORADIUSMATCHER",
            "DataScienceClub_GeoRadiusMatcher",
            196,
            2,
            1.75,
            91.2,
            "GeoRadiusMatcher_CareerExpo_haversine_campus_Evt061"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_transit_distance_062",
            "transit_distance_alumnisummit",
            "SANDBOX_WEBHOOK_GEORADIUSMATCHER",
            "AthleticsCouncil_GeoRadiusMatcher",
            260,
            3,
            1.9,
            87.2,
            "GeoRadiusMatcher_AlumniSummit_transit_distance_Evt062"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_hybrid_stream_tag_063",
            "hybrid_stream_tag_founderpitch",
            "PDF_RENDER_POOL_GEORADIUSMATCHER",
            "FinTechForum_GeoRadiusMatcher",
            240,
            4,
            2.05,
            82.2,
            "GeoRadiusMatcher_FounderPitch_hybrid_stream_tag_Evt063"
        ));
        return entries;
    }

    private static List<GeoRadiusMatcherPolicyRule> loadStageDeltaPolicies() {
        List<GeoRadiusMatcherPolicyRule> entries = new ArrayList<>(22);
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_venue_cluster_grid_064",
            "venue_cluster_grid_careerexpo",
            "INDEX_COVERED_GEORADIUSMATCHER",
            "CyberDefenseLab_GeoRadiusMatcher",
            44,
            5,
            1.0,
            92.4,
            "GeoRadiusMatcher_CareerExpo_venue_cluster_grid_Evt064"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_accessibility_pin_065",
            "accessibility_pin_alumnisummit",
            "WS_FANOUT_SHARD_GEORADIUSMATCHER",
            "DebateUnion_GeoRadiusMatcher",
            73,
            1,
            1.15,
            89.0,
            "GeoRadiusMatcher_AlumniSummit_accessibility_pin_Evt065"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_haversine_campus_066",
            "haversine_campus_founderpitch",
            "BATCH_ASYNC_JOB_GEORADIUSMATCHER",
            "DesignCollective_GeoRadiusMatcher",
            132,
            2,
            1.3,
            92.4,
            "GeoRadiusMatcher_FounderPitch_haversine_campus_Evt066"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_transit_distance_067",
            "transit_distance_volunteerdrive",
            "SANDBOX_WEBHOOK_GEORADIUSMATCHER",
            "CloudNativeChapter_GeoRadiusMatcher",
            196,
            3,
            1.45,
            88.4,
            "GeoRadiusMatcher_VolunteerDrive_transit_distance_Evt067"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_hybrid_stream_tag_068",
            "hybrid_stream_tag_cluborientation",
            "PDF_RENDER_POOL_GEORADIUSMATCHER",
            "EngineeringGuild_GeoRadiusMatcher",
            260,
            4,
            1.6,
            83.4,
            "GeoRadiusMatcher_ClubOrientation_hybrid_stream_tag_Evt068"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_venue_cluster_grid_069",
            "venue_cluster_grid_certificationexam",
            "TX_PESSIMISTIC_GEORADIUSMATCHER",
            "CyberDefenseLab_GeoRadiusMatcher",
            49,
            5,
            1.75,
            95.9,
            "GeoRadiusMatcher_CertificationExam_venue_cluster_grid_Evt069"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_accessibility_pin_070",
            "accessibility_pin_techsymposium",
            "INDEX_COVERED_GEORADIUSMATCHER",
            "DebateUnion_GeoRadiusMatcher",
            68,
            1,
            1.9,
            92.4,
            "GeoRadiusMatcher_TechSymposium_accessibility_pin_Evt070"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_haversine_campus_071",
            "haversine_campus_culturalfest",
            "WS_FANOUT_SHARD_GEORADIUSMATCHER",
            "DesignCollective_GeoRadiusMatcher",
            97,
            2,
            2.05,
            89.0,
            "GeoRadiusMatcher_CulturalFest_haversine_campus_Evt071"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_transit_distance_072",
            "transit_distance_sportsleague",
            "BATCH_ASYNC_JOB_GEORADIUSMATCHER",
            "CloudNativeChapter_GeoRadiusMatcher",
            156,
            3,
            1.0,
            92.4,
            "GeoRadiusMatcher_SportsLeague_transit_distance_Evt072"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_hybrid_stream_tag_073",
            "hybrid_stream_tag_researchcolloquium",
            "SANDBOX_WEBHOOK_GEORADIUSMATCHER",
            "EngineeringGuild_GeoRadiusMatcher",
            220,
            4,
            1.15,
            88.4,
            "GeoRadiusMatcher_ResearchColloquium_hybrid_stream_tag_Evt073"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_venue_cluster_grid_074",
            "venue_cluster_grid_opensourceday",
            "PDF_RENDER_POOL_GEORADIUSMATCHER",
            "CyberDefenseLab_GeoRadiusMatcher",
            284,
            5,
            1.3,
            83.4,
            "GeoRadiusMatcher_OpenSourceDay_venue_cluster_grid_Evt074"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_accessibility_pin_075",
            "accessibility_pin_keynoteplenary",
            "TX_PESSIMISTIC_GEORADIUSMATCHER",
            "DebateUnion_GeoRadiusMatcher",
            73,
            1,
            1.45,
            95.9,
            "GeoRadiusMatcher_KeynotePlenary_accessibility_pin_Evt075"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_haversine_campus_076",
            "haversine_campus_paneldebate",
            "INDEX_COVERED_GEORADIUSMATCHER",
            "DesignCollective_GeoRadiusMatcher",
            92,
            2,
            1.6,
            92.4,
            "GeoRadiusMatcher_PanelDebate_haversine_campus_Evt076"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_transit_distance_077",
            "transit_distance_campushackathon",
            "WS_FANOUT_SHARD_GEORADIUSMATCHER",
            "CloudNativeChapter_GeoRadiusMatcher",
            121,
            3,
            1.75,
            89.0,
            "GeoRadiusMatcher_CampusHackathon_transit_distance_Evt077"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_hybrid_stream_tag_078",
            "hybrid_stream_tag_workshoplab",
            "BATCH_ASYNC_JOB_GEORADIUSMATCHER",
            "EngineeringGuild_GeoRadiusMatcher",
            180,
            4,
            1.9,
            92.4,
            "GeoRadiusMatcher_WorkshopLab_hybrid_stream_tag_Evt078"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_venue_cluster_grid_079",
            "venue_cluster_grid_careerexpo",
            "SANDBOX_WEBHOOK_GEORADIUSMATCHER",
            "CyberDefenseLab_GeoRadiusMatcher",
            244,
            5,
            2.05,
            88.4,
            "GeoRadiusMatcher_CareerExpo_venue_cluster_grid_Evt079"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_accessibility_pin_080",
            "accessibility_pin_alumnisummit",
            "PDF_RENDER_POOL_GEORADIUSMATCHER",
            "DebateUnion_GeoRadiusMatcher",
            308,
            1,
            1.0,
            83.4,
            "GeoRadiusMatcher_AlumniSummit_accessibility_pin_Evt080"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_haversine_campus_081",
            "haversine_campus_founderpitch",
            "TX_PESSIMISTIC_GEORADIUSMATCHER",
            "DesignCollective_GeoRadiusMatcher",
            97,
            2,
            1.15,
            95.9,
            "GeoRadiusMatcher_FounderPitch_haversine_campus_Evt081"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_transit_distance_082",
            "transit_distance_volunteerdrive",
            "INDEX_COVERED_GEORADIUSMATCHER",
            "CloudNativeChapter_GeoRadiusMatcher",
            116,
            3,
            1.3,
            92.4,
            "GeoRadiusMatcher_VolunteerDrive_transit_distance_Evt082"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_hybrid_stream_tag_083",
            "hybrid_stream_tag_cluborientation",
            "WS_FANOUT_SHARD_GEORADIUSMATCHER",
            "EngineeringGuild_GeoRadiusMatcher",
            145,
            4,
            1.45,
            89.0,
            "GeoRadiusMatcher_ClubOrientation_hybrid_stream_tag_Evt083"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_venue_cluster_grid_084",
            "venue_cluster_grid_certificationexam",
            "BATCH_ASYNC_JOB_GEORADIUSMATCHER",
            "CyberDefenseLab_GeoRadiusMatcher",
            120,
            5,
            1.6,
            92.4,
            "GeoRadiusMatcher_CertificationExam_venue_cluster_grid_Evt084"
        ));
        return entries;
    }

    private static List<GeoRadiusMatcherPolicyRule> loadStageEpsilonPolicies() {
        List<GeoRadiusMatcherPolicyRule> entries = new ArrayList<>(22);
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_accessibility_pin_085",
            "accessibility_pin_volunteerdrive",
            "PDF_RENDER_POOL_GEORADIUSMATCHER",
            "DataScienceClub_GeoRadiusMatcher",
            244,
            1,
            1.75,
            84.6,
            "GeoRadiusMatcher_VolunteerDrive_accessibility_pin_Evt085"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_haversine_campus_086",
            "haversine_campus_cluborientation",
            "TX_PESSIMISTIC_GEORADIUSMATCHER",
            "AthleticsCouncil_GeoRadiusMatcher",
            33,
            2,
            1.9,
            97.0,
            "GeoRadiusMatcher_ClubOrientation_haversine_campus_Evt086"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_transit_distance_087",
            "transit_distance_certificationexam",
            "INDEX_COVERED_GEORADIUSMATCHER",
            "FinTechForum_GeoRadiusMatcher",
            52,
            3,
            2.05,
            93.6,
            "GeoRadiusMatcher_CertificationExam_transit_distance_Evt087"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_hybrid_stream_tag_088",
            "hybrid_stream_tag_techsymposium",
            "WS_FANOUT_SHARD_GEORADIUSMATCHER",
            "EntrepreneurCell_GeoRadiusMatcher",
            81,
            4,
            1.0,
            90.2,
            "GeoRadiusMatcher_TechSymposium_hybrid_stream_tag_Evt088"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_venue_cluster_grid_089",
            "venue_cluster_grid_culturalfest",
            "BATCH_ASYNC_JOB_GEORADIUSMATCHER",
            "RoboticsSociety_GeoRadiusMatcher",
            140,
            5,
            1.15,
            86.4,
            "GeoRadiusMatcher_CulturalFest_venue_cluster_grid_Evt089"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_accessibility_pin_090",
            "accessibility_pin_sportsleague",
            "SANDBOX_WEBHOOK_GEORADIUSMATCHER",
            "DataScienceClub_GeoRadiusMatcher",
            204,
            1,
            1.3,
            89.6,
            "GeoRadiusMatcher_SportsLeague_accessibility_pin_Evt090"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_haversine_campus_091",
            "haversine_campus_researchcolloquium",
            "PDF_RENDER_POOL_GEORADIUSMATCHER",
            "AthleticsCouncil_GeoRadiusMatcher",
            268,
            2,
            1.45,
            84.6,
            "GeoRadiusMatcher_ResearchColloquium_haversine_campus_Evt091"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_transit_distance_092",
            "transit_distance_opensourceday",
            "TX_PESSIMISTIC_GEORADIUSMATCHER",
            "FinTechForum_GeoRadiusMatcher",
            57,
            3,
            1.6,
            97.0,
            "GeoRadiusMatcher_OpenSourceDay_transit_distance_Evt092"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_hybrid_stream_tag_093",
            "hybrid_stream_tag_keynoteplenary",
            "INDEX_COVERED_GEORADIUSMATCHER",
            "EntrepreneurCell_GeoRadiusMatcher",
            76,
            4,
            1.75,
            93.6,
            "GeoRadiusMatcher_KeynotePlenary_hybrid_stream_tag_Evt093"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_venue_cluster_grid_094",
            "venue_cluster_grid_paneldebate",
            "WS_FANOUT_SHARD_GEORADIUSMATCHER",
            "RoboticsSociety_GeoRadiusMatcher",
            105,
            5,
            1.9,
            90.2,
            "GeoRadiusMatcher_PanelDebate_venue_cluster_grid_Evt094"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_accessibility_pin_095",
            "accessibility_pin_campushackathon",
            "BATCH_ASYNC_JOB_GEORADIUSMATCHER",
            "DataScienceClub_GeoRadiusMatcher",
            164,
            1,
            2.05,
            86.4,
            "GeoRadiusMatcher_CampusHackathon_accessibility_pin_Evt095"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_haversine_campus_096",
            "haversine_campus_workshoplab",
            "SANDBOX_WEBHOOK_GEORADIUSMATCHER",
            "AthleticsCouncil_GeoRadiusMatcher",
            228,
            2,
            1.0,
            89.6,
            "GeoRadiusMatcher_WorkshopLab_haversine_campus_Evt096"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_transit_distance_097",
            "transit_distance_careerexpo",
            "PDF_RENDER_POOL_GEORADIUSMATCHER",
            "FinTechForum_GeoRadiusMatcher",
            292,
            3,
            1.15,
            84.6,
            "GeoRadiusMatcher_CareerExpo_transit_distance_Evt097"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_hybrid_stream_tag_098",
            "hybrid_stream_tag_alumnisummit",
            "TX_PESSIMISTIC_GEORADIUSMATCHER",
            "EntrepreneurCell_GeoRadiusMatcher",
            81,
            4,
            1.3,
            97.0,
            "GeoRadiusMatcher_AlumniSummit_hybrid_stream_tag_Evt098"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_venue_cluster_grid_099",
            "venue_cluster_grid_founderpitch",
            "INDEX_COVERED_GEORADIUSMATCHER",
            "RoboticsSociety_GeoRadiusMatcher",
            100,
            5,
            1.45,
            93.6,
            "GeoRadiusMatcher_FounderPitch_venue_cluster_grid_Evt099"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_accessibility_pin_100",
            "accessibility_pin_volunteerdrive",
            "WS_FANOUT_SHARD_GEORADIUSMATCHER",
            "DataScienceClub_GeoRadiusMatcher",
            129,
            1,
            1.6,
            90.2,
            "GeoRadiusMatcher_VolunteerDrive_accessibility_pin_Evt100"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_haversine_campus_101",
            "haversine_campus_cluborientation",
            "BATCH_ASYNC_JOB_GEORADIUSMATCHER",
            "AthleticsCouncil_GeoRadiusMatcher",
            188,
            2,
            1.75,
            86.4,
            "GeoRadiusMatcher_ClubOrientation_haversine_campus_Evt101"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_transit_distance_102",
            "transit_distance_certificationexam",
            "SANDBOX_WEBHOOK_GEORADIUSMATCHER",
            "FinTechForum_GeoRadiusMatcher",
            252,
            3,
            1.9,
            89.6,
            "GeoRadiusMatcher_CertificationExam_transit_distance_Evt102"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_hybrid_stream_tag_103",
            "hybrid_stream_tag_techsymposium",
            "PDF_RENDER_POOL_GEORADIUSMATCHER",
            "EntrepreneurCell_GeoRadiusMatcher",
            316,
            4,
            2.05,
            84.6,
            "GeoRadiusMatcher_TechSymposium_hybrid_stream_tag_Evt103"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_venue_cluster_grid_104",
            "venue_cluster_grid_culturalfest",
            "TX_PESSIMISTIC_GEORADIUSMATCHER",
            "RoboticsSociety_GeoRadiusMatcher",
            105,
            5,
            1.0,
            97.0,
            "GeoRadiusMatcher_CulturalFest_venue_cluster_grid_Evt104"
        ));
        entries.add(new GeoRadiusMatcherPolicyRule(
            "es_geo_radius_matcher_accessibility_pin_105",
            "accessibility_pin_sportsleague",
            "INDEX_COVERED_GEORADIUSMATCHER",
            "DataScienceClub_GeoRadiusMatcher",
            40,
            1,
            1.15,
            93.6,
            "GeoRadiusMatcher_SportsLeague_accessibility_pin_Evt105"
        ));
        return entries;
    }

    public double computeGeoRadiusMatcherHaversineCampusSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for GeoRadiusMatcher.haversine_campus");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeGeoRadiusMatcherTransitDistanceSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for GeoRadiusMatcher.transit_distance");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeGeoRadiusMatcherHybridStreamTagSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for GeoRadiusMatcher.hybrid_stream_tag");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeGeoRadiusMatcherVenueClusterGridSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for GeoRadiusMatcher.venue_cluster_grid");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeGeoRadiusMatcherAccessibilityPinSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for GeoRadiusMatcher.accessibility_pin");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
