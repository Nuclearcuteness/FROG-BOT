package p212Y5;

import android.content.Context;
import java.util.concurrent.Callable;
import p055G2.RunnableC1218c;

/* renamed from: Y5.b */
/* loaded from: classes3.dex */
public final class CallableC5778b implements Callable {

    /* renamed from: a */
    public final /* synthetic */ int f22889a;

    /* renamed from: b */
    public final /* synthetic */ Object f22890b;

    public /* synthetic */ CallableC5778b(int i8, Object obj) {
        this.f22889a = i8;
        this.f22890b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f22889a) {
            case 0:
                return ((Context) this.f22890b).getSharedPreferences("google_sdk_flags", 0);
            default:
                ((RunnableC1218c) this.f22890b).run();
                return null;
        }
    }
}
