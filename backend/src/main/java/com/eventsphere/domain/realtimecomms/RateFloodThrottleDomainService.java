package com.eventsphere.domain.realtimecomms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class RateFloodThrottleDomainService {

    public record RateFloodThrottlePolicyRule(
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

    public record RateFloodThrottleAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<RateFloodThrottlePolicyRule> violations
    ) {}

    private final Map<String, RateFloodThrottlePolicyRule> policyCatalog = new LinkedHashMap<>();

    public RateFloodThrottleDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<RateFloodThrottlePolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public RateFloodThrottleAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<RateFloodThrottlePolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new RateFloodThrottleAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<RateFloodThrottlePolicyRule> loadStageAlphaPolicies() {
        List<RateFloodThrottlePolicyRule> entries = new ArrayList<>(22);
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_sliding_burst_cap_001",
            "sliding_burst_cap_techsymposium",
            "INDEX_COVERED_RATEFLOODTHROTTLE",
            "RoboticsSociety_RateFloodThrottle",
            44,
            2,
            1.15,
            96.0,
            "RateFloodThrottle_TechSymposium_sliding_burst_cap_Evt001"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_slow_mode_cooldown_002",
            "slow_mode_cooldown_culturalfest",
            "WS_FANOUT_SHARD_RATEFLOODTHROTTLE",
            "DataScienceClub_RateFloodThrottle",
            73,
            3,
            1.3,
            92.6,
            "RateFloodThrottle_CulturalFest_slow_mode_cooldown_Evt002"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_link_whitelist_003",
            "link_whitelist_sportsleague",
            "BATCH_ASYNC_JOB_RATEFLOODTHROTTLE",
            "AthleticsCouncil_RateFloodThrottle",
            132,
            4,
            1.45,
            88.8,
            "RateFloodThrottle_SportsLeague_link_whitelist_Evt003"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_duplicate_paste_004",
            "duplicate_paste_researchcolloquium",
            "SANDBOX_WEBHOOK_RATEFLOODTHROTTLE",
            "FinTechForum_RateFloodThrottle",
            196,
            5,
            1.6,
            84.8,
            "RateFloodThrottle_ResearchColloquium_duplicate_paste_Evt004"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_shadow_mute_flag_005",
            "shadow_mute_flag_opensourceday",
            "PDF_RENDER_POOL_RATEFLOODTHROTTLE",
            "EntrepreneurCell_RateFloodThrottle",
            260,
            1,
            1.75,
            79.8,
            "RateFloodThrottle_OpenSourceDay_shadow_mute_flag_Evt005"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_sliding_burst_cap_006",
            "sliding_burst_cap_keynoteplenary",
            "TX_PESSIMISTIC_RATEFLOODTHROTTLE",
            "RoboticsSociety_RateFloodThrottle",
            49,
            2,
            1.9,
            97.0,
            "RateFloodThrottle_KeynotePlenary_sliding_burst_cap_Evt006"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_slow_mode_cooldown_007",
            "slow_mode_cooldown_paneldebate",
            "INDEX_COVERED_RATEFLOODTHROTTLE",
            "DataScienceClub_RateFloodThrottle",
            68,
            3,
            2.05,
            96.0,
            "RateFloodThrottle_PanelDebate_slow_mode_cooldown_Evt007"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_link_whitelist_008",
            "link_whitelist_campushackathon",
            "WS_FANOUT_SHARD_RATEFLOODTHROTTLE",
            "AthleticsCouncil_RateFloodThrottle",
            97,
            4,
            1.0,
            92.6,
            "RateFloodThrottle_CampusHackathon_link_whitelist_Evt008"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_duplicate_paste_009",
            "duplicate_paste_workshoplab",
            "BATCH_ASYNC_JOB_RATEFLOODTHROTTLE",
            "FinTechForum_RateFloodThrottle",
            156,
            5,
            1.15,
            88.8,
            "RateFloodThrottle_WorkshopLab_duplicate_paste_Evt009"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_shadow_mute_flag_010",
            "shadow_mute_flag_careerexpo",
            "SANDBOX_WEBHOOK_RATEFLOODTHROTTLE",
            "EntrepreneurCell_RateFloodThrottle",
            220,
            1,
            1.3,
            84.8,
            "RateFloodThrottle_CareerExpo_shadow_mute_flag_Evt010"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_sliding_burst_cap_011",
            "sliding_burst_cap_alumnisummit",
            "PDF_RENDER_POOL_RATEFLOODTHROTTLE",
            "RoboticsSociety_RateFloodThrottle",
            284,
            2,
            1.45,
            79.8,
            "RateFloodThrottle_AlumniSummit_sliding_burst_cap_Evt011"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_slow_mode_cooldown_012",
            "slow_mode_cooldown_founderpitch",
            "TX_PESSIMISTIC_RATEFLOODTHROTTLE",
            "DataScienceClub_RateFloodThrottle",
            73,
            3,
            1.6,
            97.0,
            "RateFloodThrottle_FounderPitch_slow_mode_cooldown_Evt012"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_link_whitelist_013",
            "link_whitelist_volunteerdrive",
            "INDEX_COVERED_RATEFLOODTHROTTLE",
            "AthleticsCouncil_RateFloodThrottle",
            92,
            4,
            1.75,
            96.0,
            "RateFloodThrottle_VolunteerDrive_link_whitelist_Evt013"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_duplicate_paste_014",
            "duplicate_paste_cluborientation",
            "WS_FANOUT_SHARD_RATEFLOODTHROTTLE",
            "FinTechForum_RateFloodThrottle",
            121,
            5,
            1.9,
            92.6,
            "RateFloodThrottle_ClubOrientation_duplicate_paste_Evt014"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_shadow_mute_flag_015",
            "shadow_mute_flag_certificationexam",
            "BATCH_ASYNC_JOB_RATEFLOODTHROTTLE",
            "EntrepreneurCell_RateFloodThrottle",
            180,
            1,
            2.05,
            88.8,
            "RateFloodThrottle_CertificationExam_shadow_mute_flag_Evt015"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_sliding_burst_cap_016",
            "sliding_burst_cap_techsymposium",
            "SANDBOX_WEBHOOK_RATEFLOODTHROTTLE",
            "RoboticsSociety_RateFloodThrottle",
            244,
            2,
            1.0,
            84.8,
            "RateFloodThrottle_TechSymposium_sliding_burst_cap_Evt016"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_slow_mode_cooldown_017",
            "slow_mode_cooldown_culturalfest",
            "PDF_RENDER_POOL_RATEFLOODTHROTTLE",
            "DataScienceClub_RateFloodThrottle",
            308,
            3,
            1.15,
            79.8,
            "RateFloodThrottle_CulturalFest_slow_mode_cooldown_Evt017"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_link_whitelist_018",
            "link_whitelist_sportsleague",
            "TX_PESSIMISTIC_RATEFLOODTHROTTLE",
            "AthleticsCouncil_RateFloodThrottle",
            97,
            4,
            1.3,
            97.0,
            "RateFloodThrottle_SportsLeague_link_whitelist_Evt018"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_duplicate_paste_019",
            "duplicate_paste_researchcolloquium",
            "INDEX_COVERED_RATEFLOODTHROTTLE",
            "FinTechForum_RateFloodThrottle",
            116,
            5,
            1.45,
            96.0,
            "RateFloodThrottle_ResearchColloquium_duplicate_paste_Evt019"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_shadow_mute_flag_020",
            "shadow_mute_flag_opensourceday",
            "WS_FANOUT_SHARD_RATEFLOODTHROTTLE",
            "EntrepreneurCell_RateFloodThrottle",
            145,
            1,
            1.6,
            92.6,
            "RateFloodThrottle_OpenSourceDay_shadow_mute_flag_Evt020"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_sliding_burst_cap_021",
            "sliding_burst_cap_keynoteplenary",
            "BATCH_ASYNC_JOB_RATEFLOODTHROTTLE",
            "RoboticsSociety_RateFloodThrottle",
            120,
            2,
            1.75,
            88.8,
            "RateFloodThrottle_KeynotePlenary_sliding_burst_cap_Evt021"
        ));
        return entries;
    }

    private static List<RateFloodThrottlePolicyRule> loadStageBetaPolicies() {
        List<RateFloodThrottlePolicyRule> entries = new ArrayList<>(22);
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_slow_mode_cooldown_022",
            "slow_mode_cooldown_researchcolloquium",
            "PDF_RENDER_POOL_RATEFLOODTHROTTLE",
            "DesignCollective_RateFloodThrottle",
            244,
            3,
            1.9,
            81.0,
            "RateFloodThrottle_ResearchColloquium_slow_mode_cooldown_Evt022"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_link_whitelist_023",
            "link_whitelist_opensourceday",
            "TX_PESSIMISTIC_RATEFLOODTHROTTLE",
            "CloudNativeChapter_RateFloodThrottle",
            33,
            4,
            2.05,
            93.5,
            "RateFloodThrottle_OpenSourceDay_link_whitelist_Evt023"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_duplicate_paste_024",
            "duplicate_paste_keynoteplenary",
            "INDEX_COVERED_RATEFLOODTHROTTLE",
            "EngineeringGuild_RateFloodThrottle",
            52,
            5,
            1.0,
            97.0,
            "RateFloodThrottle_KeynotePlenary_duplicate_paste_Evt024"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_shadow_mute_flag_025",
            "shadow_mute_flag_paneldebate",
            "WS_FANOUT_SHARD_RATEFLOODTHROTTLE",
            "CyberDefenseLab_RateFloodThrottle",
            81,
            1,
            1.15,
            93.8,
            "RateFloodThrottle_PanelDebate_shadow_mute_flag_Evt025"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_sliding_burst_cap_026",
            "sliding_burst_cap_campushackathon",
            "BATCH_ASYNC_JOB_RATEFLOODTHROTTLE",
            "DebateUnion_RateFloodThrottle",
            140,
            2,
            1.3,
            90.0,
            "RateFloodThrottle_CampusHackathon_sliding_burst_cap_Evt026"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_slow_mode_cooldown_027",
            "slow_mode_cooldown_workshoplab",
            "SANDBOX_WEBHOOK_RATEFLOODTHROTTLE",
            "DesignCollective_RateFloodThrottle",
            204,
            3,
            1.45,
            86.0,
            "RateFloodThrottle_WorkshopLab_slow_mode_cooldown_Evt027"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_link_whitelist_028",
            "link_whitelist_careerexpo",
            "PDF_RENDER_POOL_RATEFLOODTHROTTLE",
            "CloudNativeChapter_RateFloodThrottle",
            268,
            4,
            1.6,
            81.0,
            "RateFloodThrottle_CareerExpo_link_whitelist_Evt028"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_duplicate_paste_029",
            "duplicate_paste_alumnisummit",
            "TX_PESSIMISTIC_RATEFLOODTHROTTLE",
            "EngineeringGuild_RateFloodThrottle",
            57,
            5,
            1.75,
            93.5,
            "RateFloodThrottle_AlumniSummit_duplicate_paste_Evt029"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_shadow_mute_flag_030",
            "shadow_mute_flag_founderpitch",
            "INDEX_COVERED_RATEFLOODTHROTTLE",
            "CyberDefenseLab_RateFloodThrottle",
            76,
            1,
            1.9,
            97.0,
            "RateFloodThrottle_FounderPitch_shadow_mute_flag_Evt030"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_sliding_burst_cap_031",
            "sliding_burst_cap_volunteerdrive",
            "WS_FANOUT_SHARD_RATEFLOODTHROTTLE",
            "DebateUnion_RateFloodThrottle",
            105,
            2,
            2.05,
            93.8,
            "RateFloodThrottle_VolunteerDrive_sliding_burst_cap_Evt031"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_slow_mode_cooldown_032",
            "slow_mode_cooldown_cluborientation",
            "BATCH_ASYNC_JOB_RATEFLOODTHROTTLE",
            "DesignCollective_RateFloodThrottle",
            164,
            3,
            1.0,
            90.0,
            "RateFloodThrottle_ClubOrientation_slow_mode_cooldown_Evt032"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_link_whitelist_033",
            "link_whitelist_certificationexam",
            "SANDBOX_WEBHOOK_RATEFLOODTHROTTLE",
            "CloudNativeChapter_RateFloodThrottle",
            228,
            4,
            1.15,
            86.0,
            "RateFloodThrottle_CertificationExam_link_whitelist_Evt033"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_duplicate_paste_034",
            "duplicate_paste_techsymposium",
            "PDF_RENDER_POOL_RATEFLOODTHROTTLE",
            "EngineeringGuild_RateFloodThrottle",
            292,
            5,
            1.3,
            81.0,
            "RateFloodThrottle_TechSymposium_duplicate_paste_Evt034"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_shadow_mute_flag_035",
            "shadow_mute_flag_culturalfest",
            "TX_PESSIMISTIC_RATEFLOODTHROTTLE",
            "CyberDefenseLab_RateFloodThrottle",
            81,
            1,
            1.45,
            93.5,
            "RateFloodThrottle_CulturalFest_shadow_mute_flag_Evt035"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_sliding_burst_cap_036",
            "sliding_burst_cap_sportsleague",
            "INDEX_COVERED_RATEFLOODTHROTTLE",
            "DebateUnion_RateFloodThrottle",
            100,
            2,
            1.6,
            97.0,
            "RateFloodThrottle_SportsLeague_sliding_burst_cap_Evt036"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_slow_mode_cooldown_037",
            "slow_mode_cooldown_researchcolloquium",
            "WS_FANOUT_SHARD_RATEFLOODTHROTTLE",
            "DesignCollective_RateFloodThrottle",
            129,
            3,
            1.75,
            93.8,
            "RateFloodThrottle_ResearchColloquium_slow_mode_cooldown_Evt037"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_link_whitelist_038",
            "link_whitelist_opensourceday",
            "BATCH_ASYNC_JOB_RATEFLOODTHROTTLE",
            "CloudNativeChapter_RateFloodThrottle",
            188,
            4,
            1.9,
            90.0,
            "RateFloodThrottle_OpenSourceDay_link_whitelist_Evt038"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_duplicate_paste_039",
            "duplicate_paste_keynoteplenary",
            "SANDBOX_WEBHOOK_RATEFLOODTHROTTLE",
            "EngineeringGuild_RateFloodThrottle",
            252,
            5,
            2.05,
            86.0,
            "RateFloodThrottle_KeynotePlenary_duplicate_paste_Evt039"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_shadow_mute_flag_040",
            "shadow_mute_flag_paneldebate",
            "PDF_RENDER_POOL_RATEFLOODTHROTTLE",
            "CyberDefenseLab_RateFloodThrottle",
            316,
            1,
            1.0,
            81.0,
            "RateFloodThrottle_PanelDebate_shadow_mute_flag_Evt040"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_sliding_burst_cap_041",
            "sliding_burst_cap_campushackathon",
            "TX_PESSIMISTIC_RATEFLOODTHROTTLE",
            "DebateUnion_RateFloodThrottle",
            105,
            2,
            1.15,
            93.5,
            "RateFloodThrottle_CampusHackathon_sliding_burst_cap_Evt041"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_slow_mode_cooldown_042",
            "slow_mode_cooldown_workshoplab",
            "INDEX_COVERED_RATEFLOODTHROTTLE",
            "DesignCollective_RateFloodThrottle",
            40,
            3,
            1.3,
            97.0,
            "RateFloodThrottle_WorkshopLab_slow_mode_cooldown_Evt042"
        ));
        return entries;
    }

    private static List<RateFloodThrottlePolicyRule> loadStageGammaPolicies() {
        List<RateFloodThrottlePolicyRule> entries = new ArrayList<>(22);
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_link_whitelist_043",
            "link_whitelist_paneldebate",
            "BATCH_ASYNC_JOB_RATEFLOODTHROTTLE",
            "FinTechForum_RateFloodThrottle",
            124,
            4,
            1.45,
            91.2,
            "RateFloodThrottle_PanelDebate_link_whitelist_Evt043"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_duplicate_paste_044",
            "duplicate_paste_campushackathon",
            "SANDBOX_WEBHOOK_RATEFLOODTHROTTLE",
            "EntrepreneurCell_RateFloodThrottle",
            188,
            5,
            1.6,
            87.2,
            "RateFloodThrottle_CampusHackathon_duplicate_paste_Evt044"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_shadow_mute_flag_045",
            "shadow_mute_flag_workshoplab",
            "PDF_RENDER_POOL_RATEFLOODTHROTTLE",
            "RoboticsSociety_RateFloodThrottle",
            252,
            1,
            1.75,
            82.2,
            "RateFloodThrottle_WorkshopLab_shadow_mute_flag_Evt045"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_sliding_burst_cap_046",
            "sliding_burst_cap_careerexpo",
            "TX_PESSIMISTIC_RATEFLOODTHROTTLE",
            "DataScienceClub_RateFloodThrottle",
            41,
            2,
            1.9,
            94.7,
            "RateFloodThrottle_CareerExpo_sliding_burst_cap_Evt046"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_slow_mode_cooldown_047",
            "slow_mode_cooldown_alumnisummit",
            "INDEX_COVERED_RATEFLOODTHROTTLE",
            "AthleticsCouncil_RateFloodThrottle",
            60,
            3,
            2.05,
            91.2,
            "RateFloodThrottle_AlumniSummit_slow_mode_cooldown_Evt047"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_link_whitelist_048",
            "link_whitelist_founderpitch",
            "WS_FANOUT_SHARD_RATEFLOODTHROTTLE",
            "FinTechForum_RateFloodThrottle",
            89,
            4,
            1.0,
            95.0,
            "RateFloodThrottle_FounderPitch_link_whitelist_Evt048"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_duplicate_paste_049",
            "duplicate_paste_volunteerdrive",
            "BATCH_ASYNC_JOB_RATEFLOODTHROTTLE",
            "EntrepreneurCell_RateFloodThrottle",
            148,
            5,
            1.15,
            91.2,
            "RateFloodThrottle_VolunteerDrive_duplicate_paste_Evt049"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_shadow_mute_flag_050",
            "shadow_mute_flag_cluborientation",
            "SANDBOX_WEBHOOK_RATEFLOODTHROTTLE",
            "RoboticsSociety_RateFloodThrottle",
            212,
            1,
            1.3,
            87.2,
            "RateFloodThrottle_ClubOrientation_shadow_mute_flag_Evt050"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_sliding_burst_cap_051",
            "sliding_burst_cap_certificationexam",
            "PDF_RENDER_POOL_RATEFLOODTHROTTLE",
            "DataScienceClub_RateFloodThrottle",
            276,
            2,
            1.45,
            82.2,
            "RateFloodThrottle_CertificationExam_sliding_burst_cap_Evt051"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_slow_mode_cooldown_052",
            "slow_mode_cooldown_techsymposium",
            "TX_PESSIMISTIC_RATEFLOODTHROTTLE",
            "AthleticsCouncil_RateFloodThrottle",
            65,
            3,
            1.6,
            94.7,
            "RateFloodThrottle_TechSymposium_slow_mode_cooldown_Evt052"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_link_whitelist_053",
            "link_whitelist_culturalfest",
            "INDEX_COVERED_RATEFLOODTHROTTLE",
            "FinTechForum_RateFloodThrottle",
            84,
            4,
            1.75,
            91.2,
            "RateFloodThrottle_CulturalFest_link_whitelist_Evt053"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_duplicate_paste_054",
            "duplicate_paste_sportsleague",
            "WS_FANOUT_SHARD_RATEFLOODTHROTTLE",
            "EntrepreneurCell_RateFloodThrottle",
            113,
            5,
            1.9,
            95.0,
            "RateFloodThrottle_SportsLeague_duplicate_paste_Evt054"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_shadow_mute_flag_055",
            "shadow_mute_flag_researchcolloquium",
            "BATCH_ASYNC_JOB_RATEFLOODTHROTTLE",
            "RoboticsSociety_RateFloodThrottle",
            172,
            1,
            2.05,
            91.2,
            "RateFloodThrottle_ResearchColloquium_shadow_mute_flag_Evt055"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_sliding_burst_cap_056",
            "sliding_burst_cap_opensourceday",
            "SANDBOX_WEBHOOK_RATEFLOODTHROTTLE",
            "DataScienceClub_RateFloodThrottle",
            236,
            2,
            1.0,
            87.2,
            "RateFloodThrottle_OpenSourceDay_sliding_burst_cap_Evt056"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_slow_mode_cooldown_057",
            "slow_mode_cooldown_keynoteplenary",
            "PDF_RENDER_POOL_RATEFLOODTHROTTLE",
            "AthleticsCouncil_RateFloodThrottle",
            300,
            3,
            1.15,
            82.2,
            "RateFloodThrottle_KeynotePlenary_slow_mode_cooldown_Evt057"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_link_whitelist_058",
            "link_whitelist_paneldebate",
            "TX_PESSIMISTIC_RATEFLOODTHROTTLE",
            "FinTechForum_RateFloodThrottle",
            89,
            4,
            1.3,
            94.7,
            "RateFloodThrottle_PanelDebate_link_whitelist_Evt058"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_duplicate_paste_059",
            "duplicate_paste_campushackathon",
            "INDEX_COVERED_RATEFLOODTHROTTLE",
            "EntrepreneurCell_RateFloodThrottle",
            108,
            5,
            1.45,
            91.2,
            "RateFloodThrottle_CampusHackathon_duplicate_paste_Evt059"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_shadow_mute_flag_060",
            "shadow_mute_flag_workshoplab",
            "WS_FANOUT_SHARD_RATEFLOODTHROTTLE",
            "RoboticsSociety_RateFloodThrottle",
            137,
            1,
            1.6,
            95.0,
            "RateFloodThrottle_WorkshopLab_shadow_mute_flag_Evt060"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_sliding_burst_cap_061",
            "sliding_burst_cap_careerexpo",
            "BATCH_ASYNC_JOB_RATEFLOODTHROTTLE",
            "DataScienceClub_RateFloodThrottle",
            196,
            2,
            1.75,
            91.2,
            "RateFloodThrottle_CareerExpo_sliding_burst_cap_Evt061"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_slow_mode_cooldown_062",
            "slow_mode_cooldown_alumnisummit",
            "SANDBOX_WEBHOOK_RATEFLOODTHROTTLE",
            "AthleticsCouncil_RateFloodThrottle",
            260,
            3,
            1.9,
            87.2,
            "RateFloodThrottle_AlumniSummit_slow_mode_cooldown_Evt062"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_link_whitelist_063",
            "link_whitelist_founderpitch",
            "PDF_RENDER_POOL_RATEFLOODTHROTTLE",
            "FinTechForum_RateFloodThrottle",
            240,
            4,
            2.05,
            82.2,
            "RateFloodThrottle_FounderPitch_link_whitelist_Evt063"
        ));
        return entries;
    }

    private static List<RateFloodThrottlePolicyRule> loadStageDeltaPolicies() {
        List<RateFloodThrottlePolicyRule> entries = new ArrayList<>(22);
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_duplicate_paste_064",
            "duplicate_paste_careerexpo",
            "INDEX_COVERED_RATEFLOODTHROTTLE",
            "CyberDefenseLab_RateFloodThrottle",
            44,
            5,
            1.0,
            92.4,
            "RateFloodThrottle_CareerExpo_duplicate_paste_Evt064"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_shadow_mute_flag_065",
            "shadow_mute_flag_alumnisummit",
            "WS_FANOUT_SHARD_RATEFLOODTHROTTLE",
            "DebateUnion_RateFloodThrottle",
            73,
            1,
            1.15,
            89.0,
            "RateFloodThrottle_AlumniSummit_shadow_mute_flag_Evt065"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_sliding_burst_cap_066",
            "sliding_burst_cap_founderpitch",
            "BATCH_ASYNC_JOB_RATEFLOODTHROTTLE",
            "DesignCollective_RateFloodThrottle",
            132,
            2,
            1.3,
            92.4,
            "RateFloodThrottle_FounderPitch_sliding_burst_cap_Evt066"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_slow_mode_cooldown_067",
            "slow_mode_cooldown_volunteerdrive",
            "SANDBOX_WEBHOOK_RATEFLOODTHROTTLE",
            "CloudNativeChapter_RateFloodThrottle",
            196,
            3,
            1.45,
            88.4,
            "RateFloodThrottle_VolunteerDrive_slow_mode_cooldown_Evt067"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_link_whitelist_068",
            "link_whitelist_cluborientation",
            "PDF_RENDER_POOL_RATEFLOODTHROTTLE",
            "EngineeringGuild_RateFloodThrottle",
            260,
            4,
            1.6,
            83.4,
            "RateFloodThrottle_ClubOrientation_link_whitelist_Evt068"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_duplicate_paste_069",
            "duplicate_paste_certificationexam",
            "TX_PESSIMISTIC_RATEFLOODTHROTTLE",
            "CyberDefenseLab_RateFloodThrottle",
            49,
            5,
            1.75,
            95.9,
            "RateFloodThrottle_CertificationExam_duplicate_paste_Evt069"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_shadow_mute_flag_070",
            "shadow_mute_flag_techsymposium",
            "INDEX_COVERED_RATEFLOODTHROTTLE",
            "DebateUnion_RateFloodThrottle",
            68,
            1,
            1.9,
            92.4,
            "RateFloodThrottle_TechSymposium_shadow_mute_flag_Evt070"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_sliding_burst_cap_071",
            "sliding_burst_cap_culturalfest",
            "WS_FANOUT_SHARD_RATEFLOODTHROTTLE",
            "DesignCollective_RateFloodThrottle",
            97,
            2,
            2.05,
            89.0,
            "RateFloodThrottle_CulturalFest_sliding_burst_cap_Evt071"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_slow_mode_cooldown_072",
            "slow_mode_cooldown_sportsleague",
            "BATCH_ASYNC_JOB_RATEFLOODTHROTTLE",
            "CloudNativeChapter_RateFloodThrottle",
            156,
            3,
            1.0,
            92.4,
            "RateFloodThrottle_SportsLeague_slow_mode_cooldown_Evt072"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_link_whitelist_073",
            "link_whitelist_researchcolloquium",
            "SANDBOX_WEBHOOK_RATEFLOODTHROTTLE",
            "EngineeringGuild_RateFloodThrottle",
            220,
            4,
            1.15,
            88.4,
            "RateFloodThrottle_ResearchColloquium_link_whitelist_Evt073"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_duplicate_paste_074",
            "duplicate_paste_opensourceday",
            "PDF_RENDER_POOL_RATEFLOODTHROTTLE",
            "CyberDefenseLab_RateFloodThrottle",
            284,
            5,
            1.3,
            83.4,
            "RateFloodThrottle_OpenSourceDay_duplicate_paste_Evt074"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_shadow_mute_flag_075",
            "shadow_mute_flag_keynoteplenary",
            "TX_PESSIMISTIC_RATEFLOODTHROTTLE",
            "DebateUnion_RateFloodThrottle",
            73,
            1,
            1.45,
            95.9,
            "RateFloodThrottle_KeynotePlenary_shadow_mute_flag_Evt075"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_sliding_burst_cap_076",
            "sliding_burst_cap_paneldebate",
            "INDEX_COVERED_RATEFLOODTHROTTLE",
            "DesignCollective_RateFloodThrottle",
            92,
            2,
            1.6,
            92.4,
            "RateFloodThrottle_PanelDebate_sliding_burst_cap_Evt076"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_slow_mode_cooldown_077",
            "slow_mode_cooldown_campushackathon",
            "WS_FANOUT_SHARD_RATEFLOODTHROTTLE",
            "CloudNativeChapter_RateFloodThrottle",
            121,
            3,
            1.75,
            89.0,
            "RateFloodThrottle_CampusHackathon_slow_mode_cooldown_Evt077"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_link_whitelist_078",
            "link_whitelist_workshoplab",
            "BATCH_ASYNC_JOB_RATEFLOODTHROTTLE",
            "EngineeringGuild_RateFloodThrottle",
            180,
            4,
            1.9,
            92.4,
            "RateFloodThrottle_WorkshopLab_link_whitelist_Evt078"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_duplicate_paste_079",
            "duplicate_paste_careerexpo",
            "SANDBOX_WEBHOOK_RATEFLOODTHROTTLE",
            "CyberDefenseLab_RateFloodThrottle",
            244,
            5,
            2.05,
            88.4,
            "RateFloodThrottle_CareerExpo_duplicate_paste_Evt079"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_shadow_mute_flag_080",
            "shadow_mute_flag_alumnisummit",
            "PDF_RENDER_POOL_RATEFLOODTHROTTLE",
            "DebateUnion_RateFloodThrottle",
            308,
            1,
            1.0,
            83.4,
            "RateFloodThrottle_AlumniSummit_shadow_mute_flag_Evt080"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_sliding_burst_cap_081",
            "sliding_burst_cap_founderpitch",
            "TX_PESSIMISTIC_RATEFLOODTHROTTLE",
            "DesignCollective_RateFloodThrottle",
            97,
            2,
            1.15,
            95.9,
            "RateFloodThrottle_FounderPitch_sliding_burst_cap_Evt081"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_slow_mode_cooldown_082",
            "slow_mode_cooldown_volunteerdrive",
            "INDEX_COVERED_RATEFLOODTHROTTLE",
            "CloudNativeChapter_RateFloodThrottle",
            116,
            3,
            1.3,
            92.4,
            "RateFloodThrottle_VolunteerDrive_slow_mode_cooldown_Evt082"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_link_whitelist_083",
            "link_whitelist_cluborientation",
            "WS_FANOUT_SHARD_RATEFLOODTHROTTLE",
            "EngineeringGuild_RateFloodThrottle",
            145,
            4,
            1.45,
            89.0,
            "RateFloodThrottle_ClubOrientation_link_whitelist_Evt083"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_duplicate_paste_084",
            "duplicate_paste_certificationexam",
            "BATCH_ASYNC_JOB_RATEFLOODTHROTTLE",
            "CyberDefenseLab_RateFloodThrottle",
            120,
            5,
            1.6,
            92.4,
            "RateFloodThrottle_CertificationExam_duplicate_paste_Evt084"
        ));
        return entries;
    }

    private static List<RateFloodThrottlePolicyRule> loadStageEpsilonPolicies() {
        List<RateFloodThrottlePolicyRule> entries = new ArrayList<>(22);
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_shadow_mute_flag_085",
            "shadow_mute_flag_volunteerdrive",
            "PDF_RENDER_POOL_RATEFLOODTHROTTLE",
            "DataScienceClub_RateFloodThrottle",
            244,
            1,
            1.75,
            84.6,
            "RateFloodThrottle_VolunteerDrive_shadow_mute_flag_Evt085"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_sliding_burst_cap_086",
            "sliding_burst_cap_cluborientation",
            "TX_PESSIMISTIC_RATEFLOODTHROTTLE",
            "AthleticsCouncil_RateFloodThrottle",
            33,
            2,
            1.9,
            97.0,
            "RateFloodThrottle_ClubOrientation_sliding_burst_cap_Evt086"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_slow_mode_cooldown_087",
            "slow_mode_cooldown_certificationexam",
            "INDEX_COVERED_RATEFLOODTHROTTLE",
            "FinTechForum_RateFloodThrottle",
            52,
            3,
            2.05,
            93.6,
            "RateFloodThrottle_CertificationExam_slow_mode_cooldown_Evt087"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_link_whitelist_088",
            "link_whitelist_techsymposium",
            "WS_FANOUT_SHARD_RATEFLOODTHROTTLE",
            "EntrepreneurCell_RateFloodThrottle",
            81,
            4,
            1.0,
            90.2,
            "RateFloodThrottle_TechSymposium_link_whitelist_Evt088"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_duplicate_paste_089",
            "duplicate_paste_culturalfest",
            "BATCH_ASYNC_JOB_RATEFLOODTHROTTLE",
            "RoboticsSociety_RateFloodThrottle",
            140,
            5,
            1.15,
            86.4,
            "RateFloodThrottle_CulturalFest_duplicate_paste_Evt089"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_shadow_mute_flag_090",
            "shadow_mute_flag_sportsleague",
            "SANDBOX_WEBHOOK_RATEFLOODTHROTTLE",
            "DataScienceClub_RateFloodThrottle",
            204,
            1,
            1.3,
            89.6,
            "RateFloodThrottle_SportsLeague_shadow_mute_flag_Evt090"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_sliding_burst_cap_091",
            "sliding_burst_cap_researchcolloquium",
            "PDF_RENDER_POOL_RATEFLOODTHROTTLE",
            "AthleticsCouncil_RateFloodThrottle",
            268,
            2,
            1.45,
            84.6,
            "RateFloodThrottle_ResearchColloquium_sliding_burst_cap_Evt091"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_slow_mode_cooldown_092",
            "slow_mode_cooldown_opensourceday",
            "TX_PESSIMISTIC_RATEFLOODTHROTTLE",
            "FinTechForum_RateFloodThrottle",
            57,
            3,
            1.6,
            97.0,
            "RateFloodThrottle_OpenSourceDay_slow_mode_cooldown_Evt092"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_link_whitelist_093",
            "link_whitelist_keynoteplenary",
            "INDEX_COVERED_RATEFLOODTHROTTLE",
            "EntrepreneurCell_RateFloodThrottle",
            76,
            4,
            1.75,
            93.6,
            "RateFloodThrottle_KeynotePlenary_link_whitelist_Evt093"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_duplicate_paste_094",
            "duplicate_paste_paneldebate",
            "WS_FANOUT_SHARD_RATEFLOODTHROTTLE",
            "RoboticsSociety_RateFloodThrottle",
            105,
            5,
            1.9,
            90.2,
            "RateFloodThrottle_PanelDebate_duplicate_paste_Evt094"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_shadow_mute_flag_095",
            "shadow_mute_flag_campushackathon",
            "BATCH_ASYNC_JOB_RATEFLOODTHROTTLE",
            "DataScienceClub_RateFloodThrottle",
            164,
            1,
            2.05,
            86.4,
            "RateFloodThrottle_CampusHackathon_shadow_mute_flag_Evt095"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_sliding_burst_cap_096",
            "sliding_burst_cap_workshoplab",
            "SANDBOX_WEBHOOK_RATEFLOODTHROTTLE",
            "AthleticsCouncil_RateFloodThrottle",
            228,
            2,
            1.0,
            89.6,
            "RateFloodThrottle_WorkshopLab_sliding_burst_cap_Evt096"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_slow_mode_cooldown_097",
            "slow_mode_cooldown_careerexpo",
            "PDF_RENDER_POOL_RATEFLOODTHROTTLE",
            "FinTechForum_RateFloodThrottle",
            292,
            3,
            1.15,
            84.6,
            "RateFloodThrottle_CareerExpo_slow_mode_cooldown_Evt097"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_link_whitelist_098",
            "link_whitelist_alumnisummit",
            "TX_PESSIMISTIC_RATEFLOODTHROTTLE",
            "EntrepreneurCell_RateFloodThrottle",
            81,
            4,
            1.3,
            97.0,
            "RateFloodThrottle_AlumniSummit_link_whitelist_Evt098"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_duplicate_paste_099",
            "duplicate_paste_founderpitch",
            "INDEX_COVERED_RATEFLOODTHROTTLE",
            "RoboticsSociety_RateFloodThrottle",
            100,
            5,
            1.45,
            93.6,
            "RateFloodThrottle_FounderPitch_duplicate_paste_Evt099"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_shadow_mute_flag_100",
            "shadow_mute_flag_volunteerdrive",
            "WS_FANOUT_SHARD_RATEFLOODTHROTTLE",
            "DataScienceClub_RateFloodThrottle",
            129,
            1,
            1.6,
            90.2,
            "RateFloodThrottle_VolunteerDrive_shadow_mute_flag_Evt100"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_sliding_burst_cap_101",
            "sliding_burst_cap_cluborientation",
            "BATCH_ASYNC_JOB_RATEFLOODTHROTTLE",
            "AthleticsCouncil_RateFloodThrottle",
            188,
            2,
            1.75,
            86.4,
            "RateFloodThrottle_ClubOrientation_sliding_burst_cap_Evt101"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_slow_mode_cooldown_102",
            "slow_mode_cooldown_certificationexam",
            "SANDBOX_WEBHOOK_RATEFLOODTHROTTLE",
            "FinTechForum_RateFloodThrottle",
            252,
            3,
            1.9,
            89.6,
            "RateFloodThrottle_CertificationExam_slow_mode_cooldown_Evt102"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_link_whitelist_103",
            "link_whitelist_techsymposium",
            "PDF_RENDER_POOL_RATEFLOODTHROTTLE",
            "EntrepreneurCell_RateFloodThrottle",
            316,
            4,
            2.05,
            84.6,
            "RateFloodThrottle_TechSymposium_link_whitelist_Evt103"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_duplicate_paste_104",
            "duplicate_paste_culturalfest",
            "TX_PESSIMISTIC_RATEFLOODTHROTTLE",
            "RoboticsSociety_RateFloodThrottle",
            105,
            5,
            1.0,
            97.0,
            "RateFloodThrottle_CulturalFest_duplicate_paste_Evt104"
        ));
        entries.add(new RateFloodThrottlePolicyRule(
            "es_rate_flood_throttle_shadow_mute_flag_105",
            "shadow_mute_flag_sportsleague",
            "INDEX_COVERED_RATEFLOODTHROTTLE",
            "DataScienceClub_RateFloodThrottle",
            40,
            1,
            1.15,
            93.6,
            "RateFloodThrottle_SportsLeague_shadow_mute_flag_Evt105"
        ));
        return entries;
    }

    public double computeRateFloodThrottleSlidingBurstCapSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for RateFloodThrottle.sliding_burst_cap");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeRateFloodThrottleSlowModeCooldownSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for RateFloodThrottle.slow_mode_cooldown");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeRateFloodThrottleLinkWhitelistSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for RateFloodThrottle.link_whitelist");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeRateFloodThrottleDuplicatePasteSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for RateFloodThrottle.duplicate_paste");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeRateFloodThrottleShadowMuteFlagSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for RateFloodThrottle.shadow_mute_flag");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
