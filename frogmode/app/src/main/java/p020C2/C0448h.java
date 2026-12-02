package p020C2;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import p003A2.C0039H;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4711s;
import p188W.AbstractC5147m;
import p190W1.C5214b;
import p190W1.C5215c;
import p194W5.C5429g;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p262e2.C6939f;
import p271f3.AbstractC7166j;
import p271f3.C7157a;
import p271f3.C7159c;
import p271f3.C7162f;
import p271f3.C7165i;
import p271f3.InterfaceC7161e;
import p271f3.InterfaceC7169m;
import p279g2.AbstractC7434f;
import p280g3.C7478c;
import p280g3.C7481f;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8316O;
import p301i6.C8354n0;
import p304j$.util.Objects;
import p403u3.C11272S;

/* renamed from: C2.h */
/* loaded from: classes3.dex */
public final class C0448h extends AbstractC7434f implements Handler.Callback {

    /* renamed from: E */
    public final C5429g f1555E;

    /* renamed from: F */
    public final C6939f f1556F;

    /* renamed from: G */
    public InterfaceC0441a f1557G;

    /* renamed from: H */
    public final C0445e f1558H;

    /* renamed from: I */
    public boolean f1559I;

    /* renamed from: J */
    public int f1560J;

    /* renamed from: K */
    public InterfaceC7161e f1561K;

    /* renamed from: L */
    public C7165i f1562L;

    /* renamed from: M */
    public C7159c f1563M;

    /* renamed from: N */
    public C7159c f1564N;

    /* renamed from: O */
    public int f1565O;

    /* renamed from: P */
    public final Handler f1566P;

    /* renamed from: Q */
    public final InterfaceC0447g f1567Q;

    /* renamed from: R */
    public final C11272S f1568R;

    /* renamed from: S */
    public boolean f1569S;

    /* renamed from: T */
    public boolean f1570T;

    /* renamed from: U */
    public C4711s f1571U;

    /* renamed from: V */
    public long f1572V;

    /* renamed from: W */
    public long f1573W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0448h(InterfaceC0447g interfaceC0447g, Looper looper) {
        super(3);
        Handler handler;
        C0445e c0445e = InterfaceC0446f.f1554b;
        this.f1567Q = interfaceC0447g;
        if (looper == null) {
            handler = null;
        } else {
            String str = AbstractC5617G.f22445a;
            handler = new Handler(looper, this);
        }
        this.f1566P = handler;
        this.f1558H = c0445e;
        this.f1555E = new C5429g(13);
        this.f1556F = new C6939f(1);
        this.f1568R = new C11272S(27, false);
        this.f1573W = -9223372036854775807L;
        this.f1572V = -9223372036854775807L;
    }

    @Override // p279g2.AbstractC7434f
    /* renamed from: H */
    public final void mo1086H() {
        this.f1571U = null;
        this.f1573W = -9223372036854775807L;
        C5215c c5215c = new C5215c(m1091T(this.f1572V), C8354n0.f35980q);
        Handler handler = this.f1566P;
        if (handler != null) {
            handler.obtainMessage(1, c5215c).sendToTarget();
        } else {
            InterfaceC0447g interfaceC0447g = this.f1567Q;
            interfaceC0447g.mo184d(c5215c.f21023a);
            interfaceC0447g.mo183c(c5215c);
        }
        this.f1572V = -9223372036854775807L;
        if (this.f1561K != null) {
            m1093V();
            InterfaceC7161e interfaceC7161e = this.f1561K;
            interfaceC7161e.getClass();
            interfaceC7161e.mo12229a();
            this.f1561K = null;
            this.f1560J = 0;
        }
    }

