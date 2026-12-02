package p320k5;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p119N6.C3208b;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5128c0;
import p188W.C5136g0;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.C7636F0;
import p293h7.C7640H0;
import p300i5.C8077d6;
import p340m7.AbstractC10217o;
import p340m7.C10207e;
import p357o7.C10363e;

/* renamed from: k5.s0 */
/* loaded from: classes3.dex */
public final class C9402s0 {

    /* renamed from: a */
    public final SharedPreferences f39682a;

    /* renamed from: b */
    public final Context f39683b;

    /* renamed from: c */
    public final EnumMap f39684c;

    /* renamed from: d */
    public final C10207e f39685d;

    /* renamed from: e */
    public C7636F0 f39686e;

    /* renamed from: f */
    public final C5136g0 f39687f;

    /* renamed from: g */
    public final C9060H2 f39688g;

    /* renamed from: h */
    public final EnumC9062H4 f39689h;

    /* renamed from: i */
    public final C5136g0 f39690i;

    /* renamed from: j */
    public final C5136g0 f39691j;

    /* renamed from: k */
    public final C5136g0 f39692k;

    /* renamed from: l */
    public final C5136g0 f39693l;

    /* renamed from: m */
    public final C5136g0 f39694m;

    /* renamed from: n */
    public final C5136g0 f39695n;

    /* renamed from: o */
    public final C5128c0 f39696o;

    /* renamed from: p */
    public final C5136g0 f39697p;

    /* renamed from: q */
    public final C5136g0 f39698q;

    /* renamed from: r */
    public final C5136g0 f39699r;

    /* renamed from: s */
    public final C5136g0 f39700s;

    /* renamed from: t */
    public final C5128c0 f39701t;

    /* renamed from: u */
    public final C5136g0 f39702u;

