package p013B4;

import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p213Y6.AbstractC5779a;
import p293h7.InterfaceC7631D;
import p442z0.AbstractC12295c;

/* renamed from: B4.s */
/* loaded from: classes.dex */
public final class C0357s extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C0358t f1218q;

    /* renamed from: r */
    public final /* synthetic */ C0359u f1219r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0357s(C0358t c0358t, C0359u c0359u, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f1218q = c0358t;
        this.f1219r = c0359u;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0357s) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C0357s(this.f1218q, this.f1219r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C0358t c0358t = this.f1218q;
        c0358t.m855d().mkdirs();
        C0359u c0359u = this.f1219r;
        File m854c = c0358t.m854c(c0359u.f1235a);
        File file = new File(c0358t.m855d(), "." + m854c.getName() + "." + System.nanoTime() + ".tmp");
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(fileOutputStream));
            try {
                AbstractC12295c.m19523R(dataOutputStream, c0359u);
                dataOutputStream.flush();
                fileOutputStream.getFD().sync();
                dataOutputStream.close();
                AbstractC5779a.m9589g(file, m854c);
                boolean lastModified = m854c.setLastModified(c0359u.f1239e);
                file.delete();
                return Boolean.valueOf(lastModified);
            } finally {
            }
        } catch (Throwable th) {
            file.delete();
            throw th;
        }
    }
}
