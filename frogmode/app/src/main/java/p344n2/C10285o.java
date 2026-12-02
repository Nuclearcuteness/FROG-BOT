package p344n2;

import java.io.EOFException;
import java.util.Arrays;
import p005A4.AbstractC0165m;
import p072I2.C1723H;
import p072I2.InterfaceC1724I;
import p157S2.C4041b;
import p165T2.C4484a;
import p172U1.AbstractC4668T;
import p172U1.C4709r;
import p172U1.C4711s;
import p172U1.InterfaceC4691i;
import p199X1.AbstractC5622e;
import p199X1.C5642y;
import p304j$.util.Objects;
import p349o.AbstractC10303E;

/* renamed from: n2.o */
/* loaded from: classes3.dex */
public final class C10285o implements InterfaceC1724I {

    /* renamed from: f */
    public static final C4711s f43864f;

    /* renamed from: g */
    public static final C4711s f43865g;

    /* renamed from: a */
    public final InterfaceC1724I f43866a;

    /* renamed from: b */
    public final C4711s f43867b;

    /* renamed from: c */
    public C4711s f43868c;

    /* renamed from: d */
    public byte[] f43869d;

    /* renamed from: e */
    public int f43870e;

    static {
        C4709r c4709r = new C4709r();
        c4709r.f18480m = AbstractC4668T.m7742q("application/id3");
        f43864f = new C4711s(c4709r);
        C4709r c4709r2 = new C4709r();
        c4709r2.f18480m = AbstractC4668T.m7742q("application/x-emsg");
        f43865g = new C4711s(c4709r2);
    }

    public C10285o(InterfaceC1724I interfaceC1724I, int i8) {
        this.f43866a = interfaceC1724I;
        if (i8 == 1) {
            this.f43867b = f43864f;
        } else {
            if (i8 != 3) {
                throw new IllegalArgumentException(AbstractC10303E.m16467u(i8, "Unknown metadataType: "));
            }
            this.f43867b = f43865g;
        }
        this.f43869d = new byte[0];
        this.f43870e = 0;
    }

    @Override // p072I2.InterfaceC1724I
    /* renamed from: a */
    public final int mo293a(InterfaceC4691i interfaceC4691i, int i8, boolean z8) {
        return mo297e(interfaceC4691i, i8, z8);
    }

    @Override // p072I2.InterfaceC1724I
    /* renamed from: b */
    public final void mo294b(long j8, int i8, int i9, int i10, C1723H c1723h) {
        this.f43868c.getClass();
        int i11 = this.f43870e - i10;
        C5642y c5642y = new C5642y(Arrays.copyOfRange(this.f43869d, i11 - i9, i11));
        byte[] bArr = this.f43869d;
        System.arraycopy(bArr, i11, bArr, 0, i10);
        this.f43870e = i10;
        String str = this.f43868c.f18564n;
        C4711s c4711s = this.f43867b;
        if (!Objects.equals(str, c4711s.f18564n)) {
            if (!"application/x-emsg".equals(this.f43868c.f18564n)) {
                AbstractC5622e.m9364k("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.f43868c.f18564n);
                return;
            }
            C4484a m7210e0 = C4041b.m7210e0(c5642y);
            C4711s mo7208b = m7210e0.mo7208b();
            String str2 = c4711s.f18564n;
            if (mo7208b == null || !Objects.equals(str2, mo7208b.f18564n)) {
                AbstractC5622e.m9364k("HlsSampleStreamWrapper", "Ignoring EMSG. Expected it to contain wrapped " + str2 + " but actual wrapped format: " + m7210e0.mo7208b());
                return;
            }
            byte[] mo7209c = m7210e0.mo7209c();
            mo7209c.getClass();
            c5642y = new C5642y(mo7209c);
        }
        int m9410a = c5642y.m9410a();
        InterfaceC1724I interfaceC1724I = this.f43866a;
        interfaceC1724I.mo296d(m9410a, c5642y);
        interfaceC1724I.mo294b(j8, i8, m9410a, 0, c1723h);
    }

    @Override // p072I2.InterfaceC1724I
    /* renamed from: c */
    public final void mo295c(C5642y c5642y, int i8, int i9) {
        int i10 = this.f43870e + i8;
        byte[] bArr = this.f43869d;
        if (bArr.length < i10) {
            this.f43869d = Arrays.copyOf(bArr, (i10 / 2) + i10);
        }
        c5642y.m9418l(this.f43869d, this.f43870e, i8);
        this.f43870e += i8;
    }

    @Override // p072I2.InterfaceC1724I
    /* renamed from: d */
    public final /* synthetic */ void mo296d(int i8, C5642y c5642y) {
        AbstractC0165m.m403o(this, c5642y, i8);
    }

    @Override // p072I2.InterfaceC1724I
    /* renamed from: e */
    public final int mo297e(InterfaceC4691i interfaceC4691i, int i8, boolean z8) {
        int i9 = this.f43870e + i8;
        byte[] bArr = this.f43869d;
        if (bArr.length < i9) {
            this.f43869d = Arrays.copyOf(bArr, (i9 / 2) + i9);
        }
        int mo343N = interfaceC4691i.mo343N(this.f43869d, this.f43870e, i8);
        if (mo343N != -1) {
            this.f43870e += mo343N;
            return mo343N;
        }
        if (z8) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // p072I2.InterfaceC1724I
    /* renamed from: f */
    public final void mo298f(C4711s c4711s) {
        this.f43868c = c4711s;
        this.f43866a.mo298f(this.f43867b);
    }
}
