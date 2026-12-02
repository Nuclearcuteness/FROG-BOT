package p329l5;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: l5.a */
/* loaded from: classes3.dex */
public final class C9821a implements InterfaceC9841c {

    /* renamed from: a */
    public final String f41711a;

    /* renamed from: b */
    public final String f41712b;

    public C9821a(String str) {
        AbstractC5444k.m9028h(str, "url");
        this.f41711a = str;
        this.f41712b = AbstractC5147m.m8427F("photo:", str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9821a) && AbstractC5444k.m9023c(this.f41711a, ((C9821a) obj).f41711a);
    }

    @Override // p329l5.InterfaceC9841c
    public final String getKey() {
        return this.f41712b;
    }

    public final int hashCode() {
        return this.f41711a.hashCode();
    }

    public final String toString() {
        return AbstractC5147m.m8448s(new StringBuilder("Photo(url="), this.f41711a, ")");
    }
}
