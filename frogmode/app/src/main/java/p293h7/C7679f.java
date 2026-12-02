package p293h7;

import java.util.concurrent.locks.LockSupport;
import p093K6.InterfaceC2723j;
import p195W6.AbstractC5444k;

/* renamed from: h7.f */
/* loaded from: classes3.dex */
public final class C7679f extends AbstractC7669a {

    /* renamed from: p */
    public final Thread f31509p;

    /* renamed from: q */
    public final AbstractC7670a0 f31510q;

    public C7679f(InterfaceC2723j interfaceC2723j, Thread thread, AbstractC7670a0 abstractC7670a0) {
        super(interfaceC2723j, true);
        this.f31509p = thread;
        this.f31510q = abstractC7670a0;
    }

    @Override // p293h7.C7716x0
    /* renamed from: w */
    public final void mo13260w(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.f31509p;
        if (AbstractC5444k.m9023c(currentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
