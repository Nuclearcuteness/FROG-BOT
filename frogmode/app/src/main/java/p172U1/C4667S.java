package p172U1;

import java.util.Arrays;
import java.util.List;
import p199X1.AbstractC5617G;
import p244c1.AbstractC6453h;

/* renamed from: U1.S */
/* loaded from: classes3.dex */
public final class C4667S {

    /* renamed from: a */
    public final InterfaceC4666Q[] f18235a;

    /* renamed from: b */
    public final long f18236b;

    public C4667S(InterfaceC4666Q... interfaceC4666QArr) {
        this(-9223372036854775807L, interfaceC4666QArr);
    }

    /* renamed from: a */
    public final C4667S m7724a(InterfaceC4666Q... interfaceC4666QArr) {
        if (interfaceC4666QArr.length == 0) {
            return this;
        }
        String str = AbstractC5617G.f22445a;
        InterfaceC4666Q[] interfaceC4666QArr2 = this.f18235a;
        Object[] copyOf = Arrays.copyOf(interfaceC4666QArr2, interfaceC4666QArr2.length + interfaceC4666QArr.length);
        System.arraycopy(interfaceC4666QArr, 0, copyOf, interfaceC4666QArr2.length, interfaceC4666QArr.length);
        return new C4667S(this.f18236b, (InterfaceC4666Q[]) copyOf);
    }

    /* renamed from: b */
    public final C4667S m7725b(C4667S c4667s) {
        return c4667s == null ? this : m7724a(c4667s.f18235a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4667S.class == obj.getClass()) {
            C4667S c4667s = (C4667S) obj;
            if (Arrays.equals(this.f18235a, c4667s.f18235a) && this.f18236b == c4667s.f18236b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC6453h.m11103w(this.f18236b) + (Arrays.hashCode(this.f18235a) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.f18235a));
        long j8 = this.f18236b;
        if (j8 == -9223372036854775807L) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + j8;
        }
        sb.append(str);
        return sb.toString();
    }

    public C4667S(long j8, InterfaceC4666Q... interfaceC4666QArr) {
        this.f18236b = j8;
        this.f18235a = interfaceC4666QArr;
    }

    public C4667S(List list) {
        this((InterfaceC4666Q[]) list.toArray(new InterfaceC4666Q[0]));
    }
}
