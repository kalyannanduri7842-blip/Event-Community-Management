package com.eventsphere.domain.qrcheckin;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class GateThroughputSimDomainService {

    public record GateThroughputSimPolicyRule(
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

    public record GateThroughputSimAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<GateThroughputSimPolicyRule> violations
    ) {}

    private final Map<String, GateThroughputSimPolicyRule> policyCatalog = new LinkedHashMap<>();

    public GateThroughputSimDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<GateThroughputSimPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public GateThroughputSimAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<GateThroughputSimPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new GateThroughputSimAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<GateThroughputSimPolicyRule> loadStageAlphaPolicies() {
        List<GateThroughputSimPolicyRule> entries = new ArrayList<>(22);
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_scanner_lane_tps_001",
            "scanner_lane_tps_techsymposium",
            "INDEX_COVERED_GATETHROUGHPUTSIM",
            "RoboticsSociety_GateThroughputSim",
            44,
            2,
            1.15,
            96.0,
            "GateThroughputSim_TechSymposium_scanner_lane_tps_Evt001"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_queue_wait_erlang_002",
            "queue_wait_erlang_culturalfest",
            "WS_FANOUT_SHARD_GATETHROUGHPUTSIM",
            "DataScienceClub_GateThroughputSim",
            73,
            3,
            1.3,
            92.6,
            "GateThroughputSim_CulturalFest_queue_wait_erlang_Evt002"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_peak_arrival_wave_003",
            "peak_arrival_wave_sportsleague",
            "BATCH_ASYNC_JOB_GATETHROUGHPUTSIM",
            "AthleticsCouncil_GateThroughputSim",
            132,
            4,
            1.45,
            88.8,
            "GateThroughputSim_SportsLeague_peak_arrival_wave_Evt003"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_vip_fast_lane_004",
            "vip_fast_lane_researchcolloquium",
            "SANDBOX_WEBHOOK_GATETHROUGHPUTSIM",
            "FinTechForum_GateThroughputSim",
            196,
            5,
            1.6,
            84.8,
            "GateThroughputSim_ResearchColloquium_vip_fast_lane_Evt004"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_staff_redeploy_005",
            "staff_redeploy_opensourceday",
            "PDF_RENDER_POOL_GATETHROUGHPUTSIM",
            "EntrepreneurCell_GateThroughputSim",
            260,
            1,
            1.75,
            79.8,
            "GateThroughputSim_OpenSourceDay_staff_redeploy_Evt005"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_scanner_lane_tps_006",
            "scanner_lane_tps_keynoteplenary",
            "TX_PESSIMISTIC_GATETHROUGHPUTSIM",
            "RoboticsSociety_GateThroughputSim",
            49,
            2,
            1.9,
            97.0,
            "GateThroughputSim_KeynotePlenary_scanner_lane_tps_Evt006"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_queue_wait_erlang_007",
            "queue_wait_erlang_paneldebate",
            "INDEX_COVERED_GATETHROUGHPUTSIM",
            "DataScienceClub_GateThroughputSim",
            68,
            3,
            2.05,
            96.0,
            "GateThroughputSim_PanelDebate_queue_wait_erlang_Evt007"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_peak_arrival_wave_008",
            "peak_arrival_wave_campushackathon",
            "WS_FANOUT_SHARD_GATETHROUGHPUTSIM",
            "AthleticsCouncil_GateThroughputSim",
            97,
            4,
            1.0,
            92.6,
            "GateThroughputSim_CampusHackathon_peak_arrival_wave_Evt008"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_vip_fast_lane_009",
            "vip_fast_lane_workshoplab",
            "BATCH_ASYNC_JOB_GATETHROUGHPUTSIM",
            "FinTechForum_GateThroughputSim",
            156,
            5,
            1.15,
            88.8,
            "GateThroughputSim_WorkshopLab_vip_fast_lane_Evt009"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_staff_redeploy_010",
            "staff_redeploy_careerexpo",
            "SANDBOX_WEBHOOK_GATETHROUGHPUTSIM",
            "EntrepreneurCell_GateThroughputSim",
            220,
            1,
            1.3,
            84.8,
            "GateThroughputSim_CareerExpo_staff_redeploy_Evt010"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_scanner_lane_tps_011",
            "scanner_lane_tps_alumnisummit",
            "PDF_RENDER_POOL_GATETHROUGHPUTSIM",
            "RoboticsSociety_GateThroughputSim",
            284,
            2,
            1.45,
            79.8,
            "GateThroughputSim_AlumniSummit_scanner_lane_tps_Evt011"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_queue_wait_erlang_012",
            "queue_wait_erlang_founderpitch",
            "TX_PESSIMISTIC_GATETHROUGHPUTSIM",
            "DataScienceClub_GateThroughputSim",
            73,
            3,
            1.6,
            97.0,
            "GateThroughputSim_FounderPitch_queue_wait_erlang_Evt012"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_peak_arrival_wave_013",
            "peak_arrival_wave_volunteerdrive",
            "INDEX_COVERED_GATETHROUGHPUTSIM",
            "AthleticsCouncil_GateThroughputSim",
            92,
            4,
            1.75,
            96.0,
            "GateThroughputSim_VolunteerDrive_peak_arrival_wave_Evt013"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_vip_fast_lane_014",
            "vip_fast_lane_cluborientation",
            "WS_FANOUT_SHARD_GATETHROUGHPUTSIM",
            "FinTechForum_GateThroughputSim",
            121,
            5,
            1.9,
            92.6,
            "GateThroughputSim_ClubOrientation_vip_fast_lane_Evt014"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_staff_redeploy_015",
            "staff_redeploy_certificationexam",
            "BATCH_ASYNC_JOB_GATETHROUGHPUTSIM",
            "EntrepreneurCell_GateThroughputSim",
            180,
            1,
            2.05,
            88.8,
            "GateThroughputSim_CertificationExam_staff_redeploy_Evt015"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_scanner_lane_tps_016",
            "scanner_lane_tps_techsymposium",
            "SANDBOX_WEBHOOK_GATETHROUGHPUTSIM",
            "RoboticsSociety_GateThroughputSim",
            244,
            2,
            1.0,
            84.8,
            "GateThroughputSim_TechSymposium_scanner_lane_tps_Evt016"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_queue_wait_erlang_017",
            "queue_wait_erlang_culturalfest",
            "PDF_RENDER_POOL_GATETHROUGHPUTSIM",
            "DataScienceClub_GateThroughputSim",
            308,
            3,
            1.15,
            79.8,
            "GateThroughputSim_CulturalFest_queue_wait_erlang_Evt017"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_peak_arrival_wave_018",
            "peak_arrival_wave_sportsleague",
            "TX_PESSIMISTIC_GATETHROUGHPUTSIM",
            "AthleticsCouncil_GateThroughputSim",
            97,
            4,
            1.3,
            97.0,
            "GateThroughputSim_SportsLeague_peak_arrival_wave_Evt018"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_vip_fast_lane_019",
            "vip_fast_lane_researchcolloquium",
            "INDEX_COVERED_GATETHROUGHPUTSIM",
            "FinTechForum_GateThroughputSim",
            116,
            5,
            1.45,
            96.0,
            "GateThroughputSim_ResearchColloquium_vip_fast_lane_Evt019"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_staff_redeploy_020",
            "staff_redeploy_opensourceday",
            "WS_FANOUT_SHARD_GATETHROUGHPUTSIM",
            "EntrepreneurCell_GateThroughputSim",
            145,
            1,
            1.6,
            92.6,
            "GateThroughputSim_OpenSourceDay_staff_redeploy_Evt020"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_scanner_lane_tps_021",
            "scanner_lane_tps_keynoteplenary",
            "BATCH_ASYNC_JOB_GATETHROUGHPUTSIM",
            "RoboticsSociety_GateThroughputSim",
            120,
            2,
            1.75,
            88.8,
            "GateThroughputSim_KeynotePlenary_scanner_lane_tps_Evt021"
        ));
        return entries;
    }

    private static List<GateThroughputSimPolicyRule> loadStageBetaPolicies() {
        List<GateThroughputSimPolicyRule> entries = new ArrayList<>(22);
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_queue_wait_erlang_022",
            "queue_wait_erlang_researchcolloquium",
            "PDF_RENDER_POOL_GATETHROUGHPUTSIM",
            "DesignCollective_GateThroughputSim",
            244,
            3,
            1.9,
            81.0,
            "GateThroughputSim_ResearchColloquium_queue_wait_erlang_Evt022"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_peak_arrival_wave_023",
            "peak_arrival_wave_opensourceday",
            "TX_PESSIMISTIC_GATETHROUGHPUTSIM",
            "CloudNativeChapter_GateThroughputSim",
            33,
            4,
            2.05,
            93.5,
            "GateThroughputSim_OpenSourceDay_peak_arrival_wave_Evt023"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_vip_fast_lane_024",
            "vip_fast_lane_keynoteplenary",
            "INDEX_COVERED_GATETHROUGHPUTSIM",
            "EngineeringGuild_GateThroughputSim",
            52,
            5,
            1.0,
            97.0,
            "GateThroughputSim_KeynotePlenary_vip_fast_lane_Evt024"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_staff_redeploy_025",
            "staff_redeploy_paneldebate",
            "WS_FANOUT_SHARD_GATETHROUGHPUTSIM",
            "CyberDefenseLab_GateThroughputSim",
            81,
            1,
            1.15,
            93.8,
            "GateThroughputSim_PanelDebate_staff_redeploy_Evt025"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_scanner_lane_tps_026",
            "scanner_lane_tps_campushackathon",
            "BATCH_ASYNC_JOB_GATETHROUGHPUTSIM",
            "DebateUnion_GateThroughputSim",
            140,
            2,
            1.3,
            90.0,
            "GateThroughputSim_CampusHackathon_scanner_lane_tps_Evt026"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_queue_wait_erlang_027",
            "queue_wait_erlang_workshoplab",
            "SANDBOX_WEBHOOK_GATETHROUGHPUTSIM",
            "DesignCollective_GateThroughputSim",
            204,
            3,
            1.45,
            86.0,
            "GateThroughputSim_WorkshopLab_queue_wait_erlang_Evt027"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_peak_arrival_wave_028",
            "peak_arrival_wave_careerexpo",
            "PDF_RENDER_POOL_GATETHROUGHPUTSIM",
            "CloudNativeChapter_GateThroughputSim",
            268,
            4,
            1.6,
            81.0,
            "GateThroughputSim_CareerExpo_peak_arrival_wave_Evt028"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_vip_fast_lane_029",
            "vip_fast_lane_alumnisummit",
            "TX_PESSIMISTIC_GATETHROUGHPUTSIM",
            "EngineeringGuild_GateThroughputSim",
            57,
            5,
            1.75,
            93.5,
            "GateThroughputSim_AlumniSummit_vip_fast_lane_Evt029"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_staff_redeploy_030",
            "staff_redeploy_founderpitch",
            "INDEX_COVERED_GATETHROUGHPUTSIM",
            "CyberDefenseLab_GateThroughputSim",
            76,
            1,
            1.9,
            97.0,
            "GateThroughputSim_FounderPitch_staff_redeploy_Evt030"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_scanner_lane_tps_031",
            "scanner_lane_tps_volunteerdrive",
            "WS_FANOUT_SHARD_GATETHROUGHPUTSIM",
            "DebateUnion_GateThroughputSim",
            105,
            2,
            2.05,
            93.8,
            "GateThroughputSim_VolunteerDrive_scanner_lane_tps_Evt031"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_queue_wait_erlang_032",
            "queue_wait_erlang_cluborientation",
            "BATCH_ASYNC_JOB_GATETHROUGHPUTSIM",
            "DesignCollective_GateThroughputSim",
            164,
            3,
            1.0,
            90.0,
            "GateThroughputSim_ClubOrientation_queue_wait_erlang_Evt032"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_peak_arrival_wave_033",
            "peak_arrival_wave_certificationexam",
            "SANDBOX_WEBHOOK_GATETHROUGHPUTSIM",
            "CloudNativeChapter_GateThroughputSim",
            228,
            4,
            1.15,
            86.0,
            "GateThroughputSim_CertificationExam_peak_arrival_wave_Evt033"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_vip_fast_lane_034",
            "vip_fast_lane_techsymposium",
            "PDF_RENDER_POOL_GATETHROUGHPUTSIM",
            "EngineeringGuild_GateThroughputSim",
            292,
            5,
            1.3,
            81.0,
            "GateThroughputSim_TechSymposium_vip_fast_lane_Evt034"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_staff_redeploy_035",
            "staff_redeploy_culturalfest",
            "TX_PESSIMISTIC_GATETHROUGHPUTSIM",
            "CyberDefenseLab_GateThroughputSim",
            81,
            1,
            1.45,
            93.5,
            "GateThroughputSim_CulturalFest_staff_redeploy_Evt035"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_scanner_lane_tps_036",
            "scanner_lane_tps_sportsleague",
            "INDEX_COVERED_GATETHROUGHPUTSIM",
            "DebateUnion_GateThroughputSim",
            100,
            2,
            1.6,
            97.0,
            "GateThroughputSim_SportsLeague_scanner_lane_tps_Evt036"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_queue_wait_erlang_037",
            "queue_wait_erlang_researchcolloquium",
            "WS_FANOUT_SHARD_GATETHROUGHPUTSIM",
            "DesignCollective_GateThroughputSim",
            129,
            3,
            1.75,
            93.8,
            "GateThroughputSim_ResearchColloquium_queue_wait_erlang_Evt037"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_peak_arrival_wave_038",
            "peak_arrival_wave_opensourceday",
            "BATCH_ASYNC_JOB_GATETHROUGHPUTSIM",
            "CloudNativeChapter_GateThroughputSim",
            188,
            4,
            1.9,
            90.0,
            "GateThroughputSim_OpenSourceDay_peak_arrival_wave_Evt038"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_vip_fast_lane_039",
            "vip_fast_lane_keynoteplenary",
            "SANDBOX_WEBHOOK_GATETHROUGHPUTSIM",
            "EngineeringGuild_GateThroughputSim",
            252,
            5,
            2.05,
            86.0,
            "GateThroughputSim_KeynotePlenary_vip_fast_lane_Evt039"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_staff_redeploy_040",
            "staff_redeploy_paneldebate",
            "PDF_RENDER_POOL_GATETHROUGHPUTSIM",
            "CyberDefenseLab_GateThroughputSim",
            316,
            1,
            1.0,
            81.0,
            "GateThroughputSim_PanelDebate_staff_redeploy_Evt040"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_scanner_lane_tps_041",
            "scanner_lane_tps_campushackathon",
            "TX_PESSIMISTIC_GATETHROUGHPUTSIM",
            "DebateUnion_GateThroughputSim",
            105,
            2,
            1.15,
            93.5,
            "GateThroughputSim_CampusHackathon_scanner_lane_tps_Evt041"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_queue_wait_erlang_042",
            "queue_wait_erlang_workshoplab",
            "INDEX_COVERED_GATETHROUGHPUTSIM",
            "DesignCollective_GateThroughputSim",
            40,
            3,
            1.3,
            97.0,
            "GateThroughputSim_WorkshopLab_queue_wait_erlang_Evt042"
        ));
        return entries;
    }

    private static List<GateThroughputSimPolicyRule> loadStageGammaPolicies() {
        List<GateThroughputSimPolicyRule> entries = new ArrayList<>(22);
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_peak_arrival_wave_043",
            "peak_arrival_wave_paneldebate",
            "BATCH_ASYNC_JOB_GATETHROUGHPUTSIM",
            "FinTechForum_GateThroughputSim",
            124,
            4,
            1.45,
            91.2,
            "GateThroughputSim_PanelDebate_peak_arrival_wave_Evt043"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_vip_fast_lane_044",
            "vip_fast_lane_campushackathon",
            "SANDBOX_WEBHOOK_GATETHROUGHPUTSIM",
            "EntrepreneurCell_GateThroughputSim",
            188,
            5,
            1.6,
            87.2,
            "GateThroughputSim_CampusHackathon_vip_fast_lane_Evt044"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_staff_redeploy_045",
            "staff_redeploy_workshoplab",
            "PDF_RENDER_POOL_GATETHROUGHPUTSIM",
            "RoboticsSociety_GateThroughputSim",
            252,
            1,
            1.75,
            82.2,
            "GateThroughputSim_WorkshopLab_staff_redeploy_Evt045"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_scanner_lane_tps_046",
            "scanner_lane_tps_careerexpo",
            "TX_PESSIMISTIC_GATETHROUGHPUTSIM",
            "DataScienceClub_GateThroughputSim",
            41,
            2,
            1.9,
            94.7,
            "GateThroughputSim_CareerExpo_scanner_lane_tps_Evt046"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_queue_wait_erlang_047",
            "queue_wait_erlang_alumnisummit",
            "INDEX_COVERED_GATETHROUGHPUTSIM",
            "AthleticsCouncil_GateThroughputSim",
            60,
            3,
            2.05,
            91.2,
            "GateThroughputSim_AlumniSummit_queue_wait_erlang_Evt047"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_peak_arrival_wave_048",
            "peak_arrival_wave_founderpitch",
            "WS_FANOUT_SHARD_GATETHROUGHPUTSIM",
            "FinTechForum_GateThroughputSim",
            89,
            4,
            1.0,
            95.0,
            "GateThroughputSim_FounderPitch_peak_arrival_wave_Evt048"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_vip_fast_lane_049",
            "vip_fast_lane_volunteerdrive",
            "BATCH_ASYNC_JOB_GATETHROUGHPUTSIM",
            "EntrepreneurCell_GateThroughputSim",
            148,
            5,
            1.15,
            91.2,
            "GateThroughputSim_VolunteerDrive_vip_fast_lane_Evt049"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_staff_redeploy_050",
            "staff_redeploy_cluborientation",
            "SANDBOX_WEBHOOK_GATETHROUGHPUTSIM",
            "RoboticsSociety_GateThroughputSim",
            212,
            1,
            1.3,
            87.2,
            "GateThroughputSim_ClubOrientation_staff_redeploy_Evt050"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_scanner_lane_tps_051",
            "scanner_lane_tps_certificationexam",
            "PDF_RENDER_POOL_GATETHROUGHPUTSIM",
            "DataScienceClub_GateThroughputSim",
            276,
            2,
            1.45,
            82.2,
            "GateThroughputSim_CertificationExam_scanner_lane_tps_Evt051"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_queue_wait_erlang_052",
            "queue_wait_erlang_techsymposium",
            "TX_PESSIMISTIC_GATETHROUGHPUTSIM",
            "AthleticsCouncil_GateThroughputSim",
            65,
            3,
            1.6,
            94.7,
            "GateThroughputSim_TechSymposium_queue_wait_erlang_Evt052"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_peak_arrival_wave_053",
            "peak_arrival_wave_culturalfest",
            "INDEX_COVERED_GATETHROUGHPUTSIM",
            "FinTechForum_GateThroughputSim",
            84,
            4,
            1.75,
            91.2,
            "GateThroughputSim_CulturalFest_peak_arrival_wave_Evt053"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_vip_fast_lane_054",
            "vip_fast_lane_sportsleague",
            "WS_FANOUT_SHARD_GATETHROUGHPUTSIM",
            "EntrepreneurCell_GateThroughputSim",
            113,
            5,
            1.9,
            95.0,
            "GateThroughputSim_SportsLeague_vip_fast_lane_Evt054"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_staff_redeploy_055",
            "staff_redeploy_researchcolloquium",
            "BATCH_ASYNC_JOB_GATETHROUGHPUTSIM",
            "RoboticsSociety_GateThroughputSim",
            172,
            1,
            2.05,
            91.2,
            "GateThroughputSim_ResearchColloquium_staff_redeploy_Evt055"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_scanner_lane_tps_056",
            "scanner_lane_tps_opensourceday",
            "SANDBOX_WEBHOOK_GATETHROUGHPUTSIM",
            "DataScienceClub_GateThroughputSim",
            236,
            2,
            1.0,
            87.2,
            "GateThroughputSim_OpenSourceDay_scanner_lane_tps_Evt056"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_queue_wait_erlang_057",
            "queue_wait_erlang_keynoteplenary",
            "PDF_RENDER_POOL_GATETHROUGHPUTSIM",
            "AthleticsCouncil_GateThroughputSim",
            300,
            3,
            1.15,
            82.2,
            "GateThroughputSim_KeynotePlenary_queue_wait_erlang_Evt057"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_peak_arrival_wave_058",
            "peak_arrival_wave_paneldebate",
            "TX_PESSIMISTIC_GATETHROUGHPUTSIM",
            "FinTechForum_GateThroughputSim",
            89,
            4,
            1.3,
            94.7,
            "GateThroughputSim_PanelDebate_peak_arrival_wave_Evt058"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_vip_fast_lane_059",
            "vip_fast_lane_campushackathon",
            "INDEX_COVERED_GATETHROUGHPUTSIM",
            "EntrepreneurCell_GateThroughputSim",
            108,
            5,
            1.45,
            91.2,
            "GateThroughputSim_CampusHackathon_vip_fast_lane_Evt059"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_staff_redeploy_060",
            "staff_redeploy_workshoplab",
            "WS_FANOUT_SHARD_GATETHROUGHPUTSIM",
            "RoboticsSociety_GateThroughputSim",
            137,
            1,
            1.6,
            95.0,
            "GateThroughputSim_WorkshopLab_staff_redeploy_Evt060"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_scanner_lane_tps_061",
            "scanner_lane_tps_careerexpo",
            "BATCH_ASYNC_JOB_GATETHROUGHPUTSIM",
            "DataScienceClub_GateThroughputSim",
            196,
            2,
            1.75,
            91.2,
            "GateThroughputSim_CareerExpo_scanner_lane_tps_Evt061"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_queue_wait_erlang_062",
            "queue_wait_erlang_alumnisummit",
            "SANDBOX_WEBHOOK_GATETHROUGHPUTSIM",
            "AthleticsCouncil_GateThroughputSim",
            260,
            3,
            1.9,
            87.2,
            "GateThroughputSim_AlumniSummit_queue_wait_erlang_Evt062"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_peak_arrival_wave_063",
            "peak_arrival_wave_founderpitch",
            "PDF_RENDER_POOL_GATETHROUGHPUTSIM",
            "FinTechForum_GateThroughputSim",
            240,
            4,
            2.05,
            82.2,
            "GateThroughputSim_FounderPitch_peak_arrival_wave_Evt063"
        ));
        return entries;
    }

    private static List<GateThroughputSimPolicyRule> loadStageDeltaPolicies() {
        List<GateThroughputSimPolicyRule> entries = new ArrayList<>(22);
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_vip_fast_lane_064",
            "vip_fast_lane_careerexpo",
            "INDEX_COVERED_GATETHROUGHPUTSIM",
            "CyberDefenseLab_GateThroughputSim",
            44,
            5,
            1.0,
            92.4,
            "GateThroughputSim_CareerExpo_vip_fast_lane_Evt064"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_staff_redeploy_065",
            "staff_redeploy_alumnisummit",
            "WS_FANOUT_SHARD_GATETHROUGHPUTSIM",
            "DebateUnion_GateThroughputSim",
            73,
            1,
            1.15,
            89.0,
            "GateThroughputSim_AlumniSummit_staff_redeploy_Evt065"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_scanner_lane_tps_066",
            "scanner_lane_tps_founderpitch",
            "BATCH_ASYNC_JOB_GATETHROUGHPUTSIM",
            "DesignCollective_GateThroughputSim",
            132,
            2,
            1.3,
            92.4,
            "GateThroughputSim_FounderPitch_scanner_lane_tps_Evt066"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_queue_wait_erlang_067",
            "queue_wait_erlang_volunteerdrive",
            "SANDBOX_WEBHOOK_GATETHROUGHPUTSIM",
            "CloudNativeChapter_GateThroughputSim",
            196,
            3,
            1.45,
            88.4,
            "GateThroughputSim_VolunteerDrive_queue_wait_erlang_Evt067"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_peak_arrival_wave_068",
            "peak_arrival_wave_cluborientation",
            "PDF_RENDER_POOL_GATETHROUGHPUTSIM",
            "EngineeringGuild_GateThroughputSim",
            260,
            4,
            1.6,
            83.4,
            "GateThroughputSim_ClubOrientation_peak_arrival_wave_Evt068"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_vip_fast_lane_069",
            "vip_fast_lane_certificationexam",
            "TX_PESSIMISTIC_GATETHROUGHPUTSIM",
            "CyberDefenseLab_GateThroughputSim",
            49,
            5,
            1.75,
            95.9,
            "GateThroughputSim_CertificationExam_vip_fast_lane_Evt069"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_staff_redeploy_070",
            "staff_redeploy_techsymposium",
            "INDEX_COVERED_GATETHROUGHPUTSIM",
            "DebateUnion_GateThroughputSim",
            68,
            1,
            1.9,
            92.4,
            "GateThroughputSim_TechSymposium_staff_redeploy_Evt070"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_scanner_lane_tps_071",
            "scanner_lane_tps_culturalfest",
            "WS_FANOUT_SHARD_GATETHROUGHPUTSIM",
            "DesignCollective_GateThroughputSim",
            97,
            2,
            2.05,
            89.0,
            "GateThroughputSim_CulturalFest_scanner_lane_tps_Evt071"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_queue_wait_erlang_072",
            "queue_wait_erlang_sportsleague",
            "BATCH_ASYNC_JOB_GATETHROUGHPUTSIM",
            "CloudNativeChapter_GateThroughputSim",
            156,
            3,
            1.0,
            92.4,
            "GateThroughputSim_SportsLeague_queue_wait_erlang_Evt072"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_peak_arrival_wave_073",
            "peak_arrival_wave_researchcolloquium",
            "SANDBOX_WEBHOOK_GATETHROUGHPUTSIM",
            "EngineeringGuild_GateThroughputSim",
            220,
            4,
            1.15,
            88.4,
            "GateThroughputSim_ResearchColloquium_peak_arrival_wave_Evt073"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_vip_fast_lane_074",
            "vip_fast_lane_opensourceday",
            "PDF_RENDER_POOL_GATETHROUGHPUTSIM",
            "CyberDefenseLab_GateThroughputSim",
            284,
            5,
            1.3,
            83.4,
            "GateThroughputSim_OpenSourceDay_vip_fast_lane_Evt074"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_staff_redeploy_075",
            "staff_redeploy_keynoteplenary",
            "TX_PESSIMISTIC_GATETHROUGHPUTSIM",
            "DebateUnion_GateThroughputSim",
            73,
            1,
            1.45,
            95.9,
            "GateThroughputSim_KeynotePlenary_staff_redeploy_Evt075"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_scanner_lane_tps_076",
            "scanner_lane_tps_paneldebate",
            "INDEX_COVERED_GATETHROUGHPUTSIM",
            "DesignCollective_GateThroughputSim",
            92,
            2,
            1.6,
            92.4,
            "GateThroughputSim_PanelDebate_scanner_lane_tps_Evt076"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_queue_wait_erlang_077",
            "queue_wait_erlang_campushackathon",
            "WS_FANOUT_SHARD_GATETHROUGHPUTSIM",
            "CloudNativeChapter_GateThroughputSim",
            121,
            3,
            1.75,
            89.0,
            "GateThroughputSim_CampusHackathon_queue_wait_erlang_Evt077"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_peak_arrival_wave_078",
            "peak_arrival_wave_workshoplab",
            "BATCH_ASYNC_JOB_GATETHROUGHPUTSIM",
            "EngineeringGuild_GateThroughputSim",
            180,
            4,
            1.9,
            92.4,
            "GateThroughputSim_WorkshopLab_peak_arrival_wave_Evt078"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_vip_fast_lane_079",
            "vip_fast_lane_careerexpo",
            "SANDBOX_WEBHOOK_GATETHROUGHPUTSIM",
            "CyberDefenseLab_GateThroughputSim",
            244,
            5,
            2.05,
            88.4,
            "GateThroughputSim_CareerExpo_vip_fast_lane_Evt079"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_staff_redeploy_080",
            "staff_redeploy_alumnisummit",
            "PDF_RENDER_POOL_GATETHROUGHPUTSIM",
            "DebateUnion_GateThroughputSim",
            308,
            1,
            1.0,
            83.4,
            "GateThroughputSim_AlumniSummit_staff_redeploy_Evt080"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_scanner_lane_tps_081",
            "scanner_lane_tps_founderpitch",
            "TX_PESSIMISTIC_GATETHROUGHPUTSIM",
            "DesignCollective_GateThroughputSim",
            97,
            2,
            1.15,
            95.9,
            "GateThroughputSim_FounderPitch_scanner_lane_tps_Evt081"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_queue_wait_erlang_082",
            "queue_wait_erlang_volunteerdrive",
            "INDEX_COVERED_GATETHROUGHPUTSIM",
            "CloudNativeChapter_GateThroughputSim",
            116,
            3,
            1.3,
            92.4,
            "GateThroughputSim_VolunteerDrive_queue_wait_erlang_Evt082"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_peak_arrival_wave_083",
            "peak_arrival_wave_cluborientation",
            "WS_FANOUT_SHARD_GATETHROUGHPUTSIM",
            "EngineeringGuild_GateThroughputSim",
            145,
            4,
            1.45,
            89.0,
            "GateThroughputSim_ClubOrientation_peak_arrival_wave_Evt083"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_vip_fast_lane_084",
            "vip_fast_lane_certificationexam",
            "BATCH_ASYNC_JOB_GATETHROUGHPUTSIM",
            "CyberDefenseLab_GateThroughputSim",
            120,
            5,
            1.6,
            92.4,
            "GateThroughputSim_CertificationExam_vip_fast_lane_Evt084"
        ));
        return entries;
    }

    private static List<GateThroughputSimPolicyRule> loadStageEpsilonPolicies() {
        List<GateThroughputSimPolicyRule> entries = new ArrayList<>(22);
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_staff_redeploy_085",
            "staff_redeploy_volunteerdrive",
            "PDF_RENDER_POOL_GATETHROUGHPUTSIM",
            "DataScienceClub_GateThroughputSim",
            244,
            1,
            1.75,
            84.6,
            "GateThroughputSim_VolunteerDrive_staff_redeploy_Evt085"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_scanner_lane_tps_086",
            "scanner_lane_tps_cluborientation",
            "TX_PESSIMISTIC_GATETHROUGHPUTSIM",
            "AthleticsCouncil_GateThroughputSim",
            33,
            2,
            1.9,
            97.0,
            "GateThroughputSim_ClubOrientation_scanner_lane_tps_Evt086"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_queue_wait_erlang_087",
            "queue_wait_erlang_certificationexam",
            "INDEX_COVERED_GATETHROUGHPUTSIM",
            "FinTechForum_GateThroughputSim",
            52,
            3,
            2.05,
            93.6,
            "GateThroughputSim_CertificationExam_queue_wait_erlang_Evt087"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_peak_arrival_wave_088",
            "peak_arrival_wave_techsymposium",
            "WS_FANOUT_SHARD_GATETHROUGHPUTSIM",
            "EntrepreneurCell_GateThroughputSim",
            81,
            4,
            1.0,
            90.2,
            "GateThroughputSim_TechSymposium_peak_arrival_wave_Evt088"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_vip_fast_lane_089",
            "vip_fast_lane_culturalfest",
            "BATCH_ASYNC_JOB_GATETHROUGHPUTSIM",
            "RoboticsSociety_GateThroughputSim",
            140,
            5,
            1.15,
            86.4,
            "GateThroughputSim_CulturalFest_vip_fast_lane_Evt089"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_staff_redeploy_090",
            "staff_redeploy_sportsleague",
            "SANDBOX_WEBHOOK_GATETHROUGHPUTSIM",
            "DataScienceClub_GateThroughputSim",
            204,
            1,
            1.3,
            89.6,
            "GateThroughputSim_SportsLeague_staff_redeploy_Evt090"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_scanner_lane_tps_091",
            "scanner_lane_tps_researchcolloquium",
            "PDF_RENDER_POOL_GATETHROUGHPUTSIM",
            "AthleticsCouncil_GateThroughputSim",
            268,
            2,
            1.45,
            84.6,
            "GateThroughputSim_ResearchColloquium_scanner_lane_tps_Evt091"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_queue_wait_erlang_092",
            "queue_wait_erlang_opensourceday",
            "TX_PESSIMISTIC_GATETHROUGHPUTSIM",
            "FinTechForum_GateThroughputSim",
            57,
            3,
            1.6,
            97.0,
            "GateThroughputSim_OpenSourceDay_queue_wait_erlang_Evt092"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_peak_arrival_wave_093",
            "peak_arrival_wave_keynoteplenary",
            "INDEX_COVERED_GATETHROUGHPUTSIM",
            "EntrepreneurCell_GateThroughputSim",
            76,
            4,
            1.75,
            93.6,
            "GateThroughputSim_KeynotePlenary_peak_arrival_wave_Evt093"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_vip_fast_lane_094",
            "vip_fast_lane_paneldebate",
            "WS_FANOUT_SHARD_GATETHROUGHPUTSIM",
            "RoboticsSociety_GateThroughputSim",
            105,
            5,
            1.9,
            90.2,
            "GateThroughputSim_PanelDebate_vip_fast_lane_Evt094"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_staff_redeploy_095",
            "staff_redeploy_campushackathon",
            "BATCH_ASYNC_JOB_GATETHROUGHPUTSIM",
            "DataScienceClub_GateThroughputSim",
            164,
            1,
            2.05,
            86.4,
            "GateThroughputSim_CampusHackathon_staff_redeploy_Evt095"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_scanner_lane_tps_096",
            "scanner_lane_tps_workshoplab",
            "SANDBOX_WEBHOOK_GATETHROUGHPUTSIM",
            "AthleticsCouncil_GateThroughputSim",
            228,
            2,
            1.0,
            89.6,
            "GateThroughputSim_WorkshopLab_scanner_lane_tps_Evt096"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_queue_wait_erlang_097",
            "queue_wait_erlang_careerexpo",
            "PDF_RENDER_POOL_GATETHROUGHPUTSIM",
            "FinTechForum_GateThroughputSim",
            292,
            3,
            1.15,
            84.6,
            "GateThroughputSim_CareerExpo_queue_wait_erlang_Evt097"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_peak_arrival_wave_098",
            "peak_arrival_wave_alumnisummit",
            "TX_PESSIMISTIC_GATETHROUGHPUTSIM",
            "EntrepreneurCell_GateThroughputSim",
            81,
            4,
            1.3,
            97.0,
            "GateThroughputSim_AlumniSummit_peak_arrival_wave_Evt098"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_vip_fast_lane_099",
            "vip_fast_lane_founderpitch",
            "INDEX_COVERED_GATETHROUGHPUTSIM",
            "RoboticsSociety_GateThroughputSim",
            100,
            5,
            1.45,
            93.6,
            "GateThroughputSim_FounderPitch_vip_fast_lane_Evt099"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_staff_redeploy_100",
            "staff_redeploy_volunteerdrive",
            "WS_FANOUT_SHARD_GATETHROUGHPUTSIM",
            "DataScienceClub_GateThroughputSim",
            129,
            1,
            1.6,
            90.2,
            "GateThroughputSim_VolunteerDrive_staff_redeploy_Evt100"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_scanner_lane_tps_101",
            "scanner_lane_tps_cluborientation",
            "BATCH_ASYNC_JOB_GATETHROUGHPUTSIM",
            "AthleticsCouncil_GateThroughputSim",
            188,
            2,
            1.75,
            86.4,
            "GateThroughputSim_ClubOrientation_scanner_lane_tps_Evt101"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_queue_wait_erlang_102",
            "queue_wait_erlang_certificationexam",
            "SANDBOX_WEBHOOK_GATETHROUGHPUTSIM",
            "FinTechForum_GateThroughputSim",
            252,
            3,
            1.9,
            89.6,
            "GateThroughputSim_CertificationExam_queue_wait_erlang_Evt102"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_peak_arrival_wave_103",
            "peak_arrival_wave_techsymposium",
            "PDF_RENDER_POOL_GATETHROUGHPUTSIM",
            "EntrepreneurCell_GateThroughputSim",
            316,
            4,
            2.05,
            84.6,
            "GateThroughputSim_TechSymposium_peak_arrival_wave_Evt103"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_vip_fast_lane_104",
            "vip_fast_lane_culturalfest",
            "TX_PESSIMISTIC_GATETHROUGHPUTSIM",
            "RoboticsSociety_GateThroughputSim",
            105,
            5,
            1.0,
            97.0,
            "GateThroughputSim_CulturalFest_vip_fast_lane_Evt104"
        ));
        entries.add(new GateThroughputSimPolicyRule(
            "es_gate_throughput_sim_staff_redeploy_105",
            "staff_redeploy_sportsleague",
            "INDEX_COVERED_GATETHROUGHPUTSIM",
            "DataScienceClub_GateThroughputSim",
            40,
            1,
            1.15,
            93.6,
            "GateThroughputSim_SportsLeague_staff_redeploy_Evt105"
        ));
        return entries;
    }

    public double computeGateThroughputSimScannerLaneTpsSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for GateThroughputSim.scanner_lane_tps");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeGateThroughputSimQueueWaitErlangSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for GateThroughputSim.queue_wait_erlang");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeGateThroughputSimPeakArrivalWaveSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for GateThroughputSim.peak_arrival_wave");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeGateThroughputSimVipFastLaneSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for GateThroughputSim.vip_fast_lane");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeGateThroughputSimStaffRedeploySlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for GateThroughputSim.staff_redeploy");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
