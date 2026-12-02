package p047F3;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p003A2.RunnableC0045N;
import p174U3.RunnableC4750l;
import p195W6.AbstractC5444k;

/* renamed from: F3.v */
/* loaded from: classes.dex */
public final class ExecutorC1083v implements Executor {

    /* renamed from: m */
    public final /* synthetic */ int f3834m;

    /* renamed from: n */
    public final ArrayDeque f3835n;

    /* renamed from: o */
    public Runnable f3836o;

    /* renamed from: p */
    public final Object f3837p;

    /* renamed from: q */
    public final Executor f3838q;

    public ExecutorC1083v(Executor executor) {
        this.f3834m = 0;
        AbstractC5444k.m9028h(executor, "executor");
        this.f3838q = executor;
        this.f3835n = new ArrayDeque();
        this.f3837p = new Object();
    }

    /* renamed from: a */
    private final void m2174a(Runnable runnable) {
        AbstractC5444k.m9028h(runnable, "command");
        synchronized (this.f3837p) {
            this.f3835n.offer(new RunnableC0045N(runnable, 2, this));
            if (this.f3836o == null) {
                m2176c();
            }
        }
    }

    /* renamed from: b */
    public boolean m2175b() {
        boolean z8;
        synchronized (this.f3837p) {
            z8 = !this.f3835n.isEmpty();
        }
        return z8;
    }

    /* renamed from: c */
    public final void m2176c() {
        switch (this.f3834m) {
            case 0:
                synchronized (this.f3837p) {
                    Object poll = this.f3835n.poll();
                    Runnable runnable = (Runnable) poll;
                    this.f3836o = runnable;
                    if (poll != null) {
                        this.f3838q.execute(runnable);
                    }
                }
                return;
            default:
                Runnable runnable2 = (Runnable) this.f3835n.poll();
                this.f3836o = runnable2;
                if (runnable2 != null) {
                    ((ExecutorService) this.f3838q).execute(runnable2);
                    return;
                }
                return;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f3834m) {
            case 0:
                m2174a(runnable);
                return;
            default:
                synchronized (this.f3837p) {
                    try {
                        this.f3835n.add(new RunnableC4750l(this, runnable, 2));
                        if (this.f3836o == null) {
                            m2176c();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }

    public ExecutorC1083v(ExecutorService executorService) {
        this.f3834m = 1;
        this.f3838q = executorService;
        this.f3835n = new ArrayDeque();
        this.f3837p = new Object();
    }
}
