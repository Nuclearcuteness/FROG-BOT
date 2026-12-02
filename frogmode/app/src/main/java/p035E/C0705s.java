package p035E;

import p009B0.C0292i;
import p041E6.C0907f;
import p044F0.AbstractC1023f;
import p053G0.C1183h;
import p053G0.InterfaceC1181f;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p244c1.EnumC6458m;
import p295i0.InterfaceC7738q;
import p432y.EnumC11999d0;

/* renamed from: E.s */
/* loaded from: classes.dex */
public final class C0705s implements InterfaceC1181f {

    /* renamed from: r */
    public static final C0701q f2484r = new C0701q();

    /* renamed from: m */
    public final InterfaceC0707t f2485m;

    /* renamed from: n */
    public final C0292i f2486n;

    /* renamed from: o */
    public final boolean f2487o;

    /* renamed from: p */
    public final EnumC6458m f2488p;

    /* renamed from: q */
    public final EnumC11999d0 f2489q;

    public C0705s(InterfaceC0707t interfaceC0707t, C0292i c0292i, boolean z8, EnumC6458m enumC6458m, EnumC11999d0 enumC11999d0) {
        this.f2485m = interfaceC0707t;
        this.f2486n = c0292i;
        this.f2487o = z8;
        this.f2488p = enumC6458m;
        this.f2489q = enumC11999d0;
    }

    @Override // p295i0.InterfaceC7738q
    /* renamed from: b */
    public final Object mo482b(Object obj, InterfaceC5044e interfaceC5044e) {
        return interfaceC5044e.mo3i(obj, this);
    }

    @Override // p053G0.InterfaceC1181f
    public final C1183h getKey() {
        return AbstractC1023f.f3669a;
    }

    /* renamed from: i */
    public final boolean m1576i(C0699p c0699p, int i8) {
        EnumC11999d0 enumC11999d0 = this.f2489q;
        if (i8 == 5 || i8 == 6) {
            if (enumC11999d0 == EnumC11999d0.f50657n) {
                return false;
            }
        } else if (i8 == 3 || i8 == 4) {
            if (enumC11999d0 == EnumC11999d0.f50656m) {
                return false;
            }
        } else if (i8 != 1 && i8 != 2) {
            throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
        }
        if (m1577o(i8)) {
            if (c0699p.f2461b >= this.f2485m.mo981a() - 1) {
                return false;
            }
        } else if (c0699p.f2460a <= 0) {
            return false;
        }
        return true;
    }

    @Override // p295i0.InterfaceC7738q
    /* renamed from: j */
    public final /* synthetic */ InterfaceC7738q mo483j(InterfaceC7738q interfaceC7738q) {
        return AbstractC5147m.m8434e(this, interfaceC7738q);
    }

    @Override // p295i0.InterfaceC7738q
    /* renamed from: l */
    public final boolean mo485l(InterfaceC5042c interfaceC5042c) {
        return ((Boolean) interfaceC5042c.mo350c(this)).booleanValue();
    }

    /* renamed from: o */
    public final boolean m1577o(int i8) {
        if (i8 == 1) {
            return false;
        }
        if (i8 != 2) {
            boolean z8 = this.f2487o;
            if (i8 != 5) {
                if (i8 != 6) {
                    EnumC6458m enumC6458m = this.f2488p;
                    if (i8 == 3) {
                        int ordinal = enumC6458m.ordinal();
                        if (ordinal != 0) {
                            if (ordinal != 1) {
                                throw new C0907f();
                            }
                            if (z8) {
                                return false;
                            }
                        }
                    } else {
                        if (i8 != 4) {
                            throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
                        }
                        int ordinal2 = enumC6458m.ordinal();
                        if (ordinal2 != 0) {
                            if (ordinal2 != 1) {
                                throw new C0907f();
                            }
                        } else if (z8) {
                            return false;
                        }
                    }
                } else if (z8) {
                    return false;
                }
            }
            return z8;
        }
        return true;
    }

    @Override // p053G0.InterfaceC1181f
    public final Object getValue() {
        return this;
    }
}
