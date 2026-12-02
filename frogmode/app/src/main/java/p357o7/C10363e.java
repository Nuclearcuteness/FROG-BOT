package p357o7;

import p293h7.AbstractC7719z;
import p340m7.AbstractC10203a;

/* renamed from: o7.e */
/* loaded from: classes.dex */
public final class C10363e extends AbstractC10366h {

    /* renamed from: p */
    public static final C10363e f44241p;

    static {
        int i8 = AbstractC10370l.f44250c;
        int i9 = AbstractC10370l.f44251d;
        long j8 = AbstractC10370l.f44252e;
        String str = AbstractC10370l.f44248a;
        C10363e c10363e = new C10363e();
        c10363e.f44243o = new ExecutorC10361c(i8, i9, j8, str);
        f44241p = c10363e;
    }

    @Override // p293h7.AbstractC7719z
    /* renamed from: T */
    public final AbstractC7719z mo13353T(int i8) {
        AbstractC10203a.m16300a(i8);
        return i8 >= AbstractC10370l.f44250c ? this : super.mo13353T(i8);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // p293h7.AbstractC7719z
    public final String toString() {
        return "Dispatchers.Default";
    }
}
