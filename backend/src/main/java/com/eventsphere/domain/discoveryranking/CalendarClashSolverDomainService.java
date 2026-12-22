package com.eventsphere.domain.discoveryranking;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class CalendarClashSolverDomainService {

    public record CalendarClashSolverPolicyRule(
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

    public record CalendarClashSolverAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<CalendarClashSolverPolicyRule> violations
    ) {}

    private final Map<String, CalendarClashSolverPolicyRule> policyCatalog = new LinkedHashMap<>();

    public CalendarClashSolverDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<CalendarClashSolverPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public CalendarClashSolverAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<CalendarClashSolverPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new CalendarClashSolverAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<CalendarClashSolverPolicyRule> loadStageAlphaPolicies() {
        List<CalendarClashSolverPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_slot_overlap_check_001",
            "slot_overlap_check_techsymposium",
            "INDEX_COVERED_CALENDARCLASHSOLVER",
            "RoboticsSociety_CalendarClashSolver",
            44,
            2,
            1.15,
            96.0,
            "CalendarClashSolver_TechSymposium_slot_overlap_check_Evt001"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_travel_buffer_min_002",
            "travel_buffer_min_culturalfest",
            "WS_FANOUT_SHARD_CALENDARCLASHSOLVER",
            "DataScienceClub_CalendarClashSolver",
            73,
            3,
            1.3,
            92.6,
            "CalendarClashSolver_CulturalFest_travel_buffer_min_Evt002"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_priority_bookmark_003",
            "priority_bookmark_sportsleague",
            "BATCH_ASYNC_JOB_CALENDARCLASHSOLVER",
            "AthleticsCouncil_CalendarClashSolver",
            132,
            4,
            1.45,
            88.8,
            "CalendarClashSolver_SportsLeague_priority_bookmark_Evt003"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_ics_rrule_expand_004",
            "ics_rrule_expand_researchcolloquium",
            "SANDBOX_WEBHOOK_CALENDARCLASHSOLVER",
            "FinTechForum_CalendarClashSolver",
            196,
            5,
            1.6,
            84.8,
            "CalendarClashSolver_ResearchColloquium_ics_rrule_expand_Evt004"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_series_digest_005",
            "series_digest_opensourceday",
            "PDF_RENDER_POOL_CALENDARCLASHSOLVER",
            "EntrepreneurCell_CalendarClashSolver",
            260,
            1,
            1.75,
            79.8,
            "CalendarClashSolver_OpenSourceDay_series_digest_Evt005"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_slot_overlap_check_006",
            "slot_overlap_check_keynoteplenary",
            "TX_PESSIMISTIC_CALENDARCLASHSOLVER",
            "RoboticsSociety_CalendarClashSolver",
            49,
            2,
            1.9,
            97.0,
            "CalendarClashSolver_KeynotePlenary_slot_overlap_check_Evt006"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_travel_buffer_min_007",
            "travel_buffer_min_paneldebate",
            "INDEX_COVERED_CALENDARCLASHSOLVER",
            "DataScienceClub_CalendarClashSolver",
            68,
            3,
            2.05,
            96.0,
            "CalendarClashSolver_PanelDebate_travel_buffer_min_Evt007"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_priority_bookmark_008",
            "priority_bookmark_campushackathon",
            "WS_FANOUT_SHARD_CALENDARCLASHSOLVER",
            "AthleticsCouncil_CalendarClashSolver",
            97,
            4,
            1.0,
            92.6,
            "CalendarClashSolver_CampusHackathon_priority_bookmark_Evt008"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_ics_rrule_expand_009",
            "ics_rrule_expand_workshoplab",
            "BATCH_ASYNC_JOB_CALENDARCLASHSOLVER",
            "FinTechForum_CalendarClashSolver",
            156,
            5,
            1.15,
            88.8,
            "CalendarClashSolver_WorkshopLab_ics_rrule_expand_Evt009"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_series_digest_010",
            "series_digest_careerexpo",
            "SANDBOX_WEBHOOK_CALENDARCLASHSOLVER",
            "EntrepreneurCell_CalendarClashSolver",
            220,
            1,
            1.3,
            84.8,
            "CalendarClashSolver_CareerExpo_series_digest_Evt010"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_slot_overlap_check_011",
            "slot_overlap_check_alumnisummit",
            "PDF_RENDER_POOL_CALENDARCLASHSOLVER",
            "RoboticsSociety_CalendarClashSolver",
            284,
            2,
            1.45,
            79.8,
            "CalendarClashSolver_AlumniSummit_slot_overlap_check_Evt011"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_travel_buffer_min_012",
            "travel_buffer_min_founderpitch",
            "TX_PESSIMISTIC_CALENDARCLASHSOLVER",
            "DataScienceClub_CalendarClashSolver",
            73,
            3,
            1.6,
            97.0,
            "CalendarClashSolver_FounderPitch_travel_buffer_min_Evt012"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_priority_bookmark_013",
            "priority_bookmark_volunteerdrive",
            "INDEX_COVERED_CALENDARCLASHSOLVER",
            "AthleticsCouncil_CalendarClashSolver",
            92,
            4,
            1.75,
            96.0,
            "CalendarClashSolver_VolunteerDrive_priority_bookmark_Evt013"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_ics_rrule_expand_014",
            "ics_rrule_expand_cluborientation",
            "WS_FANOUT_SHARD_CALENDARCLASHSOLVER",
            "FinTechForum_CalendarClashSolver",
            121,
            5,
            1.9,
            92.6,
            "CalendarClashSolver_ClubOrientation_ics_rrule_expand_Evt014"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_series_digest_015",
            "series_digest_certificationexam",
            "BATCH_ASYNC_JOB_CALENDARCLASHSOLVER",
            "EntrepreneurCell_CalendarClashSolver",
            180,
            1,
            2.05,
            88.8,
            "CalendarClashSolver_CertificationExam_series_digest_Evt015"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_slot_overlap_check_016",
            "slot_overlap_check_techsymposium",
            "SANDBOX_WEBHOOK_CALENDARCLASHSOLVER",
            "RoboticsSociety_CalendarClashSolver",
            244,
            2,
            1.0,
            84.8,
            "CalendarClashSolver_TechSymposium_slot_overlap_check_Evt016"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_travel_buffer_min_017",
            "travel_buffer_min_culturalfest",
            "PDF_RENDER_POOL_CALENDARCLASHSOLVER",
            "DataScienceClub_CalendarClashSolver",
            308,
            3,
            1.15,
            79.8,
            "CalendarClashSolver_CulturalFest_travel_buffer_min_Evt017"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_priority_bookmark_018",
            "priority_bookmark_sportsleague",
            "TX_PESSIMISTIC_CALENDARCLASHSOLVER",
            "AthleticsCouncil_CalendarClashSolver",
            97,
            4,
            1.3,
            97.0,
            "CalendarClashSolver_SportsLeague_priority_bookmark_Evt018"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_ics_rrule_expand_019",
            "ics_rrule_expand_researchcolloquium",
            "INDEX_COVERED_CALENDARCLASHSOLVER",
            "FinTechForum_CalendarClashSolver",
            116,
            5,
            1.45,
            96.0,
            "CalendarClashSolver_ResearchColloquium_ics_rrule_expand_Evt019"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_series_digest_020",
            "series_digest_opensourceday",
            "WS_FANOUT_SHARD_CALENDARCLASHSOLVER",
            "EntrepreneurCell_CalendarClashSolver",
            145,
            1,
            1.6,
            92.6,
            "CalendarClashSolver_OpenSourceDay_series_digest_Evt020"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_slot_overlap_check_021",
            "slot_overlap_check_keynoteplenary",
            "BATCH_ASYNC_JOB_CALENDARCLASHSOLVER",
            "RoboticsSociety_CalendarClashSolver",
            120,
            2,
            1.75,
            88.8,
            "CalendarClashSolver_KeynotePlenary_slot_overlap_check_Evt021"
        ));
        return entries;
    }

    private static List<CalendarClashSolverPolicyRule> loadStageBetaPolicies() {
        List<CalendarClashSolverPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_travel_buffer_min_022",
            "travel_buffer_min_researchcolloquium",
            "PDF_RENDER_POOL_CALENDARCLASHSOLVER",
            "DesignCollective_CalendarClashSolver",
            244,
            3,
            1.9,
            81.0,
            "CalendarClashSolver_ResearchColloquium_travel_buffer_min_Evt022"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_priority_bookmark_023",
            "priority_bookmark_opensourceday",
            "TX_PESSIMISTIC_CALENDARCLASHSOLVER",
            "CloudNativeChapter_CalendarClashSolver",
            33,
            4,
            2.05,
            93.5,
            "CalendarClashSolver_OpenSourceDay_priority_bookmark_Evt023"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_ics_rrule_expand_024",
            "ics_rrule_expand_keynoteplenary",
            "INDEX_COVERED_CALENDARCLASHSOLVER",
            "EngineeringGuild_CalendarClashSolver",
            52,
            5,
            1.0,
            97.0,
            "CalendarClashSolver_KeynotePlenary_ics_rrule_expand_Evt024"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_series_digest_025",
            "series_digest_paneldebate",
            "WS_FANOUT_SHARD_CALENDARCLASHSOLVER",
            "CyberDefenseLab_CalendarClashSolver",
            81,
            1,
            1.15,
            93.8,
            "CalendarClashSolver_PanelDebate_series_digest_Evt025"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_slot_overlap_check_026",
            "slot_overlap_check_campushackathon",
            "BATCH_ASYNC_JOB_CALENDARCLASHSOLVER",
            "DebateUnion_CalendarClashSolver",
            140,
            2,
            1.3,
            90.0,
            "CalendarClashSolver_CampusHackathon_slot_overlap_check_Evt026"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_travel_buffer_min_027",
            "travel_buffer_min_workshoplab",
            "SANDBOX_WEBHOOK_CALENDARCLASHSOLVER",
            "DesignCollective_CalendarClashSolver",
            204,
            3,
            1.45,
            86.0,
            "CalendarClashSolver_WorkshopLab_travel_buffer_min_Evt027"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_priority_bookmark_028",
            "priority_bookmark_careerexpo",
            "PDF_RENDER_POOL_CALENDARCLASHSOLVER",
            "CloudNativeChapter_CalendarClashSolver",
            268,
            4,
            1.6,
            81.0,
            "CalendarClashSolver_CareerExpo_priority_bookmark_Evt028"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_ics_rrule_expand_029",
            "ics_rrule_expand_alumnisummit",
            "TX_PESSIMISTIC_CALENDARCLASHSOLVER",
            "EngineeringGuild_CalendarClashSolver",
            57,
            5,
            1.75,
            93.5,
            "CalendarClashSolver_AlumniSummit_ics_rrule_expand_Evt029"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_series_digest_030",
            "series_digest_founderpitch",
            "INDEX_COVERED_CALENDARCLASHSOLVER",
            "CyberDefenseLab_CalendarClashSolver",
            76,
            1,
            1.9,
            97.0,
            "CalendarClashSolver_FounderPitch_series_digest_Evt030"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_slot_overlap_check_031",
            "slot_overlap_check_volunteerdrive",
            "WS_FANOUT_SHARD_CALENDARCLASHSOLVER",
            "DebateUnion_CalendarClashSolver",
            105,
            2,
            2.05,
            93.8,
            "CalendarClashSolver_VolunteerDrive_slot_overlap_check_Evt031"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_travel_buffer_min_032",
            "travel_buffer_min_cluborientation",
            "BATCH_ASYNC_JOB_CALENDARCLASHSOLVER",
            "DesignCollective_CalendarClashSolver",
            164,
            3,
            1.0,
            90.0,
            "CalendarClashSolver_ClubOrientation_travel_buffer_min_Evt032"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_priority_bookmark_033",
            "priority_bookmark_certificationexam",
            "SANDBOX_WEBHOOK_CALENDARCLASHSOLVER",
            "CloudNativeChapter_CalendarClashSolver",
            228,
            4,
            1.15,
            86.0,
            "CalendarClashSolver_CertificationExam_priority_bookmark_Evt033"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_ics_rrule_expand_034",
            "ics_rrule_expand_techsymposium",
            "PDF_RENDER_POOL_CALENDARCLASHSOLVER",
            "EngineeringGuild_CalendarClashSolver",
            292,
            5,
            1.3,
            81.0,
            "CalendarClashSolver_TechSymposium_ics_rrule_expand_Evt034"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_series_digest_035",
            "series_digest_culturalfest",
            "TX_PESSIMISTIC_CALENDARCLASHSOLVER",
            "CyberDefenseLab_CalendarClashSolver",
            81,
            1,
            1.45,
            93.5,
            "CalendarClashSolver_CulturalFest_series_digest_Evt035"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_slot_overlap_check_036",
            "slot_overlap_check_sportsleague",
            "INDEX_COVERED_CALENDARCLASHSOLVER",
            "DebateUnion_CalendarClashSolver",
            100,
            2,
            1.6,
            97.0,
            "CalendarClashSolver_SportsLeague_slot_overlap_check_Evt036"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_travel_buffer_min_037",
            "travel_buffer_min_researchcolloquium",
            "WS_FANOUT_SHARD_CALENDARCLASHSOLVER",
            "DesignCollective_CalendarClashSolver",
            129,
            3,
            1.75,
            93.8,
            "CalendarClashSolver_ResearchColloquium_travel_buffer_min_Evt037"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_priority_bookmark_038",
            "priority_bookmark_opensourceday",
            "BATCH_ASYNC_JOB_CALENDARCLASHSOLVER",
            "CloudNativeChapter_CalendarClashSolver",
            188,
            4,
            1.9,
            90.0,
            "CalendarClashSolver_OpenSourceDay_priority_bookmark_Evt038"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_ics_rrule_expand_039",
            "ics_rrule_expand_keynoteplenary",
            "SANDBOX_WEBHOOK_CALENDARCLASHSOLVER",
            "EngineeringGuild_CalendarClashSolver",
            252,
            5,
            2.05,
            86.0,
            "CalendarClashSolver_KeynotePlenary_ics_rrule_expand_Evt039"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_series_digest_040",
            "series_digest_paneldebate",
            "PDF_RENDER_POOL_CALENDARCLASHSOLVER",
            "CyberDefenseLab_CalendarClashSolver",
            316,
            1,
            1.0,
            81.0,
            "CalendarClashSolver_PanelDebate_series_digest_Evt040"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_slot_overlap_check_041",
            "slot_overlap_check_campushackathon",
            "TX_PESSIMISTIC_CALENDARCLASHSOLVER",
            "DebateUnion_CalendarClashSolver",
            105,
            2,
            1.15,
            93.5,
            "CalendarClashSolver_CampusHackathon_slot_overlap_check_Evt041"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_travel_buffer_min_042",
            "travel_buffer_min_workshoplab",
            "INDEX_COVERED_CALENDARCLASHSOLVER",
            "DesignCollective_CalendarClashSolver",
            40,
            3,
            1.3,
            97.0,
            "CalendarClashSolver_WorkshopLab_travel_buffer_min_Evt042"
        ));
        return entries;
    }

    private static List<CalendarClashSolverPolicyRule> loadStageGammaPolicies() {
        List<CalendarClashSolverPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_priority_bookmark_043",
            "priority_bookmark_paneldebate",
            "BATCH_ASYNC_JOB_CALENDARCLASHSOLVER",
            "FinTechForum_CalendarClashSolver",
            124,
            4,
            1.45,
            91.2,
            "CalendarClashSolver_PanelDebate_priority_bookmark_Evt043"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_ics_rrule_expand_044",
            "ics_rrule_expand_campushackathon",
            "SANDBOX_WEBHOOK_CALENDARCLASHSOLVER",
            "EntrepreneurCell_CalendarClashSolver",
            188,
            5,
            1.6,
            87.2,
            "CalendarClashSolver_CampusHackathon_ics_rrule_expand_Evt044"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_series_digest_045",
            "series_digest_workshoplab",
            "PDF_RENDER_POOL_CALENDARCLASHSOLVER",
            "RoboticsSociety_CalendarClashSolver",
            252,
            1,
            1.75,
            82.2,
            "CalendarClashSolver_WorkshopLab_series_digest_Evt045"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_slot_overlap_check_046",
            "slot_overlap_check_careerexpo",
            "TX_PESSIMISTIC_CALENDARCLASHSOLVER",
            "DataScienceClub_CalendarClashSolver",
            41,
            2,
            1.9,
            94.7,
            "CalendarClashSolver_CareerExpo_slot_overlap_check_Evt046"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_travel_buffer_min_047",
            "travel_buffer_min_alumnisummit",
            "INDEX_COVERED_CALENDARCLASHSOLVER",
            "AthleticsCouncil_CalendarClashSolver",
            60,
            3,
            2.05,
            91.2,
            "CalendarClashSolver_AlumniSummit_travel_buffer_min_Evt047"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_priority_bookmark_048",
            "priority_bookmark_founderpitch",
            "WS_FANOUT_SHARD_CALENDARCLASHSOLVER",
            "FinTechForum_CalendarClashSolver",
            89,
            4,
            1.0,
            95.0,
            "CalendarClashSolver_FounderPitch_priority_bookmark_Evt048"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_ics_rrule_expand_049",
            "ics_rrule_expand_volunteerdrive",
            "BATCH_ASYNC_JOB_CALENDARCLASHSOLVER",
            "EntrepreneurCell_CalendarClashSolver",
            148,
            5,
            1.15,
            91.2,
            "CalendarClashSolver_VolunteerDrive_ics_rrule_expand_Evt049"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_series_digest_050",
            "series_digest_cluborientation",
            "SANDBOX_WEBHOOK_CALENDARCLASHSOLVER",
            "RoboticsSociety_CalendarClashSolver",
            212,
            1,
            1.3,
            87.2,
            "CalendarClashSolver_ClubOrientation_series_digest_Evt050"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_slot_overlap_check_051",
            "slot_overlap_check_certificationexam",
            "PDF_RENDER_POOL_CALENDARCLASHSOLVER",
            "DataScienceClub_CalendarClashSolver",
            276,
            2,
            1.45,
            82.2,
            "CalendarClashSolver_CertificationExam_slot_overlap_check_Evt051"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_travel_buffer_min_052",
            "travel_buffer_min_techsymposium",
            "TX_PESSIMISTIC_CALENDARCLASHSOLVER",
            "AthleticsCouncil_CalendarClashSolver",
            65,
            3,
            1.6,
            94.7,
            "CalendarClashSolver_TechSymposium_travel_buffer_min_Evt052"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_priority_bookmark_053",
            "priority_bookmark_culturalfest",
            "INDEX_COVERED_CALENDARCLASHSOLVER",
            "FinTechForum_CalendarClashSolver",
            84,
            4,
            1.75,
            91.2,
            "CalendarClashSolver_CulturalFest_priority_bookmark_Evt053"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_ics_rrule_expand_054",
            "ics_rrule_expand_sportsleague",
            "WS_FANOUT_SHARD_CALENDARCLASHSOLVER",
            "EntrepreneurCell_CalendarClashSolver",
            113,
            5,
            1.9,
            95.0,
            "CalendarClashSolver_SportsLeague_ics_rrule_expand_Evt054"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_series_digest_055",
            "series_digest_researchcolloquium",
            "BATCH_ASYNC_JOB_CALENDARCLASHSOLVER",
            "RoboticsSociety_CalendarClashSolver",
            172,
            1,
            2.05,
            91.2,
            "CalendarClashSolver_ResearchColloquium_series_digest_Evt055"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_slot_overlap_check_056",
            "slot_overlap_check_opensourceday",
            "SANDBOX_WEBHOOK_CALENDARCLASHSOLVER",
            "DataScienceClub_CalendarClashSolver",
            236,
            2,
            1.0,
            87.2,
            "CalendarClashSolver_OpenSourceDay_slot_overlap_check_Evt056"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_travel_buffer_min_057",
            "travel_buffer_min_keynoteplenary",
            "PDF_RENDER_POOL_CALENDARCLASHSOLVER",
            "AthleticsCouncil_CalendarClashSolver",
            300,
            3,
            1.15,
            82.2,
            "CalendarClashSolver_KeynotePlenary_travel_buffer_min_Evt057"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_priority_bookmark_058",
            "priority_bookmark_paneldebate",
            "TX_PESSIMISTIC_CALENDARCLASHSOLVER",
            "FinTechForum_CalendarClashSolver",
            89,
            4,
            1.3,
            94.7,
            "CalendarClashSolver_PanelDebate_priority_bookmark_Evt058"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_ics_rrule_expand_059",
            "ics_rrule_expand_campushackathon",
            "INDEX_COVERED_CALENDARCLASHSOLVER",
            "EntrepreneurCell_CalendarClashSolver",
            108,
            5,
            1.45,
            91.2,
            "CalendarClashSolver_CampusHackathon_ics_rrule_expand_Evt059"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_series_digest_060",
            "series_digest_workshoplab",
            "WS_FANOUT_SHARD_CALENDARCLASHSOLVER",
            "RoboticsSociety_CalendarClashSolver",
            137,
            1,
            1.6,
            95.0,
            "CalendarClashSolver_WorkshopLab_series_digest_Evt060"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_slot_overlap_check_061",
            "slot_overlap_check_careerexpo",
            "BATCH_ASYNC_JOB_CALENDARCLASHSOLVER",
            "DataScienceClub_CalendarClashSolver",
            196,
            2,
            1.75,
            91.2,
            "CalendarClashSolver_CareerExpo_slot_overlap_check_Evt061"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_travel_buffer_min_062",
            "travel_buffer_min_alumnisummit",
            "SANDBOX_WEBHOOK_CALENDARCLASHSOLVER",
            "AthleticsCouncil_CalendarClashSolver",
            260,
            3,
            1.9,
            87.2,
            "CalendarClashSolver_AlumniSummit_travel_buffer_min_Evt062"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_priority_bookmark_063",
            "priority_bookmark_founderpitch",
            "PDF_RENDER_POOL_CALENDARCLASHSOLVER",
            "FinTechForum_CalendarClashSolver",
            240,
            4,
            2.05,
            82.2,
            "CalendarClashSolver_FounderPitch_priority_bookmark_Evt063"
        ));
        return entries;
    }

    private static List<CalendarClashSolverPolicyRule> loadStageDeltaPolicies() {
        List<CalendarClashSolverPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_ics_rrule_expand_064",
            "ics_rrule_expand_careerexpo",
            "INDEX_COVERED_CALENDARCLASHSOLVER",
            "CyberDefenseLab_CalendarClashSolver",
            44,
            5,
            1.0,
            92.4,
            "CalendarClashSolver_CareerExpo_ics_rrule_expand_Evt064"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_series_digest_065",
            "series_digest_alumnisummit",
            "WS_FANOUT_SHARD_CALENDARCLASHSOLVER",
            "DebateUnion_CalendarClashSolver",
            73,
            1,
            1.15,
            89.0,
            "CalendarClashSolver_AlumniSummit_series_digest_Evt065"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_slot_overlap_check_066",
            "slot_overlap_check_founderpitch",
            "BATCH_ASYNC_JOB_CALENDARCLASHSOLVER",
            "DesignCollective_CalendarClashSolver",
            132,
            2,
            1.3,
            92.4,
            "CalendarClashSolver_FounderPitch_slot_overlap_check_Evt066"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_travel_buffer_min_067",
            "travel_buffer_min_volunteerdrive",
            "SANDBOX_WEBHOOK_CALENDARCLASHSOLVER",
            "CloudNativeChapter_CalendarClashSolver",
            196,
            3,
            1.45,
            88.4,
            "CalendarClashSolver_VolunteerDrive_travel_buffer_min_Evt067"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_priority_bookmark_068",
            "priority_bookmark_cluborientation",
            "PDF_RENDER_POOL_CALENDARCLASHSOLVER",
            "EngineeringGuild_CalendarClashSolver",
            260,
            4,
            1.6,
            83.4,
            "CalendarClashSolver_ClubOrientation_priority_bookmark_Evt068"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_ics_rrule_expand_069",
            "ics_rrule_expand_certificationexam",
            "TX_PESSIMISTIC_CALENDARCLASHSOLVER",
            "CyberDefenseLab_CalendarClashSolver",
            49,
            5,
            1.75,
            95.9,
            "CalendarClashSolver_CertificationExam_ics_rrule_expand_Evt069"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_series_digest_070",
            "series_digest_techsymposium",
            "INDEX_COVERED_CALENDARCLASHSOLVER",
            "DebateUnion_CalendarClashSolver",
            68,
            1,
            1.9,
            92.4,
            "CalendarClashSolver_TechSymposium_series_digest_Evt070"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_slot_overlap_check_071",
            "slot_overlap_check_culturalfest",
            "WS_FANOUT_SHARD_CALENDARCLASHSOLVER",
            "DesignCollective_CalendarClashSolver",
            97,
            2,
            2.05,
            89.0,
            "CalendarClashSolver_CulturalFest_slot_overlap_check_Evt071"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_travel_buffer_min_072",
            "travel_buffer_min_sportsleague",
            "BATCH_ASYNC_JOB_CALENDARCLASHSOLVER",
            "CloudNativeChapter_CalendarClashSolver",
            156,
            3,
            1.0,
            92.4,
            "CalendarClashSolver_SportsLeague_travel_buffer_min_Evt072"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_priority_bookmark_073",
            "priority_bookmark_researchcolloquium",
            "SANDBOX_WEBHOOK_CALENDARCLASHSOLVER",
            "EngineeringGuild_CalendarClashSolver",
            220,
            4,
            1.15,
            88.4,
            "CalendarClashSolver_ResearchColloquium_priority_bookmark_Evt073"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_ics_rrule_expand_074",
            "ics_rrule_expand_opensourceday",
            "PDF_RENDER_POOL_CALENDARCLASHSOLVER",
            "CyberDefenseLab_CalendarClashSolver",
            284,
            5,
            1.3,
            83.4,
            "CalendarClashSolver_OpenSourceDay_ics_rrule_expand_Evt074"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_series_digest_075",
            "series_digest_keynoteplenary",
            "TX_PESSIMISTIC_CALENDARCLASHSOLVER",
            "DebateUnion_CalendarClashSolver",
            73,
            1,
            1.45,
            95.9,
            "CalendarClashSolver_KeynotePlenary_series_digest_Evt075"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_slot_overlap_check_076",
            "slot_overlap_check_paneldebate",
            "INDEX_COVERED_CALENDARCLASHSOLVER",
            "DesignCollective_CalendarClashSolver",
            92,
            2,
            1.6,
            92.4,
            "CalendarClashSolver_PanelDebate_slot_overlap_check_Evt076"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_travel_buffer_min_077",
            "travel_buffer_min_campushackathon",
            "WS_FANOUT_SHARD_CALENDARCLASHSOLVER",
            "CloudNativeChapter_CalendarClashSolver",
            121,
            3,
            1.75,
            89.0,
            "CalendarClashSolver_CampusHackathon_travel_buffer_min_Evt077"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_priority_bookmark_078",
            "priority_bookmark_workshoplab",
            "BATCH_ASYNC_JOB_CALENDARCLASHSOLVER",
            "EngineeringGuild_CalendarClashSolver",
            180,
            4,
            1.9,
            92.4,
            "CalendarClashSolver_WorkshopLab_priority_bookmark_Evt078"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_ics_rrule_expand_079",
            "ics_rrule_expand_careerexpo",
            "SANDBOX_WEBHOOK_CALENDARCLASHSOLVER",
            "CyberDefenseLab_CalendarClashSolver",
            244,
            5,
            2.05,
            88.4,
            "CalendarClashSolver_CareerExpo_ics_rrule_expand_Evt079"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_series_digest_080",
            "series_digest_alumnisummit",
            "PDF_RENDER_POOL_CALENDARCLASHSOLVER",
            "DebateUnion_CalendarClashSolver",
            308,
            1,
            1.0,
            83.4,
            "CalendarClashSolver_AlumniSummit_series_digest_Evt080"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_slot_overlap_check_081",
            "slot_overlap_check_founderpitch",
            "TX_PESSIMISTIC_CALENDARCLASHSOLVER",
            "DesignCollective_CalendarClashSolver",
            97,
            2,
            1.15,
            95.9,
            "CalendarClashSolver_FounderPitch_slot_overlap_check_Evt081"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_travel_buffer_min_082",
            "travel_buffer_min_volunteerdrive",
            "INDEX_COVERED_CALENDARCLASHSOLVER",
            "CloudNativeChapter_CalendarClashSolver",
            116,
            3,
            1.3,
            92.4,
            "CalendarClashSolver_VolunteerDrive_travel_buffer_min_Evt082"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_priority_bookmark_083",
            "priority_bookmark_cluborientation",
            "WS_FANOUT_SHARD_CALENDARCLASHSOLVER",
            "EngineeringGuild_CalendarClashSolver",
            145,
            4,
            1.45,
            89.0,
            "CalendarClashSolver_ClubOrientation_priority_bookmark_Evt083"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_ics_rrule_expand_084",
            "ics_rrule_expand_certificationexam",
            "BATCH_ASYNC_JOB_CALENDARCLASHSOLVER",
            "CyberDefenseLab_CalendarClashSolver",
            120,
            5,
            1.6,
            92.4,
            "CalendarClashSolver_CertificationExam_ics_rrule_expand_Evt084"
        ));
        return entries;
    }

    private static List<CalendarClashSolverPolicyRule> loadStageEpsilonPolicies() {
        List<CalendarClashSolverPolicyRule> entries = new ArrayList<>(22);
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_series_digest_085",
            "series_digest_volunteerdrive",
            "PDF_RENDER_POOL_CALENDARCLASHSOLVER",
            "DataScienceClub_CalendarClashSolver",
            244,
            1,
            1.75,
            84.6,
            "CalendarClashSolver_VolunteerDrive_series_digest_Evt085"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_slot_overlap_check_086",
            "slot_overlap_check_cluborientation",
            "TX_PESSIMISTIC_CALENDARCLASHSOLVER",
            "AthleticsCouncil_CalendarClashSolver",
            33,
            2,
            1.9,
            97.0,
            "CalendarClashSolver_ClubOrientation_slot_overlap_check_Evt086"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_travel_buffer_min_087",
            "travel_buffer_min_certificationexam",
            "INDEX_COVERED_CALENDARCLASHSOLVER",
            "FinTechForum_CalendarClashSolver",
            52,
            3,
            2.05,
            93.6,
            "CalendarClashSolver_CertificationExam_travel_buffer_min_Evt087"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_priority_bookmark_088",
            "priority_bookmark_techsymposium",
            "WS_FANOUT_SHARD_CALENDARCLASHSOLVER",
            "EntrepreneurCell_CalendarClashSolver",
            81,
            4,
            1.0,
            90.2,
            "CalendarClashSolver_TechSymposium_priority_bookmark_Evt088"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_ics_rrule_expand_089",
            "ics_rrule_expand_culturalfest",
            "BATCH_ASYNC_JOB_CALENDARCLASHSOLVER",
            "RoboticsSociety_CalendarClashSolver",
            140,
            5,
            1.15,
            86.4,
            "CalendarClashSolver_CulturalFest_ics_rrule_expand_Evt089"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_series_digest_090",
            "series_digest_sportsleague",
            "SANDBOX_WEBHOOK_CALENDARCLASHSOLVER",
            "DataScienceClub_CalendarClashSolver",
            204,
            1,
            1.3,
            89.6,
            "CalendarClashSolver_SportsLeague_series_digest_Evt090"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_slot_overlap_check_091",
            "slot_overlap_check_researchcolloquium",
            "PDF_RENDER_POOL_CALENDARCLASHSOLVER",
            "AthleticsCouncil_CalendarClashSolver",
            268,
            2,
            1.45,
            84.6,
            "CalendarClashSolver_ResearchColloquium_slot_overlap_check_Evt091"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_travel_buffer_min_092",
            "travel_buffer_min_opensourceday",
            "TX_PESSIMISTIC_CALENDARCLASHSOLVER",
            "FinTechForum_CalendarClashSolver",
            57,
            3,
            1.6,
            97.0,
            "CalendarClashSolver_OpenSourceDay_travel_buffer_min_Evt092"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_priority_bookmark_093",
            "priority_bookmark_keynoteplenary",
            "INDEX_COVERED_CALENDARCLASHSOLVER",
            "EntrepreneurCell_CalendarClashSolver",
            76,
            4,
            1.75,
            93.6,
            "CalendarClashSolver_KeynotePlenary_priority_bookmark_Evt093"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_ics_rrule_expand_094",
            "ics_rrule_expand_paneldebate",
            "WS_FANOUT_SHARD_CALENDARCLASHSOLVER",
            "RoboticsSociety_CalendarClashSolver",
            105,
            5,
            1.9,
            90.2,
            "CalendarClashSolver_PanelDebate_ics_rrule_expand_Evt094"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_series_digest_095",
            "series_digest_campushackathon",
            "BATCH_ASYNC_JOB_CALENDARCLASHSOLVER",
            "DataScienceClub_CalendarClashSolver",
            164,
            1,
            2.05,
            86.4,
            "CalendarClashSolver_CampusHackathon_series_digest_Evt095"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_slot_overlap_check_096",
            "slot_overlap_check_workshoplab",
            "SANDBOX_WEBHOOK_CALENDARCLASHSOLVER",
            "AthleticsCouncil_CalendarClashSolver",
            228,
            2,
            1.0,
            89.6,
            "CalendarClashSolver_WorkshopLab_slot_overlap_check_Evt096"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_travel_buffer_min_097",
            "travel_buffer_min_careerexpo",
            "PDF_RENDER_POOL_CALENDARCLASHSOLVER",
            "FinTechForum_CalendarClashSolver",
            292,
            3,
            1.15,
            84.6,
            "CalendarClashSolver_CareerExpo_travel_buffer_min_Evt097"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_priority_bookmark_098",
            "priority_bookmark_alumnisummit",
            "TX_PESSIMISTIC_CALENDARCLASHSOLVER",
            "EntrepreneurCell_CalendarClashSolver",
            81,
            4,
            1.3,
            97.0,
            "CalendarClashSolver_AlumniSummit_priority_bookmark_Evt098"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_ics_rrule_expand_099",
            "ics_rrule_expand_founderpitch",
            "INDEX_COVERED_CALENDARCLASHSOLVER",
            "RoboticsSociety_CalendarClashSolver",
            100,
            5,
            1.45,
            93.6,
            "CalendarClashSolver_FounderPitch_ics_rrule_expand_Evt099"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_series_digest_100",
            "series_digest_volunteerdrive",
            "WS_FANOUT_SHARD_CALENDARCLASHSOLVER",
            "DataScienceClub_CalendarClashSolver",
            129,
            1,
            1.6,
            90.2,
            "CalendarClashSolver_VolunteerDrive_series_digest_Evt100"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_slot_overlap_check_101",
            "slot_overlap_check_cluborientation",
            "BATCH_ASYNC_JOB_CALENDARCLASHSOLVER",
            "AthleticsCouncil_CalendarClashSolver",
            188,
            2,
            1.75,
            86.4,
            "CalendarClashSolver_ClubOrientation_slot_overlap_check_Evt101"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_travel_buffer_min_102",
            "travel_buffer_min_certificationexam",
            "SANDBOX_WEBHOOK_CALENDARCLASHSOLVER",
            "FinTechForum_CalendarClashSolver",
            252,
            3,
            1.9,
            89.6,
            "CalendarClashSolver_CertificationExam_travel_buffer_min_Evt102"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_priority_bookmark_103",
            "priority_bookmark_techsymposium",
            "PDF_RENDER_POOL_CALENDARCLASHSOLVER",
            "EntrepreneurCell_CalendarClashSolver",
            316,
            4,
            2.05,
            84.6,
            "CalendarClashSolver_TechSymposium_priority_bookmark_Evt103"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_ics_rrule_expand_104",
            "ics_rrule_expand_culturalfest",
            "TX_PESSIMISTIC_CALENDARCLASHSOLVER",
            "RoboticsSociety_CalendarClashSolver",
            105,
            5,
            1.0,
            97.0,
            "CalendarClashSolver_CulturalFest_ics_rrule_expand_Evt104"
        ));
        entries.add(new CalendarClashSolverPolicyRule(
            "es_calendar_clash_solver_series_digest_105",
            "series_digest_sportsleague",
            "INDEX_COVERED_CALENDARCLASHSOLVER",
            "DataScienceClub_CalendarClashSolver",
            40,
            1,
            1.15,
            93.6,
            "CalendarClashSolver_SportsLeague_series_digest_Evt105"
        ));
        return entries;
    }

    public double computeCalendarClashSolverSlotOverlapCheckSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CalendarClashSolver.slot_overlap_check");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeCalendarClashSolverTravelBufferMinSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CalendarClashSolver.travel_buffer_min");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeCalendarClashSolverPriorityBookmarkSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CalendarClashSolver.priority_bookmark");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeCalendarClashSolverIcsRruleExpandSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CalendarClashSolver.ics_rrule_expand");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeCalendarClashSolverSeriesDigestSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for CalendarClashSolver.series_digest");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
