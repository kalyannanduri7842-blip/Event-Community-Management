package com.eventsphere.domain.qrcheckin;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class DuplicateScanLockDomainService {

    public record DuplicateScanLockPolicyRule(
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

    public record DuplicateScanLockAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<DuplicateScanLockPolicyRule> violations
    ) {}

    private final Map<String, DuplicateScanLockPolicyRule> policyCatalog = new LinkedHashMap<>();

    public DuplicateScanLockDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<DuplicateScanLockPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public DuplicateScanLockAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<DuplicateScanLockPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new DuplicateScanLockAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<DuplicateScanLockPolicyRule> loadStageAlphaPolicies() {
        List<DuplicateScanLockPolicyRule> entries = new ArrayList<>(22);
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_atomic_redeem_flag_001",
            "atomic_redeem_flag_techsymposium",
            "INDEX_COVERED_DUPLICATESCANLOCK",
            "RoboticsSociety_DuplicateScanLock",
            44,
            2,
            1.15,
            96.0,
            "DuplicateScanLock_TechSymposium_atomic_redeem_flag_Evt001"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_reentry_wristband_002",
            "reentry_wristband_culturalfest",
            "WS_FANOUT_SHARD_DUPLICATESCANLOCK",
            "DataScienceClub_DuplicateScanLock",
            73,
            3,
            1.3,
            92.6,
            "DuplicateScanLock_CulturalFest_reentry_wristband_Evt002"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_gate_kiosk_id_003",
            "gate_kiosk_id_sportsleague",
            "BATCH_ASYNC_JOB_DUPLICATESCANLOCK",
            "AthleticsCouncil_DuplicateScanLock",
            132,
            4,
            1.45,
            88.8,
            "DuplicateScanLock_SportsLeague_gate_kiosk_id_Evt003"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_offline_wal_merge_004",
            "offline_wal_merge_researchcolloquium",
            "SANDBOX_WEBHOOK_DUPLICATESCANLOCK",
            "FinTechForum_DuplicateScanLock",
            196,
            5,
            1.6,
            84.8,
            "DuplicateScanLock_ResearchColloquium_offline_wal_merge_Evt004"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_replay_alarm_005",
            "replay_alarm_opensourceday",
            "PDF_RENDER_POOL_DUPLICATESCANLOCK",
            "EntrepreneurCell_DuplicateScanLock",
            260,
            1,
            1.75,
            79.8,
            "DuplicateScanLock_OpenSourceDay_replay_alarm_Evt005"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_atomic_redeem_flag_006",
            "atomic_redeem_flag_keynoteplenary",
            "TX_PESSIMISTIC_DUPLICATESCANLOCK",
            "RoboticsSociety_DuplicateScanLock",
            49,
            2,
            1.9,
            97.0,
            "DuplicateScanLock_KeynotePlenary_atomic_redeem_flag_Evt006"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_reentry_wristband_007",
            "reentry_wristband_paneldebate",
            "INDEX_COVERED_DUPLICATESCANLOCK",
            "DataScienceClub_DuplicateScanLock",
            68,
            3,
            2.05,
            96.0,
            "DuplicateScanLock_PanelDebate_reentry_wristband_Evt007"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_gate_kiosk_id_008",
            "gate_kiosk_id_campushackathon",
            "WS_FANOUT_SHARD_DUPLICATESCANLOCK",
            "AthleticsCouncil_DuplicateScanLock",
            97,
            4,
            1.0,
            92.6,
            "DuplicateScanLock_CampusHackathon_gate_kiosk_id_Evt008"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_offline_wal_merge_009",
            "offline_wal_merge_workshoplab",
            "BATCH_ASYNC_JOB_DUPLICATESCANLOCK",
            "FinTechForum_DuplicateScanLock",
            156,
            5,
            1.15,
            88.8,
            "DuplicateScanLock_WorkshopLab_offline_wal_merge_Evt009"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_replay_alarm_010",
            "replay_alarm_careerexpo",
            "SANDBOX_WEBHOOK_DUPLICATESCANLOCK",
            "EntrepreneurCell_DuplicateScanLock",
            220,
            1,
            1.3,
            84.8,
            "DuplicateScanLock_CareerExpo_replay_alarm_Evt010"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_atomic_redeem_flag_011",
            "atomic_redeem_flag_alumnisummit",
            "PDF_RENDER_POOL_DUPLICATESCANLOCK",
            "RoboticsSociety_DuplicateScanLock",
            284,
            2,
            1.45,
            79.8,
            "DuplicateScanLock_AlumniSummit_atomic_redeem_flag_Evt011"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_reentry_wristband_012",
            "reentry_wristband_founderpitch",
            "TX_PESSIMISTIC_DUPLICATESCANLOCK",
            "DataScienceClub_DuplicateScanLock",
            73,
            3,
            1.6,
            97.0,
            "DuplicateScanLock_FounderPitch_reentry_wristband_Evt012"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_gate_kiosk_id_013",
            "gate_kiosk_id_volunteerdrive",
            "INDEX_COVERED_DUPLICATESCANLOCK",
            "AthleticsCouncil_DuplicateScanLock",
            92,
            4,
            1.75,
            96.0,
            "DuplicateScanLock_VolunteerDrive_gate_kiosk_id_Evt013"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_offline_wal_merge_014",
            "offline_wal_merge_cluborientation",
            "WS_FANOUT_SHARD_DUPLICATESCANLOCK",
            "FinTechForum_DuplicateScanLock",
            121,
            5,
            1.9,
            92.6,
            "DuplicateScanLock_ClubOrientation_offline_wal_merge_Evt014"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_replay_alarm_015",
            "replay_alarm_certificationexam",
            "BATCH_ASYNC_JOB_DUPLICATESCANLOCK",
            "EntrepreneurCell_DuplicateScanLock",
            180,
            1,
            2.05,
            88.8,
            "DuplicateScanLock_CertificationExam_replay_alarm_Evt015"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_atomic_redeem_flag_016",
            "atomic_redeem_flag_techsymposium",
            "SANDBOX_WEBHOOK_DUPLICATESCANLOCK",
            "RoboticsSociety_DuplicateScanLock",
            244,
            2,
            1.0,
            84.8,
            "DuplicateScanLock_TechSymposium_atomic_redeem_flag_Evt016"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_reentry_wristband_017",
            "reentry_wristband_culturalfest",
            "PDF_RENDER_POOL_DUPLICATESCANLOCK",
            "DataScienceClub_DuplicateScanLock",
            308,
            3,
            1.15,
            79.8,
            "DuplicateScanLock_CulturalFest_reentry_wristband_Evt017"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_gate_kiosk_id_018",
            "gate_kiosk_id_sportsleague",
            "TX_PESSIMISTIC_DUPLICATESCANLOCK",
            "AthleticsCouncil_DuplicateScanLock",
            97,
            4,
            1.3,
            97.0,
            "DuplicateScanLock_SportsLeague_gate_kiosk_id_Evt018"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_offline_wal_merge_019",
            "offline_wal_merge_researchcolloquium",
            "INDEX_COVERED_DUPLICATESCANLOCK",
            "FinTechForum_DuplicateScanLock",
            116,
            5,
            1.45,
            96.0,
            "DuplicateScanLock_ResearchColloquium_offline_wal_merge_Evt019"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_replay_alarm_020",
            "replay_alarm_opensourceday",
            "WS_FANOUT_SHARD_DUPLICATESCANLOCK",
            "EntrepreneurCell_DuplicateScanLock",
            145,
            1,
            1.6,
            92.6,
            "DuplicateScanLock_OpenSourceDay_replay_alarm_Evt020"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_atomic_redeem_flag_021",
            "atomic_redeem_flag_keynoteplenary",
            "BATCH_ASYNC_JOB_DUPLICATESCANLOCK",
            "RoboticsSociety_DuplicateScanLock",
            120,
            2,
            1.75,
            88.8,
            "DuplicateScanLock_KeynotePlenary_atomic_redeem_flag_Evt021"
        ));
        return entries;
    }

    private static List<DuplicateScanLockPolicyRule> loadStageBetaPolicies() {
        List<DuplicateScanLockPolicyRule> entries = new ArrayList<>(22);
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_reentry_wristband_022",
            "reentry_wristband_researchcolloquium",
            "PDF_RENDER_POOL_DUPLICATESCANLOCK",
            "DesignCollective_DuplicateScanLock",
            244,
            3,
            1.9,
            81.0,
            "DuplicateScanLock_ResearchColloquium_reentry_wristband_Evt022"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_gate_kiosk_id_023",
            "gate_kiosk_id_opensourceday",
            "TX_PESSIMISTIC_DUPLICATESCANLOCK",
            "CloudNativeChapter_DuplicateScanLock",
            33,
            4,
            2.05,
            93.5,
            "DuplicateScanLock_OpenSourceDay_gate_kiosk_id_Evt023"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_offline_wal_merge_024",
            "offline_wal_merge_keynoteplenary",
            "INDEX_COVERED_DUPLICATESCANLOCK",
            "EngineeringGuild_DuplicateScanLock",
            52,
            5,
            1.0,
            97.0,
            "DuplicateScanLock_KeynotePlenary_offline_wal_merge_Evt024"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_replay_alarm_025",
            "replay_alarm_paneldebate",
            "WS_FANOUT_SHARD_DUPLICATESCANLOCK",
            "CyberDefenseLab_DuplicateScanLock",
            81,
            1,
            1.15,
            93.8,
            "DuplicateScanLock_PanelDebate_replay_alarm_Evt025"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_atomic_redeem_flag_026",
            "atomic_redeem_flag_campushackathon",
            "BATCH_ASYNC_JOB_DUPLICATESCANLOCK",
            "DebateUnion_DuplicateScanLock",
            140,
            2,
            1.3,
            90.0,
            "DuplicateScanLock_CampusHackathon_atomic_redeem_flag_Evt026"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_reentry_wristband_027",
            "reentry_wristband_workshoplab",
            "SANDBOX_WEBHOOK_DUPLICATESCANLOCK",
            "DesignCollective_DuplicateScanLock",
            204,
            3,
            1.45,
            86.0,
            "DuplicateScanLock_WorkshopLab_reentry_wristband_Evt027"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_gate_kiosk_id_028",
            "gate_kiosk_id_careerexpo",
            "PDF_RENDER_POOL_DUPLICATESCANLOCK",
            "CloudNativeChapter_DuplicateScanLock",
            268,
            4,
            1.6,
            81.0,
            "DuplicateScanLock_CareerExpo_gate_kiosk_id_Evt028"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_offline_wal_merge_029",
            "offline_wal_merge_alumnisummit",
            "TX_PESSIMISTIC_DUPLICATESCANLOCK",
            "EngineeringGuild_DuplicateScanLock",
            57,
            5,
            1.75,
            93.5,
            "DuplicateScanLock_AlumniSummit_offline_wal_merge_Evt029"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_replay_alarm_030",
            "replay_alarm_founderpitch",
            "INDEX_COVERED_DUPLICATESCANLOCK",
            "CyberDefenseLab_DuplicateScanLock",
            76,
            1,
            1.9,
            97.0,
            "DuplicateScanLock_FounderPitch_replay_alarm_Evt030"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_atomic_redeem_flag_031",
            "atomic_redeem_flag_volunteerdrive",
            "WS_FANOUT_SHARD_DUPLICATESCANLOCK",
            "DebateUnion_DuplicateScanLock",
            105,
            2,
            2.05,
            93.8,
            "DuplicateScanLock_VolunteerDrive_atomic_redeem_flag_Evt031"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_reentry_wristband_032",
            "reentry_wristband_cluborientation",
            "BATCH_ASYNC_JOB_DUPLICATESCANLOCK",
            "DesignCollective_DuplicateScanLock",
            164,
            3,
            1.0,
            90.0,
            "DuplicateScanLock_ClubOrientation_reentry_wristband_Evt032"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_gate_kiosk_id_033",
            "gate_kiosk_id_certificationexam",
            "SANDBOX_WEBHOOK_DUPLICATESCANLOCK",
            "CloudNativeChapter_DuplicateScanLock",
            228,
            4,
            1.15,
            86.0,
            "DuplicateScanLock_CertificationExam_gate_kiosk_id_Evt033"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_offline_wal_merge_034",
            "offline_wal_merge_techsymposium",
            "PDF_RENDER_POOL_DUPLICATESCANLOCK",
            "EngineeringGuild_DuplicateScanLock",
            292,
            5,
            1.3,
            81.0,
            "DuplicateScanLock_TechSymposium_offline_wal_merge_Evt034"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_replay_alarm_035",
            "replay_alarm_culturalfest",
            "TX_PESSIMISTIC_DUPLICATESCANLOCK",
            "CyberDefenseLab_DuplicateScanLock",
            81,
            1,
            1.45,
            93.5,
            "DuplicateScanLock_CulturalFest_replay_alarm_Evt035"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_atomic_redeem_flag_036",
            "atomic_redeem_flag_sportsleague",
            "INDEX_COVERED_DUPLICATESCANLOCK",
            "DebateUnion_DuplicateScanLock",
            100,
            2,
            1.6,
            97.0,
            "DuplicateScanLock_SportsLeague_atomic_redeem_flag_Evt036"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_reentry_wristband_037",
            "reentry_wristband_researchcolloquium",
            "WS_FANOUT_SHARD_DUPLICATESCANLOCK",
            "DesignCollective_DuplicateScanLock",
            129,
            3,
            1.75,
            93.8,
            "DuplicateScanLock_ResearchColloquium_reentry_wristband_Evt037"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_gate_kiosk_id_038",
            "gate_kiosk_id_opensourceday",
            "BATCH_ASYNC_JOB_DUPLICATESCANLOCK",
            "CloudNativeChapter_DuplicateScanLock",
            188,
            4,
            1.9,
            90.0,
            "DuplicateScanLock_OpenSourceDay_gate_kiosk_id_Evt038"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_offline_wal_merge_039",
            "offline_wal_merge_keynoteplenary",
            "SANDBOX_WEBHOOK_DUPLICATESCANLOCK",
            "EngineeringGuild_DuplicateScanLock",
            252,
            5,
            2.05,
            86.0,
            "DuplicateScanLock_KeynotePlenary_offline_wal_merge_Evt039"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_replay_alarm_040",
            "replay_alarm_paneldebate",
            "PDF_RENDER_POOL_DUPLICATESCANLOCK",
            "CyberDefenseLab_DuplicateScanLock",
            316,
            1,
            1.0,
            81.0,
            "DuplicateScanLock_PanelDebate_replay_alarm_Evt040"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_atomic_redeem_flag_041",
            "atomic_redeem_flag_campushackathon",
            "TX_PESSIMISTIC_DUPLICATESCANLOCK",
            "DebateUnion_DuplicateScanLock",
            105,
            2,
            1.15,
            93.5,
            "DuplicateScanLock_CampusHackathon_atomic_redeem_flag_Evt041"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_reentry_wristband_042",
            "reentry_wristband_workshoplab",
            "INDEX_COVERED_DUPLICATESCANLOCK",
            "DesignCollective_DuplicateScanLock",
            40,
            3,
            1.3,
            97.0,
            "DuplicateScanLock_WorkshopLab_reentry_wristband_Evt042"
        ));
        return entries;
    }

    private static List<DuplicateScanLockPolicyRule> loadStageGammaPolicies() {
        List<DuplicateScanLockPolicyRule> entries = new ArrayList<>(22);
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_gate_kiosk_id_043",
            "gate_kiosk_id_paneldebate",
            "BATCH_ASYNC_JOB_DUPLICATESCANLOCK",
            "FinTechForum_DuplicateScanLock",
            124,
            4,
            1.45,
            91.2,
            "DuplicateScanLock_PanelDebate_gate_kiosk_id_Evt043"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_offline_wal_merge_044",
            "offline_wal_merge_campushackathon",
            "SANDBOX_WEBHOOK_DUPLICATESCANLOCK",
            "EntrepreneurCell_DuplicateScanLock",
            188,
            5,
            1.6,
            87.2,
            "DuplicateScanLock_CampusHackathon_offline_wal_merge_Evt044"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_replay_alarm_045",
            "replay_alarm_workshoplab",
            "PDF_RENDER_POOL_DUPLICATESCANLOCK",
            "RoboticsSociety_DuplicateScanLock",
            252,
            1,
            1.75,
            82.2,
            "DuplicateScanLock_WorkshopLab_replay_alarm_Evt045"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_atomic_redeem_flag_046",
            "atomic_redeem_flag_careerexpo",
            "TX_PESSIMISTIC_DUPLICATESCANLOCK",
            "DataScienceClub_DuplicateScanLock",
            41,
            2,
            1.9,
            94.7,
            "DuplicateScanLock_CareerExpo_atomic_redeem_flag_Evt046"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_reentry_wristband_047",
            "reentry_wristband_alumnisummit",
            "INDEX_COVERED_DUPLICATESCANLOCK",
            "AthleticsCouncil_DuplicateScanLock",
            60,
            3,
            2.05,
            91.2,
            "DuplicateScanLock_AlumniSummit_reentry_wristband_Evt047"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_gate_kiosk_id_048",
            "gate_kiosk_id_founderpitch",
            "WS_FANOUT_SHARD_DUPLICATESCANLOCK",
            "FinTechForum_DuplicateScanLock",
            89,
            4,
            1.0,
            95.0,
            "DuplicateScanLock_FounderPitch_gate_kiosk_id_Evt048"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_offline_wal_merge_049",
            "offline_wal_merge_volunteerdrive",
            "BATCH_ASYNC_JOB_DUPLICATESCANLOCK",
            "EntrepreneurCell_DuplicateScanLock",
            148,
            5,
            1.15,
            91.2,
            "DuplicateScanLock_VolunteerDrive_offline_wal_merge_Evt049"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_replay_alarm_050",
            "replay_alarm_cluborientation",
            "SANDBOX_WEBHOOK_DUPLICATESCANLOCK",
            "RoboticsSociety_DuplicateScanLock",
            212,
            1,
            1.3,
            87.2,
            "DuplicateScanLock_ClubOrientation_replay_alarm_Evt050"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_atomic_redeem_flag_051",
            "atomic_redeem_flag_certificationexam",
            "PDF_RENDER_POOL_DUPLICATESCANLOCK",
            "DataScienceClub_DuplicateScanLock",
            276,
            2,
            1.45,
            82.2,
            "DuplicateScanLock_CertificationExam_atomic_redeem_flag_Evt051"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_reentry_wristband_052",
            "reentry_wristband_techsymposium",
            "TX_PESSIMISTIC_DUPLICATESCANLOCK",
            "AthleticsCouncil_DuplicateScanLock",
            65,
            3,
            1.6,
            94.7,
            "DuplicateScanLock_TechSymposium_reentry_wristband_Evt052"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_gate_kiosk_id_053",
            "gate_kiosk_id_culturalfest",
            "INDEX_COVERED_DUPLICATESCANLOCK",
            "FinTechForum_DuplicateScanLock",
            84,
            4,
            1.75,
            91.2,
            "DuplicateScanLock_CulturalFest_gate_kiosk_id_Evt053"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_offline_wal_merge_054",
            "offline_wal_merge_sportsleague",
            "WS_FANOUT_SHARD_DUPLICATESCANLOCK",
            "EntrepreneurCell_DuplicateScanLock",
            113,
            5,
            1.9,
            95.0,
            "DuplicateScanLock_SportsLeague_offline_wal_merge_Evt054"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_replay_alarm_055",
            "replay_alarm_researchcolloquium",
            "BATCH_ASYNC_JOB_DUPLICATESCANLOCK",
            "RoboticsSociety_DuplicateScanLock",
            172,
            1,
            2.05,
            91.2,
            "DuplicateScanLock_ResearchColloquium_replay_alarm_Evt055"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_atomic_redeem_flag_056",
            "atomic_redeem_flag_opensourceday",
            "SANDBOX_WEBHOOK_DUPLICATESCANLOCK",
            "DataScienceClub_DuplicateScanLock",
            236,
            2,
            1.0,
            87.2,
            "DuplicateScanLock_OpenSourceDay_atomic_redeem_flag_Evt056"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_reentry_wristband_057",
            "reentry_wristband_keynoteplenary",
            "PDF_RENDER_POOL_DUPLICATESCANLOCK",
            "AthleticsCouncil_DuplicateScanLock",
            300,
            3,
            1.15,
            82.2,
            "DuplicateScanLock_KeynotePlenary_reentry_wristband_Evt057"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_gate_kiosk_id_058",
            "gate_kiosk_id_paneldebate",
            "TX_PESSIMISTIC_DUPLICATESCANLOCK",
            "FinTechForum_DuplicateScanLock",
            89,
            4,
            1.3,
            94.7,
            "DuplicateScanLock_PanelDebate_gate_kiosk_id_Evt058"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_offline_wal_merge_059",
            "offline_wal_merge_campushackathon",
            "INDEX_COVERED_DUPLICATESCANLOCK",
            "EntrepreneurCell_DuplicateScanLock",
            108,
            5,
            1.45,
            91.2,
            "DuplicateScanLock_CampusHackathon_offline_wal_merge_Evt059"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_replay_alarm_060",
            "replay_alarm_workshoplab",
            "WS_FANOUT_SHARD_DUPLICATESCANLOCK",
            "RoboticsSociety_DuplicateScanLock",
            137,
            1,
            1.6,
            95.0,
            "DuplicateScanLock_WorkshopLab_replay_alarm_Evt060"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_atomic_redeem_flag_061",
            "atomic_redeem_flag_careerexpo",
            "BATCH_ASYNC_JOB_DUPLICATESCANLOCK",
            "DataScienceClub_DuplicateScanLock",
            196,
            2,
            1.75,
            91.2,
            "DuplicateScanLock_CareerExpo_atomic_redeem_flag_Evt061"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_reentry_wristband_062",
            "reentry_wristband_alumnisummit",
            "SANDBOX_WEBHOOK_DUPLICATESCANLOCK",
            "AthleticsCouncil_DuplicateScanLock",
            260,
            3,
            1.9,
            87.2,
            "DuplicateScanLock_AlumniSummit_reentry_wristband_Evt062"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_gate_kiosk_id_063",
            "gate_kiosk_id_founderpitch",
            "PDF_RENDER_POOL_DUPLICATESCANLOCK",
            "FinTechForum_DuplicateScanLock",
            240,
            4,
            2.05,
            82.2,
            "DuplicateScanLock_FounderPitch_gate_kiosk_id_Evt063"
        ));
        return entries;
    }

    private static List<DuplicateScanLockPolicyRule> loadStageDeltaPolicies() {
        List<DuplicateScanLockPolicyRule> entries = new ArrayList<>(22);
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_offline_wal_merge_064",
            "offline_wal_merge_careerexpo",
            "INDEX_COVERED_DUPLICATESCANLOCK",
            "CyberDefenseLab_DuplicateScanLock",
            44,
            5,
            1.0,
            92.4,
            "DuplicateScanLock_CareerExpo_offline_wal_merge_Evt064"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_replay_alarm_065",
            "replay_alarm_alumnisummit",
            "WS_FANOUT_SHARD_DUPLICATESCANLOCK",
            "DebateUnion_DuplicateScanLock",
            73,
            1,
            1.15,
            89.0,
            "DuplicateScanLock_AlumniSummit_replay_alarm_Evt065"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_atomic_redeem_flag_066",
            "atomic_redeem_flag_founderpitch",
            "BATCH_ASYNC_JOB_DUPLICATESCANLOCK",
            "DesignCollective_DuplicateScanLock",
            132,
            2,
            1.3,
            92.4,
            "DuplicateScanLock_FounderPitch_atomic_redeem_flag_Evt066"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_reentry_wristband_067",
            "reentry_wristband_volunteerdrive",
            "SANDBOX_WEBHOOK_DUPLICATESCANLOCK",
            "CloudNativeChapter_DuplicateScanLock",
            196,
            3,
            1.45,
            88.4,
            "DuplicateScanLock_VolunteerDrive_reentry_wristband_Evt067"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_gate_kiosk_id_068",
            "gate_kiosk_id_cluborientation",
            "PDF_RENDER_POOL_DUPLICATESCANLOCK",
            "EngineeringGuild_DuplicateScanLock",
            260,
            4,
            1.6,
            83.4,
            "DuplicateScanLock_ClubOrientation_gate_kiosk_id_Evt068"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_offline_wal_merge_069",
            "offline_wal_merge_certificationexam",
            "TX_PESSIMISTIC_DUPLICATESCANLOCK",
            "CyberDefenseLab_DuplicateScanLock",
            49,
            5,
            1.75,
            95.9,
            "DuplicateScanLock_CertificationExam_offline_wal_merge_Evt069"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_replay_alarm_070",
            "replay_alarm_techsymposium",
            "INDEX_COVERED_DUPLICATESCANLOCK",
            "DebateUnion_DuplicateScanLock",
            68,
            1,
            1.9,
            92.4,
            "DuplicateScanLock_TechSymposium_replay_alarm_Evt070"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_atomic_redeem_flag_071",
            "atomic_redeem_flag_culturalfest",
            "WS_FANOUT_SHARD_DUPLICATESCANLOCK",
            "DesignCollective_DuplicateScanLock",
            97,
            2,
            2.05,
            89.0,
            "DuplicateScanLock_CulturalFest_atomic_redeem_flag_Evt071"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_reentry_wristband_072",
            "reentry_wristband_sportsleague",
            "BATCH_ASYNC_JOB_DUPLICATESCANLOCK",
            "CloudNativeChapter_DuplicateScanLock",
            156,
            3,
            1.0,
            92.4,
            "DuplicateScanLock_SportsLeague_reentry_wristband_Evt072"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_gate_kiosk_id_073",
            "gate_kiosk_id_researchcolloquium",
            "SANDBOX_WEBHOOK_DUPLICATESCANLOCK",
            "EngineeringGuild_DuplicateScanLock",
            220,
            4,
            1.15,
            88.4,
            "DuplicateScanLock_ResearchColloquium_gate_kiosk_id_Evt073"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_offline_wal_merge_074",
            "offline_wal_merge_opensourceday",
            "PDF_RENDER_POOL_DUPLICATESCANLOCK",
            "CyberDefenseLab_DuplicateScanLock",
            284,
            5,
            1.3,
            83.4,
            "DuplicateScanLock_OpenSourceDay_offline_wal_merge_Evt074"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_replay_alarm_075",
            "replay_alarm_keynoteplenary",
            "TX_PESSIMISTIC_DUPLICATESCANLOCK",
            "DebateUnion_DuplicateScanLock",
            73,
            1,
            1.45,
            95.9,
            "DuplicateScanLock_KeynotePlenary_replay_alarm_Evt075"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_atomic_redeem_flag_076",
            "atomic_redeem_flag_paneldebate",
            "INDEX_COVERED_DUPLICATESCANLOCK",
            "DesignCollective_DuplicateScanLock",
            92,
            2,
            1.6,
            92.4,
            "DuplicateScanLock_PanelDebate_atomic_redeem_flag_Evt076"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_reentry_wristband_077",
            "reentry_wristband_campushackathon",
            "WS_FANOUT_SHARD_DUPLICATESCANLOCK",
            "CloudNativeChapter_DuplicateScanLock",
            121,
            3,
            1.75,
            89.0,
            "DuplicateScanLock_CampusHackathon_reentry_wristband_Evt077"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_gate_kiosk_id_078",
            "gate_kiosk_id_workshoplab",
            "BATCH_ASYNC_JOB_DUPLICATESCANLOCK",
            "EngineeringGuild_DuplicateScanLock",
            180,
            4,
            1.9,
            92.4,
            "DuplicateScanLock_WorkshopLab_gate_kiosk_id_Evt078"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_offline_wal_merge_079",
            "offline_wal_merge_careerexpo",
            "SANDBOX_WEBHOOK_DUPLICATESCANLOCK",
            "CyberDefenseLab_DuplicateScanLock",
            244,
            5,
            2.05,
            88.4,
            "DuplicateScanLock_CareerExpo_offline_wal_merge_Evt079"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_replay_alarm_080",
            "replay_alarm_alumnisummit",
            "PDF_RENDER_POOL_DUPLICATESCANLOCK",
            "DebateUnion_DuplicateScanLock",
            308,
            1,
            1.0,
            83.4,
            "DuplicateScanLock_AlumniSummit_replay_alarm_Evt080"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_atomic_redeem_flag_081",
            "atomic_redeem_flag_founderpitch",
            "TX_PESSIMISTIC_DUPLICATESCANLOCK",
            "DesignCollective_DuplicateScanLock",
            97,
            2,
            1.15,
            95.9,
            "DuplicateScanLock_FounderPitch_atomic_redeem_flag_Evt081"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_reentry_wristband_082",
            "reentry_wristband_volunteerdrive",
            "INDEX_COVERED_DUPLICATESCANLOCK",
            "CloudNativeChapter_DuplicateScanLock",
            116,
            3,
            1.3,
            92.4,
            "DuplicateScanLock_VolunteerDrive_reentry_wristband_Evt082"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_gate_kiosk_id_083",
            "gate_kiosk_id_cluborientation",
            "WS_FANOUT_SHARD_DUPLICATESCANLOCK",
            "EngineeringGuild_DuplicateScanLock",
            145,
            4,
            1.45,
            89.0,
            "DuplicateScanLock_ClubOrientation_gate_kiosk_id_Evt083"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_offline_wal_merge_084",
            "offline_wal_merge_certificationexam",
            "BATCH_ASYNC_JOB_DUPLICATESCANLOCK",
            "CyberDefenseLab_DuplicateScanLock",
            120,
            5,
            1.6,
            92.4,
            "DuplicateScanLock_CertificationExam_offline_wal_merge_Evt084"
        ));
        return entries;
    }

    private static List<DuplicateScanLockPolicyRule> loadStageEpsilonPolicies() {
        List<DuplicateScanLockPolicyRule> entries = new ArrayList<>(22);
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_replay_alarm_085",
            "replay_alarm_volunteerdrive",
            "PDF_RENDER_POOL_DUPLICATESCANLOCK",
            "DataScienceClub_DuplicateScanLock",
            244,
            1,
            1.75,
            84.6,
            "DuplicateScanLock_VolunteerDrive_replay_alarm_Evt085"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_atomic_redeem_flag_086",
            "atomic_redeem_flag_cluborientation",
            "TX_PESSIMISTIC_DUPLICATESCANLOCK",
            "AthleticsCouncil_DuplicateScanLock",
            33,
            2,
            1.9,
            97.0,
            "DuplicateScanLock_ClubOrientation_atomic_redeem_flag_Evt086"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_reentry_wristband_087",
            "reentry_wristband_certificationexam",
            "INDEX_COVERED_DUPLICATESCANLOCK",
            "FinTechForum_DuplicateScanLock",
            52,
            3,
            2.05,
            93.6,
            "DuplicateScanLock_CertificationExam_reentry_wristband_Evt087"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_gate_kiosk_id_088",
            "gate_kiosk_id_techsymposium",
            "WS_FANOUT_SHARD_DUPLICATESCANLOCK",
            "EntrepreneurCell_DuplicateScanLock",
            81,
            4,
            1.0,
            90.2,
            "DuplicateScanLock_TechSymposium_gate_kiosk_id_Evt088"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_offline_wal_merge_089",
            "offline_wal_merge_culturalfest",
            "BATCH_ASYNC_JOB_DUPLICATESCANLOCK",
            "RoboticsSociety_DuplicateScanLock",
            140,
            5,
            1.15,
            86.4,
            "DuplicateScanLock_CulturalFest_offline_wal_merge_Evt089"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_replay_alarm_090",
            "replay_alarm_sportsleague",
            "SANDBOX_WEBHOOK_DUPLICATESCANLOCK",
            "DataScienceClub_DuplicateScanLock",
            204,
            1,
            1.3,
            89.6,
            "DuplicateScanLock_SportsLeague_replay_alarm_Evt090"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_atomic_redeem_flag_091",
            "atomic_redeem_flag_researchcolloquium",
            "PDF_RENDER_POOL_DUPLICATESCANLOCK",
            "AthleticsCouncil_DuplicateScanLock",
            268,
            2,
            1.45,
            84.6,
            "DuplicateScanLock_ResearchColloquium_atomic_redeem_flag_Evt091"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_reentry_wristband_092",
            "reentry_wristband_opensourceday",
            "TX_PESSIMISTIC_DUPLICATESCANLOCK",
            "FinTechForum_DuplicateScanLock",
            57,
            3,
            1.6,
            97.0,
            "DuplicateScanLock_OpenSourceDay_reentry_wristband_Evt092"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_gate_kiosk_id_093",
            "gate_kiosk_id_keynoteplenary",
            "INDEX_COVERED_DUPLICATESCANLOCK",
            "EntrepreneurCell_DuplicateScanLock",
            76,
            4,
            1.75,
            93.6,
            "DuplicateScanLock_KeynotePlenary_gate_kiosk_id_Evt093"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_offline_wal_merge_094",
            "offline_wal_merge_paneldebate",
            "WS_FANOUT_SHARD_DUPLICATESCANLOCK",
            "RoboticsSociety_DuplicateScanLock",
            105,
            5,
            1.9,
            90.2,
            "DuplicateScanLock_PanelDebate_offline_wal_merge_Evt094"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_replay_alarm_095",
            "replay_alarm_campushackathon",
            "BATCH_ASYNC_JOB_DUPLICATESCANLOCK",
            "DataScienceClub_DuplicateScanLock",
            164,
            1,
            2.05,
            86.4,
            "DuplicateScanLock_CampusHackathon_replay_alarm_Evt095"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_atomic_redeem_flag_096",
            "atomic_redeem_flag_workshoplab",
            "SANDBOX_WEBHOOK_DUPLICATESCANLOCK",
            "AthleticsCouncil_DuplicateScanLock",
            228,
            2,
            1.0,
            89.6,
            "DuplicateScanLock_WorkshopLab_atomic_redeem_flag_Evt096"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_reentry_wristband_097",
            "reentry_wristband_careerexpo",
            "PDF_RENDER_POOL_DUPLICATESCANLOCK",
            "FinTechForum_DuplicateScanLock",
            292,
            3,
            1.15,
            84.6,
            "DuplicateScanLock_CareerExpo_reentry_wristband_Evt097"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_gate_kiosk_id_098",
            "gate_kiosk_id_alumnisummit",
            "TX_PESSIMISTIC_DUPLICATESCANLOCK",
            "EntrepreneurCell_DuplicateScanLock",
            81,
            4,
            1.3,
            97.0,
            "DuplicateScanLock_AlumniSummit_gate_kiosk_id_Evt098"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_offline_wal_merge_099",
            "offline_wal_merge_founderpitch",
            "INDEX_COVERED_DUPLICATESCANLOCK",
            "RoboticsSociety_DuplicateScanLock",
            100,
            5,
            1.45,
            93.6,
            "DuplicateScanLock_FounderPitch_offline_wal_merge_Evt099"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_replay_alarm_100",
            "replay_alarm_volunteerdrive",
            "WS_FANOUT_SHARD_DUPLICATESCANLOCK",
            "DataScienceClub_DuplicateScanLock",
            129,
            1,
            1.6,
            90.2,
            "DuplicateScanLock_VolunteerDrive_replay_alarm_Evt100"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_atomic_redeem_flag_101",
            "atomic_redeem_flag_cluborientation",
            "BATCH_ASYNC_JOB_DUPLICATESCANLOCK",
            "AthleticsCouncil_DuplicateScanLock",
            188,
            2,
            1.75,
            86.4,
            "DuplicateScanLock_ClubOrientation_atomic_redeem_flag_Evt101"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_reentry_wristband_102",
            "reentry_wristband_certificationexam",
            "SANDBOX_WEBHOOK_DUPLICATESCANLOCK",
            "FinTechForum_DuplicateScanLock",
            252,
            3,
            1.9,
            89.6,
            "DuplicateScanLock_CertificationExam_reentry_wristband_Evt102"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_gate_kiosk_id_103",
            "gate_kiosk_id_techsymposium",
            "PDF_RENDER_POOL_DUPLICATESCANLOCK",
            "EntrepreneurCell_DuplicateScanLock",
            316,
            4,
            2.05,
            84.6,
            "DuplicateScanLock_TechSymposium_gate_kiosk_id_Evt103"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_offline_wal_merge_104",
            "offline_wal_merge_culturalfest",
            "TX_PESSIMISTIC_DUPLICATESCANLOCK",
            "RoboticsSociety_DuplicateScanLock",
            105,
            5,
            1.0,
            97.0,
            "DuplicateScanLock_CulturalFest_offline_wal_merge_Evt104"
        ));
        entries.add(new DuplicateScanLockPolicyRule(
            "es_duplicate_scan_lock_replay_alarm_105",
            "replay_alarm_sportsleague",
            "INDEX_COVERED_DUPLICATESCANLOCK",
            "DataScienceClub_DuplicateScanLock",
            40,
            1,
            1.15,
            93.6,
            "DuplicateScanLock_SportsLeague_replay_alarm_Evt105"
        ));
        return entries;
    }

    public double computeDuplicateScanLockAtomicRedeemFlagSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for DuplicateScanLock.atomic_redeem_flag");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeDuplicateScanLockReentryWristbandSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for DuplicateScanLock.reentry_wristband");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeDuplicateScanLockGateKioskIdSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for DuplicateScanLock.gate_kiosk_id");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeDuplicateScanLockOfflineWalMergeSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for DuplicateScanLock.offline_wal_merge");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeDuplicateScanLockReplayAlarmSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for DuplicateScanLock.replay_alarm");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
