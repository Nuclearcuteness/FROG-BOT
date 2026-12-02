package p070I0;

import android.os.Looper;
import android.view.Choreographer;
import java.text.SimpleDateFormat;
import java.util.Locale;
import p174U3.AbstractC4759u;
import p304j$.util.DesugarTimeZone;
import p333m0.AbstractC10102f;

/* renamed from: I0.f0 */
/* loaded from: classes.dex */
public final class C1601f0 extends ThreadLocal {

    /* renamed from: a */
    public final /* synthetic */ int f5632a;

    public /* synthetic */ C1601f0(int i8) {
        this.f5632a = i8;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.f5632a) {
            case 0:
                Choreographer choreographer = Choreographer.getInstance();
                Looper myLooper = Looper.myLooper();
                if (myLooper == null) {
                    throw new IllegalStateException("no Looper on this thread");
                }
                C1607h0 c1607h0 = new C1607h0(choreographer, AbstractC10102f.m16049P(myLooper));
                return AbstractC4759u.m7874R(c1607h0, c1607h0.f5648x);
            default:
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
                simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
                return simpleDateFormat;
        }
    }
}
