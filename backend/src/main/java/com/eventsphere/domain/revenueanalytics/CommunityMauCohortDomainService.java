package com.eventsphere.domain.revenueanalytics;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class CommunityMauCohortDomainService {

    public record CommunityMauCohortPolicyRule(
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

    public record CommunityMauCohortAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<CommunityMauCohortPolicyRule> violations
    ) {}

    private final Map<String, CommunityMauCohortPolicyRule> policyCatalog = new LinkedHashMap<>();

    public CommunityMauCohortDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<CommunityMauCohortPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public CommunityMauCohortAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<CommunityMauCohortPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new CommunityMauCohortAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<CommunityMauCohortPolicyRule> loadStageAlphaPolicies() {
        List<CommunityMauCohortPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_d30_sticky_ratio_001",
            "d30_sticky_ratio_techsymposium",
            "INDEX_COVERED_COMMUNITYMAUCOHORT",
            "RoboticsSociety_CommunityMauCohort",
            44,
            2,
            1.15,
            96.0,
            "CommunityMauCohort_TechSymposium_d30_sticky_ratio_Evt001"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_lurker_to_poster_002",
            "lurker_to_poster_culturalfest",
            "WS_FANOUT_SHARD_COMMUNITYMAUCOHORT",
            "DataScienceClub_CommunityMauCohort",
            73,
            3,
            1.3,
            92.6,
            "CommunityMauCohort_CulturalFest_lurker_to_poster_Evt002"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_event_join_bridge_003",
            "event_join_bridge_sportsleague",
            "BATCH_ASYNC_JOB_COMMUNITYMAUCOHORT",
            "AthleticsCouncil_CommunityMauCohort",
            132,
            4,
            1.45,
            88.8,
            "CommunityMauCohort_SportsLeague_event_join_bridge_Evt003"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_churn_risk_signal_004",
            "churn_risk_signal_researchcolloquium",
            "SANDBOX_WEBHOOK_COMMUNITYMAUCOHORT",
            "FinTechForum_CommunityMauCohort",
            196,
            5,
            1.6,
            84.8,
            "CommunityMauCohort_ResearchColloquium_churn_risk_signal_Evt004"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_chapter_health_005",
            "chapter_health_opensourceday",
            "PDF_RENDER_POOL_COMMUNITYMAUCOHORT",
            "EntrepreneurCell_CommunityMauCohort",
            260,
            1,
            1.75,
            79.8,
            "CommunityMauCohort_OpenSourceDay_chapter_health_Evt005"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_d30_sticky_ratio_006",
            "d30_sticky_ratio_keynoteplenary",
            "TX_PESSIMISTIC_COMMUNITYMAUCOHORT",
            "RoboticsSociety_CommunityMauCohort",
            49,
            2,
            1.9,
            97.0,
            "CommunityMauCohort_KeynotePlenary_d30_sticky_ratio_Evt006"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_lurker_to_poster_007",
            "lurker_to_poster_paneldebate",
            "INDEX_COVERED_COMMUNITYMAUCOHORT",
            "DataScienceClub_CommunityMauCohort",
            68,
            3,
            2.05,
            96.0,
            "CommunityMauCohort_PanelDebate_lurker_to_poster_Evt007"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_event_join_bridge_008",
            "event_join_bridge_campushackathon",
            "WS_FANOUT_SHARD_COMMUNITYMAUCOHORT",
            "AthleticsCouncil_CommunityMauCohort",
            97,
            4,
            1.0,
            92.6,
            "CommunityMauCohort_CampusHackathon_event_join_bridge_Evt008"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_churn_risk_signal_009",
            "churn_risk_signal_workshoplab",
            "BATCH_ASYNC_JOB_COMMUNITYMAUCOHORT",
            "FinTechForum_CommunityMauCohort",
            156,
            5,
            1.15,
            88.8,
            "CommunityMauCohort_WorkshopLab_churn_risk_signal_Evt009"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_chapter_health_010",
            "chapter_health_careerexpo",
            "SANDBOX_WEBHOOK_COMMUNITYMAUCOHORT",
            "EntrepreneurCell_CommunityMauCohort",
            220,
            1,
            1.3,
            84.8,
            "CommunityMauCohort_CareerExpo_chapter_health_Evt010"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_d30_sticky_ratio_011",
            "d30_sticky_ratio_alumnisummit",
            "PDF_RENDER_POOL_COMMUNITYMAUCOHORT",
            "RoboticsSociety_CommunityMauCohort",
            284,
            2,
            1.45,
            79.8,
            "CommunityMauCohort_AlumniSummit_d30_sticky_ratio_Evt011"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_lurker_to_poster_012",
            "lurker_to_poster_founderpitch",
            "TX_PESSIMISTIC_COMMUNITYMAUCOHORT",
            "DataScienceClub_CommunityMauCohort",
            73,
            3,
            1.6,
            97.0,
            "CommunityMauCohort_FounderPitch_lurker_to_poster_Evt012"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_event_join_bridge_013",
            "event_join_bridge_volunteerdrive",
            "INDEX_COVERED_COMMUNITYMAUCOHORT",
            "AthleticsCouncil_CommunityMauCohort",
            92,
            4,
            1.75,
            96.0,
            "CommunityMauCohort_VolunteerDrive_event_join_bridge_Evt013"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_churn_risk_signal_014",
            "churn_risk_signal_cluborientation",
            "WS_FANOUT_SHARD_COMMUNITYMAUCOHORT",
            "FinTechForum_CommunityMauCohort",
            121,
            5,
            1.9,
            92.6,
            "CommunityMauCohort_ClubOrientation_churn_risk_signal_Evt014"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_chapter_health_015",
            "chapter_health_certificationexam",
            "BATCH_ASYNC_JOB_COMMUNITYMAUCOHORT",
            "EntrepreneurCell_CommunityMauCohort",
            180,
            1,
            2.05,
            88.8,
            "CommunityMauCohort_CertificationExam_chapter_health_Evt015"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_d30_sticky_ratio_016",
            "d30_sticky_ratio_techsymposium",
            "SANDBOX_WEBHOOK_COMMUNITYMAUCOHORT",
            "RoboticsSociety_CommunityMauCohort",
            244,
            2,
            1.0,
            84.8,
            "CommunityMauCohort_TechSymposium_d30_sticky_ratio_Evt016"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_lurker_to_poster_017",
            "lurker_to_poster_culturalfest",
            "PDF_RENDER_POOL_COMMUNITYMAUCOHORT",
            "DataScienceClub_CommunityMauCohort",
            308,
            3,
            1.15,
            79.8,
            "CommunityMauCohort_CulturalFest_lurker_to_poster_Evt017"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_event_join_bridge_018",
            "event_join_bridge_sportsleague",
            "TX_PESSIMISTIC_COMMUNITYMAUCOHORT",
            "AthleticsCouncil_CommunityMauCohort",
            97,
            4,
            1.3,
            97.0,
            "CommunityMauCohort_SportsLeague_event_join_bridge_Evt018"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_churn_risk_signal_019",
            "churn_risk_signal_researchcolloquium",
            "INDEX_COVERED_COMMUNITYMAUCOHORT",
            "FinTechForum_CommunityMauCohort",
            116,
            5,
            1.45,
            96.0,
            "CommunityMauCohort_ResearchColloquium_churn_risk_signal_Evt019"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_chapter_health_020",
            "chapter_health_opensourceday",
            "WS_FANOUT_SHARD_COMMUNITYMAUCOHORT",
            "EntrepreneurCell_CommunityMauCohort",
            145,
            1,
            1.6,
            92.6,
            "CommunityMauCohort_OpenSourceDay_chapter_health_Evt020"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_d30_sticky_ratio_021",
            "d30_sticky_ratio_keynoteplenary",
            "BATCH_ASYNC_JOB_COMMUNITYMAUCOHORT",
            "RoboticsSociety_CommunityMauCohort",
            120,
            2,
            1.75,
            88.8,
            "CommunityMauCohort_KeynotePlenary_d30_sticky_ratio_Evt021"
        ));
        return entries;
    }

    private static List<CommunityMauCohortPolicyRule> loadStageBetaPolicies() {
        List<CommunityMauCohortPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_lurker_to_poster_022",
            "lurker_to_poster_researchcolloquium",
            "PDF_RENDER_POOL_COMMUNITYMAUCOHORT",
            "DesignCollective_CommunityMauCohort",
            244,
            3,
            1.9,
            81.0,
            "CommunityMauCohort_ResearchColloquium_lurker_to_poster_Evt022"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_event_join_bridge_023",
            "event_join_bridge_opensourceday",
            "TX_PESSIMISTIC_COMMUNITYMAUCOHORT",
            "CloudNativeChapter_CommunityMauCohort",
            33,
            4,
            2.05,
            93.5,
            "CommunityMauCohort_OpenSourceDay_event_join_bridge_Evt023"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_churn_risk_signal_024",
            "churn_risk_signal_keynoteplenary",
            "INDEX_COVERED_COMMUNITYMAUCOHORT",
            "EngineeringGuild_CommunityMauCohort",
            52,
            5,
            1.0,
            97.0,
            "CommunityMauCohort_KeynotePlenary_churn_risk_signal_Evt024"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_chapter_health_025",
            "chapter_health_paneldebate",
            "WS_FANOUT_SHARD_COMMUNITYMAUCOHORT",
            "CyberDefenseLab_CommunityMauCohort",
            81,
            1,
            1.15,
            93.8,
            "CommunityMauCohort_PanelDebate_chapter_health_Evt025"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_d30_sticky_ratio_026",
            "d30_sticky_ratio_campushackathon",
            "BATCH_ASYNC_JOB_COMMUNITYMAUCOHORT",
            "DebateUnion_CommunityMauCohort",
            140,
            2,
            1.3,
            90.0,
            "CommunityMauCohort_CampusHackathon_d30_sticky_ratio_Evt026"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_lurker_to_poster_027",
            "lurker_to_poster_workshoplab",
            "SANDBOX_WEBHOOK_COMMUNITYMAUCOHORT",
            "DesignCollective_CommunityMauCohort",
            204,
            3,
            1.45,
            86.0,
            "CommunityMauCohort_WorkshopLab_lurker_to_poster_Evt027"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_event_join_bridge_028",
            "event_join_bridge_careerexpo",
            "PDF_RENDER_POOL_COMMUNITYMAUCOHORT",
            "CloudNativeChapter_CommunityMauCohort",
            268,
            4,
            1.6,
            81.0,
            "CommunityMauCohort_CareerExpo_event_join_bridge_Evt028"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_churn_risk_signal_029",
            "churn_risk_signal_alumnisummit",
            "TX_PESSIMISTIC_COMMUNITYMAUCOHORT",
            "EngineeringGuild_CommunityMauCohort",
            57,
            5,
            1.75,
            93.5,
            "CommunityMauCohort_AlumniSummit_churn_risk_signal_Evt029"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_chapter_health_030",
            "chapter_health_founderpitch",
            "INDEX_COVERED_COMMUNITYMAUCOHORT",
            "CyberDefenseLab_CommunityMauCohort",
            76,
            1,
            1.9,
            97.0,
            "CommunityMauCohort_FounderPitch_chapter_health_Evt030"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_d30_sticky_ratio_031",
            "d30_sticky_ratio_volunteerdrive",
            "WS_FANOUT_SHARD_COMMUNITYMAUCOHORT",
            "DebateUnion_CommunityMauCohort",
            105,
            2,
            2.05,
            93.8,
            "CommunityMauCohort_VolunteerDrive_d30_sticky_ratio_Evt031"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_lurker_to_poster_032",
            "lurker_to_poster_cluborientation",
            "BATCH_ASYNC_JOB_COMMUNITYMAUCOHORT",
            "DesignCollective_CommunityMauCohort",
            164,
            3,
            1.0,
            90.0,
            "CommunityMauCohort_ClubOrientation_lurker_to_poster_Evt032"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_event_join_bridge_033",
            "event_join_bridge_certificationexam",
            "SANDBOX_WEBHOOK_COMMUNITYMAUCOHORT",
            "CloudNativeChapter_CommunityMauCohort",
            228,
            4,
            1.15,
            86.0,
            "CommunityMauCohort_CertificationExam_event_join_bridge_Evt033"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_churn_risk_signal_034",
            "churn_risk_signal_techsymposium",
            "PDF_RENDER_POOL_COMMUNITYMAUCOHORT",
            "EngineeringGuild_CommunityMauCohort",
            292,
            5,
            1.3,
            81.0,
            "CommunityMauCohort_TechSymposium_churn_risk_signal_Evt034"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_chapter_health_035",
            "chapter_health_culturalfest",
            "TX_PESSIMISTIC_COMMUNITYMAUCOHORT",
            "CyberDefenseLab_CommunityMauCohort",
            81,
            1,
            1.45,
            93.5,
            "CommunityMauCohort_CulturalFest_chapter_health_Evt035"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_d30_sticky_ratio_036",
            "d30_sticky_ratio_sportsleague",
            "INDEX_COVERED_COMMUNITYMAUCOHORT",
            "DebateUnion_CommunityMauCohort",
            100,
            2,
            1.6,
            97.0,
            "CommunityMauCohort_SportsLeague_d30_sticky_ratio_Evt036"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_lurker_to_poster_037",
            "lurker_to_poster_researchcolloquium",
            "WS_FANOUT_SHARD_COMMUNITYMAUCOHORT",
            "DesignCollective_CommunityMauCohort",
            129,
            3,
            1.75,
            93.8,
            "CommunityMauCohort_ResearchColloquium_lurker_to_poster_Evt037"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_event_join_bridge_038",
            "event_join_bridge_opensourceday",
            "BATCH_ASYNC_JOB_COMMUNITYMAUCOHORT",
            "CloudNativeChapter_CommunityMauCohort",
            188,
            4,
            1.9,
            90.0,
            "CommunityMauCohort_OpenSourceDay_event_join_bridge_Evt038"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_churn_risk_signal_039",
            "churn_risk_signal_keynoteplenary",
            "SANDBOX_WEBHOOK_COMMUNITYMAUCOHORT",
            "EngineeringGuild_CommunityMauCohort",
            252,
            5,
            2.05,
            86.0,
            "CommunityMauCohort_KeynotePlenary_churn_risk_signal_Evt039"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_chapter_health_040",
            "chapter_health_paneldebate",
            "PDF_RENDER_POOL_COMMUNITYMAUCOHORT",
            "CyberDefenseLab_CommunityMauCohort",
            316,
            1,
            1.0,
            81.0,
            "CommunityMauCohort_PanelDebate_chapter_health_Evt040"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_d30_sticky_ratio_041",
            "d30_sticky_ratio_campushackathon",
            "TX_PESSIMISTIC_COMMUNITYMAUCOHORT",
            "DebateUnion_CommunityMauCohort",
            105,
            2,
            1.15,
            93.5,
            "CommunityMauCohort_CampusHackathon_d30_sticky_ratio_Evt041"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_lurker_to_poster_042",
            "lurker_to_poster_workshoplab",
            "INDEX_COVERED_COMMUNITYMAUCOHORT",
            "DesignCollective_CommunityMauCohort",
            40,
            3,
            1.3,
            97.0,
            "CommunityMauCohort_WorkshopLab_lurker_to_poster_Evt042"
        ));
        return entries;
    }

    private static List<CommunityMauCohortPolicyRule> loadStageGammaPolicies() {
        List<CommunityMauCohortPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_event_join_bridge_043",
            "event_join_bridge_paneldebate",
            "BATCH_ASYNC_JOB_COMMUNITYMAUCOHORT",
            "FinTechForum_CommunityMauCohort",
            124,
            4,
            1.45,
            91.2,
            "CommunityMauCohort_PanelDebate_event_join_bridge_Evt043"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_churn_risk_signal_044",
            "churn_risk_signal_campushackathon",
            "SANDBOX_WEBHOOK_COMMUNITYMAUCOHORT",
            "EntrepreneurCell_CommunityMauCohort",
            188,
            5,
            1.6,
            87.2,
            "CommunityMauCohort_CampusHackathon_churn_risk_signal_Evt044"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_chapter_health_045",
            "chapter_health_workshoplab",
            "PDF_RENDER_POOL_COMMUNITYMAUCOHORT",
            "RoboticsSociety_CommunityMauCohort",
            252,
            1,
            1.75,
            82.2,
            "CommunityMauCohort_WorkshopLab_chapter_health_Evt045"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_d30_sticky_ratio_046",
            "d30_sticky_ratio_careerexpo",
            "TX_PESSIMISTIC_COMMUNITYMAUCOHORT",
            "DataScienceClub_CommunityMauCohort",
            41,
            2,
            1.9,
            94.7,
            "CommunityMauCohort_CareerExpo_d30_sticky_ratio_Evt046"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_lurker_to_poster_047",
            "lurker_to_poster_alumnisummit",
            "INDEX_COVERED_COMMUNITYMAUCOHORT",
            "AthleticsCouncil_CommunityMauCohort",
            60,
            3,
            2.05,
            91.2,
            "CommunityMauCohort_AlumniSummit_lurker_to_poster_Evt047"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_event_join_bridge_048",
            "event_join_bridge_founderpitch",
            "WS_FANOUT_SHARD_COMMUNITYMAUCOHORT",
            "FinTechForum_CommunityMauCohort",
            89,
            4,
            1.0,
            95.0,
            "CommunityMauCohort_FounderPitch_event_join_bridge_Evt048"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_churn_risk_signal_049",
            "churn_risk_signal_volunteerdrive",
            "BATCH_ASYNC_JOB_COMMUNITYMAUCOHORT",
            "EntrepreneurCell_CommunityMauCohort",
            148,
            5,
            1.15,
            91.2,
            "CommunityMauCohort_VolunteerDrive_churn_risk_signal_Evt049"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_chapter_health_050",
            "chapter_health_cluborientation",
            "SANDBOX_WEBHOOK_COMMUNITYMAUCOHORT",
            "RoboticsSociety_CommunityMauCohort",
            212,
            1,
            1.3,
            87.2,
            "CommunityMauCohort_ClubOrientation_chapter_health_Evt050"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_d30_sticky_ratio_051",
            "d30_sticky_ratio_certificationexam",
            "PDF_RENDER_POOL_COMMUNITYMAUCOHORT",
            "DataScienceClub_CommunityMauCohort",
            276,
            2,
            1.45,
            82.2,
            "CommunityMauCohort_CertificationExam_d30_sticky_ratio_Evt051"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_lurker_to_poster_052",
            "lurker_to_poster_techsymposium",
            "TX_PESSIMISTIC_COMMUNITYMAUCOHORT",
            "AthleticsCouncil_CommunityMauCohort",
            65,
            3,
            1.6,
            94.7,
            "CommunityMauCohort_TechSymposium_lurker_to_poster_Evt052"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_event_join_bridge_053",
            "event_join_bridge_culturalfest",
            "INDEX_COVERED_COMMUNITYMAUCOHORT",
            "FinTechForum_CommunityMauCohort",
            84,
            4,
            1.75,
            91.2,
            "CommunityMauCohort_CulturalFest_event_join_bridge_Evt053"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_churn_risk_signal_054",
            "churn_risk_signal_sportsleague",
            "WS_FANOUT_SHARD_COMMUNITYMAUCOHORT",
            "EntrepreneurCell_CommunityMauCohort",
            113,
            5,
            1.9,
            95.0,
            "CommunityMauCohort_SportsLeague_churn_risk_signal_Evt054"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_chapter_health_055",
            "chapter_health_researchcolloquium",
            "BATCH_ASYNC_JOB_COMMUNITYMAUCOHORT",
            "RoboticsSociety_CommunityMauCohort",
            172,
            1,
            2.05,
            91.2,
            "CommunityMauCohort_ResearchColloquium_chapter_health_Evt055"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_d30_sticky_ratio_056",
            "d30_sticky_ratio_opensourceday",
            "SANDBOX_WEBHOOK_COMMUNITYMAUCOHORT",
            "DataScienceClub_CommunityMauCohort",
            236,
            2,
            1.0,
            87.2,
            "CommunityMauCohort_OpenSourceDay_d30_sticky_ratio_Evt056"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_lurker_to_poster_057",
            "lurker_to_poster_keynoteplenary",
            "PDF_RENDER_POOL_COMMUNITYMAUCOHORT",
            "AthleticsCouncil_CommunityMauCohort",
            300,
            3,
            1.15,
            82.2,
            "CommunityMauCohort_KeynotePlenary_lurker_to_poster_Evt057"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_event_join_bridge_058",
            "event_join_bridge_paneldebate",
            "TX_PESSIMISTIC_COMMUNITYMAUCOHORT",
            "FinTechForum_CommunityMauCohort",
            89,
            4,
            1.3,
            94.7,
            "CommunityMauCohort_PanelDebate_event_join_bridge_Evt058"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_churn_risk_signal_059",
            "churn_risk_signal_campushackathon",
            "INDEX_COVERED_COMMUNITYMAUCOHORT",
            "EntrepreneurCell_CommunityMauCohort",
            108,
            5,
            1.45,
            91.2,
            "CommunityMauCohort_CampusHackathon_churn_risk_signal_Evt059"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_chapter_health_060",
            "chapter_health_workshoplab",
            "WS_FANOUT_SHARD_COMMUNITYMAUCOHORT",
            "RoboticsSociety_CommunityMauCohort",
            137,
            1,
            1.6,
            95.0,
            "CommunityMauCohort_WorkshopLab_chapter_health_Evt060"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_d30_sticky_ratio_061",
            "d30_sticky_ratio_careerexpo",
            "BATCH_ASYNC_JOB_COMMUNITYMAUCOHORT",
            "DataScienceClub_CommunityMauCohort",
            196,
            2,
            1.75,
            91.2,
            "CommunityMauCohort_CareerExpo_d30_sticky_ratio_Evt061"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_lurker_to_poster_062",
            "lurker_to_poster_alumnisummit",
            "SANDBOX_WEBHOOK_COMMUNITYMAUCOHORT",
            "AthleticsCouncil_CommunityMauCohort",
            260,
            3,
            1.9,
            87.2,
            "CommunityMauCohort_AlumniSummit_lurker_to_poster_Evt062"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_event_join_bridge_063",
            "event_join_bridge_founderpitch",
            "PDF_RENDER_POOL_COMMUNITYMAUCOHORT",
            "FinTechForum_CommunityMauCohort",
            240,
            4,
            2.05,
            82.2,
            "CommunityMauCohort_FounderPitch_event_join_bridge_Evt063"
        ));
        return entries;
    }

    private static List<CommunityMauCohortPolicyRule> loadStageDeltaPolicies() {
        List<CommunityMauCohortPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_churn_risk_signal_064",
            "churn_risk_signal_careerexpo",
            "INDEX_COVERED_COMMUNITYMAUCOHORT",
            "CyberDefenseLab_CommunityMauCohort",
            44,
            5,
            1.0,
            92.4,
            "CommunityMauCohort_CareerExpo_churn_risk_signal_Evt064"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_chapter_health_065",
            "chapter_health_alumnisummit",
            "WS_FANOUT_SHARD_COMMUNITYMAUCOHORT",
            "DebateUnion_CommunityMauCohort",
            73,
            1,
            1.15,
            89.0,
            "CommunityMauCohort_AlumniSummit_chapter_health_Evt065"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_d30_sticky_ratio_066",
            "d30_sticky_ratio_founderpitch",
            "BATCH_ASYNC_JOB_COMMUNITYMAUCOHORT",
            "DesignCollective_CommunityMauCohort",
            132,
            2,
            1.3,
            92.4,
            "CommunityMauCohort_FounderPitch_d30_sticky_ratio_Evt066"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_lurker_to_poster_067",
            "lurker_to_poster_volunteerdrive",
            "SANDBOX_WEBHOOK_COMMUNITYMAUCOHORT",
            "CloudNativeChapter_CommunityMauCohort",
            196,
            3,
            1.45,
            88.4,
            "CommunityMauCohort_VolunteerDrive_lurker_to_poster_Evt067"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_event_join_bridge_068",
            "event_join_bridge_cluborientation",
            "PDF_RENDER_POOL_COMMUNITYMAUCOHORT",
            "EngineeringGuild_CommunityMauCohort",
            260,
            4,
            1.6,
            83.4,
            "CommunityMauCohort_ClubOrientation_event_join_bridge_Evt068"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_churn_risk_signal_069",
            "churn_risk_signal_certificationexam",
            "TX_PESSIMISTIC_COMMUNITYMAUCOHORT",
            "CyberDefenseLab_CommunityMauCohort",
            49,
            5,
            1.75,
            95.9,
            "CommunityMauCohort_CertificationExam_churn_risk_signal_Evt069"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_chapter_health_070",
            "chapter_health_techsymposium",
            "INDEX_COVERED_COMMUNITYMAUCOHORT",
            "DebateUnion_CommunityMauCohort",
            68,
            1,
            1.9,
            92.4,
            "CommunityMauCohort_TechSymposium_chapter_health_Evt070"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_d30_sticky_ratio_071",
            "d30_sticky_ratio_culturalfest",
            "WS_FANOUT_SHARD_COMMUNITYMAUCOHORT",
            "DesignCollective_CommunityMauCohort",
            97,
            2,
            2.05,
            89.0,
            "CommunityMauCohort_CulturalFest_d30_sticky_ratio_Evt071"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_lurker_to_poster_072",
            "lurker_to_poster_sportsleague",
            "BATCH_ASYNC_JOB_COMMUNITYMAUCOHORT",
            "CloudNativeChapter_CommunityMauCohort",
            156,
            3,
            1.0,
            92.4,
            "CommunityMauCohort_SportsLeague_lurker_to_poster_Evt072"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_event_join_bridge_073",
            "event_join_bridge_researchcolloquium",
            "SANDBOX_WEBHOOK_COMMUNITYMAUCOHORT",
            "EngineeringGuild_CommunityMauCohort",
            220,
            4,
            1.15,
            88.4,
            "CommunityMauCohort_ResearchColloquium_event_join_bridge_Evt073"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_churn_risk_signal_074",
            "churn_risk_signal_opensourceday",
            "PDF_RENDER_POOL_COMMUNITYMAUCOHORT",
            "CyberDefenseLab_CommunityMauCohort",
            284,
            5,
            1.3,
            83.4,
            "CommunityMauCohort_OpenSourceDay_churn_risk_signal_Evt074"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_chapter_health_075",
            "chapter_health_keynoteplenary",
            "TX_PESSIMISTIC_COMMUNITYMAUCOHORT",
            "DebateUnion_CommunityMauCohort",
            73,
            1,
            1.45,
            95.9,
            "CommunityMauCohort_KeynotePlenary_chapter_health_Evt075"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_d30_sticky_ratio_076",
            "d30_sticky_ratio_paneldebate",
            "INDEX_COVERED_COMMUNITYMAUCOHORT",
            "DesignCollective_CommunityMauCohort",
            92,
            2,
            1.6,
            92.4,
            "CommunityMauCohort_PanelDebate_d30_sticky_ratio_Evt076"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_lurker_to_poster_077",
            "lurker_to_poster_campushackathon",
            "WS_FANOUT_SHARD_COMMUNITYMAUCOHORT",
            "CloudNativeChapter_CommunityMauCohort",
            121,
            3,
            1.75,
            89.0,
            "CommunityMauCohort_CampusHackathon_lurker_to_poster_Evt077"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_event_join_bridge_078",
            "event_join_bridge_workshoplab",
            "BATCH_ASYNC_JOB_COMMUNITYMAUCOHORT",
            "EngineeringGuild_CommunityMauCohort",
            180,
            4,
            1.9,
            92.4,
            "CommunityMauCohort_WorkshopLab_event_join_bridge_Evt078"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_churn_risk_signal_079",
            "churn_risk_signal_careerexpo",
            "SANDBOX_WEBHOOK_COMMUNITYMAUCOHORT",
            "CyberDefenseLab_CommunityMauCohort",
            244,
            5,
            2.05,
            88.4,
            "CommunityMauCohort_CareerExpo_churn_risk_signal_Evt079"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_chapter_health_080",
            "chapter_health_alumnisummit",
            "PDF_RENDER_POOL_COMMUNITYMAUCOHORT",
            "DebateUnion_CommunityMauCohort",
            308,
            1,
            1.0,
            83.4,
            "CommunityMauCohort_AlumniSummit_chapter_health_Evt080"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_d30_sticky_ratio_081",
            "d30_sticky_ratio_founderpitch",
            "TX_PESSIMISTIC_COMMUNITYMAUCOHORT",
            "DesignCollective_CommunityMauCohort",
            97,
            2,
            1.15,
            95.9,
            "CommunityMauCohort_FounderPitch_d30_sticky_ratio_Evt081"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_lurker_to_poster_082",
            "lurker_to_poster_volunteerdrive",
            "INDEX_COVERED_COMMUNITYMAUCOHORT",
            "CloudNativeChapter_CommunityMauCohort",
            116,
            3,
            1.3,
            92.4,
            "CommunityMauCohort_VolunteerDrive_lurker_to_poster_Evt082"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_event_join_bridge_083",
            "event_join_bridge_cluborientation",
            "WS_FANOUT_SHARD_COMMUNITYMAUCOHORT",
            "EngineeringGuild_CommunityMauCohort",
            145,
            4,
            1.45,
            89.0,
            "CommunityMauCohort_ClubOrientation_event_join_bridge_Evt083"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_churn_risk_signal_084",
            "churn_risk_signal_certificationexam",
            "BATCH_ASYNC_JOB_COMMUNITYMAUCOHORT",
            "CyberDefenseLab_CommunityMauCohort",
            120,
            5,
            1.6,
            92.4,
            "CommunityMauCohort_CertificationExam_churn_risk_signal_Evt084"
        ));
        return entries;
    }

    private static List<CommunityMauCohortPolicyRule> loadStageEpsilonPolicies() {
        List<CommunityMauCohortPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_chapter_health_085",
            "chapter_health_volunteerdrive",
            "PDF_RENDER_POOL_COMMUNITYMAUCOHORT",
            "DataScienceClub_CommunityMauCohort",
            244,
            1,
            1.75,
            84.6,
            "CommunityMauCohort_VolunteerDrive_chapter_health_Evt085"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_d30_sticky_ratio_086",
            "d30_sticky_ratio_cluborientation",
            "TX_PESSIMISTIC_COMMUNITYMAUCOHORT",
            "AthleticsCouncil_CommunityMauCohort",
            33,
            2,
            1.9,
            97.0,
            "CommunityMauCohort_ClubOrientation_d30_sticky_ratio_Evt086"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_lurker_to_poster_087",
            "lurker_to_poster_certificationexam",
            "INDEX_COVERED_COMMUNITYMAUCOHORT",
            "FinTechForum_CommunityMauCohort",
            52,
            3,
            2.05,
            93.6,
            "CommunityMauCohort_CertificationExam_lurker_to_poster_Evt087"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_event_join_bridge_088",
            "event_join_bridge_techsymposium",
            "WS_FANOUT_SHARD_COMMUNITYMAUCOHORT",
            "EntrepreneurCell_CommunityMauCohort",
            81,
            4,
            1.0,
            90.2,
            "CommunityMauCohort_TechSymposium_event_join_bridge_Evt088"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_churn_risk_signal_089",
            "churn_risk_signal_culturalfest",
            "BATCH_ASYNC_JOB_COMMUNITYMAUCOHORT",
            "RoboticsSociety_CommunityMauCohort",
            140,
            5,
            1.15,
            86.4,
            "CommunityMauCohort_CulturalFest_churn_risk_signal_Evt089"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_chapter_health_090",
            "chapter_health_sportsleague",
            "SANDBOX_WEBHOOK_COMMUNITYMAUCOHORT",
            "DataScienceClub_CommunityMauCohort",
            204,
            1,
            1.3,
            89.6,
            "CommunityMauCohort_SportsLeague_chapter_health_Evt090"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_d30_sticky_ratio_091",
            "d30_sticky_ratio_researchcolloquium",
            "PDF_RENDER_POOL_COMMUNITYMAUCOHORT",
            "AthleticsCouncil_CommunityMauCohort",
            268,
            2,
            1.45,
            84.6,
            "CommunityMauCohort_ResearchColloquium_d30_sticky_ratio_Evt091"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_lurker_to_poster_092",
            "lurker_to_poster_opensourceday",
            "TX_PESSIMISTIC_COMMUNITYMAUCOHORT",
            "FinTechForum_CommunityMauCohort",
            57,
            3,
            1.6,
            97.0,
            "CommunityMauCohort_OpenSourceDay_lurker_to_poster_Evt092"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_event_join_bridge_093",
            "event_join_bridge_keynoteplenary",
            "INDEX_COVERED_COMMUNITYMAUCOHORT",
            "EntrepreneurCell_CommunityMauCohort",
            76,
            4,
            1.75,
            93.6,
            "CommunityMauCohort_KeynotePlenary_event_join_bridge_Evt093"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_churn_risk_signal_094",
            "churn_risk_signal_paneldebate",
            "WS_FANOUT_SHARD_COMMUNITYMAUCOHORT",
            "RoboticsSociety_CommunityMauCohort",
            105,
            5,
            1.9,
            90.2,
            "CommunityMauCohort_PanelDebate_churn_risk_signal_Evt094"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_chapter_health_095",
            "chapter_health_campushackathon",
            "BATCH_ASYNC_JOB_COMMUNITYMAUCOHORT",
            "DataScienceClub_CommunityMauCohort",
            164,
            1,
            2.05,
            86.4,
            "CommunityMauCohort_CampusHackathon_chapter_health_Evt095"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_d30_sticky_ratio_096",
            "d30_sticky_ratio_workshoplab",
            "SANDBOX_WEBHOOK_COMMUNITYMAUCOHORT",
            "AthleticsCouncil_CommunityMauCohort",
            228,
            2,
            1.0,
            89.6,
            "CommunityMauCohort_WorkshopLab_d30_sticky_ratio_Evt096"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_lurker_to_poster_097",
            "lurker_to_poster_careerexpo",
            "PDF_RENDER_POOL_COMMUNITYMAUCOHORT",
            "FinTechForum_CommunityMauCohort",
            292,
            3,
            1.15,
            84.6,
            "CommunityMauCohort_CareerExpo_lurker_to_poster_Evt097"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_event_join_bridge_098",
            "event_join_bridge_alumnisummit",
            "TX_PESSIMISTIC_COMMUNITYMAUCOHORT",
            "EntrepreneurCell_CommunityMauCohort",
            81,
            4,
            1.3,
            97.0,
            "CommunityMauCohort_AlumniSummit_event_join_bridge_Evt098"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_churn_risk_signal_099",
            "churn_risk_signal_founderpitch",
            "INDEX_COVERED_COMMUNITYMAUCOHORT",
            "RoboticsSociety_CommunityMauCohort",
            100,
            5,
            1.45,
            93.6,
            "CommunityMauCohort_FounderPitch_churn_risk_signal_Evt099"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_chapter_health_100",
            "chapter_health_volunteerdrive",
            "WS_FANOUT_SHARD_COMMUNITYMAUCOHORT",
            "DataScienceClub_CommunityMauCohort",
            129,
            1,
            1.6,
            90.2,
            "CommunityMauCohort_VolunteerDrive_chapter_health_Evt100"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_d30_sticky_ratio_101",
            "d30_sticky_ratio_cluborientation",
            "BATCH_ASYNC_JOB_COMMUNITYMAUCOHORT",
            "AthleticsCouncil_CommunityMauCohort",
            188,
            2,
            1.75,
            86.4,
            "CommunityMauCohort_ClubOrientation_d30_sticky_ratio_Evt101"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_lurker_to_poster_102",
            "lurker_to_poster_certificationexam",
            "SANDBOX_WEBHOOK_COMMUNITYMAUCOHORT",
            "FinTechForum_CommunityMauCohort",
            252,
            3,
            1.9,
            89.6,
            "CommunityMauCohort_CertificationExam_lurker_to_poster_Evt102"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_event_join_bridge_103",
            "event_join_bridge_techsymposium",
            "PDF_RENDER_POOL_COMMUNITYMAUCOHORT",
            "EntrepreneurCell_CommunityMauCohort",
            316,
            4,
            2.05,
            84.6,
            "CommunityMauCohort_TechSymposium_event_join_bridge_Evt103"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_churn_risk_signal_104",
            "churn_risk_signal_culturalfest",
            "TX_PESSIMISTIC_COMMUNITYMAUCOHORT",
            "RoboticsSociety_CommunityMauCohort",
            105,
            5,
            1.0,
            97.0,
            "CommunityMauCohort_CulturalFest_churn_risk_signal_Evt104"
        ));
        entries.add(new CommunityMauCohortPolicyRule(
            "es_community_mau_cohort_chapter_health_105",
            "chapter_health_sportsleague",
            "INDEX_COVERED_COMMUNITYMAUCOHORT",
            "DataScienceClub_CommunityMauCohort",
            40,
            1,
            1.15,
            93.6,
            "CommunityMauCohort_SportsLeague_chapter_health_Evt105"
        ));
        return entries;
    }

    public double computeCommunityMauCohortD30StickyRatioSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CommunityMauCohort.d30_sticky_ratio");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeCommunityMauCohortLurkerToPosterSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CommunityMauCohort.lurker_to_poster");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeCommunityMauCohortEventJoinBridgeSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CommunityMauCohort.event_join_bridge");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeCommunityMauCohortChurnRiskSignalSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CommunityMauCohort.churn_risk_signal");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeCommunityMauCohortChapterHealthSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CommunityMauCohort.chapter_health");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
