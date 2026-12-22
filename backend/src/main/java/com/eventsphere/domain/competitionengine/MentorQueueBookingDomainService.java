package com.eventsphere.domain.competitionengine;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class MentorQueueBookingDomainService {

    public record MentorQueueBookingPolicyRule(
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

    public record MentorQueueBookingAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<MentorQueueBookingPolicyRule> violations
    ) {}

    private final Map<String, MentorQueueBookingPolicyRule> policyCatalog = new LinkedHashMap<>();

    public MentorQueueBookingDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<MentorQueueBookingPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public MentorQueueBookingAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<MentorQueueBookingPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new MentorQueueBookingAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<MentorQueueBookingPolicyRule> loadStageAlphaPolicies() {
        List<MentorQueueBookingPolicyRule> entries = new ArrayList<>(22);
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_slot_15m_round_001",
            "slot_15m_round_techsymposium",
            "INDEX_COVERED_MENTORQUEUEBOOKING",
            "RoboticsSociety_MentorQueueBooking",
            44,
            2,
            1.15,
            96.0,
            "MentorQueueBooking_TechSymposium_slot_15m_round_Evt001"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_domain_tag_match_002",
            "domain_tag_match_culturalfest",
            "WS_FANOUT_SHARD_MENTORQUEUEBOOKING",
            "DataScienceClub_MentorQueueBooking",
            73,
            3,
            1.3,
            92.6,
            "MentorQueueBooking_CulturalFest_domain_tag_match_Evt002"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_no_show_requeue_003",
            "no_show_requeue_sportsleague",
            "BATCH_ASYNC_JOB_MENTORQUEUEBOOKING",
            "AthleticsCouncil_MentorQueueBooking",
            132,
            4,
            1.45,
            88.8,
            "MentorQueueBooking_SportsLeague_no_show_requeue_Evt003"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_table_number_pin_004",
            "table_number_pin_researchcolloquium",
            "SANDBOX_WEBHOOK_MENTORQUEUEBOOKING",
            "FinTechForum_MentorQueueBooking",
            196,
            5,
            1.6,
            84.8,
            "MentorQueueBooking_ResearchColloquium_table_number_pin_Evt004"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_feedback_rating_005",
            "feedback_rating_opensourceday",
            "PDF_RENDER_POOL_MENTORQUEUEBOOKING",
            "EntrepreneurCell_MentorQueueBooking",
            260,
            1,
            1.75,
            79.8,
            "MentorQueueBooking_OpenSourceDay_feedback_rating_Evt005"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_slot_15m_round_006",
            "slot_15m_round_keynoteplenary",
            "TX_PESSIMISTIC_MENTORQUEUEBOOKING",
            "RoboticsSociety_MentorQueueBooking",
            49,
            2,
            1.9,
            97.0,
            "MentorQueueBooking_KeynotePlenary_slot_15m_round_Evt006"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_domain_tag_match_007",
            "domain_tag_match_paneldebate",
            "INDEX_COVERED_MENTORQUEUEBOOKING",
            "DataScienceClub_MentorQueueBooking",
            68,
            3,
            2.05,
            96.0,
            "MentorQueueBooking_PanelDebate_domain_tag_match_Evt007"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_no_show_requeue_008",
            "no_show_requeue_campushackathon",
            "WS_FANOUT_SHARD_MENTORQUEUEBOOKING",
            "AthleticsCouncil_MentorQueueBooking",
            97,
            4,
            1.0,
            92.6,
            "MentorQueueBooking_CampusHackathon_no_show_requeue_Evt008"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_table_number_pin_009",
            "table_number_pin_workshoplab",
            "BATCH_ASYNC_JOB_MENTORQUEUEBOOKING",
            "FinTechForum_MentorQueueBooking",
            156,
            5,
            1.15,
            88.8,
            "MentorQueueBooking_WorkshopLab_table_number_pin_Evt009"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_feedback_rating_010",
            "feedback_rating_careerexpo",
            "SANDBOX_WEBHOOK_MENTORQUEUEBOOKING",
            "EntrepreneurCell_MentorQueueBooking",
            220,
            1,
            1.3,
            84.8,
            "MentorQueueBooking_CareerExpo_feedback_rating_Evt010"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_slot_15m_round_011",
            "slot_15m_round_alumnisummit",
            "PDF_RENDER_POOL_MENTORQUEUEBOOKING",
            "RoboticsSociety_MentorQueueBooking",
            284,
            2,
            1.45,
            79.8,
            "MentorQueueBooking_AlumniSummit_slot_15m_round_Evt011"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_domain_tag_match_012",
            "domain_tag_match_founderpitch",
            "TX_PESSIMISTIC_MENTORQUEUEBOOKING",
            "DataScienceClub_MentorQueueBooking",
            73,
            3,
            1.6,
            97.0,
            "MentorQueueBooking_FounderPitch_domain_tag_match_Evt012"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_no_show_requeue_013",
            "no_show_requeue_volunteerdrive",
            "INDEX_COVERED_MENTORQUEUEBOOKING",
            "AthleticsCouncil_MentorQueueBooking",
            92,
            4,
            1.75,
            96.0,
            "MentorQueueBooking_VolunteerDrive_no_show_requeue_Evt013"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_table_number_pin_014",
            "table_number_pin_cluborientation",
            "WS_FANOUT_SHARD_MENTORQUEUEBOOKING",
            "FinTechForum_MentorQueueBooking",
            121,
            5,
            1.9,
            92.6,
            "MentorQueueBooking_ClubOrientation_table_number_pin_Evt014"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_feedback_rating_015",
            "feedback_rating_certificationexam",
            "BATCH_ASYNC_JOB_MENTORQUEUEBOOKING",
            "EntrepreneurCell_MentorQueueBooking",
            180,
            1,
            2.05,
            88.8,
            "MentorQueueBooking_CertificationExam_feedback_rating_Evt015"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_slot_15m_round_016",
            "slot_15m_round_techsymposium",
            "SANDBOX_WEBHOOK_MENTORQUEUEBOOKING",
            "RoboticsSociety_MentorQueueBooking",
            244,
            2,
            1.0,
            84.8,
            "MentorQueueBooking_TechSymposium_slot_15m_round_Evt016"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_domain_tag_match_017",
            "domain_tag_match_culturalfest",
            "PDF_RENDER_POOL_MENTORQUEUEBOOKING",
            "DataScienceClub_MentorQueueBooking",
            308,
            3,
            1.15,
            79.8,
            "MentorQueueBooking_CulturalFest_domain_tag_match_Evt017"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_no_show_requeue_018",
            "no_show_requeue_sportsleague",
            "TX_PESSIMISTIC_MENTORQUEUEBOOKING",
            "AthleticsCouncil_MentorQueueBooking",
            97,
            4,
            1.3,
            97.0,
            "MentorQueueBooking_SportsLeague_no_show_requeue_Evt018"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_table_number_pin_019",
            "table_number_pin_researchcolloquium",
            "INDEX_COVERED_MENTORQUEUEBOOKING",
            "FinTechForum_MentorQueueBooking",
            116,
            5,
            1.45,
            96.0,
            "MentorQueueBooking_ResearchColloquium_table_number_pin_Evt019"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_feedback_rating_020",
            "feedback_rating_opensourceday",
            "WS_FANOUT_SHARD_MENTORQUEUEBOOKING",
            "EntrepreneurCell_MentorQueueBooking",
            145,
            1,
            1.6,
            92.6,
            "MentorQueueBooking_OpenSourceDay_feedback_rating_Evt020"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_slot_15m_round_021",
            "slot_15m_round_keynoteplenary",
            "BATCH_ASYNC_JOB_MENTORQUEUEBOOKING",
            "RoboticsSociety_MentorQueueBooking",
            120,
            2,
            1.75,
            88.8,
            "MentorQueueBooking_KeynotePlenary_slot_15m_round_Evt021"
        ));
        return entries;
    }

    private static List<MentorQueueBookingPolicyRule> loadStageBetaPolicies() {
        List<MentorQueueBookingPolicyRule> entries = new ArrayList<>(22);
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_domain_tag_match_022",
            "domain_tag_match_researchcolloquium",
            "PDF_RENDER_POOL_MENTORQUEUEBOOKING",
            "DesignCollective_MentorQueueBooking",
            244,
            3,
            1.9,
            81.0,
            "MentorQueueBooking_ResearchColloquium_domain_tag_match_Evt022"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_no_show_requeue_023",
            "no_show_requeue_opensourceday",
            "TX_PESSIMISTIC_MENTORQUEUEBOOKING",
            "CloudNativeChapter_MentorQueueBooking",
            33,
            4,
            2.05,
            93.5,
            "MentorQueueBooking_OpenSourceDay_no_show_requeue_Evt023"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_table_number_pin_024",
            "table_number_pin_keynoteplenary",
            "INDEX_COVERED_MENTORQUEUEBOOKING",
            "EngineeringGuild_MentorQueueBooking",
            52,
            5,
            1.0,
            97.0,
            "MentorQueueBooking_KeynotePlenary_table_number_pin_Evt024"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_feedback_rating_025",
            "feedback_rating_paneldebate",
            "WS_FANOUT_SHARD_MENTORQUEUEBOOKING",
            "CyberDefenseLab_MentorQueueBooking",
            81,
            1,
            1.15,
            93.8,
            "MentorQueueBooking_PanelDebate_feedback_rating_Evt025"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_slot_15m_round_026",
            "slot_15m_round_campushackathon",
            "BATCH_ASYNC_JOB_MENTORQUEUEBOOKING",
            "DebateUnion_MentorQueueBooking",
            140,
            2,
            1.3,
            90.0,
            "MentorQueueBooking_CampusHackathon_slot_15m_round_Evt026"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_domain_tag_match_027",
            "domain_tag_match_workshoplab",
            "SANDBOX_WEBHOOK_MENTORQUEUEBOOKING",
            "DesignCollective_MentorQueueBooking",
            204,
            3,
            1.45,
            86.0,
            "MentorQueueBooking_WorkshopLab_domain_tag_match_Evt027"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_no_show_requeue_028",
            "no_show_requeue_careerexpo",
            "PDF_RENDER_POOL_MENTORQUEUEBOOKING",
            "CloudNativeChapter_MentorQueueBooking",
            268,
            4,
            1.6,
            81.0,
            "MentorQueueBooking_CareerExpo_no_show_requeue_Evt028"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_table_number_pin_029",
            "table_number_pin_alumnisummit",
            "TX_PESSIMISTIC_MENTORQUEUEBOOKING",
            "EngineeringGuild_MentorQueueBooking",
            57,
            5,
            1.75,
            93.5,
            "MentorQueueBooking_AlumniSummit_table_number_pin_Evt029"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_feedback_rating_030",
            "feedback_rating_founderpitch",
            "INDEX_COVERED_MENTORQUEUEBOOKING",
            "CyberDefenseLab_MentorQueueBooking",
            76,
            1,
            1.9,
            97.0,
            "MentorQueueBooking_FounderPitch_feedback_rating_Evt030"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_slot_15m_round_031",
            "slot_15m_round_volunteerdrive",
            "WS_FANOUT_SHARD_MENTORQUEUEBOOKING",
            "DebateUnion_MentorQueueBooking",
            105,
            2,
            2.05,
            93.8,
            "MentorQueueBooking_VolunteerDrive_slot_15m_round_Evt031"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_domain_tag_match_032",
            "domain_tag_match_cluborientation",
            "BATCH_ASYNC_JOB_MENTORQUEUEBOOKING",
            "DesignCollective_MentorQueueBooking",
            164,
            3,
            1.0,
            90.0,
            "MentorQueueBooking_ClubOrientation_domain_tag_match_Evt032"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_no_show_requeue_033",
            "no_show_requeue_certificationexam",
            "SANDBOX_WEBHOOK_MENTORQUEUEBOOKING",
            "CloudNativeChapter_MentorQueueBooking",
            228,
            4,
            1.15,
            86.0,
            "MentorQueueBooking_CertificationExam_no_show_requeue_Evt033"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_table_number_pin_034",
            "table_number_pin_techsymposium",
            "PDF_RENDER_POOL_MENTORQUEUEBOOKING",
            "EngineeringGuild_MentorQueueBooking",
            292,
            5,
            1.3,
            81.0,
            "MentorQueueBooking_TechSymposium_table_number_pin_Evt034"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_feedback_rating_035",
            "feedback_rating_culturalfest",
            "TX_PESSIMISTIC_MENTORQUEUEBOOKING",
            "CyberDefenseLab_MentorQueueBooking",
            81,
            1,
            1.45,
            93.5,
            "MentorQueueBooking_CulturalFest_feedback_rating_Evt035"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_slot_15m_round_036",
            "slot_15m_round_sportsleague",
            "INDEX_COVERED_MENTORQUEUEBOOKING",
            "DebateUnion_MentorQueueBooking",
            100,
            2,
            1.6,
            97.0,
            "MentorQueueBooking_SportsLeague_slot_15m_round_Evt036"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_domain_tag_match_037",
            "domain_tag_match_researchcolloquium",
            "WS_FANOUT_SHARD_MENTORQUEUEBOOKING",
            "DesignCollective_MentorQueueBooking",
            129,
            3,
            1.75,
            93.8,
            "MentorQueueBooking_ResearchColloquium_domain_tag_match_Evt037"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_no_show_requeue_038",
            "no_show_requeue_opensourceday",
            "BATCH_ASYNC_JOB_MENTORQUEUEBOOKING",
            "CloudNativeChapter_MentorQueueBooking",
            188,
            4,
            1.9,
            90.0,
            "MentorQueueBooking_OpenSourceDay_no_show_requeue_Evt038"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_table_number_pin_039",
            "table_number_pin_keynoteplenary",
            "SANDBOX_WEBHOOK_MENTORQUEUEBOOKING",
            "EngineeringGuild_MentorQueueBooking",
            252,
            5,
            2.05,
            86.0,
            "MentorQueueBooking_KeynotePlenary_table_number_pin_Evt039"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_feedback_rating_040",
            "feedback_rating_paneldebate",
            "PDF_RENDER_POOL_MENTORQUEUEBOOKING",
            "CyberDefenseLab_MentorQueueBooking",
            316,
            1,
            1.0,
            81.0,
            "MentorQueueBooking_PanelDebate_feedback_rating_Evt040"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_slot_15m_round_041",
            "slot_15m_round_campushackathon",
            "TX_PESSIMISTIC_MENTORQUEUEBOOKING",
            "DebateUnion_MentorQueueBooking",
            105,
            2,
            1.15,
            93.5,
            "MentorQueueBooking_CampusHackathon_slot_15m_round_Evt041"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_domain_tag_match_042",
            "domain_tag_match_workshoplab",
            "INDEX_COVERED_MENTORQUEUEBOOKING",
            "DesignCollective_MentorQueueBooking",
            40,
            3,
            1.3,
            97.0,
            "MentorQueueBooking_WorkshopLab_domain_tag_match_Evt042"
        ));
        return entries;
    }

    private static List<MentorQueueBookingPolicyRule> loadStageGammaPolicies() {
        List<MentorQueueBookingPolicyRule> entries = new ArrayList<>(22);
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_no_show_requeue_043",
            "no_show_requeue_paneldebate",
            "BATCH_ASYNC_JOB_MENTORQUEUEBOOKING",
            "FinTechForum_MentorQueueBooking",
            124,
            4,
            1.45,
            91.2,
            "MentorQueueBooking_PanelDebate_no_show_requeue_Evt043"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_table_number_pin_044",
            "table_number_pin_campushackathon",
            "SANDBOX_WEBHOOK_MENTORQUEUEBOOKING",
            "EntrepreneurCell_MentorQueueBooking",
            188,
            5,
            1.6,
            87.2,
            "MentorQueueBooking_CampusHackathon_table_number_pin_Evt044"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_feedback_rating_045",
            "feedback_rating_workshoplab",
            "PDF_RENDER_POOL_MENTORQUEUEBOOKING",
            "RoboticsSociety_MentorQueueBooking",
            252,
            1,
            1.75,
            82.2,
            "MentorQueueBooking_WorkshopLab_feedback_rating_Evt045"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_slot_15m_round_046",
            "slot_15m_round_careerexpo",
            "TX_PESSIMISTIC_MENTORQUEUEBOOKING",
            "DataScienceClub_MentorQueueBooking",
            41,
            2,
            1.9,
            94.7,
            "MentorQueueBooking_CareerExpo_slot_15m_round_Evt046"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_domain_tag_match_047",
            "domain_tag_match_alumnisummit",
            "INDEX_COVERED_MENTORQUEUEBOOKING",
            "AthleticsCouncil_MentorQueueBooking",
            60,
            3,
            2.05,
            91.2,
            "MentorQueueBooking_AlumniSummit_domain_tag_match_Evt047"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_no_show_requeue_048",
            "no_show_requeue_founderpitch",
            "WS_FANOUT_SHARD_MENTORQUEUEBOOKING",
            "FinTechForum_MentorQueueBooking",
            89,
            4,
            1.0,
            95.0,
            "MentorQueueBooking_FounderPitch_no_show_requeue_Evt048"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_table_number_pin_049",
            "table_number_pin_volunteerdrive",
            "BATCH_ASYNC_JOB_MENTORQUEUEBOOKING",
            "EntrepreneurCell_MentorQueueBooking",
            148,
            5,
            1.15,
            91.2,
            "MentorQueueBooking_VolunteerDrive_table_number_pin_Evt049"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_feedback_rating_050",
            "feedback_rating_cluborientation",
            "SANDBOX_WEBHOOK_MENTORQUEUEBOOKING",
            "RoboticsSociety_MentorQueueBooking",
            212,
            1,
            1.3,
            87.2,
            "MentorQueueBooking_ClubOrientation_feedback_rating_Evt050"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_slot_15m_round_051",
            "slot_15m_round_certificationexam",
            "PDF_RENDER_POOL_MENTORQUEUEBOOKING",
            "DataScienceClub_MentorQueueBooking",
            276,
            2,
            1.45,
            82.2,
            "MentorQueueBooking_CertificationExam_slot_15m_round_Evt051"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_domain_tag_match_052",
            "domain_tag_match_techsymposium",
            "TX_PESSIMISTIC_MENTORQUEUEBOOKING",
            "AthleticsCouncil_MentorQueueBooking",
            65,
            3,
            1.6,
            94.7,
            "MentorQueueBooking_TechSymposium_domain_tag_match_Evt052"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_no_show_requeue_053",
            "no_show_requeue_culturalfest",
            "INDEX_COVERED_MENTORQUEUEBOOKING",
            "FinTechForum_MentorQueueBooking",
            84,
            4,
            1.75,
            91.2,
            "MentorQueueBooking_CulturalFest_no_show_requeue_Evt053"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_table_number_pin_054",
            "table_number_pin_sportsleague",
            "WS_FANOUT_SHARD_MENTORQUEUEBOOKING",
            "EntrepreneurCell_MentorQueueBooking",
            113,
            5,
            1.9,
            95.0,
            "MentorQueueBooking_SportsLeague_table_number_pin_Evt054"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_feedback_rating_055",
            "feedback_rating_researchcolloquium",
            "BATCH_ASYNC_JOB_MENTORQUEUEBOOKING",
            "RoboticsSociety_MentorQueueBooking",
            172,
            1,
            2.05,
            91.2,
            "MentorQueueBooking_ResearchColloquium_feedback_rating_Evt055"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_slot_15m_round_056",
            "slot_15m_round_opensourceday",
            "SANDBOX_WEBHOOK_MENTORQUEUEBOOKING",
            "DataScienceClub_MentorQueueBooking",
            236,
            2,
            1.0,
            87.2,
            "MentorQueueBooking_OpenSourceDay_slot_15m_round_Evt056"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_domain_tag_match_057",
            "domain_tag_match_keynoteplenary",
            "PDF_RENDER_POOL_MENTORQUEUEBOOKING",
            "AthleticsCouncil_MentorQueueBooking",
            300,
            3,
            1.15,
            82.2,
            "MentorQueueBooking_KeynotePlenary_domain_tag_match_Evt057"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_no_show_requeue_058",
            "no_show_requeue_paneldebate",
            "TX_PESSIMISTIC_MENTORQUEUEBOOKING",
            "FinTechForum_MentorQueueBooking",
            89,
            4,
            1.3,
            94.7,
            "MentorQueueBooking_PanelDebate_no_show_requeue_Evt058"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_table_number_pin_059",
            "table_number_pin_campushackathon",
            "INDEX_COVERED_MENTORQUEUEBOOKING",
            "EntrepreneurCell_MentorQueueBooking",
            108,
            5,
            1.45,
            91.2,
            "MentorQueueBooking_CampusHackathon_table_number_pin_Evt059"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_feedback_rating_060",
            "feedback_rating_workshoplab",
            "WS_FANOUT_SHARD_MENTORQUEUEBOOKING",
            "RoboticsSociety_MentorQueueBooking",
            137,
            1,
            1.6,
            95.0,
            "MentorQueueBooking_WorkshopLab_feedback_rating_Evt060"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_slot_15m_round_061",
            "slot_15m_round_careerexpo",
            "BATCH_ASYNC_JOB_MENTORQUEUEBOOKING",
            "DataScienceClub_MentorQueueBooking",
            196,
            2,
            1.75,
            91.2,
            "MentorQueueBooking_CareerExpo_slot_15m_round_Evt061"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_domain_tag_match_062",
            "domain_tag_match_alumnisummit",
            "SANDBOX_WEBHOOK_MENTORQUEUEBOOKING",
            "AthleticsCouncil_MentorQueueBooking",
            260,
            3,
            1.9,
            87.2,
            "MentorQueueBooking_AlumniSummit_domain_tag_match_Evt062"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_no_show_requeue_063",
            "no_show_requeue_founderpitch",
            "PDF_RENDER_POOL_MENTORQUEUEBOOKING",
            "FinTechForum_MentorQueueBooking",
            240,
            4,
            2.05,
            82.2,
            "MentorQueueBooking_FounderPitch_no_show_requeue_Evt063"
        ));
        return entries;
    }

    private static List<MentorQueueBookingPolicyRule> loadStageDeltaPolicies() {
        List<MentorQueueBookingPolicyRule> entries = new ArrayList<>(22);
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_table_number_pin_064",
            "table_number_pin_careerexpo",
            "INDEX_COVERED_MENTORQUEUEBOOKING",
            "CyberDefenseLab_MentorQueueBooking",
            44,
            5,
            1.0,
            92.4,
            "MentorQueueBooking_CareerExpo_table_number_pin_Evt064"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_feedback_rating_065",
            "feedback_rating_alumnisummit",
            "WS_FANOUT_SHARD_MENTORQUEUEBOOKING",
            "DebateUnion_MentorQueueBooking",
            73,
            1,
            1.15,
            89.0,
            "MentorQueueBooking_AlumniSummit_feedback_rating_Evt065"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_slot_15m_round_066",
            "slot_15m_round_founderpitch",
            "BATCH_ASYNC_JOB_MENTORQUEUEBOOKING",
            "DesignCollective_MentorQueueBooking",
            132,
            2,
            1.3,
            92.4,
            "MentorQueueBooking_FounderPitch_slot_15m_round_Evt066"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_domain_tag_match_067",
            "domain_tag_match_volunteerdrive",
            "SANDBOX_WEBHOOK_MENTORQUEUEBOOKING",
            "CloudNativeChapter_MentorQueueBooking",
            196,
            3,
            1.45,
            88.4,
            "MentorQueueBooking_VolunteerDrive_domain_tag_match_Evt067"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_no_show_requeue_068",
            "no_show_requeue_cluborientation",
            "PDF_RENDER_POOL_MENTORQUEUEBOOKING",
            "EngineeringGuild_MentorQueueBooking",
            260,
            4,
            1.6,
            83.4,
            "MentorQueueBooking_ClubOrientation_no_show_requeue_Evt068"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_table_number_pin_069",
            "table_number_pin_certificationexam",
            "TX_PESSIMISTIC_MENTORQUEUEBOOKING",
            "CyberDefenseLab_MentorQueueBooking",
            49,
            5,
            1.75,
            95.9,
            "MentorQueueBooking_CertificationExam_table_number_pin_Evt069"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_feedback_rating_070",
            "feedback_rating_techsymposium",
            "INDEX_COVERED_MENTORQUEUEBOOKING",
            "DebateUnion_MentorQueueBooking",
            68,
            1,
            1.9,
            92.4,
            "MentorQueueBooking_TechSymposium_feedback_rating_Evt070"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_slot_15m_round_071",
            "slot_15m_round_culturalfest",
            "WS_FANOUT_SHARD_MENTORQUEUEBOOKING",
            "DesignCollective_MentorQueueBooking",
            97,
            2,
            2.05,
            89.0,
            "MentorQueueBooking_CulturalFest_slot_15m_round_Evt071"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_domain_tag_match_072",
            "domain_tag_match_sportsleague",
            "BATCH_ASYNC_JOB_MENTORQUEUEBOOKING",
            "CloudNativeChapter_MentorQueueBooking",
            156,
            3,
            1.0,
            92.4,
            "MentorQueueBooking_SportsLeague_domain_tag_match_Evt072"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_no_show_requeue_073",
            "no_show_requeue_researchcolloquium",
            "SANDBOX_WEBHOOK_MENTORQUEUEBOOKING",
            "EngineeringGuild_MentorQueueBooking",
            220,
            4,
            1.15,
            88.4,
            "MentorQueueBooking_ResearchColloquium_no_show_requeue_Evt073"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_table_number_pin_074",
            "table_number_pin_opensourceday",
            "PDF_RENDER_POOL_MENTORQUEUEBOOKING",
            "CyberDefenseLab_MentorQueueBooking",
            284,
            5,
            1.3,
            83.4,
            "MentorQueueBooking_OpenSourceDay_table_number_pin_Evt074"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_feedback_rating_075",
            "feedback_rating_keynoteplenary",
            "TX_PESSIMISTIC_MENTORQUEUEBOOKING",
            "DebateUnion_MentorQueueBooking",
            73,
            1,
            1.45,
            95.9,
            "MentorQueueBooking_KeynotePlenary_feedback_rating_Evt075"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_slot_15m_round_076",
            "slot_15m_round_paneldebate",
            "INDEX_COVERED_MENTORQUEUEBOOKING",
            "DesignCollective_MentorQueueBooking",
            92,
            2,
            1.6,
            92.4,
            "MentorQueueBooking_PanelDebate_slot_15m_round_Evt076"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_domain_tag_match_077",
            "domain_tag_match_campushackathon",
            "WS_FANOUT_SHARD_MENTORQUEUEBOOKING",
            "CloudNativeChapter_MentorQueueBooking",
            121,
            3,
            1.75,
            89.0,
            "MentorQueueBooking_CampusHackathon_domain_tag_match_Evt077"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_no_show_requeue_078",
            "no_show_requeue_workshoplab",
            "BATCH_ASYNC_JOB_MENTORQUEUEBOOKING",
            "EngineeringGuild_MentorQueueBooking",
            180,
            4,
            1.9,
            92.4,
            "MentorQueueBooking_WorkshopLab_no_show_requeue_Evt078"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_table_number_pin_079",
            "table_number_pin_careerexpo",
            "SANDBOX_WEBHOOK_MENTORQUEUEBOOKING",
            "CyberDefenseLab_MentorQueueBooking",
            244,
            5,
            2.05,
            88.4,
            "MentorQueueBooking_CareerExpo_table_number_pin_Evt079"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_feedback_rating_080",
            "feedback_rating_alumnisummit",
            "PDF_RENDER_POOL_MENTORQUEUEBOOKING",
            "DebateUnion_MentorQueueBooking",
            308,
            1,
            1.0,
            83.4,
            "MentorQueueBooking_AlumniSummit_feedback_rating_Evt080"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_slot_15m_round_081",
            "slot_15m_round_founderpitch",
            "TX_PESSIMISTIC_MENTORQUEUEBOOKING",
            "DesignCollective_MentorQueueBooking",
            97,
            2,
            1.15,
            95.9,
            "MentorQueueBooking_FounderPitch_slot_15m_round_Evt081"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_domain_tag_match_082",
            "domain_tag_match_volunteerdrive",
            "INDEX_COVERED_MENTORQUEUEBOOKING",
            "CloudNativeChapter_MentorQueueBooking",
            116,
            3,
            1.3,
            92.4,
            "MentorQueueBooking_VolunteerDrive_domain_tag_match_Evt082"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_no_show_requeue_083",
            "no_show_requeue_cluborientation",
            "WS_FANOUT_SHARD_MENTORQUEUEBOOKING",
            "EngineeringGuild_MentorQueueBooking",
            145,
            4,
            1.45,
            89.0,
            "MentorQueueBooking_ClubOrientation_no_show_requeue_Evt083"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_table_number_pin_084",
            "table_number_pin_certificationexam",
            "BATCH_ASYNC_JOB_MENTORQUEUEBOOKING",
            "CyberDefenseLab_MentorQueueBooking",
            120,
            5,
            1.6,
            92.4,
            "MentorQueueBooking_CertificationExam_table_number_pin_Evt084"
        ));
        return entries;
    }

    private static List<MentorQueueBookingPolicyRule> loadStageEpsilonPolicies() {
        List<MentorQueueBookingPolicyRule> entries = new ArrayList<>(22);
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_feedback_rating_085",
            "feedback_rating_volunteerdrive",
            "PDF_RENDER_POOL_MENTORQUEUEBOOKING",
            "DataScienceClub_MentorQueueBooking",
            244,
            1,
            1.75,
            84.6,
            "MentorQueueBooking_VolunteerDrive_feedback_rating_Evt085"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_slot_15m_round_086",
            "slot_15m_round_cluborientation",
            "TX_PESSIMISTIC_MENTORQUEUEBOOKING",
            "AthleticsCouncil_MentorQueueBooking",
            33,
            2,
            1.9,
            97.0,
            "MentorQueueBooking_ClubOrientation_slot_15m_round_Evt086"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_domain_tag_match_087",
            "domain_tag_match_certificationexam",
            "INDEX_COVERED_MENTORQUEUEBOOKING",
            "FinTechForum_MentorQueueBooking",
            52,
            3,
            2.05,
            93.6,
            "MentorQueueBooking_CertificationExam_domain_tag_match_Evt087"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_no_show_requeue_088",
            "no_show_requeue_techsymposium",
            "WS_FANOUT_SHARD_MENTORQUEUEBOOKING",
            "EntrepreneurCell_MentorQueueBooking",
            81,
            4,
            1.0,
            90.2,
            "MentorQueueBooking_TechSymposium_no_show_requeue_Evt088"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_table_number_pin_089",
            "table_number_pin_culturalfest",
            "BATCH_ASYNC_JOB_MENTORQUEUEBOOKING",
            "RoboticsSociety_MentorQueueBooking",
            140,
            5,
            1.15,
            86.4,
            "MentorQueueBooking_CulturalFest_table_number_pin_Evt089"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_feedback_rating_090",
            "feedback_rating_sportsleague",
            "SANDBOX_WEBHOOK_MENTORQUEUEBOOKING",
            "DataScienceClub_MentorQueueBooking",
            204,
            1,
            1.3,
            89.6,
            "MentorQueueBooking_SportsLeague_feedback_rating_Evt090"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_slot_15m_round_091",
            "slot_15m_round_researchcolloquium",
            "PDF_RENDER_POOL_MENTORQUEUEBOOKING",
            "AthleticsCouncil_MentorQueueBooking",
            268,
            2,
            1.45,
            84.6,
            "MentorQueueBooking_ResearchColloquium_slot_15m_round_Evt091"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_domain_tag_match_092",
            "domain_tag_match_opensourceday",
            "TX_PESSIMISTIC_MENTORQUEUEBOOKING",
            "FinTechForum_MentorQueueBooking",
            57,
            3,
            1.6,
            97.0,
            "MentorQueueBooking_OpenSourceDay_domain_tag_match_Evt092"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_no_show_requeue_093",
            "no_show_requeue_keynoteplenary",
            "INDEX_COVERED_MENTORQUEUEBOOKING",
            "EntrepreneurCell_MentorQueueBooking",
            76,
            4,
            1.75,
            93.6,
            "MentorQueueBooking_KeynotePlenary_no_show_requeue_Evt093"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_table_number_pin_094",
            "table_number_pin_paneldebate",
            "WS_FANOUT_SHARD_MENTORQUEUEBOOKING",
            "RoboticsSociety_MentorQueueBooking",
            105,
            5,
            1.9,
            90.2,
            "MentorQueueBooking_PanelDebate_table_number_pin_Evt094"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_feedback_rating_095",
            "feedback_rating_campushackathon",
            "BATCH_ASYNC_JOB_MENTORQUEUEBOOKING",
            "DataScienceClub_MentorQueueBooking",
            164,
            1,
            2.05,
            86.4,
            "MentorQueueBooking_CampusHackathon_feedback_rating_Evt095"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_slot_15m_round_096",
            "slot_15m_round_workshoplab",
            "SANDBOX_WEBHOOK_MENTORQUEUEBOOKING",
            "AthleticsCouncil_MentorQueueBooking",
            228,
            2,
            1.0,
            89.6,
            "MentorQueueBooking_WorkshopLab_slot_15m_round_Evt096"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_domain_tag_match_097",
            "domain_tag_match_careerexpo",
            "PDF_RENDER_POOL_MENTORQUEUEBOOKING",
            "FinTechForum_MentorQueueBooking",
            292,
            3,
            1.15,
            84.6,
            "MentorQueueBooking_CareerExpo_domain_tag_match_Evt097"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_no_show_requeue_098",
            "no_show_requeue_alumnisummit",
            "TX_PESSIMISTIC_MENTORQUEUEBOOKING",
            "EntrepreneurCell_MentorQueueBooking",
            81,
            4,
            1.3,
            97.0,
            "MentorQueueBooking_AlumniSummit_no_show_requeue_Evt098"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_table_number_pin_099",
            "table_number_pin_founderpitch",
            "INDEX_COVERED_MENTORQUEUEBOOKING",
            "RoboticsSociety_MentorQueueBooking",
            100,
            5,
            1.45,
            93.6,
            "MentorQueueBooking_FounderPitch_table_number_pin_Evt099"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_feedback_rating_100",
            "feedback_rating_volunteerdrive",
            "WS_FANOUT_SHARD_MENTORQUEUEBOOKING",
            "DataScienceClub_MentorQueueBooking",
            129,
            1,
            1.6,
            90.2,
            "MentorQueueBooking_VolunteerDrive_feedback_rating_Evt100"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_slot_15m_round_101",
            "slot_15m_round_cluborientation",
            "BATCH_ASYNC_JOB_MENTORQUEUEBOOKING",
            "AthleticsCouncil_MentorQueueBooking",
            188,
            2,
            1.75,
            86.4,
            "MentorQueueBooking_ClubOrientation_slot_15m_round_Evt101"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_domain_tag_match_102",
            "domain_tag_match_certificationexam",
            "SANDBOX_WEBHOOK_MENTORQUEUEBOOKING",
            "FinTechForum_MentorQueueBooking",
            252,
            3,
            1.9,
            89.6,
            "MentorQueueBooking_CertificationExam_domain_tag_match_Evt102"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_no_show_requeue_103",
            "no_show_requeue_techsymposium",
            "PDF_RENDER_POOL_MENTORQUEUEBOOKING",
            "EntrepreneurCell_MentorQueueBooking",
            316,
            4,
            2.05,
            84.6,
            "MentorQueueBooking_TechSymposium_no_show_requeue_Evt103"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_table_number_pin_104",
            "table_number_pin_culturalfest",
            "TX_PESSIMISTIC_MENTORQUEUEBOOKING",
            "RoboticsSociety_MentorQueueBooking",
            105,
            5,
            1.0,
            97.0,
            "MentorQueueBooking_CulturalFest_table_number_pin_Evt104"
        ));
        entries.add(new MentorQueueBookingPolicyRule(
            "es_mentor_queue_booking_feedback_rating_105",
            "feedback_rating_sportsleague",
            "INDEX_COVERED_MENTORQUEUEBOOKING",
            "DataScienceClub_MentorQueueBooking",
            40,
            1,
            1.15,
            93.6,
            "MentorQueueBooking_SportsLeague_feedback_rating_Evt105"
        ));
        return entries;
    }

    public double computeMentorQueueBookingSlot15mRoundSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for MentorQueueBooking.slot_15m_round");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeMentorQueueBookingDomainTagMatchSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for MentorQueueBooking.domain_tag_match");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeMentorQueueBookingNoShowRequeueSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for MentorQueueBooking.no_show_requeue");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeMentorQueueBookingTableNumberPinSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for MentorQueueBooking.table_number_pin");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeMentorQueueBookingFeedbackRatingSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for MentorQueueBooking.feedback_rating");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