    @Override // p279g2.AbstractC7434f
    /* renamed from: J */
    public final void mo1087J(long j8, boolean z8) {
        this.f1572V = j8;
        InterfaceC0441a interfaceC0441a = this.f1557G;
        if (interfaceC0441a != null) {
            interfaceC0441a.clear();
        }
        C5215c c5215c = new C5215c(m1091T(this.f1572V), C8354n0.f35980q);
        Handler handler = this.f1566P;
        if (handler != null) {
            handler.obtainMessage(1, c5215c).sendToTarget();
        } else {
            InterfaceC0447g interfaceC0447g = this.f1567Q;
            interfaceC0447g.mo184d(c5215c.f21023a);
            interfaceC0447g.mo183c(c5215c);
        }
        this.f1569S = false;
        this.f1570T = false;
        this.f1573W = -9223372036854775807L;
        C4711s c4711s = this.f1571U;
        if (c4711s == null || Objects.equals(c4711s.f18564n, "application/x-media3-cues")) {
            return;
        }
        if (this.f1560J == 0) {
            m1093V();
            InterfaceC7161e interfaceC7161e = this.f1561K;
            interfaceC7161e.getClass();
            interfaceC7161e.flush();
            interfaceC7161e.mo12231c(this.f30592x);
            return;
        }
        m1093V();
        InterfaceC7161e interfaceC7161e2 = this.f1561K;
        interfaceC7161e2.getClass();
        interfaceC7161e2.mo12229a();
        this.f1561K = null;
        this.f1560J = 0;
        m1092U();
    }

    @Override // p279g2.AbstractC7434f
    /* renamed from: O */
    public final void mo1088O(C4711s[] c4711sArr, long j8, long j9, C0039H c0039h) {
        C4711s c4711s = c4711sArr[0];
        this.f1571U = c4711s;
        if (Objects.equals(c4711s.f18564n, "application/x-media3-cues")) {
            this.f1557G = this.f1571U.f18546L == 1 ? new C0443c() : new C0444d(0, (byte) 0);
            return;
        }
        m1089R();
        if (this.f1561K != null) {
            this.f1560J = 1;
        } else {
            m1092U();
        }
    }

    /* renamed from: R */
    public final void m1089R() {
        AbstractC3489c.m6425E("Legacy decoding is disabled, can't handle " + this.f1571U.f18564n + " samples (expected application/x-media3-cues).", Objects.equals(this.f1571U.f18564n, "application/cea-608") || Objects.equals(this.f1571U.f18564n, "application/x-mp4-cea-608") || Objects.equals(this.f1571U.f18564n, "application/cea-708"));
    }

    /* renamed from: S */
    public final long m1090S() {
        if (this.f1565O == -1) {
            return Long.MAX_VALUE;
        }
        this.f1563M.getClass();
        if (this.f1565O >= this.f1563M.mo443n()) {
            return Long.MAX_VALUE;
        }
        return this.f1563M.mo434e(this.f1565O);
    }

