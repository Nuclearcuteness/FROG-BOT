package p083J5;

import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p020C2.C0445e;
import p040E5.C0882j;
import p040E5.C0890r;
import p058G5.AbstractC1304g;
import p058G5.C1305h;
import p058G5.C1318u;
import p058G5.C1319v;
import p101L5.C2967i;
import p194W5.AbstractC5427e;
import p220Z5.HandlerC5847e;
import p349o.AbstractC10303E;
import p403u3.C11272S;

/* renamed from: J5.l */
/* loaded from: classes3.dex */
public final class C1940l extends AbstractC1943o {

    /* renamed from: A */
    public static final String f6979A;

    /* renamed from: e */
    public long f6980e;

    /* renamed from: f */
    public C0890r f6981f;

    /* renamed from: g */
    public Long f6982g;

    /* renamed from: h */
    public C0445e f6983h;

    /* renamed from: i */
    public int f6984i;

    /* renamed from: j */
    public final C1942n f6985j;

    /* renamed from: k */
    public final C1942n f6986k;

    /* renamed from: l */
    public final C1942n f6987l;

    /* renamed from: m */
    public final C1942n f6988m;

    /* renamed from: n */
    public final C1942n f6989n;

    /* renamed from: o */
    public final C1942n f6990o;

    /* renamed from: p */
    public final C1942n f6991p;

    /* renamed from: q */
    public final C1942n f6992q;

    /* renamed from: r */
    public final C1942n f6993r;

    /* renamed from: s */
    public final C1942n f6994s;

    /* renamed from: t */
    public final C1942n f6995t;

    /* renamed from: u */
    public final C1942n f6996u;

    /* renamed from: v */
    public final C1942n f6997v;

    /* renamed from: w */
    public final C1942n f6998w;

    /* renamed from: x */
    public final C1942n f6999x;

    /* renamed from: y */
    public final C1942n f7000y;

    /* renamed from: z */
    public final C1942n f7001z;

    static {
        Pattern pattern = AbstractC1929a.f6965a;
        f6979A = "urn:x-cast:com.google.cast.media";
    }

    public C1940l() {
        super(f6979A);
        this.f6984i = -1;
        C1942n c1942n = new C1942n(86400000L, "load");
        this.f6985j = c1942n;
        C1942n c1942n2 = new C1942n(86400000L, "pause");
        this.f6986k = c1942n2;
        C1942n c1942n3 = new C1942n(86400000L, "play");
        this.f6987l = c1942n3;
        C1942n c1942n4 = new C1942n(86400000L, "stop");
        this.f6988m = c1942n4;
        C1942n c1942n5 = new C1942n(10000L, "seek");
        this.f6989n = c1942n5;
        C1942n c1942n6 = new C1942n(86400000L, "volume");
        this.f6990o = c1942n6;
        C1942n c1942n7 = new C1942n(86400000L, "mute");
        this.f6991p = c1942n7;
        C1942n c1942n8 = new C1942n(86400000L, "status");
        this.f6992q = c1942n8;
        C1942n c1942n9 = new C1942n(86400000L, "activeTracks");
        this.f6993r = c1942n9;
        C1942n c1942n10 = new C1942n(86400000L, "trackStyle");
        C1942n c1942n11 = new C1942n(86400000L, "queueInsert");
        this.f6994s = c1942n11;
        C1942n c1942n12 = new C1942n(86400000L, "queueUpdate");
        this.f6995t = c1942n12;
        C1942n c1942n13 = new C1942n(86400000L, "queueRemove");
        this.f6996u = c1942n13;
        C1942n c1942n14 = new C1942n(86400000L, "queueReorder");
        this.f6997v = c1942n14;
        C1942n c1942n15 = new C1942n(86400000L, "queueFetchItemIds");
        this.f6998w = c1942n15;
        C1942n c1942n16 = new C1942n(86400000L, "queueFetchItemRange");
        this.f7000y = c1942n16;
        this.f6999x = new C1942n(86400000L, "queueFetchItems");
        C1942n c1942n17 = new C1942n(86400000L, "setPlaybackRate");
        this.f7001z = c1942n17;
        C1942n c1942n18 = new C1942n(86400000L, "skipAd");
        m4013m(c1942n);
        m4013m(c1942n2);
        m4013m(c1942n3);
        m4013m(c1942n4);
        m4013m(c1942n5);
        m4013m(c1942n6);
        m4013m(c1942n7);
        m4013m(c1942n8);
        m4013m(c1942n9);
        m4013m(c1942n10);
        m4013m(c1942n11);
        m4013m(c1942n12);
        m4013m(c1942n13);
        m4013m(c1942n14);
        m4013m(c1942n15);
        m4013m(c1942n16);
        m4013m(c1942n16);
        m4013m(c1942n17);
        m4013m(c1942n18);
        m3988s();
    }

