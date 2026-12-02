package com.google.android.gms.internal.cast;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import p247c4.AbstractC6513v;
import sun.misc.Unsafe;

/* renamed from: com.google.android.gms.internal.cast.I1 */
/* loaded from: classes3.dex */
public final class C6603I1 extends AbstractC6513v {

    /* renamed from: a */
    public static final Unsafe f26822a;

    /* renamed from: b */
    public static final long f26823b;

    /* renamed from: c */
    public static final long f26824c;

    /* renamed from: d */
    public static final long f26825d;

    /* renamed from: e */
    public static final long f26826e;

    /* renamed from: f */
    public static final long f26827f;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (PrivilegedActionException e3) {
                throw new RuntimeException("Could not initialize intrinsics", e3.getCause());
            }
        } catch (SecurityException unused) {
            unsafe = (Unsafe) AccessController.doPrivileged(new C6599H1());
        }
        try {
            f26824c = unsafe.objectFieldOffset(AbstractC6611K1.class.getDeclaredField("o"));
            f26823b = unsafe.objectFieldOffset(AbstractC6611K1.class.getDeclaredField("n"));
            f26825d = unsafe.objectFieldOffset(AbstractC6611K1.class.getDeclaredField("m"));
            f26826e = unsafe.objectFieldOffset(C6607J1.class.getDeclaredField("a"));
            f26827f = unsafe.objectFieldOffset(C6607J1.class.getDeclaredField("b"));
            f26822a = unsafe;
        } catch (NoSuchFieldException e8) {
            throw new RuntimeException(e8);
        } catch (RuntimeException e9) {
            throw e9;
        }
    }

    @Override // p247c4.AbstractC6513v
    /* renamed from: K */
    public final C6587E1 mo11432K(AbstractC6611K1 abstractC6611K1) {
        C6587E1 c6587e1;
        C6587E1 c6587e12 = C6587E1.f26762d;
        do {
            c6587e1 = abstractC6611K1.f26847n;
            if (c6587e12 == c6587e1) {
                break;
            }
        } while (!mo11436O(abstractC6611K1, c6587e1, c6587e12));
        return c6587e1;
    }

    @Override // p247c4.AbstractC6513v
    /* renamed from: L */
    public final C6607J1 mo11433L(AbstractC6611K1 abstractC6611K1) {
        C6607J1 c6607j1;
        C6607J1 c6607j12 = C6607J1.f26834c;
        do {
            c6607j1 = abstractC6611K1.f26848o;
            if (c6607j12 == c6607j1) {
                break;
            }
        } while (!mo11438Q(abstractC6611K1, c6607j1, c6607j12));
        return c6607j1;
    }

    @Override // p247c4.AbstractC6513v
    /* renamed from: M */
    public final void mo11434M(C6607J1 c6607j1, C6607J1 c6607j12) {
        f26822a.putObject(c6607j1, f26827f, c6607j12);
    }

    @Override // p247c4.AbstractC6513v
    /* renamed from: N */
    public final void mo11435N(C6607J1 c6607j1, Thread thread) {
        f26822a.putObject(c6607j1, f26826e, thread);
    }

    @Override // p247c4.AbstractC6513v
    /* renamed from: O */
    public final boolean mo11436O(AbstractC6611K1 abstractC6611K1, C6587E1 c6587e1, C6587E1 c6587e12) {
        return AbstractC6619M1.m11865a(f26822a, abstractC6611K1, f26823b, c6587e1, c6587e12);
    }

    @Override // p247c4.AbstractC6513v
    /* renamed from: P */
    public final boolean mo11437P(AbstractC6611K1 abstractC6611K1, Object obj, Object obj2) {
        return AbstractC6619M1.m11865a(f26822a, abstractC6611K1, f26825d, obj, obj2);
    }

    @Override // p247c4.AbstractC6513v
    /* renamed from: Q */
    public final boolean mo11438Q(AbstractC6611K1 abstractC6611K1, C6607J1 c6607j1, C6607J1 c6607j12) {
        return AbstractC6619M1.m11865a(f26822a, abstractC6611K1, f26824c, c6607j1, c6607j12);
    }
}
