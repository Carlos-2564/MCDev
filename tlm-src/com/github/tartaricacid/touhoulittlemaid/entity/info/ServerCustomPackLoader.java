/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonSyntaxException
 *  com.google.gson.reflect.TypeToken
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.resources.ResourceLocation$Serializer
 *  org.apache.commons.io.FileUtils
 *  org.apache.logging.log4j.Marker
 *  org.apache.logging.log4j.MarkerManager
 */
package com.github.tartaricacid.touhoulittlemaid.entity.info;

import com.github.tartaricacid.touhoulittlemaid.TouhouLittleMaid;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.setting.SettingReader;
import com.github.tartaricacid.touhoulittlemaid.client.resource.pojo.ChairModelInfo;
import com.github.tartaricacid.touhoulittlemaid.client.resource.pojo.CustomModelPack;
import com.github.tartaricacid.touhoulittlemaid.client.resource.pojo.MaidModelInfo;
import com.github.tartaricacid.touhoulittlemaid.entity.info.models.ServerChairModels;
import com.github.tartaricacid.touhoulittlemaid.entity.info.models.ServerMaidModels;
import com.github.tartaricacid.touhoulittlemaid.util.ZipFileCheck;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.FileAttribute;
import java.util.Enumeration;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import net.minecraft.resources.ResourceLocation;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.MarkerManager;

public final class ServerCustomPackLoader {
    public static final Gson GSON = new GsonBuilder().registerTypeAdapter(ResourceLocation.class, (Object)new ResourceLocation.Serializer()).create();
    public static final ServerMaidModels SERVER_MAID_MODELS = ServerMaidModels.getInstance();
    public static final ServerChairModels SERVER_CHAIR_MODELS = ServerChairModels.getInstance();
    private static final Map<Long, Path> CRC32_FILE_MAP = Maps.newHashMap();
    private static final String CUSTOM_PACK_DIR_NAME = "tlm_custom_pack";
    private static final Path PACK_FOLDER = Paths.get("tlm_custom_pack", new String[0]);
    private static final Marker MARKER = MarkerManager.getMarker((String)"ServerCustomPackLoader");
    private static final Pattern DOMAIN = Pattern.compile("^assets/([\\w.]+)/$");

    public static void reloadPacks() {
        SettingReader.clear();
        SERVER_MAID_MODELS.clearAll();
        SERVER_CHAIR_MODELS.clearAll();
        CRC32_FILE_MAP.clear();
        ServerCustomPackLoader.initPacks();
    }

    private static void initPacks() {
        File packFolder = PACK_FOLDER.toFile();
        if (!packFolder.isDirectory()) {
            try {
                Files.createDirectories(packFolder.toPath(), new FileAttribute[0]);
            }
            catch (IOException e) {
                TouhouLittleMaid.LOGGER.error(MARKER, "Failed to create custom pack directory {}", (Object)packFolder, (Object)e);
                return;
            }
        }
        ServerCustomPackLoader.loadPacks(packFolder);
    }

    private static void loadPacks(File packFolder) {
        File[] files = packFolder.listFiles((dir, name) -> true);
        if (files == null) {
            return;
        }
        for (File file : files) {
            if (file.isFile() && file.getName().endsWith(".zip")) {
                try {
                    if (ZipFileCheck.isZipFile(file)) {
                        ServerCustomPackLoader.readModelFromZipFile(file);
                    } else {
                        TouhouLittleMaid.LOGGER.error("{} file is corrupt and cannot be loaded.", (Object)file.getName());
                    }
                }
                catch (IOException ioException) {
                    TouhouLittleMaid.LOGGER.error(MARKER, "Failed to inspect custom pack file {}", (Object)file.getName(), (Object)ioException);
                }
            }
            if (!file.isDirectory()) continue;
            ServerCustomPackLoader.readModelFromFolder(file);
        }
    }

