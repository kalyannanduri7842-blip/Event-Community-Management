package com.eventsphere.domain.communityhub;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class JoinIntakeRouterDomainService {

    public record JoinIntakeRouterPolicyRule(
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

    public record JoinIntakeRouterAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<JoinIntakeRouterPolicyRule> violations
    ) {}

    private final Map<String, JoinIntakeRouterPolicyRule> policyCatalog = new LinkedHashMap<>();

    public JoinIntakeRouterDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<JoinIntakeRouterPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public JoinIntakeRouterAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<JoinIntakeRouterPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new JoinIntakeRouterAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<JoinIntakeRouterPolicyRule> loadStageAlphaPolicies() {
        List<JoinIntakeRouterPolicyRule> entries = new ArrayList<>(22);
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_private_invite_code_001",
            "private_invite_code_techsymposium",
            "INDEX_COVERED_JOININTAKEROUTER",
            "RoboticsSociety_JoinIntakeRouter",
            44,
            2,
            1.15,
            96.0,
            "JoinIntakeRouter_TechSymposium_private_invite_code_Evt001"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_portfolio_screen_002",
            "portfolio_screen_culturalfest",
            "WS_FANOUT_SHARD_JOININTAKEROUTER",
            "DataScienceClub_JoinIntakeRouter",
            73,
            3,
            1.3,
            92.6,
            "JoinIntakeRouter_CulturalFest_portfolio_screen_Evt002"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_capacity_wait_cap_003",
            "capacity_wait_cap_sportsleague",
            "BATCH_ASYNC_JOB_JOININTAKEROUTER",
            "AthleticsCouncil_JoinIntakeRouter",
            132,
            4,
            1.45,
            88.8,
            "JoinIntakeRouter_SportsLeague_capacity_wait_cap_Evt003"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_chapter_auto_tag_004",
            "chapter_auto_tag_researchcolloquium",
            "SANDBOX_WEBHOOK_JOININTAKEROUTER",
            "FinTechForum_JoinIntakeRouter",
            196,
            5,
            1.6,
            84.8,
            "JoinIntakeRouter_ResearchColloquium_chapter_auto_tag_Evt004"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_alumni_transition_005",
            "alumni_transition_opensourceday",
            "PDF_RENDER_POOL_JOININTAKEROUTER",
            "EntrepreneurCell_JoinIntakeRouter",
            260,
            1,
            1.75,
            79.8,
            "JoinIntakeRouter_OpenSourceDay_alumni_transition_Evt005"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_private_invite_code_006",
            "private_invite_code_keynoteplenary",
            "TX_PESSIMISTIC_JOININTAKEROUTER",
            "RoboticsSociety_JoinIntakeRouter",
            49,
            2,
            1.9,
            97.0,
            "JoinIntakeRouter_KeynotePlenary_private_invite_code_Evt006"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_portfolio_screen_007",
            "portfolio_screen_paneldebate",
            "INDEX_COVERED_JOININTAKEROUTER",
            "DataScienceClub_JoinIntakeRouter",
            68,
            3,
            2.05,
            96.0,
            "JoinIntakeRouter_PanelDebate_portfolio_screen_Evt007"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_capacity_wait_cap_008",
            "capacity_wait_cap_campushackathon",
            "WS_FANOUT_SHARD_JOININTAKEROUTER",
            "AthleticsCouncil_JoinIntakeRouter",
            97,
            4,
            1.0,
            92.6,
            "JoinIntakeRouter_CampusHackathon_capacity_wait_cap_Evt008"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_chapter_auto_tag_009",
            "chapter_auto_tag_workshoplab",
            "BATCH_ASYNC_JOB_JOININTAKEROUTER",
            "FinTechForum_JoinIntakeRouter",
            156,
            5,
            1.15,
            88.8,
            "JoinIntakeRouter_WorkshopLab_chapter_auto_tag_Evt009"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_alumni_transition_010",
            "alumni_transition_careerexpo",
            "SANDBOX_WEBHOOK_JOININTAKEROUTER",
            "EntrepreneurCell_JoinIntakeRouter",
            220,
            1,
            1.3,
            84.8,
            "JoinIntakeRouter_CareerExpo_alumni_transition_Evt010"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_private_invite_code_011",
            "private_invite_code_alumnisummit",
            "PDF_RENDER_POOL_JOININTAKEROUTER",
            "RoboticsSociety_JoinIntakeRouter",
            284,
            2,
            1.45,
            79.8,
            "JoinIntakeRouter_AlumniSummit_private_invite_code_Evt011"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_portfolio_screen_012",
            "portfolio_screen_founderpitch",
            "TX_PESSIMISTIC_JOININTAKEROUTER",
            "DataScienceClub_JoinIntakeRouter",
            73,
            3,
            1.6,
            97.0,
            "JoinIntakeRouter_FounderPitch_portfolio_screen_Evt012"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_capacity_wait_cap_013",
            "capacity_wait_cap_volunteerdrive",
            "INDEX_COVERED_JOININTAKEROUTER",
            "AthleticsCouncil_JoinIntakeRouter",
            92,
            4,
            1.75,
            96.0,
            "JoinIntakeRouter_VolunteerDrive_capacity_wait_cap_Evt013"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_chapter_auto_tag_014",
            "chapter_auto_tag_cluborientation",
            "WS_FANOUT_SHARD_JOININTAKEROUTER",
            "FinTechForum_JoinIntakeRouter",
            121,
            5,
            1.9,
            92.6,
            "JoinIntakeRouter_ClubOrientation_chapter_auto_tag_Evt014"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_alumni_transition_015",
            "alumni_transition_certificationexam",
            "BATCH_ASYNC_JOB_JOININTAKEROUTER",
            "EntrepreneurCell_JoinIntakeRouter",
            180,
            1,
            2.05,
            88.8,
            "JoinIntakeRouter_CertificationExam_alumni_transition_Evt015"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_private_invite_code_016",
            "private_invite_code_techsymposium",
            "SANDBOX_WEBHOOK_JOININTAKEROUTER",
            "RoboticsSociety_JoinIntakeRouter",
            244,
            2,
            1.0,
            84.8,
            "JoinIntakeRouter_TechSymposium_private_invite_code_Evt016"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_portfolio_screen_017",
            "portfolio_screen_culturalfest",
            "PDF_RENDER_POOL_JOININTAKEROUTER",
            "DataScienceClub_JoinIntakeRouter",
            308,
            3,
            1.15,
            79.8,
            "JoinIntakeRouter_CulturalFest_portfolio_screen_Evt017"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_capacity_wait_cap_018",
            "capacity_wait_cap_sportsleague",
            "TX_PESSIMISTIC_JOININTAKEROUTER",
            "AthleticsCouncil_JoinIntakeRouter",
            97,
            4,
            1.3,
            97.0,
            "JoinIntakeRouter_SportsLeague_capacity_wait_cap_Evt018"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_chapter_auto_tag_019",
            "chapter_auto_tag_researchcolloquium",
            "INDEX_COVERED_JOININTAKEROUTER",
            "FinTechForum_JoinIntakeRouter",
            116,
            5,
            1.45,
            96.0,
            "JoinIntakeRouter_ResearchColloquium_chapter_auto_tag_Evt019"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_alumni_transition_020",
            "alumni_transition_opensourceday",
            "WS_FANOUT_SHARD_JOININTAKEROUTER",
            "EntrepreneurCell_JoinIntakeRouter",
            145,
            1,
            1.6,
            92.6,
            "JoinIntakeRouter_OpenSourceDay_alumni_transition_Evt020"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_private_invite_code_021",
            "private_invite_code_keynoteplenary",
            "BATCH_ASYNC_JOB_JOININTAKEROUTER",
            "RoboticsSociety_JoinIntakeRouter",
            120,
            2,
            1.75,
            88.8,
            "JoinIntakeRouter_KeynotePlenary_private_invite_code_Evt021"
        ));
        return entries;
    }

    private static List<JoinIntakeRouterPolicyRule> loadStageBetaPolicies() {
        List<JoinIntakeRouterPolicyRule> entries = new ArrayList<>(22);
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_portfolio_screen_022",
            "portfolio_screen_researchcolloquium",
            "PDF_RENDER_POOL_JOININTAKEROUTER",
            "DesignCollective_JoinIntakeRouter",
            244,
            3,
            1.9,
            81.0,
            "JoinIntakeRouter_ResearchColloquium_portfolio_screen_Evt022"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_capacity_wait_cap_023",
            "capacity_wait_cap_opensourceday",
            "TX_PESSIMISTIC_JOININTAKEROUTER",
            "CloudNativeChapter_JoinIntakeRouter",
            33,
            4,
            2.05,
            93.5,
            "JoinIntakeRouter_OpenSourceDay_capacity_wait_cap_Evt023"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_chapter_auto_tag_024",
            "chapter_auto_tag_keynoteplenary",
            "INDEX_COVERED_JOININTAKEROUTER",
            "EngineeringGuild_JoinIntakeRouter",
            52,
            5,
            1.0,
            97.0,
            "JoinIntakeRouter_KeynotePlenary_chapter_auto_tag_Evt024"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_alumni_transition_025",
            "alumni_transition_paneldebate",
            "WS_FANOUT_SHARD_JOININTAKEROUTER",
            "CyberDefenseLab_JoinIntakeRouter",
            81,
            1,
            1.15,
            93.8,
            "JoinIntakeRouter_PanelDebate_alumni_transition_Evt025"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_private_invite_code_026",
            "private_invite_code_campushackathon",
            "BATCH_ASYNC_JOB_JOININTAKEROUTER",
            "DebateUnion_JoinIntakeRouter",
            140,
            2,
            1.3,
            90.0,
            "JoinIntakeRouter_CampusHackathon_private_invite_code_Evt026"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_portfolio_screen_027",
            "portfolio_screen_workshoplab",
            "SANDBOX_WEBHOOK_JOININTAKEROUTER",
            "DesignCollective_JoinIntakeRouter",
            204,
            3,
            1.45,
            86.0,
            "JoinIntakeRouter_WorkshopLab_portfolio_screen_Evt027"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_capacity_wait_cap_028",
            "capacity_wait_cap_careerexpo",
            "PDF_RENDER_POOL_JOININTAKEROUTER",
            "CloudNativeChapter_JoinIntakeRouter",
            268,
            4,
            1.6,
            81.0,
            "JoinIntakeRouter_CareerExpo_capacity_wait_cap_Evt028"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_chapter_auto_tag_029",
            "chapter_auto_tag_alumnisummit",
            "TX_PESSIMISTIC_JOININTAKEROUTER",
            "EngineeringGuild_JoinIntakeRouter",
            57,
            5,
            1.75,
            93.5,
            "JoinIntakeRouter_AlumniSummit_chapter_auto_tag_Evt029"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_alumni_transition_030",
            "alumni_transition_founderpitch",
            "INDEX_COVERED_JOININTAKEROUTER",
            "CyberDefenseLab_JoinIntakeRouter",
            76,
            1,
            1.9,
            97.0,
            "JoinIntakeRouter_FounderPitch_alumni_transition_Evt030"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_private_invite_code_031",
            "private_invite_code_volunteerdrive",
            "WS_FANOUT_SHARD_JOININTAKEROUTER",
            "DebateUnion_JoinIntakeRouter",
            105,
            2,
            2.05,
            93.8,
            "JoinIntakeRouter_VolunteerDrive_private_invite_code_Evt031"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_portfolio_screen_032",
            "portfolio_screen_cluborientation",
            "BATCH_ASYNC_JOB_JOININTAKEROUTER",
            "DesignCollective_JoinIntakeRouter",
            164,
            3,
            1.0,
            90.0,
            "JoinIntakeRouter_ClubOrientation_portfolio_screen_Evt032"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_capacity_wait_cap_033",
            "capacity_wait_cap_certificationexam",
            "SANDBOX_WEBHOOK_JOININTAKEROUTER",
            "CloudNativeChapter_JoinIntakeRouter",
            228,
            4,
            1.15,
            86.0,
            "JoinIntakeRouter_CertificationExam_capacity_wait_cap_Evt033"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_chapter_auto_tag_034",
            "chapter_auto_tag_techsymposium",
            "PDF_RENDER_POOL_JOININTAKEROUTER",
            "EngineeringGuild_JoinIntakeRouter",
            292,
            5,
            1.3,
            81.0,
            "JoinIntakeRouter_TechSymposium_chapter_auto_tag_Evt034"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_alumni_transition_035",
            "alumni_transition_culturalfest",
            "TX_PESSIMISTIC_JOININTAKEROUTER",
            "CyberDefenseLab_JoinIntakeRouter",
            81,
            1,
            1.45,
            93.5,
            "JoinIntakeRouter_CulturalFest_alumni_transition_Evt035"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_private_invite_code_036",
            "private_invite_code_sportsleague",
            "INDEX_COVERED_JOININTAKEROUTER",
            "DebateUnion_JoinIntakeRouter",
            100,
            2,
            1.6,
            97.0,
            "JoinIntakeRouter_SportsLeague_private_invite_code_Evt036"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_portfolio_screen_037",
            "portfolio_screen_researchcolloquium",
            "WS_FANOUT_SHARD_JOININTAKEROUTER",
            "DesignCollective_JoinIntakeRouter",
            129,
            3,
            1.75,
            93.8,
            "JoinIntakeRouter_ResearchColloquium_portfolio_screen_Evt037"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_capacity_wait_cap_038",
            "capacity_wait_cap_opensourceday",
            "BATCH_ASYNC_JOB_JOININTAKEROUTER",
            "CloudNativeChapter_JoinIntakeRouter",
            188,
            4,
            1.9,
            90.0,
            "JoinIntakeRouter_OpenSourceDay_capacity_wait_cap_Evt038"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_chapter_auto_tag_039",
            "chapter_auto_tag_keynoteplenary",
            "SANDBOX_WEBHOOK_JOININTAKEROUTER",
            "EngineeringGuild_JoinIntakeRouter",
            252,
            5,
            2.05,
            86.0,
            "JoinIntakeRouter_KeynotePlenary_chapter_auto_tag_Evt039"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_alumni_transition_040",
            "alumni_transition_paneldebate",
            "PDF_RENDER_POOL_JOININTAKEROUTER",
            "CyberDefenseLab_JoinIntakeRouter",
            316,
            1,
            1.0,
            81.0,
            "JoinIntakeRouter_PanelDebate_alumni_transition_Evt040"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_private_invite_code_041",
            "private_invite_code_campushackathon",
            "TX_PESSIMISTIC_JOININTAKEROUTER",
            "DebateUnion_JoinIntakeRouter",
            105,
            2,
            1.15,
            93.5,
            "JoinIntakeRouter_CampusHackathon_private_invite_code_Evt041"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_portfolio_screen_042",
            "portfolio_screen_workshoplab",
            "INDEX_COVERED_JOININTAKEROUTER",
            "DesignCollective_JoinIntakeRouter",
            40,
            3,
            1.3,
            97.0,
            "JoinIntakeRouter_WorkshopLab_portfolio_screen_Evt042"
        ));
        return entries;
    }

    private static List<JoinIntakeRouterPolicyRule> loadStageGammaPolicies() {
        List<JoinIntakeRouterPolicyRule> entries = new ArrayList<>(22);
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_capacity_wait_cap_043",
            "capacity_wait_cap_paneldebate",
            "BATCH_ASYNC_JOB_JOININTAKEROUTER",
            "FinTechForum_JoinIntakeRouter",
            124,
            4,
            1.45,
            91.2,
            "JoinIntakeRouter_PanelDebate_capacity_wait_cap_Evt043"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_chapter_auto_tag_044",
            "chapter_auto_tag_campushackathon",
            "SANDBOX_WEBHOOK_JOININTAKEROUTER",
            "EntrepreneurCell_JoinIntakeRouter",
            188,
            5,
            1.6,
            87.2,
            "JoinIntakeRouter_CampusHackathon_chapter_auto_tag_Evt044"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_alumni_transition_045",
            "alumni_transition_workshoplab",
            "PDF_RENDER_POOL_JOININTAKEROUTER",
            "RoboticsSociety_JoinIntakeRouter",
            252,
            1,
            1.75,
            82.2,
            "JoinIntakeRouter_WorkshopLab_alumni_transition_Evt045"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_private_invite_code_046",
            "private_invite_code_careerexpo",
            "TX_PESSIMISTIC_JOININTAKEROUTER",
            "DataScienceClub_JoinIntakeRouter",
            41,
            2,
            1.9,
            94.7,
            "JoinIntakeRouter_CareerExpo_private_invite_code_Evt046"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_portfolio_screen_047",
            "portfolio_screen_alumnisummit",
            "INDEX_COVERED_JOININTAKEROUTER",
            "AthleticsCouncil_JoinIntakeRouter",
            60,
            3,
            2.05,
            91.2,
            "JoinIntakeRouter_AlumniSummit_portfolio_screen_Evt047"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_capacity_wait_cap_048",
            "capacity_wait_cap_founderpitch",
            "WS_FANOUT_SHARD_JOININTAKEROUTER",
            "FinTechForum_JoinIntakeRouter",
            89,
            4,
            1.0,
            95.0,
            "JoinIntakeRouter_FounderPitch_capacity_wait_cap_Evt048"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_chapter_auto_tag_049",
            "chapter_auto_tag_volunteerdrive",
            "BATCH_ASYNC_JOB_JOININTAKEROUTER",
            "EntrepreneurCell_JoinIntakeRouter",
            148,
            5,
            1.15,
            91.2,
            "JoinIntakeRouter_VolunteerDrive_chapter_auto_tag_Evt049"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_alumni_transition_050",
            "alumni_transition_cluborientation",
            "SANDBOX_WEBHOOK_JOININTAKEROUTER",
            "RoboticsSociety_JoinIntakeRouter",
            212,
            1,
            1.3,
            87.2,
            "JoinIntakeRouter_ClubOrientation_alumni_transition_Evt050"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_private_invite_code_051",
            "private_invite_code_certificationexam",
            "PDF_RENDER_POOL_JOININTAKEROUTER",
            "DataScienceClub_JoinIntakeRouter",
            276,
            2,
            1.45,
            82.2,
            "JoinIntakeRouter_CertificationExam_private_invite_code_Evt051"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_portfolio_screen_052",
            "portfolio_screen_techsymposium",
            "TX_PESSIMISTIC_JOININTAKEROUTER",
            "AthleticsCouncil_JoinIntakeRouter",
            65,
            3,
            1.6,
            94.7,
            "JoinIntakeRouter_TechSymposium_portfolio_screen_Evt052"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_capacity_wait_cap_053",
            "capacity_wait_cap_culturalfest",
            "INDEX_COVERED_JOININTAKEROUTER",
            "FinTechForum_JoinIntakeRouter",
            84,
            4,
            1.75,
            91.2,
            "JoinIntakeRouter_CulturalFest_capacity_wait_cap_Evt053"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_chapter_auto_tag_054",
            "chapter_auto_tag_sportsleague",
            "WS_FANOUT_SHARD_JOININTAKEROUTER",
            "EntrepreneurCell_JoinIntakeRouter",
            113,
            5,
            1.9,
            95.0,
            "JoinIntakeRouter_SportsLeague_chapter_auto_tag_Evt054"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_alumni_transition_055",
            "alumni_transition_researchcolloquium",
            "BATCH_ASYNC_JOB_JOININTAKEROUTER",
            "RoboticsSociety_JoinIntakeRouter",
            172,
            1,
            2.05,
            91.2,
            "JoinIntakeRouter_ResearchColloquium_alumni_transition_Evt055"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_private_invite_code_056",
            "private_invite_code_opensourceday",
            "SANDBOX_WEBHOOK_JOININTAKEROUTER",
            "DataScienceClub_JoinIntakeRouter",
            236,
            2,
            1.0,
            87.2,
            "JoinIntakeRouter_OpenSourceDay_private_invite_code_Evt056"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_portfolio_screen_057",
            "portfolio_screen_keynoteplenary",
            "PDF_RENDER_POOL_JOININTAKEROUTER",
            "AthleticsCouncil_JoinIntakeRouter",
            300,
            3,
            1.15,
            82.2,
            "JoinIntakeRouter_KeynotePlenary_portfolio_screen_Evt057"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_capacity_wait_cap_058",
            "capacity_wait_cap_paneldebate",
            "TX_PESSIMISTIC_JOININTAKEROUTER",
            "FinTechForum_JoinIntakeRouter",
            89,
            4,
            1.3,
            94.7,
            "JoinIntakeRouter_PanelDebate_capacity_wait_cap_Evt058"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_chapter_auto_tag_059",
            "chapter_auto_tag_campushackathon",
            "INDEX_COVERED_JOININTAKEROUTER",
            "EntrepreneurCell_JoinIntakeRouter",
            108,
            5,
            1.45,
            91.2,
            "JoinIntakeRouter_CampusHackathon_chapter_auto_tag_Evt059"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_alumni_transition_060",
            "alumni_transition_workshoplab",
            "WS_FANOUT_SHARD_JOININTAKEROUTER",
            "RoboticsSociety_JoinIntakeRouter",
            137,
            1,
            1.6,
            95.0,
            "JoinIntakeRouter_WorkshopLab_alumni_transition_Evt060"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_private_invite_code_061",
            "private_invite_code_careerexpo",
            "BATCH_ASYNC_JOB_JOININTAKEROUTER",
            "DataScienceClub_JoinIntakeRouter",
            196,
            2,
            1.75,
            91.2,
            "JoinIntakeRouter_CareerExpo_private_invite_code_Evt061"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_portfolio_screen_062",
            "portfolio_screen_alumnisummit",
            "SANDBOX_WEBHOOK_JOININTAKEROUTER",
            "AthleticsCouncil_JoinIntakeRouter",
            260,
            3,
            1.9,
            87.2,
            "JoinIntakeRouter_AlumniSummit_portfolio_screen_Evt062"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_capacity_wait_cap_063",
            "capacity_wait_cap_founderpitch",
            "PDF_RENDER_POOL_JOININTAKEROUTER",
            "FinTechForum_JoinIntakeRouter",
            240,
            4,
            2.05,
            82.2,
            "JoinIntakeRouter_FounderPitch_capacity_wait_cap_Evt063"
        ));
        return entries;
    }

    private static List<JoinIntakeRouterPolicyRule> loadStageDeltaPolicies() {
        List<JoinIntakeRouterPolicyRule> entries = new ArrayList<>(22);
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_chapter_auto_tag_064",
            "chapter_auto_tag_careerexpo",
            "INDEX_COVERED_JOININTAKEROUTER",
            "CyberDefenseLab_JoinIntakeRouter",
            44,
            5,
            1.0,
            92.4,
            "JoinIntakeRouter_CareerExpo_chapter_auto_tag_Evt064"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_alumni_transition_065",
            "alumni_transition_alumnisummit",
            "WS_FANOUT_SHARD_JOININTAKEROUTER",
            "DebateUnion_JoinIntakeRouter",
            73,
            1,
            1.15,
            89.0,
            "JoinIntakeRouter_AlumniSummit_alumni_transition_Evt065"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_private_invite_code_066",
            "private_invite_code_founderpitch",
            "BATCH_ASYNC_JOB_JOININTAKEROUTER",
            "DesignCollective_JoinIntakeRouter",
            132,
            2,
            1.3,
            92.4,
            "JoinIntakeRouter_FounderPitch_private_invite_code_Evt066"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_portfolio_screen_067",
            "portfolio_screen_volunteerdrive",
            "SANDBOX_WEBHOOK_JOININTAKEROUTER",
            "CloudNativeChapter_JoinIntakeRouter",
            196,
            3,
            1.45,
            88.4,
            "JoinIntakeRouter_VolunteerDrive_portfolio_screen_Evt067"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_capacity_wait_cap_068",
            "capacity_wait_cap_cluborientation",
            "PDF_RENDER_POOL_JOININTAKEROUTER",
            "EngineeringGuild_JoinIntakeRouter",
            260,
            4,
            1.6,
            83.4,
            "JoinIntakeRouter_ClubOrientation_capacity_wait_cap_Evt068"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_chapter_auto_tag_069",
            "chapter_auto_tag_certificationexam",
            "TX_PESSIMISTIC_JOININTAKEROUTER",
            "CyberDefenseLab_JoinIntakeRouter",
            49,
            5,
            1.75,
            95.9,
            "JoinIntakeRouter_CertificationExam_chapter_auto_tag_Evt069"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_alumni_transition_070",
            "alumni_transition_techsymposium",
            "INDEX_COVERED_JOININTAKEROUTER",
            "DebateUnion_JoinIntakeRouter",
            68,
            1,
            1.9,
            92.4,
            "JoinIntakeRouter_TechSymposium_alumni_transition_Evt070"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_private_invite_code_071",
            "private_invite_code_culturalfest",
            "WS_FANOUT_SHARD_JOININTAKEROUTER",
            "DesignCollective_JoinIntakeRouter",
            97,
            2,
            2.05,
            89.0,
            "JoinIntakeRouter_CulturalFest_private_invite_code_Evt071"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_portfolio_screen_072",
            "portfolio_screen_sportsleague",
            "BATCH_ASYNC_JOB_JOININTAKEROUTER",
            "CloudNativeChapter_JoinIntakeRouter",
            156,
            3,
            1.0,
            92.4,
            "JoinIntakeRouter_SportsLeague_portfolio_screen_Evt072"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_capacity_wait_cap_073",
            "capacity_wait_cap_researchcolloquium",
            "SANDBOX_WEBHOOK_JOININTAKEROUTER",
            "EngineeringGuild_JoinIntakeRouter",
            220,
            4,
            1.15,
            88.4,
            "JoinIntakeRouter_ResearchColloquium_capacity_wait_cap_Evt073"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_chapter_auto_tag_074",
            "chapter_auto_tag_opensourceday",
            "PDF_RENDER_POOL_JOININTAKEROUTER",
            "CyberDefenseLab_JoinIntakeRouter",
            284,
            5,
            1.3,
            83.4,
            "JoinIntakeRouter_OpenSourceDay_chapter_auto_tag_Evt074"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_alumni_transition_075",
            "alumni_transition_keynoteplenary",
            "TX_PESSIMISTIC_JOININTAKEROUTER",
            "DebateUnion_JoinIntakeRouter",
            73,
            1,
            1.45,
            95.9,
            "JoinIntakeRouter_KeynotePlenary_alumni_transition_Evt075"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_private_invite_code_076",
            "private_invite_code_paneldebate",
            "INDEX_COVERED_JOININTAKEROUTER",
            "DesignCollective_JoinIntakeRouter",
            92,
            2,
            1.6,
            92.4,
            "JoinIntakeRouter_PanelDebate_private_invite_code_Evt076"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_portfolio_screen_077",
            "portfolio_screen_campushackathon",
            "WS_FANOUT_SHARD_JOININTAKEROUTER",
            "CloudNativeChapter_JoinIntakeRouter",
            121,
            3,
            1.75,
            89.0,
            "JoinIntakeRouter_CampusHackathon_portfolio_screen_Evt077"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_capacity_wait_cap_078",
            "capacity_wait_cap_workshoplab",
            "BATCH_ASYNC_JOB_JOININTAKEROUTER",
            "EngineeringGuild_JoinIntakeRouter",
            180,
            4,
            1.9,
            92.4,
            "JoinIntakeRouter_WorkshopLab_capacity_wait_cap_Evt078"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_chapter_auto_tag_079",
            "chapter_auto_tag_careerexpo",
            "SANDBOX_WEBHOOK_JOININTAKEROUTER",
            "CyberDefenseLab_JoinIntakeRouter",
            244,
            5,
            2.05,
            88.4,
            "JoinIntakeRouter_CareerExpo_chapter_auto_tag_Evt079"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_alumni_transition_080",
            "alumni_transition_alumnisummit",
            "PDF_RENDER_POOL_JOININTAKEROUTER",
            "DebateUnion_JoinIntakeRouter",
            308,
            1,
            1.0,
            83.4,
            "JoinIntakeRouter_AlumniSummit_alumni_transition_Evt080"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_private_invite_code_081",
            "private_invite_code_founderpitch",
            "TX_PESSIMISTIC_JOININTAKEROUTER",
            "DesignCollective_JoinIntakeRouter",
            97,
            2,
            1.15,
            95.9,
            "JoinIntakeRouter_FounderPitch_private_invite_code_Evt081"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_portfolio_screen_082",
            "portfolio_screen_volunteerdrive",
            "INDEX_COVERED_JOININTAKEROUTER",
            "CloudNativeChapter_JoinIntakeRouter",
            116,
            3,
            1.3,
            92.4,
            "JoinIntakeRouter_VolunteerDrive_portfolio_screen_Evt082"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_capacity_wait_cap_083",
            "capacity_wait_cap_cluborientation",
            "WS_FANOUT_SHARD_JOININTAKEROUTER",
            "EngineeringGuild_JoinIntakeRouter",
            145,
            4,
            1.45,
            89.0,
            "JoinIntakeRouter_ClubOrientation_capacity_wait_cap_Evt083"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_chapter_auto_tag_084",
            "chapter_auto_tag_certificationexam",
            "BATCH_ASYNC_JOB_JOININTAKEROUTER",
            "CyberDefenseLab_JoinIntakeRouter",
            120,
            5,
            1.6,
            92.4,
            "JoinIntakeRouter_CertificationExam_chapter_auto_tag_Evt084"
        ));
        return entries;
    }

    private static List<JoinIntakeRouterPolicyRule> loadStageEpsilonPolicies() {
        List<JoinIntakeRouterPolicyRule> entries = new ArrayList<>(22);
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_alumni_transition_085",
            "alumni_transition_volunteerdrive",
            "PDF_RENDER_POOL_JOININTAKEROUTER",
            "DataScienceClub_JoinIntakeRouter",
            244,
            1,
            1.75,
            84.6,
            "JoinIntakeRouter_VolunteerDrive_alumni_transition_Evt085"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_private_invite_code_086",
            "private_invite_code_cluborientation",
            "TX_PESSIMISTIC_JOININTAKEROUTER",
            "AthleticsCouncil_JoinIntakeRouter",
            33,
            2,
            1.9,
            97.0,
            "JoinIntakeRouter_ClubOrientation_private_invite_code_Evt086"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_portfolio_screen_087",
            "portfolio_screen_certificationexam",
            "INDEX_COVERED_JOININTAKEROUTER",
            "FinTechForum_JoinIntakeRouter",
            52,
            3,
            2.05,
            93.6,
            "JoinIntakeRouter_CertificationExam_portfolio_screen_Evt087"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_capacity_wait_cap_088",
            "capacity_wait_cap_techsymposium",
            "WS_FANOUT_SHARD_JOININTAKEROUTER",
            "EntrepreneurCell_JoinIntakeRouter",
            81,
            4,
            1.0,
            90.2,
            "JoinIntakeRouter_TechSymposium_capacity_wait_cap_Evt088"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_chapter_auto_tag_089",
            "chapter_auto_tag_culturalfest",
            "BATCH_ASYNC_JOB_JOININTAKEROUTER",
            "RoboticsSociety_JoinIntakeRouter",
            140,
            5,
            1.15,
            86.4,
            "JoinIntakeRouter_CulturalFest_chapter_auto_tag_Evt089"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_alumni_transition_090",
            "alumni_transition_sportsleague",
            "SANDBOX_WEBHOOK_JOININTAKEROUTER",
            "DataScienceClub_JoinIntakeRouter",
            204,
            1,
            1.3,
            89.6,
            "JoinIntakeRouter_SportsLeague_alumni_transition_Evt090"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_private_invite_code_091",
            "private_invite_code_researchcolloquium",
            "PDF_RENDER_POOL_JOININTAKEROUTER",
            "AthleticsCouncil_JoinIntakeRouter",
            268,
            2,
            1.45,
            84.6,
            "JoinIntakeRouter_ResearchColloquium_private_invite_code_Evt091"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_portfolio_screen_092",
            "portfolio_screen_opensourceday",
            "TX_PESSIMISTIC_JOININTAKEROUTER",
            "FinTechForum_JoinIntakeRouter",
            57,
            3,
            1.6,
            97.0,
            "JoinIntakeRouter_OpenSourceDay_portfolio_screen_Evt092"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_capacity_wait_cap_093",
            "capacity_wait_cap_keynoteplenary",
            "INDEX_COVERED_JOININTAKEROUTER",
            "EntrepreneurCell_JoinIntakeRouter",
            76,
            4,
            1.75,
            93.6,
            "JoinIntakeRouter_KeynotePlenary_capacity_wait_cap_Evt093"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_chapter_auto_tag_094",
            "chapter_auto_tag_paneldebate",
            "WS_FANOUT_SHARD_JOININTAKEROUTER",
            "RoboticsSociety_JoinIntakeRouter",
            105,
            5,
            1.9,
            90.2,
            "JoinIntakeRouter_PanelDebate_chapter_auto_tag_Evt094"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_alumni_transition_095",
            "alumni_transition_campushackathon",
            "BATCH_ASYNC_JOB_JOININTAKEROUTER",
            "DataScienceClub_JoinIntakeRouter",
            164,
            1,
            2.05,
            86.4,
            "JoinIntakeRouter_CampusHackathon_alumni_transition_Evt095"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_private_invite_code_096",
            "private_invite_code_workshoplab",
            "SANDBOX_WEBHOOK_JOININTAKEROUTER",
            "AthleticsCouncil_JoinIntakeRouter",
            228,
            2,
            1.0,
            89.6,
            "JoinIntakeRouter_WorkshopLab_private_invite_code_Evt096"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_portfolio_screen_097",
            "portfolio_screen_careerexpo",
            "PDF_RENDER_POOL_JOININTAKEROUTER",
            "FinTechForum_JoinIntakeRouter",
            292,
            3,
            1.15,
            84.6,
            "JoinIntakeRouter_CareerExpo_portfolio_screen_Evt097"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_capacity_wait_cap_098",
            "capacity_wait_cap_alumnisummit",
            "TX_PESSIMISTIC_JOININTAKEROUTER",
            "EntrepreneurCell_JoinIntakeRouter",
            81,
            4,
            1.3,
            97.0,
            "JoinIntakeRouter_AlumniSummit_capacity_wait_cap_Evt098"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_chapter_auto_tag_099",
            "chapter_auto_tag_founderpitch",
            "INDEX_COVERED_JOININTAKEROUTER",
            "RoboticsSociety_JoinIntakeRouter",
            100,
            5,
            1.45,
            93.6,
            "JoinIntakeRouter_FounderPitch_chapter_auto_tag_Evt099"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_alumni_transition_100",
            "alumni_transition_volunteerdrive",
            "WS_FANOUT_SHARD_JOININTAKEROUTER",
            "DataScienceClub_JoinIntakeRouter",
            129,
            1,
            1.6,
            90.2,
            "JoinIntakeRouter_VolunteerDrive_alumni_transition_Evt100"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_private_invite_code_101",
            "private_invite_code_cluborientation",
            "BATCH_ASYNC_JOB_JOININTAKEROUTER",
            "AthleticsCouncil_JoinIntakeRouter",
            188,
            2,
            1.75,
            86.4,
            "JoinIntakeRouter_ClubOrientation_private_invite_code_Evt101"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_portfolio_screen_102",
            "portfolio_screen_certificationexam",
            "SANDBOX_WEBHOOK_JOININTAKEROUTER",
            "FinTechForum_JoinIntakeRouter",
            252,
            3,
            1.9,
            89.6,
            "JoinIntakeRouter_CertificationExam_portfolio_screen_Evt102"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_capacity_wait_cap_103",
            "capacity_wait_cap_techsymposium",
            "PDF_RENDER_POOL_JOININTAKEROUTER",
            "EntrepreneurCell_JoinIntakeRouter",
            316,
            4,
            2.05,
            84.6,
            "JoinIntakeRouter_TechSymposium_capacity_wait_cap_Evt103"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_chapter_auto_tag_104",
            "chapter_auto_tag_culturalfest",
            "TX_PESSIMISTIC_JOININTAKEROUTER",
            "RoboticsSociety_JoinIntakeRouter",
            105,
            5,
            1.0,
            97.0,
            "JoinIntakeRouter_CulturalFest_chapter_auto_tag_Evt104"
        ));
        entries.add(new JoinIntakeRouterPolicyRule(
            "es_join_intake_router_alumni_transition_105",
            "alumni_transition_sportsleague",
            "INDEX_COVERED_JOININTAKEROUTER",
            "DataScienceClub_JoinIntakeRouter",
            40,
            1,
            1.15,
            93.6,
            "JoinIntakeRouter_SportsLeague_alumni_transition_Evt105"
        ));
        return entries;
    }

    public double computeJoinIntakeRouterPrivateInviteCodeSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for JoinIntakeRouter.private_invite_code");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeJoinIntakeRouterPortfolioScreenSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for JoinIntakeRouter.portfolio_screen");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeJoinIntakeRouterCapacityWaitCapSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for JoinIntakeRouter.capacity_wait_cap");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeJoinIntakeRouterChapterAutoTagSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for JoinIntakeRouter.chapter_auto_tag");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeJoinIntakeRouterAlumniTransitionSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for JoinIntakeRouter.alumni_transition");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
