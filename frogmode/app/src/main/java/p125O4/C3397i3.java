package p125O4;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p095L.C2770w;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p152R6.AbstractC4000l;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p236b2.C6336v;
import p236b2.C6337w;
import p293h7.InterfaceC7631D;

/* renamed from: O4.i3 */
/* loaded from: classes3.dex */
public final class C3397i3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ Context f12279q;

    /* renamed from: r */
    public final /* synthetic */ C3392h3 f12280r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3397i3(Context context, C3392h3 c3392h3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f12279q = context;
        this.f12280r = c3392h3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C3397i3 c3397i3 = (C3397i3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c3397i3.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3397i3(this.f12279q, this.f12280r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C6336v m5909b = C3335V1.f11987a.m5909b(this.f12279q);
        C3392h3 c3392h3 = this.f12280r;
        byte[] bArr = c3392h3.f12258c;
        String str = c3392h3.f12256a;
        long length = bArr.length;
        C6337w m10931r = m5909b.m10931r(0L, length, c3392h3.f12256a);
        C0900B c0900b = C0900B.f3255a;
        if (m10931r != null) {
            try {
                boolean z8 = m10931r.f25549p;
                if (!z8) {
                    File m10930q = m5909b.m10930q(0L, length, c3392h3.f12256a);
                    try {
                        AbstractC4000l.m7139A0(m10930q, c3392h3.f12258c);
                        m5909b.m10920e(m10930q, length);
                        C2770w c2770w = new C2770w(26);
                        c2770w.m5051i(Long.valueOf(length), "exo_len");
                        String str2 = c3392h3.f12257b;
                        if (!str2.equals(str)) {
                            Uri parse = Uri.parse(str2);
                            if (parse == null) {
                                ((ArrayList) c2770w.f9799o).add("exo_redir");
                                ((HashMap) c2770w.f9798n).remove("exo_redir");
                            } else {
                                c2770w.m5051i(parse.toString(), "exo_redir");
                            }
                        }
                        m5909b.m10918c(str, c2770w);
                        if (!z8) {
                            m5909b.m10926m(m10931r);
                        }
                    } catch (Exception e3) {
                        m10930q.delete();
                        throw e3;
                    }
                } else if (!z8) {
                    m5909b.m10926m(m10931r);
                    return c0900b;
                }
            } finally {
            }
        }
        return c0900b;
    }
}
