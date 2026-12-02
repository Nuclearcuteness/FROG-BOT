package p066H4;

import android.content.Context;
import android.content.SharedPreferences;
import p039E4.AbstractC0836g0;
import p041E6.C0900B;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p174U3.C4757s;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p287h1.C7537k;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p304j$.util.concurrent.ConcurrentHashMap;

/* renamed from: H4.H */
/* loaded from: classes3.dex */
public final class C1446H extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f5061q;

    /* renamed from: r */
    public /* synthetic */ Object f5062r;

    /* renamed from: s */
    public final /* synthetic */ String f5063s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1446H(String str, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f5063s = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1446H) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C1446H c1446h = new C1446H(this.f5063s, interfaceC2717d);
        c1446h.f5062r = obj;
        return c1446h;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        Object m7903z2;
        Context context;
        Context context2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f5061q;
        C0900B c0900b = C0900B.f3255a;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        SharedPreferences sharedPreferences = C1447I.f5069f;
        if (sharedPreferences == null) {
            AbstractC5444k.m9032l("prefs");
            throw null;
        }
        sharedPreferences.edit().putString("pending_switch", this.f5063s).commit();
        try {
            context2 = C1447I.f5068e;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (context2 == null) {
            AbstractC5444k.m9032l("appContext");
            throw null;
        }
        Context applicationContext = context2.getApplicationContext();
        AbstractC5444k.m9027g(applicationContext, "getApplicationContext(...)");
        ((C7537k) C4757s.m7851g(applicationContext).m7852b("list-progress").f17374a).get();
        C3057n0.f11008a.m5415e("List progress work cancelled for a profile switch");
        m7903z = c0900b;
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            C3057n0.f11008a.m5419t("Profiles list-progress cancel failed", m1988a);
        }
        try {
            context = C1447I.f5068e;
        } catch (Throwable th2) {
            m7903z2 = AbstractC4759u.m7903z(th2);
        }
        if (context == null) {
            AbstractC5444k.m9032l("appContext");
            throw null;
        }
        Context applicationContext2 = context.getApplicationContext();
        AbstractC5444k.m9027g(applicationContext2, "getApplicationContext(...)");
        ((C7537k) C4757s.m7851g(applicationContext2).m7852b("simkl-sync").f17374a).get();
        m7903z2 = c0900b;
        Throwable m1988a2 = C0914m.m1988a(m7903z2);
        if (m1988a2 != null) {
            C3057n0.f11008a.m5419t("Profiles Simkl sync cancel failed", m1988a2);
        }
        ConcurrentHashMap concurrentHashMap = AbstractC0836g0.f2994a;
        Context context3 = C1447I.f5068e;
        if (context3 == null) {
            AbstractC5444k.m9032l("appContext");
            throw null;
        }
        AbstractC0836g0.m1890b(context3);
        for (String str : C1447I.f5065b) {
            Context context4 = C1447I.f5068e;
            if (context4 == null) {
                AbstractC5444k.m9032l("appContext");
                throw null;
            }
            context4.getSharedPreferences(str, 0).edit().commit();
        }
        this.f5061q = 1;
        return AbstractC7635F.m13231l(400L, this) == enumC2975a ? enumC2975a : c0900b;
    }
}
