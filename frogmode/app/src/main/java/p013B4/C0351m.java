package p013B4;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import p005A4.C0164l;
import p012B3.C0331a;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;

/* renamed from: B4.m */
/* loaded from: classes3.dex */
public final class C0351m extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f1186q;

    /* renamed from: r */
    public final /* synthetic */ C0358t f1187r;

    /* renamed from: s */
    public final /* synthetic */ long f1188s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0351m(C0358t c0358t, long j8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f1187r = c0358t;
        this.f1188s = j8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0351m) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C0351m(this.f1187r, this.f1188s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f1186q;
        C0900B c0900b = C0900B.f3255a;
        C0358t c0358t = this.f1187r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f1186q = 1;
            c0358t.getClass();
            Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C0346h(c0358t, null), this);
            if (m13216H != enumC2975a) {
                m13216H = c0900b;
            }
            if (m13216H == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        long j8 = this.f1188s - 2592000000L;
        File[] listFiles = c0358t.m855d().listFiles(new C0164l(1));
        if (listFiles == null) {
            listFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file : listFiles) {
            long lastModified = file.lastModified();
            C0911j c0911j = (lastModified >= j8 || !file.delete()) ? new C0911j(file, new Long(lastModified)) : null;
            if (c0911j != null) {
                arrayList.add(c0911j);
            }
        }
        int size = arrayList.size() - c0358t.f1227h;
        int i9 = size >= 0 ? size : 0;
        if (i9 > 0) {
            Iterator it = AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(arrayList, new C0331a(1)), i9).iterator();
            while (it.hasNext()) {
                ((File) ((C0911j) it.next()).f3268m).delete();
            }
        }
        C3057n0.f11008a.m5415e("AppCache prune files=" + arrayList.size() + " overflow=" + i9);
        return c0900b;
    }
}
