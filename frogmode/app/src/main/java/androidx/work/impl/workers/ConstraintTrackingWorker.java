package androidx.work.impl.workers;

import android.content.Context;
import android.os.Build;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p137Q0.C3636q;
import p166T3.AbstractC4519t;
import p166T3.AbstractC4520u;
import p166T3.C4491G;
import p166T3.C4516q;
import p166T3.C4517r;
import p166T3.C4521v;
import p174U3.AbstractC4759u;
import p174U3.C4757s;
import p188W.C5144k0;
import p195W6.AbstractC5444k;
import p247c4.C6510s;
import p247c4.C6516y;
import p263e4.ExecutorC6943a;
import p272f4.AbstractC7182k;
import p272f4.C7172a;
import p272f4.C7173b;
import p272f4.C7174c;
import p272f4.C7176e;
import p272f4.C7177f;
import p272f4.C7178g;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7719z;

/* loaded from: classes3.dex */
public final class ConstraintTrackingWorker extends CoroutineWorker {

    /* renamed from: g */
    public final WorkerParameters f25434g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        AbstractC5444k.m9028h(context, "appContext");
        AbstractC5444k.m9028h(workerParameters, "workerParameters");
        this.f25434g = workerParameters;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m10837g(ConstraintTrackingWorker constraintTrackingWorker, AbstractC4520u abstractC4520u, C5144k0 c5144k0, C6510s c6510s, AbstractC3097c abstractC3097c) {
        C7174c c7174c;
        int i8;
        constraintTrackingWorker.getClass();
        if (abstractC3097c instanceof C7174c) {
            c7174c = (C7174c) abstractC3097c;
            int i9 = c7174c.f28865r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c7174c.f28865r = i9 - Integer.MIN_VALUE;
                Object obj = c7174c.f28863p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c7174c.f28865r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C7176e c7176e = new C7176e(abstractC4520u, c5144k0, c6510s, null);
                    c7174c.f28865r = 1;
                    obj = AbstractC7635F.m13230k(c7176e, c7174c);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                AbstractC5444k.m9027g(obj, "delegate: ListenableWork….cancel()\n        }\n    }");
                return obj;
            }
        }
        c7174c = new C7174c(constraintTrackingWorker, abstractC3097c);
        Object obj2 = c7174c.f28863p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c7174c.f28865r;
        if (i8 != 0) {
        }
        AbstractC5444k.m9027g(obj2, "delegate: ListenableWork….cancel()\n        }\n    }");
        return obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m10838h(ConstraintTrackingWorker constraintTrackingWorker, AbstractC3097c abstractC3097c) {
        C7177f c7177f;
        int i8;
        AbstractC4520u abstractC4520u;
        int i9;
        ConstraintTrackingWorker constraintTrackingWorker2 = constraintTrackingWorker;
        WorkerParameters workerParameters = constraintTrackingWorker2.f25434g;
        if (abstractC3097c instanceof C7177f) {
            c7177f = (C7177f) abstractC3097c;
            int i10 = c7177f.f28882t;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c7177f.f28882t = i10 - Integer.MIN_VALUE;
                C7177f c7177f2 = c7177f;
                Object obj = c7177f2.f28880r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c7177f2.f28882t;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    WorkerParameters workerParameters2 = constraintTrackingWorker2.f17473b;
                    String m7561c = workerParameters2.f25390b.m7561c("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
                    if (m7561c == null || m7561c.length() == 0) {
                        C4521v.m7575e().m7579c(AbstractC7182k.f28894a, "No worker to delegate to.");
                        return new C4516q();
                    }
                    Context context = constraintTrackingWorker2.f17472a;
                    C4757s m7851g = C4757s.m7851g(context);
                    C6516y mo10831v = m7851g.f18820c.mo10831v();
                    String uuid = workerParameters2.f25389a.toString();
                    AbstractC5444k.m9027g(uuid, "id.toString()");
                    C6510s m11448j = mo10831v.m11448j(uuid);
                    if (m11448j == null) {
                        return new C4516q();
                    }
                    C3636q c3636q = m7851g.f18827j;
                    AbstractC5444k.m9027g(c3636q, "workManagerImpl.trackers");
                    C5144k0 c5144k0 = new C5144k0(c3636q);
                    if (!c5144k0.m8403g(m11448j)) {
                        String str = AbstractC7182k.f28894a;
                        C4521v.m7575e().m7577a(str, "Constraints not met for delegate " + m7561c + ". Requesting retry.");
                        return new C4517r();
                    }
                    C4521v.m7575e().m7577a(AbstractC7182k.f28894a, "Constraints met for delegate ".concat(m7561c));
                    try {
                        C4491G c4491g = workerParameters2.f25395g;
                        AbstractC5444k.m9027g(context, "applicationContext");
                        AbstractC4520u m7547a = c4491g.m7547a(context, m7561c, workerParameters);
                        ExecutorC6943a executorC6943a = (ExecutorC6943a) workerParameters.f25394f.f26252d;
                        AbstractC5444k.m9027g(executorC6943a, "workerParameters.taskExecutor.mainThreadExecutor");
                        try {
                            AbstractC7719z m13235p = AbstractC7635F.m13235p(executorC6943a);
                            abstractC4520u = m7547a;
                            try {
                                C7178g c7178g = new C7178g(constraintTrackingWorker2, abstractC4520u, c5144k0, m11448j, null);
                                c7177f2.f28878p = constraintTrackingWorker2;
                                c7177f2.f28879q = abstractC4520u;
                                c7177f2.f28882t = 1;
                                obj = AbstractC7635F.m13216H(m13235p, c7178g, c7177f2);
                                if (obj == enumC2975a) {
                                    return enumC2975a;
                                }
                            } catch (CancellationException e3) {
                                e = e3;
                                if (constraintTrackingWorker2.f17474c.get() == -256 || (e instanceof C7172a)) {
                                    if (Build.VERSION.SDK_INT < 31) {
                                        i9 = -512;
                                    } else {
                                        AtomicInteger atomicInteger = constraintTrackingWorker2.f17474c;
                                        if (atomicInteger.get() != -256) {
                                            i9 = atomicInteger.get();
                                        } else {
                                            if (!(e instanceof C7172a)) {
                                                throw new IllegalStateException("Unreachable");
                                            }
                                            i9 = ((C7172a) e).f28860m;
                                        }
                                    }
                                    abstractC4520u.f17474c.compareAndSet(-256, i9);
                                }
                                if (e instanceof C7172a) {
                                    return new C4517r();
                                }
                                throw e;
                            }
                        } catch (CancellationException e8) {
                            e = e8;
                            abstractC4520u = m7547a;
                            if (constraintTrackingWorker2.f17474c.get() == -256) {
                            }
                            if (Build.VERSION.SDK_INT < 31) {
                            }
                            abstractC4520u.f17474c.compareAndSet(-256, i9);
                            if (e instanceof C7172a) {
                            }
                        }
                    } catch (Throwable unused) {
                        C4521v.m7575e().m7577a(AbstractC7182k.f28894a, "No worker to delegate to.");
                        m7851g.f18819b.getClass();
                        return new C4516q();
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4520u abstractC4520u2 = c7177f2.f28879q;
                    ConstraintTrackingWorker constraintTrackingWorker3 = c7177f2.f28878p;
                    try {
                        AbstractC4759u.m7881Y(obj);
                        abstractC4520u = abstractC4520u2;
                        constraintTrackingWorker2 = constraintTrackingWorker3;
                    } catch (CancellationException e9) {
                        e = e9;
                        abstractC4520u = abstractC4520u2;
                        constraintTrackingWorker2 = constraintTrackingWorker3;
                        if (constraintTrackingWorker2.f17474c.get() == -256) {
                        }
                        if (Build.VERSION.SDK_INT < 31) {
                        }
                        abstractC4520u.f17474c.compareAndSet(-256, i9);
                        if (e instanceof C7172a) {
                        }
                    }
                }
                return (AbstractC4519t) obj;
            }
        }
        c7177f = new C7177f(constraintTrackingWorker2, abstractC3097c);
        C7177f c7177f22 = c7177f;
        Object obj2 = c7177f22.f28880r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c7177f22.f28882t;
        if (i8 != 0) {
        }
        return (AbstractC4519t) obj2;
    }

    @Override // androidx.work.CoroutineWorker
    /* renamed from: d */
    public final Object mo10806d(InterfaceC2717d interfaceC2717d) {
        ExecutorService executorService = this.f17473b.f25392d;
        AbstractC5444k.m9027g(executorService, "backgroundExecutor");
        return AbstractC7635F.m13216H(AbstractC7635F.m13235p(executorService), new C7173b(this, null), interfaceC2717d);
    }
}
