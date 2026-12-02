package p273f5;

import android.content.Context;
import java.io.File;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p005A4.C0153a;
import p005A4.C0154b;
import p005A4.C0162j;
import p005A4.C0163k;
import p005A4.C0170r;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p152R6.AbstractC4000l;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p259d7.AbstractC6904o;
import p259d7.C6911v;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p293h7.InterfaceC7631D;
import p423w7.C11862s;

/* renamed from: f5.U0 */
/* loaded from: classes3.dex */
public final class C7231U0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ Context f29378q;

    /* renamed from: r */
    public final /* synthetic */ C0162j f29379r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7231U0(Context context, C0162j c0162j, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f29378q = context;
        this.f29379r = c0162j;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7231U0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7231U0(this.f29378q, this.f29379r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C0170r c0170r = C0170r.f609a;
        Context context = this.f29378q;
        C0162j c0162j = this.f29379r;
        AbstractC5444k.m9028h(c0162j, "document");
        File m415c = C0170r.m415c(context);
        m415c.mkdirs();
        String m371b = C0154b.m371b();
        File file = new File(m415c, m371b);
        if (file.exists()) {
            C6911v m12210w0 = AbstractC6904o.m12210w0(AbstractC6904o.m12207t0(2, new C0153a(2)), new C0163k(m415c, 0, AbstractC7049p.m12331C1(m371b, ".json")));
            Iterator it = m12210w0.f27721a.iterator();
            while (it.hasNext()) {
                file = (File) m12210w0.f27722b.mo350c(it.next());
                if (!file.exists()) {
                }
            }
            throw new NoSuchElementException("Sequence contains no element matching the predicate.");
        }
        C11862s c11862s = C0154b.f562a;
        AbstractC4000l.m7140B0(file, C0154b.f562a.m19039c(C0162j.Companion.serializer(), c0162j), AbstractC7034a.f28352a);
        return file;
    }
}
