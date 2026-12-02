package p017C;

import android.os.Build;
import android.os.Trace;
import java.util.ArrayList;
import p041E6.C0900B;
import p044F0.AbstractC1006T;
import p116N3.AbstractC3169a;
import p166T3.AbstractC4520u;
import p166T3.C4500a;
import p174U3.C4737J;
import p174U3.C4760v;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5445l;
import p213Y6.AbstractC5779a;

/* renamed from: C.v */
/* loaded from: classes.dex */
public final class C0422v extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f1473n = 1;

    /* renamed from: o */
    public final /* synthetic */ boolean f1474o;

    /* renamed from: p */
    public final /* synthetic */ Object f1475p;

    /* renamed from: q */
    public final /* synthetic */ Object f1476q;

    /* renamed from: r */
    public final /* synthetic */ Object f1477r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0422v(AbstractC4520u abstractC4520u, boolean z8, String str, C4737J c4737j) {
        super(1);
        this.f1475p = abstractC4520u;
        this.f1474o = z8;
        this.f1476q = str;
        this.f1477r = c4737j;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        String str;
        C0900B c0900b = C0900B.f3255a;
        Object obj2 = this.f1477r;
        Object obj3 = this.f1476q;
        boolean z8 = this.f1474o;
        Object obj4 = this.f1475p;
        int i8 = 0;
        switch (this.f1473n) {
            case 0:
                AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
                ArrayList arrayList = (ArrayList) obj4;
                int size = arrayList.size();
                while (true) {
                    C0424x c0424x = (C0424x) obj3;
                    if (i8 >= size) {
                        if (c0424x != null) {
                            c0424x.m1009l(abstractC1006T, z8);
                        }
                        ((InterfaceC5122Z) obj2).getValue();
                        break;
                    } else {
                        C0424x c0424x2 = (C0424x) arrayList.get(i8);
                        if (c0424x2 != c0424x) {
                            c0424x2.m1009l(abstractC1006T, z8);
                        }
                        i8++;
                    }
                }
            default:
                Throwable th = (Throwable) obj;
                if (th instanceof C4760v) {
                    ((AbstractC4520u) obj4).f17474c.compareAndSet(-256, ((C4760v) th).f18830m);
                }
                if (z8 && (str = (String) obj3) != null) {
                    C4737J c4737j = (C4737J) obj2;
                    C4500a c4500a = c4737j.f18744e;
                    int hashCode = c4737j.f18740a.hashCode();
                    c4500a.f17430m.getClass();
                    if (Build.VERSION.SDK_INT < 29) {
                        String m9581Y = AbstractC5779a.m9581Y(str);
                        try {
                            if (AbstractC5779a.f22894d == null) {
                                AbstractC5779a.f22894d = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
                            }
                            AbstractC5779a.f22894d.invoke(null, Long.valueOf(AbstractC5779a.f22891a), m9581Y, Integer.valueOf(hashCode));
                            break;
                        } catch (Exception e3) {
                            AbstractC5779a.m9562C("asyncTraceEnd", e3);
                            break;
                        }
                    } else {
                        AbstractC3169a.m5548b(hashCode, AbstractC5779a.m9581Y(str));
                        break;
                    }
                }
                break;
        }
        return c0900b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0422v(ArrayList arrayList, C0424x c0424x, boolean z8, InterfaceC5122Z interfaceC5122Z) {
        super(1);
        this.f1475p = arrayList;
        this.f1476q = c0424x;
        this.f1474o = z8;
        this.f1477r = interfaceC5122Z;
    }
}
