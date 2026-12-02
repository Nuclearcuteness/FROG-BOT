package p121O0;

import p062H0.InterfaceC1409t0;
import p186V6.InterfaceC5042c;
import p295i0.AbstractC7737p;

/* renamed from: O0.c */
/* loaded from: classes.dex */
public final class C3215c extends AbstractC7737p implements InterfaceC1409t0 {

    /* renamed from: A */
    public final boolean f11582A;

    /* renamed from: B */
    public InterfaceC5042c f11583B;

    /* renamed from: z */
    public boolean f11584z;

    public C3215c(boolean z8, boolean z9, InterfaceC5042c interfaceC5042c) {
        this.f11584z = z8;
        this.f11582A = z9;
        this.f11583B = interfaceC5042c;
    }

    @Override // p062H0.InterfaceC1409t0
    /* renamed from: Y */
    public final boolean mo1546Y() {
        return this.f11582A;
    }

    @Override // p062H0.InterfaceC1409t0
    /* renamed from: a0 */
    public final boolean mo1547a0() {
        return this.f11584z;
    }

    @Override // p062H0.InterfaceC1409t0
    /* renamed from: i */
    public final void mo1548i(C3223k c3223k) {
        this.f11583B.mo350c(c3223k);
    }
}
