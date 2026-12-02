package p320k5;

import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import com.frogmode.skeleton.ListeningService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p003A2.C0094s0;
import p041E6.C0911j;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p055G2.RunnableC1218c;
import p059G6.C1326d;
import p129P.AbstractC3487a;
import p172U1.AbstractC4706p0;
import p172U1.C4662M;
import p172U1.C4665P;
import p172U1.C4681d;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p279g2.C7402D;
import p301i6.AbstractC8318Q;
import p322k7.C9528m0;

/* renamed from: k5.h3 */
/* loaded from: classes3.dex */
public final class C9301h3 {
    /* renamed from: a */
    public static void m15452a(C4662M c4662m, boolean z8) {
        ListeningService listeningService = ListeningService.f26595z;
        if (listeningService != null) {
            C7402D c7402d = listeningService.f26596s;
            if (c7402d == null) {
                AbstractC5444k.m9032l("player");
                throw null;
            }
            Bundle bundle = c4662m.f18123d.f18207I;
            if (bundle == null || bundle.getInt("mode") != EnumC9062H4.f37943x.f37946m) {
                return;
            }
            List m15454c = m15454c();
            Iterator it = m15454c.iterator();
            int i8 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i8 = -1;
                    break;
                } else if (((C9291g3) it.next()).f39169c) {
                    break;
                } else {
                    i8++;
                }
            }
            if (i8 < 0) {
                return;
            }
            int size = z8 ? i8 + 1 : m15454c.size();
            c7402d.m12788F1();
            if (!c7402d.f30350T) {
                c7402d.mo5648A(size, AbstractC8318Q.m13924t(c4662m));
                return;
            }
            int mo5688U0 = c7402d.mo5688U0();
            List list = m15454c;
            ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(Integer.valueOf(((C9291g3) it2.next()).f39167a));
            }
            ArrayList m2334t1 = AbstractC1147p.m2334t1(arrayList);
            m2334t1.add(size, Integer.valueOf(mo5688U0));
            c7402d.mo5727o0(AbstractC8318Q.m13924t(c4662m));
            c7402d.m12812y1(new C0094s0(AbstractC1147p.m2331q1(m2334t1), System.nanoTime()));
        }
    }

    /* renamed from: b */
    public static void m15453b(C9291g3 c9291g3, int i8) {
        ListeningService listeningService = ListeningService.f26595z;
        if (listeningService != null) {
            C7402D c7402d = listeningService.f26596s;
            if (c7402d == null) {
                AbstractC5444k.m9032l("player");
                throw null;
            }
            List m15454c = m15454c();
            Iterator it = m15454c.iterator();
            int i9 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i9 = -1;
                    break;
                }
                C9291g3 c9291g32 = (C9291g3) it.next();
                if (c9291g32.f39167a == c9291g3.f39167a && c9291g32.f39168b.equals(c9291g3.f39168b)) {
                    break;
                } else {
                    i9++;
                }
            }
            int i10 = i8 + i9;
            if (i9 < 0 || i10 < 0 || i10 >= m15454c.size()) {
                return;
            }
            c7402d.m12788F1();
            if (!c7402d.f30350T) {
                c7402d.mo5719k0(i9, i10);
                return;
            }
            List list = m15454c;
            ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(Integer.valueOf(((C9291g3) it2.next()).f39167a));
            }
            ArrayList m2334t1 = AbstractC1147p.m2334t1(arrayList);
            m2334t1.add(i10, m2334t1.remove(i9));
            c7402d.m12812y1(new C0094s0(AbstractC1147p.m2331q1(m2334t1), System.nanoTime()));
        }
    }

    /* renamed from: c */
    public static List m15454c() {
        C4665P c4665p;
        Bundle bundle;
        ListeningService listeningService = ListeningService.f26595z;
        C1157z c1157z = C1157z.f3959m;
        if (listeningService != null) {
            C7402D c7402d = listeningService.f26596s;
            if (c7402d == null) {
                AbstractC5444k.m9032l("player");
                throw null;
            }
            C4662M mo5676O0 = c7402d.mo5676O0();
            if (mo5676O0 != null && (c4665p = mo5676O0.f18123d) != null && (bundle = c4665p.f18207I) != null && bundle.getInt("mode") == EnumC9062H4.f37943x.f37946m) {
                AbstractC4706p0 mo5733r0 = c7402d.mo5733r0();
                AbstractC5444k.m9027g(mo5733r0, "getCurrentTimeline(...)");
                c7402d.m12788F1();
                boolean z8 = c7402d.f30350T;
                C1326d m7859A = AbstractC4759u.m7859A();
                int mo338a = mo5733r0.mo338a(z8);
                while (mo338a != -1) {
                    C4662M mo5678P0 = c7402d.mo5678P0(mo338a);
                    AbstractC5444k.m9027g(mo5678P0, "getMediaItemAt(...)");
                    m7859A.add(new C9291g3(mo338a, mo5678P0, mo338a == c7402d.mo5699a0()));
                    mo338a = mo5733r0.mo340e(mo338a, 0, z8);
                }
                return AbstractC4759u.m7898t(m7859A);
            }
        }
        return c1157z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0086  */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m15455d(int i8) {
        String str;
        C7402D c7402d;
        ListeningService listeningService = ListeningService.f26595z;
        if (listeningService == null) {
            return;
        }
        Handler handler = listeningService.f26599v;
        RunnableC1218c runnableC1218c = listeningService.f26601x;
        handler.removeCallbacks(runnableC1218c);
        if (i8 == -1) {
            C7402D c7402d2 = listeningService.f26596s;
            if (c7402d2 == null) {
                AbstractC5444k.m9032l("player");
                throw null;
            }
            C4662M mo5676O0 = c7402d2.mo5676O0();
            if (mo5676O0 != null) {
                str = mo5676O0.f18120a;
                ListeningService.f26592B = str;
                c7402d = listeningService.f26596s;
                if (c7402d != null) {
                    AbstractC5444k.m9032l("player");
                    throw null;
                }
                ?? r42 = str != null ? 1 : 0;
                c7402d.m12788F1();
                if (c7402d.f30358b0 != r42) {
                    c7402d.f30358b0 = r42;
                    c7402d.f30391y.f30469t.m9242b(23, r42, 0).m9239b();
                }
                if (ListeningService.f26592B != null) {
                    C9528m0 c9528m0 = ListeningService.f26591A;
                    c9528m0.getClass();
                    c9528m0.m15773k(null, -1L);
                    return;
                }
                long m6301E = AbstractC3487a.m6301E(i8, 0, 180) * 60000;
                C9528m0 c9528m02 = ListeningService.f26591A;
                Long valueOf = Long.valueOf(m6301E != 0 ? SystemClock.elapsedRealtime() + m6301E : 0L);
                c9528m02.getClass();
                c9528m02.m15773k(null, valueOf);
                if (m6301E > 0) {
                    handler.postDelayed(runnableC1218c, m6301E);
                    return;
                }
                return;
            }
        }
        str = null;
        ListeningService.f26592B = str;
        c7402d = listeningService.f26596s;
        if (c7402d != null) {
        }
    }

    /* renamed from: e */
    public static void m15456e(List list, int i8, long j8, boolean z8, boolean z9, int i9) {
        C0911j c0911j;
        C4665P c4665p;
        Bundle bundle;
        C9301h3 c9301h3 = ListeningService.f26594y;
        if ((i9 & 8) != 0) {
            z8 = true;
        }
        if ((i9 & 16) != 0) {
            z9 = false;
        }
        AbstractC5444k.m9028h(list, "items");
        ListeningService listeningService = ListeningService.f26595z;
        if (listeningService == null) {
            return;
        }
        if (!z9 || j8 <= 0) {
            c0911j = null;
        } else {
            String str = ((C4662M) list.get(i8)).f18120a;
            AbstractC5444k.m9027g(str, "mediaId");
            c0911j = new C0911j(str, Long.valueOf(j8));
        }
        listeningService.f26598u = c0911j;
        C7402D c7402d = listeningService.f26596s;
        if (c7402d == null) {
            AbstractC5444k.m9032l("player");
            throw null;
        }
        C4662M c4662m = (C4662M) AbstractC1147p.m2301M0(list);
        boolean z10 = (c4662m == null || (c4665p = c4662m.f18123d) == null || (bundle = c4665p.f18207I) == null || bundle.getInt("mode") != EnumC9062H4.f37944y.f37946m) ? false : true;
        if (z10) {
            c7402d.mo5657F(false);
            c7402d.mo5714i(0);
        }
        c7402d.mo5695Y(new C4681d(z10 ? 1 : 2, 0, 1, 1, 0, false), true);
        c7402d.mo5722m(list, i8, j8);
        c7402d.mo5728p(z8);
        c7402d.mo5702c();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003b, code lost:
    
        if (p266e7.AbstractC7056w.m12391I0(r2, "audio-" + r5.f37946m + "-" + r6 + "-stream", false) == true) goto L14;
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m15457f(EnumC9062H4 enumC9062H4, int i8) {
        AbstractC5444k.m9028h(enumC9062H4, "mode");
        ListeningService listeningService = ListeningService.f26595z;
        if (listeningService != null) {
            C7402D c7402d = listeningService.f26596s;
            if (c7402d == null) {
                AbstractC5444k.m9032l("player");
                throw null;
            }
            C4662M mo5676O0 = c7402d.mo5676O0();
            if (mo5676O0 != null && (r2 = mo5676O0.f18120a) != null) {
            }
            c7402d = null;
            if (c7402d != null) {
                c7402d.stop();
                c7402d.mo5655E();
            }
        }
    }
}
