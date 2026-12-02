package p202X4;

import p181V1.AbstractC4881d;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: X4.f */
/* loaded from: classes3.dex */
public final class C5660f implements InterfaceC5662h {

    /* renamed from: a */
    public final String f22570a;

    public C5660f(String str) {
        this.f22570a = str;
    }

    @Override // p202X4.InterfaceC5662h
    /* renamed from: a */
    public final String mo9451a() {
        return AbstractC4881d.m8100d0(this);
    }

    /* renamed from: b */
    public final String m9457b() {
        return this.f22570a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5660f) && AbstractC5444k.m9023c(this.f22570a, ((C5660f) obj).f22570a);
    }

    public final int hashCode() {
        return this.f22570a.hashCode();
    }

    public final String toString() {
        return AbstractC5147m.m8448s(new StringBuilder("Search(query="), this.f22570a, ")");
    }
}
