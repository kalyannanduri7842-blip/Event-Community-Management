package com.eventsphere.domain.discoveryranking;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class InterestGraphRecDomainService {

    public record InterestGraphRecPolicyRule(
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

    public record InterestGraphRecAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<InterestGraphRecPolicyRule> violations
    ) {}

    private final Map<String, InterestGraphRecPolicyRule> policyCatalog = new LinkedHashMap<>();

    public InterestGraphRecDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<InterestGraphRecPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public InterestGraphRecAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<InterestGraphRecPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new InterestGraphRecAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<InterestGraphRecPolicyRule> loadStageAlphaPolicies() {
        List<InterestGraphRecPolicyRule> entries = new ArrayList<>(22);
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_club_affinity_vec_001",
            "club_affinity_vec_techsymposium",
            "INDEX_COVERED_INTERESTGRAPHREC",
            "RoboticsSociety_InterestGraphRec",
            44,
            2,
            1.15,
            96.0,
            "InterestGraphRec_TechSymposium_club_affinity_vec_Evt001"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_past_attend_dot_002",
            "past_attend_dot_culturalfest",
            "WS_FANOUT_SHARD_INTERESTGRAPHREC",
            "DataScienceClub_InterestGraphRec",
            73,
            3,
            1.3,
            92.6,
            "InterestGraphRec_CulturalFest_past_attend_dot_Evt002"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_peer_co_attend_003",
            "peer_co_attend_sportsleague",
            "BATCH_ASYNC_JOB_INTERESTGRAPHREC",
            "AthleticsCouncil_InterestGraphRec",
            132,
            4,
            1.45,
            88.8,
            "InterestGraphRec_SportsLeague_peer_co_attend_Evt003"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_novelty_diversity_004",
            "novelty_diversity_researchcolloquium",
            "SANDBOX_WEBHOOK_INTERESTGRAPHREC",
            "FinTechForum_InterestGraphRec",
            196,
            5,
            1.6,
            84.8,
            "InterestGraphRec_ResearchColloquium_novelty_diversity_Evt004"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_cold_start_mix_005",
            "cold_start_mix_opensourceday",
            "PDF_RENDER_POOL_INTERESTGRAPHREC",
            "EntrepreneurCell_InterestGraphRec",
            260,
            1,
            1.75,
            79.8,
            "InterestGraphRec_OpenSourceDay_cold_start_mix_Evt005"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_club_affinity_vec_006",
            "club_affinity_vec_keynoteplenary",
            "TX_PESSIMISTIC_INTERESTGRAPHREC",
            "RoboticsSociety_InterestGraphRec",
            49,
            2,
            1.9,
            97.0,
            "InterestGraphRec_KeynotePlenary_club_affinity_vec_Evt006"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_past_attend_dot_007",
            "past_attend_dot_paneldebate",
            "INDEX_COVERED_INTERESTGRAPHREC",
            "DataScienceClub_InterestGraphRec",
            68,
            3,
            2.05,
            96.0,
            "InterestGraphRec_PanelDebate_past_attend_dot_Evt007"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_peer_co_attend_008",
            "peer_co_attend_campushackathon",
            "WS_FANOUT_SHARD_INTERESTGRAPHREC",
            "AthleticsCouncil_InterestGraphRec",
            97,
            4,
            1.0,
            92.6,
            "InterestGraphRec_CampusHackathon_peer_co_attend_Evt008"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_novelty_diversity_009",
            "novelty_diversity_workshoplab",
            "BATCH_ASYNC_JOB_INTERESTGRAPHREC",
            "FinTechForum_InterestGraphRec",
            156,
            5,
            1.15,
            88.8,
            "InterestGraphRec_WorkshopLab_novelty_diversity_Evt009"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_cold_start_mix_010",
            "cold_start_mix_careerexpo",
            "SANDBOX_WEBHOOK_INTERESTGRAPHREC",
            "EntrepreneurCell_InterestGraphRec",
            220,
            1,
            1.3,
            84.8,
            "InterestGraphRec_CareerExpo_cold_start_mix_Evt010"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_club_affinity_vec_011",
            "club_affinity_vec_alumnisummit",
            "PDF_RENDER_POOL_INTERESTGRAPHREC",
            "RoboticsSociety_InterestGraphRec",
            284,
            2,
            1.45,
            79.8,
            "InterestGraphRec_AlumniSummit_club_affinity_vec_Evt011"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_past_attend_dot_012",
            "past_attend_dot_founderpitch",
            "TX_PESSIMISTIC_INTERESTGRAPHREC",
            "DataScienceClub_InterestGraphRec",
            73,
            3,
            1.6,
            97.0,
            "InterestGraphRec_FounderPitch_past_attend_dot_Evt012"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_peer_co_attend_013",
            "peer_co_attend_volunteerdrive",
            "INDEX_COVERED_INTERESTGRAPHREC",
            "AthleticsCouncil_InterestGraphRec",
            92,
            4,
            1.75,
            96.0,
            "InterestGraphRec_VolunteerDrive_peer_co_attend_Evt013"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_novelty_diversity_014",
            "novelty_diversity_cluborientation",
            "WS_FANOUT_SHARD_INTERESTGRAPHREC",
            "FinTechForum_InterestGraphRec",
            121,
            5,
            1.9,
            92.6,
            "InterestGraphRec_ClubOrientation_novelty_diversity_Evt014"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_cold_start_mix_015",
            "cold_start_mix_certificationexam",
            "BATCH_ASYNC_JOB_INTERESTGRAPHREC",
            "EntrepreneurCell_InterestGraphRec",
            180,
            1,
            2.05,
            88.8,
            "InterestGraphRec_CertificationExam_cold_start_mix_Evt015"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_club_affinity_vec_016",
            "club_affinity_vec_techsymposium",
            "SANDBOX_WEBHOOK_INTERESTGRAPHREC",
            "RoboticsSociety_InterestGraphRec",
            244,
            2,
            1.0,
            84.8,
            "InterestGraphRec_TechSymposium_club_affinity_vec_Evt016"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_past_attend_dot_017",
            "past_attend_dot_culturalfest",
            "PDF_RENDER_POOL_INTERESTGRAPHREC",
            "DataScienceClub_InterestGraphRec",
            308,
            3,
            1.15,
            79.8,
            "InterestGraphRec_CulturalFest_past_attend_dot_Evt017"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_peer_co_attend_018",
            "peer_co_attend_sportsleague",
            "TX_PESSIMISTIC_INTERESTGRAPHREC",
            "AthleticsCouncil_InterestGraphRec",
            97,
            4,
            1.3,
            97.0,
            "InterestGraphRec_SportsLeague_peer_co_attend_Evt018"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_novelty_diversity_019",
            "novelty_diversity_researchcolloquium",
            "INDEX_COVERED_INTERESTGRAPHREC",
            "FinTechForum_InterestGraphRec",
            116,
            5,
            1.45,
            96.0,
            "InterestGraphRec_ResearchColloquium_novelty_diversity_Evt019"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_cold_start_mix_020",
            "cold_start_mix_opensourceday",
            "WS_FANOUT_SHARD_INTERESTGRAPHREC",
            "EntrepreneurCell_InterestGraphRec",
            145,
            1,
            1.6,
            92.6,
            "InterestGraphRec_OpenSourceDay_cold_start_mix_Evt020"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_club_affinity_vec_021",
            "club_affinity_vec_keynoteplenary",
            "BATCH_ASYNC_JOB_INTERESTGRAPHREC",
            "RoboticsSociety_InterestGraphRec",
            120,
            2,
            1.75,
            88.8,
            "InterestGraphRec_KeynotePlenary_club_affinity_vec_Evt021"
        ));
        return entries;
    }

    private static List<InterestGraphRecPolicyRule> loadStageBetaPolicies() {
        List<InterestGraphRecPolicyRule> entries = new ArrayList<>(22);
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_past_attend_dot_022",
            "past_attend_dot_researchcolloquium",
            "PDF_RENDER_POOL_INTERESTGRAPHREC",
            "DesignCollective_InterestGraphRec",
            244,
            3,
            1.9,
            81.0,
            "InterestGraphRec_ResearchColloquium_past_attend_dot_Evt022"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_peer_co_attend_023",
            "peer_co_attend_opensourceday",
            "TX_PESSIMISTIC_INTERESTGRAPHREC",
            "CloudNativeChapter_InterestGraphRec",
            33,
            4,
            2.05,
            93.5,
            "InterestGraphRec_OpenSourceDay_peer_co_attend_Evt023"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_novelty_diversity_024",
            "novelty_diversity_keynoteplenary",
            "INDEX_COVERED_INTERESTGRAPHREC",
            "EngineeringGuild_InterestGraphRec",
            52,
            5,
            1.0,
            97.0,
            "InterestGraphRec_KeynotePlenary_novelty_diversity_Evt024"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_cold_start_mix_025",
            "cold_start_mix_paneldebate",
            "WS_FANOUT_SHARD_INTERESTGRAPHREC",
            "CyberDefenseLab_InterestGraphRec",
            81,
            1,
            1.15,
            93.8,
            "InterestGraphRec_PanelDebate_cold_start_mix_Evt025"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_club_affinity_vec_026",
            "club_affinity_vec_campushackathon",
            "BATCH_ASYNC_JOB_INTERESTGRAPHREC",
            "DebateUnion_InterestGraphRec",
            140,
            2,
            1.3,
            90.0,
            "InterestGraphRec_CampusHackathon_club_affinity_vec_Evt026"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_past_attend_dot_027",
            "past_attend_dot_workshoplab",
            "SANDBOX_WEBHOOK_INTERESTGRAPHREC",
            "DesignCollective_InterestGraphRec",
            204,
            3,
            1.45,
            86.0,
            "InterestGraphRec_WorkshopLab_past_attend_dot_Evt027"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_peer_co_attend_028",
            "peer_co_attend_careerexpo",
            "PDF_RENDER_POOL_INTERESTGRAPHREC",
            "CloudNativeChapter_InterestGraphRec",
            268,
            4,
            1.6,
            81.0,
            "InterestGraphRec_CareerExpo_peer_co_attend_Evt028"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_novelty_diversity_029",
            "novelty_diversity_alumnisummit",
            "TX_PESSIMISTIC_INTERESTGRAPHREC",
            "EngineeringGuild_InterestGraphRec",
            57,
            5,
            1.75,
            93.5,
            "InterestGraphRec_AlumniSummit_novelty_diversity_Evt029"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_cold_start_mix_030",
            "cold_start_mix_founderpitch",
            "INDEX_COVERED_INTERESTGRAPHREC",
            "CyberDefenseLab_InterestGraphRec",
            76,
            1,
            1.9,
            97.0,
            "InterestGraphRec_FounderPitch_cold_start_mix_Evt030"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_club_affinity_vec_031",
            "club_affinity_vec_volunteerdrive",
            "WS_FANOUT_SHARD_INTERESTGRAPHREC",
            "DebateUnion_InterestGraphRec",
            105,
            2,
            2.05,
            93.8,
            "InterestGraphRec_VolunteerDrive_club_affinity_vec_Evt031"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_past_attend_dot_032",
            "past_attend_dot_cluborientation",
            "BATCH_ASYNC_JOB_INTERESTGRAPHREC",
            "DesignCollective_InterestGraphRec",
            164,
            3,
            1.0,
            90.0,
            "InterestGraphRec_ClubOrientation_past_attend_dot_Evt032"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_peer_co_attend_033",
            "peer_co_attend_certificationexam",
            "SANDBOX_WEBHOOK_INTERESTGRAPHREC",
            "CloudNativeChapter_InterestGraphRec",
            228,
            4,
            1.15,
            86.0,
            "InterestGraphRec_CertificationExam_peer_co_attend_Evt033"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_novelty_diversity_034",
            "novelty_diversity_techsymposium",
            "PDF_RENDER_POOL_INTERESTGRAPHREC",
            "EngineeringGuild_InterestGraphRec",
            292,
            5,
            1.3,
            81.0,
            "InterestGraphRec_TechSymposium_novelty_diversity_Evt034"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_cold_start_mix_035",
            "cold_start_mix_culturalfest",
            "TX_PESSIMISTIC_INTERESTGRAPHREC",
            "CyberDefenseLab_InterestGraphRec",
            81,
            1,
            1.45,
            93.5,
            "InterestGraphRec_CulturalFest_cold_start_mix_Evt035"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_club_affinity_vec_036",
            "club_affinity_vec_sportsleague",
            "INDEX_COVERED_INTERESTGRAPHREC",
            "DebateUnion_InterestGraphRec",
            100,
            2,
            1.6,
            97.0,
            "InterestGraphRec_SportsLeague_club_affinity_vec_Evt036"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_past_attend_dot_037",
            "past_attend_dot_researchcolloquium",
            "WS_FANOUT_SHARD_INTERESTGRAPHREC",
            "DesignCollective_InterestGraphRec",
            129,
            3,
            1.75,
            93.8,
            "InterestGraphRec_ResearchColloquium_past_attend_dot_Evt037"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_peer_co_attend_038",
            "peer_co_attend_opensourceday",
            "BATCH_ASYNC_JOB_INTERESTGRAPHREC",
            "CloudNativeChapter_InterestGraphRec",
            188,
            4,
            1.9,
            90.0,
            "InterestGraphRec_OpenSourceDay_peer_co_attend_Evt038"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_novelty_diversity_039",
            "novelty_diversity_keynoteplenary",
            "SANDBOX_WEBHOOK_INTERESTGRAPHREC",
            "EngineeringGuild_InterestGraphRec",
            252,
            5,
            2.05,
            86.0,
            "InterestGraphRec_KeynotePlenary_novelty_diversity_Evt039"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_cold_start_mix_040",
            "cold_start_mix_paneldebate",
            "PDF_RENDER_POOL_INTERESTGRAPHREC",
            "CyberDefenseLab_InterestGraphRec",
            316,
            1,
            1.0,
            81.0,
            "InterestGraphRec_PanelDebate_cold_start_mix_Evt040"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_club_affinity_vec_041",
            "club_affinity_vec_campushackathon",
            "TX_PESSIMISTIC_INTERESTGRAPHREC",
            "DebateUnion_InterestGraphRec",
            105,
            2,
            1.15,
            93.5,
            "InterestGraphRec_CampusHackathon_club_affinity_vec_Evt041"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_past_attend_dot_042",
            "past_attend_dot_workshoplab",
            "INDEX_COVERED_INTERESTGRAPHREC",
            "DesignCollective_InterestGraphRec",
            40,
            3,
            1.3,
            97.0,
            "InterestGraphRec_WorkshopLab_past_attend_dot_Evt042"
        ));
        return entries;
    }

    private static List<InterestGraphRecPolicyRule> loadStageGammaPolicies() {
        List<InterestGraphRecPolicyRule> entries = new ArrayList<>(22);
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_peer_co_attend_043",
            "peer_co_attend_paneldebate",
            "BATCH_ASYNC_JOB_INTERESTGRAPHREC",
            "FinTechForum_InterestGraphRec",
            124,
            4,
            1.45,
            91.2,
            "InterestGraphRec_PanelDebate_peer_co_attend_Evt043"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_novelty_diversity_044",
            "novelty_diversity_campushackathon",
            "SANDBOX_WEBHOOK_INTERESTGRAPHREC",
            "EntrepreneurCell_InterestGraphRec",
            188,
            5,
            1.6,
            87.2,
            "InterestGraphRec_CampusHackathon_novelty_diversity_Evt044"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_cold_start_mix_045",
            "cold_start_mix_workshoplab",
            "PDF_RENDER_POOL_INTERESTGRAPHREC",
            "RoboticsSociety_InterestGraphRec",
            252,
            1,
            1.75,
            82.2,
            "InterestGraphRec_WorkshopLab_cold_start_mix_Evt045"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_club_affinity_vec_046",
            "club_affinity_vec_careerexpo",
            "TX_PESSIMISTIC_INTERESTGRAPHREC",
            "DataScienceClub_InterestGraphRec",
            41,
            2,
            1.9,
            94.7,
            "InterestGraphRec_CareerExpo_club_affinity_vec_Evt046"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_past_attend_dot_047",
            "past_attend_dot_alumnisummit",
            "INDEX_COVERED_INTERESTGRAPHREC",
            "AthleticsCouncil_InterestGraphRec",
            60,
            3,
            2.05,
            91.2,
            "InterestGraphRec_AlumniSummit_past_attend_dot_Evt047"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_peer_co_attend_048",
            "peer_co_attend_founderpitch",
            "WS_FANOUT_SHARD_INTERESTGRAPHREC",
            "FinTechForum_InterestGraphRec",
            89,
            4,
            1.0,
            95.0,
            "InterestGraphRec_FounderPitch_peer_co_attend_Evt048"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_novelty_diversity_049",
            "novelty_diversity_volunteerdrive",
            "BATCH_ASYNC_JOB_INTERESTGRAPHREC",
            "EntrepreneurCell_InterestGraphRec",
            148,
            5,
            1.15,
            91.2,
            "InterestGraphRec_VolunteerDrive_novelty_diversity_Evt049"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_cold_start_mix_050",
            "cold_start_mix_cluborientation",
            "SANDBOX_WEBHOOK_INTERESTGRAPHREC",
            "RoboticsSociety_InterestGraphRec",
            212,
            1,
            1.3,
            87.2,
            "InterestGraphRec_ClubOrientation_cold_start_mix_Evt050"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_club_affinity_vec_051",
            "club_affinity_vec_certificationexam",
            "PDF_RENDER_POOL_INTERESTGRAPHREC",
            "DataScienceClub_InterestGraphRec",
            276,
            2,
            1.45,
            82.2,
            "InterestGraphRec_CertificationExam_club_affinity_vec_Evt051"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_past_attend_dot_052",
            "past_attend_dot_techsymposium",
            "TX_PESSIMISTIC_INTERESTGRAPHREC",
            "AthleticsCouncil_InterestGraphRec",
            65,
            3,
            1.6,
            94.7,
            "InterestGraphRec_TechSymposium_past_attend_dot_Evt052"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_peer_co_attend_053",
            "peer_co_attend_culturalfest",
            "INDEX_COVERED_INTERESTGRAPHREC",
            "FinTechForum_InterestGraphRec",
            84,
            4,
            1.75,
            91.2,
            "InterestGraphRec_CulturalFest_peer_co_attend_Evt053"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_novelty_diversity_054",
            "novelty_diversity_sportsleague",
            "WS_FANOUT_SHARD_INTERESTGRAPHREC",
            "EntrepreneurCell_InterestGraphRec",
            113,
            5,
            1.9,
            95.0,
            "InterestGraphRec_SportsLeague_novelty_diversity_Evt054"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_cold_start_mix_055",
            "cold_start_mix_researchcolloquium",
            "BATCH_ASYNC_JOB_INTERESTGRAPHREC",
            "RoboticsSociety_InterestGraphRec",
            172,
            1,
            2.05,
            91.2,
            "InterestGraphRec_ResearchColloquium_cold_start_mix_Evt055"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_club_affinity_vec_056",
            "club_affinity_vec_opensourceday",
            "SANDBOX_WEBHOOK_INTERESTGRAPHREC",
            "DataScienceClub_InterestGraphRec",
            236,
            2,
            1.0,
            87.2,
            "InterestGraphRec_OpenSourceDay_club_affinity_vec_Evt056"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_past_attend_dot_057",
            "past_attend_dot_keynoteplenary",
            "PDF_RENDER_POOL_INTERESTGRAPHREC",
            "AthleticsCouncil_InterestGraphRec",
            300,
            3,
            1.15,
            82.2,
            "InterestGraphRec_KeynotePlenary_past_attend_dot_Evt057"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_peer_co_attend_058",
            "peer_co_attend_paneldebate",
            "TX_PESSIMISTIC_INTERESTGRAPHREC",
            "FinTechForum_InterestGraphRec",
            89,
            4,
            1.3,
            94.7,
            "InterestGraphRec_PanelDebate_peer_co_attend_Evt058"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_novelty_diversity_059",
            "novelty_diversity_campushackathon",
            "INDEX_COVERED_INTERESTGRAPHREC",
            "EntrepreneurCell_InterestGraphRec",
            108,
            5,
            1.45,
            91.2,
            "InterestGraphRec_CampusHackathon_novelty_diversity_Evt059"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_cold_start_mix_060",
            "cold_start_mix_workshoplab",
            "WS_FANOUT_SHARD_INTERESTGRAPHREC",
            "RoboticsSociety_InterestGraphRec",
            137,
            1,
            1.6,
            95.0,
            "InterestGraphRec_WorkshopLab_cold_start_mix_Evt060"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_club_affinity_vec_061",
            "club_affinity_vec_careerexpo",
            "BATCH_ASYNC_JOB_INTERESTGRAPHREC",
            "DataScienceClub_InterestGraphRec",
            196,
            2,
            1.75,
            91.2,
            "InterestGraphRec_CareerExpo_club_affinity_vec_Evt061"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_past_attend_dot_062",
            "past_attend_dot_alumnisummit",
            "SANDBOX_WEBHOOK_INTERESTGRAPHREC",
            "AthleticsCouncil_InterestGraphRec",
            260,
            3,
            1.9,
            87.2,
            "InterestGraphRec_AlumniSummit_past_attend_dot_Evt062"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_peer_co_attend_063",
            "peer_co_attend_founderpitch",
            "PDF_RENDER_POOL_INTERESTGRAPHREC",
            "FinTechForum_InterestGraphRec",
            240,
            4,
            2.05,
            82.2,
            "InterestGraphRec_FounderPitch_peer_co_attend_Evt063"
        ));
        return entries;
    }

    private static List<InterestGraphRecPolicyRule> loadStageDeltaPolicies() {
        List<InterestGraphRecPolicyRule> entries = new ArrayList<>(22);
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_novelty_diversity_064",
            "novelty_diversity_careerexpo",
            "INDEX_COVERED_INTERESTGRAPHREC",
            "CyberDefenseLab_InterestGraphRec",
            44,
            5,
            1.0,
            92.4,
            "InterestGraphRec_CareerExpo_novelty_diversity_Evt064"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_cold_start_mix_065",
            "cold_start_mix_alumnisummit",
            "WS_FANOUT_SHARD_INTERESTGRAPHREC",
            "DebateUnion_InterestGraphRec",
            73,
            1,
            1.15,
            89.0,
            "InterestGraphRec_AlumniSummit_cold_start_mix_Evt065"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_club_affinity_vec_066",
            "club_affinity_vec_founderpitch",
            "BATCH_ASYNC_JOB_INTERESTGRAPHREC",
            "DesignCollective_InterestGraphRec",
            132,
            2,
            1.3,
            92.4,
            "InterestGraphRec_FounderPitch_club_affinity_vec_Evt066"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_past_attend_dot_067",
            "past_attend_dot_volunteerdrive",
            "SANDBOX_WEBHOOK_INTERESTGRAPHREC",
            "CloudNativeChapter_InterestGraphRec",
            196,
            3,
            1.45,
            88.4,
            "InterestGraphRec_VolunteerDrive_past_attend_dot_Evt067"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_peer_co_attend_068",
            "peer_co_attend_cluborientation",
            "PDF_RENDER_POOL_INTERESTGRAPHREC",
            "EngineeringGuild_InterestGraphRec",
            260,
            4,
            1.6,
            83.4,
            "InterestGraphRec_ClubOrientation_peer_co_attend_Evt068"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_novelty_diversity_069",
            "novelty_diversity_certificationexam",
            "TX_PESSIMISTIC_INTERESTGRAPHREC",
            "CyberDefenseLab_InterestGraphRec",
            49,
            5,
            1.75,
            95.9,
            "InterestGraphRec_CertificationExam_novelty_diversity_Evt069"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_cold_start_mix_070",
            "cold_start_mix_techsymposium",
            "INDEX_COVERED_INTERESTGRAPHREC",
            "DebateUnion_InterestGraphRec",
            68,
            1,
            1.9,
            92.4,
            "InterestGraphRec_TechSymposium_cold_start_mix_Evt070"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_club_affinity_vec_071",
            "club_affinity_vec_culturalfest",
            "WS_FANOUT_SHARD_INTERESTGRAPHREC",
            "DesignCollective_InterestGraphRec",
            97,
            2,
            2.05,
            89.0,
            "InterestGraphRec_CulturalFest_club_affinity_vec_Evt071"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_past_attend_dot_072",
            "past_attend_dot_sportsleague",
            "BATCH_ASYNC_JOB_INTERESTGRAPHREC",
            "CloudNativeChapter_InterestGraphRec",
            156,
            3,
            1.0,
            92.4,
            "InterestGraphRec_SportsLeague_past_attend_dot_Evt072"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_peer_co_attend_073",
            "peer_co_attend_researchcolloquium",
            "SANDBOX_WEBHOOK_INTERESTGRAPHREC",
            "EngineeringGuild_InterestGraphRec",
            220,
            4,
            1.15,
            88.4,
            "InterestGraphRec_ResearchColloquium_peer_co_attend_Evt073"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_novelty_diversity_074",
            "novelty_diversity_opensourceday",
            "PDF_RENDER_POOL_INTERESTGRAPHREC",
            "CyberDefenseLab_InterestGraphRec",
            284,
            5,
            1.3,
            83.4,
            "InterestGraphRec_OpenSourceDay_novelty_diversity_Evt074"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_cold_start_mix_075",
            "cold_start_mix_keynoteplenary",
            "TX_PESSIMISTIC_INTERESTGRAPHREC",
            "DebateUnion_InterestGraphRec",
            73,
            1,
            1.45,
            95.9,
            "InterestGraphRec_KeynotePlenary_cold_start_mix_Evt075"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_club_affinity_vec_076",
            "club_affinity_vec_paneldebate",
            "INDEX_COVERED_INTERESTGRAPHREC",
            "DesignCollective_InterestGraphRec",
            92,
            2,
            1.6,
            92.4,
            "InterestGraphRec_PanelDebate_club_affinity_vec_Evt076"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_past_attend_dot_077",
            "past_attend_dot_campushackathon",
            "WS_FANOUT_SHARD_INTERESTGRAPHREC",
            "CloudNativeChapter_InterestGraphRec",
            121,
            3,
            1.75,
            89.0,
            "InterestGraphRec_CampusHackathon_past_attend_dot_Evt077"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_peer_co_attend_078",
            "peer_co_attend_workshoplab",
            "BATCH_ASYNC_JOB_INTERESTGRAPHREC",
            "EngineeringGuild_InterestGraphRec",
            180,
            4,
            1.9,
            92.4,
            "InterestGraphRec_WorkshopLab_peer_co_attend_Evt078"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_novelty_diversity_079",
            "novelty_diversity_careerexpo",
            "SANDBOX_WEBHOOK_INTERESTGRAPHREC",
            "CyberDefenseLab_InterestGraphRec",
            244,
            5,
            2.05,
            88.4,
            "InterestGraphRec_CareerExpo_novelty_diversity_Evt079"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_cold_start_mix_080",
            "cold_start_mix_alumnisummit",
            "PDF_RENDER_POOL_INTERESTGRAPHREC",
            "DebateUnion_InterestGraphRec",
            308,
            1,
            1.0,
            83.4,
            "InterestGraphRec_AlumniSummit_cold_start_mix_Evt080"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_club_affinity_vec_081",
            "club_affinity_vec_founderpitch",
            "TX_PESSIMISTIC_INTERESTGRAPHREC",
            "DesignCollective_InterestGraphRec",
            97,
            2,
            1.15,
            95.9,
            "InterestGraphRec_FounderPitch_club_affinity_vec_Evt081"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_past_attend_dot_082",
            "past_attend_dot_volunteerdrive",
            "INDEX_COVERED_INTERESTGRAPHREC",
            "CloudNativeChapter_InterestGraphRec",
            116,
            3,
            1.3,
            92.4,
            "InterestGraphRec_VolunteerDrive_past_attend_dot_Evt082"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_peer_co_attend_083",
            "peer_co_attend_cluborientation",
            "WS_FANOUT_SHARD_INTERESTGRAPHREC",
            "EngineeringGuild_InterestGraphRec",
            145,
            4,
            1.45,
            89.0,
            "InterestGraphRec_ClubOrientation_peer_co_attend_Evt083"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_novelty_diversity_084",
            "novelty_diversity_certificationexam",
            "BATCH_ASYNC_JOB_INTERESTGRAPHREC",
            "CyberDefenseLab_InterestGraphRec",
            120,
            5,
            1.6,
            92.4,
            "InterestGraphRec_CertificationExam_novelty_diversity_Evt084"
        ));
        return entries;
    }

    private static List<InterestGraphRecPolicyRule> loadStageEpsilonPolicies() {
        List<InterestGraphRecPolicyRule> entries = new ArrayList<>(22);
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_cold_start_mix_085",
            "cold_start_mix_volunteerdrive",
            "PDF_RENDER_POOL_INTERESTGRAPHREC",
            "DataScienceClub_InterestGraphRec",
            244,
            1,
            1.75,
            84.6,
            "InterestGraphRec_VolunteerDrive_cold_start_mix_Evt085"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_club_affinity_vec_086",
            "club_affinity_vec_cluborientation",
            "TX_PESSIMISTIC_INTERESTGRAPHREC",
            "AthleticsCouncil_InterestGraphRec",
            33,
            2,
            1.9,
            97.0,
            "InterestGraphRec_ClubOrientation_club_affinity_vec_Evt086"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_past_attend_dot_087",
            "past_attend_dot_certificationexam",
            "INDEX_COVERED_INTERESTGRAPHREC",
            "FinTechForum_InterestGraphRec",
            52,
            3,
            2.05,
            93.6,
            "InterestGraphRec_CertificationExam_past_attend_dot_Evt087"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_peer_co_attend_088",
            "peer_co_attend_techsymposium",
            "WS_FANOUT_SHARD_INTERESTGRAPHREC",
            "EntrepreneurCell_InterestGraphRec",
            81,
            4,
            1.0,
            90.2,
            "InterestGraphRec_TechSymposium_peer_co_attend_Evt088"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_novelty_diversity_089",
            "novelty_diversity_culturalfest",
            "BATCH_ASYNC_JOB_INTERESTGRAPHREC",
            "RoboticsSociety_InterestGraphRec",
            140,
            5,
            1.15,
            86.4,
            "InterestGraphRec_CulturalFest_novelty_diversity_Evt089"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_cold_start_mix_090",
            "cold_start_mix_sportsleague",
            "SANDBOX_WEBHOOK_INTERESTGRAPHREC",
            "DataScienceClub_InterestGraphRec",
            204,
            1,
            1.3,
            89.6,
            "InterestGraphRec_SportsLeague_cold_start_mix_Evt090"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_club_affinity_vec_091",
            "club_affinity_vec_researchcolloquium",
            "PDF_RENDER_POOL_INTERESTGRAPHREC",
            "AthleticsCouncil_InterestGraphRec",
            268,
            2,
            1.45,
            84.6,
            "InterestGraphRec_ResearchColloquium_club_affinity_vec_Evt091"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_past_attend_dot_092",
            "past_attend_dot_opensourceday",
            "TX_PESSIMISTIC_INTERESTGRAPHREC",
            "FinTechForum_InterestGraphRec",
            57,
            3,
            1.6,
            97.0,
            "InterestGraphRec_OpenSourceDay_past_attend_dot_Evt092"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_peer_co_attend_093",
            "peer_co_attend_keynoteplenary",
            "INDEX_COVERED_INTERESTGRAPHREC",
            "EntrepreneurCell_InterestGraphRec",
            76,
            4,
            1.75,
            93.6,
            "InterestGraphRec_KeynotePlenary_peer_co_attend_Evt093"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_novelty_diversity_094",
            "novelty_diversity_paneldebate",
            "WS_FANOUT_SHARD_INTERESTGRAPHREC",
            "RoboticsSociety_InterestGraphRec",
            105,
            5,
            1.9,
            90.2,
            "InterestGraphRec_PanelDebate_novelty_diversity_Evt094"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_cold_start_mix_095",
            "cold_start_mix_campushackathon",
            "BATCH_ASYNC_JOB_INTERESTGRAPHREC",
            "DataScienceClub_InterestGraphRec",
            164,
            1,
            2.05,
            86.4,
            "InterestGraphRec_CampusHackathon_cold_start_mix_Evt095"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_club_affinity_vec_096",
            "club_affinity_vec_workshoplab",
            "SANDBOX_WEBHOOK_INTERESTGRAPHREC",
            "AthleticsCouncil_InterestGraphRec",
            228,
            2,
            1.0,
            89.6,
            "InterestGraphRec_WorkshopLab_club_affinity_vec_Evt096"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_past_attend_dot_097",
            "past_attend_dot_careerexpo",
            "PDF_RENDER_POOL_INTERESTGRAPHREC",
            "FinTechForum_InterestGraphRec",
            292,
            3,
            1.15,
            84.6,
            "InterestGraphRec_CareerExpo_past_attend_dot_Evt097"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_peer_co_attend_098",
            "peer_co_attend_alumnisummit",
            "TX_PESSIMISTIC_INTERESTGRAPHREC",
            "EntrepreneurCell_InterestGraphRec",
            81,
            4,
            1.3,
            97.0,
            "InterestGraphRec_AlumniSummit_peer_co_attend_Evt098"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_novelty_diversity_099",
            "novelty_diversity_founderpitch",
            "INDEX_COVERED_INTERESTGRAPHREC",
            "RoboticsSociety_InterestGraphRec",
            100,
            5,
            1.45,
            93.6,
            "InterestGraphRec_FounderPitch_novelty_diversity_Evt099"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_cold_start_mix_100",
            "cold_start_mix_volunteerdrive",
            "WS_FANOUT_SHARD_INTERESTGRAPHREC",
            "DataScienceClub_InterestGraphRec",
            129,
            1,
            1.6,
            90.2,
            "InterestGraphRec_VolunteerDrive_cold_start_mix_Evt100"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_club_affinity_vec_101",
            "club_affinity_vec_cluborientation",
            "BATCH_ASYNC_JOB_INTERESTGRAPHREC",
            "AthleticsCouncil_InterestGraphRec",
            188,
            2,
            1.75,
            86.4,
            "InterestGraphRec_ClubOrientation_club_affinity_vec_Evt101"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_past_attend_dot_102",
            "past_attend_dot_certificationexam",
            "SANDBOX_WEBHOOK_INTERESTGRAPHREC",
            "FinTechForum_InterestGraphRec",
            252,
            3,
            1.9,
            89.6,
            "InterestGraphRec_CertificationExam_past_attend_dot_Evt102"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_peer_co_attend_103",
            "peer_co_attend_techsymposium",
            "PDF_RENDER_POOL_INTERESTGRAPHREC",
            "EntrepreneurCell_InterestGraphRec",
            316,
            4,
            2.05,
            84.6,
            "InterestGraphRec_TechSymposium_peer_co_attend_Evt103"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_novelty_diversity_104",
            "novelty_diversity_culturalfest",
            "TX_PESSIMISTIC_INTERESTGRAPHREC",
            "RoboticsSociety_InterestGraphRec",
            105,
            5,
            1.0,
            97.0,
            "InterestGraphRec_CulturalFest_novelty_diversity_Evt104"
        ));
        entries.add(new InterestGraphRecPolicyRule(
            "es_interest_graph_rec_cold_start_mix_105",
            "cold_start_mix_sportsleague",
            "INDEX_COVERED_INTERESTGRAPHREC",
            "DataScienceClub_InterestGraphRec",
            40,
            1,
            1.15,
            93.6,
            "InterestGraphRec_SportsLeague_cold_start_mix_Evt105"
        ));
        return entries;
    }

    public double computeInterestGraphRecClubAffinityVecSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for InterestGraphRec.club_affinity_vec");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeInterestGraphRecPastAttendDotSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for InterestGraphRec.past_attend_dot");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeInterestGraphRecPeerCoAttendSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for InterestGraphRec.peer_co_attend");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeInterestGraphRecNoveltyDiversitySlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for InterestGraphRec.novelty_diversity");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeInterestGraphRecColdStartMixSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for InterestGraphRec.cold_start_mix");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
