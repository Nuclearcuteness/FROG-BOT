package p402u2;

import android.net.Uri;
import android.os.Handler;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.net.SocketFactory;
import org.chromium.net.C10375b;
import p003A2.C0031B0;
import p003A2.C0047P;
import p003A2.C0052V;
import p003A2.C0086o0;
import p003A2.InterfaceC0036E;
import p003A2.InterfaceC0037F;
import p003A2.InterfaceC0088p0;
import p026D.C0482E;
import p029D2.InterfaceC0583x;
import p037E2.C0723e;
import p129P.AbstractC3489c;
import p172U1.C4708q0;
import p172U1.C4711s;
import p199X1.AbstractC5617G;
import p279g2.C7398A0;
import p279g2.C7415Q;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8316O;
import p301i6.C8354n0;
import p301i6.C8364s0;
import p317k2.C8991t;
import p358p.C10463l;

/* renamed from: u2.q */
/* loaded from: classes3.dex */
public final class C11245q implements InterfaceC0037F {

    /* renamed from: A */
    public long f47815A;

    /* renamed from: B */
    public boolean f47816B;

    /* renamed from: C */
    public boolean f47817C;

    /* renamed from: D */
    public boolean f47818D;

    /* renamed from: E */
    public boolean f47819E;

    /* renamed from: F */
    public boolean f47820F;

    /* renamed from: G */
    public int f47821G;

    /* renamed from: H */
    public boolean f47822H;

    /* renamed from: m */
    public final C0723e f47823m;

    /* renamed from: n */
    public final Handler f47824n = AbstractC5617G.m9308n(null);

    /* renamed from: o */
    public final C10375b f47825o;

    /* renamed from: p */
    public final C11240l f47826p;

    /* renamed from: q */
    public final ArrayList f47827q;

    /* renamed from: r */
    public final ArrayList f47828r;

    /* renamed from: s */
    public final C10375b f47829s;

    /* renamed from: t */
    public final C10463l f47830t;

    /* renamed from: u */
    public InterfaceC0036E f47831u;

    /* renamed from: v */
    public C8354n0 f47832v;

    /* renamed from: w */
    public IOException f47833w;

    /* renamed from: x */
    public C0052V f47834x;

    /* renamed from: y */
    public long f47835y;

    /* renamed from: z */
    public long f47836z;

    public C11245q(C0723e c0723e, C10463l c10463l, Uri uri, C10375b c10375b, String str, SocketFactory socketFactory) {
        this.f47823m = c0723e;
        this.f47830t = c10463l;
        this.f47829s = c10375b;
        C10375b c10375b2 = new C10375b(15, this);
        this.f47825o = c10375b2;
        this.f47826p = new C11240l(c10375b2, c10375b2, str, uri, socketFactory);
        this.f47827q = new ArrayList();
        this.f47828r = new ArrayList();
        this.f47836z = -9223372036854775807L;
        this.f47835y = -9223372036854775807L;
        this.f47815A = -9223372036854775807L;
    }

    /* renamed from: a */
    public static void m18455a(C11245q c11245q) {
        c11245q.f47816B = true;
        int i8 = 0;
        while (true) {
            ArrayList arrayList = c11245q.f47827q;
            if (i8 >= arrayList.size()) {
                return;
            }
            c11245q.f47816B = ((C11244p) arrayList.get(i8)).f47812d & c11245q.f47816B;
            i8++;
        }
    }

    /* renamed from: c */
    public static void m18456c(C11245q c11245q) {
        if (c11245q.f47818D || c11245q.f47819E) {
            return;
        }
        int i8 = 0;
        while (true) {
            ArrayList arrayList = c11245q.f47827q;
            if (i8 >= arrayList.size()) {
                c11245q.f47819E = true;
                AbstractC8318Q m13922p = AbstractC8318Q.m13922p(arrayList);
                AbstractC8367u.m13979g(4, "initialCapacity");
                Object[] objArr = new Object[4];
                int i9 = 0;
                int i10 = 0;
                while (i9 < m13922p.size()) {
                    C0086o0 c0086o0 = ((C11244p) m13922p.get(i9)).f47811c;
                    String num = Integer.toString(i9);
                    C4711s m315w = c0086o0.m315w();
                    m315w.getClass();
                    C4708q0 c4708q0 = new C4708q0(num, m315w);
                    int i11 = i10 + 1;
                    int m13903g = AbstractC8312K.m13903g(objArr.length, i11);
                    if (m13903g > objArr.length) {
                        objArr = Arrays.copyOf(objArr, m13903g);
                    }
                    objArr[i10] = c4708q0;
                    i9++;
                    i10 = i11;
                }
                c11245q.f47832v = AbstractC8318Q.m13920n(i10, objArr);
                InterfaceC0036E interfaceC0036E = c11245q.f47831u;
                interfaceC0036E.getClass();
                interfaceC0036E.mo68k(c11245q);
                return;
            }
            if (((C11244p) arrayList.get(i8)).f47811c.m315w() == null) {
                return;
            } else {
                i8++;
            }
        }
    }

