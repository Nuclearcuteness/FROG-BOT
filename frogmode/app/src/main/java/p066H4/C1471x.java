package p066H4;

import android.content.ClipData;
import android.content.Context;
import android.net.Uri;
import android.view.inputmethod.InputMethodManager;
import com.anilili.data.model.EpisodeItem;
import java.io.File;
import java.util.List;
import java.util.Set;
import org.chromium.net.UrlRequest;
import p017C.C0396I;
import p039E4.C0799B;
import p039E4.C0812O;
import p039E4.C0827c;
import p039E4.C0853p;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p070I0.C1606h;
import p070I0.InterfaceC1640s0;
import p091K4.C2454h6;
import p091K4.C2537n5;
import p091K4.C2565p5;
import p091K4.C2621t5;
import p109M4.C3057n0;
import p117N4.C3172c;
import p125O4.C3473z2;
import p137Q0.C3625f;
import p141Q4.C3698v;
import p150R4.C3831T1;
import p150R4.EnumC3756A1;
import p153R7.AbstractC4002a;
import p159S4.EnumC4098O0;
import p159S4.EnumC4110S1;
import p167T4.C4538M;
import p184V4.AbstractC4912E0;
import p184V4.EnumC4915F0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p219Z4.C5816U;
import p219Z4.C5827k;
import p219Z4.C5841y;
import p228a5.AbstractC5927D0;
import p228a5.EnumC6008s;
import p228a5.EnumC6012u;
import p248c5.C6535S;
import p248c5.C6536a;
import p248c5.C6558w;
import p264e5.C6996i;
import p264e5.C7006n;
import p293h7.AbstractC7635F;
import p293h7.C7636F0;
import p322k7.C9528m0;
import p340m7.C10207e;
import p359p0.C10505M;
import p394t1.AbstractC10914J;
import p394t1.C10955m0;
import p442z0.AbstractC12295c;
import p449z7.AbstractC12477K;
import p449z7.C12472F;
import p449z7.C12476J;

