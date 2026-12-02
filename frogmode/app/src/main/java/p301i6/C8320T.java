package p301i6;

/* renamed from: i6.T */
/* loaded from: classes3.dex */
public final class C8320T {

    /* renamed from: a */
    public final Object f35906a;

    /* renamed from: b */
    public final Object f35907b;

    /* renamed from: c */
    public final Object f35908c;

    public C8320T(Object obj, Object obj2, Object obj3) {
        this.f35906a = obj;
        this.f35907b = obj2;
        this.f35908c = obj3;
    }

    /* renamed from: a */
    public final IllegalArgumentException m13931a() {
        StringBuilder sb = new StringBuilder("Multiple entries with same key: ");
        Object obj = this.f35906a;
        sb.append(obj);
        sb.append("=");
        sb.append(this.f35907b);
        sb.append(" and ");
        sb.append(obj);
        sb.append("=");
        sb.append(this.f35908c);
        return new IllegalArgumentException(sb.toString());
    }
}
