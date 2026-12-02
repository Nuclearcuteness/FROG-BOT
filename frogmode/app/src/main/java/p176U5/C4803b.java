package p176U5;

import android.content.Context;
import android.os.Build;
import p003A2.C0064d0;
import p007A7.C0178b;
import p033D6.InterfaceC0639a;
import p134P5.C3540c;
import p172U1.AbstractC4668T;
import p172U1.C4711s;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p271f3.AbstractC7166j;
import p288h2.C7541b;
import p317k2.C8991t;
import p335m2.C10127h;
import p358p.C10450g1;
import p358p.C10463l;
import p373q5.AbstractC10715l;
import p373q5.C10713j;
import p379r2.C10751c;
import p379r2.InterfaceC10758j;
import p379r2.InterfaceC10759k;
import p381r5.C10795e;
import p397t5.C11134a;
import p397t5.C11136c;

/* renamed from: U5.b */
/* loaded from: classes3.dex */
public final class C4803b implements InterfaceC10758j {

    /* renamed from: m */
    public Context f19059m;

    public /* synthetic */ C4803b(Context context) {
        this.f19059m = context;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0071, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 26) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0078, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 34) goto L45;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m7956b(C4711s c4711s) {
        String str = c4711s.f18564n;
        if (str == null || !AbstractC4668T.m7739n(str)) {
            return AbstractC7166j.m12515i(0, 0, 0, 0);
        }
        String str2 = c4711s.f18564n;
        str2.getClass();
        switch (str2) {
            case "image/jpeg":
            case "image/webp":
            case "image/bmp":
            case "image/png":
                return AbstractC7166j.m12515i(4, 0, 0, 0);
        }
        return AbstractC7166j.m12515i(1, 0, 0, 0);
    }

    /* renamed from: a */
    public C10713j m7957a() {
        Context context = this.f19059m;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        C10713j c10713j = new C10713j();
        c10713j.f45630m = C11134a.m18397a(AbstractC10715l.f45637a);
        C11136c c11136c = new C11136c(context);
        c10713j.f45631n = c11136c;
        c10713j.f45632o = C11134a.m18397a(new C8991t(c11136c, 6, new C10795e(c11136c, 0)));
        C11136c c11136c2 = c10713j.f45631n;
        InterfaceC0639a m18397a = C11134a.m18397a(new C7541b(new C10795e(c11136c2, 2), new C10795e(c11136c2, 1)));
        c10713j.f45633p = m18397a;
        C10463l c10463l = new C10463l(14);
        C11136c c11136c3 = c10713j.f45631n;
        C10127h c10127h = new C10127h(c11136c3, m18397a, c10463l, 18);
        InterfaceC0639a interfaceC0639a = c10713j.f45630m;
        InterfaceC0639a interfaceC0639a2 = c10713j.f45632o;
        C0178b c0178b = new C0178b(interfaceC0639a, interfaceC0639a2, c10127h, m18397a, m18397a);
        C10450g1 c10450g1 = new C10450g1();
        c10450g1.f44468m = c11136c3;
        c10450g1.f44469n = interfaceC0639a2;
        c10450g1.f44470o = m18397a;
        c10450g1.f44471p = c10127h;
        c10450g1.f44472q = interfaceC0639a;
        c10450g1.f44473r = m18397a;
        c10450g1.f44474s = m18397a;
        c10713j.f45634q = C11134a.m18397a(new C10127h(c0178b, c10450g1, new C0064d0(interfaceC0639a, m18397a, c10127h, m18397a), 8));
        return c10713j;
    }

    @Override // p379r2.InterfaceC10758j
    /* renamed from: d */
    public InterfaceC10759k mo7958d(C3540c c3540c) {
        Context context;
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 23 || (i8 < 31 && ((context = this.f19059m) == null || i8 < 28 || !context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen")))) {
            return new C10463l(6).mo7958d(c3540c);
        }
        int m7734i = AbstractC4668T.m7734i(((C4711s) c3540c.f12845o).f18564n);
        AbstractC5622e.m9360g("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type " + AbstractC5617G.m9266K(m7734i));
        return new C7541b(new C10751c(m7734i, 0), new C10751c(m7734i, 1)).mo7958d(c3540c);
    }
}
