package p091K4;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p005A4.C0153a;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p186V6.InterfaceC5040a;
import p188W.AbstractC5147m;
import p259d7.AbstractC6904o;
import p266e7.AbstractC7049p;

/* renamed from: K4.r */
/* loaded from: classes.dex */
public final class C2587r {

    /* renamed from: d */
    public static final Set f9306d = AbstractC1130L.m2244W(400, 401, 403, 404, 422);

    /* renamed from: e */
    public static final List f9307e = AbstractC1148q.m2345h0("missing_or_invalid_lane", "invalid lane", "boot token", "build id", "build-id", "persistedquery", "persisted query", "crypto bootstrap", "aa_req", "aareq");

    /* renamed from: f */
    public static final List f9308f = AbstractC1148q.m2345h0("current route", "bootstrap", "epoch", "build", "persisted", "aa_req", "aareq");

    /* renamed from: a */
    public final long f9309a;

    /* renamed from: b */
    public final InterfaceC5040a f9310b;

    /* renamed from: c */
    public volatile long f9311c;

    public C2587r() {
        C2573q c2573q = C2573q.f9265u;
        this.f9309a = 1800000L;
        this.f9310b = c2573q;
    }

    /* renamed from: a */
    public static boolean m4818a(Throwable th) {
        boolean z8;
        List m12199B0 = AbstractC6904o.m12199B0(AbstractC6904o.m12207t0(th, new C0153a(28)));
        ArrayList arrayList = new ArrayList();
        for (Object obj : m12199B0) {
            if (obj instanceof C2035D) {
                arrayList.add(obj);
            }
        }
        C2035D c2035d = (C2035D) AbstractC1147p.m2301M0(arrayList);
        String m2306R0 = AbstractC1147p.m2306R0(m12199B0, " ", null, null, 0, null, new C0153a(29), 30);
        String m4207b = c2035d != null ? c2035d.m4207b() : null;
        if (m4207b == null) {
            m4207b = "";
        }
        String m8428G = AbstractC5147m.m8428G(m2306R0, " ", m4207b);
        List list = f9307e;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC7049p.m12340O0(m8428G, (String) it.next(), true)) {
                    z8 = true;
                    break;
                }
            }
        }
        z8 = false;
        if (c2035d != null) {
            return f9306d.contains(Integer.valueOf(c2035d.m4206a())) && z8;
        }
        if (z8) {
            List list2 = f9308f;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (AbstractC7049p.m12340O0(m8428G, (String) it2.next(), true)) {
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public final synchronized void m4819b() {
        this.f9311c = 0L;
    }
}
