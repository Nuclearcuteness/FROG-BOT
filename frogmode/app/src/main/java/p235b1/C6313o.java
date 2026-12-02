package p235b1;

import p129P.AbstractC3488b;
import p244c1.C6460o;
import p244c1.C6461p;
import p271f3.AbstractC7166j;

/* renamed from: b1.o */
/* loaded from: classes.dex */
public final class C6313o {

    /* renamed from: c */
    public static final C6313o f25500c = new C6313o(AbstractC3488b.m6368I(0), AbstractC3488b.m6368I(0));

    /* renamed from: a */
    public final long f25501a;

    /* renamed from: b */
    public final long f25502b;

    public C6313o(long j8, long j9) {
        this.f25501a = j8;
        this.f25502b = j9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6313o)) {
            return false;
        }
        C6313o c6313o = (C6313o) obj;
        return C6460o.m11151a(this.f25501a, c6313o.f25501a) && C6460o.m11151a(this.f25502b, c6313o.f25502b);
    }

    public final int hashCode() {
        C6461p[] c6461pArr = C6460o.f26003b;
        return AbstractC7166j.m12518l(this.f25502b) + (AbstractC7166j.m12518l(this.f25501a) * 31);
    }

    public final String toString() {
        return "TextIndent(firstLine=" + ((Object) C6460o.m11154d(this.f25501a)) + ", restLine=" + ((Object) C6460o.m11154d(this.f25502b)) + ')';
    }
}
