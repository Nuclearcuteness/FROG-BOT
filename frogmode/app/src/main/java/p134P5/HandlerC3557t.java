package p134P5;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.AbstractC6568a;
import p101L5.C2959a;
import p110M5.InterfaceC3088g;
import p220Z5.HandlerC5847e;
import p349o.AbstractC10303E;

/* renamed from: P5.t */
/* loaded from: classes3.dex */
public final class HandlerC3557t extends HandlerC5847e {

    /* renamed from: a */
    public final /* synthetic */ AbstractC6568a f12915a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC3557t(AbstractC6568a abstractC6568a, Looper looper) {
        super(looper, 1);
        this.f12915a = abstractC6568a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        if (r0 == 5) goto L18;
     */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void handleMessage(Message message) {
        Boolean bool;
        if (this.f12915a.f26722I.get() != message.arg1) {
            int i8 = message.what;
            if (i8 == 2 || i8 == 1 || i8 == 7) {
                AbstractC3553p abstractC3553p = (AbstractC3553p) message.obj;
                abstractC3553p.getClass();
                abstractC3553p.m6538d();
                return;
            }
            return;
        }
        int i9 = message.what;
        if (i9 != 1 && i9 != 7) {
            if (i9 == 4) {
                this.f12915a.getClass();
            }
        }
        if (!this.f12915a.mo5459A()) {
            AbstractC3553p abstractC3553p2 = (AbstractC3553p) message.obj;
            abstractC3553p2.getClass();
            abstractC3553p2.m6538d();
            return;
        }
        int i10 = message.what;
        if (i10 == 4) {
            AbstractC6568a abstractC6568a = this.f12915a;
            abstractC6568a.f26719F = new C2959a(message.arg2);
            if (!abstractC6568a.f26720G && !TextUtils.isEmpty(abstractC6568a.mo4019f()) && !TextUtils.isEmpty(null)) {
                try {
                    Class.forName(abstractC6568a.mo4019f());
                    AbstractC6568a abstractC6568a2 = this.f12915a;
                    if (!abstractC6568a2.f26720G) {
                        abstractC6568a2.m11622n(3, null);
                        return;
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
            AbstractC6568a abstractC6568a3 = this.f12915a;
            C2959a c2959a = abstractC6568a3.f26719F;
            if (c2959a == null) {
                c2959a = new C2959a(8);
            }
            abstractC6568a3.f26733v.mo5600a(c2959a);
            this.f12915a.mo4026i(c2959a);
            return;
        }
        if (i10 == 5) {
            AbstractC6568a abstractC6568a4 = this.f12915a;
            C2959a c2959a2 = abstractC6568a4.f26719F;
            if (c2959a2 == null) {
                c2959a2 = new C2959a(8);
            }
            abstractC6568a4.f26733v.mo5600a(c2959a2);
            this.f12915a.mo4026i(c2959a2);
            return;
        }
        if (i10 == 3) {
            Object obj = message.obj;
            C2959a c2959a3 = new C2959a(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null);
            this.f12915a.f26733v.mo5600a(c2959a3);
            this.f12915a.mo4026i(c2959a3);
            return;
        }
        if (i10 == 6) {
            this.f12915a.m11622n(5, null);
            C3545h c3545h = this.f12915a.f26714A;
            if (c3545h != null) {
                ((InterfaceC3088g) c3545h.f12882a).mo5473W(message.arg2);
            }
            this.f12915a.getClass();
            System.currentTimeMillis();
            AbstractC6568a.m11620m(this.f12915a, 5, 1, null);
            return;
        }
        if (i10 == 2 && !this.f12915a.mo5466v()) {
            AbstractC3553p abstractC3553p3 = (AbstractC3553p) message.obj;
            abstractC3553p3.getClass();
            abstractC3553p3.m6538d();
            return;
        }
        int i11 = message.what;
        if (i11 != 2 && i11 != 1 && i11 != 7) {
            Log.wtf("GmsClient", AbstractC10303E.m16467u(i11, "Don't know how to handle message: "), new Exception());
            return;
        }
        AbstractC3553p abstractC3553p4 = (AbstractC3553p) message.obj;
        synchronized (abstractC3553p4) {
            try {
                bool = abstractC3553p4.f12905a;
                if (abstractC3553p4.f12906b) {
                    Log.w("GmsClient", "Callback proxy " + abstractC3553p4.toString() + " being reused. This is not safe.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bool != null) {
            AbstractC6568a abstractC6568a5 = abstractC3553p4.f12910f;
            int i12 = abstractC3553p4.f12908d;
            if (i12 != 0) {
                abstractC6568a5.m11622n(1, null);
                Bundle bundle = abstractC3553p4.f12909e;
                abstractC3553p4.mo6535a(new C2959a(i12, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null));
            } else if (!abstractC3553p4.mo6536b()) {
                abstractC6568a5.m11622n(1, null);
                abstractC3553p4.mo6535a(new C2959a(8, null));
            }
        }
        synchronized (abstractC3553p4) {
            abstractC3553p4.f12906b = true;
        }
        abstractC3553p4.m6538d();
    }
}
