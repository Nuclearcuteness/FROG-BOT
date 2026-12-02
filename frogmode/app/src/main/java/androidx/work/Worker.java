package androidx.work;

import android.content.Context;
import java.util.concurrent.ExecutorService;
import p003A2.C0087p;
import p129P.AbstractC3489c;
import p166T3.AbstractC4520u;
import p166T3.C4498N;
import p166T3.C4518s;
import p195W6.AbstractC5444k;
import p287h1.C7537k;

/* loaded from: classes3.dex */
public abstract class Worker extends AbstractC4520u {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(workerParameters, "workerParams");
    }

    @Override // p166T3.AbstractC4520u
    /* renamed from: a */
    public final C7537k mo7572a() {
        ExecutorService executorService = this.f17473b.f25392d;
        AbstractC5444k.m9027g(executorService, "backgroundExecutor");
        return AbstractC3489c.m6443W(new C0087p(executorService, new C4498N(this, 0)));
    }

    @Override // p166T3.AbstractC4520u
    /* renamed from: c */
    public final C7537k mo7574c() {
        ExecutorService executorService = this.f17473b.f25392d;
        AbstractC5444k.m9027g(executorService, "backgroundExecutor");
        return AbstractC3489c.m6443W(new C0087p(executorService, new C4498N(this, 1)));
    }

    /* renamed from: d */
    public abstract C4518s mo10809d();
}
