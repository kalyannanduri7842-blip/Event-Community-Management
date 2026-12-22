package com.eventsphere.domain.platformsecurity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class UploadMagicBytesDomainService {

    public record UploadMagicBytesPolicyRule(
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

    public record UploadMagicBytesAuditOutcome(
        int rulesChecked,
        double compositeComplianceScore,
        boolean operationalCleared,
        List<UploadMagicBytesPolicyRule> violations
    ) {}

    private final Map<String, UploadMagicBytesPolicyRule> policyCatalog = new LinkedHashMap<>();

    public UploadMagicBytesDomainService() {
        for (var r : loadStageAlphaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageBetaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageGammaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageDeltaPolicies()) { policyCatalog.put(r.ruleCode(), r); }
        for (var r : loadStageEpsilonPolicies()) { policyCatalog.put(r.ruleCode(), r); }
    }

    public List<UploadMagicBytesPolicyRule> listPolicies() {
        return Collections.unmodifiableList(new ArrayList<>(policyCatalog.values()));
    }

    public UploadMagicBytesAuditOutcome auditOperationalReadiness(Map<String, Double> observedValues) {
        double weightedSum = 0.0;
        double weightTotal = 0.0;
        List<UploadMagicBytesPolicyRule> breached = new ArrayList<>();
        for (var rule : policyCatalog.values()) {
            double measured = observedValues.getOrDefault(rule.ruleCode(), 0.0);
            weightedSum += measured * rule.policyWeight();
            weightTotal += rule.policyWeight();
            if (measured < rule.complianceFloorPct()) {
                breached.add(rule);
            }
        }
        double score = weightTotal <= 0.0 ? 0.0 : Math.round((weightedSum / weightTotal) * 100.0) / 100.0;
        return new UploadMagicBytesAuditOutcome(policyCatalog.size(), score, breached.isEmpty() && score >= 82.0, breached);
    }

    private static List<UploadMagicBytesPolicyRule> loadStageAlphaPolicies() {
        List<UploadMagicBytesPolicyRule> entries = new ArrayList<>(22);
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_png_jpeg_header_001",
            "png_jpeg_header_techsymposium",
            "INDEX_COVERED_UPLOADMAGICBYTES",
            "RoboticsSociety_UploadMagicBytes",
            44,
            2,
            1.15,
            96.0,
            "UploadMagicBytes_TechSymposium_png_jpeg_header_Evt001"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_exif_strip_pii_002",
            "exif_strip_pii_culturalfest",
            "WS_FANOUT_SHARD_UPLOADMAGICBYTES",
            "DataScienceClub_UploadMagicBytes",
            73,
            3,
            1.3,
            92.6,
            "UploadMagicBytes_CulturalFest_exif_strip_pii_Evt002"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_max_5mb_guard_003",
            "max_5mb_guard_sportsleague",
            "BATCH_ASYNC_JOB_UPLOADMAGICBYTES",
            "AthleticsCouncil_UploadMagicBytes",
            132,
            4,
            1.45,
            88.8,
            "UploadMagicBytes_SportsLeague_max_5mb_guard_Evt003"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_filename_uuid_san_004",
            "filename_uuid_san_researchcolloquium",
            "SANDBOX_WEBHOOK_UPLOADMAGICBYTES",
            "FinTechForum_UploadMagicBytes",
            196,
            5,
            1.6,
            84.8,
            "UploadMagicBytes_ResearchColloquium_filename_uuid_san_Evt004"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_svg_script_block_005",
            "svg_script_block_opensourceday",
            "PDF_RENDER_POOL_UPLOADMAGICBYTES",
            "EntrepreneurCell_UploadMagicBytes",
            260,
            1,
            1.75,
            79.8,
            "UploadMagicBytes_OpenSourceDay_svg_script_block_Evt005"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_png_jpeg_header_006",
            "png_jpeg_header_keynoteplenary",
            "TX_PESSIMISTIC_UPLOADMAGICBYTES",
            "RoboticsSociety_UploadMagicBytes",
            49,
            2,
            1.9,
            97.0,
            "UploadMagicBytes_KeynotePlenary_png_jpeg_header_Evt006"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_exif_strip_pii_007",
            "exif_strip_pii_paneldebate",
            "INDEX_COVERED_UPLOADMAGICBYTES",
            "DataScienceClub_UploadMagicBytes",
            68,
            3,
            2.05,
            96.0,
            "UploadMagicBytes_PanelDebate_exif_strip_pii_Evt007"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_max_5mb_guard_008",
            "max_5mb_guard_campushackathon",
            "WS_FANOUT_SHARD_UPLOADMAGICBYTES",
            "AthleticsCouncil_UploadMagicBytes",
            97,
            4,
            1.0,
            92.6,
            "UploadMagicBytes_CampusHackathon_max_5mb_guard_Evt008"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_filename_uuid_san_009",
            "filename_uuid_san_workshoplab",
            "BATCH_ASYNC_JOB_UPLOADMAGICBYTES",
            "FinTechForum_UploadMagicBytes",
            156,
            5,
            1.15,
            88.8,
            "UploadMagicBytes_WorkshopLab_filename_uuid_san_Evt009"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_svg_script_block_010",
            "svg_script_block_careerexpo",
            "SANDBOX_WEBHOOK_UPLOADMAGICBYTES",
            "EntrepreneurCell_UploadMagicBytes",
            220,
            1,
            1.3,
            84.8,
            "UploadMagicBytes_CareerExpo_svg_script_block_Evt010"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_png_jpeg_header_011",
            "png_jpeg_header_alumnisummit",
            "PDF_RENDER_POOL_UPLOADMAGICBYTES",
            "RoboticsSociety_UploadMagicBytes",
            284,
            2,
            1.45,
            79.8,
            "UploadMagicBytes_AlumniSummit_png_jpeg_header_Evt011"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_exif_strip_pii_012",
            "exif_strip_pii_founderpitch",
            "TX_PESSIMISTIC_UPLOADMAGICBYTES",
            "DataScienceClub_UploadMagicBytes",
            73,
            3,
            1.6,
            97.0,
            "UploadMagicBytes_FounderPitch_exif_strip_pii_Evt012"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_max_5mb_guard_013",
            "max_5mb_guard_volunteerdrive",
            "INDEX_COVERED_UPLOADMAGICBYTES",
            "AthleticsCouncil_UploadMagicBytes",
            92,
            4,
            1.75,
            96.0,
            "UploadMagicBytes_VolunteerDrive_max_5mb_guard_Evt013"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_filename_uuid_san_014",
            "filename_uuid_san_cluborientation",
            "WS_FANOUT_SHARD_UPLOADMAGICBYTES",
            "FinTechForum_UploadMagicBytes",
            121,
            5,
            1.9,
            92.6,
            "UploadMagicBytes_ClubOrientation_filename_uuid_san_Evt014"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_svg_script_block_015",
            "svg_script_block_certificationexam",
            "BATCH_ASYNC_JOB_UPLOADMAGICBYTES",
            "EntrepreneurCell_UploadMagicBytes",
            180,
            1,
            2.05,
            88.8,
            "UploadMagicBytes_CertificationExam_svg_script_block_Evt015"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_png_jpeg_header_016",
            "png_jpeg_header_techsymposium",
            "SANDBOX_WEBHOOK_UPLOADMAGICBYTES",
            "RoboticsSociety_UploadMagicBytes",
            244,
            2,
            1.0,
            84.8,
            "UploadMagicBytes_TechSymposium_png_jpeg_header_Evt016"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_exif_strip_pii_017",
            "exif_strip_pii_culturalfest",
            "PDF_RENDER_POOL_UPLOADMAGICBYTES",
            "DataScienceClub_UploadMagicBytes",
            308,
            3,
            1.15,
            79.8,
            "UploadMagicBytes_CulturalFest_exif_strip_pii_Evt017"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_max_5mb_guard_018",
            "max_5mb_guard_sportsleague",
            "TX_PESSIMISTIC_UPLOADMAGICBYTES",
            "AthleticsCouncil_UploadMagicBytes",
            97,
            4,
            1.3,
            97.0,
            "UploadMagicBytes_SportsLeague_max_5mb_guard_Evt018"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_filename_uuid_san_019",
            "filename_uuid_san_researchcolloquium",
            "INDEX_COVERED_UPLOADMAGICBYTES",
            "FinTechForum_UploadMagicBytes",
            116,
            5,
            1.45,
            96.0,
            "UploadMagicBytes_ResearchColloquium_filename_uuid_san_Evt019"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_svg_script_block_020",
            "svg_script_block_opensourceday",
            "WS_FANOUT_SHARD_UPLOADMAGICBYTES",
            "EntrepreneurCell_UploadMagicBytes",
            145,
            1,
            1.6,
            92.6,
            "UploadMagicBytes_OpenSourceDay_svg_script_block_Evt020"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_png_jpeg_header_021",
            "png_jpeg_header_keynoteplenary",
            "BATCH_ASYNC_JOB_UPLOADMAGICBYTES",
            "RoboticsSociety_UploadMagicBytes",
            120,
            2,
            1.75,
            88.8,
            "UploadMagicBytes_KeynotePlenary_png_jpeg_header_Evt021"
        ));
        return entries;
    }

    private static List<UploadMagicBytesPolicyRule> loadStageBetaPolicies() {
        List<UploadMagicBytesPolicyRule> entries = new ArrayList<>(22);
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_exif_strip_pii_022",
            "exif_strip_pii_researchcolloquium",
            "PDF_RENDER_POOL_UPLOADMAGICBYTES",
            "DesignCollective_UploadMagicBytes",
            244,
            3,
            1.9,
            81.0,
            "UploadMagicBytes_ResearchColloquium_exif_strip_pii_Evt022"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_max_5mb_guard_023",
            "max_5mb_guard_opensourceday",
            "TX_PESSIMISTIC_UPLOADMAGICBYTES",
            "CloudNativeChapter_UploadMagicBytes",
            33,
            4,
            2.05,
            93.5,
            "UploadMagicBytes_OpenSourceDay_max_5mb_guard_Evt023"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_filename_uuid_san_024",
            "filename_uuid_san_keynoteplenary",
            "INDEX_COVERED_UPLOADMAGICBYTES",
            "EngineeringGuild_UploadMagicBytes",
            52,
            5,
            1.0,
            97.0,
            "UploadMagicBytes_KeynotePlenary_filename_uuid_san_Evt024"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_svg_script_block_025",
            "svg_script_block_paneldebate",
            "WS_FANOUT_SHARD_UPLOADMAGICBYTES",
            "CyberDefenseLab_UploadMagicBytes",
            81,
            1,
            1.15,
            93.8,
            "UploadMagicBytes_PanelDebate_svg_script_block_Evt025"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_png_jpeg_header_026",
            "png_jpeg_header_campushackathon",
            "BATCH_ASYNC_JOB_UPLOADMAGICBYTES",
            "DebateUnion_UploadMagicBytes",
            140,
            2,
            1.3,
            90.0,
            "UploadMagicBytes_CampusHackathon_png_jpeg_header_Evt026"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_exif_strip_pii_027",
            "exif_strip_pii_workshoplab",
            "SANDBOX_WEBHOOK_UPLOADMAGICBYTES",
            "DesignCollective_UploadMagicBytes",
            204,
            3,
            1.45,
            86.0,
            "UploadMagicBytes_WorkshopLab_exif_strip_pii_Evt027"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_max_5mb_guard_028",
            "max_5mb_guard_careerexpo",
            "PDF_RENDER_POOL_UPLOADMAGICBYTES",
            "CloudNativeChapter_UploadMagicBytes",
            268,
            4,
            1.6,
            81.0,
            "UploadMagicBytes_CareerExpo_max_5mb_guard_Evt028"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_filename_uuid_san_029",
            "filename_uuid_san_alumnisummit",
            "TX_PESSIMISTIC_UPLOADMAGICBYTES",
            "EngineeringGuild_UploadMagicBytes",
            57,
            5,
            1.75,
            93.5,
            "UploadMagicBytes_AlumniSummit_filename_uuid_san_Evt029"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_svg_script_block_030",
            "svg_script_block_founderpitch",
            "INDEX_COVERED_UPLOADMAGICBYTES",
            "CyberDefenseLab_UploadMagicBytes",
            76,
            1,
            1.9,
            97.0,
            "UploadMagicBytes_FounderPitch_svg_script_block_Evt030"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_png_jpeg_header_031",
            "png_jpeg_header_volunteerdrive",
            "WS_FANOUT_SHARD_UPLOADMAGICBYTES",
            "DebateUnion_UploadMagicBytes",
            105,
            2,
            2.05,
            93.8,
            "UploadMagicBytes_VolunteerDrive_png_jpeg_header_Evt031"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_exif_strip_pii_032",
            "exif_strip_pii_cluborientation",
            "BATCH_ASYNC_JOB_UPLOADMAGICBYTES",
            "DesignCollective_UploadMagicBytes",
            164,
            3,
            1.0,
            90.0,
            "UploadMagicBytes_ClubOrientation_exif_strip_pii_Evt032"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_max_5mb_guard_033",
            "max_5mb_guard_certificationexam",
            "SANDBOX_WEBHOOK_UPLOADMAGICBYTES",
            "CloudNativeChapter_UploadMagicBytes",
            228,
            4,
            1.15,
            86.0,
            "UploadMagicBytes_CertificationExam_max_5mb_guard_Evt033"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_filename_uuid_san_034",
            "filename_uuid_san_techsymposium",
            "PDF_RENDER_POOL_UPLOADMAGICBYTES",
            "EngineeringGuild_UploadMagicBytes",
            292,
            5,
            1.3,
            81.0,
            "UploadMagicBytes_TechSymposium_filename_uuid_san_Evt034"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_svg_script_block_035",
            "svg_script_block_culturalfest",
            "TX_PESSIMISTIC_UPLOADMAGICBYTES",
            "CyberDefenseLab_UploadMagicBytes",
            81,
            1,
            1.45,
            93.5,
            "UploadMagicBytes_CulturalFest_svg_script_block_Evt035"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_png_jpeg_header_036",
            "png_jpeg_header_sportsleague",
            "INDEX_COVERED_UPLOADMAGICBYTES",
            "DebateUnion_UploadMagicBytes",
            100,
            2,
            1.6,
            97.0,
            "UploadMagicBytes_SportsLeague_png_jpeg_header_Evt036"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_exif_strip_pii_037",
            "exif_strip_pii_researchcolloquium",
            "WS_FANOUT_SHARD_UPLOADMAGICBYTES",
            "DesignCollective_UploadMagicBytes",
            129,
            3,
            1.75,
            93.8,
            "UploadMagicBytes_ResearchColloquium_exif_strip_pii_Evt037"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_max_5mb_guard_038",
            "max_5mb_guard_opensourceday",
            "BATCH_ASYNC_JOB_UPLOADMAGICBYTES",
            "CloudNativeChapter_UploadMagicBytes",
            188,
            4,
            1.9,
            90.0,
            "UploadMagicBytes_OpenSourceDay_max_5mb_guard_Evt038"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_filename_uuid_san_039",
            "filename_uuid_san_keynoteplenary",
            "SANDBOX_WEBHOOK_UPLOADMAGICBYTES",
            "EngineeringGuild_UploadMagicBytes",
            252,
            5,
            2.05,
            86.0,
            "UploadMagicBytes_KeynotePlenary_filename_uuid_san_Evt039"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_svg_script_block_040",
            "svg_script_block_paneldebate",
            "PDF_RENDER_POOL_UPLOADMAGICBYTES",
            "CyberDefenseLab_UploadMagicBytes",
            316,
            1,
            1.0,
            81.0,
            "UploadMagicBytes_PanelDebate_svg_script_block_Evt040"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_png_jpeg_header_041",
            "png_jpeg_header_campushackathon",
            "TX_PESSIMISTIC_UPLOADMAGICBYTES",
            "DebateUnion_UploadMagicBytes",
            105,
            2,
            1.15,
            93.5,
            "UploadMagicBytes_CampusHackathon_png_jpeg_header_Evt041"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_exif_strip_pii_042",
            "exif_strip_pii_workshoplab",
            "INDEX_COVERED_UPLOADMAGICBYTES",
            "DesignCollective_UploadMagicBytes",
            40,
            3,
            1.3,
            97.0,
            "UploadMagicBytes_WorkshopLab_exif_strip_pii_Evt042"
        ));
        return entries;
    }

    private static List<UploadMagicBytesPolicyRule> loadStageGammaPolicies() {
        List<UploadMagicBytesPolicyRule> entries = new ArrayList<>(22);
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_max_5mb_guard_043",
            "max_5mb_guard_paneldebate",
            "BATCH_ASYNC_JOB_UPLOADMAGICBYTES",
            "FinTechForum_UploadMagicBytes",
            124,
            4,
            1.45,
            91.2,
            "UploadMagicBytes_PanelDebate_max_5mb_guard_Evt043"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_filename_uuid_san_044",
            "filename_uuid_san_campushackathon",
            "SANDBOX_WEBHOOK_UPLOADMAGICBYTES",
            "EntrepreneurCell_UploadMagicBytes",
            188,
            5,
            1.6,
            87.2,
            "UploadMagicBytes_CampusHackathon_filename_uuid_san_Evt044"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_svg_script_block_045",
            "svg_script_block_workshoplab",
            "PDF_RENDER_POOL_UPLOADMAGICBYTES",
            "RoboticsSociety_UploadMagicBytes",
            252,
            1,
            1.75,
            82.2,
            "UploadMagicBytes_WorkshopLab_svg_script_block_Evt045"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_png_jpeg_header_046",
            "png_jpeg_header_careerexpo",
            "TX_PESSIMISTIC_UPLOADMAGICBYTES",
            "DataScienceClub_UploadMagicBytes",
            41,
            2,
            1.9,
            94.7,
            "UploadMagicBytes_CareerExpo_png_jpeg_header_Evt046"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_exif_strip_pii_047",
            "exif_strip_pii_alumnisummit",
            "INDEX_COVERED_UPLOADMAGICBYTES",
            "AthleticsCouncil_UploadMagicBytes",
            60,
            3,
            2.05,
            91.2,
            "UploadMagicBytes_AlumniSummit_exif_strip_pii_Evt047"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_max_5mb_guard_048",
            "max_5mb_guard_founderpitch",
            "WS_FANOUT_SHARD_UPLOADMAGICBYTES",
            "FinTechForum_UploadMagicBytes",
            89,
            4,
            1.0,
            95.0,
            "UploadMagicBytes_FounderPitch_max_5mb_guard_Evt048"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_filename_uuid_san_049",
            "filename_uuid_san_volunteerdrive",
            "BATCH_ASYNC_JOB_UPLOADMAGICBYTES",
            "EntrepreneurCell_UploadMagicBytes",
            148,
            5,
            1.15,
            91.2,
            "UploadMagicBytes_VolunteerDrive_filename_uuid_san_Evt049"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_svg_script_block_050",
            "svg_script_block_cluborientation",
            "SANDBOX_WEBHOOK_UPLOADMAGICBYTES",
            "RoboticsSociety_UploadMagicBytes",
            212,
            1,
            1.3,
            87.2,
            "UploadMagicBytes_ClubOrientation_svg_script_block_Evt050"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_png_jpeg_header_051",
            "png_jpeg_header_certificationexam",
            "PDF_RENDER_POOL_UPLOADMAGICBYTES",
            "DataScienceClub_UploadMagicBytes",
            276,
            2,
            1.45,
            82.2,
            "UploadMagicBytes_CertificationExam_png_jpeg_header_Evt051"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_exif_strip_pii_052",
            "exif_strip_pii_techsymposium",
            "TX_PESSIMISTIC_UPLOADMAGICBYTES",
            "AthleticsCouncil_UploadMagicBytes",
            65,
            3,
            1.6,
            94.7,
            "UploadMagicBytes_TechSymposium_exif_strip_pii_Evt052"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_max_5mb_guard_053",
            "max_5mb_guard_culturalfest",
            "INDEX_COVERED_UPLOADMAGICBYTES",
            "FinTechForum_UploadMagicBytes",
            84,
            4,
            1.75,
            91.2,
            "UploadMagicBytes_CulturalFest_max_5mb_guard_Evt053"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_filename_uuid_san_054",
            "filename_uuid_san_sportsleague",
            "WS_FANOUT_SHARD_UPLOADMAGICBYTES",
            "EntrepreneurCell_UploadMagicBytes",
            113,
            5,
            1.9,
            95.0,
            "UploadMagicBytes_SportsLeague_filename_uuid_san_Evt054"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_svg_script_block_055",
            "svg_script_block_researchcolloquium",
            "BATCH_ASYNC_JOB_UPLOADMAGICBYTES",
            "RoboticsSociety_UploadMagicBytes",
            172,
            1,
            2.05,
            91.2,
            "UploadMagicBytes_ResearchColloquium_svg_script_block_Evt055"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_png_jpeg_header_056",
            "png_jpeg_header_opensourceday",
            "SANDBOX_WEBHOOK_UPLOADMAGICBYTES",
            "DataScienceClub_UploadMagicBytes",
            236,
            2,
            1.0,
            87.2,
            "UploadMagicBytes_OpenSourceDay_png_jpeg_header_Evt056"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_exif_strip_pii_057",
            "exif_strip_pii_keynoteplenary",
            "PDF_RENDER_POOL_UPLOADMAGICBYTES",
            "AthleticsCouncil_UploadMagicBytes",
            300,
            3,
            1.15,
            82.2,
            "UploadMagicBytes_KeynotePlenary_exif_strip_pii_Evt057"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_max_5mb_guard_058",
            "max_5mb_guard_paneldebate",
            "TX_PESSIMISTIC_UPLOADMAGICBYTES",
            "FinTechForum_UploadMagicBytes",
            89,
            4,
            1.3,
            94.7,
            "UploadMagicBytes_PanelDebate_max_5mb_guard_Evt058"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_filename_uuid_san_059",
            "filename_uuid_san_campushackathon",
            "INDEX_COVERED_UPLOADMAGICBYTES",
            "EntrepreneurCell_UploadMagicBytes",
            108,
            5,
            1.45,
            91.2,
            "UploadMagicBytes_CampusHackathon_filename_uuid_san_Evt059"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_svg_script_block_060",
            "svg_script_block_workshoplab",
            "WS_FANOUT_SHARD_UPLOADMAGICBYTES",
            "RoboticsSociety_UploadMagicBytes",
            137,
            1,
            1.6,
            95.0,
            "UploadMagicBytes_WorkshopLab_svg_script_block_Evt060"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_png_jpeg_header_061",
            "png_jpeg_header_careerexpo",
            "BATCH_ASYNC_JOB_UPLOADMAGICBYTES",
            "DataScienceClub_UploadMagicBytes",
            196,
            2,
            1.75,
            91.2,
            "UploadMagicBytes_CareerExpo_png_jpeg_header_Evt061"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_exif_strip_pii_062",
            "exif_strip_pii_alumnisummit",
            "SANDBOX_WEBHOOK_UPLOADMAGICBYTES",
            "AthleticsCouncil_UploadMagicBytes",
            260,
            3,
            1.9,
            87.2,
            "UploadMagicBytes_AlumniSummit_exif_strip_pii_Evt062"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_max_5mb_guard_063",
            "max_5mb_guard_founderpitch",
            "PDF_RENDER_POOL_UPLOADMAGICBYTES",
            "FinTechForum_UploadMagicBytes",
            240,
            4,
            2.05,
            82.2,
            "UploadMagicBytes_FounderPitch_max_5mb_guard_Evt063"
        ));
        return entries;
    }

    private static List<UploadMagicBytesPolicyRule> loadStageDeltaPolicies() {
        List<UploadMagicBytesPolicyRule> entries = new ArrayList<>(22);
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_filename_uuid_san_064",
            "filename_uuid_san_careerexpo",
            "INDEX_COVERED_UPLOADMAGICBYTES",
            "CyberDefenseLab_UploadMagicBytes",
            44,
            5,
            1.0,
            92.4,
            "UploadMagicBytes_CareerExpo_filename_uuid_san_Evt064"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_svg_script_block_065",
            "svg_script_block_alumnisummit",
            "WS_FANOUT_SHARD_UPLOADMAGICBYTES",
            "DebateUnion_UploadMagicBytes",
            73,
            1,
            1.15,
            89.0,
            "UploadMagicBytes_AlumniSummit_svg_script_block_Evt065"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_png_jpeg_header_066",
            "png_jpeg_header_founderpitch",
            "BATCH_ASYNC_JOB_UPLOADMAGICBYTES",
            "DesignCollective_UploadMagicBytes",
            132,
            2,
            1.3,
            92.4,
            "UploadMagicBytes_FounderPitch_png_jpeg_header_Evt066"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_exif_strip_pii_067",
            "exif_strip_pii_volunteerdrive",
            "SANDBOX_WEBHOOK_UPLOADMAGICBYTES",
            "CloudNativeChapter_UploadMagicBytes",
            196,
            3,
            1.45,
            88.4,
            "UploadMagicBytes_VolunteerDrive_exif_strip_pii_Evt067"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_max_5mb_guard_068",
            "max_5mb_guard_cluborientation",
            "PDF_RENDER_POOL_UPLOADMAGICBYTES",
            "EngineeringGuild_UploadMagicBytes",
            260,
            4,
            1.6,
            83.4,
            "UploadMagicBytes_ClubOrientation_max_5mb_guard_Evt068"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_filename_uuid_san_069",
            "filename_uuid_san_certificationexam",
            "TX_PESSIMISTIC_UPLOADMAGICBYTES",
            "CyberDefenseLab_UploadMagicBytes",
            49,
            5,
            1.75,
            95.9,
            "UploadMagicBytes_CertificationExam_filename_uuid_san_Evt069"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_svg_script_block_070",
            "svg_script_block_techsymposium",
            "INDEX_COVERED_UPLOADMAGICBYTES",
            "DebateUnion_UploadMagicBytes",
            68,
            1,
            1.9,
            92.4,
            "UploadMagicBytes_TechSymposium_svg_script_block_Evt070"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_png_jpeg_header_071",
            "png_jpeg_header_culturalfest",
            "WS_FANOUT_SHARD_UPLOADMAGICBYTES",
            "DesignCollective_UploadMagicBytes",
            97,
            2,
            2.05,
            89.0,
            "UploadMagicBytes_CulturalFest_png_jpeg_header_Evt071"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_exif_strip_pii_072",
            "exif_strip_pii_sportsleague",
            "BATCH_ASYNC_JOB_UPLOADMAGICBYTES",
            "CloudNativeChapter_UploadMagicBytes",
            156,
            3,
            1.0,
            92.4,
            "UploadMagicBytes_SportsLeague_exif_strip_pii_Evt072"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_max_5mb_guard_073",
            "max_5mb_guard_researchcolloquium",
            "SANDBOX_WEBHOOK_UPLOADMAGICBYTES",
            "EngineeringGuild_UploadMagicBytes",
            220,
            4,
            1.15,
            88.4,
            "UploadMagicBytes_ResearchColloquium_max_5mb_guard_Evt073"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_filename_uuid_san_074",
            "filename_uuid_san_opensourceday",
            "PDF_RENDER_POOL_UPLOADMAGICBYTES",
            "CyberDefenseLab_UploadMagicBytes",
            284,
            5,
            1.3,
            83.4,
            "UploadMagicBytes_OpenSourceDay_filename_uuid_san_Evt074"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_svg_script_block_075",
            "svg_script_block_keynoteplenary",
            "TX_PESSIMISTIC_UPLOADMAGICBYTES",
            "DebateUnion_UploadMagicBytes",
            73,
            1,
            1.45,
            95.9,
            "UploadMagicBytes_KeynotePlenary_svg_script_block_Evt075"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_png_jpeg_header_076",
            "png_jpeg_header_paneldebate",
            "INDEX_COVERED_UPLOADMAGICBYTES",
            "DesignCollective_UploadMagicBytes",
            92,
            2,
            1.6,
            92.4,
            "UploadMagicBytes_PanelDebate_png_jpeg_header_Evt076"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_exif_strip_pii_077",
            "exif_strip_pii_campushackathon",
            "WS_FANOUT_SHARD_UPLOADMAGICBYTES",
            "CloudNativeChapter_UploadMagicBytes",
            121,
            3,
            1.75,
            89.0,
            "UploadMagicBytes_CampusHackathon_exif_strip_pii_Evt077"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_max_5mb_guard_078",
            "max_5mb_guard_workshoplab",
            "BATCH_ASYNC_JOB_UPLOADMAGICBYTES",
            "EngineeringGuild_UploadMagicBytes",
            180,
            4,
            1.9,
            92.4,
            "UploadMagicBytes_WorkshopLab_max_5mb_guard_Evt078"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_filename_uuid_san_079",
            "filename_uuid_san_careerexpo",
            "SANDBOX_WEBHOOK_UPLOADMAGICBYTES",
            "CyberDefenseLab_UploadMagicBytes",
            244,
            5,
            2.05,
            88.4,
            "UploadMagicBytes_CareerExpo_filename_uuid_san_Evt079"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_svg_script_block_080",
            "svg_script_block_alumnisummit",
            "PDF_RENDER_POOL_UPLOADMAGICBYTES",
            "DebateUnion_UploadMagicBytes",
            308,
            1,
            1.0,
            83.4,
            "UploadMagicBytes_AlumniSummit_svg_script_block_Evt080"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_png_jpeg_header_081",
            "png_jpeg_header_founderpitch",
            "TX_PESSIMISTIC_UPLOADMAGICBYTES",
            "DesignCollective_UploadMagicBytes",
            97,
            2,
            1.15,
            95.9,
            "UploadMagicBytes_FounderPitch_png_jpeg_header_Evt081"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_exif_strip_pii_082",
            "exif_strip_pii_volunteerdrive",
            "INDEX_COVERED_UPLOADMAGICBYTES",
            "CloudNativeChapter_UploadMagicBytes",
            116,
            3,
            1.3,
            92.4,
            "UploadMagicBytes_VolunteerDrive_exif_strip_pii_Evt082"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_max_5mb_guard_083",
            "max_5mb_guard_cluborientation",
            "WS_FANOUT_SHARD_UPLOADMAGICBYTES",
            "EngineeringGuild_UploadMagicBytes",
            145,
            4,
            1.45,
            89.0,
            "UploadMagicBytes_ClubOrientation_max_5mb_guard_Evt083"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_filename_uuid_san_084",
            "filename_uuid_san_certificationexam",
            "BATCH_ASYNC_JOB_UPLOADMAGICBYTES",
            "CyberDefenseLab_UploadMagicBytes",
            120,
            5,
            1.6,
            92.4,
            "UploadMagicBytes_CertificationExam_filename_uuid_san_Evt084"
        ));
        return entries;
    }

    private static List<UploadMagicBytesPolicyRule> loadStageEpsilonPolicies() {
        List<UploadMagicBytesPolicyRule> entries = new ArrayList<>(22);
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_svg_script_block_085",
            "svg_script_block_volunteerdrive",
            "PDF_RENDER_POOL_UPLOADMAGICBYTES",
            "DataScienceClub_UploadMagicBytes",
            244,
            1,
            1.75,
            84.6,
            "UploadMagicBytes_VolunteerDrive_svg_script_block_Evt085"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_png_jpeg_header_086",
            "png_jpeg_header_cluborientation",
            "TX_PESSIMISTIC_UPLOADMAGICBYTES",
            "AthleticsCouncil_UploadMagicBytes",
            33,
            2,
            1.9,
            97.0,
            "UploadMagicBytes_ClubOrientation_png_jpeg_header_Evt086"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_exif_strip_pii_087",
            "exif_strip_pii_certificationexam",
            "INDEX_COVERED_UPLOADMAGICBYTES",
            "FinTechForum_UploadMagicBytes",
            52,
            3,
            2.05,
            93.6,
            "UploadMagicBytes_CertificationExam_exif_strip_pii_Evt087"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_max_5mb_guard_088",
            "max_5mb_guard_techsymposium",
            "WS_FANOUT_SHARD_UPLOADMAGICBYTES",
            "EntrepreneurCell_UploadMagicBytes",
            81,
            4,
            1.0,
            90.2,
            "UploadMagicBytes_TechSymposium_max_5mb_guard_Evt088"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_filename_uuid_san_089",
            "filename_uuid_san_culturalfest",
            "BATCH_ASYNC_JOB_UPLOADMAGICBYTES",
            "RoboticsSociety_UploadMagicBytes",
            140,
            5,
            1.15,
            86.4,
            "UploadMagicBytes_CulturalFest_filename_uuid_san_Evt089"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_svg_script_block_090",
            "svg_script_block_sportsleague",
            "SANDBOX_WEBHOOK_UPLOADMAGICBYTES",
            "DataScienceClub_UploadMagicBytes",
            204,
            1,
            1.3,
            89.6,
            "UploadMagicBytes_SportsLeague_svg_script_block_Evt090"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_png_jpeg_header_091",
            "png_jpeg_header_researchcolloquium",
            "PDF_RENDER_POOL_UPLOADMAGICBYTES",
            "AthleticsCouncil_UploadMagicBytes",
            268,
            2,
            1.45,
            84.6,
            "UploadMagicBytes_ResearchColloquium_png_jpeg_header_Evt091"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_exif_strip_pii_092",
            "exif_strip_pii_opensourceday",
            "TX_PESSIMISTIC_UPLOADMAGICBYTES",
            "FinTechForum_UploadMagicBytes",
            57,
            3,
            1.6,
            97.0,
            "UploadMagicBytes_OpenSourceDay_exif_strip_pii_Evt092"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_max_5mb_guard_093",
            "max_5mb_guard_keynoteplenary",
            "INDEX_COVERED_UPLOADMAGICBYTES",
            "EntrepreneurCell_UploadMagicBytes",
            76,
            4,
            1.75,
            93.6,
            "UploadMagicBytes_KeynotePlenary_max_5mb_guard_Evt093"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_filename_uuid_san_094",
            "filename_uuid_san_paneldebate",
            "WS_FANOUT_SHARD_UPLOADMAGICBYTES",
            "RoboticsSociety_UploadMagicBytes",
            105,
            5,
            1.9,
            90.2,
            "UploadMagicBytes_PanelDebate_filename_uuid_san_Evt094"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_svg_script_block_095",
            "svg_script_block_campushackathon",
            "BATCH_ASYNC_JOB_UPLOADMAGICBYTES",
            "DataScienceClub_UploadMagicBytes",
            164,
            1,
            2.05,
            86.4,
            "UploadMagicBytes_CampusHackathon_svg_script_block_Evt095"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_png_jpeg_header_096",
            "png_jpeg_header_workshoplab",
            "SANDBOX_WEBHOOK_UPLOADMAGICBYTES",
            "AthleticsCouncil_UploadMagicBytes",
            228,
            2,
            1.0,
            89.6,
            "UploadMagicBytes_WorkshopLab_png_jpeg_header_Evt096"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_exif_strip_pii_097",
            "exif_strip_pii_careerexpo",
            "PDF_RENDER_POOL_UPLOADMAGICBYTES",
            "FinTechForum_UploadMagicBytes",
            292,
            3,
            1.15,
            84.6,
            "UploadMagicBytes_CareerExpo_exif_strip_pii_Evt097"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_max_5mb_guard_098",
            "max_5mb_guard_alumnisummit",
            "TX_PESSIMISTIC_UPLOADMAGICBYTES",
            "EntrepreneurCell_UploadMagicBytes",
            81,
            4,
            1.3,
            97.0,
            "UploadMagicBytes_AlumniSummit_max_5mb_guard_Evt098"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_filename_uuid_san_099",
            "filename_uuid_san_founderpitch",
            "INDEX_COVERED_UPLOADMAGICBYTES",
            "RoboticsSociety_UploadMagicBytes",
            100,
            5,
            1.45,
            93.6,
            "UploadMagicBytes_FounderPitch_filename_uuid_san_Evt099"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_svg_script_block_100",
            "svg_script_block_volunteerdrive",
            "WS_FANOUT_SHARD_UPLOADMAGICBYTES",
            "DataScienceClub_UploadMagicBytes",
            129,
            1,
            1.6,
            90.2,
            "UploadMagicBytes_VolunteerDrive_svg_script_block_Evt100"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_png_jpeg_header_101",
            "png_jpeg_header_cluborientation",
            "BATCH_ASYNC_JOB_UPLOADMAGICBYTES",
            "AthleticsCouncil_UploadMagicBytes",
            188,
            2,
            1.75,
            86.4,
            "UploadMagicBytes_ClubOrientation_png_jpeg_header_Evt101"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_exif_strip_pii_102",
            "exif_strip_pii_certificationexam",
            "SANDBOX_WEBHOOK_UPLOADMAGICBYTES",
            "FinTechForum_UploadMagicBytes",
            252,
            3,
            1.9,
            89.6,
            "UploadMagicBytes_CertificationExam_exif_strip_pii_Evt102"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_max_5mb_guard_103",
            "max_5mb_guard_techsymposium",
            "PDF_RENDER_POOL_UPLOADMAGICBYTES",
            "EntrepreneurCell_UploadMagicBytes",
            316,
            4,
            2.05,
            84.6,
            "UploadMagicBytes_TechSymposium_max_5mb_guard_Evt103"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_filename_uuid_san_104",
            "filename_uuid_san_culturalfest",
            "TX_PESSIMISTIC_UPLOADMAGICBYTES",
            "RoboticsSociety_UploadMagicBytes",
            105,
            5,
            1.0,
            97.0,
            "UploadMagicBytes_CulturalFest_filename_uuid_san_Evt104"
        ));
        entries.add(new UploadMagicBytesPolicyRule(
            "es_upload_magic_bytes_svg_script_block_105",
            "svg_script_block_sportsleague",
            "INDEX_COVERED_UPLOADMAGICBYTES",
            "DataScienceClub_UploadMagicBytes",
            40,
            1,
            1.15,
            93.6,
            "UploadMagicBytes_SportsLeague_svg_script_block_Evt105"
        ));
        return entries;
    }

    public double computeUploadMagicBytesPngJpegHeaderSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for UploadMagicBytes.png_jpeg_header");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.2);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 95) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeUploadMagicBytesExifStripPiiSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for UploadMagicBytes.exif_strip_pii");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.3);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 120) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeUploadMagicBytesMax5mbGuardSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for UploadMagicBytes.max_5mb_guard");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.4);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 145) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeUploadMagicBytesFilenameUuidSanSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for UploadMagicBytes.filename_uuid_san");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.5);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 170) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

    public double computeUploadMagicBytesSvgScriptBlockSlaIndex(double adherencePct, int loadMultiplier, long p95Millis) {
        if (loadMultiplier <= 0 || adherencePct < 0.0 || adherencePct > 100.0) {
            throw new IllegalArgumentException("Invalid telemetry for UploadMagicBytes.svg_script_block");
        }
        double surgeAttenuation = Math.max(0.70, 1.0 - (loadMultiplier - 1) * 0.6);
        double latencyDrag = Math.min(16.0, Math.max(0.0, (p95Millis - 195) / 30.0));
        return Math.round(Math.max(0.0, adherencePct * surgeAttenuation - latencyDrag) * 100.0) / 100.0;
    }

}
