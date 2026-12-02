package p070I0;

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import java.lang.ref.WeakReference;
import p008B.C0208P;
import p017C.C0399L;
import p095L.C2743C;
import p095L.InputConnectionC2745E;
import p189W0.C5203q;
import p189W0.C5204r;
import p189W0.C5205s;
import p189W0.InputConnectionC5202p;
import p206Y.C5707d;

/* renamed from: I0.I0 */
/* loaded from: classes3.dex */
public final class C1549I0 {

    /* renamed from: a */
    public final C2743C f5445a;

    /* renamed from: b */
    public final C0399L f5446b;

    /* renamed from: c */
    public final Object f5447c = new Object();

    /* renamed from: d */
    public final C5707d f5448d = new C5707d(new WeakReference[16]);

    /* renamed from: e */
    public boolean f5449e;

    public C1549I0(C2743C c2743c, C0399L c0399l) {
        this.f5445a = c2743c;
        this.f5446b = c0399l;
    }

    /* renamed from: a */
    public final InputConnectionC5202p m3288a(EditorInfo editorInfo) {
        synchronized (this.f5447c) {
            if (this.f5449e) {
                return null;
            }
            InputConnectionC2745E m4924a = this.f5445a.m4924a(editorInfo);
            C0208P c0208p = new C0208P(8, this);
            int i8 = Build.VERSION.SDK_INT;
            InputConnectionC5202p c5205s = i8 >= 34 ? new C5205s(m4924a, c0208p) : i8 >= 25 ? new C5204r(m4924a, c0208p) : i8 >= 24 ? new C5203q(m4924a, c0208p) : new InputConnectionC5202p(m4924a, c0208p);
            this.f5448d.m9502b(new WeakReference(c5205s));
            return c5205s;
        }
    }

    /* renamed from: b */
    public final boolean m3289b() {
        return !this.f5449e;
    }
}
