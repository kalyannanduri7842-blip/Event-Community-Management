package com.eventsphere.domain.memberexperience;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class TicketWalletVaultDomainService {

    public record TicketWalletVaultPolicyRule(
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

    public record TicketWalletVaultAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<TicketWalletVaultPolicyRule> violations
    ) {}

    private final Map<String, TicketWalletVaultPolicyRule> policyCatalog = new LinkedHashMap<>();

    public TicketWalletVaultDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<TicketWalletVaultPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public TicketWalletVaultAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<TicketWalletVaultPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new TicketWalletVaultAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<TicketWalletVaultPolicyRule> loadStageAlphaPolicies() {
        List<TicketWalletVaultPolicyRule> entries = new ArrayList<>(22);
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_offline_qr_cache_001",
            "offline_qr_cache_techsymposium",
            "INDEX_COVERED_TICKETWALLETVAULT",
            "RoboticsSociety_TicketWalletVault",
            44,
            2,
            1.15,
            96.0,
            "TicketWalletVault_TechSymposium_offline_qr_cache_Evt001"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_transfer_peer_lock_002",
            "transfer_peer_lock_culturalfest",
            "WS_FANOUT_SHARD_TICKETWALLETVAULT",
            "DataScienceClub_TicketWalletVault",
            73,
            3,
            1.3,
            92.6,
            "TicketWalletVault_CulturalFest_transfer_peer_lock_Evt002"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_group_pass_expand_003",
            "group_pass_expand_sportsleague",
            "BATCH_ASYNC_JOB_TICKETWALLETVAULT",
            "AthleticsCouncil_TicketWalletVault",
            132,
            4,
            1.45,
            88.8,
            "TicketWalletVault_SportsLeague_group_pass_expand_Evt003"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_entry_gate_hint_004",
            "entry_gate_hint_researchcolloquium",
            "SANDBOX_WEBHOOK_TICKETWALLETVAULT",
            "FinTechForum_TicketWalletVault",
            196,
            5,
            1.6,
            84.8,
            "TicketWalletVault_ResearchColloquium_entry_gate_hint_Evt004"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_receipt_download_005",
            "receipt_download_opensourceday",
            "PDF_RENDER_POOL_TICKETWALLETVAULT",
            "EntrepreneurCell_TicketWalletVault",
            260,
            1,
            1.75,
            79.8,
            "TicketWalletVault_OpenSourceDay_receipt_download_Evt005"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_offline_qr_cache_006",
            "offline_qr_cache_keynoteplenary",
            "TX_PESSIMISTIC_TICKETWALLETVAULT",
            "RoboticsSociety_TicketWalletVault",
            49,
            2,
            1.9,
            97.0,
            "TicketWalletVault_KeynotePlenary_offline_qr_cache_Evt006"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_transfer_peer_lock_007",
            "transfer_peer_lock_paneldebate",
            "INDEX_COVERED_TICKETWALLETVAULT",
            "DataScienceClub_TicketWalletVault",
            68,
            3,
            2.05,
            96.0,
            "TicketWalletVault_PanelDebate_transfer_peer_lock_Evt007"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_group_pass_expand_008",
            "group_pass_expand_campushackathon",
            "WS_FANOUT_SHARD_TICKETWALLETVAULT",
            "AthleticsCouncil_TicketWalletVault",
            97,
            4,
            1.0,
            92.6,
            "TicketWalletVault_CampusHackathon_group_pass_expand_Evt008"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_entry_gate_hint_009",
            "entry_gate_hint_workshoplab",
            "BATCH_ASYNC_JOB_TICKETWALLETVAULT",
            "FinTechForum_TicketWalletVault",
            156,
            5,
            1.15,
            88.8,
            "TicketWalletVault_WorkshopLab_entry_gate_hint_Evt009"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_receipt_download_010",
            "receipt_download_careerexpo",
            "SANDBOX_WEBHOOK_TICKETWALLETVAULT",
            "EntrepreneurCell_TicketWalletVault",
            220,
            1,
            1.3,
            84.8,
            "TicketWalletVault_CareerExpo_receipt_download_Evt010"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_offline_qr_cache_011",
            "offline_qr_cache_alumnisummit",
            "PDF_RENDER_POOL_TICKETWALLETVAULT",
            "RoboticsSociety_TicketWalletVault",
            284,
            2,
            1.45,
            79.8,
            "TicketWalletVault_AlumniSummit_offline_qr_cache_Evt011"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_transfer_peer_lock_012",
            "transfer_peer_lock_founderpitch",
            "TX_PESSIMISTIC_TICKETWALLETVAULT",
            "DataScienceClub_TicketWalletVault",
            73,
            3,
            1.6,
            97.0,
            "TicketWalletVault_FounderPitch_transfer_peer_lock_Evt012"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_group_pass_expand_013",
            "group_pass_expand_volunteerdrive",
            "INDEX_COVERED_TICKETWALLETVAULT",
            "AthleticsCouncil_TicketWalletVault",
            92,
            4,
            1.75,
            96.0,
            "TicketWalletVault_VolunteerDrive_group_pass_expand_Evt013"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_entry_gate_hint_014",
            "entry_gate_hint_cluborientation",
            "WS_FANOUT_SHARD_TICKETWALLETVAULT",
            "FinTechForum_TicketWalletVault",
            121,
            5,
            1.9,
            92.6,
            "TicketWalletVault_ClubOrientation_entry_gate_hint_Evt014"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_receipt_download_015",
            "receipt_download_certificationexam",
            "BATCH_ASYNC_JOB_TICKETWALLETVAULT",
            "EntrepreneurCell_TicketWalletVault",
            180,
            1,
            2.05,
            88.8,
            "TicketWalletVault_CertificationExam_receipt_download_Evt015"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_offline_qr_cache_016",
            "offline_qr_cache_techsymposium",
            "SANDBOX_WEBHOOK_TICKETWALLETVAULT",
            "RoboticsSociety_TicketWalletVault",
            244,
            2,
            1.0,
            84.8,
            "TicketWalletVault_TechSymposium_offline_qr_cache_Evt016"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_transfer_peer_lock_017",
            "transfer_peer_lock_culturalfest",
            "PDF_RENDER_POOL_TICKETWALLETVAULT",
            "DataScienceClub_TicketWalletVault",
            308,
            3,
            1.15,
            79.8,
            "TicketWalletVault_CulturalFest_transfer_peer_lock_Evt017"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_group_pass_expand_018",
            "group_pass_expand_sportsleague",
            "TX_PESSIMISTIC_TICKETWALLETVAULT",
            "AthleticsCouncil_TicketWalletVault",
            97,
            4,
            1.3,
            97.0,
            "TicketWalletVault_SportsLeague_group_pass_expand_Evt018"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_entry_gate_hint_019",
            "entry_gate_hint_researchcolloquium",
            "INDEX_COVERED_TICKETWALLETVAULT",
            "FinTechForum_TicketWalletVault",
            116,
            5,
            1.45,
            96.0,
            "TicketWalletVault_ResearchColloquium_entry_gate_hint_Evt019"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_receipt_download_020",
            "receipt_download_opensourceday",
            "WS_FANOUT_SHARD_TICKETWALLETVAULT",
            "EntrepreneurCell_TicketWalletVault",
            145,
            1,
            1.6,
            92.6,
            "TicketWalletVault_OpenSourceDay_receipt_download_Evt020"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_offline_qr_cache_021",
            "offline_qr_cache_keynoteplenary",
            "BATCH_ASYNC_JOB_TICKETWALLETVAULT",
            "RoboticsSociety_TicketWalletVault",
            120,
            2,
            1.75,
            88.8,
            "TicketWalletVault_KeynotePlenary_offline_qr_cache_Evt021"
        ));
        return entries;
    }

    private static List<TicketWalletVaultPolicyRule> loadStageBetaPolicies() {
        List<TicketWalletVaultPolicyRule> entries = new ArrayList<>(22);
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_transfer_peer_lock_022",
            "transfer_peer_lock_researchcolloquium",
            "PDF_RENDER_POOL_TICKETWALLETVAULT",
            "DesignCollective_TicketWalletVault",
            244,
            3,
            1.9,
            81.0,
            "TicketWalletVault_ResearchColloquium_transfer_peer_lock_Evt022"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_group_pass_expand_023",
            "group_pass_expand_opensourceday",
            "TX_PESSIMISTIC_TICKETWALLETVAULT",
            "CloudNativeChapter_TicketWalletVault",
            33,
            4,
            2.05,
            93.5,
            "TicketWalletVault_OpenSourceDay_group_pass_expand_Evt023"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_entry_gate_hint_024",
            "entry_gate_hint_keynoteplenary",
            "INDEX_COVERED_TICKETWALLETVAULT",
            "EngineeringGuild_TicketWalletVault",
            52,
            5,
            1.0,
            97.0,
            "TicketWalletVault_KeynotePlenary_entry_gate_hint_Evt024"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_receipt_download_025",
            "receipt_download_paneldebate",
            "WS_FANOUT_SHARD_TICKETWALLETVAULT",
            "CyberDefenseLab_TicketWalletVault",
            81,
            1,
            1.15,
            93.8,
            "TicketWalletVault_PanelDebate_receipt_download_Evt025"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_offline_qr_cache_026",
            "offline_qr_cache_campushackathon",
            "BATCH_ASYNC_JOB_TICKETWALLETVAULT",
            "DebateUnion_TicketWalletVault",
            140,
            2,
            1.3,
            90.0,
            "TicketWalletVault_CampusHackathon_offline_qr_cache_Evt026"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_transfer_peer_lock_027",
            "transfer_peer_lock_workshoplab",
            "SANDBOX_WEBHOOK_TICKETWALLETVAULT",
            "DesignCollective_TicketWalletVault",
            204,
            3,
            1.45,
            86.0,
            "TicketWalletVault_WorkshopLab_transfer_peer_lock_Evt027"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_group_pass_expand_028",
            "group_pass_expand_careerexpo",
            "PDF_RENDER_POOL_TICKETWALLETVAULT",
            "CloudNativeChapter_TicketWalletVault",
            268,
            4,
            1.6,
            81.0,
            "TicketWalletVault_CareerExpo_group_pass_expand_Evt028"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_entry_gate_hint_029",
            "entry_gate_hint_alumnisummit",
            "TX_PESSIMISTIC_TICKETWALLETVAULT",
            "EngineeringGuild_TicketWalletVault",
            57,
            5,
            1.75,
            93.5,
            "TicketWalletVault_AlumniSummit_entry_gate_hint_Evt029"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_receipt_download_030",
            "receipt_download_founderpitch",
            "INDEX_COVERED_TICKETWALLETVAULT",
            "CyberDefenseLab_TicketWalletVault",
            76,
            1,
            1.9,
            97.0,
            "TicketWalletVault_FounderPitch_receipt_download_Evt030"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_offline_qr_cache_031",
            "offline_qr_cache_volunteerdrive",
            "WS_FANOUT_SHARD_TICKETWALLETVAULT",
            "DebateUnion_TicketWalletVault",
            105,
            2,
            2.05,
            93.8,
            "TicketWalletVault_VolunteerDrive_offline_qr_cache_Evt031"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_transfer_peer_lock_032",
            "transfer_peer_lock_cluborientation",
            "BATCH_ASYNC_JOB_TICKETWALLETVAULT",
            "DesignCollective_TicketWalletVault",
            164,
            3,
            1.0,
            90.0,
            "TicketWalletVault_ClubOrientation_transfer_peer_lock_Evt032"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_group_pass_expand_033",
            "group_pass_expand_certificationexam",
            "SANDBOX_WEBHOOK_TICKETWALLETVAULT",
            "CloudNativeChapter_TicketWalletVault",
            228,
            4,
            1.15,
            86.0,
            "TicketWalletVault_CertificationExam_group_pass_expand_Evt033"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_entry_gate_hint_034",
            "entry_gate_hint_techsymposium",
            "PDF_RENDER_POOL_TICKETWALLETVAULT",
            "EngineeringGuild_TicketWalletVault",
            292,
            5,
            1.3,
            81.0,
            "TicketWalletVault_TechSymposium_entry_gate_hint_Evt034"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_receipt_download_035",
            "receipt_download_culturalfest",
            "TX_PESSIMISTIC_TICKETWALLETVAULT",
            "CyberDefenseLab_TicketWalletVault",
            81,
            1,
            1.45,
            93.5,
            "TicketWalletVault_CulturalFest_receipt_download_Evt035"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_offline_qr_cache_036",
            "offline_qr_cache_sportsleague",
            "INDEX_COVERED_TICKETWALLETVAULT",
            "DebateUnion_TicketWalletVault",
            100,
            2,
            1.6,
            97.0,
            "TicketWalletVault_SportsLeague_offline_qr_cache_Evt036"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_transfer_peer_lock_037",
            "transfer_peer_lock_researchcolloquium",
            "WS_FANOUT_SHARD_TICKETWALLETVAULT",
            "DesignCollective_TicketWalletVault",
            129,
            3,
            1.75,
            93.8,
            "TicketWalletVault_ResearchColloquium_transfer_peer_lock_Evt037"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_group_pass_expand_038",
            "group_pass_expand_opensourceday",
            "BATCH_ASYNC_JOB_TICKETWALLETVAULT",
            "CloudNativeChapter_TicketWalletVault",
            188,
            4,
            1.9,
            90.0,
            "TicketWalletVault_OpenSourceDay_group_pass_expand_Evt038"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_entry_gate_hint_039",
            "entry_gate_hint_keynoteplenary",
            "SANDBOX_WEBHOOK_TICKETWALLETVAULT",
            "EngineeringGuild_TicketWalletVault",
            252,
            5,
            2.05,
            86.0,
            "TicketWalletVault_KeynotePlenary_entry_gate_hint_Evt039"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_receipt_download_040",
            "receipt_download_paneldebate",
            "PDF_RENDER_POOL_TICKETWALLETVAULT",
            "CyberDefenseLab_TicketWalletVault",
            316,
            1,
            1.0,
            81.0,
            "TicketWalletVault_PanelDebate_receipt_download_Evt040"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_offline_qr_cache_041",
            "offline_qr_cache_campushackathon",
            "TX_PESSIMISTIC_TICKETWALLETVAULT",
            "DebateUnion_TicketWalletVault",
            105,
            2,
            1.15,
            93.5,
            "TicketWalletVault_CampusHackathon_offline_qr_cache_Evt041"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_transfer_peer_lock_042",
            "transfer_peer_lock_workshoplab",
            "INDEX_COVERED_TICKETWALLETVAULT",
            "DesignCollective_TicketWalletVault",
            40,
            3,
            1.3,
            97.0,
            "TicketWalletVault_WorkshopLab_transfer_peer_lock_Evt042"
        ));
        return entries;
    }

    private static List<TicketWalletVaultPolicyRule> loadStageGammaPolicies() {
        List<TicketWalletVaultPolicyRule> entries = new ArrayList<>(22);
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_group_pass_expand_043",
            "group_pass_expand_paneldebate",
            "BATCH_ASYNC_JOB_TICKETWALLETVAULT",
            "FinTechForum_TicketWalletVault",
            124,
            4,
            1.45,
            91.2,
            "TicketWalletVault_PanelDebate_group_pass_expand_Evt043"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_entry_gate_hint_044",
            "entry_gate_hint_campushackathon",
            "SANDBOX_WEBHOOK_TICKETWALLETVAULT",
            "EntrepreneurCell_TicketWalletVault",
            188,
            5,
            1.6,
            87.2,
            "TicketWalletVault_CampusHackathon_entry_gate_hint_Evt044"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_receipt_download_045",
            "receipt_download_workshoplab",
            "PDF_RENDER_POOL_TICKETWALLETVAULT",
            "RoboticsSociety_TicketWalletVault",
            252,
            1,
            1.75,
            82.2,
            "TicketWalletVault_WorkshopLab_receipt_download_Evt045"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_offline_qr_cache_046",
            "offline_qr_cache_careerexpo",
            "TX_PESSIMISTIC_TICKETWALLETVAULT",
            "DataScienceClub_TicketWalletVault",
            41,
            2,
            1.9,
            94.7,
            "TicketWalletVault_CareerExpo_offline_qr_cache_Evt046"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_transfer_peer_lock_047",
            "transfer_peer_lock_alumnisummit",
            "INDEX_COVERED_TICKETWALLETVAULT",
            "AthleticsCouncil_TicketWalletVault",
            60,
            3,
            2.05,
            91.2,
            "TicketWalletVault_AlumniSummit_transfer_peer_lock_Evt047"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_group_pass_expand_048",
            "group_pass_expand_founderpitch",
            "WS_FANOUT_SHARD_TICKETWALLETVAULT",
            "FinTechForum_TicketWalletVault",
            89,
            4,
            1.0,
            95.0,
            "TicketWalletVault_FounderPitch_group_pass_expand_Evt048"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_entry_gate_hint_049",
            "entry_gate_hint_volunteerdrive",
            "BATCH_ASYNC_JOB_TICKETWALLETVAULT",
            "EntrepreneurCell_TicketWalletVault",
            148,
            5,
            1.15,
            91.2,
            "TicketWalletVault_VolunteerDrive_entry_gate_hint_Evt049"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_receipt_download_050",
            "receipt_download_cluborientation",
            "SANDBOX_WEBHOOK_TICKETWALLETVAULT",
            "RoboticsSociety_TicketWalletVault",
            212,
            1,
            1.3,
            87.2,
            "TicketWalletVault_ClubOrientation_receipt_download_Evt050"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_offline_qr_cache_051",
            "offline_qr_cache_certificationexam",
            "PDF_RENDER_POOL_TICKETWALLETVAULT",
            "DataScienceClub_TicketWalletVault",
            276,
            2,
            1.45,
            82.2,
            "TicketWalletVault_CertificationExam_offline_qr_cache_Evt051"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_transfer_peer_lock_052",
            "transfer_peer_lock_techsymposium",
            "TX_PESSIMISTIC_TICKETWALLETVAULT",
            "AthleticsCouncil_TicketWalletVault",
            65,
            3,
            1.6,
            94.7,
            "TicketWalletVault_TechSymposium_transfer_peer_lock_Evt052"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_group_pass_expand_053",
            "group_pass_expand_culturalfest",
            "INDEX_COVERED_TICKETWALLETVAULT",
            "FinTechForum_TicketWalletVault",
            84,
            4,
            1.75,
            91.2,
            "TicketWalletVault_CulturalFest_group_pass_expand_Evt053"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_entry_gate_hint_054",
            "entry_gate_hint_sportsleague",
            "WS_FANOUT_SHARD_TICKETWALLETVAULT",
            "EntrepreneurCell_TicketWalletVault",
            113,
            5,
            1.9,
            95.0,
            "TicketWalletVault_SportsLeague_entry_gate_hint_Evt054"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_receipt_download_055",
            "receipt_download_researchcolloquium",
            "BATCH_ASYNC_JOB_TICKETWALLETVAULT",
            "RoboticsSociety_TicketWalletVault",
            172,
            1,
            2.05,
            91.2,
            "TicketWalletVault_ResearchColloquium_receipt_download_Evt055"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_offline_qr_cache_056",
            "offline_qr_cache_opensourceday",
            "SANDBOX_WEBHOOK_TICKETWALLETVAULT",
            "DataScienceClub_TicketWalletVault",
            236,
            2,
            1.0,
            87.2,
            "TicketWalletVault_OpenSourceDay_offline_qr_cache_Evt056"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_transfer_peer_lock_057",
            "transfer_peer_lock_keynoteplenary",
            "PDF_RENDER_POOL_TICKETWALLETVAULT",
            "AthleticsCouncil_TicketWalletVault",
            300,
            3,
            1.15,
            82.2,
            "TicketWalletVault_KeynotePlenary_transfer_peer_lock_Evt057"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_group_pass_expand_058",
            "group_pass_expand_paneldebate",
            "TX_PESSIMISTIC_TICKETWALLETVAULT",
            "FinTechForum_TicketWalletVault",
            89,
            4,
            1.3,
            94.7,
            "TicketWalletVault_PanelDebate_group_pass_expand_Evt058"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_entry_gate_hint_059",
            "entry_gate_hint_campushackathon",
            "INDEX_COVERED_TICKETWALLETVAULT",
            "EntrepreneurCell_TicketWalletVault",
            108,
            5,
            1.45,
            91.2,
            "TicketWalletVault_CampusHackathon_entry_gate_hint_Evt059"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_receipt_download_060",
            "receipt_download_workshoplab",
            "WS_FANOUT_SHARD_TICKETWALLETVAULT",
            "RoboticsSociety_TicketWalletVault",
            137,
            1,
            1.6,
            95.0,
            "TicketWalletVault_WorkshopLab_receipt_download_Evt060"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_offline_qr_cache_061",
            "offline_qr_cache_careerexpo",
            "BATCH_ASYNC_JOB_TICKETWALLETVAULT",
            "DataScienceClub_TicketWalletVault",
            196,
            2,
            1.75,
            91.2,
            "TicketWalletVault_CareerExpo_offline_qr_cache_Evt061"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_transfer_peer_lock_062",
            "transfer_peer_lock_alumnisummit",
            "SANDBOX_WEBHOOK_TICKETWALLETVAULT",
            "AthleticsCouncil_TicketWalletVault",
            260,
            3,
            1.9,
            87.2,
            "TicketWalletVault_AlumniSummit_transfer_peer_lock_Evt062"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_group_pass_expand_063",
            "group_pass_expand_founderpitch",
            "PDF_RENDER_POOL_TICKETWALLETVAULT",
            "FinTechForum_TicketWalletVault",
            240,
            4,
            2.05,
            82.2,
            "TicketWalletVault_FounderPitch_group_pass_expand_Evt063"
        ));
        return entries;
    }

    private static List<TicketWalletVaultPolicyRule> loadStageDeltaPolicies() {
        List<TicketWalletVaultPolicyRule> entries = new ArrayList<>(22);
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_entry_gate_hint_064",
            "entry_gate_hint_careerexpo",
            "INDEX_COVERED_TICKETWALLETVAULT",
            "CyberDefenseLab_TicketWalletVault",
            44,
            5,
            1.0,
            92.4,
            "TicketWalletVault_CareerExpo_entry_gate_hint_Evt064"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_receipt_download_065",
            "receipt_download_alumnisummit",
            "WS_FANOUT_SHARD_TICKETWALLETVAULT",
            "DebateUnion_TicketWalletVault",
            73,
            1,
            1.15,
            89.0,
            "TicketWalletVault_AlumniSummit_receipt_download_Evt065"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_offline_qr_cache_066",
            "offline_qr_cache_founderpitch",
            "BATCH_ASYNC_JOB_TICKETWALLETVAULT",
            "DesignCollective_TicketWalletVault",
            132,
            2,
            1.3,
            92.4,
            "TicketWalletVault_FounderPitch_offline_qr_cache_Evt066"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_transfer_peer_lock_067",
            "transfer_peer_lock_volunteerdrive",
            "SANDBOX_WEBHOOK_TICKETWALLETVAULT",
            "CloudNativeChapter_TicketWalletVault",
            196,
            3,
            1.45,
            88.4,
            "TicketWalletVault_VolunteerDrive_transfer_peer_lock_Evt067"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_group_pass_expand_068",
            "group_pass_expand_cluborientation",
            "PDF_RENDER_POOL_TICKETWALLETVAULT",
            "EngineeringGuild_TicketWalletVault",
            260,
            4,
            1.6,
            83.4,
            "TicketWalletVault_ClubOrientation_group_pass_expand_Evt068"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_entry_gate_hint_069",
            "entry_gate_hint_certificationexam",
            "TX_PESSIMISTIC_TICKETWALLETVAULT",
            "CyberDefenseLab_TicketWalletVault",
            49,
            5,
            1.75,
            95.9,
            "TicketWalletVault_CertificationExam_entry_gate_hint_Evt069"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_receipt_download_070",
            "receipt_download_techsymposium",
            "INDEX_COVERED_TICKETWALLETVAULT",
            "DebateUnion_TicketWalletVault",
            68,
            1,
            1.9,
            92.4,
            "TicketWalletVault_TechSymposium_receipt_download_Evt070"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_offline_qr_cache_071",
            "offline_qr_cache_culturalfest",
            "WS_FANOUT_SHARD_TICKETWALLETVAULT",
            "DesignCollective_TicketWalletVault",
            97,
            2,
            2.05,
            89.0,
            "TicketWalletVault_CulturalFest_offline_qr_cache_Evt071"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_transfer_peer_lock_072",
            "transfer_peer_lock_sportsleague",
            "BATCH_ASYNC_JOB_TICKETWALLETVAULT",
            "CloudNativeChapter_TicketWalletVault",
            156,
            3,
            1.0,
            92.4,
            "TicketWalletVault_SportsLeague_transfer_peer_lock_Evt072"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_group_pass_expand_073",
            "group_pass_expand_researchcolloquium",
            "SANDBOX_WEBHOOK_TICKETWALLETVAULT",
            "EngineeringGuild_TicketWalletVault",
            220,
            4,
            1.15,
            88.4,
            "TicketWalletVault_ResearchColloquium_group_pass_expand_Evt073"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_entry_gate_hint_074",
            "entry_gate_hint_opensourceday",
            "PDF_RENDER_POOL_TICKETWALLETVAULT",
            "CyberDefenseLab_TicketWalletVault",
            284,
            5,
            1.3,
            83.4,
            "TicketWalletVault_OpenSourceDay_entry_gate_hint_Evt074"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_receipt_download_075",
            "receipt_download_keynoteplenary",
            "TX_PESSIMISTIC_TICKETWALLETVAULT",
            "DebateUnion_TicketWalletVault",
            73,
            1,
            1.45,
            95.9,
            "TicketWalletVault_KeynotePlenary_receipt_download_Evt075"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_offline_qr_cache_076",
            "offline_qr_cache_paneldebate",
            "INDEX_COVERED_TICKETWALLETVAULT",
            "DesignCollective_TicketWalletVault",
            92,
            2,
            1.6,
            92.4,
            "TicketWalletVault_PanelDebate_offline_qr_cache_Evt076"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_transfer_peer_lock_077",
            "transfer_peer_lock_campushackathon",
            "WS_FANOUT_SHARD_TICKETWALLETVAULT",
            "CloudNativeChapter_TicketWalletVault",
            121,
            3,
            1.75,
            89.0,
            "TicketWalletVault_CampusHackathon_transfer_peer_lock_Evt077"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_group_pass_expand_078",
            "group_pass_expand_workshoplab",
            "BATCH_ASYNC_JOB_TICKETWALLETVAULT",
            "EngineeringGuild_TicketWalletVault",
            180,
            4,
            1.9,
            92.4,
            "TicketWalletVault_WorkshopLab_group_pass_expand_Evt078"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_entry_gate_hint_079",
            "entry_gate_hint_careerexpo",
            "SANDBOX_WEBHOOK_TICKETWALLETVAULT",
            "CyberDefenseLab_TicketWalletVault",
            244,
            5,
            2.05,
            88.4,
            "TicketWalletVault_CareerExpo_entry_gate_hint_Evt079"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_receipt_download_080",
            "receipt_download_alumnisummit",
            "PDF_RENDER_POOL_TICKETWALLETVAULT",
            "DebateUnion_TicketWalletVault",
            308,
            1,
            1.0,
            83.4,
            "TicketWalletVault_AlumniSummit_receipt_download_Evt080"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_offline_qr_cache_081",
            "offline_qr_cache_founderpitch",
            "TX_PESSIMISTIC_TICKETWALLETVAULT",
            "DesignCollective_TicketWalletVault",
            97,
            2,
            1.15,
            95.9,
            "TicketWalletVault_FounderPitch_offline_qr_cache_Evt081"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_transfer_peer_lock_082",
            "transfer_peer_lock_volunteerdrive",
            "INDEX_COVERED_TICKETWALLETVAULT",
            "CloudNativeChapter_TicketWalletVault",
            116,
            3,
            1.3,
            92.4,
            "TicketWalletVault_VolunteerDrive_transfer_peer_lock_Evt082"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_group_pass_expand_083",
            "group_pass_expand_cluborientation",
            "WS_FANOUT_SHARD_TICKETWALLETVAULT",
            "EngineeringGuild_TicketWalletVault",
            145,
            4,
            1.45,
            89.0,
            "TicketWalletVault_ClubOrientation_group_pass_expand_Evt083"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_entry_gate_hint_084",
            "entry_gate_hint_certificationexam",
            "BATCH_ASYNC_JOB_TICKETWALLETVAULT",
            "CyberDefenseLab_TicketWalletVault",
            120,
            5,
            1.6,
            92.4,
            "TicketWalletVault_CertificationExam_entry_gate_hint_Evt084"
        ));
        return entries;
    }

    private static List<TicketWalletVaultPolicyRule> loadStageEpsilonPolicies() {
        List<TicketWalletVaultPolicyRule> entries = new ArrayList<>(22);
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_receipt_download_085",
            "receipt_download_volunteerdrive",
            "PDF_RENDER_POOL_TICKETWALLETVAULT",
            "DataScienceClub_TicketWalletVault",
            244,
            1,
            1.75,
            84.6,
            "TicketWalletVault_VolunteerDrive_receipt_download_Evt085"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_offline_qr_cache_086",
            "offline_qr_cache_cluborientation",
            "TX_PESSIMISTIC_TICKETWALLETVAULT",
            "AthleticsCouncil_TicketWalletVault",
            33,
            2,
            1.9,
            97.0,
            "TicketWalletVault_ClubOrientation_offline_qr_cache_Evt086"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_transfer_peer_lock_087",
            "transfer_peer_lock_certificationexam",
            "INDEX_COVERED_TICKETWALLETVAULT",
            "FinTechForum_TicketWalletVault",
            52,
            3,
            2.05,
            93.6,
            "TicketWalletVault_CertificationExam_transfer_peer_lock_Evt087"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_group_pass_expand_088",
            "group_pass_expand_techsymposium",
            "WS_FANOUT_SHARD_TICKETWALLETVAULT",
            "EntrepreneurCell_TicketWalletVault",
            81,
            4,
            1.0,
            90.2,
            "TicketWalletVault_TechSymposium_group_pass_expand_Evt088"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_entry_gate_hint_089",
            "entry_gate_hint_culturalfest",
            "BATCH_ASYNC_JOB_TICKETWALLETVAULT",
            "RoboticsSociety_TicketWalletVault",
            140,
            5,
            1.15,
            86.4,
            "TicketWalletVault_CulturalFest_entry_gate_hint_Evt089"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_receipt_download_090",
            "receipt_download_sportsleague",
            "SANDBOX_WEBHOOK_TICKETWALLETVAULT",
            "DataScienceClub_TicketWalletVault",
            204,
            1,
            1.3,
            89.6,
            "TicketWalletVault_SportsLeague_receipt_download_Evt090"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_offline_qr_cache_091",
            "offline_qr_cache_researchcolloquium",
            "PDF_RENDER_POOL_TICKETWALLETVAULT",
            "AthleticsCouncil_TicketWalletVault",
            268,
            2,
            1.45,
            84.6,
            "TicketWalletVault_ResearchColloquium_offline_qr_cache_Evt091"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_transfer_peer_lock_092",
            "transfer_peer_lock_opensourceday",
            "TX_PESSIMISTIC_TICKETWALLETVAULT",
            "FinTechForum_TicketWalletVault",
            57,
            3,
            1.6,
            97.0,
            "TicketWalletVault_OpenSourceDay_transfer_peer_lock_Evt092"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_group_pass_expand_093",
            "group_pass_expand_keynoteplenary",
            "INDEX_COVERED_TICKETWALLETVAULT",
            "EntrepreneurCell_TicketWalletVault",
            76,
            4,
            1.75,
            93.6,
            "TicketWalletVault_KeynotePlenary_group_pass_expand_Evt093"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_entry_gate_hint_094",
            "entry_gate_hint_paneldebate",
            "WS_FANOUT_SHARD_TICKETWALLETVAULT",
            "RoboticsSociety_TicketWalletVault",
            105,
            5,
            1.9,
            90.2,
            "TicketWalletVault_PanelDebate_entry_gate_hint_Evt094"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_receipt_download_095",
            "receipt_download_campushackathon",
            "BATCH_ASYNC_JOB_TICKETWALLETVAULT",
            "DataScienceClub_TicketWalletVault",
            164,
            1,
            2.05,
            86.4,
            "TicketWalletVault_CampusHackathon_receipt_download_Evt095"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_offline_qr_cache_096",
            "offline_qr_cache_workshoplab",
            "SANDBOX_WEBHOOK_TICKETWALLETVAULT",
            "AthleticsCouncil_TicketWalletVault",
            228,
            2,
            1.0,
            89.6,
            "TicketWalletVault_WorkshopLab_offline_qr_cache_Evt096"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_transfer_peer_lock_097",
            "transfer_peer_lock_careerexpo",
            "PDF_RENDER_POOL_TICKETWALLETVAULT",
            "FinTechForum_TicketWalletVault",
            292,
            3,
            1.15,
            84.6,
            "TicketWalletVault_CareerExpo_transfer_peer_lock_Evt097"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_group_pass_expand_098",
            "group_pass_expand_alumnisummit",
            "TX_PESSIMISTIC_TICKETWALLETVAULT",
            "EntrepreneurCell_TicketWalletVault",
            81,
            4,
            1.3,
            97.0,
            "TicketWalletVault_AlumniSummit_group_pass_expand_Evt098"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_entry_gate_hint_099",
            "entry_gate_hint_founderpitch",
            "INDEX_COVERED_TICKETWALLETVAULT",
            "RoboticsSociety_TicketWalletVault",
            100,
            5,
            1.45,
            93.6,
            "TicketWalletVault_FounderPitch_entry_gate_hint_Evt099"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_receipt_download_100",
            "receipt_download_volunteerdrive",
            "WS_FANOUT_SHARD_TICKETWALLETVAULT",
            "DataScienceClub_TicketWalletVault",
            129,
            1,
            1.6,
            90.2,
            "TicketWalletVault_VolunteerDrive_receipt_download_Evt100"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_offline_qr_cache_101",
            "offline_qr_cache_cluborientation",
            "BATCH_ASYNC_JOB_TICKETWALLETVAULT",
            "AthleticsCouncil_TicketWalletVault",
            188,
            2,
            1.75,
            86.4,
            "TicketWalletVault_ClubOrientation_offline_qr_cache_Evt101"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_transfer_peer_lock_102",
            "transfer_peer_lock_certificationexam",
            "SANDBOX_WEBHOOK_TICKETWALLETVAULT",
            "FinTechForum_TicketWalletVault",
            252,
            3,
            1.9,
            89.6,
            "TicketWalletVault_CertificationExam_transfer_peer_lock_Evt102"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_group_pass_expand_103",
            "group_pass_expand_techsymposium",
            "PDF_RENDER_POOL_TICKETWALLETVAULT",
            "EntrepreneurCell_TicketWalletVault",
            316,
            4,
            2.05,
            84.6,
            "TicketWalletVault_TechSymposium_group_pass_expand_Evt103"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_entry_gate_hint_104",
            "entry_gate_hint_culturalfest",
            "TX_PESSIMISTIC_TICKETWALLETVAULT",
            "RoboticsSociety_TicketWalletVault",
            105,
            5,
            1.0,
            97.0,
            "TicketWalletVault_CulturalFest_entry_gate_hint_Evt104"
        ));
        entries.add(new TicketWalletVaultPolicyRule(
            "es_ticket_wallet_vault_receipt_download_105",
            "receipt_download_sportsleague",
            "INDEX_COVERED_TICKETWALLETVAULT",
            "DataScienceClub_TicketWalletVault",
            40,
            1,
            1.15,
            93.6,
            "TicketWalletVault_SportsLeague_receipt_download_Evt105"
        ));
        return entries;
    }

    public double computeTicketWalletVaultOfflineQrCacheSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for TicketWalletVault.offline_qr_cache");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeTicketWalletVaultTransferPeerLockSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for TicketWalletVault.transfer_peer_lock");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeTicketWalletVaultGroupPassExpandSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for TicketWalletVault.group_pass_expand");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeTicketWalletVaultEntryGateHintSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for TicketWalletVault.entry_gate_hint");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeTicketWalletVaultReceiptDownloadSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for TicketWalletVault.receipt_download");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
