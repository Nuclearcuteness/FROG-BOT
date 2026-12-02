package p166T3;

import android.content.Context;
import androidx.work.WorkerParameters;
import java.util.concurrent.atomic.AtomicInteger;
import p287h1.C7537k;

/* renamed from: T3.u */
/* loaded from: classes.dex */
public abstract class AbstractC4520u {

    /* renamed from: a */
    public final Context f17472a;

    /* renamed from: b */
    public final WorkerParameters f17473b;

    /* renamed from: c */
    public final AtomicInteger f17474c = new AtomicInteger(-256);

    /* renamed from: d */
    public boolean f17475d;

    public AbstractC4520u(Context context, WorkerParameters workerParameters) {
        this.f17472a = context;
        this.f17473b = workerParameters;
    }

    /* renamed from: a */
    public abstract C7537k mo7572a();

    /* renamed from: b */
    public final int m7573b() {
        return this.f17473b.f25391c;
    }

    /* renamed from: c */
    public abstract C7537k mo7574c();
}