/* renamed from: H4.x */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1471x implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f5142m;

    /* renamed from: n */
    public final /* synthetic */ Object f5143n;

    /* renamed from: o */
    public final /* synthetic */ Object f5144o;

    public /* synthetic */ C1471x(Object obj, int i8, Object obj2) {
        this.f5142m = i8;
        this.f5143n = obj;
        this.f5144o = obj2;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        String m19744m;
        C10955m0 m17770d;
        r0 = false;
        boolean z8 = false;
        switch (this.f5142m) {
            case 0:
                long currentTimeMillis = System.currentTimeMillis();
                File[] listFiles = ((File) this.f5143n).listFiles();
                if (listFiles != null) {
                    for (File file : listFiles) {
                        if (!((Set) this.f5144o).contains(Uri.fromFile(file).toString()) && currentTimeMillis - file.lastModified() > 1800000) {
                            file.delete();
                        }
                    }
                }
                return C0900B.f3255a;
            case 1:
                C12472F c12472f = new C12472F();
                c12472f.m19719i((String) this.f5143n);
                c12472f.m19715e("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36");
                c12472f.m19715e("Accept", "text/html,*/*");
                c12472f.m19714d();
                C12476J m2010f = ((C2621t5) this.f5144o).f9407a.m19710b(c12472f.m19712b()).m2010f();
                try {
                    AbstractC12477K abstractC12477K = m2010f.f52606s;
                    m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                    if (m19744m == null) {
                        m19744m = "";
                    }
                    if (m2010f.m19739e()) {
                        C2537n5 c2537n5 = C2537n5.f9147a;
                        C2565p5 c2565p5 = new C2565p5(m19744m, C2537n5.m4758a(m2010f.f52605r.m19773m("Set-Cookie")));
                        m2010f.close();
                        return c2565p5;
                    }
                    throw new IllegalStateException(("HStream HTTP " + m2010f.f52603p).toString());
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            case 2:
                C12472F c12472f2 = new C12472F();
                c12472f2.m19719i((String) this.f5143n);
                c12472f2.m19715e("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36");
                c12472f2.m19715e("Referer", "https://hentaihaven.xxx/");
                c12472f2.m19715e("Accept", "text/html,application/xml,*/*");
                c12472f2.m19714d();
                C12476J m2010f2 = ((C2454h6) this.f5144o).f8895a.m19710b(c12472f2.m19712b()).m2010f();
                try {
                    AbstractC12477K abstractC12477K2 = m2010f2.f52606s;
                    m19744m = abstractC12477K2 != null ? abstractC12477K2.m19744m() : null;
                    if (m19744m == null) {
                        m19744m = "";
                    }
                    if (m2010f2.m19739e()) {
                        m2010f2.close();
                        return m19744m;
                    }
                    throw new IllegalStateException(("Hentai Haven HTTP " + m2010f2.f52603p).toString());
                } finally {
                }
            case 3:
                C3698v c3698v = (C3698v) this.f5143n;
                if (c3698v.isAttachedToWindow() && ((m17770d = AbstractC10914J.m17770d(c3698v)) == null || !m17770d.f46590a.mo17845p(8))) {
                    C3057n0.f11008a.m5415e("TvNativeTextField retry show accepted=" + ((InputMethodManager) this.f5144o).showSoftInput(c3698v, 0));
                }
                return C0900B.f3255a;
            case 4:
                C0812O c0812o = C0812O.f2913a;
                C0812O.m1861r(((C0799B) this.f5143n).f2861a, true);
                ((InterfaceC5040a) this.f5144o).mo15a();
                return C0900B.f3255a;
            case 5:
                C0827c c0827c = (C0827c) this.f5143n;
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) this.f5144o;
                C0853p c0853p = C0853p.f3034a;
                String str = c0827c.f2971a;
                synchronized (c0853p) {
                    AbstractC5444k.m9028h(str, "name");
                    C0827c m1910i = C0853p.m1910i(str);
                    if (m1910i != null) {
                        C0853p.m1914o(AbstractC1147p.m2315a1((Iterable) C0853p.f3039f.getValue(), m1910i), C0853p.f3043j.m1896d(m1910i.f2971a));
                        C3057n0.f11008a.m5415e("Custom list deleted titles=" + m1910i.f2972b.size());
                    }
                }
                interfaceC5040a.mo15a();
                return C0900B.f3255a;
            case 6:
                EnumC3756A1 enumC3756A1 = EnumC3756A1.f13574m;
                EnumC3756A1 enumC3756A12 = (EnumC3756A1) this.f5143n;
                if (enumC3756A12 != enumC3756A1) {
                    ((InterfaceC5042c) this.f5144o).mo350c(enumC3756A12);
                }
                return C0900B.f3255a;
            case 7:
                C3625f c3625f = new C3625f(((C3172c) this.f5144o).m5552a(), null, 6);
                C1606h c1606h = (C1606h) ((InterfaceC1640s0) this.f5143n);
                c1606h.getClass();
                c1606h.f5636a.setPrimaryClip(ClipData.newPlainText("plain text", AbstractC4002a.m7167i(c3625f)));
                return C0900B.f3255a;
            case 8:
                ((InterfaceC5042c) this.f5143n).mo350c(((C3831T1) this.f5144o).f13916a);
                return C0900B.f3255a;
            case 9:
                ((InterfaceC5042c) this.f5143n).mo350c(((C3473z2) this.f5144o).f12583a);
                return C0900B.f3255a;
            case 10:
                ((InterfaceC5042c) this.f5143n).mo350c((EnumC4110S1) this.f5144o);
                return C0900B.f3255a;
            case 11:
                ((InterfaceC5042c) this.f5143n).mo350c((EnumC4098O0) this.f5144o);
                return C0900B.f3255a;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                ((InterfaceC5042c) this.f5143n).mo350c((EpisodeItem) this.f5144o);
                return C0900B.f3255a;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                ((InterfaceC5042c) this.f5143n).mo350c(this.f5144o);
                return C0900B.f3255a;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C4538M c4538m = (C4538M) this.f5143n;
                if (c4538m != null) {
                    c4538m.f17558c.mo15a();
                }
                ((InterfaceC5040a) this.f5144o).mo15a();
                return C0900B.f3255a;
            case AbstractC12295c.f51960e /* 15 */:
                ((InterfaceC5122Z) this.f5144o).setValue(null);
                C0812O c0812o2 = C0812O.f2913a;
                C0812O.m1861r(((C0799B) this.f5143n).f2861a, true);
                return C0900B.f3255a;
            case 16:
                String name = ((EnumC4915F0) this.f5143n).name();
                C10505M c10505m = AbstractC4912E0.f19679a;
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f5144o;
                interfaceC5122Z.setValue(AbstractC5444k.m9023c(name, (String) interfaceC5122Z.getValue()) ? null : name);
                return C0900B.f3255a;
            case 17:
                if (!((List) ((InterfaceC5122Z) this.f5144o).getValue()).isEmpty() && ((C5130d0) ((C0396I) this.f5143n).f1344d.f1003b).m8389f() == 0) {
                    z8 = true;
                }
                return Boolean.valueOf(z8);
            case 18:
                C5841y c5841y = (C5841y) this.f5143n;
                Context context = (Context) this.f5144o;
                AbstractC5444k.m9028h(context, "context");
                C7636F0 c7636f0 = c5841y.f23038e;
                if (c7636f0 != null) {
                    c7636f0.mo13203c(null);
                }
                c5841y.f23038e = null;
                c5841y.m9625j();
                C5827k c5827k = C5827k.f23006a;
                C9528m0 c9528m0 = c5841y.f23035b;
                c9528m0.getClass();
                c9528m0.m15773k(null, c5827k);
                c5841y.m9624i(context);
                return C0900B.f3255a;
            case 19:
                ((C5816U) this.f5143n).m9619i((Context) this.f5144o);
                return C0900B.f3255a;
            case 20:
                ((InterfaceC5042c) this.f5143n).mo350c((EnumC6008s) this.f5144o);
                return C0900B.f3255a;
            case 21:
                List list = AbstractC5927D0.f23408a;
                InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) this.f5144o;
                interfaceC5122Z2.setValue(AbstractC5927D0.m9810Q((String) interfaceC5122Z2.getValue(), (EnumC6012u) this.f5143n));
                return C0900B.f3255a;
            case 22:
                C0827c c0827c2 = (C0827c) this.f5143n;
                List list2 = AbstractC5927D0.f23408a;
                ((InterfaceC5122Z) this.f5144o).setValue(c0827c2.f2971a);
                return C0900B.f3255a;
            case 23:
                ((InterfaceC5122Z) this.f5144o).setValue((EnumC6008s) this.f5143n);
                return C0900B.f3255a;
            case 24:
                ((InterfaceC5042c) this.f5143n).mo350c(((C1456i) this.f5144o).f5092a);
                return C0900B.f3255a;
            case 25:
                ((InterfaceC5042c) this.f5143n).mo350c(((C6536a) this.f5144o).f26402a);
                return C0900B.f3255a;
            case 26:
                AbstractC7635F.m13243x((C10207e) this.f5143n, null, null, new C6558w((C6535S) this.f5144o, null), 3);
                return C0900B.f3255a;
            case 27:
                ((InterfaceC5042c) this.f5143n).mo350c(((C7006n) this.f5144o).f28217c);
                return C0900B.f3255a;
            case 28:
                ((InterfaceC5042c) this.f5143n).mo350c(((C6996i) this.f5144o).f28180c);
                return C0900B.f3255a;
            default:
                ((InterfaceC5122Z) this.f5144o).setValue((C6996i) this.f5143n);
                return C0900B.f3255a;
        }
    }
}
