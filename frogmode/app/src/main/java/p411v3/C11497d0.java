package p411v3;

import android.graphics.Bitmap;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicInteger;
import p129P.AbstractC3489c;
import p199X1.C5626i;
import p262e2.C6939f;
import p335m2.RunnableC10124e;

/* renamed from: v3.d0 */
/* loaded from: classes3.dex */
public final class C11497d0 implements InterfaceC11489Z {

    /* renamed from: a */
    public final InterfaceC11489Z f48839a;

    /* renamed from: b */
    public final int f48840b;

    /* renamed from: c */
    public long f48841c;

    /* renamed from: d */
    public final /* synthetic */ C11499e0 f48842d;

    public C11497d0(C11499e0 c11499e0, InterfaceC11489Z interfaceC11489Z, int i8) {
        this.f48842d = c11499e0;
        this.f48839a = interfaceC11489Z;
        this.f48840b = i8;
    }

    @Override // p411v3.InterfaceC11489Z
    /* renamed from: a */
    public final boolean mo18698a() {
        InterfaceC11489Z interfaceC11489Z = this.f48839a;
        C6939f mo18703f = interfaceC11489Z.mo18703f();
        AbstractC3489c.m6427G(mo18703f);
        if (mo18703f.m9532d(4)) {
            C11499e0 c11499e0 = this.f48842d;
            c11499e0.f48865v.decrementAndGet();
            if (!c11499e0.m18750k()) {
                if (this.f48840b == 1 && c11499e0.f48845A) {
                    AbstractC3489c.m6426F(interfaceC11489Z.mo18698a());
                } else {
                    mo18703f.mo12234f();
                    mo18703f.f27788s = 0L;
                }
                if (c11499e0.f48865v.get() == 0) {
                    c11499e0.f48860q.m9245f(new RunnableC10124e(12, this));
                }
                return true;
            }
        }
        AbstractC3489c.m6426F(interfaceC11489Z.mo18698a());
        return true;
    }

    @Override // p411v3.InterfaceC11489Z
    /* renamed from: b */
    public final int mo18699b(Bitmap bitmap, C5626i c5626i) {
        return this.f48839a.mo18699b(bitmap, c5626i.m9378a());
    }

    @Override // p411v3.InterfaceC11489Z
    /* renamed from: c */
    public final boolean mo18700c(long j8) {
        return this.f48839a.mo18700c(j8);
    }

    @Override // p411v3.InterfaceC11489Z
    /* renamed from: d */
    public final int mo18701d() {
        return this.f48839a.mo18701d();
    }

    @Override // p411v3.InterfaceC11489Z
    /* renamed from: f */
    public final C6939f mo18703f() {
        return this.f48839a.mo18703f();
    }

    @Override // p411v3.InterfaceC11489Z
    /* renamed from: g */
    public final Surface mo18704g() {
        return this.f48839a.mo18704g();
    }

    @Override // p411v3.InterfaceC11489Z
    /* renamed from: h */
    public final void mo18705h() {
        C11499e0 c11499e0 = this.f48842d;
        AtomicInteger atomicInteger = c11499e0.f48865v;
        atomicInteger.decrementAndGet();
        if (c11499e0.m18750k()) {
            this.f48839a.mo18705h();
        } else if (atomicInteger.get() == 0) {
            c11499e0.f48860q.m9245f(new RunnableC10124e(12, this));
        }
    }
}
