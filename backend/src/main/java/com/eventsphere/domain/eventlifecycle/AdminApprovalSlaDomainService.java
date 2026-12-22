package com.eventsphere.domain.eventlifecycle;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class AdminApprovalSlaDomainService {

    public record AdminApprovalSlaPolicyRule(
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

    public record AdminApprovalSlaAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<AdminApprovalSlaPolicyRule> violations
    ) {}

    private final Map<String, AdminApprovalSlaPolicyRule> policyCatalog = new LinkedHashMap<>();

    public AdminApprovalSlaDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<AdminApprovalSlaPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public AdminApprovalSlaAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<AdminApprovalSlaPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new AdminApprovalSlaAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<AdminApprovalSlaPolicyRule> loadStageAlphaPolicies() {
        List<AdminApprovalSlaPolicyRule> entries = new ArrayList<>(22);
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_fire_noc_check_001",
            "fire_noc_check_techsymposium",
            "INDEX_COVERED_ADMINAPPROVALSLA",
            "RoboticsSociety_AdminApprovalSla",
            44,
            2,
            1.15,
            96.0,
            "AdminApprovalSla_TechSymposium_fire_noc_check_Evt001"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_budget_signoff_002",
            "budget_signoff_culturalfest",
            "WS_FANOUT_SHARD_ADMINAPPROVALSLA",
            "DataScienceClub_AdminApprovalSla",
            73,
            3,
            1.3,
            92.6,
            "AdminApprovalSla_CulturalFest_budget_signoff_Evt002"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_venue_clash_veto_003",
            "venue_clash_veto_sportsleague",
            "BATCH_ASYNC_JOB_ADMINAPPROVALSLA",
            "AthleticsCouncil_AdminApprovalSla",
            132,
            4,
            1.45,
            88.8,
            "AdminApprovalSla_SportsLeague_venue_clash_veto_Evt003"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_faculty_advisor_ok_004",
            "faculty_advisor_ok_researchcolloquium",
            "SANDBOX_WEBHOOK_ADMINAPPROVALSLA",
            "FinTechForum_AdminApprovalSla",
            196,
            5,
            1.6,
            84.8,
            "AdminApprovalSla_ResearchColloquium_faculty_advisor_ok_Evt004"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_sla_escalation_005",
            "sla_escalation_opensourceday",
            "PDF_RENDER_POOL_ADMINAPPROVALSLA",
            "EntrepreneurCell_AdminApprovalSla",
            260,
            1,
            1.75,
            79.8,
            "AdminApprovalSla_OpenSourceDay_sla_escalation_Evt005"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_fire_noc_check_006",
            "fire_noc_check_keynoteplenary",
            "TX_PESSIMISTIC_ADMINAPPROVALSLA",
            "RoboticsSociety_AdminApprovalSla",
            49,
            2,
            1.9,
            97.0,
            "AdminApprovalSla_KeynotePlenary_fire_noc_check_Evt006"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_budget_signoff_007",
            "budget_signoff_paneldebate",
            "INDEX_COVERED_ADMINAPPROVALSLA",
            "DataScienceClub_AdminApprovalSla",
            68,
            3,
            2.05,
            96.0,
            "AdminApprovalSla_PanelDebate_budget_signoff_Evt007"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_venue_clash_veto_008",
            "venue_clash_veto_campushackathon",
            "WS_FANOUT_SHARD_ADMINAPPROVALSLA",
            "AthleticsCouncil_AdminApprovalSla",
            97,
            4,
            1.0,
            92.6,
            "AdminApprovalSla_CampusHackathon_venue_clash_veto_Evt008"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_faculty_advisor_ok_009",
            "faculty_advisor_ok_workshoplab",
            "BATCH_ASYNC_JOB_ADMINAPPROVALSLA",
            "FinTechForum_AdminApprovalSla",
            156,
            5,
            1.15,
            88.8,
            "AdminApprovalSla_WorkshopLab_faculty_advisor_ok_Evt009"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_sla_escalation_010",
            "sla_escalation_careerexpo",
            "SANDBOX_WEBHOOK_ADMINAPPROVALSLA",
            "EntrepreneurCell_AdminApprovalSla",
            220,
            1,
            1.3,
            84.8,
            "AdminApprovalSla_CareerExpo_sla_escalation_Evt010"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_fire_noc_check_011",
            "fire_noc_check_alumnisummit",
            "PDF_RENDER_POOL_ADMINAPPROVALSLA",
            "RoboticsSociety_AdminApprovalSla",
            284,
            2,
            1.45,
            79.8,
            "AdminApprovalSla_AlumniSummit_fire_noc_check_Evt011"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_budget_signoff_012",
            "budget_signoff_founderpitch",
            "TX_PESSIMISTIC_ADMINAPPROVALSLA",
            "DataScienceClub_AdminApprovalSla",
            73,
            3,
            1.6,
            97.0,
            "AdminApprovalSla_FounderPitch_budget_signoff_Evt012"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_venue_clash_veto_013",
            "venue_clash_veto_volunteerdrive",
            "INDEX_COVERED_ADMINAPPROVALSLA",
            "AthleticsCouncil_AdminApprovalSla",
            92,
            4,
            1.75,
            96.0,
            "AdminApprovalSla_VolunteerDrive_venue_clash_veto_Evt013"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_faculty_advisor_ok_014",
            "faculty_advisor_ok_cluborientation",
            "WS_FANOUT_SHARD_ADMINAPPROVALSLA",
            "FinTechForum_AdminApprovalSla",
            121,
            5,
            1.9,
            92.6,
            "AdminApprovalSla_ClubOrientation_faculty_advisor_ok_Evt014"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_sla_escalation_015",
            "sla_escalation_certificationexam",
            "BATCH_ASYNC_JOB_ADMINAPPROVALSLA",
            "EntrepreneurCell_AdminApprovalSla",
            180,
            1,
            2.05,
            88.8,
            "AdminApprovalSla_CertificationExam_sla_escalation_Evt015"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_fire_noc_check_016",
            "fire_noc_check_techsymposium",
            "SANDBOX_WEBHOOK_ADMINAPPROVALSLA",
            "RoboticsSociety_AdminApprovalSla",
            244,
            2,
            1.0,
            84.8,
            "AdminApprovalSla_TechSymposium_fire_noc_check_Evt016"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_budget_signoff_017",
            "budget_signoff_culturalfest",
            "PDF_RENDER_POOL_ADMINAPPROVALSLA",
            "DataScienceClub_AdminApprovalSla",
            308,
            3,
            1.15,
            79.8,
            "AdminApprovalSla_CulturalFest_budget_signoff_Evt017"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_venue_clash_veto_018",
            "venue_clash_veto_sportsleague",
            "TX_PESSIMISTIC_ADMINAPPROVALSLA",
            "AthleticsCouncil_AdminApprovalSla",
            97,
            4,
            1.3,
            97.0,
            "AdminApprovalSla_SportsLeague_venue_clash_veto_Evt018"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_faculty_advisor_ok_019",
            "faculty_advisor_ok_researchcolloquium",
            "INDEX_COVERED_ADMINAPPROVALSLA",
            "FinTechForum_AdminApprovalSla",
            116,
            5,
            1.45,
            96.0,
            "AdminApprovalSla_ResearchColloquium_faculty_advisor_ok_Evt019"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_sla_escalation_020",
            "sla_escalation_opensourceday",
            "WS_FANOUT_SHARD_ADMINAPPROVALSLA",
            "EntrepreneurCell_AdminApprovalSla",
            145,
            1,
            1.6,
            92.6,
            "AdminApprovalSla_OpenSourceDay_sla_escalation_Evt020"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_fire_noc_check_021",
            "fire_noc_check_keynoteplenary",
            "BATCH_ASYNC_JOB_ADMINAPPROVALSLA",
            "RoboticsSociety_AdminApprovalSla",
            120,
            2,
            1.75,
            88.8,
            "AdminApprovalSla_KeynotePlenary_fire_noc_check_Evt021"
        ));
        return entries;
    }

    private static List<AdminApprovalSlaPolicyRule> loadStageBetaPolicies() {
        List<AdminApprovalSlaPolicyRule> entries = new ArrayList<>(22);
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_budget_signoff_022",
            "budget_signoff_researchcolloquium",
            "PDF_RENDER_POOL_ADMINAPPROVALSLA",
            "DesignCollective_AdminApprovalSla",
            244,
            3,
            1.9,
            81.0,
            "AdminApprovalSla_ResearchColloquium_budget_signoff_Evt022"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_venue_clash_veto_023",
            "venue_clash_veto_opensourceday",
            "TX_PESSIMISTIC_ADMINAPPROVALSLA",
            "CloudNativeChapter_AdminApprovalSla",
            33,
            4,
            2.05,
            93.5,
            "AdminApprovalSla_OpenSourceDay_venue_clash_veto_Evt023"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_faculty_advisor_ok_024",
            "faculty_advisor_ok_keynoteplenary",
            "INDEX_COVERED_ADMINAPPROVALSLA",
            "EngineeringGuild_AdminApprovalSla",
            52,
            5,
            1.0,
            97.0,
            "AdminApprovalSla_KeynotePlenary_faculty_advisor_ok_Evt024"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_sla_escalation_025",
            "sla_escalation_paneldebate",
            "WS_FANOUT_SHARD_ADMINAPPROVALSLA",
            "CyberDefenseLab_AdminApprovalSla",
            81,
            1,
            1.15,
            93.8,
            "AdminApprovalSla_PanelDebate_sla_escalation_Evt025"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_fire_noc_check_026",
            "fire_noc_check_campushackathon",
            "BATCH_ASYNC_JOB_ADMINAPPROVALSLA",
            "DebateUnion_AdminApprovalSla",
            140,
            2,
            1.3,
            90.0,
            "AdminApprovalSla_CampusHackathon_fire_noc_check_Evt026"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_budget_signoff_027",
            "budget_signoff_workshoplab",
            "SANDBOX_WEBHOOK_ADMINAPPROVALSLA",
            "DesignCollective_AdminApprovalSla",
            204,
            3,
            1.45,
            86.0,
            "AdminApprovalSla_WorkshopLab_budget_signoff_Evt027"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_venue_clash_veto_028",
            "venue_clash_veto_careerexpo",
            "PDF_RENDER_POOL_ADMINAPPROVALSLA",
            "CloudNativeChapter_AdminApprovalSla",
            268,
            4,
            1.6,
            81.0,
            "AdminApprovalSla_CareerExpo_venue_clash_veto_Evt028"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_faculty_advisor_ok_029",
            "faculty_advisor_ok_alumnisummit",
            "TX_PESSIMISTIC_ADMINAPPROVALSLA",
            "EngineeringGuild_AdminApprovalSla",
            57,
            5,
            1.75,
            93.5,
            "AdminApprovalSla_AlumniSummit_faculty_advisor_ok_Evt029"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_sla_escalation_030",
            "sla_escalation_founderpitch",
            "INDEX_COVERED_ADMINAPPROVALSLA",
            "CyberDefenseLab_AdminApprovalSla",
            76,
            1,
            1.9,
            97.0,
            "AdminApprovalSla_FounderPitch_sla_escalation_Evt030"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_fire_noc_check_031",
            "fire_noc_check_volunteerdrive",
            "WS_FANOUT_SHARD_ADMINAPPROVALSLA",
            "DebateUnion_AdminApprovalSla",
            105,
            2,
            2.05,
            93.8,
            "AdminApprovalSla_VolunteerDrive_fire_noc_check_Evt031"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_budget_signoff_032",
            "budget_signoff_cluborientation",
            "BATCH_ASYNC_JOB_ADMINAPPROVALSLA",
            "DesignCollective_AdminApprovalSla",
            164,
            3,
            1.0,
            90.0,
            "AdminApprovalSla_ClubOrientation_budget_signoff_Evt032"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_venue_clash_veto_033",
            "venue_clash_veto_certificationexam",
            "SANDBOX_WEBHOOK_ADMINAPPROVALSLA",
            "CloudNativeChapter_AdminApprovalSla",
            228,
            4,
            1.15,
            86.0,
            "AdminApprovalSla_CertificationExam_venue_clash_veto_Evt033"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_faculty_advisor_ok_034",
            "faculty_advisor_ok_techsymposium",
            "PDF_RENDER_POOL_ADMINAPPROVALSLA",
            "EngineeringGuild_AdminApprovalSla",
            292,
            5,
            1.3,
            81.0,
            "AdminApprovalSla_TechSymposium_faculty_advisor_ok_Evt034"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_sla_escalation_035",
            "sla_escalation_culturalfest",
            "TX_PESSIMISTIC_ADMINAPPROVALSLA",
            "CyberDefenseLab_AdminApprovalSla",
            81,
            1,
            1.45,
            93.5,
            "AdminApprovalSla_CulturalFest_sla_escalation_Evt035"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_fire_noc_check_036",
            "fire_noc_check_sportsleague",
            "INDEX_COVERED_ADMINAPPROVALSLA",
            "DebateUnion_AdminApprovalSla",
            100,
            2,
            1.6,
            97.0,
            "AdminApprovalSla_SportsLeague_fire_noc_check_Evt036"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_budget_signoff_037",
            "budget_signoff_researchcolloquium",
            "WS_FANOUT_SHARD_ADMINAPPROVALSLA",
            "DesignCollective_AdminApprovalSla",
            129,
            3,
            1.75,
            93.8,
            "AdminApprovalSla_ResearchColloquium_budget_signoff_Evt037"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_venue_clash_veto_038",
            "venue_clash_veto_opensourceday",
            "BATCH_ASYNC_JOB_ADMINAPPROVALSLA",
            "CloudNativeChapter_AdminApprovalSla",
            188,
            4,
            1.9,
            90.0,
            "AdminApprovalSla_OpenSourceDay_venue_clash_veto_Evt038"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_faculty_advisor_ok_039",
            "faculty_advisor_ok_keynoteplenary",
            "SANDBOX_WEBHOOK_ADMINAPPROVALSLA",
            "EngineeringGuild_AdminApprovalSla",
            252,
            5,
            2.05,
            86.0,
            "AdminApprovalSla_KeynotePlenary_faculty_advisor_ok_Evt039"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_sla_escalation_040",
            "sla_escalation_paneldebate",
            "PDF_RENDER_POOL_ADMINAPPROVALSLA",
            "CyberDefenseLab_AdminApprovalSla",
            316,
            1,
            1.0,
            81.0,
            "AdminApprovalSla_PanelDebate_sla_escalation_Evt040"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_fire_noc_check_041",
            "fire_noc_check_campushackathon",
            "TX_PESSIMISTIC_ADMINAPPROVALSLA",
            "DebateUnion_AdminApprovalSla",
            105,
            2,
            1.15,
            93.5,
            "AdminApprovalSla_CampusHackathon_fire_noc_check_Evt041"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_budget_signoff_042",
            "budget_signoff_workshoplab",
            "INDEX_COVERED_ADMINAPPROVALSLA",
            "DesignCollective_AdminApprovalSla",
            40,
            3,
            1.3,
            97.0,
            "AdminApprovalSla_WorkshopLab_budget_signoff_Evt042"
        ));
        return entries;
    }

    private static List<AdminApprovalSlaPolicyRule> loadStageGammaPolicies() {
        List<AdminApprovalSlaPolicyRule> entries = new ArrayList<>(22);
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_venue_clash_veto_043",
            "venue_clash_veto_paneldebate",
            "BATCH_ASYNC_JOB_ADMINAPPROVALSLA",
            "FinTechForum_AdminApprovalSla",
            124,
            4,
            1.45,
            91.2,
            "AdminApprovalSla_PanelDebate_venue_clash_veto_Evt043"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_faculty_advisor_ok_044",
            "faculty_advisor_ok_campushackathon",
            "SANDBOX_WEBHOOK_ADMINAPPROVALSLA",
            "EntrepreneurCell_AdminApprovalSla",
            188,
            5,
            1.6,
            87.2,
            "AdminApprovalSla_CampusHackathon_faculty_advisor_ok_Evt044"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_sla_escalation_045",
            "sla_escalation_workshoplab",
            "PDF_RENDER_POOL_ADMINAPPROVALSLA",
            "RoboticsSociety_AdminApprovalSla",
            252,
            1,
            1.75,
            82.2,
            "AdminApprovalSla_WorkshopLab_sla_escalation_Evt045"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_fire_noc_check_046",
            "fire_noc_check_careerexpo",
            "TX_PESSIMISTIC_ADMINAPPROVALSLA",
            "DataScienceClub_AdminApprovalSla",
            41,
            2,
            1.9,
            94.7,
            "AdminApprovalSla_CareerExpo_fire_noc_check_Evt046"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_budget_signoff_047",
            "budget_signoff_alumnisummit",
            "INDEX_COVERED_ADMINAPPROVALSLA",
            "AthleticsCouncil_AdminApprovalSla",
            60,
            3,
            2.05,
            91.2,
            "AdminApprovalSla_AlumniSummit_budget_signoff_Evt047"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_venue_clash_veto_048",
            "venue_clash_veto_founderpitch",
            "WS_FANOUT_SHARD_ADMINAPPROVALSLA",
            "FinTechForum_AdminApprovalSla",
            89,
            4,
            1.0,
            95.0,
            "AdminApprovalSla_FounderPitch_venue_clash_veto_Evt048"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_faculty_advisor_ok_049",
            "faculty_advisor_ok_volunteerdrive",
            "BATCH_ASYNC_JOB_ADMINAPPROVALSLA",
            "EntrepreneurCell_AdminApprovalSla",
            148,
            5,
            1.15,
            91.2,
            "AdminApprovalSla_VolunteerDrive_faculty_advisor_ok_Evt049"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_sla_escalation_050",
            "sla_escalation_cluborientation",
            "SANDBOX_WEBHOOK_ADMINAPPROVALSLA",
            "RoboticsSociety_AdminApprovalSla",
            212,
            1,
            1.3,
            87.2,
            "AdminApprovalSla_ClubOrientation_sla_escalation_Evt050"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_fire_noc_check_051",
            "fire_noc_check_certificationexam",
            "PDF_RENDER_POOL_ADMINAPPROVALSLA",
            "DataScienceClub_AdminApprovalSla",
            276,
            2,
            1.45,
            82.2,
            "AdminApprovalSla_CertificationExam_fire_noc_check_Evt051"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_budget_signoff_052",
            "budget_signoff_techsymposium",
            "TX_PESSIMISTIC_ADMINAPPROVALSLA",
            "AthleticsCouncil_AdminApprovalSla",
            65,
            3,
            1.6,
            94.7,
            "AdminApprovalSla_TechSymposium_budget_signoff_Evt052"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_venue_clash_veto_053",
            "venue_clash_veto_culturalfest",
            "INDEX_COVERED_ADMINAPPROVALSLA",
            "FinTechForum_AdminApprovalSla",
            84,
            4,
            1.75,
            91.2,
            "AdminApprovalSla_CulturalFest_venue_clash_veto_Evt053"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_faculty_advisor_ok_054",
            "faculty_advisor_ok_sportsleague",
            "WS_FANOUT_SHARD_ADMINAPPROVALSLA",
            "EntrepreneurCell_AdminApprovalSla",
            113,
            5,
            1.9,
            95.0,
            "AdminApprovalSla_SportsLeague_faculty_advisor_ok_Evt054"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_sla_escalation_055",
            "sla_escalation_researchcolloquium",
            "BATCH_ASYNC_JOB_ADMINAPPROVALSLA",
            "RoboticsSociety_AdminApprovalSla",
            172,
            1,
            2.05,
            91.2,
            "AdminApprovalSla_ResearchColloquium_sla_escalation_Evt055"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_fire_noc_check_056",
            "fire_noc_check_opensourceday",
            "SANDBOX_WEBHOOK_ADMINAPPROVALSLA",
            "DataScienceClub_AdminApprovalSla",
            236,
            2,
            1.0,
            87.2,
            "AdminApprovalSla_OpenSourceDay_fire_noc_check_Evt056"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_budget_signoff_057",
            "budget_signoff_keynoteplenary",
            "PDF_RENDER_POOL_ADMINAPPROVALSLA",
            "AthleticsCouncil_AdminApprovalSla",
            300,
            3,
            1.15,
            82.2,
            "AdminApprovalSla_KeynotePlenary_budget_signoff_Evt057"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_venue_clash_veto_058",
            "venue_clash_veto_paneldebate",
            "TX_PESSIMISTIC_ADMINAPPROVALSLA",
            "FinTechForum_AdminApprovalSla",
            89,
            4,
            1.3,
            94.7,
            "AdminApprovalSla_PanelDebate_venue_clash_veto_Evt058"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_faculty_advisor_ok_059",
            "faculty_advisor_ok_campushackathon",
            "INDEX_COVERED_ADMINAPPROVALSLA",
            "EntrepreneurCell_AdminApprovalSla",
            108,
            5,
            1.45,
            91.2,
            "AdminApprovalSla_CampusHackathon_faculty_advisor_ok_Evt059"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_sla_escalation_060",
            "sla_escalation_workshoplab",
            "WS_FANOUT_SHARD_ADMINAPPROVALSLA",
            "RoboticsSociety_AdminApprovalSla",
            137,
            1,
            1.6,
            95.0,
            "AdminApprovalSla_WorkshopLab_sla_escalation_Evt060"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_fire_noc_check_061",
            "fire_noc_check_careerexpo",
            "BATCH_ASYNC_JOB_ADMINAPPROVALSLA",
            "DataScienceClub_AdminApprovalSla",
            196,
            2,
            1.75,
            91.2,
            "AdminApprovalSla_CareerExpo_fire_noc_check_Evt061"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_budget_signoff_062",
            "budget_signoff_alumnisummit",
            "SANDBOX_WEBHOOK_ADMINAPPROVALSLA",
            "AthleticsCouncil_AdminApprovalSla",
            260,
            3,
            1.9,
            87.2,
            "AdminApprovalSla_AlumniSummit_budget_signoff_Evt062"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_venue_clash_veto_063",
            "venue_clash_veto_founderpitch",
            "PDF_RENDER_POOL_ADMINAPPROVALSLA",
            "FinTechForum_AdminApprovalSla",
            240,
            4,
            2.05,
            82.2,
            "AdminApprovalSla_FounderPitch_venue_clash_veto_Evt063"
        ));
        return entries;
    }

    private static List<AdminApprovalSlaPolicyRule> loadStageDeltaPolicies() {
        List<AdminApprovalSlaPolicyRule> entries = new ArrayList<>(22);
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_faculty_advisor_ok_064",
            "faculty_advisor_ok_careerexpo",
            "INDEX_COVERED_ADMINAPPROVALSLA",
            "CyberDefenseLab_AdminApprovalSla",
            44,
            5,
            1.0,
            92.4,
            "AdminApprovalSla_CareerExpo_faculty_advisor_ok_Evt064"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_sla_escalation_065",
            "sla_escalation_alumnisummit",
            "WS_FANOUT_SHARD_ADMINAPPROVALSLA",
            "DebateUnion_AdminApprovalSla",
            73,
            1,
            1.15,
            89.0,
            "AdminApprovalSla_AlumniSummit_sla_escalation_Evt065"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_fire_noc_check_066",
            "fire_noc_check_founderpitch",
            "BATCH_ASYNC_JOB_ADMINAPPROVALSLA",
            "DesignCollective_AdminApprovalSla",
            132,
            2,
            1.3,
            92.4,
            "AdminApprovalSla_FounderPitch_fire_noc_check_Evt066"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_budget_signoff_067",
            "budget_signoff_volunteerdrive",
            "SANDBOX_WEBHOOK_ADMINAPPROVALSLA",
            "CloudNativeChapter_AdminApprovalSla",
            196,
            3,
            1.45,
            88.4,
            "AdminApprovalSla_VolunteerDrive_budget_signoff_Evt067"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_venue_clash_veto_068",
            "venue_clash_veto_cluborientation",
            "PDF_RENDER_POOL_ADMINAPPROVALSLA",
            "EngineeringGuild_AdminApprovalSla",
            260,
            4,
            1.6,
            83.4,
            "AdminApprovalSla_ClubOrientation_venue_clash_veto_Evt068"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_faculty_advisor_ok_069",
            "faculty_advisor_ok_certificationexam",
            "TX_PESSIMISTIC_ADMINAPPROVALSLA",
            "CyberDefenseLab_AdminApprovalSla",
            49,
            5,
            1.75,
            95.9,
            "AdminApprovalSla_CertificationExam_faculty_advisor_ok_Evt069"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_sla_escalation_070",
            "sla_escalation_techsymposium",
            "INDEX_COVERED_ADMINAPPROVALSLA",
            "DebateUnion_AdminApprovalSla",
            68,
            1,
            1.9,
            92.4,
            "AdminApprovalSla_TechSymposium_sla_escalation_Evt070"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_fire_noc_check_071",
            "fire_noc_check_culturalfest",
            "WS_FANOUT_SHARD_ADMINAPPROVALSLA",
            "DesignCollective_AdminApprovalSla",
            97,
            2,
            2.05,
            89.0,
            "AdminApprovalSla_CulturalFest_fire_noc_check_Evt071"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_budget_signoff_072",
            "budget_signoff_sportsleague",
            "BATCH_ASYNC_JOB_ADMINAPPROVALSLA",
            "CloudNativeChapter_AdminApprovalSla",
            156,
            3,
            1.0,
            92.4,
            "AdminApprovalSla_SportsLeague_budget_signoff_Evt072"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_venue_clash_veto_073",
            "venue_clash_veto_researchcolloquium",
            "SANDBOX_WEBHOOK_ADMINAPPROVALSLA",
            "EngineeringGuild_AdminApprovalSla",
            220,
            4,
            1.15,
            88.4,
            "AdminApprovalSla_ResearchColloquium_venue_clash_veto_Evt073"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_faculty_advisor_ok_074",
            "faculty_advisor_ok_opensourceday",
            "PDF_RENDER_POOL_ADMINAPPROVALSLA",
            "CyberDefenseLab_AdminApprovalSla",
            284,
            5,
            1.3,
            83.4,
            "AdminApprovalSla_OpenSourceDay_faculty_advisor_ok_Evt074"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_sla_escalation_075",
            "sla_escalation_keynoteplenary",
            "TX_PESSIMISTIC_ADMINAPPROVALSLA",
            "DebateUnion_AdminApprovalSla",
            73,
            1,
            1.45,
            95.9,
            "AdminApprovalSla_KeynotePlenary_sla_escalation_Evt075"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_fire_noc_check_076",
            "fire_noc_check_paneldebate",
            "INDEX_COVERED_ADMINAPPROVALSLA",
            "DesignCollective_AdminApprovalSla",
            92,
            2,
            1.6,
            92.4,
            "AdminApprovalSla_PanelDebate_fire_noc_check_Evt076"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_budget_signoff_077",
            "budget_signoff_campushackathon",
            "WS_FANOUT_SHARD_ADMINAPPROVALSLA",
            "CloudNativeChapter_AdminApprovalSla",
            121,
            3,
            1.75,
            89.0,
            "AdminApprovalSla_CampusHackathon_budget_signoff_Evt077"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_venue_clash_veto_078",
            "venue_clash_veto_workshoplab",
            "BATCH_ASYNC_JOB_ADMINAPPROVALSLA",
            "EngineeringGuild_AdminApprovalSla",
            180,
            4,
            1.9,
            92.4,
            "AdminApprovalSla_WorkshopLab_venue_clash_veto_Evt078"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_faculty_advisor_ok_079",
            "faculty_advisor_ok_careerexpo",
            "SANDBOX_WEBHOOK_ADMINAPPROVALSLA",
            "CyberDefenseLab_AdminApprovalSla",
            244,
            5,
            2.05,
            88.4,
            "AdminApprovalSla_CareerExpo_faculty_advisor_ok_Evt079"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_sla_escalation_080",
            "sla_escalation_alumnisummit",
            "PDF_RENDER_POOL_ADMINAPPROVALSLA",
            "DebateUnion_AdminApprovalSla",
            308,
            1,
            1.0,
            83.4,
            "AdminApprovalSla_AlumniSummit_sla_escalation_Evt080"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_fire_noc_check_081",
            "fire_noc_check_founderpitch",
            "TX_PESSIMISTIC_ADMINAPPROVALSLA",
            "DesignCollective_AdminApprovalSla",
            97,
            2,
            1.15,
            95.9,
            "AdminApprovalSla_FounderPitch_fire_noc_check_Evt081"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_budget_signoff_082",
            "budget_signoff_volunteerdrive",
            "INDEX_COVERED_ADMINAPPROVALSLA",
            "CloudNativeChapter_AdminApprovalSla",
            116,
            3,
            1.3,
            92.4,
            "AdminApprovalSla_VolunteerDrive_budget_signoff_Evt082"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_venue_clash_veto_083",
            "venue_clash_veto_cluborientation",
            "WS_FANOUT_SHARD_ADMINAPPROVALSLA",
            "EngineeringGuild_AdminApprovalSla",
            145,
            4,
            1.45,
            89.0,
            "AdminApprovalSla_ClubOrientation_venue_clash_veto_Evt083"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_faculty_advisor_ok_084",
            "faculty_advisor_ok_certificationexam",
            "BATCH_ASYNC_JOB_ADMINAPPROVALSLA",
            "CyberDefenseLab_AdminApprovalSla",
            120,
            5,
            1.6,
            92.4,
            "AdminApprovalSla_CertificationExam_faculty_advisor_ok_Evt084"
        ));
        return entries;
    }

    private static List<AdminApprovalSlaPolicyRule> loadStageEpsilonPolicies() {
        List<AdminApprovalSlaPolicyRule> entries = new ArrayList<>(22);
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_sla_escalation_085",
            "sla_escalation_volunteerdrive",
            "PDF_RENDER_POOL_ADMINAPPROVALSLA",
            "DataScienceClub_AdminApprovalSla",
            244,
            1,
            1.75,
            84.6,
            "AdminApprovalSla_VolunteerDrive_sla_escalation_Evt085"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_fire_noc_check_086",
            "fire_noc_check_cluborientation",
            "TX_PESSIMISTIC_ADMINAPPROVALSLA",
            "AthleticsCouncil_AdminApprovalSla",
            33,
            2,
            1.9,
            97.0,
            "AdminApprovalSla_ClubOrientation_fire_noc_check_Evt086"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_budget_signoff_087",
            "budget_signoff_certificationexam",
            "INDEX_COVERED_ADMINAPPROVALSLA",
            "FinTechForum_AdminApprovalSla",
            52,
            3,
            2.05,
            93.6,
            "AdminApprovalSla_CertificationExam_budget_signoff_Evt087"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_venue_clash_veto_088",
            "venue_clash_veto_techsymposium",
            "WS_FANOUT_SHARD_ADMINAPPROVALSLA",
            "EntrepreneurCell_AdminApprovalSla",
            81,
            4,
            1.0,
            90.2,
            "AdminApprovalSla_TechSymposium_venue_clash_veto_Evt088"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_faculty_advisor_ok_089",
            "faculty_advisor_ok_culturalfest",
            "BATCH_ASYNC_JOB_ADMINAPPROVALSLA",
            "RoboticsSociety_AdminApprovalSla",
            140,
            5,
            1.15,
            86.4,
            "AdminApprovalSla_CulturalFest_faculty_advisor_ok_Evt089"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_sla_escalation_090",
            "sla_escalation_sportsleague",
            "SANDBOX_WEBHOOK_ADMINAPPROVALSLA",
            "DataScienceClub_AdminApprovalSla",
            204,
            1,
            1.3,
            89.6,
            "AdminApprovalSla_SportsLeague_sla_escalation_Evt090"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_fire_noc_check_091",
            "fire_noc_check_researchcolloquium",
            "PDF_RENDER_POOL_ADMINAPPROVALSLA",
            "AthleticsCouncil_AdminApprovalSla",
            268,
            2,
            1.45,
            84.6,
            "AdminApprovalSla_ResearchColloquium_fire_noc_check_Evt091"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_budget_signoff_092",
            "budget_signoff_opensourceday",
            "TX_PESSIMISTIC_ADMINAPPROVALSLA",
            "FinTechForum_AdminApprovalSla",
            57,
            3,
            1.6,
            97.0,
            "AdminApprovalSla_OpenSourceDay_budget_signoff_Evt092"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_venue_clash_veto_093",
            "venue_clash_veto_keynoteplenary",
            "INDEX_COVERED_ADMINAPPROVALSLA",
            "EntrepreneurCell_AdminApprovalSla",
            76,
            4,
            1.75,
            93.6,
            "AdminApprovalSla_KeynotePlenary_venue_clash_veto_Evt093"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_faculty_advisor_ok_094",
            "faculty_advisor_ok_paneldebate",
            "WS_FANOUT_SHARD_ADMINAPPROVALSLA",
            "RoboticsSociety_AdminApprovalSla",
            105,
            5,
            1.9,
            90.2,
            "AdminApprovalSla_PanelDebate_faculty_advisor_ok_Evt094"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_sla_escalation_095",
            "sla_escalation_campushackathon",
            "BATCH_ASYNC_JOB_ADMINAPPROVALSLA",
            "DataScienceClub_AdminApprovalSla",
            164,
            1,
            2.05,
            86.4,
            "AdminApprovalSla_CampusHackathon_sla_escalation_Evt095"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_fire_noc_check_096",
            "fire_noc_check_workshoplab",
            "SANDBOX_WEBHOOK_ADMINAPPROVALSLA",
            "AthleticsCouncil_AdminApprovalSla",
            228,
            2,
            1.0,
            89.6,
            "AdminApprovalSla_WorkshopLab_fire_noc_check_Evt096"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_budget_signoff_097",
            "budget_signoff_careerexpo",
            "PDF_RENDER_POOL_ADMINAPPROVALSLA",
            "FinTechForum_AdminApprovalSla",
            292,
            3,
            1.15,
            84.6,
            "AdminApprovalSla_CareerExpo_budget_signoff_Evt097"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_venue_clash_veto_098",
            "venue_clash_veto_alumnisummit",
            "TX_PESSIMISTIC_ADMINAPPROVALSLA",
            "EntrepreneurCell_AdminApprovalSla",
            81,
            4,
            1.3,
            97.0,
            "AdminApprovalSla_AlumniSummit_venue_clash_veto_Evt098"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_faculty_advisor_ok_099",
            "faculty_advisor_ok_founderpitch",
            "INDEX_COVERED_ADMINAPPROVALSLA",
            "RoboticsSociety_AdminApprovalSla",
            100,
            5,
            1.45,
            93.6,
            "AdminApprovalSla_FounderPitch_faculty_advisor_ok_Evt099"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_sla_escalation_100",
            "sla_escalation_volunteerdrive",
            "WS_FANOUT_SHARD_ADMINAPPROVALSLA",
            "DataScienceClub_AdminApprovalSla",
            129,
            1,
            1.6,
            90.2,
            "AdminApprovalSla_VolunteerDrive_sla_escalation_Evt100"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_fire_noc_check_101",
            "fire_noc_check_cluborientation",
            "BATCH_ASYNC_JOB_ADMINAPPROVALSLA",
            "AthleticsCouncil_AdminApprovalSla",
            188,
            2,
            1.75,
            86.4,
            "AdminApprovalSla_ClubOrientation_fire_noc_check_Evt101"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_budget_signoff_102",
            "budget_signoff_certificationexam",
            "SANDBOX_WEBHOOK_ADMINAPPROVALSLA",
            "FinTechForum_AdminApprovalSla",
            252,
            3,
            1.9,
            89.6,
            "AdminApprovalSla_CertificationExam_budget_signoff_Evt102"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_venue_clash_veto_103",
            "venue_clash_veto_techsymposium",
            "PDF_RENDER_POOL_ADMINAPPROVALSLA",
            "EntrepreneurCell_AdminApprovalSla",
            316,
            4,
            2.05,
            84.6,
            "AdminApprovalSla_TechSymposium_venue_clash_veto_Evt103"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_faculty_advisor_ok_104",
            "faculty_advisor_ok_culturalfest",
            "TX_PESSIMISTIC_ADMINAPPROVALSLA",
            "RoboticsSociety_AdminApprovalSla",
            105,
            5,
            1.0,
            97.0,
            "AdminApprovalSla_CulturalFest_faculty_advisor_ok_Evt104"
        ));
        entries.add(new AdminApprovalSlaPolicyRule(
            "es_admin_approval_sla_sla_escalation_105",
            "sla_escalation_sportsleague",
            "INDEX_COVERED_ADMINAPPROVALSLA",
            "DataScienceClub_AdminApprovalSla",
            40,
            1,
            1.15,
            93.6,
            "AdminApprovalSla_SportsLeague_sla_escalation_Evt105"
        ));
        return entries;
    }

    public double computeAdminApprovalSlaFireNocCheckSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AdminApprovalSla.fire_noc_check");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeAdminApprovalSlaBudgetSignoffSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AdminApprovalSla.budget_signoff");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeAdminApprovalSlaVenueClashVetoSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AdminApprovalSla.venue_clash_veto");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeAdminApprovalSlaFacultyAdvisorOkSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AdminApprovalSla.faculty_advisor_ok");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeAdminApprovalSlaSlaEscalationSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AdminApprovalSla.sla_escalation");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