    public static void readModelFromFolder(File root) {
        File[] domainFiles = root.toPath().resolve("assets").toFile().listFiles((dir, name) -> true);
        if (domainFiles == null) {
            return;
        }
        for (File domainDir : domainFiles) {
            if (!domainDir.isDirectory()) continue;
            Path rootPath = root.toPath();
            String domain = domainDir.getName();
            ServerCustomPackLoader.loadMaidModelPack(rootPath, domain);
            SettingReader.readCustomPack(rootPath, domain);
            ServerCustomPackLoader.loadChairModelPack(rootPath, domain);
        }
    }

    public static void readModelFromZipFile(File file) {
        try (ZipFile zipFile = new ZipFile(file);){
            Enumeration<? extends ZipEntry> iteration = zipFile.entries();
            while (iteration.hasMoreElements()) {
                Matcher matcher = DOMAIN.matcher(iteration.nextElement().getName());
                if (!matcher.find()) continue;
                String domain = matcher.group(1);
                ServerCustomPackLoader.loadMaidModelPack(zipFile, domain);
                SettingReader.readCustomPack(zipFile, domain);
                ServerCustomPackLoader.loadChairModelPack(zipFile, domain);
                ServerCustomPackLoader.loadCrc32Info(file);
            }
        }
        catch (IOException ioException) {
            TouhouLittleMaid.LOGGER.error(MARKER, "Failed to read custom pack zip {}", (Object)file.getName(), (Object)ioException);
        }
    }

    private static void loadCrc32Info(File file) throws IOException {
        long crc32 = FileUtils.checksumCRC32((File)file);
        CRC32_FILE_MAP.putIfAbsent(crc32, file.toPath());
    }

    private static void loadMaidModelPack(Path rootPath, String domain) {
        TouhouLittleMaid.LOGGER.debug(MARKER, "Touhou little maid mod's model is loading...");
        File file = rootPath.resolve("assets").resolve(domain).resolve(SERVER_MAID_MODELS.getJsonFileName()).toFile();
        if (!file.isFile()) {
            return;
        }
        try (InputStream stream = Files.newInputStream(file.toPath(), new OpenOption[0]);){
            CustomModelPack pack = (CustomModelPack)GSON.fromJson((Reader)new InputStreamReader(stream, StandardCharsets.UTF_8), new TypeToken<CustomModelPack<MaidModelInfo>>(){}.getType());
            pack.decorate(domain);
            for (MaidModelInfo maidModelInfo : pack.getModelList()) {
                if (maidModelInfo.getEasterEgg() != null) continue;
                String id = maidModelInfo.getModelId().toString();
                SERVER_MAID_MODELS.putInfo(id, maidModelInfo);
                TouhouLittleMaid.LOGGER.debug(MARKER, "Loaded model info: {}", (Object)id);
            }
        }
        catch (IOException e) {
            TouhouLittleMaid.LOGGER.warn(MARKER, "Failed to load maid model pack in domain {}", (Object)domain, (Object)e);
        }
        catch (JsonSyntaxException e) {
            TouhouLittleMaid.LOGGER.warn(MARKER, "Fail to parse model pack in domain {}", (Object)domain, (Object)e);
        }
        TouhouLittleMaid.LOGGER.debug(MARKER, "Touhou little maid mod's model is loaded");
    }

    private static void loadMaidModelPack(ZipFile zipFile, String domain) {
        TouhouLittleMaid.LOGGER.debug(MARKER, "Touhou little maid mod's model is loading...");
        ZipEntry entry = zipFile.getEntry(String.format("assets/%s/%s", domain, SERVER_MAID_MODELS.getJsonFileName()));
        if (entry == null) {
            return;
        }
        try (InputStream stream = zipFile.getInputStream(entry);){
            CustomModelPack pack = (CustomModelPack)GSON.fromJson((Reader)new InputStreamReader(stream, StandardCharsets.UTF_8), new TypeToken<CustomModelPack<MaidModelInfo>>(){}.getType());
            if (pack == null) {
                TouhouLittleMaid.LOGGER.warn(MARKER, "Model pack in domain {} is null, file is {}", (Object)domain, (Object)zipFile.getName());
                return;
            }
            pack.decorate(domain);
            for (MaidModelInfo maidModelInfo : pack.getModelList()) {
                if (maidModelInfo.getEasterEgg() != null) continue;
                String id = maidModelInfo.getModelId().toString();
                SERVER_MAID_MODELS.putInfo(id, maidModelInfo);
                TouhouLittleMaid.LOGGER.debug(MARKER, "Loaded model info: {}", (Object)id);
            }
        }
        catch (IOException e) {
            TouhouLittleMaid.LOGGER.warn(MARKER, "Failed to load maid model pack in domain {}", (Object)domain, (Object)e);
        }
        catch (JsonSyntaxException e) {
            TouhouLittleMaid.LOGGER.warn(MARKER, "Fail to parse model pack in domain {}", (Object)domain, (Object)e);
        }
        TouhouLittleMaid.LOGGER.debug(MARKER, "Touhou little maid mod's model is loaded");
    }

