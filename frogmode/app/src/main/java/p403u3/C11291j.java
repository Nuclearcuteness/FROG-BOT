package p403u3;

import android.content.ComponentName;
import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.os.Messenger;
import android.os.Process;
import p317k2.C8991t;
import p335m2.C10127h;
import p384s.C10825e;
import p396t3.HandlerC11129y0;

/* renamed from: u3.j */
/* loaded from: classes3.dex */
public class C11291j {

    /* renamed from: a */
    public final Context f47970a;

    /* renamed from: b */
    public final MediaBrowser f47971b;

    /* renamed from: c */
    public final Bundle f47972c;

    /* renamed from: d */
    public final HandlerC11129y0 f47973d = new HandlerC11129y0(this);

    /* renamed from: e */
    public final C10825e f47974e = new C10825e(0);

    /* renamed from: f */
    public C8991t f47975f;

    /* renamed from: g */
    public Messenger f47976g;

    /* renamed from: h */
    public C11271Q f47977h;

    public C11291j(Context context, ComponentName componentName, C10127h c10127h, Bundle bundle) {
        this.f47970a = context;
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        this.f47972c = bundle2;
        bundle2.putInt("extra_client_version", 1);
        bundle2.putInt("extra_calling_pid", Process.myPid());
        c10127h.f43375o = this;
        C11290i c11290i = (C11290i) c10127h.f43374n;
        c11290i.getClass();
        this.f47971b = new MediaBrowser(context, componentName, c11290i, bundle2);
    }
}
