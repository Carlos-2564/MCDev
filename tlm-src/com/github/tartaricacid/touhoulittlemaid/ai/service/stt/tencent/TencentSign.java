/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.google.common.net.MediaType
 *  net.minecraft.Util
 *  org.apache.commons.codec.digest.DigestUtils
 *  org.apache.commons.codec.digest.HmacAlgorithms
 *  org.apache.commons.codec.digest.HmacUtils
 *  org.apache.commons.lang3.StringUtils
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.stt.tencent;

import com.github.tartaricacid.touhoulittlemaid.ai.service.stt.tencent.STTTencentSite;
import com.google.common.collect.Maps;
import com.google.common.net.MediaType;
import java.net.URI;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.TreeMap;
import net.minecraft.Util;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.codec.digest.HmacAlgorithms;
import org.apache.commons.codec.digest.HmacUtils;
import org.apache.commons.lang3.StringUtils;

public class TencentSign {
    private static String canonicalRequestSha256Hex(TreeMap<String, String> sortHeaders, String signedHeaders, String request) {
        String canonicalHeaders = sortHeaders.entrySet().stream().map(entry -> "%s:%s\n".formatted(entry.getKey(), entry.getValue())).reduce("", String::concat);
        String hashedRequestPayload = DigestUtils.sha256Hex((String)request);
        String canonicalRequest = String.join((CharSequence)"\n", "POST", "/", "", canonicalHeaders, signedHeaders, hashedRequestPayload);
        return DigestUtils.sha256Hex((String)canonicalRequest);
    }

    private static String stringToSign(String canonicalRequestSha256Hex, String credentialScope, long timestamp) {
        return String.join((CharSequence)"\n", "TC3-HMAC-SHA256", String.valueOf(timestamp), credentialScope, canonicalRequestSha256Hex);
    }

    private static String signature(String secretKey, String date, String stringToSign) {
        byte[] secretDate = new HmacUtils(HmacAlgorithms.HMAC_SHA_256, "TC3" + secretKey).hmac(date);
        byte[] secretService = new HmacUtils(HmacAlgorithms.HMAC_SHA_256, secretDate).hmac("asr");
        byte[] secretSigning = new HmacUtils(HmacAlgorithms.HMAC_SHA_256, secretService).hmac("tc3_request");
        return new HmacUtils(HmacAlgorithms.HMAC_SHA_256, secretSigning).hmacHex(stringToSign);
    }

    public static String authorization(STTTencentSite site, long timestamp, String request) {
        URI uri = URI.create(site.url());
        String secretId = site.getSecretId();
        String secretKey = site.getSecretKey();
        TreeMap sortHeaders = (TreeMap)Util.m_137469_((Object)Maps.newTreeMap(), map -> {
            map.put(TencentSign.lowerCaseAndTrim("Content-Type"), TencentSign.lowerCaseAndTrim(MediaType.JSON_UTF_8.toString()));
            map.put(TencentSign.lowerCaseAndTrim("Host"), TencentSign.lowerCaseAndTrim(uri.getHost()));
        });
        String signedHeaders = sortHeaders.keySet().stream().reduce((a, b) -> a + ";" + b).orElse("");
        String date = Instant.ofEpochSecond(timestamp).atZone(ZoneOffset.UTC).toLocalDate().toString();
        String credentialScope = "%s/asr/tc3_request".formatted(date);
        String canonicalRequestSha256Hex = TencentSign.canonicalRequestSha256Hex(sortHeaders, signedHeaders, request);
        String stringToSign = TencentSign.stringToSign(canonicalRequestSha256Hex, credentialScope, timestamp);
        String signature = TencentSign.signature(secretKey, date, stringToSign);
        return "TC3-HMAC-SHA256 Credential=%s/%s, SignedHeaders=%s, Signature=%s".formatted(secretId, credentialScope, signedHeaders, signature);
    }

    private static String lowerCaseAndTrim(String string) {
        return StringUtils.trimToEmpty((String)string).toLowerCase();
    }
}

