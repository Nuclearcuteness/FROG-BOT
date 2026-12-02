package p370q2;

import android.content.Context;
import android.graphics.Point;
import java.io.IOException;
import java.nio.ByteBuffer;
import p129P.AbstractC3489c;
import p172U1.C4670V;
import p172U1.C4711s;
import p176U5.AbstractC4802a;
import p199X1.AbstractC5617G;
import p262e2.AbstractC6937d;
import p262e2.AbstractC6940g;
import p262e2.AbstractC6942i;
import p262e2.C6939f;

/* renamed from: q2.b */
/* loaded from: classes3.dex */
public final class C10688b extends AbstractC6942i {

    /* renamed from: n */
    public final Context f45519n;

    /* renamed from: o */
    public final int f45520o;

    public C10688b(Context context) {
        super(new C6939f[1], new C10687a[1]);
        this.f45519n = context;
        this.f45520o = -1;
    }

    @Override // p262e2.AbstractC6942i
    /* renamed from: g */
    public final C6939f mo1046g() {
        return new C6939f(1);
    }

    @Override // p262e2.AbstractC6942i
    /* renamed from: h */
    public final AbstractC6940g mo1047h() {
        return new C10687a(this);
    }

    @Override // p262e2.AbstractC6942i
    /* renamed from: i */
    public final AbstractC6937d mo1048i(Throwable th) {
        return new C10689c("Unexpected decode error", th);
    }

    @Override // p262e2.AbstractC6942i
    /* renamed from: j */
    public final AbstractC6937d mo1049j(C6939f c6939f, AbstractC6940g abstractC6940g, boolean z8) {
        C10687a c10687a = (C10687a) abstractC6940g;
        ByteBuffer byteBuffer = c6939f.f27786q;
        byteBuffer.getClass();
        AbstractC3489c.m6426F(byteBuffer.hasArray());
        AbstractC3489c.m6489z(byteBuffer.arrayOffset() == 0);
        try {
            int i8 = this.f45520o;
            if (i8 == -1) {
                Context context = this.f45519n;
                if (context != null) {
                    Point m9320z = AbstractC5617G.m9320z(context);
                    int i9 = m9320z.x;
                    int i10 = m9320z.y;
                    C4711s c4711s = c6939f.f27784o;
                    if (c4711s != null) {
                        int i11 = c4711s.f18547M;
                        if (i11 != -1) {
                            i9 *= i11;
                        }
                        int i12 = c4711s.f18548N;
                        if (i12 != -1) {
                            i10 *= i12;
                        }
                    }
                    i8 = (Math.max(i9, i10) * 2) - 1;
                } else {
                    i8 = 4096;
                }
            }
            c10687a.f45517q = AbstractC4802a.m7937h(byteBuffer.array(), byteBuffer.remaining(), null, i8);
            c10687a.f27791o = c6939f.f27788s;
            return null;
        } catch (C4670V e3) {
            return new C10689c("Could not decode image data with BitmapFactory.", e3);
        } catch (IOException e8) {
            return new C10689c(e8);
        }
    }
}
