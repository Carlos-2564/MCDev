/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 *  net.minecraft.util.Mth
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.tts.fishaudio.request;

import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.Format;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.fishaudio.request.Latency;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.fishaudio.request.Mp3BitRate;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.fishaudio.request.OpusBitRate;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.fishaudio.request.Prosody;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.fishaudio.request.References;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import net.minecraft.util.Mth;

public class TTSFishAudioRequest {
    @SerializedName(value="text")
    private String text = "";
    @SerializedName(value="chunk_length")
    private int chunkLength = 200;
    @SerializedName(value="format")
    private String format = Format.MP3.getId();
    @SerializedName(value="mp3_bitrate")
    private int mp3Bitrate = Mp3BitRate.MEDIUM.getBitRate();
    @SerializedName(value="opus_bitrate")
    private int opusBitrate = OpusBitRate.LOW.getBitRate();
    @SerializedName(value="prosody")
    private Prosody prosody = null;
    @SerializedName(value="references")
    private List<References> references = null;
    @SerializedName(value="reference_id")
    private String referenceId = null;
    @SerializedName(value="normalize")
    private boolean normalize = true;
    @SerializedName(value="latency")
    private String latency = Latency.NORMAL.getId();
    @SerializedName(value="sample_rate")
    private Integer sampleRate = null;

    public static TTSFishAudioRequest create() {
        return new TTSFishAudioRequest();
    }

    private TTSFishAudioRequest() {
    }

    public TTSFishAudioRequest setText(String text) {
        this.text = text;
        return this;
    }

    public TTSFishAudioRequest setChunkLength(int chunkLength) {
        this.chunkLength = Mth.m_14045_((int)chunkLength, (int)100, (int)300);
        return this;
    }

    public TTSFishAudioRequest setFormat(Format format) {
        this.format = format.getId();
        return this;
    }

    public TTSFishAudioRequest setMp3Bitrate(Mp3BitRate mp3Bitrate) {
        this.mp3Bitrate = mp3Bitrate.getBitRate();
        return this;
    }

    public TTSFishAudioRequest setOpusBitrate(OpusBitRate opusBitrate) {
        this.opusBitrate = opusBitrate.getBitRate();
        return this;
    }

    public TTSFishAudioRequest setReferences(List<References> references) {
        this.references = references;
        return this;
    }

    public TTSFishAudioRequest setReferenceId(String referenceId) {
        this.referenceId = referenceId;
        return this;
    }

    public TTSFishAudioRequest setNormalize(boolean normalize) {
        this.normalize = normalize;
        return this;
    }

    public TTSFishAudioRequest setLatency(Latency latency) {
        this.latency = latency.getId();
        return this;
    }

    public TTSFishAudioRequest setSampleRate(int sampleRate) {
        this.sampleRate = sampleRate;
        return this;
    }
}

