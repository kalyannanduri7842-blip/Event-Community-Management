package com.eventsphere.domain.memberexperience;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class SavedEventAlertsDomainService {

    public record SavedEventAlertsPolicyRule(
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

    public record SavedEventAlertsAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<SavedEventAlertsPolicyRule> violations
    ) {}

    private final Map<String, SavedEventAlertsPolicyRule> policyCatalog = new LinkedHashMap<>();

    public SavedEventAlertsDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<SavedEventAlertsPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public SavedEventAlertsAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<SavedEventAlertsPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new SavedEventAlertsAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<SavedEventAlertsPolicyRule> loadStageAlphaPolicies() {
        List<SavedEventAlertsPolicyRule> entries = new ArrayList<>(22);
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_low_ticket_nudge_001",
            "low_ticket_nudge_techsymposium",
            "INDEX_COVERED_SAVEDEVENTALERTS",
            "RoboticsSociety_SavedEventAlerts",
            44,
            2,
            1.15,
            96.0,
            "SavedEventAlerts_TechSymposium_low_ticket_nudge_Evt001"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_deadline_24h_ping_002",
            "deadline_24h_ping_culturalfest",
            "WS_FANOUT_SHARD_SAVEDEVENTALERTS",
            "DataScienceClub_SavedEventAlerts",
            73,
            3,
            1.3,
            92.6,
            "SavedEventAlerts_CulturalFest_deadline_24h_ping_Evt002"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_price_drop_alert_003",
            "price_drop_alert_sportsleague",
            "BATCH_ASYNC_JOB_SAVEDEVENTALERTS",
            "AthleticsCouncil_SavedEventAlerts",
            132,
            4,
            1.45,
            88.8,
            "SavedEventAlerts_SportsLeague_price_drop_alert_Evt003"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_friend_joined_tag_004",
            "friend_joined_tag_researchcolloquium",
            "SANDBOX_WEBHOOK_SAVEDEVENTALERTS",
            "FinTechForum_SavedEventAlerts",
            196,
            5,
            1.6,
            84.8,
            "SavedEventAlerts_ResearchColloquium_friend_joined_tag_Evt004"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_calendar_ics_sync_005",
            "calendar_ics_sync_opensourceday",
            "PDF_RENDER_POOL_SAVEDEVENTALERTS",
            "EntrepreneurCell_SavedEventAlerts",
            260,
            1,
            1.75,
            79.8,
            "SavedEventAlerts_OpenSourceDay_calendar_ics_sync_Evt005"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_low_ticket_nudge_006",
            "low_ticket_nudge_keynoteplenary",
            "TX_PESSIMISTIC_SAVEDEVENTALERTS",
            "RoboticsSociety_SavedEventAlerts",
            49,
            2,
            1.9,
            97.0,
            "SavedEventAlerts_KeynotePlenary_low_ticket_nudge_Evt006"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_deadline_24h_ping_007",
            "deadline_24h_ping_paneldebate",
            "INDEX_COVERED_SAVEDEVENTALERTS",
            "DataScienceClub_SavedEventAlerts",
            68,
            3,
            2.05,
            96.0,
            "SavedEventAlerts_PanelDebate_deadline_24h_ping_Evt007"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_price_drop_alert_008",
            "price_drop_alert_campushackathon",
            "WS_FANOUT_SHARD_SAVEDEVENTALERTS",
            "AthleticsCouncil_SavedEventAlerts",
            97,
            4,
            1.0,
            92.6,
            "SavedEventAlerts_CampusHackathon_price_drop_alert_Evt008"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_friend_joined_tag_009",
            "friend_joined_tag_workshoplab",
            "BATCH_ASYNC_JOB_SAVEDEVENTALERTS",
            "FinTechForum_SavedEventAlerts",
            156,
            5,
            1.15,
            88.8,
            "SavedEventAlerts_WorkshopLab_friend_joined_tag_Evt009"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_calendar_ics_sync_010",
            "calendar_ics_sync_careerexpo",
            "SANDBOX_WEBHOOK_SAVEDEVENTALERTS",
            "EntrepreneurCell_SavedEventAlerts",
            220,
            1,
            1.3,
            84.8,
            "SavedEventAlerts_CareerExpo_calendar_ics_sync_Evt010"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_low_ticket_nudge_011",
            "low_ticket_nudge_alumnisummit",
            "PDF_RENDER_POOL_SAVEDEVENTALERTS",
            "RoboticsSociety_SavedEventAlerts",
            284,
            2,
            1.45,
            79.8,
            "SavedEventAlerts_AlumniSummit_low_ticket_nudge_Evt011"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_deadline_24h_ping_012",
            "deadline_24h_ping_founderpitch",
            "TX_PESSIMISTIC_SAVEDEVENTALERTS",
            "DataScienceClub_SavedEventAlerts",
            73,
            3,
            1.6,
            97.0,
            "SavedEventAlerts_FounderPitch_deadline_24h_ping_Evt012"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_price_drop_alert_013",
            "price_drop_alert_volunteerdrive",
            "INDEX_COVERED_SAVEDEVENTALERTS",
            "AthleticsCouncil_SavedEventAlerts",
            92,
            4,
            1.75,
            96.0,
            "SavedEventAlerts_VolunteerDrive_price_drop_alert_Evt013"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_friend_joined_tag_014",
            "friend_joined_tag_cluborientation",
            "WS_FANOUT_SHARD_SAVEDEVENTALERTS",
            "FinTechForum_SavedEventAlerts",
            121,
            5,
            1.9,
            92.6,
            "SavedEventAlerts_ClubOrientation_friend_joined_tag_Evt014"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_calendar_ics_sync_015",
            "calendar_ics_sync_certificationexam",
            "BATCH_ASYNC_JOB_SAVEDEVENTALERTS",
            "EntrepreneurCell_SavedEventAlerts",
            180,
            1,
            2.05,
            88.8,
            "SavedEventAlerts_CertificationExam_calendar_ics_sync_Evt015"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_low_ticket_nudge_016",
            "low_ticket_nudge_techsymposium",
            "SANDBOX_WEBHOOK_SAVEDEVENTALERTS",
            "RoboticsSociety_SavedEventAlerts",
            244,
            2,
            1.0,
            84.8,
            "SavedEventAlerts_TechSymposium_low_ticket_nudge_Evt016"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_deadline_24h_ping_017",
            "deadline_24h_ping_culturalfest",
            "PDF_RENDER_POOL_SAVEDEVENTALERTS",
            "DataScienceClub_SavedEventAlerts",
            308,
            3,
            1.15,
            79.8,
            "SavedEventAlerts_CulturalFest_deadline_24h_ping_Evt017"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_price_drop_alert_018",
            "price_drop_alert_sportsleague",
            "TX_PESSIMISTIC_SAVEDEVENTALERTS",
            "AthleticsCouncil_SavedEventAlerts",
            97,
            4,
            1.3,
            97.0,
            "SavedEventAlerts_SportsLeague_price_drop_alert_Evt018"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_friend_joined_tag_019",
            "friend_joined_tag_researchcolloquium",
            "INDEX_COVERED_SAVEDEVENTALERTS",
            "FinTechForum_SavedEventAlerts",
            116,
            5,
            1.45,
            96.0,
            "SavedEventAlerts_ResearchColloquium_friend_joined_tag_Evt019"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_calendar_ics_sync_020",
            "calendar_ics_sync_opensourceday",
            "WS_FANOUT_SHARD_SAVEDEVENTALERTS",
            "EntrepreneurCell_SavedEventAlerts",
            145,
            1,
            1.6,
            92.6,
            "SavedEventAlerts_OpenSourceDay_calendar_ics_sync_Evt020"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_low_ticket_nudge_021",
            "low_ticket_nudge_keynoteplenary",
            "BATCH_ASYNC_JOB_SAVEDEVENTALERTS",
            "RoboticsSociety_SavedEventAlerts",
            120,
            2,
            1.75,
            88.8,
            "SavedEventAlerts_KeynotePlenary_low_ticket_nudge_Evt021"
        ));
        return entries;
    }

    private static List<SavedEventAlertsPolicyRule> loadStageBetaPolicies() {
        List<SavedEventAlertsPolicyRule> entries = new ArrayList<>(22);
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_deadline_24h_ping_022",
            "deadline_24h_ping_researchcolloquium",
            "PDF_RENDER_POOL_SAVEDEVENTALERTS",
            "DesignCollective_SavedEventAlerts",
            244,
            3,
            1.9,
            81.0,
            "SavedEventAlerts_ResearchColloquium_deadline_24h_ping_Evt022"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_price_drop_alert_023",
            "price_drop_alert_opensourceday",
            "TX_PESSIMISTIC_SAVEDEVENTALERTS",
            "CloudNativeChapter_SavedEventAlerts",
            33,
            4,
            2.05,
            93.5,
            "SavedEventAlerts_OpenSourceDay_price_drop_alert_Evt023"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_friend_joined_tag_024",
            "friend_joined_tag_keynoteplenary",
            "INDEX_COVERED_SAVEDEVENTALERTS",
            "EngineeringGuild_SavedEventAlerts",
            52,
            5,
            1.0,
            97.0,
            "SavedEventAlerts_KeynotePlenary_friend_joined_tag_Evt024"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_calendar_ics_sync_025",
            "calendar_ics_sync_paneldebate",
            "WS_FANOUT_SHARD_SAVEDEVENTALERTS",
            "CyberDefenseLab_SavedEventAlerts",
            81,
            1,
            1.15,
            93.8,
            "SavedEventAlerts_PanelDebate_calendar_ics_sync_Evt025"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_low_ticket_nudge_026",
            "low_ticket_nudge_campushackathon",
            "BATCH_ASYNC_JOB_SAVEDEVENTALERTS",
            "DebateUnion_SavedEventAlerts",
            140,
            2,
            1.3,
            90.0,
            "SavedEventAlerts_CampusHackathon_low_ticket_nudge_Evt026"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_deadline_24h_ping_027",
            "deadline_24h_ping_workshoplab",
            "SANDBOX_WEBHOOK_SAVEDEVENTALERTS",
            "DesignCollective_SavedEventAlerts",
            204,
            3,
            1.45,
            86.0,
            "SavedEventAlerts_WorkshopLab_deadline_24h_ping_Evt027"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_price_drop_alert_028",
            "price_drop_alert_careerexpo",
            "PDF_RENDER_POOL_SAVEDEVENTALERTS",
            "CloudNativeChapter_SavedEventAlerts",
            268,
            4,
            1.6,
            81.0,
            "SavedEventAlerts_CareerExpo_price_drop_alert_Evt028"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_friend_joined_tag_029",
            "friend_joined_tag_alumnisummit",
            "TX_PESSIMISTIC_SAVEDEVENTALERTS",
            "EngineeringGuild_SavedEventAlerts",
            57,
            5,
            1.75,
            93.5,
            "SavedEventAlerts_AlumniSummit_friend_joined_tag_Evt029"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_calendar_ics_sync_030",
            "calendar_ics_sync_founderpitch",
            "INDEX_COVERED_SAVEDEVENTALERTS",
            "CyberDefenseLab_SavedEventAlerts",
            76,
            1,
            1.9,
            97.0,
            "SavedEventAlerts_FounderPitch_calendar_ics_sync_Evt030"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_low_ticket_nudge_031",
            "low_ticket_nudge_volunteerdrive",
            "WS_FANOUT_SHARD_SAVEDEVENTALERTS",
            "DebateUnion_SavedEventAlerts",
            105,
            2,
            2.05,
            93.8,
            "SavedEventAlerts_VolunteerDrive_low_ticket_nudge_Evt031"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_deadline_24h_ping_032",
            "deadline_24h_ping_cluborientation",
            "BATCH_ASYNC_JOB_SAVEDEVENTALERTS",
            "DesignCollective_SavedEventAlerts",
            164,
            3,
            1.0,
            90.0,
            "SavedEventAlerts_ClubOrientation_deadline_24h_ping_Evt032"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_price_drop_alert_033",
            "price_drop_alert_certificationexam",
            "SANDBOX_WEBHOOK_SAVEDEVENTALERTS",
            "CloudNativeChapter_SavedEventAlerts",
            228,
            4,
            1.15,
            86.0,
            "SavedEventAlerts_CertificationExam_price_drop_alert_Evt033"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_friend_joined_tag_034",
            "friend_joined_tag_techsymposium",
            "PDF_RENDER_POOL_SAVEDEVENTALERTS",
            "EngineeringGuild_SavedEventAlerts",
            292,
            5,
            1.3,
            81.0,
            "SavedEventAlerts_TechSymposium_friend_joined_tag_Evt034"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_calendar_ics_sync_035",
            "calendar_ics_sync_culturalfest",
            "TX_PESSIMISTIC_SAVEDEVENTALERTS",
            "CyberDefenseLab_SavedEventAlerts",
            81,
            1,
            1.45,
            93.5,
            "SavedEventAlerts_CulturalFest_calendar_ics_sync_Evt035"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_low_ticket_nudge_036",
            "low_ticket_nudge_sportsleague",
            "INDEX_COVERED_SAVEDEVENTALERTS",
            "DebateUnion_SavedEventAlerts",
            100,
            2,
            1.6,
            97.0,
            "SavedEventAlerts_SportsLeague_low_ticket_nudge_Evt036"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_deadline_24h_ping_037",
            "deadline_24h_ping_researchcolloquium",
            "WS_FANOUT_SHARD_SAVEDEVENTALERTS",
            "DesignCollective_SavedEventAlerts",
            129,
            3,
            1.75,
            93.8,
            "SavedEventAlerts_ResearchColloquium_deadline_24h_ping_Evt037"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_price_drop_alert_038",
            "price_drop_alert_opensourceday",
            "BATCH_ASYNC_JOB_SAVEDEVENTALERTS",
            "CloudNativeChapter_SavedEventAlerts",
            188,
            4,
            1.9,
            90.0,
            "SavedEventAlerts_OpenSourceDay_price_drop_alert_Evt038"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_friend_joined_tag_039",
            "friend_joined_tag_keynoteplenary",
            "SANDBOX_WEBHOOK_SAVEDEVENTALERTS",
            "EngineeringGuild_SavedEventAlerts",
            252,
            5,
            2.05,
            86.0,
            "SavedEventAlerts_KeynotePlenary_friend_joined_tag_Evt039"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_calendar_ics_sync_040",
            "calendar_ics_sync_paneldebate",
            "PDF_RENDER_POOL_SAVEDEVENTALERTS",
            "CyberDefenseLab_SavedEventAlerts",
            316,
            1,
            1.0,
            81.0,
            "SavedEventAlerts_PanelDebate_calendar_ics_sync_Evt040"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_low_ticket_nudge_041",
            "low_ticket_nudge_campushackathon",
            "TX_PESSIMISTIC_SAVEDEVENTALERTS",
            "DebateUnion_SavedEventAlerts",
            105,
            2,
            1.15,
            93.5,
            "SavedEventAlerts_CampusHackathon_low_ticket_nudge_Evt041"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_deadline_24h_ping_042",
            "deadline_24h_ping_workshoplab",
            "INDEX_COVERED_SAVEDEVENTALERTS",
            "DesignCollective_SavedEventAlerts",
            40,
            3,
            1.3,
            97.0,
            "SavedEventAlerts_WorkshopLab_deadline_24h_ping_Evt042"
        ));
        return entries;
    }

    private static List<SavedEventAlertsPolicyRule> loadStageGammaPolicies() {
        List<SavedEventAlertsPolicyRule> entries = new ArrayList<>(22);
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_price_drop_alert_043",
            "price_drop_alert_paneldebate",
            "BATCH_ASYNC_JOB_SAVEDEVENTALERTS",
            "FinTechForum_SavedEventAlerts",
            124,
            4,
            1.45,
            91.2,
            "SavedEventAlerts_PanelDebate_price_drop_alert_Evt043"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_friend_joined_tag_044",
            "friend_joined_tag_campushackathon",
            "SANDBOX_WEBHOOK_SAVEDEVENTALERTS",
            "EntrepreneurCell_SavedEventAlerts",
            188,
            5,
            1.6,
            87.2,
            "SavedEventAlerts_CampusHackathon_friend_joined_tag_Evt044"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_calendar_ics_sync_045",
            "calendar_ics_sync_workshoplab",
            "PDF_RENDER_POOL_SAVEDEVENTALERTS",
            "RoboticsSociety_SavedEventAlerts",
            252,
            1,
            1.75,
            82.2,
            "SavedEventAlerts_WorkshopLab_calendar_ics_sync_Evt045"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_low_ticket_nudge_046",
            "low_ticket_nudge_careerexpo",
            "TX_PESSIMISTIC_SAVEDEVENTALERTS",
            "DataScienceClub_SavedEventAlerts",
            41,
            2,
            1.9,
            94.7,
            "SavedEventAlerts_CareerExpo_low_ticket_nudge_Evt046"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_deadline_24h_ping_047",
            "deadline_24h_ping_alumnisummit",
            "INDEX_COVERED_SAVEDEVENTALERTS",
            "AthleticsCouncil_SavedEventAlerts",
            60,
            3,
            2.05,
            91.2,
            "SavedEventAlerts_AlumniSummit_deadline_24h_ping_Evt047"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_price_drop_alert_048",
            "price_drop_alert_founderpitch",
            "WS_FANOUT_SHARD_SAVEDEVENTALERTS",
            "FinTechForum_SavedEventAlerts",
            89,
            4,
            1.0,
            95.0,
            "SavedEventAlerts_FounderPitch_price_drop_alert_Evt048"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_friend_joined_tag_049",
            "friend_joined_tag_volunteerdrive",
            "BATCH_ASYNC_JOB_SAVEDEVENTALERTS",
            "EntrepreneurCell_SavedEventAlerts",
            148,
            5,
            1.15,
            91.2,
            "SavedEventAlerts_VolunteerDrive_friend_joined_tag_Evt049"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_calendar_ics_sync_050",
            "calendar_ics_sync_cluborientation",
            "SANDBOX_WEBHOOK_SAVEDEVENTALERTS",
            "RoboticsSociety_SavedEventAlerts",
            212,
            1,
            1.3,
            87.2,
            "SavedEventAlerts_ClubOrientation_calendar_ics_sync_Evt050"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_low_ticket_nudge_051",
            "low_ticket_nudge_certificationexam",
            "PDF_RENDER_POOL_SAVEDEVENTALERTS",
            "DataScienceClub_SavedEventAlerts",
            276,
            2,
            1.45,
            82.2,
            "SavedEventAlerts_CertificationExam_low_ticket_nudge_Evt051"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_deadline_24h_ping_052",
            "deadline_24h_ping_techsymposium",
            "TX_PESSIMISTIC_SAVEDEVENTALERTS",
            "AthleticsCouncil_SavedEventAlerts",
            65,
            3,
            1.6,
            94.7,
            "SavedEventAlerts_TechSymposium_deadline_24h_ping_Evt052"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_price_drop_alert_053",
            "price_drop_alert_culturalfest",
            "INDEX_COVERED_SAVEDEVENTALERTS",
            "FinTechForum_SavedEventAlerts",
            84,
            4,
            1.75,
            91.2,
            "SavedEventAlerts_CulturalFest_price_drop_alert_Evt053"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_friend_joined_tag_054",
            "friend_joined_tag_sportsleague",
            "WS_FANOUT_SHARD_SAVEDEVENTALERTS",
            "EntrepreneurCell_SavedEventAlerts",
            113,
            5,
            1.9,
            95.0,
            "SavedEventAlerts_SportsLeague_friend_joined_tag_Evt054"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_calendar_ics_sync_055",
            "calendar_ics_sync_researchcolloquium",
            "BATCH_ASYNC_JOB_SAVEDEVENTALERTS",
            "RoboticsSociety_SavedEventAlerts",
            172,
            1,
            2.05,
            91.2,
            "SavedEventAlerts_ResearchColloquium_calendar_ics_sync_Evt055"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_low_ticket_nudge_056",
            "low_ticket_nudge_opensourceday",
            "SANDBOX_WEBHOOK_SAVEDEVENTALERTS",
            "DataScienceClub_SavedEventAlerts",
            236,
            2,
            1.0,
            87.2,
            "SavedEventAlerts_OpenSourceDay_low_ticket_nudge_Evt056"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_deadline_24h_ping_057",
            "deadline_24h_ping_keynoteplenary",
            "PDF_RENDER_POOL_SAVEDEVENTALERTS",
            "AthleticsCouncil_SavedEventAlerts",
            300,
            3,
            1.15,
            82.2,
            "SavedEventAlerts_KeynotePlenary_deadline_24h_ping_Evt057"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_price_drop_alert_058",
            "price_drop_alert_paneldebate",
            "TX_PESSIMISTIC_SAVEDEVENTALERTS",
            "FinTechForum_SavedEventAlerts",
            89,
            4,
            1.3,
            94.7,
            "SavedEventAlerts_PanelDebate_price_drop_alert_Evt058"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_friend_joined_tag_059",
            "friend_joined_tag_campushackathon",
            "INDEX_COVERED_SAVEDEVENTALERTS",
            "EntrepreneurCell_SavedEventAlerts",
            108,
            5,
            1.45,
            91.2,
            "SavedEventAlerts_CampusHackathon_friend_joined_tag_Evt059"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_calendar_ics_sync_060",
            "calendar_ics_sync_workshoplab",
            "WS_FANOUT_SHARD_SAVEDEVENTALERTS",
            "RoboticsSociety_SavedEventAlerts",
            137,
            1,
            1.6,
            95.0,
            "SavedEventAlerts_WorkshopLab_calendar_ics_sync_Evt060"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_low_ticket_nudge_061",
            "low_ticket_nudge_careerexpo",
            "BATCH_ASYNC_JOB_SAVEDEVENTALERTS",
            "DataScienceClub_SavedEventAlerts",
            196,
            2,
            1.75,
            91.2,
            "SavedEventAlerts_CareerExpo_low_ticket_nudge_Evt061"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_deadline_24h_ping_062",
            "deadline_24h_ping_alumnisummit",
            "SANDBOX_WEBHOOK_SAVEDEVENTALERTS",
            "AthleticsCouncil_SavedEventAlerts",
            260,
            3,
            1.9,
            87.2,
            "SavedEventAlerts_AlumniSummit_deadline_24h_ping_Evt062"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_price_drop_alert_063",
            "price_drop_alert_founderpitch",
            "PDF_RENDER_POOL_SAVEDEVENTALERTS",
            "FinTechForum_SavedEventAlerts",
            240,
            4,
            2.05,
            82.2,
            "SavedEventAlerts_FounderPitch_price_drop_alert_Evt063"
        ));
        return entries;
    }

    private static List<SavedEventAlertsPolicyRule> loadStageDeltaPolicies() {
        List<SavedEventAlertsPolicyRule> entries = new ArrayList<>(22);
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_friend_joined_tag_064",
            "friend_joined_tag_careerexpo",
            "INDEX_COVERED_SAVEDEVENTALERTS",
            "CyberDefenseLab_SavedEventAlerts",
            44,
            5,
            1.0,
            92.4,
            "SavedEventAlerts_CareerExpo_friend_joined_tag_Evt064"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_calendar_ics_sync_065",
            "calendar_ics_sync_alumnisummit",
            "WS_FANOUT_SHARD_SAVEDEVENTALERTS",
            "DebateUnion_SavedEventAlerts",
            73,
            1,
            1.15,
            89.0,
            "SavedEventAlerts_AlumniSummit_calendar_ics_sync_Evt065"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_low_ticket_nudge_066",
            "low_ticket_nudge_founderpitch",
            "BATCH_ASYNC_JOB_SAVEDEVENTALERTS",
            "DesignCollective_SavedEventAlerts",
            132,
            2,
            1.3,
            92.4,
            "SavedEventAlerts_FounderPitch_low_ticket_nudge_Evt066"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_deadline_24h_ping_067",
            "deadline_24h_ping_volunteerdrive",
            "SANDBOX_WEBHOOK_SAVEDEVENTALERTS",
            "CloudNativeChapter_SavedEventAlerts",
            196,
            3,
            1.45,
            88.4,
            "SavedEventAlerts_VolunteerDrive_deadline_24h_ping_Evt067"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_price_drop_alert_068",
            "price_drop_alert_cluborientation",
            "PDF_RENDER_POOL_SAVEDEVENTALERTS",
            "EngineeringGuild_SavedEventAlerts",
            260,
            4,
            1.6,
            83.4,
            "SavedEventAlerts_ClubOrientation_price_drop_alert_Evt068"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_friend_joined_tag_069",
            "friend_joined_tag_certificationexam",
            "TX_PESSIMISTIC_SAVEDEVENTALERTS",
            "CyberDefenseLab_SavedEventAlerts",
            49,
            5,
            1.75,
            95.9,
            "SavedEventAlerts_CertificationExam_friend_joined_tag_Evt069"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_calendar_ics_sync_070",
            "calendar_ics_sync_techsymposium",
            "INDEX_COVERED_SAVEDEVENTALERTS",
            "DebateUnion_SavedEventAlerts",
            68,
            1,
            1.9,
            92.4,
            "SavedEventAlerts_TechSymposium_calendar_ics_sync_Evt070"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_low_ticket_nudge_071",
            "low_ticket_nudge_culturalfest",
            "WS_FANOUT_SHARD_SAVEDEVENTALERTS",
            "DesignCollective_SavedEventAlerts",
            97,
            2,
            2.05,
            89.0,
            "SavedEventAlerts_CulturalFest_low_ticket_nudge_Evt071"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_deadline_24h_ping_072",
            "deadline_24h_ping_sportsleague",
            "BATCH_ASYNC_JOB_SAVEDEVENTALERTS",
            "CloudNativeChapter_SavedEventAlerts",
            156,
            3,
            1.0,
            92.4,
            "SavedEventAlerts_SportsLeague_deadline_24h_ping_Evt072"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_price_drop_alert_073",
            "price_drop_alert_researchcolloquium",
            "SANDBOX_WEBHOOK_SAVEDEVENTALERTS",
            "EngineeringGuild_SavedEventAlerts",
            220,
            4,
            1.15,
            88.4,
            "SavedEventAlerts_ResearchColloquium_price_drop_alert_Evt073"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_friend_joined_tag_074",
            "friend_joined_tag_opensourceday",
            "PDF_RENDER_POOL_SAVEDEVENTALERTS",
            "CyberDefenseLab_SavedEventAlerts",
            284,
            5,
            1.3,
            83.4,
            "SavedEventAlerts_OpenSourceDay_friend_joined_tag_Evt074"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_calendar_ics_sync_075",
            "calendar_ics_sync_keynoteplenary",
            "TX_PESSIMISTIC_SAVEDEVENTALERTS",
            "DebateUnion_SavedEventAlerts",
            73,
            1,
            1.45,
            95.9,
            "SavedEventAlerts_KeynotePlenary_calendar_ics_sync_Evt075"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_low_ticket_nudge_076",
            "low_ticket_nudge_paneldebate",
            "INDEX_COVERED_SAVEDEVENTALERTS",
            "DesignCollective_SavedEventAlerts",
            92,
            2,
            1.6,
            92.4,
            "SavedEventAlerts_PanelDebate_low_ticket_nudge_Evt076"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_deadline_24h_ping_077",
            "deadline_24h_ping_campushackathon",
            "WS_FANOUT_SHARD_SAVEDEVENTALERTS",
            "CloudNativeChapter_SavedEventAlerts",
            121,
            3,
            1.75,
            89.0,
            "SavedEventAlerts_CampusHackathon_deadline_24h_ping_Evt077"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_price_drop_alert_078",
            "price_drop_alert_workshoplab",
            "BATCH_ASYNC_JOB_SAVEDEVENTALERTS",
            "EngineeringGuild_SavedEventAlerts",
            180,
            4,
            1.9,
            92.4,
            "SavedEventAlerts_WorkshopLab_price_drop_alert_Evt078"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_friend_joined_tag_079",
            "friend_joined_tag_careerexpo",
            "SANDBOX_WEBHOOK_SAVEDEVENTALERTS",
            "CyberDefenseLab_SavedEventAlerts",
            244,
            5,
            2.05,
            88.4,
            "SavedEventAlerts_CareerExpo_friend_joined_tag_Evt079"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_calendar_ics_sync_080",
            "calendar_ics_sync_alumnisummit",
            "PDF_RENDER_POOL_SAVEDEVENTALERTS",
            "DebateUnion_SavedEventAlerts",
            308,
            1,
            1.0,
            83.4,
            "SavedEventAlerts_AlumniSummit_calendar_ics_sync_Evt080"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_low_ticket_nudge_081",
            "low_ticket_nudge_founderpitch",
            "TX_PESSIMISTIC_SAVEDEVENTALERTS",
            "DesignCollective_SavedEventAlerts",
            97,
            2,
            1.15,
            95.9,
            "SavedEventAlerts_FounderPitch_low_ticket_nudge_Evt081"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_deadline_24h_ping_082",
            "deadline_24h_ping_volunteerdrive",
            "INDEX_COVERED_SAVEDEVENTALERTS",
            "CloudNativeChapter_SavedEventAlerts",
            116,
            3,
            1.3,
            92.4,
            "SavedEventAlerts_VolunteerDrive_deadline_24h_ping_Evt082"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_price_drop_alert_083",
            "price_drop_alert_cluborientation",
            "WS_FANOUT_SHARD_SAVEDEVENTALERTS",
            "EngineeringGuild_SavedEventAlerts",
            145,
            4,
            1.45,
            89.0,
            "SavedEventAlerts_ClubOrientation_price_drop_alert_Evt083"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_friend_joined_tag_084",
            "friend_joined_tag_certificationexam",
            "BATCH_ASYNC_JOB_SAVEDEVENTALERTS",
            "CyberDefenseLab_SavedEventAlerts",
            120,
            5,
            1.6,
            92.4,
            "SavedEventAlerts_CertificationExam_friend_joined_tag_Evt084"
        ));
        return entries;
    }

    private static List<SavedEventAlertsPolicyRule> loadStageEpsilonPolicies() {
        List<SavedEventAlertsPolicyRule> entries = new ArrayList<>(22);
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_calendar_ics_sync_085",
            "calendar_ics_sync_volunteerdrive",
            "PDF_RENDER_POOL_SAVEDEVENTALERTS",
            "DataScienceClub_SavedEventAlerts",
            244,
            1,
            1.75,
            84.6,
            "SavedEventAlerts_VolunteerDrive_calendar_ics_sync_Evt085"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_low_ticket_nudge_086",
            "low_ticket_nudge_cluborientation",
            "TX_PESSIMISTIC_SAVEDEVENTALERTS",
            "AthleticsCouncil_SavedEventAlerts",
            33,
            2,
            1.9,
            97.0,
            "SavedEventAlerts_ClubOrientation_low_ticket_nudge_Evt086"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_deadline_24h_ping_087",
            "deadline_24h_ping_certificationexam",
            "INDEX_COVERED_SAVEDEVENTALERTS",
            "FinTechForum_SavedEventAlerts",
            52,
            3,
            2.05,
            93.6,
            "SavedEventAlerts_CertificationExam_deadline_24h_ping_Evt087"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_price_drop_alert_088",
            "price_drop_alert_techsymposium",
            "WS_FANOUT_SHARD_SAVEDEVENTALERTS",
            "EntrepreneurCell_SavedEventAlerts",
            81,
            4,
            1.0,
            90.2,
            "SavedEventAlerts_TechSymposium_price_drop_alert_Evt088"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_friend_joined_tag_089",
            "friend_joined_tag_culturalfest",
            "BATCH_ASYNC_JOB_SAVEDEVENTALERTS",
            "RoboticsSociety_SavedEventAlerts",
            140,
            5,
            1.15,
            86.4,
            "SavedEventAlerts_CulturalFest_friend_joined_tag_Evt089"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_calendar_ics_sync_090",
            "calendar_ics_sync_sportsleague",
            "SANDBOX_WEBHOOK_SAVEDEVENTALERTS",
            "DataScienceClub_SavedEventAlerts",
            204,
            1,
            1.3,
            89.6,
            "SavedEventAlerts_SportsLeague_calendar_ics_sync_Evt090"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_low_ticket_nudge_091",
            "low_ticket_nudge_researchcolloquium",
            "PDF_RENDER_POOL_SAVEDEVENTALERTS",
            "AthleticsCouncil_SavedEventAlerts",
            268,
            2,
            1.45,
            84.6,
            "SavedEventAlerts_ResearchColloquium_low_ticket_nudge_Evt091"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_deadline_24h_ping_092",
            "deadline_24h_ping_opensourceday",
            "TX_PESSIMISTIC_SAVEDEVENTALERTS",
            "FinTechForum_SavedEventAlerts",
            57,
            3,
            1.6,
            97.0,
            "SavedEventAlerts_OpenSourceDay_deadline_24h_ping_Evt092"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_price_drop_alert_093",
            "price_drop_alert_keynoteplenary",
            "INDEX_COVERED_SAVEDEVENTALERTS",
            "EntrepreneurCell_SavedEventAlerts",
            76,
            4,
            1.75,
            93.6,
            "SavedEventAlerts_KeynotePlenary_price_drop_alert_Evt093"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_friend_joined_tag_094",
            "friend_joined_tag_paneldebate",
            "WS_FANOUT_SHARD_SAVEDEVENTALERTS",
            "RoboticsSociety_SavedEventAlerts",
            105,
            5,
            1.9,
            90.2,
            "SavedEventAlerts_PanelDebate_friend_joined_tag_Evt094"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_calendar_ics_sync_095",
            "calendar_ics_sync_campushackathon",
            "BATCH_ASYNC_JOB_SAVEDEVENTALERTS",
            "DataScienceClub_SavedEventAlerts",
            164,
            1,
            2.05,
            86.4,
            "SavedEventAlerts_CampusHackathon_calendar_ics_sync_Evt095"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_low_ticket_nudge_096",
            "low_ticket_nudge_workshoplab",
            "SANDBOX_WEBHOOK_SAVEDEVENTALERTS",
            "AthleticsCouncil_SavedEventAlerts",
            228,
            2,
            1.0,
            89.6,
            "SavedEventAlerts_WorkshopLab_low_ticket_nudge_Evt096"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_deadline_24h_ping_097",
            "deadline_24h_ping_careerexpo",
            "PDF_RENDER_POOL_SAVEDEVENTALERTS",
            "FinTechForum_SavedEventAlerts",
            292,
            3,
            1.15,
            84.6,
            "SavedEventAlerts_CareerExpo_deadline_24h_ping_Evt097"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_price_drop_alert_098",
            "price_drop_alert_alumnisummit",
            "TX_PESSIMISTIC_SAVEDEVENTALERTS",
            "EntrepreneurCell_SavedEventAlerts",
            81,
            4,
            1.3,
            97.0,
            "SavedEventAlerts_AlumniSummit_price_drop_alert_Evt098"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_friend_joined_tag_099",
            "friend_joined_tag_founderpitch",
            "INDEX_COVERED_SAVEDEVENTALERTS",
            "RoboticsSociety_SavedEventAlerts",
            100,
            5,
            1.45,
            93.6,
            "SavedEventAlerts_FounderPitch_friend_joined_tag_Evt099"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_calendar_ics_sync_100",
            "calendar_ics_sync_volunteerdrive",
            "WS_FANOUT_SHARD_SAVEDEVENTALERTS",
            "DataScienceClub_SavedEventAlerts",
            129,
            1,
            1.6,
            90.2,
            "SavedEventAlerts_VolunteerDrive_calendar_ics_sync_Evt100"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_low_ticket_nudge_101",
            "low_ticket_nudge_cluborientation",
            "BATCH_ASYNC_JOB_SAVEDEVENTALERTS",
            "AthleticsCouncil_SavedEventAlerts",
            188,
            2,
            1.75,
            86.4,
            "SavedEventAlerts_ClubOrientation_low_ticket_nudge_Evt101"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_deadline_24h_ping_102",
            "deadline_24h_ping_certificationexam",
            "SANDBOX_WEBHOOK_SAVEDEVENTALERTS",
            "FinTechForum_SavedEventAlerts",
            252,
            3,
            1.9,
            89.6,
            "SavedEventAlerts_CertificationExam_deadline_24h_ping_Evt102"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_price_drop_alert_103",
            "price_drop_alert_techsymposium",
            "PDF_RENDER_POOL_SAVEDEVENTALERTS",
            "EntrepreneurCell_SavedEventAlerts",
            316,
            4,
            2.05,
            84.6,
            "SavedEventAlerts_TechSymposium_price_drop_alert_Evt103"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_friend_joined_tag_104",
            "friend_joined_tag_culturalfest",
            "TX_PESSIMISTIC_SAVEDEVENTALERTS",
            "RoboticsSociety_SavedEventAlerts",
            105,
            5,
            1.0,
            97.0,
            "SavedEventAlerts_CulturalFest_friend_joined_tag_Evt104"
        ));
        entries.add(new SavedEventAlertsPolicyRule(
            "es_saved_event_alerts_calendar_ics_sync_105",
            "calendar_ics_sync_sportsleague",
            "INDEX_COVERED_SAVEDEVENTALERTS",
            "DataScienceClub_SavedEventAlerts",
            40,
            1,
            1.15,
            93.6,
            "SavedEventAlerts_SportsLeague_calendar_ics_sync_Evt105"
        ));
        return entries;
    }

    public double computeSavedEventAlertsLowTicketNudgeSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SavedEventAlerts.low_ticket_nudge");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeSavedEventAlertsDeadline24hPingSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SavedEventAlerts.deadline_24h_ping");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeSavedEventAlertsPriceDropAlertSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SavedEventAlerts.price_drop_alert");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeSavedEventAlertsFriendJoinedTagSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SavedEventAlerts.friend_joined_tag");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeSavedEventAlertsCalendarIcsSyncSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SavedEventAlerts.calendar_ics_sync");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
