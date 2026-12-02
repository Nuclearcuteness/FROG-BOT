package p320k5;

import java.io.IOException;
import java.util.Set;
import java.util.concurrent.CancellationException;
import p050F6.AbstractC1130L;
import p091K4.C2619t3;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p259d7.AbstractC6904o;
import p259d7.C6897h;
import p293h7.AbstractC7635F;

/* renamed from: k5.K5 */
/* loaded from: classes3.dex */
public abstract class AbstractC9090K5 {

    /* renamed from: a */
    public static final C9470z5 f38145a;

    /* renamed from: b */
    public static final Set f38146b;

    static {
        C9081J5 c9081j5 = C9081J5.f38085u;
        f38145a = new C9470z5();
        f38146b = AbstractC1130L.m2244W(EnumC9266d8.f39057r, EnumC9266d8.f39058s, EnumC9266d8.f39059t, EnumC9266d8.f39056q);
    }

    /* renamed from: a */
    public static final boolean m15224a(Throwable th) {
        C6897h c6897h = new C6897h(AbstractC6904o.m12205r0(AbstractC6904o.m12198A0(AbstractC6904o.m12207t0(th, new C9124O3(11)), 8), C9166T1.f38552o));
        while (c6897h.hasNext()) {
            int i8 = ((C9126O5) c6897h.next()).f38339m;
            if (521 <= i8 && i8 < 525) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0043 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0044 A[Catch: Exception -> 0x004c, CancellationException -> 0x0052, TryCatch #2 {CancellationException -> 0x0052, Exception -> 0x004c, blocks: (B:10:0x0023, B:14:0x0044, B:15:0x004b, B:20:0x0032), top: B:7:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m15225b(long j8, C2619t3 c2619t3, AbstractC3097c abstractC3097c) {
        C9009B5 c9009b5;
        Object obj;
        int i8;
        try {
            if (abstractC3097c instanceof C9009B5) {
                c9009b5 = (C9009B5) abstractC3097c;
                int i9 = c9009b5.f37716q;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c9009b5.f37716q = i9 - Integer.MIN_VALUE;
                    obj = c9009b5.f37715p;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i8 = c9009b5.f37716q;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        C9018C5 c9018c5 = new C9018C5(c2619t3, null);
                        c9009b5.f37716q = 1;
                        obj = AbstractC7635F.m13218J(j8, c9018c5, c9009b5);
                        if (obj == enumC2975a) {
                            return enumC2975a;
                        }
                    } else {
                        if (i8 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                    }
                    if (obj == null) {
                        return obj;
                    }
                    throw new IOException("Source timed out");
                }
            }
            if (i8 != 0) {
            }
            if (obj == null) {
            }
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception e8) {
            return AbstractC4759u.m7903z(e8);
        }
        c9009b5 = new C9009B5(abstractC3097c);
        obj = c9009b5.f37715p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9009b5.f37716q;
    }
}
