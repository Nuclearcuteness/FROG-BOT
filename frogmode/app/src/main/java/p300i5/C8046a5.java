package p300i5;

import android.os.SystemClock;
import com.anilili.data.model.StreamItem;
import com.anilili.playback.PlaybackService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p019C1.C0431a;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.C1144m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p140Q3.AbstractC3656a;
import p172U1.C4662M;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p396t3.C11122w;

/* renamed from: i5.a5 */
/* loaded from: classes3.dex */
public final class C8046a5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5122Z f33840A;

    /* renamed from: q */
    public C11122w f33841q;

    /* renamed from: r */
    public C8213r2 f33842r;

    /* renamed from: s */
    public int f33843s;

    /* renamed from: t */
    public /* synthetic */ Object f33844t;

    /* renamed from: u */
    public final /* synthetic */ boolean f33845u;

    /* renamed from: v */
    public final /* synthetic */ boolean f33846v;

    /* renamed from: w */
    public final /* synthetic */ C5136g0 f33847w;

    /* renamed from: x */
    public final /* synthetic */ C5136g0 f33848x;

    /* renamed from: y */
    public final /* synthetic */ C5136g0 f33849y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f33850z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8046a5(boolean z8, boolean z9, C5136g0 c5136g0, C5136g0 c5136g02, C5136g0 c5136g03, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f33845u = z8;
        this.f33846v = z9;
        this.f33847w = c5136g0;
        this.f33848x = c5136g02;
        this.f33849y = c5136g03;
        this.f33850z = interfaceC5122Z;
        this.f33840A = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8046a5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        InterfaceC5122Z interfaceC5122Z = this.f33850z;
        InterfaceC5122Z interfaceC5122Z2 = this.f33840A;
        C8046a5 c8046a5 = new C8046a5(this.f33845u, this.f33846v, this.f33847w, this.f33848x, this.f33849y, interfaceC5122Z, interfaceC5122Z2, interfaceC2717d);
        c8046a5.f33844t = obj;
        return c8046a5;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x007d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x0070 -> B:5:0x0073). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C11122w c11122w;
        InterfaceC7631D interfaceC7631D;
        C8213r2 c8213r2;
        EnumC2975a enumC2975a;
        boolean z8;
        int i8 = 2;
        boolean z9 = false;
        boolean z10 = true;
        z10 = true;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        int i9 = this.f33843s;
        C0900B c0900b = C0900B.f3255a;
        C5136g0 c5136g0 = this.f33848x;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D2 = (InterfaceC7631D) this.f33844t;
            List list = AbstractC8276x5.f35673a;
            c11122w = (C11122w) this.f33847w.getValue();
            if (c11122w != null && this.f33845u && this.f33846v) {
                interfaceC7631D = interfaceC7631D2;
                c8213r2 = new C8213r2(0);
                if (AbstractC7635F.m13242w(interfaceC7631D)) {
                }
            }
            return c0900b;
        }
        if (i9 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c8213r2 = this.f33842r;
        c11122w = this.f33841q;
        interfaceC7631D = (InterfaceC7631D) this.f33844t;
        AbstractC4759u.m7881Y(obj);
        C4662M mo5676O0 = c11122w.mo5676O0();
        String str = mo5676O0 == null ? mo5676O0.f18120a : null;
        List list2 = AbstractC8276x5.f35673a;
        C5136g0 c5136g02 = this.f33849y;
        if (AbstractC5444k.m9023c(str, ((StreamItem) c5136g02.getValue()).getUrl())) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            boolean mo5673N = c11122w.mo5673N();
            boolean z11 = c11122w.mo5700b() == i8;
            boolean mo5653D = c11122w.mo5653D();
            if (!c8213r2.f35178c) {
                C1144m c1144m = (C1144m) c8213r2.f35179d;
                if (mo5653D) {
                    if (mo5673N) {
                        c8213r2.f35177b = z10;
                    }
                    boolean z12 = c8213r2.f35177b && z11 && !mo5673N;
                    if (z12) {
                        if (((C8203q2) c8213r2.f35180e) == null) {
                            C8203q2 c8203q2 = new C8203q2(elapsedRealtime, elapsedRealtime);
                            c1144m.addLast(c8203q2);
                            c8213r2.f35180e = c8203q2;
                        }
                        C8203q2 c8203q22 = (C8203q2) c8213r2.f35180e;
                        AbstractC5444k.m9025e(c8203q22);
                        c8203q22.f35117b = elapsedRealtime;
                    } else {
                        C8203q2 c8203q23 = (C8203q2) c8213r2.f35180e;
                        if (c8203q23 != null) {
                            c8203q23.f35117b = elapsedRealtime;
                        }
                        c8213r2.f35180e = null;
                    }
                    long j8 = elapsedRealtime - 30000;
                    while (true) {
                        C8203q2 c8203q24 = (C8203q2) c1144m.m2251l();
                        enumC2975a = enumC2975a2;
                        if (c8203q24 == null || c8203q24.f35117b > j8 || c8203q24 == ((C8203q2) c8213r2.f35180e)) {
                            break;
                        }
                        c1144m.removeFirst();
                        enumC2975a2 = enumC2975a;
                    }
                    ArrayList arrayList = new ArrayList();
                    Iterator it = c1144m.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        C8203q2 c8203q25 = (C8203q2) next;
                        C5136g0 c5136g03 = c5136g02;
                        long j9 = c8203q25.f35117b;
                        Iterator it2 = it;
                        if (j9 > j8) {
                            z8 = z12;
                            if (j9 > c8203q25.f35116a) {
                                arrayList.add(next);
                            }
                        } else {
                            z8 = z12;
                        }
                        c5136g02 = c5136g03;
                        z12 = z8;
                        it = it2;
                    }
                    boolean z13 = z12;
                    C5136g0 c5136g04 = c5136g02;
                    int size = arrayList.size();
                    long j10 = 0;
                    for (int i10 = 0; i10 < size; i10++) {
                        C8203q2 c8203q26 = (C8203q2) arrayList.get(i10);
                        j10 += c8203q26.f35117b - Math.max(c8203q26.f35116a, j8);
                        size = size;
                    }
                    if (z13 && arrayList.size() >= 2 && j10 >= 10000) {
                        c8213r2.f35178c = true;
                        c5136g0.setValue(Boolean.TRUE);
                        C0431a c0431a = PlaybackService.f26556M;
                        AbstractC4759u.m7865G();
                        long mo5670L0 = c11122w.mo5670L0();
                        if (mo5670L0 < 0) {
                            mo5670L0 = 0;
                        }
                        C3057n0.f11008a.m5415e("PlayerSurface repeated live buffering; requesting another feed host=".concat(AbstractC8276x5.m13824c0((StreamItem) c5136g04.getValue())));
                        InterfaceC5044e interfaceC5044e = (InterfaceC5044e) this.f33850z.getValue();
                        if (interfaceC5044e != null) {
                            interfaceC5044e.mo3i(((StreamItem) c5136g04.getValue()).getUrl(), new Long(mo5670L0));
                            return c0900b;
                        }
                        ((InterfaceC5045f) this.f33840A.getValue()).mo360e(AbstractC3656a.m6791P(EnumC3170a.f11380L, new Object[0], "Live feed repeatedly buffered; refresh its media URL.", null, AbstractC1125G.m2226e0(new C0911j("streamHost", AbstractC8276x5.m13824c0((StreamItem) c5136g04.getValue())), new C0911j("positionMs", new Long(mo5670L0))), 4), ((StreamItem) c5136g04.getValue()).getUrl(), new Long(mo5670L0));
                        return c0900b;
                    }
                    enumC2975a2 = enumC2975a;
                    i8 = 2;
                    z9 = false;
                    z10 = true;
                    if (AbstractC7635F.m13242w(interfaceC7631D)) {
                        List list3 = AbstractC8276x5.f35673a;
                        if (!((Boolean) c5136g0.getValue()).booleanValue()) {
                            this.f33844t = interfaceC7631D;
                            this.f33841q = c11122w;
                            this.f33842r = c8213r2;
                            this.f33843s = z10 ? 1 : 0;
                            if (AbstractC7635F.m13231l(500L, this) == enumC2975a2) {
                                return enumC2975a2;
                            }
                            C4662M mo5676O02 = c11122w.mo5676O0();
                            if (mo5676O02 == null) {
                            }
                            List list22 = AbstractC8276x5.f35673a;
                            C5136g0 c5136g022 = this.f33849y;
                            if (AbstractC5444k.m9023c(str, ((StreamItem) c5136g022.getValue()).getUrl())) {
                            }
                        }
                    }
                    return c0900b;
                }
                c1144m.clear();
                c8213r2.f35180e = null;
                c8213r2.f35177b = z9;
            }
        }
        enumC2975a = enumC2975a2;
        enumC2975a2 = enumC2975a;
        i8 = 2;
        z9 = false;
        z10 = true;
        if (AbstractC7635F.m13242w(interfaceC7631D)) {
        }
        return c0900b;
    }
}