    /* renamed from: r */
    public static C2967i m3982r(JSONObject jSONObject) {
        MediaError.m11604b(jSONObject);
        C2967i c2967i = new C2967i(17);
        Pattern pattern = AbstractC1929a.f6965a;
        if (jSONObject.has("customData")) {
            jSONObject.optJSONObject("customData");
        }
        return c2967i;
    }

    /* renamed from: y */
    public static int[] m3983y(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        int[] iArr = new int[jSONArray.length()];
        for (int i8 = 0; i8 < jSONArray.length(); i8++) {
            iArr[i8] = jSONArray.getInt(i8);
        }
        return iArr;
    }

    /* renamed from: A */
    public final long m3984A() {
        C0882j c0882j;
        C0890r c0890r = this.f6981f;
        MediaInfo mediaInfo = c0890r == null ? null : c0890r.f3208m;
        if (mediaInfo != null && c0890r != null) {
            Long l8 = this.f6982g;
            if (l8 != null) {
                if (l8.equals(4294967296000L)) {
                    C0890r c0890r2 = this.f6981f;
                    if (c0890r2.f3204G != null) {
                        long longValue = l8.longValue();
                        C0890r c0890r3 = this.f6981f;
                        if (c0890r3 != null && (c0882j = c0890r3.f3204G) != null) {
                            boolean z8 = c0882j.f3151p;
                            long j8 = c0882j.f3149n;
                            r3 = !z8 ? m3987q(1.0d, j8, -1L) : j8;
                        }
                        return Math.min(longValue, r3);
                    }
                    MediaInfo mediaInfo2 = c0890r2 == null ? null : c0890r2.f3208m;
                    if ((mediaInfo2 != null ? mediaInfo2.f26652q : 0L) >= 0) {
                        long longValue2 = l8.longValue();
                        C0890r c0890r4 = this.f6981f;
                        MediaInfo mediaInfo3 = c0890r4 != null ? c0890r4.f3208m : null;
                        return Math.min(longValue2, mediaInfo3 != null ? mediaInfo3.f26652q : 0L);
                    }
                }
                return l8.longValue();
            }
            if (this.f6980e != 0) {
                double d8 = c0890r.f3211p;
                long j9 = c0890r.f3214s;
                return (d8 == 0.0d || c0890r.f3212q != 2) ? j9 : m3987q(d8, j9, mediaInfo.f26652q);
            }
        }
        return 0L;
    }

    /* renamed from: B */
    public final long m3985B() {
        C0890r c0890r = this.f6981f;
        if (c0890r != null) {
            return c0890r.f3209n;
        }
        throw new C1939k();
    }

    /* renamed from: p */
    public final void m3986p(InterfaceC1941m interfaceC1941m, int i8, long j8, int i9, Integer num) {
        boolean z8 = false;
        if (j8 != -1 && j8 < 0) {
            throw new IllegalArgumentException(AbstractC10303E.m16468v(j8, "playPosition cannot be negative: "));
        }
        JSONObject jSONObject = new JSONObject();
        long m4014n = m4014n();
        try {
            jSONObject.put("requestId", m4014n);
            jSONObject.put("type", "QUEUE_UPDATE");
            jSONObject.put("mediaSessionId", m3985B());
            if (i8 != 0) {
                jSONObject.put("currentItemId", i8);
            }
            if (i9 != 0) {
                jSONObject.put("jump", i9);
            }
            String m8919c0 = AbstractC5427e.m8919c0(num);
            if (m8919c0 != null) {
                jSONObject.put("repeatMode", m8919c0);
            }
            if (j8 != -1) {
                Pattern pattern = AbstractC1929a.f6965a;
                jSONObject.put("currentTime", j8 / 1000.0d);
            }
            int i10 = this.f6984i;
            if (i10 != -1) {
                jSONObject.put("sequenceNumber", i10);
            }
        } catch (JSONException unused) {
        }
        m4015o(m4014n, jSONObject.toString());
        this.f6995t.m3995a(m4014n, new C11272S(this, z8, interfaceC1941m, 10));
    }