    /* renamed from: e */
    public static void m18457e(C11245q c11245q) {
        C10463l c10463l;
        c11245q.f47822H = true;
        C11240l c11240l = c11245q.f47826p;
        c11240l.getClass();
        try {
            c11240l.close();
            C11252x c11252x = new C11252x(new C8991t(c11240l));
            c11240l.f47796u = c11252x;
            c11252x.m18463b(c11240l.m18449e(c11240l.f47795t));
            c11240l.f47798w = null;
            c11240l.f47785C = false;
            c11240l.f47801z = null;
        } catch (IOException e3) {
            c11240l.f47789n.m16619P(new C0052V(e3));
        }
        switch (c11245q.f47830t.f44508m) {
            case 10:
                c10463l = null;
                break;
            default:
                c10463l = new C10463l(10);
                break;
        }
        if (c10463l == null) {
            c11245q.f47834x = new C0052V("No fallback data channel factory for TCP retry");
            return;
        }
        ArrayList arrayList = c11245q.f47827q;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        ArrayList arrayList3 = c11245q.f47828r;
        ArrayList arrayList4 = new ArrayList(arrayList3.size());
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            C11244p c11244p = (C11244p) arrayList.get(i8);
            if (c11244p.f47812d) {
                arrayList2.add(c11244p);
            } else {
                C11243o c11243o = c11244p.f47809a;
                C11244p c11244p2 = new C11244p(c11245q, c11243o.f47805a, i8, c10463l);
                arrayList2.add(c11244p2);
                C11243o c11243o2 = c11244p2.f47809a;
                c11244p2.f47810b.m1599f(c11243o2.f47806b, c11245q.f47825o, 0);
                if (arrayList3.contains(c11243o)) {
                    arrayList4.add(c11243o2);
                }
            }
        }
        AbstractC8318Q m13922p = AbstractC8318Q.m13922p(arrayList);
        arrayList.clear();
        arrayList.addAll(arrayList2);
        arrayList3.clear();
        arrayList3.addAll(arrayList4);
        for (int i9 = 0; i9 < m13922p.size(); i9++) {
            ((C11244p) m13922p.get(i9)).m18454a();
        }
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: d */
    public final void mo70d(InterfaceC0036E interfaceC0036E, long j8) {
        C11240l c11240l = this.f47826p;
        this.f47831u = interfaceC0036E;
        try {
            c11240l.getClass();
            try {
                c11240l.f47796u.m18463b(c11240l.m18449e(c11240l.f47795t));
                Uri uri = c11240l.f47795t;
                String str = c11240l.f47798w;
                C0047P c0047p = c11240l.f47794s;
                c0047p.m99F(c0047p.m113k(4, str, C8364s0.f35999s, uri));
            } catch (IOException e3) {
                AbstractC5617G.m9294g(c11240l.f47796u);
                throw e3;
            }
        } catch (IOException e8) {
            this.f47833w = e8;
            AbstractC5617G.m9294g(c11240l);
        }
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: f */
    public final boolean mo156f() {
        if (this.f47816B) {
            return false;
        }
        int i8 = this.f47826p.f47783A;
        return i8 == 2 || i8 == 1;
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: g */
    public final long mo71g(InterfaceC0583x[] interfaceC0583xArr, boolean[] zArr, InterfaceC0088p0[] interfaceC0088p0Arr, boolean[] zArr2, long j8) {
        ArrayList arrayList;
        for (int i8 = 0; i8 < interfaceC0583xArr.length; i8++) {
            if (interfaceC0088p0Arr[i8] != null && (interfaceC0583xArr[i8] == null || !zArr[i8])) {
                interfaceC0088p0Arr[i8] = null;
            }
        }
        ArrayList arrayList2 = this.f47828r;
        arrayList2.clear();
        int i9 = 0;
        while (true) {
            int length = interfaceC0583xArr.length;
            arrayList = this.f47827q;
            if (i9 >= length) {
                break;
            }
            InterfaceC0583x interfaceC0583x = interfaceC0583xArr[i9];
            if (interfaceC0583x != null) {
                C4708q0 mo145l = interfaceC0583x.mo145l();
                C8354n0 c8354n0 = this.f47832v;
                c8354n0.getClass();
                int indexOf = c8354n0.indexOf(mo145l);
                C11244p c11244p = (C11244p) arrayList.get(indexOf);
                c11244p.getClass();
                arrayList2.add(c11244p.f47809a);
                if (this.f47832v.contains(mo145l) && interfaceC0088p0Arr[i9] == null) {
                    interfaceC0088p0Arr[i9] = new C0482E(this, indexOf, 12);
                    zArr2[i9] = true;
                }
            }
            i9++;
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            C11244p c11244p2 = (C11244p) arrayList.get(i10);
            if (!arrayList2.contains(c11244p2.f47809a)) {
                c11244p2.m18454a();
            }
        }
        this.f47820F = true;
        if (j8 != 0) {
            this.f47835y = j8;
            this.f47836z = j8;
            this.f47815A = j8;
        }
        m18459k();
        return j8;
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: h */
    public final List mo72h(ArrayList arrayList) {
        C8316O c8316o = AbstractC8318Q.f35904n;
        return C8354n0.f35980q;
    }

    /* renamed from: i */
    public final boolean m18458i() {
        return this.f47836z != -9223372036854775807L;
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: j */
    public final boolean mo157j(C7415Q c7415q) {
        return mo156f();
    }

    /* renamed from: k */
    public final void m18459k() {
        ArrayList arrayList;
        int i8 = 0;
        boolean z8 = true;
        while (true) {
            arrayList = this.f47828r;
            if (i8 >= arrayList.size()) {
                break;
            }
            z8 &= ((C11243o) arrayList.get(i8)).f47807c != null;
            i8++;
        }
        if (z8 && this.f47820F) {
            C11240l c11240l = this.f47826p;
            c11240l.f47792q.addAll(arrayList);
            c11240l.m18448c();
        }
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: l */
    public final long mo158l() {
        return mo159p();
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: m */
    public final long mo73m() {
        if (!this.f47817C) {
            return -9223372036854775807L;
        }
        this.f47817C = false;
        return 0L;
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: o */
    public final C0031B0 mo74o() {
        AbstractC3489c.m6426F(this.f47819E);
        C8354n0 c8354n0 = this.f47832v;
        c8354n0.getClass();
        return new C0031B0((C4708q0[]) c8354n0.toArray(new C4708q0[0]));
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: p */
    public final long mo159p() {
        if (!this.f47816B) {
            ArrayList arrayList = this.f47827q;
            if (!arrayList.isEmpty()) {
                long j8 = this.f47835y;
                if (j8 != -9223372036854775807L) {
                    return j8;
                }
                boolean z8 = true;
                long j9 = Long.MAX_VALUE;
                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                    C11244p c11244p = (C11244p) arrayList.get(i8);
                    if (!c11244p.f47812d) {
                        j9 = Math.min(j9, c11244p.f47811c.m309q());
                        z8 = false;
                    }
                }
                if (z8 || j9 == Long.MIN_VALUE) {
                    return 0L;
                }
                return j9;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: r */
    public final void mo75r() {
        IOException iOException = this.f47833w;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: s */
    public final void mo76s(long j8, boolean z8) {
        if (m18458i()) {
            return;
        }
        int i8 = 0;
        while (true) {
            ArrayList arrayList = this.f47827q;
            if (i8 >= arrayList.size()) {
                return;
            }
            C11244p c11244p = (C11244p) arrayList.get(i8);
            if (!c11244p.f47812d) {
                c11244p.f47811c.m302j(j8, z8, true);
            }
            i8++;
        }
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: t */
    public final long mo77t(long j8) {
        if (mo159p() == 0 && !this.f47822H) {
            this.f47815A = j8;
            return j8;
        }
        mo76s(j8, false);
        this.f47835y = j8;
        if (m18458i()) {
            C11240l c11240l = this.f47826p;
            int i8 = c11240l.f47783A;
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException();
                }
                this.f47836z = j8;
                c11240l.m18450i(j8);
                return j8;
            }
        } else {
            int i9 = 0;
            while (true) {
                ArrayList arrayList = this.f47827q;
                if (i9 >= arrayList.size()) {
                    break;
                }
                if (((C11244p) arrayList.get(i9)).f47811c.m291H(j8, this.f47816B)) {
                    i9++;
                } else {
                    this.f47836z = j8;
                    if (this.f47816B) {
                        for (int i10 = 0; i10 < this.f47827q.size(); i10++) {
                            C11244p c11244p = (C11244p) this.f47827q.get(i10);
                            AbstractC3489c.m6426F(c11244p.f47812d);
                            c11244p.f47812d = false;
                            m18455a(c11244p.f47814f);
                            c11244p.f47810b.m1599f(c11244p.f47809a.f47806b, c11244p.f47814f.f47825o, 0);
                        }
                        if (this.f47822H) {
                            this.f47826p.m18451l(AbstractC5617G.m9307m0(j8));
                        } else {
                            this.f47826p.m18450i(j8);
                        }
                    } else {
                        this.f47826p.m18450i(j8);
                    }
                    for (int i11 = 0; i11 < this.f47827q.size(); i11++) {
                        C11244p c11244p2 = (C11244p) this.f47827q.get(i11);
                        if (!c11244p2.f47812d) {
                            C11234f c11234f = c11244p2.f47809a.f47806b.f47741t;
                            c11234f.getClass();
                            synchronized (c11234f.f47750e) {
                                c11234f.f47756k = true;
                            }
                            c11244p2.f47811c.m288E(false);
                            c11244p2.f47811c.f321t = j8;
                        }
                    }
                }
            }
        }
        return j8;
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: u */
    public final void mo160u(long j8) {
    }

    @Override // p003A2.InterfaceC0037F
    /* renamed from: b */
    public final long mo69b(long j8, C7398A0 c7398a0) {
        return j8;
    }
}
