package p411v3;

import android.media.CamcorderProfile;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.util.Range;
import android.util.Size;
import com.google.android.gms.internal.cast.AbstractC6581D;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
import p172U1.C4689h;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8316O;
import p301i6.C8345j;
import p301i6.C8353n;
import p301i6.C8354n0;
import p301i6.C8361r;

/* renamed from: v3.I */
/* loaded from: classes3.dex */
public abstract class AbstractC11473I {

    /* renamed from: a */
    public static final C8361r f48724a = new C8361r();

    /* renamed from: a */
    public static int m18712a(int i8, int i9) {
        if (i8 % 10 != 1) {
            return Math.round(i8 / i9) * i9;
        }
        return (int) (Math.floor(i8 / i9) * i9);
    }

    /* renamed from: b */
    public static int m18713b(MediaCodecInfo mediaCodecInfo, String str, int i8) {
        int i9 = -1;
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : mediaCodecInfo.getCapabilitiesForType(str).profileLevels) {
            if (codecProfileLevel.profile == i8) {
                i9 = Math.max(i9, codecProfileLevel.level);
            }
        }
        return i9;
    }

    /* renamed from: c */
    public static int m18714c(MediaCodecInfo mediaCodecInfo, String str, int i8) {
        MediaCodecInfo.AudioCapabilities audioCapabilities = mediaCodecInfo.getCapabilitiesForType(str).getAudioCapabilities();
        audioCapabilities.getClass();
        int[] supportedSampleRates = audioCapabilities.getSupportedSampleRates();
        int i9 = 0;
        int i10 = Integer.MAX_VALUE;
        if (supportedSampleRates != null) {
            int length = supportedSampleRates.length;
            while (i9 < length) {
                int i11 = supportedSampleRates[i9];
                if (Math.abs(i11 - i8) < Math.abs(i10 - i8)) {
                    i10 = i11;
                }
                i9++;
            }
            return i10;
        }
        Range<Integer>[] supportedSampleRateRanges = audioCapabilities.getSupportedSampleRateRanges();
        int length2 = supportedSampleRateRanges.length;
        while (i9 < length2) {
            int intValue = supportedSampleRateRanges[i9].clamp(Integer.valueOf(i8)).intValue();
            if (Math.abs(intValue - i8) < Math.abs(i10 - i8)) {
                i10 = intValue;
            }
            i9++;
        }
        return i10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0036, code lost:
    
        if (r8.equals("video/hevc") == false) goto L4;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C8354n0 m18715d(int i8, String str) {
        str.getClass();
        char c6 = 2;
        switch (str.hashCode()) {
            case -1851077871:
                if (str.equals("video/dolby-vision")) {
                    c6 = 0;
                    break;
                }
                c6 = 65535;
                break;
            case -1662735862:
                if (str.equals("video/av01")) {
                    c6 = 1;
                    break;
                }
                c6 = 65535;
                break;
            case -1662541442:
                break;
            case 1331836730:
                if (str.equals("video/avc")) {
                    c6 = 3;
                    break;
                }
                c6 = 65535;
                break;
            case 1599127257:
                if (str.equals("video/x-vnd.on2.vp9")) {
                    c6 = 4;
                    break;
                }
                c6 = 65535;
                break;
            default:
                c6 = 65535;
                break;
        }
        switch (c6) {
            case 0:
                if (i8 == 7) {
                    return AbstractC8318Q.m13924t(256);
                }
                break;
            case 1:
                if (i8 == 7) {
                    return AbstractC8318Q.m13924t(2);
                }
                if (i8 == 6) {
                    return AbstractC8318Q.m13924t(4096);
                }
                break;
            case 2:
                if (i8 == 7) {
                    return AbstractC8318Q.m13924t(2);
                }
                if (i8 == 6) {
                    return AbstractC8318Q.m13924t(4096);
                }
                break;
            case 3:
                if (i8 == 7) {
                    return AbstractC8318Q.m13924t(16);
                }
                break;
            case 4:
                if (i8 == 7 || i8 == 6) {
                    return AbstractC8318Q.m13925u(4096, 8192);
                }
        }
        C8316O c8316o = AbstractC8318Q.f35904n;
        return C8354n0.f35980q;
    }

    /* renamed from: e */
    public static synchronized AbstractC8318Q m18716e(String str) {
        AbstractC8318Q m13922p;
        synchronized (AbstractC11473I.class) {
            m18721j();
            C8361r c8361r = f48724a;
            String m11801z = AbstractC6581D.m11801z(str);
            Collection collection = (Collection) c8361r.f35929p.get(m11801z);
            if (collection == null) {
                collection = c8361r.mo13947e();
            }
            List list = (List) collection;
            m13922p = AbstractC8318Q.m13922p(list instanceof RandomAccess ? new C8345j(c8361r, m11801z, list, null) : new C8353n(c8361r, m11801z, list, null));
        }
        return m13922p;
    }

    /* renamed from: f */
    public static C8354n0 m18717f(String str, C4689h c4689h) {
        boolean isAlias;
        if (Build.VERSION.SDK_INT < 33 || c4689h == null) {
            C8316O c8316o = AbstractC8318Q.f35904n;
            return C8354n0.f35980q;
        }
        AbstractC8318Q m18716e = m18716e(str);
        AbstractC8367u.m13979g(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i8 = 0;
        for (int i9 = 0; i9 < m18716e.size(); i9++) {
            MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) m18716e.get(i9);
            isAlias = mediaCodecInfo.isAlias();
            if (!isAlias && m18719h(mediaCodecInfo, str, c4689h)) {
                int i10 = i8 + 1;
                int m13903g = AbstractC8312K.m13903g(objArr.length, i10);
                if (m13903g > objArr.length) {
                    objArr = Arrays.copyOf(objArr, m13903g);
                }
                objArr[i8] = mediaCodecInfo;
                i8 = i10;
            }
        }
        return AbstractC8318Q.m13920n(i8, objArr);
    }

    /* renamed from: g */
    public static Size m18718g(MediaCodecInfo mediaCodecInfo, String str, int i8, int i9) {
        MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities();
        videoCapabilities.getClass();
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        int m18712a = m18712a(i8, widthAlignment);
        int m18712a2 = m18712a(i9, heightAlignment);
        if (m18720i(mediaCodecInfo, str, m18712a, m18712a2)) {
            return new Size(m18712a, m18712a2);
        }
        float[] fArr = {0.95f, 0.9f, 0.85f, 0.8f, 0.75f, 0.7f, 0.6666667f, 0.6f, 0.55f, 0.5f, 0.4f, 0.33333334f, 0.25f};
        for (int i10 = 0; i10 < 13; i10++) {
            float f8 = fArr[i10];
            int m18712a3 = m18712a(Math.round(i8 * f8), widthAlignment);
            int m18712a4 = m18712a(Math.round(i9 * f8), heightAlignment);
            if (m18720i(mediaCodecInfo, str, m18712a3, m18712a4)) {
                return new Size(m18712a3, m18712a4);
            }
        }
        int intValue = videoCapabilities.getSupportedHeightsFor(videoCapabilities.getSupportedWidths().clamp(Integer.valueOf(i8)).intValue()).clamp(Integer.valueOf(i9)).intValue();
        if (intValue != i9) {
            i8 = m18712a((int) Math.round((i8 * intValue) / i9), widthAlignment);
            i9 = m18712a(intValue, heightAlignment);
        }
        if (m18720i(mediaCodecInfo, str, i8, i9)) {
            return new Size(i8, i9);
        }
        return null;
    }

    /* renamed from: h */
    public static boolean m18719h(MediaCodecInfo mediaCodecInfo, String str, C4689h c4689h) {
        if (str.equals("video/dolby-vision") || mediaCodecInfo.getCapabilitiesForType(str).isFeatureSupported("hdr-editing") || (c4689h.f18349c == 7 && Build.VERSION.SDK_INT >= 35 && mediaCodecInfo.getCapabilitiesForType(str).isFeatureSupported("hlg-editing"))) {
            C8354n0 m18715d = m18715d(c4689h.f18349c, str);
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : mediaCodecInfo.getCapabilitiesForType(str).profileLevels) {
                if (m18715d.contains(Integer.valueOf(codecProfileLevel.profile))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: i */
    public static boolean m18720i(MediaCodecInfo mediaCodecInfo, String str, int i8, int i9) {
        MediaCodecInfo.VideoCapabilities videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities();
        videoCapabilities.getClass();
        if (videoCapabilities.isSizeSupported(i8, i9)) {
            return true;
        }
        if (i8 == 1920 && i9 == 1080) {
            return CamcorderProfile.hasProfile(6);
        }
        if (i8 == 3840 && i9 == 2160) {
            return CamcorderProfile.hasProfile(8);
        }
        return false;
    }

    /* renamed from: j */
    public static synchronized void m18721j() {
        synchronized (AbstractC11473I.class) {
            if (f48724a.f35930q == 0) {
                for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(0).getCodecInfos()) {
                    if (mediaCodecInfo.isEncoder()) {
                        for (String str : mediaCodecInfo.getSupportedTypes()) {
                            f48724a.m13949g(AbstractC6581D.m11801z(str), mediaCodecInfo);
                        }
                    }
                }
            }
        }
    }
}
