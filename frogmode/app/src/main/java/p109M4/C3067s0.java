package p109M4;

import android.content.Context;
import android.os.Build;
import java.io.File;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p085J7.AbstractC1957d;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;

/* renamed from: M4.s0 */
/* loaded from: classes3.dex */
public final class C3067s0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ Context f11050q;

    /* renamed from: r */
    public final /* synthetic */ File f11051r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3067s0(Context context, File file, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f11050q = context;
        this.f11051r = file;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3067s0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3067s0(this.f11050q, this.f11051r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        Context context = this.f11050q;
        AbstractC5444k.m9025e(context);
        File file = this.f11051r;
        AbstractC5444k.m9028h(file, "report");
        try {
            String name = file.getName();
            if (Build.VERSION.SDK_INT >= 29) {
                AbstractC5444k.m9025e(name);
                m7903z = AbstractC1957d.m4042C(context, file, name);
            } else {
                AbstractC5444k.m9025e(name);
                m7903z = AbstractC1957d.m4053N(context, file, name);
            }
            if (m7903z != null) {
                C3057n0.m5402f(C3057n0.f11008a, "share", "report.saved_to_downloads", AbstractC1125G.m2226e0(new C0911j("path", m7903z), new C0911j("bytes", Long.valueOf(file.length()))), 8);
            }
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            C3057n0.f11008a.m5419t("Diagnostics copy to Downloads failed", m1988a);
            m7903z = null;
        }
        return (String) m7903z;
    }
}
