package p395t2;

import android.net.Uri;
import android.os.Handler;
import android.util.SparseIntArray;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p003A2.AbstractC0057a;
import p003A2.C0031B0;
import p003A2.C0039H;
import p003A2.C0074i0;
import p029D2.C0559E;
import p029D2.C0571l;
import p029D2.C0572m;
import p029D2.C0580u;
import p029D2.C0584y;
import p029D2.C0585z;
import p029D2.InterfaceC0583x;
import p058G5.AbstractC1302e;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4650E;
import p172U1.C4656H;
import p172U1.C4662M;
import p172U1.C4710r0;
import p172U1.C4718v0;
import p172U1.C4722x0;
import p199X1.AbstractC5617G;
import p270f2.RunnableC7125f0;
import p279g2.InterfaceC7467v0;
import p301i6.AbstractC8303B0;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;
import p320k5.C9091K6;
import p335m2.RunnableC10124e;
import p358p.C10463l;

/* renamed from: t2.f */
/* loaded from: classes3.dex */
public final class C10983f {

    /* renamed from: p */
    public static final C0572m f46656p;

    /* renamed from: a */
    public final C4656H f46657a;

    /* renamed from: b */
    public final AbstractC0057a f46658b;

    /* renamed from: c */
    public final int f46659c;

    /* renamed from: d */
    public final C0580u f46660d;

    /* renamed from: e */
    public final InterfaceC7467v0 f46661e;

    /* renamed from: f */
    public final SparseIntArray f46662f;

    /* renamed from: g */
    public final Handler f46663g;

    /* renamed from: h */
    public boolean f46664h;

    /* renamed from: i */
    public boolean f46665i;

    /* renamed from: j */
    public C0585z f46666j;

    /* renamed from: k */
    public C10982e f46667k;

    /* renamed from: l */
    public C0031B0[] f46668l;

    /* renamed from: m */
    public C0585z[] f46669m;

    /* renamed from: n */
    public List[][] f46670n;

    /* renamed from: o */
    public List[][] f46671o;

    static {
        C0572m c0572m = C0572m.f2035x0;
        c0572m.getClass();
        C0571l c0571l = new C0571l(c0572m);
        c0571l.f18593C = true;
        c0571l.f2013J = false;
        f46656p = new C0572m(c0571l);
    }

    public C10983f(C4662M c4662m, AbstractC0057a abstractC0057a, C0572m c0572m, InterfaceC7467v0 interfaceC7467v0) {
        C4656H c4656h = c4662m.f18121b;
        c4656h.getClass();
        this.f46657a = c4656h;
        this.f46658b = abstractC0057a;
        this.f46659c = abstractC0057a == null ? 0 : abstractC0057a instanceof C0074i0 ? 1 : 2;
        C0580u c0580u = new C0580u(c0572m, new C10463l(7), null);
        this.f46660d = c0580u;
        this.f46661e = interfaceC7467v0;
        this.f46662f = new SparseIntArray();
        c0580u.mo1376c(new C9091K6(9), new C10981d());
        this.f46663g = AbstractC5617G.m9309o(null);
    }

    /* renamed from: a */
    public static void m17942a(C10983f c10983f) {
        c10983f.f46667k.getClass();
        c10983f.f46667k.f46654v.getClass();
        c10983f.f46667k.f46652t.getClass();
        boolean z8 = true;
        int i8 = c10983f.f46659c;
        if (i8 == 2) {
            int length = c10983f.f46667k.f46654v.length;
            int size = c10983f.f46661e.size();
            c10983f.f46670n = (List[][]) Array.newInstance((Class<?>) List.class, length, size);
            c10983f.f46671o = (List[][]) Array.newInstance((Class<?>) List.class, length, size);
            for (int i9 = 0; i9 < length; i9++) {
                for (int i10 = 0; i10 < size; i10++) {
                    c10983f.f46670n[i9][i10] = new ArrayList();
                    c10983f.f46671o[i9][i10] = Collections.unmodifiableList(c10983f.f46670n[i9][i10]);
                }
            }
            c10983f.f46668l = new C0031B0[length];
            c10983f.f46669m = new C0585z[length];
            for (int i11 = 0; i11 < length; i11++) {
                c10983f.f46668l[i11] = c10983f.f46667k.f46654v[i11].mo74o();
                C0559E m17949h = c10983f.m17949h(i11);
                c10983f.f46660d.getClass();
                C0585z[] c0585zArr = c10983f.f46669m;
                C0585z c0585z = m17949h.f1949e;
                c0585z.getClass();
                c0585zArr[i11] = c0585z;
            }
            c10983f.f46664h = true;
            c10983f.f46665i = true;
        } else {
            AbstractC3489c.m6426F(i8 == 1);
            c10983f.f46667k.f46653u.getClass();
            c10983f.f46664h = true;
            z8 = false;
        }
        Handler handler = c10983f.f46663g;
        handler.getClass();
        handler.post(new RunnableC10124e(c10983f, z8));
    }

