package p202X4;

import p195W6.AbstractC5444k;

/* renamed from: X4.c */
/* loaded from: classes3.dex */
public final class C5657c implements InterfaceC5659e {

    /* renamed from: a */
    public final InterfaceC5662h f22568a;

    public C5657c(InterfaceC5662h interfaceC5662h) {
        this.f22568a = interfaceC5662h;
    }

    /* renamed from: a */
    public final InterfaceC5662h m9455a() {
        return this.f22568a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5657c) && AbstractC5444k.m9023c(this.f22568a, ((C5657c) obj).f22568a);
    }

    public final int hashCode() {
        return this.f22568a.hashCode();
    }

    public final String toString() {
        return "Read(link=" + this.f22568a + ")";
    }
}
