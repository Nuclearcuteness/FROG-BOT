package p357o7;

import java.util.concurrent.Executor;
import p093K6.C2724k;
import p093K6.InterfaceC2723j;
import p293h7.AbstractC7672b0;
import p293h7.AbstractC7719z;
import p340m7.AbstractC10203a;
import p340m7.AbstractC10226x;

/* renamed from: o7.d */
/* loaded from: classes.dex */
public final class ExecutorC10362d extends AbstractC7672b0 implements Executor {

    /* renamed from: o */
    public static final ExecutorC10362d f44239o = new ExecutorC10362d();

    /* renamed from: p */
    public static final AbstractC7719z f44240p;

    static {
        C10371m c10371m = C10371m.f44256o;
        int i8 = AbstractC10226x.f43615a;
        if (64 >= i8) {
            i8 = 64;
        }
        f44240p = c10371m.mo13353T(AbstractC10203a.m16309j(i8, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // p293h7.AbstractC7719z
    /* renamed from: Q */
    public final void mo3539Q(InterfaceC2723j interfaceC2723j, Runnable runnable) {
        f44240p.mo3539Q(interfaceC2723j, runnable);
    }

    @Override // p293h7.AbstractC7719z
    /* renamed from: R */
    public final void mo13352R(InterfaceC2723j interfaceC2723j, Runnable runnable) {
        f44240p.mo13352R(interfaceC2723j, runnable);
    }

    @Override // p293h7.AbstractC7719z
    /* renamed from: T */
    public final AbstractC7719z mo13353T(int i8) {
        return C10371m.f44256o.mo13353T(1);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        mo3539Q(C2724k.f9706m, runnable);
    }

    @Override // p293h7.AbstractC7719z
    public final String toString() {
        return "Dispatchers.IO";
    }
}
