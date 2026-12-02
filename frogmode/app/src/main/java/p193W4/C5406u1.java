package p193W4;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import p041E6.C0900B;
import p041E6.C0907f;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p241b7.C6433e;
import p241b7.C6434f;
import p281g4.C7484a;
import p293h7.AbstractC7635F;
import p380r4.C10785l;

/* renamed from: W4.u1 */
/* loaded from: classes3.dex */
public final class C5406u1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public ArrayList f21996q;

    /* renamed from: r */
    public int f21997r;

    /* renamed from: s */
    public /* synthetic */ int f21998s;

    /* renamed from: t */
    public final /* synthetic */ List f21999t;

    /* renamed from: u */
    public final /* synthetic */ Context f22000u;

    /* renamed from: v */
    public final /* synthetic */ int f22001v;

    /* renamed from: w */
    public final /* synthetic */ boolean f22002w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5406u1(List list, Context context, int i8, boolean z8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21999t = list;
        this.f22000u = context;
        this.f22001v = i8;
        this.f22002w = z8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((C5406u1) mo4m((InterfaceC2717d) obj2, Integer.valueOf(((Number) obj).intValue()))).mo5p(C0900B.f3255a);
        return EnumC2975a.f10724m;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5406u1 c5406u1 = new C5406u1(this.f21999t, this.f22000u, this.f22001v, this.f22002w, interfaceC2717d);
        c5406u1.f21998s = ((Number) obj).intValue();
        return c5406u1;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0093 A[LOOP:0: B:15:0x0091->B:16:0x0093, LOOP_END] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        int i8;
        ArrayList arrayList;
        int size;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f21997r;
        int i10 = 0;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            i8 = this.f21998s;
            this.f21998s = i8;
            this.f21997r = 1;
            if (AbstractC7635F.m13231l(180L, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i9 != 1) {
                if (i9 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                arrayList = this.f21996q;
                try {
                    AbstractC4759u.m7881Y(obj);
                    throw new C0907f();
                } catch (Throwable th) {
                    th = th;
                    size = arrayList.size();
                    while (i10 < size) {
                        Object obj2 = arrayList.get(i10);
                        i10++;
                        ((C10785l) obj2).m17340a();
                    }
                    throw th;
                }
            }
            i8 = this.f21998s;
            AbstractC4759u.m7881Y(obj);
        }
        List list = this.f21999t;
        C6434f c6434f = new C6434f(i8 + 1, Math.min(i8 + 2, AbstractC1148q.m2344g0(list)), 1);
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(c6434f, 10));
        C6433e it = c6434f.iterator();
        while (it.f25940o) {
            int mo2221a = it.mo2221a();
            Context context = this.f22000u;
            arrayList2.add(C7484a.m13007a(context).m13010b(AbstractC5343e2.m8826k(context, this.f22001v, this.f22002w, (String) list.get(mo2221a), 0)));
        }
        try {
            this.f21996q = arrayList2;
            this.f21997r = 2;
            AbstractC7635F.m13226g(this);
            EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
            return enumC2975a;
        } catch (Throwable th2) {
            th = th2;
            arrayList = arrayList2;
            size = arrayList.size();
            while (i10 < size) {
            }
            throw th;
        }
    }
}
