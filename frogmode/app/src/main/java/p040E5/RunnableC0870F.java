package p040E5;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.view.View;
import androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import com.google.android.gms.cast.CastDevice;
import java.util.HashMap;
import p058G5.C1305h;
import p083J5.C1950v;
import p166T3.C4521v;
import p256d4.AbstractC6843j;
import p303j.C8862f;
import p339m6.RunnableC10201z;
import p369q1.C10681f;
import p369q1.CallableC10680e;

/* renamed from: E5.F */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC0870F implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f3072m;

    /* renamed from: n */
    public Object f3073n;

    /* renamed from: o */
    public Object f3074o;

    /* renamed from: p */
    public Object f3075p;

    /* renamed from: a */
    private final void m1937a() {
        InterfaceC0878f interfaceC0878f;
        synchronized (((C1950v) this.f3075p).f7034O) {
            interfaceC0878f = (InterfaceC0878f) ((C1950v) this.f3075p).f7034O.get((String) this.f3073n);
        }
        if (interfaceC0878f != null) {
            ((C1305h) interfaceC0878f).m2767n((String) this.f3074o);
        } else {
            C1950v.f7028e0.m3977b("Discarded message for unknown namespace '%s'", (String) this.f3073n);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        InterfaceC0878f interfaceC0878f;
        switch (this.f3072m) {
            case 0:
                BinderC0871G binderC0871G = (BinderC0871G) this.f3075p;
                HashMap hashMap = binderC0871G.f3076f.f3080B;
                String str = (String) this.f3073n;
                synchronized (hashMap) {
                    interfaceC0878f = (InterfaceC0878f) binderC0871G.f3076f.f3080B.get(str);
                }
                if (interfaceC0878f == null) {
                    C0872H.f3077F.m3977b("Discarded message for unknown namespace '%s'", str);
                    return;
                }
                String str2 = (String) this.f3074o;
                CastDevice castDevice = binderC0871G.f3076f.f3100z;
                ((C1305h) interfaceC0878f).m2767n(str2);
                return;
            case 1:
                m1937a();
                return;
            case 2:
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) this.f3074o;
                Context context = (Context) this.f3073n;
                Intent intent = (Intent) this.f3075p;
                try {
                    boolean booleanExtra = intent.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
                    boolean booleanExtra2 = intent.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
                    boolean booleanExtra3 = intent.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
                    boolean booleanExtra4 = intent.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
                    C4521v.m7575e().m7577a(ConstraintProxyUpdateReceiver.f25418a, "Updating proxies: (BatteryNotLowProxy (" + booleanExtra + "), BatteryChargingProxy (" + booleanExtra2 + "), StorageNotLowProxy (" + booleanExtra3 + "), NetworkStateProxy (" + booleanExtra4 + "), ");
                    AbstractC6843j.m12164a(context, ConstraintProxy$BatteryNotLowProxy.class, booleanExtra);
                    AbstractC6843j.m12164a(context, ConstraintProxy$BatteryChargingProxy.class, booleanExtra2);
                    AbstractC6843j.m12164a(context, ConstraintProxy$StorageNotLowProxy.class, booleanExtra3);
                    AbstractC6843j.m12164a(context, ConstraintProxy$NetworkStateProxy.class, booleanExtra4);
                    return;
                } finally {
                    pendingResult.finish();
                }
            case 3:
                C8862f.m14697b(((C8862f) this.f3074o).f37045e, (View) this.f3075p, (View) this.f3073n);
                return;
            default:
                try {
                    obj = ((CallableC10680e) this.f3075p).call();
                } catch (Exception unused) {
                    obj = null;
                }
                ((Handler) this.f3074o).post(new RunnableC10201z((C10681f) this.f3073n, 19, obj));
                return;
        }
    }

    public /* synthetic */ RunnableC0870F(Object obj, Object obj2, Object obj3, int i8) {
        this.f3072m = i8;
        this.f3075p = obj;
        this.f3073n = obj2;
        this.f3074o = obj3;
    }

    public RunnableC0870F(C8862f c8862f, View view, View view2) {
        this.f3072m = 3;
        this.f3074o = c8862f;
        this.f3075p = view;
        this.f3073n = view2;
    }
}
