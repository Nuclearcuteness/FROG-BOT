package p331l7;

import java.util.Arrays;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p195W6.AbstractC5444k;
import p313j7.EnumC8943a;

/* renamed from: l7.b */
/* loaded from: classes.dex */
public abstract class AbstractC10070b {

    /* renamed from: m */
    public AbstractC10072d[] f43191m;

    /* renamed from: n */
    public int f43192n;

    /* renamed from: o */
    public int f43193o;

    /* renamed from: p */
    public C10067F f43194p;

    /* renamed from: c */
    public final AbstractC10072d m16022c() {
        AbstractC10072d abstractC10072d;
        C10067F c10067f;
        synchronized (this) {
            try {
                AbstractC10072d[] abstractC10072dArr = this.f43191m;
                if (abstractC10072dArr == null) {
                    abstractC10072dArr = mo15732e();
                    this.f43191m = abstractC10072dArr;
                } else if (this.f43192n >= abstractC10072dArr.length) {
                    Object[] copyOf = Arrays.copyOf(abstractC10072dArr, abstractC10072dArr.length * 2);
                    AbstractC5444k.m9027g(copyOf, "copyOf(...)");
                    this.f43191m = (AbstractC10072d[]) copyOf;
                    abstractC10072dArr = (AbstractC10072d[]) copyOf;
                }
                int i8 = this.f43193o;
                do {
                    abstractC10072d = abstractC10072dArr[i8];
                    if (abstractC10072d == null) {
                        abstractC10072d = mo15731d();
                        abstractC10072dArr[i8] = abstractC10072d;
                    }
                    i8++;
                    if (i8 >= abstractC10072dArr.length) {
                        i8 = 0;
                    }
                } while (!abstractC10072d.mo15763a(this));
                this.f43193o = i8;
                this.f43192n++;
                c10067f = this.f43194p;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c10067f != null) {
            c10067f.m16021x(1);
        }
        return abstractC10072d;
    }

    /* renamed from: d */
    public abstract AbstractC10072d mo15731d();

    /* renamed from: e */
    public abstract AbstractC10072d[] mo15732e();

    /* renamed from: f */
    public final void m16023f(AbstractC10072d abstractC10072d) {
        C10067F c10067f;
        int i8;
        InterfaceC2717d[] mo15764b;
        synchronized (this) {
            try {
                int i9 = this.f43192n - 1;
                this.f43192n = i9;
                c10067f = this.f43194p;
                if (i9 == 0) {
                    this.f43193o = 0;
                }
                AbstractC5444k.m9026f(abstractC10072d, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                mo15764b = abstractC10072d.mo15764b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (InterfaceC2717d interfaceC2717d : mo15764b) {
            if (interfaceC2717d != null) {
                interfaceC2717d.mo623k(C0900B.f3255a);
            }
        }
        if (c10067f != null) {
            c10067f.m16021x(-1);
        }
    }

    /* renamed from: g */
    public final C10067F m16024g() {
        C10067F c10067f;
        synchronized (this) {
            c10067f = this.f43194p;
            if (c10067f == null) {
                int i8 = this.f43192n;
                c10067f = new C10067F(1, Integer.MAX_VALUE, EnumC8943a.f37469n);
                c10067f.m15741r(Integer.valueOf(i8));
                this.f43194p = c10067f;
            }
        }
        return c10067f;
    }
}
