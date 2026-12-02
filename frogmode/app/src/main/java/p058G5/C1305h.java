package p058G5;

import android.os.Looper;
import android.os.SystemClock;
import android.support.v4.media.session.C6062z;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.common.api.Status;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p020C2.C0445e;
import p040E5.C0872H;
import p040E5.C0887o;
import p040E5.C0888p;
import p040E5.C0890r;
import p040E5.InterfaceC0878f;
import p049F5.C1090F;
import p083J5.AbstractC1929a;
import p083J5.C1930b;
import p083J5.C1940l;
import p083J5.C1942n;
import p095L.C2770w;
import p118N5.C3192l;
import p134P5.AbstractC3556s;
import p164T1.C4480j;
import p220Z5.HandlerC5847e;
import p283g6.C7516d;
import p304j$.util.concurrent.ConcurrentHashMap;

/* renamed from: G5.h */
/* loaded from: classes3.dex */
public final class C1305h implements InterfaceC0878f {

    /* renamed from: l */
    public static final C1930b f4506l = new C1930b("RemoteMediaClient", null);

    /* renamed from: c */
    public final C1940l f4509c;

    /* renamed from: d */
    public final C6062z f4510d;

    /* renamed from: e */
    public final C1300c f4511e;

    /* renamed from: f */
    public C0872H f4512f;

    /* renamed from: g */
    public C7516d f4513g;

    /* renamed from: h */
    public final CopyOnWriteArrayList f4514h = new CopyOnWriteArrayList();

    /* renamed from: i */
    public final CopyOnWriteArrayList f4515i = new CopyOnWriteArrayList();

    /* renamed from: j */
    public final ConcurrentHashMap f4516j = new ConcurrentHashMap();

    /* renamed from: k */
    public final ConcurrentHashMap f4517k = new ConcurrentHashMap();

    /* renamed from: a */
    public final Object f4507a = new Object();

    /* renamed from: b */
    public final HandlerC5847e f4508b = new HandlerC5847e(Looper.getMainLooper(), 3);

    static {
        String str = C1940l.f6979A;
    }

    public C1305h(C1940l c1940l) {
        C6062z c6062z = new C6062z(this);
        this.f4510d = c6062z;
        this.f4509c = c1940l;
        c1940l.f6983h = new C0445e(11, this);
        c1940l.f7013c = c6062z;
        C1300c c1300c = new C1300c();
        c1300c.f4456m = Collections.synchronizedSet(new HashSet());
        c1300c.f4445b = new C1930b("MediaQueue", null);
        c1300c.f4446c = this;
        Math.max(20, 1);
        c1300c.f4447d = new ArrayList();
        c1300c.f4449f = new SparseIntArray();
        c1300c.f4448e = new ArrayList();
        c1300c.f4451h = new ArrayDeque(20);
        c1300c.f4452i = new HandlerC5847e(Looper.getMainLooper(), 3);
        int i8 = 1;
        c1300c.f4453j = new C1318u(i8, c1300c);
        m2768o(new C1090F(i8, c1300c));
        c1300c.f4450g = new C1322y(c1300c);
        c1300c.f4444a = c1300c.m2689l();
        c1300c.m2688k();
        this.f4511e = c1300c;
    }

    /* renamed from: s */
    public static C1316s m2752s() {
        C1316s c1316s = new C1316s();
        c1316s.m11614X(new C1315r(new Status(17, null, null, null), 0));
        return c1316s;
    }

    /* renamed from: y */
    public static final void m2753y(AbstractC1317t abstractC1317t) {
        try {
            abstractC1317t.m2781d0();
        } catch (IllegalArgumentException e3) {
            throw e3;
        } catch (Throwable unused) {
            abstractC1317t.m11614X(new C1315r(new Status(2100, null, null, null), 1));
        }
    }

    /* renamed from: a */
    public final long m2754a() {
        long m3984A;
        synchronized (this.f4507a) {
            AbstractC3556s.m6541b();
            m3984A = this.f4509c.m3984A();
        }
        return m3984A;
    }

    /* renamed from: b */
    public final C0888p m2755b() {
        AbstractC3556s.m6541b();
        C0890r m2757d = m2757d();
        if (m2757d == null) {
            return null;
        }
        return m2757d.m1975b(m2757d.f3219x);
    }

    /* renamed from: c */
    public final MediaInfo m2756c() {
        MediaInfo mediaInfo;
        synchronized (this.f4507a) {
            AbstractC3556s.m6541b();
            C0890r c0890r = this.f4509c.f6981f;
            mediaInfo = c0890r == null ? null : c0890r.f3208m;
        }
        return mediaInfo;
    }

    /* renamed from: d */
    public final C0890r m2757d() {
        C0890r c0890r;
        synchronized (this.f4507a) {
            AbstractC3556s.m6541b();
            c0890r = this.f4509c.f6981f;
        }
        return c0890r;
    }

    /* renamed from: e */
    public final int m2758e() {
        int i8;
        synchronized (this.f4507a) {
            AbstractC3556s.m6541b();
            C0890r m2757d = m2757d();
            i8 = m2757d != null ? m2757d.f3212q : 1;
        }
        return i8;
    }

