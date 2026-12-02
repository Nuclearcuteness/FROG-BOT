package p320k5;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3488b;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p449z7.AbstractC12477K;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: k5.t0 */
/* loaded from: classes3.dex */
public final class C9411t0 extends AbstractC3103i implements InterfaceC5042c {
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        return new C9411t0(1, (InterfaceC2717d) obj).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C12470D c12470d = (C12470D) AbstractC9067I0.f37970b.getValue();
        AbstractC5444k.m9028h(c12470d, "client");
        String m12336H1 = AbstractC7049p.m12336H1("https://frogmode.finalant8.chatgpt.site", '/');
        AbstractC5444k.m9028h(m12336H1, "<this>");
        C12505z c12505z = null;
        try {
            C12504y c12504y = new C12504y();
            c12504y.m19782i(null, m12336H1);
            c12505z = c12504y.m19777d();
        } catch (IllegalArgumentException unused) {
        }
        if (c12505z == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        if (!c12505z.f52741j) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        C12472F c12472f = new C12472F();
        C12505z m19796k = c12505z.m19796k("/releases.json");
        if (m19796k == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        c12472f.f52579a = m19796k;
        c12472f.m19715e("Accept", "application/json");
        c12472f.m19715e("Cache-Control", "no-cache");
        c12472f.m19715e("User-Agent", "FrogMode/1.0.30");
        C12476J m2010f = c12470d.m19710b(c12472f.m19712b()).m2010f();
        try {
            if (!m2010f.m19739e()) {
                throw new IllegalStateException("Release website unavailable");
            }
            AbstractC12477K abstractC12477K = m2010f.f52606s;
            if (abstractC12477K == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (abstractC12477K.mo2382e() > 65536) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            InputStream m19742b = abstractC12477K.m19742b();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[4096];
                while (true) {
                    int read = m19742b.read(bArr);
                    if (read < 0) {
                        String byteArrayOutputStream2 = byteArrayOutputStream.toString(AbstractC7034a.f28352a.name());
                        m19742b.close();
                        m2010f.close();
                        AbstractC5444k.m9027g(byteArrayOutputStream2, "use(...)");
                        return byteArrayOutputStream2;
                    }
                    if (byteArrayOutputStream.size() + read > 65536) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
            } finally {
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC3488b.m6408s(m2010f, th);
                throw th2;
            }
        }
    }
}
