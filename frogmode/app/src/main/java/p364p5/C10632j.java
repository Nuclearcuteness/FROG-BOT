package p364p5;

/* renamed from: p5.j */
/* loaded from: classes3.dex */
public final class C10632j extends AbstractC10639q {

    /* renamed from: a */
    public final C10630h f45350a;

    public C10632j(C10630h c10630h) {
        this.f45350a = c10630h;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC10639q)) {
            return false;
        }
        AbstractC10639q abstractC10639q = (AbstractC10639q) obj;
        Object obj2 = EnumC10638p.f45367m;
        ((C10632j) abstractC10639q).getClass();
        return obj2.equals(obj2) && this.f45350a.equals(((C10632j) abstractC10639q).f45350a);
    }

    public final int hashCode() {
        return ((EnumC10638p.f45367m.hashCode() ^ 1000003) * 1000003) ^ this.f45350a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + EnumC10638p.f45367m + ", androidClientInfo=" + this.f45350a + "}";
    }
}
