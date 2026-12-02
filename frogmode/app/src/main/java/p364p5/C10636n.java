package p364p5;

/* renamed from: p5.n */
/* loaded from: classes3.dex */
public final class C10636n extends AbstractC10644v {

    /* renamed from: a */
    public final EnumC10643u f45365a;

    /* renamed from: b */
    public final EnumC10642t f45366b;

    public C10636n(EnumC10643u enumC10643u, EnumC10642t enumC10642t) {
        this.f45365a = enumC10643u;
        this.f45366b = enumC10642t;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC10644v) {
            AbstractC10644v abstractC10644v = (AbstractC10644v) obj;
            EnumC10643u enumC10643u = this.f45365a;
            if (enumC10643u != null ? enumC10643u.equals(((C10636n) abstractC10644v).f45365a) : ((C10636n) abstractC10644v).f45365a == null) {
                EnumC10642t enumC10642t = this.f45366b;
                if (enumC10642t != null ? enumC10642t.equals(((C10636n) abstractC10644v).f45366b) : ((C10636n) abstractC10644v).f45366b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        EnumC10643u enumC10643u = this.f45365a;
        int hashCode = ((enumC10643u == null ? 0 : enumC10643u.hashCode()) ^ 1000003) * 1000003;
        EnumC10642t enumC10642t = this.f45366b;
        return (enumC10642t != null ? enumC10642t.hashCode() : 0) ^ hashCode;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f45365a + ", mobileSubtype=" + this.f45366b + "}";
    }
}
