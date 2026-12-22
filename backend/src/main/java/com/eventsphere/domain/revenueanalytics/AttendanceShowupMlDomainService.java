package com.eventsphere.domain.revenueanalytics;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class AttendanceShowupMlDomainService {

    public record AttendanceShowupMlPolicyRule(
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

    public record AttendanceShowupMlAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<AttendanceShowupMlPolicyRule> violations
    ) {}

    private final Map<String, AttendanceShowupMlPolicyRule> policyCatalog = new LinkedHashMap<>();

    public AttendanceShowupMlDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<AttendanceShowupMlPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public AttendanceShowupMlAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<AttendanceShowupMlPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new AttendanceShowupMlAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<AttendanceShowupMlPolicyRule> loadStageAlphaPolicies() {
        List<AttendanceShowupMlPolicyRule> entries = new ArrayList<>(22);
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_free_vs_paid_show_001",
            "free_vs_paid_show_techsymposium",
            "INDEX_COVERED_ATTENDANCESHOWUPML",
            "RoboticsSociety_AttendanceShowupMl",
            44,
            2,
            1.15,
            96.0,
            "AttendanceShowupMl_TechSymposium_free_vs_paid_show_Evt001"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_weather_rain_drag_002",
            "weather_rain_drag_culturalfest",
            "WS_FANOUT_SHARD_ATTENDANCESHOWUPML",
            "DataScienceClub_AttendanceShowupMl",
            73,
            3,
            1.3,
            92.6,
            "AttendanceShowupMl_CulturalFest_weather_rain_drag_Evt002"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_exam_week_overlap_003",
            "exam_week_overlap_sportsleague",
            "BATCH_ASYNC_JOB_ATTENDANCESHOWUPML",
            "AthleticsCouncil_AttendanceShowupMl",
            132,
            4,
            1.45,
            88.8,
            "AttendanceShowupMl_SportsLeague_exam_week_overlap_Evt003"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_reminder_uplift_004",
            "reminder_uplift_researchcolloquium",
            "SANDBOX_WEBHOOK_ATTENDANCESHOWUPML",
            "FinTechForum_AttendanceShowupMl",
            196,
            5,
            1.6,
            84.8,
            "AttendanceShowupMl_ResearchColloquium_reminder_uplift_Evt004"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_catering_buffer_005",
            "catering_buffer_opensourceday",
            "PDF_RENDER_POOL_ATTENDANCESHOWUPML",
            "EntrepreneurCell_AttendanceShowupMl",
            260,
            1,
            1.75,
            79.8,
            "AttendanceShowupMl_OpenSourceDay_catering_buffer_Evt005"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_free_vs_paid_show_006",
            "free_vs_paid_show_keynoteplenary",
            "TX_PESSIMISTIC_ATTENDANCESHOWUPML",
            "RoboticsSociety_AttendanceShowupMl",
            49,
            2,
            1.9,
            97.0,
            "AttendanceShowupMl_KeynotePlenary_free_vs_paid_show_Evt006"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_weather_rain_drag_007",
            "weather_rain_drag_paneldebate",
            "INDEX_COVERED_ATTENDANCESHOWUPML",
            "DataScienceClub_AttendanceShowupMl",
            68,
            3,
            2.05,
            96.0,
            "AttendanceShowupMl_PanelDebate_weather_rain_drag_Evt007"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_exam_week_overlap_008",
            "exam_week_overlap_campushackathon",
            "WS_FANOUT_SHARD_ATTENDANCESHOWUPML",
            "AthleticsCouncil_AttendanceShowupMl",
            97,
            4,
            1.0,
            92.6,
            "AttendanceShowupMl_CampusHackathon_exam_week_overlap_Evt008"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_reminder_uplift_009",
            "reminder_uplift_workshoplab",
            "BATCH_ASYNC_JOB_ATTENDANCESHOWUPML",
            "FinTechForum_AttendanceShowupMl",
            156,
            5,
            1.15,
            88.8,
            "AttendanceShowupMl_WorkshopLab_reminder_uplift_Evt009"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_catering_buffer_010",
            "catering_buffer_careerexpo",
            "SANDBOX_WEBHOOK_ATTENDANCESHOWUPML",
            "EntrepreneurCell_AttendanceShowupMl",
            220,
            1,
            1.3,
            84.8,
            "AttendanceShowupMl_CareerExpo_catering_buffer_Evt010"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_free_vs_paid_show_011",
            "free_vs_paid_show_alumnisummit",
            "PDF_RENDER_POOL_ATTENDANCESHOWUPML",
            "RoboticsSociety_AttendanceShowupMl",
            284,
            2,
            1.45,
            79.8,
            "AttendanceShowupMl_AlumniSummit_free_vs_paid_show_Evt011"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_weather_rain_drag_012",
            "weather_rain_drag_founderpitch",
            "TX_PESSIMISTIC_ATTENDANCESHOWUPML",
            "DataScienceClub_AttendanceShowupMl",
            73,
            3,
            1.6,
            97.0,
            "AttendanceShowupMl_FounderPitch_weather_rain_drag_Evt012"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_exam_week_overlap_013",
            "exam_week_overlap_volunteerdrive",
            "INDEX_COVERED_ATTENDANCESHOWUPML",
            "AthleticsCouncil_AttendanceShowupMl",
            92,
            4,
            1.75,
            96.0,
            "AttendanceShowupMl_VolunteerDrive_exam_week_overlap_Evt013"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_reminder_uplift_014",
            "reminder_uplift_cluborientation",
            "WS_FANOUT_SHARD_ATTENDANCESHOWUPML",
            "FinTechForum_AttendanceShowupMl",
            121,
            5,
            1.9,
            92.6,
            "AttendanceShowupMl_ClubOrientation_reminder_uplift_Evt014"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_catering_buffer_015",
            "catering_buffer_certificationexam",
            "BATCH_ASYNC_JOB_ATTENDANCESHOWUPML",
            "EntrepreneurCell_AttendanceShowupMl",
            180,
            1,
            2.05,
            88.8,
            "AttendanceShowupMl_CertificationExam_catering_buffer_Evt015"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_free_vs_paid_show_016",
            "free_vs_paid_show_techsymposium",
            "SANDBOX_WEBHOOK_ATTENDANCESHOWUPML",
            "RoboticsSociety_AttendanceShowupMl",
            244,
            2,
            1.0,
            84.8,
            "AttendanceShowupMl_TechSymposium_free_vs_paid_show_Evt016"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_weather_rain_drag_017",
            "weather_rain_drag_culturalfest",
            "PDF_RENDER_POOL_ATTENDANCESHOWUPML",
            "DataScienceClub_AttendanceShowupMl",
            308,
            3,
            1.15,
            79.8,
            "AttendanceShowupMl_CulturalFest_weather_rain_drag_Evt017"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_exam_week_overlap_018",
            "exam_week_overlap_sportsleague",
            "TX_PESSIMISTIC_ATTENDANCESHOWUPML",
            "AthleticsCouncil_AttendanceShowupMl",
            97,
            4,
            1.3,
            97.0,
            "AttendanceShowupMl_SportsLeague_exam_week_overlap_Evt018"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_reminder_uplift_019",
            "reminder_uplift_researchcolloquium",
            "INDEX_COVERED_ATTENDANCESHOWUPML",
            "FinTechForum_AttendanceShowupMl",
            116,
            5,
            1.45,
            96.0,
            "AttendanceShowupMl_ResearchColloquium_reminder_uplift_Evt019"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_catering_buffer_020",
            "catering_buffer_opensourceday",
            "WS_FANOUT_SHARD_ATTENDANCESHOWUPML",
            "EntrepreneurCell_AttendanceShowupMl",
            145,
            1,
            1.6,
            92.6,
            "AttendanceShowupMl_OpenSourceDay_catering_buffer_Evt020"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_free_vs_paid_show_021",
            "free_vs_paid_show_keynoteplenary",
            "BATCH_ASYNC_JOB_ATTENDANCESHOWUPML",
            "RoboticsSociety_AttendanceShowupMl",
            120,
            2,
            1.75,
            88.8,
            "AttendanceShowupMl_KeynotePlenary_free_vs_paid_show_Evt021"
        ));
        return entries;
    }

    private static List<AttendanceShowupMlPolicyRule> loadStageBetaPolicies() {
        List<AttendanceShowupMlPolicyRule> entries = new ArrayList<>(22);
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_weather_rain_drag_022",
            "weather_rain_drag_researchcolloquium",
            "PDF_RENDER_POOL_ATTENDANCESHOWUPML",
            "DesignCollective_AttendanceShowupMl",
            244,
            3,
            1.9,
            81.0,
            "AttendanceShowupMl_ResearchColloquium_weather_rain_drag_Evt022"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_exam_week_overlap_023",
            "exam_week_overlap_opensourceday",
            "TX_PESSIMISTIC_ATTENDANCESHOWUPML",
            "CloudNativeChapter_AttendanceShowupMl",
            33,
            4,
            2.05,
            93.5,
            "AttendanceShowupMl_OpenSourceDay_exam_week_overlap_Evt023"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_reminder_uplift_024",
            "reminder_uplift_keynoteplenary",
            "INDEX_COVERED_ATTENDANCESHOWUPML",
            "EngineeringGuild_AttendanceShowupMl",
            52,
            5,
            1.0,
            97.0,
            "AttendanceShowupMl_KeynotePlenary_reminder_uplift_Evt024"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_catering_buffer_025",
            "catering_buffer_paneldebate",
            "WS_FANOUT_SHARD_ATTENDANCESHOWUPML",
            "CyberDefenseLab_AttendanceShowupMl",
            81,
            1,
            1.15,
            93.8,
            "AttendanceShowupMl_PanelDebate_catering_buffer_Evt025"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_free_vs_paid_show_026",
            "free_vs_paid_show_campushackathon",
            "BATCH_ASYNC_JOB_ATTENDANCESHOWUPML",
            "DebateUnion_AttendanceShowupMl",
            140,
            2,
            1.3,
            90.0,
            "AttendanceShowupMl_CampusHackathon_free_vs_paid_show_Evt026"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_weather_rain_drag_027",
            "weather_rain_drag_workshoplab",
            "SANDBOX_WEBHOOK_ATTENDANCESHOWUPML",
            "DesignCollective_AttendanceShowupMl",
            204,
            3,
            1.45,
            86.0,
            "AttendanceShowupMl_WorkshopLab_weather_rain_drag_Evt027"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_exam_week_overlap_028",
            "exam_week_overlap_careerexpo",
            "PDF_RENDER_POOL_ATTENDANCESHOWUPML",
            "CloudNativeChapter_AttendanceShowupMl",
            268,
            4,
            1.6,
            81.0,
            "AttendanceShowupMl_CareerExpo_exam_week_overlap_Evt028"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_reminder_uplift_029",
            "reminder_uplift_alumnisummit",
            "TX_PESSIMISTIC_ATTENDANCESHOWUPML",
            "EngineeringGuild_AttendanceShowupMl",
            57,
            5,
            1.75,
            93.5,
            "AttendanceShowupMl_AlumniSummit_reminder_uplift_Evt029"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_catering_buffer_030",
            "catering_buffer_founderpitch",
            "INDEX_COVERED_ATTENDANCESHOWUPML",
            "CyberDefenseLab_AttendanceShowupMl",
            76,
            1,
            1.9,
            97.0,
            "AttendanceShowupMl_FounderPitch_catering_buffer_Evt030"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_free_vs_paid_show_031",
            "free_vs_paid_show_volunteerdrive",
            "WS_FANOUT_SHARD_ATTENDANCESHOWUPML",
            "DebateUnion_AttendanceShowupMl",
            105,
            2,
            2.05,
            93.8,
            "AttendanceShowupMl_VolunteerDrive_free_vs_paid_show_Evt031"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_weather_rain_drag_032",
            "weather_rain_drag_cluborientation",
            "BATCH_ASYNC_JOB_ATTENDANCESHOWUPML",
            "DesignCollective_AttendanceShowupMl",
            164,
            3,
            1.0,
            90.0,
            "AttendanceShowupMl_ClubOrientation_weather_rain_drag_Evt032"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_exam_week_overlap_033",
            "exam_week_overlap_certificationexam",
            "SANDBOX_WEBHOOK_ATTENDANCESHOWUPML",
            "CloudNativeChapter_AttendanceShowupMl",
            228,
            4,
            1.15,
            86.0,
            "AttendanceShowupMl_CertificationExam_exam_week_overlap_Evt033"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_reminder_uplift_034",
            "reminder_uplift_techsymposium",
            "PDF_RENDER_POOL_ATTENDANCESHOWUPML",
            "EngineeringGuild_AttendanceShowupMl",
            292,
            5,
            1.3,
            81.0,
            "AttendanceShowupMl_TechSymposium_reminder_uplift_Evt034"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_catering_buffer_035",
            "catering_buffer_culturalfest",
            "TX_PESSIMISTIC_ATTENDANCESHOWUPML",
            "CyberDefenseLab_AttendanceShowupMl",
            81,
            1,
            1.45,
            93.5,
            "AttendanceShowupMl_CulturalFest_catering_buffer_Evt035"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_free_vs_paid_show_036",
            "free_vs_paid_show_sportsleague",
            "INDEX_COVERED_ATTENDANCESHOWUPML",
            "DebateUnion_AttendanceShowupMl",
            100,
            2,
            1.6,
            97.0,
            "AttendanceShowupMl_SportsLeague_free_vs_paid_show_Evt036"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_weather_rain_drag_037",
            "weather_rain_drag_researchcolloquium",
            "WS_FANOUT_SHARD_ATTENDANCESHOWUPML",
            "DesignCollective_AttendanceShowupMl",
            129,
            3,
            1.75,
            93.8,
            "AttendanceShowupMl_ResearchColloquium_weather_rain_drag_Evt037"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_exam_week_overlap_038",
            "exam_week_overlap_opensourceday",
            "BATCH_ASYNC_JOB_ATTENDANCESHOWUPML",
            "CloudNativeChapter_AttendanceShowupMl",
            188,
            4,
            1.9,
            90.0,
            "AttendanceShowupMl_OpenSourceDay_exam_week_overlap_Evt038"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_reminder_uplift_039",
            "reminder_uplift_keynoteplenary",
            "SANDBOX_WEBHOOK_ATTENDANCESHOWUPML",
            "EngineeringGuild_AttendanceShowupMl",
            252,
            5,
            2.05,
            86.0,
            "AttendanceShowupMl_KeynotePlenary_reminder_uplift_Evt039"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_catering_buffer_040",
            "catering_buffer_paneldebate",
            "PDF_RENDER_POOL_ATTENDANCESHOWUPML",
            "CyberDefenseLab_AttendanceShowupMl",
            316,
            1,
            1.0,
            81.0,
            "AttendanceShowupMl_PanelDebate_catering_buffer_Evt040"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_free_vs_paid_show_041",
            "free_vs_paid_show_campushackathon",
            "TX_PESSIMISTIC_ATTENDANCESHOWUPML",
            "DebateUnion_AttendanceShowupMl",
            105,
            2,
            1.15,
            93.5,
            "AttendanceShowupMl_CampusHackathon_free_vs_paid_show_Evt041"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_weather_rain_drag_042",
            "weather_rain_drag_workshoplab",
            "INDEX_COVERED_ATTENDANCESHOWUPML",
            "DesignCollective_AttendanceShowupMl",
            40,
            3,
            1.3,
            97.0,
            "AttendanceShowupMl_WorkshopLab_weather_rain_drag_Evt042"
        ));
        return entries;
    }

    private static List<AttendanceShowupMlPolicyRule> loadStageGammaPolicies() {
        List<AttendanceShowupMlPolicyRule> entries = new ArrayList<>(22);
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_exam_week_overlap_043",
            "exam_week_overlap_paneldebate",
            "BATCH_ASYNC_JOB_ATTENDANCESHOWUPML",
            "FinTechForum_AttendanceShowupMl",
            124,
            4,
            1.45,
            91.2,
            "AttendanceShowupMl_PanelDebate_exam_week_overlap_Evt043"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_reminder_uplift_044",
            "reminder_uplift_campushackathon",
            "SANDBOX_WEBHOOK_ATTENDANCESHOWUPML",
            "EntrepreneurCell_AttendanceShowupMl",
            188,
            5,
            1.6,
            87.2,
            "AttendanceShowupMl_CampusHackathon_reminder_uplift_Evt044"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_catering_buffer_045",
            "catering_buffer_workshoplab",
            "PDF_RENDER_POOL_ATTENDANCESHOWUPML",
            "RoboticsSociety_AttendanceShowupMl",
            252,
            1,
            1.75,
            82.2,
            "AttendanceShowupMl_WorkshopLab_catering_buffer_Evt045"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_free_vs_paid_show_046",
            "free_vs_paid_show_careerexpo",
            "TX_PESSIMISTIC_ATTENDANCESHOWUPML",
            "DataScienceClub_AttendanceShowupMl",
            41,
            2,
            1.9,
            94.7,
            "AttendanceShowupMl_CareerExpo_free_vs_paid_show_Evt046"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_weather_rain_drag_047",
            "weather_rain_drag_alumnisummit",
            "INDEX_COVERED_ATTENDANCESHOWUPML",
            "AthleticsCouncil_AttendanceShowupMl",
            60,
            3,
            2.05,
            91.2,
            "AttendanceShowupMl_AlumniSummit_weather_rain_drag_Evt047"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_exam_week_overlap_048",
            "exam_week_overlap_founderpitch",
            "WS_FANOUT_SHARD_ATTENDANCESHOWUPML",
            "FinTechForum_AttendanceShowupMl",
            89,
            4,
            1.0,
            95.0,
            "AttendanceShowupMl_FounderPitch_exam_week_overlap_Evt048"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_reminder_uplift_049",
            "reminder_uplift_volunteerdrive",
            "BATCH_ASYNC_JOB_ATTENDANCESHOWUPML",
            "EntrepreneurCell_AttendanceShowupMl",
            148,
            5,
            1.15,
            91.2,
            "AttendanceShowupMl_VolunteerDrive_reminder_uplift_Evt049"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_catering_buffer_050",
            "catering_buffer_cluborientation",
            "SANDBOX_WEBHOOK_ATTENDANCESHOWUPML",
            "RoboticsSociety_AttendanceShowupMl",
            212,
            1,
            1.3,
            87.2,
            "AttendanceShowupMl_ClubOrientation_catering_buffer_Evt050"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_free_vs_paid_show_051",
            "free_vs_paid_show_certificationexam",
            "PDF_RENDER_POOL_ATTENDANCESHOWUPML",
            "DataScienceClub_AttendanceShowupMl",
            276,
            2,
            1.45,
            82.2,
            "AttendanceShowupMl_CertificationExam_free_vs_paid_show_Evt051"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_weather_rain_drag_052",
            "weather_rain_drag_techsymposium",
            "TX_PESSIMISTIC_ATTENDANCESHOWUPML",
            "AthleticsCouncil_AttendanceShowupMl",
            65,
            3,
            1.6,
            94.7,
            "AttendanceShowupMl_TechSymposium_weather_rain_drag_Evt052"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_exam_week_overlap_053",
            "exam_week_overlap_culturalfest",
            "INDEX_COVERED_ATTENDANCESHOWUPML",
            "FinTechForum_AttendanceShowupMl",
            84,
            4,
            1.75,
            91.2,
            "AttendanceShowupMl_CulturalFest_exam_week_overlap_Evt053"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_reminder_uplift_054",
            "reminder_uplift_sportsleague",
            "WS_FANOUT_SHARD_ATTENDANCESHOWUPML",
            "EntrepreneurCell_AttendanceShowupMl",
            113,
            5,
            1.9,
            95.0,
            "AttendanceShowupMl_SportsLeague_reminder_uplift_Evt054"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_catering_buffer_055",
            "catering_buffer_researchcolloquium",
            "BATCH_ASYNC_JOB_ATTENDANCESHOWUPML",
            "RoboticsSociety_AttendanceShowupMl",
            172,
            1,
            2.05,
            91.2,
            "AttendanceShowupMl_ResearchColloquium_catering_buffer_Evt055"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_free_vs_paid_show_056",
            "free_vs_paid_show_opensourceday",
            "SANDBOX_WEBHOOK_ATTENDANCESHOWUPML",
            "DataScienceClub_AttendanceShowupMl",
            236,
            2,
            1.0,
            87.2,
            "AttendanceShowupMl_OpenSourceDay_free_vs_paid_show_Evt056"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_weather_rain_drag_057",
            "weather_rain_drag_keynoteplenary",
            "PDF_RENDER_POOL_ATTENDANCESHOWUPML",
            "AthleticsCouncil_AttendanceShowupMl",
            300,
            3,
            1.15,
            82.2,
            "AttendanceShowupMl_KeynotePlenary_weather_rain_drag_Evt057"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_exam_week_overlap_058",
            "exam_week_overlap_paneldebate",
            "TX_PESSIMISTIC_ATTENDANCESHOWUPML",
            "FinTechForum_AttendanceShowupMl",
            89,
            4,
            1.3,
            94.7,
            "AttendanceShowupMl_PanelDebate_exam_week_overlap_Evt058"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_reminder_uplift_059",
            "reminder_uplift_campushackathon",
            "INDEX_COVERED_ATTENDANCESHOWUPML",
            "EntrepreneurCell_AttendanceShowupMl",
            108,
            5,
            1.45,
            91.2,
            "AttendanceShowupMl_CampusHackathon_reminder_uplift_Evt059"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_catering_buffer_060",
            "catering_buffer_workshoplab",
            "WS_FANOUT_SHARD_ATTENDANCESHOWUPML",
            "RoboticsSociety_AttendanceShowupMl",
            137,
            1,
            1.6,
            95.0,
            "AttendanceShowupMl_WorkshopLab_catering_buffer_Evt060"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_free_vs_paid_show_061",
            "free_vs_paid_show_careerexpo",
            "BATCH_ASYNC_JOB_ATTENDANCESHOWUPML",
            "DataScienceClub_AttendanceShowupMl",
            196,
            2,
            1.75,
            91.2,
            "AttendanceShowupMl_CareerExpo_free_vs_paid_show_Evt061"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_weather_rain_drag_062",
            "weather_rain_drag_alumnisummit",
            "SANDBOX_WEBHOOK_ATTENDANCESHOWUPML",
            "AthleticsCouncil_AttendanceShowupMl",
            260,
            3,
            1.9,
            87.2,
            "AttendanceShowupMl_AlumniSummit_weather_rain_drag_Evt062"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_exam_week_overlap_063",
            "exam_week_overlap_founderpitch",
            "PDF_RENDER_POOL_ATTENDANCESHOWUPML",
            "FinTechForum_AttendanceShowupMl",
            240,
            4,
            2.05,
            82.2,
            "AttendanceShowupMl_FounderPitch_exam_week_overlap_Evt063"
        ));
        return entries;
    }

    private static List<AttendanceShowupMlPolicyRule> loadStageDeltaPolicies() {
        List<AttendanceShowupMlPolicyRule> entries = new ArrayList<>(22);
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_reminder_uplift_064",
            "reminder_uplift_careerexpo",
            "INDEX_COVERED_ATTENDANCESHOWUPML",
            "CyberDefenseLab_AttendanceShowupMl",
            44,
            5,
            1.0,
            92.4,
            "AttendanceShowupMl_CareerExpo_reminder_uplift_Evt064"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_catering_buffer_065",
            "catering_buffer_alumnisummit",
            "WS_FANOUT_SHARD_ATTENDANCESHOWUPML",
            "DebateUnion_AttendanceShowupMl",
            73,
            1,
            1.15,
            89.0,
            "AttendanceShowupMl_AlumniSummit_catering_buffer_Evt065"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_free_vs_paid_show_066",
            "free_vs_paid_show_founderpitch",
            "BATCH_ASYNC_JOB_ATTENDANCESHOWUPML",
            "DesignCollective_AttendanceShowupMl",
            132,
            2,
            1.3,
            92.4,
            "AttendanceShowupMl_FounderPitch_free_vs_paid_show_Evt066"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_weather_rain_drag_067",
            "weather_rain_drag_volunteerdrive",
            "SANDBOX_WEBHOOK_ATTENDANCESHOWUPML",
            "CloudNativeChapter_AttendanceShowupMl",
            196,
            3,
            1.45,
            88.4,
            "AttendanceShowupMl_VolunteerDrive_weather_rain_drag_Evt067"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_exam_week_overlap_068",
            "exam_week_overlap_cluborientation",
            "PDF_RENDER_POOL_ATTENDANCESHOWUPML",
            "EngineeringGuild_AttendanceShowupMl",
            260,
            4,
            1.6,
            83.4,
            "AttendanceShowupMl_ClubOrientation_exam_week_overlap_Evt068"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_reminder_uplift_069",
            "reminder_uplift_certificationexam",
            "TX_PESSIMISTIC_ATTENDANCESHOWUPML",
            "CyberDefenseLab_AttendanceShowupMl",
            49,
            5,
            1.75,
            95.9,
            "AttendanceShowupMl_CertificationExam_reminder_uplift_Evt069"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_catering_buffer_070",
            "catering_buffer_techsymposium",
            "INDEX_COVERED_ATTENDANCESHOWUPML",
            "DebateUnion_AttendanceShowupMl",
            68,
            1,
            1.9,
            92.4,
            "AttendanceShowupMl_TechSymposium_catering_buffer_Evt070"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_free_vs_paid_show_071",
            "free_vs_paid_show_culturalfest",
            "WS_FANOUT_SHARD_ATTENDANCESHOWUPML",
            "DesignCollective_AttendanceShowupMl",
            97,
            2,
            2.05,
            89.0,
            "AttendanceShowupMl_CulturalFest_free_vs_paid_show_Evt071"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_weather_rain_drag_072",
            "weather_rain_drag_sportsleague",
            "BATCH_ASYNC_JOB_ATTENDANCESHOWUPML",
            "CloudNativeChapter_AttendanceShowupMl",
            156,
            3,
            1.0,
            92.4,
            "AttendanceShowupMl_SportsLeague_weather_rain_drag_Evt072"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_exam_week_overlap_073",
            "exam_week_overlap_researchcolloquium",
            "SANDBOX_WEBHOOK_ATTENDANCESHOWUPML",
            "EngineeringGuild_AttendanceShowupMl",
            220,
            4,
            1.15,
            88.4,
            "AttendanceShowupMl_ResearchColloquium_exam_week_overlap_Evt073"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_reminder_uplift_074",
            "reminder_uplift_opensourceday",
            "PDF_RENDER_POOL_ATTENDANCESHOWUPML",
            "CyberDefenseLab_AttendanceShowupMl",
            284,
            5,
            1.3,
            83.4,
            "AttendanceShowupMl_OpenSourceDay_reminder_uplift_Evt074"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_catering_buffer_075",
            "catering_buffer_keynoteplenary",
            "TX_PESSIMISTIC_ATTENDANCESHOWUPML",
            "DebateUnion_AttendanceShowupMl",
            73,
            1,
            1.45,
            95.9,
            "AttendanceShowupMl_KeynotePlenary_catering_buffer_Evt075"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_free_vs_paid_show_076",
            "free_vs_paid_show_paneldebate",
            "INDEX_COVERED_ATTENDANCESHOWUPML",
            "DesignCollective_AttendanceShowupMl",
            92,
            2,
            1.6,
            92.4,
            "AttendanceShowupMl_PanelDebate_free_vs_paid_show_Evt076"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_weather_rain_drag_077",
            "weather_rain_drag_campushackathon",
            "WS_FANOUT_SHARD_ATTENDANCESHOWUPML",
            "CloudNativeChapter_AttendanceShowupMl",
            121,
            3,
            1.75,
            89.0,
            "AttendanceShowupMl_CampusHackathon_weather_rain_drag_Evt077"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_exam_week_overlap_078",
            "exam_week_overlap_workshoplab",
            "BATCH_ASYNC_JOB_ATTENDANCESHOWUPML",
            "EngineeringGuild_AttendanceShowupMl",
            180,
            4,
            1.9,
            92.4,
            "AttendanceShowupMl_WorkshopLab_exam_week_overlap_Evt078"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_reminder_uplift_079",
            "reminder_uplift_careerexpo",
            "SANDBOX_WEBHOOK_ATTENDANCESHOWUPML",
            "CyberDefenseLab_AttendanceShowupMl",
            244,
            5,
            2.05,
            88.4,
            "AttendanceShowupMl_CareerExpo_reminder_uplift_Evt079"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_catering_buffer_080",
            "catering_buffer_alumnisummit",
            "PDF_RENDER_POOL_ATTENDANCESHOWUPML",
            "DebateUnion_AttendanceShowupMl",
            308,
            1,
            1.0,
            83.4,
            "AttendanceShowupMl_AlumniSummit_catering_buffer_Evt080"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_free_vs_paid_show_081",
            "free_vs_paid_show_founderpitch",
            "TX_PESSIMISTIC_ATTENDANCESHOWUPML",
            "DesignCollective_AttendanceShowupMl",
            97,
            2,
            1.15,
            95.9,
            "AttendanceShowupMl_FounderPitch_free_vs_paid_show_Evt081"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_weather_rain_drag_082",
            "weather_rain_drag_volunteerdrive",
            "INDEX_COVERED_ATTENDANCESHOWUPML",
            "CloudNativeChapter_AttendanceShowupMl",
            116,
            3,
            1.3,
            92.4,
            "AttendanceShowupMl_VolunteerDrive_weather_rain_drag_Evt082"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_exam_week_overlap_083",
            "exam_week_overlap_cluborientation",
            "WS_FANOUT_SHARD_ATTENDANCESHOWUPML",
            "EngineeringGuild_AttendanceShowupMl",
            145,
            4,
            1.45,
            89.0,
            "AttendanceShowupMl_ClubOrientation_exam_week_overlap_Evt083"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_reminder_uplift_084",
            "reminder_uplift_certificationexam",
            "BATCH_ASYNC_JOB_ATTENDANCESHOWUPML",
            "CyberDefenseLab_AttendanceShowupMl",
            120,
            5,
            1.6,
            92.4,
            "AttendanceShowupMl_CertificationExam_reminder_uplift_Evt084"
        ));
        return entries;
    }

    private static List<AttendanceShowupMlPolicyRule> loadStageEpsilonPolicies() {
        List<AttendanceShowupMlPolicyRule> entries = new ArrayList<>(22);
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_catering_buffer_085",
            "catering_buffer_volunteerdrive",
            "PDF_RENDER_POOL_ATTENDANCESHOWUPML",
            "DataScienceClub_AttendanceShowupMl",
            244,
            1,
            1.75,
            84.6,
            "AttendanceShowupMl_VolunteerDrive_catering_buffer_Evt085"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_free_vs_paid_show_086",
            "free_vs_paid_show_cluborientation",
            "TX_PESSIMISTIC_ATTENDANCESHOWUPML",
            "AthleticsCouncil_AttendanceShowupMl",
            33,
            2,
            1.9,
            97.0,
            "AttendanceShowupMl_ClubOrientation_free_vs_paid_show_Evt086"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_weather_rain_drag_087",
            "weather_rain_drag_certificationexam",
            "INDEX_COVERED_ATTENDANCESHOWUPML",
            "FinTechForum_AttendanceShowupMl",
            52,
            3,
            2.05,
            93.6,
            "AttendanceShowupMl_CertificationExam_weather_rain_drag_Evt087"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_exam_week_overlap_088",
            "exam_week_overlap_techsymposium",
            "WS_FANOUT_SHARD_ATTENDANCESHOWUPML",
            "EntrepreneurCell_AttendanceShowupMl",
            81,
            4,
            1.0,
            90.2,
            "AttendanceShowupMl_TechSymposium_exam_week_overlap_Evt088"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_reminder_uplift_089",
            "reminder_uplift_culturalfest",
            "BATCH_ASYNC_JOB_ATTENDANCESHOWUPML",
            "RoboticsSociety_AttendanceShowupMl",
            140,
            5,
            1.15,
            86.4,
            "AttendanceShowupMl_CulturalFest_reminder_uplift_Evt089"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_catering_buffer_090",
            "catering_buffer_sportsleague",
            "SANDBOX_WEBHOOK_ATTENDANCESHOWUPML",
            "DataScienceClub_AttendanceShowupMl",
            204,
            1,
            1.3,
            89.6,
            "AttendanceShowupMl_SportsLeague_catering_buffer_Evt090"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_free_vs_paid_show_091",
            "free_vs_paid_show_researchcolloquium",
            "PDF_RENDER_POOL_ATTENDANCESHOWUPML",
            "AthleticsCouncil_AttendanceShowupMl",
            268,
            2,
            1.45,
            84.6,
            "AttendanceShowupMl_ResearchColloquium_free_vs_paid_show_Evt091"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_weather_rain_drag_092",
            "weather_rain_drag_opensourceday",
            "TX_PESSIMISTIC_ATTENDANCESHOWUPML",
            "FinTechForum_AttendanceShowupMl",
            57,
            3,
            1.6,
            97.0,
            "AttendanceShowupMl_OpenSourceDay_weather_rain_drag_Evt092"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_exam_week_overlap_093",
            "exam_week_overlap_keynoteplenary",
            "INDEX_COVERED_ATTENDANCESHOWUPML",
            "EntrepreneurCell_AttendanceShowupMl",
            76,
            4,
            1.75,
            93.6,
            "AttendanceShowupMl_KeynotePlenary_exam_week_overlap_Evt093"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_reminder_uplift_094",
            "reminder_uplift_paneldebate",
            "WS_FANOUT_SHARD_ATTENDANCESHOWUPML",
            "RoboticsSociety_AttendanceShowupMl",
            105,
            5,
            1.9,
            90.2,
            "AttendanceShowupMl_PanelDebate_reminder_uplift_Evt094"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_catering_buffer_095",
            "catering_buffer_campushackathon",
            "BATCH_ASYNC_JOB_ATTENDANCESHOWUPML",
            "DataScienceClub_AttendanceShowupMl",
            164,
            1,
            2.05,
            86.4,
            "AttendanceShowupMl_CampusHackathon_catering_buffer_Evt095"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_free_vs_paid_show_096",
            "free_vs_paid_show_workshoplab",
            "SANDBOX_WEBHOOK_ATTENDANCESHOWUPML",
            "AthleticsCouncil_AttendanceShowupMl",
            228,
            2,
            1.0,
            89.6,
            "AttendanceShowupMl_WorkshopLab_free_vs_paid_show_Evt096"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_weather_rain_drag_097",
            "weather_rain_drag_careerexpo",
            "PDF_RENDER_POOL_ATTENDANCESHOWUPML",
            "FinTechForum_AttendanceShowupMl",
            292,
            3,
            1.15,
            84.6,
            "AttendanceShowupMl_CareerExpo_weather_rain_drag_Evt097"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_exam_week_overlap_098",
            "exam_week_overlap_alumnisummit",
            "TX_PESSIMISTIC_ATTENDANCESHOWUPML",
            "EntrepreneurCell_AttendanceShowupMl",
            81,
            4,
            1.3,
            97.0,
            "AttendanceShowupMl_AlumniSummit_exam_week_overlap_Evt098"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_reminder_uplift_099",
            "reminder_uplift_founderpitch",
            "INDEX_COVERED_ATTENDANCESHOWUPML",
            "RoboticsSociety_AttendanceShowupMl",
            100,
            5,
            1.45,
            93.6,
            "AttendanceShowupMl_FounderPitch_reminder_uplift_Evt099"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_catering_buffer_100",
            "catering_buffer_volunteerdrive",
            "WS_FANOUT_SHARD_ATTENDANCESHOWUPML",
            "DataScienceClub_AttendanceShowupMl",
            129,
            1,
            1.6,
            90.2,
            "AttendanceShowupMl_VolunteerDrive_catering_buffer_Evt100"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_free_vs_paid_show_101",
            "free_vs_paid_show_cluborientation",
            "BATCH_ASYNC_JOB_ATTENDANCESHOWUPML",
            "AthleticsCouncil_AttendanceShowupMl",
            188,
            2,
            1.75,
            86.4,
            "AttendanceShowupMl_ClubOrientation_free_vs_paid_show_Evt101"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_weather_rain_drag_102",
            "weather_rain_drag_certificationexam",
            "SANDBOX_WEBHOOK_ATTENDANCESHOWUPML",
            "FinTechForum_AttendanceShowupMl",
            252,
            3,
            1.9,
            89.6,
            "AttendanceShowupMl_CertificationExam_weather_rain_drag_Evt102"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_exam_week_overlap_103",
            "exam_week_overlap_techsymposium",
            "PDF_RENDER_POOL_ATTENDANCESHOWUPML",
            "EntrepreneurCell_AttendanceShowupMl",
            316,
            4,
            2.05,
            84.6,
            "AttendanceShowupMl_TechSymposium_exam_week_overlap_Evt103"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_reminder_uplift_104",
            "reminder_uplift_culturalfest",
            "TX_PESSIMISTIC_ATTENDANCESHOWUPML",
            "RoboticsSociety_AttendanceShowupMl",
            105,
            5,
            1.0,
            97.0,
            "AttendanceShowupMl_CulturalFest_reminder_uplift_Evt104"
        ));
        entries.add(new AttendanceShowupMlPolicyRule(
            "es_attendance_showup_ml_catering_buffer_105",
            "catering_buffer_sportsleague",
            "INDEX_COVERED_ATTENDANCESHOWUPML",
            "DataScienceClub_AttendanceShowupMl",
            40,
            1,
            1.15,
            93.6,
            "AttendanceShowupMl_SportsLeague_catering_buffer_Evt105"
        ));
        return entries;
    }

    public double computeAttendanceShowupMlFreeVsPaidShowSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AttendanceShowupMl.free_vs_paid_show");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeAttendanceShowupMlWeatherRainDragSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AttendanceShowupMl.weather_rain_drag");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeAttendanceShowupMlExamWeekOverlapSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AttendanceShowupMl.exam_week_overlap");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeAttendanceShowupMlReminderUpliftSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AttendanceShowupMl.reminder_uplift");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeAttendanceShowupMlCateringBufferSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AttendanceShowupMl.catering_buffer");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
