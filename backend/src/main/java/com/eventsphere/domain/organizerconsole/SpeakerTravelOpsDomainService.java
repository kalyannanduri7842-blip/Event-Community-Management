package com.eventsphere.domain.organizerconsole;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class SpeakerTravelOpsDomainService {

    public record SpeakerTravelOpsPolicyRule(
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

    public record SpeakerTravelOpsAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<SpeakerTravelOpsPolicyRule> violations
    ) {}

    private final Map<String, SpeakerTravelOpsPolicyRule> policyCatalog = new LinkedHashMap<>();

    public SpeakerTravelOpsDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<SpeakerTravelOpsPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public SpeakerTravelOpsAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<SpeakerTravelOpsPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new SpeakerTravelOpsAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<SpeakerTravelOpsPolicyRule> loadStageAlphaPolicies() {
        List<SpeakerTravelOpsPolicyRule> entries = new ArrayList<>(22);
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_av_slide_received_001",
            "av_slide_received_techsymposium",
            "INDEX_COVERED_SPEAKERTRAVELOPS",
            "RoboticsSociety_SpeakerTravelOps",
            44,
            2,
            1.15,
            96.0,
            "SpeakerTravelOps_TechSymposium_av_slide_received_Evt001"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_greenroom_slot_002",
            "greenroom_slot_culturalfest",
            "WS_FANOUT_SHARD_SPEAKERTRAVELOPS",
            "DataScienceClub_SpeakerTravelOps",
            73,
            3,
            1.3,
            92.6,
            "SpeakerTravelOps_CulturalFest_greenroom_slot_Evt002"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_honorarium_tds_003",
            "honorarium_tds_sportsleague",
            "BATCH_ASYNC_JOB_SPEAKERTRAVELOPS",
            "AthleticsCouncil_SpeakerTravelOps",
            132,
            4,
            1.45,
            88.8,
            "SpeakerTravelOps_SportsLeague_honorarium_tds_Evt003"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_nda_recording_ok_004",
            "nda_recording_ok_researchcolloquium",
            "SANDBOX_WEBHOOK_SPEAKERTRAVELOPS",
            "FinTechForum_SpeakerTravelOps",
            196,
            5,
            1.6,
            84.8,
            "SpeakerTravelOps_ResearchColloquium_nda_recording_ok_Evt004"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_backup_host_assign_005",
            "backup_host_assign_opensourceday",
            "PDF_RENDER_POOL_SPEAKERTRAVELOPS",
            "EntrepreneurCell_SpeakerTravelOps",
            260,
            1,
            1.75,
            79.8,
            "SpeakerTravelOps_OpenSourceDay_backup_host_assign_Evt005"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_av_slide_received_006",
            "av_slide_received_keynoteplenary",
            "TX_PESSIMISTIC_SPEAKERTRAVELOPS",
            "RoboticsSociety_SpeakerTravelOps",
            49,
            2,
            1.9,
            97.0,
            "SpeakerTravelOps_KeynotePlenary_av_slide_received_Evt006"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_greenroom_slot_007",
            "greenroom_slot_paneldebate",
            "INDEX_COVERED_SPEAKERTRAVELOPS",
            "DataScienceClub_SpeakerTravelOps",
            68,
            3,
            2.05,
            96.0,
            "SpeakerTravelOps_PanelDebate_greenroom_slot_Evt007"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_honorarium_tds_008",
            "honorarium_tds_campushackathon",
            "WS_FANOUT_SHARD_SPEAKERTRAVELOPS",
            "AthleticsCouncil_SpeakerTravelOps",
            97,
            4,
            1.0,
            92.6,
            "SpeakerTravelOps_CampusHackathon_honorarium_tds_Evt008"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_nda_recording_ok_009",
            "nda_recording_ok_workshoplab",
            "BATCH_ASYNC_JOB_SPEAKERTRAVELOPS",
            "FinTechForum_SpeakerTravelOps",
            156,
            5,
            1.15,
            88.8,
            "SpeakerTravelOps_WorkshopLab_nda_recording_ok_Evt009"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_backup_host_assign_010",
            "backup_host_assign_careerexpo",
            "SANDBOX_WEBHOOK_SPEAKERTRAVELOPS",
            "EntrepreneurCell_SpeakerTravelOps",
            220,
            1,
            1.3,
            84.8,
            "SpeakerTravelOps_CareerExpo_backup_host_assign_Evt010"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_av_slide_received_011",
            "av_slide_received_alumnisummit",
            "PDF_RENDER_POOL_SPEAKERTRAVELOPS",
            "RoboticsSociety_SpeakerTravelOps",
            284,
            2,
            1.45,
            79.8,
            "SpeakerTravelOps_AlumniSummit_av_slide_received_Evt011"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_greenroom_slot_012",
            "greenroom_slot_founderpitch",
            "TX_PESSIMISTIC_SPEAKERTRAVELOPS",
            "DataScienceClub_SpeakerTravelOps",
            73,
            3,
            1.6,
            97.0,
            "SpeakerTravelOps_FounderPitch_greenroom_slot_Evt012"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_honorarium_tds_013",
            "honorarium_tds_volunteerdrive",
            "INDEX_COVERED_SPEAKERTRAVELOPS",
            "AthleticsCouncil_SpeakerTravelOps",
            92,
            4,
            1.75,
            96.0,
            "SpeakerTravelOps_VolunteerDrive_honorarium_tds_Evt013"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_nda_recording_ok_014",
            "nda_recording_ok_cluborientation",
            "WS_FANOUT_SHARD_SPEAKERTRAVELOPS",
            "FinTechForum_SpeakerTravelOps",
            121,
            5,
            1.9,
            92.6,
            "SpeakerTravelOps_ClubOrientation_nda_recording_ok_Evt014"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_backup_host_assign_015",
            "backup_host_assign_certificationexam",
            "BATCH_ASYNC_JOB_SPEAKERTRAVELOPS",
            "EntrepreneurCell_SpeakerTravelOps",
            180,
            1,
            2.05,
            88.8,
            "SpeakerTravelOps_CertificationExam_backup_host_assign_Evt015"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_av_slide_received_016",
            "av_slide_received_techsymposium",
            "SANDBOX_WEBHOOK_SPEAKERTRAVELOPS",
            "RoboticsSociety_SpeakerTravelOps",
            244,
            2,
            1.0,
            84.8,
            "SpeakerTravelOps_TechSymposium_av_slide_received_Evt016"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_greenroom_slot_017",
            "greenroom_slot_culturalfest",
            "PDF_RENDER_POOL_SPEAKERTRAVELOPS",
            "DataScienceClub_SpeakerTravelOps",
            308,
            3,
            1.15,
            79.8,
            "SpeakerTravelOps_CulturalFest_greenroom_slot_Evt017"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_honorarium_tds_018",
            "honorarium_tds_sportsleague",
            "TX_PESSIMISTIC_SPEAKERTRAVELOPS",
            "AthleticsCouncil_SpeakerTravelOps",
            97,
            4,
            1.3,
            97.0,
            "SpeakerTravelOps_SportsLeague_honorarium_tds_Evt018"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_nda_recording_ok_019",
            "nda_recording_ok_researchcolloquium",
            "INDEX_COVERED_SPEAKERTRAVELOPS",
            "FinTechForum_SpeakerTravelOps",
            116,
            5,
            1.45,
            96.0,
            "SpeakerTravelOps_ResearchColloquium_nda_recording_ok_Evt019"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_backup_host_assign_020",
            "backup_host_assign_opensourceday",
            "WS_FANOUT_SHARD_SPEAKERTRAVELOPS",
            "EntrepreneurCell_SpeakerTravelOps",
            145,
            1,
            1.6,
            92.6,
            "SpeakerTravelOps_OpenSourceDay_backup_host_assign_Evt020"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_av_slide_received_021",
            "av_slide_received_keynoteplenary",
            "BATCH_ASYNC_JOB_SPEAKERTRAVELOPS",
            "RoboticsSociety_SpeakerTravelOps",
            120,
            2,
            1.75,
            88.8,
            "SpeakerTravelOps_KeynotePlenary_av_slide_received_Evt021"
        ));
        return entries;
    }

    private static List<SpeakerTravelOpsPolicyRule> loadStageBetaPolicies() {
        List<SpeakerTravelOpsPolicyRule> entries = new ArrayList<>(22);
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_greenroom_slot_022",
            "greenroom_slot_researchcolloquium",
            "PDF_RENDER_POOL_SPEAKERTRAVELOPS",
            "DesignCollective_SpeakerTravelOps",
            244,
            3,
            1.9,
            81.0,
            "SpeakerTravelOps_ResearchColloquium_greenroom_slot_Evt022"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_honorarium_tds_023",
            "honorarium_tds_opensourceday",
            "TX_PESSIMISTIC_SPEAKERTRAVELOPS",
            "CloudNativeChapter_SpeakerTravelOps",
            33,
            4,
            2.05,
            93.5,
            "SpeakerTravelOps_OpenSourceDay_honorarium_tds_Evt023"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_nda_recording_ok_024",
            "nda_recording_ok_keynoteplenary",
            "INDEX_COVERED_SPEAKERTRAVELOPS",
            "EngineeringGuild_SpeakerTravelOps",
            52,
            5,
            1.0,
            97.0,
            "SpeakerTravelOps_KeynotePlenary_nda_recording_ok_Evt024"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_backup_host_assign_025",
            "backup_host_assign_paneldebate",
            "WS_FANOUT_SHARD_SPEAKERTRAVELOPS",
            "CyberDefenseLab_SpeakerTravelOps",
            81,
            1,
            1.15,
            93.8,
            "SpeakerTravelOps_PanelDebate_backup_host_assign_Evt025"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_av_slide_received_026",
            "av_slide_received_campushackathon",
            "BATCH_ASYNC_JOB_SPEAKERTRAVELOPS",
            "DebateUnion_SpeakerTravelOps",
            140,
            2,
            1.3,
            90.0,
            "SpeakerTravelOps_CampusHackathon_av_slide_received_Evt026"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_greenroom_slot_027",
            "greenroom_slot_workshoplab",
            "SANDBOX_WEBHOOK_SPEAKERTRAVELOPS",
            "DesignCollective_SpeakerTravelOps",
            204,
            3,
            1.45,
            86.0,
            "SpeakerTravelOps_WorkshopLab_greenroom_slot_Evt027"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_honorarium_tds_028",
            "honorarium_tds_careerexpo",
            "PDF_RENDER_POOL_SPEAKERTRAVELOPS",
            "CloudNativeChapter_SpeakerTravelOps",
            268,
            4,
            1.6,
            81.0,
            "SpeakerTravelOps_CareerExpo_honorarium_tds_Evt028"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_nda_recording_ok_029",
            "nda_recording_ok_alumnisummit",
            "TX_PESSIMISTIC_SPEAKERTRAVELOPS",
            "EngineeringGuild_SpeakerTravelOps",
            57,
            5,
            1.75,
            93.5,
            "SpeakerTravelOps_AlumniSummit_nda_recording_ok_Evt029"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_backup_host_assign_030",
            "backup_host_assign_founderpitch",
            "INDEX_COVERED_SPEAKERTRAVELOPS",
            "CyberDefenseLab_SpeakerTravelOps",
            76,
            1,
            1.9,
            97.0,
            "SpeakerTravelOps_FounderPitch_backup_host_assign_Evt030"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_av_slide_received_031",
            "av_slide_received_volunteerdrive",
            "WS_FANOUT_SHARD_SPEAKERTRAVELOPS",
            "DebateUnion_SpeakerTravelOps",
            105,
            2,
            2.05,
            93.8,
            "SpeakerTravelOps_VolunteerDrive_av_slide_received_Evt031"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_greenroom_slot_032",
            "greenroom_slot_cluborientation",
            "BATCH_ASYNC_JOB_SPEAKERTRAVELOPS",
            "DesignCollective_SpeakerTravelOps",
            164,
            3,
            1.0,
            90.0,
            "SpeakerTravelOps_ClubOrientation_greenroom_slot_Evt032"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_honorarium_tds_033",
            "honorarium_tds_certificationexam",
            "SANDBOX_WEBHOOK_SPEAKERTRAVELOPS",
            "CloudNativeChapter_SpeakerTravelOps",
            228,
            4,
            1.15,
            86.0,
            "SpeakerTravelOps_CertificationExam_honorarium_tds_Evt033"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_nda_recording_ok_034",
            "nda_recording_ok_techsymposium",
            "PDF_RENDER_POOL_SPEAKERTRAVELOPS",
            "EngineeringGuild_SpeakerTravelOps",
            292,
            5,
            1.3,
            81.0,
            "SpeakerTravelOps_TechSymposium_nda_recording_ok_Evt034"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_backup_host_assign_035",
            "backup_host_assign_culturalfest",
            "TX_PESSIMISTIC_SPEAKERTRAVELOPS",
            "CyberDefenseLab_SpeakerTravelOps",
            81,
            1,
            1.45,
            93.5,
            "SpeakerTravelOps_CulturalFest_backup_host_assign_Evt035"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_av_slide_received_036",
            "av_slide_received_sportsleague",
            "INDEX_COVERED_SPEAKERTRAVELOPS",
            "DebateUnion_SpeakerTravelOps",
            100,
            2,
            1.6,
            97.0,
            "SpeakerTravelOps_SportsLeague_av_slide_received_Evt036"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_greenroom_slot_037",
            "greenroom_slot_researchcolloquium",
            "WS_FANOUT_SHARD_SPEAKERTRAVELOPS",
            "DesignCollective_SpeakerTravelOps",
            129,
            3,
            1.75,
            93.8,
            "SpeakerTravelOps_ResearchColloquium_greenroom_slot_Evt037"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_honorarium_tds_038",
            "honorarium_tds_opensourceday",
            "BATCH_ASYNC_JOB_SPEAKERTRAVELOPS",
            "CloudNativeChapter_SpeakerTravelOps",
            188,
            4,
            1.9,
            90.0,
            "SpeakerTravelOps_OpenSourceDay_honorarium_tds_Evt038"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_nda_recording_ok_039",
            "nda_recording_ok_keynoteplenary",
            "SANDBOX_WEBHOOK_SPEAKERTRAVELOPS",
            "EngineeringGuild_SpeakerTravelOps",
            252,
            5,
            2.05,
            86.0,
            "SpeakerTravelOps_KeynotePlenary_nda_recording_ok_Evt039"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_backup_host_assign_040",
            "backup_host_assign_paneldebate",
            "PDF_RENDER_POOL_SPEAKERTRAVELOPS",
            "CyberDefenseLab_SpeakerTravelOps",
            316,
            1,
            1.0,
            81.0,
            "SpeakerTravelOps_PanelDebate_backup_host_assign_Evt040"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_av_slide_received_041",
            "av_slide_received_campushackathon",
            "TX_PESSIMISTIC_SPEAKERTRAVELOPS",
            "DebateUnion_SpeakerTravelOps",
            105,
            2,
            1.15,
            93.5,
            "SpeakerTravelOps_CampusHackathon_av_slide_received_Evt041"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_greenroom_slot_042",
            "greenroom_slot_workshoplab",
            "INDEX_COVERED_SPEAKERTRAVELOPS",
            "DesignCollective_SpeakerTravelOps",
            40,
            3,
            1.3,
            97.0,
            "SpeakerTravelOps_WorkshopLab_greenroom_slot_Evt042"
        ));
        return entries;
    }

    private static List<SpeakerTravelOpsPolicyRule> loadStageGammaPolicies() {
        List<SpeakerTravelOpsPolicyRule> entries = new ArrayList<>(22);
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_honorarium_tds_043",
            "honorarium_tds_paneldebate",
            "BATCH_ASYNC_JOB_SPEAKERTRAVELOPS",
            "FinTechForum_SpeakerTravelOps",
            124,
            4,
            1.45,
            91.2,
            "SpeakerTravelOps_PanelDebate_honorarium_tds_Evt043"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_nda_recording_ok_044",
            "nda_recording_ok_campushackathon",
            "SANDBOX_WEBHOOK_SPEAKERTRAVELOPS",
            "EntrepreneurCell_SpeakerTravelOps",
            188,
            5,
            1.6,
            87.2,
            "SpeakerTravelOps_CampusHackathon_nda_recording_ok_Evt044"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_backup_host_assign_045",
            "backup_host_assign_workshoplab",
            "PDF_RENDER_POOL_SPEAKERTRAVELOPS",
            "RoboticsSociety_SpeakerTravelOps",
            252,
            1,
            1.75,
            82.2,
            "SpeakerTravelOps_WorkshopLab_backup_host_assign_Evt045"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_av_slide_received_046",
            "av_slide_received_careerexpo",
            "TX_PESSIMISTIC_SPEAKERTRAVELOPS",
            "DataScienceClub_SpeakerTravelOps",
            41,
            2,
            1.9,
            94.7,
            "SpeakerTravelOps_CareerExpo_av_slide_received_Evt046"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_greenroom_slot_047",
            "greenroom_slot_alumnisummit",
            "INDEX_COVERED_SPEAKERTRAVELOPS",
            "AthleticsCouncil_SpeakerTravelOps",
            60,
            3,
            2.05,
            91.2,
            "SpeakerTravelOps_AlumniSummit_greenroom_slot_Evt047"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_honorarium_tds_048",
            "honorarium_tds_founderpitch",
            "WS_FANOUT_SHARD_SPEAKERTRAVELOPS",
            "FinTechForum_SpeakerTravelOps",
            89,
            4,
            1.0,
            95.0,
            "SpeakerTravelOps_FounderPitch_honorarium_tds_Evt048"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_nda_recording_ok_049",
            "nda_recording_ok_volunteerdrive",
            "BATCH_ASYNC_JOB_SPEAKERTRAVELOPS",
            "EntrepreneurCell_SpeakerTravelOps",
            148,
            5,
            1.15,
            91.2,
            "SpeakerTravelOps_VolunteerDrive_nda_recording_ok_Evt049"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_backup_host_assign_050",
            "backup_host_assign_cluborientation",
            "SANDBOX_WEBHOOK_SPEAKERTRAVELOPS",
            "RoboticsSociety_SpeakerTravelOps",
            212,
            1,
            1.3,
            87.2,
            "SpeakerTravelOps_ClubOrientation_backup_host_assign_Evt050"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_av_slide_received_051",
            "av_slide_received_certificationexam",
            "PDF_RENDER_POOL_SPEAKERTRAVELOPS",
            "DataScienceClub_SpeakerTravelOps",
            276,
            2,
            1.45,
            82.2,
            "SpeakerTravelOps_CertificationExam_av_slide_received_Evt051"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_greenroom_slot_052",
            "greenroom_slot_techsymposium",
            "TX_PESSIMISTIC_SPEAKERTRAVELOPS",
            "AthleticsCouncil_SpeakerTravelOps",
            65,
            3,
            1.6,
            94.7,
            "SpeakerTravelOps_TechSymposium_greenroom_slot_Evt052"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_honorarium_tds_053",
            "honorarium_tds_culturalfest",
            "INDEX_COVERED_SPEAKERTRAVELOPS",
            "FinTechForum_SpeakerTravelOps",
            84,
            4,
            1.75,
            91.2,
            "SpeakerTravelOps_CulturalFest_honorarium_tds_Evt053"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_nda_recording_ok_054",
            "nda_recording_ok_sportsleague",
            "WS_FANOUT_SHARD_SPEAKERTRAVELOPS",
            "EntrepreneurCell_SpeakerTravelOps",
            113,
            5,
            1.9,
            95.0,
            "SpeakerTravelOps_SportsLeague_nda_recording_ok_Evt054"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_backup_host_assign_055",
            "backup_host_assign_researchcolloquium",
            "BATCH_ASYNC_JOB_SPEAKERTRAVELOPS",
            "RoboticsSociety_SpeakerTravelOps",
            172,
            1,
            2.05,
            91.2,
            "SpeakerTravelOps_ResearchColloquium_backup_host_assign_Evt055"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_av_slide_received_056",
            "av_slide_received_opensourceday",
            "SANDBOX_WEBHOOK_SPEAKERTRAVELOPS",
            "DataScienceClub_SpeakerTravelOps",
            236,
            2,
            1.0,
            87.2,
            "SpeakerTravelOps_OpenSourceDay_av_slide_received_Evt056"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_greenroom_slot_057",
            "greenroom_slot_keynoteplenary",
            "PDF_RENDER_POOL_SPEAKERTRAVELOPS",
            "AthleticsCouncil_SpeakerTravelOps",
            300,
            3,
            1.15,
            82.2,
            "SpeakerTravelOps_KeynotePlenary_greenroom_slot_Evt057"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_honorarium_tds_058",
            "honorarium_tds_paneldebate",
            "TX_PESSIMISTIC_SPEAKERTRAVELOPS",
            "FinTechForum_SpeakerTravelOps",
            89,
            4,
            1.3,
            94.7,
            "SpeakerTravelOps_PanelDebate_honorarium_tds_Evt058"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_nda_recording_ok_059",
            "nda_recording_ok_campushackathon",
            "INDEX_COVERED_SPEAKERTRAVELOPS",
            "EntrepreneurCell_SpeakerTravelOps",
            108,
            5,
            1.45,
            91.2,
            "SpeakerTravelOps_CampusHackathon_nda_recording_ok_Evt059"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_backup_host_assign_060",
            "backup_host_assign_workshoplab",
            "WS_FANOUT_SHARD_SPEAKERTRAVELOPS",
            "RoboticsSociety_SpeakerTravelOps",
            137,
            1,
            1.6,
            95.0,
            "SpeakerTravelOps_WorkshopLab_backup_host_assign_Evt060"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_av_slide_received_061",
            "av_slide_received_careerexpo",
            "BATCH_ASYNC_JOB_SPEAKERTRAVELOPS",
            "DataScienceClub_SpeakerTravelOps",
            196,
            2,
            1.75,
            91.2,
            "SpeakerTravelOps_CareerExpo_av_slide_received_Evt061"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_greenroom_slot_062",
            "greenroom_slot_alumnisummit",
            "SANDBOX_WEBHOOK_SPEAKERTRAVELOPS",
            "AthleticsCouncil_SpeakerTravelOps",
            260,
            3,
            1.9,
            87.2,
            "SpeakerTravelOps_AlumniSummit_greenroom_slot_Evt062"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_honorarium_tds_063",
            "honorarium_tds_founderpitch",
            "PDF_RENDER_POOL_SPEAKERTRAVELOPS",
            "FinTechForum_SpeakerTravelOps",
            240,
            4,
            2.05,
            82.2,
            "SpeakerTravelOps_FounderPitch_honorarium_tds_Evt063"
        ));
        return entries;
    }

    private static List<SpeakerTravelOpsPolicyRule> loadStageDeltaPolicies() {
        List<SpeakerTravelOpsPolicyRule> entries = new ArrayList<>(22);
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_nda_recording_ok_064",
            "nda_recording_ok_careerexpo",
            "INDEX_COVERED_SPEAKERTRAVELOPS",
            "CyberDefenseLab_SpeakerTravelOps",
            44,
            5,
            1.0,
            92.4,
            "SpeakerTravelOps_CareerExpo_nda_recording_ok_Evt064"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_backup_host_assign_065",
            "backup_host_assign_alumnisummit",
            "WS_FANOUT_SHARD_SPEAKERTRAVELOPS",
            "DebateUnion_SpeakerTravelOps",
            73,
            1,
            1.15,
            89.0,
            "SpeakerTravelOps_AlumniSummit_backup_host_assign_Evt065"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_av_slide_received_066",
            "av_slide_received_founderpitch",
            "BATCH_ASYNC_JOB_SPEAKERTRAVELOPS",
            "DesignCollective_SpeakerTravelOps",
            132,
            2,
            1.3,
            92.4,
            "SpeakerTravelOps_FounderPitch_av_slide_received_Evt066"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_greenroom_slot_067",
            "greenroom_slot_volunteerdrive",
            "SANDBOX_WEBHOOK_SPEAKERTRAVELOPS",
            "CloudNativeChapter_SpeakerTravelOps",
            196,
            3,
            1.45,
            88.4,
            "SpeakerTravelOps_VolunteerDrive_greenroom_slot_Evt067"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_honorarium_tds_068",
            "honorarium_tds_cluborientation",
            "PDF_RENDER_POOL_SPEAKERTRAVELOPS",
            "EngineeringGuild_SpeakerTravelOps",
            260,
            4,
            1.6,
            83.4,
            "SpeakerTravelOps_ClubOrientation_honorarium_tds_Evt068"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_nda_recording_ok_069",
            "nda_recording_ok_certificationexam",
            "TX_PESSIMISTIC_SPEAKERTRAVELOPS",
            "CyberDefenseLab_SpeakerTravelOps",
            49,
            5,
            1.75,
            95.9,
            "SpeakerTravelOps_CertificationExam_nda_recording_ok_Evt069"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_backup_host_assign_070",
            "backup_host_assign_techsymposium",
            "INDEX_COVERED_SPEAKERTRAVELOPS",
            "DebateUnion_SpeakerTravelOps",
            68,
            1,
            1.9,
            92.4,
            "SpeakerTravelOps_TechSymposium_backup_host_assign_Evt070"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_av_slide_received_071",
            "av_slide_received_culturalfest",
            "WS_FANOUT_SHARD_SPEAKERTRAVELOPS",
            "DesignCollective_SpeakerTravelOps",
            97,
            2,
            2.05,
            89.0,
            "SpeakerTravelOps_CulturalFest_av_slide_received_Evt071"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_greenroom_slot_072",
            "greenroom_slot_sportsleague",
            "BATCH_ASYNC_JOB_SPEAKERTRAVELOPS",
            "CloudNativeChapter_SpeakerTravelOps",
            156,
            3,
            1.0,
            92.4,
            "SpeakerTravelOps_SportsLeague_greenroom_slot_Evt072"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_honorarium_tds_073",
            "honorarium_tds_researchcolloquium",
            "SANDBOX_WEBHOOK_SPEAKERTRAVELOPS",
            "EngineeringGuild_SpeakerTravelOps",
            220,
            4,
            1.15,
            88.4,
            "SpeakerTravelOps_ResearchColloquium_honorarium_tds_Evt073"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_nda_recording_ok_074",
            "nda_recording_ok_opensourceday",
            "PDF_RENDER_POOL_SPEAKERTRAVELOPS",
            "CyberDefenseLab_SpeakerTravelOps",
            284,
            5,
            1.3,
            83.4,
            "SpeakerTravelOps_OpenSourceDay_nda_recording_ok_Evt074"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_backup_host_assign_075",
            "backup_host_assign_keynoteplenary",
            "TX_PESSIMISTIC_SPEAKERTRAVELOPS",
            "DebateUnion_SpeakerTravelOps",
            73,
            1,
            1.45,
            95.9,
            "SpeakerTravelOps_KeynotePlenary_backup_host_assign_Evt075"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_av_slide_received_076",
            "av_slide_received_paneldebate",
            "INDEX_COVERED_SPEAKERTRAVELOPS",
            "DesignCollective_SpeakerTravelOps",
            92,
            2,
            1.6,
            92.4,
            "SpeakerTravelOps_PanelDebate_av_slide_received_Evt076"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_greenroom_slot_077",
            "greenroom_slot_campushackathon",
            "WS_FANOUT_SHARD_SPEAKERTRAVELOPS",
            "CloudNativeChapter_SpeakerTravelOps",
            121,
            3,
            1.75,
            89.0,
            "SpeakerTravelOps_CampusHackathon_greenroom_slot_Evt077"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_honorarium_tds_078",
            "honorarium_tds_workshoplab",
            "BATCH_ASYNC_JOB_SPEAKERTRAVELOPS",
            "EngineeringGuild_SpeakerTravelOps",
            180,
            4,
            1.9,
            92.4,
            "SpeakerTravelOps_WorkshopLab_honorarium_tds_Evt078"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_nda_recording_ok_079",
            "nda_recording_ok_careerexpo",
            "SANDBOX_WEBHOOK_SPEAKERTRAVELOPS",
            "CyberDefenseLab_SpeakerTravelOps",
            244,
            5,
            2.05,
            88.4,
            "SpeakerTravelOps_CareerExpo_nda_recording_ok_Evt079"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_backup_host_assign_080",
            "backup_host_assign_alumnisummit",
            "PDF_RENDER_POOL_SPEAKERTRAVELOPS",
            "DebateUnion_SpeakerTravelOps",
            308,
            1,
            1.0,
            83.4,
            "SpeakerTravelOps_AlumniSummit_backup_host_assign_Evt080"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_av_slide_received_081",
            "av_slide_received_founderpitch",
            "TX_PESSIMISTIC_SPEAKERTRAVELOPS",
            "DesignCollective_SpeakerTravelOps",
            97,
            2,
            1.15,
            95.9,
            "SpeakerTravelOps_FounderPitch_av_slide_received_Evt081"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_greenroom_slot_082",
            "greenroom_slot_volunteerdrive",
            "INDEX_COVERED_SPEAKERTRAVELOPS",
            "CloudNativeChapter_SpeakerTravelOps",
            116,
            3,
            1.3,
            92.4,
            "SpeakerTravelOps_VolunteerDrive_greenroom_slot_Evt082"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_honorarium_tds_083",
            "honorarium_tds_cluborientation",
            "WS_FANOUT_SHARD_SPEAKERTRAVELOPS",
            "EngineeringGuild_SpeakerTravelOps",
            145,
            4,
            1.45,
            89.0,
            "SpeakerTravelOps_ClubOrientation_honorarium_tds_Evt083"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_nda_recording_ok_084",
            "nda_recording_ok_certificationexam",
            "BATCH_ASYNC_JOB_SPEAKERTRAVELOPS",
            "CyberDefenseLab_SpeakerTravelOps",
            120,
            5,
            1.6,
            92.4,
            "SpeakerTravelOps_CertificationExam_nda_recording_ok_Evt084"
        ));
        return entries;
    }

    private static List<SpeakerTravelOpsPolicyRule> loadStageEpsilonPolicies() {
        List<SpeakerTravelOpsPolicyRule> entries = new ArrayList<>(22);
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_backup_host_assign_085",
            "backup_host_assign_volunteerdrive",
            "PDF_RENDER_POOL_SPEAKERTRAVELOPS",
            "DataScienceClub_SpeakerTravelOps",
            244,
            1,
            1.75,
            84.6,
            "SpeakerTravelOps_VolunteerDrive_backup_host_assign_Evt085"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_av_slide_received_086",
            "av_slide_received_cluborientation",
            "TX_PESSIMISTIC_SPEAKERTRAVELOPS",
            "AthleticsCouncil_SpeakerTravelOps",
            33,
            2,
            1.9,
            97.0,
            "SpeakerTravelOps_ClubOrientation_av_slide_received_Evt086"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_greenroom_slot_087",
            "greenroom_slot_certificationexam",
            "INDEX_COVERED_SPEAKERTRAVELOPS",
            "FinTechForum_SpeakerTravelOps",
            52,
            3,
            2.05,
            93.6,
            "SpeakerTravelOps_CertificationExam_greenroom_slot_Evt087"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_honorarium_tds_088",
            "honorarium_tds_techsymposium",
            "WS_FANOUT_SHARD_SPEAKERTRAVELOPS",
            "EntrepreneurCell_SpeakerTravelOps",
            81,
            4,
            1.0,
            90.2,
            "SpeakerTravelOps_TechSymposium_honorarium_tds_Evt088"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_nda_recording_ok_089",
            "nda_recording_ok_culturalfest",
            "BATCH_ASYNC_JOB_SPEAKERTRAVELOPS",
            "RoboticsSociety_SpeakerTravelOps",
            140,
            5,
            1.15,
            86.4,
            "SpeakerTravelOps_CulturalFest_nda_recording_ok_Evt089"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_backup_host_assign_090",
            "backup_host_assign_sportsleague",
            "SANDBOX_WEBHOOK_SPEAKERTRAVELOPS",
            "DataScienceClub_SpeakerTravelOps",
            204,
            1,
            1.3,
            89.6,
            "SpeakerTravelOps_SportsLeague_backup_host_assign_Evt090"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_av_slide_received_091",
            "av_slide_received_researchcolloquium",
            "PDF_RENDER_POOL_SPEAKERTRAVELOPS",
            "AthleticsCouncil_SpeakerTravelOps",
            268,
            2,
            1.45,
            84.6,
            "SpeakerTravelOps_ResearchColloquium_av_slide_received_Evt091"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_greenroom_slot_092",
            "greenroom_slot_opensourceday",
            "TX_PESSIMISTIC_SPEAKERTRAVELOPS",
            "FinTechForum_SpeakerTravelOps",
            57,
            3,
            1.6,
            97.0,
            "SpeakerTravelOps_OpenSourceDay_greenroom_slot_Evt092"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_honorarium_tds_093",
            "honorarium_tds_keynoteplenary",
            "INDEX_COVERED_SPEAKERTRAVELOPS",
            "EntrepreneurCell_SpeakerTravelOps",
            76,
            4,
            1.75,
            93.6,
            "SpeakerTravelOps_KeynotePlenary_honorarium_tds_Evt093"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_nda_recording_ok_094",
            "nda_recording_ok_paneldebate",
            "WS_FANOUT_SHARD_SPEAKERTRAVELOPS",
            "RoboticsSociety_SpeakerTravelOps",
            105,
            5,
            1.9,
            90.2,
            "SpeakerTravelOps_PanelDebate_nda_recording_ok_Evt094"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_backup_host_assign_095",
            "backup_host_assign_campushackathon",
            "BATCH_ASYNC_JOB_SPEAKERTRAVELOPS",
            "DataScienceClub_SpeakerTravelOps",
            164,
            1,
            2.05,
            86.4,
            "SpeakerTravelOps_CampusHackathon_backup_host_assign_Evt095"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_av_slide_received_096",
            "av_slide_received_workshoplab",
            "SANDBOX_WEBHOOK_SPEAKERTRAVELOPS",
            "AthleticsCouncil_SpeakerTravelOps",
            228,
            2,
            1.0,
            89.6,
            "SpeakerTravelOps_WorkshopLab_av_slide_received_Evt096"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_greenroom_slot_097",
            "greenroom_slot_careerexpo",
            "PDF_RENDER_POOL_SPEAKERTRAVELOPS",
            "FinTechForum_SpeakerTravelOps",
            292,
            3,
            1.15,
            84.6,
            "SpeakerTravelOps_CareerExpo_greenroom_slot_Evt097"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_honorarium_tds_098",
            "honorarium_tds_alumnisummit",
            "TX_PESSIMISTIC_SPEAKERTRAVELOPS",
            "EntrepreneurCell_SpeakerTravelOps",
            81,
            4,
            1.3,
            97.0,
            "SpeakerTravelOps_AlumniSummit_honorarium_tds_Evt098"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_nda_recording_ok_099",
            "nda_recording_ok_founderpitch",
            "INDEX_COVERED_SPEAKERTRAVELOPS",
            "RoboticsSociety_SpeakerTravelOps",
            100,
            5,
            1.45,
            93.6,
            "SpeakerTravelOps_FounderPitch_nda_recording_ok_Evt099"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_backup_host_assign_100",
            "backup_host_assign_volunteerdrive",
            "WS_FANOUT_SHARD_SPEAKERTRAVELOPS",
            "DataScienceClub_SpeakerTravelOps",
            129,
            1,
            1.6,
            90.2,
            "SpeakerTravelOps_VolunteerDrive_backup_host_assign_Evt100"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_av_slide_received_101",
            "av_slide_received_cluborientation",
            "BATCH_ASYNC_JOB_SPEAKERTRAVELOPS",
            "AthleticsCouncil_SpeakerTravelOps",
            188,
            2,
            1.75,
            86.4,
            "SpeakerTravelOps_ClubOrientation_av_slide_received_Evt101"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_greenroom_slot_102",
            "greenroom_slot_certificationexam",
            "SANDBOX_WEBHOOK_SPEAKERTRAVELOPS",
            "FinTechForum_SpeakerTravelOps",
            252,
            3,
            1.9,
            89.6,
            "SpeakerTravelOps_CertificationExam_greenroom_slot_Evt102"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_honorarium_tds_103",
            "honorarium_tds_techsymposium",
            "PDF_RENDER_POOL_SPEAKERTRAVELOPS",
            "EntrepreneurCell_SpeakerTravelOps",
            316,
            4,
            2.05,
            84.6,
            "SpeakerTravelOps_TechSymposium_honorarium_tds_Evt103"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_nda_recording_ok_104",
            "nda_recording_ok_culturalfest",
            "TX_PESSIMISTIC_SPEAKERTRAVELOPS",
            "RoboticsSociety_SpeakerTravelOps",
            105,
            5,
            1.0,
            97.0,
            "SpeakerTravelOps_CulturalFest_nda_recording_ok_Evt104"
        ));
        entries.add(new SpeakerTravelOpsPolicyRule(
            "es_speaker_travel_ops_backup_host_assign_105",
            "backup_host_assign_sportsleague",
            "INDEX_COVERED_SPEAKERTRAVELOPS",
            "DataScienceClub_SpeakerTravelOps",
            40,
            1,
            1.15,
            93.6,
            "SpeakerTravelOps_SportsLeague_backup_host_assign_Evt105"
        ));
        return entries;
    }

    public double computeSpeakerTravelOpsAvSlideReceivedSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SpeakerTravelOps.av_slide_received");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeSpeakerTravelOpsGreenroomSlotSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SpeakerTravelOps.greenroom_slot");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeSpeakerTravelOpsHonorariumTdsSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SpeakerTravelOps.honorarium_tds");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeSpeakerTravelOpsNdaRecordingOkSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SpeakerTravelOps.nda_recording_ok");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeSpeakerTravelOpsBackupHostAssignSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SpeakerTravelOps.backup_host_assign");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
