package p235b1;

import p186V6.InterfaceC5040a;
import p188W.AbstractC5147m;
import p271f3.AbstractC7166j;
import p359p0.AbstractC10543s;
import p359p0.C10548x;

/* renamed from: b1.c */
/* loaded from: classes.dex */
public final class C6301c implements InterfaceC6311m {

    /* renamed from: a */
    public final long f25477a;

    public C6301c(long j8) {
        this.f25477a = j8;
        if (j8 == 16) {
            throw new IllegalArgumentException("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
        }
    }

    @Override // p235b1.InterfaceC6311m
    /* renamed from: a */
    public final float mo10871a() {
        return C10548x.m17063e(this.f25477a);
    }

    @Override // p235b1.InterfaceC6311m
    /* renamed from: b */
    public final long mo10872b() {
        return this.f25477a;
    }

    @Override // p235b1.InterfaceC6311m
    /* renamed from: c */
    public final /* synthetic */ InterfaceC6311m mo10873c(InterfaceC6311m interfaceC6311m) {
        return AbstractC5147m.m8431b(this, interfaceC6311m);
    }

    @Override // p235b1.InterfaceC6311m
    /* renamed from: d */
    public final InterfaceC6311m mo10874d(InterfaceC5040a interfaceC5040a) {
        return !equals(C6310l.f25496a) ? this : (InterfaceC6311m) interfaceC5040a.mo15a();
    }

    @Override // p235b1.InterfaceC6311m
    /* renamed from: e */
    public final AbstractC10543s mo10875e() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6301c) && C10548x.m17062d(this.f25477a, ((C6301c) obj).f25477a);
    }

    public final int hashCode() {
        int i8 = C10548x.f44722j;
        return AbstractC7166j.m12518l(this.f25477a);
    }

    public final String toString() {
        return "ColorStyle(value=" + ((Object) C10548x.m17068j(this.f25477a)) + ')';
    }
}
