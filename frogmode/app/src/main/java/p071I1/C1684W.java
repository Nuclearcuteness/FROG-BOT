package p071I1;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.lifecycle.AbstractC6195S;
import androidx.lifecycle.C6198V;
import androidx.lifecycle.C6202Z;
import androidx.lifecycle.C6208c0;
import androidx.lifecycle.C6232y;
import androidx.lifecycle.EnumC6223p;
import androidx.lifecycle.InterfaceC6204a0;
import androidx.lifecycle.InterfaceC6210d0;
import androidx.lifecycle.InterfaceC6217j;
import java.util.LinkedHashMap;
import p009B0.C0287d;
import p055G2.RunnableC1218c;
import p073I3.C1760f;
import p073I3.InterfaceC1761g;
import p106M1.AbstractC2997b;
import p106M1.C2998c;

/* renamed from: I1.W */
/* loaded from: classes3.dex */
public final class C1684W implements InterfaceC6217j, InterfaceC1761g, InterfaceC6210d0 {

    /* renamed from: m */
    public final AbstractComponentCallbacksC1710u f5943m;

    /* renamed from: n */
    public final C6208c0 f5944n;

    /* renamed from: o */
    public final RunnableC1218c f5945o;

    /* renamed from: p */
    public InterfaceC6204a0 f5946p;

    /* renamed from: q */
    public C6232y f5947q = null;

    /* renamed from: r */
    public C0287d f5948r = null;

    public C1684W(AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u, C6208c0 c6208c0, RunnableC1218c runnableC1218c) {
        this.f5943m = abstractComponentCallbacksC1710u;
        this.f5944n = c6208c0;
        this.f5945o = runnableC1218c;
    }

    @Override // p073I3.InterfaceC1761g
    /* renamed from: b */
    public final C1760f mo3691b() {
        m3692c();
        return (C1760f) this.f5948r.f936c;
    }

    /* renamed from: c */
    public final void m3692c() {
        if (this.f5947q == null) {
            this.f5947q = new C6232y(this);
            C0287d c0287d = new C0287d(this);
            this.f5948r = c0287d;
            c0287d.m644e();
            this.f5945o.run();
        }
    }

    @Override // androidx.lifecycle.InterfaceC6217j
    /* renamed from: d */
    public final InterfaceC6204a0 mo3693d() {
        Application application;
        AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = this.f5943m;
        InterfaceC6204a0 mo3693d = abstractComponentCallbacksC1710u.mo3693d();
        if (!mo3693d.equals(abstractComponentCallbacksC1710u.f6070c0)) {
            this.f5946p = mo3693d;
            return mo3693d;
        }
        if (this.f5946p == null) {
            Context applicationContext = abstractComponentCallbacksC1710u.m3745B().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            this.f5946p = new C6198V(application, abstractComponentCallbacksC1710u, abstractComponentCallbacksC1710u.f6079r);
        }
        return this.f5946p;
    }

    @Override // androidx.lifecycle.InterfaceC6217j
    /* renamed from: e */
    public final C2998c mo3694e() {
        Application application;
        AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = this.f5943m;
        Context applicationContext = abstractComponentCallbacksC1710u.m3745B().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        C2998c c2998c = new C2998c(0);
        LinkedHashMap linkedHashMap = (LinkedHashMap) c2998c.f10826a;
        if (application != null) {
            linkedHashMap.put(C6202Z.f24853e, application);
        }
        linkedHashMap.put(AbstractC6195S.f24832a, abstractComponentCallbacksC1710u);
        linkedHashMap.put(AbstractC6195S.f24833b, this);
        Bundle bundle = abstractComponentCallbacksC1710u.f6079r;
        if (bundle != null) {
            linkedHashMap.put(AbstractC6195S.f24834c, bundle);
        }
        return c2998c;
    }

    /* renamed from: f */
    public final boolean m3695f() {
        return this.f5947q != null;
    }

    @Override // androidx.lifecycle.InterfaceC6210d0
    /* renamed from: g */
    public final C6208c0 mo3696g() {
        m3692c();
        return this.f5944n;
    }

    @Override // androidx.lifecycle.InterfaceC6230w
    /* renamed from: h */
    public final AbstractC2997b mo3697h() {
        m3692c();
        return this.f5947q;
    }

    /* renamed from: i */
    public final void m3698i() {
        this.f5947q.m10605m(EnumC6223p.f24878o);
    }
}
