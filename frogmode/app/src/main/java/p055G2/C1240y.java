package p055G2;

import android.util.Base64;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import p037E2.C0723e;
import p279g2.C7444k;
import p288h2.C7549j;
import p292h6.InterfaceC7622h;
import p339m6.C10169I;
import p339m6.InterfaceExecutorServiceC10168H;
import p339m6.ScheduledExecutorServiceC10172L;

/* renamed from: G2.y */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1240y implements InterfaceC7622h {

    /* renamed from: m */
    public final /* synthetic */ int f4301m;

    @Override // p292h6.InterfaceC7622h
    public final Object get() {
        switch (this.f4301m) {
            case 0:
                InterfaceC7622h interfaceC7622h = C1241z.f4302a;
                return DefaultVideoFrameProcessor$Factory$Builder.class;
            case 1:
                ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
                if (newSingleThreadExecutor instanceof InterfaceExecutorServiceC10168H) {
                    return (InterfaceExecutorServiceC10168H) newSingleThreadExecutor;
                }
                return newSingleThreadExecutor instanceof ScheduledExecutorService ? new ScheduledExecutorServiceC10172L((ScheduledExecutorService) newSingleThreadExecutor) : new C10169I(newSingleThreadExecutor);
            case 2:
                return new C7444k(new C0723e(), 50000, 50000, 1000, 2000, -1);
            case 3:
                byte[] bArr = new byte[12];
                C7549j.f31069i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            default:
                throw new IllegalStateException();
        }
    }
}
