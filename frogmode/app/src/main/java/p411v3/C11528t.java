package p411v3;

import android.content.Context;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.util.Size;
import com.google.android.gms.internal.cast.AbstractC6581D;
import java.util.ArrayList;
import java.util.Locale;
import p008B.AbstractC0203L;
import p078J.C1827Q0;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4689h;
import p172U1.C4709r;
import p172U1.C4711s;
import p199X1.AbstractC5619b;
import p241b7.AbstractC6437i;
import p292h6.InterfaceC7619e;
import p300i5.C8213r2;
import p301i6.AbstractC8318Q;
import p301i6.C8324X;
import p301i6.C8354n0;
import p301i6.C8361r;
import p317k2.C8991t;
import p349o.AbstractC10303E;

/* renamed from: v3.t */
/* loaded from: classes3.dex */
public final class C11528t implements InterfaceC11510k {

    /* renamed from: m */
    public final Context f49095m;

    /* renamed from: n */
    public final C11472H f49096n;

    /* renamed from: o */
    public final C11517n0 f49097o;

    /* renamed from: p */
    public final C11498e f49098p;

    /* renamed from: q */
    public final boolean f49099q;

    /* renamed from: r */
    public final int f49100r;

    public C11528t(Context context) {
        this.f49095m = context.getApplicationContext();
        this.f49096n = C11472H.f48723m;
        this.f49097o = C11517n0.f49012l;
        this.f49098p = C11498e.f48843m;
        this.f49099q = true;
        this.f49100r = -2000;
    }

    /* renamed from: a */
    public static C11478N m18806a(C4711s c4711s, String str) {
        return C11478N.m18734c(new IllegalArgumentException(str), 4003, new C8213r2(c4711s.toString(), null, AbstractC4668T.m7741p(c4711s.f18564n), false));
    }

    /* renamed from: b */
    public static C11478N m18807b(C4711s c4711s, boolean z8) {
        String str;
        if (z8) {
            C4689h c4689h = c4711s.f18538D;
            if (C4689h.m7773g(c4689h)) {
                str = "No MIME type is supported by both encoder and muxer. Requested HDR colorInfo: " + c4689h;
                return C11478N.m18734c(new IllegalArgumentException(str), 4003, new C8213r2(c4711s.toString(), null, z8, false));
            }
        }
        str = "No MIME type is supported by both encoder and muxer.";
        return C11478N.m18734c(new IllegalArgumentException(str), 4003, new C8213r2(c4711s.toString(), null, z8, false));
    }

