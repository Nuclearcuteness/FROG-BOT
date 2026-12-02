package p273f5;

import android.content.Context;
import android.net.Uri;
import java.io.OutputStream;
import p039E4.C0817U;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.C1119A;
import p117N4.EnumC3170a;
import p125O4.C3306O;
import p125O4.InterfaceC3294L;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p188W.C5136g0;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7034a;

/* renamed from: f5.G */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7202G implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f29000m = 1;

    /* renamed from: n */
    public final /* synthetic */ C5136g0 f29001n;

    /* renamed from: o */
    public final /* synthetic */ Context f29002o;

    /* renamed from: p */
    public final /* synthetic */ C5136g0 f29003p;

    public /* synthetic */ C7202G(C5136g0 c5136g0, Context context, C5136g0 c5136g02) {
        this.f29001n = c5136g0;
        this.f29002o = context;
        this.f29003p = c5136g02;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        Object m7903z;
        OutputStream openOutputStream;
        switch (this.f29000m) {
            case 0:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                C5136g0 c5136g0 = this.f29001n;
                InterfaceC3294L interfaceC3294L = (InterfaceC3294L) c5136g0.getValue();
                c5136g0.setValue(null);
                C5136g0 c5136g02 = this.f29003p;
                if (!booleanValue || interfaceC3294L == null) {
                    c5136g02.setValue("Storage permission is needed to write to the Downloads folder on Android 9 and earlier. A memory card or a folder you pick needs no permission.");
                } else {
                    C3306O.f11891a.m5883l(this.f29002o, interfaceC3294L);
                    c5136g02.setValue(null);
                }
                return C0900B.f3255a;
            default:
                Context context = this.f29002o;
                Uri uri = (Uri) obj;
                C5136g0 c5136g03 = this.f29001n;
                C0817U c0817u = (C0817U) c5136g03.getValue();
                c5136g03.setValue(null);
                C0900B c0900b = C0900B.f3255a;
                if (uri != null && c0817u != null) {
                    try {
                        openOutputStream = context.getContentResolver().openOutputStream(uri);
                    } catch (Throwable th) {
                        m7903z = AbstractC4759u.m7903z(th);
                    }
                    if (openOutputStream == null) {
                        AbstractC3656a.m6785J(EnumC3170a.f11369F0, new Object[0], "The document picker returned a file nothing could be written to.", null, null, 12);
                        throw null;
                    }
                    try {
                        byte[] bytes = c0817u.f2957b.getBytes(AbstractC7034a.f28352a);
                        AbstractC5444k.m9027g(bytes, "getBytes(...)");
                        openOutputStream.write(bytes);
                        openOutputStream.close();
                        m7903z = c0900b;
                        boolean z8 = m7903z instanceof C0913l;
                        C5136g0 c5136g04 = this.f29003p;
                        if (!z8) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("Exported " + c0817u.f2958c + " anime");
                            int i8 = c0817u.f2959d;
                            if (i8 > 0) {
                                sb.append("; skipped " + i8 + " without MAL IDs");
                            }
                            c5136g04.setValue(sb.toString());
                        }
                        Throwable m1988a = C0914m.m1988a(m7903z);
                        if (m1988a != null) {
                            c5136g04.setValue(AbstractC3656a.m6793R(m1988a, EnumC3170a.f11369F0, new Object[0], C1119A.f3913m).m5556e(null));
                        }
                    } finally {
                    }
                }
                return c0900b;
        }
    }

    public /* synthetic */ C7202G(Context context, C5136g0 c5136g0, C5136g0 c5136g02) {
        this.f29002o = context;
        this.f29001n = c5136g0;
        this.f29003p = c5136g02;
    }
}
