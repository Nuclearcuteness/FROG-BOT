package p264e5;

import android.content.Context;
import androidx.lifecycle.AbstractC6201Y;
import androidx.lifecycle.InterfaceC6204a0;
import p106M1.C2998c;
import p188W.AbstractC5147m;
import p195W6.C5438e;

/* renamed from: e5.z0 */
/* loaded from: classes3.dex */
public final class C7031z0 implements InterfaceC6204a0 {

    /* renamed from: a */
    public final /* synthetic */ Context f28349a;

    public C7031z0(Context context) {
        this.f28349a = context;
    }

    @Override // androidx.lifecycle.InterfaceC6204a0
    /* renamed from: a */
    public final AbstractC6201Y mo3666a(Class cls) {
        return new C6961I0(this.f28349a.getApplicationContext(), true);
    }

    @Override // androidx.lifecycle.InterfaceC6204a0
    /* renamed from: b */
    public final /* synthetic */ AbstractC6201Y mo3667b(C5438e c5438e, C2998c c2998c) {
        return AbstractC5147m.m8430a(this, c5438e, c2998c);
    }

    @Override // androidx.lifecycle.InterfaceC6204a0
    /* renamed from: c */
    public final AbstractC6201Y mo3668c(Class cls, C2998c c2998c) {
        return mo3666a(cls);
    }
}
