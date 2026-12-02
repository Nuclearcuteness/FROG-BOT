package android.support.v4.media.session;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Handler;
import android.os.RemoteCallbackList;
import android.support.v4.media.MediaMetadataCompat;
import p138Q1.C3646a;

/* renamed from: android.support.v4.media.session.u */
/* loaded from: classes3.dex */
public class C6057u {

    /* renamed from: a */
    public final MediaSession f24108a;

    /* renamed from: b */
    public final BinderC6056t f24109b;

    /* renamed from: c */
    public final MediaSessionCompat$Token f24110c;

    /* renamed from: d */
    public final Object f24111d = new Object();

    /* renamed from: e */
    public final RemoteCallbackList f24112e = new RemoteCallbackList();

    /* renamed from: f */
    public PlaybackStateCompat f24113f;

    /* renamed from: g */
    public MediaMetadataCompat f24114g;

    /* renamed from: h */
    public AbstractC6055s f24115h;

    /* renamed from: i */
    public C3646a f24116i;

    public C6057u(Context context) {
        MediaSession mo10056a = mo10056a(context);
        this.f24108a = mo10056a;
        BinderC6056t binderC6056t = new BinderC6056t(this);
        this.f24109b = binderC6056t;
        this.f24110c = new MediaSessionCompat$Token(mo10056a.getSessionToken(), binderC6056t);
        mo10056a.setFlags(3);
    }

    /* renamed from: a */
    public MediaSession mo10056a(Context context) {
        return new MediaSession(context, "CastMediaSession");
    }

    /* renamed from: b */
    public final AbstractC6055s m10057b() {
        AbstractC6055s abstractC6055s;
        synchronized (this.f24111d) {
            abstractC6055s = this.f24115h;
        }
        return abstractC6055s;
    }

    /* renamed from: c */
    public C3646a mo10058c() {
        C3646a c3646a;
        synchronized (this.f24111d) {
            c3646a = this.f24116i;
        }
        return c3646a;
    }

    /* renamed from: d */
    public final PlaybackStateCompat m10059d() {
        return this.f24113f;
    }

    /* renamed from: e */
    public final void m10060e(AbstractC6055s abstractC6055s, Handler handler) {
        synchronized (this.f24111d) {
            try {
                this.f24115h = abstractC6055s;
                this.f24108a.setCallback(abstractC6055s == null ? null : (C6054r) abstractC6055s.f24104e, handler);
                if (abstractC6055s != null) {
                    abstractC6055s.m10038P(this, handler);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: f */
    public void mo10061f(C3646a c3646a) {
        synchronized (this.f24111d) {
            this.f24116i = c3646a;
        }
    }
}
