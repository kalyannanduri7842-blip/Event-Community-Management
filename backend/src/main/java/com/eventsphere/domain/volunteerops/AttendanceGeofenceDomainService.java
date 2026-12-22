package com.eventsphere.domain.volunteerops;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class AttendanceGeofenceDomainService {

    public record AttendanceGeofencePolicyRule(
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

    public record AttendanceGeofenceAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<AttendanceGeofencePolicyRule> violations
    ) {}

    private final Map<String, AttendanceGeofencePolicyRule> policyCatalog = new LinkedHashMap<>();

    public AttendanceGeofenceDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<AttendanceGeofencePolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public AttendanceGeofenceAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<AttendanceGeofencePolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new AttendanceGeofenceAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<AttendanceGeofencePolicyRule> loadStageAlphaPolicies() {
        List<AttendanceGeofencePolicyRule> entries = new ArrayList<>(22);
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_kiosk_qr_clockin_001",
            "kiosk_qr_clockin_techsymposium",
            "INDEX_COVERED_ATTENDANCEGEOFENCE",
            "RoboticsSociety_AttendanceGeofence",
            44,
            2,
            1.15,
            96.0,
            "AttendanceGeofence_TechSymposium_kiosk_qr_clockin_Evt001"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_late_grace_10m_002",
            "late_grace_10m_culturalfest",
            "WS_FANOUT_SHARD_ATTENDANCEGEOFENCE",
            "DataScienceClub_AttendanceGeofence",
            73,
            3,
            1.3,
            92.6,
            "AttendanceGeofence_CulturalFest_late_grace_10m_Evt002"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_break_punch_audit_003",
            "break_punch_audit_sportsleague",
            "BATCH_ASYNC_JOB_ATTENDANCEGEOFENCE",
            "AthleticsCouncil_AttendanceGeofence",
            132,
            4,
            1.45,
            88.8,
            "AttendanceGeofence_SportsLeague_break_punch_audit_Evt003"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_relief_handover_004",
            "relief_handover_researchcolloquium",
            "SANDBOX_WEBHOOK_ATTENDANCEGEOFENCE",
            "FinTechForum_AttendanceGeofence",
            196,
            5,
            1.6,
            84.8,
            "AttendanceGeofence_ResearchColloquium_relief_handover_Evt004"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_overtime_cap_005",
            "overtime_cap_opensourceday",
            "PDF_RENDER_POOL_ATTENDANCEGEOFENCE",
            "EntrepreneurCell_AttendanceGeofence",
            260,
            1,
            1.75,
            79.8,
            "AttendanceGeofence_OpenSourceDay_overtime_cap_Evt005"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_kiosk_qr_clockin_006",
            "kiosk_qr_clockin_keynoteplenary",
            "TX_PESSIMISTIC_ATTENDANCEGEOFENCE",
            "RoboticsSociety_AttendanceGeofence",
            49,
            2,
            1.9,
            97.0,
            "AttendanceGeofence_KeynotePlenary_kiosk_qr_clockin_Evt006"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_late_grace_10m_007",
            "late_grace_10m_paneldebate",
            "INDEX_COVERED_ATTENDANCEGEOFENCE",
            "DataScienceClub_AttendanceGeofence",
            68,
            3,
            2.05,
            96.0,
            "AttendanceGeofence_PanelDebate_late_grace_10m_Evt007"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_break_punch_audit_008",
            "break_punch_audit_campushackathon",
            "WS_FANOUT_SHARD_ATTENDANCEGEOFENCE",
            "AthleticsCouncil_AttendanceGeofence",
            97,
            4,
            1.0,
            92.6,
            "AttendanceGeofence_CampusHackathon_break_punch_audit_Evt008"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_relief_handover_009",
            "relief_handover_workshoplab",
            "BATCH_ASYNC_JOB_ATTENDANCEGEOFENCE",
            "FinTechForum_AttendanceGeofence",
            156,
            5,
            1.15,
            88.8,
            "AttendanceGeofence_WorkshopLab_relief_handover_Evt009"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_overtime_cap_010",
            "overtime_cap_careerexpo",
            "SANDBOX_WEBHOOK_ATTENDANCEGEOFENCE",
            "EntrepreneurCell_AttendanceGeofence",
            220,
            1,
            1.3,
            84.8,
            "AttendanceGeofence_CareerExpo_overtime_cap_Evt010"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_kiosk_qr_clockin_011",
            "kiosk_qr_clockin_alumnisummit",
            "PDF_RENDER_POOL_ATTENDANCEGEOFENCE",
            "RoboticsSociety_AttendanceGeofence",
            284,
            2,
            1.45,
            79.8,
            "AttendanceGeofence_AlumniSummit_kiosk_qr_clockin_Evt011"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_late_grace_10m_012",
            "late_grace_10m_founderpitch",
            "TX_PESSIMISTIC_ATTENDANCEGEOFENCE",
            "DataScienceClub_AttendanceGeofence",
            73,
            3,
            1.6,
            97.0,
            "AttendanceGeofence_FounderPitch_late_grace_10m_Evt012"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_break_punch_audit_013",
            "break_punch_audit_volunteerdrive",
            "INDEX_COVERED_ATTENDANCEGEOFENCE",
            "AthleticsCouncil_AttendanceGeofence",
            92,
            4,
            1.75,
            96.0,
            "AttendanceGeofence_VolunteerDrive_break_punch_audit_Evt013"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_relief_handover_014",
            "relief_handover_cluborientation",
            "WS_FANOUT_SHARD_ATTENDANCEGEOFENCE",
            "FinTechForum_AttendanceGeofence",
            121,
            5,
            1.9,
            92.6,
            "AttendanceGeofence_ClubOrientation_relief_handover_Evt014"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_overtime_cap_015",
            "overtime_cap_certificationexam",
            "BATCH_ASYNC_JOB_ATTENDANCEGEOFENCE",
            "EntrepreneurCell_AttendanceGeofence",
            180,
            1,
            2.05,
            88.8,
            "AttendanceGeofence_CertificationExam_overtime_cap_Evt015"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_kiosk_qr_clockin_016",
            "kiosk_qr_clockin_techsymposium",
            "SANDBOX_WEBHOOK_ATTENDANCEGEOFENCE",
            "RoboticsSociety_AttendanceGeofence",
            244,
            2,
            1.0,
            84.8,
            "AttendanceGeofence_TechSymposium_kiosk_qr_clockin_Evt016"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_late_grace_10m_017",
            "late_grace_10m_culturalfest",
            "PDF_RENDER_POOL_ATTENDANCEGEOFENCE",
            "DataScienceClub_AttendanceGeofence",
            308,
            3,
            1.15,
            79.8,
            "AttendanceGeofence_CulturalFest_late_grace_10m_Evt017"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_break_punch_audit_018",
            "break_punch_audit_sportsleague",
            "TX_PESSIMISTIC_ATTENDANCEGEOFENCE",
            "AthleticsCouncil_AttendanceGeofence",
            97,
            4,
            1.3,
            97.0,
            "AttendanceGeofence_SportsLeague_break_punch_audit_Evt018"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_relief_handover_019",
            "relief_handover_researchcolloquium",
            "INDEX_COVERED_ATTENDANCEGEOFENCE",
            "FinTechForum_AttendanceGeofence",
            116,
            5,
            1.45,
            96.0,
            "AttendanceGeofence_ResearchColloquium_relief_handover_Evt019"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_overtime_cap_020",
            "overtime_cap_opensourceday",
            "WS_FANOUT_SHARD_ATTENDANCEGEOFENCE",
            "EntrepreneurCell_AttendanceGeofence",
            145,
            1,
            1.6,
            92.6,
            "AttendanceGeofence_OpenSourceDay_overtime_cap_Evt020"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_kiosk_qr_clockin_021",
            "kiosk_qr_clockin_keynoteplenary",
            "BATCH_ASYNC_JOB_ATTENDANCEGEOFENCE",
            "RoboticsSociety_AttendanceGeofence",
            120,
            2,
            1.75,
            88.8,
            "AttendanceGeofence_KeynotePlenary_kiosk_qr_clockin_Evt021"
        ));
        return entries;
    }

    private static List<AttendanceGeofencePolicyRule> loadStageBetaPolicies() {
        List<AttendanceGeofencePolicyRule> entries = new ArrayList<>(22);
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_late_grace_10m_022",
            "late_grace_10m_researchcolloquium",
            "PDF_RENDER_POOL_ATTENDANCEGEOFENCE",
            "DesignCollective_AttendanceGeofence",
            244,
            3,
            1.9,
            81.0,
            "AttendanceGeofence_ResearchColloquium_late_grace_10m_Evt022"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_break_punch_audit_023",
            "break_punch_audit_opensourceday",
            "TX_PESSIMISTIC_ATTENDANCEGEOFENCE",
            "CloudNativeChapter_AttendanceGeofence",
            33,
            4,
            2.05,
            93.5,
            "AttendanceGeofence_OpenSourceDay_break_punch_audit_Evt023"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_relief_handover_024",
            "relief_handover_keynoteplenary",
            "INDEX_COVERED_ATTENDANCEGEOFENCE",
            "EngineeringGuild_AttendanceGeofence",
            52,
            5,
            1.0,
            97.0,
            "AttendanceGeofence_KeynotePlenary_relief_handover_Evt024"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_overtime_cap_025",
            "overtime_cap_paneldebate",
            "WS_FANOUT_SHARD_ATTENDANCEGEOFENCE",
            "CyberDefenseLab_AttendanceGeofence",
            81,
            1,
            1.15,
            93.8,
            "AttendanceGeofence_PanelDebate_overtime_cap_Evt025"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_kiosk_qr_clockin_026",
            "kiosk_qr_clockin_campushackathon",
            "BATCH_ASYNC_JOB_ATTENDANCEGEOFENCE",
            "DebateUnion_AttendanceGeofence",
            140,
            2,
            1.3,
            90.0,
            "AttendanceGeofence_CampusHackathon_kiosk_qr_clockin_Evt026"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_late_grace_10m_027",
            "late_grace_10m_workshoplab",
            "SANDBOX_WEBHOOK_ATTENDANCEGEOFENCE",
            "DesignCollective_AttendanceGeofence",
            204,
            3,
            1.45,
            86.0,
            "AttendanceGeofence_WorkshopLab_late_grace_10m_Evt027"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_break_punch_audit_028",
            "break_punch_audit_careerexpo",
            "PDF_RENDER_POOL_ATTENDANCEGEOFENCE",
            "CloudNativeChapter_AttendanceGeofence",
            268,
            4,
            1.6,
            81.0,
            "AttendanceGeofence_CareerExpo_break_punch_audit_Evt028"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_relief_handover_029",
            "relief_handover_alumnisummit",
            "TX_PESSIMISTIC_ATTENDANCEGEOFENCE",
            "EngineeringGuild_AttendanceGeofence",
            57,
            5,
            1.75,
            93.5,
            "AttendanceGeofence_AlumniSummit_relief_handover_Evt029"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_overtime_cap_030",
            "overtime_cap_founderpitch",
            "INDEX_COVERED_ATTENDANCEGEOFENCE",
            "CyberDefenseLab_AttendanceGeofence",
            76,
            1,
            1.9,
            97.0,
            "AttendanceGeofence_FounderPitch_overtime_cap_Evt030"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_kiosk_qr_clockin_031",
            "kiosk_qr_clockin_volunteerdrive",
            "WS_FANOUT_SHARD_ATTENDANCEGEOFENCE",
            "DebateUnion_AttendanceGeofence",
            105,
            2,
            2.05,
            93.8,
            "AttendanceGeofence_VolunteerDrive_kiosk_qr_clockin_Evt031"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_late_grace_10m_032",
            "late_grace_10m_cluborientation",
            "BATCH_ASYNC_JOB_ATTENDANCEGEOFENCE",
            "DesignCollective_AttendanceGeofence",
            164,
            3,
            1.0,
            90.0,
            "AttendanceGeofence_ClubOrientation_late_grace_10m_Evt032"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_break_punch_audit_033",
            "break_punch_audit_certificationexam",
            "SANDBOX_WEBHOOK_ATTENDANCEGEOFENCE",
            "CloudNativeChapter_AttendanceGeofence",
            228,
            4,
            1.15,
            86.0,
            "AttendanceGeofence_CertificationExam_break_punch_audit_Evt033"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_relief_handover_034",
            "relief_handover_techsymposium",
            "PDF_RENDER_POOL_ATTENDANCEGEOFENCE",
            "EngineeringGuild_AttendanceGeofence",
            292,
            5,
            1.3,
            81.0,
            "AttendanceGeofence_TechSymposium_relief_handover_Evt034"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_overtime_cap_035",
            "overtime_cap_culturalfest",
            "TX_PESSIMISTIC_ATTENDANCEGEOFENCE",
            "CyberDefenseLab_AttendanceGeofence",
            81,
            1,
            1.45,
            93.5,
            "AttendanceGeofence_CulturalFest_overtime_cap_Evt035"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_kiosk_qr_clockin_036",
            "kiosk_qr_clockin_sportsleague",
            "INDEX_COVERED_ATTENDANCEGEOFENCE",
            "DebateUnion_AttendanceGeofence",
            100,
            2,
            1.6,
            97.0,
            "AttendanceGeofence_SportsLeague_kiosk_qr_clockin_Evt036"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_late_grace_10m_037",
            "late_grace_10m_researchcolloquium",
            "WS_FANOUT_SHARD_ATTENDANCEGEOFENCE",
            "DesignCollective_AttendanceGeofence",
            129,
            3,
            1.75,
            93.8,
            "AttendanceGeofence_ResearchColloquium_late_grace_10m_Evt037"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_break_punch_audit_038",
            "break_punch_audit_opensourceday",
            "BATCH_ASYNC_JOB_ATTENDANCEGEOFENCE",
            "CloudNativeChapter_AttendanceGeofence",
            188,
            4,
            1.9,
            90.0,
            "AttendanceGeofence_OpenSourceDay_break_punch_audit_Evt038"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_relief_handover_039",
            "relief_handover_keynoteplenary",
            "SANDBOX_WEBHOOK_ATTENDANCEGEOFENCE",
            "EngineeringGuild_AttendanceGeofence",
            252,
            5,
            2.05,
            86.0,
            "AttendanceGeofence_KeynotePlenary_relief_handover_Evt039"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_overtime_cap_040",
            "overtime_cap_paneldebate",
            "PDF_RENDER_POOL_ATTENDANCEGEOFENCE",
            "CyberDefenseLab_AttendanceGeofence",
            316,
            1,
            1.0,
            81.0,
            "AttendanceGeofence_PanelDebate_overtime_cap_Evt040"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_kiosk_qr_clockin_041",
            "kiosk_qr_clockin_campushackathon",
            "TX_PESSIMISTIC_ATTENDANCEGEOFENCE",
            "DebateUnion_AttendanceGeofence",
            105,
            2,
            1.15,
            93.5,
            "AttendanceGeofence_CampusHackathon_kiosk_qr_clockin_Evt041"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_late_grace_10m_042",
            "late_grace_10m_workshoplab",
            "INDEX_COVERED_ATTENDANCEGEOFENCE",
            "DesignCollective_AttendanceGeofence",
            40,
            3,
            1.3,
            97.0,
            "AttendanceGeofence_WorkshopLab_late_grace_10m_Evt042"
        ));
        return entries;
    }

    private static List<AttendanceGeofencePolicyRule> loadStageGammaPolicies() {
        List<AttendanceGeofencePolicyRule> entries = new ArrayList<>(22);
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_break_punch_audit_043",
            "break_punch_audit_paneldebate",
            "BATCH_ASYNC_JOB_ATTENDANCEGEOFENCE",
            "FinTechForum_AttendanceGeofence",
            124,
            4,
            1.45,
            91.2,
            "AttendanceGeofence_PanelDebate_break_punch_audit_Evt043"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_relief_handover_044",
            "relief_handover_campushackathon",
            "SANDBOX_WEBHOOK_ATTENDANCEGEOFENCE",
            "EntrepreneurCell_AttendanceGeofence",
            188,
            5,
            1.6,
            87.2,
            "AttendanceGeofence_CampusHackathon_relief_handover_Evt044"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_overtime_cap_045",
            "overtime_cap_workshoplab",
            "PDF_RENDER_POOL_ATTENDANCEGEOFENCE",
            "RoboticsSociety_AttendanceGeofence",
            252,
            1,
            1.75,
            82.2,
            "AttendanceGeofence_WorkshopLab_overtime_cap_Evt045"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_kiosk_qr_clockin_046",
            "kiosk_qr_clockin_careerexpo",
            "TX_PESSIMISTIC_ATTENDANCEGEOFENCE",
            "DataScienceClub_AttendanceGeofence",
            41,
            2,
            1.9,
            94.7,
            "AttendanceGeofence_CareerExpo_kiosk_qr_clockin_Evt046"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_late_grace_10m_047",
            "late_grace_10m_alumnisummit",
            "INDEX_COVERED_ATTENDANCEGEOFENCE",
            "AthleticsCouncil_AttendanceGeofence",
            60,
            3,
            2.05,
            91.2,
            "AttendanceGeofence_AlumniSummit_late_grace_10m_Evt047"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_break_punch_audit_048",
            "break_punch_audit_founderpitch",
            "WS_FANOUT_SHARD_ATTENDANCEGEOFENCE",
            "FinTechForum_AttendanceGeofence",
            89,
            4,
            1.0,
            95.0,
            "AttendanceGeofence_FounderPitch_break_punch_audit_Evt048"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_relief_handover_049",
            "relief_handover_volunteerdrive",
            "BATCH_ASYNC_JOB_ATTENDANCEGEOFENCE",
            "EntrepreneurCell_AttendanceGeofence",
            148,
            5,
            1.15,
            91.2,
            "AttendanceGeofence_VolunteerDrive_relief_handover_Evt049"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_overtime_cap_050",
            "overtime_cap_cluborientation",
            "SANDBOX_WEBHOOK_ATTENDANCEGEOFENCE",
            "RoboticsSociety_AttendanceGeofence",
            212,
            1,
            1.3,
            87.2,
            "AttendanceGeofence_ClubOrientation_overtime_cap_Evt050"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_kiosk_qr_clockin_051",
            "kiosk_qr_clockin_certificationexam",
            "PDF_RENDER_POOL_ATTENDANCEGEOFENCE",
            "DataScienceClub_AttendanceGeofence",
            276,
            2,
            1.45,
            82.2,
            "AttendanceGeofence_CertificationExam_kiosk_qr_clockin_Evt051"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_late_grace_10m_052",
            "late_grace_10m_techsymposium",
            "TX_PESSIMISTIC_ATTENDANCEGEOFENCE",
            "AthleticsCouncil_AttendanceGeofence",
            65,
            3,
            1.6,
            94.7,
            "AttendanceGeofence_TechSymposium_late_grace_10m_Evt052"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_break_punch_audit_053",
            "break_punch_audit_culturalfest",
            "INDEX_COVERED_ATTENDANCEGEOFENCE",
            "FinTechForum_AttendanceGeofence",
            84,
            4,
            1.75,
            91.2,
            "AttendanceGeofence_CulturalFest_break_punch_audit_Evt053"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_relief_handover_054",
            "relief_handover_sportsleague",
            "WS_FANOUT_SHARD_ATTENDANCEGEOFENCE",
            "EntrepreneurCell_AttendanceGeofence",
            113,
            5,
            1.9,
            95.0,
            "AttendanceGeofence_SportsLeague_relief_handover_Evt054"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_overtime_cap_055",
            "overtime_cap_researchcolloquium",
            "BATCH_ASYNC_JOB_ATTENDANCEGEOFENCE",
            "RoboticsSociety_AttendanceGeofence",
            172,
            1,
            2.05,
            91.2,
            "AttendanceGeofence_ResearchColloquium_overtime_cap_Evt055"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_kiosk_qr_clockin_056",
            "kiosk_qr_clockin_opensourceday",
            "SANDBOX_WEBHOOK_ATTENDANCEGEOFENCE",
            "DataScienceClub_AttendanceGeofence",
            236,
            2,
            1.0,
            87.2,
            "AttendanceGeofence_OpenSourceDay_kiosk_qr_clockin_Evt056"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_late_grace_10m_057",
            "late_grace_10m_keynoteplenary",
            "PDF_RENDER_POOL_ATTENDANCEGEOFENCE",
            "AthleticsCouncil_AttendanceGeofence",
            300,
            3,
            1.15,
            82.2,
            "AttendanceGeofence_KeynotePlenary_late_grace_10m_Evt057"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_break_punch_audit_058",
            "break_punch_audit_paneldebate",
            "TX_PESSIMISTIC_ATTENDANCEGEOFENCE",
            "FinTechForum_AttendanceGeofence",
            89,
            4,
            1.3,
            94.7,
            "AttendanceGeofence_PanelDebate_break_punch_audit_Evt058"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_relief_handover_059",
            "relief_handover_campushackathon",
            "INDEX_COVERED_ATTENDANCEGEOFENCE",
            "EntrepreneurCell_AttendanceGeofence",
            108,
            5,
            1.45,
            91.2,
            "AttendanceGeofence_CampusHackathon_relief_handover_Evt059"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_overtime_cap_060",
            "overtime_cap_workshoplab",
            "WS_FANOUT_SHARD_ATTENDANCEGEOFENCE",
            "RoboticsSociety_AttendanceGeofence",
            137,
            1,
            1.6,
            95.0,
            "AttendanceGeofence_WorkshopLab_overtime_cap_Evt060"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_kiosk_qr_clockin_061",
            "kiosk_qr_clockin_careerexpo",
            "BATCH_ASYNC_JOB_ATTENDANCEGEOFENCE",
            "DataScienceClub_AttendanceGeofence",
            196,
            2,
            1.75,
            91.2,
            "AttendanceGeofence_CareerExpo_kiosk_qr_clockin_Evt061"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_late_grace_10m_062",
            "late_grace_10m_alumnisummit",
            "SANDBOX_WEBHOOK_ATTENDANCEGEOFENCE",
            "AthleticsCouncil_AttendanceGeofence",
            260,
            3,
            1.9,
            87.2,
            "AttendanceGeofence_AlumniSummit_late_grace_10m_Evt062"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_break_punch_audit_063",
            "break_punch_audit_founderpitch",
            "PDF_RENDER_POOL_ATTENDANCEGEOFENCE",
            "FinTechForum_AttendanceGeofence",
            240,
            4,
            2.05,
            82.2,
            "AttendanceGeofence_FounderPitch_break_punch_audit_Evt063"
        ));
        return entries;
    }

    private static List<AttendanceGeofencePolicyRule> loadStageDeltaPolicies() {
        List<AttendanceGeofencePolicyRule> entries = new ArrayList<>(22);
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_relief_handover_064",
            "relief_handover_careerexpo",
            "INDEX_COVERED_ATTENDANCEGEOFENCE",
            "CyberDefenseLab_AttendanceGeofence",
            44,
            5,
            1.0,
            92.4,
            "AttendanceGeofence_CareerExpo_relief_handover_Evt064"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_overtime_cap_065",
            "overtime_cap_alumnisummit",
            "WS_FANOUT_SHARD_ATTENDANCEGEOFENCE",
            "DebateUnion_AttendanceGeofence",
            73,
            1,
            1.15,
            89.0,
            "AttendanceGeofence_AlumniSummit_overtime_cap_Evt065"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_kiosk_qr_clockin_066",
            "kiosk_qr_clockin_founderpitch",
            "BATCH_ASYNC_JOB_ATTENDANCEGEOFENCE",
            "DesignCollective_AttendanceGeofence",
            132,
            2,
            1.3,
            92.4,
            "AttendanceGeofence_FounderPitch_kiosk_qr_clockin_Evt066"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_late_grace_10m_067",
            "late_grace_10m_volunteerdrive",
            "SANDBOX_WEBHOOK_ATTENDANCEGEOFENCE",
            "CloudNativeChapter_AttendanceGeofence",
            196,
            3,
            1.45,
            88.4,
            "AttendanceGeofence_VolunteerDrive_late_grace_10m_Evt067"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_break_punch_audit_068",
            "break_punch_audit_cluborientation",
            "PDF_RENDER_POOL_ATTENDANCEGEOFENCE",
            "EngineeringGuild_AttendanceGeofence",
            260,
            4,
            1.6,
            83.4,
            "AttendanceGeofence_ClubOrientation_break_punch_audit_Evt068"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_relief_handover_069",
            "relief_handover_certificationexam",
            "TX_PESSIMISTIC_ATTENDANCEGEOFENCE",
            "CyberDefenseLab_AttendanceGeofence",
            49,
            5,
            1.75,
            95.9,
            "AttendanceGeofence_CertificationExam_relief_handover_Evt069"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_overtime_cap_070",
            "overtime_cap_techsymposium",
            "INDEX_COVERED_ATTENDANCEGEOFENCE",
            "DebateUnion_AttendanceGeofence",
            68,
            1,
            1.9,
            92.4,
            "AttendanceGeofence_TechSymposium_overtime_cap_Evt070"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_kiosk_qr_clockin_071",
            "kiosk_qr_clockin_culturalfest",
            "WS_FANOUT_SHARD_ATTENDANCEGEOFENCE",
            "DesignCollective_AttendanceGeofence",
            97,
            2,
            2.05,
            89.0,
            "AttendanceGeofence_CulturalFest_kiosk_qr_clockin_Evt071"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_late_grace_10m_072",
            "late_grace_10m_sportsleague",
            "BATCH_ASYNC_JOB_ATTENDANCEGEOFENCE",
            "CloudNativeChapter_AttendanceGeofence",
            156,
            3,
            1.0,
            92.4,
            "AttendanceGeofence_SportsLeague_late_grace_10m_Evt072"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_break_punch_audit_073",
            "break_punch_audit_researchcolloquium",
            "SANDBOX_WEBHOOK_ATTENDANCEGEOFENCE",
            "EngineeringGuild_AttendanceGeofence",
            220,
            4,
            1.15,
            88.4,
            "AttendanceGeofence_ResearchColloquium_break_punch_audit_Evt073"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_relief_handover_074",
            "relief_handover_opensourceday",
            "PDF_RENDER_POOL_ATTENDANCEGEOFENCE",
            "CyberDefenseLab_AttendanceGeofence",
            284,
            5,
            1.3,
            83.4,
            "AttendanceGeofence_OpenSourceDay_relief_handover_Evt074"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_overtime_cap_075",
            "overtime_cap_keynoteplenary",
            "TX_PESSIMISTIC_ATTENDANCEGEOFENCE",
            "DebateUnion_AttendanceGeofence",
            73,
            1,
            1.45,
            95.9,
            "AttendanceGeofence_KeynotePlenary_overtime_cap_Evt075"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_kiosk_qr_clockin_076",
            "kiosk_qr_clockin_paneldebate",
            "INDEX_COVERED_ATTENDANCEGEOFENCE",
            "DesignCollective_AttendanceGeofence",
            92,
            2,
            1.6,
            92.4,
            "AttendanceGeofence_PanelDebate_kiosk_qr_clockin_Evt076"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_late_grace_10m_077",
            "late_grace_10m_campushackathon",
            "WS_FANOUT_SHARD_ATTENDANCEGEOFENCE",
            "CloudNativeChapter_AttendanceGeofence",
            121,
            3,
            1.75,
            89.0,
            "AttendanceGeofence_CampusHackathon_late_grace_10m_Evt077"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_break_punch_audit_078",
            "break_punch_audit_workshoplab",
            "BATCH_ASYNC_JOB_ATTENDANCEGEOFENCE",
            "EngineeringGuild_AttendanceGeofence",
            180,
            4,
            1.9,
            92.4,
            "AttendanceGeofence_WorkshopLab_break_punch_audit_Evt078"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_relief_handover_079",
            "relief_handover_careerexpo",
            "SANDBOX_WEBHOOK_ATTENDANCEGEOFENCE",
            "CyberDefenseLab_AttendanceGeofence",
            244,
            5,
            2.05,
            88.4,
            "AttendanceGeofence_CareerExpo_relief_handover_Evt079"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_overtime_cap_080",
            "overtime_cap_alumnisummit",
            "PDF_RENDER_POOL_ATTENDANCEGEOFENCE",
            "DebateUnion_AttendanceGeofence",
            308,
            1,
            1.0,
            83.4,
            "AttendanceGeofence_AlumniSummit_overtime_cap_Evt080"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_kiosk_qr_clockin_081",
            "kiosk_qr_clockin_founderpitch",
            "TX_PESSIMISTIC_ATTENDANCEGEOFENCE",
            "DesignCollective_AttendanceGeofence",
            97,
            2,
            1.15,
            95.9,
            "AttendanceGeofence_FounderPitch_kiosk_qr_clockin_Evt081"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_late_grace_10m_082",
            "late_grace_10m_volunteerdrive",
            "INDEX_COVERED_ATTENDANCEGEOFENCE",
            "CloudNativeChapter_AttendanceGeofence",
            116,
            3,
            1.3,
            92.4,
            "AttendanceGeofence_VolunteerDrive_late_grace_10m_Evt082"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_break_punch_audit_083",
            "break_punch_audit_cluborientation",
            "WS_FANOUT_SHARD_ATTENDANCEGEOFENCE",
            "EngineeringGuild_AttendanceGeofence",
            145,
            4,
            1.45,
            89.0,
            "AttendanceGeofence_ClubOrientation_break_punch_audit_Evt083"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_relief_handover_084",
            "relief_handover_certificationexam",
            "BATCH_ASYNC_JOB_ATTENDANCEGEOFENCE",
            "CyberDefenseLab_AttendanceGeofence",
            120,
            5,
            1.6,
            92.4,
            "AttendanceGeofence_CertificationExam_relief_handover_Evt084"
        ));
        return entries;
    }

    private static List<AttendanceGeofencePolicyRule> loadStageEpsilonPolicies() {
        List<AttendanceGeofencePolicyRule> entries = new ArrayList<>(22);
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_overtime_cap_085",
            "overtime_cap_volunteerdrive",
            "PDF_RENDER_POOL_ATTENDANCEGEOFENCE",
            "DataScienceClub_AttendanceGeofence",
            244,
            1,
            1.75,
            84.6,
            "AttendanceGeofence_VolunteerDrive_overtime_cap_Evt085"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_kiosk_qr_clockin_086",
            "kiosk_qr_clockin_cluborientation",
            "TX_PESSIMISTIC_ATTENDANCEGEOFENCE",
            "AthleticsCouncil_AttendanceGeofence",
            33,
            2,
            1.9,
            97.0,
            "AttendanceGeofence_ClubOrientation_kiosk_qr_clockin_Evt086"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_late_grace_10m_087",
            "late_grace_10m_certificationexam",
            "INDEX_COVERED_ATTENDANCEGEOFENCE",
            "FinTechForum_AttendanceGeofence",
            52,
            3,
            2.05,
            93.6,
            "AttendanceGeofence_CertificationExam_late_grace_10m_Evt087"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_break_punch_audit_088",
            "break_punch_audit_techsymposium",
            "WS_FANOUT_SHARD_ATTENDANCEGEOFENCE",
            "EntrepreneurCell_AttendanceGeofence",
            81,
            4,
            1.0,
            90.2,
            "AttendanceGeofence_TechSymposium_break_punch_audit_Evt088"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_relief_handover_089",
            "relief_handover_culturalfest",
            "BATCH_ASYNC_JOB_ATTENDANCEGEOFENCE",
            "RoboticsSociety_AttendanceGeofence",
            140,
            5,
            1.15,
            86.4,
            "AttendanceGeofence_CulturalFest_relief_handover_Evt089"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_overtime_cap_090",
            "overtime_cap_sportsleague",
            "SANDBOX_WEBHOOK_ATTENDANCEGEOFENCE",
            "DataScienceClub_AttendanceGeofence",
            204,
            1,
            1.3,
            89.6,
            "AttendanceGeofence_SportsLeague_overtime_cap_Evt090"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_kiosk_qr_clockin_091",
            "kiosk_qr_clockin_researchcolloquium",
            "PDF_RENDER_POOL_ATTENDANCEGEOFENCE",
            "AthleticsCouncil_AttendanceGeofence",
            268,
            2,
            1.45,
            84.6,
            "AttendanceGeofence_ResearchColloquium_kiosk_qr_clockin_Evt091"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_late_grace_10m_092",
            "late_grace_10m_opensourceday",
            "TX_PESSIMISTIC_ATTENDANCEGEOFENCE",
            "FinTechForum_AttendanceGeofence",
            57,
            3,
            1.6,
            97.0,
            "AttendanceGeofence_OpenSourceDay_late_grace_10m_Evt092"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_break_punch_audit_093",
            "break_punch_audit_keynoteplenary",
            "INDEX_COVERED_ATTENDANCEGEOFENCE",
            "EntrepreneurCell_AttendanceGeofence",
            76,
            4,
            1.75,
            93.6,
            "AttendanceGeofence_KeynotePlenary_break_punch_audit_Evt093"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_relief_handover_094",
            "relief_handover_paneldebate",
            "WS_FANOUT_SHARD_ATTENDANCEGEOFENCE",
            "RoboticsSociety_AttendanceGeofence",
            105,
            5,
            1.9,
            90.2,
            "AttendanceGeofence_PanelDebate_relief_handover_Evt094"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_overtime_cap_095",
            "overtime_cap_campushackathon",
            "BATCH_ASYNC_JOB_ATTENDANCEGEOFENCE",
            "DataScienceClub_AttendanceGeofence",
            164,
            1,
            2.05,
            86.4,
            "AttendanceGeofence_CampusHackathon_overtime_cap_Evt095"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_kiosk_qr_clockin_096",
            "kiosk_qr_clockin_workshoplab",
            "SANDBOX_WEBHOOK_ATTENDANCEGEOFENCE",
            "AthleticsCouncil_AttendanceGeofence",
            228,
            2,
            1.0,
            89.6,
            "AttendanceGeofence_WorkshopLab_kiosk_qr_clockin_Evt096"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_late_grace_10m_097",
            "late_grace_10m_careerexpo",
            "PDF_RENDER_POOL_ATTENDANCEGEOFENCE",
            "FinTechForum_AttendanceGeofence",
            292,
            3,
            1.15,
            84.6,
            "AttendanceGeofence_CareerExpo_late_grace_10m_Evt097"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_break_punch_audit_098",
            "break_punch_audit_alumnisummit",
            "TX_PESSIMISTIC_ATTENDANCEGEOFENCE",
            "EntrepreneurCell_AttendanceGeofence",
            81,
            4,
            1.3,
            97.0,
            "AttendanceGeofence_AlumniSummit_break_punch_audit_Evt098"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_relief_handover_099",
            "relief_handover_founderpitch",
            "INDEX_COVERED_ATTENDANCEGEOFENCE",
            "RoboticsSociety_AttendanceGeofence",
            100,
            5,
            1.45,
            93.6,
            "AttendanceGeofence_FounderPitch_relief_handover_Evt099"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_overtime_cap_100",
            "overtime_cap_volunteerdrive",
            "WS_FANOUT_SHARD_ATTENDANCEGEOFENCE",
            "DataScienceClub_AttendanceGeofence",
            129,
            1,
            1.6,
            90.2,
            "AttendanceGeofence_VolunteerDrive_overtime_cap_Evt100"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_kiosk_qr_clockin_101",
            "kiosk_qr_clockin_cluborientation",
            "BATCH_ASYNC_JOB_ATTENDANCEGEOFENCE",
            "AthleticsCouncil_AttendanceGeofence",
            188,
            2,
            1.75,
            86.4,
            "AttendanceGeofence_ClubOrientation_kiosk_qr_clockin_Evt101"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_late_grace_10m_102",
            "late_grace_10m_certificationexam",
            "SANDBOX_WEBHOOK_ATTENDANCEGEOFENCE",
            "FinTechForum_AttendanceGeofence",
            252,
            3,
            1.9,
            89.6,
            "AttendanceGeofence_CertificationExam_late_grace_10m_Evt102"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_break_punch_audit_103",
            "break_punch_audit_techsymposium",
            "PDF_RENDER_POOL_ATTENDANCEGEOFENCE",
            "EntrepreneurCell_AttendanceGeofence",
            316,
            4,
            2.05,
            84.6,
            "AttendanceGeofence_TechSymposium_break_punch_audit_Evt103"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_relief_handover_104",
            "relief_handover_culturalfest",
            "TX_PESSIMISTIC_ATTENDANCEGEOFENCE",
            "RoboticsSociety_AttendanceGeofence",
            105,
            5,
            1.0,
            97.0,
            "AttendanceGeofence_CulturalFest_relief_handover_Evt104"
        ));
        entries.add(new AttendanceGeofencePolicyRule(
            "es_attendance_geofence_overtime_cap_105",
            "overtime_cap_sportsleague",
            "INDEX_COVERED_ATTENDANCEGEOFENCE",
            "DataScienceClub_AttendanceGeofence",
            40,
            1,
            1.15,
            93.6,
            "AttendanceGeofence_SportsLeague_overtime_cap_Evt105"
        ));
        return entries;
    }

    public double computeAttendanceGeofenceKioskQrClockinSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AttendanceGeofence.kiosk_qr_clockin");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeAttendanceGeofenceLateGrace10mSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AttendanceGeofence.late_grace_10m");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeAttendanceGeofenceBreakPunchAuditSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AttendanceGeofence.break_punch_audit");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeAttendanceGeofenceReliefHandoverSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AttendanceGeofence.relief_handover");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeAttendanceGeofenceOvertimeCapSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AttendanceGeofence.overtime_cap");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
