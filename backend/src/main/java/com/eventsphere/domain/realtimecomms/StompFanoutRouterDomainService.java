package com.eventsphere.domain.realtimecomms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class StompFanoutRouterDomainService {

    public record StompFanoutRouterPolicyRule(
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

    public record StompFanoutRouterAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<StompFanoutRouterPolicyRule> violations
    ) {}

    private final Map<String, StompFanoutRouterPolicyRule> policyCatalog = new LinkedHashMap<>();

    public StompFanoutRouterDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<StompFanoutRouterPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public StompFanoutRouterAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<StompFanoutRouterPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new StompFanoutRouterAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<StompFanoutRouterPolicyRule> loadStageAlphaPolicies() {
        List<StompFanoutRouterPolicyRule> entries = new ArrayList<>(22);
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_room_shard_hash_001",
            "room_shard_hash_techsymposium",
            "INDEX_COVERED_STOMPFANOUTROUTER",
            "RoboticsSociety_StompFanoutRouter",
            44,
            2,
            1.15,
            96.0,
            "StompFanoutRouter_TechSymposium_room_shard_hash_Evt001"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_backpressure_drop_002",
            "backpressure_drop_culturalfest",
            "WS_FANOUT_SHARD_STOMPFANOUTROUTER",
            "DataScienceClub_StompFanoutRouter",
            73,
            3,
            1.3,
            92.6,
            "StompFanoutRouter_CulturalFest_backpressure_drop_Evt002"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_presence_ttl_ping_003",
            "presence_ttl_ping_sportsleague",
            "BATCH_ASYNC_JOB_STOMPFANOUTROUTER",
            "AthleticsCouncil_StompFanoutRouter",
            132,
            4,
            1.45,
            88.8,
            "StompFanoutRouter_SportsLeague_presence_ttl_ping_Evt003"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_typing_debounce_004",
            "typing_debounce_researchcolloquium",
            "SANDBOX_WEBHOOK_STOMPFANOUTROUTER",
            "FinTechForum_StompFanoutRouter",
            196,
            5,
            1.6,
            84.8,
            "StompFanoutRouter_ResearchColloquium_typing_debounce_Evt004"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_reconnect_replay_005",
            "reconnect_replay_opensourceday",
            "PDF_RENDER_POOL_STOMPFANOUTROUTER",
            "EntrepreneurCell_StompFanoutRouter",
            260,
            1,
            1.75,
            79.8,
            "StompFanoutRouter_OpenSourceDay_reconnect_replay_Evt005"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_room_shard_hash_006",
            "room_shard_hash_keynoteplenary",
            "TX_PESSIMISTIC_STOMPFANOUTROUTER",
            "RoboticsSociety_StompFanoutRouter",
            49,
            2,
            1.9,
            97.0,
            "StompFanoutRouter_KeynotePlenary_room_shard_hash_Evt006"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_backpressure_drop_007",
            "backpressure_drop_paneldebate",
            "INDEX_COVERED_STOMPFANOUTROUTER",
            "DataScienceClub_StompFanoutRouter",
            68,
            3,
            2.05,
            96.0,
            "StompFanoutRouter_PanelDebate_backpressure_drop_Evt007"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_presence_ttl_ping_008",
            "presence_ttl_ping_campushackathon",
            "WS_FANOUT_SHARD_STOMPFANOUTROUTER",
            "AthleticsCouncil_StompFanoutRouter",
            97,
            4,
            1.0,
            92.6,
            "StompFanoutRouter_CampusHackathon_presence_ttl_ping_Evt008"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_typing_debounce_009",
            "typing_debounce_workshoplab",
            "BATCH_ASYNC_JOB_STOMPFANOUTROUTER",
            "FinTechForum_StompFanoutRouter",
            156,
            5,
            1.15,
            88.8,
            "StompFanoutRouter_WorkshopLab_typing_debounce_Evt009"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_reconnect_replay_010",
            "reconnect_replay_careerexpo",
            "SANDBOX_WEBHOOK_STOMPFANOUTROUTER",
            "EntrepreneurCell_StompFanoutRouter",
            220,
            1,
            1.3,
            84.8,
            "StompFanoutRouter_CareerExpo_reconnect_replay_Evt010"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_room_shard_hash_011",
            "room_shard_hash_alumnisummit",
            "PDF_RENDER_POOL_STOMPFANOUTROUTER",
            "RoboticsSociety_StompFanoutRouter",
            284,
            2,
            1.45,
            79.8,
            "StompFanoutRouter_AlumniSummit_room_shard_hash_Evt011"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_backpressure_drop_012",
            "backpressure_drop_founderpitch",
            "TX_PESSIMISTIC_STOMPFANOUTROUTER",
            "DataScienceClub_StompFanoutRouter",
            73,
            3,
            1.6,
            97.0,
            "StompFanoutRouter_FounderPitch_backpressure_drop_Evt012"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_presence_ttl_ping_013",
            "presence_ttl_ping_volunteerdrive",
            "INDEX_COVERED_STOMPFANOUTROUTER",
            "AthleticsCouncil_StompFanoutRouter",
            92,
            4,
            1.75,
            96.0,
            "StompFanoutRouter_VolunteerDrive_presence_ttl_ping_Evt013"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_typing_debounce_014",
            "typing_debounce_cluborientation",
            "WS_FANOUT_SHARD_STOMPFANOUTROUTER",
            "FinTechForum_StompFanoutRouter",
            121,
            5,
            1.9,
            92.6,
            "StompFanoutRouter_ClubOrientation_typing_debounce_Evt014"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_reconnect_replay_015",
            "reconnect_replay_certificationexam",
            "BATCH_ASYNC_JOB_STOMPFANOUTROUTER",
            "EntrepreneurCell_StompFanoutRouter",
            180,
            1,
            2.05,
            88.8,
            "StompFanoutRouter_CertificationExam_reconnect_replay_Evt015"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_room_shard_hash_016",
            "room_shard_hash_techsymposium",
            "SANDBOX_WEBHOOK_STOMPFANOUTROUTER",
            "RoboticsSociety_StompFanoutRouter",
            244,
            2,
            1.0,
            84.8,
            "StompFanoutRouter_TechSymposium_room_shard_hash_Evt016"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_backpressure_drop_017",
            "backpressure_drop_culturalfest",
            "PDF_RENDER_POOL_STOMPFANOUTROUTER",
            "DataScienceClub_StompFanoutRouter",
            308,
            3,
            1.15,
            79.8,
            "StompFanoutRouter_CulturalFest_backpressure_drop_Evt017"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_presence_ttl_ping_018",
            "presence_ttl_ping_sportsleague",
            "TX_PESSIMISTIC_STOMPFANOUTROUTER",
            "AthleticsCouncil_StompFanoutRouter",
            97,
            4,
            1.3,
            97.0,
            "StompFanoutRouter_SportsLeague_presence_ttl_ping_Evt018"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_typing_debounce_019",
            "typing_debounce_researchcolloquium",
            "INDEX_COVERED_STOMPFANOUTROUTER",
            "FinTechForum_StompFanoutRouter",
            116,
            5,
            1.45,
            96.0,
            "StompFanoutRouter_ResearchColloquium_typing_debounce_Evt019"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_reconnect_replay_020",
            "reconnect_replay_opensourceday",
            "WS_FANOUT_SHARD_STOMPFANOUTROUTER",
            "EntrepreneurCell_StompFanoutRouter",
            145,
            1,
            1.6,
            92.6,
            "StompFanoutRouter_OpenSourceDay_reconnect_replay_Evt020"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_room_shard_hash_021",
            "room_shard_hash_keynoteplenary",
            "BATCH_ASYNC_JOB_STOMPFANOUTROUTER",
            "RoboticsSociety_StompFanoutRouter",
            120,
            2,
            1.75,
            88.8,
            "StompFanoutRouter_KeynotePlenary_room_shard_hash_Evt021"
        ));
        return entries;
    }

    private static List<StompFanoutRouterPolicyRule> loadStageBetaPolicies() {
        List<StompFanoutRouterPolicyRule> entries = new ArrayList<>(22);
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_backpressure_drop_022",
            "backpressure_drop_researchcolloquium",
            "PDF_RENDER_POOL_STOMPFANOUTROUTER",
            "DesignCollective_StompFanoutRouter",
            244,
            3,
            1.9,
            81.0,
            "StompFanoutRouter_ResearchColloquium_backpressure_drop_Evt022"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_presence_ttl_ping_023",
            "presence_ttl_ping_opensourceday",
            "TX_PESSIMISTIC_STOMPFANOUTROUTER",
            "CloudNativeChapter_StompFanoutRouter",
            33,
            4,
            2.05,
            93.5,
            "StompFanoutRouter_OpenSourceDay_presence_ttl_ping_Evt023"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_typing_debounce_024",
            "typing_debounce_keynoteplenary",
            "INDEX_COVERED_STOMPFANOUTROUTER",
            "EngineeringGuild_StompFanoutRouter",
            52,
            5,
            1.0,
            97.0,
            "StompFanoutRouter_KeynotePlenary_typing_debounce_Evt024"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_reconnect_replay_025",
            "reconnect_replay_paneldebate",
            "WS_FANOUT_SHARD_STOMPFANOUTROUTER",
            "CyberDefenseLab_StompFanoutRouter",
            81,
            1,
            1.15,
            93.8,
            "StompFanoutRouter_PanelDebate_reconnect_replay_Evt025"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_room_shard_hash_026",
            "room_shard_hash_campushackathon",
            "BATCH_ASYNC_JOB_STOMPFANOUTROUTER",
            "DebateUnion_StompFanoutRouter",
            140,
            2,
            1.3,
            90.0,
            "StompFanoutRouter_CampusHackathon_room_shard_hash_Evt026"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_backpressure_drop_027",
            "backpressure_drop_workshoplab",
            "SANDBOX_WEBHOOK_STOMPFANOUTROUTER",
            "DesignCollective_StompFanoutRouter",
            204,
            3,
            1.45,
            86.0,
            "StompFanoutRouter_WorkshopLab_backpressure_drop_Evt027"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_presence_ttl_ping_028",
            "presence_ttl_ping_careerexpo",
            "PDF_RENDER_POOL_STOMPFANOUTROUTER",
            "CloudNativeChapter_StompFanoutRouter",
            268,
            4,
            1.6,
            81.0,
            "StompFanoutRouter_CareerExpo_presence_ttl_ping_Evt028"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_typing_debounce_029",
            "typing_debounce_alumnisummit",
            "TX_PESSIMISTIC_STOMPFANOUTROUTER",
            "EngineeringGuild_StompFanoutRouter",
            57,
            5,
            1.75,
            93.5,
            "StompFanoutRouter_AlumniSummit_typing_debounce_Evt029"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_reconnect_replay_030",
            "reconnect_replay_founderpitch",
            "INDEX_COVERED_STOMPFANOUTROUTER",
            "CyberDefenseLab_StompFanoutRouter",
            76,
            1,
            1.9,
            97.0,
            "StompFanoutRouter_FounderPitch_reconnect_replay_Evt030"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_room_shard_hash_031",
            "room_shard_hash_volunteerdrive",
            "WS_FANOUT_SHARD_STOMPFANOUTROUTER",
            "DebateUnion_StompFanoutRouter",
            105,
            2,
            2.05,
            93.8,
            "StompFanoutRouter_VolunteerDrive_room_shard_hash_Evt031"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_backpressure_drop_032",
            "backpressure_drop_cluborientation",
            "BATCH_ASYNC_JOB_STOMPFANOUTROUTER",
            "DesignCollective_StompFanoutRouter",
            164,
            3,
            1.0,
            90.0,
            "StompFanoutRouter_ClubOrientation_backpressure_drop_Evt032"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_presence_ttl_ping_033",
            "presence_ttl_ping_certificationexam",
            "SANDBOX_WEBHOOK_STOMPFANOUTROUTER",
            "CloudNativeChapter_StompFanoutRouter",
            228,
            4,
            1.15,
            86.0,
            "StompFanoutRouter_CertificationExam_presence_ttl_ping_Evt033"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_typing_debounce_034",
            "typing_debounce_techsymposium",
            "PDF_RENDER_POOL_STOMPFANOUTROUTER",
            "EngineeringGuild_StompFanoutRouter",
            292,
            5,
            1.3,
            81.0,
            "StompFanoutRouter_TechSymposium_typing_debounce_Evt034"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_reconnect_replay_035",
            "reconnect_replay_culturalfest",
            "TX_PESSIMISTIC_STOMPFANOUTROUTER",
            "CyberDefenseLab_StompFanoutRouter",
            81,
            1,
            1.45,
            93.5,
            "StompFanoutRouter_CulturalFest_reconnect_replay_Evt035"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_room_shard_hash_036",
            "room_shard_hash_sportsleague",
            "INDEX_COVERED_STOMPFANOUTROUTER",
            "DebateUnion_StompFanoutRouter",
            100,
            2,
            1.6,
            97.0,
            "StompFanoutRouter_SportsLeague_room_shard_hash_Evt036"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_backpressure_drop_037",
            "backpressure_drop_researchcolloquium",
            "WS_FANOUT_SHARD_STOMPFANOUTROUTER",
            "DesignCollective_StompFanoutRouter",
            129,
            3,
            1.75,
            93.8,
            "StompFanoutRouter_ResearchColloquium_backpressure_drop_Evt037"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_presence_ttl_ping_038",
            "presence_ttl_ping_opensourceday",
            "BATCH_ASYNC_JOB_STOMPFANOUTROUTER",
            "CloudNativeChapter_StompFanoutRouter",
            188,
            4,
            1.9,
            90.0,
            "StompFanoutRouter_OpenSourceDay_presence_ttl_ping_Evt038"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_typing_debounce_039",
            "typing_debounce_keynoteplenary",
            "SANDBOX_WEBHOOK_STOMPFANOUTROUTER",
            "EngineeringGuild_StompFanoutRouter",
            252,
            5,
            2.05,
            86.0,
            "StompFanoutRouter_KeynotePlenary_typing_debounce_Evt039"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_reconnect_replay_040",
            "reconnect_replay_paneldebate",
            "PDF_RENDER_POOL_STOMPFANOUTROUTER",
            "CyberDefenseLab_StompFanoutRouter",
            316,
            1,
            1.0,
            81.0,
            "StompFanoutRouter_PanelDebate_reconnect_replay_Evt040"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_room_shard_hash_041",
            "room_shard_hash_campushackathon",
            "TX_PESSIMISTIC_STOMPFANOUTROUTER",
            "DebateUnion_StompFanoutRouter",
            105,
            2,
            1.15,
            93.5,
            "StompFanoutRouter_CampusHackathon_room_shard_hash_Evt041"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_backpressure_drop_042",
            "backpressure_drop_workshoplab",
            "INDEX_COVERED_STOMPFANOUTROUTER",
            "DesignCollective_StompFanoutRouter",
            40,
            3,
            1.3,
            97.0,
            "StompFanoutRouter_WorkshopLab_backpressure_drop_Evt042"
        ));
        return entries;
    }

    private static List<StompFanoutRouterPolicyRule> loadStageGammaPolicies() {
        List<StompFanoutRouterPolicyRule> entries = new ArrayList<>(22);
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_presence_ttl_ping_043",
            "presence_ttl_ping_paneldebate",
            "BATCH_ASYNC_JOB_STOMPFANOUTROUTER",
            "FinTechForum_StompFanoutRouter",
            124,
            4,
            1.45,
            91.2,
            "StompFanoutRouter_PanelDebate_presence_ttl_ping_Evt043"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_typing_debounce_044",
            "typing_debounce_campushackathon",
            "SANDBOX_WEBHOOK_STOMPFANOUTROUTER",
            "EntrepreneurCell_StompFanoutRouter",
            188,
            5,
            1.6,
            87.2,
            "StompFanoutRouter_CampusHackathon_typing_debounce_Evt044"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_reconnect_replay_045",
            "reconnect_replay_workshoplab",
            "PDF_RENDER_POOL_STOMPFANOUTROUTER",
            "RoboticsSociety_StompFanoutRouter",
            252,
            1,
            1.75,
            82.2,
            "StompFanoutRouter_WorkshopLab_reconnect_replay_Evt045"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_room_shard_hash_046",
            "room_shard_hash_careerexpo",
            "TX_PESSIMISTIC_STOMPFANOUTROUTER",
            "DataScienceClub_StompFanoutRouter",
            41,
            2,
            1.9,
            94.7,
            "StompFanoutRouter_CareerExpo_room_shard_hash_Evt046"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_backpressure_drop_047",
            "backpressure_drop_alumnisummit",
            "INDEX_COVERED_STOMPFANOUTROUTER",
            "AthleticsCouncil_StompFanoutRouter",
            60,
            3,
            2.05,
            91.2,
            "StompFanoutRouter_AlumniSummit_backpressure_drop_Evt047"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_presence_ttl_ping_048",
            "presence_ttl_ping_founderpitch",
            "WS_FANOUT_SHARD_STOMPFANOUTROUTER",
            "FinTechForum_StompFanoutRouter",
            89,
            4,
            1.0,
            95.0,
            "StompFanoutRouter_FounderPitch_presence_ttl_ping_Evt048"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_typing_debounce_049",
            "typing_debounce_volunteerdrive",
            "BATCH_ASYNC_JOB_STOMPFANOUTROUTER",
            "EntrepreneurCell_StompFanoutRouter",
            148,
            5,
            1.15,
            91.2,
            "StompFanoutRouter_VolunteerDrive_typing_debounce_Evt049"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_reconnect_replay_050",
            "reconnect_replay_cluborientation",
            "SANDBOX_WEBHOOK_STOMPFANOUTROUTER",
            "RoboticsSociety_StompFanoutRouter",
            212,
            1,
            1.3,
            87.2,
            "StompFanoutRouter_ClubOrientation_reconnect_replay_Evt050"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_room_shard_hash_051",
            "room_shard_hash_certificationexam",
            "PDF_RENDER_POOL_STOMPFANOUTROUTER",
            "DataScienceClub_StompFanoutRouter",
            276,
            2,
            1.45,
            82.2,
            "StompFanoutRouter_CertificationExam_room_shard_hash_Evt051"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_backpressure_drop_052",
            "backpressure_drop_techsymposium",
            "TX_PESSIMISTIC_STOMPFANOUTROUTER",
            "AthleticsCouncil_StompFanoutRouter",
            65,
            3,
            1.6,
            94.7,
            "StompFanoutRouter_TechSymposium_backpressure_drop_Evt052"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_presence_ttl_ping_053",
            "presence_ttl_ping_culturalfest",
            "INDEX_COVERED_STOMPFANOUTROUTER",
            "FinTechForum_StompFanoutRouter",
            84,
            4,
            1.75,
            91.2,
            "StompFanoutRouter_CulturalFest_presence_ttl_ping_Evt053"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_typing_debounce_054",
            "typing_debounce_sportsleague",
            "WS_FANOUT_SHARD_STOMPFANOUTROUTER",
            "EntrepreneurCell_StompFanoutRouter",
            113,
            5,
            1.9,
            95.0,
            "StompFanoutRouter_SportsLeague_typing_debounce_Evt054"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_reconnect_replay_055",
            "reconnect_replay_researchcolloquium",
            "BATCH_ASYNC_JOB_STOMPFANOUTROUTER",
            "RoboticsSociety_StompFanoutRouter",
            172,
            1,
            2.05,
            91.2,
            "StompFanoutRouter_ResearchColloquium_reconnect_replay_Evt055"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_room_shard_hash_056",
            "room_shard_hash_opensourceday",
            "SANDBOX_WEBHOOK_STOMPFANOUTROUTER",
            "DataScienceClub_StompFanoutRouter",
            236,
            2,
            1.0,
            87.2,
            "StompFanoutRouter_OpenSourceDay_room_shard_hash_Evt056"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_backpressure_drop_057",
            "backpressure_drop_keynoteplenary",
            "PDF_RENDER_POOL_STOMPFANOUTROUTER",
            "AthleticsCouncil_StompFanoutRouter",
            300,
            3,
            1.15,
            82.2,
            "StompFanoutRouter_KeynotePlenary_backpressure_drop_Evt057"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_presence_ttl_ping_058",
            "presence_ttl_ping_paneldebate",
            "TX_PESSIMISTIC_STOMPFANOUTROUTER",
            "FinTechForum_StompFanoutRouter",
            89,
            4,
            1.3,
            94.7,
            "StompFanoutRouter_PanelDebate_presence_ttl_ping_Evt058"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_typing_debounce_059",
            "typing_debounce_campushackathon",
            "INDEX_COVERED_STOMPFANOUTROUTER",
            "EntrepreneurCell_StompFanoutRouter",
            108,
            5,
            1.45,
            91.2,
            "StompFanoutRouter_CampusHackathon_typing_debounce_Evt059"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_reconnect_replay_060",
            "reconnect_replay_workshoplab",
            "WS_FANOUT_SHARD_STOMPFANOUTROUTER",
            "RoboticsSociety_StompFanoutRouter",
            137,
            1,
            1.6,
            95.0,
            "StompFanoutRouter_WorkshopLab_reconnect_replay_Evt060"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_room_shard_hash_061",
            "room_shard_hash_careerexpo",
            "BATCH_ASYNC_JOB_STOMPFANOUTROUTER",
            "DataScienceClub_StompFanoutRouter",
            196,
            2,
            1.75,
            91.2,
            "StompFanoutRouter_CareerExpo_room_shard_hash_Evt061"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_backpressure_drop_062",
            "backpressure_drop_alumnisummit",
            "SANDBOX_WEBHOOK_STOMPFANOUTROUTER",
            "AthleticsCouncil_StompFanoutRouter",
            260,
            3,
            1.9,
            87.2,
            "StompFanoutRouter_AlumniSummit_backpressure_drop_Evt062"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_presence_ttl_ping_063",
            "presence_ttl_ping_founderpitch",
            "PDF_RENDER_POOL_STOMPFANOUTROUTER",
            "FinTechForum_StompFanoutRouter",
            240,
            4,
            2.05,
            82.2,
            "StompFanoutRouter_FounderPitch_presence_ttl_ping_Evt063"
        ));
        return entries;
    }

    private static List<StompFanoutRouterPolicyRule> loadStageDeltaPolicies() {
        List<StompFanoutRouterPolicyRule> entries = new ArrayList<>(22);
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_typing_debounce_064",
            "typing_debounce_careerexpo",
            "INDEX_COVERED_STOMPFANOUTROUTER",
            "CyberDefenseLab_StompFanoutRouter",
            44,
            5,
            1.0,
            92.4,
            "StompFanoutRouter_CareerExpo_typing_debounce_Evt064"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_reconnect_replay_065",
            "reconnect_replay_alumnisummit",
            "WS_FANOUT_SHARD_STOMPFANOUTROUTER",
            "DebateUnion_StompFanoutRouter",
            73,
            1,
            1.15,
            89.0,
            "StompFanoutRouter_AlumniSummit_reconnect_replay_Evt065"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_room_shard_hash_066",
            "room_shard_hash_founderpitch",
            "BATCH_ASYNC_JOB_STOMPFANOUTROUTER",
            "DesignCollective_StompFanoutRouter",
            132,
            2,
            1.3,
            92.4,
            "StompFanoutRouter_FounderPitch_room_shard_hash_Evt066"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_backpressure_drop_067",
            "backpressure_drop_volunteerdrive",
            "SANDBOX_WEBHOOK_STOMPFANOUTROUTER",
            "CloudNativeChapter_StompFanoutRouter",
            196,
            3,
            1.45,
            88.4,
            "StompFanoutRouter_VolunteerDrive_backpressure_drop_Evt067"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_presence_ttl_ping_068",
            "presence_ttl_ping_cluborientation",
            "PDF_RENDER_POOL_STOMPFANOUTROUTER",
            "EngineeringGuild_StompFanoutRouter",
            260,
            4,
            1.6,
            83.4,
            "StompFanoutRouter_ClubOrientation_presence_ttl_ping_Evt068"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_typing_debounce_069",
            "typing_debounce_certificationexam",
            "TX_PESSIMISTIC_STOMPFANOUTROUTER",
            "CyberDefenseLab_StompFanoutRouter",
            49,
            5,
            1.75,
            95.9,
            "StompFanoutRouter_CertificationExam_typing_debounce_Evt069"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_reconnect_replay_070",
            "reconnect_replay_techsymposium",
            "INDEX_COVERED_STOMPFANOUTROUTER",
            "DebateUnion_StompFanoutRouter",
            68,
            1,
            1.9,
            92.4,
            "StompFanoutRouter_TechSymposium_reconnect_replay_Evt070"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_room_shard_hash_071",
            "room_shard_hash_culturalfest",
            "WS_FANOUT_SHARD_STOMPFANOUTROUTER",
            "DesignCollective_StompFanoutRouter",
            97,
            2,
            2.05,
            89.0,
            "StompFanoutRouter_CulturalFest_room_shard_hash_Evt071"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_backpressure_drop_072",
            "backpressure_drop_sportsleague",
            "BATCH_ASYNC_JOB_STOMPFANOUTROUTER",
            "CloudNativeChapter_StompFanoutRouter",
            156,
            3,
            1.0,
            92.4,
            "StompFanoutRouter_SportsLeague_backpressure_drop_Evt072"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_presence_ttl_ping_073",
            "presence_ttl_ping_researchcolloquium",
            "SANDBOX_WEBHOOK_STOMPFANOUTROUTER",
            "EngineeringGuild_StompFanoutRouter",
            220,
            4,
            1.15,
            88.4,
            "StompFanoutRouter_ResearchColloquium_presence_ttl_ping_Evt073"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_typing_debounce_074",
            "typing_debounce_opensourceday",
            "PDF_RENDER_POOL_STOMPFANOUTROUTER",
            "CyberDefenseLab_StompFanoutRouter",
            284,
            5,
            1.3,
            83.4,
            "StompFanoutRouter_OpenSourceDay_typing_debounce_Evt074"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_reconnect_replay_075",
            "reconnect_replay_keynoteplenary",
            "TX_PESSIMISTIC_STOMPFANOUTROUTER",
            "DebateUnion_StompFanoutRouter",
            73,
            1,
            1.45,
            95.9,
            "StompFanoutRouter_KeynotePlenary_reconnect_replay_Evt075"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_room_shard_hash_076",
            "room_shard_hash_paneldebate",
            "INDEX_COVERED_STOMPFANOUTROUTER",
            "DesignCollective_StompFanoutRouter",
            92,
            2,
            1.6,
            92.4,
            "StompFanoutRouter_PanelDebate_room_shard_hash_Evt076"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_backpressure_drop_077",
            "backpressure_drop_campushackathon",
            "WS_FANOUT_SHARD_STOMPFANOUTROUTER",
            "CloudNativeChapter_StompFanoutRouter",
            121,
            3,
            1.75,
            89.0,
            "StompFanoutRouter_CampusHackathon_backpressure_drop_Evt077"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_presence_ttl_ping_078",
            "presence_ttl_ping_workshoplab",
            "BATCH_ASYNC_JOB_STOMPFANOUTROUTER",
            "EngineeringGuild_StompFanoutRouter",
            180,
            4,
            1.9,
            92.4,
            "StompFanoutRouter_WorkshopLab_presence_ttl_ping_Evt078"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_typing_debounce_079",
            "typing_debounce_careerexpo",
            "SANDBOX_WEBHOOK_STOMPFANOUTROUTER",
            "CyberDefenseLab_StompFanoutRouter",
            244,
            5,
            2.05,
            88.4,
            "StompFanoutRouter_CareerExpo_typing_debounce_Evt079"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_reconnect_replay_080",
            "reconnect_replay_alumnisummit",
            "PDF_RENDER_POOL_STOMPFANOUTROUTER",
            "DebateUnion_StompFanoutRouter",
            308,
            1,
            1.0,
            83.4,
            "StompFanoutRouter_AlumniSummit_reconnect_replay_Evt080"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_room_shard_hash_081",
            "room_shard_hash_founderpitch",
            "TX_PESSIMISTIC_STOMPFANOUTROUTER",
            "DesignCollective_StompFanoutRouter",
            97,
            2,
            1.15,
            95.9,
            "StompFanoutRouter_FounderPitch_room_shard_hash_Evt081"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_backpressure_drop_082",
            "backpressure_drop_volunteerdrive",
            "INDEX_COVERED_STOMPFANOUTROUTER",
            "CloudNativeChapter_StompFanoutRouter",
            116,
            3,
            1.3,
            92.4,
            "StompFanoutRouter_VolunteerDrive_backpressure_drop_Evt082"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_presence_ttl_ping_083",
            "presence_ttl_ping_cluborientation",
            "WS_FANOUT_SHARD_STOMPFANOUTROUTER",
            "EngineeringGuild_StompFanoutRouter",
            145,
            4,
            1.45,
            89.0,
            "StompFanoutRouter_ClubOrientation_presence_ttl_ping_Evt083"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_typing_debounce_084",
            "typing_debounce_certificationexam",
            "BATCH_ASYNC_JOB_STOMPFANOUTROUTER",
            "CyberDefenseLab_StompFanoutRouter",
            120,
            5,
            1.6,
            92.4,
            "StompFanoutRouter_CertificationExam_typing_debounce_Evt084"
        ));
        return entries;
    }

    private static List<StompFanoutRouterPolicyRule> loadStageEpsilonPolicies() {
        List<StompFanoutRouterPolicyRule> entries = new ArrayList<>(22);
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_reconnect_replay_085",
            "reconnect_replay_volunteerdrive",
            "PDF_RENDER_POOL_STOMPFANOUTROUTER",
            "DataScienceClub_StompFanoutRouter",
            244,
            1,
            1.75,
            84.6,
            "StompFanoutRouter_VolunteerDrive_reconnect_replay_Evt085"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_room_shard_hash_086",
            "room_shard_hash_cluborientation",
            "TX_PESSIMISTIC_STOMPFANOUTROUTER",
            "AthleticsCouncil_StompFanoutRouter",
            33,
            2,
            1.9,
            97.0,
            "StompFanoutRouter_ClubOrientation_room_shard_hash_Evt086"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_backpressure_drop_087",
            "backpressure_drop_certificationexam",
            "INDEX_COVERED_STOMPFANOUTROUTER",
            "FinTechForum_StompFanoutRouter",
            52,
            3,
            2.05,
            93.6,
            "StompFanoutRouter_CertificationExam_backpressure_drop_Evt087"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_presence_ttl_ping_088",
            "presence_ttl_ping_techsymposium",
            "WS_FANOUT_SHARD_STOMPFANOUTROUTER",
            "EntrepreneurCell_StompFanoutRouter",
            81,
            4,
            1.0,
            90.2,
            "StompFanoutRouter_TechSymposium_presence_ttl_ping_Evt088"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_typing_debounce_089",
            "typing_debounce_culturalfest",
            "BATCH_ASYNC_JOB_STOMPFANOUTROUTER",
            "RoboticsSociety_StompFanoutRouter",
            140,
            5,
            1.15,
            86.4,
            "StompFanoutRouter_CulturalFest_typing_debounce_Evt089"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_reconnect_replay_090",
            "reconnect_replay_sportsleague",
            "SANDBOX_WEBHOOK_STOMPFANOUTROUTER",
            "DataScienceClub_StompFanoutRouter",
            204,
            1,
            1.3,
            89.6,
            "StompFanoutRouter_SportsLeague_reconnect_replay_Evt090"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_room_shard_hash_091",
            "room_shard_hash_researchcolloquium",
            "PDF_RENDER_POOL_STOMPFANOUTROUTER",
            "AthleticsCouncil_StompFanoutRouter",
            268,
            2,
            1.45,
            84.6,
            "StompFanoutRouter_ResearchColloquium_room_shard_hash_Evt091"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_backpressure_drop_092",
            "backpressure_drop_opensourceday",
            "TX_PESSIMISTIC_STOMPFANOUTROUTER",
            "FinTechForum_StompFanoutRouter",
            57,
            3,
            1.6,
            97.0,
            "StompFanoutRouter_OpenSourceDay_backpressure_drop_Evt092"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_presence_ttl_ping_093",
            "presence_ttl_ping_keynoteplenary",
            "INDEX_COVERED_STOMPFANOUTROUTER",
            "EntrepreneurCell_StompFanoutRouter",
            76,
            4,
            1.75,
            93.6,
            "StompFanoutRouter_KeynotePlenary_presence_ttl_ping_Evt093"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_typing_debounce_094",
            "typing_debounce_paneldebate",
            "WS_FANOUT_SHARD_STOMPFANOUTROUTER",
            "RoboticsSociety_StompFanoutRouter",
            105,
            5,
            1.9,
            90.2,
            "StompFanoutRouter_PanelDebate_typing_debounce_Evt094"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_reconnect_replay_095",
            "reconnect_replay_campushackathon",
            "BATCH_ASYNC_JOB_STOMPFANOUTROUTER",
            "DataScienceClub_StompFanoutRouter",
            164,
            1,
            2.05,
            86.4,
            "StompFanoutRouter_CampusHackathon_reconnect_replay_Evt095"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_room_shard_hash_096",
            "room_shard_hash_workshoplab",
            "SANDBOX_WEBHOOK_STOMPFANOUTROUTER",
            "AthleticsCouncil_StompFanoutRouter",
            228,
            2,
            1.0,
            89.6,
            "StompFanoutRouter_WorkshopLab_room_shard_hash_Evt096"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_backpressure_drop_097",
            "backpressure_drop_careerexpo",
            "PDF_RENDER_POOL_STOMPFANOUTROUTER",
            "FinTechForum_StompFanoutRouter",
            292,
            3,
            1.15,
            84.6,
            "StompFanoutRouter_CareerExpo_backpressure_drop_Evt097"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_presence_ttl_ping_098",
            "presence_ttl_ping_alumnisummit",
            "TX_PESSIMISTIC_STOMPFANOUTROUTER",
            "EntrepreneurCell_StompFanoutRouter",
            81,
            4,
            1.3,
            97.0,
            "StompFanoutRouter_AlumniSummit_presence_ttl_ping_Evt098"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_typing_debounce_099",
            "typing_debounce_founderpitch",
            "INDEX_COVERED_STOMPFANOUTROUTER",
            "RoboticsSociety_StompFanoutRouter",
            100,
            5,
            1.45,
            93.6,
            "StompFanoutRouter_FounderPitch_typing_debounce_Evt099"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_reconnect_replay_100",
            "reconnect_replay_volunteerdrive",
            "WS_FANOUT_SHARD_STOMPFANOUTROUTER",
            "DataScienceClub_StompFanoutRouter",
            129,
            1,
            1.6,
            90.2,
            "StompFanoutRouter_VolunteerDrive_reconnect_replay_Evt100"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_room_shard_hash_101",
            "room_shard_hash_cluborientation",
            "BATCH_ASYNC_JOB_STOMPFANOUTROUTER",
            "AthleticsCouncil_StompFanoutRouter",
            188,
            2,
            1.75,
            86.4,
            "StompFanoutRouter_ClubOrientation_room_shard_hash_Evt101"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_backpressure_drop_102",
            "backpressure_drop_certificationexam",
            "SANDBOX_WEBHOOK_STOMPFANOUTROUTER",
            "FinTechForum_StompFanoutRouter",
            252,
            3,
            1.9,
            89.6,
            "StompFanoutRouter_CertificationExam_backpressure_drop_Evt102"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_presence_ttl_ping_103",
            "presence_ttl_ping_techsymposium",
            "PDF_RENDER_POOL_STOMPFANOUTROUTER",
            "EntrepreneurCell_StompFanoutRouter",
            316,
            4,
            2.05,
            84.6,
            "StompFanoutRouter_TechSymposium_presence_ttl_ping_Evt103"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_typing_debounce_104",
            "typing_debounce_culturalfest",
            "TX_PESSIMISTIC_STOMPFANOUTROUTER",
            "RoboticsSociety_StompFanoutRouter",
            105,
            5,
            1.0,
            97.0,
            "StompFanoutRouter_CulturalFest_typing_debounce_Evt104"
        ));
        entries.add(new StompFanoutRouterPolicyRule(
            "es_stomp_fanout_router_reconnect_replay_105",
            "reconnect_replay_sportsleague",
            "INDEX_COVERED_STOMPFANOUTROUTER",
            "DataScienceClub_StompFanoutRouter",
            40,
            1,
            1.15,
            93.6,
            "StompFanoutRouter_SportsLeague_reconnect_replay_Evt105"
        ));
        return entries;
    }

    public double computeStompFanoutRouterRoomShardHashSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for StompFanoutRouter.room_shard_hash");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeStompFanoutRouterBackpressureDropSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for StompFanoutRouter.backpressure_drop");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeStompFanoutRouterPresenceTtlPingSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for StompFanoutRouter.presence_ttl_ping");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeStompFanoutRouterTypingDebounceSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for StompFanoutRouter.typing_debounce");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeStompFanoutRouterReconnectReplaySlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for StompFanoutRouter.reconnect_replay");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
