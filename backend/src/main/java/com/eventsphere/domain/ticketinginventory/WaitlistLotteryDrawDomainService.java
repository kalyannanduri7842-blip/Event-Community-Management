package com.eventsphere.domain.ticketinginventory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class WaitlistLotteryDrawDomainService {

    public record WaitlistLotteryDrawPolicyRule(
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

    public record WaitlistLotteryDrawAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<WaitlistLotteryDrawPolicyRule> violations
    ) {}

    private final Map<String, WaitlistLotteryDrawPolicyRule> policyCatalog = new LinkedHashMap<>();

    public WaitlistLotteryDrawDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<WaitlistLotteryDrawPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public WaitlistLotteryDrawAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<WaitlistLotteryDrawPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new WaitlistLotteryDrawAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<WaitlistLotteryDrawPolicyRule> loadStageAlphaPolicies() {
        List<WaitlistLotteryDrawPolicyRule> entries = new ArrayList<>(22);
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_weighted_fair_seed_001",
            "weighted_fair_seed_techsymposium",
            "INDEX_COVERED_WAITLISTLOTTERYDRAW",
            "RoboticsSociety_WaitlistLotteryDraw",
            44,
            2,
            1.15,
            96.0,
            "WaitlistLotteryDraw_TechSymposium_weighted_fair_seed_Evt001"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_freshman_reserve_002",
            "freshman_reserve_culturalfest",
            "WS_FANOUT_SHARD_WAITLISTLOTTERYDRAW",
            "DataScienceClub_WaitlistLotteryDraw",
            73,
            3,
            1.3,
            92.6,
            "WaitlistLotteryDraw_CulturalFest_freshman_reserve_Evt002"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_claim_expiry_sweep_003",
            "claim_expiry_sweep_sportsleague",
            "BATCH_ASYNC_JOB_WAITLISTLOTTERYDRAW",
            "AthleticsCouncil_WaitlistLotteryDraw",
            132,
            4,
            1.45,
            88.8,
            "WaitlistLotteryDraw_SportsLeague_claim_expiry_sweep_Evt003"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_queue_eta_predict_004",
            "queue_eta_predict_researchcolloquium",
            "SANDBOX_WEBHOOK_WAITLISTLOTTERYDRAW",
            "FinTechForum_WaitlistLotteryDraw",
            196,
            5,
            1.6,
            84.8,
            "WaitlistLotteryDraw_ResearchColloquium_queue_eta_predict_Evt004"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_anti_scalp_limit_005",
            "anti_scalp_limit_opensourceday",
            "PDF_RENDER_POOL_WAITLISTLOTTERYDRAW",
            "EntrepreneurCell_WaitlistLotteryDraw",
            260,
            1,
            1.75,
            79.8,
            "WaitlistLotteryDraw_OpenSourceDay_anti_scalp_limit_Evt005"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_weighted_fair_seed_006",
            "weighted_fair_seed_keynoteplenary",
            "TX_PESSIMISTIC_WAITLISTLOTTERYDRAW",
            "RoboticsSociety_WaitlistLotteryDraw",
            49,
            2,
            1.9,
            97.0,
            "WaitlistLotteryDraw_KeynotePlenary_weighted_fair_seed_Evt006"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_freshman_reserve_007",
            "freshman_reserve_paneldebate",
            "INDEX_COVERED_WAITLISTLOTTERYDRAW",
            "DataScienceClub_WaitlistLotteryDraw",
            68,
            3,
            2.05,
            96.0,
            "WaitlistLotteryDraw_PanelDebate_freshman_reserve_Evt007"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_claim_expiry_sweep_008",
            "claim_expiry_sweep_campushackathon",
            "WS_FANOUT_SHARD_WAITLISTLOTTERYDRAW",
            "AthleticsCouncil_WaitlistLotteryDraw",
            97,
            4,
            1.0,
            92.6,
            "WaitlistLotteryDraw_CampusHackathon_claim_expiry_sweep_Evt008"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_queue_eta_predict_009",
            "queue_eta_predict_workshoplab",
            "BATCH_ASYNC_JOB_WAITLISTLOTTERYDRAW",
            "FinTechForum_WaitlistLotteryDraw",
            156,
            5,
            1.15,
            88.8,
            "WaitlistLotteryDraw_WorkshopLab_queue_eta_predict_Evt009"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_anti_scalp_limit_010",
            "anti_scalp_limit_careerexpo",
            "SANDBOX_WEBHOOK_WAITLISTLOTTERYDRAW",
            "EntrepreneurCell_WaitlistLotteryDraw",
            220,
            1,
            1.3,
            84.8,
            "WaitlistLotteryDraw_CareerExpo_anti_scalp_limit_Evt010"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_weighted_fair_seed_011",
            "weighted_fair_seed_alumnisummit",
            "PDF_RENDER_POOL_WAITLISTLOTTERYDRAW",
            "RoboticsSociety_WaitlistLotteryDraw",
            284,
            2,
            1.45,
            79.8,
            "WaitlistLotteryDraw_AlumniSummit_weighted_fair_seed_Evt011"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_freshman_reserve_012",
            "freshman_reserve_founderpitch",
            "TX_PESSIMISTIC_WAITLISTLOTTERYDRAW",
            "DataScienceClub_WaitlistLotteryDraw",
            73,
            3,
            1.6,
            97.0,
            "WaitlistLotteryDraw_FounderPitch_freshman_reserve_Evt012"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_claim_expiry_sweep_013",
            "claim_expiry_sweep_volunteerdrive",
            "INDEX_COVERED_WAITLISTLOTTERYDRAW",
            "AthleticsCouncil_WaitlistLotteryDraw",
            92,
            4,
            1.75,
            96.0,
            "WaitlistLotteryDraw_VolunteerDrive_claim_expiry_sweep_Evt013"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_queue_eta_predict_014",
            "queue_eta_predict_cluborientation",
            "WS_FANOUT_SHARD_WAITLISTLOTTERYDRAW",
            "FinTechForum_WaitlistLotteryDraw",
            121,
            5,
            1.9,
            92.6,
            "WaitlistLotteryDraw_ClubOrientation_queue_eta_predict_Evt014"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_anti_scalp_limit_015",
            "anti_scalp_limit_certificationexam",
            "BATCH_ASYNC_JOB_WAITLISTLOTTERYDRAW",
            "EntrepreneurCell_WaitlistLotteryDraw",
            180,
            1,
            2.05,
            88.8,
            "WaitlistLotteryDraw_CertificationExam_anti_scalp_limit_Evt015"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_weighted_fair_seed_016",
            "weighted_fair_seed_techsymposium",
            "SANDBOX_WEBHOOK_WAITLISTLOTTERYDRAW",
            "RoboticsSociety_WaitlistLotteryDraw",
            244,
            2,
            1.0,
            84.8,
            "WaitlistLotteryDraw_TechSymposium_weighted_fair_seed_Evt016"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_freshman_reserve_017",
            "freshman_reserve_culturalfest",
            "PDF_RENDER_POOL_WAITLISTLOTTERYDRAW",
            "DataScienceClub_WaitlistLotteryDraw",
            308,
            3,
            1.15,
            79.8,
            "WaitlistLotteryDraw_CulturalFest_freshman_reserve_Evt017"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_claim_expiry_sweep_018",
            "claim_expiry_sweep_sportsleague",
            "TX_PESSIMISTIC_WAITLISTLOTTERYDRAW",
            "AthleticsCouncil_WaitlistLotteryDraw",
            97,
            4,
            1.3,
            97.0,
            "WaitlistLotteryDraw_SportsLeague_claim_expiry_sweep_Evt018"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_queue_eta_predict_019",
            "queue_eta_predict_researchcolloquium",
            "INDEX_COVERED_WAITLISTLOTTERYDRAW",
            "FinTechForum_WaitlistLotteryDraw",
            116,
            5,
            1.45,
            96.0,
            "WaitlistLotteryDraw_ResearchColloquium_queue_eta_predict_Evt019"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_anti_scalp_limit_020",
            "anti_scalp_limit_opensourceday",
            "WS_FANOUT_SHARD_WAITLISTLOTTERYDRAW",
            "EntrepreneurCell_WaitlistLotteryDraw",
            145,
            1,
            1.6,
            92.6,
            "WaitlistLotteryDraw_OpenSourceDay_anti_scalp_limit_Evt020"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_weighted_fair_seed_021",
            "weighted_fair_seed_keynoteplenary",
            "BATCH_ASYNC_JOB_WAITLISTLOTTERYDRAW",
            "RoboticsSociety_WaitlistLotteryDraw",
            120,
            2,
            1.75,
            88.8,
            "WaitlistLotteryDraw_KeynotePlenary_weighted_fair_seed_Evt021"
        ));
        return entries;
    }

    private static List<WaitlistLotteryDrawPolicyRule> loadStageBetaPolicies() {
        List<WaitlistLotteryDrawPolicyRule> entries = new ArrayList<>(22);
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_freshman_reserve_022",
            "freshman_reserve_researchcolloquium",
            "PDF_RENDER_POOL_WAITLISTLOTTERYDRAW",
            "DesignCollective_WaitlistLotteryDraw",
            244,
            3,
            1.9,
            81.0,
            "WaitlistLotteryDraw_ResearchColloquium_freshman_reserve_Evt022"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_claim_expiry_sweep_023",
            "claim_expiry_sweep_opensourceday",
            "TX_PESSIMISTIC_WAITLISTLOTTERYDRAW",
            "CloudNativeChapter_WaitlistLotteryDraw",
            33,
            4,
            2.05,
            93.5,
            "WaitlistLotteryDraw_OpenSourceDay_claim_expiry_sweep_Evt023"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_queue_eta_predict_024",
            "queue_eta_predict_keynoteplenary",
            "INDEX_COVERED_WAITLISTLOTTERYDRAW",
            "EngineeringGuild_WaitlistLotteryDraw",
            52,
            5,
            1.0,
            97.0,
            "WaitlistLotteryDraw_KeynotePlenary_queue_eta_predict_Evt024"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_anti_scalp_limit_025",
            "anti_scalp_limit_paneldebate",
            "WS_FANOUT_SHARD_WAITLISTLOTTERYDRAW",
            "CyberDefenseLab_WaitlistLotteryDraw",
            81,
            1,
            1.15,
            93.8,
            "WaitlistLotteryDraw_PanelDebate_anti_scalp_limit_Evt025"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_weighted_fair_seed_026",
            "weighted_fair_seed_campushackathon",
            "BATCH_ASYNC_JOB_WAITLISTLOTTERYDRAW",
            "DebateUnion_WaitlistLotteryDraw",
            140,
            2,
            1.3,
            90.0,
            "WaitlistLotteryDraw_CampusHackathon_weighted_fair_seed_Evt026"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_freshman_reserve_027",
            "freshman_reserve_workshoplab",
            "SANDBOX_WEBHOOK_WAITLISTLOTTERYDRAW",
            "DesignCollective_WaitlistLotteryDraw",
            204,
            3,
            1.45,
            86.0,
            "WaitlistLotteryDraw_WorkshopLab_freshman_reserve_Evt027"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_claim_expiry_sweep_028",
            "claim_expiry_sweep_careerexpo",
            "PDF_RENDER_POOL_WAITLISTLOTTERYDRAW",
            "CloudNativeChapter_WaitlistLotteryDraw",
            268,
            4,
            1.6,
            81.0,
            "WaitlistLotteryDraw_CareerExpo_claim_expiry_sweep_Evt028"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_queue_eta_predict_029",
            "queue_eta_predict_alumnisummit",
            "TX_PESSIMISTIC_WAITLISTLOTTERYDRAW",
            "EngineeringGuild_WaitlistLotteryDraw",
            57,
            5,
            1.75,
            93.5,
            "WaitlistLotteryDraw_AlumniSummit_queue_eta_predict_Evt029"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_anti_scalp_limit_030",
            "anti_scalp_limit_founderpitch",
            "INDEX_COVERED_WAITLISTLOTTERYDRAW",
            "CyberDefenseLab_WaitlistLotteryDraw",
            76,
            1,
            1.9,
            97.0,
            "WaitlistLotteryDraw_FounderPitch_anti_scalp_limit_Evt030"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_weighted_fair_seed_031",
            "weighted_fair_seed_volunteerdrive",
            "WS_FANOUT_SHARD_WAITLISTLOTTERYDRAW",
            "DebateUnion_WaitlistLotteryDraw",
            105,
            2,
            2.05,
            93.8,
            "WaitlistLotteryDraw_VolunteerDrive_weighted_fair_seed_Evt031"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_freshman_reserve_032",
            "freshman_reserve_cluborientation",
            "BATCH_ASYNC_JOB_WAITLISTLOTTERYDRAW",
            "DesignCollective_WaitlistLotteryDraw",
            164,
            3,
            1.0,
            90.0,
            "WaitlistLotteryDraw_ClubOrientation_freshman_reserve_Evt032"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_claim_expiry_sweep_033",
            "claim_expiry_sweep_certificationexam",
            "SANDBOX_WEBHOOK_WAITLISTLOTTERYDRAW",
            "CloudNativeChapter_WaitlistLotteryDraw",
            228,
            4,
            1.15,
            86.0,
            "WaitlistLotteryDraw_CertificationExam_claim_expiry_sweep_Evt033"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_queue_eta_predict_034",
            "queue_eta_predict_techsymposium",
            "PDF_RENDER_POOL_WAITLISTLOTTERYDRAW",
            "EngineeringGuild_WaitlistLotteryDraw",
            292,
            5,
            1.3,
            81.0,
            "WaitlistLotteryDraw_TechSymposium_queue_eta_predict_Evt034"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_anti_scalp_limit_035",
            "anti_scalp_limit_culturalfest",
            "TX_PESSIMISTIC_WAITLISTLOTTERYDRAW",
            "CyberDefenseLab_WaitlistLotteryDraw",
            81,
            1,
            1.45,
            93.5,
            "WaitlistLotteryDraw_CulturalFest_anti_scalp_limit_Evt035"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_weighted_fair_seed_036",
            "weighted_fair_seed_sportsleague",
            "INDEX_COVERED_WAITLISTLOTTERYDRAW",
            "DebateUnion_WaitlistLotteryDraw",
            100,
            2,
            1.6,
            97.0,
            "WaitlistLotteryDraw_SportsLeague_weighted_fair_seed_Evt036"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_freshman_reserve_037",
            "freshman_reserve_researchcolloquium",
            "WS_FANOUT_SHARD_WAITLISTLOTTERYDRAW",
            "DesignCollective_WaitlistLotteryDraw",
            129,
            3,
            1.75,
            93.8,
            "WaitlistLotteryDraw_ResearchColloquium_freshman_reserve_Evt037"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_claim_expiry_sweep_038",
            "claim_expiry_sweep_opensourceday",
            "BATCH_ASYNC_JOB_WAITLISTLOTTERYDRAW",
            "CloudNativeChapter_WaitlistLotteryDraw",
            188,
            4,
            1.9,
            90.0,
            "WaitlistLotteryDraw_OpenSourceDay_claim_expiry_sweep_Evt038"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_queue_eta_predict_039",
            "queue_eta_predict_keynoteplenary",
            "SANDBOX_WEBHOOK_WAITLISTLOTTERYDRAW",
            "EngineeringGuild_WaitlistLotteryDraw",
            252,
            5,
            2.05,
            86.0,
            "WaitlistLotteryDraw_KeynotePlenary_queue_eta_predict_Evt039"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_anti_scalp_limit_040",
            "anti_scalp_limit_paneldebate",
            "PDF_RENDER_POOL_WAITLISTLOTTERYDRAW",
            "CyberDefenseLab_WaitlistLotteryDraw",
            316,
            1,
            1.0,
            81.0,
            "WaitlistLotteryDraw_PanelDebate_anti_scalp_limit_Evt040"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_weighted_fair_seed_041",
            "weighted_fair_seed_campushackathon",
            "TX_PESSIMISTIC_WAITLISTLOTTERYDRAW",
            "DebateUnion_WaitlistLotteryDraw",
            105,
            2,
            1.15,
            93.5,
            "WaitlistLotteryDraw_CampusHackathon_weighted_fair_seed_Evt041"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_freshman_reserve_042",
            "freshman_reserve_workshoplab",
            "INDEX_COVERED_WAITLISTLOTTERYDRAW",
            "DesignCollective_WaitlistLotteryDraw",
            40,
            3,
            1.3,
            97.0,
            "WaitlistLotteryDraw_WorkshopLab_freshman_reserve_Evt042"
        ));
        return entries;
    }

    private static List<WaitlistLotteryDrawPolicyRule> loadStageGammaPolicies() {
        List<WaitlistLotteryDrawPolicyRule> entries = new ArrayList<>(22);
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_claim_expiry_sweep_043",
            "claim_expiry_sweep_paneldebate",
            "BATCH_ASYNC_JOB_WAITLISTLOTTERYDRAW",
            "FinTechForum_WaitlistLotteryDraw",
            124,
            4,
            1.45,
            91.2,
            "WaitlistLotteryDraw_PanelDebate_claim_expiry_sweep_Evt043"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_queue_eta_predict_044",
            "queue_eta_predict_campushackathon",
            "SANDBOX_WEBHOOK_WAITLISTLOTTERYDRAW",
            "EntrepreneurCell_WaitlistLotteryDraw",
            188,
            5,
            1.6,
            87.2,
            "WaitlistLotteryDraw_CampusHackathon_queue_eta_predict_Evt044"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_anti_scalp_limit_045",
            "anti_scalp_limit_workshoplab",
            "PDF_RENDER_POOL_WAITLISTLOTTERYDRAW",
            "RoboticsSociety_WaitlistLotteryDraw",
            252,
            1,
            1.75,
            82.2,
            "WaitlistLotteryDraw_WorkshopLab_anti_scalp_limit_Evt045"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_weighted_fair_seed_046",
            "weighted_fair_seed_careerexpo",
            "TX_PESSIMISTIC_WAITLISTLOTTERYDRAW",
            "DataScienceClub_WaitlistLotteryDraw",
            41,
            2,
            1.9,
            94.7,
            "WaitlistLotteryDraw_CareerExpo_weighted_fair_seed_Evt046"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_freshman_reserve_047",
            "freshman_reserve_alumnisummit",
            "INDEX_COVERED_WAITLISTLOTTERYDRAW",
            "AthleticsCouncil_WaitlistLotteryDraw",
            60,
            3,
            2.05,
            91.2,
            "WaitlistLotteryDraw_AlumniSummit_freshman_reserve_Evt047"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_claim_expiry_sweep_048",
            "claim_expiry_sweep_founderpitch",
            "WS_FANOUT_SHARD_WAITLISTLOTTERYDRAW",
            "FinTechForum_WaitlistLotteryDraw",
            89,
            4,
            1.0,
            95.0,
            "WaitlistLotteryDraw_FounderPitch_claim_expiry_sweep_Evt048"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_queue_eta_predict_049",
            "queue_eta_predict_volunteerdrive",
            "BATCH_ASYNC_JOB_WAITLISTLOTTERYDRAW",
            "EntrepreneurCell_WaitlistLotteryDraw",
            148,
            5,
            1.15,
            91.2,
            "WaitlistLotteryDraw_VolunteerDrive_queue_eta_predict_Evt049"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_anti_scalp_limit_050",
            "anti_scalp_limit_cluborientation",
            "SANDBOX_WEBHOOK_WAITLISTLOTTERYDRAW",
            "RoboticsSociety_WaitlistLotteryDraw",
            212,
            1,
            1.3,
            87.2,
            "WaitlistLotteryDraw_ClubOrientation_anti_scalp_limit_Evt050"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_weighted_fair_seed_051",
            "weighted_fair_seed_certificationexam",
            "PDF_RENDER_POOL_WAITLISTLOTTERYDRAW",
            "DataScienceClub_WaitlistLotteryDraw",
            276,
            2,
            1.45,
            82.2,
            "WaitlistLotteryDraw_CertificationExam_weighted_fair_seed_Evt051"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_freshman_reserve_052",
            "freshman_reserve_techsymposium",
            "TX_PESSIMISTIC_WAITLISTLOTTERYDRAW",
            "AthleticsCouncil_WaitlistLotteryDraw",
            65,
            3,
            1.6,
            94.7,
            "WaitlistLotteryDraw_TechSymposium_freshman_reserve_Evt052"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_claim_expiry_sweep_053",
            "claim_expiry_sweep_culturalfest",
            "INDEX_COVERED_WAITLISTLOTTERYDRAW",
            "FinTechForum_WaitlistLotteryDraw",
            84,
            4,
            1.75,
            91.2,
            "WaitlistLotteryDraw_CulturalFest_claim_expiry_sweep_Evt053"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_queue_eta_predict_054",
            "queue_eta_predict_sportsleague",
            "WS_FANOUT_SHARD_WAITLISTLOTTERYDRAW",
            "EntrepreneurCell_WaitlistLotteryDraw",
            113,
            5,
            1.9,
            95.0,
            "WaitlistLotteryDraw_SportsLeague_queue_eta_predict_Evt054"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_anti_scalp_limit_055",
            "anti_scalp_limit_researchcolloquium",
            "BATCH_ASYNC_JOB_WAITLISTLOTTERYDRAW",
            "RoboticsSociety_WaitlistLotteryDraw",
            172,
            1,
            2.05,
            91.2,
            "WaitlistLotteryDraw_ResearchColloquium_anti_scalp_limit_Evt055"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_weighted_fair_seed_056",
            "weighted_fair_seed_opensourceday",
            "SANDBOX_WEBHOOK_WAITLISTLOTTERYDRAW",
            "DataScienceClub_WaitlistLotteryDraw",
            236,
            2,
            1.0,
            87.2,
            "WaitlistLotteryDraw_OpenSourceDay_weighted_fair_seed_Evt056"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_freshman_reserve_057",
            "freshman_reserve_keynoteplenary",
            "PDF_RENDER_POOL_WAITLISTLOTTERYDRAW",
            "AthleticsCouncil_WaitlistLotteryDraw",
            300,
            3,
            1.15,
            82.2,
            "WaitlistLotteryDraw_KeynotePlenary_freshman_reserve_Evt057"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_claim_expiry_sweep_058",
            "claim_expiry_sweep_paneldebate",
            "TX_PESSIMISTIC_WAITLISTLOTTERYDRAW",
            "FinTechForum_WaitlistLotteryDraw",
            89,
            4,
            1.3,
            94.7,
            "WaitlistLotteryDraw_PanelDebate_claim_expiry_sweep_Evt058"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_queue_eta_predict_059",
            "queue_eta_predict_campushackathon",
            "INDEX_COVERED_WAITLISTLOTTERYDRAW",
            "EntrepreneurCell_WaitlistLotteryDraw",
            108,
            5,
            1.45,
            91.2,
            "WaitlistLotteryDraw_CampusHackathon_queue_eta_predict_Evt059"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_anti_scalp_limit_060",
            "anti_scalp_limit_workshoplab",
            "WS_FANOUT_SHARD_WAITLISTLOTTERYDRAW",
            "RoboticsSociety_WaitlistLotteryDraw",
            137,
            1,
            1.6,
            95.0,
            "WaitlistLotteryDraw_WorkshopLab_anti_scalp_limit_Evt060"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_weighted_fair_seed_061",
            "weighted_fair_seed_careerexpo",
            "BATCH_ASYNC_JOB_WAITLISTLOTTERYDRAW",
            "DataScienceClub_WaitlistLotteryDraw",
            196,
            2,
            1.75,
            91.2,
            "WaitlistLotteryDraw_CareerExpo_weighted_fair_seed_Evt061"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_freshman_reserve_062",
            "freshman_reserve_alumnisummit",
            "SANDBOX_WEBHOOK_WAITLISTLOTTERYDRAW",
            "AthleticsCouncil_WaitlistLotteryDraw",
            260,
            3,
            1.9,
            87.2,
            "WaitlistLotteryDraw_AlumniSummit_freshman_reserve_Evt062"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_claim_expiry_sweep_063",
            "claim_expiry_sweep_founderpitch",
            "PDF_RENDER_POOL_WAITLISTLOTTERYDRAW",
            "FinTechForum_WaitlistLotteryDraw",
            240,
            4,
            2.05,
            82.2,
            "WaitlistLotteryDraw_FounderPitch_claim_expiry_sweep_Evt063"
        ));
        return entries;
    }

    private static List<WaitlistLotteryDrawPolicyRule> loadStageDeltaPolicies() {
        List<WaitlistLotteryDrawPolicyRule> entries = new ArrayList<>(22);
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_queue_eta_predict_064",
            "queue_eta_predict_careerexpo",
            "INDEX_COVERED_WAITLISTLOTTERYDRAW",
            "CyberDefenseLab_WaitlistLotteryDraw",
            44,
            5,
            1.0,
            92.4,
            "WaitlistLotteryDraw_CareerExpo_queue_eta_predict_Evt064"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_anti_scalp_limit_065",
            "anti_scalp_limit_alumnisummit",
            "WS_FANOUT_SHARD_WAITLISTLOTTERYDRAW",
            "DebateUnion_WaitlistLotteryDraw",
            73,
            1,
            1.15,
            89.0,
            "WaitlistLotteryDraw_AlumniSummit_anti_scalp_limit_Evt065"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_weighted_fair_seed_066",
            "weighted_fair_seed_founderpitch",
            "BATCH_ASYNC_JOB_WAITLISTLOTTERYDRAW",
            "DesignCollective_WaitlistLotteryDraw",
            132,
            2,
            1.3,
            92.4,
            "WaitlistLotteryDraw_FounderPitch_weighted_fair_seed_Evt066"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_freshman_reserve_067",
            "freshman_reserve_volunteerdrive",
            "SANDBOX_WEBHOOK_WAITLISTLOTTERYDRAW",
            "CloudNativeChapter_WaitlistLotteryDraw",
            196,
            3,
            1.45,
            88.4,
            "WaitlistLotteryDraw_VolunteerDrive_freshman_reserve_Evt067"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_claim_expiry_sweep_068",
            "claim_expiry_sweep_cluborientation",
            "PDF_RENDER_POOL_WAITLISTLOTTERYDRAW",
            "EngineeringGuild_WaitlistLotteryDraw",
            260,
            4,
            1.6,
            83.4,
            "WaitlistLotteryDraw_ClubOrientation_claim_expiry_sweep_Evt068"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_queue_eta_predict_069",
            "queue_eta_predict_certificationexam",
            "TX_PESSIMISTIC_WAITLISTLOTTERYDRAW",
            "CyberDefenseLab_WaitlistLotteryDraw",
            49,
            5,
            1.75,
            95.9,
            "WaitlistLotteryDraw_CertificationExam_queue_eta_predict_Evt069"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_anti_scalp_limit_070",
            "anti_scalp_limit_techsymposium",
            "INDEX_COVERED_WAITLISTLOTTERYDRAW",
            "DebateUnion_WaitlistLotteryDraw",
            68,
            1,
            1.9,
            92.4,
            "WaitlistLotteryDraw_TechSymposium_anti_scalp_limit_Evt070"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_weighted_fair_seed_071",
            "weighted_fair_seed_culturalfest",
            "WS_FANOUT_SHARD_WAITLISTLOTTERYDRAW",
            "DesignCollective_WaitlistLotteryDraw",
            97,
            2,
            2.05,
            89.0,
            "WaitlistLotteryDraw_CulturalFest_weighted_fair_seed_Evt071"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_freshman_reserve_072",
            "freshman_reserve_sportsleague",
            "BATCH_ASYNC_JOB_WAITLISTLOTTERYDRAW",
            "CloudNativeChapter_WaitlistLotteryDraw",
            156,
            3,
            1.0,
            92.4,
            "WaitlistLotteryDraw_SportsLeague_freshman_reserve_Evt072"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_claim_expiry_sweep_073",
            "claim_expiry_sweep_researchcolloquium",
            "SANDBOX_WEBHOOK_WAITLISTLOTTERYDRAW",
            "EngineeringGuild_WaitlistLotteryDraw",
            220,
            4,
            1.15,
            88.4,
            "WaitlistLotteryDraw_ResearchColloquium_claim_expiry_sweep_Evt073"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_queue_eta_predict_074",
            "queue_eta_predict_opensourceday",
            "PDF_RENDER_POOL_WAITLISTLOTTERYDRAW",
            "CyberDefenseLab_WaitlistLotteryDraw",
            284,
            5,
            1.3,
            83.4,
            "WaitlistLotteryDraw_OpenSourceDay_queue_eta_predict_Evt074"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_anti_scalp_limit_075",
            "anti_scalp_limit_keynoteplenary",
            "TX_PESSIMISTIC_WAITLISTLOTTERYDRAW",
            "DebateUnion_WaitlistLotteryDraw",
            73,
            1,
            1.45,
            95.9,
            "WaitlistLotteryDraw_KeynotePlenary_anti_scalp_limit_Evt075"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_weighted_fair_seed_076",
            "weighted_fair_seed_paneldebate",
            "INDEX_COVERED_WAITLISTLOTTERYDRAW",
            "DesignCollective_WaitlistLotteryDraw",
            92,
            2,
            1.6,
            92.4,
            "WaitlistLotteryDraw_PanelDebate_weighted_fair_seed_Evt076"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_freshman_reserve_077",
            "freshman_reserve_campushackathon",
            "WS_FANOUT_SHARD_WAITLISTLOTTERYDRAW",
            "CloudNativeChapter_WaitlistLotteryDraw",
            121,
            3,
            1.75,
            89.0,
            "WaitlistLotteryDraw_CampusHackathon_freshman_reserve_Evt077"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_claim_expiry_sweep_078",
            "claim_expiry_sweep_workshoplab",
            "BATCH_ASYNC_JOB_WAITLISTLOTTERYDRAW",
            "EngineeringGuild_WaitlistLotteryDraw",
            180,
            4,
            1.9,
            92.4,
            "WaitlistLotteryDraw_WorkshopLab_claim_expiry_sweep_Evt078"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_queue_eta_predict_079",
            "queue_eta_predict_careerexpo",
            "SANDBOX_WEBHOOK_WAITLISTLOTTERYDRAW",
            "CyberDefenseLab_WaitlistLotteryDraw",
            244,
            5,
            2.05,
            88.4,
            "WaitlistLotteryDraw_CareerExpo_queue_eta_predict_Evt079"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_anti_scalp_limit_080",
            "anti_scalp_limit_alumnisummit",
            "PDF_RENDER_POOL_WAITLISTLOTTERYDRAW",
            "DebateUnion_WaitlistLotteryDraw",
            308,
            1,
            1.0,
            83.4,
            "WaitlistLotteryDraw_AlumniSummit_anti_scalp_limit_Evt080"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_weighted_fair_seed_081",
            "weighted_fair_seed_founderpitch",
            "TX_PESSIMISTIC_WAITLISTLOTTERYDRAW",
            "DesignCollective_WaitlistLotteryDraw",
            97,
            2,
            1.15,
            95.9,
            "WaitlistLotteryDraw_FounderPitch_weighted_fair_seed_Evt081"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_freshman_reserve_082",
            "freshman_reserve_volunteerdrive",
            "INDEX_COVERED_WAITLISTLOTTERYDRAW",
            "CloudNativeChapter_WaitlistLotteryDraw",
            116,
            3,
            1.3,
            92.4,
            "WaitlistLotteryDraw_VolunteerDrive_freshman_reserve_Evt082"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_claim_expiry_sweep_083",
            "claim_expiry_sweep_cluborientation",
            "WS_FANOUT_SHARD_WAITLISTLOTTERYDRAW",
            "EngineeringGuild_WaitlistLotteryDraw",
            145,
            4,
            1.45,
            89.0,
            "WaitlistLotteryDraw_ClubOrientation_claim_expiry_sweep_Evt083"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_queue_eta_predict_084",
            "queue_eta_predict_certificationexam",
            "BATCH_ASYNC_JOB_WAITLISTLOTTERYDRAW",
            "CyberDefenseLab_WaitlistLotteryDraw",
            120,
            5,
            1.6,
            92.4,
            "WaitlistLotteryDraw_CertificationExam_queue_eta_predict_Evt084"
        ));
        return entries;
    }

    private static List<WaitlistLotteryDrawPolicyRule> loadStageEpsilonPolicies() {
        List<WaitlistLotteryDrawPolicyRule> entries = new ArrayList<>(22);
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_anti_scalp_limit_085",
            "anti_scalp_limit_volunteerdrive",
            "PDF_RENDER_POOL_WAITLISTLOTTERYDRAW",
            "DataScienceClub_WaitlistLotteryDraw",
            244,
            1,
            1.75,
            84.6,
            "WaitlistLotteryDraw_VolunteerDrive_anti_scalp_limit_Evt085"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_weighted_fair_seed_086",
            "weighted_fair_seed_cluborientation",
            "TX_PESSIMISTIC_WAITLISTLOTTERYDRAW",
            "AthleticsCouncil_WaitlistLotteryDraw",
            33,
            2,
            1.9,
            97.0,
            "WaitlistLotteryDraw_ClubOrientation_weighted_fair_seed_Evt086"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_freshman_reserve_087",
            "freshman_reserve_certificationexam",
            "INDEX_COVERED_WAITLISTLOTTERYDRAW",
            "FinTechForum_WaitlistLotteryDraw",
            52,
            3,
            2.05,
            93.6,
            "WaitlistLotteryDraw_CertificationExam_freshman_reserve_Evt087"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_claim_expiry_sweep_088",
            "claim_expiry_sweep_techsymposium",
            "WS_FANOUT_SHARD_WAITLISTLOTTERYDRAW",
            "EntrepreneurCell_WaitlistLotteryDraw",
            81,
            4,
            1.0,
            90.2,
            "WaitlistLotteryDraw_TechSymposium_claim_expiry_sweep_Evt088"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_queue_eta_predict_089",
            "queue_eta_predict_culturalfest",
            "BATCH_ASYNC_JOB_WAITLISTLOTTERYDRAW",
            "RoboticsSociety_WaitlistLotteryDraw",
            140,
            5,
            1.15,
            86.4,
            "WaitlistLotteryDraw_CulturalFest_queue_eta_predict_Evt089"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_anti_scalp_limit_090",
            "anti_scalp_limit_sportsleague",
            "SANDBOX_WEBHOOK_WAITLISTLOTTERYDRAW",
            "DataScienceClub_WaitlistLotteryDraw",
            204,
            1,
            1.3,
            89.6,
            "WaitlistLotteryDraw_SportsLeague_anti_scalp_limit_Evt090"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_weighted_fair_seed_091",
            "weighted_fair_seed_researchcolloquium",
            "PDF_RENDER_POOL_WAITLISTLOTTERYDRAW",
            "AthleticsCouncil_WaitlistLotteryDraw",
            268,
            2,
            1.45,
            84.6,
            "WaitlistLotteryDraw_ResearchColloquium_weighted_fair_seed_Evt091"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_freshman_reserve_092",
            "freshman_reserve_opensourceday",
            "TX_PESSIMISTIC_WAITLISTLOTTERYDRAW",
            "FinTechForum_WaitlistLotteryDraw",
            57,
            3,
            1.6,
            97.0,
            "WaitlistLotteryDraw_OpenSourceDay_freshman_reserve_Evt092"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_claim_expiry_sweep_093",
            "claim_expiry_sweep_keynoteplenary",
            "INDEX_COVERED_WAITLISTLOTTERYDRAW",
            "EntrepreneurCell_WaitlistLotteryDraw",
            76,
            4,
            1.75,
            93.6,
            "WaitlistLotteryDraw_KeynotePlenary_claim_expiry_sweep_Evt093"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_queue_eta_predict_094",
            "queue_eta_predict_paneldebate",
            "WS_FANOUT_SHARD_WAITLISTLOTTERYDRAW",
            "RoboticsSociety_WaitlistLotteryDraw",
            105,
            5,
            1.9,
            90.2,
            "WaitlistLotteryDraw_PanelDebate_queue_eta_predict_Evt094"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_anti_scalp_limit_095",
            "anti_scalp_limit_campushackathon",
            "BATCH_ASYNC_JOB_WAITLISTLOTTERYDRAW",
            "DataScienceClub_WaitlistLotteryDraw",
            164,
            1,
            2.05,
            86.4,
            "WaitlistLotteryDraw_CampusHackathon_anti_scalp_limit_Evt095"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_weighted_fair_seed_096",
            "weighted_fair_seed_workshoplab",
            "SANDBOX_WEBHOOK_WAITLISTLOTTERYDRAW",
            "AthleticsCouncil_WaitlistLotteryDraw",
            228,
            2,
            1.0,
            89.6,
            "WaitlistLotteryDraw_WorkshopLab_weighted_fair_seed_Evt096"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_freshman_reserve_097",
            "freshman_reserve_careerexpo",
            "PDF_RENDER_POOL_WAITLISTLOTTERYDRAW",
            "FinTechForum_WaitlistLotteryDraw",
            292,
            3,
            1.15,
            84.6,
            "WaitlistLotteryDraw_CareerExpo_freshman_reserve_Evt097"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_claim_expiry_sweep_098",
            "claim_expiry_sweep_alumnisummit",
            "TX_PESSIMISTIC_WAITLISTLOTTERYDRAW",
            "EntrepreneurCell_WaitlistLotteryDraw",
            81,
            4,
            1.3,
            97.0,
            "WaitlistLotteryDraw_AlumniSummit_claim_expiry_sweep_Evt098"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_queue_eta_predict_099",
            "queue_eta_predict_founderpitch",
            "INDEX_COVERED_WAITLISTLOTTERYDRAW",
            "RoboticsSociety_WaitlistLotteryDraw",
            100,
            5,
            1.45,
            93.6,
            "WaitlistLotteryDraw_FounderPitch_queue_eta_predict_Evt099"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_anti_scalp_limit_100",
            "anti_scalp_limit_volunteerdrive",
            "WS_FANOUT_SHARD_WAITLISTLOTTERYDRAW",
            "DataScienceClub_WaitlistLotteryDraw",
            129,
            1,
            1.6,
            90.2,
            "WaitlistLotteryDraw_VolunteerDrive_anti_scalp_limit_Evt100"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_weighted_fair_seed_101",
            "weighted_fair_seed_cluborientation",
            "BATCH_ASYNC_JOB_WAITLISTLOTTERYDRAW",
            "AthleticsCouncil_WaitlistLotteryDraw",
            188,
            2,
            1.75,
            86.4,
            "WaitlistLotteryDraw_ClubOrientation_weighted_fair_seed_Evt101"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_freshman_reserve_102",
            "freshman_reserve_certificationexam",
            "SANDBOX_WEBHOOK_WAITLISTLOTTERYDRAW",
            "FinTechForum_WaitlistLotteryDraw",
            252,
            3,
            1.9,
            89.6,
            "WaitlistLotteryDraw_CertificationExam_freshman_reserve_Evt102"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_claim_expiry_sweep_103",
            "claim_expiry_sweep_techsymposium",
            "PDF_RENDER_POOL_WAITLISTLOTTERYDRAW",
            "EntrepreneurCell_WaitlistLotteryDraw",
            316,
            4,
            2.05,
            84.6,
            "WaitlistLotteryDraw_TechSymposium_claim_expiry_sweep_Evt103"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_queue_eta_predict_104",
            "queue_eta_predict_culturalfest",
            "TX_PESSIMISTIC_WAITLISTLOTTERYDRAW",
            "RoboticsSociety_WaitlistLotteryDraw",
            105,
            5,
            1.0,
            97.0,
            "WaitlistLotteryDraw_CulturalFest_queue_eta_predict_Evt104"
        ));
        entries.add(new WaitlistLotteryDrawPolicyRule(
            "es_waitlist_lottery_draw_anti_scalp_limit_105",
            "anti_scalp_limit_sportsleague",
            "INDEX_COVERED_WAITLISTLOTTERYDRAW",
            "DataScienceClub_WaitlistLotteryDraw",
            40,
            1,
            1.15,
            93.6,
            "WaitlistLotteryDraw_SportsLeague_anti_scalp_limit_Evt105"
        ));
        return entries;
    }

    public double computeWaitlistLotteryDrawWeightedFairSeedSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for WaitlistLotteryDraw.weighted_fair_seed");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeWaitlistLotteryDrawFreshmanReserveSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for WaitlistLotteryDraw.freshman_reserve");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeWaitlistLotteryDrawClaimExpirySweepSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for WaitlistLotteryDraw.claim_expiry_sweep");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeWaitlistLotteryDrawQueueEtaPredictSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for WaitlistLotteryDraw.queue_eta_predict");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeWaitlistLotteryDrawAntiScalpLimitSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for WaitlistLotteryDraw.anti_scalp_limit");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
