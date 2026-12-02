package p371q3;

import java.math.RoundingMode;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1745q;
import p172U1.AbstractC4668T;
import p172U1.C4670V;
import p172U1.C4709r;
import p172U1.C4711s;
import p189W0.C5197k;
import p199X1.AbstractC5617G;
import p199X1.C5642y;

/* renamed from: q3.a */
/* loaded from: classes3.dex */
public final class C10693a implements InterfaceC10694b {

    /* renamed from: m */
    public static final int[] f45544m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

    /* renamed from: n */
    public static final int[] f45545n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

    /* renamed from: a */
    public final InterfaceC1745q f45546a;

    /* renamed from: b */
    public final InterfaceC1724I f45547b;

    /* renamed from: c */
    public final C5197k f45548c;

    /* renamed from: d */
    public final int f45549d;

    /* renamed from: e */
    public final byte[] f45550e;

    /* renamed from: f */
    public final C5642y f45551f;

    /* renamed from: g */
    public final int f45552g;

    /* renamed from: h */
    public final C4711s f45553h;

    /* renamed from: i */
    public int f45554i;

    /* renamed from: j */
    public long f45555j;

    /* renamed from: k */
    public int f45556k;

    /* renamed from: l */
    public long f45557l;

    public C10693a(InterfaceC1745q interfaceC1745q, InterfaceC1724I interfaceC1724I, C5197k c5197k) {
        this.f45546a = interfaceC1745q;
        this.f45547b = interfaceC1724I;
        this.f45548c = c5197k;
        int i8 = c5197k.f20935c;
        int max = Math.max(1, i8 / 10);
        this.f45552g = max;
        C5642y c5642y = new C5642y((byte[]) c5197k.f20938f);
        c5642y.m9427u();
        int m9427u = c5642y.m9427u();
        this.f45549d = m9427u;
        int i9 = c5197k.f20934b;
        int i10 = c5197k.f20936d;
        int i11 = (((i10 - (i9 * 4)) * 8) / (c5197k.f20937e * i9)) + 1;
        if (m9427u != i11) {
            throw C4670V.m7743a(null, "Expected frames per block: " + i11 + "; got: " + m9427u);
        }
        int m9292f = AbstractC5617G.m9292f(max, m9427u);
        this.f45550e = new byte[m9292f * i10];
        this.f45551f = new C5642y(m9427u * 2 * i9 * m9292f);
        int i12 = ((i10 * i8) * 8) / m9427u;
        C4709r c4709r = new C4709r();
        c4709r.f18480m = AbstractC4668T.m7742q("audio/raw");
        c4709r.f18475h = i12;
        c4709r.f18476i = i12;
        c4709r.f18481n = max * 2 * i9;
        c4709r.f18458E = i9;
        c4709r.f18459F = i8;
        c4709r.f18460G = 2;
        this.f45553h = new C4711s(c4709r);
    }

    @Override // p371q3.InterfaceC10694b
    /* renamed from: a */
    public final void mo17180a(int i8, long j8) {
        this.f45546a.mo239K(new C10698f(this.f45548c, this.f45549d, i8, j8));
        this.f45547b.mo298f(this.f45553h);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0046 A[ADDED_TO_REGION, EDGE_INSN: B:49:0x0046->B:14:0x0046 BREAK  A[LOOP:0: B:5:0x0024->B:11:0x0040], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x003d -> B:3:0x0021). Please report as a decompilation issue!!! */
    @Override // p371q3.InterfaceC10694b
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean mo17181b(p072I2.C1740l r25, long r26) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p371q3.C10693a.mo17181b(I2.l, long):boolean");
    }

    @Override // p371q3.InterfaceC10694b
    /* renamed from: c */
    public final void mo17182c(long j8) {
        this.f45554i = 0;
        this.f45555j = j8;
        this.f45556k = 0;
        this.f45557l = 0L;
    }

    /* renamed from: d */
    public final void m17183d(int i8) {
        long j8 = this.f45555j;
        long j9 = this.f45557l;
        C5197k c5197k = this.f45548c;
        long j10 = c5197k.f20935c;
        String str = AbstractC5617G.f22445a;
        long m9293f0 = j8 + AbstractC5617G.m9293f0(j9, 1000000L, j10, RoundingMode.DOWN);
        int i9 = i8 * 2 * c5197k.f20934b;
        this.f45547b.mo294b(m9293f0, 1, i9, this.f45556k - i9, null);
        this.f45557l += i8;
        this.f45556k -= i9;
    }
}
