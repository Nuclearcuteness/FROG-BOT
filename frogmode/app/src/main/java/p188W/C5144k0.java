package p188W;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Build;
import java.util.ArrayList;
import p016B7.AbstractC0387c;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p137Q0.C3636q;
import p166T3.C4521v;
import p195W6.AbstractC5444k;
import p210Y3.AbstractC5757n;
import p210Y3.C5750g;
import p210Y3.C5754k;
import p210Y3.C5755l;
import p213Y6.AbstractC5779a;
import p218Z3.C5793d;
import p218Z3.C5795f;
import p218Z3.C5796g;
import p218Z3.InterfaceC5794e;
import p227a4.AbstractC5914g;
import p227a4.C5908a;
import p247c4.C6510s;
import p266e7.AbstractC7049p;
import p322k7.AbstractC9502Z;
import p322k7.InterfaceC9517h;
import p408v0.C11411A;
import p408v0.C11412B;
import p408v0.C11432k;
import p408v0.C11433l;
import p408v0.C11434m;
import p408v0.C11435n;
import p408v0.C11436o;
import p408v0.C11438q;
import p408v0.C11440s;
import p408v0.C11441t;
import p408v0.C11442u;
import p408v0.C11443v;
import p408v0.C11446y;
import p449z7.AbstractC12474H;
import p449z7.C12503x;

/* renamed from: W.k0 */
/* loaded from: classes.dex */
public final class C5144k0 {

    /* renamed from: a */
    public final ArrayList f20693a;

