package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import java.util.LinkedHashMap;
import p047F3.BinderC1074m;
import p047F3.RemoteCallbackListC1075n;
import p195W6.AbstractC5444k;

/* loaded from: classes3.dex */
public final class MultiInstanceInvalidationService extends Service {

    /* renamed from: m */
    public int f25381m;

    /* renamed from: n */
    public final LinkedHashMap f25382n = new LinkedHashMap();

    /* renamed from: o */
    public final RemoteCallbackListC1075n f25383o = new RemoteCallbackListC1075n(this);

    /* renamed from: p */
    public final BinderC1074m f25384p = new BinderC1074m(this);

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        AbstractC5444k.m9028h(intent, "intent");
        return this.f25384p;
    }
}
