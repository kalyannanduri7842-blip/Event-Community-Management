package com.eventsphere.domain.ticketinginventory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class OptimisticSeatLockDomainService {

    public record OptimisticSeatLockPolicyRule(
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

    public record OptimisticSeatLockAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<OptimisticSeatLockPolicyRule> violations
    ) {}

    private final Map<String, OptimisticSeatLockPolicyRule> policyCatalog = new LinkedHashMap<>();

    public OptimisticSeatLockDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<OptimisticSeatLockPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public OptimisticSeatLockAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<OptimisticSeatLockPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new OptimisticSeatLockAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<OptimisticSeatLockPolicyRule> loadStageAlphaPolicies() {
        List<OptimisticSeatLockPolicyRule> entries = new ArrayList<>(22);
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_version_cas_retry_001",
            "version_cas_retry_techsymposium",
            "INDEX_COVERED_OPTIMISTICSEATLOCK",
            "RoboticsSociety_OptimisticSeatLock",
            44,
            2,
            1.15,
            96.0,
            "OptimisticSeatLock_TechSymposium_version_cas_retry_Evt001"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_cart_hold_ttl_10m_002",
            "cart_hold_ttl_10m_culturalfest",
            "WS_FANOUT_SHARD_OPTIMISTICSEATLOCK",
            "DataScienceClub_OptimisticSeatLock",
            73,
            3,
            1.3,
            92.6,
            "OptimisticSeatLock_CulturalFest_cart_hold_ttl_10m_Evt002"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_oversell_zero_guard_003",
            "oversell_zero_guard_sportsleague",
            "BATCH_ASYNC_JOB_OPTIMISTICSEATLOCK",
            "AthleticsCouncil_OptimisticSeatLock",
            132,
            4,
            1.45,
            88.8,
            "OptimisticSeatLock_SportsLeague_oversell_zero_guard_Evt003"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_batch_row_lock_004",
            "batch_row_lock_researchcolloquium",
            "SANDBOX_WEBHOOK_OPTIMISTICSEATLOCK",
            "FinTechForum_OptimisticSeatLock",
            196,
            5,
            1.6,
            84.8,
            "OptimisticSeatLock_ResearchColloquium_batch_row_lock_Evt004"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_deadlock_backoff_005",
            "deadlock_backoff_opensourceday",
            "PDF_RENDER_POOL_OPTIMISTICSEATLOCK",
            "EntrepreneurCell_OptimisticSeatLock",
            260,
            1,
            1.75,
            79.8,
            "OptimisticSeatLock_OpenSourceDay_deadlock_backoff_Evt005"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_version_cas_retry_006",
            "version_cas_retry_keynoteplenary",
            "TX_PESSIMISTIC_OPTIMISTICSEATLOCK",
            "RoboticsSociety_OptimisticSeatLock",
            49,
            2,
            1.9,
            97.0,
            "OptimisticSeatLock_KeynotePlenary_version_cas_retry_Evt006"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_cart_hold_ttl_10m_007",
            "cart_hold_ttl_10m_paneldebate",
            "INDEX_COVERED_OPTIMISTICSEATLOCK",
            "DataScienceClub_OptimisticSeatLock",
            68,
            3,
            2.05,
            96.0,
            "OptimisticSeatLock_PanelDebate_cart_hold_ttl_10m_Evt007"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_oversell_zero_guard_008",
            "oversell_zero_guard_campushackathon",
            "WS_FANOUT_SHARD_OPTIMISTICSEATLOCK",
            "AthleticsCouncil_OptimisticSeatLock",
            97,
            4,
            1.0,
            92.6,
            "OptimisticSeatLock_CampusHackathon_oversell_zero_guard_Evt008"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_batch_row_lock_009",
            "batch_row_lock_workshoplab",
            "BATCH_ASYNC_JOB_OPTIMISTICSEATLOCK",
            "FinTechForum_OptimisticSeatLock",
            156,
            5,
            1.15,
            88.8,
            "OptimisticSeatLock_WorkshopLab_batch_row_lock_Evt009"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_deadlock_backoff_010",
            "deadlock_backoff_careerexpo",
            "SANDBOX_WEBHOOK_OPTIMISTICSEATLOCK",
            "EntrepreneurCell_OptimisticSeatLock",
            220,
            1,
            1.3,
            84.8,
            "OptimisticSeatLock_CareerExpo_deadlock_backoff_Evt010"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_version_cas_retry_011",
            "version_cas_retry_alumnisummit",
            "PDF_RENDER_POOL_OPTIMISTICSEATLOCK",
            "RoboticsSociety_OptimisticSeatLock",
            284,
            2,
            1.45,
            79.8,
            "OptimisticSeatLock_AlumniSummit_version_cas_retry_Evt011"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_cart_hold_ttl_10m_012",
            "cart_hold_ttl_10m_founderpitch",
            "TX_PESSIMISTIC_OPTIMISTICSEATLOCK",
            "DataScienceClub_OptimisticSeatLock",
            73,
            3,
            1.6,
            97.0,
            "OptimisticSeatLock_FounderPitch_cart_hold_ttl_10m_Evt012"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_oversell_zero_guard_013",
            "oversell_zero_guard_volunteerdrive",
            "INDEX_COVERED_OPTIMISTICSEATLOCK",
            "AthleticsCouncil_OptimisticSeatLock",
            92,
            4,
            1.75,
            96.0,
            "OptimisticSeatLock_VolunteerDrive_oversell_zero_guard_Evt013"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_batch_row_lock_014",
            "batch_row_lock_cluborientation",
            "WS_FANOUT_SHARD_OPTIMISTICSEATLOCK",
            "FinTechForum_OptimisticSeatLock",
            121,
            5,
            1.9,
            92.6,
            "OptimisticSeatLock_ClubOrientation_batch_row_lock_Evt014"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_deadlock_backoff_015",
            "deadlock_backoff_certificationexam",
            "BATCH_ASYNC_JOB_OPTIMISTICSEATLOCK",
            "EntrepreneurCell_OptimisticSeatLock",
            180,
            1,
            2.05,
            88.8,
            "OptimisticSeatLock_CertificationExam_deadlock_backoff_Evt015"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_version_cas_retry_016",
            "version_cas_retry_techsymposium",
            "SANDBOX_WEBHOOK_OPTIMISTICSEATLOCK",
            "RoboticsSociety_OptimisticSeatLock",
            244,
            2,
            1.0,
            84.8,
            "OptimisticSeatLock_TechSymposium_version_cas_retry_Evt016"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_cart_hold_ttl_10m_017",
            "cart_hold_ttl_10m_culturalfest",
            "PDF_RENDER_POOL_OPTIMISTICSEATLOCK",
            "DataScienceClub_OptimisticSeatLock",
            308,
            3,
            1.15,
            79.8,
            "OptimisticSeatLock_CulturalFest_cart_hold_ttl_10m_Evt017"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_oversell_zero_guard_018",
            "oversell_zero_guard_sportsleague",
            "TX_PESSIMISTIC_OPTIMISTICSEATLOCK",
            "AthleticsCouncil_OptimisticSeatLock",
            97,
            4,
            1.3,
            97.0,
            "OptimisticSeatLock_SportsLeague_oversell_zero_guard_Evt018"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_batch_row_lock_019",
            "batch_row_lock_researchcolloquium",
            "INDEX_COVERED_OPTIMISTICSEATLOCK",
            "FinTechForum_OptimisticSeatLock",
            116,
            5,
            1.45,
            96.0,
            "OptimisticSeatLock_ResearchColloquium_batch_row_lock_Evt019"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_deadlock_backoff_020",
            "deadlock_backoff_opensourceday",
            "WS_FANOUT_SHARD_OPTIMISTICSEATLOCK",
            "EntrepreneurCell_OptimisticSeatLock",
            145,
            1,
            1.6,
            92.6,
            "OptimisticSeatLock_OpenSourceDay_deadlock_backoff_Evt020"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_version_cas_retry_021",
            "version_cas_retry_keynoteplenary",
            "BATCH_ASYNC_JOB_OPTIMISTICSEATLOCK",
            "RoboticsSociety_OptimisticSeatLock",
            120,
            2,
            1.75,
            88.8,
            "OptimisticSeatLock_KeynotePlenary_version_cas_retry_Evt021"
        ));
        return entries;
    }

    private static List<OptimisticSeatLockPolicyRule> loadStageBetaPolicies() {
        List<OptimisticSeatLockPolicyRule> entries = new ArrayList<>(22);
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_cart_hold_ttl_10m_022",
            "cart_hold_ttl_10m_researchcolloquium",
            "PDF_RENDER_POOL_OPTIMISTICSEATLOCK",
            "DesignCollective_OptimisticSeatLock",
            244,
            3,
            1.9,
            81.0,
            "OptimisticSeatLock_ResearchColloquium_cart_hold_ttl_10m_Evt022"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_oversell_zero_guard_023",
            "oversell_zero_guard_opensourceday",
            "TX_PESSIMISTIC_OPTIMISTICSEATLOCK",
            "CloudNativeChapter_OptimisticSeatLock",
            33,
            4,
            2.05,
            93.5,
            "OptimisticSeatLock_OpenSourceDay_oversell_zero_guard_Evt023"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_batch_row_lock_024",
            "batch_row_lock_keynoteplenary",
            "INDEX_COVERED_OPTIMISTICSEATLOCK",
            "EngineeringGuild_OptimisticSeatLock",
            52,
            5,
            1.0,
            97.0,
            "OptimisticSeatLock_KeynotePlenary_batch_row_lock_Evt024"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_deadlock_backoff_025",
            "deadlock_backoff_paneldebate",
            "WS_FANOUT_SHARD_OPTIMISTICSEATLOCK",
            "CyberDefenseLab_OptimisticSeatLock",
            81,
            1,
            1.15,
            93.8,
            "OptimisticSeatLock_PanelDebate_deadlock_backoff_Evt025"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_version_cas_retry_026",
            "version_cas_retry_campushackathon",
            "BATCH_ASYNC_JOB_OPTIMISTICSEATLOCK",
            "DebateUnion_OptimisticSeatLock",
            140,
            2,
            1.3,
            90.0,
            "OptimisticSeatLock_CampusHackathon_version_cas_retry_Evt026"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_cart_hold_ttl_10m_027",
            "cart_hold_ttl_10m_workshoplab",
            "SANDBOX_WEBHOOK_OPTIMISTICSEATLOCK",
            "DesignCollective_OptimisticSeatLock",
            204,
            3,
            1.45,
            86.0,
            "OptimisticSeatLock_WorkshopLab_cart_hold_ttl_10m_Evt027"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_oversell_zero_guard_028",
            "oversell_zero_guard_careerexpo",
            "PDF_RENDER_POOL_OPTIMISTICSEATLOCK",
            "CloudNativeChapter_OptimisticSeatLock",
            268,
            4,
            1.6,
            81.0,
            "OptimisticSeatLock_CareerExpo_oversell_zero_guard_Evt028"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_batch_row_lock_029",
            "batch_row_lock_alumnisummit",
            "TX_PESSIMISTIC_OPTIMISTICSEATLOCK",
            "EngineeringGuild_OptimisticSeatLock",
            57,
            5,
            1.75,
            93.5,
            "OptimisticSeatLock_AlumniSummit_batch_row_lock_Evt029"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_deadlock_backoff_030",
            "deadlock_backoff_founderpitch",
            "INDEX_COVERED_OPTIMISTICSEATLOCK",
            "CyberDefenseLab_OptimisticSeatLock",
            76,
            1,
            1.9,
            97.0,
            "OptimisticSeatLock_FounderPitch_deadlock_backoff_Evt030"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_version_cas_retry_031",
            "version_cas_retry_volunteerdrive",
            "WS_FANOUT_SHARD_OPTIMISTICSEATLOCK",
            "DebateUnion_OptimisticSeatLock",
            105,
            2,
            2.05,
            93.8,
            "OptimisticSeatLock_VolunteerDrive_version_cas_retry_Evt031"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_cart_hold_ttl_10m_032",
            "cart_hold_ttl_10m_cluborientation",
            "BATCH_ASYNC_JOB_OPTIMISTICSEATLOCK",
            "DesignCollective_OptimisticSeatLock",
            164,
            3,
            1.0,
            90.0,
            "OptimisticSeatLock_ClubOrientation_cart_hold_ttl_10m_Evt032"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_oversell_zero_guard_033",
            "oversell_zero_guard_certificationexam",
            "SANDBOX_WEBHOOK_OPTIMISTICSEATLOCK",
            "CloudNativeChapter_OptimisticSeatLock",
            228,
            4,
            1.15,
            86.0,
            "OptimisticSeatLock_CertificationExam_oversell_zero_guard_Evt033"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_batch_row_lock_034",
            "batch_row_lock_techsymposium",
            "PDF_RENDER_POOL_OPTIMISTICSEATLOCK",
            "EngineeringGuild_OptimisticSeatLock",
            292,
            5,
            1.3,
            81.0,
            "OptimisticSeatLock_TechSymposium_batch_row_lock_Evt034"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_deadlock_backoff_035",
            "deadlock_backoff_culturalfest",
            "TX_PESSIMISTIC_OPTIMISTICSEATLOCK",
            "CyberDefenseLab_OptimisticSeatLock",
            81,
            1,
            1.45,
            93.5,
            "OptimisticSeatLock_CulturalFest_deadlock_backoff_Evt035"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_version_cas_retry_036",
            "version_cas_retry_sportsleague",
            "INDEX_COVERED_OPTIMISTICSEATLOCK",
            "DebateUnion_OptimisticSeatLock",
            100,
            2,
            1.6,
            97.0,
            "OptimisticSeatLock_SportsLeague_version_cas_retry_Evt036"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_cart_hold_ttl_10m_037",
            "cart_hold_ttl_10m_researchcolloquium",
            "WS_FANOUT_SHARD_OPTIMISTICSEATLOCK",
            "DesignCollective_OptimisticSeatLock",
            129,
            3,
            1.75,
            93.8,
            "OptimisticSeatLock_ResearchColloquium_cart_hold_ttl_10m_Evt037"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_oversell_zero_guard_038",
            "oversell_zero_guard_opensourceday",
            "BATCH_ASYNC_JOB_OPTIMISTICSEATLOCK",
            "CloudNativeChapter_OptimisticSeatLock",
            188,
            4,
            1.9,
            90.0,
            "OptimisticSeatLock_OpenSourceDay_oversell_zero_guard_Evt038"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_batch_row_lock_039",
            "batch_row_lock_keynoteplenary",
            "SANDBOX_WEBHOOK_OPTIMISTICSEATLOCK",
            "EngineeringGuild_OptimisticSeatLock",
            252,
            5,
            2.05,
            86.0,
            "OptimisticSeatLock_KeynotePlenary_batch_row_lock_Evt039"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_deadlock_backoff_040",
            "deadlock_backoff_paneldebate",
            "PDF_RENDER_POOL_OPTIMISTICSEATLOCK",
            "CyberDefenseLab_OptimisticSeatLock",
            316,
            1,
            1.0,
            81.0,
            "OptimisticSeatLock_PanelDebate_deadlock_backoff_Evt040"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_version_cas_retry_041",
            "version_cas_retry_campushackathon",
            "TX_PESSIMISTIC_OPTIMISTICSEATLOCK",
            "DebateUnion_OptimisticSeatLock",
            105,
            2,
            1.15,
            93.5,
            "OptimisticSeatLock_CampusHackathon_version_cas_retry_Evt041"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_cart_hold_ttl_10m_042",
            "cart_hold_ttl_10m_workshoplab",
            "INDEX_COVERED_OPTIMISTICSEATLOCK",
            "DesignCollective_OptimisticSeatLock",
            40,
            3,
            1.3,
            97.0,
            "OptimisticSeatLock_WorkshopLab_cart_hold_ttl_10m_Evt042"
        ));
        return entries;
    }

    private static List<OptimisticSeatLockPolicyRule> loadStageGammaPolicies() {
        List<OptimisticSeatLockPolicyRule> entries = new ArrayList<>(22);
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_oversell_zero_guard_043",
            "oversell_zero_guard_paneldebate",
            "BATCH_ASYNC_JOB_OPTIMISTICSEATLOCK",
            "FinTechForum_OptimisticSeatLock",
            124,
            4,
            1.45,
            91.2,
            "OptimisticSeatLock_PanelDebate_oversell_zero_guard_Evt043"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_batch_row_lock_044",
            "batch_row_lock_campushackathon",
            "SANDBOX_WEBHOOK_OPTIMISTICSEATLOCK",
            "EntrepreneurCell_OptimisticSeatLock",
            188,
            5,
            1.6,
            87.2,
            "OptimisticSeatLock_CampusHackathon_batch_row_lock_Evt044"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_deadlock_backoff_045",
            "deadlock_backoff_workshoplab",
            "PDF_RENDER_POOL_OPTIMISTICSEATLOCK",
            "RoboticsSociety_OptimisticSeatLock",
            252,
            1,
            1.75,
            82.2,
            "OptimisticSeatLock_WorkshopLab_deadlock_backoff_Evt045"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_version_cas_retry_046",
            "version_cas_retry_careerexpo",
            "TX_PESSIMISTIC_OPTIMISTICSEATLOCK",
            "DataScienceClub_OptimisticSeatLock",
            41,
            2,
            1.9,
            94.7,
            "OptimisticSeatLock_CareerExpo_version_cas_retry_Evt046"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_cart_hold_ttl_10m_047",
            "cart_hold_ttl_10m_alumnisummit",
            "INDEX_COVERED_OPTIMISTICSEATLOCK",
            "AthleticsCouncil_OptimisticSeatLock",
            60,
            3,
            2.05,
            91.2,
            "OptimisticSeatLock_AlumniSummit_cart_hold_ttl_10m_Evt047"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_oversell_zero_guard_048",
            "oversell_zero_guard_founderpitch",
            "WS_FANOUT_SHARD_OPTIMISTICSEATLOCK",
            "FinTechForum_OptimisticSeatLock",
            89,
            4,
            1.0,
            95.0,
            "OptimisticSeatLock_FounderPitch_oversell_zero_guard_Evt048"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_batch_row_lock_049",
            "batch_row_lock_volunteerdrive",
            "BATCH_ASYNC_JOB_OPTIMISTICSEATLOCK",
            "EntrepreneurCell_OptimisticSeatLock",
            148,
            5,
            1.15,
            91.2,
            "OptimisticSeatLock_VolunteerDrive_batch_row_lock_Evt049"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_deadlock_backoff_050",
            "deadlock_backoff_cluborientation",
            "SANDBOX_WEBHOOK_OPTIMISTICSEATLOCK",
            "RoboticsSociety_OptimisticSeatLock",
            212,
            1,
            1.3,
            87.2,
            "OptimisticSeatLock_ClubOrientation_deadlock_backoff_Evt050"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_version_cas_retry_051",
            "version_cas_retry_certificationexam",
            "PDF_RENDER_POOL_OPTIMISTICSEATLOCK",
            "DataScienceClub_OptimisticSeatLock",
            276,
            2,
            1.45,
            82.2,
            "OptimisticSeatLock_CertificationExam_version_cas_retry_Evt051"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_cart_hold_ttl_10m_052",
            "cart_hold_ttl_10m_techsymposium",
            "TX_PESSIMISTIC_OPTIMISTICSEATLOCK",
            "AthleticsCouncil_OptimisticSeatLock",
            65,
            3,
            1.6,
            94.7,
            "OptimisticSeatLock_TechSymposium_cart_hold_ttl_10m_Evt052"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_oversell_zero_guard_053",
            "oversell_zero_guard_culturalfest",
            "INDEX_COVERED_OPTIMISTICSEATLOCK",
            "FinTechForum_OptimisticSeatLock",
            84,
            4,
            1.75,
            91.2,
            "OptimisticSeatLock_CulturalFest_oversell_zero_guard_Evt053"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_batch_row_lock_054",
            "batch_row_lock_sportsleague",
            "WS_FANOUT_SHARD_OPTIMISTICSEATLOCK",
            "EntrepreneurCell_OptimisticSeatLock",
            113,
            5,
            1.9,
            95.0,
            "OptimisticSeatLock_SportsLeague_batch_row_lock_Evt054"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_deadlock_backoff_055",
            "deadlock_backoff_researchcolloquium",
            "BATCH_ASYNC_JOB_OPTIMISTICSEATLOCK",
            "RoboticsSociety_OptimisticSeatLock",
            172,
            1,
            2.05,
            91.2,
            "OptimisticSeatLock_ResearchColloquium_deadlock_backoff_Evt055"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_version_cas_retry_056",
            "version_cas_retry_opensourceday",
            "SANDBOX_WEBHOOK_OPTIMISTICSEATLOCK",
            "DataScienceClub_OptimisticSeatLock",
            236,
            2,
            1.0,
            87.2,
            "OptimisticSeatLock_OpenSourceDay_version_cas_retry_Evt056"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_cart_hold_ttl_10m_057",
            "cart_hold_ttl_10m_keynoteplenary",
            "PDF_RENDER_POOL_OPTIMISTICSEATLOCK",
            "AthleticsCouncil_OptimisticSeatLock",
            300,
            3,
            1.15,
            82.2,
            "OptimisticSeatLock_KeynotePlenary_cart_hold_ttl_10m_Evt057"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_oversell_zero_guard_058",
            "oversell_zero_guard_paneldebate",
            "TX_PESSIMISTIC_OPTIMISTICSEATLOCK",
            "FinTechForum_OptimisticSeatLock",
            89,
            4,
            1.3,
            94.7,
            "OptimisticSeatLock_PanelDebate_oversell_zero_guard_Evt058"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_batch_row_lock_059",
            "batch_row_lock_campushackathon",
            "INDEX_COVERED_OPTIMISTICSEATLOCK",
            "EntrepreneurCell_OptimisticSeatLock",
            108,
            5,
            1.45,
            91.2,
            "OptimisticSeatLock_CampusHackathon_batch_row_lock_Evt059"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_deadlock_backoff_060",
            "deadlock_backoff_workshoplab",
            "WS_FANOUT_SHARD_OPTIMISTICSEATLOCK",
            "RoboticsSociety_OptimisticSeatLock",
            137,
            1,
            1.6,
            95.0,
            "OptimisticSeatLock_WorkshopLab_deadlock_backoff_Evt060"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_version_cas_retry_061",
            "version_cas_retry_careerexpo",
            "BATCH_ASYNC_JOB_OPTIMISTICSEATLOCK",
            "DataScienceClub_OptimisticSeatLock",
            196,
            2,
            1.75,
            91.2,
            "OptimisticSeatLock_CareerExpo_version_cas_retry_Evt061"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_cart_hold_ttl_10m_062",
            "cart_hold_ttl_10m_alumnisummit",
            "SANDBOX_WEBHOOK_OPTIMISTICSEATLOCK",
            "AthleticsCouncil_OptimisticSeatLock",
            260,
            3,
            1.9,
            87.2,
            "OptimisticSeatLock_AlumniSummit_cart_hold_ttl_10m_Evt062"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_oversell_zero_guard_063",
            "oversell_zero_guard_founderpitch",
            "PDF_RENDER_POOL_OPTIMISTICSEATLOCK",
            "FinTechForum_OptimisticSeatLock",
            240,
            4,
            2.05,
            82.2,
            "OptimisticSeatLock_FounderPitch_oversell_zero_guard_Evt063"
        ));
        return entries;
    }

    private static List<OptimisticSeatLockPolicyRule> loadStageDeltaPolicies() {
        List<OptimisticSeatLockPolicyRule> entries = new ArrayList<>(22);
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_batch_row_lock_064",
            "batch_row_lock_careerexpo",
            "INDEX_COVERED_OPTIMISTICSEATLOCK",
            "CyberDefenseLab_OptimisticSeatLock",
            44,
            5,
            1.0,
            92.4,
            "OptimisticSeatLock_CareerExpo_batch_row_lock_Evt064"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_deadlock_backoff_065",
            "deadlock_backoff_alumnisummit",
            "WS_FANOUT_SHARD_OPTIMISTICSEATLOCK",
            "DebateUnion_OptimisticSeatLock",
            73,
            1,
            1.15,
            89.0,
            "OptimisticSeatLock_AlumniSummit_deadlock_backoff_Evt065"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_version_cas_retry_066",
            "version_cas_retry_founderpitch",
            "BATCH_ASYNC_JOB_OPTIMISTICSEATLOCK",
            "DesignCollective_OptimisticSeatLock",
            132,
            2,
            1.3,
            92.4,
            "OptimisticSeatLock_FounderPitch_version_cas_retry_Evt066"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_cart_hold_ttl_10m_067",
            "cart_hold_ttl_10m_volunteerdrive",
            "SANDBOX_WEBHOOK_OPTIMISTICSEATLOCK",
            "CloudNativeChapter_OptimisticSeatLock",
            196,
            3,
            1.45,
            88.4,
            "OptimisticSeatLock_VolunteerDrive_cart_hold_ttl_10m_Evt067"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_oversell_zero_guard_068",
            "oversell_zero_guard_cluborientation",
            "PDF_RENDER_POOL_OPTIMISTICSEATLOCK",
            "EngineeringGuild_OptimisticSeatLock",
            260,
            4,
            1.6,
            83.4,
            "OptimisticSeatLock_ClubOrientation_oversell_zero_guard_Evt068"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_batch_row_lock_069",
            "batch_row_lock_certificationexam",
            "TX_PESSIMISTIC_OPTIMISTICSEATLOCK",
            "CyberDefenseLab_OptimisticSeatLock",
            49,
            5,
            1.75,
            95.9,
            "OptimisticSeatLock_CertificationExam_batch_row_lock_Evt069"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_deadlock_backoff_070",
            "deadlock_backoff_techsymposium",
            "INDEX_COVERED_OPTIMISTICSEATLOCK",
            "DebateUnion_OptimisticSeatLock",
            68,
            1,
            1.9,
            92.4,
            "OptimisticSeatLock_TechSymposium_deadlock_backoff_Evt070"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_version_cas_retry_071",
            "version_cas_retry_culturalfest",
            "WS_FANOUT_SHARD_OPTIMISTICSEATLOCK",
            "DesignCollective_OptimisticSeatLock",
            97,
            2,
            2.05,
            89.0,
            "OptimisticSeatLock_CulturalFest_version_cas_retry_Evt071"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_cart_hold_ttl_10m_072",
            "cart_hold_ttl_10m_sportsleague",
            "BATCH_ASYNC_JOB_OPTIMISTICSEATLOCK",
            "CloudNativeChapter_OptimisticSeatLock",
            156,
            3,
            1.0,
            92.4,
            "OptimisticSeatLock_SportsLeague_cart_hold_ttl_10m_Evt072"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_oversell_zero_guard_073",
            "oversell_zero_guard_researchcolloquium",
            "SANDBOX_WEBHOOK_OPTIMISTICSEATLOCK",
            "EngineeringGuild_OptimisticSeatLock",
            220,
            4,
            1.15,
            88.4,
            "OptimisticSeatLock_ResearchColloquium_oversell_zero_guard_Evt073"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_batch_row_lock_074",
            "batch_row_lock_opensourceday",
            "PDF_RENDER_POOL_OPTIMISTICSEATLOCK",
            "CyberDefenseLab_OptimisticSeatLock",
            284,
            5,
            1.3,
            83.4,
            "OptimisticSeatLock_OpenSourceDay_batch_row_lock_Evt074"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_deadlock_backoff_075",
            "deadlock_backoff_keynoteplenary",
            "TX_PESSIMISTIC_OPTIMISTICSEATLOCK",
            "DebateUnion_OptimisticSeatLock",
            73,
            1,
            1.45,
            95.9,
            "OptimisticSeatLock_KeynotePlenary_deadlock_backoff_Evt075"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_version_cas_retry_076",
            "version_cas_retry_paneldebate",
            "INDEX_COVERED_OPTIMISTICSEATLOCK",
            "DesignCollective_OptimisticSeatLock",
            92,
            2,
            1.6,
            92.4,
            "OptimisticSeatLock_PanelDebate_version_cas_retry_Evt076"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_cart_hold_ttl_10m_077",
            "cart_hold_ttl_10m_campushackathon",
            "WS_FANOUT_SHARD_OPTIMISTICSEATLOCK",
            "CloudNativeChapter_OptimisticSeatLock",
            121,
            3,
            1.75,
            89.0,
            "OptimisticSeatLock_CampusHackathon_cart_hold_ttl_10m_Evt077"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_oversell_zero_guard_078",
            "oversell_zero_guard_workshoplab",
            "BATCH_ASYNC_JOB_OPTIMISTICSEATLOCK",
            "EngineeringGuild_OptimisticSeatLock",
            180,
            4,
            1.9,
            92.4,
            "OptimisticSeatLock_WorkshopLab_oversell_zero_guard_Evt078"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_batch_row_lock_079",
            "batch_row_lock_careerexpo",
            "SANDBOX_WEBHOOK_OPTIMISTICSEATLOCK",
            "CyberDefenseLab_OptimisticSeatLock",
            244,
            5,
            2.05,
            88.4,
            "OptimisticSeatLock_CareerExpo_batch_row_lock_Evt079"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_deadlock_backoff_080",
            "deadlock_backoff_alumnisummit",
            "PDF_RENDER_POOL_OPTIMISTICSEATLOCK",
            "DebateUnion_OptimisticSeatLock",
            308,
            1,
            1.0,
            83.4,
            "OptimisticSeatLock_AlumniSummit_deadlock_backoff_Evt080"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_version_cas_retry_081",
            "version_cas_retry_founderpitch",
            "TX_PESSIMISTIC_OPTIMISTICSEATLOCK",
            "DesignCollective_OptimisticSeatLock",
            97,
            2,
            1.15,
            95.9,
            "OptimisticSeatLock_FounderPitch_version_cas_retry_Evt081"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_cart_hold_ttl_10m_082",
            "cart_hold_ttl_10m_volunteerdrive",
            "INDEX_COVERED_OPTIMISTICSEATLOCK",
            "CloudNativeChapter_OptimisticSeatLock",
            116,
            3,
            1.3,
            92.4,
            "OptimisticSeatLock_VolunteerDrive_cart_hold_ttl_10m_Evt082"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_oversell_zero_guard_083",
            "oversell_zero_guard_cluborientation",
            "WS_FANOUT_SHARD_OPTIMISTICSEATLOCK",
            "EngineeringGuild_OptimisticSeatLock",
            145,
            4,
            1.45,
            89.0,
            "OptimisticSeatLock_ClubOrientation_oversell_zero_guard_Evt083"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_batch_row_lock_084",
            "batch_row_lock_certificationexam",
            "BATCH_ASYNC_JOB_OPTIMISTICSEATLOCK",
            "CyberDefenseLab_OptimisticSeatLock",
            120,
            5,
            1.6,
            92.4,
            "OptimisticSeatLock_CertificationExam_batch_row_lock_Evt084"
        ));
        return entries;
    }

    private static List<OptimisticSeatLockPolicyRule> loadStageEpsilonPolicies() {
        List<OptimisticSeatLockPolicyRule> entries = new ArrayList<>(22);
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_deadlock_backoff_085",
            "deadlock_backoff_volunteerdrive",
            "PDF_RENDER_POOL_OPTIMISTICSEATLOCK",
            "DataScienceClub_OptimisticSeatLock",
            244,
            1,
            1.75,
            84.6,
            "OptimisticSeatLock_VolunteerDrive_deadlock_backoff_Evt085"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_version_cas_retry_086",
            "version_cas_retry_cluborientation",
            "TX_PESSIMISTIC_OPTIMISTICSEATLOCK",
            "AthleticsCouncil_OptimisticSeatLock",
            33,
            2,
            1.9,
            97.0,
            "OptimisticSeatLock_ClubOrientation_version_cas_retry_Evt086"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_cart_hold_ttl_10m_087",
            "cart_hold_ttl_10m_certificationexam",
            "INDEX_COVERED_OPTIMISTICSEATLOCK",
            "FinTechForum_OptimisticSeatLock",
            52,
            3,
            2.05,
            93.6,
            "OptimisticSeatLock_CertificationExam_cart_hold_ttl_10m_Evt087"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_oversell_zero_guard_088",
            "oversell_zero_guard_techsymposium",
            "WS_FANOUT_SHARD_OPTIMISTICSEATLOCK",
            "EntrepreneurCell_OptimisticSeatLock",
            81,
            4,
            1.0,
            90.2,
            "OptimisticSeatLock_TechSymposium_oversell_zero_guard_Evt088"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_batch_row_lock_089",
            "batch_row_lock_culturalfest",
            "BATCH_ASYNC_JOB_OPTIMISTICSEATLOCK",
            "RoboticsSociety_OptimisticSeatLock",
            140,
            5,
            1.15,
            86.4,
            "OptimisticSeatLock_CulturalFest_batch_row_lock_Evt089"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_deadlock_backoff_090",
            "deadlock_backoff_sportsleague",
            "SANDBOX_WEBHOOK_OPTIMISTICSEATLOCK",
            "DataScienceClub_OptimisticSeatLock",
            204,
            1,
            1.3,
            89.6,
            "OptimisticSeatLock_SportsLeague_deadlock_backoff_Evt090"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_version_cas_retry_091",
            "version_cas_retry_researchcolloquium",
            "PDF_RENDER_POOL_OPTIMISTICSEATLOCK",
            "AthleticsCouncil_OptimisticSeatLock",
            268,
            2,
            1.45,
            84.6,
            "OptimisticSeatLock_ResearchColloquium_version_cas_retry_Evt091"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_cart_hold_ttl_10m_092",
            "cart_hold_ttl_10m_opensourceday",
            "TX_PESSIMISTIC_OPTIMISTICSEATLOCK",
            "FinTechForum_OptimisticSeatLock",
            57,
            3,
            1.6,
            97.0,
            "OptimisticSeatLock_OpenSourceDay_cart_hold_ttl_10m_Evt092"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_oversell_zero_guard_093",
            "oversell_zero_guard_keynoteplenary",
            "INDEX_COVERED_OPTIMISTICSEATLOCK",
            "EntrepreneurCell_OptimisticSeatLock",
            76,
            4,
            1.75,
            93.6,
            "OptimisticSeatLock_KeynotePlenary_oversell_zero_guard_Evt093"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_batch_row_lock_094",
            "batch_row_lock_paneldebate",
            "WS_FANOUT_SHARD_OPTIMISTICSEATLOCK",
            "RoboticsSociety_OptimisticSeatLock",
            105,
            5,
            1.9,
            90.2,
            "OptimisticSeatLock_PanelDebate_batch_row_lock_Evt094"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_deadlock_backoff_095",
            "deadlock_backoff_campushackathon",
            "BATCH_ASYNC_JOB_OPTIMISTICSEATLOCK",
            "DataScienceClub_OptimisticSeatLock",
            164,
            1,
            2.05,
            86.4,
            "OptimisticSeatLock_CampusHackathon_deadlock_backoff_Evt095"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_version_cas_retry_096",
            "version_cas_retry_workshoplab",
            "SANDBOX_WEBHOOK_OPTIMISTICSEATLOCK",
            "AthleticsCouncil_OptimisticSeatLock",
            228,
            2,
            1.0,
            89.6,
            "OptimisticSeatLock_WorkshopLab_version_cas_retry_Evt096"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_cart_hold_ttl_10m_097",
            "cart_hold_ttl_10m_careerexpo",
            "PDF_RENDER_POOL_OPTIMISTICSEATLOCK",
            "FinTechForum_OptimisticSeatLock",
            292,
            3,
            1.15,
            84.6,
            "OptimisticSeatLock_CareerExpo_cart_hold_ttl_10m_Evt097"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_oversell_zero_guard_098",
            "oversell_zero_guard_alumnisummit",
            "TX_PESSIMISTIC_OPTIMISTICSEATLOCK",
            "EntrepreneurCell_OptimisticSeatLock",
            81,
            4,
            1.3,
            97.0,
            "OptimisticSeatLock_AlumniSummit_oversell_zero_guard_Evt098"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_batch_row_lock_099",
            "batch_row_lock_founderpitch",
            "INDEX_COVERED_OPTIMISTICSEATLOCK",
            "RoboticsSociety_OptimisticSeatLock",
            100,
            5,
            1.45,
            93.6,
            "OptimisticSeatLock_FounderPitch_batch_row_lock_Evt099"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_deadlock_backoff_100",
            "deadlock_backoff_volunteerdrive",
            "WS_FANOUT_SHARD_OPTIMISTICSEATLOCK",
            "DataScienceClub_OptimisticSeatLock",
            129,
            1,
            1.6,
            90.2,
            "OptimisticSeatLock_VolunteerDrive_deadlock_backoff_Evt100"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_version_cas_retry_101",
            "version_cas_retry_cluborientation",
            "BATCH_ASYNC_JOB_OPTIMISTICSEATLOCK",
            "AthleticsCouncil_OptimisticSeatLock",
            188,
            2,
            1.75,
            86.4,
            "OptimisticSeatLock_ClubOrientation_version_cas_retry_Evt101"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_cart_hold_ttl_10m_102",
            "cart_hold_ttl_10m_certificationexam",
            "SANDBOX_WEBHOOK_OPTIMISTICSEATLOCK",
            "FinTechForum_OptimisticSeatLock",
            252,
            3,
            1.9,
            89.6,
            "OptimisticSeatLock_CertificationExam_cart_hold_ttl_10m_Evt102"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_oversell_zero_guard_103",
            "oversell_zero_guard_techsymposium",
            "PDF_RENDER_POOL_OPTIMISTICSEATLOCK",
            "EntrepreneurCell_OptimisticSeatLock",
            316,
            4,
            2.05,
            84.6,
            "OptimisticSeatLock_TechSymposium_oversell_zero_guard_Evt103"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_batch_row_lock_104",
            "batch_row_lock_culturalfest",
            "TX_PESSIMISTIC_OPTIMISTICSEATLOCK",
            "RoboticsSociety_OptimisticSeatLock",
            105,
            5,
            1.0,
            97.0,
            "OptimisticSeatLock_CulturalFest_batch_row_lock_Evt104"
        ));
        entries.add(new OptimisticSeatLockPolicyRule(
            "es_optimistic_seat_lock_deadlock_backoff_105",
            "deadlock_backoff_sportsleague",
            "INDEX_COVERED_OPTIMISTICSEATLOCK",
            "DataScienceClub_OptimisticSeatLock",
            40,
            1,
            1.15,
            93.6,
            "OptimisticSeatLock_SportsLeague_deadlock_backoff_Evt105"
        ));
        return entries;
    }

    public double computeOptimisticSeatLockVersionCasRetrySlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for OptimisticSeatLock.version_cas_retry");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeOptimisticSeatLockCartHoldTtl10mSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for OptimisticSeatLock.cart_hold_ttl_10m");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeOptimisticSeatLockOversellZeroGuardSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for OptimisticSeatLock.oversell_zero_guard");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeOptimisticSeatLockBatchRowLockSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for OptimisticSeatLock.batch_row_lock");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeOptimisticSeatLockDeadlockBackoffSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for OptimisticSeatLock.deadlock_backoff");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
