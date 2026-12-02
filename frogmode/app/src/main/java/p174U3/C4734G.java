package p174U3;

import android.database.Cursor;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0907f;
import p047F3.C1079r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p166T3.AbstractC4519t;
import p166T3.C4508i;
import p166T3.C4517r;
import p166T3.C4518s;
import p166T3.C4521v;
import p166T3.EnumC4493I;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p247c4.C6494c;
import p247c4.C6510s;
import p247c4.C6516y;
import p293h7.AbstractC7635F;
import p293h7.C7698o0;
import p293h7.InterfaceC7631D;
import p442z0.AbstractC12295c;

/* renamed from: U3.G */
/* loaded from: classes.dex */
public final class C4734G extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f18730q;

    /* renamed from: r */
    public final /* synthetic */ C4737J f18731r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4734G(C4737J c4737j, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f18731r = c4737j;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4734G) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4734G(this.f18731r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        final AbstractC4731D c4728a;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f18730q;
        final C4737J c4737j = this.f18731r;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C7698o0 c7698o0 = c4737j.f18752m;
                C4733F c4733f = new C4733F(c4737j, null);
                this.f18730q = 1;
                obj = AbstractC7635F.m13216H(c7698o0, c4733f, this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            c4728a = (AbstractC4731D) obj;
        } catch (C4760v e3) {
            c4728a = new C4730C(e3.f18830m);
        } catch (CancellationException unused) {
            c4728a = new C4728A();
        } catch (Throwable th) {
            C4521v.m7575e().m7580d(AbstractC4738K.f18753a, "Unexpected error in WorkerWrapper", th);
            c4728a = new C4728A();
        }
        Object m10825o = c4737j.f18747h.m10825o(new Callable() { // from class: U3.E
            @Override // java.util.concurrent.Callable
            public final Object call() {
                AbstractC4731D abstractC4731D = AbstractC4731D.this;
                boolean z8 = abstractC4731D instanceof C4729B;
                EnumC4493I enumC4493I = EnumC4493I.f17389m;
                C4737J c4737j2 = c4737j;
                boolean z9 = true;
                String str = c4737j2.f18742c;
                C6516y c6516y = c4737j2.f18748i;
                boolean z10 = false;
                if (!z8) {
                    if (abstractC4731D instanceof C4728A) {
                        c4737j2.m7828d(((C4728A) abstractC4731D).f18723a);
                        return Boolean.valueOf(z10);
                    }
                    if (!(abstractC4731D instanceof C4730C)) {
                        throw new C0907f();
                    }
                    int i9 = ((C4730C) abstractC4731D).f18725a;
                    EnumC4493I m11447i = c6516y.m11447i(str);
                    if (m11447i == null || m11447i.m7548a()) {
                        String str2 = AbstractC4738K.f18753a;
                        C4521v.m7575e().m7577a(str2, "Status for " + str + " is " + m11447i + " ; not doing any work");
                        z9 = false;
                        z10 = z9;
                        return Boolean.valueOf(z10);
                    }
                    String str3 = AbstractC4738K.f18753a;
                    C4521v.m7575e().m7577a(str3, "Status for " + str + " is " + m11447i + "; not doing any work and rescheduling for later execution");
                    c6516y.m11454p(enumC4493I, str);
                    c6516y.m11455q(i9, str);
                    c6516y.m11450l(-1L, str);
                    z10 = z9;
                    return Boolean.valueOf(z10);
                }
                AbstractC4519t abstractC4519t = ((C4729B) abstractC4731D).f18724a;
                EnumC4493I m11447i2 = c6516y.m11447i(str);
                c4737j2.f18747h.mo10830u().m11372d(str);
                if (m11447i2 != null) {
                    if (m11447i2 == EnumC4493I.f17390n) {
                        boolean z11 = abstractC4519t instanceof C4518s;
                        C6510s c6510s = c4737j2.f18740a;
                        String str4 = c4737j2.f18751l;
                        if (z11) {
                            String str5 = AbstractC4738K.f18753a;
                            C4521v.m7575e().m7581f(str5, "Worker result SUCCESS for " + str4);
                            if (c6510s.m11395d()) {
                                c4737j2.m7827c();
                            } else {
                                c6516y.m11454p(EnumC4493I.f17391o, str);
                                C4508i c4508i = ((C4518s) abstractC4519t).f17471a;
                                AbstractC5444k.m9027g(c4508i, "success.outputData");
                                c6516y.m11453o(str, c4508i);
                                c4737j2.f18745f.getClass();
                                long currentTimeMillis = System.currentTimeMillis();
                                C6494c c6494c = c4737j2.f18749j;
                                ArrayList m11327q = c6494c.m11327q(str);
                                int size = m11327q.size();
                                int i10 = 0;
                                while (i10 < size) {
                                    Object obj2 = m11327q.get(i10);
                                    i10++;
                                    String str6 = (String) obj2;
                                    if (c6516y.m11447i(str6) == EnumC4493I.f17393q) {
                                        C1079r m2161c = C1079r.m2161c(1, "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)");
                                        m2161c.mo2166h(1, str6);
                                        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) c6494c.f26220m;
                                        workDatabase_Impl.m10812b();
                                        Cursor m19516K = AbstractC12295c.m19516K(workDatabase_Impl, m2161c, false);
                                        try {
                                            if (m19516K.moveToFirst() && m19516K.getInt(0) != 0) {
                                                C4521v.m7575e().m7581f(AbstractC4738K.f18753a, "Setting status to enqueued for ".concat(str6));
                                                c6516y.m11454p(enumC4493I, str6);
                                                c6516y.m11452n(currentTimeMillis, str6);
                                            }
                                        } finally {
                                            m19516K.close();
                                            m2161c.m2167i();
                                        }
                                    }
                                }
                            }
                        } else {
                            if (abstractC4519t instanceof C4517r) {
                                String str7 = AbstractC4738K.f18753a;
                                C4521v.m7575e().m7581f(str7, "Worker result RETRY for " + str4);
                                c4737j2.m7826b(-256);
                                z10 = z9;
                                return Boolean.valueOf(z10);
                            }
                            String str8 = AbstractC4738K.f18753a;
                            C4521v.m7575e().m7581f(str8, "Worker result FAILURE for " + str4);
                            if (c6510s.m11395d()) {
                                c4737j2.m7827c();
                            } else {
                                c4737j2.m7828d(abstractC4519t);
                            }
                        }
                    } else if (!m11447i2.m7548a()) {
                        c4737j2.m7826b(-512);
                        z10 = z9;
                        return Boolean.valueOf(z10);
                    }
                }
                z9 = false;
                z10 = z9;
                return Boolean.valueOf(z10);
            }
        });
        AbstractC5444k.m9027g(m10825o, "workDatabase.runInTransa…          }\n            )");
        return m10825o;
    }
}
