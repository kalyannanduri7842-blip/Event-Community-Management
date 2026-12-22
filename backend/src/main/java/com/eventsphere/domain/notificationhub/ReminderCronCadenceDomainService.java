package com.eventsphere.domain.notificationhub;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ReminderCronCadenceDomainService {

    public record ReminderCronCadencePolicyRule(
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

    public record ReminderCronCadenceAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<ReminderCronCadencePolicyRule> violations
    ) {}

    private final Map<String, ReminderCronCadencePolicyRule> policyCatalog = new LinkedHashMap<>();

    public ReminderCronCadenceDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<ReminderCronCadencePolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public ReminderCronCadenceAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<ReminderCronCadencePolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new ReminderCronCadenceAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<ReminderCronCadencePolicyRule> loadStageAlphaPolicies() {
        List<ReminderCronCadencePolicyRule> entries = new ArrayList<>(22);
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_24h_mail_001",
            "t_minus_24h_mail_techsymposium",
            "INDEX_COVERED_REMINDERCRONCADENCE",
            "RoboticsSociety_ReminderCronCadence",
            44,
            2,
            1.15,
            96.0,
            "ReminderCronCadence_TechSymposium_t_minus_24h_mail_Evt001"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_1h_push_002",
            "t_minus_1h_push_culturalfest",
            "WS_FANOUT_SHARD_REMINDERCRONCADENCE",
            "DataScienceClub_ReminderCronCadence",
            73,
            3,
            1.3,
            92.6,
            "ReminderCronCadence_CulturalFest_t_minus_1h_push_Evt002"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_gate_open_alert_003",
            "gate_open_alert_sportsleague",
            "BATCH_ASYNC_JOB_REMINDERCRONCADENCE",
            "AthleticsCouncil_ReminderCronCadence",
            132,
            4,
            1.45,
            88.8,
            "ReminderCronCadence_SportsLeague_gate_open_alert_Evt003"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_survey_post_2h_004",
            "survey_post_2h_researchcolloquium",
            "SANDBOX_WEBHOOK_REMINDERCRONCADENCE",
            "FinTechForum_ReminderCronCadence",
            196,
            5,
            1.6,
            84.8,
            "ReminderCronCadence_ResearchColloquium_survey_post_2h_Evt004"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_dedupe_sent_key_005",
            "dedupe_sent_key_opensourceday",
            "PDF_RENDER_POOL_REMINDERCRONCADENCE",
            "EntrepreneurCell_ReminderCronCadence",
            260,
            1,
            1.75,
            79.8,
            "ReminderCronCadence_OpenSourceDay_dedupe_sent_key_Evt005"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_24h_mail_006",
            "t_minus_24h_mail_keynoteplenary",
            "TX_PESSIMISTIC_REMINDERCRONCADENCE",
            "RoboticsSociety_ReminderCronCadence",
            49,
            2,
            1.9,
            97.0,
            "ReminderCronCadence_KeynotePlenary_t_minus_24h_mail_Evt006"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_1h_push_007",
            "t_minus_1h_push_paneldebate",
            "INDEX_COVERED_REMINDERCRONCADENCE",
            "DataScienceClub_ReminderCronCadence",
            68,
            3,
            2.05,
            96.0,
            "ReminderCronCadence_PanelDebate_t_minus_1h_push_Evt007"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_gate_open_alert_008",
            "gate_open_alert_campushackathon",
            "WS_FANOUT_SHARD_REMINDERCRONCADENCE",
            "AthleticsCouncil_ReminderCronCadence",
            97,
            4,
            1.0,
            92.6,
            "ReminderCronCadence_CampusHackathon_gate_open_alert_Evt008"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_survey_post_2h_009",
            "survey_post_2h_workshoplab",
            "BATCH_ASYNC_JOB_REMINDERCRONCADENCE",
            "FinTechForum_ReminderCronCadence",
            156,
            5,
            1.15,
            88.8,
            "ReminderCronCadence_WorkshopLab_survey_post_2h_Evt009"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_dedupe_sent_key_010",
            "dedupe_sent_key_careerexpo",
            "SANDBOX_WEBHOOK_REMINDERCRONCADENCE",
            "EntrepreneurCell_ReminderCronCadence",
            220,
            1,
            1.3,
            84.8,
            "ReminderCronCadence_CareerExpo_dedupe_sent_key_Evt010"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_24h_mail_011",
            "t_minus_24h_mail_alumnisummit",
            "PDF_RENDER_POOL_REMINDERCRONCADENCE",
            "RoboticsSociety_ReminderCronCadence",
            284,
            2,
            1.45,
            79.8,
            "ReminderCronCadence_AlumniSummit_t_minus_24h_mail_Evt011"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_1h_push_012",
            "t_minus_1h_push_founderpitch",
            "TX_PESSIMISTIC_REMINDERCRONCADENCE",
            "DataScienceClub_ReminderCronCadence",
            73,
            3,
            1.6,
            97.0,
            "ReminderCronCadence_FounderPitch_t_minus_1h_push_Evt012"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_gate_open_alert_013",
            "gate_open_alert_volunteerdrive",
            "INDEX_COVERED_REMINDERCRONCADENCE",
            "AthleticsCouncil_ReminderCronCadence",
            92,
            4,
            1.75,
            96.0,
            "ReminderCronCadence_VolunteerDrive_gate_open_alert_Evt013"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_survey_post_2h_014",
            "survey_post_2h_cluborientation",
            "WS_FANOUT_SHARD_REMINDERCRONCADENCE",
            "FinTechForum_ReminderCronCadence",
            121,
            5,
            1.9,
            92.6,
            "ReminderCronCadence_ClubOrientation_survey_post_2h_Evt014"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_dedupe_sent_key_015",
            "dedupe_sent_key_certificationexam",
            "BATCH_ASYNC_JOB_REMINDERCRONCADENCE",
            "EntrepreneurCell_ReminderCronCadence",
            180,
            1,
            2.05,
            88.8,
            "ReminderCronCadence_CertificationExam_dedupe_sent_key_Evt015"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_24h_mail_016",
            "t_minus_24h_mail_techsymposium",
            "SANDBOX_WEBHOOK_REMINDERCRONCADENCE",
            "RoboticsSociety_ReminderCronCadence",
            244,
            2,
            1.0,
            84.8,
            "ReminderCronCadence_TechSymposium_t_minus_24h_mail_Evt016"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_1h_push_017",
            "t_minus_1h_push_culturalfest",
            "PDF_RENDER_POOL_REMINDERCRONCADENCE",
            "DataScienceClub_ReminderCronCadence",
            308,
            3,
            1.15,
            79.8,
            "ReminderCronCadence_CulturalFest_t_minus_1h_push_Evt017"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_gate_open_alert_018",
            "gate_open_alert_sportsleague",
            "TX_PESSIMISTIC_REMINDERCRONCADENCE",
            "AthleticsCouncil_ReminderCronCadence",
            97,
            4,
            1.3,
            97.0,
            "ReminderCronCadence_SportsLeague_gate_open_alert_Evt018"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_survey_post_2h_019",
            "survey_post_2h_researchcolloquium",
            "INDEX_COVERED_REMINDERCRONCADENCE",
            "FinTechForum_ReminderCronCadence",
            116,
            5,
            1.45,
            96.0,
            "ReminderCronCadence_ResearchColloquium_survey_post_2h_Evt019"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_dedupe_sent_key_020",
            "dedupe_sent_key_opensourceday",
            "WS_FANOUT_SHARD_REMINDERCRONCADENCE",
            "EntrepreneurCell_ReminderCronCadence",
            145,
            1,
            1.6,
            92.6,
            "ReminderCronCadence_OpenSourceDay_dedupe_sent_key_Evt020"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_24h_mail_021",
            "t_minus_24h_mail_keynoteplenary",
            "BATCH_ASYNC_JOB_REMINDERCRONCADENCE",
            "RoboticsSociety_ReminderCronCadence",
            120,
            2,
            1.75,
            88.8,
            "ReminderCronCadence_KeynotePlenary_t_minus_24h_mail_Evt021"
        ));
        return entries;
    }

    private static List<ReminderCronCadencePolicyRule> loadStageBetaPolicies() {
        List<ReminderCronCadencePolicyRule> entries = new ArrayList<>(22);
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_1h_push_022",
            "t_minus_1h_push_researchcolloquium",
            "PDF_RENDER_POOL_REMINDERCRONCADENCE",
            "DesignCollective_ReminderCronCadence",
            244,
            3,
            1.9,
            81.0,
            "ReminderCronCadence_ResearchColloquium_t_minus_1h_push_Evt022"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_gate_open_alert_023",
            "gate_open_alert_opensourceday",
            "TX_PESSIMISTIC_REMINDERCRONCADENCE",
            "CloudNativeChapter_ReminderCronCadence",
            33,
            4,
            2.05,
            93.5,
            "ReminderCronCadence_OpenSourceDay_gate_open_alert_Evt023"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_survey_post_2h_024",
            "survey_post_2h_keynoteplenary",
            "INDEX_COVERED_REMINDERCRONCADENCE",
            "EngineeringGuild_ReminderCronCadence",
            52,
            5,
            1.0,
            97.0,
            "ReminderCronCadence_KeynotePlenary_survey_post_2h_Evt024"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_dedupe_sent_key_025",
            "dedupe_sent_key_paneldebate",
            "WS_FANOUT_SHARD_REMINDERCRONCADENCE",
            "CyberDefenseLab_ReminderCronCadence",
            81,
            1,
            1.15,
            93.8,
            "ReminderCronCadence_PanelDebate_dedupe_sent_key_Evt025"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_24h_mail_026",
            "t_minus_24h_mail_campushackathon",
            "BATCH_ASYNC_JOB_REMINDERCRONCADENCE",
            "DebateUnion_ReminderCronCadence",
            140,
            2,
            1.3,
            90.0,
            "ReminderCronCadence_CampusHackathon_t_minus_24h_mail_Evt026"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_1h_push_027",
            "t_minus_1h_push_workshoplab",
            "SANDBOX_WEBHOOK_REMINDERCRONCADENCE",
            "DesignCollective_ReminderCronCadence",
            204,
            3,
            1.45,
            86.0,
            "ReminderCronCadence_WorkshopLab_t_minus_1h_push_Evt027"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_gate_open_alert_028",
            "gate_open_alert_careerexpo",
            "PDF_RENDER_POOL_REMINDERCRONCADENCE",
            "CloudNativeChapter_ReminderCronCadence",
            268,
            4,
            1.6,
            81.0,
            "ReminderCronCadence_CareerExpo_gate_open_alert_Evt028"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_survey_post_2h_029",
            "survey_post_2h_alumnisummit",
            "TX_PESSIMISTIC_REMINDERCRONCADENCE",
            "EngineeringGuild_ReminderCronCadence",
            57,
            5,
            1.75,
            93.5,
            "ReminderCronCadence_AlumniSummit_survey_post_2h_Evt029"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_dedupe_sent_key_030",
            "dedupe_sent_key_founderpitch",
            "INDEX_COVERED_REMINDERCRONCADENCE",
            "CyberDefenseLab_ReminderCronCadence",
            76,
            1,
            1.9,
            97.0,
            "ReminderCronCadence_FounderPitch_dedupe_sent_key_Evt030"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_24h_mail_031",
            "t_minus_24h_mail_volunteerdrive",
            "WS_FANOUT_SHARD_REMINDERCRONCADENCE",
            "DebateUnion_ReminderCronCadence",
            105,
            2,
            2.05,
            93.8,
            "ReminderCronCadence_VolunteerDrive_t_minus_24h_mail_Evt031"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_1h_push_032",
            "t_minus_1h_push_cluborientation",
            "BATCH_ASYNC_JOB_REMINDERCRONCADENCE",
            "DesignCollective_ReminderCronCadence",
            164,
            3,
            1.0,
            90.0,
            "ReminderCronCadence_ClubOrientation_t_minus_1h_push_Evt032"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_gate_open_alert_033",
            "gate_open_alert_certificationexam",
            "SANDBOX_WEBHOOK_REMINDERCRONCADENCE",
            "CloudNativeChapter_ReminderCronCadence",
            228,
            4,
            1.15,
            86.0,
            "ReminderCronCadence_CertificationExam_gate_open_alert_Evt033"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_survey_post_2h_034",
            "survey_post_2h_techsymposium",
            "PDF_RENDER_POOL_REMINDERCRONCADENCE",
            "EngineeringGuild_ReminderCronCadence",
            292,
            5,
            1.3,
            81.0,
            "ReminderCronCadence_TechSymposium_survey_post_2h_Evt034"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_dedupe_sent_key_035",
            "dedupe_sent_key_culturalfest",
            "TX_PESSIMISTIC_REMINDERCRONCADENCE",
            "CyberDefenseLab_ReminderCronCadence",
            81,
            1,
            1.45,
            93.5,
            "ReminderCronCadence_CulturalFest_dedupe_sent_key_Evt035"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_24h_mail_036",
            "t_minus_24h_mail_sportsleague",
            "INDEX_COVERED_REMINDERCRONCADENCE",
            "DebateUnion_ReminderCronCadence",
            100,
            2,
            1.6,
            97.0,
            "ReminderCronCadence_SportsLeague_t_minus_24h_mail_Evt036"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_1h_push_037",
            "t_minus_1h_push_researchcolloquium",
            "WS_FANOUT_SHARD_REMINDERCRONCADENCE",
            "DesignCollective_ReminderCronCadence",
            129,
            3,
            1.75,
            93.8,
            "ReminderCronCadence_ResearchColloquium_t_minus_1h_push_Evt037"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_gate_open_alert_038",
            "gate_open_alert_opensourceday",
            "BATCH_ASYNC_JOB_REMINDERCRONCADENCE",
            "CloudNativeChapter_ReminderCronCadence",
            188,
            4,
            1.9,
            90.0,
            "ReminderCronCadence_OpenSourceDay_gate_open_alert_Evt038"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_survey_post_2h_039",
            "survey_post_2h_keynoteplenary",
            "SANDBOX_WEBHOOK_REMINDERCRONCADENCE",
            "EngineeringGuild_ReminderCronCadence",
            252,
            5,
            2.05,
            86.0,
            "ReminderCronCadence_KeynotePlenary_survey_post_2h_Evt039"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_dedupe_sent_key_040",
            "dedupe_sent_key_paneldebate",
            "PDF_RENDER_POOL_REMINDERCRONCADENCE",
            "CyberDefenseLab_ReminderCronCadence",
            316,
            1,
            1.0,
            81.0,
            "ReminderCronCadence_PanelDebate_dedupe_sent_key_Evt040"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_24h_mail_041",
            "t_minus_24h_mail_campushackathon",
            "TX_PESSIMISTIC_REMINDERCRONCADENCE",
            "DebateUnion_ReminderCronCadence",
            105,
            2,
            1.15,
            93.5,
            "ReminderCronCadence_CampusHackathon_t_minus_24h_mail_Evt041"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_1h_push_042",
            "t_minus_1h_push_workshoplab",
            "INDEX_COVERED_REMINDERCRONCADENCE",
            "DesignCollective_ReminderCronCadence",
            40,
            3,
            1.3,
            97.0,
            "ReminderCronCadence_WorkshopLab_t_minus_1h_push_Evt042"
        ));
        return entries;
    }

    private static List<ReminderCronCadencePolicyRule> loadStageGammaPolicies() {
        List<ReminderCronCadencePolicyRule> entries = new ArrayList<>(22);
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_gate_open_alert_043",
            "gate_open_alert_paneldebate",
            "BATCH_ASYNC_JOB_REMINDERCRONCADENCE",
            "FinTechForum_ReminderCronCadence",
            124,
            4,
            1.45,
            91.2,
            "ReminderCronCadence_PanelDebate_gate_open_alert_Evt043"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_survey_post_2h_044",
            "survey_post_2h_campushackathon",
            "SANDBOX_WEBHOOK_REMINDERCRONCADENCE",
            "EntrepreneurCell_ReminderCronCadence",
            188,
            5,
            1.6,
            87.2,
            "ReminderCronCadence_CampusHackathon_survey_post_2h_Evt044"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_dedupe_sent_key_045",
            "dedupe_sent_key_workshoplab",
            "PDF_RENDER_POOL_REMINDERCRONCADENCE",
            "RoboticsSociety_ReminderCronCadence",
            252,
            1,
            1.75,
            82.2,
            "ReminderCronCadence_WorkshopLab_dedupe_sent_key_Evt045"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_24h_mail_046",
            "t_minus_24h_mail_careerexpo",
            "TX_PESSIMISTIC_REMINDERCRONCADENCE",
            "DataScienceClub_ReminderCronCadence",
            41,
            2,
            1.9,
            94.7,
            "ReminderCronCadence_CareerExpo_t_minus_24h_mail_Evt046"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_1h_push_047",
            "t_minus_1h_push_alumnisummit",
            "INDEX_COVERED_REMINDERCRONCADENCE",
            "AthleticsCouncil_ReminderCronCadence",
            60,
            3,
            2.05,
            91.2,
            "ReminderCronCadence_AlumniSummit_t_minus_1h_push_Evt047"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_gate_open_alert_048",
            "gate_open_alert_founderpitch",
            "WS_FANOUT_SHARD_REMINDERCRONCADENCE",
            "FinTechForum_ReminderCronCadence",
            89,
            4,
            1.0,
            95.0,
            "ReminderCronCadence_FounderPitch_gate_open_alert_Evt048"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_survey_post_2h_049",
            "survey_post_2h_volunteerdrive",
            "BATCH_ASYNC_JOB_REMINDERCRONCADENCE",
            "EntrepreneurCell_ReminderCronCadence",
            148,
            5,
            1.15,
            91.2,
            "ReminderCronCadence_VolunteerDrive_survey_post_2h_Evt049"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_dedupe_sent_key_050",
            "dedupe_sent_key_cluborientation",
            "SANDBOX_WEBHOOK_REMINDERCRONCADENCE",
            "RoboticsSociety_ReminderCronCadence",
            212,
            1,
            1.3,
            87.2,
            "ReminderCronCadence_ClubOrientation_dedupe_sent_key_Evt050"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_24h_mail_051",
            "t_minus_24h_mail_certificationexam",
            "PDF_RENDER_POOL_REMINDERCRONCADENCE",
            "DataScienceClub_ReminderCronCadence",
            276,
            2,
            1.45,
            82.2,
            "ReminderCronCadence_CertificationExam_t_minus_24h_mail_Evt051"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_1h_push_052",
            "t_minus_1h_push_techsymposium",
            "TX_PESSIMISTIC_REMINDERCRONCADENCE",
            "AthleticsCouncil_ReminderCronCadence",
            65,
            3,
            1.6,
            94.7,
            "ReminderCronCadence_TechSymposium_t_minus_1h_push_Evt052"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_gate_open_alert_053",
            "gate_open_alert_culturalfest",
            "INDEX_COVERED_REMINDERCRONCADENCE",
            "FinTechForum_ReminderCronCadence",
            84,
            4,
            1.75,
            91.2,
            "ReminderCronCadence_CulturalFest_gate_open_alert_Evt053"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_survey_post_2h_054",
            "survey_post_2h_sportsleague",
            "WS_FANOUT_SHARD_REMINDERCRONCADENCE",
            "EntrepreneurCell_ReminderCronCadence",
            113,
            5,
            1.9,
            95.0,
            "ReminderCronCadence_SportsLeague_survey_post_2h_Evt054"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_dedupe_sent_key_055",
            "dedupe_sent_key_researchcolloquium",
            "BATCH_ASYNC_JOB_REMINDERCRONCADENCE",
            "RoboticsSociety_ReminderCronCadence",
            172,
            1,
            2.05,
            91.2,
            "ReminderCronCadence_ResearchColloquium_dedupe_sent_key_Evt055"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_24h_mail_056",
            "t_minus_24h_mail_opensourceday",
            "SANDBOX_WEBHOOK_REMINDERCRONCADENCE",
            "DataScienceClub_ReminderCronCadence",
            236,
            2,
            1.0,
            87.2,
            "ReminderCronCadence_OpenSourceDay_t_minus_24h_mail_Evt056"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_1h_push_057",
            "t_minus_1h_push_keynoteplenary",
            "PDF_RENDER_POOL_REMINDERCRONCADENCE",
            "AthleticsCouncil_ReminderCronCadence",
            300,
            3,
            1.15,
            82.2,
            "ReminderCronCadence_KeynotePlenary_t_minus_1h_push_Evt057"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_gate_open_alert_058",
            "gate_open_alert_paneldebate",
            "TX_PESSIMISTIC_REMINDERCRONCADENCE",
            "FinTechForum_ReminderCronCadence",
            89,
            4,
            1.3,
            94.7,
            "ReminderCronCadence_PanelDebate_gate_open_alert_Evt058"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_survey_post_2h_059",
            "survey_post_2h_campushackathon",
            "INDEX_COVERED_REMINDERCRONCADENCE",
            "EntrepreneurCell_ReminderCronCadence",
            108,
            5,
            1.45,
            91.2,
            "ReminderCronCadence_CampusHackathon_survey_post_2h_Evt059"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_dedupe_sent_key_060",
            "dedupe_sent_key_workshoplab",
            "WS_FANOUT_SHARD_REMINDERCRONCADENCE",
            "RoboticsSociety_ReminderCronCadence",
            137,
            1,
            1.6,
            95.0,
            "ReminderCronCadence_WorkshopLab_dedupe_sent_key_Evt060"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_24h_mail_061",
            "t_minus_24h_mail_careerexpo",
            "BATCH_ASYNC_JOB_REMINDERCRONCADENCE",
            "DataScienceClub_ReminderCronCadence",
            196,
            2,
            1.75,
            91.2,
            "ReminderCronCadence_CareerExpo_t_minus_24h_mail_Evt061"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_1h_push_062",
            "t_minus_1h_push_alumnisummit",
            "SANDBOX_WEBHOOK_REMINDERCRONCADENCE",
            "AthleticsCouncil_ReminderCronCadence",
            260,
            3,
            1.9,
            87.2,
            "ReminderCronCadence_AlumniSummit_t_minus_1h_push_Evt062"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_gate_open_alert_063",
            "gate_open_alert_founderpitch",
            "PDF_RENDER_POOL_REMINDERCRONCADENCE",
            "FinTechForum_ReminderCronCadence",
            240,
            4,
            2.05,
            82.2,
            "ReminderCronCadence_FounderPitch_gate_open_alert_Evt063"
        ));
        return entries;
    }

    private static List<ReminderCronCadencePolicyRule> loadStageDeltaPolicies() {
        List<ReminderCronCadencePolicyRule> entries = new ArrayList<>(22);
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_survey_post_2h_064",
            "survey_post_2h_careerexpo",
            "INDEX_COVERED_REMINDERCRONCADENCE",
            "CyberDefenseLab_ReminderCronCadence",
            44,
            5,
            1.0,
            92.4,
            "ReminderCronCadence_CareerExpo_survey_post_2h_Evt064"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_dedupe_sent_key_065",
            "dedupe_sent_key_alumnisummit",
            "WS_FANOUT_SHARD_REMINDERCRONCADENCE",
            "DebateUnion_ReminderCronCadence",
            73,
            1,
            1.15,
            89.0,
            "ReminderCronCadence_AlumniSummit_dedupe_sent_key_Evt065"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_24h_mail_066",
            "t_minus_24h_mail_founderpitch",
            "BATCH_ASYNC_JOB_REMINDERCRONCADENCE",
            "DesignCollective_ReminderCronCadence",
            132,
            2,
            1.3,
            92.4,
            "ReminderCronCadence_FounderPitch_t_minus_24h_mail_Evt066"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_1h_push_067",
            "t_minus_1h_push_volunteerdrive",
            "SANDBOX_WEBHOOK_REMINDERCRONCADENCE",
            "CloudNativeChapter_ReminderCronCadence",
            196,
            3,
            1.45,
            88.4,
            "ReminderCronCadence_VolunteerDrive_t_minus_1h_push_Evt067"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_gate_open_alert_068",
            "gate_open_alert_cluborientation",
            "PDF_RENDER_POOL_REMINDERCRONCADENCE",
            "EngineeringGuild_ReminderCronCadence",
            260,
            4,
            1.6,
            83.4,
            "ReminderCronCadence_ClubOrientation_gate_open_alert_Evt068"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_survey_post_2h_069",
            "survey_post_2h_certificationexam",
            "TX_PESSIMISTIC_REMINDERCRONCADENCE",
            "CyberDefenseLab_ReminderCronCadence",
            49,
            5,
            1.75,
            95.9,
            "ReminderCronCadence_CertificationExam_survey_post_2h_Evt069"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_dedupe_sent_key_070",
            "dedupe_sent_key_techsymposium",
            "INDEX_COVERED_REMINDERCRONCADENCE",
            "DebateUnion_ReminderCronCadence",
            68,
            1,
            1.9,
            92.4,
            "ReminderCronCadence_TechSymposium_dedupe_sent_key_Evt070"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_24h_mail_071",
            "t_minus_24h_mail_culturalfest",
            "WS_FANOUT_SHARD_REMINDERCRONCADENCE",
            "DesignCollective_ReminderCronCadence",
            97,
            2,
            2.05,
            89.0,
            "ReminderCronCadence_CulturalFest_t_minus_24h_mail_Evt071"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_1h_push_072",
            "t_minus_1h_push_sportsleague",
            "BATCH_ASYNC_JOB_REMINDERCRONCADENCE",
            "CloudNativeChapter_ReminderCronCadence",
            156,
            3,
            1.0,
            92.4,
            "ReminderCronCadence_SportsLeague_t_minus_1h_push_Evt072"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_gate_open_alert_073",
            "gate_open_alert_researchcolloquium",
            "SANDBOX_WEBHOOK_REMINDERCRONCADENCE",
            "EngineeringGuild_ReminderCronCadence",
            220,
            4,
            1.15,
            88.4,
            "ReminderCronCadence_ResearchColloquium_gate_open_alert_Evt073"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_survey_post_2h_074",
            "survey_post_2h_opensourceday",
            "PDF_RENDER_POOL_REMINDERCRONCADENCE",
            "CyberDefenseLab_ReminderCronCadence",
            284,
            5,
            1.3,
            83.4,
            "ReminderCronCadence_OpenSourceDay_survey_post_2h_Evt074"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_dedupe_sent_key_075",
            "dedupe_sent_key_keynoteplenary",
            "TX_PESSIMISTIC_REMINDERCRONCADENCE",
            "DebateUnion_ReminderCronCadence",
            73,
            1,
            1.45,
            95.9,
            "ReminderCronCadence_KeynotePlenary_dedupe_sent_key_Evt075"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_24h_mail_076",
            "t_minus_24h_mail_paneldebate",
            "INDEX_COVERED_REMINDERCRONCADENCE",
            "DesignCollective_ReminderCronCadence",
            92,
            2,
            1.6,
            92.4,
            "ReminderCronCadence_PanelDebate_t_minus_24h_mail_Evt076"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_1h_push_077",
            "t_minus_1h_push_campushackathon",
            "WS_FANOUT_SHARD_REMINDERCRONCADENCE",
            "CloudNativeChapter_ReminderCronCadence",
            121,
            3,
            1.75,
            89.0,
            "ReminderCronCadence_CampusHackathon_t_minus_1h_push_Evt077"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_gate_open_alert_078",
            "gate_open_alert_workshoplab",
            "BATCH_ASYNC_JOB_REMINDERCRONCADENCE",
            "EngineeringGuild_ReminderCronCadence",
            180,
            4,
            1.9,
            92.4,
            "ReminderCronCadence_WorkshopLab_gate_open_alert_Evt078"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_survey_post_2h_079",
            "survey_post_2h_careerexpo",
            "SANDBOX_WEBHOOK_REMINDERCRONCADENCE",
            "CyberDefenseLab_ReminderCronCadence",
            244,
            5,
            2.05,
            88.4,
            "ReminderCronCadence_CareerExpo_survey_post_2h_Evt079"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_dedupe_sent_key_080",
            "dedupe_sent_key_alumnisummit",
            "PDF_RENDER_POOL_REMINDERCRONCADENCE",
            "DebateUnion_ReminderCronCadence",
            308,
            1,
            1.0,
            83.4,
            "ReminderCronCadence_AlumniSummit_dedupe_sent_key_Evt080"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_24h_mail_081",
            "t_minus_24h_mail_founderpitch",
            "TX_PESSIMISTIC_REMINDERCRONCADENCE",
            "DesignCollective_ReminderCronCadence",
            97,
            2,
            1.15,
            95.9,
            "ReminderCronCadence_FounderPitch_t_minus_24h_mail_Evt081"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_1h_push_082",
            "t_minus_1h_push_volunteerdrive",
            "INDEX_COVERED_REMINDERCRONCADENCE",
            "CloudNativeChapter_ReminderCronCadence",
            116,
            3,
            1.3,
            92.4,
            "ReminderCronCadence_VolunteerDrive_t_minus_1h_push_Evt082"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_gate_open_alert_083",
            "gate_open_alert_cluborientation",
            "WS_FANOUT_SHARD_REMINDERCRONCADENCE",
            "EngineeringGuild_ReminderCronCadence",
            145,
            4,
            1.45,
            89.0,
            "ReminderCronCadence_ClubOrientation_gate_open_alert_Evt083"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_survey_post_2h_084",
            "survey_post_2h_certificationexam",
            "BATCH_ASYNC_JOB_REMINDERCRONCADENCE",
            "CyberDefenseLab_ReminderCronCadence",
            120,
            5,
            1.6,
            92.4,
            "ReminderCronCadence_CertificationExam_survey_post_2h_Evt084"
        ));
        return entries;
    }

    private static List<ReminderCronCadencePolicyRule> loadStageEpsilonPolicies() {
        List<ReminderCronCadencePolicyRule> entries = new ArrayList<>(22);
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_dedupe_sent_key_085",
            "dedupe_sent_key_volunteerdrive",
            "PDF_RENDER_POOL_REMINDERCRONCADENCE",
            "DataScienceClub_ReminderCronCadence",
            244,
            1,
            1.75,
            84.6,
            "ReminderCronCadence_VolunteerDrive_dedupe_sent_key_Evt085"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_24h_mail_086",
            "t_minus_24h_mail_cluborientation",
            "TX_PESSIMISTIC_REMINDERCRONCADENCE",
            "AthleticsCouncil_ReminderCronCadence",
            33,
            2,
            1.9,
            97.0,
            "ReminderCronCadence_ClubOrientation_t_minus_24h_mail_Evt086"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_1h_push_087",
            "t_minus_1h_push_certificationexam",
            "INDEX_COVERED_REMINDERCRONCADENCE",
            "FinTechForum_ReminderCronCadence",
            52,
            3,
            2.05,
            93.6,
            "ReminderCronCadence_CertificationExam_t_minus_1h_push_Evt087"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_gate_open_alert_088",
            "gate_open_alert_techsymposium",
            "WS_FANOUT_SHARD_REMINDERCRONCADENCE",
            "EntrepreneurCell_ReminderCronCadence",
            81,
            4,
            1.0,
            90.2,
            "ReminderCronCadence_TechSymposium_gate_open_alert_Evt088"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_survey_post_2h_089",
            "survey_post_2h_culturalfest",
            "BATCH_ASYNC_JOB_REMINDERCRONCADENCE",
            "RoboticsSociety_ReminderCronCadence",
            140,
            5,
            1.15,
            86.4,
            "ReminderCronCadence_CulturalFest_survey_post_2h_Evt089"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_dedupe_sent_key_090",
            "dedupe_sent_key_sportsleague",
            "SANDBOX_WEBHOOK_REMINDERCRONCADENCE",
            "DataScienceClub_ReminderCronCadence",
            204,
            1,
            1.3,
            89.6,
            "ReminderCronCadence_SportsLeague_dedupe_sent_key_Evt090"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_24h_mail_091",
            "t_minus_24h_mail_researchcolloquium",
            "PDF_RENDER_POOL_REMINDERCRONCADENCE",
            "AthleticsCouncil_ReminderCronCadence",
            268,
            2,
            1.45,
            84.6,
            "ReminderCronCadence_ResearchColloquium_t_minus_24h_mail_Evt091"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_1h_push_092",
            "t_minus_1h_push_opensourceday",
            "TX_PESSIMISTIC_REMINDERCRONCADENCE",
            "FinTechForum_ReminderCronCadence",
            57,
            3,
            1.6,
            97.0,
            "ReminderCronCadence_OpenSourceDay_t_minus_1h_push_Evt092"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_gate_open_alert_093",
            "gate_open_alert_keynoteplenary",
            "INDEX_COVERED_REMINDERCRONCADENCE",
            "EntrepreneurCell_ReminderCronCadence",
            76,
            4,
            1.75,
            93.6,
            "ReminderCronCadence_KeynotePlenary_gate_open_alert_Evt093"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_survey_post_2h_094",
            "survey_post_2h_paneldebate",
            "WS_FANOUT_SHARD_REMINDERCRONCADENCE",
            "RoboticsSociety_ReminderCronCadence",
            105,
            5,
            1.9,
            90.2,
            "ReminderCronCadence_PanelDebate_survey_post_2h_Evt094"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_dedupe_sent_key_095",
            "dedupe_sent_key_campushackathon",
            "BATCH_ASYNC_JOB_REMINDERCRONCADENCE",
            "DataScienceClub_ReminderCronCadence",
            164,
            1,
            2.05,
            86.4,
            "ReminderCronCadence_CampusHackathon_dedupe_sent_key_Evt095"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_24h_mail_096",
            "t_minus_24h_mail_workshoplab",
            "SANDBOX_WEBHOOK_REMINDERCRONCADENCE",
            "AthleticsCouncil_ReminderCronCadence",
            228,
            2,
            1.0,
            89.6,
            "ReminderCronCadence_WorkshopLab_t_minus_24h_mail_Evt096"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_1h_push_097",
            "t_minus_1h_push_careerexpo",
            "PDF_RENDER_POOL_REMINDERCRONCADENCE",
            "FinTechForum_ReminderCronCadence",
            292,
            3,
            1.15,
            84.6,
            "ReminderCronCadence_CareerExpo_t_minus_1h_push_Evt097"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_gate_open_alert_098",
            "gate_open_alert_alumnisummit",
            "TX_PESSIMISTIC_REMINDERCRONCADENCE",
            "EntrepreneurCell_ReminderCronCadence",
            81,
            4,
            1.3,
            97.0,
            "ReminderCronCadence_AlumniSummit_gate_open_alert_Evt098"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_survey_post_2h_099",
            "survey_post_2h_founderpitch",
            "INDEX_COVERED_REMINDERCRONCADENCE",
            "RoboticsSociety_ReminderCronCadence",
            100,
            5,
            1.45,
            93.6,
            "ReminderCronCadence_FounderPitch_survey_post_2h_Evt099"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_dedupe_sent_key_100",
            "dedupe_sent_key_volunteerdrive",
            "WS_FANOUT_SHARD_REMINDERCRONCADENCE",
            "DataScienceClub_ReminderCronCadence",
            129,
            1,
            1.6,
            90.2,
            "ReminderCronCadence_VolunteerDrive_dedupe_sent_key_Evt100"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_24h_mail_101",
            "t_minus_24h_mail_cluborientation",
            "BATCH_ASYNC_JOB_REMINDERCRONCADENCE",
            "AthleticsCouncil_ReminderCronCadence",
            188,
            2,
            1.75,
            86.4,
            "ReminderCronCadence_ClubOrientation_t_minus_24h_mail_Evt101"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_t_minus_1h_push_102",
            "t_minus_1h_push_certificationexam",
            "SANDBOX_WEBHOOK_REMINDERCRONCADENCE",
            "FinTechForum_ReminderCronCadence",
            252,
            3,
            1.9,
            89.6,
            "ReminderCronCadence_CertificationExam_t_minus_1h_push_Evt102"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_gate_open_alert_103",
            "gate_open_alert_techsymposium",
            "PDF_RENDER_POOL_REMINDERCRONCADENCE",
            "EntrepreneurCell_ReminderCronCadence",
            316,
            4,
            2.05,
            84.6,
            "ReminderCronCadence_TechSymposium_gate_open_alert_Evt103"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_survey_post_2h_104",
            "survey_post_2h_culturalfest",
            "TX_PESSIMISTIC_REMINDERCRONCADENCE",
            "RoboticsSociety_ReminderCronCadence",
            105,
            5,
            1.0,
            97.0,
            "ReminderCronCadence_CulturalFest_survey_post_2h_Evt104"
        ));
        entries.add(new ReminderCronCadencePolicyRule(
            "es_reminder_cron_cadence_dedupe_sent_key_105",
            "dedupe_sent_key_sportsleague",
            "INDEX_COVERED_REMINDERCRONCADENCE",
            "DataScienceClub_ReminderCronCadence",
            40,
            1,
            1.15,
            93.6,
            "ReminderCronCadence_SportsLeague_dedupe_sent_key_Evt105"
        ));
        return entries;
    }

    public double computeReminderCronCadenceTMinus24hMailSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ReminderCronCadence.t_minus_24h_mail");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeReminderCronCadenceTMinus1hPushSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ReminderCronCadence.t_minus_1h_push");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeReminderCronCadenceGateOpenAlertSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ReminderCronCadence.gate_open_alert");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeReminderCronCadenceSurveyPost2hSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ReminderCronCadence.survey_post_2h");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeReminderCronCadenceDedupeSentKeySlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for ReminderCronCadence.dedupe_sent_key");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
