package p329l5;

import android.content.Context;
import com.google.android.gms.internal.cast.AbstractC6569A;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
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
import p281g4.C7494k;
import p293h7.AbstractC7635F;
import p380r4.C10781h;
import p380r4.C10785l;

/* renamed from: l5.w5 */
/* loaded from: classes3.dex */
public final class C10029w5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public ArrayList f43005q;

    /* renamed from: r */
    public int f43006r;

    /* renamed from: s */
    public /* synthetic */ int f43007s;

    /* renamed from: t */
    public final /* synthetic */ List f43008t;

    /* renamed from: u */
    public final /* synthetic */ Context f43009u;

    /* renamed from: v */
    public final /* synthetic */ Object f43010v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10029w5(List list, Context context, Map map, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f43008t = list;
        this.f43009u = context;
        this.f43010v = map;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((C10029w5) mo4m((InterfaceC2717d) obj2, Integer.valueOf(((Number) obj).intValue()))).mo5p(C0900B.f3255a);
        return EnumC2975a.f10724m;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.Map] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C10029w5 c10029w5 = new C10029w5(this.f43008t, this.f43009u, this.f43010v, interfaceC2717d);
        c10029w5.f43007s = ((Number) obj).intValue();
        return c10029w5;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0093 A[LOOP:0: B:15:0x0091->B:16:0x0093, LOOP_END] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, java.util.Map] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        int i8;
        ArrayList arrayList;
        C10781h m11638Q;
        int size;
        int i9;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i10 = this.f43006r;
        if (i10 == 0) {
            AbstractC4759u.m7881Y(obj);
            i8 = this.f43007s;
            this.f43007s = i8;
            this.f43006r = 1;
            if (AbstractC7635F.m13231l(180L, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                arrayList = this.f43005q;
                try {
                    AbstractC4759u.m7881Y(obj);
                    throw new C0907f();
                } catch (Throwable th) {
                    th = th;
                    size = arrayList.size();
                    i9 = 0;
                    while (i9 < size) {
                    }
                    throw th;
                }
            }
            i8 = this.f43007s;
            AbstractC4759u.m7881Y(obj);
        }
        List list = this.f43008t;
        C6434f c6434f = new C6434f(i8 + 1, Math.min(i8 + 2, AbstractC1148q.m2344g0(list)), 1);
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(c6434f, 10));
        C6433e it = c6434f.iterator();
        while (it.f25940o) {
            int mo2221a = it.mo2221a();
            Context context = this.f43009u;
            C7494k m13007a = C7484a.m13007a(context);
            m11638Q = AbstractC6569A.m11638Q(context, (String) list.get(mo2221a), this.f43010v, (r4 & 8) != 0 ? 0 : 1, false);
            arrayList2.add(m13007a.m13010b(m11638Q));
        }
        try {
            this.f43005q = arrayList2;
            this.f43006r = 2;
            AbstractC7635F.m13226g(this);
            EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
            return enumC2975a;
        } catch (Throwable th2) {
            th = th2;
            arrayList = arrayList2;
            size = arrayList.size();
            i9 = 0;
            while (i9 < size) {
                Object obj2 = arrayList.get(i9);
                i9++;
                ((C10785l) obj2).m17340a();
            }
            throw th;
        }
    }
}
