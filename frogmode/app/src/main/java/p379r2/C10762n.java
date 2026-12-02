package p379r2;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import com.google.android.gms.internal.cast.AbstractC6689e;
import com.google.android.gms.internal.cast.AbstractC6773z;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import p008B.AbstractC0203L;
import p055G2.C1228m;
import p072I2.C1726K;
import p172U1.AbstractC4668T;
import p172U1.C4689h;
import p172U1.C4711s;
import p188W.AbstractC5147m;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.AbstractC5623f;
import p208Y1.AbstractC5735p;
import p208Y1.C5728i;
import p279g2.C7438h;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8316O;
import p301i6.C8354n0;
import p304j$.util.Objects;
import p359p0.AbstractC10520b;

/* renamed from: r2.n */
/* loaded from: classes3.dex */
public final class C10762n {

    /* renamed from: a */
    public final String f45754a;

    /* renamed from: b */
    public final String f45755b;

    /* renamed from: c */
    public final String f45756c;

    /* renamed from: d */
    public final MediaCodecInfo.CodecCapabilities f45757d;

    /* renamed from: e */
    public final boolean f45758e;

    /* renamed from: f */
    public final boolean f45759f;

    /* renamed from: g */
    public final boolean f45760g;

    /* renamed from: h */
    public final boolean f45761h;

    /* renamed from: i */
    public final boolean f45762i;

    /* renamed from: j */
    public int f45763j;

    /* renamed from: k */
    public int f45764k;

    /* renamed from: l */
    public float f45765l;