    /* renamed from: b */
    public final void m17943b(int i8, C4718v0 c4718v0) {
        C0580u c0580u = this.f46660d;
        c0580u.mo1380i(c4718v0);
        m17949h(i8);
        AbstractC8303B0 it = c4718v0.f18660D.values().iterator();
        while (it.hasNext()) {
            c0580u.mo1380i(c4718v0.mo1404a().mo1398k((C4710r0) it.next()).mo1391b());
            m17949h(i8);
        }
    }

    /* renamed from: c */
    public final void m17944c() {
        AbstractC3489c.m6426F(this.f46659c == 2);
        AbstractC3489c.m6426F(this.f46664h);
        AbstractC3489c.m6426F(this.f46665i);
    }

    /* renamed from: d */
    public final C10994q m17945d(String str, byte[] bArr) {
        byte[] bArr2;
        C4656H c4656h = this.f46657a;
        Uri uri = c4656h.f18070a;
        String m7742q = AbstractC4668T.m7742q(c4656h.f18071b);
        ArrayList arrayList = null;
        C4650E c4650e = c4656h.f18072c;
        if (c4650e != null) {
            byte[] bArr3 = c4650e.f18045h;
            bArr2 = bArr3 != null ? Arrays.copyOf(bArr3, bArr3.length) : null;
        } else {
            bArr2 = null;
        }
        if (this.f46659c == 2) {
            m17944c();
            arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int length = this.f46670n.length;
            for (int i8 = 0; i8 < length; i8++) {
                arrayList2.clear();
                int length2 = this.f46670n[i8].length;
                for (int i9 = 0; i9 < length2; i9++) {
                    arrayList2.addAll(this.f46670n[i8][i9]);
                }
                arrayList.addAll(this.f46667k.f46654v[i8].mo72h(arrayList2));
            }
        }
        List list = arrayList;
        if (arrayList == null) {
            C8316O c8316o = AbstractC8318Q.f35904n;
            list = C8354n0.f35980q;
        }
        return new C10994q(str, uri, m7742q, list, bArr2, c4656h.f18075f, bArr, null, null);
    }

    /* renamed from: e */
    public final int m17946e() {
        int i8 = this.f46659c;
        if (i8 == 0) {
            return 0;
        }
        AbstractC3489c.m6426F(i8 != 0);
        AbstractC3489c.m6426F(this.f46664h);
        return this.f46667k.f46654v.length;
    }

    /* renamed from: f */
    public final C4722x0 m17947f(int i8) {
        m17944c();
        return AbstractC1302e.m2730j(this.f46669m[i8], this.f46671o[i8]);
    }

    /* renamed from: g */
    public final void m17948g(C0585z c0585z) {
        AbstractC3489c.m6426F(this.f46666j == null);
        this.f46666j = c0585z;
        if (this.f46659c == 0) {
            this.f46663g.post(new RunnableC7125f0(this, 18, c0585z));
            return;
        }
        AbstractC0057a abstractC0057a = this.f46658b;
        abstractC0057a.getClass();
        this.f46667k = new C10982e(abstractC0057a, this);
    }

    /* renamed from: h */
    public final C0559E m17949h(int i8) {
        C0559E mo1371g = this.f46660d.mo1371g(this.f46661e.mo8654A(), this.f46668l[i8], new C0039H(this.f46667k.f46652t.mo39l(i8)), this.f46667k.f46652t);
        for (int i9 = 0; i9 < mo1371g.f1945a; i9++) {
            InterfaceC0583x interfaceC0583x = mo1371g.f1947c[i9];
            if (interfaceC0583x != null) {
                List list = this.f46670n[i8][i9];
                int i10 = 0;
                while (true) {
                    if (i10 >= list.size()) {
                        list.add(interfaceC0583x);
                        break;
                    }
                    InterfaceC0583x interfaceC0583x2 = (InterfaceC0583x) list.get(i10);
                    if (interfaceC0583x2.mo145l().equals(interfaceC0583x.mo145l())) {
                        SparseIntArray sparseIntArray = this.f46662f;
                        sparseIntArray.clear();
                        for (int i11 = 0; i11 < interfaceC0583x2.length(); i11++) {
                            sparseIntArray.put(interfaceC0583x2.mo140g(i11), 0);
                        }
                        for (int i12 = 0; i12 < interfaceC0583x.length(); i12++) {
                            sparseIntArray.put(interfaceC0583x.mo140g(i12), 0);
                        }
                        int[] iArr = new int[sparseIntArray.size()];
                        for (int i13 = 0; i13 < sparseIntArray.size(); i13++) {
                            iArr[i13] = sparseIntArray.keyAt(i13);
                        }
                        list.set(i10, new C0584y(1, interfaceC0583x2.mo145l(), iArr));
                    } else {
                        i10++;
                    }
                }
            }
        }
        return mo1371g;
    }
}
