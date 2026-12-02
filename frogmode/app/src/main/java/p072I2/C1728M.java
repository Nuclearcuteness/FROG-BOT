package p072I2;

import android.content.Context;
import android.os.Looper;
import java.nio.ByteBuffer;
import p129P.AbstractC3489c;
import p194W5.C5429g;
import p199X1.C5612B;
import p208Y1.AbstractC5735p;
import p208Y1.C5736q;
import p208Y1.C5737r;

/* renamed from: I2.M */
/* loaded from: classes3.dex */
public final class C1728M {

    /* renamed from: a */
    public final /* synthetic */ int f6142a;

    /* renamed from: b */
    public boolean f6143b;

    public C1728M(Context context, Looper looper, C5612B c5612b, int i8) {
        this.f6142a = i8;
        switch (i8) {
            case 3:
                new C5429g(context.getApplicationContext(), 22);
                c5612b.m9237a(looper, null);
                break;
            default:
                new C5429g(context.getApplicationContext(), 21);
                c5612b.m9237a(looper, null);
                break;
        }
    }

    /* renamed from: a */
    public void m3789a(boolean z8) {
        switch (this.f6142a) {
            case 2:
                if (this.f6143b != z8) {
                    this.f6143b = z8;
                    break;
                }
                break;
            default:
                if (this.f6143b != z8) {
                    this.f6143b = z8;
                    break;
                }
                break;
        }
    }

    public C1728M(boolean z8) {
        this.f6142a = 0;
        this.f6143b = z8;
    }

    public C1728M(AbstractC5735p abstractC5735p, C5737r c5737r) {
        this.f6142a = 1;
        int i8 = c5737r.f22744a;
        AbstractC3489c.m6489z(i8 == 6 || i8 == 3);
        ByteBuffer byteBuffer = c5737r.f22745b;
        int min = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[min];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        C1726K c1726k = new C1726K(min, bArr);
        abstractC5735p.getClass();
        if (c1726k.m3775h()) {
            this.f6143b = false;
            return;
        }
        int m3776i = c1726k.m3776i(2);
        if (!c1726k.m3775h()) {
            this.f6143b = true;
            return;
        }
        if (m3776i != 3 && m3776i != 0) {
            c1726k.m3775h();
        }
        c1726k.m3786s();
        throw new C5736q();
    }
}