    private static void loadChairModelPack(ZipFile zipFile, String domain) {
        TouhouLittleMaid.LOGGER.debug(MARKER, "Touhou little maid mod's model is loading...");
        ZipEntry entry = zipFile.getEntry(String.format("assets/%s/%s", domain, SERVER_CHAIR_MODELS.getJsonFileName()));
        if (entry == null) {
            return;
        }
        try (InputStream stream = zipFile.getInputStream(entry);){
            CustomModelPack pack = (CustomModelPack)GSON.fromJson((Reader)new InputStreamReader(stream, StandardCharsets.UTF_8), new TypeToken<CustomModelPack<ChairModelInfo>>(){}.getType());
            if (pack == null) {
                TouhouLittleMaid.LOGGER.warn(MARKER, "Model pack in domain {} is null, file is {}", (Object)domain, (Object)zipFile.getName());
                return;
            }
            pack.decorate(domain);
            for (ChairModelInfo chairModelInfo : pack.getModelList()) {
                String id = chairModelInfo.getModelId().toString();
                SERVER_CHAIR_MODELS.putInfo(id, chairModelInfo);
                TouhouLittleMaid.LOGGER.debug(MARKER, "Loaded model info: {}", (Object)id);
            }
        }
        catch (IOException e) {
            TouhouLittleMaid.LOGGER.warn(MARKER, "Failed to load chair model pack in domain {}", (Object)domain, (Object)e);
        }
        catch (JsonSyntaxException e) {
            TouhouLittleMaid.LOGGER.warn(MARKER, "Fail to parse model pack in domain {}", (Object)domain, (Object)e);
        }
        TouhouLittleMaid.LOGGER.debug(MARKER, "Touhou little maid mod's model is loaded");
    }

    private static void loadChairModelPack(Path rootPath, String domain) {
        TouhouLittleMaid.LOGGER.debug(MARKER, "Touhou little maid mod's model is loading...");
        File file = rootPath.resolve("assets").resolve(domain).resolve(SERVER_CHAIR_MODELS.getJsonFileName()).toFile();
        if (!file.isFile()) {
            return;
        }
        try (InputStream stream = Files.newInputStream(file.toPath(), new OpenOption[0]);){
            CustomModelPack pack = (CustomModelPack)GSON.fromJson((Reader)new InputStreamReader(stream, StandardCharsets.UTF_8), new TypeToken<CustomModelPack<ChairModelInfo>>(){}.getType());
            pack.decorate(domain);
            for (ChairModelInfo chairModelInfo : pack.getModelList()) {
                String id = chairModelInfo.getModelId().toString();
                SERVER_CHAIR_MODELS.putInfo(id, chairModelInfo);
                TouhouLittleMaid.LOGGER.debug(MARKER, "Loaded model info: {}", (Object)id);
            }
        }
        catch (IOException e) {
            TouhouLittleMaid.LOGGER.warn(MARKER, "Failed to load chair model pack in domain {}", (Object)domain, (Object)e);
        }
        catch (JsonSyntaxException e) {
            TouhouLittleMaid.LOGGER.warn(MARKER, "Fail to parse model pack in domain {}", (Object)domain, (Object)e);
        }
        TouhouLittleMaid.LOGGER.debug(MARKER, "Touhou little maid mod's model is loaded");
    }

    public static Map<Long, Path> getCrc32FileMap() {
        return CRC32_FILE_MAP;
    }
}

