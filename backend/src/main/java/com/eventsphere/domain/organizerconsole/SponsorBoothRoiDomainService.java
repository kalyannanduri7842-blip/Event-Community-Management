package com.eventsphere.domain.organizerconsole;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class SponsorBoothRoiDomainService {

    public record SponsorBoothRoiPolicyRule(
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

    public record SponsorBoothRoiAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<SponsorBoothRoiPolicyRule> violations
    ) {}

    private final Map<String, SponsorBoothRoiPolicyRule> policyCatalog = new LinkedHashMap<>();

    public SponsorBoothRoiDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<SponsorBoothRoiPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public SponsorBoothRoiAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<SponsorBoothRoiPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new SponsorBoothRoiAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<SponsorBoothRoiPolicyRule> loadStageAlphaPolicies() {
        List<SponsorBoothRoiPolicyRule> entries = new ArrayList<>(22);
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_badge_scan_leads_001",
            "badge_scan_leads_techsymposium",
            "INDEX_COVERED_SPONSORBOOTHROI",
            "RoboticsSociety_SponsorBoothRoi",
            44,
            2,
            1.15,
            96.0,
            "SponsorBoothRoi_TechSymposium_badge_scan_leads_Evt001"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_session_dwell_min_002",
            "session_dwell_min_culturalfest",
            "WS_FANOUT_SHARD_SPONSORBOOTHROI",
            "DataScienceClub_SponsorBoothRoi",
            73,
            3,
            1.3,
            92.6,
            "SponsorBoothRoi_CulturalFest_session_dwell_min_Evt002"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_logo_impressions_003",
            "logo_impressions_sportsleague",
            "BATCH_ASYNC_JOB_SPONSORBOOTHROI",
            "AthleticsCouncil_SponsorBoothRoi",
            132,
            4,
            1.45,
            88.8,
            "SponsorBoothRoi_SportsLeague_logo_impressions_Evt003"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_cpl_cost_per_lead_004",
            "cpl_cost_per_lead_researchcolloquium",
            "SANDBOX_WEBHOOK_SPONSORBOOTHROI",
            "FinTechForum_SponsorBoothRoi",
            196,
            5,
            1.6,
            84.8,
            "SponsorBoothRoi_ResearchColloquium_cpl_cost_per_lead_Evt004"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_tier_fulfill_pct_005",
            "tier_fulfill_pct_opensourceday",
            "PDF_RENDER_POOL_SPONSORBOOTHROI",
            "EntrepreneurCell_SponsorBoothRoi",
            260,
            1,
            1.75,
            79.8,
            "SponsorBoothRoi_OpenSourceDay_tier_fulfill_pct_Evt005"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_badge_scan_leads_006",
            "badge_scan_leads_keynoteplenary",
            "TX_PESSIMISTIC_SPONSORBOOTHROI",
            "RoboticsSociety_SponsorBoothRoi",
            49,
            2,
            1.9,
            97.0,
            "SponsorBoothRoi_KeynotePlenary_badge_scan_leads_Evt006"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_session_dwell_min_007",
            "session_dwell_min_paneldebate",
            "INDEX_COVERED_SPONSORBOOTHROI",
            "DataScienceClub_SponsorBoothRoi",
            68,
            3,
            2.05,
            96.0,
            "SponsorBoothRoi_PanelDebate_session_dwell_min_Evt007"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_logo_impressions_008",
            "logo_impressions_campushackathon",
            "WS_FANOUT_SHARD_SPONSORBOOTHROI",
            "AthleticsCouncil_SponsorBoothRoi",
            97,
            4,
            1.0,
            92.6,
            "SponsorBoothRoi_CampusHackathon_logo_impressions_Evt008"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_cpl_cost_per_lead_009",
            "cpl_cost_per_lead_workshoplab",
            "BATCH_ASYNC_JOB_SPONSORBOOTHROI",
            "FinTechForum_SponsorBoothRoi",
            156,
            5,
            1.15,
            88.8,
            "SponsorBoothRoi_WorkshopLab_cpl_cost_per_lead_Evt009"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_tier_fulfill_pct_010",
            "tier_fulfill_pct_careerexpo",
            "SANDBOX_WEBHOOK_SPONSORBOOTHROI",
            "EntrepreneurCell_SponsorBoothRoi",
            220,
            1,
            1.3,
            84.8,
            "SponsorBoothRoi_CareerExpo_tier_fulfill_pct_Evt010"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_badge_scan_leads_011",
            "badge_scan_leads_alumnisummit",
            "PDF_RENDER_POOL_SPONSORBOOTHROI",
            "RoboticsSociety_SponsorBoothRoi",
            284,
            2,
            1.45,
            79.8,
            "SponsorBoothRoi_AlumniSummit_badge_scan_leads_Evt011"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_session_dwell_min_012",
            "session_dwell_min_founderpitch",
            "TX_PESSIMISTIC_SPONSORBOOTHROI",
            "DataScienceClub_SponsorBoothRoi",
            73,
            3,
            1.6,
            97.0,
            "SponsorBoothRoi_FounderPitch_session_dwell_min_Evt012"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_logo_impressions_013",
            "logo_impressions_volunteerdrive",
            "INDEX_COVERED_SPONSORBOOTHROI",
            "AthleticsCouncil_SponsorBoothRoi",
            92,
            4,
            1.75,
            96.0,
            "SponsorBoothRoi_VolunteerDrive_logo_impressions_Evt013"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_cpl_cost_per_lead_014",
            "cpl_cost_per_lead_cluborientation",
            "WS_FANOUT_SHARD_SPONSORBOOTHROI",
            "FinTechForum_SponsorBoothRoi",
            121,
            5,
            1.9,
            92.6,
            "SponsorBoothRoi_ClubOrientation_cpl_cost_per_lead_Evt014"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_tier_fulfill_pct_015",
            "tier_fulfill_pct_certificationexam",
            "BATCH_ASYNC_JOB_SPONSORBOOTHROI",
            "EntrepreneurCell_SponsorBoothRoi",
            180,
            1,
            2.05,
            88.8,
            "SponsorBoothRoi_CertificationExam_tier_fulfill_pct_Evt015"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_badge_scan_leads_016",
            "badge_scan_leads_techsymposium",
            "SANDBOX_WEBHOOK_SPONSORBOOTHROI",
            "RoboticsSociety_SponsorBoothRoi",
            244,
            2,
            1.0,
            84.8,
            "SponsorBoothRoi_TechSymposium_badge_scan_leads_Evt016"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_session_dwell_min_017",
            "session_dwell_min_culturalfest",
            "PDF_RENDER_POOL_SPONSORBOOTHROI",
            "DataScienceClub_SponsorBoothRoi",
            308,
            3,
            1.15,
            79.8,
            "SponsorBoothRoi_CulturalFest_session_dwell_min_Evt017"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_logo_impressions_018",
            "logo_impressions_sportsleague",
            "TX_PESSIMISTIC_SPONSORBOOTHROI",
            "AthleticsCouncil_SponsorBoothRoi",
            97,
            4,
            1.3,
            97.0,
            "SponsorBoothRoi_SportsLeague_logo_impressions_Evt018"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_cpl_cost_per_lead_019",
            "cpl_cost_per_lead_researchcolloquium",
            "INDEX_COVERED_SPONSORBOOTHROI",
            "FinTechForum_SponsorBoothRoi",
            116,
            5,
            1.45,
            96.0,
            "SponsorBoothRoi_ResearchColloquium_cpl_cost_per_lead_Evt019"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_tier_fulfill_pct_020",
            "tier_fulfill_pct_opensourceday",
            "WS_FANOUT_SHARD_SPONSORBOOTHROI",
            "EntrepreneurCell_SponsorBoothRoi",
            145,
            1,
            1.6,
            92.6,
            "SponsorBoothRoi_OpenSourceDay_tier_fulfill_pct_Evt020"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_badge_scan_leads_021",
            "badge_scan_leads_keynoteplenary",
            "BATCH_ASYNC_JOB_SPONSORBOOTHROI",
            "RoboticsSociety_SponsorBoothRoi",
            120,
            2,
            1.75,
            88.8,
            "SponsorBoothRoi_KeynotePlenary_badge_scan_leads_Evt021"
        ));
        return entries;
    }

    private static List<SponsorBoothRoiPolicyRule> loadStageBetaPolicies() {
        List<SponsorBoothRoiPolicyRule> entries = new ArrayList<>(22);
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_session_dwell_min_022",
            "session_dwell_min_researchcolloquium",
            "PDF_RENDER_POOL_SPONSORBOOTHROI",
            "DesignCollective_SponsorBoothRoi",
            244,
            3,
            1.9,
            81.0,
            "SponsorBoothRoi_ResearchColloquium_session_dwell_min_Evt022"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_logo_impressions_023",
            "logo_impressions_opensourceday",
            "TX_PESSIMISTIC_SPONSORBOOTHROI",
            "CloudNativeChapter_SponsorBoothRoi",
            33,
            4,
            2.05,
            93.5,
            "SponsorBoothRoi_OpenSourceDay_logo_impressions_Evt023"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_cpl_cost_per_lead_024",
            "cpl_cost_per_lead_keynoteplenary",
            "INDEX_COVERED_SPONSORBOOTHROI",
            "EngineeringGuild_SponsorBoothRoi",
            52,
            5,
            1.0,
            97.0,
            "SponsorBoothRoi_KeynotePlenary_cpl_cost_per_lead_Evt024"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_tier_fulfill_pct_025",
            "tier_fulfill_pct_paneldebate",
            "WS_FANOUT_SHARD_SPONSORBOOTHROI",
            "CyberDefenseLab_SponsorBoothRoi",
            81,
            1,
            1.15,
            93.8,
            "SponsorBoothRoi_PanelDebate_tier_fulfill_pct_Evt025"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_badge_scan_leads_026",
            "badge_scan_leads_campushackathon",
            "BATCH_ASYNC_JOB_SPONSORBOOTHROI",
            "DebateUnion_SponsorBoothRoi",
            140,
            2,
            1.3,
            90.0,
            "SponsorBoothRoi_CampusHackathon_badge_scan_leads_Evt026"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_session_dwell_min_027",
            "session_dwell_min_workshoplab",
            "SANDBOX_WEBHOOK_SPONSORBOOTHROI",
            "DesignCollective_SponsorBoothRoi",
            204,
            3,
            1.45,
            86.0,
            "SponsorBoothRoi_WorkshopLab_session_dwell_min_Evt027"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_logo_impressions_028",
            "logo_impressions_careerexpo",
            "PDF_RENDER_POOL_SPONSORBOOTHROI",
            "CloudNativeChapter_SponsorBoothRoi",
            268,
            4,
            1.6,
            81.0,
            "SponsorBoothRoi_CareerExpo_logo_impressions_Evt028"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_cpl_cost_per_lead_029",
            "cpl_cost_per_lead_alumnisummit",
            "TX_PESSIMISTIC_SPONSORBOOTHROI",
            "EngineeringGuild_SponsorBoothRoi",
            57,
            5,
            1.75,
            93.5,
            "SponsorBoothRoi_AlumniSummit_cpl_cost_per_lead_Evt029"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_tier_fulfill_pct_030",
            "tier_fulfill_pct_founderpitch",
            "INDEX_COVERED_SPONSORBOOTHROI",
            "CyberDefenseLab_SponsorBoothRoi",
            76,
            1,
            1.9,
            97.0,
            "SponsorBoothRoi_FounderPitch_tier_fulfill_pct_Evt030"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_badge_scan_leads_031",
            "badge_scan_leads_volunteerdrive",
            "WS_FANOUT_SHARD_SPONSORBOOTHROI",
            "DebateUnion_SponsorBoothRoi",
            105,
            2,
            2.05,
            93.8,
            "SponsorBoothRoi_VolunteerDrive_badge_scan_leads_Evt031"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_session_dwell_min_032",
            "session_dwell_min_cluborientation",
            "BATCH_ASYNC_JOB_SPONSORBOOTHROI",
            "DesignCollective_SponsorBoothRoi",
            164,
            3,
            1.0,
            90.0,
            "SponsorBoothRoi_ClubOrientation_session_dwell_min_Evt032"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_logo_impressions_033",
            "logo_impressions_certificationexam",
            "SANDBOX_WEBHOOK_SPONSORBOOTHROI",
            "CloudNativeChapter_SponsorBoothRoi",
            228,
            4,
            1.15,
            86.0,
            "SponsorBoothRoi_CertificationExam_logo_impressions_Evt033"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_cpl_cost_per_lead_034",
            "cpl_cost_per_lead_techsymposium",
            "PDF_RENDER_POOL_SPONSORBOOTHROI",
            "EngineeringGuild_SponsorBoothRoi",
            292,
            5,
            1.3,
            81.0,
            "SponsorBoothRoi_TechSymposium_cpl_cost_per_lead_Evt034"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_tier_fulfill_pct_035",
            "tier_fulfill_pct_culturalfest",
            "TX_PESSIMISTIC_SPONSORBOOTHROI",
            "CyberDefenseLab_SponsorBoothRoi",
            81,
            1,
            1.45,
            93.5,
            "SponsorBoothRoi_CulturalFest_tier_fulfill_pct_Evt035"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_badge_scan_leads_036",
            "badge_scan_leads_sportsleague",
            "INDEX_COVERED_SPONSORBOOTHROI",
            "DebateUnion_SponsorBoothRoi",
            100,
            2,
            1.6,
            97.0,
            "SponsorBoothRoi_SportsLeague_badge_scan_leads_Evt036"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_session_dwell_min_037",
            "session_dwell_min_researchcolloquium",
            "WS_FANOUT_SHARD_SPONSORBOOTHROI",
            "DesignCollective_SponsorBoothRoi",
            129,
            3,
            1.75,
            93.8,
            "SponsorBoothRoi_ResearchColloquium_session_dwell_min_Evt037"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_logo_impressions_038",
            "logo_impressions_opensourceday",
            "BATCH_ASYNC_JOB_SPONSORBOOTHROI",
            "CloudNativeChapter_SponsorBoothRoi",
            188,
            4,
            1.9,
            90.0,
            "SponsorBoothRoi_OpenSourceDay_logo_impressions_Evt038"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_cpl_cost_per_lead_039",
            "cpl_cost_per_lead_keynoteplenary",
            "SANDBOX_WEBHOOK_SPONSORBOOTHROI",
            "EngineeringGuild_SponsorBoothRoi",
            252,
            5,
            2.05,
            86.0,
            "SponsorBoothRoi_KeynotePlenary_cpl_cost_per_lead_Evt039"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_tier_fulfill_pct_040",
            "tier_fulfill_pct_paneldebate",
            "PDF_RENDER_POOL_SPONSORBOOTHROI",
            "CyberDefenseLab_SponsorBoothRoi",
            316,
            1,
            1.0,
            81.0,
            "SponsorBoothRoi_PanelDebate_tier_fulfill_pct_Evt040"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_badge_scan_leads_041",
            "badge_scan_leads_campushackathon",
            "TX_PESSIMISTIC_SPONSORBOOTHROI",
            "DebateUnion_SponsorBoothRoi",
            105,
            2,
            1.15,
            93.5,
            "SponsorBoothRoi_CampusHackathon_badge_scan_leads_Evt041"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_session_dwell_min_042",
            "session_dwell_min_workshoplab",
            "INDEX_COVERED_SPONSORBOOTHROI",
            "DesignCollective_SponsorBoothRoi",
            40,
            3,
            1.3,
            97.0,
            "SponsorBoothRoi_WorkshopLab_session_dwell_min_Evt042"
        ));
        return entries;
    }

    private static List<SponsorBoothRoiPolicyRule> loadStageGammaPolicies() {
        List<SponsorBoothRoiPolicyRule> entries = new ArrayList<>(22);
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_logo_impressions_043",
            "logo_impressions_paneldebate",
            "BATCH_ASYNC_JOB_SPONSORBOOTHROI",
            "FinTechForum_SponsorBoothRoi",
            124,
            4,
            1.45,
            91.2,
            "SponsorBoothRoi_PanelDebate_logo_impressions_Evt043"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_cpl_cost_per_lead_044",
            "cpl_cost_per_lead_campushackathon",
            "SANDBOX_WEBHOOK_SPONSORBOOTHROI",
            "EntrepreneurCell_SponsorBoothRoi",
            188,
            5,
            1.6,
            87.2,
            "SponsorBoothRoi_CampusHackathon_cpl_cost_per_lead_Evt044"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_tier_fulfill_pct_045",
            "tier_fulfill_pct_workshoplab",
            "PDF_RENDER_POOL_SPONSORBOOTHROI",
            "RoboticsSociety_SponsorBoothRoi",
            252,
            1,
            1.75,
            82.2,
            "SponsorBoothRoi_WorkshopLab_tier_fulfill_pct_Evt045"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_badge_scan_leads_046",
            "badge_scan_leads_careerexpo",
            "TX_PESSIMISTIC_SPONSORBOOTHROI",
            "DataScienceClub_SponsorBoothRoi",
            41,
            2,
            1.9,
            94.7,
            "SponsorBoothRoi_CareerExpo_badge_scan_leads_Evt046"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_session_dwell_min_047",
            "session_dwell_min_alumnisummit",
            "INDEX_COVERED_SPONSORBOOTHROI",
            "AthleticsCouncil_SponsorBoothRoi",
            60,
            3,
            2.05,
            91.2,
            "SponsorBoothRoi_AlumniSummit_session_dwell_min_Evt047"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_logo_impressions_048",
            "logo_impressions_founderpitch",
            "WS_FANOUT_SHARD_SPONSORBOOTHROI",
            "FinTechForum_SponsorBoothRoi",
            89,
            4,
            1.0,
            95.0,
            "SponsorBoothRoi_FounderPitch_logo_impressions_Evt048"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_cpl_cost_per_lead_049",
            "cpl_cost_per_lead_volunteerdrive",
            "BATCH_ASYNC_JOB_SPONSORBOOTHROI",
            "EntrepreneurCell_SponsorBoothRoi",
            148,
            5,
            1.15,
            91.2,
            "SponsorBoothRoi_VolunteerDrive_cpl_cost_per_lead_Evt049"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_tier_fulfill_pct_050",
            "tier_fulfill_pct_cluborientation",
            "SANDBOX_WEBHOOK_SPONSORBOOTHROI",
            "RoboticsSociety_SponsorBoothRoi",
            212,
            1,
            1.3,
            87.2,
            "SponsorBoothRoi_ClubOrientation_tier_fulfill_pct_Evt050"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_badge_scan_leads_051",
            "badge_scan_leads_certificationexam",
            "PDF_RENDER_POOL_SPONSORBOOTHROI",
            "DataScienceClub_SponsorBoothRoi",
            276,
            2,
            1.45,
            82.2,
            "SponsorBoothRoi_CertificationExam_badge_scan_leads_Evt051"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_session_dwell_min_052",
            "session_dwell_min_techsymposium",
            "TX_PESSIMISTIC_SPONSORBOOTHROI",
            "AthleticsCouncil_SponsorBoothRoi",
            65,
            3,
            1.6,
            94.7,
            "SponsorBoothRoi_TechSymposium_session_dwell_min_Evt052"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_logo_impressions_053",
            "logo_impressions_culturalfest",
            "INDEX_COVERED_SPONSORBOOTHROI",
            "FinTechForum_SponsorBoothRoi",
            84,
            4,
            1.75,
            91.2,
            "SponsorBoothRoi_CulturalFest_logo_impressions_Evt053"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_cpl_cost_per_lead_054",
            "cpl_cost_per_lead_sportsleague",
            "WS_FANOUT_SHARD_SPONSORBOOTHROI",
            "EntrepreneurCell_SponsorBoothRoi",
            113,
            5,
            1.9,
            95.0,
            "SponsorBoothRoi_SportsLeague_cpl_cost_per_lead_Evt054"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_tier_fulfill_pct_055",
            "tier_fulfill_pct_researchcolloquium",
            "BATCH_ASYNC_JOB_SPONSORBOOTHROI",
            "RoboticsSociety_SponsorBoothRoi",
            172,
            1,
            2.05,
            91.2,
            "SponsorBoothRoi_ResearchColloquium_tier_fulfill_pct_Evt055"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_badge_scan_leads_056",
            "badge_scan_leads_opensourceday",
            "SANDBOX_WEBHOOK_SPONSORBOOTHROI",
            "DataScienceClub_SponsorBoothRoi",
            236,
            2,
            1.0,
            87.2,
            "SponsorBoothRoi_OpenSourceDay_badge_scan_leads_Evt056"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_session_dwell_min_057",
            "session_dwell_min_keynoteplenary",
            "PDF_RENDER_POOL_SPONSORBOOTHROI",
            "AthleticsCouncil_SponsorBoothRoi",
            300,
            3,
            1.15,
            82.2,
            "SponsorBoothRoi_KeynotePlenary_session_dwell_min_Evt057"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_logo_impressions_058",
            "logo_impressions_paneldebate",
            "TX_PESSIMISTIC_SPONSORBOOTHROI",
            "FinTechForum_SponsorBoothRoi",
            89,
            4,
            1.3,
            94.7,
            "SponsorBoothRoi_PanelDebate_logo_impressions_Evt058"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_cpl_cost_per_lead_059",
            "cpl_cost_per_lead_campushackathon",
            "INDEX_COVERED_SPONSORBOOTHROI",
            "EntrepreneurCell_SponsorBoothRoi",
            108,
            5,
            1.45,
            91.2,
            "SponsorBoothRoi_CampusHackathon_cpl_cost_per_lead_Evt059"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_tier_fulfill_pct_060",
            "tier_fulfill_pct_workshoplab",
            "WS_FANOUT_SHARD_SPONSORBOOTHROI",
            "RoboticsSociety_SponsorBoothRoi",
            137,
            1,
            1.6,
            95.0,
            "SponsorBoothRoi_WorkshopLab_tier_fulfill_pct_Evt060"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_badge_scan_leads_061",
            "badge_scan_leads_careerexpo",
            "BATCH_ASYNC_JOB_SPONSORBOOTHROI",
            "DataScienceClub_SponsorBoothRoi",
            196,
            2,
            1.75,
            91.2,
            "SponsorBoothRoi_CareerExpo_badge_scan_leads_Evt061"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_session_dwell_min_062",
            "session_dwell_min_alumnisummit",
            "SANDBOX_WEBHOOK_SPONSORBOOTHROI",
            "AthleticsCouncil_SponsorBoothRoi",
            260,
            3,
            1.9,
            87.2,
            "SponsorBoothRoi_AlumniSummit_session_dwell_min_Evt062"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_logo_impressions_063",
            "logo_impressions_founderpitch",
            "PDF_RENDER_POOL_SPONSORBOOTHROI",
            "FinTechForum_SponsorBoothRoi",
            240,
            4,
            2.05,
            82.2,
            "SponsorBoothRoi_FounderPitch_logo_impressions_Evt063"
        ));
        return entries;
    }

    private static List<SponsorBoothRoiPolicyRule> loadStageDeltaPolicies() {
        List<SponsorBoothRoiPolicyRule> entries = new ArrayList<>(22);
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_cpl_cost_per_lead_064",
            "cpl_cost_per_lead_careerexpo",
            "INDEX_COVERED_SPONSORBOOTHROI",
            "CyberDefenseLab_SponsorBoothRoi",
            44,
            5,
            1.0,
            92.4,
            "SponsorBoothRoi_CareerExpo_cpl_cost_per_lead_Evt064"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_tier_fulfill_pct_065",
            "tier_fulfill_pct_alumnisummit",
            "WS_FANOUT_SHARD_SPONSORBOOTHROI",
            "DebateUnion_SponsorBoothRoi",
            73,
            1,
            1.15,
            89.0,
            "SponsorBoothRoi_AlumniSummit_tier_fulfill_pct_Evt065"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_badge_scan_leads_066",
            "badge_scan_leads_founderpitch",
            "BATCH_ASYNC_JOB_SPONSORBOOTHROI",
            "DesignCollective_SponsorBoothRoi",
            132,
            2,
            1.3,
            92.4,
            "SponsorBoothRoi_FounderPitch_badge_scan_leads_Evt066"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_session_dwell_min_067",
            "session_dwell_min_volunteerdrive",
            "SANDBOX_WEBHOOK_SPONSORBOOTHROI",
            "CloudNativeChapter_SponsorBoothRoi",
            196,
            3,
            1.45,
            88.4,
            "SponsorBoothRoi_VolunteerDrive_session_dwell_min_Evt067"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_logo_impressions_068",
            "logo_impressions_cluborientation",
            "PDF_RENDER_POOL_SPONSORBOOTHROI",
            "EngineeringGuild_SponsorBoothRoi",
            260,
            4,
            1.6,
            83.4,
            "SponsorBoothRoi_ClubOrientation_logo_impressions_Evt068"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_cpl_cost_per_lead_069",
            "cpl_cost_per_lead_certificationexam",
            "TX_PESSIMISTIC_SPONSORBOOTHROI",
            "CyberDefenseLab_SponsorBoothRoi",
            49,
            5,
            1.75,
            95.9,
            "SponsorBoothRoi_CertificationExam_cpl_cost_per_lead_Evt069"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_tier_fulfill_pct_070",
            "tier_fulfill_pct_techsymposium",
            "INDEX_COVERED_SPONSORBOOTHROI",
            "DebateUnion_SponsorBoothRoi",
            68,
            1,
            1.9,
            92.4,
            "SponsorBoothRoi_TechSymposium_tier_fulfill_pct_Evt070"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_badge_scan_leads_071",
            "badge_scan_leads_culturalfest",
            "WS_FANOUT_SHARD_SPONSORBOOTHROI",
            "DesignCollective_SponsorBoothRoi",
            97,
            2,
            2.05,
            89.0,
            "SponsorBoothRoi_CulturalFest_badge_scan_leads_Evt071"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_session_dwell_min_072",
            "session_dwell_min_sportsleague",
            "BATCH_ASYNC_JOB_SPONSORBOOTHROI",
            "CloudNativeChapter_SponsorBoothRoi",
            156,
            3,
            1.0,
            92.4,
            "SponsorBoothRoi_SportsLeague_session_dwell_min_Evt072"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_logo_impressions_073",
            "logo_impressions_researchcolloquium",
            "SANDBOX_WEBHOOK_SPONSORBOOTHROI",
            "EngineeringGuild_SponsorBoothRoi",
            220,
            4,
            1.15,
            88.4,
            "SponsorBoothRoi_ResearchColloquium_logo_impressions_Evt073"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_cpl_cost_per_lead_074",
            "cpl_cost_per_lead_opensourceday",
            "PDF_RENDER_POOL_SPONSORBOOTHROI",
            "CyberDefenseLab_SponsorBoothRoi",
            284,
            5,
            1.3,
            83.4,
            "SponsorBoothRoi_OpenSourceDay_cpl_cost_per_lead_Evt074"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_tier_fulfill_pct_075",
            "tier_fulfill_pct_keynoteplenary",
            "TX_PESSIMISTIC_SPONSORBOOTHROI",
            "DebateUnion_SponsorBoothRoi",
            73,
            1,
            1.45,
            95.9,
            "SponsorBoothRoi_KeynotePlenary_tier_fulfill_pct_Evt075"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_badge_scan_leads_076",
            "badge_scan_leads_paneldebate",
            "INDEX_COVERED_SPONSORBOOTHROI",
            "DesignCollective_SponsorBoothRoi",
            92,
            2,
            1.6,
            92.4,
            "SponsorBoothRoi_PanelDebate_badge_scan_leads_Evt076"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_session_dwell_min_077",
            "session_dwell_min_campushackathon",
            "WS_FANOUT_SHARD_SPONSORBOOTHROI",
            "CloudNativeChapter_SponsorBoothRoi",
            121,
            3,
            1.75,
            89.0,
            "SponsorBoothRoi_CampusHackathon_session_dwell_min_Evt077"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_logo_impressions_078",
            "logo_impressions_workshoplab",
            "BATCH_ASYNC_JOB_SPONSORBOOTHROI",
            "EngineeringGuild_SponsorBoothRoi",
            180,
            4,
            1.9,
            92.4,
            "SponsorBoothRoi_WorkshopLab_logo_impressions_Evt078"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_cpl_cost_per_lead_079",
            "cpl_cost_per_lead_careerexpo",
            "SANDBOX_WEBHOOK_SPONSORBOOTHROI",
            "CyberDefenseLab_SponsorBoothRoi",
            244,
            5,
            2.05,
            88.4,
            "SponsorBoothRoi_CareerExpo_cpl_cost_per_lead_Evt079"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_tier_fulfill_pct_080",
            "tier_fulfill_pct_alumnisummit",
            "PDF_RENDER_POOL_SPONSORBOOTHROI",
            "DebateUnion_SponsorBoothRoi",
            308,
            1,
            1.0,
            83.4,
            "SponsorBoothRoi_AlumniSummit_tier_fulfill_pct_Evt080"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_badge_scan_leads_081",
            "badge_scan_leads_founderpitch",
            "TX_PESSIMISTIC_SPONSORBOOTHROI",
            "DesignCollective_SponsorBoothRoi",
            97,
            2,
            1.15,
            95.9,
            "SponsorBoothRoi_FounderPitch_badge_scan_leads_Evt081"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_session_dwell_min_082",
            "session_dwell_min_volunteerdrive",
            "INDEX_COVERED_SPONSORBOOTHROI",
            "CloudNativeChapter_SponsorBoothRoi",
            116,
            3,
            1.3,
            92.4,
            "SponsorBoothRoi_VolunteerDrive_session_dwell_min_Evt082"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_logo_impressions_083",
            "logo_impressions_cluborientation",
            "WS_FANOUT_SHARD_SPONSORBOOTHROI",
            "EngineeringGuild_SponsorBoothRoi",
            145,
            4,
            1.45,
            89.0,
            "SponsorBoothRoi_ClubOrientation_logo_impressions_Evt083"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_cpl_cost_per_lead_084",
            "cpl_cost_per_lead_certificationexam",
            "BATCH_ASYNC_JOB_SPONSORBOOTHROI",
            "CyberDefenseLab_SponsorBoothRoi",
            120,
            5,
            1.6,
            92.4,
            "SponsorBoothRoi_CertificationExam_cpl_cost_per_lead_Evt084"
        ));
        return entries;
    }

    private static List<SponsorBoothRoiPolicyRule> loadStageEpsilonPolicies() {
        List<SponsorBoothRoiPolicyRule> entries = new ArrayList<>(22);
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_tier_fulfill_pct_085",
            "tier_fulfill_pct_volunteerdrive",
            "PDF_RENDER_POOL_SPONSORBOOTHROI",
            "DataScienceClub_SponsorBoothRoi",
            244,
            1,
            1.75,
            84.6,
            "SponsorBoothRoi_VolunteerDrive_tier_fulfill_pct_Evt085"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_badge_scan_leads_086",
            "badge_scan_leads_cluborientation",
            "TX_PESSIMISTIC_SPONSORBOOTHROI",
            "AthleticsCouncil_SponsorBoothRoi",
            33,
            2,
            1.9,
            97.0,
            "SponsorBoothRoi_ClubOrientation_badge_scan_leads_Evt086"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_session_dwell_min_087",
            "session_dwell_min_certificationexam",
            "INDEX_COVERED_SPONSORBOOTHROI",
            "FinTechForum_SponsorBoothRoi",
            52,
            3,
            2.05,
            93.6,
            "SponsorBoothRoi_CertificationExam_session_dwell_min_Evt087"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_logo_impressions_088",
            "logo_impressions_techsymposium",
            "WS_FANOUT_SHARD_SPONSORBOOTHROI",
            "EntrepreneurCell_SponsorBoothRoi",
            81,
            4,
            1.0,
            90.2,
            "SponsorBoothRoi_TechSymposium_logo_impressions_Evt088"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_cpl_cost_per_lead_089",
            "cpl_cost_per_lead_culturalfest",
            "BATCH_ASYNC_JOB_SPONSORBOOTHROI",
            "RoboticsSociety_SponsorBoothRoi",
            140,
            5,
            1.15,
            86.4,
            "SponsorBoothRoi_CulturalFest_cpl_cost_per_lead_Evt089"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_tier_fulfill_pct_090",
            "tier_fulfill_pct_sportsleague",
            "SANDBOX_WEBHOOK_SPONSORBOOTHROI",
            "DataScienceClub_SponsorBoothRoi",
            204,
            1,
            1.3,
            89.6,
            "SponsorBoothRoi_SportsLeague_tier_fulfill_pct_Evt090"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_badge_scan_leads_091",
            "badge_scan_leads_researchcolloquium",
            "PDF_RENDER_POOL_SPONSORBOOTHROI",
            "AthleticsCouncil_SponsorBoothRoi",
            268,
            2,
            1.45,
            84.6,
            "SponsorBoothRoi_ResearchColloquium_badge_scan_leads_Evt091"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_session_dwell_min_092",
            "session_dwell_min_opensourceday",
            "TX_PESSIMISTIC_SPONSORBOOTHROI",
            "FinTechForum_SponsorBoothRoi",
            57,
            3,
            1.6,
            97.0,
            "SponsorBoothRoi_OpenSourceDay_session_dwell_min_Evt092"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_logo_impressions_093",
            "logo_impressions_keynoteplenary",
            "INDEX_COVERED_SPONSORBOOTHROI",
            "EntrepreneurCell_SponsorBoothRoi",
            76,
            4,
            1.75,
            93.6,
            "SponsorBoothRoi_KeynotePlenary_logo_impressions_Evt093"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_cpl_cost_per_lead_094",
            "cpl_cost_per_lead_paneldebate",
            "WS_FANOUT_SHARD_SPONSORBOOTHROI",
            "RoboticsSociety_SponsorBoothRoi",
            105,
            5,
            1.9,
            90.2,
            "SponsorBoothRoi_PanelDebate_cpl_cost_per_lead_Evt094"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_tier_fulfill_pct_095",
            "tier_fulfill_pct_campushackathon",
            "BATCH_ASYNC_JOB_SPONSORBOOTHROI",
            "DataScienceClub_SponsorBoothRoi",
            164,
            1,
            2.05,
            86.4,
            "SponsorBoothRoi_CampusHackathon_tier_fulfill_pct_Evt095"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_badge_scan_leads_096",
            "badge_scan_leads_workshoplab",
            "SANDBOX_WEBHOOK_SPONSORBOOTHROI",
            "AthleticsCouncil_SponsorBoothRoi",
            228,
            2,
            1.0,
            89.6,
            "SponsorBoothRoi_WorkshopLab_badge_scan_leads_Evt096"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_session_dwell_min_097",
            "session_dwell_min_careerexpo",
            "PDF_RENDER_POOL_SPONSORBOOTHROI",
            "FinTechForum_SponsorBoothRoi",
            292,
            3,
            1.15,
            84.6,
            "SponsorBoothRoi_CareerExpo_session_dwell_min_Evt097"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_logo_impressions_098",
            "logo_impressions_alumnisummit",
            "TX_PESSIMISTIC_SPONSORBOOTHROI",
            "EntrepreneurCell_SponsorBoothRoi",
            81,
            4,
            1.3,
            97.0,
            "SponsorBoothRoi_AlumniSummit_logo_impressions_Evt098"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_cpl_cost_per_lead_099",
            "cpl_cost_per_lead_founderpitch",
            "INDEX_COVERED_SPONSORBOOTHROI",
            "RoboticsSociety_SponsorBoothRoi",
            100,
            5,
            1.45,
            93.6,
            "SponsorBoothRoi_FounderPitch_cpl_cost_per_lead_Evt099"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_tier_fulfill_pct_100",
            "tier_fulfill_pct_volunteerdrive",
            "WS_FANOUT_SHARD_SPONSORBOOTHROI",
            "DataScienceClub_SponsorBoothRoi",
            129,
            1,
            1.6,
            90.2,
            "SponsorBoothRoi_VolunteerDrive_tier_fulfill_pct_Evt100"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_badge_scan_leads_101",
            "badge_scan_leads_cluborientation",
            "BATCH_ASYNC_JOB_SPONSORBOOTHROI",
            "AthleticsCouncil_SponsorBoothRoi",
            188,
            2,
            1.75,
            86.4,
            "SponsorBoothRoi_ClubOrientation_badge_scan_leads_Evt101"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_session_dwell_min_102",
            "session_dwell_min_certificationexam",
            "SANDBOX_WEBHOOK_SPONSORBOOTHROI",
            "FinTechForum_SponsorBoothRoi",
            252,
            3,
            1.9,
            89.6,
            "SponsorBoothRoi_CertificationExam_session_dwell_min_Evt102"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_logo_impressions_103",
            "logo_impressions_techsymposium",
            "PDF_RENDER_POOL_SPONSORBOOTHROI",
            "EntrepreneurCell_SponsorBoothRoi",
            316,
            4,
            2.05,
            84.6,
            "SponsorBoothRoi_TechSymposium_logo_impressions_Evt103"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_cpl_cost_per_lead_104",
            "cpl_cost_per_lead_culturalfest",
            "TX_PESSIMISTIC_SPONSORBOOTHROI",
            "RoboticsSociety_SponsorBoothRoi",
            105,
            5,
            1.0,
            97.0,
            "SponsorBoothRoi_CulturalFest_cpl_cost_per_lead_Evt104"
        ));
        entries.add(new SponsorBoothRoiPolicyRule(
            "es_sponsor_booth_roi_tier_fulfill_pct_105",
            "tier_fulfill_pct_sportsleague",
            "INDEX_COVERED_SPONSORBOOTHROI",
            "DataScienceClub_SponsorBoothRoi",
            40,
            1,
            1.15,
            93.6,
            "SponsorBoothRoi_SportsLeague_tier_fulfill_pct_Evt105"
        ));
        return entries;
    }

    public double computeSponsorBoothRoiBadgeScanLeadsSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SponsorBoothRoi.badge_scan_leads");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeSponsorBoothRoiSessionDwellMinSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SponsorBoothRoi.session_dwell_min");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeSponsorBoothRoiLogoImpressionsSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SponsorBoothRoi.logo_impressions");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeSponsorBoothRoiCplCostPerLeadSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SponsorBoothRoi.cpl_cost_per_lead");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeSponsorBoothRoiTierFulfillPctSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SponsorBoothRoi.tier_fulfill_pct");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
