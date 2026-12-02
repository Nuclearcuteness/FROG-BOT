package p162T;

import p026D.C0509q;
import p041E6.InterfaceC0906e;
import p195W6.InterfaceC5440g;
import p359p0.InterfaceC10495C;

/* renamed from: T.A3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4217A3 implements InterfaceC10495C, InterfaceC5440g {

    /* renamed from: m */
    public final /* synthetic */ C0509q f15803m;

    public C4217A3(C0509q c0509q) {
        this.f15803m = c0509q;
    }

    @Override // p195W6.InterfaceC5440g
    /* renamed from: a */
    public final InterfaceC0906e mo5125a() {
        return this.f15803m;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof InterfaceC10495C) || !(obj instanceof InterfaceC5440g)) {
            return false;
        }
        return this.f15803m.equals(((InterfaceC5440g) obj).mo5125a());
    }

    public final int hashCode() {
        return this.f15803m.hashCode();
    }
}
