/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.sounds.AudioStream
 *  org.lwjgl.BufferUtils
 */
package com.github.tartaricacid.touhoulittlemaid.client.sound.data;

import com.github.tartaricacid.touhoulittlemaid.libs.javazoom.spi.mpeg.sampled.file.MpegAudioFileReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.UnsupportedAudioFileException;
import net.minecraft.client.sounds.AudioStream;
import org.lwjgl.BufferUtils;

public class Mp3AudioStream
implements AudioStream {
    private final AudioInputStream stream;
    private final int frameSize;
    private final byte[] frame;

    public Mp3AudioStream(byte[] data) throws UnsupportedAudioFileException, IOException {
        ByteArrayInputStream inputStream = new ByteArrayInputStream(data);
        AudioInputStream originalInputStream = new MpegAudioFileReader().getAudioInputStream(inputStream);
        AudioFormat originalFormat = originalInputStream.getFormat();
        AudioFormat targetFormat = new AudioFormat(AudioFormat.Encoding.PCM_SIGNED, originalFormat.getSampleRate(), 16, originalFormat.getChannels(), originalFormat.getChannels() * 2, originalFormat.getSampleRate(), false);
        this.stream = AudioSystem.getAudioInputStream(targetFormat, originalInputStream);
        this.frameSize = this.stream.getFormat().getFrameSize();
        this.frame = new byte[this.frameSize];
    }

    public AudioFormat m_6206_() {
        return this.stream.getFormat();
    }

    public ByteBuffer m_7118_(int size) throws IOException {
        ByteBuffer byteBuffer = BufferUtils.createByteBuffer((int)size);
        int bytesRead = 0;
        int count = 0;
        do {
            if ((count = this.stream.read(this.frame)) == -1) continue;
            byteBuffer.put(this.frame);
        } while (count != -1 && (bytesRead += this.frameSize) < size);
        byteBuffer.flip();
        return byteBuffer;
    }

    public void close() throws IOException {
        this.stream.close();
    }
}

