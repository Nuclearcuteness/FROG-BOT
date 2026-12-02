package p403u3;

import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.RemoteCallbackList;
import android.support.v4.media.session.AbstractC6055s;
import java.util.ArrayList;
import p396t3.AbstractServiceC11034O0;

/* renamed from: u3.L */
/* loaded from: classes3.dex */
public class C11266L {

    /* renamed from: a */
    public final MediaSession f47904a;

    /* renamed from: b */
    public final BinderC11265K f47905b;

    /* renamed from: c */
    public final C11271Q f47906c;

    /* renamed from: e */
    public final Bundle f47908e;

    /* renamed from: g */
    public C11281a0 f47910g;

    /* renamed from: h */
    public ArrayList f47911h;

    /* renamed from: i */
    public C11263I f47912i;

    /* renamed from: j */
    public int f47913j;

    /* renamed from: k */
    public int f47914k;

    /* renamed from: l */
    public AbstractC6055s f47915l;

    /* renamed from: m */
    public C11274U f47916m;

    /* renamed from: d */
    public final Object f47907d = new Object();

    /* renamed from: f */
    public final RemoteCallbackList f47909f = new RemoteCallbackList();

    public C11266L(AbstractServiceC11034O0 abstractServiceC11034O0, String str, Bundle bundle) {
        MediaSession mo18487a = mo18487a(abstractServiceC11034O0, str, bundle);
        this.f47904a = mo18487a;
        BinderC11265K binderC11265K = new BinderC11265K(this);
        this.f47905b = binderC11265K;
        this.f47906c = new C11271Q(mo18487a.getSessionToken(), binderC11265K);
        this.f47908e = bundle;
        mo18487a.setFlags(3);
    }

    /* renamed from: a */
    public MediaSession mo18487a(AbstractServiceC11034O0 abstractServiceC11034O0, String str, Bundle bundle) {
        return new MediaSession(abstractServiceC11034O0, str);
    }

    /* renamed from: b */
    public final AbstractC6055s m18488b() {
        AbstractC6055s abstractC6055s;
        synchronized (this.f47907d) {
            abstractC6055s = this.f47915l;
        }
        return abstractC6055s;
    }

    /* renamed from: c */
    public C11274U mo18489c() {
        C11274U c11274u;
        synchronized (this.f47907d) {
            c11274u = this.f47916m;
        }
        return c11274u;
    }

    /* renamed from: d */
    public void mo18490d(C11274U c11274u) {
        synchronized (this.f47907d) {
            this.f47916m = c11274u;
        }
    }
}
