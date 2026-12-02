package p172U1;

import android.text.TextUtils;
import com.google.android.gms.internal.cast.AbstractC6581D;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p038E3.C0743D;
import p199X1.AbstractC5617G;

/* renamed from: U1.T */
/* loaded from: classes3.dex */
public abstract class AbstractC4668T {

    /* renamed from: a */
    public static final ArrayList f18237a = new ArrayList();

    /* renamed from: b */
    public static final Pattern f18238b = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    /* renamed from: a */
    public static boolean m7726a(String str, String str2) {
        C0743D m7732g;
        int m1604a;
        if (str == null) {
            return false;
        }
        switch (str) {
            case "audio/mp4a-latm":
                if (str2 != null && (m7732g = m7732g(str2)) != null && (m1604a = m7732g.m1604a()) != 0 && m1604a != 16) {
                }
                break;
        }
        return false;
    }

    /* renamed from: b */
    public static String m7727b(String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : AbstractC5617G.m9299i0(str)) {
            String m7730e = m7730e(str2);
            if (m7730e != null && m7737l(m7730e)) {
                return m7730e;
            }
        }
        return null;
    }

    /* renamed from: c */
    public static String m7728c(String str, String str2) {
        if (str != null && str2 != null) {
            String[] m9299i0 = AbstractC5617G.m9299i0(str);
            StringBuilder sb = new StringBuilder();
            for (String str3 : m9299i0) {
                if (str2.equals(m7730e(str3))) {
                    if (sb.length() > 0) {
                        sb.append(",");
                    }
                    sb.append(str3);
                }
            }
            if (sb.length() > 0) {
                return sb.toString();
            }
        }
        return null;
    }

    /* renamed from: d */
    public static int m7729d(String str, String str2) {
        C0743D m7732g;
        str.getClass();
        switch (str) {
            case "audio/eac3-joc":
                return 18;
            case "audio/vnd.dts.hd;profile=lbr":
                return 8;
            case "audio/vnd.dts":
                return 7;
            case "audio/mp4a-latm":
                if (str2 == null || (m7732g = m7732g(str2)) == null) {
                    return 0;
                }
                return m7732g.m1604a();
            case "audio/ac3":
                return 5;
            case "audio/ac4":
                return 17;
            case "audio/vnd.dts.uhd;profile=p2":
                return 30;
            case "audio/eac3":
                return 6;
            case "audio/mpeg":
                return 9;
            case "audio/opus":
                return 20;
            case "audio/vnd.dts.hd":
                return 8;
            case "audio/true-hd":
                return 14;
            default:
                return 0;
        }
    }

    /* renamed from: e */
    public static String m7730e(String str) {
        C0743D m7732g;
        String str2 = null;
        if (str != null) {
            String m11801z = AbstractC6581D.m11801z(str.trim());
            if (m11801z.startsWith("avc1") || m11801z.startsWith("avc3")) {
                return "video/avc";
            }
            if (m11801z.startsWith("hev1") || m11801z.startsWith("hvc1")) {
                return "video/hevc";
            }
            if (m11801z.startsWith("dvav") || m11801z.startsWith("dva1") || m11801z.startsWith("dvhe") || m11801z.startsWith("dvh1")) {
                return "video/dolby-vision";
            }
            if (m11801z.startsWith("av01")) {
                return "video/av01";
            }
            if (m11801z.startsWith("vp9") || m11801z.startsWith("vp09")) {
                return "video/x-vnd.on2.vp9";
            }
            if (m11801z.startsWith("vp8") || m11801z.startsWith("vp08")) {
                return "video/x-vnd.on2.vp8";
            }
            if (m11801z.startsWith("mp4a")) {
                if (m11801z.startsWith("mp4a.") && (m7732g = m7732g(m11801z)) != null) {
                    str2 = m7731f(m7732g.f2589a);
                }
                return str2 == null ? "audio/mp4a-latm" : str2;
            }
            if (m11801z.startsWith("mha1")) {
                return "audio/mha1";
            }
            if (m11801z.startsWith("mhm1")) {
                return "audio/mhm1";
            }
            if (m11801z.startsWith("ac-3") || m11801z.startsWith("dac3")) {
                return "audio/ac3";
            }
            if (m11801z.startsWith("ec-3") || m11801z.startsWith("dec3")) {
                return "audio/eac3";
            }
            if (m11801z.startsWith("ec+3")) {
                return "audio/eac3-joc";
            }
            if (m11801z.startsWith("ac-4") || m11801z.startsWith("dac4")) {
                return "audio/ac4";
            }
            if (m11801z.startsWith("dtsc")) {
                return "audio/vnd.dts";
            }
            if (m11801z.startsWith("dtse")) {
                return "audio/vnd.dts.hd;profile=lbr";
            }
            if (m11801z.startsWith("dtsh") || m11801z.startsWith("dtsl")) {
                return "audio/vnd.dts.hd";
            }
            if (m11801z.startsWith("dtsx")) {
                return "audio/vnd.dts.uhd;profile=p2";
            }
            if (m11801z.startsWith("opus")) {
                return "audio/opus";
            }
            if (m11801z.startsWith("vorbis")) {
                return "audio/vorbis";
            }
            if (m11801z.startsWith("flac")) {
                return "audio/flac";
            }
            if (m11801z.startsWith("stpp")) {
                return "application/ttml+xml";
            }
            if (m11801z.startsWith("wvtt")) {
                return "text/vtt";
            }
            if (m11801z.contains("cea708")) {
                return "application/cea-708";
            }
            if (m11801z.contains("eia608") || m11801z.contains("cea608")) {
                return "application/cea-608";
            }
            ArrayList arrayList = f18237a;
            if (arrayList.size() > 0) {
                arrayList.get(0).getClass();
                throw new ClassCastException();
            }
        }
        return null;
    }

    /* renamed from: f */
    public static String m7731f(int i8) {
        if (i8 == 32) {
            return "video/mp4v-es";
        }
        if (i8 == 33) {
            return "video/avc";
        }
        if (i8 == 35) {
            return "video/hevc";
        }
        if (i8 == 64) {
            return "audio/mp4a-latm";
        }
        if (i8 == 163) {
            return "video/wvc1";
        }
        if (i8 == 177) {
            return "video/x-vnd.on2.vp9";
        }
        if (i8 == 221) {
            return "audio/vorbis";
        }
        if (i8 == 165) {
            return "audio/ac3";
        }
        if (i8 == 166) {
            return "audio/eac3";
        }
        switch (i8) {
            case 96:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
                return "video/mpeg2";
            case 102:
            case 103:
            case 104:
                return "audio/mp4a-latm";
            case 105:
            case 107:
                return "audio/mpeg";
            case 106:
                return "video/mpeg";
            case 108:
                return "image/jpeg";
            default:
                switch (i8) {
                    case 169:
                    case 172:
                        return "audio/vnd.dts";
                    case 170:
                    case 171:
                        return "audio/vnd.dts.hd";
                    case 173:
                        return "audio/opus";
                    case 174:
                        return "audio/ac4";
                    default:
                        return null;
                }
        }
    }

    /* renamed from: g */
    public static C0743D m7732g(String str) {
        Matcher matcher = f18238b.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String group = matcher.group(1);
        group.getClass();
        String group2 = matcher.group(2);
        try {
            return new C0743D(Integer.parseInt(group, 16), group2 != null ? Integer.parseInt(group2) : 0);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* renamed from: h */
    public static String m7733h(String str) {
        int indexOf;
        if (str == null || (indexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, indexOf);
    }

    /* renamed from: i */
    public static int m7734i(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (m7737l(str)) {
            return 1;
        }
        if (m7741p(str)) {
            return 2;
        }
        if (m7740o(str)) {
            return 3;
        }
        if (m7739n(str)) {
            return 4;
        }
        if ("application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str)) {
            return 5;
        }
        if ("application/x-camera-motion".equals(str)) {
            return 6;
        }
        ArrayList arrayList = f18237a;
        if (arrayList.size() <= 0) {
            return -1;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    /* renamed from: j */
    public static int m7735j(String str) {
        return m7734i(m7730e(str));
    }

    /* renamed from: k */
    public static String m7736k(String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : AbstractC5617G.m9299i0(str)) {
            String m7730e = m7730e(str2);
            if (m7730e != null && m7741p(m7730e)) {
                return m7730e;
            }
        }
        return null;
    }

    /* renamed from: l */
    public static boolean m7737l(String str) {
        return "audio".equals(m7733h(str));
    }

    /* renamed from: m */
    public static boolean m7738m(String str, String str2) {
        if (str == null) {
            return false;
        }
        if (str.startsWith("dvhe") || str.startsWith("dvh1")) {
            return true;
        }
        if (str2 == null) {
            return false;
        }
        return (str2.startsWith("dvhe") && str.startsWith("hev1")) || (str2.startsWith("dvh1") && str.startsWith("hvc1")) || ((str2.startsWith("dvav") && str.startsWith("avc3")) || ((str2.startsWith("dva1") && str.startsWith("avc1")) || (str2.startsWith("dav1") && str.startsWith("av01"))));
    }

    /* renamed from: n */
    public static boolean m7739n(String str) {
        return "image".equals(m7733h(str)) || "application/x-image-uri".equals(str);
    }

    /* renamed from: o */
    public static boolean m7740o(String str) {
        return "text".equals(m7733h(str)) || "application/x-media3-cues".equals(str) || "application/cea-608".equals(str) || "application/cea-708".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/x-subrip".equals(str) || "application/ttml+xml".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-rawcc".equals(str) || "application/vobsub".equals(str) || "application/pgs".equals(str) || "application/dvbsubs".equals(str);
    }

    /* renamed from: p */
    public static boolean m7741p(String str) {
        return "video".equals(m7733h(str));
    }

    /* renamed from: q */
    public static String m7742q(String str) {
        String m11801z;
        if (str == null) {
            return null;
        }
        m11801z = AbstractC6581D.m11801z(str);
        m11801z.getClass();
        switch (m11801z) {
            case "video/x-mvhevc":
                return "video/mv-hevc";
            case "audio/x-flac":
                return "audio/flac";
            case "application/x-mpegurl":
                return "application/x-mpegURL";
            case "audio/x-wav":
                return "audio/wav";
            case "audio/mpeg-l1":
                return "audio/mpeg-L1";
            case "audio/mpeg-l2":
                return "audio/mpeg-L2";
            case "audio/mp3":
                return "audio/mpeg";
            default:
                return m11801z;
        }
    }
}
