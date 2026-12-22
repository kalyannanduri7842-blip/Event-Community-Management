package com.eventsphere.domain.paymentledger;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class SponsorshipInvoiceDomainService {

    public record SponsorshipInvoicePolicyRule(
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

    public record SponsorshipInvoiceAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<SponsorshipInvoicePolicyRule> violations
    ) {}

    private final Map<String, SponsorshipInvoicePolicyRule> policyCatalog = new LinkedHashMap<>();

    public SponsorshipInvoiceDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<SponsorshipInvoicePolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public SponsorshipInvoiceAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<SponsorshipInvoicePolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new SponsorshipInvoiceAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<SponsorshipInvoicePolicyRule> loadStageAlphaPolicies() {
        List<SponsorshipInvoicePolicyRule> entries = new ArrayList<>(22);
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_tier_platinum_net_001",
            "tier_platinum_net_techsymposium",
            "INDEX_COVERED_SPONSORSHIPINVOICE",
            "RoboticsSociety_SponsorshipInvoice",
            44,
            2,
            1.15,
            96.0,
            "SponsorshipInvoice_TechSymposium_tier_platinum_net_Evt001"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_deliverable_hold_002",
            "deliverable_hold_culturalfest",
            "WS_FANOUT_SHARD_SPONSORSHIPINVOICE",
            "DataScienceClub_SponsorshipInvoice",
            73,
            3,
            1.3,
            92.6,
            "SponsorshipInvoice_CulturalFest_deliverable_hold_Evt002"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_po_milestone_tranche_003",
            "po_milestone_tranche_sportsleague",
            "BATCH_ASYNC_JOB_SPONSORSHIPINVOICE",
            "AthleticsCouncil_SponsorshipInvoice",
            132,
            4,
            1.45,
            88.8,
            "SponsorshipInvoice_SportsLeague_po_milestone_tranche_Evt003"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_hsn_sac_998596_004",
            "hsn_sac_998596_researchcolloquium",
            "SANDBOX_WEBHOOK_SPONSORSHIPINVOICE",
            "FinTechForum_SponsorshipInvoice",
            196,
            5,
            1.6,
            84.8,
            "SponsorshipInvoice_ResearchColloquium_hsn_sac_998596_Evt004"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_aging_reminder_005",
            "aging_reminder_opensourceday",
            "PDF_RENDER_POOL_SPONSORSHIPINVOICE",
            "EntrepreneurCell_SponsorshipInvoice",
            260,
            1,
            1.75,
            79.8,
            "SponsorshipInvoice_OpenSourceDay_aging_reminder_Evt005"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_tier_platinum_net_006",
            "tier_platinum_net_keynoteplenary",
            "TX_PESSIMISTIC_SPONSORSHIPINVOICE",
            "RoboticsSociety_SponsorshipInvoice",
            49,
            2,
            1.9,
            97.0,
            "SponsorshipInvoice_KeynotePlenary_tier_platinum_net_Evt006"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_deliverable_hold_007",
            "deliverable_hold_paneldebate",
            "INDEX_COVERED_SPONSORSHIPINVOICE",
            "DataScienceClub_SponsorshipInvoice",
            68,
            3,
            2.05,
            96.0,
            "SponsorshipInvoice_PanelDebate_deliverable_hold_Evt007"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_po_milestone_tranche_008",
            "po_milestone_tranche_campushackathon",
            "WS_FANOUT_SHARD_SPONSORSHIPINVOICE",
            "AthleticsCouncil_SponsorshipInvoice",
            97,
            4,
            1.0,
            92.6,
            "SponsorshipInvoice_CampusHackathon_po_milestone_tranche_Evt008"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_hsn_sac_998596_009",
            "hsn_sac_998596_workshoplab",
            "BATCH_ASYNC_JOB_SPONSORSHIPINVOICE",
            "FinTechForum_SponsorshipInvoice",
            156,
            5,
            1.15,
            88.8,
            "SponsorshipInvoice_WorkshopLab_hsn_sac_998596_Evt009"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_aging_reminder_010",
            "aging_reminder_careerexpo",
            "SANDBOX_WEBHOOK_SPONSORSHIPINVOICE",
            "EntrepreneurCell_SponsorshipInvoice",
            220,
            1,
            1.3,
            84.8,
            "SponsorshipInvoice_CareerExpo_aging_reminder_Evt010"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_tier_platinum_net_011",
            "tier_platinum_net_alumnisummit",
            "PDF_RENDER_POOL_SPONSORSHIPINVOICE",
            "RoboticsSociety_SponsorshipInvoice",
            284,
            2,
            1.45,
            79.8,
            "SponsorshipInvoice_AlumniSummit_tier_platinum_net_Evt011"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_deliverable_hold_012",
            "deliverable_hold_founderpitch",
            "TX_PESSIMISTIC_SPONSORSHIPINVOICE",
            "DataScienceClub_SponsorshipInvoice",
            73,
            3,
            1.6,
            97.0,
            "SponsorshipInvoice_FounderPitch_deliverable_hold_Evt012"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_po_milestone_tranche_013",
            "po_milestone_tranche_volunteerdrive",
            "INDEX_COVERED_SPONSORSHIPINVOICE",
            "AthleticsCouncil_SponsorshipInvoice",
            92,
            4,
            1.75,
            96.0,
            "SponsorshipInvoice_VolunteerDrive_po_milestone_tranche_Evt013"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_hsn_sac_998596_014",
            "hsn_sac_998596_cluborientation",
            "WS_FANOUT_SHARD_SPONSORSHIPINVOICE",
            "FinTechForum_SponsorshipInvoice",
            121,
            5,
            1.9,
            92.6,
            "SponsorshipInvoice_ClubOrientation_hsn_sac_998596_Evt014"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_aging_reminder_015",
            "aging_reminder_certificationexam",
            "BATCH_ASYNC_JOB_SPONSORSHIPINVOICE",
            "EntrepreneurCell_SponsorshipInvoice",
            180,
            1,
            2.05,
            88.8,
            "SponsorshipInvoice_CertificationExam_aging_reminder_Evt015"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_tier_platinum_net_016",
            "tier_platinum_net_techsymposium",
            "SANDBOX_WEBHOOK_SPONSORSHIPINVOICE",
            "RoboticsSociety_SponsorshipInvoice",
            244,
            2,
            1.0,
            84.8,
            "SponsorshipInvoice_TechSymposium_tier_platinum_net_Evt016"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_deliverable_hold_017",
            "deliverable_hold_culturalfest",
            "PDF_RENDER_POOL_SPONSORSHIPINVOICE",
            "DataScienceClub_SponsorshipInvoice",
            308,
            3,
            1.15,
            79.8,
            "SponsorshipInvoice_CulturalFest_deliverable_hold_Evt017"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_po_milestone_tranche_018",
            "po_milestone_tranche_sportsleague",
            "TX_PESSIMISTIC_SPONSORSHIPINVOICE",
            "AthleticsCouncil_SponsorshipInvoice",
            97,
            4,
            1.3,
            97.0,
            "SponsorshipInvoice_SportsLeague_po_milestone_tranche_Evt018"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_hsn_sac_998596_019",
            "hsn_sac_998596_researchcolloquium",
            "INDEX_COVERED_SPONSORSHIPINVOICE",
            "FinTechForum_SponsorshipInvoice",
            116,
            5,
            1.45,
            96.0,
            "SponsorshipInvoice_ResearchColloquium_hsn_sac_998596_Evt019"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_aging_reminder_020",
            "aging_reminder_opensourceday",
            "WS_FANOUT_SHARD_SPONSORSHIPINVOICE",
            "EntrepreneurCell_SponsorshipInvoice",
            145,
            1,
            1.6,
            92.6,
            "SponsorshipInvoice_OpenSourceDay_aging_reminder_Evt020"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_tier_platinum_net_021",
            "tier_platinum_net_keynoteplenary",
            "BATCH_ASYNC_JOB_SPONSORSHIPINVOICE",
            "RoboticsSociety_SponsorshipInvoice",
            120,
            2,
            1.75,
            88.8,
            "SponsorshipInvoice_KeynotePlenary_tier_platinum_net_Evt021"
        ));
        return entries;
    }

    private static List<SponsorshipInvoicePolicyRule> loadStageBetaPolicies() {
        List<SponsorshipInvoicePolicyRule> entries = new ArrayList<>(22);
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_deliverable_hold_022",
            "deliverable_hold_researchcolloquium",
            "PDF_RENDER_POOL_SPONSORSHIPINVOICE",
            "DesignCollective_SponsorshipInvoice",
            244,
            3,
            1.9,
            81.0,
            "SponsorshipInvoice_ResearchColloquium_deliverable_hold_Evt022"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_po_milestone_tranche_023",
            "po_milestone_tranche_opensourceday",
            "TX_PESSIMISTIC_SPONSORSHIPINVOICE",
            "CloudNativeChapter_SponsorshipInvoice",
            33,
            4,
            2.05,
            93.5,
            "SponsorshipInvoice_OpenSourceDay_po_milestone_tranche_Evt023"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_hsn_sac_998596_024",
            "hsn_sac_998596_keynoteplenary",
            "INDEX_COVERED_SPONSORSHIPINVOICE",
            "EngineeringGuild_SponsorshipInvoice",
            52,
            5,
            1.0,
            97.0,
            "SponsorshipInvoice_KeynotePlenary_hsn_sac_998596_Evt024"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_aging_reminder_025",
            "aging_reminder_paneldebate",
            "WS_FANOUT_SHARD_SPONSORSHIPINVOICE",
            "CyberDefenseLab_SponsorshipInvoice",
            81,
            1,
            1.15,
            93.8,
            "SponsorshipInvoice_PanelDebate_aging_reminder_Evt025"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_tier_platinum_net_026",
            "tier_platinum_net_campushackathon",
            "BATCH_ASYNC_JOB_SPONSORSHIPINVOICE",
            "DebateUnion_SponsorshipInvoice",
            140,
            2,
            1.3,
            90.0,
            "SponsorshipInvoice_CampusHackathon_tier_platinum_net_Evt026"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_deliverable_hold_027",
            "deliverable_hold_workshoplab",
            "SANDBOX_WEBHOOK_SPONSORSHIPINVOICE",
            "DesignCollective_SponsorshipInvoice",
            204,
            3,
            1.45,
            86.0,
            "SponsorshipInvoice_WorkshopLab_deliverable_hold_Evt027"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_po_milestone_tranche_028",
            "po_milestone_tranche_careerexpo",
            "PDF_RENDER_POOL_SPONSORSHIPINVOICE",
            "CloudNativeChapter_SponsorshipInvoice",
            268,
            4,
            1.6,
            81.0,
            "SponsorshipInvoice_CareerExpo_po_milestone_tranche_Evt028"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_hsn_sac_998596_029",
            "hsn_sac_998596_alumnisummit",
            "TX_PESSIMISTIC_SPONSORSHIPINVOICE",
            "EngineeringGuild_SponsorshipInvoice",
            57,
            5,
            1.75,
            93.5,
            "SponsorshipInvoice_AlumniSummit_hsn_sac_998596_Evt029"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_aging_reminder_030",
            "aging_reminder_founderpitch",
            "INDEX_COVERED_SPONSORSHIPINVOICE",
            "CyberDefenseLab_SponsorshipInvoice",
            76,
            1,
            1.9,
            97.0,
            "SponsorshipInvoice_FounderPitch_aging_reminder_Evt030"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_tier_platinum_net_031",
            "tier_platinum_net_volunteerdrive",
            "WS_FANOUT_SHARD_SPONSORSHIPINVOICE",
            "DebateUnion_SponsorshipInvoice",
            105,
            2,
            2.05,
            93.8,
            "SponsorshipInvoice_VolunteerDrive_tier_platinum_net_Evt031"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_deliverable_hold_032",
            "deliverable_hold_cluborientation",
            "BATCH_ASYNC_JOB_SPONSORSHIPINVOICE",
            "DesignCollective_SponsorshipInvoice",
            164,
            3,
            1.0,
            90.0,
            "SponsorshipInvoice_ClubOrientation_deliverable_hold_Evt032"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_po_milestone_tranche_033",
            "po_milestone_tranche_certificationexam",
            "SANDBOX_WEBHOOK_SPONSORSHIPINVOICE",
            "CloudNativeChapter_SponsorshipInvoice",
            228,
            4,
            1.15,
            86.0,
            "SponsorshipInvoice_CertificationExam_po_milestone_tranche_Evt033"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_hsn_sac_998596_034",
            "hsn_sac_998596_techsymposium",
            "PDF_RENDER_POOL_SPONSORSHIPINVOICE",
            "EngineeringGuild_SponsorshipInvoice",
            292,
            5,
            1.3,
            81.0,
            "SponsorshipInvoice_TechSymposium_hsn_sac_998596_Evt034"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_aging_reminder_035",
            "aging_reminder_culturalfest",
            "TX_PESSIMISTIC_SPONSORSHIPINVOICE",
            "CyberDefenseLab_SponsorshipInvoice",
            81,
            1,
            1.45,
            93.5,
            "SponsorshipInvoice_CulturalFest_aging_reminder_Evt035"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_tier_platinum_net_036",
            "tier_platinum_net_sportsleague",
            "INDEX_COVERED_SPONSORSHIPINVOICE",
            "DebateUnion_SponsorshipInvoice",
            100,
            2,
            1.6,
            97.0,
            "SponsorshipInvoice_SportsLeague_tier_platinum_net_Evt036"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_deliverable_hold_037",
            "deliverable_hold_researchcolloquium",
            "WS_FANOUT_SHARD_SPONSORSHIPINVOICE",
            "DesignCollective_SponsorshipInvoice",
            129,
            3,
            1.75,
            93.8,
            "SponsorshipInvoice_ResearchColloquium_deliverable_hold_Evt037"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_po_milestone_tranche_038",
            "po_milestone_tranche_opensourceday",
            "BATCH_ASYNC_JOB_SPONSORSHIPINVOICE",
            "CloudNativeChapter_SponsorshipInvoice",
            188,
            4,
            1.9,
            90.0,
            "SponsorshipInvoice_OpenSourceDay_po_milestone_tranche_Evt038"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_hsn_sac_998596_039",
            "hsn_sac_998596_keynoteplenary",
            "SANDBOX_WEBHOOK_SPONSORSHIPINVOICE",
            "EngineeringGuild_SponsorshipInvoice",
            252,
            5,
            2.05,
            86.0,
            "SponsorshipInvoice_KeynotePlenary_hsn_sac_998596_Evt039"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_aging_reminder_040",
            "aging_reminder_paneldebate",
            "PDF_RENDER_POOL_SPONSORSHIPINVOICE",
            "CyberDefenseLab_SponsorshipInvoice",
            316,
            1,
            1.0,
            81.0,
            "SponsorshipInvoice_PanelDebate_aging_reminder_Evt040"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_tier_platinum_net_041",
            "tier_platinum_net_campushackathon",
            "TX_PESSIMISTIC_SPONSORSHIPINVOICE",
            "DebateUnion_SponsorshipInvoice",
            105,
            2,
            1.15,
            93.5,
            "SponsorshipInvoice_CampusHackathon_tier_platinum_net_Evt041"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_deliverable_hold_042",
            "deliverable_hold_workshoplab",
            "INDEX_COVERED_SPONSORSHIPINVOICE",
            "DesignCollective_SponsorshipInvoice",
            40,
            3,
            1.3,
            97.0,
            "SponsorshipInvoice_WorkshopLab_deliverable_hold_Evt042"
        ));
        return entries;
    }

    private static List<SponsorshipInvoicePolicyRule> loadStageGammaPolicies() {
        List<SponsorshipInvoicePolicyRule> entries = new ArrayList<>(22);
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_po_milestone_tranche_043",
            "po_milestone_tranche_paneldebate",
            "BATCH_ASYNC_JOB_SPONSORSHIPINVOICE",
            "FinTechForum_SponsorshipInvoice",
            124,
            4,
            1.45,
            91.2,
            "SponsorshipInvoice_PanelDebate_po_milestone_tranche_Evt043"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_hsn_sac_998596_044",
            "hsn_sac_998596_campushackathon",
            "SANDBOX_WEBHOOK_SPONSORSHIPINVOICE",
            "EntrepreneurCell_SponsorshipInvoice",
            188,
            5,
            1.6,
            87.2,
            "SponsorshipInvoice_CampusHackathon_hsn_sac_998596_Evt044"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_aging_reminder_045",
            "aging_reminder_workshoplab",
            "PDF_RENDER_POOL_SPONSORSHIPINVOICE",
            "RoboticsSociety_SponsorshipInvoice",
            252,
            1,
            1.75,
            82.2,
            "SponsorshipInvoice_WorkshopLab_aging_reminder_Evt045"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_tier_platinum_net_046",
            "tier_platinum_net_careerexpo",
            "TX_PESSIMISTIC_SPONSORSHIPINVOICE",
            "DataScienceClub_SponsorshipInvoice",
            41,
            2,
            1.9,
            94.7,
            "SponsorshipInvoice_CareerExpo_tier_platinum_net_Evt046"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_deliverable_hold_047",
            "deliverable_hold_alumnisummit",
            "INDEX_COVERED_SPONSORSHIPINVOICE",
            "AthleticsCouncil_SponsorshipInvoice",
            60,
            3,
            2.05,
            91.2,
            "SponsorshipInvoice_AlumniSummit_deliverable_hold_Evt047"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_po_milestone_tranche_048",
            "po_milestone_tranche_founderpitch",
            "WS_FANOUT_SHARD_SPONSORSHIPINVOICE",
            "FinTechForum_SponsorshipInvoice",
            89,
            4,
            1.0,
            95.0,
            "SponsorshipInvoice_FounderPitch_po_milestone_tranche_Evt048"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_hsn_sac_998596_049",
            "hsn_sac_998596_volunteerdrive",
            "BATCH_ASYNC_JOB_SPONSORSHIPINVOICE",
            "EntrepreneurCell_SponsorshipInvoice",
            148,
            5,
            1.15,
            91.2,
            "SponsorshipInvoice_VolunteerDrive_hsn_sac_998596_Evt049"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_aging_reminder_050",
            "aging_reminder_cluborientation",
            "SANDBOX_WEBHOOK_SPONSORSHIPINVOICE",
            "RoboticsSociety_SponsorshipInvoice",
            212,
            1,
            1.3,
            87.2,
            "SponsorshipInvoice_ClubOrientation_aging_reminder_Evt050"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_tier_platinum_net_051",
            "tier_platinum_net_certificationexam",
            "PDF_RENDER_POOL_SPONSORSHIPINVOICE",
            "DataScienceClub_SponsorshipInvoice",
            276,
            2,
            1.45,
            82.2,
            "SponsorshipInvoice_CertificationExam_tier_platinum_net_Evt051"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_deliverable_hold_052",
            "deliverable_hold_techsymposium",
            "TX_PESSIMISTIC_SPONSORSHIPINVOICE",
            "AthleticsCouncil_SponsorshipInvoice",
            65,
            3,
            1.6,
            94.7,
            "SponsorshipInvoice_TechSymposium_deliverable_hold_Evt052"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_po_milestone_tranche_053",
            "po_milestone_tranche_culturalfest",
            "INDEX_COVERED_SPONSORSHIPINVOICE",
            "FinTechForum_SponsorshipInvoice",
            84,
            4,
            1.75,
            91.2,
            "SponsorshipInvoice_CulturalFest_po_milestone_tranche_Evt053"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_hsn_sac_998596_054",
            "hsn_sac_998596_sportsleague",
            "WS_FANOUT_SHARD_SPONSORSHIPINVOICE",
            "EntrepreneurCell_SponsorshipInvoice",
            113,
            5,
            1.9,
            95.0,
            "SponsorshipInvoice_SportsLeague_hsn_sac_998596_Evt054"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_aging_reminder_055",
            "aging_reminder_researchcolloquium",
            "BATCH_ASYNC_JOB_SPONSORSHIPINVOICE",
            "RoboticsSociety_SponsorshipInvoice",
            172,
            1,
            2.05,
            91.2,
            "SponsorshipInvoice_ResearchColloquium_aging_reminder_Evt055"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_tier_platinum_net_056",
            "tier_platinum_net_opensourceday",
            "SANDBOX_WEBHOOK_SPONSORSHIPINVOICE",
            "DataScienceClub_SponsorshipInvoice",
            236,
            2,
            1.0,
            87.2,
            "SponsorshipInvoice_OpenSourceDay_tier_platinum_net_Evt056"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_deliverable_hold_057",
            "deliverable_hold_keynoteplenary",
            "PDF_RENDER_POOL_SPONSORSHIPINVOICE",
            "AthleticsCouncil_SponsorshipInvoice",
            300,
            3,
            1.15,
            82.2,
            "SponsorshipInvoice_KeynotePlenary_deliverable_hold_Evt057"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_po_milestone_tranche_058",
            "po_milestone_tranche_paneldebate",
            "TX_PESSIMISTIC_SPONSORSHIPINVOICE",
            "FinTechForum_SponsorshipInvoice",
            89,
            4,
            1.3,
            94.7,
            "SponsorshipInvoice_PanelDebate_po_milestone_tranche_Evt058"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_hsn_sac_998596_059",
            "hsn_sac_998596_campushackathon",
            "INDEX_COVERED_SPONSORSHIPINVOICE",
            "EntrepreneurCell_SponsorshipInvoice",
            108,
            5,
            1.45,
            91.2,
            "SponsorshipInvoice_CampusHackathon_hsn_sac_998596_Evt059"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_aging_reminder_060",
            "aging_reminder_workshoplab",
            "WS_FANOUT_SHARD_SPONSORSHIPINVOICE",
            "RoboticsSociety_SponsorshipInvoice",
            137,
            1,
            1.6,
            95.0,
            "SponsorshipInvoice_WorkshopLab_aging_reminder_Evt060"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_tier_platinum_net_061",
            "tier_platinum_net_careerexpo",
            "BATCH_ASYNC_JOB_SPONSORSHIPINVOICE",
            "DataScienceClub_SponsorshipInvoice",
            196,
            2,
            1.75,
            91.2,
            "SponsorshipInvoice_CareerExpo_tier_platinum_net_Evt061"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_deliverable_hold_062",
            "deliverable_hold_alumnisummit",
            "SANDBOX_WEBHOOK_SPONSORSHIPINVOICE",
            "AthleticsCouncil_SponsorshipInvoice",
            260,
            3,
            1.9,
            87.2,
            "SponsorshipInvoice_AlumniSummit_deliverable_hold_Evt062"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_po_milestone_tranche_063",
            "po_milestone_tranche_founderpitch",
            "PDF_RENDER_POOL_SPONSORSHIPINVOICE",
            "FinTechForum_SponsorshipInvoice",
            240,
            4,
            2.05,
            82.2,
            "SponsorshipInvoice_FounderPitch_po_milestone_tranche_Evt063"
        ));
        return entries;
    }

    private static List<SponsorshipInvoicePolicyRule> loadStageDeltaPolicies() {
        List<SponsorshipInvoicePolicyRule> entries = new ArrayList<>(22);
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_hsn_sac_998596_064",
            "hsn_sac_998596_careerexpo",
            "INDEX_COVERED_SPONSORSHIPINVOICE",
            "CyberDefenseLab_SponsorshipInvoice",
            44,
            5,
            1.0,
            92.4,
            "SponsorshipInvoice_CareerExpo_hsn_sac_998596_Evt064"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_aging_reminder_065",
            "aging_reminder_alumnisummit",
            "WS_FANOUT_SHARD_SPONSORSHIPINVOICE",
            "DebateUnion_SponsorshipInvoice",
            73,
            1,
            1.15,
            89.0,
            "SponsorshipInvoice_AlumniSummit_aging_reminder_Evt065"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_tier_platinum_net_066",
            "tier_platinum_net_founderpitch",
            "BATCH_ASYNC_JOB_SPONSORSHIPINVOICE",
            "DesignCollective_SponsorshipInvoice",
            132,
            2,
            1.3,
            92.4,
            "SponsorshipInvoice_FounderPitch_tier_platinum_net_Evt066"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_deliverable_hold_067",
            "deliverable_hold_volunteerdrive",
            "SANDBOX_WEBHOOK_SPONSORSHIPINVOICE",
            "CloudNativeChapter_SponsorshipInvoice",
            196,
            3,
            1.45,
            88.4,
            "SponsorshipInvoice_VolunteerDrive_deliverable_hold_Evt067"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_po_milestone_tranche_068",
            "po_milestone_tranche_cluborientation",
            "PDF_RENDER_POOL_SPONSORSHIPINVOICE",
            "EngineeringGuild_SponsorshipInvoice",
            260,
            4,
            1.6,
            83.4,
            "SponsorshipInvoice_ClubOrientation_po_milestone_tranche_Evt068"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_hsn_sac_998596_069",
            "hsn_sac_998596_certificationexam",
            "TX_PESSIMISTIC_SPONSORSHIPINVOICE",
            "CyberDefenseLab_SponsorshipInvoice",
            49,
            5,
            1.75,
            95.9,
            "SponsorshipInvoice_CertificationExam_hsn_sac_998596_Evt069"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_aging_reminder_070",
            "aging_reminder_techsymposium",
            "INDEX_COVERED_SPONSORSHIPINVOICE",
            "DebateUnion_SponsorshipInvoice",
            68,
            1,
            1.9,
            92.4,
            "SponsorshipInvoice_TechSymposium_aging_reminder_Evt070"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_tier_platinum_net_071",
            "tier_platinum_net_culturalfest",
            "WS_FANOUT_SHARD_SPONSORSHIPINVOICE",
            "DesignCollective_SponsorshipInvoice",
            97,
            2,
            2.05,
            89.0,
            "SponsorshipInvoice_CulturalFest_tier_platinum_net_Evt071"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_deliverable_hold_072",
            "deliverable_hold_sportsleague",
            "BATCH_ASYNC_JOB_SPONSORSHIPINVOICE",
            "CloudNativeChapter_SponsorshipInvoice",
            156,
            3,
            1.0,
            92.4,
            "SponsorshipInvoice_SportsLeague_deliverable_hold_Evt072"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_po_milestone_tranche_073",
            "po_milestone_tranche_researchcolloquium",
            "SANDBOX_WEBHOOK_SPONSORSHIPINVOICE",
            "EngineeringGuild_SponsorshipInvoice",
            220,
            4,
            1.15,
            88.4,
            "SponsorshipInvoice_ResearchColloquium_po_milestone_tranche_Evt073"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_hsn_sac_998596_074",
            "hsn_sac_998596_opensourceday",
            "PDF_RENDER_POOL_SPONSORSHIPINVOICE",
            "CyberDefenseLab_SponsorshipInvoice",
            284,
            5,
            1.3,
            83.4,
            "SponsorshipInvoice_OpenSourceDay_hsn_sac_998596_Evt074"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_aging_reminder_075",
            "aging_reminder_keynoteplenary",
            "TX_PESSIMISTIC_SPONSORSHIPINVOICE",
            "DebateUnion_SponsorshipInvoice",
            73,
            1,
            1.45,
            95.9,
            "SponsorshipInvoice_KeynotePlenary_aging_reminder_Evt075"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_tier_platinum_net_076",
            "tier_platinum_net_paneldebate",
            "INDEX_COVERED_SPONSORSHIPINVOICE",
            "DesignCollective_SponsorshipInvoice",
            92,
            2,
            1.6,
            92.4,
            "SponsorshipInvoice_PanelDebate_tier_platinum_net_Evt076"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_deliverable_hold_077",
            "deliverable_hold_campushackathon",
            "WS_FANOUT_SHARD_SPONSORSHIPINVOICE",
            "CloudNativeChapter_SponsorshipInvoice",
            121,
            3,
            1.75,
            89.0,
            "SponsorshipInvoice_CampusHackathon_deliverable_hold_Evt077"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_po_milestone_tranche_078",
            "po_milestone_tranche_workshoplab",
            "BATCH_ASYNC_JOB_SPONSORSHIPINVOICE",
            "EngineeringGuild_SponsorshipInvoice",
            180,
            4,
            1.9,
            92.4,
            "SponsorshipInvoice_WorkshopLab_po_milestone_tranche_Evt078"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_hsn_sac_998596_079",
            "hsn_sac_998596_careerexpo",
            "SANDBOX_WEBHOOK_SPONSORSHIPINVOICE",
            "CyberDefenseLab_SponsorshipInvoice",
            244,
            5,
            2.05,
            88.4,
            "SponsorshipInvoice_CareerExpo_hsn_sac_998596_Evt079"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_aging_reminder_080",
            "aging_reminder_alumnisummit",
            "PDF_RENDER_POOL_SPONSORSHIPINVOICE",
            "DebateUnion_SponsorshipInvoice",
            308,
            1,
            1.0,
            83.4,
            "SponsorshipInvoice_AlumniSummit_aging_reminder_Evt080"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_tier_platinum_net_081",
            "tier_platinum_net_founderpitch",
            "TX_PESSIMISTIC_SPONSORSHIPINVOICE",
            "DesignCollective_SponsorshipInvoice",
            97,
            2,
            1.15,
            95.9,
            "SponsorshipInvoice_FounderPitch_tier_platinum_net_Evt081"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_deliverable_hold_082",
            "deliverable_hold_volunteerdrive",
            "INDEX_COVERED_SPONSORSHIPINVOICE",
            "CloudNativeChapter_SponsorshipInvoice",
            116,
            3,
            1.3,
            92.4,
            "SponsorshipInvoice_VolunteerDrive_deliverable_hold_Evt082"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_po_milestone_tranche_083",
            "po_milestone_tranche_cluborientation",
            "WS_FANOUT_SHARD_SPONSORSHIPINVOICE",
            "EngineeringGuild_SponsorshipInvoice",
            145,
            4,
            1.45,
            89.0,
            "SponsorshipInvoice_ClubOrientation_po_milestone_tranche_Evt083"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_hsn_sac_998596_084",
            "hsn_sac_998596_certificationexam",
            "BATCH_ASYNC_JOB_SPONSORSHIPINVOICE",
            "CyberDefenseLab_SponsorshipInvoice",
            120,
            5,
            1.6,
            92.4,
            "SponsorshipInvoice_CertificationExam_hsn_sac_998596_Evt084"
        ));
        return entries;
    }

    private static List<SponsorshipInvoicePolicyRule> loadStageEpsilonPolicies() {
        List<SponsorshipInvoicePolicyRule> entries = new ArrayList<>(22);
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_aging_reminder_085",
            "aging_reminder_volunteerdrive",
            "PDF_RENDER_POOL_SPONSORSHIPINVOICE",
            "DataScienceClub_SponsorshipInvoice",
            244,
            1,
            1.75,
            84.6,
            "SponsorshipInvoice_VolunteerDrive_aging_reminder_Evt085"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_tier_platinum_net_086",
            "tier_platinum_net_cluborientation",
            "TX_PESSIMISTIC_SPONSORSHIPINVOICE",
            "AthleticsCouncil_SponsorshipInvoice",
            33,
            2,
            1.9,
            97.0,
            "SponsorshipInvoice_ClubOrientation_tier_platinum_net_Evt086"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_deliverable_hold_087",
            "deliverable_hold_certificationexam",
            "INDEX_COVERED_SPONSORSHIPINVOICE",
            "FinTechForum_SponsorshipInvoice",
            52,
            3,
            2.05,
            93.6,
            "SponsorshipInvoice_CertificationExam_deliverable_hold_Evt087"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_po_milestone_tranche_088",
            "po_milestone_tranche_techsymposium",
            "WS_FANOUT_SHARD_SPONSORSHIPINVOICE",
            "EntrepreneurCell_SponsorshipInvoice",
            81,
            4,
            1.0,
            90.2,
            "SponsorshipInvoice_TechSymposium_po_milestone_tranche_Evt088"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_hsn_sac_998596_089",
            "hsn_sac_998596_culturalfest",
            "BATCH_ASYNC_JOB_SPONSORSHIPINVOICE",
            "RoboticsSociety_SponsorshipInvoice",
            140,
            5,
            1.15,
            86.4,
            "SponsorshipInvoice_CulturalFest_hsn_sac_998596_Evt089"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_aging_reminder_090",
            "aging_reminder_sportsleague",
            "SANDBOX_WEBHOOK_SPONSORSHIPINVOICE",
            "DataScienceClub_SponsorshipInvoice",
            204,
            1,
            1.3,
            89.6,
            "SponsorshipInvoice_SportsLeague_aging_reminder_Evt090"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_tier_platinum_net_091",
            "tier_platinum_net_researchcolloquium",
            "PDF_RENDER_POOL_SPONSORSHIPINVOICE",
            "AthleticsCouncil_SponsorshipInvoice",
            268,
            2,
            1.45,
            84.6,
            "SponsorshipInvoice_ResearchColloquium_tier_platinum_net_Evt091"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_deliverable_hold_092",
            "deliverable_hold_opensourceday",
            "TX_PESSIMISTIC_SPONSORSHIPINVOICE",
            "FinTechForum_SponsorshipInvoice",
            57,
            3,
            1.6,
            97.0,
            "SponsorshipInvoice_OpenSourceDay_deliverable_hold_Evt092"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_po_milestone_tranche_093",
            "po_milestone_tranche_keynoteplenary",
            "INDEX_COVERED_SPONSORSHIPINVOICE",
            "EntrepreneurCell_SponsorshipInvoice",
            76,
            4,
            1.75,
            93.6,
            "SponsorshipInvoice_KeynotePlenary_po_milestone_tranche_Evt093"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_hsn_sac_998596_094",
            "hsn_sac_998596_paneldebate",
            "WS_FANOUT_SHARD_SPONSORSHIPINVOICE",
            "RoboticsSociety_SponsorshipInvoice",
            105,
            5,
            1.9,
            90.2,
            "SponsorshipInvoice_PanelDebate_hsn_sac_998596_Evt094"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_aging_reminder_095",
            "aging_reminder_campushackathon",
            "BATCH_ASYNC_JOB_SPONSORSHIPINVOICE",
            "DataScienceClub_SponsorshipInvoice",
            164,
            1,
            2.05,
            86.4,
            "SponsorshipInvoice_CampusHackathon_aging_reminder_Evt095"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_tier_platinum_net_096",
            "tier_platinum_net_workshoplab",
            "SANDBOX_WEBHOOK_SPONSORSHIPINVOICE",
            "AthleticsCouncil_SponsorshipInvoice",
            228,
            2,
            1.0,
            89.6,
            "SponsorshipInvoice_WorkshopLab_tier_platinum_net_Evt096"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_deliverable_hold_097",
            "deliverable_hold_careerexpo",
            "PDF_RENDER_POOL_SPONSORSHIPINVOICE",
            "FinTechForum_SponsorshipInvoice",
            292,
            3,
            1.15,
            84.6,
            "SponsorshipInvoice_CareerExpo_deliverable_hold_Evt097"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_po_milestone_tranche_098",
            "po_milestone_tranche_alumnisummit",
            "TX_PESSIMISTIC_SPONSORSHIPINVOICE",
            "EntrepreneurCell_SponsorshipInvoice",
            81,
            4,
            1.3,
            97.0,
            "SponsorshipInvoice_AlumniSummit_po_milestone_tranche_Evt098"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_hsn_sac_998596_099",
            "hsn_sac_998596_founderpitch",
            "INDEX_COVERED_SPONSORSHIPINVOICE",
            "RoboticsSociety_SponsorshipInvoice",
            100,
            5,
            1.45,
            93.6,
            "SponsorshipInvoice_FounderPitch_hsn_sac_998596_Evt099"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_aging_reminder_100",
            "aging_reminder_volunteerdrive",
            "WS_FANOUT_SHARD_SPONSORSHIPINVOICE",
            "DataScienceClub_SponsorshipInvoice",
            129,
            1,
            1.6,
            90.2,
            "SponsorshipInvoice_VolunteerDrive_aging_reminder_Evt100"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_tier_platinum_net_101",
            "tier_platinum_net_cluborientation",
            "BATCH_ASYNC_JOB_SPONSORSHIPINVOICE",
            "AthleticsCouncil_SponsorshipInvoice",
            188,
            2,
            1.75,
            86.4,
            "SponsorshipInvoice_ClubOrientation_tier_platinum_net_Evt101"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_deliverable_hold_102",
            "deliverable_hold_certificationexam",
            "SANDBOX_WEBHOOK_SPONSORSHIPINVOICE",
            "FinTechForum_SponsorshipInvoice",
            252,
            3,
            1.9,
            89.6,
            "SponsorshipInvoice_CertificationExam_deliverable_hold_Evt102"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_po_milestone_tranche_103",
            "po_milestone_tranche_techsymposium",
            "PDF_RENDER_POOL_SPONSORSHIPINVOICE",
            "EntrepreneurCell_SponsorshipInvoice",
            316,
            4,
            2.05,
            84.6,
            "SponsorshipInvoice_TechSymposium_po_milestone_tranche_Evt103"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_hsn_sac_998596_104",
            "hsn_sac_998596_culturalfest",
            "TX_PESSIMISTIC_SPONSORSHIPINVOICE",
            "RoboticsSociety_SponsorshipInvoice",
            105,
            5,
            1.0,
            97.0,
            "SponsorshipInvoice_CulturalFest_hsn_sac_998596_Evt104"
        ));
        entries.add(new SponsorshipInvoicePolicyRule(
            "es_sponsorship_invoice_aging_reminder_105",
            "aging_reminder_sportsleague",
            "INDEX_COVERED_SPONSORSHIPINVOICE",
            "DataScienceClub_SponsorshipInvoice",
            40,
            1,
            1.15,
            93.6,
            "SponsorshipInvoice_SportsLeague_aging_reminder_Evt105"
        ));
        return entries;
    }

    public double computeSponsorshipInvoiceTierPlatinumNetSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SponsorshipInvoice.tier_platinum_net");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeSponsorshipInvoiceDeliverableHoldSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SponsorshipInvoice.deliverable_hold");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeSponsorshipInvoicePoMilestoneTrancheSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SponsorshipInvoice.po_milestone_tranche");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeSponsorshipInvoiceHsnSac998596SlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SponsorshipInvoice.hsn_sac_998596");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeSponsorshipInvoiceAgingReminderSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for SponsorshipInvoice.aging_reminder");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
