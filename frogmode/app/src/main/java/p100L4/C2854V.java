package p100L4;

import android.content.SharedPreferences;
import p019C1.C0433c;
import p019C1.C0436f;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: L4.V */
/* loaded from: classes3.dex */
public final class C2854V extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f10017q;

    /* renamed from: r */
    public final /* synthetic */ SharedPreferences f10018r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2854V(SharedPreferences sharedPreferences, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f10018r = sharedPreferences;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C2854V c2854v = (C2854V) mo4m((InterfaceC2717d) obj2, (C0433c) obj);
        C0900B c0900b = C0900B.f3255a;
        c2854v.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2854V c2854v = new C2854V(this.f10018r, interfaceC2717d);
        c2854v.f10017q = obj;
        return c2854v;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C0433c c0433c = (C0433c) this.f10017q;
        C0436f c0436f = C2880c2.f10307q2;
        SharedPreferences sharedPreferences = this.f10018r;
        c0433c.m1035e(c0436f, Boolean.valueOf(sharedPreferences.getBoolean("autoplay", true)));
        c0433c.m1035e(C2880c2.f10337w2, Boolean.valueOf(sharedPreferences.getBoolean("auto_sync_anilist", true)));
        c0433c.m1035e(C2880c2.f10342x2, Boolean.valueOf(sharedPreferences.getBoolean("prefer_dub", false)));
        C0436f c0436f2 = C2880c2.f10347y2;
        Boolean bool = Boolean.TRUE;
        c0433c.m1035e(c0436f2, bool);
        c0433c.m1035e(C2880c2.f10352z2, bool);
        c0433c.m1035e(C2880c2.f10083A2, Boolean.FALSE);
        c0433c.m1035e(C2880c2.f10257h4, bool);
        return C0900B.f3255a;
    }
}
