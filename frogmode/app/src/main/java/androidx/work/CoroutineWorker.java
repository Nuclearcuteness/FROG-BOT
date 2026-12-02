package androidx.work;

import android.content.Context;
import com.google.android.gms.internal.cast.AbstractC6773z;
import java.util.UUID;
import p041E6.C0900B;
import p047F3.ExecutorC1083v;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2721h;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p129P.AbstractC3489c;
import p159S4.C4066D1;
import p166T3.AbstractC4520u;
import p166T3.C4504e;
import p166T3.C4505f;
import p166T3.C4506g;
import p166T3.C4511l;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p256d4.C6850q;
import p287h1.C7537k;
import p293h7.AbstractC7635F;
import p293h7.C7698o0;

/* loaded from: classes.dex */
public abstract class CoroutineWorker extends AbstractC4520u {

    /* renamed from: e */
    public final WorkerParameters f25386e;

    /* renamed from: f */
    public final C4504e f25387f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        AbstractC5444k.m9028h(context, "appContext");
        AbstractC5444k.m9028h(workerParameters, "params");
        this.f25386e = workerParameters;
        this.f25387f = C4504e.f17445o;
    }

    @Override // p166T3.AbstractC4520u
    /* renamed from: a */
    public final C7537k mo7572a() {
        C7698o0 m13222c = AbstractC7635F.m13222c();
        C4504e c4504e = this.f25387f;
        c4504e.getClass();
        return AbstractC3489c.m6456e0(AbstractC4759u.m7874R(c4504e, m13222c), new C4505f(this, null));
    }

    @Override // p166T3.AbstractC4520u
    /* renamed from: c */
    public final C7537k mo7574c() {
        C4504e c4504e = C4504e.f17445o;
        InterfaceC2721h interfaceC2721h = this.f25387f;
        if (AbstractC5444k.m9023c(interfaceC2721h, c4504e)) {
            interfaceC2721h = this.f25386e.f25393e;
        }
        AbstractC5444k.m9027g(interfaceC2721h, "if (coroutineContext != …rkerContext\n            }");
        return AbstractC3489c.m6456e0(AbstractC4759u.m7874R(interfaceC2721h, AbstractC7635F.m13222c()), new C4506g(this, null));
    }

    /* renamed from: d */
    public abstract Object mo10806d(InterfaceC2717d interfaceC2717d);

    /* renamed from: e */
    public Object mo10807e() {
        throw new IllegalStateException("Not implemented");
    }

    /* renamed from: f */
    public final Object m10808f(C4511l c4511l, AbstractC3097c abstractC3097c) {
        WorkerParameters workerParameters = this.f17473b;
        C6850q c6850q = workerParameters.f25397i;
        Context context = this.f17472a;
        UUID uuid = workerParameters.f25389a;
        Object m12088i = AbstractC6773z.m12088i(AbstractC3489c.m6436P((ExecutorC1083v) c6850q.f27399a.f26249a, "setForegroundAsync", new C4066D1(c6850q, uuid, c4511l, context, 7)), abstractC3097c);
        return m12088i == EnumC2975a.f10724m ? m12088i : C0900B.f3255a;
    }
}
