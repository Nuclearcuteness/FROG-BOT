package com.frogmode.skeleton;

import android.R;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import p070I0.AbstractC1573U;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p166T3.C4511l;
import p174U3.AbstractC4759u;
import p181V1.AbstractC4878a;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p307j1.C8899k;
import p320k5.C9046F6;
import p320k5.C9073I6;
import p357o7.ExecutorC10362d;

/* loaded from: classes3.dex */
public final class OfflineMediaWorker extends CoroutineWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfflineMediaWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(workerParameters, "params");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // androidx.work.CoroutineWorker
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo10806d(InterfaceC2717d interfaceC2717d) {
        C9046F6 c9046f6;
        int i8;
        if (interfaceC2717d instanceof C9046F6) {
            c9046f6 = (C9046F6) interfaceC2717d;
            int i9 = c9046f6.f37877r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9046f6.f37877r = i9 - Integer.MIN_VALUE;
                Object obj = c9046f6.f37875p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9046f6.f37877r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                    C9073I6 c9073i6 = new C9073I6(this, null);
                    c9046f6.f37877r = 1;
                    obj = AbstractC7635F.m13216H(executorC10362d, c9073i6, c9046f6);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                AbstractC5444k.m9027g(obj, "withContext(...)");
                return obj;
            }
        }
        c9046f6 = new C9046F6(this, (AbstractC3097c) interfaceC2717d);
        Object obj2 = c9046f6.f37875p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9046f6.f37877r;
        if (i8 != 0) {
        }
        AbstractC5444k.m9027g(obj2, "withContext(...)");
        return obj2;
    }

    @Override // androidx.work.CoroutineWorker
    /* renamed from: e */
    public final Object mo10807e() {
        int i8 = Build.VERSION.SDK_INT;
        Context context = this.f17472a;
        if (i8 >= 26) {
            Object systemService = context.getSystemService("notification");
            AbstractC5444k.m9026f(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            AbstractC1573U.m3464l();
            ((NotificationManager) systemService).createNotificationChannel(AbstractC4878a.m8037A());
        }
        C8899k c8899k = new C8899k(context, "frog-offline-media");
        c8899k.f37235z.icon = R.drawable.stat_sys_download;
        c8899k.f37214e = C8899k.m14789c("Saving to FrogMode Downloads");
        c8899k.m14797i(2, true);
        c8899k.m14797i(8, true);
        c8899k.f37223n = 0;
        c8899k.f37224o = 0;
        c8899k.f37225p = true;
        Notification m14791b = c8899k.m14791b();
        AbstractC5444k.m9027g(m14791b, "build(...)");
        WorkerParameters workerParameters = this.f17473b;
        return i8 >= 29 ? new C4511l(workerParameters.f25389a.hashCode(), m14791b, 1) : new C4511l(workerParameters.f25389a.hashCode(), m14791b, 0);
    }
}