    /* renamed from: T */
    public final long m1091T(long j8) {
        AbstractC3489c.m6426F(j8 != -9223372036854775807L);
        return j8 - this.f30591w;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002e, code lost:
    
        if (r3.equals("application/cea-608") == false) goto L6;
     */
    /* renamed from: U */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m1092U() {
        InterfaceC7161e c0442b;
        char c6 = 1;
        this.f1559I = true;
        C4711s c4711s = this.f1571U;
        c4711s.getClass();
        C0445e c0445e = this.f1558H;
        c0445e.getClass();
        String str = c4711s.f18564n;
        if (str != null) {
            int i8 = c4711s.f18545K;
            switch (str.hashCode()) {
                case 930165504:
                    if (str.equals("application/x-mp4-cea-608")) {
                        c6 = 0;
                        break;
                    }
                    c6 = 65535;
                    break;
                case 1566015601:
                    break;
                case 1566016562:
                    if (str.equals("application/cea-708")) {
                        c6 = 2;
                        break;
                    }
                    c6 = 65535;
                    break;
                default:
                    c6 = 65535;
                    break;
            }
            switch (c6) {
                case 0:
                case 1:
                    c0442b = new C7478c(str, i8);
                    break;
                case 2:
                    c0442b = new C7481f(i8, c4711s.f18567q);
                    break;
            }
            this.f1561K = c0442b;
            c0442b.mo12231c(this.f30592x);
        }
        C5429g c5429g = (C5429g) c0445e.f1553n;
        if (!c5429g.mo8988j(c4711s)) {
            throw new IllegalArgumentException(AbstractC5147m.m8427F("Attempted to create decoder for unsupported MIME type: ", str));
        }
        InterfaceC7169m mo8969O = c5429g.mo8969O(c4711s);
        mo8969O.getClass().getSimpleName().concat("Decoder");
        c0442b = new C0442b(mo8969O);
        this.f1561K = c0442b;
        c0442b.mo12231c(this.f30592x);
    }

    /* renamed from: V */
    public final void m1093V() {
        this.f1562L = null;
        this.f1565O = -1;
        C7159c c7159c = this.f1563M;
        if (c7159c != null) {
            c7159c.mo12239g();
            this.f1563M = null;
        }
        C7159c c7159c2 = this.f1564N;
        if (c7159c2 != null) {
            c7159c2.mo12239g();
            this.f1564N = null;
        }
    }

    @Override // p279g2.InterfaceC7461s0
    /* renamed from: e */
    public final boolean mo1094e() {
        C4711s c4711s = this.f1571U;
        if (c4711s != null) {
            if (Objects.equals(c4711s.f18564n, "application/x-media3-cues")) {
                InterfaceC0441a interfaceC0441a = this.f1557G;
                interfaceC0441a.getClass();
                if (interfaceC0441a.mo1041c(this.f1572V) == Long.MIN_VALUE) {
                    try {
                        mo5925w();
                        return true;
                    } catch (IOException unused) {
                        return false;
                    }
                }
            } else {
                if (this.f1570T) {
                    return false;
                }
                if (this.f1569S) {
                    C7159c c7159c = this.f1563M;
                    long j8 = this.f1572V;
                    if (c7159c == null || c7159c.mo443n() <= 0 || c7159c.mo434e(c7159c.mo443n() - 1) <= j8) {
                        C7159c c7159c2 = this.f1564N;
                        long j9 = this.f1572V;
                        if ((c7159c2 == null || c7159c2.mo443n() <= 0 || c7159c2.mo434e(c7159c2.mo443n() - 1) <= j9) && this.f1562L != null) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // p279g2.AbstractC7434f, p279g2.InterfaceC7461s0
    /* renamed from: f */
    public final boolean mo1095f() {
        return this.f1570T;
    }

    @Override // p279g2.InterfaceC7461s0, p279g2.InterfaceC7465u0
    public final String getName() {
        return "TextRenderer";
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0110  */
    @Override // p279g2.InterfaceC7461s0
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo1096h(long j8, long j9) {
        boolean z8;
        long j10;
        long mo434e;
        long mo1041c;
        if (this.f30594z) {
            long j11 = this.f1573W;
            if (j11 != -9223372036854775807L && j8 >= j11) {
                m1093V();
                this.f1570T = true;
            }
        }
        if (this.f1570T) {
            return;
        }
        C4711s c4711s = this.f1571U;
        c4711s.getClass();
        boolean equals = Objects.equals(c4711s.f18564n, "application/x-media3-cues");
        InterfaceC0447g interfaceC0447g = this.f1567Q;
        Handler handler = this.f1566P;
        int i8 = 0;
        boolean mo1043e = false;
        C11272S c11272s = this.f1568R;
        if (equals) {
            this.f1557G.getClass();
            if (!this.f1569S) {
                C6939f c6939f = this.f1556F;
                if (m12930Q(c11272s, c6939f, 0) == -4) {
                    if (!c6939f.m9532d(4)) {
                        c6939f.m12237i();
                        ByteBuffer byteBuffer = c6939f.f27786q;
                        byteBuffer.getClass();
                        long j12 = c6939f.f27788s;
                        byte[] array = byteBuffer.array();
                        int arrayOffset = byteBuffer.arrayOffset();
                        int limit = byteBuffer.limit();
                        this.f1555E.getClass();
                        Parcel obtain = Parcel.obtain();
                        obtain.unmarshall(array, arrayOffset, limit);
                        obtain.setDataPosition(0);
                        Bundle readBundle = obtain.readBundle(Bundle.class.getClassLoader());
                        obtain.recycle();
                        ArrayList parcelableArrayList = readBundle.getParcelableArrayList("c");
                        parcelableArrayList.getClass();
                        C8316O c8316o = AbstractC8318Q.f35904n;
                        AbstractC8367u.m13979g(4, "initialCapacity");
                        Object[] objArr = new Object[4];
                        int i9 = 0;
                        while (i8 < parcelableArrayList.size()) {
                            Bundle bundle = (Bundle) parcelableArrayList.get(i8);
                            bundle.getClass();
                            C5214b m8696b = C5214b.m8696b(bundle);
                            C6939f c6939f2 = c6939f;
                            int i10 = i9 + 1;
                            int m13903g = AbstractC8312K.m13903g(objArr.length, i10);
                            if (m13903g > objArr.length) {
                                objArr = Arrays.copyOf(objArr, m13903g);
                            }
                            objArr[i9] = m8696b;
                            i8++;
                            c6939f = c6939f2;
                            i9 = i10;
                        }
                        C7157a c7157a = new C7157a(j12, readBundle.getLong("d"), AbstractC8318Q.m13920n(i9, objArr));
                        c6939f.mo12234f();
                        mo1043e = this.f1557G.mo1043e(c7157a, j8);
                        mo1041c = this.f1557G.mo1041c(this.f1572V);
                        if (mo1041c == Long.MIN_VALUE && this.f1569S && !mo1043e) {
                            this.f1570T = true;
                        }
                        if (mo1041c != Long.MIN_VALUE && mo1041c <= j8) {
                            mo1043e = true;
                        }
                        if (mo1043e) {
                            AbstractC8318Q mo1040a = this.f1557G.mo1040a(j8);
                            long mo1042d = this.f1557G.mo1042d(j8);
                            C5215c c5215c = new C5215c(m1091T(mo1042d), mo1040a);
                            if (handler != null) {
                                handler.obtainMessage(1, c5215c).sendToTarget();
                            } else {
                                interfaceC0447g.mo184d(c5215c.f21023a);
                                interfaceC0447g.mo183c(c5215c);
                            }
                            this.f1557G.mo1044g(mo1042d);
                        }
                        this.f1572V = j8;
                        return;
                    }
                    this.f1569S = true;
                }
            }
            mo1041c = this.f1557G.mo1041c(this.f1572V);
            if (mo1041c == Long.MIN_VALUE) {
                this.f1570T = true;
            }
            if (mo1041c != Long.MIN_VALUE) {
                mo1043e = true;
            }
            if (mo1043e) {
            }
            this.f1572V = j8;
            return;
        }
        m1089R();
        this.f1572V = j8;
        if (this.f1564N == null) {
            InterfaceC7161e interfaceC7161e = this.f1561K;
            interfaceC7161e.getClass();
            interfaceC7161e.mo1045d(j8);
            try {
                InterfaceC7161e interfaceC7161e2 = this.f1561K;
                interfaceC7161e2.getClass();
                this.f1564N = (C7159c) interfaceC7161e2.mo12232e();
            } catch (C7162f e3) {
                AbstractC5622e.m9358e("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.f1571U, e3);
                C5215c c5215c2 = new C5215c(m1091T(this.f1572V), C8354n0.f35980q);
                if (handler != null) {
                    handler.obtainMessage(1, c5215c2).sendToTarget();
                } else {
                    interfaceC0447g.mo184d(c5215c2.f21023a);
                    interfaceC0447g.mo183c(c5215c2);
                }
                m1093V();
                InterfaceC7161e interfaceC7161e3 = this.f1561K;
                interfaceC7161e3.getClass();
                interfaceC7161e3.mo12229a();
                this.f1561K = null;
                this.f1560J = 0;
                m1092U();
                return;
            }
        }
        if (this.f30588t != 2) {
            return;
        }
        if (this.f1563M != null) {
            long m1090S = m1090S();
            z8 = false;
            while (m1090S <= j8) {
                this.f1565O++;
                m1090S = m1090S();
                z8 = true;
            }
        } else {
            z8 = false;
        }
        C7159c c7159c = this.f1564N;
        if (c7159c != null) {
            if (c7159c.m9532d(4)) {
                if (!z8 && m1090S() == Long.MAX_VALUE) {
                    if (this.f1560J == 2) {
                        m1093V();
                        InterfaceC7161e interfaceC7161e4 = this.f1561K;
                        interfaceC7161e4.getClass();
                        interfaceC7161e4.mo12229a();
                        this.f1561K = null;
                        this.f1560J = 0;
                        m1092U();
                    } else {
                        m1093V();
                        this.f1570T = true;
                    }
                }
            } else if (c7159c.f27791o <= j8) {
                C7159c c7159c2 = this.f1563M;
                if (c7159c2 != null) {
                    c7159c2.mo12239g();
                }
                this.f1565O = c7159c.mo430a(j8);
                this.f1563M = c7159c;
                this.f1564N = null;
                z8 = true;
            }
        }
        if (z8) {
            this.f1563M.getClass();
            int mo430a = this.f1563M.mo430a(j8);
            if (mo430a == 0 || this.f1563M.mo443n() == 0) {
                j10 = this.f1563M.f27791o;
            } else {
                if (mo430a == -1) {
                    C7159c c7159c3 = this.f1563M;
                    mo434e = c7159c3.mo434e(c7159c3.mo443n() - 1);
                } else {
                    mo434e = this.f1563M.mo434e(mo430a - 1);
                }
                j10 = mo434e;
            }
            C5215c c5215c3 = new C5215c(m1091T(j10), this.f1563M.mo442m(j8));
            if (handler != null) {
                handler.obtainMessage(1, c5215c3).sendToTarget();
            } else {
                interfaceC0447g.mo184d(c5215c3.f21023a);
                interfaceC0447g.mo183c(c5215c3);
            }
        }
        if (this.f1560J == 2) {
            return;
        }
        while (!this.f1569S) {
            try {
                C7165i c7165i = this.f1562L;
                if (c7165i == null) {
                    InterfaceC7161e interfaceC7161e5 = this.f1561K;
                    interfaceC7161e5.getClass();
                    c7165i = (C7165i) interfaceC7161e5.mo12233f();
                    if (c7165i == null) {
                        return;
                    } else {
                        this.f1562L = c7165i;
                    }
                }
                if (this.f1560J == 1) {
                    c7165i.f22682n = 4;
                    InterfaceC7161e interfaceC7161e6 = this.f1561K;
                    interfaceC7161e6.getClass();
                    interfaceC7161e6.mo12230b(c7165i);
                    this.f1562L = null;
                    this.f1560J = 2;
                    return;
                }
                int m12930Q = m12930Q(c11272s, c7165i, 0);
                if (m12930Q == -4) {
                    if (c7165i.m9532d(4)) {
                        this.f1569S = true;
                        this.f1559I = false;
                    } else {
                        C4711s c4711s2 = (C4711s) c11272s.f47927o;
                        if (c4711s2 == null) {
                            return;
                        }
                        c7165i.f28843v = c4711s2.f18569s;
                        c7165i.m12237i();
                        this.f1559I &= !c7165i.m9532d(1);
                    }
                    if (!this.f1559I) {
                        InterfaceC7161e interfaceC7161e7 = this.f1561K;
                        interfaceC7161e7.getClass();
                        interfaceC7161e7.mo12230b(c7165i);
                        this.f1562L = null;
                    }
                } else if (m12930Q == -3) {
                    return;
                }
            } catch (C7162f e8) {
                AbstractC5622e.m9358e("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.f1571U, e8);
                C5215c c5215c4 = new C5215c(m1091T(this.f1572V), C8354n0.f35980q);
                if (handler != null) {
                    handler.obtainMessage(1, c5215c4).sendToTarget();
                } else {
                    interfaceC0447g.mo184d(c5215c4.f21023a);
                    interfaceC0447g.mo183c(c5215c4);
                }
                m1093V();
                InterfaceC7161e interfaceC7161e8 = this.f1561K;
                interfaceC7161e8.getClass();
                interfaceC7161e8.mo12229a();
                this.f1561K = null;
                this.f1560J = 0;
                m1092U();
                return;
            }
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        C5215c c5215c = (C5215c) message.obj;
        C8354n0 c8354n0 = c5215c.f21023a;
        InterfaceC0447g interfaceC0447g = this.f1567Q;
        interfaceC0447g.mo184d(c8354n0);
        interfaceC0447g.mo183c(c5215c);
        return true;
    }

    @Override // p279g2.InterfaceC7465u0
    /* renamed from: j */
    public final int mo1097j(C4711s c4711s) {
        if (!Objects.equals(c4711s.f18564n, "application/x-media3-cues")) {
            C0445e c0445e = this.f1558H;
            c0445e.getClass();
            if (!((C5429g) c0445e.f1553n).mo8988j(c4711s)) {
                String str = c4711s.f18564n;
                if (!Objects.equals(str, "application/cea-608") && !Objects.equals(str, "application/x-mp4-cea-608") && !Objects.equals(str, "application/cea-708")) {
                    return AbstractC4668T.m7740o(str) ? AbstractC7166j.m12515i(1, 0, 0, 0) : AbstractC7166j.m12515i(0, 0, 0, 0);
                }
            }
        }
        return AbstractC7166j.m12515i(c4711s.f18549O == 0 ? 4 : 2, 0, 0, 0);
    }
}
