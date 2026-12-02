package p300i5;

import java.util.Locale;
import java.util.Set;
import p041E6.C0900B;
import p041E6.C0911j;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5132e0;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p349o.AbstractC10303E;

/* renamed from: i5.m1 */
/* loaded from: classes3.dex */
public final class C8162m1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C0911j f34795q;

    /* renamed from: r */
    public final /* synthetic */ EnumC7890J5 f34796r;

    /* renamed from: s */
    public final /* synthetic */ C5132e0 f34797s;

    /* renamed from: t */
    public final /* synthetic */ C5132e0 f34798t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8162m1(C0911j c0911j, EnumC7890J5 enumC7890J5, C5132e0 c5132e0, C5132e0 c5132e02, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34795q = c0911j;
        this.f34796r = enumC7890J5;
        this.f34797s = c5132e0;
        this.f34798t = c5132e02;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C8162m1 c8162m1 = (C8162m1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c8162m1.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8162m1(this.f34795q, this.f34796r, this.f34797s, this.f34798t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        String str;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C3057n0 c3057n0 = C3057n0.f11008a;
        C0911j c0911j = this.f34795q;
        if (c0911j == null || (str = (String) c0911j.f3268m) == null) {
            str = "none";
        }
        Set set = AbstractC7979T1.f33363a;
        long m8391f = this.f34797s.m8391f();
        long m8391f2 = this.f34798t.m8391f();
        String lowerCase = this.f34796r.name().toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        StringBuilder sb = new StringBuilder("EmbedWebView skip action=");
        sb.append(str);
        sb.append(" positionMs=");
        sb.append(m8391f);
        sb.append(" durationMs=");
        sb.append(m8391f2);
        sb.append(" status=");
        AbstractC10303E.m16442F(sb, lowerCase, c3057n0);
        return C0900B.f3255a;
    }
}
