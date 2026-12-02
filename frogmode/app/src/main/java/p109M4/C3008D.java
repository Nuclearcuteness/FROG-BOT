package p109M4;

import p188W.AbstractC5147m;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5444k;

/* renamed from: M4.D */
/* loaded from: classes3.dex */
public final class C3008D implements InterfaceC3009E {

    /* renamed from: a */
    public final String f10844a;

    public C3008D(String str) {
        this.f10844a = str;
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
        return (obj instanceof C3008D) && AbstractC5444k.m9023c(this.f10844a, ((C3008D) obj).f10844a);
    }

    public final int hashCode() {
        String str = this.f10844a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return AbstractC5147m.m8448s(new StringBuilder("Started(savedPath="), this.f10844a, ")");
    }
}
