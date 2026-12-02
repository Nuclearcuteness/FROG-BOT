package p236b2;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import p199X1.AbstractC5617G;
import p225a2.C5889m;

/* renamed from: b2.d */
/* loaded from: classes3.dex */
public final class C6318d {

    /* renamed from: a */
    public final InterfaceC6316b f25507a;

    /* renamed from: b */
    public final long f25508b;

    /* renamed from: c */
    public final int f25509c;

    /* renamed from: d */
    public C5889m f25510d;

    /* renamed from: e */
    public long f25511e;

    /* renamed from: f */
    public File f25512f;

    /* renamed from: g */
    public OutputStream f25513g;

    /* renamed from: h */
    public long f25514h;

    /* renamed from: i */
    public long f25515i;

    /* renamed from: j */
    public C6334t f25516j;

    public C6318d(InterfaceC6316b interfaceC6316b) {
        interfaceC6316b.getClass();
        this.f25507a = interfaceC6316b;
        this.f25508b = 5242880L;
        this.f25509c = 20480;
    }

    /* renamed from: a */
    public final void m10881a() {
        OutputStream outputStream = this.f25513g;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            AbstractC5617G.m9294g(this.f25513g);
            this.f25513g = null;
            File file = this.f25512f;
            this.f25512f = null;
            ((C6336v) this.f25507a).m10920e(file, this.f25514h);
        } catch (Throwable th) {
            AbstractC5617G.m9294g(this.f25513g);
            this.f25513g = null;
            File file2 = this.f25512f;
            this.f25512f = null;
            file2.delete();
            throw th;
        }
    }

    /* renamed from: b */
    public final void m10882b(C5889m c5889m) {
        long j8 = c5889m.f23185g;
        long min = j8 != -1 ? Math.min(j8 - this.f25515i, this.f25511e) : -1L;
        String str = AbstractC5617G.f22445a;
        this.f25512f = ((C6336v) this.f25507a).m10930q(c5889m.f23184f + this.f25515i, min, c5889m.f23186h);
        FileOutputStream fileOutputStream = new FileOutputStream(this.f25512f);
        int i8 = this.f25509c;
        if (i8 > 0) {
            C6334t c6334t = this.f25516j;
            if (c6334t == null) {
                this.f25516j = new C6334t(fileOutputStream, i8);
            } else {
                c6334t.m10913b(fileOutputStream);
            }
            this.f25513g = this.f25516j;
        } else {
            this.f25513g = fileOutputStream;
        }
        this.f25514h = 0L;
    }
}
