package p273f5;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p041E6.C0913l;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p125O4.AbstractC3265D2;
import p125O4.C3278H;
import p125O4.C3282I;
import p125O4.C3286J;
import p125O4.C3290K;
import p125O4.C3302N;
import p125O4.C3306O;
import p125O4.InterfaceC3294L;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;

/* renamed from: f5.c0 */
/* loaded from: classes3.dex */
public final class C7249c0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ Context f29479q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7249c0(Context context, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f29479q = context;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7249c0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7249c0(this.f29479q, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Iterable iterable;
        Object m7903z;
        int i8 = 0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C3306O c3306o = C3306O.f11891a;
        Context applicationContext = this.f29479q.getApplicationContext();
        C3290K c3290k = C3290K.f11839a;
        AbstractC5444k.m9025e(applicationContext);
        ArrayList m2348k0 = AbstractC1148q.m2348k0(new C3302N(c3290k, "Internal storage", "Downloads/Frog Anime", C3306O.m5867d(applicationContext, c3290k)));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (Build.VERSION.SDK_INT >= 29) {
            for (String str : C3306O.m5866c(applicationContext)) {
                linkedHashSet.add(str);
                C3286J c3286j = new C3286J(str);
                m2348k0.add(new C3302N(c3286j, C3306O.m5879s(applicationContext, str), "Download/Frog Anime", C3306O.m5867d(applicationContext, c3286j)));
            }
        }
        File[] externalFilesDirs = applicationContext.getExternalFilesDirs(null);
        AbstractC5444k.m9027g(externalFilesDirs, "getExternalFilesDirs(...)");
        int length = externalFilesDirs.length - 1;
        if (length < 0) {
            length = 0;
        }
        if (length < 0) {
            throw new IllegalArgumentException(AbstractC0203L.m513n("Requested element count ", length, " is less than zero.").toString());
        }
        if (length == 0) {
            iterable = C1157z.f3959m;
        } else {
            int length2 = externalFilesDirs.length;
            if (length >= length2) {
                iterable = AbstractC1145n.m2288v0(externalFilesDirs);
            } else if (length == 1) {
                iterable = AbstractC4759u.m7871M(externalFilesDirs[length2 - 1]);
            } else {
                ArrayList arrayList = new ArrayList(length);
                for (int i9 = length2 - length; i9 < length2; i9++) {
                    arrayList.add(externalFilesDirs[i9]);
                }
                iterable = arrayList;
            }
        }
        ArrayList m2297I0 = AbstractC1147p.m2297I0(iterable);
        ArrayList arrayList2 = new ArrayList();
        int size = m2297I0.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = m2297I0.get(i10);
            i10++;
            try {
                m7903z = Boolean.valueOf(AbstractC5444k.m9023c(Environment.getExternalStorageState((File) obj2), "mounted"));
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            Object obj3 = Boolean.FALSE;
            if (m7903z instanceof C0913l) {
                m7903z = obj3;
            }
            if (((Boolean) m7903z).booleanValue()) {
                arrayList2.add(obj2);
            }
        }
        int size2 = arrayList2.size();
        int i11 = 0;
        while (i11 < size2) {
            Object obj4 = arrayList2.get(i11);
            i11++;
            File file = (File) obj4;
            String absolutePath = file.getAbsolutePath();
            AbstractC5444k.m9027g(absolutePath, "getAbsolutePath(...)");
            String m5821m0 = AbstractC3265D2.m5821m0(absolutePath);
            if (m5821m0 == null || !linkedHashSet.contains(m5821m0)) {
                String absolutePath2 = file.getAbsolutePath();
                AbstractC5444k.m9027g(absolutePath2, "getAbsolutePath(...)");
                C3278H c3278h = new C3278H(absolutePath2);
                m2348k0.add(new C3302N(c3278h, C3306O.m5878r(applicationContext, file, m5821m0), "App folder — other apps cannot see it, and uninstalling deletes it", C3306O.m5867d(applicationContext, c3278h)));
            }
        }
        InterfaceC3294L m5880b = c3306o.m5880b(applicationContext);
        if (m5880b instanceof C3282I) {
            if (!m2348k0.isEmpty()) {
                int size3 = m2348k0.size();
                while (i8 < size3) {
                    Object obj5 = m2348k0.get(i8);
                    i8++;
                    if (AbstractC5444k.m9023c(((C3302N) obj5).f11863a, m5880b)) {
                        break;
                    }
                }
            }
            C3282I c3282i = (C3282I) m5880b;
            m2348k0.add(new C3302N(m5880b, C3306O.m5874n(applicationContext, c3282i), C3306O.m5869f(applicationContext, c3282i) ? "Folder you picked" : "Folder you picked — access was lost, pick it again", C3306O.m5867d(applicationContext, m5880b)));
        }
        return m2348k0;
    }
}
