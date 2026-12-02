package p436y3;

import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import p287h1.C7537k;
import p335m2.RunnableC10124e;
import p386s1.C10872b;

/* renamed from: y3.y */
/* loaded from: classes3.dex */
public final class C12113y {

    /* renamed from: a */
    public final AbstractC12102n f51106a;

    /* renamed from: b */
    public final int f51107b;

    /* renamed from: c */
    public final C12066A f51108c;

    /* renamed from: d */
    public final C12066A f51109d;

    /* renamed from: e */
    public final C12066A f51110e;

    /* renamed from: f */
    public final ArrayList f51111f;

    /* renamed from: g */
    public final WeakReference f51112g;

    /* renamed from: h */
    public C7537k f51113h = null;

    /* renamed from: i */
    public boolean f51114i = false;

    /* renamed from: j */
    public boolean f51115j = false;

    public C12113y(C12112x c12112x, C12066A c12066a, AbstractC12102n abstractC12102n, int i8, C12066A c12066a2, ArrayList arrayList) {
        this.f51112g = new WeakReference(c12112x);
        this.f51109d = c12066a;
        this.f51106a = abstractC12102n;
        this.f51107b = i8;
        this.f51108c = c12112x.f51099t;
        this.f51110e = c12066a2;
        this.f51111f = arrayList != null ? new ArrayList(arrayList) : null;
        c12112x.f51093n.postDelayed(new RunnableC10124e(19, this), 15000L);
    }

    /* renamed from: a */
    public final void m19352a() {
        if (this.f51114i || this.f51115j) {
            return;
        }
        this.f51115j = true;
        AbstractC12102n abstractC12102n = this.f51106a;
        if (abstractC12102n != null) {
            abstractC12102n.mo19269h(0);
            abstractC12102n.mo19265d();
        }
    }

    /* renamed from: b */
    public final void m19353b() {
        C7537k c7537k;
        C12068C.m19243b();
        if (this.f51114i || this.f51115j) {
            return;
        }
        WeakReference weakReference = this.f51112g;
        C12112x c12112x = (C12112x) weakReference.get();
        if (c12112x == null || c12112x.f51076C != this || ((c7537k = this.f51113h) != null && c7537k.isCancelled())) {
            m19352a();
            return;
        }
        this.f51114i = true;
        c12112x.f51076C = null;
        C12112x c12112x2 = (C12112x) weakReference.get();
        int i8 = this.f51107b;
        C12066A c12066a = this.f51108c;
        if (c12112x2 != null && c12112x2.f51099t == c12066a) {
            Message obtainMessage = c12112x2.f51093n.obtainMessage(263, c12066a);
            obtainMessage.arg1 = i8;
            obtainMessage.sendToTarget();
            AbstractC12102n abstractC12102n = c12112x2.f51100u;
            if (abstractC12102n != null) {
                abstractC12102n.mo19269h(i8);
                c12112x2.f51100u.mo19265d();
            }
            HashMap hashMap = c12112x2.f51103x;
            if (!hashMap.isEmpty()) {
                for (AbstractC12102n abstractC12102n2 : hashMap.values()) {
                    abstractC12102n2.mo19269h(i8);
                    abstractC12102n2.mo19265d();
                }
                hashMap.clear();
            }
            c12112x2.f51100u = null;
        }
        C12112x c12112x3 = (C12112x) weakReference.get();
        if (c12112x3 == null) {
            return;
        }
        C12066A c12066a2 = this.f51109d;
        c12112x3.f51099t = c12066a2;
        c12112x3.f51100u = this.f51106a;
        HandlerC12109u handlerC12109u = c12112x3.f51093n;
        C12066A c12066a3 = this.f51110e;
        if (c12066a3 == null) {
            Message obtainMessage2 = handlerC12109u.obtainMessage(262, new C10872b(c12066a, c12066a2));
            obtainMessage2.arg1 = i8;
            obtainMessage2.sendToTarget();
        } else {
            Message obtainMessage3 = handlerC12109u.obtainMessage(264, new C10872b(c12066a3, c12066a2));
            obtainMessage3.arg1 = i8;
            obtainMessage3.sendToTarget();
        }
        c12112x3.f51103x.clear();
        c12112x3.m19342g();
        c12112x3.m19348m();
        ArrayList arrayList = this.f51111f;
        if (arrayList != null) {
            c12112x3.f51099t.m19237n(arrayList);
        }
    }
}
