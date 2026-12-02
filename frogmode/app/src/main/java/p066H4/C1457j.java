package p066H4;

import p195W6.AbstractC5444k;

/* renamed from: H4.j */
/* loaded from: classes3.dex */
public final class C1457j implements InterfaceC1459l {

    /* renamed from: a */
    public final Float f5093a;

    public C1457j(Float f8) {
        this.f5093a = f8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1457j) && AbstractC5444k.m9023c(this.f5093a, ((C1457j) obj).f5093a);
    }

    public final int hashCode() {
        Float f8 = this.f5093a;
        if (f8 == null) {
            return 0;
        }
        return f8.hashCode();
    }

    public final String toString() {
        return "Receiving(fraction=" + this.f5093a + ")";
    }
}
