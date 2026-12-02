package p235b1;

import p186V6.InterfaceC5040a;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p359p0.AbstractC10517Z;
import p359p0.AbstractC10543s;
import p359p0.C10548x;
import p395t2.AbstractC10980c;

/* renamed from: b1.b */
/* loaded from: classes.dex */
public final class C6300b implements InterfaceC6311m {

    /* renamed from: a */
    public final AbstractC10517Z f25475a;

    /* renamed from: b */
    public final float f25476b;

    public C6300b(AbstractC10517Z abstractC10517Z, float f8) {
        this.f25475a = abstractC10517Z;
        this.f25476b = f8;
    }

    @Override // p235b1.InterfaceC6311m
    /* renamed from: a */
    public final float mo10871a() {
        return this.f25476b;
    }

    @Override // p235b1.InterfaceC6311m
    /* renamed from: b */
    public final long mo10872b() {
        int i8 = C10548x.f44722j;
        return C10548x.f44721i;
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
        return this.f25475a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6300b)) {
            return false;
        }
        C6300b c6300b = (C6300b) obj;
        return AbstractC5444k.m9023c(this.f25475a, c6300b.f25475a) && Float.compare(this.f25476b, c6300b.f25476b) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f25476b) + (this.f25475a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BrushStyle(value=");
        sb.append(this.f25475a);
        sb.append(", alpha=");
        return AbstractC10980c.m17933o(sb, this.f25476b, ')');
    }
}
