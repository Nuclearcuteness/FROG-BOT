package p313j7;

import p195W6.AbstractC5444k;

/* renamed from: j7.l */
/* loaded from: classes.dex */
public final class C8954l {

    /* renamed from: b */
    public static final C8953k f37515b = new C8953k();

    /* renamed from: a */
    public final Object f37516a;

    /* renamed from: a */
    public static final Object m14951a(Object obj) {
        if (obj instanceof C8953k) {
            return null;
        }
        return obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C8954l) {
            return AbstractC5444k.m9023c(this.f37516a, ((C8954l) obj).f37516a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f37516a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.f37516a;
        if (obj instanceof C8952j) {
            return ((C8952j) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
