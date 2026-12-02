package p304j$.util;

/* renamed from: j$.util.l */
/* loaded from: classes2.dex */
public final class C8578l {

    /* renamed from: c */
    public static final C8578l f36558c = new C8578l();

    /* renamed from: a */
    public final boolean f36559a;

    /* renamed from: b */
    public final int f36560b;

    public C8578l() {
        this.f36559a = false;
        this.f36560b = 0;
    }

    public C8578l(int i8) {
        this.f36559a = true;
        this.f36560b = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8578l)) {
            return false;
        }
        C8578l c8578l = (C8578l) obj;
        boolean z8 = this.f36559a;
        return (z8 && c8578l.f36559a) ? this.f36560b == c8578l.f36560b : z8 == c8578l.f36559a;
    }

    public final int hashCode() {
        if (this.f36559a) {
            return this.f36560b;
        }
        return 0;
    }

    public final String toString() {
        if (this.f36559a) {
            return "OptionalInt[" + this.f36560b + "]";
        }
        return "OptionalInt.empty";
    }
}
