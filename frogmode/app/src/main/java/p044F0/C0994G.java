package p044F0;

import p062H0.AbstractC1364U;
import p070I0.C1660z;
import p244c1.EnumC6458m;

/* renamed from: F0.G */
/* loaded from: classes.dex */
public final class C0994G extends AbstractC1006T {

    /* renamed from: b */
    public final /* synthetic */ int f3627b;

    /* renamed from: c */
    public final Object f3628c;

    public /* synthetic */ C0994G(int i8, Object obj) {
        this.f3627b = i8;
        this.f3628c = obj;
    }

    @Override // p044F0.AbstractC1006T
    /* renamed from: b */
    public final EnumC6458m mo2080b() {
        switch (this.f3627b) {
            case 0:
                return ((AbstractC1364U) this.f3628c).getLayoutDirection();
            default:
                return ((C1660z) this.f3628c).getLayoutDirection();
        }
    }

    @Override // p044F0.AbstractC1006T
    /* renamed from: c */
    public final int mo2081c() {
        switch (this.f3627b) {
            case 0:
                return ((AbstractC1364U) this.f3628c).mo2117a0();
            default:
                return ((C1660z) this.f3628c).getRoot().f4652K.f4757r.f3638m;
        }
    }
}
