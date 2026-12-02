package p070I0;

import android.os.Build;
import android.view.ViewConfiguration;
import p129P.AbstractC3488b;

/* renamed from: I0.l0 */
/* loaded from: classes.dex */
public final class C1619l0 implements InterfaceC1614j1 {

    /* renamed from: a */
    public final ViewConfiguration f5659a;

    public C1619l0(ViewConfiguration viewConfiguration) {
        this.f5659a = viewConfiguration;
    }

    @Override // p070I0.InterfaceC1614j1
    /* renamed from: a */
    public final float mo2830a() {
        return this.f5659a.getScaledMaximumFlingVelocity();
    }

    @Override // p070I0.InterfaceC1614j1
    /* renamed from: b */
    public final long mo2831b() {
        return ViewConfiguration.getDoubleTapTimeout();
    }

    @Override // p070I0.InterfaceC1614j1
    /* renamed from: c */
    public final long mo2832c() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // p070I0.InterfaceC1614j1
    /* renamed from: d */
    public final float mo2833d() {
        return this.f5659a.getScaledTouchSlop();
    }

    @Override // p070I0.InterfaceC1614j1
    /* renamed from: e */
    public final float mo2834e() {
        if (Build.VERSION.SDK_INT >= 34) {
            return C1622m0.f5662a.m3552b(this.f5659a);
        }
        return 2.0f;
    }

    @Override // p070I0.InterfaceC1614j1
    /* renamed from: f */
    public final float mo2835f() {
        if (Build.VERSION.SDK_INT >= 34) {
            return C1622m0.f5662a.m3551a(this.f5659a);
        }
        return 16.0f;
    }

    @Override // p070I0.InterfaceC1614j1
    /* renamed from: g */
    public final long mo2836g() {
        float f8 = 48;
        return AbstractC3488b.m6390d(f8, f8);
    }
}