    public C10762n(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13) {
        str.getClass();
        this.f45754a = str;
        this.f45755b = str2;
        this.f45756c = str3;
        this.f45757d = codecCapabilities;
        this.f45760g = z8;
        this.f45758e = z11;
        this.f45759f = z12;
        this.f45761h = z13;
        this.f45762i = AbstractC4668T.m7741p(str2);
        this.f45765l = -3.4028235E38f;
        this.f45763j = -1;
        this.f45764k = -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x003c, code lost:
    
        r3 = r3.getAchievableFrameRatesFor(r4, r5);
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m17254a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i8, int i9, double d8) {
        Range achievableFrameRatesFor;
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        Point point = new Point(AbstractC5617G.m9292f(i8, widthAlignment) * widthAlignment, AbstractC5617G.m9292f(i9, heightAlignment) * heightAlignment);
        int i10 = point.x;
        int i11 = point.y;
        if (d8 == -1.0d || d8 < 1.0d) {
            return videoCapabilities.isSizeSupported(i10, i11);
        }
        double floor = Math.floor(d8);
        if (videoCapabilities.areSizeAndRateSupported(i10, i11, floor)) {
            return Build.VERSION.SDK_INT < 24 || achievableFrameRatesFor == null || floor <= ((Double) achievableFrameRatesFor.getUpper()).doubleValue();
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0024, code lost:
    
        if ("Nexus 10".equals(r3) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
    
        if ("OMX.Exynos.AVC.Decoder.secure".equals(r11) == false) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C10762n m17255i(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z8, boolean z9, boolean z10, boolean z11) {
        boolean z12;
        boolean z13;
        String str4;
        if (codecCapabilities != null && codecCapabilities.isFeatureSupported("adaptive-playback")) {
            if (Build.VERSION.SDK_INT <= 22) {
                String str5 = Build.MODEL;
                if (!"ODROID-XU3".equals(str5)) {
                }
                if (!"OMX.Exynos.AVC.Decoder".equals(str)) {
                }
            }
            z12 = true;
            if (codecCapabilities != null) {
                codecCapabilities.isFeatureSupported("tunneled-playback");
            }
            boolean z14 = !z11 || (codecCapabilities != null && codecCapabilities.isFeatureSupported("secure-playback"));
            if (Build.VERSION.SDK_INT >= 35 && codecCapabilities != null && codecCapabilities.isFeatureSupported("detached-surface")) {
                str4 = Build.MANUFACTURER;
                if (!str4.equals("Xiaomi") && !str4.equals("OPPO") && !str4.equals("realme") && !str4.equals("motorola") && !str4.equals("LENOVO")) {
                    z13 = true;
                    return new C10762n(str, str2, str3, codecCapabilities, z8, z9, z10, z12, z14, z13);
                }
            }
            z13 = false;
            return new C10762n(str, str2, str3, codecCapabilities, z8, z9, z10, z12, z14, z13);
        }
        z12 = false;
        if (codecCapabilities != null) {
        }
        if (z11) {
        }
        if (Build.VERSION.SDK_INT >= 35) {
            str4 = Build.MANUFACTURER;
            if (!str4.equals("Xiaomi")) {
                z13 = true;
                return new C10762n(str, str2, str3, codecCapabilities, z8, z9, z10, z12, z14, z13);
            }
        }
        z13 = false;
        return new C10762n(str, str2, str3, codecCapabilities, z8, z9, z10, z12, z14, z13);
    }

    /* renamed from: b */
    public final C7438h m17256b(C4711s c4711s, C4711s c4711s2) {
        C4711s c4711s3;
        C4711s c4711s4;
        int i8;
        int i9 = !Objects.equals(c4711s.f18564n, c4711s2.f18564n) ? 8 : 0;
        if (this.f45762i) {
            if (c4711s.f18576z != c4711s2.f18576z) {
                i9 |= 1024;
            }
            boolean z8 = (c4711s.f18571u == c4711s2.f18571u && c4711s.f18572v == c4711s2.f18572v) ? false : true;
            if (!this.f45758e && z8) {
                i9 |= Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
            }
            C4689h c4689h = c4711s.f18538D;
            boolean m7772f = C4689h.m7772f(c4689h);
            C4689h c4689h2 = c4711s2.f18538D;
            if ((!m7772f || !C4689h.m7772f(c4689h2)) && !Objects.equals(c4689h, c4689h2)) {
                i9 |= 2048;
            }
            if (Build.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(this.f45754a) && !c4711s.m7812c(c4711s2)) {
                i9 |= 2;
            }
            int i10 = c4711s.f18573w;
            if (i10 != -1 && (i8 = c4711s.f18574x) != -1 && i10 == c4711s2.f18573w && i8 == c4711s2.f18574x && z8) {
                i9 |= 2;
            }
            if (i9 == 0) {
                return new C7438h(this.f45754a, c4711s, c4711s2, c4711s.m7812c(c4711s2) ? 3 : 2, 0);
            }
            c4711s3 = c4711s;
            c4711s4 = c4711s2;
        } else {
            c4711s3 = c4711s;
            c4711s4 = c4711s2;
            if (c4711s3.f18540F != c4711s4.f18540F) {
                i9 |= 4096;
            }
            if (c4711s3.f18541G != c4711s4.f18541G) {
                i9 |= 8192;
            }
            if (c4711s3.f18542H != c4711s4.f18542H) {
                i9 |= 16384;
            }
            String str = this.f45755b;
            if (i9 == 0 && "audio/mp4a-latm".equals(str)) {
                HashMap hashMap = AbstractC10773y.f45847a;
                Pair m9368c = AbstractC5623f.m9368c(c4711s3);
                Pair m9368c2 = AbstractC5623f.m9368c(c4711s4);
                if (m9368c != null && m9368c2 != null) {
                    int intValue = ((Integer) m9368c.first).intValue();
                    int intValue2 = ((Integer) m9368c2.first).intValue();
                    if (intValue == 42 && intValue2 == 42) {
                        return new C7438h(this.f45754a, c4711s3, c4711s4, 3, 0);
                    }
                }
            }
            if (!c4711s3.m7812c(c4711s4)) {
                i9 |= 32;
            }
            if ("audio/opus".equals(str)) {
                i9 |= 2;
            }
            if (i9 == 0) {
                return new C7438h(this.f45754a, c4711s3, c4711s4, 1, 0);
            }
        }
        return new C7438h(this.f45754a, c4711s3, c4711s4, 0, i9);
    }

    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0123  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m17257c(C4711s c4711s, boolean z8) {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        Pair pair;
        String str;
        Pair m9369d;
        boolean[] zArr;
        int i8 = 4;
        int i9 = 3;
        HashMap hashMap = AbstractC10773y.f45847a;
        Pair m9368c = AbstractC5623f.m9368c(c4711s);
        String str2 = this.f45756c;
        String str3 = c4711s.f18564n;
        if (str3 != null && str3.equals("video/mv-hevc")) {
            String m7742q = AbstractC4668T.m7742q(str2);
            if (m7742q.equals("video/mv-hevc")) {
                return true;
            }
            if (m7742q.equals("video/hevc")) {
                List list = c4711s.f18567q;
                int i10 = 0;
                loop0: while (true) {
                    if (i10 >= list.size()) {
                        pair = null;
                        str = null;
                        break;
                    }
                    byte[] bArr = (byte[]) list.get(i10);
                    int length = bArr.length;
                    if (length > i9) {
                        boolean[] zArr2 = new boolean[i9];
                        C8316O c8316o = AbstractC8318Q.f35904n;
                        AbstractC8367u.m13979g(i8, "initialCapacity");
                        Object[] objArr = new Object[i8];
                        int i11 = 0;
                        int i12 = 0;
                        while (i11 < bArr.length) {
                            int m9534b = AbstractC5735p.m9534b(bArr, i11, bArr.length, zArr2);
                            if (m9534b != bArr.length) {
                                Integer valueOf = Integer.valueOf(m9534b);
                                int i13 = i12 + 1;
                                int m13903g = AbstractC8312K.m13903g(objArr.length, i13);
                                zArr = zArr2;
                                if (m13903g > objArr.length) {
                                    objArr = Arrays.copyOf(objArr, m13903g);
                                }
                                objArr[i12] = valueOf;
                                i12 = i13;
                            } else {
                                zArr = zArr2;
                            }
                            i11 = m9534b + 3;
                            zArr2 = zArr;
                        }
                        C8354n0 m13920n = AbstractC8318Q.m13920n(i12, objArr);
                        for (int i14 = 0; i14 < m13920n.f35982p; i14++) {
                            if (((Integer) m13920n.get(i14)).intValue() + 3 < length) {
                                C1726K c1726k = new C1726K(bArr, ((Integer) m13920n.get(i14)).intValue() + 3, length);
                                C1228m m9537e = AbstractC5735p.m9537e(c1726k);
                                if (m9537e.f4216a == 33 && m9537e.f4217b == 0) {
                                    c1726k.m3787t(4);
                                    int m3776i = c1726k.m3776i(3);
                                    c1726k.m3786s();
                                    pair = null;
                                    C5728i m9538f = AbstractC5735p.m9538f(c1726k, true, m3776i, null);
                                    str = AbstractC5623f.m9367b(m9538f.f22690a, m9538f.f22692c, m9538f.f22693d, m9538f.f22695f, m9538f.f22691b, m9538f.f22694e);
                                    break loop0;
                                }
                            }
                        }
                    }
                    i10++;
                    i8 = 4;
                    i9 = 3;
                }
                if (str == null) {
                    m9369d = pair;
                } else {
                    String trim = str.trim();
                    String str4 = AbstractC5617G.f22445a;
                    m9369d = AbstractC5623f.m9369d(str, trim.split("\\.", -1), c4711s.f18538D);
                }
                m9368c = m9369d;
                if (m9368c != null) {
                    return true;
                }
                int intValue = ((Integer) m9368c.first).intValue();
                int intValue2 = ((Integer) m9368c.second).intValue();
                boolean equals = "video/dolby-vision".equals(str3);
                String str5 = this.f45755b;
                if (equals) {
                    str5.getClass();
                    switch (str5) {
                        case "video/av01":
                        case "video/hevc":
                            intValue = 2;
                            break;
                        case "video/avc":
                            intValue = 8;
                            break;
                    }
                    intValue2 = 0;
                }
                if (!this.f45762i && intValue != 42) {
                    return true;
                }
                MediaCodecInfo.CodecCapabilities codecCapabilities = this.f45757d;
                if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                }
                if (Build.VERSION.SDK_INT <= 23 && "video/x-vnd.on2.vp9".equals(str5) && codecProfileLevelArr.length == 0) {
                    int intValue3 = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : videoCapabilities.getBitrateRange().getUpper().intValue();
                    int i15 = intValue3 >= 180000000 ? 1024 : intValue3 >= 120000000 ? Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN : intValue3 >= 60000000 ? 256 : intValue3 >= 30000000 ? 128 : intValue3 >= 18000000 ? 64 : intValue3 >= 12000000 ? 32 : intValue3 >= 7200000 ? 16 : intValue3 >= 3600000 ? 8 : intValue3 >= 1800000 ? 4 : intValue3 >= 800000 ? 2 : 1;
                    MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
                    codecProfileLevel.profile = 1;
                    codecProfileLevel.level = i15;
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
                }
                for (MediaCodecInfo.CodecProfileLevel codecProfileLevel2 : codecProfileLevelArr) {
                    if (codecProfileLevel2.profile == intValue && (codecProfileLevel2.level >= intValue2 || !z8)) {
                        if (!"video/hevc".equals(str5) || 2 != intValue) {
                            return true;
                        }
                        String str6 = Build.DEVICE;
                        if (!"sailfish".equals(str6) && !"marlin".equals(str6)) {
                            return true;
                        }
                    }
                }
                m17262h("codec.profileLevel, " + c4711s.f18561k + ", " + str2);
                return false;
            }
        }
        if (m9368c != null) {
        }
    }

    /* renamed from: d */
    public final boolean m17258d(C4711s c4711s) {
        return (Objects.equals(c4711s.f18564n, "audio/flac") && c4711s.f18542H == 22 && Build.VERSION.SDK_INT < 34 && this.f45754a.equals("c2.android.flac.decoder")) ? false : true;
    }

    /* renamed from: e */
    public final boolean m17259e(C4711s c4711s) {
        int i8;
        String str = c4711s.f18564n;
        String str2 = this.f45755b;
        if (!(str2.equals(str) || str2.equals(AbstractC10773y.m17328b(c4711s))) || !m17257c(c4711s, true) || !m17258d(c4711s)) {
            return false;
        }
        if (this.f45762i) {
            int i9 = c4711s.f18571u;
            if (i9 > 0 && (i8 = c4711s.f18572v) > 0) {
                return m17261g(c4711s.f18575y, i9, i8);
            }
        } else {
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.f45757d;
            int i10 = c4711s.f18541G;
            if (i10 != -1) {
                if (codecCapabilities == null) {
                    m17262h("sampleRate.caps");
                    return false;
                }
                MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities == null) {
                    m17262h("sampleRate.aCaps");
                    return false;
                }
                if (!audioCapabilities.isSampleRateSupported(i10)) {
                    m17262h("sampleRate.support, " + i10);
                    return false;
                }
            }
            int i11 = c4711s.f18540F;
            if (i11 != -1) {
                if (codecCapabilities == null) {
                    m17262h("channelCount.caps");
                    return false;
                }
                MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities2 == null) {
                    m17262h("channelCount.aCaps");
                    return false;
                }
                int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
                if (maxInputChannelCount <= 1 && ((Build.VERSION.SDK_INT < 26 || maxInputChannelCount <= 0) && !"audio/mpeg".equals(str2) && !"audio/3gpp".equals(str2) && !"audio/amr-wb".equals(str2) && !"audio/mp4a-latm".equals(str2) && !"audio/vorbis".equals(str2) && !"audio/opus".equals(str2) && !"audio/raw".equals(str2) && !"audio/flac".equals(str2) && !"audio/g711-alaw".equals(str2) && !"audio/g711-mlaw".equals(str2) && !"audio/gsm".equals(str2))) {
                    int i12 = "audio/ac3".equals(str2) ? 6 : "audio/eac3".equals(str2) ? 16 : 30;
                    AbstractC5622e.m9364k("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + this.f45754a + ", [" + maxInputChannelCount + " to " + i12 + "]");
                    maxInputChannelCount = i12;
                }
                if (maxInputChannelCount < i11) {
                    m17262h("channelCount.support, " + i11);
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: f */
    public final boolean m17260f(C4711s c4711s) {
        if (this.f45762i) {
            return this.f45758e;
        }
        HashMap hashMap = AbstractC10773y.f45847a;
        Pair m9368c = AbstractC5623f.m9368c(c4711s);
        return m9368c != null && ((Integer) m9368c.first).intValue() == 42;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0030, code lost:
    
        r4 = r1.getSupportedPerformancePoints();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0088, code lost:
    
        if (r2 == false) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008f  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m17261g(double d8, int i8, int i9) {
        char c6;
        Boolean bool;
        List supportedPerformancePoints;
        boolean z8;
        boolean covers;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f45757d;
        if (codecCapabilities == null) {
            m17262h("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            m17262h("sizeAndRate.vCaps");
            return false;
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            if (i10 >= 29 && (((bool = AbstractC6773z.f27198a) == null || !bool.booleanValue()) && supportedPerformancePoints != null && !supportedPerformancePoints.isEmpty())) {
                AbstractC10520b.m16980h();
                MediaCodecInfo.VideoCapabilities.PerformancePoint m16977e = AbstractC10520b.m16977e(i8, i9, (int) d8);
                int i11 = 0;
                while (true) {
                    if (i11 >= supportedPerformancePoints.size()) {
                        c6 = 1;
                        break;
                    }
                    covers = AbstractC10520b.m16978f(supportedPerformancePoints.get(i11)).covers(m16977e);
                    if (covers) {
                        c6 = 2;
                        break;
                    }
                    i11++;
                }
                if (c6 == 1 && AbstractC6773z.f27198a == null) {
                    if (i10 < 35) {
                        int m11942K = AbstractC6689e.m11942K(false);
                        int m11942K2 = AbstractC6689e.m11942K(true);
                        if (m11942K == 0 || (m11942K2 != 0 ? m11942K != 2 || m11942K2 != 2 : m11942K != 2)) {
                            z8 = true;
                            AbstractC6773z.f27198a = Boolean.valueOf(z8);
                        }
                    }
                    z8 = false;
                    AbstractC6773z.f27198a = Boolean.valueOf(z8);
                }
                if (c6 != 2) {
                    if (c6 == 1) {
                        StringBuilder m517r = AbstractC0203L.m517r(i8, i9, "sizeAndRate.cover, ", "x", "@");
                        m517r.append(d8);
                        m17262h(m517r.toString());
                        return false;
                    }
                }
                return true;
            }
            c6 = 0;
            if (c6 != 2) {
            }
            return true;
        }
        if (!m17254a(videoCapabilities, i8, i9, d8)) {
            if (i8 < i9) {
                String str = this.f45754a;
                if ((!"OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(Build.DEVICE)) && m17254a(videoCapabilities, i9, i8, d8)) {
                    StringBuilder m517r2 = AbstractC0203L.m517r(i8, i9, "sizeAndRate.rotated, ", "x", "@");
                    m517r2.append(d8);
                    StringBuilder m519t = AbstractC0203L.m519t("AssumedSupport [", m517r2.toString(), "] [", str, ", ");
                    m519t.append(this.f45755b);
                    m519t.append("] [");
                    m519t.append(AbstractC5617G.f22445a);
                    m519t.append("]");
                    AbstractC5622e.m9355b("MediaCodecInfo", m519t.toString());
                    return true;
                }
            }
            StringBuilder m517r3 = AbstractC0203L.m517r(i8, i9, "sizeAndRate.support, ", "x", "@");
            m517r3.append(d8);
            m17262h(m517r3.toString());
            return false;
        }
        return true;
    }

    /* renamed from: h */
    public final void m17262h(String str) {
        StringBuilder m8452w = AbstractC5147m.m8452w("NoSupport [", str, "] [");
        m8452w.append(this.f45754a);
        m8452w.append(", ");
        m8452w.append(this.f45755b);
        m8452w.append("] [");
        m8452w.append(AbstractC5617G.f22445a);
        m8452w.append("]");
        AbstractC5622e.m9355b("MediaCodecInfo", m8452w.toString());
    }

    public final String toString() {
        return this.f45754a;
    }
}
