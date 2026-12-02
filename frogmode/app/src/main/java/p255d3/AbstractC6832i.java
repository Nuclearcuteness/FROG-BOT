package p255d3;

import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1745q;
import p199X1.C5642y;
import p403u3.C11272S;

/* renamed from: d3.i */
/* loaded from: classes3.dex */
public abstract class AbstractC6832i {

    /* renamed from: b */
    public InterfaceC1724I f27346b;

    /* renamed from: c */
    public InterfaceC1745q f27347c;

    /* renamed from: d */
    public InterfaceC6830g f27348d;

    /* renamed from: e */
    public long f27349e;

    /* renamed from: f */
    public long f27350f;

    /* renamed from: g */
    public long f27351g;

    /* renamed from: h */
    public int f27352h;

    /* renamed from: i */
    public int f27353i;

    /* renamed from: k */
    public long f27355k;

    /* renamed from: l */
    public boolean f27356l;

    /* renamed from: m */
    public boolean f27357m;

    /* renamed from: a */
    public final C6828e f27345a = new C6828e();

    /* renamed from: j */
    public C11272S f27354j = new C11272S(25, false);

    /* renamed from: a */
    public void mo12153a(long j8) {
        this.f27351g = j8;
    }

    /* renamed from: b */
    public abstract long mo12144b(C5642y c5642y);

    /* renamed from: c */
    public abstract boolean mo12145c(C5642y c5642y, long j8, C11272S c11272s);

    /* renamed from: d */
    public void mo12146d(boolean z8) {
        if (z8) {
            this.f27354j = new C11272S(25, false);
            this.f27350f = 0L;
            this.f27352h = 0;
        } else {
            this.f27352h = 1;
        }
        this.f27349e = -1L;
        this.f27351g = 0L;
    }
}