    /* renamed from: f */
    public final long m2759f() {
        long j8;
        synchronized (this.f4507a) {
            AbstractC3556s.m6541b();
            C0890r c0890r = this.f4509c.f6981f;
            MediaInfo mediaInfo = c0890r == null ? null : c0890r.f3208m;
            j8 = mediaInfo != null ? mediaInfo.f26652q : 0L;
        }
        return j8;
    }

    /* renamed from: g */
    public final boolean m2760g() {
        AbstractC3556s.m6541b();
        return m2761h() || m2774v() || m2765l() || m2764k() || m2763j();
    }

    /* renamed from: h */
    public final boolean m2761h() {
        AbstractC3556s.m6541b();
        C0890r m2757d = m2757d();
        return m2757d != null && m2757d.f3212q == 4;
    }

    /* renamed from: i */
    public final boolean m2762i() {
        AbstractC3556s.m6541b();
        MediaInfo m2756c = m2756c();
        return m2756c != null && m2756c.f26649n == 2;
    }

    /* renamed from: j */
    public final boolean m2763j() {
        AbstractC3556s.m6541b();
        C0890r m2757d = m2757d();
        return (m2757d == null || m2757d.f3219x == 0) ? false : true;
    }

    /* renamed from: k */
    public final boolean m2764k() {
        int i8;
        AbstractC3556s.m6541b();
        C0890r m2757d = m2757d();
        if (m2757d != null) {
            if (m2757d.f3212q == 3) {
                return true;
            }
            if (m2762i()) {
                synchronized (this.f4507a) {
                    AbstractC3556s.m6541b();
                    C0890r m2757d2 = m2757d();
                    i8 = m2757d2 != null ? m2757d2.f3213r : 0;
                }
                if (i8 == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: l */
    public final boolean m2765l() {
        AbstractC3556s.m6541b();
        C0890r m2757d = m2757d();
        return m2757d != null && m2757d.f3212q == 2;
    }

    /* renamed from: m */
    public final boolean m2766m() {
        AbstractC3556s.m6541b();
        C0890r m2757d = m2757d();
        return m2757d != null && m2757d.f3201D;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0315 A[Catch: JSONException -> 0x00da, TryCatch #0 {JSONException -> 0x00da, blocks: (B:3:0x001d, B:11:0x00a8, B:13:0x00b5, B:14:0x00c2, B:16:0x00c8, B:18:0x00dd, B:19:0x00e9, B:21:0x00ef, B:26:0x00f9, B:28:0x0106, B:30:0x011b, B:42:0x0159, B:44:0x016e, B:45:0x018e, B:47:0x0194, B:50:0x019e, B:51:0x01aa, B:53:0x01b0, B:57:0x01ba, B:58:0x01c6, B:60:0x01cc, B:63:0x01d6, B:64:0x01e2, B:66:0x01e8, B:69:0x01f2, B:70:0x01fe, B:72:0x0204, B:87:0x020e, B:89:0x021b, B:91:0x0225, B:92:0x0231, B:94:0x0237, B:99:0x0241, B:100:0x0245, B:102:0x024b, B:104:0x025b, B:108:0x0261, B:109:0x0271, B:111:0x0277, B:114:0x0281, B:115:0x0291, B:117:0x0297, B:120:0x02a7, B:122:0x02b1, B:124:0x02bb, B:125:0x02cb, B:127:0x02d1, B:130:0x02e1, B:132:0x02ed, B:134:0x02fc, B:139:0x0315, B:142:0x031a, B:144:0x0361, B:146:0x0365, B:147:0x0371, B:149:0x0377, B:150:0x0380, B:152:0x0384, B:153:0x038a, B:155:0x038e, B:156:0x0391, B:158:0x0395, B:159:0x0398, B:161:0x039c, B:162:0x039f, B:164:0x03a3, B:166:0x03ad, B:167:0x03b0, B:169:0x03b4, B:170:0x03cc, B:171:0x03d0, B:173:0x03d6, B:176:0x0321, B:177:0x0305, B:179:0x030b, B:183:0x03be), top: B:2:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0365 A[Catch: JSONException -> 0x00da, TryCatch #0 {JSONException -> 0x00da, blocks: (B:3:0x001d, B:11:0x00a8, B:13:0x00b5, B:14:0x00c2, B:16:0x00c8, B:18:0x00dd, B:19:0x00e9, B:21:0x00ef, B:26:0x00f9, B:28:0x0106, B:30:0x011b, B:42:0x0159, B:44:0x016e, B:45:0x018e, B:47:0x0194, B:50:0x019e, B:51:0x01aa, B:53:0x01b0, B:57:0x01ba, B:58:0x01c6, B:60:0x01cc, B:63:0x01d6, B:64:0x01e2, B:66:0x01e8, B:69:0x01f2, B:70:0x01fe, B:72:0x0204, B:87:0x020e, B:89:0x021b, B:91:0x0225, B:92:0x0231, B:94:0x0237, B:99:0x0241, B:100:0x0245, B:102:0x024b, B:104:0x025b, B:108:0x0261, B:109:0x0271, B:111:0x0277, B:114:0x0281, B:115:0x0291, B:117:0x0297, B:120:0x02a7, B:122:0x02b1, B:124:0x02bb, B:125:0x02cb, B:127:0x02d1, B:130:0x02e1, B:132:0x02ed, B:134:0x02fc, B:139:0x0315, B:142:0x031a, B:144:0x0361, B:146:0x0365, B:147:0x0371, B:149:0x0377, B:150:0x0380, B:152:0x0384, B:153:0x038a, B:155:0x038e, B:156:0x0391, B:158:0x0395, B:159:0x0398, B:161:0x039c, B:162:0x039f, B:164:0x03a3, B:166:0x03ad, B:167:0x03b0, B:169:0x03b4, B:170:0x03cc, B:171:0x03d0, B:173:0x03d6, B:176:0x0321, B:177:0x0305, B:179:0x030b, B:183:0x03be), top: B:2:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0377 A[Catch: JSONException -> 0x00da, TryCatch #0 {JSONException -> 0x00da, blocks: (B:3:0x001d, B:11:0x00a8, B:13:0x00b5, B:14:0x00c2, B:16:0x00c8, B:18:0x00dd, B:19:0x00e9, B:21:0x00ef, B:26:0x00f9, B:28:0x0106, B:30:0x011b, B:42:0x0159, B:44:0x016e, B:45:0x018e, B:47:0x0194, B:50:0x019e, B:51:0x01aa, B:53:0x01b0, B:57:0x01ba, B:58:0x01c6, B:60:0x01cc, B:63:0x01d6, B:64:0x01e2, B:66:0x01e8, B:69:0x01f2, B:70:0x01fe, B:72:0x0204, B:87:0x020e, B:89:0x021b, B:91:0x0225, B:92:0x0231, B:94:0x0237, B:99:0x0241, B:100:0x0245, B:102:0x024b, B:104:0x025b, B:108:0x0261, B:109:0x0271, B:111:0x0277, B:114:0x0281, B:115:0x0291, B:117:0x0297, B:120:0x02a7, B:122:0x02b1, B:124:0x02bb, B:125:0x02cb, B:127:0x02d1, B:130:0x02e1, B:132:0x02ed, B:134:0x02fc, B:139:0x0315, B:142:0x031a, B:144:0x0361, B:146:0x0365, B:147:0x0371, B:149:0x0377, B:150:0x0380, B:152:0x0384, B:153:0x038a, B:155:0x038e, B:156:0x0391, B:158:0x0395, B:159:0x0398, B:161:0x039c, B:162:0x039f, B:164:0x03a3, B:166:0x03ad, B:167:0x03b0, B:169:0x03b4, B:170:0x03cc, B:171:0x03d0, B:173:0x03d6, B:176:0x0321, B:177:0x0305, B:179:0x030b, B:183:0x03be), top: B:2:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0384 A[Catch: JSONException -> 0x00da, TryCatch #0 {JSONException -> 0x00da, blocks: (B:3:0x001d, B:11:0x00a8, B:13:0x00b5, B:14:0x00c2, B:16:0x00c8, B:18:0x00dd, B:19:0x00e9, B:21:0x00ef, B:26:0x00f9, B:28:0x0106, B:30:0x011b, B:42:0x0159, B:44:0x016e, B:45:0x018e, B:47:0x0194, B:50:0x019e, B:51:0x01aa, B:53:0x01b0, B:57:0x01ba, B:58:0x01c6, B:60:0x01cc, B:63:0x01d6, B:64:0x01e2, B:66:0x01e8, B:69:0x01f2, B:70:0x01fe, B:72:0x0204, B:87:0x020e, B:89:0x021b, B:91:0x0225, B:92:0x0231, B:94:0x0237, B:99:0x0241, B:100:0x0245, B:102:0x024b, B:104:0x025b, B:108:0x0261, B:109:0x0271, B:111:0x0277, B:114:0x0281, B:115:0x0291, B:117:0x0297, B:120:0x02a7, B:122:0x02b1, B:124:0x02bb, B:125:0x02cb, B:127:0x02d1, B:130:0x02e1, B:132:0x02ed, B:134:0x02fc, B:139:0x0315, B:142:0x031a, B:144:0x0361, B:146:0x0365, B:147:0x0371, B:149:0x0377, B:150:0x0380, B:152:0x0384, B:153:0x038a, B:155:0x038e, B:156:0x0391, B:158:0x0395, B:159:0x0398, B:161:0x039c, B:162:0x039f, B:164:0x03a3, B:166:0x03ad, B:167:0x03b0, B:169:0x03b4, B:170:0x03cc, B:171:0x03d0, B:173:0x03d6, B:176:0x0321, B:177:0x0305, B:179:0x030b, B:183:0x03be), top: B:2:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x038e A[Catch: JSONException -> 0x00da, TryCatch #0 {JSONException -> 0x00da, blocks: (B:3:0x001d, B:11:0x00a8, B:13:0x00b5, B:14:0x00c2, B:16:0x00c8, B:18:0x00dd, B:19:0x00e9, B:21:0x00ef, B:26:0x00f9, B:28:0x0106, B:30:0x011b, B:42:0x0159, B:44:0x016e, B:45:0x018e, B:47:0x0194, B:50:0x019e, B:51:0x01aa, B:53:0x01b0, B:57:0x01ba, B:58:0x01c6, B:60:0x01cc, B:63:0x01d6, B:64:0x01e2, B:66:0x01e8, B:69:0x01f2, B:70:0x01fe, B:72:0x0204, B:87:0x020e, B:89:0x021b, B:91:0x0225, B:92:0x0231, B:94:0x0237, B:99:0x0241, B:100:0x0245, B:102:0x024b, B:104:0x025b, B:108:0x0261, B:109:0x0271, B:111:0x0277, B:114:0x0281, B:115:0x0291, B:117:0x0297, B:120:0x02a7, B:122:0x02b1, B:124:0x02bb, B:125:0x02cb, B:127:0x02d1, B:130:0x02e1, B:132:0x02ed, B:134:0x02fc, B:139:0x0315, B:142:0x031a, B:144:0x0361, B:146:0x0365, B:147:0x0371, B:149:0x0377, B:150:0x0380, B:152:0x0384, B:153:0x038a, B:155:0x038e, B:156:0x0391, B:158:0x0395, B:159:0x0398, B:161:0x039c, B:162:0x039f, B:164:0x03a3, B:166:0x03ad, B:167:0x03b0, B:169:0x03b4, B:170:0x03cc, B:171:0x03d0, B:173:0x03d6, B:176:0x0321, B:177:0x0305, B:179:0x030b, B:183:0x03be), top: B:2:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0395 A[Catch: JSONException -> 0x00da, TryCatch #0 {JSONException -> 0x00da, blocks: (B:3:0x001d, B:11:0x00a8, B:13:0x00b5, B:14:0x00c2, B:16:0x00c8, B:18:0x00dd, B:19:0x00e9, B:21:0x00ef, B:26:0x00f9, B:28:0x0106, B:30:0x011b, B:42:0x0159, B:44:0x016e, B:45:0x018e, B:47:0x0194, B:50:0x019e, B:51:0x01aa, B:53:0x01b0, B:57:0x01ba, B:58:0x01c6, B:60:0x01cc, B:63:0x01d6, B:64:0x01e2, B:66:0x01e8, B:69:0x01f2, B:70:0x01fe, B:72:0x0204, B:87:0x020e, B:89:0x021b, B:91:0x0225, B:92:0x0231, B:94:0x0237, B:99:0x0241, B:100:0x0245, B:102:0x024b, B:104:0x025b, B:108:0x0261, B:109:0x0271, B:111:0x0277, B:114:0x0281, B:115:0x0291, B:117:0x0297, B:120:0x02a7, B:122:0x02b1, B:124:0x02bb, B:125:0x02cb, B:127:0x02d1, B:130:0x02e1, B:132:0x02ed, B:134:0x02fc, B:139:0x0315, B:142:0x031a, B:144:0x0361, B:146:0x0365, B:147:0x0371, B:149:0x0377, B:150:0x0380, B:152:0x0384, B:153:0x038a, B:155:0x038e, B:156:0x0391, B:158:0x0395, B:159:0x0398, B:161:0x039c, B:162:0x039f, B:164:0x03a3, B:166:0x03ad, B:167:0x03b0, B:169:0x03b4, B:170:0x03cc, B:171:0x03d0, B:173:0x03d6, B:176:0x0321, B:177:0x0305, B:179:0x030b, B:183:0x03be), top: B:2:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x039c A[Catch: JSONException -> 0x00da, TryCatch #0 {JSONException -> 0x00da, blocks: (B:3:0x001d, B:11:0x00a8, B:13:0x00b5, B:14:0x00c2, B:16:0x00c8, B:18:0x00dd, B:19:0x00e9, B:21:0x00ef, B:26:0x00f9, B:28:0x0106, B:30:0x011b, B:42:0x0159, B:44:0x016e, B:45:0x018e, B:47:0x0194, B:50:0x019e, B:51:0x01aa, B:53:0x01b0, B:57:0x01ba, B:58:0x01c6, B:60:0x01cc, B:63:0x01d6, B:64:0x01e2, B:66:0x01e8, B:69:0x01f2, B:70:0x01fe, B:72:0x0204, B:87:0x020e, B:89:0x021b, B:91:0x0225, B:92:0x0231, B:94:0x0237, B:99:0x0241, B:100:0x0245, B:102:0x024b, B:104:0x025b, B:108:0x0261, B:109:0x0271, B:111:0x0277, B:114:0x0281, B:115:0x0291, B:117:0x0297, B:120:0x02a7, B:122:0x02b1, B:124:0x02bb, B:125:0x02cb, B:127:0x02d1, B:130:0x02e1, B:132:0x02ed, B:134:0x02fc, B:139:0x0315, B:142:0x031a, B:144:0x0361, B:146:0x0365, B:147:0x0371, B:149:0x0377, B:150:0x0380, B:152:0x0384, B:153:0x038a, B:155:0x038e, B:156:0x0391, B:158:0x0395, B:159:0x0398, B:161:0x039c, B:162:0x039f, B:164:0x03a3, B:166:0x03ad, B:167:0x03b0, B:169:0x03b4, B:170:0x03cc, B:171:0x03d0, B:173:0x03d6, B:176:0x0321, B:177:0x0305, B:179:0x030b, B:183:0x03be), top: B:2:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03a3 A[Catch: JSONException -> 0x00da, TryCatch #0 {JSONException -> 0x00da, blocks: (B:3:0x001d, B:11:0x00a8, B:13:0x00b5, B:14:0x00c2, B:16:0x00c8, B:18:0x00dd, B:19:0x00e9, B:21:0x00ef, B:26:0x00f9, B:28:0x0106, B:30:0x011b, B:42:0x0159, B:44:0x016e, B:45:0x018e, B:47:0x0194, B:50:0x019e, B:51:0x01aa, B:53:0x01b0, B:57:0x01ba, B:58:0x01c6, B:60:0x01cc, B:63:0x01d6, B:64:0x01e2, B:66:0x01e8, B:69:0x01f2, B:70:0x01fe, B:72:0x0204, B:87:0x020e, B:89:0x021b, B:91:0x0225, B:92:0x0231, B:94:0x0237, B:99:0x0241, B:100:0x0245, B:102:0x024b, B:104:0x025b, B:108:0x0261, B:109:0x0271, B:111:0x0277, B:114:0x0281, B:115:0x0291, B:117:0x0297, B:120:0x02a7, B:122:0x02b1, B:124:0x02bb, B:125:0x02cb, B:127:0x02d1, B:130:0x02e1, B:132:0x02ed, B:134:0x02fc, B:139:0x0315, B:142:0x031a, B:144:0x0361, B:146:0x0365, B:147:0x0371, B:149:0x0377, B:150:0x0380, B:152:0x0384, B:153:0x038a, B:155:0x038e, B:156:0x0391, B:158:0x0395, B:159:0x0398, B:161:0x039c, B:162:0x039f, B:164:0x03a3, B:166:0x03ad, B:167:0x03b0, B:169:0x03b4, B:170:0x03cc, B:171:0x03d0, B:173:0x03d6, B:176:0x0321, B:177:0x0305, B:179:0x030b, B:183:0x03be), top: B:2:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03b4 A[Catch: JSONException -> 0x00da, TryCatch #0 {JSONException -> 0x00da, blocks: (B:3:0x001d, B:11:0x00a8, B:13:0x00b5, B:14:0x00c2, B:16:0x00c8, B:18:0x00dd, B:19:0x00e9, B:21:0x00ef, B:26:0x00f9, B:28:0x0106, B:30:0x011b, B:42:0x0159, B:44:0x016e, B:45:0x018e, B:47:0x0194, B:50:0x019e, B:51:0x01aa, B:53:0x01b0, B:57:0x01ba, B:58:0x01c6, B:60:0x01cc, B:63:0x01d6, B:64:0x01e2, B:66:0x01e8, B:69:0x01f2, B:70:0x01fe, B:72:0x0204, B:87:0x020e, B:89:0x021b, B:91:0x0225, B:92:0x0231, B:94:0x0237, B:99:0x0241, B:100:0x0245, B:102:0x024b, B:104:0x025b, B:108:0x0261, B:109:0x0271, B:111:0x0277, B:114:0x0281, B:115:0x0291, B:117:0x0297, B:120:0x02a7, B:122:0x02b1, B:124:0x02bb, B:125:0x02cb, B:127:0x02d1, B:130:0x02e1, B:132:0x02ed, B:134:0x02fc, B:139:0x0315, B:142:0x031a, B:144:0x0361, B:146:0x0365, B:147:0x0371, B:149:0x0377, B:150:0x0380, B:152:0x0384, B:153:0x038a, B:155:0x038e, B:156:0x0391, B:158:0x0395, B:159:0x0398, B:161:0x039c, B:162:0x039f, B:164:0x03a3, B:166:0x03ad, B:167:0x03b0, B:169:0x03b4, B:170:0x03cc, B:171:0x03d0, B:173:0x03d6, B:176:0x0321, B:177:0x0305, B:179:0x030b, B:183:0x03be), top: B:2:0x001d }] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2767n(String str) {
        char c6;
        int i8;
        int i9;
        C0890r c0890r;
        int[] m3983y;
        char c8;
        C1940l c1940l = this.f4509c;
        C1942n c1942n = c1940l.f6991p;
        C1942n c1942n2 = c1940l.f6990o;
        C1930b c1930b = (C1930b) c1940l.f7012b;
        c1930b.m3977b("message received: %s", str);
        String str2 = c1930b.f6967a;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("type");
            long optLong = jSONObject.optLong("requestId", -1L);
            switch (string.hashCode()) {
                case -1830647528:
                    if (string.equals("LOAD_CANCELLED")) {
                        c6 = 3;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -1790231854:
                    if (string.equals("QUEUE_ITEMS")) {
                        c6 = '\b';
                        break;
                    }
                    c6 = 65535;
                    break;
                case -1125000185:
                    if (string.equals("INVALID_REQUEST")) {
                        c6 = 4;
                        break;
                    }
                    c6 = 65535;
                    break;
                case -262628938:
                    if (string.equals("LOAD_FAILED")) {
                        c6 = 2;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 66247144:
                    if (string.equals("ERROR")) {
                        c6 = 5;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 154411710:
                    if (string.equals("QUEUE_CHANGE")) {
                        c6 = 7;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 431600379:
                    if (string.equals("INVALID_PLAYER_STATE")) {
                        c6 = 1;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 823510221:
                    if (string.equals("MEDIA_STATUS")) {
                        c6 = 0;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 2107149050:
                    if (string.equals("QUEUE_ITEM_IDS")) {
                        c6 = 6;
                        break;
                    }
                    c6 = 65535;
                    break;
                default:
                    c6 = 65535;
                    break;
            }
            C1942n c1942n3 = c1940l.f6985j;
            List list = c1940l.f7014d;
            switch (c6) {
                case 0:
                    JSONArray jSONArray = jSONObject.getJSONArray("status");
                    if (jSONArray.length() > 0) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(0);
                        boolean m3997c = c1942n3.m3997c(optLong);
                        if (c1942n2.m3998d()) {
                            if (c1942n2.m3997c(optLong)) {
                            }
                            i8 = 1;
                            if (!m3997c && (c0890r = c1940l.f6981f) != null) {
                                i9 = c0890r.m1976c(jSONObject2, i8);
                                if ((i9 & 1) != 0) {
                                    c1940l.f6980e = SystemClock.elapsedRealtime();
                                    c1940l.f6984i = -1;
                                    c1940l.m3993x();
                                }
                                if ((i9 & 2) != 0) {
                                    c1940l.f6980e = SystemClock.elapsedRealtime();
                                    c1940l.m3993x();
                                }
                                if ((i9 & 128) != 0) {
                                    c1940l.f6980e = SystemClock.elapsedRealtime();
                                }
                                if ((i9 & 4) != 0) {
                                    c1940l.m3990u();
                                }
                                if ((i9 & 8) != 0) {
                                    c1940l.m3992w();
                                }
                                if ((i9 & 16) != 0) {
                                    c1940l.m3991v();
                                }
                                if ((i9 & 32) != 0) {
                                    c1940l.f6980e = SystemClock.elapsedRealtime();
                                    C0445e c0445e = c1940l.f6983h;
                                    if (c0445e != null) {
                                        c0445e.m1067M();
                                    }
                                }
                                if ((i9 & 64) != 0) {
                                    c1940l.f6980e = SystemClock.elapsedRealtime();
                                    c1940l.m3993x();
                                }
                            }
                            C0890r c0890r2 = new C0890r(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                            c0890r2.m1976c(jSONObject2, 0);
                            c1940l.f6981f = c0890r2;
                            c1940l.f6980e = SystemClock.elapsedRealtime();
                            i9 = 127;
                            if ((i9 & 1) != 0) {
                            }
                            if ((i9 & 2) != 0) {
                            }
                            if ((i9 & 128) != 0) {
                            }
                            if ((i9 & 4) != 0) {
                            }
                            if ((i9 & 8) != 0) {
                            }
                            if ((i9 & 16) != 0) {
                            }
                            if ((i9 & 32) != 0) {
                            }
                            if ((i9 & 64) != 0) {
                            }
                        }
                        if (!c1942n.m3998d() || c1942n.m3997c(optLong)) {
                            i8 = 0;
                            if (!m3997c) {
                                i9 = c0890r.m1976c(jSONObject2, i8);
                                if ((i9 & 1) != 0) {
                                }
                                if ((i9 & 2) != 0) {
                                }
                                if ((i9 & 128) != 0) {
                                }
                                if ((i9 & 4) != 0) {
                                }
                                if ((i9 & 8) != 0) {
                                }
                                if ((i9 & 16) != 0) {
                                }
                                if ((i9 & 32) != 0) {
                                }
                                if ((i9 & 64) != 0) {
                                }
                            }
                            C0890r c0890r22 = new C0890r(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                            c0890r22.m1976c(jSONObject2, 0);
                            c1940l.f6981f = c0890r22;
                            c1940l.f6980e = SystemClock.elapsedRealtime();
                            i9 = 127;
                            if ((i9 & 1) != 0) {
                            }
                            if ((i9 & 2) != 0) {
                            }
                            if ((i9 & 128) != 0) {
                            }
                            if ((i9 & 4) != 0) {
                            }
                            if ((i9 & 8) != 0) {
                            }
                            if ((i9 & 16) != 0) {
                            }
                            if ((i9 & 32) != 0) {
                            }
                            if ((i9 & 64) != 0) {
                            }
                        } else {
                            i8 = 1;
                            if (!m3997c) {
                            }
                            C0890r c0890r222 = new C0890r(null, 0L, 0, 0.0d, 0, 0, 0L, 0L, 0.0d, false, null, 0, 0, null, 0, null, false, null, null, null, null);
                            c0890r222.m1976c(jSONObject2, 0);
                            c1940l.f6981f = c0890r222;
                            c1940l.f6980e = SystemClock.elapsedRealtime();
                            i9 = 127;
                            if ((i9 & 1) != 0) {
                            }
                            if ((i9 & 2) != 0) {
                            }
                            if ((i9 & 128) != 0) {
                            }
                            if ((i9 & 4) != 0) {
                            }
                            if ((i9 & 8) != 0) {
                            }
                            if ((i9 & 16) != 0) {
                            }
                            if ((i9 & 32) != 0) {
                            }
                            if ((i9 & 64) != 0) {
                            }
                        }
                    } else {
                        c1940l.f6981f = null;
                        c1940l.m3993x();
                        c1940l.m3990u();
                        c1940l.m3992w();
                        c1940l.m3991v();
                    }
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((C1942n) it.next()).m3996b(optLong, 0, null);
                    }
                    break;
                case 1:
                    Log.w(str2, c1930b.m3979d("received unexpected error: Invalid Player State.", new Object[0]));
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        ((C1942n) it2.next()).m3996b(optLong, 2100, C1940l.m3982r(jSONObject));
                    }
                    break;
                case 2:
                    c1942n3.m3996b(optLong, 2100, C1940l.m3982r(jSONObject));
                    break;
                case 3:
                    c1942n3.m3996b(optLong, 2101, C1940l.m3982r(jSONObject));
                    break;
                case 4:
                    Log.w(str2, c1930b.m3979d("received unexpected error: Invalid Request.", new Object[0]));
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        ((C1942n) it3.next()).m3996b(optLong, 2001, C1940l.m3982r(jSONObject));
                    }
                    break;
                case 5:
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        ((C1942n) it4.next()).m3996b(optLong, 2100, C1940l.m3982r(jSONObject));
                    }
                    if (c1940l.f6983h == null) {
                        break;
                    } else {
                        MediaError m11604b = MediaError.m11604b(jSONObject);
                        Iterator it5 = ((C1305h) c1940l.f6983h.f1553n).f4515i.iterator();
                        while (it5.hasNext()) {
                            ((AbstractC1304g) it5.next()).mo2751c(m11604b);
                        }
                        break;
                    }
                case 6:
                    c1940l.f6998w.m3996b(optLong, 0, null);
                    c1940l.m3989t(jSONObject, "QUEUE_ITEM_IDS");
                    if (c1940l.f6983h != null && (m3983y = C1940l.m3983y(jSONObject.getJSONArray("itemIds"))) != null) {
                        Iterator it6 = ((C1305h) c1940l.f6983h.f1553n).f4515i.iterator();
                        while (it6.hasNext()) {
                            ((AbstractC1304g) it6.next()).mo2185l(m3983y);
                        }
                        break;
                    }
                    break;
                case 7:
                    c1940l.f7000y.m3996b(optLong, 0, null);
                    c1940l.m3989t(jSONObject, "QUEUE_CHANGE");
                    if (c1940l.f6983h != null) {
                        String string2 = jSONObject.getString("changeType");
                        int[] m3983y2 = C1940l.m3983y(jSONObject.getJSONArray("itemIds"));
                        int optInt = jSONObject.optInt("insertBefore", 0);
                        if (m3983y2 != null) {
                            switch (string2.hashCode()) {
                                case -2130463047:
                                    if (string2.equals("INSERT")) {
                                        c8 = 0;
                                        break;
                                    }
                                    c8 = 65535;
                                    break;
                                case -1881281404:
                                    if (string2.equals("REMOVE")) {
                                        c8 = 2;
                                        break;
                                    }
                                    c8 = 65535;
                                    break;
                                case -1785516855:
                                    if (string2.equals("UPDATE")) {
                                        c8 = 3;
                                        break;
                                    }
                                    c8 = 65535;
                                    break;
                                case 1122976047:
                                    if (string2.equals("ITEMS_CHANGE")) {
                                        c8 = 1;
                                        break;
                                    }
                                    c8 = 65535;
                                    break;
                                default:
                                    c8 = 65535;
                                    break;
                            }
                            if (c8 == 0) {
                                Iterator it7 = ((C1305h) c1940l.f6983h.f1553n).f4515i.iterator();
                                while (it7.hasNext()) {
                                    ((AbstractC1304g) it7.next()).mo2186m(m3983y2, optInt);
                                }
                                break;
                            } else if (c8 == 1) {
                                Iterator it8 = ((C1305h) c1940l.f6983h.f1553n).f4515i.iterator();
                                while (it8.hasNext()) {
                                    ((AbstractC1304g) it8.next()).mo2190u(m3983y2);
                                }
                                break;
                            } else if (c8 == 2) {
                                Iterator it9 = ((C1305h) c1940l.f6983h.f1553n).f4515i.iterator();
                                while (it9.hasNext()) {
                                    ((AbstractC1304g) it9.next()).mo2188q(m3983y2);
                                }
                                break;
                            } else if (c8 == 3) {
                                int[] m3983y3 = C1940l.m3983y(jSONObject.getJSONArray("itemIds"));
                                AbstractC3556s.m6545f(m3983y3, "A list of item IDs is expected in a QUEUE UPDATE message.");
                                JSONArray optJSONArray = jSONObject.optJSONArray("reorderItemIds");
                                if (optJSONArray != null) {
                                    ArrayList m3973d = AbstractC1929a.m3973d(m3983y3);
                                    int optInt2 = jSONObject.optInt("insertBefore", 0);
                                    int[] m3983y4 = C1940l.m3983y(optJSONArray);
                                    AbstractC3556s.m6544e(m3983y4);
                                    ArrayList m3973d2 = AbstractC1929a.m3973d(m3983y4);
                                    Iterator it10 = ((C1305h) c1940l.f6983h.f1553n).f4515i.iterator();
                                    while (it10.hasNext()) {
                                        ((AbstractC1304g) it10.next()).mo2189s(m3973d, m3973d2, optInt2);
                                    }
                                    break;
                                } else {
                                    Iterator it11 = ((C1305h) c1940l.f6983h.f1553n).f4515i.iterator();
                                    while (it11.hasNext()) {
                                        ((AbstractC1304g) it11.next()).mo2185l(m3983y3);
                                    }
                                    break;
                                }
                            }
                        }
                    }
                    break;
                case '\b':
                    c1940l.f6999x.m3996b(optLong, 0, null);
                    c1940l.m3989t(jSONObject, "QUEUE_ITEMS");
                    if (c1940l.f6983h != null) {
                        JSONArray jSONArray2 = jSONObject.getJSONArray("items");
                        C0888p[] c0888pArr = new C0888p[jSONArray2.length()];
                        for (int i10 = 0; i10 < jSONArray2.length(); i10++) {
                            c0888pArr[i10] = new C0887o(jSONArray2.getJSONObject(i10)).m1972a();
                        }
                        Iterator it12 = ((C1305h) c1940l.f6983h.f1553n).f4515i.iterator();
                        while (it12.hasNext()) {
                            ((AbstractC1304g) it12.next()).mo2187n(c0888pArr);
                        }
                        break;
                    }
                    break;
            }
        } catch (JSONException e3) {
            Log.w(str2, c1930b.m3979d("Message is malformed (%s); ignoring: %s", e3.getMessage(), str));
        }
    }

    /* renamed from: o */
    public final void m2768o(AbstractC1304g abstractC1304g) {
        AbstractC3556s.m6541b();
        if (abstractC1304g != null) {
            this.f4515i.add(abstractC1304g);
        }
    }

    /* renamed from: p */
    public final void m2769p() {
        AbstractC3556s.m6541b();
        int m2758e = m2758e();
        if (m2758e == 4 || m2758e == 2) {
            AbstractC3556s.m6541b();
            if (m2776x()) {
                m2753y(new C1306i(this, 4));
                return;
            } else {
                m2752s();
                return;
            }
        }
        AbstractC3556s.m6541b();
        if (m2776x()) {
            m2753y(new C1306i(this, 6));
        } else {
            m2752s();
        }
    }

    /* renamed from: q */
    public final void m2770q(AbstractC1304g abstractC1304g) {
        AbstractC3556s.m6541b();
        if (abstractC1304g != null) {
            this.f4515i.remove(abstractC1304g);
        }
    }

    /* renamed from: r */
    public final int m2771r() {
        C0888p m2755b;
        if (m2756c() != null && m2760g()) {
            if (m2761h()) {
                return 6;
            }
            if (m2765l()) {
                return 3;
            }
            if (m2764k()) {
                return 2;
            }
            if (m2763j() && (m2755b = m2755b()) != null && m2755b.f3187m != null) {
                return 6;
            }
        }
        return 0;
    }

    /* renamed from: t */
    public final void m2772t() {
        C0872H c0872h = this.f4512f;
        if (c0872h == null) {
            return;
        }
        AbstractC3556s.m6541b();
        String str = this.f4509c.f7011a;
        AbstractC1929a.m3972c(str);
        synchronized (c0872h.f3080B) {
            c0872h.f3080B.put(str, this);
        }
        C3192l m5577b = C3192l.m5577b();
        m5577b.f11531d = new C2770w(c0872h, str, this);
        m5577b.f11530c = 8413;
        c0872h.m5472c(1, m5577b.m5578a());
        AbstractC3556s.m6541b();
        if (m2776x()) {
            m2753y(new C1306i(this, 0));
        } else {
            m2752s();
        }
    }

    /* renamed from: u */
    public final void m2773u(C0872H c0872h) {
        InterfaceC0878f interfaceC0878f;
        C0872H c0872h2 = this.f4512f;
        if (c0872h2 == c0872h) {
            return;
        }
        if (c0872h2 != null) {
            this.f4509c.m3994z();
            this.f4511e.m2687j();
            AbstractC3556s.m6541b();
            String str = this.f4509c.f7011a;
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("Channel namespace cannot be null or empty");
            }
            synchronized (c0872h2.f3080B) {
                interfaceC0878f = (InterfaceC0878f) c0872h2.f3080B.remove(str);
            }
            C3192l m5577b = C3192l.m5577b();
            m5577b.f11531d = new C6062z(c0872h2, interfaceC0878f, str, 6);
            m5577b.f11530c = 8414;
            c0872h2.m5472c(1, m5577b.m5578a());
            this.f4510d.f24121n = null;
            this.f4508b.removeCallbacksAndMessages(null);
        }
        this.f4512f = c0872h;
        if (c0872h != null) {
            this.f4510d.f24121n = c0872h;
        }
    }

    /* renamed from: v */
    public final boolean m2774v() {
        AbstractC3556s.m6541b();
        C0890r m2757d = m2757d();
        return m2757d != null && m2757d.f3212q == 5;
    }

    /* renamed from: w */
    public final void m2775w(HashSet hashSet) {
        HashSet hashSet2 = new HashSet(hashSet);
        if (m2765l() || m2764k() || m2761h() || m2774v()) {
            Iterator it = hashSet2.iterator();
            while (it.hasNext()) {
                C4480j c4480j = (C4480j) it.next();
                long m2754a = m2754a();
                m2759f();
                c4480j.f17312m.f17331N = m2754a;
            }
            return;
        }
        if (!m2763j()) {
            Iterator it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                ((C4480j) it2.next()).f17312m.f17331N = 0L;
            }
            return;
        }
        C0888p m2755b = m2755b();
        if (m2755b == null || m2755b.f3187m == null) {
            return;
        }
        Iterator it3 = hashSet2.iterator();
        while (it3.hasNext()) {
            ((C4480j) it3.next()).f17312m.f17331N = 0L;
        }
    }

    /* renamed from: x */
    public final boolean m2776x() {
        return this.f4512f != null;
    }
}
