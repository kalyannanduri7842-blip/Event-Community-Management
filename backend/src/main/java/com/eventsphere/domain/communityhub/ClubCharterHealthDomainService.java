package com.eventsphere.domain.communityhub;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ClubCharterHealthDomainService {

    public record ClubCharterHealthPolicyRule(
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

    public record ClubCharterHealthAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<ClubCharterHealthPolicyRule> violations
    ) {}

    private final Map<String, ClubCharterHealthPolicyRule> policyCatalog = new LinkedHashMap<>();

    public ClubCharterHealthDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<ClubCharterHealthPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public ClubCharterHealthAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<ClubCharterHealthPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new ClubCharterHealthAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<ClubCharterHealthPolicyRule> loadStageAlphaPolicies() {
        List<ClubCharterHealthPolicyRule> entries = new ArrayList<>(22);
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_active_member_min_001",
            "active_member_min_techsymposium",
            "INDEX_COVERED_CLUBCHARTERHEALTH",
            "RoboticsSociety_ClubCharterHealth",
            44,
            2,
            1.15,
            96.0,
            "ClubCharterHealth_TechSymposium_active_member_min_Evt001"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_faculty_sponsor_002",
            "faculty_sponsor_culturalfest",
            "WS_FANOUT_SHARD_CLUBCHARTERHEALTH",
            "DataScienceClub_ClubCharterHealth",
            73,
            3,
            1.3,
            92.6,
            "ClubCharterHealth_CulturalFest_faculty_sponsor_Evt002"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_annual_election_003",
            "annual_election_sportsleague",
            "BATCH_ASYNC_JOB_CLUBCHARTERHEALTH",
            "AthleticsCouncil_ClubCharterHealth",
            132,
            4,
            1.45,
            88.8,
            "ClubCharterHealth_SportsLeague_annual_election_Evt003"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_budget_compliance_004",
            "budget_compliance_researchcolloquium",
            "SANDBOX_WEBHOOK_CLUBCHARTERHEALTH",
            "FinTechForum_ClubCharterHealth",
            196,
            5,
            1.6,
            84.8,
            "ClubCharterHealth_ResearchColloquium_budget_compliance_Evt004"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_event_cadence_005",
            "event_cadence_opensourceday",
            "PDF_RENDER_POOL_CLUBCHARTERHEALTH",
            "EntrepreneurCell_ClubCharterHealth",
            260,
            1,
            1.75,
            79.8,
            "ClubCharterHealth_OpenSourceDay_event_cadence_Evt005"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_active_member_min_006",
            "active_member_min_keynoteplenary",
            "TX_PESSIMISTIC_CLUBCHARTERHEALTH",
            "RoboticsSociety_ClubCharterHealth",
            49,
            2,
            1.9,
            97.0,
            "ClubCharterHealth_KeynotePlenary_active_member_min_Evt006"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_faculty_sponsor_007",
            "faculty_sponsor_paneldebate",
            "INDEX_COVERED_CLUBCHARTERHEALTH",
            "DataScienceClub_ClubCharterHealth",
            68,
            3,
            2.05,
            96.0,
            "ClubCharterHealth_PanelDebate_faculty_sponsor_Evt007"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_annual_election_008",
            "annual_election_campushackathon",
            "WS_FANOUT_SHARD_CLUBCHARTERHEALTH",
            "AthleticsCouncil_ClubCharterHealth",
            97,
            4,
            1.0,
            92.6,
            "ClubCharterHealth_CampusHackathon_annual_election_Evt008"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_budget_compliance_009",
            "budget_compliance_workshoplab",
            "BATCH_ASYNC_JOB_CLUBCHARTERHEALTH",
            "FinTechForum_ClubCharterHealth",
            156,
            5,
            1.15,
            88.8,
            "ClubCharterHealth_WorkshopLab_budget_compliance_Evt009"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_event_cadence_010",
            "event_cadence_careerexpo",
            "SANDBOX_WEBHOOK_CLUBCHARTERHEALTH",
            "EntrepreneurCell_ClubCharterHealth",
            220,
            1,
            1.3,
            84.8,
            "ClubCharterHealth_CareerExpo_event_cadence_Evt010"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_active_member_min_011",
            "active_member_min_alumnisummit",
            "PDF_RENDER_POOL_CLUBCHARTERHEALTH",
            "RoboticsSociety_ClubCharterHealth",
            284,
            2,
            1.45,
            79.8,
            "ClubCharterHealth_AlumniSummit_active_member_min_Evt011"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_faculty_sponsor_012",
            "faculty_sponsor_founderpitch",
            "TX_PESSIMISTIC_CLUBCHARTERHEALTH",
            "DataScienceClub_ClubCharterHealth",
            73,
            3,
            1.6,
            97.0,
            "ClubCharterHealth_FounderPitch_faculty_sponsor_Evt012"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_annual_election_013",
            "annual_election_volunteerdrive",
            "INDEX_COVERED_CLUBCHARTERHEALTH",
            "AthleticsCouncil_ClubCharterHealth",
            92,
            4,
            1.75,
            96.0,
            "ClubCharterHealth_VolunteerDrive_annual_election_Evt013"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_budget_compliance_014",
            "budget_compliance_cluborientation",
            "WS_FANOUT_SHARD_CLUBCHARTERHEALTH",
            "FinTechForum_ClubCharterHealth",
            121,
            5,
            1.9,
            92.6,
            "ClubCharterHealth_ClubOrientation_budget_compliance_Evt014"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_event_cadence_015",
            "event_cadence_certificationexam",
            "BATCH_ASYNC_JOB_CLUBCHARTERHEALTH",
            "EntrepreneurCell_ClubCharterHealth",
            180,
            1,
            2.05,
            88.8,
            "ClubCharterHealth_CertificationExam_event_cadence_Evt015"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_active_member_min_016",
            "active_member_min_techsymposium",
            "SANDBOX_WEBHOOK_CLUBCHARTERHEALTH",
            "RoboticsSociety_ClubCharterHealth",
            244,
            2,
            1.0,
            84.8,
            "ClubCharterHealth_TechSymposium_active_member_min_Evt016"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_faculty_sponsor_017",
            "faculty_sponsor_culturalfest",
            "PDF_RENDER_POOL_CLUBCHARTERHEALTH",
            "DataScienceClub_ClubCharterHealth",
            308,
            3,
            1.15,
            79.8,
            "ClubCharterHealth_CulturalFest_faculty_sponsor_Evt017"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_annual_election_018",
            "annual_election_sportsleague",
            "TX_PESSIMISTIC_CLUBCHARTERHEALTH",
            "AthleticsCouncil_ClubCharterHealth",
            97,
            4,
            1.3,
            97.0,
            "ClubCharterHealth_SportsLeague_annual_election_Evt018"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_budget_compliance_019",
            "budget_compliance_researchcolloquium",
            "INDEX_COVERED_CLUBCHARTERHEALTH",
            "FinTechForum_ClubCharterHealth",
            116,
            5,
            1.45,
            96.0,
            "ClubCharterHealth_ResearchColloquium_budget_compliance_Evt019"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_event_cadence_020",
            "event_cadence_opensourceday",
            "WS_FANOUT_SHARD_CLUBCHARTERHEALTH",
            "EntrepreneurCell_ClubCharterHealth",
            145,
            1,
            1.6,
            92.6,
            "ClubCharterHealth_OpenSourceDay_event_cadence_Evt020"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_active_member_min_021",
            "active_member_min_keynoteplenary",
            "BATCH_ASYNC_JOB_CLUBCHARTERHEALTH",
            "RoboticsSociety_ClubCharterHealth",
            120,
            2,
            1.75,
            88.8,
            "ClubCharterHealth_KeynotePlenary_active_member_min_Evt021"
        ));
        return entries;
    }

    private static List<ClubCharterHealthPolicyRule> loadStageBetaPolicies() {
        List<ClubCharterHealthPolicyRule> entries = new ArrayList<>(22);
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_faculty_sponsor_022",
            "faculty_sponsor_researchcolloquium",
            "PDF_RENDER_POOL_CLUBCHARTERHEALTH",
            "DesignCollective_ClubCharterHealth",
            244,
            3,
            1.9,
            81.0,
            "ClubCharterHealth_ResearchColloquium_faculty_sponsor_Evt022"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_annual_election_023",
            "annual_election_opensourceday",
            "TX_PESSIMISTIC_CLUBCHARTERHEALTH",
            "CloudNativeChapter_ClubCharterHealth",
            33,
            4,
            2.05,
            93.5,
            "ClubCharterHealth_OpenSourceDay_annual_election_Evt023"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_budget_compliance_024",
            "budget_compliance_keynoteplenary",
            "INDEX_COVERED_CLUBCHARTERHEALTH",
            "EngineeringGuild_ClubCharterHealth",
            52,
            5,
            1.0,
            97.0,
            "ClubCharterHealth_KeynotePlenary_budget_compliance_Evt024"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_event_cadence_025",
            "event_cadence_paneldebate",
            "WS_FANOUT_SHARD_CLUBCHARTERHEALTH",
            "CyberDefenseLab_ClubCharterHealth",
            81,
            1,
            1.15,
            93.8,
            "ClubCharterHealth_PanelDebate_event_cadence_Evt025"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_active_member_min_026",
            "active_member_min_campushackathon",
            "BATCH_ASYNC_JOB_CLUBCHARTERHEALTH",
            "DebateUnion_ClubCharterHealth",
            140,
            2,
            1.3,
            90.0,
            "ClubCharterHealth_CampusHackathon_active_member_min_Evt026"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_faculty_sponsor_027",
            "faculty_sponsor_workshoplab",
            "SANDBOX_WEBHOOK_CLUBCHARTERHEALTH",
            "DesignCollective_ClubCharterHealth",
            204,
            3,
            1.45,
            86.0,
            "ClubCharterHealth_WorkshopLab_faculty_sponsor_Evt027"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_annual_election_028",
            "annual_election_careerexpo",
            "PDF_RENDER_POOL_CLUBCHARTERHEALTH",
            "CloudNativeChapter_ClubCharterHealth",
            268,
            4,
            1.6,
            81.0,
            "ClubCharterHealth_CareerExpo_annual_election_Evt028"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_budget_compliance_029",
            "budget_compliance_alumnisummit",
            "TX_PESSIMISTIC_CLUBCHARTERHEALTH",
            "EngineeringGuild_ClubCharterHealth",
            57,
            5,
            1.75,
            93.5,
            "ClubCharterHealth_AlumniSummit_budget_compliance_Evt029"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_event_cadence_030",
            "event_cadence_founderpitch",
            "INDEX_COVERED_CLUBCHARTERHEALTH",
            "CyberDefenseLab_ClubCharterHealth",
            76,
            1,
            1.9,
            97.0,
            "ClubCharterHealth_FounderPitch_event_cadence_Evt030"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_active_member_min_031",
            "active_member_min_volunteerdrive",
            "WS_FANOUT_SHARD_CLUBCHARTERHEALTH",
            "DebateUnion_ClubCharterHealth",
            105,
            2,
            2.05,
            93.8,
            "ClubCharterHealth_VolunteerDrive_active_member_min_Evt031"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_faculty_sponsor_032",
            "faculty_sponsor_cluborientation",
            "BATCH_ASYNC_JOB_CLUBCHARTERHEALTH",
            "DesignCollective_ClubCharterHealth",
            164,
            3,
            1.0,
            90.0,
            "ClubCharterHealth_ClubOrientation_faculty_sponsor_Evt032"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_annual_election_033",
            "annual_election_certificationexam",
            "SANDBOX_WEBHOOK_CLUBCHARTERHEALTH",
            "CloudNativeChapter_ClubCharterHealth",
            228,
            4,
            1.15,
            86.0,
            "ClubCharterHealth_CertificationExam_annual_election_Evt033"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_budget_compliance_034",
            "budget_compliance_techsymposium",
            "PDF_RENDER_POOL_CLUBCHARTERHEALTH",
            "EngineeringGuild_ClubCharterHealth",
            292,
            5,
            1.3,
            81.0,
            "ClubCharterHealth_TechSymposium_budget_compliance_Evt034"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_event_cadence_035",
            "event_cadence_culturalfest",
            "TX_PESSIMISTIC_CLUBCHARTERHEALTH",
            "CyberDefenseLab_ClubCharterHealth",
            81,
            1,
            1.45,
            93.5,
            "ClubCharterHealth_CulturalFest_event_cadence_Evt035"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_active_member_min_036",
            "active_member_min_sportsleague",
            "INDEX_COVERED_CLUBCHARTERHEALTH",
            "DebateUnion_ClubCharterHealth",
            100,
            2,
            1.6,
            97.0,
            "ClubCharterHealth_SportsLeague_active_member_min_Evt036"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_faculty_sponsor_037",
            "faculty_sponsor_researchcolloquium",
            "WS_FANOUT_SHARD_CLUBCHARTERHEALTH",
            "DesignCollective_ClubCharterHealth",
            129,
            3,
            1.75,
            93.8,
            "ClubCharterHealth_ResearchColloquium_faculty_sponsor_Evt037"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_annual_election_038",
            "annual_election_opensourceday",
            "BATCH_ASYNC_JOB_CLUBCHARTERHEALTH",
            "CloudNativeChapter_ClubCharterHealth",
            188,
            4,
            1.9,
            90.0,
            "ClubCharterHealth_OpenSourceDay_annual_election_Evt038"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_budget_compliance_039",
            "budget_compliance_keynoteplenary",
            "SANDBOX_WEBHOOK_CLUBCHARTERHEALTH",
            "EngineeringGuild_ClubCharterHealth",
            252,
            5,
            2.05,
            86.0,
            "ClubCharterHealth_KeynotePlenary_budget_compliance_Evt039"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_event_cadence_040",
            "event_cadence_paneldebate",
            "PDF_RENDER_POOL_CLUBCHARTERHEALTH",
            "CyberDefenseLab_ClubCharterHealth",
            316,
            1,
            1.0,
            81.0,
            "ClubCharterHealth_PanelDebate_event_cadence_Evt040"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_active_member_min_041",
            "active_member_min_campushackathon",
            "TX_PESSIMISTIC_CLUBCHARTERHEALTH",
            "DebateUnion_ClubCharterHealth",
            105,
            2,
            1.15,
            93.5,
            "ClubCharterHealth_CampusHackathon_active_member_min_Evt041"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_faculty_sponsor_042",
            "faculty_sponsor_workshoplab",
            "INDEX_COVERED_CLUBCHARTERHEALTH",
            "DesignCollective_ClubCharterHealth",
            40,
            3,
            1.3,
            97.0,
            "ClubCharterHealth_WorkshopLab_faculty_sponsor_Evt042"
        ));
        return entries;
    }

    private static List<ClubCharterHealthPolicyRule> loadStageGammaPolicies() {
        List<ClubCharterHealthPolicyRule> entries = new ArrayList<>(22);
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_annual_election_043",
            "annual_election_paneldebate",
            "BATCH_ASYNC_JOB_CLUBCHARTERHEALTH",
            "FinTechForum_ClubCharterHealth",
            124,
            4,
            1.45,
            91.2,
            "ClubCharterHealth_PanelDebate_annual_election_Evt043"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_budget_compliance_044",
            "budget_compliance_campushackathon",
            "SANDBOX_WEBHOOK_CLUBCHARTERHEALTH",
            "EntrepreneurCell_ClubCharterHealth",
            188,
            5,
            1.6,
            87.2,
            "ClubCharterHealth_CampusHackathon_budget_compliance_Evt044"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_event_cadence_045",
            "event_cadence_workshoplab",
            "PDF_RENDER_POOL_CLUBCHARTERHEALTH",
            "RoboticsSociety_ClubCharterHealth",
            252,
            1,
            1.75,
            82.2,
            "ClubCharterHealth_WorkshopLab_event_cadence_Evt045"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_active_member_min_046",
            "active_member_min_careerexpo",
            "TX_PESSIMISTIC_CLUBCHARTERHEALTH",
            "DataScienceClub_ClubCharterHealth",
            41,
            2,
            1.9,
            94.7,
            "ClubCharterHealth_CareerExpo_active_member_min_Evt046"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_faculty_sponsor_047",
            "faculty_sponsor_alumnisummit",
            "INDEX_COVERED_CLUBCHARTERHEALTH",
            "AthleticsCouncil_ClubCharterHealth",
            60,
            3,
            2.05,
            91.2,
            "ClubCharterHealth_AlumniSummit_faculty_sponsor_Evt047"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_annual_election_048",
            "annual_election_founderpitch",
            "WS_FANOUT_SHARD_CLUBCHARTERHEALTH",
            "FinTechForum_ClubCharterHealth",
            89,
            4,
            1.0,
            95.0,
            "ClubCharterHealth_FounderPitch_annual_election_Evt048"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_budget_compliance_049",
            "budget_compliance_volunteerdrive",
            "BATCH_ASYNC_JOB_CLUBCHARTERHEALTH",
            "EntrepreneurCell_ClubCharterHealth",
            148,
            5,
            1.15,
            91.2,
            "ClubCharterHealth_VolunteerDrive_budget_compliance_Evt049"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_event_cadence_050",
            "event_cadence_cluborientation",
            "SANDBOX_WEBHOOK_CLUBCHARTERHEALTH",
            "RoboticsSociety_ClubCharterHealth",
            212,
            1,
            1.3,
            87.2,
            "ClubCharterHealth_ClubOrientation_event_cadence_Evt050"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_active_member_min_051",
            "active_member_min_certificationexam",
            "PDF_RENDER_POOL_CLUBCHARTERHEALTH",
            "DataScienceClub_ClubCharterHealth",
            276,
            2,
            1.45,
            82.2,
            "ClubCharterHealth_CertificationExam_active_member_min_Evt051"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_faculty_sponsor_052",
            "faculty_sponsor_techsymposium",
            "TX_PESSIMISTIC_CLUBCHARTERHEALTH",
            "AthleticsCouncil_ClubCharterHealth",
            65,
            3,
            1.6,
            94.7,
            "ClubCharterHealth_TechSymposium_faculty_sponsor_Evt052"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_annual_election_053",
            "annual_election_culturalfest",
            "INDEX_COVERED_CLUBCHARTERHEALTH",
            "FinTechForum_ClubCharterHealth",
            84,
            4,
            1.75,
            91.2,
            "ClubCharterHealth_CulturalFest_annual_election_Evt053"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_budget_compliance_054",
            "budget_compliance_sportsleague",
            "WS_FANOUT_SHARD_CLUBCHARTERHEALTH",
            "EntrepreneurCell_ClubCharterHealth",
            113,
            5,
            1.9,
            95.0,
            "ClubCharterHealth_SportsLeague_budget_compliance_Evt054"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_event_cadence_055",
            "event_cadence_researchcolloquium",
            "BATCH_ASYNC_JOB_CLUBCHARTERHEALTH",
            "RoboticsSociety_ClubCharterHealth",
            172,
            1,
            2.05,
            91.2,
            "ClubCharterHealth_ResearchColloquium_event_cadence_Evt055"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_active_member_min_056",
            "active_member_min_opensourceday",
            "SANDBOX_WEBHOOK_CLUBCHARTERHEALTH",
            "DataScienceClub_ClubCharterHealth",
            236,
            2,
            1.0,
            87.2,
            "ClubCharterHealth_OpenSourceDay_active_member_min_Evt056"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_faculty_sponsor_057",
            "faculty_sponsor_keynoteplenary",
            "PDF_RENDER_POOL_CLUBCHARTERHEALTH",
            "AthleticsCouncil_ClubCharterHealth",
            300,
            3,
            1.15,
            82.2,
            "ClubCharterHealth_KeynotePlenary_faculty_sponsor_Evt057"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_annual_election_058",
            "annual_election_paneldebate",
            "TX_PESSIMISTIC_CLUBCHARTERHEALTH",
            "FinTechForum_ClubCharterHealth",
            89,
            4,
            1.3,
            94.7,
            "ClubCharterHealth_PanelDebate_annual_election_Evt058"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_budget_compliance_059",
            "budget_compliance_campushackathon",
            "INDEX_COVERED_CLUBCHARTERHEALTH",
            "EntrepreneurCell_ClubCharterHealth",
            108,
            5,
            1.45,
            91.2,
            "ClubCharterHealth_CampusHackathon_budget_compliance_Evt059"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_event_cadence_060",
            "event_cadence_workshoplab",
            "WS_FANOUT_SHARD_CLUBCHARTERHEALTH",
            "RoboticsSociety_ClubCharterHealth",
            137,
            1,
            1.6,
            95.0,
            "ClubCharterHealth_WorkshopLab_event_cadence_Evt060"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_active_member_min_061",
            "active_member_min_careerexpo",
            "BATCH_ASYNC_JOB_CLUBCHARTERHEALTH",
            "DataScienceClub_ClubCharterHealth",
            196,
            2,
            1.75,
            91.2,
            "ClubCharterHealth_CareerExpo_active_member_min_Evt061"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_faculty_sponsor_062",
            "faculty_sponsor_alumnisummit",
            "SANDBOX_WEBHOOK_CLUBCHARTERHEALTH",
            "AthleticsCouncil_ClubCharterHealth",
            260,
            3,
            1.9,
            87.2,
            "ClubCharterHealth_AlumniSummit_faculty_sponsor_Evt062"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_annual_election_063",
            "annual_election_founderpitch",
            "PDF_RENDER_POOL_CLUBCHARTERHEALTH",
            "FinTechForum_ClubCharterHealth",
            240,
            4,
            2.05,
            82.2,
            "ClubCharterHealth_FounderPitch_annual_election_Evt063"
        ));
        return entries;
    }

    private static List<ClubCharterHealthPolicyRule> loadStageDeltaPolicies() {
        List<ClubCharterHealthPolicyRule> entries = new ArrayList<>(22);
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_budget_compliance_064",
            "budget_compliance_careerexpo",
            "INDEX_COVERED_CLUBCHARTERHEALTH",
            "CyberDefenseLab_ClubCharterHealth",
            44,
            5,
            1.0,
            92.4,
            "ClubCharterHealth_CareerExpo_budget_compliance_Evt064"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_event_cadence_065",
            "event_cadence_alumnisummit",
            "WS_FANOUT_SHARD_CLUBCHARTERHEALTH",
            "DebateUnion_ClubCharterHealth",
            73,
            1,
            1.15,
            89.0,
            "ClubCharterHealth_AlumniSummit_event_cadence_Evt065"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_active_member_min_066",
            "active_member_min_founderpitch",
            "BATCH_ASYNC_JOB_CLUBCHARTERHEALTH",
            "DesignCollective_ClubCharterHealth",
            132,
            2,
            1.3,
            92.4,
            "ClubCharterHealth_FounderPitch_active_member_min_Evt066"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_faculty_sponsor_067",
            "faculty_sponsor_volunteerdrive",
            "SANDBOX_WEBHOOK_CLUBCHARTERHEALTH",
            "CloudNativeChapter_ClubCharterHealth",
            196,
            3,
            1.45,
            88.4,
            "ClubCharterHealth_VolunteerDrive_faculty_sponsor_Evt067"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_annual_election_068",
            "annual_election_cluborientation",
            "PDF_RENDER_POOL_CLUBCHARTERHEALTH",
            "EngineeringGuild_ClubCharterHealth",
            260,
            4,
            1.6,
            83.4,
            "ClubCharterHealth_ClubOrientation_annual_election_Evt068"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_budget_compliance_069",
            "budget_compliance_certificationexam",
            "TX_PESSIMISTIC_CLUBCHARTERHEALTH",
            "CyberDefenseLab_ClubCharterHealth",
            49,
            5,
            1.75,
            95.9,
            "ClubCharterHealth_CertificationExam_budget_compliance_Evt069"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_event_cadence_070",
            "event_cadence_techsymposium",
            "INDEX_COVERED_CLUBCHARTERHEALTH",
            "DebateUnion_ClubCharterHealth",
            68,
            1,
            1.9,
            92.4,
            "ClubCharterHealth_TechSymposium_event_cadence_Evt070"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_active_member_min_071",
            "active_member_min_culturalfest",
            "WS_FANOUT_SHARD_CLUBCHARTERHEALTH",
            "DesignCollective_ClubCharterHealth",
            97,
            2,
            2.05,
            89.0,
            "ClubCharterHealth_CulturalFest_active_member_min_Evt071"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_faculty_sponsor_072",
            "faculty_sponsor_sportsleague",
            "BATCH_ASYNC_JOB_CLUBCHARTERHEALTH",
            "CloudNativeChapter_ClubCharterHealth",
            156,
            3,
            1.0,
            92.4,
            "ClubCharterHealth_SportsLeague_faculty_sponsor_Evt072"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_annual_election_073",
            "annual_election_researchcolloquium",
            "SANDBOX_WEBHOOK_CLUBCHARTERHEALTH",
            "EngineeringGuild_ClubCharterHealth",
            220,
            4,
            1.15,
            88.4,
            "ClubCharterHealth_ResearchColloquium_annual_election_Evt073"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_budget_compliance_074",
            "budget_compliance_opensourceday",
            "PDF_RENDER_POOL_CLUBCHARTERHEALTH",
            "CyberDefenseLab_ClubCharterHealth",
            284,
            5,
            1.3,
            83.4,
            "ClubCharterHealth_OpenSourceDay_budget_compliance_Evt074"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_event_cadence_075",
            "event_cadence_keynoteplenary",
            "TX_PESSIMISTIC_CLUBCHARTERHEALTH",
            "DebateUnion_ClubCharterHealth",
            73,
            1,
            1.45,
            95.9,
            "ClubCharterHealth_KeynotePlenary_event_cadence_Evt075"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_active_member_min_076",
            "active_member_min_paneldebate",
            "INDEX_COVERED_CLUBCHARTERHEALTH",
            "DesignCollective_ClubCharterHealth",
            92,
            2,
            1.6,
            92.4,
            "ClubCharterHealth_PanelDebate_active_member_min_Evt076"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_faculty_sponsor_077",
            "faculty_sponsor_campushackathon",
            "WS_FANOUT_SHARD_CLUBCHARTERHEALTH",
            "CloudNativeChapter_ClubCharterHealth",
            121,
            3,
            1.75,
            89.0,
            "ClubCharterHealth_CampusHackathon_faculty_sponsor_Evt077"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_annual_election_078",
            "annual_election_workshoplab",
            "BATCH_ASYNC_JOB_CLUBCHARTERHEALTH",
            "EngineeringGuild_ClubCharterHealth",
            180,
            4,
            1.9,
            92.4,
            "ClubCharterHealth_WorkshopLab_annual_election_Evt078"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_budget_compliance_079",
            "budget_compliance_careerexpo",
            "SANDBOX_WEBHOOK_CLUBCHARTERHEALTH",
            "CyberDefenseLab_ClubCharterHealth",
            244,
            5,
            2.05,
            88.4,
            "ClubCharterHealth_CareerExpo_budget_compliance_Evt079"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_event_cadence_080",
            "event_cadence_alumnisummit",
            "PDF_RENDER_POOL_CLUBCHARTERHEALTH",
            "DebateUnion_ClubCharterHealth",
            308,
            1,
            1.0,
            83.4,
            "ClubCharterHealth_AlumniSummit_event_cadence_Evt080"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_active_member_min_081",
            "active_member_min_founderpitch",
            "TX_PESSIMISTIC_CLUBCHARTERHEALTH",
            "DesignCollective_ClubCharterHealth",
            97,
            2,
            1.15,
            95.9,
            "ClubCharterHealth_FounderPitch_active_member_min_Evt081"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_faculty_sponsor_082",
            "faculty_sponsor_volunteerdrive",
            "INDEX_COVERED_CLUBCHARTERHEALTH",
            "CloudNativeChapter_ClubCharterHealth",
            116,
            3,
            1.3,
            92.4,
            "ClubCharterHealth_VolunteerDrive_faculty_sponsor_Evt082"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_annual_election_083",
            "annual_election_cluborientation",
            "WS_FANOUT_SHARD_CLUBCHARTERHEALTH",
            "EngineeringGuild_ClubCharterHealth",
            145,
            4,
            1.45,
            89.0,
            "ClubCharterHealth_ClubOrientation_annual_election_Evt083"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_budget_compliance_084",
            "budget_compliance_certificationexam",
            "BATCH_ASYNC_JOB_CLUBCHARTERHEALTH",
            "CyberDefenseLab_ClubCharterHealth",
            120,
            5,
            1.6,
            92.4,
            "ClubCharterHealth_CertificationExam_budget_compliance_Evt084"
        ));
        return entries;
    }

    private static List<ClubCharterHealthPolicyRule> loadStageEpsilonPolicies() {
        List<ClubCharterHealthPolicyRule> entries = new ArrayList<>(22);
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_event_cadence_085",
            "event_cadence_volunteerdrive",
            "PDF_RENDER_POOL_CLUBCHARTERHEALTH",
            "DataScienceClub_ClubCharterHealth",
            244,
            1,
            1.75,
            84.6,
            "ClubCharterHealth_VolunteerDrive_event_cadence_Evt085"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_active_member_min_086",
            "active_member_min_cluborientation",
            "TX_PESSIMISTIC_CLUBCHARTERHEALTH",
            "AthleticsCouncil_ClubCharterHealth",
            33,
            2,
            1.9,
            97.0,
            "ClubCharterHealth_ClubOrientation_active_member_min_Evt086"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_faculty_sponsor_087",
            "faculty_sponsor_certificationexam",
            "INDEX_COVERED_CLUBCHARTERHEALTH",
            "FinTechForum_ClubCharterHealth",
            52,
            3,
            2.05,
            93.6,
            "ClubCharterHealth_CertificationExam_faculty_sponsor_Evt087"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_annual_election_088",
            "annual_election_techsymposium",
            "WS_FANOUT_SHARD_CLUBCHARTERHEALTH",
            "EntrepreneurCell_ClubCharterHealth",
            81,
            4,
            1.0,
            90.2,
            "ClubCharterHealth_TechSymposium_annual_election_Evt088"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_budget_compliance_089",
            "budget_compliance_culturalfest",
            "BATCH_ASYNC_JOB_CLUBCHARTERHEALTH",
            "RoboticsSociety_ClubCharterHealth",
            140,
            5,
            1.15,
            86.4,
            "ClubCharterHealth_CulturalFest_budget_compliance_Evt089"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_event_cadence_090",
            "event_cadence_sportsleague",
            "SANDBOX_WEBHOOK_CLUBCHARTERHEALTH",
            "DataScienceClub_ClubCharterHealth",
            204,
            1,
            1.3,
            89.6,
            "ClubCharterHealth_SportsLeague_event_cadence_Evt090"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_active_member_min_091",
            "active_member_min_researchcolloquium",
            "PDF_RENDER_POOL_CLUBCHARTERHEALTH",
            "AthleticsCouncil_ClubCharterHealth",
            268,
            2,
            1.45,
            84.6,
            "ClubCharterHealth_ResearchColloquium_active_member_min_Evt091"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_faculty_sponsor_092",
            "faculty_sponsor_opensourceday",
            "TX_PESSIMISTIC_CLUBCHARTERHEALTH",
            "FinTechForum_ClubCharterHealth",
            57,
            3,
            1.6,
            97.0,
            "ClubCharterHealth_OpenSourceDay_faculty_sponsor_Evt092"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_annual_election_093",
            "annual_election_keynoteplenary",
            "INDEX_COVERED_CLUBCHARTERHEALTH",
            "EntrepreneurCell_ClubCharterHealth",
            76,
            4,
            1.75,
            93.6,
            "ClubCharterHealth_KeynotePlenary_annual_election_Evt093"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_budget_compliance_094",
            "budget_compliance_paneldebate",
            "WS_FANOUT_SHARD_CLUBCHARTERHEALTH",
            "RoboticsSociety_ClubCharterHealth",
            105,
            5,
            1.9,
            90.2,
            "ClubCharterHealth_PanelDebate_budget_compliance_Evt094"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_event_cadence_095",
            "event_cadence_campushackathon",
            "BATCH_ASYNC_JOB_CLUBCHARTERHEALTH",
            "DataScienceClub_ClubCharterHealth",
            164,
            1,
            2.05,
            86.4,
            "ClubCharterHealth_CampusHackathon_event_cadence_Evt095"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_active_member_min_096",
            "active_member_min_workshoplab",
            "SANDBOX_WEBHOOK_CLUBCHARTERHEALTH",
            "AthleticsCouncil_ClubCharterHealth",
            228,
            2,
            1.0,
            89.6,
            "ClubCharterHealth_WorkshopLab_active_member_min_Evt096"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_faculty_sponsor_097",
            "faculty_sponsor_careerexpo",
            "PDF_RENDER_POOL_CLUBCHARTERHEALTH",
            "FinTechForum_ClubCharterHealth",
            292,
            3,
            1.15,
            84.6,
            "ClubCharterHealth_CareerExpo_faculty_sponsor_Evt097"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_annual_election_098",
            "annual_election_alumnisummit",
            "TX_PESSIMISTIC_CLUBCHARTERHEALTH",
            "EntrepreneurCell_ClubCharterHealth",
            81,
            4,
            1.3,
            97.0,
            "ClubCharterHealth_AlumniSummit_annual_election_Evt098"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_budget_compliance_099",
            "budget_compliance_founderpitch",
            "INDEX_COVERED_CLUBCHARTERHEALTH",
            "RoboticsSociety_ClubCharterHealth",
            100,
            5,
            1.45,
            93.6,
            "ClubCharterHealth_FounderPitch_budget_compliance_Evt099"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_event_cadence_100",
            "event_cadence_volunteerdrive",
            "WS_FANOUT_SHARD_CLUBCHARTERHEALTH",
            "DataScienceClub_ClubCharterHealth",
            129,
            1,
            1.6,
            90.2,
            "ClubCharterHealth_VolunteerDrive_event_cadence_Evt100"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_active_member_min_101",
            "active_member_min_cluborientation",
            "BATCH_ASYNC_JOB_CLUBCHARTERHEALTH",
            "AthleticsCouncil_ClubCharterHealth",
            188,
            2,
            1.75,
            86.4,
            "ClubCharterHealth_ClubOrientation_active_member_min_Evt101"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_faculty_sponsor_102",
            "faculty_sponsor_certificationexam",
            "SANDBOX_WEBHOOK_CLUBCHARTERHEALTH",
            "FinTechForum_ClubCharterHealth",
            252,
            3,
            1.9,
            89.6,
            "ClubCharterHealth_CertificationExam_faculty_sponsor_Evt102"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_annual_election_103",
            "annual_election_techsymposium",
            "PDF_RENDER_POOL_CLUBCHARTERHEALTH",
            "EntrepreneurCell_ClubCharterHealth",
            316,
            4,
            2.05,
            84.6,
            "ClubCharterHealth_TechSymposium_annual_election_Evt103"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_budget_compliance_104",
            "budget_compliance_culturalfest",
            "TX_PESSIMISTIC_CLUBCHARTERHEALTH",
            "RoboticsSociety_ClubCharterHealth",
            105,
            5,
            1.0,
            97.0,
            "ClubCharterHealth_CulturalFest_budget_compliance_Evt104"
        ));
        entries.add(new ClubCharterHealthPolicyRule(
            "es_club_charter_health_event_cadence_105",
            "event_cadence_sportsleague",
            "INDEX_COVERED_CLUBCHARTERHEALTH",
            "DataScienceClub_ClubCharterHealth",
            40,
            1,
            1.15,
            93.6,
            "ClubCharterHealth_SportsLeague_event_cadence_Evt105"
        ));
        return entries;
    }

    public double computeClubCharterHealthActiveMemberMinSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ClubCharterHealth.active_member_min");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeClubCharterHealthFacultySponsorSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ClubCharterHealth.faculty_sponsor");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeClubCharterHealthAnnualElectionSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ClubCharterHealth.annual_election");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeClubCharterHealthBudgetComplianceSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ClubCharterHealth.budget_compliance");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeClubCharterHealthEventCadenceSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ClubCharterHealth.event_cadence");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
