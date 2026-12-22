package com.eventsphere.domain.credentialengine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class AttendanceGateCheckDomainService {

    public record AttendanceGateCheckPolicyRule(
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

    public record AttendanceGateCheckAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<AttendanceGateCheckPolicyRule> violations
    ) {}

    private final Map<String, AttendanceGateCheckPolicyRule> policyCatalog = new LinkedHashMap<>();

    public AttendanceGateCheckDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<AttendanceGateCheckPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public AttendanceGateCheckAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<AttendanceGateCheckPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new AttendanceGateCheckAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<AttendanceGateCheckPolicyRule> loadStageAlphaPolicies() {
        List<AttendanceGateCheckPolicyRule> entries = new ArrayList<>(22);
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_min_dwell_pct_75_001",
            "min_dwell_pct_75_techsymposium",
            "INDEX_COVERED_ATTENDANCEGATECHECK",
            "RoboticsSociety_AttendanceGateCheck",
            44,
            2,
            1.15,
            96.0,
            "AttendanceGateCheck_TechSymposium_min_dwell_pct_75_Evt001"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_quiz_pass_floor_002",
            "quiz_pass_floor_culturalfest",
            "WS_FANOUT_SHARD_ATTENDANCEGATECHECK",
            "DataScienceClub_AttendanceGateCheck",
            73,
            3,
            1.3,
            92.6,
            "AttendanceGateCheck_CulturalFest_quiz_pass_floor_Evt002"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_volunteer_hrs_min_003",
            "volunteer_hrs_min_sportsleague",
            "BATCH_ASYNC_JOB_ATTENDANCEGATECHECK",
            "AthleticsCouncil_AttendanceGateCheck",
            132,
            4,
            1.45,
            88.8,
            "AttendanceGateCheck_SportsLeague_volunteer_hrs_min_Evt003"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_feedback_form_ok_004",
            "feedback_form_ok_researchcolloquium",
            "SANDBOX_WEBHOOK_ATTENDANCEGATECHECK",
            "FinTechForum_AttendanceGateCheck",
            196,
            5,
            1.6,
            84.8,
            "AttendanceGateCheck_ResearchColloquium_feedback_form_ok_Evt004"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_no_conduct_hold_005",
            "no_conduct_hold_opensourceday",
            "PDF_RENDER_POOL_ATTENDANCEGATECHECK",
            "EntrepreneurCell_AttendanceGateCheck",
            260,
            1,
            1.75,
            79.8,
            "AttendanceGateCheck_OpenSourceDay_no_conduct_hold_Evt005"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_min_dwell_pct_75_006",
            "min_dwell_pct_75_keynoteplenary",
            "TX_PESSIMISTIC_ATTENDANCEGATECHECK",
            "RoboticsSociety_AttendanceGateCheck",
            49,
            2,
            1.9,
            97.0,
            "AttendanceGateCheck_KeynotePlenary_min_dwell_pct_75_Evt006"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_quiz_pass_floor_007",
            "quiz_pass_floor_paneldebate",
            "INDEX_COVERED_ATTENDANCEGATECHECK",
            "DataScienceClub_AttendanceGateCheck",
            68,
            3,
            2.05,
            96.0,
            "AttendanceGateCheck_PanelDebate_quiz_pass_floor_Evt007"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_volunteer_hrs_min_008",
            "volunteer_hrs_min_campushackathon",
            "WS_FANOUT_SHARD_ATTENDANCEGATECHECK",
            "AthleticsCouncil_AttendanceGateCheck",
            97,
            4,
            1.0,
            92.6,
            "AttendanceGateCheck_CampusHackathon_volunteer_hrs_min_Evt008"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_feedback_form_ok_009",
            "feedback_form_ok_workshoplab",
            "BATCH_ASYNC_JOB_ATTENDANCEGATECHECK",
            "FinTechForum_AttendanceGateCheck",
            156,
            5,
            1.15,
            88.8,
            "AttendanceGateCheck_WorkshopLab_feedback_form_ok_Evt009"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_no_conduct_hold_010",
            "no_conduct_hold_careerexpo",
            "SANDBOX_WEBHOOK_ATTENDANCEGATECHECK",
            "EntrepreneurCell_AttendanceGateCheck",
            220,
            1,
            1.3,
            84.8,
            "AttendanceGateCheck_CareerExpo_no_conduct_hold_Evt010"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_min_dwell_pct_75_011",
            "min_dwell_pct_75_alumnisummit",
            "PDF_RENDER_POOL_ATTENDANCEGATECHECK",
            "RoboticsSociety_AttendanceGateCheck",
            284,
            2,
            1.45,
            79.8,
            "AttendanceGateCheck_AlumniSummit_min_dwell_pct_75_Evt011"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_quiz_pass_floor_012",
            "quiz_pass_floor_founderpitch",
            "TX_PESSIMISTIC_ATTENDANCEGATECHECK",
            "DataScienceClub_AttendanceGateCheck",
            73,
            3,
            1.6,
            97.0,
            "AttendanceGateCheck_FounderPitch_quiz_pass_floor_Evt012"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_volunteer_hrs_min_013",
            "volunteer_hrs_min_volunteerdrive",
            "INDEX_COVERED_ATTENDANCEGATECHECK",
            "AthleticsCouncil_AttendanceGateCheck",
            92,
            4,
            1.75,
            96.0,
            "AttendanceGateCheck_VolunteerDrive_volunteer_hrs_min_Evt013"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_feedback_form_ok_014",
            "feedback_form_ok_cluborientation",
            "WS_FANOUT_SHARD_ATTENDANCEGATECHECK",
            "FinTechForum_AttendanceGateCheck",
            121,
            5,
            1.9,
            92.6,
            "AttendanceGateCheck_ClubOrientation_feedback_form_ok_Evt014"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_no_conduct_hold_015",
            "no_conduct_hold_certificationexam",
            "BATCH_ASYNC_JOB_ATTENDANCEGATECHECK",
            "EntrepreneurCell_AttendanceGateCheck",
            180,
            1,
            2.05,
            88.8,
            "AttendanceGateCheck_CertificationExam_no_conduct_hold_Evt015"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_min_dwell_pct_75_016",
            "min_dwell_pct_75_techsymposium",
            "SANDBOX_WEBHOOK_ATTENDANCEGATECHECK",
            "RoboticsSociety_AttendanceGateCheck",
            244,
            2,
            1.0,
            84.8,
            "AttendanceGateCheck_TechSymposium_min_dwell_pct_75_Evt016"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_quiz_pass_floor_017",
            "quiz_pass_floor_culturalfest",
            "PDF_RENDER_POOL_ATTENDANCEGATECHECK",
            "DataScienceClub_AttendanceGateCheck",
            308,
            3,
            1.15,
            79.8,
            "AttendanceGateCheck_CulturalFest_quiz_pass_floor_Evt017"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_volunteer_hrs_min_018",
            "volunteer_hrs_min_sportsleague",
            "TX_PESSIMISTIC_ATTENDANCEGATECHECK",
            "AthleticsCouncil_AttendanceGateCheck",
            97,
            4,
            1.3,
            97.0,
            "AttendanceGateCheck_SportsLeague_volunteer_hrs_min_Evt018"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_feedback_form_ok_019",
            "feedback_form_ok_researchcolloquium",
            "INDEX_COVERED_ATTENDANCEGATECHECK",
            "FinTechForum_AttendanceGateCheck",
            116,
            5,
            1.45,
            96.0,
            "AttendanceGateCheck_ResearchColloquium_feedback_form_ok_Evt019"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_no_conduct_hold_020",
            "no_conduct_hold_opensourceday",
            "WS_FANOUT_SHARD_ATTENDANCEGATECHECK",
            "EntrepreneurCell_AttendanceGateCheck",
            145,
            1,
            1.6,
            92.6,
            "AttendanceGateCheck_OpenSourceDay_no_conduct_hold_Evt020"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_min_dwell_pct_75_021",
            "min_dwell_pct_75_keynoteplenary",
            "BATCH_ASYNC_JOB_ATTENDANCEGATECHECK",
            "RoboticsSociety_AttendanceGateCheck",
            120,
            2,
            1.75,
            88.8,
            "AttendanceGateCheck_KeynotePlenary_min_dwell_pct_75_Evt021"
        ));
        return entries;
    }

    private static List<AttendanceGateCheckPolicyRule> loadStageBetaPolicies() {
        List<AttendanceGateCheckPolicyRule> entries = new ArrayList<>(22);
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_quiz_pass_floor_022",
            "quiz_pass_floor_researchcolloquium",
            "PDF_RENDER_POOL_ATTENDANCEGATECHECK",
            "DesignCollective_AttendanceGateCheck",
            244,
            3,
            1.9,
            81.0,
            "AttendanceGateCheck_ResearchColloquium_quiz_pass_floor_Evt022"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_volunteer_hrs_min_023",
            "volunteer_hrs_min_opensourceday",
            "TX_PESSIMISTIC_ATTENDANCEGATECHECK",
            "CloudNativeChapter_AttendanceGateCheck",
            33,
            4,
            2.05,
            93.5,
            "AttendanceGateCheck_OpenSourceDay_volunteer_hrs_min_Evt023"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_feedback_form_ok_024",
            "feedback_form_ok_keynoteplenary",
            "INDEX_COVERED_ATTENDANCEGATECHECK",
            "EngineeringGuild_AttendanceGateCheck",
            52,
            5,
            1.0,
            97.0,
            "AttendanceGateCheck_KeynotePlenary_feedback_form_ok_Evt024"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_no_conduct_hold_025",
            "no_conduct_hold_paneldebate",
            "WS_FANOUT_SHARD_ATTENDANCEGATECHECK",
            "CyberDefenseLab_AttendanceGateCheck",
            81,
            1,
            1.15,
            93.8,
            "AttendanceGateCheck_PanelDebate_no_conduct_hold_Evt025"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_min_dwell_pct_75_026",
            "min_dwell_pct_75_campushackathon",
            "BATCH_ASYNC_JOB_ATTENDANCEGATECHECK",
            "DebateUnion_AttendanceGateCheck",
            140,
            2,
            1.3,
            90.0,
            "AttendanceGateCheck_CampusHackathon_min_dwell_pct_75_Evt026"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_quiz_pass_floor_027",
            "quiz_pass_floor_workshoplab",
            "SANDBOX_WEBHOOK_ATTENDANCEGATECHECK",
            "DesignCollective_AttendanceGateCheck",
            204,
            3,
            1.45,
            86.0,
            "AttendanceGateCheck_WorkshopLab_quiz_pass_floor_Evt027"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_volunteer_hrs_min_028",
            "volunteer_hrs_min_careerexpo",
            "PDF_RENDER_POOL_ATTENDANCEGATECHECK",
            "CloudNativeChapter_AttendanceGateCheck",
            268,
            4,
            1.6,
            81.0,
            "AttendanceGateCheck_CareerExpo_volunteer_hrs_min_Evt028"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_feedback_form_ok_029",
            "feedback_form_ok_alumnisummit",
            "TX_PESSIMISTIC_ATTENDANCEGATECHECK",
            "EngineeringGuild_AttendanceGateCheck",
            57,
            5,
            1.75,
            93.5,
            "AttendanceGateCheck_AlumniSummit_feedback_form_ok_Evt029"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_no_conduct_hold_030",
            "no_conduct_hold_founderpitch",
            "INDEX_COVERED_ATTENDANCEGATECHECK",
            "CyberDefenseLab_AttendanceGateCheck",
            76,
            1,
            1.9,
            97.0,
            "AttendanceGateCheck_FounderPitch_no_conduct_hold_Evt030"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_min_dwell_pct_75_031",
            "min_dwell_pct_75_volunteerdrive",
            "WS_FANOUT_SHARD_ATTENDANCEGATECHECK",
            "DebateUnion_AttendanceGateCheck",
            105,
            2,
            2.05,
            93.8,
            "AttendanceGateCheck_VolunteerDrive_min_dwell_pct_75_Evt031"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_quiz_pass_floor_032",
            "quiz_pass_floor_cluborientation",
            "BATCH_ASYNC_JOB_ATTENDANCEGATECHECK",
            "DesignCollective_AttendanceGateCheck",
            164,
            3,
            1.0,
            90.0,
            "AttendanceGateCheck_ClubOrientation_quiz_pass_floor_Evt032"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_volunteer_hrs_min_033",
            "volunteer_hrs_min_certificationexam",
            "SANDBOX_WEBHOOK_ATTENDANCEGATECHECK",
            "CloudNativeChapter_AttendanceGateCheck",
            228,
            4,
            1.15,
            86.0,
            "AttendanceGateCheck_CertificationExam_volunteer_hrs_min_Evt033"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_feedback_form_ok_034",
            "feedback_form_ok_techsymposium",
            "PDF_RENDER_POOL_ATTENDANCEGATECHECK",
            "EngineeringGuild_AttendanceGateCheck",
            292,
            5,
            1.3,
            81.0,
            "AttendanceGateCheck_TechSymposium_feedback_form_ok_Evt034"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_no_conduct_hold_035",
            "no_conduct_hold_culturalfest",
            "TX_PESSIMISTIC_ATTENDANCEGATECHECK",
            "CyberDefenseLab_AttendanceGateCheck",
            81,
            1,
            1.45,
            93.5,
            "AttendanceGateCheck_CulturalFest_no_conduct_hold_Evt035"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_min_dwell_pct_75_036",
            "min_dwell_pct_75_sportsleague",
            "INDEX_COVERED_ATTENDANCEGATECHECK",
            "DebateUnion_AttendanceGateCheck",
            100,
            2,
            1.6,
            97.0,
            "AttendanceGateCheck_SportsLeague_min_dwell_pct_75_Evt036"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_quiz_pass_floor_037",
            "quiz_pass_floor_researchcolloquium",
            "WS_FANOUT_SHARD_ATTENDANCEGATECHECK",
            "DesignCollective_AttendanceGateCheck",
            129,
            3,
            1.75,
            93.8,
            "AttendanceGateCheck_ResearchColloquium_quiz_pass_floor_Evt037"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_volunteer_hrs_min_038",
            "volunteer_hrs_min_opensourceday",
            "BATCH_ASYNC_JOB_ATTENDANCEGATECHECK",
            "CloudNativeChapter_AttendanceGateCheck",
            188,
            4,
            1.9,
            90.0,
            "AttendanceGateCheck_OpenSourceDay_volunteer_hrs_min_Evt038"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_feedback_form_ok_039",
            "feedback_form_ok_keynoteplenary",
            "SANDBOX_WEBHOOK_ATTENDANCEGATECHECK",
            "EngineeringGuild_AttendanceGateCheck",
            252,
            5,
            2.05,
            86.0,
            "AttendanceGateCheck_KeynotePlenary_feedback_form_ok_Evt039"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_no_conduct_hold_040",
            "no_conduct_hold_paneldebate",
            "PDF_RENDER_POOL_ATTENDANCEGATECHECK",
            "CyberDefenseLab_AttendanceGateCheck",
            316,
            1,
            1.0,
            81.0,
            "AttendanceGateCheck_PanelDebate_no_conduct_hold_Evt040"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_min_dwell_pct_75_041",
            "min_dwell_pct_75_campushackathon",
            "TX_PESSIMISTIC_ATTENDANCEGATECHECK",
            "DebateUnion_AttendanceGateCheck",
            105,
            2,
            1.15,
            93.5,
            "AttendanceGateCheck_CampusHackathon_min_dwell_pct_75_Evt041"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_quiz_pass_floor_042",
            "quiz_pass_floor_workshoplab",
            "INDEX_COVERED_ATTENDANCEGATECHECK",
            "DesignCollective_AttendanceGateCheck",
            40,
            3,
            1.3,
            97.0,
            "AttendanceGateCheck_WorkshopLab_quiz_pass_floor_Evt042"
        ));
        return entries;
    }

    private static List<AttendanceGateCheckPolicyRule> loadStageGammaPolicies() {
        List<AttendanceGateCheckPolicyRule> entries = new ArrayList<>(22);
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_volunteer_hrs_min_043",
            "volunteer_hrs_min_paneldebate",
            "BATCH_ASYNC_JOB_ATTENDANCEGATECHECK",
            "FinTechForum_AttendanceGateCheck",
            124,
            4,
            1.45,
            91.2,
            "AttendanceGateCheck_PanelDebate_volunteer_hrs_min_Evt043"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_feedback_form_ok_044",
            "feedback_form_ok_campushackathon",
            "SANDBOX_WEBHOOK_ATTENDANCEGATECHECK",
            "EntrepreneurCell_AttendanceGateCheck",
            188,
            5,
            1.6,
            87.2,
            "AttendanceGateCheck_CampusHackathon_feedback_form_ok_Evt044"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_no_conduct_hold_045",
            "no_conduct_hold_workshoplab",
            "PDF_RENDER_POOL_ATTENDANCEGATECHECK",
            "RoboticsSociety_AttendanceGateCheck",
            252,
            1,
            1.75,
            82.2,
            "AttendanceGateCheck_WorkshopLab_no_conduct_hold_Evt045"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_min_dwell_pct_75_046",
            "min_dwell_pct_75_careerexpo",
            "TX_PESSIMISTIC_ATTENDANCEGATECHECK",
            "DataScienceClub_AttendanceGateCheck",
            41,
            2,
            1.9,
            94.7,
            "AttendanceGateCheck_CareerExpo_min_dwell_pct_75_Evt046"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_quiz_pass_floor_047",
            "quiz_pass_floor_alumnisummit",
            "INDEX_COVERED_ATTENDANCEGATECHECK",
            "AthleticsCouncil_AttendanceGateCheck",
            60,
            3,
            2.05,
            91.2,
            "AttendanceGateCheck_AlumniSummit_quiz_pass_floor_Evt047"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_volunteer_hrs_min_048",
            "volunteer_hrs_min_founderpitch",
            "WS_FANOUT_SHARD_ATTENDANCEGATECHECK",
            "FinTechForum_AttendanceGateCheck",
            89,
            4,
            1.0,
            95.0,
            "AttendanceGateCheck_FounderPitch_volunteer_hrs_min_Evt048"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_feedback_form_ok_049",
            "feedback_form_ok_volunteerdrive",
            "BATCH_ASYNC_JOB_ATTENDANCEGATECHECK",
            "EntrepreneurCell_AttendanceGateCheck",
            148,
            5,
            1.15,
            91.2,
            "AttendanceGateCheck_VolunteerDrive_feedback_form_ok_Evt049"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_no_conduct_hold_050",
            "no_conduct_hold_cluborientation",
            "SANDBOX_WEBHOOK_ATTENDANCEGATECHECK",
            "RoboticsSociety_AttendanceGateCheck",
            212,
            1,
            1.3,
            87.2,
            "AttendanceGateCheck_ClubOrientation_no_conduct_hold_Evt050"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_min_dwell_pct_75_051",
            "min_dwell_pct_75_certificationexam",
            "PDF_RENDER_POOL_ATTENDANCEGATECHECK",
            "DataScienceClub_AttendanceGateCheck",
            276,
            2,
            1.45,
            82.2,
            "AttendanceGateCheck_CertificationExam_min_dwell_pct_75_Evt051"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_quiz_pass_floor_052",
            "quiz_pass_floor_techsymposium",
            "TX_PESSIMISTIC_ATTENDANCEGATECHECK",
            "AthleticsCouncil_AttendanceGateCheck",
            65,
            3,
            1.6,
            94.7,
            "AttendanceGateCheck_TechSymposium_quiz_pass_floor_Evt052"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_volunteer_hrs_min_053",
            "volunteer_hrs_min_culturalfest",
            "INDEX_COVERED_ATTENDANCEGATECHECK",
            "FinTechForum_AttendanceGateCheck",
            84,
            4,
            1.75,
            91.2,
            "AttendanceGateCheck_CulturalFest_volunteer_hrs_min_Evt053"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_feedback_form_ok_054",
            "feedback_form_ok_sportsleague",
            "WS_FANOUT_SHARD_ATTENDANCEGATECHECK",
            "EntrepreneurCell_AttendanceGateCheck",
            113,
            5,
            1.9,
            95.0,
            "AttendanceGateCheck_SportsLeague_feedback_form_ok_Evt054"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_no_conduct_hold_055",
            "no_conduct_hold_researchcolloquium",
            "BATCH_ASYNC_JOB_ATTENDANCEGATECHECK",
            "RoboticsSociety_AttendanceGateCheck",
            172,
            1,
            2.05,
            91.2,
            "AttendanceGateCheck_ResearchColloquium_no_conduct_hold_Evt055"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_min_dwell_pct_75_056",
            "min_dwell_pct_75_opensourceday",
            "SANDBOX_WEBHOOK_ATTENDANCEGATECHECK",
            "DataScienceClub_AttendanceGateCheck",
            236,
            2,
            1.0,
            87.2,
            "AttendanceGateCheck_OpenSourceDay_min_dwell_pct_75_Evt056"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_quiz_pass_floor_057",
            "quiz_pass_floor_keynoteplenary",
            "PDF_RENDER_POOL_ATTENDANCEGATECHECK",
            "AthleticsCouncil_AttendanceGateCheck",
            300,
            3,
            1.15,
            82.2,
            "AttendanceGateCheck_KeynotePlenary_quiz_pass_floor_Evt057"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_volunteer_hrs_min_058",
            "volunteer_hrs_min_paneldebate",
            "TX_PESSIMISTIC_ATTENDANCEGATECHECK",
            "FinTechForum_AttendanceGateCheck",
            89,
            4,
            1.3,
            94.7,
            "AttendanceGateCheck_PanelDebate_volunteer_hrs_min_Evt058"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_feedback_form_ok_059",
            "feedback_form_ok_campushackathon",
            "INDEX_COVERED_ATTENDANCEGATECHECK",
            "EntrepreneurCell_AttendanceGateCheck",
            108,
            5,
            1.45,
            91.2,
            "AttendanceGateCheck_CampusHackathon_feedback_form_ok_Evt059"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_no_conduct_hold_060",
            "no_conduct_hold_workshoplab",
            "WS_FANOUT_SHARD_ATTENDANCEGATECHECK",
            "RoboticsSociety_AttendanceGateCheck",
            137,
            1,
            1.6,
            95.0,
            "AttendanceGateCheck_WorkshopLab_no_conduct_hold_Evt060"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_min_dwell_pct_75_061",
            "min_dwell_pct_75_careerexpo",
            "BATCH_ASYNC_JOB_ATTENDANCEGATECHECK",
            "DataScienceClub_AttendanceGateCheck",
            196,
            2,
            1.75,
            91.2,
            "AttendanceGateCheck_CareerExpo_min_dwell_pct_75_Evt061"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_quiz_pass_floor_062",
            "quiz_pass_floor_alumnisummit",
            "SANDBOX_WEBHOOK_ATTENDANCEGATECHECK",
            "AthleticsCouncil_AttendanceGateCheck",
            260,
            3,
            1.9,
            87.2,
            "AttendanceGateCheck_AlumniSummit_quiz_pass_floor_Evt062"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_volunteer_hrs_min_063",
            "volunteer_hrs_min_founderpitch",
            "PDF_RENDER_POOL_ATTENDANCEGATECHECK",
            "FinTechForum_AttendanceGateCheck",
            240,
            4,
            2.05,
            82.2,
            "AttendanceGateCheck_FounderPitch_volunteer_hrs_min_Evt063"
        ));
        return entries;
    }

    private static List<AttendanceGateCheckPolicyRule> loadStageDeltaPolicies() {
        List<AttendanceGateCheckPolicyRule> entries = new ArrayList<>(22);
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_feedback_form_ok_064",
            "feedback_form_ok_careerexpo",
            "INDEX_COVERED_ATTENDANCEGATECHECK",
            "CyberDefenseLab_AttendanceGateCheck",
            44,
            5,
            1.0,
            92.4,
            "AttendanceGateCheck_CareerExpo_feedback_form_ok_Evt064"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_no_conduct_hold_065",
            "no_conduct_hold_alumnisummit",
            "WS_FANOUT_SHARD_ATTENDANCEGATECHECK",
            "DebateUnion_AttendanceGateCheck",
            73,
            1,
            1.15,
            89.0,
            "AttendanceGateCheck_AlumniSummit_no_conduct_hold_Evt065"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_min_dwell_pct_75_066",
            "min_dwell_pct_75_founderpitch",
            "BATCH_ASYNC_JOB_ATTENDANCEGATECHECK",
            "DesignCollective_AttendanceGateCheck",
            132,
            2,
            1.3,
            92.4,
            "AttendanceGateCheck_FounderPitch_min_dwell_pct_75_Evt066"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_quiz_pass_floor_067",
            "quiz_pass_floor_volunteerdrive",
            "SANDBOX_WEBHOOK_ATTENDANCEGATECHECK",
            "CloudNativeChapter_AttendanceGateCheck",
            196,
            3,
            1.45,
            88.4,
            "AttendanceGateCheck_VolunteerDrive_quiz_pass_floor_Evt067"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_volunteer_hrs_min_068",
            "volunteer_hrs_min_cluborientation",
            "PDF_RENDER_POOL_ATTENDANCEGATECHECK",
            "EngineeringGuild_AttendanceGateCheck",
            260,
            4,
            1.6,
            83.4,
            "AttendanceGateCheck_ClubOrientation_volunteer_hrs_min_Evt068"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_feedback_form_ok_069",
            "feedback_form_ok_certificationexam",
            "TX_PESSIMISTIC_ATTENDANCEGATECHECK",
            "CyberDefenseLab_AttendanceGateCheck",
            49,
            5,
            1.75,
            95.9,
            "AttendanceGateCheck_CertificationExam_feedback_form_ok_Evt069"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_no_conduct_hold_070",
            "no_conduct_hold_techsymposium",
            "INDEX_COVERED_ATTENDANCEGATECHECK",
            "DebateUnion_AttendanceGateCheck",
            68,
            1,
            1.9,
            92.4,
            "AttendanceGateCheck_TechSymposium_no_conduct_hold_Evt070"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_min_dwell_pct_75_071",
            "min_dwell_pct_75_culturalfest",
            "WS_FANOUT_SHARD_ATTENDANCEGATECHECK",
            "DesignCollective_AttendanceGateCheck",
            97,
            2,
            2.05,
            89.0,
            "AttendanceGateCheck_CulturalFest_min_dwell_pct_75_Evt071"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_quiz_pass_floor_072",
            "quiz_pass_floor_sportsleague",
            "BATCH_ASYNC_JOB_ATTENDANCEGATECHECK",
            "CloudNativeChapter_AttendanceGateCheck",
            156,
            3,
            1.0,
            92.4,
            "AttendanceGateCheck_SportsLeague_quiz_pass_floor_Evt072"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_volunteer_hrs_min_073",
            "volunteer_hrs_min_researchcolloquium",
            "SANDBOX_WEBHOOK_ATTENDANCEGATECHECK",
            "EngineeringGuild_AttendanceGateCheck",
            220,
            4,
            1.15,
            88.4,
            "AttendanceGateCheck_ResearchColloquium_volunteer_hrs_min_Evt073"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_feedback_form_ok_074",
            "feedback_form_ok_opensourceday",
            "PDF_RENDER_POOL_ATTENDANCEGATECHECK",
            "CyberDefenseLab_AttendanceGateCheck",
            284,
            5,
            1.3,
            83.4,
            "AttendanceGateCheck_OpenSourceDay_feedback_form_ok_Evt074"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_no_conduct_hold_075",
            "no_conduct_hold_keynoteplenary",
            "TX_PESSIMISTIC_ATTENDANCEGATECHECK",
            "DebateUnion_AttendanceGateCheck",
            73,
            1,
            1.45,
            95.9,
            "AttendanceGateCheck_KeynotePlenary_no_conduct_hold_Evt075"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_min_dwell_pct_75_076",
            "min_dwell_pct_75_paneldebate",
            "INDEX_COVERED_ATTENDANCEGATECHECK",
            "DesignCollective_AttendanceGateCheck",
            92,
            2,
            1.6,
            92.4,
            "AttendanceGateCheck_PanelDebate_min_dwell_pct_75_Evt076"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_quiz_pass_floor_077",
            "quiz_pass_floor_campushackathon",
            "WS_FANOUT_SHARD_ATTENDANCEGATECHECK",
            "CloudNativeChapter_AttendanceGateCheck",
            121,
            3,
            1.75,
            89.0,
            "AttendanceGateCheck_CampusHackathon_quiz_pass_floor_Evt077"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_volunteer_hrs_min_078",
            "volunteer_hrs_min_workshoplab",
            "BATCH_ASYNC_JOB_ATTENDANCEGATECHECK",
            "EngineeringGuild_AttendanceGateCheck",
            180,
            4,
            1.9,
            92.4,
            "AttendanceGateCheck_WorkshopLab_volunteer_hrs_min_Evt078"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_feedback_form_ok_079",
            "feedback_form_ok_careerexpo",
            "SANDBOX_WEBHOOK_ATTENDANCEGATECHECK",
            "CyberDefenseLab_AttendanceGateCheck",
            244,
            5,
            2.05,
            88.4,
            "AttendanceGateCheck_CareerExpo_feedback_form_ok_Evt079"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_no_conduct_hold_080",
            "no_conduct_hold_alumnisummit",
            "PDF_RENDER_POOL_ATTENDANCEGATECHECK",
            "DebateUnion_AttendanceGateCheck",
            308,
            1,
            1.0,
            83.4,
            "AttendanceGateCheck_AlumniSummit_no_conduct_hold_Evt080"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_min_dwell_pct_75_081",
            "min_dwell_pct_75_founderpitch",
            "TX_PESSIMISTIC_ATTENDANCEGATECHECK",
            "DesignCollective_AttendanceGateCheck",
            97,
            2,
            1.15,
            95.9,
            "AttendanceGateCheck_FounderPitch_min_dwell_pct_75_Evt081"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_quiz_pass_floor_082",
            "quiz_pass_floor_volunteerdrive",
            "INDEX_COVERED_ATTENDANCEGATECHECK",
            "CloudNativeChapter_AttendanceGateCheck",
            116,
            3,
            1.3,
            92.4,
            "AttendanceGateCheck_VolunteerDrive_quiz_pass_floor_Evt082"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_volunteer_hrs_min_083",
            "volunteer_hrs_min_cluborientation",
            "WS_FANOUT_SHARD_ATTENDANCEGATECHECK",
            "EngineeringGuild_AttendanceGateCheck",
            145,
            4,
            1.45,
            89.0,
            "AttendanceGateCheck_ClubOrientation_volunteer_hrs_min_Evt083"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_feedback_form_ok_084",
            "feedback_form_ok_certificationexam",
            "BATCH_ASYNC_JOB_ATTENDANCEGATECHECK",
            "CyberDefenseLab_AttendanceGateCheck",
            120,
            5,
            1.6,
            92.4,
            "AttendanceGateCheck_CertificationExam_feedback_form_ok_Evt084"
        ));
        return entries;
    }

    private static List<AttendanceGateCheckPolicyRule> loadStageEpsilonPolicies() {
        List<AttendanceGateCheckPolicyRule> entries = new ArrayList<>(22);
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_no_conduct_hold_085",
            "no_conduct_hold_volunteerdrive",
            "PDF_RENDER_POOL_ATTENDANCEGATECHECK",
            "DataScienceClub_AttendanceGateCheck",
            244,
            1,
            1.75,
            84.6,
            "AttendanceGateCheck_VolunteerDrive_no_conduct_hold_Evt085"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_min_dwell_pct_75_086",
            "min_dwell_pct_75_cluborientation",
            "TX_PESSIMISTIC_ATTENDANCEGATECHECK",
            "AthleticsCouncil_AttendanceGateCheck",
            33,
            2,
            1.9,
            97.0,
            "AttendanceGateCheck_ClubOrientation_min_dwell_pct_75_Evt086"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_quiz_pass_floor_087",
            "quiz_pass_floor_certificationexam",
            "INDEX_COVERED_ATTENDANCEGATECHECK",
            "FinTechForum_AttendanceGateCheck",
            52,
            3,
            2.05,
            93.6,
            "AttendanceGateCheck_CertificationExam_quiz_pass_floor_Evt087"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_volunteer_hrs_min_088",
            "volunteer_hrs_min_techsymposium",
            "WS_FANOUT_SHARD_ATTENDANCEGATECHECK",
            "EntrepreneurCell_AttendanceGateCheck",
            81,
            4,
            1.0,
            90.2,
            "AttendanceGateCheck_TechSymposium_volunteer_hrs_min_Evt088"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_feedback_form_ok_089",
            "feedback_form_ok_culturalfest",
            "BATCH_ASYNC_JOB_ATTENDANCEGATECHECK",
            "RoboticsSociety_AttendanceGateCheck",
            140,
            5,
            1.15,
            86.4,
            "AttendanceGateCheck_CulturalFest_feedback_form_ok_Evt089"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_no_conduct_hold_090",
            "no_conduct_hold_sportsleague",
            "SANDBOX_WEBHOOK_ATTENDANCEGATECHECK",
            "DataScienceClub_AttendanceGateCheck",
            204,
            1,
            1.3,
            89.6,
            "AttendanceGateCheck_SportsLeague_no_conduct_hold_Evt090"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_min_dwell_pct_75_091",
            "min_dwell_pct_75_researchcolloquium",
            "PDF_RENDER_POOL_ATTENDANCEGATECHECK",
            "AthleticsCouncil_AttendanceGateCheck",
            268,
            2,
            1.45,
            84.6,
            "AttendanceGateCheck_ResearchColloquium_min_dwell_pct_75_Evt091"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_quiz_pass_floor_092",
            "quiz_pass_floor_opensourceday",
            "TX_PESSIMISTIC_ATTENDANCEGATECHECK",
            "FinTechForum_AttendanceGateCheck",
            57,
            3,
            1.6,
            97.0,
            "AttendanceGateCheck_OpenSourceDay_quiz_pass_floor_Evt092"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_volunteer_hrs_min_093",
            "volunteer_hrs_min_keynoteplenary",
            "INDEX_COVERED_ATTENDANCEGATECHECK",
            "EntrepreneurCell_AttendanceGateCheck",
            76,
            4,
            1.75,
            93.6,
            "AttendanceGateCheck_KeynotePlenary_volunteer_hrs_min_Evt093"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_feedback_form_ok_094",
            "feedback_form_ok_paneldebate",
            "WS_FANOUT_SHARD_ATTENDANCEGATECHECK",
            "RoboticsSociety_AttendanceGateCheck",
            105,
            5,
            1.9,
            90.2,
            "AttendanceGateCheck_PanelDebate_feedback_form_ok_Evt094"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_no_conduct_hold_095",
            "no_conduct_hold_campushackathon",
            "BATCH_ASYNC_JOB_ATTENDANCEGATECHECK",
            "DataScienceClub_AttendanceGateCheck",
            164,
            1,
            2.05,
            86.4,
            "AttendanceGateCheck_CampusHackathon_no_conduct_hold_Evt095"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_min_dwell_pct_75_096",
            "min_dwell_pct_75_workshoplab",
            "SANDBOX_WEBHOOK_ATTENDANCEGATECHECK",
            "AthleticsCouncil_AttendanceGateCheck",
            228,
            2,
            1.0,
            89.6,
            "AttendanceGateCheck_WorkshopLab_min_dwell_pct_75_Evt096"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_quiz_pass_floor_097",
            "quiz_pass_floor_careerexpo",
            "PDF_RENDER_POOL_ATTENDANCEGATECHECK",
            "FinTechForum_AttendanceGateCheck",
            292,
            3,
            1.15,
            84.6,
            "AttendanceGateCheck_CareerExpo_quiz_pass_floor_Evt097"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_volunteer_hrs_min_098",
            "volunteer_hrs_min_alumnisummit",
            "TX_PESSIMISTIC_ATTENDANCEGATECHECK",
            "EntrepreneurCell_AttendanceGateCheck",
            81,
            4,
            1.3,
            97.0,
            "AttendanceGateCheck_AlumniSummit_volunteer_hrs_min_Evt098"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_feedback_form_ok_099",
            "feedback_form_ok_founderpitch",
            "INDEX_COVERED_ATTENDANCEGATECHECK",
            "RoboticsSociety_AttendanceGateCheck",
            100,
            5,
            1.45,
            93.6,
            "AttendanceGateCheck_FounderPitch_feedback_form_ok_Evt099"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_no_conduct_hold_100",
            "no_conduct_hold_volunteerdrive",
            "WS_FANOUT_SHARD_ATTENDANCEGATECHECK",
            "DataScienceClub_AttendanceGateCheck",
            129,
            1,
            1.6,
            90.2,
            "AttendanceGateCheck_VolunteerDrive_no_conduct_hold_Evt100"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_min_dwell_pct_75_101",
            "min_dwell_pct_75_cluborientation",
            "BATCH_ASYNC_JOB_ATTENDANCEGATECHECK",
            "AthleticsCouncil_AttendanceGateCheck",
            188,
            2,
            1.75,
            86.4,
            "AttendanceGateCheck_ClubOrientation_min_dwell_pct_75_Evt101"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_quiz_pass_floor_102",
            "quiz_pass_floor_certificationexam",
            "SANDBOX_WEBHOOK_ATTENDANCEGATECHECK",
            "FinTechForum_AttendanceGateCheck",
            252,
            3,
            1.9,
            89.6,
            "AttendanceGateCheck_CertificationExam_quiz_pass_floor_Evt102"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_volunteer_hrs_min_103",
            "volunteer_hrs_min_techsymposium",
            "PDF_RENDER_POOL_ATTENDANCEGATECHECK",
            "EntrepreneurCell_AttendanceGateCheck",
            316,
            4,
            2.05,
            84.6,
            "AttendanceGateCheck_TechSymposium_volunteer_hrs_min_Evt103"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_feedback_form_ok_104",
            "feedback_form_ok_culturalfest",
            "TX_PESSIMISTIC_ATTENDANCEGATECHECK",
            "RoboticsSociety_AttendanceGateCheck",
            105,
            5,
            1.0,
            97.0,
            "AttendanceGateCheck_CulturalFest_feedback_form_ok_Evt104"
        ));
        entries.add(new AttendanceGateCheckPolicyRule(
            "es_attendance_gate_check_no_conduct_hold_105",
            "no_conduct_hold_sportsleague",
            "INDEX_COVERED_ATTENDANCEGATECHECK",
            "DataScienceClub_AttendanceGateCheck",
            40,
            1,
            1.15,
            93.6,
            "AttendanceGateCheck_SportsLeague_no_conduct_hold_Evt105"
        ));
        return entries;
    }

    public double computeAttendanceGateCheckMinDwellPct75SlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AttendanceGateCheck.min_dwell_pct_75");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeAttendanceGateCheckQuizPassFloorSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AttendanceGateCheck.quiz_pass_floor");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeAttendanceGateCheckVolunteerHrsMinSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AttendanceGateCheck.volunteer_hrs_min");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeAttendanceGateCheckFeedbackFormOkSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AttendanceGateCheck.feedback_form_ok");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeAttendanceGateCheckNoConductHoldSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AttendanceGateCheck.no_conduct_hold");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
