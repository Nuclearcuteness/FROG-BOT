package p167T4;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5113U0;
import p195W6.AbstractC5444k;
import p222a.AbstractC5852a;
import p320k5.AbstractC9136P6;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p350o0.C10336f;
import p359p0.C10548x;
import p377r0.InterfaceC10742d;
import p449z7.AbstractC12477K;
import p449z7.C12476J;

/* renamed from: T4.N */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4539N implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f17559m = 1;

    /* renamed from: n */
    public final /* synthetic */ long f17560n;

    /* renamed from: o */
    public final /* synthetic */ long f17561o;

    /* renamed from: p */
    public final /* synthetic */ Object f17562p;

    public /* synthetic */ C4539N(long j8, long j9, File file) {
        this.f17560n = j8;
        this.f17561o = j9;
        this.f17562p = file;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        long j8;
        long m9683v;
        switch (this.f17559m) {
            case 0:
                InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d, "$this$drawBehind");
                float floatValue = ((Number) ((InterfaceC5113U0) this.f17562p).getValue()).floatValue();
                AbstractC10303E.m16458l(interfaceC10742d, C10548x.m17061c(0.1f * floatValue, this.f17560n), 0L, 0L, 0.0f, null, 0, 126);
                AbstractC10303E.m16458l(interfaceC10742d, C10548x.m17061c(floatValue, this.f17561o), 0L, AbstractC10102f.m16043J(interfaceC10742d.mo627y(2), C10336f.m16552b(interfaceC10742d.mo2902c())), 0.0f, null, 0, 122);
                return C0900B.f3255a;
            default:
                File file = (File) this.f17562p;
                C12476J c12476j = (C12476J) obj;
                AbstractC9136P6.m15274d(c12476j);
                long j9 = this.f17560n;
                int i8 = c12476j.f52603p;
                long j10 = 0;
                if (j9 > 0 && i8 != 206 && this.f17561o != 0) {
                    throw new IllegalStateException("Check failed.");
                }
                AbstractC12477K abstractC12477K = c12476j.f52606s;
                if (abstractC12477K == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                InputStream m19742b = abstractC12477K.m19742b();
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        if (j9 <= 0 || i8 == 206) {
                            j8 = 0;
                            m9683v = AbstractC5852a.m9683v(m19742b, fileOutputStream);
                        } else {
                            byte[] bArr = new byte[32768];
                            m9683v = 0;
                            while (true) {
                                if (m9683v < j9) {
                                    j8 = j10;
                                    int read = m19742b.read(bArr, 0, (int) Math.min(j9 - m9683v, 32768));
                                    if (read >= 0) {
                                        fileOutputStream.write(bArr, 0, read);
                                        m9683v += read;
                                        j10 = j8;
                                    }
                                } else {
                                    j8 = j10;
                                }
                            }
                        }
                        fileOutputStream.close();
                        m19742b.close();
                        if (m9683v <= j8 || (j9 > 0 && m9683v != j9)) {
                            throw new IllegalStateException("Check failed.");
                        }
                        return C0900B.f3255a;
                    } finally {
                    }
                } finally {
                }
        }
    }

    public /* synthetic */ C4539N(InterfaceC5113U0 interfaceC5113U0, long j8, long j9) {
        this.f17562p = interfaceC5113U0;
        this.f17560n = j8;
        this.f17561o = j9;
    }
}
