package com.eventsphere.domain.persistenceops;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class LockContentionPlanDomainService {

    public record LockContentionPlanPolicyRule(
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

    public record LockContentionPlanAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<LockContentionPlanPolicyRule> violations
    ) {}

    private final Map<String, LockContentionPlanPolicyRule> policyCatalog = new LinkedHashMap<>();

    public LockContentionPlanDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<LockContentionPlanPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public LockContentionPlanAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<LockContentionPlanPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new LockContentionPlanAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<LockContentionPlanPolicyRule> loadStageAlphaPolicies() {
        List<LockContentionPlanPolicyRule> entries = new ArrayList<>(22);
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_pessimistic_write_001",
            "pessimistic_write_techsymposium",
            "INDEX_COVERED_LOCKCONTENTIONPLAN",
            "RoboticsSociety_LockContentionPlan",
            44,
            2,
            1.15,
            96.0,
            "LockContentionPlan_TechSymposium_pessimistic_write_Evt001"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_nowait_fast_fail_002",
            "nowait_fast_fail_culturalfest",
            "WS_FANOUT_SHARD_LOCKCONTENTIONPLAN",
            "DataScienceClub_LockContentionPlan",
            73,
            3,
            1.3,
            92.6,
            "LockContentionPlan_CulturalFest_nowait_fast_fail_Evt002"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_lock_order_canon_003",
            "lock_order_canon_sportsleague",
            "BATCH_ASYNC_JOB_LOCKCONTENTIONPLAN",
            "AthleticsCouncil_LockContentionPlan",
            132,
            4,
            1.45,
            88.8,
            "LockContentionPlan_SportsLeague_lock_order_canon_Evt003"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_tx_duration_cap_004",
            "tx_duration_cap_researchcolloquium",
            "SANDBOX_WEBHOOK_LOCKCONTENTIONPLAN",
            "FinTechForum_LockContentionPlan",
            196,
            5,
            1.6,
            84.8,
            "LockContentionPlan_ResearchColloquium_tx_duration_cap_Evt004"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_deadlock_retry_3x_005",
            "deadlock_retry_3x_opensourceday",
            "PDF_RENDER_POOL_LOCKCONTENTIONPLAN",
            "EntrepreneurCell_LockContentionPlan",
            260,
            1,
            1.75,
            79.8,
            "LockContentionPlan_OpenSourceDay_deadlock_retry_3x_Evt005"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_pessimistic_write_006",
            "pessimistic_write_keynoteplenary",
            "TX_PESSIMISTIC_LOCKCONTENTIONPLAN",
            "RoboticsSociety_LockContentionPlan",
            49,
            2,
            1.9,
            97.0,
            "LockContentionPlan_KeynotePlenary_pessimistic_write_Evt006"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_nowait_fast_fail_007",
            "nowait_fast_fail_paneldebate",
            "INDEX_COVERED_LOCKCONTENTIONPLAN",
            "DataScienceClub_LockContentionPlan",
            68,
            3,
            2.05,
            96.0,
            "LockContentionPlan_PanelDebate_nowait_fast_fail_Evt007"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_lock_order_canon_008",
            "lock_order_canon_campushackathon",
            "WS_FANOUT_SHARD_LOCKCONTENTIONPLAN",
            "AthleticsCouncil_LockContentionPlan",
            97,
            4,
            1.0,
            92.6,
            "LockContentionPlan_CampusHackathon_lock_order_canon_Evt008"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_tx_duration_cap_009",
            "tx_duration_cap_workshoplab",
            "BATCH_ASYNC_JOB_LOCKCONTENTIONPLAN",
            "FinTechForum_LockContentionPlan",
            156,
            5,
            1.15,
            88.8,
            "LockContentionPlan_WorkshopLab_tx_duration_cap_Evt009"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_deadlock_retry_3x_010",
            "deadlock_retry_3x_careerexpo",
            "SANDBOX_WEBHOOK_LOCKCONTENTIONPLAN",
            "EntrepreneurCell_LockContentionPlan",
            220,
            1,
            1.3,
            84.8,
            "LockContentionPlan_CareerExpo_deadlock_retry_3x_Evt010"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_pessimistic_write_011",
            "pessimistic_write_alumnisummit",
            "PDF_RENDER_POOL_LOCKCONTENTIONPLAN",
            "RoboticsSociety_LockContentionPlan",
            284,
            2,
            1.45,
            79.8,
            "LockContentionPlan_AlumniSummit_pessimistic_write_Evt011"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_nowait_fast_fail_012",
            "nowait_fast_fail_founderpitch",
            "TX_PESSIMISTIC_LOCKCONTENTIONPLAN",
            "DataScienceClub_LockContentionPlan",
            73,
            3,
            1.6,
            97.0,
            "LockContentionPlan_FounderPitch_nowait_fast_fail_Evt012"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_lock_order_canon_013",
            "lock_order_canon_volunteerdrive",
            "INDEX_COVERED_LOCKCONTENTIONPLAN",
            "AthleticsCouncil_LockContentionPlan",
            92,
            4,
            1.75,
            96.0,
            "LockContentionPlan_VolunteerDrive_lock_order_canon_Evt013"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_tx_duration_cap_014",
            "tx_duration_cap_cluborientation",
            "WS_FANOUT_SHARD_LOCKCONTENTIONPLAN",
            "FinTechForum_LockContentionPlan",
            121,
            5,
            1.9,
            92.6,
            "LockContentionPlan_ClubOrientation_tx_duration_cap_Evt014"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_deadlock_retry_3x_015",
            "deadlock_retry_3x_certificationexam",
            "BATCH_ASYNC_JOB_LOCKCONTENTIONPLAN",
            "EntrepreneurCell_LockContentionPlan",
            180,
            1,
            2.05,
            88.8,
            "LockContentionPlan_CertificationExam_deadlock_retry_3x_Evt015"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_pessimistic_write_016",
            "pessimistic_write_techsymposium",
            "SANDBOX_WEBHOOK_LOCKCONTENTIONPLAN",
            "RoboticsSociety_LockContentionPlan",
            244,
            2,
            1.0,
            84.8,
            "LockContentionPlan_TechSymposium_pessimistic_write_Evt016"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_nowait_fast_fail_017",
            "nowait_fast_fail_culturalfest",
            "PDF_RENDER_POOL_LOCKCONTENTIONPLAN",
            "DataScienceClub_LockContentionPlan",
            308,
            3,
            1.15,
            79.8,
            "LockContentionPlan_CulturalFest_nowait_fast_fail_Evt017"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_lock_order_canon_018",
            "lock_order_canon_sportsleague",
            "TX_PESSIMISTIC_LOCKCONTENTIONPLAN",
            "AthleticsCouncil_LockContentionPlan",
            97,
            4,
            1.3,
            97.0,
            "LockContentionPlan_SportsLeague_lock_order_canon_Evt018"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_tx_duration_cap_019",
            "tx_duration_cap_researchcolloquium",
            "INDEX_COVERED_LOCKCONTENTIONPLAN",
            "FinTechForum_LockContentionPlan",
            116,
            5,
            1.45,
            96.0,
            "LockContentionPlan_ResearchColloquium_tx_duration_cap_Evt019"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_deadlock_retry_3x_020",
            "deadlock_retry_3x_opensourceday",
            "WS_FANOUT_SHARD_LOCKCONTENTIONPLAN",
            "EntrepreneurCell_LockContentionPlan",
            145,
            1,
            1.6,
            92.6,
            "LockContentionPlan_OpenSourceDay_deadlock_retry_3x_Evt020"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_pessimistic_write_021",
            "pessimistic_write_keynoteplenary",
            "BATCH_ASYNC_JOB_LOCKCONTENTIONPLAN",
            "RoboticsSociety_LockContentionPlan",
            120,
            2,
            1.75,
            88.8,
            "LockContentionPlan_KeynotePlenary_pessimistic_write_Evt021"
        ));
        return entries;
    }

    private static List<LockContentionPlanPolicyRule> loadStageBetaPolicies() {
        List<LockContentionPlanPolicyRule> entries = new ArrayList<>(22);
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_nowait_fast_fail_022",
            "nowait_fast_fail_researchcolloquium",
            "PDF_RENDER_POOL_LOCKCONTENTIONPLAN",
            "DesignCollective_LockContentionPlan",
            244,
            3,
            1.9,
            81.0,
            "LockContentionPlan_ResearchColloquium_nowait_fast_fail_Evt022"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_lock_order_canon_023",
            "lock_order_canon_opensourceday",
            "TX_PESSIMISTIC_LOCKCONTENTIONPLAN",
            "CloudNativeChapter_LockContentionPlan",
            33,
            4,
            2.05,
            93.5,
            "LockContentionPlan_OpenSourceDay_lock_order_canon_Evt023"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_tx_duration_cap_024",
            "tx_duration_cap_keynoteplenary",
            "INDEX_COVERED_LOCKCONTENTIONPLAN",
            "EngineeringGuild_LockContentionPlan",
            52,
            5,
            1.0,
            97.0,
            "LockContentionPlan_KeynotePlenary_tx_duration_cap_Evt024"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_deadlock_retry_3x_025",
            "deadlock_retry_3x_paneldebate",
            "WS_FANOUT_SHARD_LOCKCONTENTIONPLAN",
            "CyberDefenseLab_LockContentionPlan",
            81,
            1,
            1.15,
            93.8,
            "LockContentionPlan_PanelDebate_deadlock_retry_3x_Evt025"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_pessimistic_write_026",
            "pessimistic_write_campushackathon",
            "BATCH_ASYNC_JOB_LOCKCONTENTIONPLAN",
            "DebateUnion_LockContentionPlan",
            140,
            2,
            1.3,
            90.0,
            "LockContentionPlan_CampusHackathon_pessimistic_write_Evt026"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_nowait_fast_fail_027",
            "nowait_fast_fail_workshoplab",
            "SANDBOX_WEBHOOK_LOCKCONTENTIONPLAN",
            "DesignCollective_LockContentionPlan",
            204,
            3,
            1.45,
            86.0,
            "LockContentionPlan_WorkshopLab_nowait_fast_fail_Evt027"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_lock_order_canon_028",
            "lock_order_canon_careerexpo",
            "PDF_RENDER_POOL_LOCKCONTENTIONPLAN",
            "CloudNativeChapter_LockContentionPlan",
            268,
            4,
            1.6,
            81.0,
            "LockContentionPlan_CareerExpo_lock_order_canon_Evt028"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_tx_duration_cap_029",
            "tx_duration_cap_alumnisummit",
            "TX_PESSIMISTIC_LOCKCONTENTIONPLAN",
            "EngineeringGuild_LockContentionPlan",
            57,
            5,
            1.75,
            93.5,
            "LockContentionPlan_AlumniSummit_tx_duration_cap_Evt029"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_deadlock_retry_3x_030",
            "deadlock_retry_3x_founderpitch",
            "INDEX_COVERED_LOCKCONTENTIONPLAN",
            "CyberDefenseLab_LockContentionPlan",
            76,
            1,
            1.9,
            97.0,
            "LockContentionPlan_FounderPitch_deadlock_retry_3x_Evt030"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_pessimistic_write_031",
            "pessimistic_write_volunteerdrive",
            "WS_FANOUT_SHARD_LOCKCONTENTIONPLAN",
            "DebateUnion_LockContentionPlan",
            105,
            2,
            2.05,
            93.8,
            "LockContentionPlan_VolunteerDrive_pessimistic_write_Evt031"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_nowait_fast_fail_032",
            "nowait_fast_fail_cluborientation",
            "BATCH_ASYNC_JOB_LOCKCONTENTIONPLAN",
            "DesignCollective_LockContentionPlan",
            164,
            3,
            1.0,
            90.0,
            "LockContentionPlan_ClubOrientation_nowait_fast_fail_Evt032"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_lock_order_canon_033",
            "lock_order_canon_certificationexam",
            "SANDBOX_WEBHOOK_LOCKCONTENTIONPLAN",
            "CloudNativeChapter_LockContentionPlan",
            228,
            4,
            1.15,
            86.0,
            "LockContentionPlan_CertificationExam_lock_order_canon_Evt033"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_tx_duration_cap_034",
            "tx_duration_cap_techsymposium",
            "PDF_RENDER_POOL_LOCKCONTENTIONPLAN",
            "EngineeringGuild_LockContentionPlan",
            292,
            5,
            1.3,
            81.0,
            "LockContentionPlan_TechSymposium_tx_duration_cap_Evt034"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_deadlock_retry_3x_035",
            "deadlock_retry_3x_culturalfest",
            "TX_PESSIMISTIC_LOCKCONTENTIONPLAN",
            "CyberDefenseLab_LockContentionPlan",
            81,
            1,
            1.45,
            93.5,
            "LockContentionPlan_CulturalFest_deadlock_retry_3x_Evt035"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_pessimistic_write_036",
            "pessimistic_write_sportsleague",
            "INDEX_COVERED_LOCKCONTENTIONPLAN",
            "DebateUnion_LockContentionPlan",
            100,
            2,
            1.6,
            97.0,
            "LockContentionPlan_SportsLeague_pessimistic_write_Evt036"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_nowait_fast_fail_037",
            "nowait_fast_fail_researchcolloquium",
            "WS_FANOUT_SHARD_LOCKCONTENTIONPLAN",
            "DesignCollective_LockContentionPlan",
            129,
            3,
            1.75,
            93.8,
            "LockContentionPlan_ResearchColloquium_nowait_fast_fail_Evt037"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_lock_order_canon_038",
            "lock_order_canon_opensourceday",
            "BATCH_ASYNC_JOB_LOCKCONTENTIONPLAN",
            "CloudNativeChapter_LockContentionPlan",
            188,
            4,
            1.9,
            90.0,
            "LockContentionPlan_OpenSourceDay_lock_order_canon_Evt038"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_tx_duration_cap_039",
            "tx_duration_cap_keynoteplenary",
            "SANDBOX_WEBHOOK_LOCKCONTENTIONPLAN",
            "EngineeringGuild_LockContentionPlan",
            252,
            5,
            2.05,
            86.0,
            "LockContentionPlan_KeynotePlenary_tx_duration_cap_Evt039"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_deadlock_retry_3x_040",
            "deadlock_retry_3x_paneldebate",
            "PDF_RENDER_POOL_LOCKCONTENTIONPLAN",
            "CyberDefenseLab_LockContentionPlan",
            316,
            1,
            1.0,
            81.0,
            "LockContentionPlan_PanelDebate_deadlock_retry_3x_Evt040"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_pessimistic_write_041",
            "pessimistic_write_campushackathon",
            "TX_PESSIMISTIC_LOCKCONTENTIONPLAN",
            "DebateUnion_LockContentionPlan",
            105,
            2,
            1.15,
            93.5,
            "LockContentionPlan_CampusHackathon_pessimistic_write_Evt041"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_nowait_fast_fail_042",
            "nowait_fast_fail_workshoplab",
            "INDEX_COVERED_LOCKCONTENTIONPLAN",
            "DesignCollective_LockContentionPlan",
            40,
            3,
            1.3,
            97.0,
            "LockContentionPlan_WorkshopLab_nowait_fast_fail_Evt042"
        ));
        return entries;
    }

    private static List<LockContentionPlanPolicyRule> loadStageGammaPolicies() {
        List<LockContentionPlanPolicyRule> entries = new ArrayList<>(22);
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_lock_order_canon_043",
            "lock_order_canon_paneldebate",
            "BATCH_ASYNC_JOB_LOCKCONTENTIONPLAN",
            "FinTechForum_LockContentionPlan",
            124,
            4,
            1.45,
            91.2,
            "LockContentionPlan_PanelDebate_lock_order_canon_Evt043"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_tx_duration_cap_044",
            "tx_duration_cap_campushackathon",
            "SANDBOX_WEBHOOK_LOCKCONTENTIONPLAN",
            "EntrepreneurCell_LockContentionPlan",
            188,
            5,
            1.6,
            87.2,
            "LockContentionPlan_CampusHackathon_tx_duration_cap_Evt044"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_deadlock_retry_3x_045",
            "deadlock_retry_3x_workshoplab",
            "PDF_RENDER_POOL_LOCKCONTENTIONPLAN",
            "RoboticsSociety_LockContentionPlan",
            252,
            1,
            1.75,
            82.2,
            "LockContentionPlan_WorkshopLab_deadlock_retry_3x_Evt045"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_pessimistic_write_046",
            "pessimistic_write_careerexpo",
            "TX_PESSIMISTIC_LOCKCONTENTIONPLAN",
            "DataScienceClub_LockContentionPlan",
            41,
            2,
            1.9,
            94.7,
            "LockContentionPlan_CareerExpo_pessimistic_write_Evt046"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_nowait_fast_fail_047",
            "nowait_fast_fail_alumnisummit",
            "INDEX_COVERED_LOCKCONTENTIONPLAN",
            "AthleticsCouncil_LockContentionPlan",
            60,
            3,
            2.05,
            91.2,
            "LockContentionPlan_AlumniSummit_nowait_fast_fail_Evt047"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_lock_order_canon_048",
            "lock_order_canon_founderpitch",
            "WS_FANOUT_SHARD_LOCKCONTENTIONPLAN",
            "FinTechForum_LockContentionPlan",
            89,
            4,
            1.0,
            95.0,
            "LockContentionPlan_FounderPitch_lock_order_canon_Evt048"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_tx_duration_cap_049",
            "tx_duration_cap_volunteerdrive",
            "BATCH_ASYNC_JOB_LOCKCONTENTIONPLAN",
            "EntrepreneurCell_LockContentionPlan",
            148,
            5,
            1.15,
            91.2,
            "LockContentionPlan_VolunteerDrive_tx_duration_cap_Evt049"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_deadlock_retry_3x_050",
            "deadlock_retry_3x_cluborientation",
            "SANDBOX_WEBHOOK_LOCKCONTENTIONPLAN",
            "RoboticsSociety_LockContentionPlan",
            212,
            1,
            1.3,
            87.2,
            "LockContentionPlan_ClubOrientation_deadlock_retry_3x_Evt050"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_pessimistic_write_051",
            "pessimistic_write_certificationexam",
            "PDF_RENDER_POOL_LOCKCONTENTIONPLAN",
            "DataScienceClub_LockContentionPlan",
            276,
            2,
            1.45,
            82.2,
            "LockContentionPlan_CertificationExam_pessimistic_write_Evt051"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_nowait_fast_fail_052",
            "nowait_fast_fail_techsymposium",
            "TX_PESSIMISTIC_LOCKCONTENTIONPLAN",
            "AthleticsCouncil_LockContentionPlan",
            65,
            3,
            1.6,
            94.7,
            "LockContentionPlan_TechSymposium_nowait_fast_fail_Evt052"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_lock_order_canon_053",
            "lock_order_canon_culturalfest",
            "INDEX_COVERED_LOCKCONTENTIONPLAN",
            "FinTechForum_LockContentionPlan",
            84,
            4,
            1.75,
            91.2,
            "LockContentionPlan_CulturalFest_lock_order_canon_Evt053"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_tx_duration_cap_054",
            "tx_duration_cap_sportsleague",
            "WS_FANOUT_SHARD_LOCKCONTENTIONPLAN",
            "EntrepreneurCell_LockContentionPlan",
            113,
            5,
            1.9,
            95.0,
            "LockContentionPlan_SportsLeague_tx_duration_cap_Evt054"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_deadlock_retry_3x_055",
            "deadlock_retry_3x_researchcolloquium",
            "BATCH_ASYNC_JOB_LOCKCONTENTIONPLAN",
            "RoboticsSociety_LockContentionPlan",
            172,
            1,
            2.05,
            91.2,
            "LockContentionPlan_ResearchColloquium_deadlock_retry_3x_Evt055"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_pessimistic_write_056",
            "pessimistic_write_opensourceday",
            "SANDBOX_WEBHOOK_LOCKCONTENTIONPLAN",
            "DataScienceClub_LockContentionPlan",
            236,
            2,
            1.0,
            87.2,
            "LockContentionPlan_OpenSourceDay_pessimistic_write_Evt056"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_nowait_fast_fail_057",
            "nowait_fast_fail_keynoteplenary",
            "PDF_RENDER_POOL_LOCKCONTENTIONPLAN",
            "AthleticsCouncil_LockContentionPlan",
            300,
            3,
            1.15,
            82.2,
            "LockContentionPlan_KeynotePlenary_nowait_fast_fail_Evt057"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_lock_order_canon_058",
            "lock_order_canon_paneldebate",
            "TX_PESSIMISTIC_LOCKCONTENTIONPLAN",
            "FinTechForum_LockContentionPlan",
            89,
            4,
            1.3,
            94.7,
            "LockContentionPlan_PanelDebate_lock_order_canon_Evt058"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_tx_duration_cap_059",
            "tx_duration_cap_campushackathon",
            "INDEX_COVERED_LOCKCONTENTIONPLAN",
            "EntrepreneurCell_LockContentionPlan",
            108,
            5,
            1.45,
            91.2,
            "LockContentionPlan_CampusHackathon_tx_duration_cap_Evt059"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_deadlock_retry_3x_060",
            "deadlock_retry_3x_workshoplab",
            "WS_FANOUT_SHARD_LOCKCONTENTIONPLAN",
            "RoboticsSociety_LockContentionPlan",
            137,
            1,
            1.6,
            95.0,
            "LockContentionPlan_WorkshopLab_deadlock_retry_3x_Evt060"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_pessimistic_write_061",
            "pessimistic_write_careerexpo",
            "BATCH_ASYNC_JOB_LOCKCONTENTIONPLAN",
            "DataScienceClub_LockContentionPlan",
            196,
            2,
            1.75,
            91.2,
            "LockContentionPlan_CareerExpo_pessimistic_write_Evt061"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_nowait_fast_fail_062",
            "nowait_fast_fail_alumnisummit",
            "SANDBOX_WEBHOOK_LOCKCONTENTIONPLAN",
            "AthleticsCouncil_LockContentionPlan",
            260,
            3,
            1.9,
            87.2,
            "LockContentionPlan_AlumniSummit_nowait_fast_fail_Evt062"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_lock_order_canon_063",
            "lock_order_canon_founderpitch",
            "PDF_RENDER_POOL_LOCKCONTENTIONPLAN",
            "FinTechForum_LockContentionPlan",
            240,
            4,
            2.05,
            82.2,
            "LockContentionPlan_FounderPitch_lock_order_canon_Evt063"
        ));
        return entries;
    }

    private static List<LockContentionPlanPolicyRule> loadStageDeltaPolicies() {
        List<LockContentionPlanPolicyRule> entries = new ArrayList<>(22);
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_tx_duration_cap_064",
            "tx_duration_cap_careerexpo",
            "INDEX_COVERED_LOCKCONTENTIONPLAN",
            "CyberDefenseLab_LockContentionPlan",
            44,
            5,
            1.0,
            92.4,
            "LockContentionPlan_CareerExpo_tx_duration_cap_Evt064"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_deadlock_retry_3x_065",
            "deadlock_retry_3x_alumnisummit",
            "WS_FANOUT_SHARD_LOCKCONTENTIONPLAN",
            "DebateUnion_LockContentionPlan",
            73,
            1,
            1.15,
            89.0,
            "LockContentionPlan_AlumniSummit_deadlock_retry_3x_Evt065"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_pessimistic_write_066",
            "pessimistic_write_founderpitch",
            "BATCH_ASYNC_JOB_LOCKCONTENTIONPLAN",
            "DesignCollective_LockContentionPlan",
            132,
            2,
            1.3,
            92.4,
            "LockContentionPlan_FounderPitch_pessimistic_write_Evt066"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_nowait_fast_fail_067",
            "nowait_fast_fail_volunteerdrive",
            "SANDBOX_WEBHOOK_LOCKCONTENTIONPLAN",
            "CloudNativeChapter_LockContentionPlan",
            196,
            3,
            1.45,
            88.4,
            "LockContentionPlan_VolunteerDrive_nowait_fast_fail_Evt067"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_lock_order_canon_068",
            "lock_order_canon_cluborientation",
            "PDF_RENDER_POOL_LOCKCONTENTIONPLAN",
            "EngineeringGuild_LockContentionPlan",
            260,
            4,
            1.6,
            83.4,
            "LockContentionPlan_ClubOrientation_lock_order_canon_Evt068"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_tx_duration_cap_069",
            "tx_duration_cap_certificationexam",
            "TX_PESSIMISTIC_LOCKCONTENTIONPLAN",
            "CyberDefenseLab_LockContentionPlan",
            49,
            5,
            1.75,
            95.9,
            "LockContentionPlan_CertificationExam_tx_duration_cap_Evt069"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_deadlock_retry_3x_070",
            "deadlock_retry_3x_techsymposium",
            "INDEX_COVERED_LOCKCONTENTIONPLAN",
            "DebateUnion_LockContentionPlan",
            68,
            1,
            1.9,
            92.4,
            "LockContentionPlan_TechSymposium_deadlock_retry_3x_Evt070"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_pessimistic_write_071",
            "pessimistic_write_culturalfest",
            "WS_FANOUT_SHARD_LOCKCONTENTIONPLAN",
            "DesignCollective_LockContentionPlan",
            97,
            2,
            2.05,
            89.0,
            "LockContentionPlan_CulturalFest_pessimistic_write_Evt071"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_nowait_fast_fail_072",
            "nowait_fast_fail_sportsleague",
            "BATCH_ASYNC_JOB_LOCKCONTENTIONPLAN",
            "CloudNativeChapter_LockContentionPlan",
            156,
            3,
            1.0,
            92.4,
            "LockContentionPlan_SportsLeague_nowait_fast_fail_Evt072"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_lock_order_canon_073",
            "lock_order_canon_researchcolloquium",
            "SANDBOX_WEBHOOK_LOCKCONTENTIONPLAN",
            "EngineeringGuild_LockContentionPlan",
            220,
            4,
            1.15,
            88.4,
            "LockContentionPlan_ResearchColloquium_lock_order_canon_Evt073"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_tx_duration_cap_074",
            "tx_duration_cap_opensourceday",
            "PDF_RENDER_POOL_LOCKCONTENTIONPLAN",
            "CyberDefenseLab_LockContentionPlan",
            284,
            5,
            1.3,
            83.4,
            "LockContentionPlan_OpenSourceDay_tx_duration_cap_Evt074"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_deadlock_retry_3x_075",
            "deadlock_retry_3x_keynoteplenary",
            "TX_PESSIMISTIC_LOCKCONTENTIONPLAN",
            "DebateUnion_LockContentionPlan",
            73,
            1,
            1.45,
            95.9,
            "LockContentionPlan_KeynotePlenary_deadlock_retry_3x_Evt075"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_pessimistic_write_076",
            "pessimistic_write_paneldebate",
            "INDEX_COVERED_LOCKCONTENTIONPLAN",
            "DesignCollective_LockContentionPlan",
            92,
            2,
            1.6,
            92.4,
            "LockContentionPlan_PanelDebate_pessimistic_write_Evt076"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_nowait_fast_fail_077",
            "nowait_fast_fail_campushackathon",
            "WS_FANOUT_SHARD_LOCKCONTENTIONPLAN",
            "CloudNativeChapter_LockContentionPlan",
            121,
            3,
            1.75,
            89.0,
            "LockContentionPlan_CampusHackathon_nowait_fast_fail_Evt077"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_lock_order_canon_078",
            "lock_order_canon_workshoplab",
            "BATCH_ASYNC_JOB_LOCKCONTENTIONPLAN",
            "EngineeringGuild_LockContentionPlan",
            180,
            4,
            1.9,
            92.4,
            "LockContentionPlan_WorkshopLab_lock_order_canon_Evt078"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_tx_duration_cap_079",
            "tx_duration_cap_careerexpo",
            "SANDBOX_WEBHOOK_LOCKCONTENTIONPLAN",
            "CyberDefenseLab_LockContentionPlan",
            244,
            5,
            2.05,
            88.4,
            "LockContentionPlan_CareerExpo_tx_duration_cap_Evt079"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_deadlock_retry_3x_080",
            "deadlock_retry_3x_alumnisummit",
            "PDF_RENDER_POOL_LOCKCONTENTIONPLAN",
            "DebateUnion_LockContentionPlan",
            308,
            1,
            1.0,
            83.4,
            "LockContentionPlan_AlumniSummit_deadlock_retry_3x_Evt080"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_pessimistic_write_081",
            "pessimistic_write_founderpitch",
            "TX_PESSIMISTIC_LOCKCONTENTIONPLAN",
            "DesignCollective_LockContentionPlan",
            97,
            2,
            1.15,
            95.9,
            "LockContentionPlan_FounderPitch_pessimistic_write_Evt081"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_nowait_fast_fail_082",
            "nowait_fast_fail_volunteerdrive",
            "INDEX_COVERED_LOCKCONTENTIONPLAN",
            "CloudNativeChapter_LockContentionPlan",
            116,
            3,
            1.3,
            92.4,
            "LockContentionPlan_VolunteerDrive_nowait_fast_fail_Evt082"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_lock_order_canon_083",
            "lock_order_canon_cluborientation",
            "WS_FANOUT_SHARD_LOCKCONTENTIONPLAN",
            "EngineeringGuild_LockContentionPlan",
            145,
            4,
            1.45,
            89.0,
            "LockContentionPlan_ClubOrientation_lock_order_canon_Evt083"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_tx_duration_cap_084",
            "tx_duration_cap_certificationexam",
            "BATCH_ASYNC_JOB_LOCKCONTENTIONPLAN",
            "CyberDefenseLab_LockContentionPlan",
            120,
            5,
            1.6,
            92.4,
            "LockContentionPlan_CertificationExam_tx_duration_cap_Evt084"
        ));
        return entries;
    }

    private static List<LockContentionPlanPolicyRule> loadStageEpsilonPolicies() {
        List<LockContentionPlanPolicyRule> entries = new ArrayList<>(22);
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_deadlock_retry_3x_085",
            "deadlock_retry_3x_volunteerdrive",
            "PDF_RENDER_POOL_LOCKCONTENTIONPLAN",
            "DataScienceClub_LockContentionPlan",
            244,
            1,
            1.75,
            84.6,
            "LockContentionPlan_VolunteerDrive_deadlock_retry_3x_Evt085"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_pessimistic_write_086",
            "pessimistic_write_cluborientation",
            "TX_PESSIMISTIC_LOCKCONTENTIONPLAN",
            "AthleticsCouncil_LockContentionPlan",
            33,
            2,
            1.9,
            97.0,
            "LockContentionPlan_ClubOrientation_pessimistic_write_Evt086"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_nowait_fast_fail_087",
            "nowait_fast_fail_certificationexam",
            "INDEX_COVERED_LOCKCONTENTIONPLAN",
            "FinTechForum_LockContentionPlan",
            52,
            3,
            2.05,
            93.6,
            "LockContentionPlan_CertificationExam_nowait_fast_fail_Evt087"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_lock_order_canon_088",
            "lock_order_canon_techsymposium",
            "WS_FANOUT_SHARD_LOCKCONTENTIONPLAN",
            "EntrepreneurCell_LockContentionPlan",
            81,
            4,
            1.0,
            90.2,
            "LockContentionPlan_TechSymposium_lock_order_canon_Evt088"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_tx_duration_cap_089",
            "tx_duration_cap_culturalfest",
            "BATCH_ASYNC_JOB_LOCKCONTENTIONPLAN",
            "RoboticsSociety_LockContentionPlan",
            140,
            5,
            1.15,
            86.4,
            "LockContentionPlan_CulturalFest_tx_duration_cap_Evt089"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_deadlock_retry_3x_090",
            "deadlock_retry_3x_sportsleague",
            "SANDBOX_WEBHOOK_LOCKCONTENTIONPLAN",
            "DataScienceClub_LockContentionPlan",
            204,
            1,
            1.3,
            89.6,
            "LockContentionPlan_SportsLeague_deadlock_retry_3x_Evt090"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_pessimistic_write_091",
            "pessimistic_write_researchcolloquium",
            "PDF_RENDER_POOL_LOCKCONTENTIONPLAN",
            "AthleticsCouncil_LockContentionPlan",
            268,
            2,
            1.45,
            84.6,
            "LockContentionPlan_ResearchColloquium_pessimistic_write_Evt091"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_nowait_fast_fail_092",
            "nowait_fast_fail_opensourceday",
            "TX_PESSIMISTIC_LOCKCONTENTIONPLAN",
            "FinTechForum_LockContentionPlan",
            57,
            3,
            1.6,
            97.0,
            "LockContentionPlan_OpenSourceDay_nowait_fast_fail_Evt092"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_lock_order_canon_093",
            "lock_order_canon_keynoteplenary",
            "INDEX_COVERED_LOCKCONTENTIONPLAN",
            "EntrepreneurCell_LockContentionPlan",
            76,
            4,
            1.75,
            93.6,
            "LockContentionPlan_KeynotePlenary_lock_order_canon_Evt093"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_tx_duration_cap_094",
            "tx_duration_cap_paneldebate",
            "WS_FANOUT_SHARD_LOCKCONTENTIONPLAN",
            "RoboticsSociety_LockContentionPlan",
            105,
            5,
            1.9,
            90.2,
            "LockContentionPlan_PanelDebate_tx_duration_cap_Evt094"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_deadlock_retry_3x_095",
            "deadlock_retry_3x_campushackathon",
            "BATCH_ASYNC_JOB_LOCKCONTENTIONPLAN",
            "DataScienceClub_LockContentionPlan",
            164,
            1,
            2.05,
            86.4,
            "LockContentionPlan_CampusHackathon_deadlock_retry_3x_Evt095"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_pessimistic_write_096",
            "pessimistic_write_workshoplab",
            "SANDBOX_WEBHOOK_LOCKCONTENTIONPLAN",
            "AthleticsCouncil_LockContentionPlan",
            228,
            2,
            1.0,
            89.6,
            "LockContentionPlan_WorkshopLab_pessimistic_write_Evt096"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_nowait_fast_fail_097",
            "nowait_fast_fail_careerexpo",
            "PDF_RENDER_POOL_LOCKCONTENTIONPLAN",
            "FinTechForum_LockContentionPlan",
            292,
            3,
            1.15,
            84.6,
            "LockContentionPlan_CareerExpo_nowait_fast_fail_Evt097"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_lock_order_canon_098",
            "lock_order_canon_alumnisummit",
            "TX_PESSIMISTIC_LOCKCONTENTIONPLAN",
            "EntrepreneurCell_LockContentionPlan",
            81,
            4,
            1.3,
            97.0,
            "LockContentionPlan_AlumniSummit_lock_order_canon_Evt098"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_tx_duration_cap_099",
            "tx_duration_cap_founderpitch",
            "INDEX_COVERED_LOCKCONTENTIONPLAN",
            "RoboticsSociety_LockContentionPlan",
            100,
            5,
            1.45,
            93.6,
            "LockContentionPlan_FounderPitch_tx_duration_cap_Evt099"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_deadlock_retry_3x_100",
            "deadlock_retry_3x_volunteerdrive",
            "WS_FANOUT_SHARD_LOCKCONTENTIONPLAN",
            "DataScienceClub_LockContentionPlan",
            129,
            1,
            1.6,
            90.2,
            "LockContentionPlan_VolunteerDrive_deadlock_retry_3x_Evt100"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_pessimistic_write_101",
            "pessimistic_write_cluborientation",
            "BATCH_ASYNC_JOB_LOCKCONTENTIONPLAN",
            "AthleticsCouncil_LockContentionPlan",
            188,
            2,
            1.75,
            86.4,
            "LockContentionPlan_ClubOrientation_pessimistic_write_Evt101"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_nowait_fast_fail_102",
            "nowait_fast_fail_certificationexam",
            "SANDBOX_WEBHOOK_LOCKCONTENTIONPLAN",
            "FinTechForum_LockContentionPlan",
            252,
            3,
            1.9,
            89.6,
            "LockContentionPlan_CertificationExam_nowait_fast_fail_Evt102"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_lock_order_canon_103",
            "lock_order_canon_techsymposium",
            "PDF_RENDER_POOL_LOCKCONTENTIONPLAN",
            "EntrepreneurCell_LockContentionPlan",
            316,
            4,
            2.05,
            84.6,
            "LockContentionPlan_TechSymposium_lock_order_canon_Evt103"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_tx_duration_cap_104",
            "tx_duration_cap_culturalfest",
            "TX_PESSIMISTIC_LOCKCONTENTIONPLAN",
            "RoboticsSociety_LockContentionPlan",
            105,
            5,
            1.0,
            97.0,
            "LockContentionPlan_CulturalFest_tx_duration_cap_Evt104"
        ));
        entries.add(new LockContentionPlanPolicyRule(
            "es_lock_contention_plan_deadlock_retry_3x_105",
            "deadlock_retry_3x_sportsleague",
            "INDEX_COVERED_LOCKCONTENTIONPLAN",
            "DataScienceClub_LockContentionPlan",
            40,
            1,
            1.15,
            93.6,
            "LockContentionPlan_SportsLeague_deadlock_retry_3x_Evt105"
        ));
        return entries;
    }

    public double computeLockContentionPlanPessimisticWriteSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for LockContentionPlan.pessimistic_write");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeLockContentionPlanNowaitFastFailSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for LockContentionPlan.nowait_fast_fail");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeLockContentionPlanLockOrderCanonSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for LockContentionPlan.lock_order_canon");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeLockContentionPlanTxDurationCapSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for LockContentionPlan.tx_duration_cap");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeLockContentionPlanDeadlockRetry3xSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for LockContentionPlan.deadlock_retry_3x");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
