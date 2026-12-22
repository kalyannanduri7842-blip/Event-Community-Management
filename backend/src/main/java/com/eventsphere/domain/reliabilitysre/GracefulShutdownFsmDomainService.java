package com.eventsphere.domain.reliabilitysre;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class GracefulShutdownFsmDomainService {

    public record GracefulShutdownFsmPolicyRule(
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

    public record GracefulShutdownFsmAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<GracefulShutdownFsmPolicyRule> violations
    ) {}

    private final Map<String, GracefulShutdownFsmPolicyRule> policyCatalog = new LinkedHashMap<>();

    public GracefulShutdownFsmDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<GracefulShutdownFsmPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public GracefulShutdownFsmAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<GracefulShutdownFsmPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new GracefulShutdownFsmAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<GracefulShutdownFsmPolicyRule> loadStageAlphaPolicies() {
        List<GracefulShutdownFsmPolicyRule> entries = new ArrayList<>(22);
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_sigterm_k8s_hook_001",
            "sigterm_k8s_hook_techsymposium",
            "INDEX_COVERED_GRACEFULSHUTDOWNFSM",
            "RoboticsSociety_GracefulShutdownFsm",
            44,
            2,
            1.15,
            96.0,
            "GracefulShutdownFsm_TechSymposium_sigterm_k8s_hook_Evt001"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_ws_close_frame_002",
            "ws_close_frame_culturalfest",
            "WS_FANOUT_SHARD_GRACEFULSHUTDOWNFSM",
            "DataScienceClub_GracefulShutdownFsm",
            73,
            3,
            1.3,
            92.6,
            "GracefulShutdownFsm_CulturalFest_ws_close_frame_Evt002"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_inflight_tx_wait_003",
            "inflight_tx_wait_sportsleague",
            "BATCH_ASYNC_JOB_GRACEFULSHUTDOWNFSM",
            "AthleticsCouncil_GracefulShutdownFsm",
            132,
            4,
            1.45,
            88.8,
            "GracefulShutdownFsm_SportsLeague_inflight_tx_wait_Evt003"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_executor_drain_30_004",
            "executor_drain_30_researchcolloquium",
            "SANDBOX_WEBHOOK_GRACEFULSHUTDOWNFSM",
            "FinTechForum_GracefulShutdownFsm",
            196,
            5,
            1.6,
            84.8,
            "GracefulShutdownFsm_ResearchColloquium_executor_drain_30_Evt004"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_zero_502_drop_005",
            "zero_502_drop_opensourceday",
            "PDF_RENDER_POOL_GRACEFULSHUTDOWNFSM",
            "EntrepreneurCell_GracefulShutdownFsm",
            260,
            1,
            1.75,
            79.8,
            "GracefulShutdownFsm_OpenSourceDay_zero_502_drop_Evt005"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_sigterm_k8s_hook_006",
            "sigterm_k8s_hook_keynoteplenary",
            "TX_PESSIMISTIC_GRACEFULSHUTDOWNFSM",
            "RoboticsSociety_GracefulShutdownFsm",
            49,
            2,
            1.9,
            97.0,
            "GracefulShutdownFsm_KeynotePlenary_sigterm_k8s_hook_Evt006"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_ws_close_frame_007",
            "ws_close_frame_paneldebate",
            "INDEX_COVERED_GRACEFULSHUTDOWNFSM",
            "DataScienceClub_GracefulShutdownFsm",
            68,
            3,
            2.05,
            96.0,
            "GracefulShutdownFsm_PanelDebate_ws_close_frame_Evt007"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_inflight_tx_wait_008",
            "inflight_tx_wait_campushackathon",
            "WS_FANOUT_SHARD_GRACEFULSHUTDOWNFSM",
            "AthleticsCouncil_GracefulShutdownFsm",
            97,
            4,
            1.0,
            92.6,
            "GracefulShutdownFsm_CampusHackathon_inflight_tx_wait_Evt008"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_executor_drain_30_009",
            "executor_drain_30_workshoplab",
            "BATCH_ASYNC_JOB_GRACEFULSHUTDOWNFSM",
            "FinTechForum_GracefulShutdownFsm",
            156,
            5,
            1.15,
            88.8,
            "GracefulShutdownFsm_WorkshopLab_executor_drain_30_Evt009"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_zero_502_drop_010",
            "zero_502_drop_careerexpo",
            "SANDBOX_WEBHOOK_GRACEFULSHUTDOWNFSM",
            "EntrepreneurCell_GracefulShutdownFsm",
            220,
            1,
            1.3,
            84.8,
            "GracefulShutdownFsm_CareerExpo_zero_502_drop_Evt010"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_sigterm_k8s_hook_011",
            "sigterm_k8s_hook_alumnisummit",
            "PDF_RENDER_POOL_GRACEFULSHUTDOWNFSM",
            "RoboticsSociety_GracefulShutdownFsm",
            284,
            2,
            1.45,
            79.8,
            "GracefulShutdownFsm_AlumniSummit_sigterm_k8s_hook_Evt011"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_ws_close_frame_012",
            "ws_close_frame_founderpitch",
            "TX_PESSIMISTIC_GRACEFULSHUTDOWNFSM",
            "DataScienceClub_GracefulShutdownFsm",
            73,
            3,
            1.6,
            97.0,
            "GracefulShutdownFsm_FounderPitch_ws_close_frame_Evt012"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_inflight_tx_wait_013",
            "inflight_tx_wait_volunteerdrive",
            "INDEX_COVERED_GRACEFULSHUTDOWNFSM",
            "AthleticsCouncil_GracefulShutdownFsm",
            92,
            4,
            1.75,
            96.0,
            "GracefulShutdownFsm_VolunteerDrive_inflight_tx_wait_Evt013"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_executor_drain_30_014",
            "executor_drain_30_cluborientation",
            "WS_FANOUT_SHARD_GRACEFULSHUTDOWNFSM",
            "FinTechForum_GracefulShutdownFsm",
            121,
            5,
            1.9,
            92.6,
            "GracefulShutdownFsm_ClubOrientation_executor_drain_30_Evt014"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_zero_502_drop_015",
            "zero_502_drop_certificationexam",
            "BATCH_ASYNC_JOB_GRACEFULSHUTDOWNFSM",
            "EntrepreneurCell_GracefulShutdownFsm",
            180,
            1,
            2.05,
            88.8,
            "GracefulShutdownFsm_CertificationExam_zero_502_drop_Evt015"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_sigterm_k8s_hook_016",
            "sigterm_k8s_hook_techsymposium",
            "SANDBOX_WEBHOOK_GRACEFULSHUTDOWNFSM",
            "RoboticsSociety_GracefulShutdownFsm",
            244,
            2,
            1.0,
            84.8,
            "GracefulShutdownFsm_TechSymposium_sigterm_k8s_hook_Evt016"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_ws_close_frame_017",
            "ws_close_frame_culturalfest",
            "PDF_RENDER_POOL_GRACEFULSHUTDOWNFSM",
            "DataScienceClub_GracefulShutdownFsm",
            308,
            3,
            1.15,
            79.8,
            "GracefulShutdownFsm_CulturalFest_ws_close_frame_Evt017"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_inflight_tx_wait_018",
            "inflight_tx_wait_sportsleague",
            "TX_PESSIMISTIC_GRACEFULSHUTDOWNFSM",
            "AthleticsCouncil_GracefulShutdownFsm",
            97,
            4,
            1.3,
            97.0,
            "GracefulShutdownFsm_SportsLeague_inflight_tx_wait_Evt018"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_executor_drain_30_019",
            "executor_drain_30_researchcolloquium",
            "INDEX_COVERED_GRACEFULSHUTDOWNFSM",
            "FinTechForum_GracefulShutdownFsm",
            116,
            5,
            1.45,
            96.0,
            "GracefulShutdownFsm_ResearchColloquium_executor_drain_30_Evt019"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_zero_502_drop_020",
            "zero_502_drop_opensourceday",
            "WS_FANOUT_SHARD_GRACEFULSHUTDOWNFSM",
            "EntrepreneurCell_GracefulShutdownFsm",
            145,
            1,
            1.6,
            92.6,
            "GracefulShutdownFsm_OpenSourceDay_zero_502_drop_Evt020"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_sigterm_k8s_hook_021",
            "sigterm_k8s_hook_keynoteplenary",
            "BATCH_ASYNC_JOB_GRACEFULSHUTDOWNFSM",
            "RoboticsSociety_GracefulShutdownFsm",
            120,
            2,
            1.75,
            88.8,
            "GracefulShutdownFsm_KeynotePlenary_sigterm_k8s_hook_Evt021"
        ));
        return entries;
    }

    private static List<GracefulShutdownFsmPolicyRule> loadStageBetaPolicies() {
        List<GracefulShutdownFsmPolicyRule> entries = new ArrayList<>(22);
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_ws_close_frame_022",
            "ws_close_frame_researchcolloquium",
            "PDF_RENDER_POOL_GRACEFULSHUTDOWNFSM",
            "DesignCollective_GracefulShutdownFsm",
            244,
            3,
            1.9,
            81.0,
            "GracefulShutdownFsm_ResearchColloquium_ws_close_frame_Evt022"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_inflight_tx_wait_023",
            "inflight_tx_wait_opensourceday",
            "TX_PESSIMISTIC_GRACEFULSHUTDOWNFSM",
            "CloudNativeChapter_GracefulShutdownFsm",
            33,
            4,
            2.05,
            93.5,
            "GracefulShutdownFsm_OpenSourceDay_inflight_tx_wait_Evt023"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_executor_drain_30_024",
            "executor_drain_30_keynoteplenary",
            "INDEX_COVERED_GRACEFULSHUTDOWNFSM",
            "EngineeringGuild_GracefulShutdownFsm",
            52,
            5,
            1.0,
            97.0,
            "GracefulShutdownFsm_KeynotePlenary_executor_drain_30_Evt024"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_zero_502_drop_025",
            "zero_502_drop_paneldebate",
            "WS_FANOUT_SHARD_GRACEFULSHUTDOWNFSM",
            "CyberDefenseLab_GracefulShutdownFsm",
            81,
            1,
            1.15,
            93.8,
            "GracefulShutdownFsm_PanelDebate_zero_502_drop_Evt025"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_sigterm_k8s_hook_026",
            "sigterm_k8s_hook_campushackathon",
            "BATCH_ASYNC_JOB_GRACEFULSHUTDOWNFSM",
            "DebateUnion_GracefulShutdownFsm",
            140,
            2,
            1.3,
            90.0,
            "GracefulShutdownFsm_CampusHackathon_sigterm_k8s_hook_Evt026"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_ws_close_frame_027",
            "ws_close_frame_workshoplab",
            "SANDBOX_WEBHOOK_GRACEFULSHUTDOWNFSM",
            "DesignCollective_GracefulShutdownFsm",
            204,
            3,
            1.45,
            86.0,
            "GracefulShutdownFsm_WorkshopLab_ws_close_frame_Evt027"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_inflight_tx_wait_028",
            "inflight_tx_wait_careerexpo",
            "PDF_RENDER_POOL_GRACEFULSHUTDOWNFSM",
            "CloudNativeChapter_GracefulShutdownFsm",
            268,
            4,
            1.6,
            81.0,
            "GracefulShutdownFsm_CareerExpo_inflight_tx_wait_Evt028"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_executor_drain_30_029",
            "executor_drain_30_alumnisummit",
            "TX_PESSIMISTIC_GRACEFULSHUTDOWNFSM",
            "EngineeringGuild_GracefulShutdownFsm",
            57,
            5,
            1.75,
            93.5,
            "GracefulShutdownFsm_AlumniSummit_executor_drain_30_Evt029"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_zero_502_drop_030",
            "zero_502_drop_founderpitch",
            "INDEX_COVERED_GRACEFULSHUTDOWNFSM",
            "CyberDefenseLab_GracefulShutdownFsm",
            76,
            1,
            1.9,
            97.0,
            "GracefulShutdownFsm_FounderPitch_zero_502_drop_Evt030"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_sigterm_k8s_hook_031",
            "sigterm_k8s_hook_volunteerdrive",
            "WS_FANOUT_SHARD_GRACEFULSHUTDOWNFSM",
            "DebateUnion_GracefulShutdownFsm",
            105,
            2,
            2.05,
            93.8,
            "GracefulShutdownFsm_VolunteerDrive_sigterm_k8s_hook_Evt031"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_ws_close_frame_032",
            "ws_close_frame_cluborientation",
            "BATCH_ASYNC_JOB_GRACEFULSHUTDOWNFSM",
            "DesignCollective_GracefulShutdownFsm",
            164,
            3,
            1.0,
            90.0,
            "GracefulShutdownFsm_ClubOrientation_ws_close_frame_Evt032"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_inflight_tx_wait_033",
            "inflight_tx_wait_certificationexam",
            "SANDBOX_WEBHOOK_GRACEFULSHUTDOWNFSM",
            "CloudNativeChapter_GracefulShutdownFsm",
            228,
            4,
            1.15,
            86.0,
            "GracefulShutdownFsm_CertificationExam_inflight_tx_wait_Evt033"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_executor_drain_30_034",
            "executor_drain_30_techsymposium",
            "PDF_RENDER_POOL_GRACEFULSHUTDOWNFSM",
            "EngineeringGuild_GracefulShutdownFsm",
            292,
            5,
            1.3,
            81.0,
            "GracefulShutdownFsm_TechSymposium_executor_drain_30_Evt034"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_zero_502_drop_035",
            "zero_502_drop_culturalfest",
            "TX_PESSIMISTIC_GRACEFULSHUTDOWNFSM",
            "CyberDefenseLab_GracefulShutdownFsm",
            81,
            1,
            1.45,
            93.5,
            "GracefulShutdownFsm_CulturalFest_zero_502_drop_Evt035"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_sigterm_k8s_hook_036",
            "sigterm_k8s_hook_sportsleague",
            "INDEX_COVERED_GRACEFULSHUTDOWNFSM",
            "DebateUnion_GracefulShutdownFsm",
            100,
            2,
            1.6,
            97.0,
            "GracefulShutdownFsm_SportsLeague_sigterm_k8s_hook_Evt036"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_ws_close_frame_037",
            "ws_close_frame_researchcolloquium",
            "WS_FANOUT_SHARD_GRACEFULSHUTDOWNFSM",
            "DesignCollective_GracefulShutdownFsm",
            129,
            3,
            1.75,
            93.8,
            "GracefulShutdownFsm_ResearchColloquium_ws_close_frame_Evt037"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_inflight_tx_wait_038",
            "inflight_tx_wait_opensourceday",
            "BATCH_ASYNC_JOB_GRACEFULSHUTDOWNFSM",
            "CloudNativeChapter_GracefulShutdownFsm",
            188,
            4,
            1.9,
            90.0,
            "GracefulShutdownFsm_OpenSourceDay_inflight_tx_wait_Evt038"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_executor_drain_30_039",
            "executor_drain_30_keynoteplenary",
            "SANDBOX_WEBHOOK_GRACEFULSHUTDOWNFSM",
            "EngineeringGuild_GracefulShutdownFsm",
            252,
            5,
            2.05,
            86.0,
            "GracefulShutdownFsm_KeynotePlenary_executor_drain_30_Evt039"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_zero_502_drop_040",
            "zero_502_drop_paneldebate",
            "PDF_RENDER_POOL_GRACEFULSHUTDOWNFSM",
            "CyberDefenseLab_GracefulShutdownFsm",
            316,
            1,
            1.0,
            81.0,
            "GracefulShutdownFsm_PanelDebate_zero_502_drop_Evt040"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_sigterm_k8s_hook_041",
            "sigterm_k8s_hook_campushackathon",
            "TX_PESSIMISTIC_GRACEFULSHUTDOWNFSM",
            "DebateUnion_GracefulShutdownFsm",
            105,
            2,
            1.15,
            93.5,
            "GracefulShutdownFsm_CampusHackathon_sigterm_k8s_hook_Evt041"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_ws_close_frame_042",
            "ws_close_frame_workshoplab",
            "INDEX_COVERED_GRACEFULSHUTDOWNFSM",
            "DesignCollective_GracefulShutdownFsm",
            40,
            3,
            1.3,
            97.0,
            "GracefulShutdownFsm_WorkshopLab_ws_close_frame_Evt042"
        ));
        return entries;
    }

    private static List<GracefulShutdownFsmPolicyRule> loadStageGammaPolicies() {
        List<GracefulShutdownFsmPolicyRule> entries = new ArrayList<>(22);
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_inflight_tx_wait_043",
            "inflight_tx_wait_paneldebate",
            "BATCH_ASYNC_JOB_GRACEFULSHUTDOWNFSM",
            "FinTechForum_GracefulShutdownFsm",
            124,
            4,
            1.45,
            91.2,
            "GracefulShutdownFsm_PanelDebate_inflight_tx_wait_Evt043"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_executor_drain_30_044",
            "executor_drain_30_campushackathon",
            "SANDBOX_WEBHOOK_GRACEFULSHUTDOWNFSM",
            "EntrepreneurCell_GracefulShutdownFsm",
            188,
            5,
            1.6,
            87.2,
            "GracefulShutdownFsm_CampusHackathon_executor_drain_30_Evt044"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_zero_502_drop_045",
            "zero_502_drop_workshoplab",
            "PDF_RENDER_POOL_GRACEFULSHUTDOWNFSM",
            "RoboticsSociety_GracefulShutdownFsm",
            252,
            1,
            1.75,
            82.2,
            "GracefulShutdownFsm_WorkshopLab_zero_502_drop_Evt045"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_sigterm_k8s_hook_046",
            "sigterm_k8s_hook_careerexpo",
            "TX_PESSIMISTIC_GRACEFULSHUTDOWNFSM",
            "DataScienceClub_GracefulShutdownFsm",
            41,
            2,
            1.9,
            94.7,
            "GracefulShutdownFsm_CareerExpo_sigterm_k8s_hook_Evt046"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_ws_close_frame_047",
            "ws_close_frame_alumnisummit",
            "INDEX_COVERED_GRACEFULSHUTDOWNFSM",
            "AthleticsCouncil_GracefulShutdownFsm",
            60,
            3,
            2.05,
            91.2,
            "GracefulShutdownFsm_AlumniSummit_ws_close_frame_Evt047"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_inflight_tx_wait_048",
            "inflight_tx_wait_founderpitch",
            "WS_FANOUT_SHARD_GRACEFULSHUTDOWNFSM",
            "FinTechForum_GracefulShutdownFsm",
            89,
            4,
            1.0,
            95.0,
            "GracefulShutdownFsm_FounderPitch_inflight_tx_wait_Evt048"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_executor_drain_30_049",
            "executor_drain_30_volunteerdrive",
            "BATCH_ASYNC_JOB_GRACEFULSHUTDOWNFSM",
            "EntrepreneurCell_GracefulShutdownFsm",
            148,
            5,
            1.15,
            91.2,
            "GracefulShutdownFsm_VolunteerDrive_executor_drain_30_Evt049"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_zero_502_drop_050",
            "zero_502_drop_cluborientation",
            "SANDBOX_WEBHOOK_GRACEFULSHUTDOWNFSM",
            "RoboticsSociety_GracefulShutdownFsm",
            212,
            1,
            1.3,
            87.2,
            "GracefulShutdownFsm_ClubOrientation_zero_502_drop_Evt050"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_sigterm_k8s_hook_051",
            "sigterm_k8s_hook_certificationexam",
            "PDF_RENDER_POOL_GRACEFULSHUTDOWNFSM",
            "DataScienceClub_GracefulShutdownFsm",
            276,
            2,
            1.45,
            82.2,
            "GracefulShutdownFsm_CertificationExam_sigterm_k8s_hook_Evt051"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_ws_close_frame_052",
            "ws_close_frame_techsymposium",
            "TX_PESSIMISTIC_GRACEFULSHUTDOWNFSM",
            "AthleticsCouncil_GracefulShutdownFsm",
            65,
            3,
            1.6,
            94.7,
            "GracefulShutdownFsm_TechSymposium_ws_close_frame_Evt052"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_inflight_tx_wait_053",
            "inflight_tx_wait_culturalfest",
            "INDEX_COVERED_GRACEFULSHUTDOWNFSM",
            "FinTechForum_GracefulShutdownFsm",
            84,
            4,
            1.75,
            91.2,
            "GracefulShutdownFsm_CulturalFest_inflight_tx_wait_Evt053"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_executor_drain_30_054",
            "executor_drain_30_sportsleague",
            "WS_FANOUT_SHARD_GRACEFULSHUTDOWNFSM",
            "EntrepreneurCell_GracefulShutdownFsm",
            113,
            5,
            1.9,
            95.0,
            "GracefulShutdownFsm_SportsLeague_executor_drain_30_Evt054"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_zero_502_drop_055",
            "zero_502_drop_researchcolloquium",
            "BATCH_ASYNC_JOB_GRACEFULSHUTDOWNFSM",
            "RoboticsSociety_GracefulShutdownFsm",
            172,
            1,
            2.05,
            91.2,
            "GracefulShutdownFsm_ResearchColloquium_zero_502_drop_Evt055"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_sigterm_k8s_hook_056",
            "sigterm_k8s_hook_opensourceday",
            "SANDBOX_WEBHOOK_GRACEFULSHUTDOWNFSM",
            "DataScienceClub_GracefulShutdownFsm",
            236,
            2,
            1.0,
            87.2,
            "GracefulShutdownFsm_OpenSourceDay_sigterm_k8s_hook_Evt056"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_ws_close_frame_057",
            "ws_close_frame_keynoteplenary",
            "PDF_RENDER_POOL_GRACEFULSHUTDOWNFSM",
            "AthleticsCouncil_GracefulShutdownFsm",
            300,
            3,
            1.15,
            82.2,
            "GracefulShutdownFsm_KeynotePlenary_ws_close_frame_Evt057"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_inflight_tx_wait_058",
            "inflight_tx_wait_paneldebate",
            "TX_PESSIMISTIC_GRACEFULSHUTDOWNFSM",
            "FinTechForum_GracefulShutdownFsm",
            89,
            4,
            1.3,
            94.7,
            "GracefulShutdownFsm_PanelDebate_inflight_tx_wait_Evt058"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_executor_drain_30_059",
            "executor_drain_30_campushackathon",
            "INDEX_COVERED_GRACEFULSHUTDOWNFSM",
            "EntrepreneurCell_GracefulShutdownFsm",
            108,
            5,
            1.45,
            91.2,
            "GracefulShutdownFsm_CampusHackathon_executor_drain_30_Evt059"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_zero_502_drop_060",
            "zero_502_drop_workshoplab",
            "WS_FANOUT_SHARD_GRACEFULSHUTDOWNFSM",
            "RoboticsSociety_GracefulShutdownFsm",
            137,
            1,
            1.6,
            95.0,
            "GracefulShutdownFsm_WorkshopLab_zero_502_drop_Evt060"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_sigterm_k8s_hook_061",
            "sigterm_k8s_hook_careerexpo",
            "BATCH_ASYNC_JOB_GRACEFULSHUTDOWNFSM",
            "DataScienceClub_GracefulShutdownFsm",
            196,
            2,
            1.75,
            91.2,
            "GracefulShutdownFsm_CareerExpo_sigterm_k8s_hook_Evt061"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_ws_close_frame_062",
            "ws_close_frame_alumnisummit",
            "SANDBOX_WEBHOOK_GRACEFULSHUTDOWNFSM",
            "AthleticsCouncil_GracefulShutdownFsm",
            260,
            3,
            1.9,
            87.2,
            "GracefulShutdownFsm_AlumniSummit_ws_close_frame_Evt062"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_inflight_tx_wait_063",
            "inflight_tx_wait_founderpitch",
            "PDF_RENDER_POOL_GRACEFULSHUTDOWNFSM",
            "FinTechForum_GracefulShutdownFsm",
            240,
            4,
            2.05,
            82.2,
            "GracefulShutdownFsm_FounderPitch_inflight_tx_wait_Evt063"
        ));
        return entries;
    }

    private static List<GracefulShutdownFsmPolicyRule> loadStageDeltaPolicies() {
        List<GracefulShutdownFsmPolicyRule> entries = new ArrayList<>(22);
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_executor_drain_30_064",
            "executor_drain_30_careerexpo",
            "INDEX_COVERED_GRACEFULSHUTDOWNFSM",
            "CyberDefenseLab_GracefulShutdownFsm",
            44,
            5,
            1.0,
            92.4,
            "GracefulShutdownFsm_CareerExpo_executor_drain_30_Evt064"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_zero_502_drop_065",
            "zero_502_drop_alumnisummit",
            "WS_FANOUT_SHARD_GRACEFULSHUTDOWNFSM",
            "DebateUnion_GracefulShutdownFsm",
            73,
            1,
            1.15,
            89.0,
            "GracefulShutdownFsm_AlumniSummit_zero_502_drop_Evt065"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_sigterm_k8s_hook_066",
            "sigterm_k8s_hook_founderpitch",
            "BATCH_ASYNC_JOB_GRACEFULSHUTDOWNFSM",
            "DesignCollective_GracefulShutdownFsm",
            132,
            2,
            1.3,
            92.4,
            "GracefulShutdownFsm_FounderPitch_sigterm_k8s_hook_Evt066"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_ws_close_frame_067",
            "ws_close_frame_volunteerdrive",
            "SANDBOX_WEBHOOK_GRACEFULSHUTDOWNFSM",
            "CloudNativeChapter_GracefulShutdownFsm",
            196,
            3,
            1.45,
            88.4,
            "GracefulShutdownFsm_VolunteerDrive_ws_close_frame_Evt067"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_inflight_tx_wait_068",
            "inflight_tx_wait_cluborientation",
            "PDF_RENDER_POOL_GRACEFULSHUTDOWNFSM",
            "EngineeringGuild_GracefulShutdownFsm",
            260,
            4,
            1.6,
            83.4,
            "GracefulShutdownFsm_ClubOrientation_inflight_tx_wait_Evt068"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_executor_drain_30_069",
            "executor_drain_30_certificationexam",
            "TX_PESSIMISTIC_GRACEFULSHUTDOWNFSM",
            "CyberDefenseLab_GracefulShutdownFsm",
            49,
            5,
            1.75,
            95.9,
            "GracefulShutdownFsm_CertificationExam_executor_drain_30_Evt069"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_zero_502_drop_070",
            "zero_502_drop_techsymposium",
            "INDEX_COVERED_GRACEFULSHUTDOWNFSM",
            "DebateUnion_GracefulShutdownFsm",
            68,
            1,
            1.9,
            92.4,
            "GracefulShutdownFsm_TechSymposium_zero_502_drop_Evt070"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_sigterm_k8s_hook_071",
            "sigterm_k8s_hook_culturalfest",
            "WS_FANOUT_SHARD_GRACEFULSHUTDOWNFSM",
            "DesignCollective_GracefulShutdownFsm",
            97,
            2,
            2.05,
            89.0,
            "GracefulShutdownFsm_CulturalFest_sigterm_k8s_hook_Evt071"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_ws_close_frame_072",
            "ws_close_frame_sportsleague",
            "BATCH_ASYNC_JOB_GRACEFULSHUTDOWNFSM",
            "CloudNativeChapter_GracefulShutdownFsm",
            156,
            3,
            1.0,
            92.4,
            "GracefulShutdownFsm_SportsLeague_ws_close_frame_Evt072"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_inflight_tx_wait_073",
            "inflight_tx_wait_researchcolloquium",
            "SANDBOX_WEBHOOK_GRACEFULSHUTDOWNFSM",
            "EngineeringGuild_GracefulShutdownFsm",
            220,
            4,
            1.15,
            88.4,
            "GracefulShutdownFsm_ResearchColloquium_inflight_tx_wait_Evt073"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_executor_drain_30_074",
            "executor_drain_30_opensourceday",
            "PDF_RENDER_POOL_GRACEFULSHUTDOWNFSM",
            "CyberDefenseLab_GracefulShutdownFsm",
            284,
            5,
            1.3,
            83.4,
            "GracefulShutdownFsm_OpenSourceDay_executor_drain_30_Evt074"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_zero_502_drop_075",
            "zero_502_drop_keynoteplenary",
            "TX_PESSIMISTIC_GRACEFULSHUTDOWNFSM",
            "DebateUnion_GracefulShutdownFsm",
            73,
            1,
            1.45,
            95.9,
            "GracefulShutdownFsm_KeynotePlenary_zero_502_drop_Evt075"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_sigterm_k8s_hook_076",
            "sigterm_k8s_hook_paneldebate",
            "INDEX_COVERED_GRACEFULSHUTDOWNFSM",
            "DesignCollective_GracefulShutdownFsm",
            92,
            2,
            1.6,
            92.4,
            "GracefulShutdownFsm_PanelDebate_sigterm_k8s_hook_Evt076"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_ws_close_frame_077",
            "ws_close_frame_campushackathon",
            "WS_FANOUT_SHARD_GRACEFULSHUTDOWNFSM",
            "CloudNativeChapter_GracefulShutdownFsm",
            121,
            3,
            1.75,
            89.0,
            "GracefulShutdownFsm_CampusHackathon_ws_close_frame_Evt077"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_inflight_tx_wait_078",
            "inflight_tx_wait_workshoplab",
            "BATCH_ASYNC_JOB_GRACEFULSHUTDOWNFSM",
            "EngineeringGuild_GracefulShutdownFsm",
            180,
            4,
            1.9,
            92.4,
            "GracefulShutdownFsm_WorkshopLab_inflight_tx_wait_Evt078"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_executor_drain_30_079",
            "executor_drain_30_careerexpo",
            "SANDBOX_WEBHOOK_GRACEFULSHUTDOWNFSM",
            "CyberDefenseLab_GracefulShutdownFsm",
            244,
            5,
            2.05,
            88.4,
            "GracefulShutdownFsm_CareerExpo_executor_drain_30_Evt079"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_zero_502_drop_080",
            "zero_502_drop_alumnisummit",
            "PDF_RENDER_POOL_GRACEFULSHUTDOWNFSM",
            "DebateUnion_GracefulShutdownFsm",
            308,
            1,
            1.0,
            83.4,
            "GracefulShutdownFsm_AlumniSummit_zero_502_drop_Evt080"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_sigterm_k8s_hook_081",
            "sigterm_k8s_hook_founderpitch",
            "TX_PESSIMISTIC_GRACEFULSHUTDOWNFSM",
            "DesignCollective_GracefulShutdownFsm",
            97,
            2,
            1.15,
            95.9,
            "GracefulShutdownFsm_FounderPitch_sigterm_k8s_hook_Evt081"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_ws_close_frame_082",
            "ws_close_frame_volunteerdrive",
            "INDEX_COVERED_GRACEFULSHUTDOWNFSM",
            "CloudNativeChapter_GracefulShutdownFsm",
            116,
            3,
            1.3,
            92.4,
            "GracefulShutdownFsm_VolunteerDrive_ws_close_frame_Evt082"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_inflight_tx_wait_083",
            "inflight_tx_wait_cluborientation",
            "WS_FANOUT_SHARD_GRACEFULSHUTDOWNFSM",
            "EngineeringGuild_GracefulShutdownFsm",
            145,
            4,
            1.45,
            89.0,
            "GracefulShutdownFsm_ClubOrientation_inflight_tx_wait_Evt083"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_executor_drain_30_084",
            "executor_drain_30_certificationexam",
            "BATCH_ASYNC_JOB_GRACEFULSHUTDOWNFSM",
            "CyberDefenseLab_GracefulShutdownFsm",
            120,
            5,
            1.6,
            92.4,
            "GracefulShutdownFsm_CertificationExam_executor_drain_30_Evt084"
        ));
        return entries;
    }

    private static List<GracefulShutdownFsmPolicyRule> loadStageEpsilonPolicies() {
        List<GracefulShutdownFsmPolicyRule> entries = new ArrayList<>(22);
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_zero_502_drop_085",
            "zero_502_drop_volunteerdrive",
            "PDF_RENDER_POOL_GRACEFULSHUTDOWNFSM",
            "DataScienceClub_GracefulShutdownFsm",
            244,
            1,
            1.75,
            84.6,
            "GracefulShutdownFsm_VolunteerDrive_zero_502_drop_Evt085"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_sigterm_k8s_hook_086",
            "sigterm_k8s_hook_cluborientation",
            "TX_PESSIMISTIC_GRACEFULSHUTDOWNFSM",
            "AthleticsCouncil_GracefulShutdownFsm",
            33,
            2,
            1.9,
            97.0,
            "GracefulShutdownFsm_ClubOrientation_sigterm_k8s_hook_Evt086"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_ws_close_frame_087",
            "ws_close_frame_certificationexam",
            "INDEX_COVERED_GRACEFULSHUTDOWNFSM",
            "FinTechForum_GracefulShutdownFsm",
            52,
            3,
            2.05,
            93.6,
            "GracefulShutdownFsm_CertificationExam_ws_close_frame_Evt087"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_inflight_tx_wait_088",
            "inflight_tx_wait_techsymposium",
            "WS_FANOUT_SHARD_GRACEFULSHUTDOWNFSM",
            "EntrepreneurCell_GracefulShutdownFsm",
            81,
            4,
            1.0,
            90.2,
            "GracefulShutdownFsm_TechSymposium_inflight_tx_wait_Evt088"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_executor_drain_30_089",
            "executor_drain_30_culturalfest",
            "BATCH_ASYNC_JOB_GRACEFULSHUTDOWNFSM",
            "RoboticsSociety_GracefulShutdownFsm",
            140,
            5,
            1.15,
            86.4,
            "GracefulShutdownFsm_CulturalFest_executor_drain_30_Evt089"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_zero_502_drop_090",
            "zero_502_drop_sportsleague",
            "SANDBOX_WEBHOOK_GRACEFULSHUTDOWNFSM",
            "DataScienceClub_GracefulShutdownFsm",
            204,
            1,
            1.3,
            89.6,
            "GracefulShutdownFsm_SportsLeague_zero_502_drop_Evt090"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_sigterm_k8s_hook_091",
            "sigterm_k8s_hook_researchcolloquium",
            "PDF_RENDER_POOL_GRACEFULSHUTDOWNFSM",
            "AthleticsCouncil_GracefulShutdownFsm",
            268,
            2,
            1.45,
            84.6,
            "GracefulShutdownFsm_ResearchColloquium_sigterm_k8s_hook_Evt091"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_ws_close_frame_092",
            "ws_close_frame_opensourceday",
            "TX_PESSIMISTIC_GRACEFULSHUTDOWNFSM",
            "FinTechForum_GracefulShutdownFsm",
            57,
            3,
            1.6,
            97.0,
            "GracefulShutdownFsm_OpenSourceDay_ws_close_frame_Evt092"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_inflight_tx_wait_093",
            "inflight_tx_wait_keynoteplenary",
            "INDEX_COVERED_GRACEFULSHUTDOWNFSM",
            "EntrepreneurCell_GracefulShutdownFsm",
            76,
            4,
            1.75,
            93.6,
            "GracefulShutdownFsm_KeynotePlenary_inflight_tx_wait_Evt093"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_executor_drain_30_094",
            "executor_drain_30_paneldebate",
            "WS_FANOUT_SHARD_GRACEFULSHUTDOWNFSM",
            "RoboticsSociety_GracefulShutdownFsm",
            105,
            5,
            1.9,
            90.2,
            "GracefulShutdownFsm_PanelDebate_executor_drain_30_Evt094"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_zero_502_drop_095",
            "zero_502_drop_campushackathon",
            "BATCH_ASYNC_JOB_GRACEFULSHUTDOWNFSM",
            "DataScienceClub_GracefulShutdownFsm",
            164,
            1,
            2.05,
            86.4,
            "GracefulShutdownFsm_CampusHackathon_zero_502_drop_Evt095"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_sigterm_k8s_hook_096",
            "sigterm_k8s_hook_workshoplab",
            "SANDBOX_WEBHOOK_GRACEFULSHUTDOWNFSM",
            "AthleticsCouncil_GracefulShutdownFsm",
            228,
            2,
            1.0,
            89.6,
            "GracefulShutdownFsm_WorkshopLab_sigterm_k8s_hook_Evt096"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_ws_close_frame_097",
            "ws_close_frame_careerexpo",
            "PDF_RENDER_POOL_GRACEFULSHUTDOWNFSM",
            "FinTechForum_GracefulShutdownFsm",
            292,
            3,
            1.15,
            84.6,
            "GracefulShutdownFsm_CareerExpo_ws_close_frame_Evt097"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_inflight_tx_wait_098",
            "inflight_tx_wait_alumnisummit",
            "TX_PESSIMISTIC_GRACEFULSHUTDOWNFSM",
            "EntrepreneurCell_GracefulShutdownFsm",
            81,
            4,
            1.3,
            97.0,
            "GracefulShutdownFsm_AlumniSummit_inflight_tx_wait_Evt098"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_executor_drain_30_099",
            "executor_drain_30_founderpitch",
            "INDEX_COVERED_GRACEFULSHUTDOWNFSM",
            "RoboticsSociety_GracefulShutdownFsm",
            100,
            5,
            1.45,
            93.6,
            "GracefulShutdownFsm_FounderPitch_executor_drain_30_Evt099"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_zero_502_drop_100",
            "zero_502_drop_volunteerdrive",
            "WS_FANOUT_SHARD_GRACEFULSHUTDOWNFSM",
            "DataScienceClub_GracefulShutdownFsm",
            129,
            1,
            1.6,
            90.2,
            "GracefulShutdownFsm_VolunteerDrive_zero_502_drop_Evt100"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_sigterm_k8s_hook_101",
            "sigterm_k8s_hook_cluborientation",
            "BATCH_ASYNC_JOB_GRACEFULSHUTDOWNFSM",
            "AthleticsCouncil_GracefulShutdownFsm",
            188,
            2,
            1.75,
            86.4,
            "GracefulShutdownFsm_ClubOrientation_sigterm_k8s_hook_Evt101"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_ws_close_frame_102",
            "ws_close_frame_certificationexam",
            "SANDBOX_WEBHOOK_GRACEFULSHUTDOWNFSM",
            "FinTechForum_GracefulShutdownFsm",
            252,
            3,
            1.9,
            89.6,
            "GracefulShutdownFsm_CertificationExam_ws_close_frame_Evt102"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_inflight_tx_wait_103",
            "inflight_tx_wait_techsymposium",
            "PDF_RENDER_POOL_GRACEFULSHUTDOWNFSM",
            "EntrepreneurCell_GracefulShutdownFsm",
            316,
            4,
            2.05,
            84.6,
            "GracefulShutdownFsm_TechSymposium_inflight_tx_wait_Evt103"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_executor_drain_30_104",
            "executor_drain_30_culturalfest",
            "TX_PESSIMISTIC_GRACEFULSHUTDOWNFSM",
            "RoboticsSociety_GracefulShutdownFsm",
            105,
            5,
            1.0,
            97.0,
            "GracefulShutdownFsm_CulturalFest_executor_drain_30_Evt104"
        ));
        entries.add(new GracefulShutdownFsmPolicyRule(
            "es_graceful_shutdown_fsm_zero_502_drop_105",
            "zero_502_drop_sportsleague",
            "INDEX_COVERED_GRACEFULSHUTDOWNFSM",
            "DataScienceClub_GracefulShutdownFsm",
            40,
            1,
            1.15,
            93.6,
            "GracefulShutdownFsm_SportsLeague_zero_502_drop_Evt105"
        ));
        return entries;
    }

    public double computeGracefulShutdownFsmSigtermK8sHookSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for GracefulShutdownFsm.sigterm_k8s_hook");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeGracefulShutdownFsmWsCloseFrameSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for GracefulShutdownFsm.ws_close_frame");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeGracefulShutdownFsmInflightTxWaitSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for GracefulShutdownFsm.inflight_tx_wait");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeGracefulShutdownFsmExecutorDrain30SlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for GracefulShutdownFsm.executor_drain_30");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeGracefulShutdownFsmZero502DropSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for GracefulShutdownFsm.zero_502_drop");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
