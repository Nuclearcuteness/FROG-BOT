package p134P5;

import android.os.Bundle;
import com.google.android.gms.common.internal.AbstractC6568a;
import p101L5.C2959a;

/* renamed from: P5.p */
/* loaded from: classes3.dex */
public abstract class AbstractC3553p {

    /* renamed from: a */
    public Boolean f12905a;

    /* renamed from: b */
    public boolean f12906b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC6568a f12907c;

    /* renamed from: d */
    public final int f12908d;

    /* renamed from: e */
    public final Bundle f12909e;

    /* renamed from: f */
    public final /* synthetic */ AbstractC6568a f12910f;

    public AbstractC3553p(AbstractC6568a abstractC6568a, int i8, Bundle bundle) {
        this.f12910f = abstractC6568a;
        Boolean bool = Boolean.TRUE;
        this.f12907c = abstractC6568a;
        this.f12905a = bool;
        this.f12906b = false;
        this.f12908d = i8;
        this.f12909e = bundle;
    }

    /* renamed from: a */
    public abstract void mo6535a(C2959a c2959a);

    /* renamed from: b */
    public abstract boolean mo6536b();

    /* renamed from: c */
    public final void m6537c() {
        synchronized (this) {
            this.f12905a = null;
        }
    }

    /* renamed from: d */
    public final void m6538d() {
        m6537c();
        synchronized (this.f12907c.f26735x) {
            this.f12907c.f26735x.remove(this);
        }
    }
}
