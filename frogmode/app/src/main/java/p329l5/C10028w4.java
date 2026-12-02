package p329l5;

import android.content.Context;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p193W4.C5359i2;
import p193W4.C5411w;
import p293h7.AbstractC7635F;
import p313j7.InterfaceC8960r;

/* renamed from: l5.w4 */
/* loaded from: classes3.dex */
public final class C10028w4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f42998q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f42999r;

    /* renamed from: s */
    public final /* synthetic */ LinkedHashSet f43000s;

    /* renamed from: t */
    public final /* synthetic */ BigDecimal f43001t;

    /* renamed from: u */
    public final /* synthetic */ C5411w f43002u;

    /* renamed from: v */
    public final /* synthetic */ Context f43003v;

    /* renamed from: w */
    public final /* synthetic */ int f43004w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10028w4(InterfaceC5122Z interfaceC5122Z, LinkedHashSet linkedHashSet, BigDecimal bigDecimal, C5411w c5411w, Context context, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42999r = interfaceC5122Z;
        this.f43000s = linkedHashSet;
        this.f43001t = bigDecimal;
        this.f43002u = c5411w;
        this.f43003v = context;
        this.f43004w = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C10028w4 c10028w4 = (C10028w4) mo4m((InterfaceC2717d) obj2, (InterfaceC8960r) obj);
        C0900B c0900b = C0900B.f3255a;
        c10028w4.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C10028w4 c10028w4 = new C10028w4(this.f42999r, this.f43000s, this.f43001t, this.f43002u, this.f43003v, this.f43004w, interfaceC2717d);
        c10028w4.f42998q = obj;
        return c10028w4;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        InterfaceC8960r interfaceC8960r = (InterfaceC8960r) this.f42998q;
        List list = (List) this.f42999r.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (!this.f43000s.contains(((C5359i2) obj2).f21756b)) {
                arrayList.add(obj2);
            }
        }
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            AbstractC7635F.m13243x(interfaceC8960r, null, null, new C10019v4(interfaceC8960r, (C5359i2) arrayList.get(i8), this.f43001t, this.f43002u, this.f43003v, this.f43004w, null), 3);
        }
        return C0900B.f3255a;
    }
}
