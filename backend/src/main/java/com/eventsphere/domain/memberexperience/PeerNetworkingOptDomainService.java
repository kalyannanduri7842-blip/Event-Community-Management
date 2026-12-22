package com.eventsphere.domain.memberexperience;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class PeerNetworkingOptDomainService {

    public record PeerNetworkingOptPolicyRule(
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

    public record PeerNetworkingOptAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<PeerNetworkingOptPolicyRule> violations
    ) {}

    private final Map<String, PeerNetworkingOptPolicyRule> policyCatalog = new LinkedHashMap<>();

    public PeerNetworkingOptDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<PeerNetworkingOptPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public PeerNetworkingOptAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<PeerNetworkingOptPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new PeerNetworkingOptAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<PeerNetworkingOptPolicyRule> loadStageAlphaPolicies() {
        List<PeerNetworkingOptPolicyRule> entries = new ArrayList<>(22);
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_opted_in_match_001",
            "opted_in_match_techsymposium",
            "INDEX_COVERED_PEERNETWORKINGOPT",
            "RoboticsSociety_PeerNetworkingOpt",
            44,
            2,
            1.15,
            96.0,
            "PeerNetworkingOpt_TechSymposium_opted_in_match_Evt001"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_shared_club_intro_002",
            "shared_club_intro_culturalfest",
            "WS_FANOUT_SHARD_PEERNETWORKINGOPT",
            "DataScienceClub_PeerNetworkingOpt",
            73,
            3,
            1.3,
            92.6,
            "PeerNetworkingOpt_CulturalFest_shared_club_intro_Evt002"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_icebreaker_prompt_003",
            "icebreaker_prompt_sportsleague",
            "BATCH_ASYNC_JOB_PEERNETWORKINGOPT",
            "AthleticsCouncil_PeerNetworkingOpt",
            132,
            4,
            1.45,
            88.8,
            "PeerNetworkingOpt_SportsLeague_icebreaker_prompt_Evt003"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mentor_office_hrs_004",
            "mentor_office_hrs_researchcolloquium",
            "SANDBOX_WEBHOOK_PEERNETWORKINGOPT",
            "FinTechForum_PeerNetworkingOpt",
            196,
            5,
            1.6,
            84.8,
            "PeerNetworkingOpt_ResearchColloquium_mentor_office_hrs_Evt004"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mute_block_list_005",
            "mute_block_list_opensourceday",
            "PDF_RENDER_POOL_PEERNETWORKINGOPT",
            "EntrepreneurCell_PeerNetworkingOpt",
            260,
            1,
            1.75,
            79.8,
            "PeerNetworkingOpt_OpenSourceDay_mute_block_list_Evt005"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_opted_in_match_006",
            "opted_in_match_keynoteplenary",
            "TX_PESSIMISTIC_PEERNETWORKINGOPT",
            "RoboticsSociety_PeerNetworkingOpt",
            49,
            2,
            1.9,
            97.0,
            "PeerNetworkingOpt_KeynotePlenary_opted_in_match_Evt006"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_shared_club_intro_007",
            "shared_club_intro_paneldebate",
            "INDEX_COVERED_PEERNETWORKINGOPT",
            "DataScienceClub_PeerNetworkingOpt",
            68,
            3,
            2.05,
            96.0,
            "PeerNetworkingOpt_PanelDebate_shared_club_intro_Evt007"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_icebreaker_prompt_008",
            "icebreaker_prompt_campushackathon",
            "WS_FANOUT_SHARD_PEERNETWORKINGOPT",
            "AthleticsCouncil_PeerNetworkingOpt",
            97,
            4,
            1.0,
            92.6,
            "PeerNetworkingOpt_CampusHackathon_icebreaker_prompt_Evt008"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mentor_office_hrs_009",
            "mentor_office_hrs_workshoplab",
            "BATCH_ASYNC_JOB_PEERNETWORKINGOPT",
            "FinTechForum_PeerNetworkingOpt",
            156,
            5,
            1.15,
            88.8,
            "PeerNetworkingOpt_WorkshopLab_mentor_office_hrs_Evt009"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mute_block_list_010",
            "mute_block_list_careerexpo",
            "SANDBOX_WEBHOOK_PEERNETWORKINGOPT",
            "EntrepreneurCell_PeerNetworkingOpt",
            220,
            1,
            1.3,
            84.8,
            "PeerNetworkingOpt_CareerExpo_mute_block_list_Evt010"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_opted_in_match_011",
            "opted_in_match_alumnisummit",
            "PDF_RENDER_POOL_PEERNETWORKINGOPT",
            "RoboticsSociety_PeerNetworkingOpt",
            284,
            2,
            1.45,
            79.8,
            "PeerNetworkingOpt_AlumniSummit_opted_in_match_Evt011"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_shared_club_intro_012",
            "shared_club_intro_founderpitch",
            "TX_PESSIMISTIC_PEERNETWORKINGOPT",
            "DataScienceClub_PeerNetworkingOpt",
            73,
            3,
            1.6,
            97.0,
            "PeerNetworkingOpt_FounderPitch_shared_club_intro_Evt012"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_icebreaker_prompt_013",
            "icebreaker_prompt_volunteerdrive",
            "INDEX_COVERED_PEERNETWORKINGOPT",
            "AthleticsCouncil_PeerNetworkingOpt",
            92,
            4,
            1.75,
            96.0,
            "PeerNetworkingOpt_VolunteerDrive_icebreaker_prompt_Evt013"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mentor_office_hrs_014",
            "mentor_office_hrs_cluborientation",
            "WS_FANOUT_SHARD_PEERNETWORKINGOPT",
            "FinTechForum_PeerNetworkingOpt",
            121,
            5,
            1.9,
            92.6,
            "PeerNetworkingOpt_ClubOrientation_mentor_office_hrs_Evt014"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mute_block_list_015",
            "mute_block_list_certificationexam",
            "BATCH_ASYNC_JOB_PEERNETWORKINGOPT",
            "EntrepreneurCell_PeerNetworkingOpt",
            180,
            1,
            2.05,
            88.8,
            "PeerNetworkingOpt_CertificationExam_mute_block_list_Evt015"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_opted_in_match_016",
            "opted_in_match_techsymposium",
            "SANDBOX_WEBHOOK_PEERNETWORKINGOPT",
            "RoboticsSociety_PeerNetworkingOpt",
            244,
            2,
            1.0,
            84.8,
            "PeerNetworkingOpt_TechSymposium_opted_in_match_Evt016"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_shared_club_intro_017",
            "shared_club_intro_culturalfest",
            "PDF_RENDER_POOL_PEERNETWORKINGOPT",
            "DataScienceClub_PeerNetworkingOpt",
            308,
            3,
            1.15,
            79.8,
            "PeerNetworkingOpt_CulturalFest_shared_club_intro_Evt017"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_icebreaker_prompt_018",
            "icebreaker_prompt_sportsleague",
            "TX_PESSIMISTIC_PEERNETWORKINGOPT",
            "AthleticsCouncil_PeerNetworkingOpt",
            97,
            4,
            1.3,
            97.0,
            "PeerNetworkingOpt_SportsLeague_icebreaker_prompt_Evt018"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mentor_office_hrs_019",
            "mentor_office_hrs_researchcolloquium",
            "INDEX_COVERED_PEERNETWORKINGOPT",
            "FinTechForum_PeerNetworkingOpt",
            116,
            5,
            1.45,
            96.0,
            "PeerNetworkingOpt_ResearchColloquium_mentor_office_hrs_Evt019"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mute_block_list_020",
            "mute_block_list_opensourceday",
            "WS_FANOUT_SHARD_PEERNETWORKINGOPT",
            "EntrepreneurCell_PeerNetworkingOpt",
            145,
            1,
            1.6,
            92.6,
            "PeerNetworkingOpt_OpenSourceDay_mute_block_list_Evt020"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_opted_in_match_021",
            "opted_in_match_keynoteplenary",
            "BATCH_ASYNC_JOB_PEERNETWORKINGOPT",
            "RoboticsSociety_PeerNetworkingOpt",
            120,
            2,
            1.75,
            88.8,
            "PeerNetworkingOpt_KeynotePlenary_opted_in_match_Evt021"
        ));
        return entries;
    }

    private static List<PeerNetworkingOptPolicyRule> loadStageBetaPolicies() {
        List<PeerNetworkingOptPolicyRule> entries = new ArrayList<>(22);
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_shared_club_intro_022",
            "shared_club_intro_researchcolloquium",
            "PDF_RENDER_POOL_PEERNETWORKINGOPT",
            "DesignCollective_PeerNetworkingOpt",
            244,
            3,
            1.9,
            81.0,
            "PeerNetworkingOpt_ResearchColloquium_shared_club_intro_Evt022"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_icebreaker_prompt_023",
            "icebreaker_prompt_opensourceday",
            "TX_PESSIMISTIC_PEERNETWORKINGOPT",
            "CloudNativeChapter_PeerNetworkingOpt",
            33,
            4,
            2.05,
            93.5,
            "PeerNetworkingOpt_OpenSourceDay_icebreaker_prompt_Evt023"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mentor_office_hrs_024",
            "mentor_office_hrs_keynoteplenary",
            "INDEX_COVERED_PEERNETWORKINGOPT",
            "EngineeringGuild_PeerNetworkingOpt",
            52,
            5,
            1.0,
            97.0,
            "PeerNetworkingOpt_KeynotePlenary_mentor_office_hrs_Evt024"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mute_block_list_025",
            "mute_block_list_paneldebate",
            "WS_FANOUT_SHARD_PEERNETWORKINGOPT",
            "CyberDefenseLab_PeerNetworkingOpt",
            81,
            1,
            1.15,
            93.8,
            "PeerNetworkingOpt_PanelDebate_mute_block_list_Evt025"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_opted_in_match_026",
            "opted_in_match_campushackathon",
            "BATCH_ASYNC_JOB_PEERNETWORKINGOPT",
            "DebateUnion_PeerNetworkingOpt",
            140,
            2,
            1.3,
            90.0,
            "PeerNetworkingOpt_CampusHackathon_opted_in_match_Evt026"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_shared_club_intro_027",
            "shared_club_intro_workshoplab",
            "SANDBOX_WEBHOOK_PEERNETWORKINGOPT",
            "DesignCollective_PeerNetworkingOpt",
            204,
            3,
            1.45,
            86.0,
            "PeerNetworkingOpt_WorkshopLab_shared_club_intro_Evt027"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_icebreaker_prompt_028",
            "icebreaker_prompt_careerexpo",
            "PDF_RENDER_POOL_PEERNETWORKINGOPT",
            "CloudNativeChapter_PeerNetworkingOpt",
            268,
            4,
            1.6,
            81.0,
            "PeerNetworkingOpt_CareerExpo_icebreaker_prompt_Evt028"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mentor_office_hrs_029",
            "mentor_office_hrs_alumnisummit",
            "TX_PESSIMISTIC_PEERNETWORKINGOPT",
            "EngineeringGuild_PeerNetworkingOpt",
            57,
            5,
            1.75,
            93.5,
            "PeerNetworkingOpt_AlumniSummit_mentor_office_hrs_Evt029"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mute_block_list_030",
            "mute_block_list_founderpitch",
            "INDEX_COVERED_PEERNETWORKINGOPT",
            "CyberDefenseLab_PeerNetworkingOpt",
            76,
            1,
            1.9,
            97.0,
            "PeerNetworkingOpt_FounderPitch_mute_block_list_Evt030"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_opted_in_match_031",
            "opted_in_match_volunteerdrive",
            "WS_FANOUT_SHARD_PEERNETWORKINGOPT",
            "DebateUnion_PeerNetworkingOpt",
            105,
            2,
            2.05,
            93.8,
            "PeerNetworkingOpt_VolunteerDrive_opted_in_match_Evt031"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_shared_club_intro_032",
            "shared_club_intro_cluborientation",
            "BATCH_ASYNC_JOB_PEERNETWORKINGOPT",
            "DesignCollective_PeerNetworkingOpt",
            164,
            3,
            1.0,
            90.0,
            "PeerNetworkingOpt_ClubOrientation_shared_club_intro_Evt032"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_icebreaker_prompt_033",
            "icebreaker_prompt_certificationexam",
            "SANDBOX_WEBHOOK_PEERNETWORKINGOPT",
            "CloudNativeChapter_PeerNetworkingOpt",
            228,
            4,
            1.15,
            86.0,
            "PeerNetworkingOpt_CertificationExam_icebreaker_prompt_Evt033"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mentor_office_hrs_034",
            "mentor_office_hrs_techsymposium",
            "PDF_RENDER_POOL_PEERNETWORKINGOPT",
            "EngineeringGuild_PeerNetworkingOpt",
            292,
            5,
            1.3,
            81.0,
            "PeerNetworkingOpt_TechSymposium_mentor_office_hrs_Evt034"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mute_block_list_035",
            "mute_block_list_culturalfest",
            "TX_PESSIMISTIC_PEERNETWORKINGOPT",
            "CyberDefenseLab_PeerNetworkingOpt",
            81,
            1,
            1.45,
            93.5,
            "PeerNetworkingOpt_CulturalFest_mute_block_list_Evt035"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_opted_in_match_036",
            "opted_in_match_sportsleague",
            "INDEX_COVERED_PEERNETWORKINGOPT",
            "DebateUnion_PeerNetworkingOpt",
            100,
            2,
            1.6,
            97.0,
            "PeerNetworkingOpt_SportsLeague_opted_in_match_Evt036"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_shared_club_intro_037",
            "shared_club_intro_researchcolloquium",
            "WS_FANOUT_SHARD_PEERNETWORKINGOPT",
            "DesignCollective_PeerNetworkingOpt",
            129,
            3,
            1.75,
            93.8,
            "PeerNetworkingOpt_ResearchColloquium_shared_club_intro_Evt037"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_icebreaker_prompt_038",
            "icebreaker_prompt_opensourceday",
            "BATCH_ASYNC_JOB_PEERNETWORKINGOPT",
            "CloudNativeChapter_PeerNetworkingOpt",
            188,
            4,
            1.9,
            90.0,
            "PeerNetworkingOpt_OpenSourceDay_icebreaker_prompt_Evt038"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mentor_office_hrs_039",
            "mentor_office_hrs_keynoteplenary",
            "SANDBOX_WEBHOOK_PEERNETWORKINGOPT",
            "EngineeringGuild_PeerNetworkingOpt",
            252,
            5,
            2.05,
            86.0,
            "PeerNetworkingOpt_KeynotePlenary_mentor_office_hrs_Evt039"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mute_block_list_040",
            "mute_block_list_paneldebate",
            "PDF_RENDER_POOL_PEERNETWORKINGOPT",
            "CyberDefenseLab_PeerNetworkingOpt",
            316,
            1,
            1.0,
            81.0,
            "PeerNetworkingOpt_PanelDebate_mute_block_list_Evt040"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_opted_in_match_041",
            "opted_in_match_campushackathon",
            "TX_PESSIMISTIC_PEERNETWORKINGOPT",
            "DebateUnion_PeerNetworkingOpt",
            105,
            2,
            1.15,
            93.5,
            "PeerNetworkingOpt_CampusHackathon_opted_in_match_Evt041"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_shared_club_intro_042",
            "shared_club_intro_workshoplab",
            "INDEX_COVERED_PEERNETWORKINGOPT",
            "DesignCollective_PeerNetworkingOpt",
            40,
            3,
            1.3,
            97.0,
            "PeerNetworkingOpt_WorkshopLab_shared_club_intro_Evt042"
        ));
        return entries;
    }

    private static List<PeerNetworkingOptPolicyRule> loadStageGammaPolicies() {
        List<PeerNetworkingOptPolicyRule> entries = new ArrayList<>(22);
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_icebreaker_prompt_043",
            "icebreaker_prompt_paneldebate",
            "BATCH_ASYNC_JOB_PEERNETWORKINGOPT",
            "FinTechForum_PeerNetworkingOpt",
            124,
            4,
            1.45,
            91.2,
            "PeerNetworkingOpt_PanelDebate_icebreaker_prompt_Evt043"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mentor_office_hrs_044",
            "mentor_office_hrs_campushackathon",
            "SANDBOX_WEBHOOK_PEERNETWORKINGOPT",
            "EntrepreneurCell_PeerNetworkingOpt",
            188,
            5,
            1.6,
            87.2,
            "PeerNetworkingOpt_CampusHackathon_mentor_office_hrs_Evt044"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mute_block_list_045",
            "mute_block_list_workshoplab",
            "PDF_RENDER_POOL_PEERNETWORKINGOPT",
            "RoboticsSociety_PeerNetworkingOpt",
            252,
            1,
            1.75,
            82.2,
            "PeerNetworkingOpt_WorkshopLab_mute_block_list_Evt045"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_opted_in_match_046",
            "opted_in_match_careerexpo",
            "TX_PESSIMISTIC_PEERNETWORKINGOPT",
            "DataScienceClub_PeerNetworkingOpt",
            41,
            2,
            1.9,
            94.7,
            "PeerNetworkingOpt_CareerExpo_opted_in_match_Evt046"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_shared_club_intro_047",
            "shared_club_intro_alumnisummit",
            "INDEX_COVERED_PEERNETWORKINGOPT",
            "AthleticsCouncil_PeerNetworkingOpt",
            60,
            3,
            2.05,
            91.2,
            "PeerNetworkingOpt_AlumniSummit_shared_club_intro_Evt047"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_icebreaker_prompt_048",
            "icebreaker_prompt_founderpitch",
            "WS_FANOUT_SHARD_PEERNETWORKINGOPT",
            "FinTechForum_PeerNetworkingOpt",
            89,
            4,
            1.0,
            95.0,
            "PeerNetworkingOpt_FounderPitch_icebreaker_prompt_Evt048"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mentor_office_hrs_049",
            "mentor_office_hrs_volunteerdrive",
            "BATCH_ASYNC_JOB_PEERNETWORKINGOPT",
            "EntrepreneurCell_PeerNetworkingOpt",
            148,
            5,
            1.15,
            91.2,
            "PeerNetworkingOpt_VolunteerDrive_mentor_office_hrs_Evt049"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mute_block_list_050",
            "mute_block_list_cluborientation",
            "SANDBOX_WEBHOOK_PEERNETWORKINGOPT",
            "RoboticsSociety_PeerNetworkingOpt",
            212,
            1,
            1.3,
            87.2,
            "PeerNetworkingOpt_ClubOrientation_mute_block_list_Evt050"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_opted_in_match_051",
            "opted_in_match_certificationexam",
            "PDF_RENDER_POOL_PEERNETWORKINGOPT",
            "DataScienceClub_PeerNetworkingOpt",
            276,
            2,
            1.45,
            82.2,
            "PeerNetworkingOpt_CertificationExam_opted_in_match_Evt051"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_shared_club_intro_052",
            "shared_club_intro_techsymposium",
            "TX_PESSIMISTIC_PEERNETWORKINGOPT",
            "AthleticsCouncil_PeerNetworkingOpt",
            65,
            3,
            1.6,
            94.7,
            "PeerNetworkingOpt_TechSymposium_shared_club_intro_Evt052"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_icebreaker_prompt_053",
            "icebreaker_prompt_culturalfest",
            "INDEX_COVERED_PEERNETWORKINGOPT",
            "FinTechForum_PeerNetworkingOpt",
            84,
            4,
            1.75,
            91.2,
            "PeerNetworkingOpt_CulturalFest_icebreaker_prompt_Evt053"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mentor_office_hrs_054",
            "mentor_office_hrs_sportsleague",
            "WS_FANOUT_SHARD_PEERNETWORKINGOPT",
            "EntrepreneurCell_PeerNetworkingOpt",
            113,
            5,
            1.9,
            95.0,
            "PeerNetworkingOpt_SportsLeague_mentor_office_hrs_Evt054"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mute_block_list_055",
            "mute_block_list_researchcolloquium",
            "BATCH_ASYNC_JOB_PEERNETWORKINGOPT",
            "RoboticsSociety_PeerNetworkingOpt",
            172,
            1,
            2.05,
            91.2,
            "PeerNetworkingOpt_ResearchColloquium_mute_block_list_Evt055"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_opted_in_match_056",
            "opted_in_match_opensourceday",
            "SANDBOX_WEBHOOK_PEERNETWORKINGOPT",
            "DataScienceClub_PeerNetworkingOpt",
            236,
            2,
            1.0,
            87.2,
            "PeerNetworkingOpt_OpenSourceDay_opted_in_match_Evt056"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_shared_club_intro_057",
            "shared_club_intro_keynoteplenary",
            "PDF_RENDER_POOL_PEERNETWORKINGOPT",
            "AthleticsCouncil_PeerNetworkingOpt",
            300,
            3,
            1.15,
            82.2,
            "PeerNetworkingOpt_KeynotePlenary_shared_club_intro_Evt057"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_icebreaker_prompt_058",
            "icebreaker_prompt_paneldebate",
            "TX_PESSIMISTIC_PEERNETWORKINGOPT",
            "FinTechForum_PeerNetworkingOpt",
            89,
            4,
            1.3,
            94.7,
            "PeerNetworkingOpt_PanelDebate_icebreaker_prompt_Evt058"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mentor_office_hrs_059",
            "mentor_office_hrs_campushackathon",
            "INDEX_COVERED_PEERNETWORKINGOPT",
            "EntrepreneurCell_PeerNetworkingOpt",
            108,
            5,
            1.45,
            91.2,
            "PeerNetworkingOpt_CampusHackathon_mentor_office_hrs_Evt059"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mute_block_list_060",
            "mute_block_list_workshoplab",
            "WS_FANOUT_SHARD_PEERNETWORKINGOPT",
            "RoboticsSociety_PeerNetworkingOpt",
            137,
            1,
            1.6,
            95.0,
            "PeerNetworkingOpt_WorkshopLab_mute_block_list_Evt060"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_opted_in_match_061",
            "opted_in_match_careerexpo",
            "BATCH_ASYNC_JOB_PEERNETWORKINGOPT",
            "DataScienceClub_PeerNetworkingOpt",
            196,
            2,
            1.75,
            91.2,
            "PeerNetworkingOpt_CareerExpo_opted_in_match_Evt061"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_shared_club_intro_062",
            "shared_club_intro_alumnisummit",
            "SANDBOX_WEBHOOK_PEERNETWORKINGOPT",
            "AthleticsCouncil_PeerNetworkingOpt",
            260,
            3,
            1.9,
            87.2,
            "PeerNetworkingOpt_AlumniSummit_shared_club_intro_Evt062"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_icebreaker_prompt_063",
            "icebreaker_prompt_founderpitch",
            "PDF_RENDER_POOL_PEERNETWORKINGOPT",
            "FinTechForum_PeerNetworkingOpt",
            240,
            4,
            2.05,
            82.2,
            "PeerNetworkingOpt_FounderPitch_icebreaker_prompt_Evt063"
        ));
        return entries;
    }

    private static List<PeerNetworkingOptPolicyRule> loadStageDeltaPolicies() {
        List<PeerNetworkingOptPolicyRule> entries = new ArrayList<>(22);
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mentor_office_hrs_064",
            "mentor_office_hrs_careerexpo",
            "INDEX_COVERED_PEERNETWORKINGOPT",
            "CyberDefenseLab_PeerNetworkingOpt",
            44,
            5,
            1.0,
            92.4,
            "PeerNetworkingOpt_CareerExpo_mentor_office_hrs_Evt064"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mute_block_list_065",
            "mute_block_list_alumnisummit",
            "WS_FANOUT_SHARD_PEERNETWORKINGOPT",
            "DebateUnion_PeerNetworkingOpt",
            73,
            1,
            1.15,
            89.0,
            "PeerNetworkingOpt_AlumniSummit_mute_block_list_Evt065"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_opted_in_match_066",
            "opted_in_match_founderpitch",
            "BATCH_ASYNC_JOB_PEERNETWORKINGOPT",
            "DesignCollective_PeerNetworkingOpt",
            132,
            2,
            1.3,
            92.4,
            "PeerNetworkingOpt_FounderPitch_opted_in_match_Evt066"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_shared_club_intro_067",
            "shared_club_intro_volunteerdrive",
            "SANDBOX_WEBHOOK_PEERNETWORKINGOPT",
            "CloudNativeChapter_PeerNetworkingOpt",
            196,
            3,
            1.45,
            88.4,
            "PeerNetworkingOpt_VolunteerDrive_shared_club_intro_Evt067"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_icebreaker_prompt_068",
            "icebreaker_prompt_cluborientation",
            "PDF_RENDER_POOL_PEERNETWORKINGOPT",
            "EngineeringGuild_PeerNetworkingOpt",
            260,
            4,
            1.6,
            83.4,
            "PeerNetworkingOpt_ClubOrientation_icebreaker_prompt_Evt068"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mentor_office_hrs_069",
            "mentor_office_hrs_certificationexam",
            "TX_PESSIMISTIC_PEERNETWORKINGOPT",
            "CyberDefenseLab_PeerNetworkingOpt",
            49,
            5,
            1.75,
            95.9,
            "PeerNetworkingOpt_CertificationExam_mentor_office_hrs_Evt069"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mute_block_list_070",
            "mute_block_list_techsymposium",
            "INDEX_COVERED_PEERNETWORKINGOPT",
            "DebateUnion_PeerNetworkingOpt",
            68,
            1,
            1.9,
            92.4,
            "PeerNetworkingOpt_TechSymposium_mute_block_list_Evt070"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_opted_in_match_071",
            "opted_in_match_culturalfest",
            "WS_FANOUT_SHARD_PEERNETWORKINGOPT",
            "DesignCollective_PeerNetworkingOpt",
            97,
            2,
            2.05,
            89.0,
            "PeerNetworkingOpt_CulturalFest_opted_in_match_Evt071"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_shared_club_intro_072",
            "shared_club_intro_sportsleague",
            "BATCH_ASYNC_JOB_PEERNETWORKINGOPT",
            "CloudNativeChapter_PeerNetworkingOpt",
            156,
            3,
            1.0,
            92.4,
            "PeerNetworkingOpt_SportsLeague_shared_club_intro_Evt072"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_icebreaker_prompt_073",
            "icebreaker_prompt_researchcolloquium",
            "SANDBOX_WEBHOOK_PEERNETWORKINGOPT",
            "EngineeringGuild_PeerNetworkingOpt",
            220,
            4,
            1.15,
            88.4,
            "PeerNetworkingOpt_ResearchColloquium_icebreaker_prompt_Evt073"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mentor_office_hrs_074",
            "mentor_office_hrs_opensourceday",
            "PDF_RENDER_POOL_PEERNETWORKINGOPT",
            "CyberDefenseLab_PeerNetworkingOpt",
            284,
            5,
            1.3,
            83.4,
            "PeerNetworkingOpt_OpenSourceDay_mentor_office_hrs_Evt074"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mute_block_list_075",
            "mute_block_list_keynoteplenary",
            "TX_PESSIMISTIC_PEERNETWORKINGOPT",
            "DebateUnion_PeerNetworkingOpt",
            73,
            1,
            1.45,
            95.9,
            "PeerNetworkingOpt_KeynotePlenary_mute_block_list_Evt075"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_opted_in_match_076",
            "opted_in_match_paneldebate",
            "INDEX_COVERED_PEERNETWORKINGOPT",
            "DesignCollective_PeerNetworkingOpt",
            92,
            2,
            1.6,
            92.4,
            "PeerNetworkingOpt_PanelDebate_opted_in_match_Evt076"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_shared_club_intro_077",
            "shared_club_intro_campushackathon",
            "WS_FANOUT_SHARD_PEERNETWORKINGOPT",
            "CloudNativeChapter_PeerNetworkingOpt",
            121,
            3,
            1.75,
            89.0,
            "PeerNetworkingOpt_CampusHackathon_shared_club_intro_Evt077"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_icebreaker_prompt_078",
            "icebreaker_prompt_workshoplab",
            "BATCH_ASYNC_JOB_PEERNETWORKINGOPT",
            "EngineeringGuild_PeerNetworkingOpt",
            180,
            4,
            1.9,
            92.4,
            "PeerNetworkingOpt_WorkshopLab_icebreaker_prompt_Evt078"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mentor_office_hrs_079",
            "mentor_office_hrs_careerexpo",
            "SANDBOX_WEBHOOK_PEERNETWORKINGOPT",
            "CyberDefenseLab_PeerNetworkingOpt",
            244,
            5,
            2.05,
            88.4,
            "PeerNetworkingOpt_CareerExpo_mentor_office_hrs_Evt079"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mute_block_list_080",
            "mute_block_list_alumnisummit",
            "PDF_RENDER_POOL_PEERNETWORKINGOPT",
            "DebateUnion_PeerNetworkingOpt",
            308,
            1,
            1.0,
            83.4,
            "PeerNetworkingOpt_AlumniSummit_mute_block_list_Evt080"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_opted_in_match_081",
            "opted_in_match_founderpitch",
            "TX_PESSIMISTIC_PEERNETWORKINGOPT",
            "DesignCollective_PeerNetworkingOpt",
            97,
            2,
            1.15,
            95.9,
            "PeerNetworkingOpt_FounderPitch_opted_in_match_Evt081"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_shared_club_intro_082",
            "shared_club_intro_volunteerdrive",
            "INDEX_COVERED_PEERNETWORKINGOPT",
            "CloudNativeChapter_PeerNetworkingOpt",
            116,
            3,
            1.3,
            92.4,
            "PeerNetworkingOpt_VolunteerDrive_shared_club_intro_Evt082"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_icebreaker_prompt_083",
            "icebreaker_prompt_cluborientation",
            "WS_FANOUT_SHARD_PEERNETWORKINGOPT",
            "EngineeringGuild_PeerNetworkingOpt",
            145,
            4,
            1.45,
            89.0,
            "PeerNetworkingOpt_ClubOrientation_icebreaker_prompt_Evt083"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mentor_office_hrs_084",
            "mentor_office_hrs_certificationexam",
            "BATCH_ASYNC_JOB_PEERNETWORKINGOPT",
            "CyberDefenseLab_PeerNetworkingOpt",
            120,
            5,
            1.6,
            92.4,
            "PeerNetworkingOpt_CertificationExam_mentor_office_hrs_Evt084"
        ));
        return entries;
    }

    private static List<PeerNetworkingOptPolicyRule> loadStageEpsilonPolicies() {
        List<PeerNetworkingOptPolicyRule> entries = new ArrayList<>(22);
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mute_block_list_085",
            "mute_block_list_volunteerdrive",
            "PDF_RENDER_POOL_PEERNETWORKINGOPT",
            "DataScienceClub_PeerNetworkingOpt",
            244,
            1,
            1.75,
            84.6,
            "PeerNetworkingOpt_VolunteerDrive_mute_block_list_Evt085"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_opted_in_match_086",
            "opted_in_match_cluborientation",
            "TX_PESSIMISTIC_PEERNETWORKINGOPT",
            "AthleticsCouncil_PeerNetworkingOpt",
            33,
            2,
            1.9,
            97.0,
            "PeerNetworkingOpt_ClubOrientation_opted_in_match_Evt086"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_shared_club_intro_087",
            "shared_club_intro_certificationexam",
            "INDEX_COVERED_PEERNETWORKINGOPT",
            "FinTechForum_PeerNetworkingOpt",
            52,
            3,
            2.05,
            93.6,
            "PeerNetworkingOpt_CertificationExam_shared_club_intro_Evt087"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_icebreaker_prompt_088",
            "icebreaker_prompt_techsymposium",
            "WS_FANOUT_SHARD_PEERNETWORKINGOPT",
            "EntrepreneurCell_PeerNetworkingOpt",
            81,
            4,
            1.0,
            90.2,
            "PeerNetworkingOpt_TechSymposium_icebreaker_prompt_Evt088"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mentor_office_hrs_089",
            "mentor_office_hrs_culturalfest",
            "BATCH_ASYNC_JOB_PEERNETWORKINGOPT",
            "RoboticsSociety_PeerNetworkingOpt",
            140,
            5,
            1.15,
            86.4,
            "PeerNetworkingOpt_CulturalFest_mentor_office_hrs_Evt089"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mute_block_list_090",
            "mute_block_list_sportsleague",
            "SANDBOX_WEBHOOK_PEERNETWORKINGOPT",
            "DataScienceClub_PeerNetworkingOpt",
            204,
            1,
            1.3,
            89.6,
            "PeerNetworkingOpt_SportsLeague_mute_block_list_Evt090"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_opted_in_match_091",
            "opted_in_match_researchcolloquium",
            "PDF_RENDER_POOL_PEERNETWORKINGOPT",
            "AthleticsCouncil_PeerNetworkingOpt",
            268,
            2,
            1.45,
            84.6,
            "PeerNetworkingOpt_ResearchColloquium_opted_in_match_Evt091"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_shared_club_intro_092",
            "shared_club_intro_opensourceday",
            "TX_PESSIMISTIC_PEERNETWORKINGOPT",
            "FinTechForum_PeerNetworkingOpt",
            57,
            3,
            1.6,
            97.0,
            "PeerNetworkingOpt_OpenSourceDay_shared_club_intro_Evt092"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_icebreaker_prompt_093",
            "icebreaker_prompt_keynoteplenary",
            "INDEX_COVERED_PEERNETWORKINGOPT",
            "EntrepreneurCell_PeerNetworkingOpt",
            76,
            4,
            1.75,
            93.6,
            "PeerNetworkingOpt_KeynotePlenary_icebreaker_prompt_Evt093"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mentor_office_hrs_094",
            "mentor_office_hrs_paneldebate",
            "WS_FANOUT_SHARD_PEERNETWORKINGOPT",
            "RoboticsSociety_PeerNetworkingOpt",
            105,
            5,
            1.9,
            90.2,
            "PeerNetworkingOpt_PanelDebate_mentor_office_hrs_Evt094"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mute_block_list_095",
            "mute_block_list_campushackathon",
            "BATCH_ASYNC_JOB_PEERNETWORKINGOPT",
            "DataScienceClub_PeerNetworkingOpt",
            164,
            1,
            2.05,
            86.4,
            "PeerNetworkingOpt_CampusHackathon_mute_block_list_Evt095"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_opted_in_match_096",
            "opted_in_match_workshoplab",
            "SANDBOX_WEBHOOK_PEERNETWORKINGOPT",
            "AthleticsCouncil_PeerNetworkingOpt",
            228,
            2,
            1.0,
            89.6,
            "PeerNetworkingOpt_WorkshopLab_opted_in_match_Evt096"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_shared_club_intro_097",
            "shared_club_intro_careerexpo",
            "PDF_RENDER_POOL_PEERNETWORKINGOPT",
            "FinTechForum_PeerNetworkingOpt",
            292,
            3,
            1.15,
            84.6,
            "PeerNetworkingOpt_CareerExpo_shared_club_intro_Evt097"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_icebreaker_prompt_098",
            "icebreaker_prompt_alumnisummit",
            "TX_PESSIMISTIC_PEERNETWORKINGOPT",
            "EntrepreneurCell_PeerNetworkingOpt",
            81,
            4,
            1.3,
            97.0,
            "PeerNetworkingOpt_AlumniSummit_icebreaker_prompt_Evt098"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mentor_office_hrs_099",
            "mentor_office_hrs_founderpitch",
            "INDEX_COVERED_PEERNETWORKINGOPT",
            "RoboticsSociety_PeerNetworkingOpt",
            100,
            5,
            1.45,
            93.6,
            "PeerNetworkingOpt_FounderPitch_mentor_office_hrs_Evt099"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mute_block_list_100",
            "mute_block_list_volunteerdrive",
            "WS_FANOUT_SHARD_PEERNETWORKINGOPT",
            "DataScienceClub_PeerNetworkingOpt",
            129,
            1,
            1.6,
            90.2,
            "PeerNetworkingOpt_VolunteerDrive_mute_block_list_Evt100"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_opted_in_match_101",
            "opted_in_match_cluborientation",
            "BATCH_ASYNC_JOB_PEERNETWORKINGOPT",
            "AthleticsCouncil_PeerNetworkingOpt",
            188,
            2,
            1.75,
            86.4,
            "PeerNetworkingOpt_ClubOrientation_opted_in_match_Evt101"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_shared_club_intro_102",
            "shared_club_intro_certificationexam",
            "SANDBOX_WEBHOOK_PEERNETWORKINGOPT",
            "FinTechForum_PeerNetworkingOpt",
            252,
            3,
            1.9,
            89.6,
            "PeerNetworkingOpt_CertificationExam_shared_club_intro_Evt102"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_icebreaker_prompt_103",
            "icebreaker_prompt_techsymposium",
            "PDF_RENDER_POOL_PEERNETWORKINGOPT",
            "EntrepreneurCell_PeerNetworkingOpt",
            316,
            4,
            2.05,
            84.6,
            "PeerNetworkingOpt_TechSymposium_icebreaker_prompt_Evt103"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mentor_office_hrs_104",
            "mentor_office_hrs_culturalfest",
            "TX_PESSIMISTIC_PEERNETWORKINGOPT",
            "RoboticsSociety_PeerNetworkingOpt",
            105,
            5,
            1.0,
            97.0,
            "PeerNetworkingOpt_CulturalFest_mentor_office_hrs_Evt104"
        ));
        entries.add(new PeerNetworkingOptPolicyRule(
            "es_peer_networking_opt_mute_block_list_105",
            "mute_block_list_sportsleague",
            "INDEX_COVERED_PEERNETWORKINGOPT",
            "DataScienceClub_PeerNetworkingOpt",
            40,
            1,
            1.15,
            93.6,
            "PeerNetworkingOpt_SportsLeague_mute_block_list_Evt105"
        ));
        return entries;
    }

    public double computePeerNetworkingOptOptedInMatchSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for PeerNetworkingOpt.opted_in_match");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computePeerNetworkingOptSharedClubIntroSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for PeerNetworkingOpt.shared_club_intro");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computePeerNetworkingOptIcebreakerPromptSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for PeerNetworkingOpt.icebreaker_prompt");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computePeerNetworkingOptMentorOfficeHrsSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for PeerNetworkingOpt.mentor_office_hrs");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computePeerNetworkingOptMuteBlockListSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for PeerNetworkingOpt.mute_block_list");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
