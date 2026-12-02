package p013B4;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p442z0.AbstractC12295c;

/* renamed from: B4.p */
/* loaded from: classes.dex */
public final class C0354p extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C0358t f1200q;

    /* renamed from: r */
    public final /* synthetic */ String f1201r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0354p(C0358t c0358t, String str, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f1200q = c0358t;
        this.f1201r = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0354p) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C0354p(this.f1200q, this.f1201r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C0358t c0358t = this.f1200q;
        String str = this.f1201r;
        File m854c = c0358t.m854c(str);
        if (!m854c.isFile()) {
            return null;
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(new FileInputStream(m854c)));
            try {
                m7903z = AbstractC12295c.m19517L(dataInputStream, str, m854c.lastModified());
                dataInputStream.close();
            } finally {
            }
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            m854c.delete();
            C3057n0.f11008a.m5419t("AppCache discarded corrupt entry key=".concat(str), m1988a);
        }
        return (C0359u) (m7903z instanceof C0913l ? null : m7903z);
    }
}