    /* renamed from: q */
    public final long m3987q(double d8, long j8, long j9) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.f6980e;
        if (elapsedRealtime < 0) {
            elapsedRealtime = 0;
        }
        if (elapsedRealtime == 0) {
            return j8;
        }
        long j10 = j8 + ((long) (elapsedRealtime * d8));
        if (j9 > 0 && j10 > j9) {
            return j9;
        }
        if (j10 >= 0) {
            return j10;
        }
        return 0L;
    }

    /* renamed from: s */
    public final void m3988s() {
        this.f6980e = 0L;
        this.f6981f = null;
        Iterator it = this.f7014d.iterator();
        while (it.hasNext()) {
            ((C1942n) it.next()).m4000f(2002);
        }
    }

    /* renamed from: t */
    public final void m3989t(JSONObject jSONObject, String str) {
        if (jSONObject.has("sequenceNumber")) {
            this.f6984i = jSONObject.optInt("sequenceNumber", -1);
        } else {
            C1930b c1930b = (C1930b) this.f7012b;
            Log.w(c1930b.f6967a, c1930b.m3979d(str.concat(" message is missing a sequence number."), new Object[0]));
        }
    }

    /* renamed from: u */
    public final void m3990u() {
        C0445e c0445e = this.f6983h;
        if (c0445e != null) {
            C1305h c1305h = (C1305h) c0445e.f1553n;
            c1305h.getClass();
            Iterator it = c1305h.f4514h.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            }
            Iterator it2 = c1305h.f4515i.iterator();
            while (it2.hasNext()) {
                ((AbstractC1304g) it2.next()).mo2180d();
            }
        }
    }

    /* renamed from: v */
    public final void m3991v() {
        C0445e c0445e = this.f6983h;
        if (c0445e != null) {
            C1305h c1305h = (C1305h) c0445e.f1553n;
            Iterator it = c1305h.f4514h.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            }
            Iterator it2 = c1305h.f4515i.iterator();
            while (it2.hasNext()) {
                ((AbstractC1304g) it2.next()).mo2181e();
            }
        }
    }

    /* renamed from: w */
    public final void m3992w() {
        C0445e c0445e = this.f6983h;
        if (c0445e != null) {
            C1305h c1305h = (C1305h) c0445e.f1553n;
            Iterator it = c1305h.f4514h.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            }
            Iterator it2 = c1305h.f4515i.iterator();
            while (it2.hasNext()) {
                ((AbstractC1304g) it2.next()).mo2182f();
            }
        }
    }

    /* renamed from: x */
    public final void m3993x() {
        C0445e c0445e = this.f6983h;
        if (c0445e != null) {
            C1305h c1305h = (C1305h) c0445e.f1553n;
            c1305h.getClass();
            for (C1319v c1319v : c1305h.f4517k.values()) {
                if (c1305h.m2760g() && !c1319v.f4553d) {
                    HandlerC5847e handlerC5847e = c1319v.f4554e.f4508b;
                    C1318u c1318u = c1319v.f4552c;
                    handlerC5847e.removeCallbacks(c1318u);
                    c1319v.f4553d = true;
                    handlerC5847e.postDelayed(c1318u, c1319v.f4551b);
                } else if (!c1305h.m2760g() && c1319v.f4553d) {
                    C1305h c1305h2 = c1319v.f4554e;
                    c1305h2.f4508b.removeCallbacks(c1319v.f4552c);
                    c1319v.f4553d = false;
                }
                if (c1319v.f4553d && (c1305h.m2761h() || c1305h.m2774v() || c1305h.m2764k() || c1305h.m2763j())) {
                    c1305h.m2775w(c1319v.f4550a);
                }
            }
            Iterator it = c1305h.f4514h.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            }
            Iterator it2 = c1305h.f4515i.iterator();
            while (it2.hasNext()) {
                ((AbstractC1304g) it2.next()).mo2183j();
            }
        }
    }

    /* renamed from: z */
    public final void m3994z() {
        synchronized (this.f7014d) {
            try {
                Iterator it = this.f7014d.iterator();
                while (it.hasNext()) {
                    ((C1942n) it.next()).m4000f(2002);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        m3988s();
    }
}
