package com.eventsphere.domain.realtimecomms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class AnnouncementBlastDomainService {

    public record AnnouncementBlastPolicyRule(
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

    public record AnnouncementBlastAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<AnnouncementBlastPolicyRule> violations
    ) {}

    private final Map<String, AnnouncementBlastPolicyRule> policyCatalog = new LinkedHashMap<>();

    public AnnouncementBlastDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<AnnouncementBlastPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public AnnouncementBlastAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<AnnouncementBlastPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new AnnouncementBlastAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<AnnouncementBlastPolicyRule> loadStageAlphaPolicies() {
        List<AnnouncementBlastPolicyRule> entries = new ArrayList<>(22);
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_role_target_filter_001",
            "role_target_filter_techsymposium",
            "INDEX_COVERED_ANNOUNCEMENTBLAST",
            "RoboticsSociety_AnnouncementBlast",
            44,
            2,
            1.15,
            96.0,
            "AnnouncementBlast_TechSymposium_role_target_filter_Evt001"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_read_receipt_rate_002",
            "read_receipt_rate_culturalfest",
            "WS_FANOUT_SHARD_ANNOUNCEMENTBLAST",
            "DataScienceClub_AnnouncementBlast",
            73,
            3,
            1.3,
            92.6,
            "AnnouncementBlast_CulturalFest_read_receipt_rate_Evt002"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_schedule_quiet_hrs_003",
            "schedule_quiet_hrs_sportsleague",
            "BATCH_ASYNC_JOB_ANNOUNCEMENTBLAST",
            "AthleticsCouncil_AnnouncementBlast",
            132,
            4,
            1.45,
            88.8,
            "AnnouncementBlast_SportsLeague_schedule_quiet_hrs_Evt003"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_pin_banner_ttl_004",
            "pin_banner_ttl_researchcolloquium",
            "SANDBOX_WEBHOOK_ANNOUNCEMENTBLAST",
            "FinTechForum_AnnouncementBlast",
            196,
            5,
            1.6,
            84.8,
            "AnnouncementBlast_ResearchColloquium_pin_banner_ttl_Evt004"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_emergency_override_005",
            "emergency_override_opensourceday",
            "PDF_RENDER_POOL_ANNOUNCEMENTBLAST",
            "EntrepreneurCell_AnnouncementBlast",
            260,
            1,
            1.75,
            79.8,
            "AnnouncementBlast_OpenSourceDay_emergency_override_Evt005"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_role_target_filter_006",
            "role_target_filter_keynoteplenary",
            "TX_PESSIMISTIC_ANNOUNCEMENTBLAST",
            "RoboticsSociety_AnnouncementBlast",
            49,
            2,
            1.9,
            97.0,
            "AnnouncementBlast_KeynotePlenary_role_target_filter_Evt006"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_read_receipt_rate_007",
            "read_receipt_rate_paneldebate",
            "INDEX_COVERED_ANNOUNCEMENTBLAST",
            "DataScienceClub_AnnouncementBlast",
            68,
            3,
            2.05,
            96.0,
            "AnnouncementBlast_PanelDebate_read_receipt_rate_Evt007"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_schedule_quiet_hrs_008",
            "schedule_quiet_hrs_campushackathon",
            "WS_FANOUT_SHARD_ANNOUNCEMENTBLAST",
            "AthleticsCouncil_AnnouncementBlast",
            97,
            4,
            1.0,
            92.6,
            "AnnouncementBlast_CampusHackathon_schedule_quiet_hrs_Evt008"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_pin_banner_ttl_009",
            "pin_banner_ttl_workshoplab",
            "BATCH_ASYNC_JOB_ANNOUNCEMENTBLAST",
            "FinTechForum_AnnouncementBlast",
            156,
            5,
            1.15,
            88.8,
            "AnnouncementBlast_WorkshopLab_pin_banner_ttl_Evt009"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_emergency_override_010",
            "emergency_override_careerexpo",
            "SANDBOX_WEBHOOK_ANNOUNCEMENTBLAST",
            "EntrepreneurCell_AnnouncementBlast",
            220,
            1,
            1.3,
            84.8,
            "AnnouncementBlast_CareerExpo_emergency_override_Evt010"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_role_target_filter_011",
            "role_target_filter_alumnisummit",
            "PDF_RENDER_POOL_ANNOUNCEMENTBLAST",
            "RoboticsSociety_AnnouncementBlast",
            284,
            2,
            1.45,
            79.8,
            "AnnouncementBlast_AlumniSummit_role_target_filter_Evt011"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_read_receipt_rate_012",
            "read_receipt_rate_founderpitch",
            "TX_PESSIMISTIC_ANNOUNCEMENTBLAST",
            "DataScienceClub_AnnouncementBlast",
            73,
            3,
            1.6,
            97.0,
            "AnnouncementBlast_FounderPitch_read_receipt_rate_Evt012"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_schedule_quiet_hrs_013",
            "schedule_quiet_hrs_volunteerdrive",
            "INDEX_COVERED_ANNOUNCEMENTBLAST",
            "AthleticsCouncil_AnnouncementBlast",
            92,
            4,
            1.75,
            96.0,
            "AnnouncementBlast_VolunteerDrive_schedule_quiet_hrs_Evt013"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_pin_banner_ttl_014",
            "pin_banner_ttl_cluborientation",
            "WS_FANOUT_SHARD_ANNOUNCEMENTBLAST",
            "FinTechForum_AnnouncementBlast",
            121,
            5,
            1.9,
            92.6,
            "AnnouncementBlast_ClubOrientation_pin_banner_ttl_Evt014"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_emergency_override_015",
            "emergency_override_certificationexam",
            "BATCH_ASYNC_JOB_ANNOUNCEMENTBLAST",
            "EntrepreneurCell_AnnouncementBlast",
            180,
            1,
            2.05,
            88.8,
            "AnnouncementBlast_CertificationExam_emergency_override_Evt015"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_role_target_filter_016",
            "role_target_filter_techsymposium",
            "SANDBOX_WEBHOOK_ANNOUNCEMENTBLAST",
            "RoboticsSociety_AnnouncementBlast",
            244,
            2,
            1.0,
            84.8,
            "AnnouncementBlast_TechSymposium_role_target_filter_Evt016"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_read_receipt_rate_017",
            "read_receipt_rate_culturalfest",
            "PDF_RENDER_POOL_ANNOUNCEMENTBLAST",
            "DataScienceClub_AnnouncementBlast",
            308,
            3,
            1.15,
            79.8,
            "AnnouncementBlast_CulturalFest_read_receipt_rate_Evt017"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_schedule_quiet_hrs_018",
            "schedule_quiet_hrs_sportsleague",
            "TX_PESSIMISTIC_ANNOUNCEMENTBLAST",
            "AthleticsCouncil_AnnouncementBlast",
            97,
            4,
            1.3,
            97.0,
            "AnnouncementBlast_SportsLeague_schedule_quiet_hrs_Evt018"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_pin_banner_ttl_019",
            "pin_banner_ttl_researchcolloquium",
            "INDEX_COVERED_ANNOUNCEMENTBLAST",
            "FinTechForum_AnnouncementBlast",
            116,
            5,
            1.45,
            96.0,
            "AnnouncementBlast_ResearchColloquium_pin_banner_ttl_Evt019"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_emergency_override_020",
            "emergency_override_opensourceday",
            "WS_FANOUT_SHARD_ANNOUNCEMENTBLAST",
            "EntrepreneurCell_AnnouncementBlast",
            145,
            1,
            1.6,
            92.6,
            "AnnouncementBlast_OpenSourceDay_emergency_override_Evt020"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_role_target_filter_021",
            "role_target_filter_keynoteplenary",
            "BATCH_ASYNC_JOB_ANNOUNCEMENTBLAST",
            "RoboticsSociety_AnnouncementBlast",
            120,
            2,
            1.75,
            88.8,
            "AnnouncementBlast_KeynotePlenary_role_target_filter_Evt021"
        ));
        return entries;
    }

    private static List<AnnouncementBlastPolicyRule> loadStageBetaPolicies() {
        List<AnnouncementBlastPolicyRule> entries = new ArrayList<>(22);
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_read_receipt_rate_022",
            "read_receipt_rate_researchcolloquium",
            "PDF_RENDER_POOL_ANNOUNCEMENTBLAST",
            "DesignCollective_AnnouncementBlast",
            244,
            3,
            1.9,
            81.0,
            "AnnouncementBlast_ResearchColloquium_read_receipt_rate_Evt022"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_schedule_quiet_hrs_023",
            "schedule_quiet_hrs_opensourceday",
            "TX_PESSIMISTIC_ANNOUNCEMENTBLAST",
            "CloudNativeChapter_AnnouncementBlast",
            33,
            4,
            2.05,
            93.5,
            "AnnouncementBlast_OpenSourceDay_schedule_quiet_hrs_Evt023"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_pin_banner_ttl_024",
            "pin_banner_ttl_keynoteplenary",
            "INDEX_COVERED_ANNOUNCEMENTBLAST",
            "EngineeringGuild_AnnouncementBlast",
            52,
            5,
            1.0,
            97.0,
            "AnnouncementBlast_KeynotePlenary_pin_banner_ttl_Evt024"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_emergency_override_025",
            "emergency_override_paneldebate",
            "WS_FANOUT_SHARD_ANNOUNCEMENTBLAST",
            "CyberDefenseLab_AnnouncementBlast",
            81,
            1,
            1.15,
            93.8,
            "AnnouncementBlast_PanelDebate_emergency_override_Evt025"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_role_target_filter_026",
            "role_target_filter_campushackathon",
            "BATCH_ASYNC_JOB_ANNOUNCEMENTBLAST",
            "DebateUnion_AnnouncementBlast",
            140,
            2,
            1.3,
            90.0,
            "AnnouncementBlast_CampusHackathon_role_target_filter_Evt026"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_read_receipt_rate_027",
            "read_receipt_rate_workshoplab",
            "SANDBOX_WEBHOOK_ANNOUNCEMENTBLAST",
            "DesignCollective_AnnouncementBlast",
            204,
            3,
            1.45,
            86.0,
            "AnnouncementBlast_WorkshopLab_read_receipt_rate_Evt027"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_schedule_quiet_hrs_028",
            "schedule_quiet_hrs_careerexpo",
            "PDF_RENDER_POOL_ANNOUNCEMENTBLAST",
            "CloudNativeChapter_AnnouncementBlast",
            268,
            4,
            1.6,
            81.0,
            "AnnouncementBlast_CareerExpo_schedule_quiet_hrs_Evt028"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_pin_banner_ttl_029",
            "pin_banner_ttl_alumnisummit",
            "TX_PESSIMISTIC_ANNOUNCEMENTBLAST",
            "EngineeringGuild_AnnouncementBlast",
            57,
            5,
            1.75,
            93.5,
            "AnnouncementBlast_AlumniSummit_pin_banner_ttl_Evt029"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_emergency_override_030",
            "emergency_override_founderpitch",
            "INDEX_COVERED_ANNOUNCEMENTBLAST",
            "CyberDefenseLab_AnnouncementBlast",
            76,
            1,
            1.9,
            97.0,
            "AnnouncementBlast_FounderPitch_emergency_override_Evt030"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_role_target_filter_031",
            "role_target_filter_volunteerdrive",
            "WS_FANOUT_SHARD_ANNOUNCEMENTBLAST",
            "DebateUnion_AnnouncementBlast",
            105,
            2,
            2.05,
            93.8,
            "AnnouncementBlast_VolunteerDrive_role_target_filter_Evt031"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_read_receipt_rate_032",
            "read_receipt_rate_cluborientation",
            "BATCH_ASYNC_JOB_ANNOUNCEMENTBLAST",
            "DesignCollective_AnnouncementBlast",
            164,
            3,
            1.0,
            90.0,
            "AnnouncementBlast_ClubOrientation_read_receipt_rate_Evt032"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_schedule_quiet_hrs_033",
            "schedule_quiet_hrs_certificationexam",
            "SANDBOX_WEBHOOK_ANNOUNCEMENTBLAST",
            "CloudNativeChapter_AnnouncementBlast",
            228,
            4,
            1.15,
            86.0,
            "AnnouncementBlast_CertificationExam_schedule_quiet_hrs_Evt033"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_pin_banner_ttl_034",
            "pin_banner_ttl_techsymposium",
            "PDF_RENDER_POOL_ANNOUNCEMENTBLAST",
            "EngineeringGuild_AnnouncementBlast",
            292,
            5,
            1.3,
            81.0,
            "AnnouncementBlast_TechSymposium_pin_banner_ttl_Evt034"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_emergency_override_035",
            "emergency_override_culturalfest",
            "TX_PESSIMISTIC_ANNOUNCEMENTBLAST",
            "CyberDefenseLab_AnnouncementBlast",
            81,
            1,
            1.45,
            93.5,
            "AnnouncementBlast_CulturalFest_emergency_override_Evt035"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_role_target_filter_036",
            "role_target_filter_sportsleague",
            "INDEX_COVERED_ANNOUNCEMENTBLAST",
            "DebateUnion_AnnouncementBlast",
            100,
            2,
            1.6,
            97.0,
            "AnnouncementBlast_SportsLeague_role_target_filter_Evt036"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_read_receipt_rate_037",
            "read_receipt_rate_researchcolloquium",
            "WS_FANOUT_SHARD_ANNOUNCEMENTBLAST",
            "DesignCollective_AnnouncementBlast",
            129,
            3,
            1.75,
            93.8,
            "AnnouncementBlast_ResearchColloquium_read_receipt_rate_Evt037"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_schedule_quiet_hrs_038",
            "schedule_quiet_hrs_opensourceday",
            "BATCH_ASYNC_JOB_ANNOUNCEMENTBLAST",
            "CloudNativeChapter_AnnouncementBlast",
            188,
            4,
            1.9,
            90.0,
            "AnnouncementBlast_OpenSourceDay_schedule_quiet_hrs_Evt038"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_pin_banner_ttl_039",
            "pin_banner_ttl_keynoteplenary",
            "SANDBOX_WEBHOOK_ANNOUNCEMENTBLAST",
            "EngineeringGuild_AnnouncementBlast",
            252,
            5,
            2.05,
            86.0,
            "AnnouncementBlast_KeynotePlenary_pin_banner_ttl_Evt039"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_emergency_override_040",
            "emergency_override_paneldebate",
            "PDF_RENDER_POOL_ANNOUNCEMENTBLAST",
            "CyberDefenseLab_AnnouncementBlast",
            316,
            1,
            1.0,
            81.0,
            "AnnouncementBlast_PanelDebate_emergency_override_Evt040"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_role_target_filter_041",
            "role_target_filter_campushackathon",
            "TX_PESSIMISTIC_ANNOUNCEMENTBLAST",
            "DebateUnion_AnnouncementBlast",
            105,
            2,
            1.15,
            93.5,
            "AnnouncementBlast_CampusHackathon_role_target_filter_Evt041"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_read_receipt_rate_042",
            "read_receipt_rate_workshoplab",
            "INDEX_COVERED_ANNOUNCEMENTBLAST",
            "DesignCollective_AnnouncementBlast",
            40,
            3,
            1.3,
            97.0,
            "AnnouncementBlast_WorkshopLab_read_receipt_rate_Evt042"
        ));
        return entries;
    }

    private static List<AnnouncementBlastPolicyRule> loadStageGammaPolicies() {
        List<AnnouncementBlastPolicyRule> entries = new ArrayList<>(22);
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_schedule_quiet_hrs_043",
            "schedule_quiet_hrs_paneldebate",
            "BATCH_ASYNC_JOB_ANNOUNCEMENTBLAST",
            "FinTechForum_AnnouncementBlast",
            124,
            4,
            1.45,
            91.2,
            "AnnouncementBlast_PanelDebate_schedule_quiet_hrs_Evt043"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_pin_banner_ttl_044",
            "pin_banner_ttl_campushackathon",
            "SANDBOX_WEBHOOK_ANNOUNCEMENTBLAST",
            "EntrepreneurCell_AnnouncementBlast",
            188,
            5,
            1.6,
            87.2,
            "AnnouncementBlast_CampusHackathon_pin_banner_ttl_Evt044"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_emergency_override_045",
            "emergency_override_workshoplab",
            "PDF_RENDER_POOL_ANNOUNCEMENTBLAST",
            "RoboticsSociety_AnnouncementBlast",
            252,
            1,
            1.75,
            82.2,
            "AnnouncementBlast_WorkshopLab_emergency_override_Evt045"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_role_target_filter_046",
            "role_target_filter_careerexpo",
            "TX_PESSIMISTIC_ANNOUNCEMENTBLAST",
            "DataScienceClub_AnnouncementBlast",
            41,
            2,
            1.9,
            94.7,
            "AnnouncementBlast_CareerExpo_role_target_filter_Evt046"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_read_receipt_rate_047",
            "read_receipt_rate_alumnisummit",
            "INDEX_COVERED_ANNOUNCEMENTBLAST",
            "AthleticsCouncil_AnnouncementBlast",
            60,
            3,
            2.05,
            91.2,
            "AnnouncementBlast_AlumniSummit_read_receipt_rate_Evt047"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_schedule_quiet_hrs_048",
            "schedule_quiet_hrs_founderpitch",
            "WS_FANOUT_SHARD_ANNOUNCEMENTBLAST",
            "FinTechForum_AnnouncementBlast",
            89,
            4,
            1.0,
            95.0,
            "AnnouncementBlast_FounderPitch_schedule_quiet_hrs_Evt048"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_pin_banner_ttl_049",
            "pin_banner_ttl_volunteerdrive",
            "BATCH_ASYNC_JOB_ANNOUNCEMENTBLAST",
            "EntrepreneurCell_AnnouncementBlast",
            148,
            5,
            1.15,
            91.2,
            "AnnouncementBlast_VolunteerDrive_pin_banner_ttl_Evt049"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_emergency_override_050",
            "emergency_override_cluborientation",
            "SANDBOX_WEBHOOK_ANNOUNCEMENTBLAST",
            "RoboticsSociety_AnnouncementBlast",
            212,
            1,
            1.3,
            87.2,
            "AnnouncementBlast_ClubOrientation_emergency_override_Evt050"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_role_target_filter_051",
            "role_target_filter_certificationexam",
            "PDF_RENDER_POOL_ANNOUNCEMENTBLAST",
            "DataScienceClub_AnnouncementBlast",
            276,
            2,
            1.45,
            82.2,
            "AnnouncementBlast_CertificationExam_role_target_filter_Evt051"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_read_receipt_rate_052",
            "read_receipt_rate_techsymposium",
            "TX_PESSIMISTIC_ANNOUNCEMENTBLAST",
            "AthleticsCouncil_AnnouncementBlast",
            65,
            3,
            1.6,
            94.7,
            "AnnouncementBlast_TechSymposium_read_receipt_rate_Evt052"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_schedule_quiet_hrs_053",
            "schedule_quiet_hrs_culturalfest",
            "INDEX_COVERED_ANNOUNCEMENTBLAST",
            "FinTechForum_AnnouncementBlast",
            84,
            4,
            1.75,
            91.2,
            "AnnouncementBlast_CulturalFest_schedule_quiet_hrs_Evt053"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_pin_banner_ttl_054",
            "pin_banner_ttl_sportsleague",
            "WS_FANOUT_SHARD_ANNOUNCEMENTBLAST",
            "EntrepreneurCell_AnnouncementBlast",
            113,
            5,
            1.9,
            95.0,
            "AnnouncementBlast_SportsLeague_pin_banner_ttl_Evt054"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_emergency_override_055",
            "emergency_override_researchcolloquium",
            "BATCH_ASYNC_JOB_ANNOUNCEMENTBLAST",
            "RoboticsSociety_AnnouncementBlast",
            172,
            1,
            2.05,
            91.2,
            "AnnouncementBlast_ResearchColloquium_emergency_override_Evt055"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_role_target_filter_056",
            "role_target_filter_opensourceday",
            "SANDBOX_WEBHOOK_ANNOUNCEMENTBLAST",
            "DataScienceClub_AnnouncementBlast",
            236,
            2,
            1.0,
            87.2,
            "AnnouncementBlast_OpenSourceDay_role_target_filter_Evt056"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_read_receipt_rate_057",
            "read_receipt_rate_keynoteplenary",
            "PDF_RENDER_POOL_ANNOUNCEMENTBLAST",
            "AthleticsCouncil_AnnouncementBlast",
            300,
            3,
            1.15,
            82.2,
            "AnnouncementBlast_KeynotePlenary_read_receipt_rate_Evt057"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_schedule_quiet_hrs_058",
            "schedule_quiet_hrs_paneldebate",
            "TX_PESSIMISTIC_ANNOUNCEMENTBLAST",
            "FinTechForum_AnnouncementBlast",
            89,
            4,
            1.3,
            94.7,
            "AnnouncementBlast_PanelDebate_schedule_quiet_hrs_Evt058"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_pin_banner_ttl_059",
            "pin_banner_ttl_campushackathon",
            "INDEX_COVERED_ANNOUNCEMENTBLAST",
            "EntrepreneurCell_AnnouncementBlast",
            108,
            5,
            1.45,
            91.2,
            "AnnouncementBlast_CampusHackathon_pin_banner_ttl_Evt059"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_emergency_override_060",
            "emergency_override_workshoplab",
            "WS_FANOUT_SHARD_ANNOUNCEMENTBLAST",
            "RoboticsSociety_AnnouncementBlast",
            137,
            1,
            1.6,
            95.0,
            "AnnouncementBlast_WorkshopLab_emergency_override_Evt060"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_role_target_filter_061",
            "role_target_filter_careerexpo",
            "BATCH_ASYNC_JOB_ANNOUNCEMENTBLAST",
            "DataScienceClub_AnnouncementBlast",
            196,
            2,
            1.75,
            91.2,
            "AnnouncementBlast_CareerExpo_role_target_filter_Evt061"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_read_receipt_rate_062",
            "read_receipt_rate_alumnisummit",
            "SANDBOX_WEBHOOK_ANNOUNCEMENTBLAST",
            "AthleticsCouncil_AnnouncementBlast",
            260,
            3,
            1.9,
            87.2,
            "AnnouncementBlast_AlumniSummit_read_receipt_rate_Evt062"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_schedule_quiet_hrs_063",
            "schedule_quiet_hrs_founderpitch",
            "PDF_RENDER_POOL_ANNOUNCEMENTBLAST",
            "FinTechForum_AnnouncementBlast",
            240,
            4,
            2.05,
            82.2,
            "AnnouncementBlast_FounderPitch_schedule_quiet_hrs_Evt063"
        ));
        return entries;
    }

    private static List<AnnouncementBlastPolicyRule> loadStageDeltaPolicies() {
        List<AnnouncementBlastPolicyRule> entries = new ArrayList<>(22);
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_pin_banner_ttl_064",
            "pin_banner_ttl_careerexpo",
            "INDEX_COVERED_ANNOUNCEMENTBLAST",
            "CyberDefenseLab_AnnouncementBlast",
            44,
            5,
            1.0,
            92.4,
            "AnnouncementBlast_CareerExpo_pin_banner_ttl_Evt064"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_emergency_override_065",
            "emergency_override_alumnisummit",
            "WS_FANOUT_SHARD_ANNOUNCEMENTBLAST",
            "DebateUnion_AnnouncementBlast",
            73,
            1,
            1.15,
            89.0,
            "AnnouncementBlast_AlumniSummit_emergency_override_Evt065"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_role_target_filter_066",
            "role_target_filter_founderpitch",
            "BATCH_ASYNC_JOB_ANNOUNCEMENTBLAST",
            "DesignCollective_AnnouncementBlast",
            132,
            2,
            1.3,
            92.4,
            "AnnouncementBlast_FounderPitch_role_target_filter_Evt066"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_read_receipt_rate_067",
            "read_receipt_rate_volunteerdrive",
            "SANDBOX_WEBHOOK_ANNOUNCEMENTBLAST",
            "CloudNativeChapter_AnnouncementBlast",
            196,
            3,
            1.45,
            88.4,
            "AnnouncementBlast_VolunteerDrive_read_receipt_rate_Evt067"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_schedule_quiet_hrs_068",
            "schedule_quiet_hrs_cluborientation",
            "PDF_RENDER_POOL_ANNOUNCEMENTBLAST",
            "EngineeringGuild_AnnouncementBlast",
            260,
            4,
            1.6,
            83.4,
            "AnnouncementBlast_ClubOrientation_schedule_quiet_hrs_Evt068"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_pin_banner_ttl_069",
            "pin_banner_ttl_certificationexam",
            "TX_PESSIMISTIC_ANNOUNCEMENTBLAST",
            "CyberDefenseLab_AnnouncementBlast",
            49,
            5,
            1.75,
            95.9,
            "AnnouncementBlast_CertificationExam_pin_banner_ttl_Evt069"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_emergency_override_070",
            "emergency_override_techsymposium",
            "INDEX_COVERED_ANNOUNCEMENTBLAST",
            "DebateUnion_AnnouncementBlast",
            68,
            1,
            1.9,
            92.4,
            "AnnouncementBlast_TechSymposium_emergency_override_Evt070"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_role_target_filter_071",
            "role_target_filter_culturalfest",
            "WS_FANOUT_SHARD_ANNOUNCEMENTBLAST",
            "DesignCollective_AnnouncementBlast",
            97,
            2,
            2.05,
            89.0,
            "AnnouncementBlast_CulturalFest_role_target_filter_Evt071"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_read_receipt_rate_072",
            "read_receipt_rate_sportsleague",
            "BATCH_ASYNC_JOB_ANNOUNCEMENTBLAST",
            "CloudNativeChapter_AnnouncementBlast",
            156,
            3,
            1.0,
            92.4,
            "AnnouncementBlast_SportsLeague_read_receipt_rate_Evt072"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_schedule_quiet_hrs_073",
            "schedule_quiet_hrs_researchcolloquium",
            "SANDBOX_WEBHOOK_ANNOUNCEMENTBLAST",
            "EngineeringGuild_AnnouncementBlast",
            220,
            4,
            1.15,
            88.4,
            "AnnouncementBlast_ResearchColloquium_schedule_quiet_hrs_Evt073"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_pin_banner_ttl_074",
            "pin_banner_ttl_opensourceday",
            "PDF_RENDER_POOL_ANNOUNCEMENTBLAST",
            "CyberDefenseLab_AnnouncementBlast",
            284,
            5,
            1.3,
            83.4,
            "AnnouncementBlast_OpenSourceDay_pin_banner_ttl_Evt074"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_emergency_override_075",
            "emergency_override_keynoteplenary",
            "TX_PESSIMISTIC_ANNOUNCEMENTBLAST",
            "DebateUnion_AnnouncementBlast",
            73,
            1,
            1.45,
            95.9,
            "AnnouncementBlast_KeynotePlenary_emergency_override_Evt075"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_role_target_filter_076",
            "role_target_filter_paneldebate",
            "INDEX_COVERED_ANNOUNCEMENTBLAST",
            "DesignCollective_AnnouncementBlast",
            92,
            2,
            1.6,
            92.4,
            "AnnouncementBlast_PanelDebate_role_target_filter_Evt076"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_read_receipt_rate_077",
            "read_receipt_rate_campushackathon",
            "WS_FANOUT_SHARD_ANNOUNCEMENTBLAST",
            "CloudNativeChapter_AnnouncementBlast",
            121,
            3,
            1.75,
            89.0,
            "AnnouncementBlast_CampusHackathon_read_receipt_rate_Evt077"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_schedule_quiet_hrs_078",
            "schedule_quiet_hrs_workshoplab",
            "BATCH_ASYNC_JOB_ANNOUNCEMENTBLAST",
            "EngineeringGuild_AnnouncementBlast",
            180,
            4,
            1.9,
            92.4,
            "AnnouncementBlast_WorkshopLab_schedule_quiet_hrs_Evt078"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_pin_banner_ttl_079",
            "pin_banner_ttl_careerexpo",
            "SANDBOX_WEBHOOK_ANNOUNCEMENTBLAST",
            "CyberDefenseLab_AnnouncementBlast",
            244,
            5,
            2.05,
            88.4,
            "AnnouncementBlast_CareerExpo_pin_banner_ttl_Evt079"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_emergency_override_080",
            "emergency_override_alumnisummit",
            "PDF_RENDER_POOL_ANNOUNCEMENTBLAST",
            "DebateUnion_AnnouncementBlast",
            308,
            1,
            1.0,
            83.4,
            "AnnouncementBlast_AlumniSummit_emergency_override_Evt080"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_role_target_filter_081",
            "role_target_filter_founderpitch",
            "TX_PESSIMISTIC_ANNOUNCEMENTBLAST",
            "DesignCollective_AnnouncementBlast",
            97,
            2,
            1.15,
            95.9,
            "AnnouncementBlast_FounderPitch_role_target_filter_Evt081"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_read_receipt_rate_082",
            "read_receipt_rate_volunteerdrive",
            "INDEX_COVERED_ANNOUNCEMENTBLAST",
            "CloudNativeChapter_AnnouncementBlast",
            116,
            3,
            1.3,
            92.4,
            "AnnouncementBlast_VolunteerDrive_read_receipt_rate_Evt082"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_schedule_quiet_hrs_083",
            "schedule_quiet_hrs_cluborientation",
            "WS_FANOUT_SHARD_ANNOUNCEMENTBLAST",
            "EngineeringGuild_AnnouncementBlast",
            145,
            4,
            1.45,
            89.0,
            "AnnouncementBlast_ClubOrientation_schedule_quiet_hrs_Evt083"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_pin_banner_ttl_084",
            "pin_banner_ttl_certificationexam",
            "BATCH_ASYNC_JOB_ANNOUNCEMENTBLAST",
            "CyberDefenseLab_AnnouncementBlast",
            120,
            5,
            1.6,
            92.4,
            "AnnouncementBlast_CertificationExam_pin_banner_ttl_Evt084"
        ));
        return entries;
    }

    private static List<AnnouncementBlastPolicyRule> loadStageEpsilonPolicies() {
        List<AnnouncementBlastPolicyRule> entries = new ArrayList<>(22);
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_emergency_override_085",
            "emergency_override_volunteerdrive",
            "PDF_RENDER_POOL_ANNOUNCEMENTBLAST",
            "DataScienceClub_AnnouncementBlast",
            244,
            1,
            1.75,
            84.6,
            "AnnouncementBlast_VolunteerDrive_emergency_override_Evt085"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_role_target_filter_086",
            "role_target_filter_cluborientation",
            "TX_PESSIMISTIC_ANNOUNCEMENTBLAST",
            "AthleticsCouncil_AnnouncementBlast",
            33,
            2,
            1.9,
            97.0,
            "AnnouncementBlast_ClubOrientation_role_target_filter_Evt086"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_read_receipt_rate_087",
            "read_receipt_rate_certificationexam",
            "INDEX_COVERED_ANNOUNCEMENTBLAST",
            "FinTechForum_AnnouncementBlast",
            52,
            3,
            2.05,
            93.6,
            "AnnouncementBlast_CertificationExam_read_receipt_rate_Evt087"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_schedule_quiet_hrs_088",
            "schedule_quiet_hrs_techsymposium",
            "WS_FANOUT_SHARD_ANNOUNCEMENTBLAST",
            "EntrepreneurCell_AnnouncementBlast",
            81,
            4,
            1.0,
            90.2,
            "AnnouncementBlast_TechSymposium_schedule_quiet_hrs_Evt088"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_pin_banner_ttl_089",
            "pin_banner_ttl_culturalfest",
            "BATCH_ASYNC_JOB_ANNOUNCEMENTBLAST",
            "RoboticsSociety_AnnouncementBlast",
            140,
            5,
            1.15,
            86.4,
            "AnnouncementBlast_CulturalFest_pin_banner_ttl_Evt089"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_emergency_override_090",
            "emergency_override_sportsleague",
            "SANDBOX_WEBHOOK_ANNOUNCEMENTBLAST",
            "DataScienceClub_AnnouncementBlast",
            204,
            1,
            1.3,
            89.6,
            "AnnouncementBlast_SportsLeague_emergency_override_Evt090"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_role_target_filter_091",
            "role_target_filter_researchcolloquium",
            "PDF_RENDER_POOL_ANNOUNCEMENTBLAST",
            "AthleticsCouncil_AnnouncementBlast",
            268,
            2,
            1.45,
            84.6,
            "AnnouncementBlast_ResearchColloquium_role_target_filter_Evt091"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_read_receipt_rate_092",
            "read_receipt_rate_opensourceday",
            "TX_PESSIMISTIC_ANNOUNCEMENTBLAST",
            "FinTechForum_AnnouncementBlast",
            57,
            3,
            1.6,
            97.0,
            "AnnouncementBlast_OpenSourceDay_read_receipt_rate_Evt092"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_schedule_quiet_hrs_093",
            "schedule_quiet_hrs_keynoteplenary",
            "INDEX_COVERED_ANNOUNCEMENTBLAST",
            "EntrepreneurCell_AnnouncementBlast",
            76,
            4,
            1.75,
            93.6,
            "AnnouncementBlast_KeynotePlenary_schedule_quiet_hrs_Evt093"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_pin_banner_ttl_094",
            "pin_banner_ttl_paneldebate",
            "WS_FANOUT_SHARD_ANNOUNCEMENTBLAST",
            "RoboticsSociety_AnnouncementBlast",
            105,
            5,
            1.9,
            90.2,
            "AnnouncementBlast_PanelDebate_pin_banner_ttl_Evt094"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_emergency_override_095",
            "emergency_override_campushackathon",
            "BATCH_ASYNC_JOB_ANNOUNCEMENTBLAST",
            "DataScienceClub_AnnouncementBlast",
            164,
            1,
            2.05,
            86.4,
            "AnnouncementBlast_CampusHackathon_emergency_override_Evt095"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_role_target_filter_096",
            "role_target_filter_workshoplab",
            "SANDBOX_WEBHOOK_ANNOUNCEMENTBLAST",
            "AthleticsCouncil_AnnouncementBlast",
            228,
            2,
            1.0,
            89.6,
            "AnnouncementBlast_WorkshopLab_role_target_filter_Evt096"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_read_receipt_rate_097",
            "read_receipt_rate_careerexpo",
            "PDF_RENDER_POOL_ANNOUNCEMENTBLAST",
            "FinTechForum_AnnouncementBlast",
            292,
            3,
            1.15,
            84.6,
            "AnnouncementBlast_CareerExpo_read_receipt_rate_Evt097"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_schedule_quiet_hrs_098",
            "schedule_quiet_hrs_alumnisummit",
            "TX_PESSIMISTIC_ANNOUNCEMENTBLAST",
            "EntrepreneurCell_AnnouncementBlast",
            81,
            4,
            1.3,
            97.0,
            "AnnouncementBlast_AlumniSummit_schedule_quiet_hrs_Evt098"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_pin_banner_ttl_099",
            "pin_banner_ttl_founderpitch",
            "INDEX_COVERED_ANNOUNCEMENTBLAST",
            "RoboticsSociety_AnnouncementBlast",
            100,
            5,
            1.45,
            93.6,
            "AnnouncementBlast_FounderPitch_pin_banner_ttl_Evt099"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_emergency_override_100",
            "emergency_override_volunteerdrive",
            "WS_FANOUT_SHARD_ANNOUNCEMENTBLAST",
            "DataScienceClub_AnnouncementBlast",
            129,
            1,
            1.6,
            90.2,
            "AnnouncementBlast_VolunteerDrive_emergency_override_Evt100"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_role_target_filter_101",
            "role_target_filter_cluborientation",
            "BATCH_ASYNC_JOB_ANNOUNCEMENTBLAST",
            "AthleticsCouncil_AnnouncementBlast",
            188,
            2,
            1.75,
            86.4,
            "AnnouncementBlast_ClubOrientation_role_target_filter_Evt101"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_read_receipt_rate_102",
            "read_receipt_rate_certificationexam",
            "SANDBOX_WEBHOOK_ANNOUNCEMENTBLAST",
            "FinTechForum_AnnouncementBlast",
            252,
            3,
            1.9,
            89.6,
            "AnnouncementBlast_CertificationExam_read_receipt_rate_Evt102"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_schedule_quiet_hrs_103",
            "schedule_quiet_hrs_techsymposium",
            "PDF_RENDER_POOL_ANNOUNCEMENTBLAST",
            "EntrepreneurCell_AnnouncementBlast",
            316,
            4,
            2.05,
            84.6,
            "AnnouncementBlast_TechSymposium_schedule_quiet_hrs_Evt103"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_pin_banner_ttl_104",
            "pin_banner_ttl_culturalfest",
            "TX_PESSIMISTIC_ANNOUNCEMENTBLAST",
            "RoboticsSociety_AnnouncementBlast",
            105,
            5,
            1.0,
            97.0,
            "AnnouncementBlast_CulturalFest_pin_banner_ttl_Evt104"
        ));
        entries.add(new AnnouncementBlastPolicyRule(
            "es_announcement_blast_emergency_override_105",
            "emergency_override_sportsleague",
            "INDEX_COVERED_ANNOUNCEMENTBLAST",
            "DataScienceClub_AnnouncementBlast",
            40,
            1,
            1.15,
            93.6,
            "AnnouncementBlast_SportsLeague_emergency_override_Evt105"
        ));
        return entries;
    }

    public double computeAnnouncementBlastRoleTargetFilterSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AnnouncementBlast.role_target_filter");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeAnnouncementBlastReadReceiptRateSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AnnouncementBlast.read_receipt_rate");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeAnnouncementBlastScheduleQuietHrsSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AnnouncementBlast.schedule_quiet_hrs");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeAnnouncementBlastPinBannerTtlSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AnnouncementBlast.pin_banner_ttl");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeAnnouncementBlastEmergencyOverrideSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for AnnouncementBlast.emergency_override");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
