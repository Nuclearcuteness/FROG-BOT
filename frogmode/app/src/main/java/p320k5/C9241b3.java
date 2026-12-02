package p320k5;

import android.content.Context;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7056w;
import p293h7.InterfaceC7631D;

/* renamed from: k5.b3 */
/* loaded from: classes3.dex */
public final class C9241b3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f38957q;

    /* renamed from: r */
    public final /* synthetic */ C9137P7 f38958r;

    /* renamed from: s */
    public final /* synthetic */ Context f38959s;

    /* renamed from: t */
    public final /* synthetic */ Map f38960t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9241b3(C9137P7 c9137p7, Context context, Map map, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38958r = c9137p7;
        this.f38959s = context;
        this.f38960t = map;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9241b3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9241b3(this.f38958r, this.f38959s, this.f38960t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f38957q;
        Object obj2 = null;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C9137P7 c9137p7 = this.f38958r;
                if (!AbstractC7056w.m12391I0(c9137p7.f38384a.f38365p, "deezer:", false)) {
                    List list = (List) this.f38960t.get(new Integer(c9137p7.f38384a.f38350a));
                    if (list == null) {
                        list = C1157z.f3959m;
                    }
                    C9321j3 c9321j3 = (C9321j3) AbstractC1147p.m2302N0(c9137p7.f38385b, list);
                    String str = c9137p7.f38387d;
                    String str2 = c9137p7.f38386c;
                    if (c9321j3 != null) {
                        if (!AbstractC5444k.m9023c(c9321j3.f39270a, str2) || !AbstractC5444k.m9023c(c9321j3.f39271b, str)) {
                            c9321j3 = null;
                        }
                        if (c9321j3 != null) {
                            return c9321j3;
                        }
                    }
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        C9321j3 c9321j32 = (C9321j3) next;
                        if (AbstractC5444k.m9023c(c9321j32.f39270a, str2) && AbstractC5444k.m9023c(c9321j32.f39271b, str)) {
                            obj2 = next;
                            break;
                        }
                    }
                    return (C9321j3) obj2;
                }
                C9042F2 c9042f2 = C9042F2.f37831a;
                Context context = this.f38959s;
                this.f38957q = 1;
                obj = c9042f2.m15163q(context, c9137p7, this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            return (C9321j3) obj;
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception unused) {
            return null;
        }
    }
}
