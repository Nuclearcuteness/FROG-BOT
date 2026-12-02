package p411v3;

import android.graphics.Bitmap;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4679c;
import p172U1.C4709r;
import p172U1.C4711s;
import p301i6.AbstractC8321U;
import p301i6.C8364s0;
import p335m2.RunnableC10124e;

/* renamed from: v3.c0 */
/* loaded from: classes3.dex */
public final class C11495c0 implements InterfaceC11496d {

    /* renamed from: m */
    public final long f48831m;

    /* renamed from: n */
    public final boolean f48832n;

    /* renamed from: o */
    public final boolean f48833o;

    /* renamed from: p */
    public final C4711s f48834p;

    /* renamed from: q */
    public final C4711s f48835q;

    /* renamed from: r */
    public boolean f48836r;

    /* renamed from: s */
    public boolean f48837s;

    /* renamed from: t */
    public final /* synthetic */ C11499e0 f48838t;

    public C11495c0(C11499e0 c11499e0, long j8) {
        this.f48838t = c11499e0;
        this.f48831m = j8;
        boolean z8 = c11499e0.f48854J;
        boolean z9 = true;
        this.f48832n = z8;
        boolean z10 = c11499e0.f48855K;
        this.f48833o = z10;
        if (!z8 && !z10) {
            z9 = false;
        }
        AbstractC3489c.m6426F(z9);
        C4709r c4709r = new C4709r();
        c4709r.f18480m = AbstractC4668T.m7742q("audio/raw");
        this.f48834p = new C4711s(c4709r);
        C4709r c4709r2 = new C4709r();
        c4709r2.f18480m = AbstractC4668T.m7742q("audio/raw");
        c4709r2.f18459F = 44100;
        c4709r2.f18458E = 2;
        c4709r2.f18460G = 2;
        this.f48835q = new C4711s(c4709r2);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0073 A[Catch: RuntimeException -> 0x0050, N -> 0x0052, TRY_LEAVE, TryCatch #2 {RuntimeException -> 0x0050, N -> 0x0052, blocks: (B:37:0x0027, B:40:0x0031, B:42:0x003b, B:44:0x0041, B:45:0x004d, B:17:0x0056, B:21:0x0073, B:34:0x005f), top: B:36:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m18747b() {
        boolean z8 = false;
        boolean z9 = true;
        boolean z10 = this.f48832n && !this.f48836r;
        boolean z11 = this.f48833o && !this.f48837s;
        AbstractC3489c.m6426F(z10 || z11);
        C11499e0 c11499e0 = this.f48838t;
        if (z10) {
            try {
                C11497d0 mo10092c = c11499e0.mo10092c(this.f48835q);
                if (mo10092c == null) {
                    z8 = true;
                } else {
                    C11499e0 c11499e02 = mo10092c.f48842d;
                    if (c11499e02.f48865v.decrementAndGet() == 0 && !c11499e02.m18750k()) {
                        c11499e02.f48860q.m9245f(new RunnableC10124e(12, mo10092c));
                    }
                    this.f48836r = true;
                }
            } catch (RuntimeException e3) {
                c11499e0.mo10100i(C11478N.m18732a(1000, e3));
                return;
            } catch (C11478N e8) {
                c11499e0.mo10100i(e8);
                return;
            }
        }
        if (z11) {
            if (c11499e0.mo10092c(C11499e0.f48844L) == null) {
                if (z9) {
                    return;
                }
                c11499e0.f48860q.f22438a.postDelayed(new RunnableC10124e(11, this), 10L);
                return;
            }
            c11499e0.m18749j(Bitmap.createBitmap(new int[]{-16777216}, 1, 1, Bitmap.Config.ARGB_8888));
            this.f48837s = true;
        }
        z9 = z8;
        if (z9) {
        }
    }

    @Override // p411v3.InterfaceC11496d
    /* renamed from: d */
    public final AbstractC8321U mo4585d() {
        return C8364s0.f35999s;
    }

    @Override // p411v3.InterfaceC11496d
    /* renamed from: e */
    public final int mo4586e(C4679c c4679c) {
        boolean z8 = this.f48832n && !this.f48836r;
        boolean z9 = this.f48833o && !this.f48837s;
        if (z8 && z9) {
            c4679c.f18300a = 0;
            return 2;
        }
        if (z8 || z9) {
            c4679c.f18300a = 50;
            return 2;
        }
        c4679c.f18300a = 99;
        return 2;
    }

    @Override // p411v3.InterfaceC11496d
    public final void start() {
        long j8 = this.f48831m;
        C11499e0 c11499e0 = this.f48838t;
        c11499e0.mo10098h(j8);
        boolean z8 = this.f48833o;
        boolean z9 = this.f48832n;
        c11499e0.mo10096g((z9 && z8) ? 2 : 1);
        if (z9) {
            c11499e0.mo10091b(2, this.f48834p);
        }
        if (z8) {
            c11499e0.mo10091b(2, C11499e0.f48844L);
        }
        m18747b();
    }

    @Override // p411v3.InterfaceC11496d
    /* renamed from: a */
    public final void mo4582a() {
    }
}
