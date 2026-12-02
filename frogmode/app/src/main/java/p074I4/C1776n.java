package p074I4;

import android.content.Context;
import android.util.AtomicFile;
import java.io.File;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;

/* renamed from: I4.n */
/* loaded from: classes3.dex */
public final class C1776n extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f6338q;

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1776n) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C1776n c1776n = new C1776n(2, interfaceC2717d);
        c1776n.f6338q = obj;
        return c1776n;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        Object m7903z2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C1777o c1777o = C1777o.f6339a;
        Context context = C1777o.f6340b;
        if (context == null) {
            AbstractC5444k.m9032l("appContext");
            throw null;
        }
        AtomicFile atomicFile = new AtomicFile(new File(context.getFilesDir(), "recs/neighbours-v1.tsv.gz"));
        if (C1777o.f6344f == null && atomicFile.getBaseFile().exists()) {
            try {
                byte[] readFully = atomicFile.readFully();
                AbstractC5444k.m9027g(readFully, "readFully(...)");
                m7903z2 = C1777o.m3849i(readFully);
            } catch (Throwable th) {
                m7903z2 = AbstractC4759u.m7903z(th);
            }
            Throwable m1988a = C0914m.m1988a(m7903z2);
            if (m1988a != null) {
                C3057n0.f11008a.m5419t("Neighbour graph on disk unreadable", m1988a);
            }
            C1777o.f6344f = (C1764b) (m7903z2 instanceof C0913l ? null : m7903z2);
        }
        long currentTimeMillis = System.currentTimeMillis();
        long lastModified = currentTimeMillis - atomicFile.getBaseFile().lastModified();
        if ((C1777o.f6344f == null || lastModified > 86400000) && currentTimeMillis - C1777o.f6345g > 900000) {
            C1777o c1777o2 = C1777o.f6339a;
            C1777o.f6345g = currentTimeMillis;
            try {
                C1777o.m3846a(atomicFile);
                m7903z = C0900B.f3255a;
            } catch (Throwable th2) {
                m7903z = AbstractC4759u.m7903z(th2);
            }
            Throwable m1988a2 = C0914m.m1988a(m7903z);
            if (m1988a2 != null) {
                C3057n0.f11008a.m5419t("Neighbour graph download failed", m1988a2);
            }
        }
        return C1777o.f6344f;
    }
}
