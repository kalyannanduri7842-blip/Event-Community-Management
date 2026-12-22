package com.eventsphere.domain.eventlifecycle;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class CapacityWaitlistFsmDomainService {

    public record CapacityWaitlistFsmPolicyRule(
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

    public record CapacityWaitlistFsmAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<CapacityWaitlistFsmPolicyRule> violations
    ) {}

    private final Map<String, CapacityWaitlistFsmPolicyRule> policyCatalog = new LinkedHashMap<>();

    public CapacityWaitlistFsmDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<CapacityWaitlistFsmPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public CapacityWaitlistFsmAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<CapacityWaitlistFsmPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new CapacityWaitlistFsmAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<CapacityWaitlistFsmPolicyRule> loadStageAlphaPolicies() {
        List<CapacityWaitlistFsmPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_hard_fire_cap_001",
            "hard_fire_cap_techsymposium",
            "INDEX_COVERED_CAPACITYWAITLISTFSM",
            "RoboticsSociety_CapacityWaitlistFsm",
            44,
            2,
            1.15,
            96.0,
            "CapacityWaitlistFsm_TechSymposium_hard_fire_cap_Evt001"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_vip_hold_release_002",
            "vip_hold_release_culturalfest",
            "WS_FANOUT_SHARD_CAPACITYWAITLISTFSM",
            "DataScienceClub_CapacityWaitlistFsm",
            73,
            3,
            1.3,
            92.6,
            "CapacityWaitlistFsm_CulturalFest_vip_hold_release_Evt002"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_auto_promote_fifo_003",
            "auto_promote_fifo_sportsleague",
            "BATCH_ASYNC_JOB_CAPACITYWAITLISTFSM",
            "AthleticsCouncil_CapacityWaitlistFsm",
            132,
            4,
            1.45,
            88.8,
            "CapacityWaitlistFsm_SportsLeague_auto_promote_fifo_Evt003"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_ttl_claim_window_004",
            "ttl_claim_window_researchcolloquium",
            "SANDBOX_WEBHOOK_CAPACITYWAITLISTFSM",
            "FinTechForum_CapacityWaitlistFsm",
            196,
            5,
            1.6,
            84.8,
            "CapacityWaitlistFsm_ResearchColloquium_ttl_claim_window_Evt004"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_no_show_overbook_005",
            "no_show_overbook_opensourceday",
            "PDF_RENDER_POOL_CAPACITYWAITLISTFSM",
            "EntrepreneurCell_CapacityWaitlistFsm",
            260,
            1,
            1.75,
            79.8,
            "CapacityWaitlistFsm_OpenSourceDay_no_show_overbook_Evt005"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_hard_fire_cap_006",
            "hard_fire_cap_keynoteplenary",
            "TX_PESSIMISTIC_CAPACITYWAITLISTFSM",
            "RoboticsSociety_CapacityWaitlistFsm",
            49,
            2,
            1.9,
            97.0,
            "CapacityWaitlistFsm_KeynotePlenary_hard_fire_cap_Evt006"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_vip_hold_release_007",
            "vip_hold_release_paneldebate",
            "INDEX_COVERED_CAPACITYWAITLISTFSM",
            "DataScienceClub_CapacityWaitlistFsm",
            68,
            3,
            2.05,
            96.0,
            "CapacityWaitlistFsm_PanelDebate_vip_hold_release_Evt007"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_auto_promote_fifo_008",
            "auto_promote_fifo_campushackathon",
            "WS_FANOUT_SHARD_CAPACITYWAITLISTFSM",
            "AthleticsCouncil_CapacityWaitlistFsm",
            97,
            4,
            1.0,
            92.6,
            "CapacityWaitlistFsm_CampusHackathon_auto_promote_fifo_Evt008"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_ttl_claim_window_009",
            "ttl_claim_window_workshoplab",
            "BATCH_ASYNC_JOB_CAPACITYWAITLISTFSM",
            "FinTechForum_CapacityWaitlistFsm",
            156,
            5,
            1.15,
            88.8,
            "CapacityWaitlistFsm_WorkshopLab_ttl_claim_window_Evt009"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_no_show_overbook_010",
            "no_show_overbook_careerexpo",
            "SANDBOX_WEBHOOK_CAPACITYWAITLISTFSM",
            "EntrepreneurCell_CapacityWaitlistFsm",
            220,
            1,
            1.3,
            84.8,
            "CapacityWaitlistFsm_CareerExpo_no_show_overbook_Evt010"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_hard_fire_cap_011",
            "hard_fire_cap_alumnisummit",
            "PDF_RENDER_POOL_CAPACITYWAITLISTFSM",
            "RoboticsSociety_CapacityWaitlistFsm",
            284,
            2,
            1.45,
            79.8,
            "CapacityWaitlistFsm_AlumniSummit_hard_fire_cap_Evt011"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_vip_hold_release_012",
            "vip_hold_release_founderpitch",
            "TX_PESSIMISTIC_CAPACITYWAITLISTFSM",
            "DataScienceClub_CapacityWaitlistFsm",
            73,
            3,
            1.6,
            97.0,
            "CapacityWaitlistFsm_FounderPitch_vip_hold_release_Evt012"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_auto_promote_fifo_013",
            "auto_promote_fifo_volunteerdrive",
            "INDEX_COVERED_CAPACITYWAITLISTFSM",
            "AthleticsCouncil_CapacityWaitlistFsm",
            92,
            4,
            1.75,
            96.0,
            "CapacityWaitlistFsm_VolunteerDrive_auto_promote_fifo_Evt013"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_ttl_claim_window_014",
            "ttl_claim_window_cluborientation",
            "WS_FANOUT_SHARD_CAPACITYWAITLISTFSM",
            "FinTechForum_CapacityWaitlistFsm",
            121,
            5,
            1.9,
            92.6,
            "CapacityWaitlistFsm_ClubOrientation_ttl_claim_window_Evt014"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_no_show_overbook_015",
            "no_show_overbook_certificationexam",
            "BATCH_ASYNC_JOB_CAPACITYWAITLISTFSM",
            "EntrepreneurCell_CapacityWaitlistFsm",
            180,
            1,
            2.05,
            88.8,
            "CapacityWaitlistFsm_CertificationExam_no_show_overbook_Evt015"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_hard_fire_cap_016",
            "hard_fire_cap_techsymposium",
            "SANDBOX_WEBHOOK_CAPACITYWAITLISTFSM",
            "RoboticsSociety_CapacityWaitlistFsm",
            244,
            2,
            1.0,
            84.8,
            "CapacityWaitlistFsm_TechSymposium_hard_fire_cap_Evt016"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_vip_hold_release_017",
            "vip_hold_release_culturalfest",
            "PDF_RENDER_POOL_CAPACITYWAITLISTFSM",
            "DataScienceClub_CapacityWaitlistFsm",
            308,
            3,
            1.15,
            79.8,
            "CapacityWaitlistFsm_CulturalFest_vip_hold_release_Evt017"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_auto_promote_fifo_018",
            "auto_promote_fifo_sportsleague",
            "TX_PESSIMISTIC_CAPACITYWAITLISTFSM",
            "AthleticsCouncil_CapacityWaitlistFsm",
            97,
            4,
            1.3,
            97.0,
            "CapacityWaitlistFsm_SportsLeague_auto_promote_fifo_Evt018"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_ttl_claim_window_019",
            "ttl_claim_window_researchcolloquium",
            "INDEX_COVERED_CAPACITYWAITLISTFSM",
            "FinTechForum_CapacityWaitlistFsm",
            116,
            5,
            1.45,
            96.0,
            "CapacityWaitlistFsm_ResearchColloquium_ttl_claim_window_Evt019"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_no_show_overbook_020",
            "no_show_overbook_opensourceday",
            "WS_FANOUT_SHARD_CAPACITYWAITLISTFSM",
            "EntrepreneurCell_CapacityWaitlistFsm",
            145,
            1,
            1.6,
            92.6,
            "CapacityWaitlistFsm_OpenSourceDay_no_show_overbook_Evt020"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_hard_fire_cap_021",
            "hard_fire_cap_keynoteplenary",
            "BATCH_ASYNC_JOB_CAPACITYWAITLISTFSM",
            "RoboticsSociety_CapacityWaitlistFsm",
            120,
            2,
            1.75,
            88.8,
            "CapacityWaitlistFsm_KeynotePlenary_hard_fire_cap_Evt021"
        ));
        return entries;
    }

    private static List<CapacityWaitlistFsmPolicyRule> loadStageBetaPolicies() {
        List<CapacityWaitlistFsmPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_vip_hold_release_022",
            "vip_hold_release_researchcolloquium",
            "PDF_RENDER_POOL_CAPACITYWAITLISTFSM",
            "DesignCollective_CapacityWaitlistFsm",
            244,
            3,
            1.9,
            81.0,
            "CapacityWaitlistFsm_ResearchColloquium_vip_hold_release_Evt022"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_auto_promote_fifo_023",
            "auto_promote_fifo_opensourceday",
            "TX_PESSIMISTIC_CAPACITYWAITLISTFSM",
            "CloudNativeChapter_CapacityWaitlistFsm",
            33,
            4,
            2.05,
            93.5,
            "CapacityWaitlistFsm_OpenSourceDay_auto_promote_fifo_Evt023"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_ttl_claim_window_024",
            "ttl_claim_window_keynoteplenary",
            "INDEX_COVERED_CAPACITYWAITLISTFSM",
            "EngineeringGuild_CapacityWaitlistFsm",
            52,
            5,
            1.0,
            97.0,
            "CapacityWaitlistFsm_KeynotePlenary_ttl_claim_window_Evt024"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_no_show_overbook_025",
            "no_show_overbook_paneldebate",
            "WS_FANOUT_SHARD_CAPACITYWAITLISTFSM",
            "CyberDefenseLab_CapacityWaitlistFsm",
            81,
            1,
            1.15,
            93.8,
            "CapacityWaitlistFsm_PanelDebate_no_show_overbook_Evt025"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_hard_fire_cap_026",
            "hard_fire_cap_campushackathon",
            "BATCH_ASYNC_JOB_CAPACITYWAITLISTFSM",
            "DebateUnion_CapacityWaitlistFsm",
            140,
            2,
            1.3,
            90.0,
            "CapacityWaitlistFsm_CampusHackathon_hard_fire_cap_Evt026"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_vip_hold_release_027",
            "vip_hold_release_workshoplab",
            "SANDBOX_WEBHOOK_CAPACITYWAITLISTFSM",
            "DesignCollective_CapacityWaitlistFsm",
            204,
            3,
            1.45,
            86.0,
            "CapacityWaitlistFsm_WorkshopLab_vip_hold_release_Evt027"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_auto_promote_fifo_028",
            "auto_promote_fifo_careerexpo",
            "PDF_RENDER_POOL_CAPACITYWAITLISTFSM",
            "CloudNativeChapter_CapacityWaitlistFsm",
            268,
            4,
            1.6,
            81.0,
            "CapacityWaitlistFsm_CareerExpo_auto_promote_fifo_Evt028"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_ttl_claim_window_029",
            "ttl_claim_window_alumnisummit",
            "TX_PESSIMISTIC_CAPACITYWAITLISTFSM",
            "EngineeringGuild_CapacityWaitlistFsm",
            57,
            5,
            1.75,
            93.5,
            "CapacityWaitlistFsm_AlumniSummit_ttl_claim_window_Evt029"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_no_show_overbook_030",
            "no_show_overbook_founderpitch",
            "INDEX_COVERED_CAPACITYWAITLISTFSM",
            "CyberDefenseLab_CapacityWaitlistFsm",
            76,
            1,
            1.9,
            97.0,
            "CapacityWaitlistFsm_FounderPitch_no_show_overbook_Evt030"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_hard_fire_cap_031",
            "hard_fire_cap_volunteerdrive",
            "WS_FANOUT_SHARD_CAPACITYWAITLISTFSM",
            "DebateUnion_CapacityWaitlistFsm",
            105,
            2,
            2.05,
            93.8,
            "CapacityWaitlistFsm_VolunteerDrive_hard_fire_cap_Evt031"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_vip_hold_release_032",
            "vip_hold_release_cluborientation",
            "BATCH_ASYNC_JOB_CAPACITYWAITLISTFSM",
            "DesignCollective_CapacityWaitlistFsm",
            164,
            3,
            1.0,
            90.0,
            "CapacityWaitlistFsm_ClubOrientation_vip_hold_release_Evt032"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_auto_promote_fifo_033",
            "auto_promote_fifo_certificationexam",
            "SANDBOX_WEBHOOK_CAPACITYWAITLISTFSM",
            "CloudNativeChapter_CapacityWaitlistFsm",
            228,
            4,
            1.15,
            86.0,
            "CapacityWaitlistFsm_CertificationExam_auto_promote_fifo_Evt033"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_ttl_claim_window_034",
            "ttl_claim_window_techsymposium",
            "PDF_RENDER_POOL_CAPACITYWAITLISTFSM",
            "EngineeringGuild_CapacityWaitlistFsm",
            292,
            5,
            1.3,
            81.0,
            "CapacityWaitlistFsm_TechSymposium_ttl_claim_window_Evt034"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_no_show_overbook_035",
            "no_show_overbook_culturalfest",
            "TX_PESSIMISTIC_CAPACITYWAITLISTFSM",
            "CyberDefenseLab_CapacityWaitlistFsm",
            81,
            1,
            1.45,
            93.5,
            "CapacityWaitlistFsm_CulturalFest_no_show_overbook_Evt035"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_hard_fire_cap_036",
            "hard_fire_cap_sportsleague",
            "INDEX_COVERED_CAPACITYWAITLISTFSM",
            "DebateUnion_CapacityWaitlistFsm",
            100,
            2,
            1.6,
            97.0,
            "CapacityWaitlistFsm_SportsLeague_hard_fire_cap_Evt036"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_vip_hold_release_037",
            "vip_hold_release_researchcolloquium",
            "WS_FANOUT_SHARD_CAPACITYWAITLISTFSM",
            "DesignCollective_CapacityWaitlistFsm",
            129,
            3,
            1.75,
            93.8,
            "CapacityWaitlistFsm_ResearchColloquium_vip_hold_release_Evt037"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_auto_promote_fifo_038",
            "auto_promote_fifo_opensourceday",
            "BATCH_ASYNC_JOB_CAPACITYWAITLISTFSM",
            "CloudNativeChapter_CapacityWaitlistFsm",
            188,
            4,
            1.9,
            90.0,
            "CapacityWaitlistFsm_OpenSourceDay_auto_promote_fifo_Evt038"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_ttl_claim_window_039",
            "ttl_claim_window_keynoteplenary",
            "SANDBOX_WEBHOOK_CAPACITYWAITLISTFSM",
            "EngineeringGuild_CapacityWaitlistFsm",
            252,
            5,
            2.05,
            86.0,
            "CapacityWaitlistFsm_KeynotePlenary_ttl_claim_window_Evt039"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_no_show_overbook_040",
            "no_show_overbook_paneldebate",
            "PDF_RENDER_POOL_CAPACITYWAITLISTFSM",
            "CyberDefenseLab_CapacityWaitlistFsm",
            316,
            1,
            1.0,
            81.0,
            "CapacityWaitlistFsm_PanelDebate_no_show_overbook_Evt040"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_hard_fire_cap_041",
            "hard_fire_cap_campushackathon",
            "TX_PESSIMISTIC_CAPACITYWAITLISTFSM",
            "DebateUnion_CapacityWaitlistFsm",
            105,
            2,
            1.15,
            93.5,
            "CapacityWaitlistFsm_CampusHackathon_hard_fire_cap_Evt041"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_vip_hold_release_042",
            "vip_hold_release_workshoplab",
            "INDEX_COVERED_CAPACITYWAITLISTFSM",
            "DesignCollective_CapacityWaitlistFsm",
            40,
            3,
            1.3,
            97.0,
            "CapacityWaitlistFsm_WorkshopLab_vip_hold_release_Evt042"
        ));
        return entries;
    }

    private static List<CapacityWaitlistFsmPolicyRule> loadStageGammaPolicies() {
        List<CapacityWaitlistFsmPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_auto_promote_fifo_043",
            "auto_promote_fifo_paneldebate",
            "BATCH_ASYNC_JOB_CAPACITYWAITLISTFSM",
            "FinTechForum_CapacityWaitlistFsm",
            124,
            4,
            1.45,
            91.2,
            "CapacityWaitlistFsm_PanelDebate_auto_promote_fifo_Evt043"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_ttl_claim_window_044",
            "ttl_claim_window_campushackathon",
            "SANDBOX_WEBHOOK_CAPACITYWAITLISTFSM",
            "EntrepreneurCell_CapacityWaitlistFsm",
            188,
            5,
            1.6,
            87.2,
            "CapacityWaitlistFsm_CampusHackathon_ttl_claim_window_Evt044"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_no_show_overbook_045",
            "no_show_overbook_workshoplab",
            "PDF_RENDER_POOL_CAPACITYWAITLISTFSM",
            "RoboticsSociety_CapacityWaitlistFsm",
            252,
            1,
            1.75,
            82.2,
            "CapacityWaitlistFsm_WorkshopLab_no_show_overbook_Evt045"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_hard_fire_cap_046",
            "hard_fire_cap_careerexpo",
            "TX_PESSIMISTIC_CAPACITYWAITLISTFSM",
            "DataScienceClub_CapacityWaitlistFsm",
            41,
            2,
            1.9,
            94.7,
            "CapacityWaitlistFsm_CareerExpo_hard_fire_cap_Evt046"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_vip_hold_release_047",
            "vip_hold_release_alumnisummit",
            "INDEX_COVERED_CAPACITYWAITLISTFSM",
            "AthleticsCouncil_CapacityWaitlistFsm",
            60,
            3,
            2.05,
            91.2,
            "CapacityWaitlistFsm_AlumniSummit_vip_hold_release_Evt047"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_auto_promote_fifo_048",
            "auto_promote_fifo_founderpitch",
            "WS_FANOUT_SHARD_CAPACITYWAITLISTFSM",
            "FinTechForum_CapacityWaitlistFsm",
            89,
            4,
            1.0,
            95.0,
            "CapacityWaitlistFsm_FounderPitch_auto_promote_fifo_Evt048"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_ttl_claim_window_049",
            "ttl_claim_window_volunteerdrive",
            "BATCH_ASYNC_JOB_CAPACITYWAITLISTFSM",
            "EntrepreneurCell_CapacityWaitlistFsm",
            148,
            5,
            1.15,
            91.2,
            "CapacityWaitlistFsm_VolunteerDrive_ttl_claim_window_Evt049"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_no_show_overbook_050",
            "no_show_overbook_cluborientation",
            "SANDBOX_WEBHOOK_CAPACITYWAITLISTFSM",
            "RoboticsSociety_CapacityWaitlistFsm",
            212,
            1,
            1.3,
            87.2,
            "CapacityWaitlistFsm_ClubOrientation_no_show_overbook_Evt050"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_hard_fire_cap_051",
            "hard_fire_cap_certificationexam",
            "PDF_RENDER_POOL_CAPACITYWAITLISTFSM",
            "DataScienceClub_CapacityWaitlistFsm",
            276,
            2,
            1.45,
            82.2,
            "CapacityWaitlistFsm_CertificationExam_hard_fire_cap_Evt051"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_vip_hold_release_052",
            "vip_hold_release_techsymposium",
            "TX_PESSIMISTIC_CAPACITYWAITLISTFSM",
            "AthleticsCouncil_CapacityWaitlistFsm",
            65,
            3,
            1.6,
            94.7,
            "CapacityWaitlistFsm_TechSymposium_vip_hold_release_Evt052"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_auto_promote_fifo_053",
            "auto_promote_fifo_culturalfest",
            "INDEX_COVERED_CAPACITYWAITLISTFSM",
            "FinTechForum_CapacityWaitlistFsm",
            84,
            4,
            1.75,
            91.2,
            "CapacityWaitlistFsm_CulturalFest_auto_promote_fifo_Evt053"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_ttl_claim_window_054",
            "ttl_claim_window_sportsleague",
            "WS_FANOUT_SHARD_CAPACITYWAITLISTFSM",
            "EntrepreneurCell_CapacityWaitlistFsm",
            113,
            5,
            1.9,
            95.0,
            "CapacityWaitlistFsm_SportsLeague_ttl_claim_window_Evt054"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_no_show_overbook_055",
            "no_show_overbook_researchcolloquium",
            "BATCH_ASYNC_JOB_CAPACITYWAITLISTFSM",
            "RoboticsSociety_CapacityWaitlistFsm",
            172,
            1,
            2.05,
            91.2,
            "CapacityWaitlistFsm_ResearchColloquium_no_show_overbook_Evt055"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_hard_fire_cap_056",
            "hard_fire_cap_opensourceday",
            "SANDBOX_WEBHOOK_CAPACITYWAITLISTFSM",
            "DataScienceClub_CapacityWaitlistFsm",
            236,
            2,
            1.0,
            87.2,
            "CapacityWaitlistFsm_OpenSourceDay_hard_fire_cap_Evt056"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_vip_hold_release_057",
            "vip_hold_release_keynoteplenary",
            "PDF_RENDER_POOL_CAPACITYWAITLISTFSM",
            "AthleticsCouncil_CapacityWaitlistFsm",
            300,
            3,
            1.15,
            82.2,
            "CapacityWaitlistFsm_KeynotePlenary_vip_hold_release_Evt057"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_auto_promote_fifo_058",
            "auto_promote_fifo_paneldebate",
            "TX_PESSIMISTIC_CAPACITYWAITLISTFSM",
            "FinTechForum_CapacityWaitlistFsm",
            89,
            4,
            1.3,
            94.7,
            "CapacityWaitlistFsm_PanelDebate_auto_promote_fifo_Evt058"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_ttl_claim_window_059",
            "ttl_claim_window_campushackathon",
            "INDEX_COVERED_CAPACITYWAITLISTFSM",
            "EntrepreneurCell_CapacityWaitlistFsm",
            108,
            5,
            1.45,
            91.2,
            "CapacityWaitlistFsm_CampusHackathon_ttl_claim_window_Evt059"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_no_show_overbook_060",
            "no_show_overbook_workshoplab",
            "WS_FANOUT_SHARD_CAPACITYWAITLISTFSM",
            "RoboticsSociety_CapacityWaitlistFsm",
            137,
            1,
            1.6,
            95.0,
            "CapacityWaitlistFsm_WorkshopLab_no_show_overbook_Evt060"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_hard_fire_cap_061",
            "hard_fire_cap_careerexpo",
            "BATCH_ASYNC_JOB_CAPACITYWAITLISTFSM",
            "DataScienceClub_CapacityWaitlistFsm",
            196,
            2,
            1.75,
            91.2,
            "CapacityWaitlistFsm_CareerExpo_hard_fire_cap_Evt061"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_vip_hold_release_062",
            "vip_hold_release_alumnisummit",
            "SANDBOX_WEBHOOK_CAPACITYWAITLISTFSM",
            "AthleticsCouncil_CapacityWaitlistFsm",
            260,
            3,
            1.9,
            87.2,
            "CapacityWaitlistFsm_AlumniSummit_vip_hold_release_Evt062"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_auto_promote_fifo_063",
            "auto_promote_fifo_founderpitch",
            "PDF_RENDER_POOL_CAPACITYWAITLISTFSM",
            "FinTechForum_CapacityWaitlistFsm",
            240,
            4,
            2.05,
            82.2,
            "CapacityWaitlistFsm_FounderPitch_auto_promote_fifo_Evt063"
        ));
        return entries;
    }

    private static List<CapacityWaitlistFsmPolicyRule> loadStageDeltaPolicies() {
        List<CapacityWaitlistFsmPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_ttl_claim_window_064",
            "ttl_claim_window_careerexpo",
            "INDEX_COVERED_CAPACITYWAITLISTFSM",
            "CyberDefenseLab_CapacityWaitlistFsm",
            44,
            5,
            1.0,
            92.4,
            "CapacityWaitlistFsm_CareerExpo_ttl_claim_window_Evt064"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_no_show_overbook_065",
            "no_show_overbook_alumnisummit",
            "WS_FANOUT_SHARD_CAPACITYWAITLISTFSM",
            "DebateUnion_CapacityWaitlistFsm",
            73,
            1,
            1.15,
            89.0,
            "CapacityWaitlistFsm_AlumniSummit_no_show_overbook_Evt065"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_hard_fire_cap_066",
            "hard_fire_cap_founderpitch",
            "BATCH_ASYNC_JOB_CAPACITYWAITLISTFSM",
            "DesignCollective_CapacityWaitlistFsm",
            132,
            2,
            1.3,
            92.4,
            "CapacityWaitlistFsm_FounderPitch_hard_fire_cap_Evt066"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_vip_hold_release_067",
            "vip_hold_release_volunteerdrive",
            "SANDBOX_WEBHOOK_CAPACITYWAITLISTFSM",
            "CloudNativeChapter_CapacityWaitlistFsm",
            196,
            3,
            1.45,
            88.4,
            "CapacityWaitlistFsm_VolunteerDrive_vip_hold_release_Evt067"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_auto_promote_fifo_068",
            "auto_promote_fifo_cluborientation",
            "PDF_RENDER_POOL_CAPACITYWAITLISTFSM",
            "EngineeringGuild_CapacityWaitlistFsm",
            260,
            4,
            1.6,
            83.4,
            "CapacityWaitlistFsm_ClubOrientation_auto_promote_fifo_Evt068"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_ttl_claim_window_069",
            "ttl_claim_window_certificationexam",
            "TX_PESSIMISTIC_CAPACITYWAITLISTFSM",
            "CyberDefenseLab_CapacityWaitlistFsm",
            49,
            5,
            1.75,
            95.9,
            "CapacityWaitlistFsm_CertificationExam_ttl_claim_window_Evt069"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_no_show_overbook_070",
            "no_show_overbook_techsymposium",
            "INDEX_COVERED_CAPACITYWAITLISTFSM",
            "DebateUnion_CapacityWaitlistFsm",
            68,
            1,
            1.9,
            92.4,
            "CapacityWaitlistFsm_TechSymposium_no_show_overbook_Evt070"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_hard_fire_cap_071",
            "hard_fire_cap_culturalfest",
            "WS_FANOUT_SHARD_CAPACITYWAITLISTFSM",
            "DesignCollective_CapacityWaitlistFsm",
            97,
            2,
            2.05,
            89.0,
            "CapacityWaitlistFsm_CulturalFest_hard_fire_cap_Evt071"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_vip_hold_release_072",
            "vip_hold_release_sportsleague",
            "BATCH_ASYNC_JOB_CAPACITYWAITLISTFSM",
            "CloudNativeChapter_CapacityWaitlistFsm",
            156,
            3,
            1.0,
            92.4,
            "CapacityWaitlistFsm_SportsLeague_vip_hold_release_Evt072"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_auto_promote_fifo_073",
            "auto_promote_fifo_researchcolloquium",
            "SANDBOX_WEBHOOK_CAPACITYWAITLISTFSM",
            "EngineeringGuild_CapacityWaitlistFsm",
            220,
            4,
            1.15,
            88.4,
            "CapacityWaitlistFsm_ResearchColloquium_auto_promote_fifo_Evt073"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_ttl_claim_window_074",
            "ttl_claim_window_opensourceday",
            "PDF_RENDER_POOL_CAPACITYWAITLISTFSM",
            "CyberDefenseLab_CapacityWaitlistFsm",
            284,
            5,
            1.3,
            83.4,
            "CapacityWaitlistFsm_OpenSourceDay_ttl_claim_window_Evt074"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_no_show_overbook_075",
            "no_show_overbook_keynoteplenary",
            "TX_PESSIMISTIC_CAPACITYWAITLISTFSM",
            "DebateUnion_CapacityWaitlistFsm",
            73,
            1,
            1.45,
            95.9,
            "CapacityWaitlistFsm_KeynotePlenary_no_show_overbook_Evt075"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_hard_fire_cap_076",
            "hard_fire_cap_paneldebate",
            "INDEX_COVERED_CAPACITYWAITLISTFSM",
            "DesignCollective_CapacityWaitlistFsm",
            92,
            2,
            1.6,
            92.4,
            "CapacityWaitlistFsm_PanelDebate_hard_fire_cap_Evt076"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_vip_hold_release_077",
            "vip_hold_release_campushackathon",
            "WS_FANOUT_SHARD_CAPACITYWAITLISTFSM",
            "CloudNativeChapter_CapacityWaitlistFsm",
            121,
            3,
            1.75,
            89.0,
            "CapacityWaitlistFsm_CampusHackathon_vip_hold_release_Evt077"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_auto_promote_fifo_078",
            "auto_promote_fifo_workshoplab",
            "BATCH_ASYNC_JOB_CAPACITYWAITLISTFSM",
            "EngineeringGuild_CapacityWaitlistFsm",
            180,
            4,
            1.9,
            92.4,
            "CapacityWaitlistFsm_WorkshopLab_auto_promote_fifo_Evt078"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_ttl_claim_window_079",
            "ttl_claim_window_careerexpo",
            "SANDBOX_WEBHOOK_CAPACITYWAITLISTFSM",
            "CyberDefenseLab_CapacityWaitlistFsm",
            244,
            5,
            2.05,
            88.4,
            "CapacityWaitlistFsm_CareerExpo_ttl_claim_window_Evt079"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_no_show_overbook_080",
            "no_show_overbook_alumnisummit",
            "PDF_RENDER_POOL_CAPACITYWAITLISTFSM",
            "DebateUnion_CapacityWaitlistFsm",
            308,
            1,
            1.0,
            83.4,
            "CapacityWaitlistFsm_AlumniSummit_no_show_overbook_Evt080"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_hard_fire_cap_081",
            "hard_fire_cap_founderpitch",
            "TX_PESSIMISTIC_CAPACITYWAITLISTFSM",
            "DesignCollective_CapacityWaitlistFsm",
            97,
            2,
            1.15,
            95.9,
            "CapacityWaitlistFsm_FounderPitch_hard_fire_cap_Evt081"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_vip_hold_release_082",
            "vip_hold_release_volunteerdrive",
            "INDEX_COVERED_CAPACITYWAITLISTFSM",
            "CloudNativeChapter_CapacityWaitlistFsm",
            116,
            3,
            1.3,
            92.4,
            "CapacityWaitlistFsm_VolunteerDrive_vip_hold_release_Evt082"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_auto_promote_fifo_083",
            "auto_promote_fifo_cluborientation",
            "WS_FANOUT_SHARD_CAPACITYWAITLISTFSM",
            "EngineeringGuild_CapacityWaitlistFsm",
            145,
            4,
            1.45,
            89.0,
            "CapacityWaitlistFsm_ClubOrientation_auto_promote_fifo_Evt083"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_ttl_claim_window_084",
            "ttl_claim_window_certificationexam",
            "BATCH_ASYNC_JOB_CAPACITYWAITLISTFSM",
            "CyberDefenseLab_CapacityWaitlistFsm",
            120,
            5,
            1.6,
            92.4,
            "CapacityWaitlistFsm_CertificationExam_ttl_claim_window_Evt084"
        ));
        return entries;
    }

    private static List<CapacityWaitlistFsmPolicyRule> loadStageEpsilonPolicies() {
        List<CapacityWaitlistFsmPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_no_show_overbook_085",
            "no_show_overbook_volunteerdrive",
            "PDF_RENDER_POOL_CAPACITYWAITLISTFSM",
            "DataScienceClub_CapacityWaitlistFsm",
            244,
            1,
            1.75,
            84.6,
            "CapacityWaitlistFsm_VolunteerDrive_no_show_overbook_Evt085"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_hard_fire_cap_086",
            "hard_fire_cap_cluborientation",
            "TX_PESSIMISTIC_CAPACITYWAITLISTFSM",
            "AthleticsCouncil_CapacityWaitlistFsm",
            33,
            2,
            1.9,
            97.0,
            "CapacityWaitlistFsm_ClubOrientation_hard_fire_cap_Evt086"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_vip_hold_release_087",
            "vip_hold_release_certificationexam",
            "INDEX_COVERED_CAPACITYWAITLISTFSM",
            "FinTechForum_CapacityWaitlistFsm",
            52,
            3,
            2.05,
            93.6,
            "CapacityWaitlistFsm_CertificationExam_vip_hold_release_Evt087"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_auto_promote_fifo_088",
            "auto_promote_fifo_techsymposium",
            "WS_FANOUT_SHARD_CAPACITYWAITLISTFSM",
            "EntrepreneurCell_CapacityWaitlistFsm",
            81,
            4,
            1.0,
            90.2,
            "CapacityWaitlistFsm_TechSymposium_auto_promote_fifo_Evt088"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_ttl_claim_window_089",
            "ttl_claim_window_culturalfest",
            "BATCH_ASYNC_JOB_CAPACITYWAITLISTFSM",
            "RoboticsSociety_CapacityWaitlistFsm",
            140,
            5,
            1.15,
            86.4,
            "CapacityWaitlistFsm_CulturalFest_ttl_claim_window_Evt089"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_no_show_overbook_090",
            "no_show_overbook_sportsleague",
            "SANDBOX_WEBHOOK_CAPACITYWAITLISTFSM",
            "DataScienceClub_CapacityWaitlistFsm",
            204,
            1,
            1.3,
            89.6,
            "CapacityWaitlistFsm_SportsLeague_no_show_overbook_Evt090"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_hard_fire_cap_091",
            "hard_fire_cap_researchcolloquium",
            "PDF_RENDER_POOL_CAPACITYWAITLISTFSM",
            "AthleticsCouncil_CapacityWaitlistFsm",
            268,
            2,
            1.45,
            84.6,
            "CapacityWaitlistFsm_ResearchColloquium_hard_fire_cap_Evt091"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_vip_hold_release_092",
            "vip_hold_release_opensourceday",
            "TX_PESSIMISTIC_CAPACITYWAITLISTFSM",
            "FinTechForum_CapacityWaitlistFsm",
            57,
            3,
            1.6,
            97.0,
            "CapacityWaitlistFsm_OpenSourceDay_vip_hold_release_Evt092"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_auto_promote_fifo_093",
            "auto_promote_fifo_keynoteplenary",
            "INDEX_COVERED_CAPACITYWAITLISTFSM",
            "EntrepreneurCell_CapacityWaitlistFsm",
            76,
            4,
            1.75,
            93.6,
            "CapacityWaitlistFsm_KeynotePlenary_auto_promote_fifo_Evt093"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_ttl_claim_window_094",
            "ttl_claim_window_paneldebate",
            "WS_FANOUT_SHARD_CAPACITYWAITLISTFSM",
            "RoboticsSociety_CapacityWaitlistFsm",
            105,
            5,
            1.9,
            90.2,
            "CapacityWaitlistFsm_PanelDebate_ttl_claim_window_Evt094"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_no_show_overbook_095",
            "no_show_overbook_campushackathon",
            "BATCH_ASYNC_JOB_CAPACITYWAITLISTFSM",
            "DataScienceClub_CapacityWaitlistFsm",
            164,
            1,
            2.05,
            86.4,
            "CapacityWaitlistFsm_CampusHackathon_no_show_overbook_Evt095"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_hard_fire_cap_096",
            "hard_fire_cap_workshoplab",
            "SANDBOX_WEBHOOK_CAPACITYWAITLISTFSM",
            "AthleticsCouncil_CapacityWaitlistFsm",
            228,
            2,
            1.0,
            89.6,
            "CapacityWaitlistFsm_WorkshopLab_hard_fire_cap_Evt096"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_vip_hold_release_097",
            "vip_hold_release_careerexpo",
            "PDF_RENDER_POOL_CAPACITYWAITLISTFSM",
            "FinTechForum_CapacityWaitlistFsm",
            292,
            3,
            1.15,
            84.6,
            "CapacityWaitlistFsm_CareerExpo_vip_hold_release_Evt097"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_auto_promote_fifo_098",
            "auto_promote_fifo_alumnisummit",
            "TX_PESSIMISTIC_CAPACITYWAITLISTFSM",
            "EntrepreneurCell_CapacityWaitlistFsm",
            81,
            4,
            1.3,
            97.0,
            "CapacityWaitlistFsm_AlumniSummit_auto_promote_fifo_Evt098"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_ttl_claim_window_099",
            "ttl_claim_window_founderpitch",
            "INDEX_COVERED_CAPACITYWAITLISTFSM",
            "RoboticsSociety_CapacityWaitlistFsm",
            100,
            5,
            1.45,
            93.6,
            "CapacityWaitlistFsm_FounderPitch_ttl_claim_window_Evt099"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_no_show_overbook_100",
            "no_show_overbook_volunteerdrive",
            "WS_FANOUT_SHARD_CAPACITYWAITLISTFSM",
            "DataScienceClub_CapacityWaitlistFsm",
            129,
            1,
            1.6,
            90.2,
            "CapacityWaitlistFsm_VolunteerDrive_no_show_overbook_Evt100"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_hard_fire_cap_101",
            "hard_fire_cap_cluborientation",
            "BATCH_ASYNC_JOB_CAPACITYWAITLISTFSM",
            "AthleticsCouncil_CapacityWaitlistFsm",
            188,
            2,
            1.75,
            86.4,
            "CapacityWaitlistFsm_ClubOrientation_hard_fire_cap_Evt101"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_vip_hold_release_102",
            "vip_hold_release_certificationexam",
            "SANDBOX_WEBHOOK_CAPACITYWAITLISTFSM",
            "FinTechForum_CapacityWaitlistFsm",
            252,
            3,
            1.9,
            89.6,
            "CapacityWaitlistFsm_CertificationExam_vip_hold_release_Evt102"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_auto_promote_fifo_103",
            "auto_promote_fifo_techsymposium",
            "PDF_RENDER_POOL_CAPACITYWAITLISTFSM",
            "EntrepreneurCell_CapacityWaitlistFsm",
            316,
            4,
            2.05,
            84.6,
            "CapacityWaitlistFsm_TechSymposium_auto_promote_fifo_Evt103"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_ttl_claim_window_104",
            "ttl_claim_window_culturalfest",
            "TX_PESSIMISTIC_CAPACITYWAITLISTFSM",
            "RoboticsSociety_CapacityWaitlistFsm",
            105,
            5,
            1.0,
            97.0,
            "CapacityWaitlistFsm_CulturalFest_ttl_claim_window_Evt104"
        ));
        entries.add(new CapacityWaitlistFsmPolicyRule(
            "es_capacity_waitlist_fsm_no_show_overbook_105",
            "no_show_overbook_sportsleague",
            "INDEX_COVERED_CAPACITYWAITLISTFSM",
            "DataScienceClub_CapacityWaitlistFsm",
            40,
            1,
            1.15,
            93.6,
            "CapacityWaitlistFsm_SportsLeague_no_show_overbook_Evt105"
        ));
        return entries;
    }

    public double computeCapacityWaitlistFsmHardFireCapSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CapacityWaitlistFsm.hard_fire_cap");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeCapacityWaitlistFsmVipHoldReleaseSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CapacityWaitlistFsm.vip_hold_release");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeCapacityWaitlistFsmAutoPromoteFifoSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CapacityWaitlistFsm.auto_promote_fifo");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeCapacityWaitlistFsmTtlClaimWindowSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CapacityWaitlistFsm.ttl_claim_window");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeCapacityWaitlistFsmNoShowOverbookSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CapacityWaitlistFsm.no_show_overbook");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
