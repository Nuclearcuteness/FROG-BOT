package p109M4;

import p117N4.C3172c;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5444k;

/* renamed from: M4.C */
/* loaded from: classes3.dex */
public final class C3006C implements InterfaceC3009E {

    /* renamed from: a */
    public final C3172c f10841a;

    public C3006C(C3172c c3172c) {
        this.f10841a = c3172c;
    }

    @Override // p109M4.InterfaceC3009E
    /* renamed from: a */
    public final String mo5297a() {
        return AbstractC5427e.m8910W(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3006C) && AbstractC5444k.m9023c(this.f10841a, ((C3006C) obj).f10841a);
    }

    public final int hashCode() {
        return this.f10841a.hashCode();
    }

    public final String toString() {
        return "Failed(failure=" + this.f10841a + ")";
    }
}
