package p320k5;

import android.content.Context;
import java.math.BigDecimal;
import java.util.Map;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p193W4.C5359i2;
import p304j$.util.concurrent.ConcurrentHashMap;
import p313j7.InterfaceC8960r;

/* renamed from: k5.B4 */
/* loaded from: classes3.dex */
public final class C9008B4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f37706q;

    /* renamed from: r */
    public final /* synthetic */ ConcurrentHashMap f37707r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC8960r f37708s;

    /* renamed from: t */
    public final /* synthetic */ BigDecimal f37709t;

    /* renamed from: u */
    public final /* synthetic */ BigDecimal f37710u;

    /* renamed from: v */
    public final /* synthetic */ String f37711v;

    /* renamed from: w */
    public final /* synthetic */ Map f37712w;

    /* renamed from: x */
    public final /* synthetic */ String f37713x;

    /* renamed from: y */
    public final /* synthetic */ Context f37714y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9008B4(ConcurrentHashMap concurrentHashMap, InterfaceC8960r interfaceC8960r, BigDecimal bigDecimal, BigDecimal bigDecimal2, String str, Map map, String str2, Context context, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f37707r = concurrentHashMap;
        this.f37708s = interfaceC8960r;
        this.f37709t = bigDecimal;
        this.f37710u = bigDecimal2;
        this.f37711v = str;
        this.f37712w = map;
        this.f37713x = str2;
        this.f37714y = context;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C9008B4 c9008b4 = (C9008B4) mo4m((InterfaceC2717d) obj2, (C5359i2) obj);
        C0900B c0900b = C0900B.f3255a;
        c9008b4.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9008B4 c9008b4 = new C9008B4(this.f37707r, this.f37708s, this.f37709t, this.f37710u, this.f37711v, this.f37712w, this.f37713x, this.f37714y, interfaceC2717d);
        c9008b4.f37706q = obj;
        return c9008b4;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C9044F4.m15165s(this.f37707r, this.f37708s, this.f37709t, this.f37710u, this.f37711v, this.f37712w, this.f37713x, this.f37714y, (C5359i2) this.f37706q);
        return C0900B.f3255a;
    }
}