    public C9402s0(Context context) {
        Object obj;
        C9235a7.f38924a.m15391d(context);
        SharedPreferences sharedPreferences = context.getSharedPreferences("app", 0);
        this.f39682a = sharedPreferences;
        this.f39683b = context.getApplicationContext();
        this.f39684c = new EnumMap(EnumC9062H4.class);
        C7640H0 m13223d = AbstractC7635F.m13223d();
        C10363e c10363e = AbstractC7655P.f31475a;
        this.f39685d = AbstractC7635F.m13221b(AbstractC4759u.m7874R(m13223d, AbstractC10217o.f43607a.f36049r));
        String string = sharedPreferences.getString("headOrder", null);
        String string2 = sharedPreferences.getString("hiddenHeads", null);
        boolean z8 = sharedPreferences.getBoolean("headSixUnlocked", false);
        C3208b c3208b = EnumC9062H4.f37936A;
        ArrayList arrayList = new ArrayList();
        Iterator it = c3208b.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((EnumC9062H4) next) != EnumC9062H4.f37942w || z8) {
                arrayList.add(next);
            }
        }
        List m15192w = AbstractC9053G4.m15192w(string, arrayList);
        List list = m15192w;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj2 = arrayList.get(i8);
            i8++;
            if (!m15192w.contains((EnumC9062H4) obj2)) {
                arrayList2.add(obj2);
            }
        }
        ArrayList m2317c1 = AbstractC1147p.m2317c1(list, arrayList2);
        Set m2337w1 = AbstractC1147p.m2337w1(AbstractC9053G4.m15192w(string2, arrayList));
        if (!m2317c1.isEmpty()) {
            int size2 = m2317c1.size();
            int i9 = 0;
            while (i9 < size2) {
                Object obj3 = m2317c1.get(i9);
                i9++;
                if (!m2337w1.contains((EnumC9062H4) obj3)) {
                    break;
                }
            }
        }
        m2337w1 = AbstractC1130L.m2240S(m2337w1, AbstractC1147p.m2299K0(m2317c1));
        C9051G2 c9051g2 = new C9051G2(m2317c1, m2337w1, z8);
        C5112U c5112u = C5112U.f20651r;
        this.f39687f = AbstractC5157r.m8564S(c9051g2, c5112u);
        this.f39688g = new C9060H2();
        C3208b c3208b2 = EnumC9062H4.f37936A;
        int i10 = this.f39682a.getInt("mode", 0);
        EnumC9062H4 enumC9062H4 = (EnumC9062H4) ((i10 < 0 || i10 >= c3208b2.mo2237a()) ? EnumC9062H4.f37937r : c3208b2.get(i10));
        this.f39689h = enumC9062H4;
        C9051G2 m15633c = m15633c();
        m15633c.getClass();
        AbstractC5444k.m9028h(enumC9062H4, "requested");
        enumC9062H4 = m15633c.m15168c(enumC9062H4) ? enumC9062H4 : null;
        this.f39690i = AbstractC5157r.m8564S(enumC9062H4 == null ? (EnumC9062H4) AbstractC1147p.m2299K0(m15633c.m15167b()) : enumC9062H4, c5112u);
        this.f39691j = AbstractC5157r.m8564S(Boolean.valueOf(this.f39682a.getBoolean("adultAccessAccepted", false)), c5112u);
        this.f39692k = AbstractC5157r.m8564S(Boolean.valueOf(this.f39682a.getBoolean("reduceMotion", false)), c5112u);
        this.f39693l = AbstractC5157r.m8564S(Boolean.valueOf(this.f39682a.getBoolean("compactGrid", false)), c5112u);
        this.f39694m = AbstractC5157r.m8564S(Boolean.valueOf(this.f39682a.getBoolean("showFps", false)), c5112u);
        this.f39695n = AbstractC5157r.m8564S(Boolean.valueOf(this.f39682a.getBoolean("showGrid", true)), c5112u);
        this.f39696o = AbstractC5157r.m8561P(AbstractC3487a.m6300D(this.f39682a.getFloat("tiltIntensity", 0.65f), 0.0f, 1.0f));
        this.f39697p = AbstractC5157r.m8564S(Boolean.valueOf(this.f39682a.getBoolean("tilt", true)), c5112u);
        this.f39698q = AbstractC5157r.m8564S(Boolean.valueOf(this.f39682a.getBoolean("blur", true)), c5112u);
        C9005B1 c9005b1 = EnumC8999A4.f37676n;
        String string3 = this.f39682a.getString("mangaReadingMode", null);
        c9005b1.getClass();
        Iterator it2 = EnumC8999A4.f37680r.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it2.next();
                if (AbstractC5444k.m9023c(((EnumC8999A4) obj).name(), string3)) {
                    break;
                }
            }
        }
        EnumC8999A4 enumC8999A4 = (EnumC8999A4) obj;
        this.f39699r = AbstractC5157r.m8564S(enumC8999A4 == null ? EnumC8999A4.f37677o : enumC8999A4, c5112u);
        this.f39700s = AbstractC5157r.m8564S(Boolean.valueOf(this.f39682a.getBoolean("mangaSmoothScrolling", false)), c5112u);
        this.f39701t = AbstractC5157r.m8561P(this.f39682a.getFloat("uiScale", 1.0f));
        this.f39702u = AbstractC5157r.m8564S(null, c5112u);
        if (m15636f() != this.f39689h) {
            this.f39682a.edit().putInt("mode", m15636f().ordinal()).apply();
        }
        EnumC9062H4 m15636f = m15636f();
        EnumC9062H4 enumC9062H42 = EnumC9062H4.f37942w;
        if (m15636f == enumC9062H42 && m15631a() && m15633c().m15168c(enumC9062H42)) {
            m15642l(2800L);
        }
    }

    /* renamed from: a */
    public final boolean m15631a() {
        return ((Boolean) this.f39691j.getValue()).booleanValue();
    }

    /* renamed from: b */
    public final boolean m15632b() {
        return ((Boolean) this.f39693l.getValue()).booleanValue();
    }

    /* renamed from: c */
    public final C9051G2 m15633c() {
        return (C9051G2) this.f39687f.getValue();
    }

    /* renamed from: d */
    public final EnumC8999A4 m15634d() {
        return (EnumC8999A4) this.f39699r.getValue();
    }

    /* renamed from: e */
    public final boolean m15635e() {
        return ((Boolean) this.f39700s.getValue()).booleanValue();
    }

    /* renamed from: f */
    public final EnumC9062H4 m15636f() {
        return (EnumC9062H4) this.f39690i.getValue();
    }

    /* renamed from: g */
    public final boolean m15637g() {
        return ((Boolean) this.f39692k.getValue()).booleanValue();
    }

    /* renamed from: h */
    public final boolean m15638h(EnumC9062H4 enumC9062H4) {
        AbstractC5444k.m9028h(enumC9062H4, "mode");
        return m15633c().m15168c(enumC9062H4);
    }

    /* renamed from: i */
    public final void m15639i() {
        Object obj;
        ArrayList m15167b = m15633c().m15167b();
        int size = m15167b.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size) {
                obj = null;
                break;
            }
            obj = m15167b.get(i8);
            i8++;
            if (((EnumC9062H4) obj) != EnumC9062H4.f37942w) {
                break;
            }
        }
        EnumC9062H4 enumC9062H4 = (EnumC9062H4) obj;
        if (enumC9062H4 == null) {
            C9051G2 m15633c = m15633c();
            enumC9062H4 = EnumC9062H4.f37937r;
            this.f39687f.setValue(m15633c.m15169d(enumC9062H4, true));
            m15641k();
        }
        m15644n(enumC9062H4);
    }

    /* renamed from: j */
    public final void m15640j(EnumC9062H4 enumC9062H4, int i8) {
        AbstractC5444k.m9028h(enumC9062H4, "mode");
        C9051G2 m15633c = m15633c();
        m15633c.getClass();
        List list = m15633c.f37885a;
        int indexOf = list.indexOf(enumC9062H4);
        if (indexOf >= 0 && i8 >= 0) {
            List list2 = list;
            if (i8 < list2.size() && indexOf != i8) {
                ArrayList m2334t1 = AbstractC1147p.m2334t1(list2);
                m2334t1.remove(indexOf);
                m2334t1.add(i8, enumC9062H4);
                m15633c = C9051G2.m15166a(m15633c, m2334t1, null, 6);
            }
        }
        if (m15633c.equals(m15633c())) {
            return;
        }
        this.f39688g.f37924a = 0;
        this.f39687f.setValue(m15633c);
        m15641k();
    }

    /* renamed from: k */
    public final void m15641k() {
        this.f39682a.edit().putString("headOrder", AbstractC1147p.m2306R0(m15633c().f37885a, ",", null, null, 0, null, new C8077d6(20), 30)).putString("hiddenHeads", AbstractC1147p.m2306R0(m15633c().f37886b, ",", null, null, 0, null, new C8077d6(21), 30)).putBoolean("headSixUnlocked", m15633c().f37887c).apply();
    }

    /* renamed from: l */
    public final void m15642l(long j8) {
        C9181U7 m15643m = m15643m(EnumC9062H4.f37942w);
        C7636F0 c7636f0 = this.f39686e;
        if (c7636f0 != null) {
            c7636f0.mo13203c(null);
        }
        this.f39686e = AbstractC7635F.m13243x(this.f39685d, null, null, new C9393r0(j8, this, m15643m, null), 3);
    }

    /* renamed from: m */
    public final synchronized C9181U7 m15643m(EnumC9062H4 enumC9062H4) {
        Object obj;
        try {
            AbstractC5444k.m9028h(enumC9062H4, "m");
            EnumMap enumMap = this.f39684c;
            obj = enumMap.get(enumC9062H4);
            if (obj == null) {
                Context context = this.f39683b;
                AbstractC5444k.m9027g(context, "appContext");
                obj = new C9181U7(context, enumC9062H4);
                enumMap.put((EnumMap) enumC9062H4, (EnumC9062H4) obj);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (C9181U7) obj;
    }

    /* renamed from: n */
    public final void m15644n(EnumC9062H4 enumC9062H4) {
        AbstractC5444k.m9028h(enumC9062H4, "to");
        if (m15633c().m15168c(enumC9062H4)) {
            this.f39690i.setValue(enumC9062H4);
            this.f39682a.edit().putInt("mode", enumC9062H4.ordinal()).apply();
            if (enumC9062H4 == EnumC9062H4.f37942w && m15631a()) {
                m15642l(350L);
            }
        }
    }

    /* renamed from: o */
    public final void m15645o(EnumC8999A4 enumC8999A4) {
        AbstractC5444k.m9028h(enumC8999A4, "value");
        this.f39699r.setValue(enumC8999A4);
        this.f39682a.edit().putString("mangaReadingMode", enumC8999A4.name()).apply();
    }

    /* renamed from: p */
    public final void m15646p(boolean z8) {
        this.f39700s.setValue(Boolean.valueOf(z8));
        this.f39682a.edit().putBoolean("mangaSmoothScrolling", z8).apply();
    }
}
