package p300i5;

import android.content.Context;
import com.anilili.data.model.SubtitleItem;
import java.util.ArrayList;
import java.util.List;
import p041E6.C0900B;
import p041E6.C0914m;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p125O4.C3324S2;
import p125O4.C3328T2;
import p125O4.C3364c0;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p349o.AbstractC10303E;
import p357o7.ExecutorC10362d;

/* renamed from: i5.B4 */
/* loaded from: classes3.dex */
public final class C7809B4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f31996q;

    /* renamed from: r */
    public /* synthetic */ Object f31997r;

    /* renamed from: s */
    public final /* synthetic */ Context f31998s;

    /* renamed from: t */
    public final /* synthetic */ SubtitleItem f31999t;

    /* renamed from: u */
    public final /* synthetic */ long f32000u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f32001v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7809B4(Context context, SubtitleItem subtitleItem, long j8, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f31998s = context;
        this.f31999t = subtitleItem;
        this.f32000u = j8;
        this.f32001v = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7809B4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7809B4 c7809b4 = new C7809B4(this.f31998s, this.f31999t, this.f32000u, this.f32001v, interfaceC2717d);
        c7809b4.f31997r = obj;
        return c7809b4;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        C8001V5 c8001v5;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f31996q;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                Context context = this.f31998s;
                SubtitleItem subtitleItem = this.f31999t;
                ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                C7799A4 c7799a4 = new C7799A4(context, subtitleItem, null);
                this.f31996q = 1;
                obj = AbstractC7635F.m13216H(executorC10362d, c7799a4, this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            m7903z = (List) obj;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a == null) {
            List list = (List) m7903z;
            long j8 = this.f32000u;
            Long l8 = new Long(j8);
            AbstractC5444k.m9028h(list, "cues");
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (!AbstractC7049p.m12354c1(((C3324S2) obj2).f11960b)) {
                    arrayList.add(obj2);
                }
            }
            List<C3324S2> m2324j1 = AbstractC1147p.m2324j1(AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(arrayList, new C3328T2(0, j8)), 5), new C3364c0(7));
            ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(m2324j1, 10));
            for (C3324S2 c3324s2 : m2324j1) {
                long j9 = c3324s2.f11959a;
                arrayList2.add(new C7992U5(j9, j8 - j9, c3324s2.f11960b));
            }
            c8001v5 = new C8001V5(null, l8, arrayList2, 6);
        } else {
            c8001v5 = new C8001V5(AbstractC3656a.m6791P(EnumC3170a.f11402W, new Object[0], null, m1988a, AbstractC10303E.m16471y("stage", "sync_cue_load"), 2).m5556e(null), null, null, 26);
        }
        List list2 = AbstractC8276x5.f35673a;
        this.f32001v.setValue(c8001v5);
        return C0900B.f3255a;
    }
}