    /* renamed from: c */
    public static AbstractC8318Q m18808c(AbstractC8318Q abstractC8318Q, InterfaceC11529u interfaceC11529u) {
        ArrayList arrayList = new ArrayList(abstractC8318Q.size());
        int i8 = Integer.MAX_VALUE;
        for (int i9 = 0; i9 < abstractC8318Q.size(); i9++) {
            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) abstractC8318Q.get(i9);
            int mo3878a = interfaceC11529u.mo3878a(mediaCodecInfo);
            if (mo3878a != Integer.MAX_VALUE) {
                if (mo3878a < i8) {
                    arrayList.clear();
                    arrayList.add(mediaCodecInfo);
                    i8 = mo3878a;
                } else if (mo3878a == i8) {
                    arrayList.add(mediaCodecInfo);
                }
            }
        }
        return AbstractC8318Q.m13922p(arrayList);
    }

    @Override // p411v3.InterfaceC11510k
    /* renamed from: d */
    public boolean mo16229d() {
        return !this.f49098p.equals(C11498e.f48843m);
    }

    @Override // p411v3.InterfaceC11510k
    /* renamed from: g */
    public boolean mo16231g() {
        return !this.f49097o.equals(C11517n0.f49012l);
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x03a0, code lost:
    
        if (r5.equals("T603") != false) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x028d, code lost:
    
        if (r15.equals("TC77") == false) goto L114;
     */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x01ac  */
    @Override // p411v3.InterfaceC11510k
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C11520p mo16233i(C4711s c4711s, LogSessionId logSessionId) {
        double d8;
        int i8;
        int i9;
        C11530v c11530v;
        int i10;
        int i11;
        int i12;
        String m16467u;
        int i13;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        int i14;
        C4711s c4711s2 = c4711s;
        if (c4711s2.f18575y == -1.0f || (Build.VERSION.SDK_INT < 30 && Build.DEVICE.equals("joyeuse"))) {
            C4709r m7810a = c4711s2.m7810a();
            m7810a.f18491x = 30.0f;
            c4711s2 = new C4711s(m7810a);
        }
        final String str8 = c4711s2.f18564n;
        if (str8 == null) {
            throw m18807b(c4711s2, true);
        }
        int i15 = c4711s2.f18571u;
        AbstractC3489c.m6489z(i15 != -1);
        int i16 = c4711s2.f18572v;
        AbstractC3489c.m6489z(i16 != -1);
        AbstractC3489c.m6489z(c4711s2.f18576z == 0);
        AbstractC3489c.m6427G(this.f49096n);
        AbstractC8318Q m18716e = AbstractC11473I.m18716e(str8);
        InterfaceC7619e interfaceC7619e = new InterfaceC7619e() { // from class: v3.G
            @Override // p292h6.InterfaceC7619e
            public final boolean apply(Object obj) {
                boolean z8;
                boolean isHardwareAccelerated;
                MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) obj;
                C8361r c8361r = AbstractC11473I.f48724a;
                int i17 = Build.VERSION.SDK_INT;
                if (i17 >= 29) {
                    isHardwareAccelerated = mediaCodecInfo.isHardwareAccelerated();
                    return isHardwareAccelerated;
                }
                if (i17 >= 29) {
                    z8 = mediaCodecInfo.isSoftwareOnly();
                } else {
                    if (!AbstractC4668T.m7737l(str8)) {
                        String m11801z = AbstractC6581D.m11801z(mediaCodecInfo.getName());
                        if (m11801z.startsWith("arc.") || (!m11801z.startsWith("omx.google.") && !m11801z.startsWith("omx.ffmpeg.") && ((!m11801z.startsWith("omx.sec.") || !m11801z.contains(".sw.")) && !m11801z.equals("omx.qcom.video.decoder.hevcswvdec") && !m11801z.startsWith("c2.android.") && !m11801z.startsWith("c2.google.") && (m11801z.startsWith("omx.") || m11801z.startsWith("c2."))))) {
                            z8 = false;
                        }
                    }
                    z8 = true;
                }
                return !z8;
            }
        };
        m18716e.getClass();
        AbstractC8318Q m13921o = AbstractC8318Q.m13921o(new C8324X(m18716e, interfaceC7619e));
        if (!m13921o.isEmpty()) {
            m18716e = m13921o;
        }
        boolean isEmpty = m18716e.isEmpty();
        boolean z8 = this.f49099q;
        C4689h c4689h = c4711s2.f18538D;
        if (isEmpty) {
            c11530v = null;
        } else {
            C11517n0 c11517n0 = this.f49097o;
            if (z8) {
                d8 = 0.07d;
                AbstractC8318Q m13922p = (Build.VERSION.SDK_INT < 33 || !C4689h.m7773g(c4689h)) ? AbstractC8318Q.m13922p(m18716e) : m18808c(m18716e, new C11526s(str8, 0, c4689h));
                if (!m13922p.isEmpty()) {
                    AbstractC8318Q m18808c = m18808c(m13922p, new C1827Q0(str8, i15, i16));
                    if (!m18808c.isEmpty()) {
                        Size m18718g = AbstractC11473I.m18718g((MediaCodecInfo) m18808c.get(0), str8, i15, i16);
                        m18718g.getClass();
                        final int i17 = c11517n0.f49013a;
                        if (i17 == -1 && (i17 = c4711s2.f18558h) == -1) {
                            i17 = (int) (m18718g.getHeight() * m18718g.getWidth() * c4711s2.f18575y * 0.07d * 2.0d);
                        }
                        final int i18 = 0;
                        AbstractC8318Q m18808c2 = m18808c(m18808c, new InterfaceC11529u() { // from class: v3.r
                            @Override // p411v3.InterfaceC11529u
                            /* renamed from: a */
                            public final int mo3878a(MediaCodecInfo mediaCodecInfo) {
                                int i19 = i17;
                                String str9 = str8;
                                switch (i18) {
                                    case 0:
                                        C8361r c8361r = AbstractC11473I.f48724a;
                                        MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str9).getVideoCapabilities();
                                        videoCapabilities.getClass();
                                        return Math.abs(videoCapabilities.getBitrateRange().clamp(Integer.valueOf(i19)).intValue() - i19);
                                    default:
                                        C8361r c8361r2 = AbstractC11473I.f48724a;
                                        MediaCodecInfo.EncoderCapabilities encoderCapabilities = mediaCodecInfo.getCapabilitiesForType(str9).getEncoderCapabilities();
                                        encoderCapabilities.getClass();
                                        return encoderCapabilities.isBitrateModeSupported(i19) ? 0 : Integer.MAX_VALUE;
                                }
                            }
                        });
                        if (!m18808c2.isEmpty()) {
                            final int i19 = c11517n0.f49014b;
                            final int i20 = 1;
                            AbstractC8318Q m18808c3 = m18808c(m18808c2, new InterfaceC11529u() { // from class: v3.r
                                @Override // p411v3.InterfaceC11529u
                                /* renamed from: a */
                                public final int mo3878a(MediaCodecInfo mediaCodecInfo) {
                                    int i192 = i19;
                                    String str9 = str8;
                                    switch (i20) {
                                        case 0:
                                            C8361r c8361r = AbstractC11473I.f48724a;
                                            MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str9).getVideoCapabilities();
                                            videoCapabilities.getClass();
                                            return Math.abs(videoCapabilities.getBitrateRange().clamp(Integer.valueOf(i192)).intValue() - i192);
                                        default:
                                            C8361r c8361r2 = AbstractC11473I.f48724a;
                                            MediaCodecInfo.EncoderCapabilities encoderCapabilities = mediaCodecInfo.getCapabilitiesForType(str9).getEncoderCapabilities();
                                            encoderCapabilities.getClass();
                                            return encoderCapabilities.isBitrateModeSupported(i192) ? 0 : Integer.MAX_VALUE;
                                    }
                                }
                            });
                            if (!m18808c3.isEmpty()) {
                                C4709r m7810a2 = c4711s2.m7810a();
                                m7810a2.f18480m = AbstractC4668T.m7742q(str8);
                                m7810a2.f18487t = m18718g.getWidth();
                                m7810a2.f18488u = m18718g.getHeight();
                                MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) m18808c3.get(0);
                                MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str8).getVideoCapabilities();
                                videoCapabilities.getClass();
                                int intValue = videoCapabilities.getBitrateRange().clamp(Integer.valueOf(i17)).intValue();
                                m7810a2.f18475h = intValue;
                                int i21 = c11517n0.f49015c;
                                if (i21 == -1 || (i10 = c11517n0.f49016d) == -1 || i10 > AbstractC11473I.m18713b(mediaCodecInfo, str8, i21)) {
                                    i8 = -1;
                                    i9 = -1;
                                } else {
                                    i8 = i21;
                                    i9 = i10;
                                }
                                c11530v = new C11530v(mediaCodecInfo, new C4711s(m7810a2), new C11517n0(intValue, c11517n0.f49014b, i8, i9, c11517n0.f49017e, c11517n0.f49018f, c11517n0.f49019g, c11517n0.f49020h, c11517n0.f49021i, c11517n0.f49022j, c11517n0.f49023k));
                                if (c11530v == null) {
                                    throw m18806a(c4711s2, "The requested video encoding format is not supported.");
                                }
                                C4711s c4711s3 = (C4711s) c11530v.f37639o;
                                String str9 = c4711s3.f18564n;
                                str9.getClass();
                                C11517n0 c11517n02 = c11530v.f49101p;
                                if (z8) {
                                    i11 = c11517n02.f49013a;
                                } else {
                                    i11 = c11517n02.f49013a;
                                    if (i11 == -1 && (i11 = c4711s3.f18558h) == -1) {
                                        i11 = (int) (c4711s3.f18571u * c4711s3.f18572v * c4711s3.f18575y * d8 * 2.0d);
                                    }
                                }
                                C4709r m7810a3 = c4711s3.m7810a();
                                m7810a3.f18475h = i11;
                                C4711s c4711s4 = new C4711s(m7810a3);
                                MediaFormat m9339l = AbstractC5619b.m9339l(c4711s4);
                                m9339l.setInteger("bitrate-mode", c11517n02.f49014b);
                                m9339l.setInteger("frame-rate", Math.round(c4711s4.f18575y));
                                int i22 = c11517n02.f49015c;
                                if (i22 != -1 && (i14 = c11517n02.f49016d) != -1 && Build.VERSION.SDK_INT >= 24) {
                                    m9339l.setInteger("profile", i22);
                                    m9339l.setInteger("level", i14);
                                } else if (Build.VERSION.SDK_INT >= 24 && C4689h.m7773g(c4689h)) {
                                    c4689h.getClass();
                                    m9339l.setInteger("profile", ((Integer) AbstractC11473I.m18715d(c4689h.f18349c, str9).get(0)).intValue());
                                }
                                boolean equals = str9.equals("video/avc");
                                MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) c11530v.f37638n;
                                if (equals) {
                                    int i23 = Build.VERSION.SDK_INT;
                                    int i24 = 8;
                                    if (i23 >= 29) {
                                        if (c4689h != null) {
                                            C8354n0 m18715d = AbstractC11473I.m18715d(c4689h.f18349c, "video/avc");
                                            if (!m18715d.isEmpty()) {
                                                i24 = ((Integer) m18715d.get(0)).intValue();
                                            }
                                        }
                                        int m18713b = AbstractC11473I.m18713b(mediaCodecInfo2, "video/avc", i24);
                                        if (m18713b != -1) {
                                            m9339l.setInteger("profile", i24);
                                            if (!m9339l.containsKey("level")) {
                                                m9339l.setInteger("level", m18713b);
                                            }
                                        }
                                    } else {
                                        if (i23 >= 26) {
                                            if (i23 == 27) {
                                                String str10 = Build.DEVICE;
                                                if (!str10.equals("ASUS_X00T_3")) {
                                                }
                                            }
                                            int m18713b2 = AbstractC11473I.m18713b(mediaCodecInfo2, "video/avc", 8);
                                            if (m18713b2 != -1) {
                                                m9339l.setInteger("profile", 8);
                                                if (!m9339l.containsKey("level")) {
                                                    m9339l.setInteger("level", m18713b2);
                                                }
                                                m9339l.setInteger("latency", 1);
                                            }
                                        }
                                        if (i23 >= 24) {
                                            int m18713b3 = AbstractC11473I.m18713b(mediaCodecInfo2, "video/avc", 1);
                                            AbstractC3489c.m6426F(m18713b3 != -1);
                                            m9339l.setInteger("profile", 1);
                                            if (!m9339l.containsKey("level")) {
                                                m9339l.setInteger("level", m18713b3);
                                            }
                                        }
                                    }
                                }
                                int i25 = Build.VERSION.SDK_INT;
                                if (i25 < 31 || !C4689h.m7773g(c4689h)) {
                                    m9339l.setInteger("color-format", 2130708361);
                                } else {
                                    if (!AbstractC8318Q.m13922p(AbstractC6437i.m11048x(mediaCodecInfo2.getCapabilitiesForType(str9).colorFormats)).contains(2130750114)) {
                                        throw m18806a(c4711s2, "Encoding HDR is not supported on this device.");
                                    }
                                    m9339l.setInteger("color-format", 2130750114);
                                }
                                float f8 = c11517n02.f49017e;
                                if (i25 >= 25) {
                                    m9339l.setFloat("i-frame-interval", f8);
                                } else {
                                    m9339l.setInteger("i-frame-interval", (f8 <= 0.0f || f8 > 1.0f) ? (int) Math.floor(f8) : 1);
                                }
                                if (i25 >= 23) {
                                    int i26 = c11517n02.f49018f;
                                    int i27 = c11517n02.f49019g;
                                    if (i26 != -1 || i27 != -1) {
                                        if (i26 != -2) {
                                            m9339l.setInteger("operating-rate", i26);
                                        }
                                        if (i27 != -2) {
                                            m9339l.setInteger("priority", i27);
                                        }
                                    } else if (i25 >= 25) {
                                        m9339l.setInteger("priority", 1);
                                        if (i25 == 26) {
                                            m9339l.setInteger("operating-rate", 30);
                                        } else {
                                            if (i25 >= 31 && i25 <= 34) {
                                                str = Build.SOC_MODEL;
                                                if (!str.equals("SM8550")) {
                                                    str2 = Build.SOC_MODEL;
                                                    if (!str2.equals("SM7450")) {
                                                        str3 = Build.SOC_MODEL;
                                                        if (!str3.equals("SM6450")) {
                                                            str4 = Build.SOC_MODEL;
                                                            if (!str4.equals("SC9863A")) {
                                                                str5 = Build.SOC_MODEL;
                                                                if (!str5.equals("T612")) {
                                                                    str6 = Build.SOC_MODEL;
                                                                    if (!str6.equals("T606")) {
                                                                        str7 = Build.SOC_MODEL;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                m9339l.setInteger("operating-rate", 1000);
                                            }
                                            m9339l.setInteger("operating-rate", Integer.MAX_VALUE);
                                        }
                                    }
                                }
                                long j8 = c11517n02.f49020h;
                                if (j8 != -1) {
                                    m9339l.setLong("repeat-previous-frame-after", j8);
                                }
                                if (i25 >= 35) {
                                    m9339l.setInteger("importance", Math.max(0, -this.f49100r));
                                    if (logSessionId != null) {
                                        AbstractC6437i.m11024N(m9339l, logSessionId);
                                    }
                                }
                                if (i25 >= 29 && (i13 = c11517n02.f49021i) != -1) {
                                    m9339l.setInteger("max-bframes", i13);
                                }
                                if (i25 >= 29 && (i12 = c11517n02.f49022j) >= 0) {
                                    if (i12 == 0) {
                                        m16467u = "none";
                                    } else {
                                        int i28 = c11517n02.f49023k;
                                        if (i28 > 0) {
                                            Locale locale = Locale.ROOT;
                                            m16467u = AbstractC0203L.m509j(i12, i28, "android.generic.", "+");
                                        } else {
                                            Locale locale2 = Locale.ROOT;
                                            m16467u = AbstractC10303E.m16467u(i12, "android.generic.");
                                        }
                                    }
                                    m9339l.setString("ts-schema", m16467u);
                                }
                                return new C11520p(this.f49095m, c4711s4, m9339l, mediaCodecInfo2.getName(), false, null);
                            }
                        }
                    }
                }
                c11530v = null;
                if (c11530v == null) {
                }
            } else {
                c11530v = new C11530v((MediaCodecInfo) m18716e.get(0), c4711s2, c11517n0);
            }
        }
        d8 = 0.07d;
        if (c11530v == null) {
        }
    }

    @Override // p411v3.InterfaceC11510k
    /* renamed from: o */
    public C11520p mo16237o(C4711s c4711s, LogSessionId logSessionId) {
        int i8;
        C8991t c8991t;
        if (c4711s.f18560j == -1) {
            C4709r m7810a = c4711s.m7810a();
            m7810a.f18475h = 131072;
            c4711s = new C4711s(m7810a);
        }
        String str = c4711s.f18564n;
        if (str == null) {
            throw m18807b(c4711s, false);
        }
        MediaFormat m9339l = AbstractC5619b.m9339l(c4711s);
        AbstractC8318Q m18716e = AbstractC11473I.m18716e(str);
        if (m18716e.isEmpty()) {
            throw m18806a(c4711s, "No audio media codec found");
        }
        MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) m18716e.get(0);
        this.f49098p.getClass();
        if (this.f49099q) {
            if (m18716e.isEmpty()) {
                c8991t = null;
            } else {
                ArrayList arrayList = new ArrayList(m18716e.size());
                int i9 = 0;
                int i10 = Integer.MAX_VALUE;
                while (true) {
                    int size = m18716e.size();
                    i8 = c4711s.f18541G;
                    if (i9 >= size) {
                        break;
                    }
                    MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) m18716e.get(i9);
                    int abs = Math.abs(AbstractC11473I.m18714c(mediaCodecInfo2, str, i8) - i8);
                    if (abs != Integer.MAX_VALUE) {
                        if (abs < i10) {
                            arrayList.clear();
                            arrayList.add(mediaCodecInfo2);
                            i10 = abs;
                        } else if (abs == i10) {
                            arrayList.add(mediaCodecInfo2);
                        }
                    }
                    i9++;
                }
                MediaCodecInfo mediaCodecInfo3 = (MediaCodecInfo) AbstractC8318Q.m13922p(arrayList).get(0);
                int m18714c = AbstractC11473I.m18714c(mediaCodecInfo3, str, i8);
                C4709r m7810a2 = c4711s.m7810a();
                m7810a2.f18459F = m18714c;
                c8991t = new C8991t(mediaCodecInfo3, 12, new C4711s(m7810a2));
            }
            if (c8991t != null) {
                c4711s = (C4711s) c8991t.f37639o;
                m9339l = AbstractC5619b.m9339l(c4711s);
                mediaCodecInfo = (MediaCodecInfo) c8991t.f37638n;
            }
        }
        C4711s c4711s2 = c4711s;
        MediaFormat mediaFormat = m9339l;
        if (Build.VERSION.SDK_INT >= 35 && logSessionId != null) {
            AbstractC6437i.m11024N(mediaFormat, logSessionId);
        }
        return new C11520p(this.f49095m, c4711s2, mediaFormat, mediaCodecInfo.getName(), false, null);
    }

    public C11528t(C11528t c11528t) {
        this.f49095m = c11528t.f49095m;
        this.f49096n = c11528t.f49096n;
        this.f49097o = c11528t.f49097o;
        this.f49098p = c11528t.f49098p;
        this.f49099q = c11528t.f49099q;
        this.f49100r = c11528t.f49100r;
    }
}
