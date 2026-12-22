package com.eventsphere.domain.qrcheckin;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class SessionTrackCheckinDomainService {

    public record SessionTrackCheckinPolicyRule(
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

    public record SessionTrackCheckinAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<SessionTrackCheckinPolicyRule> violations
    ) {}

    private final Map<String, SessionTrackCheckinPolicyRule> policyCatalog = new LinkedHashMap<>();

    public SessionTrackCheckinDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<SessionTrackCheckinPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public SessionTrackCheckinAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<SessionTrackCheckinPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new SessionTrackCheckinAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<SessionTrackCheckinPolicyRule> loadStageAlphaPolicies() {
        List<SessionTrackCheckinPolicyRule> entries = new ArrayList<>(22);
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_workshop_lab_cap_001",
            "workshop_lab_cap_techsymposium",
            "INDEX_COVERED_SESSIONTRACKCHECKIN",
            "RoboticsSociety_SessionTrackCheckin",
            44,
            2,
            1.15,
            96.0,
            "SessionTrackCheckin_TechSymposium_workshop_lab_cap_Evt001"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_cme_credit_dwell_002",
            "cme_credit_dwell_culturalfest",
            "WS_FANOUT_SHARD_SESSIONTRACKCHECKIN",
            "DataScienceClub_SessionTrackCheckin",
            73,
            3,
            1.3,
            92.6,
            "SessionTrackCheckin_CulturalFest_cme_credit_dwell_Evt002"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_entry_exit_pair_003",
            "entry_exit_pair_sportsleague",
            "BATCH_ASYNC_JOB_SESSIONTRACKCHECKIN",
            "AthleticsCouncil_SessionTrackCheckin",
            132,
            4,
            1.45,
            88.8,
            "SessionTrackCheckin_SportsLeague_entry_exit_pair_Evt003"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_room_utilization_004",
            "room_utilization_researchcolloquium",
            "SANDBOX_WEBHOOK_SESSIONTRACKCHECKIN",
            "FinTechForum_SessionTrackCheckin",
            196,
            5,
            1.6,
            84.8,
            "SessionTrackCheckin_ResearchColloquium_room_utilization_Evt004"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_headcount_export_005",
            "headcount_export_opensourceday",
            "PDF_RENDER_POOL_SESSIONTRACKCHECKIN",
            "EntrepreneurCell_SessionTrackCheckin",
            260,
            1,
            1.75,
            79.8,
            "SessionTrackCheckin_OpenSourceDay_headcount_export_Evt005"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_workshop_lab_cap_006",
            "workshop_lab_cap_keynoteplenary",
            "TX_PESSIMISTIC_SESSIONTRACKCHECKIN",
            "RoboticsSociety_SessionTrackCheckin",
            49,
            2,
            1.9,
            97.0,
            "SessionTrackCheckin_KeynotePlenary_workshop_lab_cap_Evt006"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_cme_credit_dwell_007",
            "cme_credit_dwell_paneldebate",
            "INDEX_COVERED_SESSIONTRACKCHECKIN",
            "DataScienceClub_SessionTrackCheckin",
            68,
            3,
            2.05,
            96.0,
            "SessionTrackCheckin_PanelDebate_cme_credit_dwell_Evt007"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_entry_exit_pair_008",
            "entry_exit_pair_campushackathon",
            "WS_FANOUT_SHARD_SESSIONTRACKCHECKIN",
            "AthleticsCouncil_SessionTrackCheckin",
            97,
            4,
            1.0,
            92.6,
            "SessionTrackCheckin_CampusHackathon_entry_exit_pair_Evt008"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_room_utilization_009",
            "room_utilization_workshoplab",
            "BATCH_ASYNC_JOB_SESSIONTRACKCHECKIN",
            "FinTechForum_SessionTrackCheckin",
            156,
            5,
            1.15,
            88.8,
            "SessionTrackCheckin_WorkshopLab_room_utilization_Evt009"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_headcount_export_010",
            "headcount_export_careerexpo",
            "SANDBOX_WEBHOOK_SESSIONTRACKCHECKIN",
            "EntrepreneurCell_SessionTrackCheckin",
            220,
            1,
            1.3,
            84.8,
            "SessionTrackCheckin_CareerExpo_headcount_export_Evt010"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_workshop_lab_cap_011",
            "workshop_lab_cap_alumnisummit",
            "PDF_RENDER_POOL_SESSIONTRACKCHECKIN",
            "RoboticsSociety_SessionTrackCheckin",
            284,
            2,
            1.45,
            79.8,
            "SessionTrackCheckin_AlumniSummit_workshop_lab_cap_Evt011"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_cme_credit_dwell_012",
            "cme_credit_dwell_founderpitch",
            "TX_PESSIMISTIC_SESSIONTRACKCHECKIN",
            "DataScienceClub_SessionTrackCheckin",
            73,
            3,
            1.6,
            97.0,
            "SessionTrackCheckin_FounderPitch_cme_credit_dwell_Evt012"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_entry_exit_pair_013",
            "entry_exit_pair_volunteerdrive",
            "INDEX_COVERED_SESSIONTRACKCHECKIN",
            "AthleticsCouncil_SessionTrackCheckin",
            92,
            4,
            1.75,
            96.0,
            "SessionTrackCheckin_VolunteerDrive_entry_exit_pair_Evt013"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_room_utilization_014",
            "room_utilization_cluborientation",
            "WS_FANOUT_SHARD_SESSIONTRACKCHECKIN",
            "FinTechForum_SessionTrackCheckin",
            121,
            5,
            1.9,
            92.6,
            "SessionTrackCheckin_ClubOrientation_room_utilization_Evt014"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_headcount_export_015",
            "headcount_export_certificationexam",
            "BATCH_ASYNC_JOB_SESSIONTRACKCHECKIN",
            "EntrepreneurCell_SessionTrackCheckin",
            180,
            1,
            2.05,
            88.8,
            "SessionTrackCheckin_CertificationExam_headcount_export_Evt015"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_workshop_lab_cap_016",
            "workshop_lab_cap_techsymposium",
            "SANDBOX_WEBHOOK_SESSIONTRACKCHECKIN",
            "RoboticsSociety_SessionTrackCheckin",
            244,
            2,
            1.0,
            84.8,
            "SessionTrackCheckin_TechSymposium_workshop_lab_cap_Evt016"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_cme_credit_dwell_017",
            "cme_credit_dwell_culturalfest",
            "PDF_RENDER_POOL_SESSIONTRACKCHECKIN",
            "DataScienceClub_SessionTrackCheckin",
            308,
            3,
            1.15,
            79.8,
            "SessionTrackCheckin_CulturalFest_cme_credit_dwell_Evt017"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_entry_exit_pair_018",
            "entry_exit_pair_sportsleague",
            "TX_PESSIMISTIC_SESSIONTRACKCHECKIN",
            "AthleticsCouncil_SessionTrackCheckin",
            97,
            4,
            1.3,
            97.0,
            "SessionTrackCheckin_SportsLeague_entry_exit_pair_Evt018"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_room_utilization_019",
            "room_utilization_researchcolloquium",
            "INDEX_COVERED_SESSIONTRACKCHECKIN",
            "FinTechForum_SessionTrackCheckin",
            116,
            5,
            1.45,
            96.0,
            "SessionTrackCheckin_ResearchColloquium_room_utilization_Evt019"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_headcount_export_020",
            "headcount_export_opensourceday",
            "WS_FANOUT_SHARD_SESSIONTRACKCHECKIN",
            "EntrepreneurCell_SessionTrackCheckin",
            145,
            1,
            1.6,
            92.6,
            "SessionTrackCheckin_OpenSourceDay_headcount_export_Evt020"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_workshop_lab_cap_021",
            "workshop_lab_cap_keynoteplenary",
            "BATCH_ASYNC_JOB_SESSIONTRACKCHECKIN",
            "RoboticsSociety_SessionTrackCheckin",
            120,
            2,
            1.75,
            88.8,
            "SessionTrackCheckin_KeynotePlenary_workshop_lab_cap_Evt021"
        ));
        return entries;
    }

    private static List<SessionTrackCheckinPolicyRule> loadStageBetaPolicies() {
        List<SessionTrackCheckinPolicyRule> entries = new ArrayList<>(22);
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_cme_credit_dwell_022",
            "cme_credit_dwell_researchcolloquium",
            "PDF_RENDER_POOL_SESSIONTRACKCHECKIN",
            "DesignCollective_SessionTrackCheckin",
            244,
            3,
            1.9,
            81.0,
            "SessionTrackCheckin_ResearchColloquium_cme_credit_dwell_Evt022"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_entry_exit_pair_023",
            "entry_exit_pair_opensourceday",
            "TX_PESSIMISTIC_SESSIONTRACKCHECKIN",
            "CloudNativeChapter_SessionTrackCheckin",
            33,
            4,
            2.05,
            93.5,
            "SessionTrackCheckin_OpenSourceDay_entry_exit_pair_Evt023"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_room_utilization_024",
            "room_utilization_keynoteplenary",
            "INDEX_COVERED_SESSIONTRACKCHECKIN",
            "EngineeringGuild_SessionTrackCheckin",
            52,
            5,
            1.0,
            97.0,
            "SessionTrackCheckin_KeynotePlenary_room_utilization_Evt024"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_headcount_export_025",
            "headcount_export_paneldebate",
            "WS_FANOUT_SHARD_SESSIONTRACKCHECKIN",
            "CyberDefenseLab_SessionTrackCheckin",
            81,
            1,
            1.15,
            93.8,
            "SessionTrackCheckin_PanelDebate_headcount_export_Evt025"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_workshop_lab_cap_026",
            "workshop_lab_cap_campushackathon",
            "BATCH_ASYNC_JOB_SESSIONTRACKCHECKIN",
            "DebateUnion_SessionTrackCheckin",
            140,
            2,
            1.3,
            90.0,
            "SessionTrackCheckin_CampusHackathon_workshop_lab_cap_Evt026"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_cme_credit_dwell_027",
            "cme_credit_dwell_workshoplab",
            "SANDBOX_WEBHOOK_SESSIONTRACKCHECKIN",
            "DesignCollective_SessionTrackCheckin",
            204,
            3,
            1.45,
            86.0,
            "SessionTrackCheckin_WorkshopLab_cme_credit_dwell_Evt027"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_entry_exit_pair_028",
            "entry_exit_pair_careerexpo",
            "PDF_RENDER_POOL_SESSIONTRACKCHECKIN",
            "CloudNativeChapter_SessionTrackCheckin",
            268,
            4,
            1.6,
            81.0,
            "SessionTrackCheckin_CareerExpo_entry_exit_pair_Evt028"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_room_utilization_029",
            "room_utilization_alumnisummit",
            "TX_PESSIMISTIC_SESSIONTRACKCHECKIN",
            "EngineeringGuild_SessionTrackCheckin",
            57,
            5,
            1.75,
            93.5,
            "SessionTrackCheckin_AlumniSummit_room_utilization_Evt029"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_headcount_export_030",
            "headcount_export_founderpitch",
            "INDEX_COVERED_SESSIONTRACKCHECKIN",
            "CyberDefenseLab_SessionTrackCheckin",
            76,
            1,
            1.9,
            97.0,
            "SessionTrackCheckin_FounderPitch_headcount_export_Evt030"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_workshop_lab_cap_031",
            "workshop_lab_cap_volunteerdrive",
            "WS_FANOUT_SHARD_SESSIONTRACKCHECKIN",
            "DebateUnion_SessionTrackCheckin",
            105,
            2,
            2.05,
            93.8,
            "SessionTrackCheckin_VolunteerDrive_workshop_lab_cap_Evt031"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_cme_credit_dwell_032",
            "cme_credit_dwell_cluborientation",
            "BATCH_ASYNC_JOB_SESSIONTRACKCHECKIN",
            "DesignCollective_SessionTrackCheckin",
            164,
            3,
            1.0,
            90.0,
            "SessionTrackCheckin_ClubOrientation_cme_credit_dwell_Evt032"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_entry_exit_pair_033",
            "entry_exit_pair_certificationexam",
            "SANDBOX_WEBHOOK_SESSIONTRACKCHECKIN",
            "CloudNativeChapter_SessionTrackCheckin",
            228,
            4,
            1.15,
            86.0,
            "SessionTrackCheckin_CertificationExam_entry_exit_pair_Evt033"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_room_utilization_034",
            "room_utilization_techsymposium",
            "PDF_RENDER_POOL_SESSIONTRACKCHECKIN",
            "EngineeringGuild_SessionTrackCheckin",
            292,
            5,
            1.3,
            81.0,
            "SessionTrackCheckin_TechSymposium_room_utilization_Evt034"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_headcount_export_035",
            "headcount_export_culturalfest",
            "TX_PESSIMISTIC_SESSIONTRACKCHECKIN",
            "CyberDefenseLab_SessionTrackCheckin",
            81,
            1,
            1.45,
            93.5,
            "SessionTrackCheckin_CulturalFest_headcount_export_Evt035"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_workshop_lab_cap_036",
            "workshop_lab_cap_sportsleague",
            "INDEX_COVERED_SESSIONTRACKCHECKIN",
            "DebateUnion_SessionTrackCheckin",
            100,
            2,
            1.6,
            97.0,
            "SessionTrackCheckin_SportsLeague_workshop_lab_cap_Evt036"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_cme_credit_dwell_037",
            "cme_credit_dwell_researchcolloquium",
            "WS_FANOUT_SHARD_SESSIONTRACKCHECKIN",
            "DesignCollective_SessionTrackCheckin",
            129,
            3,
            1.75,
            93.8,
            "SessionTrackCheckin_ResearchColloquium_cme_credit_dwell_Evt037"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_entry_exit_pair_038",
            "entry_exit_pair_opensourceday",
            "BATCH_ASYNC_JOB_SESSIONTRACKCHECKIN",
            "CloudNativeChapter_SessionTrackCheckin",
            188,
            4,
            1.9,
            90.0,
            "SessionTrackCheckin_OpenSourceDay_entry_exit_pair_Evt038"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_room_utilization_039",
            "room_utilization_keynoteplenary",
            "SANDBOX_WEBHOOK_SESSIONTRACKCHECKIN",
            "EngineeringGuild_SessionTrackCheckin",
            252,
            5,
            2.05,
            86.0,
            "SessionTrackCheckin_KeynotePlenary_room_utilization_Evt039"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_headcount_export_040",
            "headcount_export_paneldebate",
            "PDF_RENDER_POOL_SESSIONTRACKCHECKIN",
            "CyberDefenseLab_SessionTrackCheckin",
            316,
            1,
            1.0,
            81.0,
            "SessionTrackCheckin_PanelDebate_headcount_export_Evt040"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_workshop_lab_cap_041",
            "workshop_lab_cap_campushackathon",
            "TX_PESSIMISTIC_SESSIONTRACKCHECKIN",
            "DebateUnion_SessionTrackCheckin",
            105,
            2,
            1.15,
            93.5,
            "SessionTrackCheckin_CampusHackathon_workshop_lab_cap_Evt041"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_cme_credit_dwell_042",
            "cme_credit_dwell_workshoplab",
            "INDEX_COVERED_SESSIONTRACKCHECKIN",
            "DesignCollective_SessionTrackCheckin",
            40,
            3,
            1.3,
            97.0,
            "SessionTrackCheckin_WorkshopLab_cme_credit_dwell_Evt042"
        ));
        return entries;
    }

    private static List<SessionTrackCheckinPolicyRule> loadStageGammaPolicies() {
        List<SessionTrackCheckinPolicyRule> entries = new ArrayList<>(22);
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_entry_exit_pair_043",
            "entry_exit_pair_paneldebate",
            "BATCH_ASYNC_JOB_SESSIONTRACKCHECKIN",
            "FinTechForum_SessionTrackCheckin",
            124,
            4,
            1.45,
            91.2,
            "SessionTrackCheckin_PanelDebate_entry_exit_pair_Evt043"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_room_utilization_044",
            "room_utilization_campushackathon",
            "SANDBOX_WEBHOOK_SESSIONTRACKCHECKIN",
            "EntrepreneurCell_SessionTrackCheckin",
            188,
            5,
            1.6,
            87.2,
            "SessionTrackCheckin_CampusHackathon_room_utilization_Evt044"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_headcount_export_045",
            "headcount_export_workshoplab",
            "PDF_RENDER_POOL_SESSIONTRACKCHECKIN",
            "RoboticsSociety_SessionTrackCheckin",
            252,
            1,
            1.75,
            82.2,
            "SessionTrackCheckin_WorkshopLab_headcount_export_Evt045"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_workshop_lab_cap_046",
            "workshop_lab_cap_careerexpo",
            "TX_PESSIMISTIC_SESSIONTRACKCHECKIN",
            "DataScienceClub_SessionTrackCheckin",
            41,
            2,
            1.9,
            94.7,
            "SessionTrackCheckin_CareerExpo_workshop_lab_cap_Evt046"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_cme_credit_dwell_047",
            "cme_credit_dwell_alumnisummit",
            "INDEX_COVERED_SESSIONTRACKCHECKIN",
            "AthleticsCouncil_SessionTrackCheckin",
            60,
            3,
            2.05,
            91.2,
            "SessionTrackCheckin_AlumniSummit_cme_credit_dwell_Evt047"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_entry_exit_pair_048",
            "entry_exit_pair_founderpitch",
            "WS_FANOUT_SHARD_SESSIONTRACKCHECKIN",
            "FinTechForum_SessionTrackCheckin",
            89,
            4,
            1.0,
            95.0,
            "SessionTrackCheckin_FounderPitch_entry_exit_pair_Evt048"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_room_utilization_049",
            "room_utilization_volunteerdrive",
            "BATCH_ASYNC_JOB_SESSIONTRACKCHECKIN",
            "EntrepreneurCell_SessionTrackCheckin",
            148,
            5,
            1.15,
            91.2,
            "SessionTrackCheckin_VolunteerDrive_room_utilization_Evt049"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_headcount_export_050",
            "headcount_export_cluborientation",
            "SANDBOX_WEBHOOK_SESSIONTRACKCHECKIN",
            "RoboticsSociety_SessionTrackCheckin",
            212,
            1,
            1.3,
            87.2,
            "SessionTrackCheckin_ClubOrientation_headcount_export_Evt050"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_workshop_lab_cap_051",
            "workshop_lab_cap_certificationexam",
            "PDF_RENDER_POOL_SESSIONTRACKCHECKIN",
            "DataScienceClub_SessionTrackCheckin",
            276,
            2,
            1.45,
            82.2,
            "SessionTrackCheckin_CertificationExam_workshop_lab_cap_Evt051"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_cme_credit_dwell_052",
            "cme_credit_dwell_techsymposium",
            "TX_PESSIMISTIC_SESSIONTRACKCHECKIN",
            "AthleticsCouncil_SessionTrackCheckin",
            65,
            3,
            1.6,
            94.7,
            "SessionTrackCheckin_TechSymposium_cme_credit_dwell_Evt052"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_entry_exit_pair_053",
            "entry_exit_pair_culturalfest",
            "INDEX_COVERED_SESSIONTRACKCHECKIN",
            "FinTechForum_SessionTrackCheckin",
            84,
            4,
            1.75,
            91.2,
            "SessionTrackCheckin_CulturalFest_entry_exit_pair_Evt053"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_room_utilization_054",
            "room_utilization_sportsleague",
            "WS_FANOUT_SHARD_SESSIONTRACKCHECKIN",
            "EntrepreneurCell_SessionTrackCheckin",
            113,
            5,
            1.9,
            95.0,
            "SessionTrackCheckin_SportsLeague_room_utilization_Evt054"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_headcount_export_055",
            "headcount_export_researchcolloquium",
            "BATCH_ASYNC_JOB_SESSIONTRACKCHECKIN",
            "RoboticsSociety_SessionTrackCheckin",
            172,
            1,
            2.05,
            91.2,
            "SessionTrackCheckin_ResearchColloquium_headcount_export_Evt055"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_workshop_lab_cap_056",
            "workshop_lab_cap_opensourceday",
            "SANDBOX_WEBHOOK_SESSIONTRACKCHECKIN",
            "DataScienceClub_SessionTrackCheckin",
            236,
            2,
            1.0,
            87.2,
            "SessionTrackCheckin_OpenSourceDay_workshop_lab_cap_Evt056"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_cme_credit_dwell_057",
            "cme_credit_dwell_keynoteplenary",
            "PDF_RENDER_POOL_SESSIONTRACKCHECKIN",
            "AthleticsCouncil_SessionTrackCheckin",
            300,
            3,
            1.15,
            82.2,
            "SessionTrackCheckin_KeynotePlenary_cme_credit_dwell_Evt057"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_entry_exit_pair_058",
            "entry_exit_pair_paneldebate",
            "TX_PESSIMISTIC_SESSIONTRACKCHECKIN",
            "FinTechForum_SessionTrackCheckin",
            89,
            4,
            1.3,
            94.7,
            "SessionTrackCheckin_PanelDebate_entry_exit_pair_Evt058"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_room_utilization_059",
            "room_utilization_campushackathon",
            "INDEX_COVERED_SESSIONTRACKCHECKIN",
            "EntrepreneurCell_SessionTrackCheckin",
            108,
            5,
            1.45,
            91.2,
            "SessionTrackCheckin_CampusHackathon_room_utilization_Evt059"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_headcount_export_060",
            "headcount_export_workshoplab",
            "WS_FANOUT_SHARD_SESSIONTRACKCHECKIN",
            "RoboticsSociety_SessionTrackCheckin",
            137,
            1,
            1.6,
            95.0,
            "SessionTrackCheckin_WorkshopLab_headcount_export_Evt060"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_workshop_lab_cap_061",
            "workshop_lab_cap_careerexpo",
            "BATCH_ASYNC_JOB_SESSIONTRACKCHECKIN",
            "DataScienceClub_SessionTrackCheckin",
            196,
            2,
            1.75,
            91.2,
            "SessionTrackCheckin_CareerExpo_workshop_lab_cap_Evt061"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_cme_credit_dwell_062",
            "cme_credit_dwell_alumnisummit",
            "SANDBOX_WEBHOOK_SESSIONTRACKCHECKIN",
            "AthleticsCouncil_SessionTrackCheckin",
            260,
            3,
            1.9,
            87.2,
            "SessionTrackCheckin_AlumniSummit_cme_credit_dwell_Evt062"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_entry_exit_pair_063",
            "entry_exit_pair_founderpitch",
            "PDF_RENDER_POOL_SESSIONTRACKCHECKIN",
            "FinTechForum_SessionTrackCheckin",
            240,
            4,
            2.05,
            82.2,
            "SessionTrackCheckin_FounderPitch_entry_exit_pair_Evt063"
        ));
        return entries;
    }

    private static List<SessionTrackCheckinPolicyRule> loadStageDeltaPolicies() {
        List<SessionTrackCheckinPolicyRule> entries = new ArrayList<>(22);
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_room_utilization_064",
            "room_utilization_careerexpo",
            "INDEX_COVERED_SESSIONTRACKCHECKIN",
            "CyberDefenseLab_SessionTrackCheckin",
            44,
            5,
            1.0,
            92.4,
            "SessionTrackCheckin_CareerExpo_room_utilization_Evt064"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_headcount_export_065",
            "headcount_export_alumnisummit",
            "WS_FANOUT_SHARD_SESSIONTRACKCHECKIN",
            "DebateUnion_SessionTrackCheckin",
            73,
            1,
            1.15,
            89.0,
            "SessionTrackCheckin_AlumniSummit_headcount_export_Evt065"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_workshop_lab_cap_066",
            "workshop_lab_cap_founderpitch",
            "BATCH_ASYNC_JOB_SESSIONTRACKCHECKIN",
            "DesignCollective_SessionTrackCheckin",
            132,
            2,
            1.3,
            92.4,
            "SessionTrackCheckin_FounderPitch_workshop_lab_cap_Evt066"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_cme_credit_dwell_067",
            "cme_credit_dwell_volunteerdrive",
            "SANDBOX_WEBHOOK_SESSIONTRACKCHECKIN",
            "CloudNativeChapter_SessionTrackCheckin",
            196,
            3,
            1.45,
            88.4,
            "SessionTrackCheckin_VolunteerDrive_cme_credit_dwell_Evt067"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_entry_exit_pair_068",
            "entry_exit_pair_cluborientation",
            "PDF_RENDER_POOL_SESSIONTRACKCHECKIN",
            "EngineeringGuild_SessionTrackCheckin",
            260,
            4,
            1.6,
            83.4,
            "SessionTrackCheckin_ClubOrientation_entry_exit_pair_Evt068"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_room_utilization_069",
            "room_utilization_certificationexam",
            "TX_PESSIMISTIC_SESSIONTRACKCHECKIN",
            "CyberDefenseLab_SessionTrackCheckin",
            49,
            5,
            1.75,
            95.9,
            "SessionTrackCheckin_CertificationExam_room_utilization_Evt069"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_headcount_export_070",
            "headcount_export_techsymposium",
            "INDEX_COVERED_SESSIONTRACKCHECKIN",
            "DebateUnion_SessionTrackCheckin",
            68,
            1,
            1.9,
            92.4,
            "SessionTrackCheckin_TechSymposium_headcount_export_Evt070"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_workshop_lab_cap_071",
            "workshop_lab_cap_culturalfest",
            "WS_FANOUT_SHARD_SESSIONTRACKCHECKIN",
            "DesignCollective_SessionTrackCheckin",
            97,
            2,
            2.05,
            89.0,
            "SessionTrackCheckin_CulturalFest_workshop_lab_cap_Evt071"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_cme_credit_dwell_072",
            "cme_credit_dwell_sportsleague",
            "BATCH_ASYNC_JOB_SESSIONTRACKCHECKIN",
            "CloudNativeChapter_SessionTrackCheckin",
            156,
            3,
            1.0,
            92.4,
            "SessionTrackCheckin_SportsLeague_cme_credit_dwell_Evt072"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_entry_exit_pair_073",
            "entry_exit_pair_researchcolloquium",
            "SANDBOX_WEBHOOK_SESSIONTRACKCHECKIN",
            "EngineeringGuild_SessionTrackCheckin",
            220,
            4,
            1.15,
            88.4,
            "SessionTrackCheckin_ResearchColloquium_entry_exit_pair_Evt073"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_room_utilization_074",
            "room_utilization_opensourceday",
            "PDF_RENDER_POOL_SESSIONTRACKCHECKIN",
            "CyberDefenseLab_SessionTrackCheckin",
            284,
            5,
            1.3,
            83.4,
            "SessionTrackCheckin_OpenSourceDay_room_utilization_Evt074"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_headcount_export_075",
            "headcount_export_keynoteplenary",
            "TX_PESSIMISTIC_SESSIONTRACKCHECKIN",
            "DebateUnion_SessionTrackCheckin",
            73,
            1,
            1.45,
            95.9,
            "SessionTrackCheckin_KeynotePlenary_headcount_export_Evt075"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_workshop_lab_cap_076",
            "workshop_lab_cap_paneldebate",
            "INDEX_COVERED_SESSIONTRACKCHECKIN",
            "DesignCollective_SessionTrackCheckin",
            92,
            2,
            1.6,
            92.4,
            "SessionTrackCheckin_PanelDebate_workshop_lab_cap_Evt076"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_cme_credit_dwell_077",
            "cme_credit_dwell_campushackathon",
            "WS_FANOUT_SHARD_SESSIONTRACKCHECKIN",
            "CloudNativeChapter_SessionTrackCheckin",
            121,
            3,
            1.75,
            89.0,
            "SessionTrackCheckin_CampusHackathon_cme_credit_dwell_Evt077"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_entry_exit_pair_078",
            "entry_exit_pair_workshoplab",
            "BATCH_ASYNC_JOB_SESSIONTRACKCHECKIN",
            "EngineeringGuild_SessionTrackCheckin",
            180,
            4,
            1.9,
            92.4,
            "SessionTrackCheckin_WorkshopLab_entry_exit_pair_Evt078"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_room_utilization_079",
            "room_utilization_careerexpo",
            "SANDBOX_WEBHOOK_SESSIONTRACKCHECKIN",
            "CyberDefenseLab_SessionTrackCheckin",
            244,
            5,
            2.05,
            88.4,
            "SessionTrackCheckin_CareerExpo_room_utilization_Evt079"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_headcount_export_080",
            "headcount_export_alumnisummit",
            "PDF_RENDER_POOL_SESSIONTRACKCHECKIN",
            "DebateUnion_SessionTrackCheckin",
            308,
            1,
            1.0,
            83.4,
            "SessionTrackCheckin_AlumniSummit_headcount_export_Evt080"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_workshop_lab_cap_081",
            "workshop_lab_cap_founderpitch",
            "TX_PESSIMISTIC_SESSIONTRACKCHECKIN",
            "DesignCollective_SessionTrackCheckin",
            97,
            2,
            1.15,
            95.9,
            "SessionTrackCheckin_FounderPitch_workshop_lab_cap_Evt081"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_cme_credit_dwell_082",
            "cme_credit_dwell_volunteerdrive",
            "INDEX_COVERED_SESSIONTRACKCHECKIN",
            "CloudNativeChapter_SessionTrackCheckin",
            116,
            3,
            1.3,
            92.4,
            "SessionTrackCheckin_VolunteerDrive_cme_credit_dwell_Evt082"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_entry_exit_pair_083",
            "entry_exit_pair_cluborientation",
            "WS_FANOUT_SHARD_SESSIONTRACKCHECKIN",
            "EngineeringGuild_SessionTrackCheckin",
            145,
            4,
            1.45,
            89.0,
            "SessionTrackCheckin_ClubOrientation_entry_exit_pair_Evt083"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_room_utilization_084",
            "room_utilization_certificationexam",
            "BATCH_ASYNC_JOB_SESSIONTRACKCHECKIN",
            "CyberDefenseLab_SessionTrackCheckin",
            120,
            5,
            1.6,
            92.4,
            "SessionTrackCheckin_CertificationExam_room_utilization_Evt084"
        ));
        return entries;
    }

    private static List<SessionTrackCheckinPolicyRule> loadStageEpsilonPolicies() {
        List<SessionTrackCheckinPolicyRule> entries = new ArrayList<>(22);
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_headcount_export_085",
            "headcount_export_volunteerdrive",
            "PDF_RENDER_POOL_SESSIONTRACKCHECKIN",
            "DataScienceClub_SessionTrackCheckin",
            244,
            1,
            1.75,
            84.6,
            "SessionTrackCheckin_VolunteerDrive_headcount_export_Evt085"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_workshop_lab_cap_086",
            "workshop_lab_cap_cluborientation",
            "TX_PESSIMISTIC_SESSIONTRACKCHECKIN",
            "AthleticsCouncil_SessionTrackCheckin",
            33,
            2,
            1.9,
            97.0,
            "SessionTrackCheckin_ClubOrientation_workshop_lab_cap_Evt086"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_cme_credit_dwell_087",
            "cme_credit_dwell_certificationexam",
            "INDEX_COVERED_SESSIONTRACKCHECKIN",
            "FinTechForum_SessionTrackCheckin",
            52,
            3,
            2.05,
            93.6,
            "SessionTrackCheckin_CertificationExam_cme_credit_dwell_Evt087"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_entry_exit_pair_088",
            "entry_exit_pair_techsymposium",
            "WS_FANOUT_SHARD_SESSIONTRACKCHECKIN",
            "EntrepreneurCell_SessionTrackCheckin",
            81,
            4,
            1.0,
            90.2,
            "SessionTrackCheckin_TechSymposium_entry_exit_pair_Evt088"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_room_utilization_089",
            "room_utilization_culturalfest",
            "BATCH_ASYNC_JOB_SESSIONTRACKCHECKIN",
            "RoboticsSociety_SessionTrackCheckin",
            140,
            5,
            1.15,
            86.4,
            "SessionTrackCheckin_CulturalFest_room_utilization_Evt089"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_headcount_export_090",
            "headcount_export_sportsleague",
            "SANDBOX_WEBHOOK_SESSIONTRACKCHECKIN",
            "DataScienceClub_SessionTrackCheckin",
            204,
            1,
            1.3,
            89.6,
            "SessionTrackCheckin_SportsLeague_headcount_export_Evt090"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_workshop_lab_cap_091",
            "workshop_lab_cap_researchcolloquium",
            "PDF_RENDER_POOL_SESSIONTRACKCHECKIN",
            "AthleticsCouncil_SessionTrackCheckin",
            268,
            2,
            1.45,
            84.6,
            "SessionTrackCheckin_ResearchColloquium_workshop_lab_cap_Evt091"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_cme_credit_dwell_092",
            "cme_credit_dwell_opensourceday",
            "TX_PESSIMISTIC_SESSIONTRACKCHECKIN",
            "FinTechForum_SessionTrackCheckin",
            57,
            3,
            1.6,
            97.0,
            "SessionTrackCheckin_OpenSourceDay_cme_credit_dwell_Evt092"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_entry_exit_pair_093",
            "entry_exit_pair_keynoteplenary",
            "INDEX_COVERED_SESSIONTRACKCHECKIN",
            "EntrepreneurCell_SessionTrackCheckin",
            76,
            4,
            1.75,
            93.6,
            "SessionTrackCheckin_KeynotePlenary_entry_exit_pair_Evt093"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_room_utilization_094",
            "room_utilization_paneldebate",
            "WS_FANOUT_SHARD_SESSIONTRACKCHECKIN",
            "RoboticsSociety_SessionTrackCheckin",
            105,
            5,
            1.9,
            90.2,
            "SessionTrackCheckin_PanelDebate_room_utilization_Evt094"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_headcount_export_095",
            "headcount_export_campushackathon",
            "BATCH_ASYNC_JOB_SESSIONTRACKCHECKIN",
            "DataScienceClub_SessionTrackCheckin",
            164,
            1,
            2.05,
            86.4,
            "SessionTrackCheckin_CampusHackathon_headcount_export_Evt095"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_workshop_lab_cap_096",
            "workshop_lab_cap_workshoplab",
            "SANDBOX_WEBHOOK_SESSIONTRACKCHECKIN",
            "AthleticsCouncil_SessionTrackCheckin",
            228,
            2,
            1.0,
            89.6,
            "SessionTrackCheckin_WorkshopLab_workshop_lab_cap_Evt096"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_cme_credit_dwell_097",
            "cme_credit_dwell_careerexpo",
            "PDF_RENDER_POOL_SESSIONTRACKCHECKIN",
            "FinTechForum_SessionTrackCheckin",
            292,
            3,
            1.15,
            84.6,
            "SessionTrackCheckin_CareerExpo_cme_credit_dwell_Evt097"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_entry_exit_pair_098",
            "entry_exit_pair_alumnisummit",
            "TX_PESSIMISTIC_SESSIONTRACKCHECKIN",
            "EntrepreneurCell_SessionTrackCheckin",
            81,
            4,
            1.3,
            97.0,
            "SessionTrackCheckin_AlumniSummit_entry_exit_pair_Evt098"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_room_utilization_099",
            "room_utilization_founderpitch",
            "INDEX_COVERED_SESSIONTRACKCHECKIN",
            "RoboticsSociety_SessionTrackCheckin",
            100,
            5,
            1.45,
            93.6,
            "SessionTrackCheckin_FounderPitch_room_utilization_Evt099"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_headcount_export_100",
            "headcount_export_volunteerdrive",
            "WS_FANOUT_SHARD_SESSIONTRACKCHECKIN",
            "DataScienceClub_SessionTrackCheckin",
            129,
            1,
            1.6,
            90.2,
            "SessionTrackCheckin_VolunteerDrive_headcount_export_Evt100"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_workshop_lab_cap_101",
            "workshop_lab_cap_cluborientation",
            "BATCH_ASYNC_JOB_SESSIONTRACKCHECKIN",
            "AthleticsCouncil_SessionTrackCheckin",
            188,
            2,
            1.75,
            86.4,
            "SessionTrackCheckin_ClubOrientation_workshop_lab_cap_Evt101"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_cme_credit_dwell_102",
            "cme_credit_dwell_certificationexam",
            "SANDBOX_WEBHOOK_SESSIONTRACKCHECKIN",
            "FinTechForum_SessionTrackCheckin",
            252,
            3,
            1.9,
            89.6,
            "SessionTrackCheckin_CertificationExam_cme_credit_dwell_Evt102"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_entry_exit_pair_103",
            "entry_exit_pair_techsymposium",
            "PDF_RENDER_POOL_SESSIONTRACKCHECKIN",
            "EntrepreneurCell_SessionTrackCheckin",
            316,
            4,
            2.05,
            84.6,
            "SessionTrackCheckin_TechSymposium_entry_exit_pair_Evt103"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_room_utilization_104",
            "room_utilization_culturalfest",
            "TX_PESSIMISTIC_SESSIONTRACKCHECKIN",
            "RoboticsSociety_SessionTrackCheckin",
            105,
            5,
            1.0,
            97.0,
            "SessionTrackCheckin_CulturalFest_room_utilization_Evt104"
        ));
        entries.add(new SessionTrackCheckinPolicyRule(
            "es_session_track_checkin_headcount_export_105",
            "headcount_export_sportsleague",
            "INDEX_COVERED_SESSIONTRACKCHECKIN",
            "DataScienceClub_SessionTrackCheckin",
            40,
            1,
            1.15,
            93.6,
            "SessionTrackCheckin_SportsLeague_headcount_export_Evt105"
        ));
        return entries;
    }

    public double computeSessionTrackCheckinWorkshopLabCapSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SessionTrackCheckin.workshop_lab_cap");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeSessionTrackCheckinCmeCreditDwellSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SessionTrackCheckin.cme_credit_dwell");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeSessionTrackCheckinEntryExitPairSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SessionTrackCheckin.entry_exit_pair");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeSessionTrackCheckinRoomUtilizationSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SessionTrackCheckin.room_utilization");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeSessionTrackCheckinHeadcountExportSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SessionTrackCheckin.headcount_export");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
