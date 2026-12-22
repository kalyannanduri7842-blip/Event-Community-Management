package com.eventsphere.domain.ticketinginventory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class GroupBookingRosterDomainService {

    public record GroupBookingRosterPolicyRule(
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

    public record GroupBookingRosterAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<GroupBookingRosterPolicyRule> violations
    ) {}

    private final Map<String, GroupBookingRosterPolicyRule> policyCatalog = new LinkedHashMap<>();

    public GroupBookingRosterDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<GroupBookingRosterPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public GroupBookingRosterAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<GroupBookingRosterPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new GroupBookingRosterAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<GroupBookingRosterPolicyRule> loadStageAlphaPolicies() {
        List<GroupBookingRosterPolicyRule> entries = new ArrayList<>(22);
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_team_lead_payer_001",
            "team_lead_payer_techsymposium",
            "INDEX_COVERED_GROUPBOOKINGROSTER",
            "RoboticsSociety_GroupBookingRoster",
            44,
            2,
            1.15,
            96.0,
            "GroupBookingRoster_TechSymposium_team_lead_payer_Evt001"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_delegate_email_val_002",
            "delegate_email_val_culturalfest",
            "WS_FANOUT_SHARD_GROUPBOOKINGROSTER",
            "DataScienceClub_GroupBookingRoster",
            73,
            3,
            1.3,
            92.6,
            "GroupBookingRoster_CulturalFest_delegate_email_val_Evt002"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_partial_cancel_ok_003",
            "partial_cancel_ok_sportsleague",
            "BATCH_ASYNC_JOB_GROUPBOOKINGROSTER",
            "AthleticsCouncil_GroupBookingRoster",
            132,
            4,
            1.45,
            88.8,
            "GroupBookingRoster_SportsLeague_partial_cancel_ok_Evt003"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_dietary_flag_sync_004",
            "dietary_flag_sync_researchcolloquium",
            "SANDBOX_WEBHOOK_GROUPBOOKINGROSTER",
            "FinTechForum_GroupBookingRoster",
            196,
            5,
            1.6,
            84.8,
            "GroupBookingRoster_ResearchColloquium_dietary_flag_sync_Evt004"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_invoice_split_005",
            "invoice_split_opensourceday",
            "PDF_RENDER_POOL_GROUPBOOKINGROSTER",
            "EntrepreneurCell_GroupBookingRoster",
            260,
            1,
            1.75,
            79.8,
            "GroupBookingRoster_OpenSourceDay_invoice_split_Evt005"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_team_lead_payer_006",
            "team_lead_payer_keynoteplenary",
            "TX_PESSIMISTIC_GROUPBOOKINGROSTER",
            "RoboticsSociety_GroupBookingRoster",
            49,
            2,
            1.9,
            97.0,
            "GroupBookingRoster_KeynotePlenary_team_lead_payer_Evt006"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_delegate_email_val_007",
            "delegate_email_val_paneldebate",
            "INDEX_COVERED_GROUPBOOKINGROSTER",
            "DataScienceClub_GroupBookingRoster",
            68,
            3,
            2.05,
            96.0,
            "GroupBookingRoster_PanelDebate_delegate_email_val_Evt007"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_partial_cancel_ok_008",
            "partial_cancel_ok_campushackathon",
            "WS_FANOUT_SHARD_GROUPBOOKINGROSTER",
            "AthleticsCouncil_GroupBookingRoster",
            97,
            4,
            1.0,
            92.6,
            "GroupBookingRoster_CampusHackathon_partial_cancel_ok_Evt008"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_dietary_flag_sync_009",
            "dietary_flag_sync_workshoplab",
            "BATCH_ASYNC_JOB_GROUPBOOKINGROSTER",
            "FinTechForum_GroupBookingRoster",
            156,
            5,
            1.15,
            88.8,
            "GroupBookingRoster_WorkshopLab_dietary_flag_sync_Evt009"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_invoice_split_010",
            "invoice_split_careerexpo",
            "SANDBOX_WEBHOOK_GROUPBOOKINGROSTER",
            "EntrepreneurCell_GroupBookingRoster",
            220,
            1,
            1.3,
            84.8,
            "GroupBookingRoster_CareerExpo_invoice_split_Evt010"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_team_lead_payer_011",
            "team_lead_payer_alumnisummit",
            "PDF_RENDER_POOL_GROUPBOOKINGROSTER",
            "RoboticsSociety_GroupBookingRoster",
            284,
            2,
            1.45,
            79.8,
            "GroupBookingRoster_AlumniSummit_team_lead_payer_Evt011"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_delegate_email_val_012",
            "delegate_email_val_founderpitch",
            "TX_PESSIMISTIC_GROUPBOOKINGROSTER",
            "DataScienceClub_GroupBookingRoster",
            73,
            3,
            1.6,
            97.0,
            "GroupBookingRoster_FounderPitch_delegate_email_val_Evt012"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_partial_cancel_ok_013",
            "partial_cancel_ok_volunteerdrive",
            "INDEX_COVERED_GROUPBOOKINGROSTER",
            "AthleticsCouncil_GroupBookingRoster",
            92,
            4,
            1.75,
            96.0,
            "GroupBookingRoster_VolunteerDrive_partial_cancel_ok_Evt013"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_dietary_flag_sync_014",
            "dietary_flag_sync_cluborientation",
            "WS_FANOUT_SHARD_GROUPBOOKINGROSTER",
            "FinTechForum_GroupBookingRoster",
            121,
            5,
            1.9,
            92.6,
            "GroupBookingRoster_ClubOrientation_dietary_flag_sync_Evt014"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_invoice_split_015",
            "invoice_split_certificationexam",
            "BATCH_ASYNC_JOB_GROUPBOOKINGROSTER",
            "EntrepreneurCell_GroupBookingRoster",
            180,
            1,
            2.05,
            88.8,
            "GroupBookingRoster_CertificationExam_invoice_split_Evt015"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_team_lead_payer_016",
            "team_lead_payer_techsymposium",
            "SANDBOX_WEBHOOK_GROUPBOOKINGROSTER",
            "RoboticsSociety_GroupBookingRoster",
            244,
            2,
            1.0,
            84.8,
            "GroupBookingRoster_TechSymposium_team_lead_payer_Evt016"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_delegate_email_val_017",
            "delegate_email_val_culturalfest",
            "PDF_RENDER_POOL_GROUPBOOKINGROSTER",
            "DataScienceClub_GroupBookingRoster",
            308,
            3,
            1.15,
            79.8,
            "GroupBookingRoster_CulturalFest_delegate_email_val_Evt017"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_partial_cancel_ok_018",
            "partial_cancel_ok_sportsleague",
            "TX_PESSIMISTIC_GROUPBOOKINGROSTER",
            "AthleticsCouncil_GroupBookingRoster",
            97,
            4,
            1.3,
            97.0,
            "GroupBookingRoster_SportsLeague_partial_cancel_ok_Evt018"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_dietary_flag_sync_019",
            "dietary_flag_sync_researchcolloquium",
            "INDEX_COVERED_GROUPBOOKINGROSTER",
            "FinTechForum_GroupBookingRoster",
            116,
            5,
            1.45,
            96.0,
            "GroupBookingRoster_ResearchColloquium_dietary_flag_sync_Evt019"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_invoice_split_020",
            "invoice_split_opensourceday",
            "WS_FANOUT_SHARD_GROUPBOOKINGROSTER",
            "EntrepreneurCell_GroupBookingRoster",
            145,
            1,
            1.6,
            92.6,
            "GroupBookingRoster_OpenSourceDay_invoice_split_Evt020"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_team_lead_payer_021",
            "team_lead_payer_keynoteplenary",
            "BATCH_ASYNC_JOB_GROUPBOOKINGROSTER",
            "RoboticsSociety_GroupBookingRoster",
            120,
            2,
            1.75,
            88.8,
            "GroupBookingRoster_KeynotePlenary_team_lead_payer_Evt021"
        ));
        return entries;
    }

    private static List<GroupBookingRosterPolicyRule> loadStageBetaPolicies() {
        List<GroupBookingRosterPolicyRule> entries = new ArrayList<>(22);
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_delegate_email_val_022",
            "delegate_email_val_researchcolloquium",
            "PDF_RENDER_POOL_GROUPBOOKINGROSTER",
            "DesignCollective_GroupBookingRoster",
            244,
            3,
            1.9,
            81.0,
            "GroupBookingRoster_ResearchColloquium_delegate_email_val_Evt022"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_partial_cancel_ok_023",
            "partial_cancel_ok_opensourceday",
            "TX_PESSIMISTIC_GROUPBOOKINGROSTER",
            "CloudNativeChapter_GroupBookingRoster",
            33,
            4,
            2.05,
            93.5,
            "GroupBookingRoster_OpenSourceDay_partial_cancel_ok_Evt023"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_dietary_flag_sync_024",
            "dietary_flag_sync_keynoteplenary",
            "INDEX_COVERED_GROUPBOOKINGROSTER",
            "EngineeringGuild_GroupBookingRoster",
            52,
            5,
            1.0,
            97.0,
            "GroupBookingRoster_KeynotePlenary_dietary_flag_sync_Evt024"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_invoice_split_025",
            "invoice_split_paneldebate",
            "WS_FANOUT_SHARD_GROUPBOOKINGROSTER",
            "CyberDefenseLab_GroupBookingRoster",
            81,
            1,
            1.15,
            93.8,
            "GroupBookingRoster_PanelDebate_invoice_split_Evt025"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_team_lead_payer_026",
            "team_lead_payer_campushackathon",
            "BATCH_ASYNC_JOB_GROUPBOOKINGROSTER",
            "DebateUnion_GroupBookingRoster",
            140,
            2,
            1.3,
            90.0,
            "GroupBookingRoster_CampusHackathon_team_lead_payer_Evt026"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_delegate_email_val_027",
            "delegate_email_val_workshoplab",
            "SANDBOX_WEBHOOK_GROUPBOOKINGROSTER",
            "DesignCollective_GroupBookingRoster",
            204,
            3,
            1.45,
            86.0,
            "GroupBookingRoster_WorkshopLab_delegate_email_val_Evt027"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_partial_cancel_ok_028",
            "partial_cancel_ok_careerexpo",
            "PDF_RENDER_POOL_GROUPBOOKINGROSTER",
            "CloudNativeChapter_GroupBookingRoster",
            268,
            4,
            1.6,
            81.0,
            "GroupBookingRoster_CareerExpo_partial_cancel_ok_Evt028"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_dietary_flag_sync_029",
            "dietary_flag_sync_alumnisummit",
            "TX_PESSIMISTIC_GROUPBOOKINGROSTER",
            "EngineeringGuild_GroupBookingRoster",
            57,
            5,
            1.75,
            93.5,
            "GroupBookingRoster_AlumniSummit_dietary_flag_sync_Evt029"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_invoice_split_030",
            "invoice_split_founderpitch",
            "INDEX_COVERED_GROUPBOOKINGROSTER",
            "CyberDefenseLab_GroupBookingRoster",
            76,
            1,
            1.9,
            97.0,
            "GroupBookingRoster_FounderPitch_invoice_split_Evt030"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_team_lead_payer_031",
            "team_lead_payer_volunteerdrive",
            "WS_FANOUT_SHARD_GROUPBOOKINGROSTER",
            "DebateUnion_GroupBookingRoster",
            105,
            2,
            2.05,
            93.8,
            "GroupBookingRoster_VolunteerDrive_team_lead_payer_Evt031"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_delegate_email_val_032",
            "delegate_email_val_cluborientation",
            "BATCH_ASYNC_JOB_GROUPBOOKINGROSTER",
            "DesignCollective_GroupBookingRoster",
            164,
            3,
            1.0,
            90.0,
            "GroupBookingRoster_ClubOrientation_delegate_email_val_Evt032"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_partial_cancel_ok_033",
            "partial_cancel_ok_certificationexam",
            "SANDBOX_WEBHOOK_GROUPBOOKINGROSTER",
            "CloudNativeChapter_GroupBookingRoster",
            228,
            4,
            1.15,
            86.0,
            "GroupBookingRoster_CertificationExam_partial_cancel_ok_Evt033"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_dietary_flag_sync_034",
            "dietary_flag_sync_techsymposium",
            "PDF_RENDER_POOL_GROUPBOOKINGROSTER",
            "EngineeringGuild_GroupBookingRoster",
            292,
            5,
            1.3,
            81.0,
            "GroupBookingRoster_TechSymposium_dietary_flag_sync_Evt034"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_invoice_split_035",
            "invoice_split_culturalfest",
            "TX_PESSIMISTIC_GROUPBOOKINGROSTER",
            "CyberDefenseLab_GroupBookingRoster",
            81,
            1,
            1.45,
            93.5,
            "GroupBookingRoster_CulturalFest_invoice_split_Evt035"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_team_lead_payer_036",
            "team_lead_payer_sportsleague",
            "INDEX_COVERED_GROUPBOOKINGROSTER",
            "DebateUnion_GroupBookingRoster",
            100,
            2,
            1.6,
            97.0,
            "GroupBookingRoster_SportsLeague_team_lead_payer_Evt036"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_delegate_email_val_037",
            "delegate_email_val_researchcolloquium",
            "WS_FANOUT_SHARD_GROUPBOOKINGROSTER",
            "DesignCollective_GroupBookingRoster",
            129,
            3,
            1.75,
            93.8,
            "GroupBookingRoster_ResearchColloquium_delegate_email_val_Evt037"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_partial_cancel_ok_038",
            "partial_cancel_ok_opensourceday",
            "BATCH_ASYNC_JOB_GROUPBOOKINGROSTER",
            "CloudNativeChapter_GroupBookingRoster",
            188,
            4,
            1.9,
            90.0,
            "GroupBookingRoster_OpenSourceDay_partial_cancel_ok_Evt038"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_dietary_flag_sync_039",
            "dietary_flag_sync_keynoteplenary",
            "SANDBOX_WEBHOOK_GROUPBOOKINGROSTER",
            "EngineeringGuild_GroupBookingRoster",
            252,
            5,
            2.05,
            86.0,
            "GroupBookingRoster_KeynotePlenary_dietary_flag_sync_Evt039"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_invoice_split_040",
            "invoice_split_paneldebate",
            "PDF_RENDER_POOL_GROUPBOOKINGROSTER",
            "CyberDefenseLab_GroupBookingRoster",
            316,
            1,
            1.0,
            81.0,
            "GroupBookingRoster_PanelDebate_invoice_split_Evt040"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_team_lead_payer_041",
            "team_lead_payer_campushackathon",
            "TX_PESSIMISTIC_GROUPBOOKINGROSTER",
            "DebateUnion_GroupBookingRoster",
            105,
            2,
            1.15,
            93.5,
            "GroupBookingRoster_CampusHackathon_team_lead_payer_Evt041"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_delegate_email_val_042",
            "delegate_email_val_workshoplab",
            "INDEX_COVERED_GROUPBOOKINGROSTER",
            "DesignCollective_GroupBookingRoster",
            40,
            3,
            1.3,
            97.0,
            "GroupBookingRoster_WorkshopLab_delegate_email_val_Evt042"
        ));
        return entries;
    }

    private static List<GroupBookingRosterPolicyRule> loadStageGammaPolicies() {
        List<GroupBookingRosterPolicyRule> entries = new ArrayList<>(22);
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_partial_cancel_ok_043",
            "partial_cancel_ok_paneldebate",
            "BATCH_ASYNC_JOB_GROUPBOOKINGROSTER",
            "FinTechForum_GroupBookingRoster",
            124,
            4,
            1.45,
            91.2,
            "GroupBookingRoster_PanelDebate_partial_cancel_ok_Evt043"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_dietary_flag_sync_044",
            "dietary_flag_sync_campushackathon",
            "SANDBOX_WEBHOOK_GROUPBOOKINGROSTER",
            "EntrepreneurCell_GroupBookingRoster",
            188,
            5,
            1.6,
            87.2,
            "GroupBookingRoster_CampusHackathon_dietary_flag_sync_Evt044"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_invoice_split_045",
            "invoice_split_workshoplab",
            "PDF_RENDER_POOL_GROUPBOOKINGROSTER",
            "RoboticsSociety_GroupBookingRoster",
            252,
            1,
            1.75,
            82.2,
            "GroupBookingRoster_WorkshopLab_invoice_split_Evt045"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_team_lead_payer_046",
            "team_lead_payer_careerexpo",
            "TX_PESSIMISTIC_GROUPBOOKINGROSTER",
            "DataScienceClub_GroupBookingRoster",
            41,
            2,
            1.9,
            94.7,
            "GroupBookingRoster_CareerExpo_team_lead_payer_Evt046"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_delegate_email_val_047",
            "delegate_email_val_alumnisummit",
            "INDEX_COVERED_GROUPBOOKINGROSTER",
            "AthleticsCouncil_GroupBookingRoster",
            60,
            3,
            2.05,
            91.2,
            "GroupBookingRoster_AlumniSummit_delegate_email_val_Evt047"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_partial_cancel_ok_048",
            "partial_cancel_ok_founderpitch",
            "WS_FANOUT_SHARD_GROUPBOOKINGROSTER",
            "FinTechForum_GroupBookingRoster",
            89,
            4,
            1.0,
            95.0,
            "GroupBookingRoster_FounderPitch_partial_cancel_ok_Evt048"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_dietary_flag_sync_049",
            "dietary_flag_sync_volunteerdrive",
            "BATCH_ASYNC_JOB_GROUPBOOKINGROSTER",
            "EntrepreneurCell_GroupBookingRoster",
            148,
            5,
            1.15,
            91.2,
            "GroupBookingRoster_VolunteerDrive_dietary_flag_sync_Evt049"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_invoice_split_050",
            "invoice_split_cluborientation",
            "SANDBOX_WEBHOOK_GROUPBOOKINGROSTER",
            "RoboticsSociety_GroupBookingRoster",
            212,
            1,
            1.3,
            87.2,
            "GroupBookingRoster_ClubOrientation_invoice_split_Evt050"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_team_lead_payer_051",
            "team_lead_payer_certificationexam",
            "PDF_RENDER_POOL_GROUPBOOKINGROSTER",
            "DataScienceClub_GroupBookingRoster",
            276,
            2,
            1.45,
            82.2,
            "GroupBookingRoster_CertificationExam_team_lead_payer_Evt051"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_delegate_email_val_052",
            "delegate_email_val_techsymposium",
            "TX_PESSIMISTIC_GROUPBOOKINGROSTER",
            "AthleticsCouncil_GroupBookingRoster",
            65,
            3,
            1.6,
            94.7,
            "GroupBookingRoster_TechSymposium_delegate_email_val_Evt052"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_partial_cancel_ok_053",
            "partial_cancel_ok_culturalfest",
            "INDEX_COVERED_GROUPBOOKINGROSTER",
            "FinTechForum_GroupBookingRoster",
            84,
            4,
            1.75,
            91.2,
            "GroupBookingRoster_CulturalFest_partial_cancel_ok_Evt053"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_dietary_flag_sync_054",
            "dietary_flag_sync_sportsleague",
            "WS_FANOUT_SHARD_GROUPBOOKINGROSTER",
            "EntrepreneurCell_GroupBookingRoster",
            113,
            5,
            1.9,
            95.0,
            "GroupBookingRoster_SportsLeague_dietary_flag_sync_Evt054"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_invoice_split_055",
            "invoice_split_researchcolloquium",
            "BATCH_ASYNC_JOB_GROUPBOOKINGROSTER",
            "RoboticsSociety_GroupBookingRoster",
            172,
            1,
            2.05,
            91.2,
            "GroupBookingRoster_ResearchColloquium_invoice_split_Evt055"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_team_lead_payer_056",
            "team_lead_payer_opensourceday",
            "SANDBOX_WEBHOOK_GROUPBOOKINGROSTER",
            "DataScienceClub_GroupBookingRoster",
            236,
            2,
            1.0,
            87.2,
            "GroupBookingRoster_OpenSourceDay_team_lead_payer_Evt056"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_delegate_email_val_057",
            "delegate_email_val_keynoteplenary",
            "PDF_RENDER_POOL_GROUPBOOKINGROSTER",
            "AthleticsCouncil_GroupBookingRoster",
            300,
            3,
            1.15,
            82.2,
            "GroupBookingRoster_KeynotePlenary_delegate_email_val_Evt057"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_partial_cancel_ok_058",
            "partial_cancel_ok_paneldebate",
            "TX_PESSIMISTIC_GROUPBOOKINGROSTER",
            "FinTechForum_GroupBookingRoster",
            89,
            4,
            1.3,
            94.7,
            "GroupBookingRoster_PanelDebate_partial_cancel_ok_Evt058"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_dietary_flag_sync_059",
            "dietary_flag_sync_campushackathon",
            "INDEX_COVERED_GROUPBOOKINGROSTER",
            "EntrepreneurCell_GroupBookingRoster",
            108,
            5,
            1.45,
            91.2,
            "GroupBookingRoster_CampusHackathon_dietary_flag_sync_Evt059"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_invoice_split_060",
            "invoice_split_workshoplab",
            "WS_FANOUT_SHARD_GROUPBOOKINGROSTER",
            "RoboticsSociety_GroupBookingRoster",
            137,
            1,
            1.6,
            95.0,
            "GroupBookingRoster_WorkshopLab_invoice_split_Evt060"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_team_lead_payer_061",
            "team_lead_payer_careerexpo",
            "BATCH_ASYNC_JOB_GROUPBOOKINGROSTER",
            "DataScienceClub_GroupBookingRoster",
            196,
            2,
            1.75,
            91.2,
            "GroupBookingRoster_CareerExpo_team_lead_payer_Evt061"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_delegate_email_val_062",
            "delegate_email_val_alumnisummit",
            "SANDBOX_WEBHOOK_GROUPBOOKINGROSTER",
            "AthleticsCouncil_GroupBookingRoster",
            260,
            3,
            1.9,
            87.2,
            "GroupBookingRoster_AlumniSummit_delegate_email_val_Evt062"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_partial_cancel_ok_063",
            "partial_cancel_ok_founderpitch",
            "PDF_RENDER_POOL_GROUPBOOKINGROSTER",
            "FinTechForum_GroupBookingRoster",
            240,
            4,
            2.05,
            82.2,
            "GroupBookingRoster_FounderPitch_partial_cancel_ok_Evt063"
        ));
        return entries;
    }

    private static List<GroupBookingRosterPolicyRule> loadStageDeltaPolicies() {
        List<GroupBookingRosterPolicyRule> entries = new ArrayList<>(22);
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_dietary_flag_sync_064",
            "dietary_flag_sync_careerexpo",
            "INDEX_COVERED_GROUPBOOKINGROSTER",
            "CyberDefenseLab_GroupBookingRoster",
            44,
            5,
            1.0,
            92.4,
            "GroupBookingRoster_CareerExpo_dietary_flag_sync_Evt064"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_invoice_split_065",
            "invoice_split_alumnisummit",
            "WS_FANOUT_SHARD_GROUPBOOKINGROSTER",
            "DebateUnion_GroupBookingRoster",
            73,
            1,
            1.15,
            89.0,
            "GroupBookingRoster_AlumniSummit_invoice_split_Evt065"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_team_lead_payer_066",
            "team_lead_payer_founderpitch",
            "BATCH_ASYNC_JOB_GROUPBOOKINGROSTER",
            "DesignCollective_GroupBookingRoster",
            132,
            2,
            1.3,
            92.4,
            "GroupBookingRoster_FounderPitch_team_lead_payer_Evt066"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_delegate_email_val_067",
            "delegate_email_val_volunteerdrive",
            "SANDBOX_WEBHOOK_GROUPBOOKINGROSTER",
            "CloudNativeChapter_GroupBookingRoster",
            196,
            3,
            1.45,
            88.4,
            "GroupBookingRoster_VolunteerDrive_delegate_email_val_Evt067"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_partial_cancel_ok_068",
            "partial_cancel_ok_cluborientation",
            "PDF_RENDER_POOL_GROUPBOOKINGROSTER",
            "EngineeringGuild_GroupBookingRoster",
            260,
            4,
            1.6,
            83.4,
            "GroupBookingRoster_ClubOrientation_partial_cancel_ok_Evt068"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_dietary_flag_sync_069",
            "dietary_flag_sync_certificationexam",
            "TX_PESSIMISTIC_GROUPBOOKINGROSTER",
            "CyberDefenseLab_GroupBookingRoster",
            49,
            5,
            1.75,
            95.9,
            "GroupBookingRoster_CertificationExam_dietary_flag_sync_Evt069"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_invoice_split_070",
            "invoice_split_techsymposium",
            "INDEX_COVERED_GROUPBOOKINGROSTER",
            "DebateUnion_GroupBookingRoster",
            68,
            1,
            1.9,
            92.4,
            "GroupBookingRoster_TechSymposium_invoice_split_Evt070"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_team_lead_payer_071",
            "team_lead_payer_culturalfest",
            "WS_FANOUT_SHARD_GROUPBOOKINGROSTER",
            "DesignCollective_GroupBookingRoster",
            97,
            2,
            2.05,
            89.0,
            "GroupBookingRoster_CulturalFest_team_lead_payer_Evt071"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_delegate_email_val_072",
            "delegate_email_val_sportsleague",
            "BATCH_ASYNC_JOB_GROUPBOOKINGROSTER",
            "CloudNativeChapter_GroupBookingRoster",
            156,
            3,
            1.0,
            92.4,
            "GroupBookingRoster_SportsLeague_delegate_email_val_Evt072"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_partial_cancel_ok_073",
            "partial_cancel_ok_researchcolloquium",
            "SANDBOX_WEBHOOK_GROUPBOOKINGROSTER",
            "EngineeringGuild_GroupBookingRoster",
            220,
            4,
            1.15,
            88.4,
            "GroupBookingRoster_ResearchColloquium_partial_cancel_ok_Evt073"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_dietary_flag_sync_074",
            "dietary_flag_sync_opensourceday",
            "PDF_RENDER_POOL_GROUPBOOKINGROSTER",
            "CyberDefenseLab_GroupBookingRoster",
            284,
            5,
            1.3,
            83.4,
            "GroupBookingRoster_OpenSourceDay_dietary_flag_sync_Evt074"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_invoice_split_075",
            "invoice_split_keynoteplenary",
            "TX_PESSIMISTIC_GROUPBOOKINGROSTER",
            "DebateUnion_GroupBookingRoster",
            73,
            1,
            1.45,
            95.9,
            "GroupBookingRoster_KeynotePlenary_invoice_split_Evt075"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_team_lead_payer_076",
            "team_lead_payer_paneldebate",
            "INDEX_COVERED_GROUPBOOKINGROSTER",
            "DesignCollective_GroupBookingRoster",
            92,
            2,
            1.6,
            92.4,
            "GroupBookingRoster_PanelDebate_team_lead_payer_Evt076"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_delegate_email_val_077",
            "delegate_email_val_campushackathon",
            "WS_FANOUT_SHARD_GROUPBOOKINGROSTER",
            "CloudNativeChapter_GroupBookingRoster",
            121,
            3,
            1.75,
            89.0,
            "GroupBookingRoster_CampusHackathon_delegate_email_val_Evt077"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_partial_cancel_ok_078",
            "partial_cancel_ok_workshoplab",
            "BATCH_ASYNC_JOB_GROUPBOOKINGROSTER",
            "EngineeringGuild_GroupBookingRoster",
            180,
            4,
            1.9,
            92.4,
            "GroupBookingRoster_WorkshopLab_partial_cancel_ok_Evt078"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_dietary_flag_sync_079",
            "dietary_flag_sync_careerexpo",
            "SANDBOX_WEBHOOK_GROUPBOOKINGROSTER",
            "CyberDefenseLab_GroupBookingRoster",
            244,
            5,
            2.05,
            88.4,
            "GroupBookingRoster_CareerExpo_dietary_flag_sync_Evt079"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_invoice_split_080",
            "invoice_split_alumnisummit",
            "PDF_RENDER_POOL_GROUPBOOKINGROSTER",
            "DebateUnion_GroupBookingRoster",
            308,
            1,
            1.0,
            83.4,
            "GroupBookingRoster_AlumniSummit_invoice_split_Evt080"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_team_lead_payer_081",
            "team_lead_payer_founderpitch",
            "TX_PESSIMISTIC_GROUPBOOKINGROSTER",
            "DesignCollective_GroupBookingRoster",
            97,
            2,
            1.15,
            95.9,
            "GroupBookingRoster_FounderPitch_team_lead_payer_Evt081"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_delegate_email_val_082",
            "delegate_email_val_volunteerdrive",
            "INDEX_COVERED_GROUPBOOKINGROSTER",
            "CloudNativeChapter_GroupBookingRoster",
            116,
            3,
            1.3,
            92.4,
            "GroupBookingRoster_VolunteerDrive_delegate_email_val_Evt082"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_partial_cancel_ok_083",
            "partial_cancel_ok_cluborientation",
            "WS_FANOUT_SHARD_GROUPBOOKINGROSTER",
            "EngineeringGuild_GroupBookingRoster",
            145,
            4,
            1.45,
            89.0,
            "GroupBookingRoster_ClubOrientation_partial_cancel_ok_Evt083"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_dietary_flag_sync_084",
            "dietary_flag_sync_certificationexam",
            "BATCH_ASYNC_JOB_GROUPBOOKINGROSTER",
            "CyberDefenseLab_GroupBookingRoster",
            120,
            5,
            1.6,
            92.4,
            "GroupBookingRoster_CertificationExam_dietary_flag_sync_Evt084"
        ));
        return entries;
    }

    private static List<GroupBookingRosterPolicyRule> loadStageEpsilonPolicies() {
        List<GroupBookingRosterPolicyRule> entries = new ArrayList<>(22);
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_invoice_split_085",
            "invoice_split_volunteerdrive",
            "PDF_RENDER_POOL_GROUPBOOKINGROSTER",
            "DataScienceClub_GroupBookingRoster",
            244,
            1,
            1.75,
            84.6,
            "GroupBookingRoster_VolunteerDrive_invoice_split_Evt085"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_team_lead_payer_086",
            "team_lead_payer_cluborientation",
            "TX_PESSIMISTIC_GROUPBOOKINGROSTER",
            "AthleticsCouncil_GroupBookingRoster",
            33,
            2,
            1.9,
            97.0,
            "GroupBookingRoster_ClubOrientation_team_lead_payer_Evt086"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_delegate_email_val_087",
            "delegate_email_val_certificationexam",
            "INDEX_COVERED_GROUPBOOKINGROSTER",
            "FinTechForum_GroupBookingRoster",
            52,
            3,
            2.05,
            93.6,
            "GroupBookingRoster_CertificationExam_delegate_email_val_Evt087"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_partial_cancel_ok_088",
            "partial_cancel_ok_techsymposium",
            "WS_FANOUT_SHARD_GROUPBOOKINGROSTER",
            "EntrepreneurCell_GroupBookingRoster",
            81,
            4,
            1.0,
            90.2,
            "GroupBookingRoster_TechSymposium_partial_cancel_ok_Evt088"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_dietary_flag_sync_089",
            "dietary_flag_sync_culturalfest",
            "BATCH_ASYNC_JOB_GROUPBOOKINGROSTER",
            "RoboticsSociety_GroupBookingRoster",
            140,
            5,
            1.15,
            86.4,
            "GroupBookingRoster_CulturalFest_dietary_flag_sync_Evt089"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_invoice_split_090",
            "invoice_split_sportsleague",
            "SANDBOX_WEBHOOK_GROUPBOOKINGROSTER",
            "DataScienceClub_GroupBookingRoster",
            204,
            1,
            1.3,
            89.6,
            "GroupBookingRoster_SportsLeague_invoice_split_Evt090"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_team_lead_payer_091",
            "team_lead_payer_researchcolloquium",
            "PDF_RENDER_POOL_GROUPBOOKINGROSTER",
            "AthleticsCouncil_GroupBookingRoster",
            268,
            2,
            1.45,
            84.6,
            "GroupBookingRoster_ResearchColloquium_team_lead_payer_Evt091"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_delegate_email_val_092",
            "delegate_email_val_opensourceday",
            "TX_PESSIMISTIC_GROUPBOOKINGROSTER",
            "FinTechForum_GroupBookingRoster",
            57,
            3,
            1.6,
            97.0,
            "GroupBookingRoster_OpenSourceDay_delegate_email_val_Evt092"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_partial_cancel_ok_093",
            "partial_cancel_ok_keynoteplenary",
            "INDEX_COVERED_GROUPBOOKINGROSTER",
            "EntrepreneurCell_GroupBookingRoster",
            76,
            4,
            1.75,
            93.6,
            "GroupBookingRoster_KeynotePlenary_partial_cancel_ok_Evt093"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_dietary_flag_sync_094",
            "dietary_flag_sync_paneldebate",
            "WS_FANOUT_SHARD_GROUPBOOKINGROSTER",
            "RoboticsSociety_GroupBookingRoster",
            105,
            5,
            1.9,
            90.2,
            "GroupBookingRoster_PanelDebate_dietary_flag_sync_Evt094"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_invoice_split_095",
            "invoice_split_campushackathon",
            "BATCH_ASYNC_JOB_GROUPBOOKINGROSTER",
            "DataScienceClub_GroupBookingRoster",
            164,
            1,
            2.05,
            86.4,
            "GroupBookingRoster_CampusHackathon_invoice_split_Evt095"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_team_lead_payer_096",
            "team_lead_payer_workshoplab",
            "SANDBOX_WEBHOOK_GROUPBOOKINGROSTER",
            "AthleticsCouncil_GroupBookingRoster",
            228,
            2,
            1.0,
            89.6,
            "GroupBookingRoster_WorkshopLab_team_lead_payer_Evt096"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_delegate_email_val_097",
            "delegate_email_val_careerexpo",
            "PDF_RENDER_POOL_GROUPBOOKINGROSTER",
            "FinTechForum_GroupBookingRoster",
            292,
            3,
            1.15,
            84.6,
            "GroupBookingRoster_CareerExpo_delegate_email_val_Evt097"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_partial_cancel_ok_098",
            "partial_cancel_ok_alumnisummit",
            "TX_PESSIMISTIC_GROUPBOOKINGROSTER",
            "EntrepreneurCell_GroupBookingRoster",
            81,
            4,
            1.3,
            97.0,
            "GroupBookingRoster_AlumniSummit_partial_cancel_ok_Evt098"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_dietary_flag_sync_099",
            "dietary_flag_sync_founderpitch",
            "INDEX_COVERED_GROUPBOOKINGROSTER",
            "RoboticsSociety_GroupBookingRoster",
            100,
            5,
            1.45,
            93.6,
            "GroupBookingRoster_FounderPitch_dietary_flag_sync_Evt099"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_invoice_split_100",
            "invoice_split_volunteerdrive",
            "WS_FANOUT_SHARD_GROUPBOOKINGROSTER",
            "DataScienceClub_GroupBookingRoster",
            129,
            1,
            1.6,
            90.2,
            "GroupBookingRoster_VolunteerDrive_invoice_split_Evt100"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_team_lead_payer_101",
            "team_lead_payer_cluborientation",
            "BATCH_ASYNC_JOB_GROUPBOOKINGROSTER",
            "AthleticsCouncil_GroupBookingRoster",
            188,
            2,
            1.75,
            86.4,
            "GroupBookingRoster_ClubOrientation_team_lead_payer_Evt101"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_delegate_email_val_102",
            "delegate_email_val_certificationexam",
            "SANDBOX_WEBHOOK_GROUPBOOKINGROSTER",
            "FinTechForum_GroupBookingRoster",
            252,
            3,
            1.9,
            89.6,
            "GroupBookingRoster_CertificationExam_delegate_email_val_Evt102"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_partial_cancel_ok_103",
            "partial_cancel_ok_techsymposium",
            "PDF_RENDER_POOL_GROUPBOOKINGROSTER",
            "EntrepreneurCell_GroupBookingRoster",
            316,
            4,
            2.05,
            84.6,
            "GroupBookingRoster_TechSymposium_partial_cancel_ok_Evt103"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_dietary_flag_sync_104",
            "dietary_flag_sync_culturalfest",
            "TX_PESSIMISTIC_GROUPBOOKINGROSTER",
            "RoboticsSociety_GroupBookingRoster",
            105,
            5,
            1.0,
            97.0,
            "GroupBookingRoster_CulturalFest_dietary_flag_sync_Evt104"
        ));
        entries.add(new GroupBookingRosterPolicyRule(
            "es_group_booking_roster_invoice_split_105",
            "invoice_split_sportsleague",
            "INDEX_COVERED_GROUPBOOKINGROSTER",
            "DataScienceClub_GroupBookingRoster",
            40,
            1,
            1.15,
            93.6,
            "GroupBookingRoster_SportsLeague_invoice_split_Evt105"
        ));
        return entries;
    }

    public double computeGroupBookingRosterTeamLeadPayerSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for GroupBookingRoster.team_lead_payer");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeGroupBookingRosterDelegateEmailValSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for GroupBookingRoster.delegate_email_val");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeGroupBookingRosterPartialCancelOkSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for GroupBookingRoster.partial_cancel_ok");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeGroupBookingRosterDietaryFlagSyncSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for GroupBookingRoster.dietary_flag_sync");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeGroupBookingRosterInvoiceSplitSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for GroupBookingRoster.invoice_split");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
