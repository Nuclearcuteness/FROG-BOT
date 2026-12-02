package p172U1;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p199X1.AbstractC5617G;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8316O;
import p301i6.C8354n0;

/* renamed from: U1.u0 */
/* loaded from: classes3.dex */
public class C4716u0 {

    /* renamed from: A */
    public boolean f18591A;

    /* renamed from: B */
    public boolean f18592B;

    /* renamed from: C */
    public boolean f18593C;

    /* renamed from: D */
    public HashMap f18594D;

    /* renamed from: E */
    public HashSet f18595E;

    /* renamed from: e */
    public int f18600e;

    /* renamed from: f */
    public int f18601f;

    /* renamed from: g */
    public int f18602g;

    /* renamed from: h */
    public int f18603h;

    /* renamed from: m */
    public C8354n0 f18608m;

    /* renamed from: n */
    public C8354n0 f18609n;

    /* renamed from: o */
    public int f18610o;

    /* renamed from: p */
    public C8354n0 f18611p;

    /* renamed from: q */
    public int f18612q;

    /* renamed from: r */
    public int f18613r;

    /* renamed from: s */
    public int f18614s;

    /* renamed from: t */
    public C8354n0 f18615t;

    /* renamed from: u */
    public C4714t0 f18616u;

    /* renamed from: v */
    public C8354n0 f18617v;

    /* renamed from: w */
    public int f18618w;

    /* renamed from: x */
    public boolean f18619x;

    /* renamed from: y */
    public int f18620y;

    /* renamed from: z */
    public boolean f18621z;

    /* renamed from: a */
    public int f18596a = Integer.MAX_VALUE;

    /* renamed from: b */
    public int f18597b = Integer.MAX_VALUE;

    /* renamed from: c */
    public int f18598c = Integer.MAX_VALUE;

    /* renamed from: d */
    public int f18599d = Integer.MAX_VALUE;

    /* renamed from: i */
    public int f18604i = Integer.MAX_VALUE;

    /* renamed from: j */
    public int f18605j = Integer.MAX_VALUE;

    /* renamed from: k */
    public boolean f18606k = true;

    /* renamed from: l */
    public boolean f18607l = true;

    public C4716u0() {
        C8316O c8316o = AbstractC8318Q.f35904n;
        C8354n0 c8354n0 = C8354n0.f35980q;
        this.f18608m = c8354n0;
        this.f18609n = c8354n0;
        this.f18610o = 0;
        this.f18611p = c8354n0;
        this.f18612q = 0;
        this.f18613r = Integer.MAX_VALUE;
        this.f18614s = Integer.MAX_VALUE;
        this.f18615t = c8354n0;
        this.f18616u = C4714t0.f18582d;
        this.f18617v = c8354n0;
        this.f18618w = 0;
        this.f18619x = true;
        this.f18620y = 0;
        this.f18621z = false;
        this.f18591A = false;
        this.f18592B = false;
        this.f18593C = false;
        this.f18594D = new HashMap();
        this.f18595E = new HashSet();
    }

    /* renamed from: g */
    public static C8354n0 m7814g(String[] strArr) {
        C8316O c8316o = AbstractC8318Q.f35904n;
        AbstractC8367u.m13979g(4, "initialCapacity");
        Object[] objArr = new Object[4];
        strArr.getClass();
        int length = strArr.length;
        int i8 = 0;
        int i9 = 0;
        while (i8 < length) {
            String str = strArr[i8];
            str.getClass();
            String m9278W = AbstractC5617G.m9278W(str);
            m9278W.getClass();
            int i10 = i9 + 1;
            int m13903g = AbstractC8312K.m13903g(objArr.length, i10);
            if (m13903g > objArr.length) {
                objArr = Arrays.copyOf(objArr, m13903g);
            }
            objArr[i9] = m9278W;
            i8++;
            i9 = i10;
        }
        return AbstractC8318Q.m13920n(i9, objArr);
    }

    /* renamed from: a */
    public void mo1390a(C4710r0 c4710r0) {
        this.f18594D.put(c4710r0.f18496a, c4710r0);
    }