    public C5144k0(C3636q c3636q) {
        C5750g c5750g;
        AbstractC5444k.m9028h(c3636q, "trackers");
        C5793d c5793d = new C5793d((AbstractC5914g) c3636q.f13181b, 0);
        C5793d c5793d2 = new C5793d((C5908a) c3636q.f13182c);
        C5793d c5793d3 = new C5793d((AbstractC5914g) c3636q.f13184e, 4);
        AbstractC5914g abstractC5914g = (AbstractC5914g) c3636q.f13183d;
        C5793d c5793d4 = new C5793d(abstractC5914g, 2);
        C5793d c5793d5 = new C5793d(abstractC5914g, 3);
        C5796g c5796g = new C5796g(abstractC5914g);
        C5795f c5795f = new C5795f(abstractC5914g);
        if (Build.VERSION.SDK_INT >= 28) {
            String str = AbstractC5757n.f22783a;
            Context context = (Context) c3636q.f13180a;
            AbstractC5444k.m9028h(context, "context");
            Object systemService = context.getSystemService("connectivity");
            AbstractC5444k.m9026f(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            c5750g = new C5750g((ConnectivityManager) systemService);
        } else {
            c5750g = null;
        }
        this.f20693a = AbstractC1145n.m2276j0(new InterfaceC5794e[]{c5793d, c5793d2, c5793d3, c5793d4, c5793d5, c5796g, c5795f, c5750g});
    }

    /* renamed from: a */
    public void m8397a(int i8) {
        ArrayList arrayList = this.f20693a;
        if (arrayList.isEmpty() || !(((Number) arrayList.get(0)).intValue() == i8 || ((Number) AbstractC5147m.m8441l(1, arrayList)).intValue() == i8)) {
            int size = arrayList.size();
            arrayList.add(Integer.valueOf(i8));
            while (size > 0) {
                int i9 = ((size + 1) >>> 1) - 1;
                int intValue = ((Number) arrayList.get(i9)).intValue();
                if (i8 <= intValue) {
                    break;
                }
                arrayList.set(size, Integer.valueOf(intValue));
                size = i9;
            }
            arrayList.set(size, Integer.valueOf(i8));
        }
    }

    /* renamed from: b */
    public void m8398b(String str, String str2) {
        AbstractC5444k.m9028h(str, "name");
        AbstractC5444k.m9028h(str2, "value");
        AbstractC12474H.m19723a(str);
        AbstractC12474H.m19724b(str2, str);
        m8400d(str, str2);
    }

    /* renamed from: c */
    public void m8399c(String str) {
        int m12351Z0 = AbstractC7049p.m12351Z0(str, ':', 1, 4);
        if (m12351Z0 != -1) {
            String substring = str.substring(0, m12351Z0);
            AbstractC5444k.m9027g(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            String substring2 = str.substring(m12351Z0 + 1);
            AbstractC5444k.m9027g(substring2, "this as java.lang.String).substring(startIndex)");
            m8400d(substring, substring2);
            return;
        }
        if (str.charAt(0) != ':') {
            m8400d("", str);
            return;
        }
        String substring3 = str.substring(1);
        AbstractC5444k.m9027g(substring3, "this as java.lang.String).substring(startIndex)");
        m8400d("", substring3);
    }

    /* renamed from: d */
    public void m8400d(String str, String str2) {
        AbstractC5444k.m9028h(str, "name");
        AbstractC5444k.m9028h(str2, "value");
        ArrayList arrayList = this.f20693a;
        arrayList.add(str);
        arrayList.add(AbstractC7049p.m12333E1(str2).toString());
    }

    /* renamed from: e */
    public void m8401e(String str, String str2) {
        AbstractC5444k.m9028h(str, "name");
        AbstractC5444k.m9028h(str2, "value");
        if (str.length() <= 0) {
            throw new IllegalArgumentException("name is empty");
        }
        int length = str.length();
        for (int i8 = 0; i8 < length; i8++) {
            char charAt = str.charAt(i8);
            if ('!' > charAt || charAt >= 127) {
                throw new IllegalArgumentException(AbstractC0387c.m940j("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i8), str).toString());
            }
        }
        m8400d(str, str2);
    }

    /* renamed from: f */
    public void m8402f(float f8, float f9, float f10, float f11, boolean z8) {
        this.f20693a.add(new C11440s(f8, f9, 0.0f, false, z8, f10, f11));
    }

    /* renamed from: g */
    public boolean m8403g(C6510s c6510s) {
        ArrayList arrayList = this.f20693a;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            if (((InterfaceC5794e) obj).mo9550b(c6510s)) {
                arrayList2.add(obj);
            }
        }
        if (!arrayList2.isEmpty()) {
            C4521v.m7575e().m7577a(AbstractC5757n.f22783a, "Work " + c6510s.f26274a + " constrained by " + AbstractC1147p.m2306R0(arrayList2, null, null, null, 0, null, C5754k.f22776n, 31));
        }
        return arrayList2.isEmpty();
    }

    /* renamed from: h */
    public C12503x m8404h() {
        return new C12503x((String[]) this.f20693a.toArray(new String[0]));
    }

    /* renamed from: i */
    public void m8405i() {
        this.f20693a.add(C11432k.f48571c);
    }

    /* renamed from: j */
    public void m8406j(float f8, float f9, float f10, float f11, float f12, float f13) {
        this.f20693a.add(new C11433l(f8, f9, f10, f11, f12, f13));
    }

    /* renamed from: k */
    public void m8407k(float f8, float f9, float f10, float f11, float f12, float f13) {
        this.f20693a.add(new C11441t(f8, f9, f10, f11, f12, f13));
    }

    /* renamed from: l */
    public String m8408l(String str) {
        AbstractC5444k.m9028h(str, "name");
        ArrayList arrayList = this.f20693a;
        int size = arrayList.size() - 2;
        int m9606z = AbstractC5779a.m9606z(size, 0, -2);
        if (m9606z > size) {
            return null;
        }
        while (!str.equalsIgnoreCase((String) arrayList.get(size))) {
            if (size == m9606z) {
                return null;
            }
            size -= 2;
        }
        return (String) arrayList.get(size + 1);
    }

    /* renamed from: m */
    public void m8409m(float f8) {
        this.f20693a.add(new C11434m(f8));
    }

    /* renamed from: n */
    public void m8410n(float f8) {
        this.f20693a.add(new C11442u(f8));
    }

    /* renamed from: o */
    public void m8411o(float f8, float f9) {
        this.f20693a.add(new C11435n(f8, f9));
    }

    /* renamed from: p */
    public void m8412p(float f8, float f9) {
        this.f20693a.add(new C11443v(f8, f9));
    }

    /* renamed from: q */
    public void m8413q(float f8, float f9) {
        this.f20693a.add(new C11436o(f8, f9));
    }

    /* renamed from: r */
    public void m8414r(float f8, float f9, float f10, float f11) {
        this.f20693a.add(new C11438q(f8, f9, f10, f11));
    }

    /* renamed from: s */
    public void m8415s(float f8, float f9, float f10, float f11) {
        this.f20693a.add(new C11446y(f8, f9, f10, f11));
    }

    /* renamed from: t */
    public void m8416t(String str) {
        AbstractC5444k.m9028h(str, "name");
        int i8 = 0;
        while (true) {
            ArrayList arrayList = this.f20693a;
            if (i8 >= arrayList.size()) {
                return;
            }
            if (str.equalsIgnoreCase((String) arrayList.get(i8))) {
                arrayList.remove(i8);
                arrayList.remove(i8);
                i8 -= 2;
            }
            i8 += 2;
        }
    }

    /* renamed from: u */
    public void m8417u(String str, String str2) {
        AbstractC5444k.m9028h(str, "name");
        AbstractC5444k.m9028h(str2, "value");
        AbstractC12474H.m19723a(str);
        AbstractC12474H.m19724b(str2, str);
        m8416t(str);
        m8400d(str, str2);
    }

    /* renamed from: v */
    public int m8418v() {
        int intValue;
        ArrayList arrayList = this.f20693a;
        if (arrayList.size() <= 0) {
            AbstractC5157r.m8546A("Set is empty");
            throw null;
        }
        int intValue2 = ((Number) arrayList.get(0)).intValue();
        while (!arrayList.isEmpty() && ((Number) arrayList.get(0)).intValue() == intValue2) {
            arrayList.set(0, AbstractC1147p.m2307S0(arrayList));
            arrayList.remove(arrayList.size() - 1);
            int size = arrayList.size();
            int size2 = arrayList.size() >>> 1;
            int i8 = 0;
            while (i8 < size2) {
                int intValue3 = ((Number) arrayList.get(i8)).intValue();
                int i9 = (i8 + 1) * 2;
                int i10 = i9 - 1;
                int intValue4 = ((Number) arrayList.get(i10)).intValue();
                if (i9 >= size || (intValue = ((Number) arrayList.get(i9)).intValue()) <= intValue4) {
                    if (intValue4 > intValue3) {
                        arrayList.set(i8, Integer.valueOf(intValue4));
                        arrayList.set(i10, Integer.valueOf(intValue3));
                        i8 = i10;
                    }
                } else if (intValue > intValue3) {
                    arrayList.set(i8, Integer.valueOf(intValue));
                    arrayList.set(i9, Integer.valueOf(intValue3));
                    i8 = i9;
                }
            }
        }
        return intValue2;
    }

    /* renamed from: w */
    public InterfaceC9517h m8419w(C6510s c6510s) {
        AbstractC5444k.m9028h(c6510s, "spec");
        ArrayList arrayList = this.f20693a;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            if (((InterfaceC5794e) obj).mo9549a(c6510s)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
        int size2 = arrayList2.size();
        int i9 = 0;
        while (i9 < size2) {
            Object obj2 = arrayList2.get(i9);
            i9++;
            arrayList3.add(((InterfaceC5794e) obj2).mo9551c(c6510s.f26283j));
        }
        return AbstractC9502Z.m15754h(new C5755l(0, (InterfaceC9517h[]) AbstractC1147p.m2332r1(arrayList3).toArray(new InterfaceC9517h[0])));
    }

    /* renamed from: x */
    public void m8420x(float f8) {
        this.f20693a.add(new C11412B(f8));
    }

    /* renamed from: y */
    public void m8421y(float f8) {
        this.f20693a.add(new C11411A(f8));
    }

    public C5144k0(int i8) {
        switch (i8) {
            case 1:
                this.f20693a = new ArrayList();
                break;
            case 2:
            default:
                this.f20693a = new ArrayList();
                break;
            case 3:
                this.f20693a = new ArrayList(32);
                break;
            case 4:
                this.f20693a = new ArrayList(20);
                break;
        }
    }
}
