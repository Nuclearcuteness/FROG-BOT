package com.anilili.data.reminder;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import java.util.List;
import java.util.concurrent.CancellationException;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p082J4.AbstractC1918l;
import p082J4.C1908b;
import p082J4.C1912f;
import p091K4.C2134K0;
import p093K6.InterfaceC2717d;
import p100L4.C2880c2;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p166T3.C4517r;
import p166T3.C4518s;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p437y4.C12221l1;
import p446z4.C12438e;

/* loaded from: classes.dex */
public final class AiringPollWorker extends CoroutineWorker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiringPollWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(workerParameters, "params");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    @Override // androidx.work.CoroutineWorker
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo10806d(InterfaceC2717d interfaceC2717d) {
        C1908b c1908b;
        EnumC2975a enumC2975a;
        int i8;
        List list;
        C1912f c1912f;
        Context context;
        int i9;
        List list2;
        try {
            if (interfaceC2717d instanceof C1908b) {
                c1908b = (C1908b) interfaceC2717d;
                int i10 = c1908b.f6887t;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c1908b.f6887t = i10 - Integer.MIN_VALUE;
                    Object obj = c1908b.f6885r;
                    enumC2975a = EnumC2975a.f10724m;
                    i8 = c1908b.f6887t;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        if (!((Boolean) ((C9528m0) C2880c2.f10329v.f40064m).getValue()).booleanValue()) {
                            return new C4518s();
                        }
                        C12438e c12438e = C12438e.f52436a;
                        if (C12438e.m19668c() == null) {
                            return new C4518s();
                        }
                        C12221l1 c12221l1 = AbstractC10102f.f43269a;
                        if (c12221l1 == null) {
                            AbstractC5444k.m9032l("repository");
                            throw null;
                        }
                        c1908b.f6887t = 1;
                        obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2134K0(c12221l1.f51588a, false, null), c1908b);
                        if (obj == enumC2975a) {
                            return enumC2975a;
                        }
                    } else {
                        if (i8 != 1) {
                            if (i8 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            i9 = c1908b.f6884q;
                            list2 = c1908b.f6883p;
                            AbstractC4759u.m7881Y(obj);
                            C3057n0.m5402f(C3057n0.f11008a, "airing_poll", "work.succeeded", AbstractC1125G.m2226e0(new C0911j("items", new Integer(list2.size())), new C0911j("unread", new Integer(i9))), 8);
                            return new C4518s();
                        }
                        AbstractC4759u.m7881Y(obj);
                    }
                    C0911j c0911j = (C0911j) obj;
                    list = (List) c0911j.f3268m;
                    int intValue = ((Number) c0911j.f3269n).intValue();
                    C9528m0 c9528m0 = AbstractC1918l.f6936a;
                    Integer valueOf = Integer.valueOf(intValue >= 0 ? 0 : intValue);
                    C9528m0 c9528m02 = AbstractC1918l.f6936a;
                    c9528m02.getClass();
                    c9528m02.m15773k(null, valueOf);
                    c1912f = C1912f.f6914a;
                    context = this.f17472a;
                    AbstractC5444k.m9027g(context, "getApplicationContext(...)");
                    c1908b.f6883p = list;
                    c1908b.f6884q = intValue;
                    c1908b.f6887t = 2;
                    if (c1912f.m3948f(context, list, c1908b) != enumC2975a) {
                        i9 = intValue;
                        list2 = list;
                        C3057n0.m5402f(C3057n0.f11008a, "airing_poll", "work.succeeded", AbstractC1125G.m2226e0(new C0911j("items", new Integer(list2.size())), new C0911j("unread", new Integer(i9))), 8);
                        return new C4518s();
                    }
                    return enumC2975a;
                }
            }
            if (i8 != 0) {
            }
            C0911j c0911j2 = (C0911j) obj;
            list = (List) c0911j2.f3268m;
            int intValue2 = ((Number) c0911j2.f3269n).intValue();
            C9528m0 c9528m03 = AbstractC1918l.f6936a;
            Integer valueOf2 = Integer.valueOf(intValue2 >= 0 ? 0 : intValue2);
            C9528m0 c9528m022 = AbstractC1918l.f6936a;
            c9528m022.getClass();
            c9528m022.m15773k(null, valueOf2);
            c1912f = C1912f.f6914a;
            context = this.f17472a;
            AbstractC5444k.m9027g(context, "getApplicationContext(...)");
            c1908b.f6883p = list;
            c1908b.f6884q = intValue2;
            c1908b.f6887t = 2;
            if (c1912f.m3948f(context, list, c1908b) != enumC2975a) {
            }
            return enumC2975a;
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception e8) {
            C3057n0.m5402f(C3057n0.f11008a, "airing_poll", "work.failed", AbstractC10303E.m16471y("error", e8.getClass().getSimpleName()), 8);
            return new C4517r();
        }
        c1908b = new C1908b(this, (AbstractC3097c) interfaceC2717d);
        Object obj2 = c1908b.f6885r;
        enumC2975a = EnumC2975a.f10724m;
        i8 = c1908b.f6887t;
    }
}
