package p028D1;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p041E6.C0913l;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p180V0.AbstractC4846A;
import p180V0.C4876y;
import p181V1.AbstractC4881d;
import p213Y6.AbstractC5779a;

/* renamed from: D1.o */
/* loaded from: classes.dex */
public final class C0543o implements InterfaceC0538j {

    /* renamed from: a */
    public final Context f1913a;

    public C0543o(Context context, int i8) {
        switch (i8) {
            case 1:
                this.f1913a = context.getApplicationContext();
                break;
            default:
                this.f1913a = context.getApplicationContext();
                break;
        }
    }

    @Override // p028D1.InterfaceC0538j
    /* renamed from: a */
    public void mo1334a(AbstractC5779a abstractC5779a) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC0529a("EmojiCompatInitializer"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new RunnableC0541m(this, abstractC5779a, threadPoolExecutor, 0));
    }

    /* renamed from: b */
    public Typeface m1355b(C4876y c4876y) {
        Object m7903z;
        Typeface typeface;
        if (!(c4876y instanceof C4876y)) {
            return null;
        }
        c4876y.getClass();
        boolean m8113s = AbstractC4881d.m8113s(0, 0);
        Context context = this.f1913a;
        if (m8113s) {
            typeface = AbstractC3656a.m6804k(c4876y, context);
        } else {
            if (!AbstractC4881d.m8113s(0, 1)) {
                if (AbstractC4881d.m8113s(0, 2)) {
                    throw new UnsupportedOperationException("Unsupported Async font load path");
                }
                throw new IllegalArgumentException("Unknown loading type " + ((Object) AbstractC4881d.m8098c0(0)));
            }
            try {
                m7903z = AbstractC3656a.m6804k(c4876y, context);
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            typeface = (Typeface) (m7903z instanceof C0913l ? null : m7903z);
        }
        return Build.VERSION.SDK_INT >= 26 ? AbstractC4846A.m8025a(typeface, c4876y.m8035a(), context) : typeface;
    }
}
