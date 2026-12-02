package p195W6;

/* renamed from: W6.p */
/* loaded from: classes3.dex */
public final class C5449p implements InterfaceC5437d {

    /* renamed from: a */
    public final Class f22107a;

    public C5449p(Class cls) {
        AbstractC5444k.m9028h(cls, "jClass");
        this.f22107a = cls;
    }

    @Override // p195W6.InterfaceC5437d
    /* renamed from: a */
    public final Class mo9015a() {
        return this.f22107a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C5449p) {
            return AbstractC5444k.m9023c(this.f22107a, ((C5449p) obj).f22107a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f22107a.hashCode();
    }

    public final String toString() {
        return this.f22107a + " (Kotlin reflection is not available)";
    }
}