    /* renamed from: b */
    public C4718v0 mo1391b() {
        return new C4718v0(this);
    }

    /* renamed from: c */
    public C4716u0 mo1392c() {
        this.f18594D.clear();
        return this;
    }

    /* renamed from: d */
    public C4716u0 mo1393d(int i8) {
        Iterator it = this.f18594D.values().iterator();
        while (it.hasNext()) {
            if (((C4710r0) it.next()).f18496a.f18451c == i8) {
                it.remove();
            }
        }
        return this;
    }

    /* renamed from: e */
    public C4716u0 mo1394e() {
        return mo1397j(Integer.MAX_VALUE, Integer.MAX_VALUE);
    }

    /* renamed from: f */
    public final void m7815f(C4718v0 c4718v0) {
        this.f18596a = c4718v0.f18662a;
        this.f18597b = c4718v0.f18663b;
        this.f18598c = c4718v0.f18664c;
        this.f18599d = c4718v0.f18665d;
        this.f18600e = c4718v0.f18666e;
        this.f18601f = c4718v0.f18667f;
        this.f18602g = c4718v0.f18668g;
        this.f18603h = c4718v0.f18669h;
        this.f18604i = c4718v0.f18670i;
        this.f18605j = c4718v0.f18671j;
        this.f18606k = c4718v0.f18672k;
        this.f18607l = c4718v0.f18673l;
        this.f18608m = c4718v0.f18674m;
        this.f18609n = c4718v0.f18675n;
        this.f18610o = c4718v0.f18676o;
        this.f18611p = c4718v0.f18677p;
        this.f18612q = c4718v0.f18678q;
        this.f18613r = c4718v0.f18679r;
        this.f18614s = c4718v0.f18680s;
        this.f18615t = c4718v0.f18681t;
        this.f18616u = c4718v0.f18682u;
        this.f18617v = c4718v0.f18683v;
        this.f18618w = c4718v0.f18684w;
        this.f18619x = c4718v0.f18685x;
        this.f18620y = c4718v0.f18686y;
        this.f18621z = c4718v0.f18687z;
        this.f18591A = c4718v0.f18657A;
        this.f18592B = c4718v0.f18658B;
        this.f18593C = c4718v0.f18659C;
        this.f18595E = new HashSet(c4718v0.f18661E);
        this.f18594D = new HashMap(c4718v0.f18660D);
    }

    /* renamed from: h */
    public C4716u0 mo1395h(Set set) {
        this.f18595E.clear();
        this.f18595E.addAll(set);
        return this;
    }

    /* renamed from: i */
    public C4716u0 mo1396i() {
        this.f18620y = -3;
        return this;
    }

    /* renamed from: j */
    public C4716u0 mo1397j(int i8, int i9) {
        this.f18596a = i8;
        this.f18597b = i9;
        return this;
    }

    /* renamed from: k */
    public C4716u0 mo1398k(C4710r0 c4710r0) {
        mo1393d(c4710r0.f18496a.f18451c);
        this.f18594D.put(c4710r0.f18496a, c4710r0);
        return this;
    }

    /* renamed from: l */
    public C4716u0 mo1399l(String... strArr) {
        this.f18611p = m7814g(strArr);
        return this;
    }

    /* renamed from: m */
    public C4716u0 mo1400m() {
        return mo1401n(new String[0]);
    }

    /* renamed from: n */
    public C4716u0 mo1401n(String... strArr) {
        this.f18617v = m7814g(strArr);
        this.f18619x = false;
        return this;
    }

    /* renamed from: o */
    public C4716u0 mo1402o() {
        this.f18618w = 0;
        this.f18619x = false;
        return this;
    }

    /* renamed from: p */
    public C4716u0 mo1403p(int i8, boolean z8) {
        if (z8) {
            this.f18595E.add(Integer.valueOf(i8));
            return this;
        }
        this.f18595E.remove(Integer.valueOf(i8));
        return this;
    }
}
