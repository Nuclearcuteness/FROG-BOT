package p304j$.util.stream;

import java.util.function.IntFunction;
import java.util.function.LongFunction;
import p304j$.util.C8563e;
import p304j$.util.stream.IntStream;

/* renamed from: j$.util.stream.J */
/* loaded from: classes2.dex */
public final class C8631J implements IntFunction, LongFunction {

    /* renamed from: a */
    public IntFunction f36658a;

    @Override // java.util.function.IntFunction
    public Object apply(int i8) {
        Object apply = this.f36658a.apply(i8);
        if (apply == null) {
            return null;
        }
        if (apply instanceof IntStream) {
            return IntStream.Wrapper.convert((IntStream) apply);
        }
        if (apply instanceof java.util.stream.IntStream) {
            return IntStream.VivifiedWrapper.convert((java.util.stream.IntStream) apply);
        }
        C8563e.m14454a("java.util.stream.IntStream", apply.getClass());
        throw null;
    }

    @Override // java.util.function.LongFunction
    public Object apply(long j8) {
        return AbstractC8808s1.m14665z(j8, this.f36658a);
    }
}
