package p389s4;

import p195W6.AbstractC5444k;
import p281g4.C7491h;

/* renamed from: s4.e */
/* loaded from: classes.dex */
public final class C10883e implements InterfaceC10887i {

    /* renamed from: m */
    public final C10886h f46288m;

    public C10883e(C10886h c10886h) {
        this.f46288m = c10886h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C10883e) {
            return AbstractC5444k.m9023c(this.f46288m, ((C10883e) obj).f46288m);
        }
        return false;
    }

    public final int hashCode() {
        return this.f46288m.hashCode();
    }

    @Override // p389s4.InterfaceC10887i
    /* renamed from: i */
    public final Object mo8661i(C7491h c7491h) {
        return this.f46288m;
    }
}
