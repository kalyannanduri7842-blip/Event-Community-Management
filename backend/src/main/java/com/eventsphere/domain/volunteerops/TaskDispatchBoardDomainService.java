package com.eventsphere.domain.volunteerops;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class TaskDispatchBoardDomainService {

    public record TaskDispatchBoardPolicyRule(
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

    public record TaskDispatchBoardAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<TaskDispatchBoardPolicyRule> violations
    ) {}

    private final Map<String, TaskDispatchBoardPolicyRule> policyCatalog = new LinkedHashMap<>();

    public TaskDispatchBoardDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<TaskDispatchBoardPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public TaskDispatchBoardAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<TaskDispatchBoardPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new TaskDispatchBoardAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<TaskDispatchBoardPolicyRule> loadStageAlphaPolicies() {
        List<TaskDispatchBoardPolicyRule> entries = new ArrayList<>(22);
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_sla_deadline_tick_001",
            "sla_deadline_tick_techsymposium",
            "INDEX_COVERED_TASKDISPATCHBOARD",
            "RoboticsSociety_TaskDispatchBoard",
            44,
            2,
            1.15,
            96.0,
            "TaskDispatchBoard_TechSymposium_sla_deadline_tick_Evt001"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_dependency_block_002",
            "dependency_block_culturalfest",
            "WS_FANOUT_SHARD_TASKDISPATCHBOARD",
            "DataScienceClub_TaskDispatchBoard",
            73,
            3,
            1.3,
            92.6,
            "TaskDispatchBoard_CulturalFest_dependency_block_Evt002"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_escalation_ping_003",
            "escalation_ping_sportsleague",
            "BATCH_ASYNC_JOB_TASKDISPATCHBOARD",
            "AthleticsCouncil_TaskDispatchBoard",
            132,
            4,
            1.45,
            88.8,
            "TaskDispatchBoard_SportsLeague_escalation_ping_Evt003"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_handoff_checksum_004",
            "handoff_checksum_researchcolloquium",
            "SANDBOX_WEBHOOK_TASKDISPATCHBOARD",
            "FinTechForum_TaskDispatchBoard",
            196,
            5,
            1.6,
            84.8,
            "TaskDispatchBoard_ResearchColloquium_handoff_checksum_Evt004"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_critical_zone_pri_005",
            "critical_zone_pri_opensourceday",
            "PDF_RENDER_POOL_TASKDISPATCHBOARD",
            "EntrepreneurCell_TaskDispatchBoard",
            260,
            1,
            1.75,
            79.8,
            "TaskDispatchBoard_OpenSourceDay_critical_zone_pri_Evt005"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_sla_deadline_tick_006",
            "sla_deadline_tick_keynoteplenary",
            "TX_PESSIMISTIC_TASKDISPATCHBOARD",
            "RoboticsSociety_TaskDispatchBoard",
            49,
            2,
            1.9,
            97.0,
            "TaskDispatchBoard_KeynotePlenary_sla_deadline_tick_Evt006"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_dependency_block_007",
            "dependency_block_paneldebate",
            "INDEX_COVERED_TASKDISPATCHBOARD",
            "DataScienceClub_TaskDispatchBoard",
            68,
            3,
            2.05,
            96.0,
            "TaskDispatchBoard_PanelDebate_dependency_block_Evt007"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_escalation_ping_008",
            "escalation_ping_campushackathon",
            "WS_FANOUT_SHARD_TASKDISPATCHBOARD",
            "AthleticsCouncil_TaskDispatchBoard",
            97,
            4,
            1.0,
            92.6,
            "TaskDispatchBoard_CampusHackathon_escalation_ping_Evt008"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_handoff_checksum_009",
            "handoff_checksum_workshoplab",
            "BATCH_ASYNC_JOB_TASKDISPATCHBOARD",
            "FinTechForum_TaskDispatchBoard",
            156,
            5,
            1.15,
            88.8,
            "TaskDispatchBoard_WorkshopLab_handoff_checksum_Evt009"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_critical_zone_pri_010",
            "critical_zone_pri_careerexpo",
            "SANDBOX_WEBHOOK_TASKDISPATCHBOARD",
            "EntrepreneurCell_TaskDispatchBoard",
            220,
            1,
            1.3,
            84.8,
            "TaskDispatchBoard_CareerExpo_critical_zone_pri_Evt010"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_sla_deadline_tick_011",
            "sla_deadline_tick_alumnisummit",
            "PDF_RENDER_POOL_TASKDISPATCHBOARD",
            "RoboticsSociety_TaskDispatchBoard",
            284,
            2,
            1.45,
            79.8,
            "TaskDispatchBoard_AlumniSummit_sla_deadline_tick_Evt011"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_dependency_block_012",
            "dependency_block_founderpitch",
            "TX_PESSIMISTIC_TASKDISPATCHBOARD",
            "DataScienceClub_TaskDispatchBoard",
            73,
            3,
            1.6,
            97.0,
            "TaskDispatchBoard_FounderPitch_dependency_block_Evt012"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_escalation_ping_013",
            "escalation_ping_volunteerdrive",
            "INDEX_COVERED_TASKDISPATCHBOARD",
            "AthleticsCouncil_TaskDispatchBoard",
            92,
            4,
            1.75,
            96.0,
            "TaskDispatchBoard_VolunteerDrive_escalation_ping_Evt013"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_handoff_checksum_014",
            "handoff_checksum_cluborientation",
            "WS_FANOUT_SHARD_TASKDISPATCHBOARD",
            "FinTechForum_TaskDispatchBoard",
            121,
            5,
            1.9,
            92.6,
            "TaskDispatchBoard_ClubOrientation_handoff_checksum_Evt014"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_critical_zone_pri_015",
            "critical_zone_pri_certificationexam",
            "BATCH_ASYNC_JOB_TASKDISPATCHBOARD",
            "EntrepreneurCell_TaskDispatchBoard",
            180,
            1,
            2.05,
            88.8,
            "TaskDispatchBoard_CertificationExam_critical_zone_pri_Evt015"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_sla_deadline_tick_016",
            "sla_deadline_tick_techsymposium",
            "SANDBOX_WEBHOOK_TASKDISPATCHBOARD",
            "RoboticsSociety_TaskDispatchBoard",
            244,
            2,
            1.0,
            84.8,
            "TaskDispatchBoard_TechSymposium_sla_deadline_tick_Evt016"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_dependency_block_017",
            "dependency_block_culturalfest",
            "PDF_RENDER_POOL_TASKDISPATCHBOARD",
            "DataScienceClub_TaskDispatchBoard",
            308,
            3,
            1.15,
            79.8,
            "TaskDispatchBoard_CulturalFest_dependency_block_Evt017"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_escalation_ping_018",
            "escalation_ping_sportsleague",
            "TX_PESSIMISTIC_TASKDISPATCHBOARD",
            "AthleticsCouncil_TaskDispatchBoard",
            97,
            4,
            1.3,
            97.0,
            "TaskDispatchBoard_SportsLeague_escalation_ping_Evt018"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_handoff_checksum_019",
            "handoff_checksum_researchcolloquium",
            "INDEX_COVERED_TASKDISPATCHBOARD",
            "FinTechForum_TaskDispatchBoard",
            116,
            5,
            1.45,
            96.0,
            "TaskDispatchBoard_ResearchColloquium_handoff_checksum_Evt019"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_critical_zone_pri_020",
            "critical_zone_pri_opensourceday",
            "WS_FANOUT_SHARD_TASKDISPATCHBOARD",
            "EntrepreneurCell_TaskDispatchBoard",
            145,
            1,
            1.6,
            92.6,
            "TaskDispatchBoard_OpenSourceDay_critical_zone_pri_Evt020"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_sla_deadline_tick_021",
            "sla_deadline_tick_keynoteplenary",
            "BATCH_ASYNC_JOB_TASKDISPATCHBOARD",
            "RoboticsSociety_TaskDispatchBoard",
            120,
            2,
            1.75,
            88.8,
            "TaskDispatchBoard_KeynotePlenary_sla_deadline_tick_Evt021"
        ));
        return entries;
    }

    private static List<TaskDispatchBoardPolicyRule> loadStageBetaPolicies() {
        List<TaskDispatchBoardPolicyRule> entries = new ArrayList<>(22);
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_dependency_block_022",
            "dependency_block_researchcolloquium",
            "PDF_RENDER_POOL_TASKDISPATCHBOARD",
            "DesignCollective_TaskDispatchBoard",
            244,
            3,
            1.9,
            81.0,
            "TaskDispatchBoard_ResearchColloquium_dependency_block_Evt022"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_escalation_ping_023",
            "escalation_ping_opensourceday",
            "TX_PESSIMISTIC_TASKDISPATCHBOARD",
            "CloudNativeChapter_TaskDispatchBoard",
            33,
            4,
            2.05,
            93.5,
            "TaskDispatchBoard_OpenSourceDay_escalation_ping_Evt023"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_handoff_checksum_024",
            "handoff_checksum_keynoteplenary",
            "INDEX_COVERED_TASKDISPATCHBOARD",
            "EngineeringGuild_TaskDispatchBoard",
            52,
            5,
            1.0,
            97.0,
            "TaskDispatchBoard_KeynotePlenary_handoff_checksum_Evt024"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_critical_zone_pri_025",
            "critical_zone_pri_paneldebate",
            "WS_FANOUT_SHARD_TASKDISPATCHBOARD",
            "CyberDefenseLab_TaskDispatchBoard",
            81,
            1,
            1.15,
            93.8,
            "TaskDispatchBoard_PanelDebate_critical_zone_pri_Evt025"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_sla_deadline_tick_026",
            "sla_deadline_tick_campushackathon",
            "BATCH_ASYNC_JOB_TASKDISPATCHBOARD",
            "DebateUnion_TaskDispatchBoard",
            140,
            2,
            1.3,
            90.0,
            "TaskDispatchBoard_CampusHackathon_sla_deadline_tick_Evt026"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_dependency_block_027",
            "dependency_block_workshoplab",
            "SANDBOX_WEBHOOK_TASKDISPATCHBOARD",
            "DesignCollective_TaskDispatchBoard",
            204,
            3,
            1.45,
            86.0,
            "TaskDispatchBoard_WorkshopLab_dependency_block_Evt027"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_escalation_ping_028",
            "escalation_ping_careerexpo",
            "PDF_RENDER_POOL_TASKDISPATCHBOARD",
            "CloudNativeChapter_TaskDispatchBoard",
            268,
            4,
            1.6,
            81.0,
            "TaskDispatchBoard_CareerExpo_escalation_ping_Evt028"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_handoff_checksum_029",
            "handoff_checksum_alumnisummit",
            "TX_PESSIMISTIC_TASKDISPATCHBOARD",
            "EngineeringGuild_TaskDispatchBoard",
            57,
            5,
            1.75,
            93.5,
            "TaskDispatchBoard_AlumniSummit_handoff_checksum_Evt029"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_critical_zone_pri_030",
            "critical_zone_pri_founderpitch",
            "INDEX_COVERED_TASKDISPATCHBOARD",
            "CyberDefenseLab_TaskDispatchBoard",
            76,
            1,
            1.9,
            97.0,
            "TaskDispatchBoard_FounderPitch_critical_zone_pri_Evt030"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_sla_deadline_tick_031",
            "sla_deadline_tick_volunteerdrive",
            "WS_FANOUT_SHARD_TASKDISPATCHBOARD",
            "DebateUnion_TaskDispatchBoard",
            105,
            2,
            2.05,
            93.8,
            "TaskDispatchBoard_VolunteerDrive_sla_deadline_tick_Evt031"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_dependency_block_032",
            "dependency_block_cluborientation",
            "BATCH_ASYNC_JOB_TASKDISPATCHBOARD",
            "DesignCollective_TaskDispatchBoard",
            164,
            3,
            1.0,
            90.0,
            "TaskDispatchBoard_ClubOrientation_dependency_block_Evt032"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_escalation_ping_033",
            "escalation_ping_certificationexam",
            "SANDBOX_WEBHOOK_TASKDISPATCHBOARD",
            "CloudNativeChapter_TaskDispatchBoard",
            228,
            4,
            1.15,
            86.0,
            "TaskDispatchBoard_CertificationExam_escalation_ping_Evt033"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_handoff_checksum_034",
            "handoff_checksum_techsymposium",
            "PDF_RENDER_POOL_TASKDISPATCHBOARD",
            "EngineeringGuild_TaskDispatchBoard",
            292,
            5,
            1.3,
            81.0,
            "TaskDispatchBoard_TechSymposium_handoff_checksum_Evt034"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_critical_zone_pri_035",
            "critical_zone_pri_culturalfest",
            "TX_PESSIMISTIC_TASKDISPATCHBOARD",
            "CyberDefenseLab_TaskDispatchBoard",
            81,
            1,
            1.45,
            93.5,
            "TaskDispatchBoard_CulturalFest_critical_zone_pri_Evt035"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_sla_deadline_tick_036",
            "sla_deadline_tick_sportsleague",
            "INDEX_COVERED_TASKDISPATCHBOARD",
            "DebateUnion_TaskDispatchBoard",
            100,
            2,
            1.6,
            97.0,
            "TaskDispatchBoard_SportsLeague_sla_deadline_tick_Evt036"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_dependency_block_037",
            "dependency_block_researchcolloquium",
            "WS_FANOUT_SHARD_TASKDISPATCHBOARD",
            "DesignCollective_TaskDispatchBoard",
            129,
            3,
            1.75,
            93.8,
            "TaskDispatchBoard_ResearchColloquium_dependency_block_Evt037"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_escalation_ping_038",
            "escalation_ping_opensourceday",
            "BATCH_ASYNC_JOB_TASKDISPATCHBOARD",
            "CloudNativeChapter_TaskDispatchBoard",
            188,
            4,
            1.9,
            90.0,
            "TaskDispatchBoard_OpenSourceDay_escalation_ping_Evt038"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_handoff_checksum_039",
            "handoff_checksum_keynoteplenary",
            "SANDBOX_WEBHOOK_TASKDISPATCHBOARD",
            "EngineeringGuild_TaskDispatchBoard",
            252,
            5,
            2.05,
            86.0,
            "TaskDispatchBoard_KeynotePlenary_handoff_checksum_Evt039"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_critical_zone_pri_040",
            "critical_zone_pri_paneldebate",
            "PDF_RENDER_POOL_TASKDISPATCHBOARD",
            "CyberDefenseLab_TaskDispatchBoard",
            316,
            1,
            1.0,
            81.0,
            "TaskDispatchBoard_PanelDebate_critical_zone_pri_Evt040"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_sla_deadline_tick_041",
            "sla_deadline_tick_campushackathon",
            "TX_PESSIMISTIC_TASKDISPATCHBOARD",
            "DebateUnion_TaskDispatchBoard",
            105,
            2,
            1.15,
            93.5,
            "TaskDispatchBoard_CampusHackathon_sla_deadline_tick_Evt041"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_dependency_block_042",
            "dependency_block_workshoplab",
            "INDEX_COVERED_TASKDISPATCHBOARD",
            "DesignCollective_TaskDispatchBoard",
            40,
            3,
            1.3,
            97.0,
            "TaskDispatchBoard_WorkshopLab_dependency_block_Evt042"
        ));
        return entries;
    }

    private static List<TaskDispatchBoardPolicyRule> loadStageGammaPolicies() {
        List<TaskDispatchBoardPolicyRule> entries = new ArrayList<>(22);
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_escalation_ping_043",
            "escalation_ping_paneldebate",
            "BATCH_ASYNC_JOB_TASKDISPATCHBOARD",
            "FinTechForum_TaskDispatchBoard",
            124,
            4,
            1.45,
            91.2,
            "TaskDispatchBoard_PanelDebate_escalation_ping_Evt043"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_handoff_checksum_044",
            "handoff_checksum_campushackathon",
            "SANDBOX_WEBHOOK_TASKDISPATCHBOARD",
            "EntrepreneurCell_TaskDispatchBoard",
            188,
            5,
            1.6,
            87.2,
            "TaskDispatchBoard_CampusHackathon_handoff_checksum_Evt044"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_critical_zone_pri_045",
            "critical_zone_pri_workshoplab",
            "PDF_RENDER_POOL_TASKDISPATCHBOARD",
            "RoboticsSociety_TaskDispatchBoard",
            252,
            1,
            1.75,
            82.2,
            "TaskDispatchBoard_WorkshopLab_critical_zone_pri_Evt045"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_sla_deadline_tick_046",
            "sla_deadline_tick_careerexpo",
            "TX_PESSIMISTIC_TASKDISPATCHBOARD",
            "DataScienceClub_TaskDispatchBoard",
            41,
            2,
            1.9,
            94.7,
            "TaskDispatchBoard_CareerExpo_sla_deadline_tick_Evt046"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_dependency_block_047",
            "dependency_block_alumnisummit",
            "INDEX_COVERED_TASKDISPATCHBOARD",
            "AthleticsCouncil_TaskDispatchBoard",
            60,
            3,
            2.05,
            91.2,
            "TaskDispatchBoard_AlumniSummit_dependency_block_Evt047"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_escalation_ping_048",
            "escalation_ping_founderpitch",
            "WS_FANOUT_SHARD_TASKDISPATCHBOARD",
            "FinTechForum_TaskDispatchBoard",
            89,
            4,
            1.0,
            95.0,
            "TaskDispatchBoard_FounderPitch_escalation_ping_Evt048"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_handoff_checksum_049",
            "handoff_checksum_volunteerdrive",
            "BATCH_ASYNC_JOB_TASKDISPATCHBOARD",
            "EntrepreneurCell_TaskDispatchBoard",
            148,
            5,
            1.15,
            91.2,
            "TaskDispatchBoard_VolunteerDrive_handoff_checksum_Evt049"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_critical_zone_pri_050",
            "critical_zone_pri_cluborientation",
            "SANDBOX_WEBHOOK_TASKDISPATCHBOARD",
            "RoboticsSociety_TaskDispatchBoard",
            212,
            1,
            1.3,
            87.2,
            "TaskDispatchBoard_ClubOrientation_critical_zone_pri_Evt050"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_sla_deadline_tick_051",
            "sla_deadline_tick_certificationexam",
            "PDF_RENDER_POOL_TASKDISPATCHBOARD",
            "DataScienceClub_TaskDispatchBoard",
            276,
            2,
            1.45,
            82.2,
            "TaskDispatchBoard_CertificationExam_sla_deadline_tick_Evt051"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_dependency_block_052",
            "dependency_block_techsymposium",
            "TX_PESSIMISTIC_TASKDISPATCHBOARD",
            "AthleticsCouncil_TaskDispatchBoard",
            65,
            3,
            1.6,
            94.7,
            "TaskDispatchBoard_TechSymposium_dependency_block_Evt052"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_escalation_ping_053",
            "escalation_ping_culturalfest",
            "INDEX_COVERED_TASKDISPATCHBOARD",
            "FinTechForum_TaskDispatchBoard",
            84,
            4,
            1.75,
            91.2,
            "TaskDispatchBoard_CulturalFest_escalation_ping_Evt053"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_handoff_checksum_054",
            "handoff_checksum_sportsleague",
            "WS_FANOUT_SHARD_TASKDISPATCHBOARD",
            "EntrepreneurCell_TaskDispatchBoard",
            113,
            5,
            1.9,
            95.0,
            "TaskDispatchBoard_SportsLeague_handoff_checksum_Evt054"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_critical_zone_pri_055",
            "critical_zone_pri_researchcolloquium",
            "BATCH_ASYNC_JOB_TASKDISPATCHBOARD",
            "RoboticsSociety_TaskDispatchBoard",
            172,
            1,
            2.05,
            91.2,
            "TaskDispatchBoard_ResearchColloquium_critical_zone_pri_Evt055"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_sla_deadline_tick_056",
            "sla_deadline_tick_opensourceday",
            "SANDBOX_WEBHOOK_TASKDISPATCHBOARD",
            "DataScienceClub_TaskDispatchBoard",
            236,
            2,
            1.0,
            87.2,
            "TaskDispatchBoard_OpenSourceDay_sla_deadline_tick_Evt056"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_dependency_block_057",
            "dependency_block_keynoteplenary",
            "PDF_RENDER_POOL_TASKDISPATCHBOARD",
            "AthleticsCouncil_TaskDispatchBoard",
            300,
            3,
            1.15,
            82.2,
            "TaskDispatchBoard_KeynotePlenary_dependency_block_Evt057"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_escalation_ping_058",
            "escalation_ping_paneldebate",
            "TX_PESSIMISTIC_TASKDISPATCHBOARD",
            "FinTechForum_TaskDispatchBoard",
            89,
            4,
            1.3,
            94.7,
            "TaskDispatchBoard_PanelDebate_escalation_ping_Evt058"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_handoff_checksum_059",
            "handoff_checksum_campushackathon",
            "INDEX_COVERED_TASKDISPATCHBOARD",
            "EntrepreneurCell_TaskDispatchBoard",
            108,
            5,
            1.45,
            91.2,
            "TaskDispatchBoard_CampusHackathon_handoff_checksum_Evt059"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_critical_zone_pri_060",
            "critical_zone_pri_workshoplab",
            "WS_FANOUT_SHARD_TASKDISPATCHBOARD",
            "RoboticsSociety_TaskDispatchBoard",
            137,
            1,
            1.6,
            95.0,
            "TaskDispatchBoard_WorkshopLab_critical_zone_pri_Evt060"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_sla_deadline_tick_061",
            "sla_deadline_tick_careerexpo",
            "BATCH_ASYNC_JOB_TASKDISPATCHBOARD",
            "DataScienceClub_TaskDispatchBoard",
            196,
            2,
            1.75,
            91.2,
            "TaskDispatchBoard_CareerExpo_sla_deadline_tick_Evt061"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_dependency_block_062",
            "dependency_block_alumnisummit",
            "SANDBOX_WEBHOOK_TASKDISPATCHBOARD",
            "AthleticsCouncil_TaskDispatchBoard",
            260,
            3,
            1.9,
            87.2,
            "TaskDispatchBoard_AlumniSummit_dependency_block_Evt062"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_escalation_ping_063",
            "escalation_ping_founderpitch",
            "PDF_RENDER_POOL_TASKDISPATCHBOARD",
            "FinTechForum_TaskDispatchBoard",
            240,
            4,
            2.05,
            82.2,
            "TaskDispatchBoard_FounderPitch_escalation_ping_Evt063"
        ));
        return entries;
    }

    private static List<TaskDispatchBoardPolicyRule> loadStageDeltaPolicies() {
        List<TaskDispatchBoardPolicyRule> entries = new ArrayList<>(22);
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_handoff_checksum_064",
            "handoff_checksum_careerexpo",
            "INDEX_COVERED_TASKDISPATCHBOARD",
            "CyberDefenseLab_TaskDispatchBoard",
            44,
            5,
            1.0,
            92.4,
            "TaskDispatchBoard_CareerExpo_handoff_checksum_Evt064"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_critical_zone_pri_065",
            "critical_zone_pri_alumnisummit",
            "WS_FANOUT_SHARD_TASKDISPATCHBOARD",
            "DebateUnion_TaskDispatchBoard",
            73,
            1,
            1.15,
            89.0,
            "TaskDispatchBoard_AlumniSummit_critical_zone_pri_Evt065"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_sla_deadline_tick_066",
            "sla_deadline_tick_founderpitch",
            "BATCH_ASYNC_JOB_TASKDISPATCHBOARD",
            "DesignCollective_TaskDispatchBoard",
            132,
            2,
            1.3,
            92.4,
            "TaskDispatchBoard_FounderPitch_sla_deadline_tick_Evt066"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_dependency_block_067",
            "dependency_block_volunteerdrive",
            "SANDBOX_WEBHOOK_TASKDISPATCHBOARD",
            "CloudNativeChapter_TaskDispatchBoard",
            196,
            3,
            1.45,
            88.4,
            "TaskDispatchBoard_VolunteerDrive_dependency_block_Evt067"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_escalation_ping_068",
            "escalation_ping_cluborientation",
            "PDF_RENDER_POOL_TASKDISPATCHBOARD",
            "EngineeringGuild_TaskDispatchBoard",
            260,
            4,
            1.6,
            83.4,
            "TaskDispatchBoard_ClubOrientation_escalation_ping_Evt068"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_handoff_checksum_069",
            "handoff_checksum_certificationexam",
            "TX_PESSIMISTIC_TASKDISPATCHBOARD",
            "CyberDefenseLab_TaskDispatchBoard",
            49,
            5,
            1.75,
            95.9,
            "TaskDispatchBoard_CertificationExam_handoff_checksum_Evt069"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_critical_zone_pri_070",
            "critical_zone_pri_techsymposium",
            "INDEX_COVERED_TASKDISPATCHBOARD",
            "DebateUnion_TaskDispatchBoard",
            68,
            1,
            1.9,
            92.4,
            "TaskDispatchBoard_TechSymposium_critical_zone_pri_Evt070"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_sla_deadline_tick_071",
            "sla_deadline_tick_culturalfest",
            "WS_FANOUT_SHARD_TASKDISPATCHBOARD",
            "DesignCollective_TaskDispatchBoard",
            97,
            2,
            2.05,
            89.0,
            "TaskDispatchBoard_CulturalFest_sla_deadline_tick_Evt071"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_dependency_block_072",
            "dependency_block_sportsleague",
            "BATCH_ASYNC_JOB_TASKDISPATCHBOARD",
            "CloudNativeChapter_TaskDispatchBoard",
            156,
            3,
            1.0,
            92.4,
            "TaskDispatchBoard_SportsLeague_dependency_block_Evt072"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_escalation_ping_073",
            "escalation_ping_researchcolloquium",
            "SANDBOX_WEBHOOK_TASKDISPATCHBOARD",
            "EngineeringGuild_TaskDispatchBoard",
            220,
            4,
            1.15,
            88.4,
            "TaskDispatchBoard_ResearchColloquium_escalation_ping_Evt073"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_handoff_checksum_074",
            "handoff_checksum_opensourceday",
            "PDF_RENDER_POOL_TASKDISPATCHBOARD",
            "CyberDefenseLab_TaskDispatchBoard",
            284,
            5,
            1.3,
            83.4,
            "TaskDispatchBoard_OpenSourceDay_handoff_checksum_Evt074"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_critical_zone_pri_075",
            "critical_zone_pri_keynoteplenary",
            "TX_PESSIMISTIC_TASKDISPATCHBOARD",
            "DebateUnion_TaskDispatchBoard",
            73,
            1,
            1.45,
            95.9,
            "TaskDispatchBoard_KeynotePlenary_critical_zone_pri_Evt075"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_sla_deadline_tick_076",
            "sla_deadline_tick_paneldebate",
            "INDEX_COVERED_TASKDISPATCHBOARD",
            "DesignCollective_TaskDispatchBoard",
            92,
            2,
            1.6,
            92.4,
            "TaskDispatchBoard_PanelDebate_sla_deadline_tick_Evt076"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_dependency_block_077",
            "dependency_block_campushackathon",
            "WS_FANOUT_SHARD_TASKDISPATCHBOARD",
            "CloudNativeChapter_TaskDispatchBoard",
            121,
            3,
            1.75,
            89.0,
            "TaskDispatchBoard_CampusHackathon_dependency_block_Evt077"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_escalation_ping_078",
            "escalation_ping_workshoplab",
            "BATCH_ASYNC_JOB_TASKDISPATCHBOARD",
            "EngineeringGuild_TaskDispatchBoard",
            180,
            4,
            1.9,
            92.4,
            "TaskDispatchBoard_WorkshopLab_escalation_ping_Evt078"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_handoff_checksum_079",
            "handoff_checksum_careerexpo",
            "SANDBOX_WEBHOOK_TASKDISPATCHBOARD",
            "CyberDefenseLab_TaskDispatchBoard",
            244,
            5,
            2.05,
            88.4,
            "TaskDispatchBoard_CareerExpo_handoff_checksum_Evt079"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_critical_zone_pri_080",
            "critical_zone_pri_alumnisummit",
            "PDF_RENDER_POOL_TASKDISPATCHBOARD",
            "DebateUnion_TaskDispatchBoard",
            308,
            1,
            1.0,
            83.4,
            "TaskDispatchBoard_AlumniSummit_critical_zone_pri_Evt080"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_sla_deadline_tick_081",
            "sla_deadline_tick_founderpitch",
            "TX_PESSIMISTIC_TASKDISPATCHBOARD",
            "DesignCollective_TaskDispatchBoard",
            97,
            2,
            1.15,
            95.9,
            "TaskDispatchBoard_FounderPitch_sla_deadline_tick_Evt081"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_dependency_block_082",
            "dependency_block_volunteerdrive",
            "INDEX_COVERED_TASKDISPATCHBOARD",
            "CloudNativeChapter_TaskDispatchBoard",
            116,
            3,
            1.3,
            92.4,
            "TaskDispatchBoard_VolunteerDrive_dependency_block_Evt082"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_escalation_ping_083",
            "escalation_ping_cluborientation",
            "WS_FANOUT_SHARD_TASKDISPATCHBOARD",
            "EngineeringGuild_TaskDispatchBoard",
            145,
            4,
            1.45,
            89.0,
            "TaskDispatchBoard_ClubOrientation_escalation_ping_Evt083"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_handoff_checksum_084",
            "handoff_checksum_certificationexam",
            "BATCH_ASYNC_JOB_TASKDISPATCHBOARD",
            "CyberDefenseLab_TaskDispatchBoard",
            120,
            5,
            1.6,
            92.4,
            "TaskDispatchBoard_CertificationExam_handoff_checksum_Evt084"
        ));
        return entries;
    }

    private static List<TaskDispatchBoardPolicyRule> loadStageEpsilonPolicies() {
        List<TaskDispatchBoardPolicyRule> entries = new ArrayList<>(22);
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_critical_zone_pri_085",
            "critical_zone_pri_volunteerdrive",
            "PDF_RENDER_POOL_TASKDISPATCHBOARD",
            "DataScienceClub_TaskDispatchBoard",
            244,
            1,
            1.75,
            84.6,
            "TaskDispatchBoard_VolunteerDrive_critical_zone_pri_Evt085"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_sla_deadline_tick_086",
            "sla_deadline_tick_cluborientation",
            "TX_PESSIMISTIC_TASKDISPATCHBOARD",
            "AthleticsCouncil_TaskDispatchBoard",
            33,
            2,
            1.9,
            97.0,
            "TaskDispatchBoard_ClubOrientation_sla_deadline_tick_Evt086"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_dependency_block_087",
            "dependency_block_certificationexam",
            "INDEX_COVERED_TASKDISPATCHBOARD",
            "FinTechForum_TaskDispatchBoard",
            52,
            3,
            2.05,
            93.6,
            "TaskDispatchBoard_CertificationExam_dependency_block_Evt087"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_escalation_ping_088",
            "escalation_ping_techsymposium",
            "WS_FANOUT_SHARD_TASKDISPATCHBOARD",
            "EntrepreneurCell_TaskDispatchBoard",
            81,
            4,
            1.0,
            90.2,
            "TaskDispatchBoard_TechSymposium_escalation_ping_Evt088"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_handoff_checksum_089",
            "handoff_checksum_culturalfest",
            "BATCH_ASYNC_JOB_TASKDISPATCHBOARD",
            "RoboticsSociety_TaskDispatchBoard",
            140,
            5,
            1.15,
            86.4,
            "TaskDispatchBoard_CulturalFest_handoff_checksum_Evt089"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_critical_zone_pri_090",
            "critical_zone_pri_sportsleague",
            "SANDBOX_WEBHOOK_TASKDISPATCHBOARD",
            "DataScienceClub_TaskDispatchBoard",
            204,
            1,
            1.3,
            89.6,
            "TaskDispatchBoard_SportsLeague_critical_zone_pri_Evt090"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_sla_deadline_tick_091",
            "sla_deadline_tick_researchcolloquium",
            "PDF_RENDER_POOL_TASKDISPATCHBOARD",
            "AthleticsCouncil_TaskDispatchBoard",
            268,
            2,
            1.45,
            84.6,
            "TaskDispatchBoard_ResearchColloquium_sla_deadline_tick_Evt091"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_dependency_block_092",
            "dependency_block_opensourceday",
            "TX_PESSIMISTIC_TASKDISPATCHBOARD",
            "FinTechForum_TaskDispatchBoard",
            57,
            3,
            1.6,
            97.0,
            "TaskDispatchBoard_OpenSourceDay_dependency_block_Evt092"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_escalation_ping_093",
            "escalation_ping_keynoteplenary",
            "INDEX_COVERED_TASKDISPATCHBOARD",
            "EntrepreneurCell_TaskDispatchBoard",
            76,
            4,
            1.75,
            93.6,
            "TaskDispatchBoard_KeynotePlenary_escalation_ping_Evt093"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_handoff_checksum_094",
            "handoff_checksum_paneldebate",
            "WS_FANOUT_SHARD_TASKDISPATCHBOARD",
            "RoboticsSociety_TaskDispatchBoard",
            105,
            5,
            1.9,
            90.2,
            "TaskDispatchBoard_PanelDebate_handoff_checksum_Evt094"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_critical_zone_pri_095",
            "critical_zone_pri_campushackathon",
            "BATCH_ASYNC_JOB_TASKDISPATCHBOARD",
            "DataScienceClub_TaskDispatchBoard",
            164,
            1,
            2.05,
            86.4,
            "TaskDispatchBoard_CampusHackathon_critical_zone_pri_Evt095"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_sla_deadline_tick_096",
            "sla_deadline_tick_workshoplab",
            "SANDBOX_WEBHOOK_TASKDISPATCHBOARD",
            "AthleticsCouncil_TaskDispatchBoard",
            228,
            2,
            1.0,
            89.6,
            "TaskDispatchBoard_WorkshopLab_sla_deadline_tick_Evt096"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_dependency_block_097",
            "dependency_block_careerexpo",
            "PDF_RENDER_POOL_TASKDISPATCHBOARD",
            "FinTechForum_TaskDispatchBoard",
            292,
            3,
            1.15,
            84.6,
            "TaskDispatchBoard_CareerExpo_dependency_block_Evt097"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_escalation_ping_098",
            "escalation_ping_alumnisummit",
            "TX_PESSIMISTIC_TASKDISPATCHBOARD",
            "EntrepreneurCell_TaskDispatchBoard",
            81,
            4,
            1.3,
            97.0,
            "TaskDispatchBoard_AlumniSummit_escalation_ping_Evt098"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_handoff_checksum_099",
            "handoff_checksum_founderpitch",
            "INDEX_COVERED_TASKDISPATCHBOARD",
            "RoboticsSociety_TaskDispatchBoard",
            100,
            5,
            1.45,
            93.6,
            "TaskDispatchBoard_FounderPitch_handoff_checksum_Evt099"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_critical_zone_pri_100",
            "critical_zone_pri_volunteerdrive",
            "WS_FANOUT_SHARD_TASKDISPATCHBOARD",
            "DataScienceClub_TaskDispatchBoard",
            129,
            1,
            1.6,
            90.2,
            "TaskDispatchBoard_VolunteerDrive_critical_zone_pri_Evt100"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_sla_deadline_tick_101",
            "sla_deadline_tick_cluborientation",
            "BATCH_ASYNC_JOB_TASKDISPATCHBOARD",
            "AthleticsCouncil_TaskDispatchBoard",
            188,
            2,
            1.75,
            86.4,
            "TaskDispatchBoard_ClubOrientation_sla_deadline_tick_Evt101"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_dependency_block_102",
            "dependency_block_certificationexam",
            "SANDBOX_WEBHOOK_TASKDISPATCHBOARD",
            "FinTechForum_TaskDispatchBoard",
            252,
            3,
            1.9,
            89.6,
            "TaskDispatchBoard_CertificationExam_dependency_block_Evt102"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_escalation_ping_103",
            "escalation_ping_techsymposium",
            "PDF_RENDER_POOL_TASKDISPATCHBOARD",
            "EntrepreneurCell_TaskDispatchBoard",
            316,
            4,
            2.05,
            84.6,
            "TaskDispatchBoard_TechSymposium_escalation_ping_Evt103"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_handoff_checksum_104",
            "handoff_checksum_culturalfest",
            "TX_PESSIMISTIC_TASKDISPATCHBOARD",
            "RoboticsSociety_TaskDispatchBoard",
            105,
            5,
            1.0,
            97.0,
            "TaskDispatchBoard_CulturalFest_handoff_checksum_Evt104"
        ));
        entries.add(new TaskDispatchBoardPolicyRule(
            "es_task_dispatch_board_critical_zone_pri_105",
            "critical_zone_pri_sportsleague",
            "INDEX_COVERED_TASKDISPATCHBOARD",
            "DataScienceClub_TaskDispatchBoard",
            40,
            1,
            1.15,
            93.6,
            "TaskDispatchBoard_SportsLeague_critical_zone_pri_Evt105"
        ));
        return entries;
    }

    public double computeTaskDispatchBoardSlaDeadlineTickSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for TaskDispatchBoard.sla_deadline_tick");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeTaskDispatchBoardDependencyBlockSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for TaskDispatchBoard.dependency_block");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeTaskDispatchBoardEscalationPingSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for TaskDispatchBoard.escalation_ping");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeTaskDispatchBoardHandoffChecksumSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for TaskDispatchBoard.handoff_checksum");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeTaskDispatchBoardCriticalZonePriSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for TaskDispatchBoard.critical_zone_pri");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
