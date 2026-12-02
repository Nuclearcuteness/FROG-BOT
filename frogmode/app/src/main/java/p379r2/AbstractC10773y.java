package p379r2;

import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import com.google.android.gms.internal.cast.AbstractC6581D;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import p026D.C0482E;
import p125O4.C3273F2;
import p172U1.AbstractC4668T;
import p172U1.C4711s;
import p199X1.AbstractC5622e;
import p199X1.AbstractC5623f;
import p301i6.AbstractC8318Q;
import p301i6.C8315N;
import p301i6.C8354n0;
import p358p.C10463l;

/* renamed from: r2.y */
/* loaded from: classes3.dex */
public abstract class AbstractC10773y {

    /* renamed from: a */
    public static final HashMap f45847a = new HashMap();

    /* renamed from: a */
    public static void m17327a(String str, ArrayList arrayList) {
        if ("audio/raw".equals(str)) {
            if (Build.VERSION.SDK_INT < 26 && Build.DEVICE.equals("R9") && arrayList.size() == 1 && ((C10762n) arrayList.get(0)).f45754a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                arrayList.add(C10762n.m17255i("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false));
            }
            Collections.sort(arrayList, new C3273F2(2, new C10757i()));
        }
        if (Build.VERSION.SDK_INT >= 32 || arrayList.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(((C10762n) arrayList.get(0)).f45754a)) {
            return;
        }
        arrayList.add((C10762n) arrayList.remove(0));
    }

    /* renamed from: b */
    public static String m17328b(C4711s c4711s) {
        Pair m9368c;
        if ("audio/eac3-joc".equals(c4711s.f18564n)) {
            return "audio/eac3";
        }
        String str = c4711s.f18564n;
        if ("video/dolby-vision".equals(str) && (m9368c = AbstractC5623f.m9368c(c4711s)) != null) {
            int intValue = ((Integer) m9368c.first).intValue();
            if (intValue == 16 || intValue == 256) {
                return "video/hevc";
            }
            if (intValue == 512) {
                return "video/avc";
            }
            if (intValue == 1024) {
                return "video/av01";
            }
        }
        if ("video/mv-hevc".equals(str)) {
            return "video/hevc";
        }
        return null;
    }

    /* renamed from: c */
    public static String m17329c(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals("video/mv-hevc")) {
            if ("c2.qti.mvhevc.decoder".equals(str) || "c2.qti.mvhevc.decoder.secure".equals(str)) {
                return "video/x-mvhevc";
            }
            return null;
        }
        if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        if (str2.equals("audio/ac3") && "OMX.lge.ac3.decoder".equals(str)) {
            return "audio/lg-ac3";
        }
        return null;
    }

    /* renamed from: d */
    public static synchronized List m17330d(String str, boolean z8, boolean z9) {
        synchronized (AbstractC10773y.class) {
            try {
                C10769u c10769u = new C10769u(str, z8, z9);
                HashMap hashMap = f45847a;
                List list = (List) hashMap.get(c10769u);
                if (list != null) {
                    return list;
                }
                ArrayList m17331e = m17331e(c10769u, new C0482E(z8, z9, str.equals("video/mv-hevc")));
                if (z8 && m17331e.isEmpty() && Build.VERSION.SDK_INT <= 23) {
                    m17331e = m17331e(c10769u, new C10463l(5));
                    if (!m17331e.isEmpty()) {
                        AbstractC5622e.m9364k("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + ((C10762n) m17331e.get(0)).f45754a);
                    }
                }
                m17327a(str, m17331e);
                AbstractC8318Q m13922p = AbstractC8318Q.m13922p(m17331e);
                hashMap.put(c10769u, m13922p);
                return m13922p;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: e */
    public static ArrayList m17331e(C10769u c10769u, InterfaceC10771w interfaceC10771w) {
        String m17329c;
        String str;
        int i8;
        String str2;
        MediaCodecInfo.CodecCapabilities capabilitiesForType;
        boolean mo1225C;
        boolean mo1249s;
        boolean z8;
        MediaCodecInfo.CodecCapabilities codecCapabilities;
        boolean z9;
        boolean isVendor;
        boolean isAlias;
        C10769u c10769u2 = c10769u;
        InterfaceC10771w interfaceC10771w2 = interfaceC10771w;
        try {
            ArrayList arrayList = new ArrayList();
            String str3 = c10769u2.f45844a;
            int mo1251u = interfaceC10771w2.mo1251u();
            boolean mo1226F = interfaceC10771w2.mo1226F();
            int i9 = 0;
            while (i9 < mo1251u) {
                MediaCodecInfo mo1241k = interfaceC10771w2.mo1241k(i9);
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 29) {
                    isAlias = mo1241k.isAlias();
                    if (isAlias) {
                        i8 = i9;
                        i9 = i8 + 1;
                        c10769u2 = c10769u;
                        interfaceC10771w2 = interfaceC10771w;
                    }
                }
                int i11 = i9;
                String name = mo1241k.getName();
                if (m17333g(mo1241k, name, mo1226F, str3) && (m17329c = m17329c(mo1241k, name, str3)) != null) {
                    try {
                        capabilitiesForType = mo1241k.getCapabilitiesForType(m17329c);
                        mo1225C = interfaceC10771w2.mo1225C("tunneled-playback", m17329c, capabilitiesForType);
                        mo1249s = interfaceC10771w2.mo1249s("tunneled-playback", capabilitiesForType);
                        z8 = c10769u2.f45846c;
                    } catch (Exception e3) {
                        e = e3;
                        str = name;
                        i8 = i11;
                        str2 = m17329c;
                    }
                    if ((z8 || !mo1249s) && (!z8 || mo1225C)) {
                        boolean mo1225C2 = interfaceC10771w2.mo1225C("secure-playback", m17329c, capabilitiesForType);
                        boolean mo1249s2 = interfaceC10771w2.mo1249s("secure-playback", capabilitiesForType);
                        boolean z10 = c10769u2.f45845b;
                        if ((z10 || !mo1249s2) && (!z10 || mo1225C2)) {
                            boolean isHardwareAccelerated = i10 >= 29 ? mo1241k.isHardwareAccelerated() : !m17334h(mo1241k, str3);
                            try {
                                boolean m17334h = m17334h(mo1241k, str3);
                                if (i10 >= 29) {
                                    isVendor = mo1241k.isVendor();
                                    z9 = isVendor;
                                    codecCapabilities = capabilitiesForType;
                                } else {
                                    String m11801z = AbstractC6581D.m11801z(mo1241k.getName());
                                    if (m11801z.startsWith("omx.google.") || m11801z.startsWith("c2.android.") || m11801z.startsWith("c2.google.")) {
                                        codecCapabilities = capabilitiesForType;
                                        z9 = false;
                                    } else {
                                        codecCapabilities = capabilitiesForType;
                                        z9 = true;
                                    }
                                }
                                if (!(mo1226F && z10 == mo1225C2) && (mo1226F || z10)) {
                                    i8 = i11;
                                    boolean z11 = isHardwareAccelerated;
                                    str2 = m17329c;
                                    if (!mo1226F && mo1225C2) {
                                        str = name;
                                        try {
                                            arrayList.add(C10762n.m17255i(name + ".secure", str3, str2, codecCapabilities, z11, m17334h, z9, true));
                                            break;
                                        } catch (Exception e8) {
                                            e = e8;
                                            if (Build.VERSION.SDK_INT <= 23 || arrayList.isEmpty()) {
                                                AbstractC5622e.m9357d("MediaCodecUtil", "Failed to query codec " + str + " (" + str2 + ")");
                                                throw e;
                                            }
                                            AbstractC5622e.m9357d("MediaCodecUtil", "Skipping codec " + str + " (failed to query capabilities)");
                                            i9 = i8 + 1;
                                            c10769u2 = c10769u;
                                            interfaceC10771w2 = interfaceC10771w;
                                        }
                                    }
                                } else {
                                    i8 = i11;
                                    str2 = m17329c;
                                    try {
                                        arrayList.add(C10762n.m17255i(name, str3, str2, codecCapabilities, isHardwareAccelerated, m17334h, z9, false));
                                    } catch (Exception e9) {
                                        e = e9;
                                        str = name;
                                        if (Build.VERSION.SDK_INT <= 23) {
                                        }
                                        AbstractC5622e.m9357d("MediaCodecUtil", "Failed to query codec " + str + " (" + str2 + ")");
                                        throw e;
                                    }
                                }
                            } catch (Exception e10) {
                                e = e10;
                                str = name;
                                i8 = i11;
                                str2 = m17329c;
                            }
                            i9 = i8 + 1;
                            c10769u2 = c10769u;
                            interfaceC10771w2 = interfaceC10771w;
                        }
                    }
                }
                i8 = i11;
                i9 = i8 + 1;
                c10769u2 = c10769u;
                interfaceC10771w2 = interfaceC10771w;
            }
            return arrayList;
        } catch (Exception e11) {
            throw new C10770v("Failed to query underlying media codecs", e11);
        }
    }

    /* renamed from: f */
    public static C8354n0 m17332f(C10757i c10757i, C4711s c4711s, boolean z8, boolean z9) {
        String str = c4711s.f18564n;
        c10757i.getClass();
        List m17330d = m17330d(str, z8, z9);
        String m17328b = m17328b(c4711s);
        Iterable m17330d2 = m17328b == null ? C8354n0.f35980q : m17330d(m17328b, z8, z9);
        C8315N c8315n = new C8315N(4);
        c8315n.m13908e(m17330d);
        c8315n.m13908e(m17330d2);
        return c8315n.m13918i();
    }

    /* renamed from: g */
    public static boolean m17333g(MediaCodecInfo mediaCodecInfo, String str, boolean z8, String str2) {
        if (mediaCodecInfo.isEncoder()) {
            return false;
        }
        if (!z8 && str.endsWith(".secure")) {
            return false;
        }
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(Build.MANUFACTURER))) {
            String str3 = Build.DEVICE;
            if (str3.startsWith("zeroflte") || str3.startsWith("zerolte") || str3.startsWith("zenlte") || "SC-05G".equals(str3) || "marinelteatt".equals(str3) || "404SC".equals(str3) || "SC-04G".equals(str3) || "SCV31".equals(str3)) {
                return false;
            }
        }
        return (i8 <= 23 && "audio/eac3-joc".equals(str2) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str)) ? false : true;
    }

    /* renamed from: h */
    public static boolean m17334h(MediaCodecInfo mediaCodecInfo, String str) {
        boolean isSoftwareOnly;
        if (Build.VERSION.SDK_INT >= 29) {
            isSoftwareOnly = mediaCodecInfo.isSoftwareOnly();
            return isSoftwareOnly;
        }
        if (AbstractC4668T.m7737l(str)) {
            return true;
        }
        String m11801z = AbstractC6581D.m11801z(mediaCodecInfo.getName());
        if (m11801z.startsWith("arc.")) {
            return false;
        }
        if (m11801z.startsWith("omx.google.") || m11801z.startsWith("omx.ffmpeg.")) {
            return true;
        }
        if ((m11801z.startsWith("omx.sec.") && m11801z.contains(".sw.")) || m11801z.equals("omx.qcom.video.decoder.hevcswvdec") || m11801z.startsWith("c2.android.") || m11801z.startsWith("c2.google.")) {
            return true;
        }
        return (m11801z.startsWith("omx.") || m11801z.startsWith("c2.")) ? false : true;
    }
}
