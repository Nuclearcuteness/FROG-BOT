package p271f3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p072I2.C1740l;
import p072I2.C1747s;
import p072I2.C1754z;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1743o;
import p072I2.InterfaceC1744p;
import p072I2.InterfaceC1745q;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4709r;
import p172U1.C4711s;
import p199X1.AbstractC5617G;
import p199X1.C5642y;
import p241b7.AbstractC6437i;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;

/* renamed from: f3.h */
/* loaded from: classes3.dex */
public final class C7164h implements InterfaceC1743o {

    /* renamed from: a */
    public final InterfaceC7169m f28833a;

    /* renamed from: b */
    public final C4711s f28834b;

    /* renamed from: c */
    public final ArrayList f28835c;

    /* renamed from: f */
    public InterfaceC1724I f28838f;

    /* renamed from: g */
    public int f28839g;

    /* renamed from: h */
    public int f28840h;

    /* renamed from: i */
    public long[] f28841i;

    /* renamed from: j */
    public long f28842j;

    /* renamed from: e */
    public byte[] f28837e = AbstractC5617G.f22446b;

    /* renamed from: d */
    public final C5642y f28836d = new C5642y();

    public C7164h(InterfaceC7169m interfaceC7169m, C4711s c4711s) {
        C4711s c4711s2;
        this.f28833a = interfaceC7169m;
        if (c4711s != null) {
            C4709r m7810a = c4711s.m7810a();
            m7810a.f18480m = AbstractC4668T.m7742q("application/x-media3-cues");
            m7810a.f18477j = c4711s.f18564n;
            m7810a.f18464K = interfaceC7169m.mo226v();
            c4711s2 = new C4711s(m7810a);
        } else {
            c4711s2 = null;
        }
        this.f28834b = c4711s2;
        this.f28835c = new ArrayList();
        this.f28840h = 0;
        this.f28841i = AbstractC5617G.f22447c;
        this.f28842j = -9223372036854775807L;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: a */
    public final void mo327a() {
        if (this.f28840h == 5) {
            return;
        }
        this.f28833a.mo207c();
        this.f28840h = 5;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: b */
    public final void mo328b(long j8, long j9) {
        int i8 = this.f28840h;
        AbstractC3489c.m6426F((i8 == 0 || i8 == 5) ? false : true);
        this.f28842j = j9;
        if (this.f28840h == 2) {
            this.f28840h = 1;
        }
        if (this.f28840h == 4) {
            this.f28840h = 3;
        }
    }

    /* renamed from: c */
    public final void m12499c(C7163g c7163g) {
        AbstractC3489c.m6427G(this.f28838f);
        byte[] bArr = c7163g.f28832n;
        int length = bArr.length;
        C5642y c5642y = this.f28836d;
        c5642y.getClass();
        c5642y.m9406L(bArr.length, bArr);
        this.f28838f.mo296d(length, c5642y);
        this.f28838f.mo294b(c7163g.f28831m, 1, length, 0, null);
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: d */
    public final InterfaceC1743o mo329d() {
        return this;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: f */
    public final List mo330f() {
        C8316O c8316o = AbstractC8318Q.f35904n;
        return C8354n0.f35980q;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: h */
    public final boolean mo331h(InterfaceC1744p interfaceC1744p) {
        return true;
    }

    @Override // p072I2.InterfaceC1743o
    /* renamed from: i */
    public final void mo332i(InterfaceC1745q interfaceC1745q) {
        AbstractC3489c.m6426F(this.f28840h == 0);
        InterfaceC1724I mo233B = interfaceC1745q.mo233B(0, 3);
        this.f28838f = mo233B;
        C4711s c4711s = this.f28834b;
        if (c4711s != null) {
            mo233B.mo298f(c4711s);
            interfaceC1745q.mo243i();
            interfaceC1745q.mo239K(new C1754z(-9223372036854775807L, new long[]{0}, new long[]{0}));
        }
        this.f28840h = 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x007b, code lost:
    
        if (r23.f28839g != r13) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007f, code lost:
    
        if (r0 == (-1)) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0081, code lost:
    
        r4 = r23.f28842j;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0085, code lost:
    
        if (r4 == (-9223372036854775807L)) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0087, code lost:
    
        r0 = new p271f3.C7168l(r4, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0092, code lost:
    
        r23.f28833a.mo216l(r23.f28837e, 0, r23.f28839g, r0, new p003A2.C0070g0(7, r23));
        java.util.Collections.sort(r8);
        r23.f28841i = new long[r8.size()];
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00bb, code lost:
    
        if (r0 >= r8.size()) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00bd, code lost:
    
        r23.f28841i[r0] = ((p271f3.C7163g) r8.get(r0)).f28831m;
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00ce, code lost:
    
        r23.f28837e = p199X1.AbstractC5617G.f22446b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00d2, code lost:
    
        r23.f28840h = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x008f, code lost:
    
        r0 = p271f3.C7168l.f28845c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00cc, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00db, code lost:
    
        throw p172U1.C4670V.m7743a(r0, "SubtitleParser failed.");
     */
    @Override // p072I2.InterfaceC1743o
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int mo333m(InterfaceC1744p interfaceC1744p, C1747s c1747s) {
        long j8;
        int i8 = this.f28840h;
        AbstractC3489c.m6426F((i8 == 0 || i8 == 5) ? false : true);
        if (this.f28840h == 1) {
            int m11050z = ((C1740l) interfaceC1744p).f6223o != -1 ? AbstractC6437i.m11050z(((C1740l) interfaceC1744p).f6223o) : 1024;
            if (m11050z > this.f28837e.length) {
                this.f28837e = new byte[m11050z];
            }
            this.f28839g = 0;
            this.f28840h = 2;
        }
        int i9 = this.f28840h;
        ArrayList arrayList = this.f28835c;
        if (i9 == 2) {
            byte[] bArr = this.f28837e;
            if (bArr.length == this.f28839g) {
                this.f28837e = Arrays.copyOf(bArr, bArr.length + 1024);
            }
            byte[] bArr2 = this.f28837e;
            int i10 = this.f28839g;
            C1740l c1740l = (C1740l) interfaceC1744p;
            int mo343N = c1740l.mo343N(bArr2, i10, bArr2.length - i10);
            if (mo343N != -1) {
                this.f28839g += mo343N;
            }
            long j9 = c1740l.f6223o;
            if (j9 != -1) {
                j8 = -1;
            } else {
                j8 = -1;
            }
        } else {
            j8 = -1;
        }
        if (this.f28840h == 3) {
            if (((C1740l) interfaceC1744p).m3823e(((C1740l) interfaceC1744p).f6223o != j8 ? AbstractC6437i.m11050z(((C1740l) interfaceC1744p).f6223o) : 1024) == -1) {
                long j10 = this.f28842j;
                for (int m9290e = j10 == -9223372036854775807L ? 0 : AbstractC5617G.m9290e(this.f28841i, j10, true); m9290e < arrayList.size(); m9290e++) {
                    m12499c((C7163g) arrayList.get(m9290e));
                }
                this.f28840h = 4;
            }
        }
        return this.f28840h == 4 ? -1 : 0;
    }
}
